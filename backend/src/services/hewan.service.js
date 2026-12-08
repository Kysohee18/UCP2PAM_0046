const { db } = require('../models');
const { Op } = require('sequelize');

const ownerIdPattern = /^[0-9a-f]{8}(?:-[0-9a-f]{4}){3}-[0-9a-f]{12}$/i;
const editableFields = ['nama', 'jenis', 'tanggal_lahir', 'harga', 'status'];

function ownerScope(ownerId) {
  if (typeof ownerId !== 'string' || !ownerIdPattern.test(ownerId)) {
    const error = new Error('Sesi pengguna tidak valid');
    error.status = 401;
    throw error;
  }
  return { AccountId: ownerId };
}

class HewanService {
  static async create(ownerId, payload) {
    return db.Hewan.create({ ...payload, ...ownerScope(ownerId) }, {
      fields: [...editableFields, 'AccountId'],
    });
  }

  static async getAll(ownerId, search) {
    const where = ownerScope(ownerId);
    if (search) {
      const pattern = `%${search.replace(/[\\%_]/g, '\\$&')}%`;
      where[Op.or] = [{ nama: { [Op.like]: pattern } }, { jenis: { [Op.like]: pattern } }];
    }
    return db.Hewan.findAll({ where, order: [['createdAt', 'DESC']] });
  }

  static async getById(ownerId, id, transaction = null) {
    const hewan = await db.Hewan.findOne({
      where: { id, ...ownerScope(ownerId) },
      transaction,
      lock: transaction?.LOCK.UPDATE,
    });
    if (!hewan) {
      const error = new Error('Hewan tidak ditemukan');
      error.status = 404;
      throw error;
    }
    return hewan;
  }

  static async update(ownerId, id, payload) {
    return db.sequelize.transaction(async (transaction) => {
      const hewan = await this.getById(ownerId, id, transaction);
      return hewan.update(payload, { fields: editableFields, transaction });
    });
  }

  static async delete(ownerId, id) {
    return db.sequelize.transaction(async (transaction) => {
      const hewan = await this.getById(ownerId, id, transaction);
      await hewan.destroy({ transaction });
      return { message: 'Data hewan berhasil dihapus' };
    });
  }
}

module.exports = HewanService;
