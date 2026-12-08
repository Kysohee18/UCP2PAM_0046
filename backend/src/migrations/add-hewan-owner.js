const { DataTypes, QueryTypes } = require('sequelize');

const ownerColumn = 'AccountId';
const ownerConstraint = 'hewans_account_id_fk';

async function up(queryInterface, hewanTable, accountTable) {
  const columns = await queryInterface.describeTable(hewanTable);
  if (!columns[ownerColumn]) {
    await queryInterface.addColumn(hewanTable, ownerColumn, {
      type: DataTypes.UUID,
      allowNull: true,
    });
  }

  const references = await queryInterface.getForeignKeyReferencesForTable(hewanTable);
  const ownerReferences = references.filter((key) => key.columnName === ownerColumn);
  if (ownerReferences.length) {
    const accountName = String(accountTable).toLowerCase();
    if (ownerReferences.every((key) =>
      key.referencedTableName.toLowerCase() === accountName && key.referencedColumnName === 'id')) {
      return;
    }
    throw new Error('Hewan.AccountId already references an unexpected table or column');
  }

  await queryInterface.addConstraint(hewanTable, {
    name: ownerConstraint,
    fields: [ownerColumn],
    type: 'foreign key',
    references: { table: accountTable, field: 'id' },
    onDelete: 'RESTRICT',
    onUpdate: 'CASCADE',
  });
}

async function down(queryInterface, hewanTable) {
  const columns = await queryInterface.describeTable(hewanTable);
  if (!columns[ownerColumn]) return;

  const table = queryInterface.queryGenerator.quoteTable(hewanTable);
  const column = queryInterface.queryGenerator.quoteIdentifier(ownerColumn);
  // Run schema rollback with application writers stopped.
  const rows = await queryInterface.sequelize.query(
    `SELECT 1 FROM ${table} WHERE ${column} IS NOT NULL LIMIT 1`,
    { type: QueryTypes.SELECT },
  );
  if (rows.length) throw new Error('Cannot remove Hewan.AccountId while ownership data exists');

  await queryInterface.removeColumn(hewanTable, ownerColumn);
}

module.exports = { up, down };
