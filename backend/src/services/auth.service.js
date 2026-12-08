const { db } = require('../models');
const { Op } = require('sequelize');
const bcrypt = require('bcrypt');
const jwt = require('jsonwebtoken');
const { createRequire } = require('node:module');

// Use the same validator package that normalizes email during registration.
const { normalizeEmail } = createRequire(require.resolve('express-validator'))('validator');

class AuthService {
  static async register(data) {
    const t = await db.sequelize.transaction();

    try {
      const existingUser = await db.Account.findOne({
        where: {
          [Op.or]: [
            { email: data.email },
            { username: data.username }
          ]
        },
        transaction: t,
        lock: true 
      });

      if (existingUser) {
        if (existingUser.email === data.email) {
          throw new Error('Email sudah digunakan');
        }
        if (existingUser.username === data.username) {
          throw new Error('Username sudah digunakan');
        }
      }

      const hashedPassword = await bcrypt.hash(data.password, 10);

      const user = await db.Account.create({
        username: data.username,
        email: data.email,
        password: hashedPassword
      }, { transaction: t });

      await t.commit();

      const userJson = user.toJSON();
      delete userJson.password;
      return userJson;

    } catch (error) {
      await t.rollback();
      throw error;
    }
  }

  static async login(email, password) {
    let user = await db.Account.findOne({ where: { email } });
    if (!user && typeof email === 'string') {
      const normalized = normalizeEmail(email);
      if (normalized && normalized !== email) {
        user = await db.Account.findOne({ where: { email: normalized } });
      }
    }
    if (!user) throw new Error('User tidak ditemukan');

    const isMatch = await bcrypt.compare(password, user.password);
    if (!isMatch) throw new Error('Password salah');

    // Buat Token JWT
    const token = jwt.sign(
      { id: user.id, username: user.username },
      process.env.JWT_SECRET,
      { expiresIn: '1d' }
    );

    return { token, user: { id: user.id, username: user.username } };
  }
}

module.exports = AuthService;
