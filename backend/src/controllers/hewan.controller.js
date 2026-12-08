const HewanService = require('../services/hewan.service');
const { matchedData } = require('express-validator');

function handleError(res, error) {
  if (error.status === 401 || error.status === 404) {
    return res.status(error.status).json({ success: false, message: error.message });
  }
  console.error(error);
  return res.status(500).json({ success: false, message: 'Terjadi kesalahan pada server' });
}

function getPayload(req) {
  const payload = matchedData(req, { locations: ['body'] });
  if (req.body.tanggal_lahir === null) payload.tanggal_lahir = null;
  return payload;
}

exports.getMany = async (req, res) => {
  try {
    const data = await HewanService.getAll(req.user?.id, req.query.q);
    res.json({ success: true, message: 'Data berhasil diambil!', data });
  } catch (err) {
    handleError(res, err);
  }
};

exports.getOne = async (req, res) => {
  try {
    const data = await HewanService.getById(req.user?.id, req.params.id);
    res.json({ success: true, message: 'Data berhasil diambil!', data });
  } catch (err) {
    handleError(res, err);
  }
};

exports.create = async (req, res) => {
  try {
    const data = await HewanService.create(req.user?.id, getPayload(req));
    res.status(201).json({ success: true, message: 'Data berhasil ditambahkan!', data });
  } catch (err) {
    handleError(res, err);
  }
};

exports.update = async (req, res) => {
  try {
    const data = await HewanService.update(req.user?.id, req.params.id, getPayload(req));
    res.json({ success: true, message: 'Update berhasil', data });
  } catch (err) {
    handleError(res, err);
  }
};

exports.remove = async (req, res) => {
  try {
    const result = await HewanService.delete(req.user?.id, req.params.id);
    res.json({ success: true, ...result });
  } catch (err) {
    handleError(res, err);
  }
};
