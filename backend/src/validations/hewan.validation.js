const { body, param, query } = require('express-validator');

exports.katalogQuery = query('q')
  .optional().isString().bail().trim().isLength({ max: 255 });

exports.hewanId = param('id')
  .isInt({ min: 1, max: 2147483647 }).withMessage('ID hewan tidak valid');

function rules(partial) {
  const name = body('nama').isString().bail().trim().isLength({ min: 1, max: 255 })
    .withMessage('Nama hewan wajib diisi, maksimal 255 karakter');
  const type = body('jenis').isString().bail().trim().isLength({ min: 1, max: 255 })
    .withMessage('Jenis hewan wajib diisi, maksimal 255 karakter');
  const price = body('harga').isInt({ min: 1, max: 2147483647 }).toInt()
    .withMessage('Harga harus bilangan bulat positif');
  const date = body('tanggal_lahir').optional({ values: 'null' })
    .isISO8601({ strict: true }).matches(/^\d{4}-\d{2}-\d{2}$/)
    .withMessage('Format tanggal harus YYYY-MM-DD');
  const status = body('status').optional().isIn(['tersedia', 'terjual'])
    .withMessage('Status hewan tidak valid');
  return [partial ? name.optional() : name, partial ? type.optional() : type,
    partial ? price.optional() : price, date, status];
}

exports.createHewan = rules(false);
exports.updateHewan = rules(true);
