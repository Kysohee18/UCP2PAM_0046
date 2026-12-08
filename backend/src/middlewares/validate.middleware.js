const { validationResult } = require('express-validator');

const validate = (req, res, next) => {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    const details = errors.array().map(({ path, msg }) => ({ path, msg }));
    return res.status(400).json({ success: false, message: details[0].msg, errors: details });
  }
  next();
};

module.exports = validate;
