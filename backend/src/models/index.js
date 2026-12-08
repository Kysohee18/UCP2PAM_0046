const sequelize = require('../config/database');
const Account = require('./Account.model');
const Hewan = require('./Hewan.model');
const addHewanOwner = require('../migrations/add-hewan-owner');

const ownerAssociation = { foreignKey: 'AccountId', onDelete: 'RESTRICT', onUpdate: 'CASCADE' };
Account.hasMany(Hewan, ownerAssociation);
Hewan.belongsTo(Account, ownerAssociation);

const db = {};
db.sequelize = sequelize;
db.Account = Account;
db.Hewan = Hewan;

const connectDB = async () => {
  await sequelize.authenticate();
  console.log('Database Connected...');

  await sequelize.sync();
  await addHewanOwner.up(sequelize.getQueryInterface(), Hewan.getTableName(), Account.getTableName());
  console.log('Database Syncronized!');
};

module.exports = { db, connectDB };
