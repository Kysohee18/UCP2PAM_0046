const express = require('express');
const router = express.Router();
const hewanController = require('../../controllers/hewan.controller');
const authMiddleware = require('../../middlewares/auth.middleware');
const validate = require('../../middlewares/validate.middleware');
const { katalogQuery, hewanId, createHewan, updateHewan } = require('../../validations/hewan.validation');

router.use(authMiddleware);

router.get('/', katalogQuery, validate, hewanController.getMany);
router.get('/:id', hewanId, validate, hewanController.getOne);
router.post('/', createHewan, validate, hewanController.create);
router.put('/:id', hewanId, updateHewan, validate, hewanController.update);
router.delete('/:id', hewanId, validate, hewanController.remove);

module.exports = router;
