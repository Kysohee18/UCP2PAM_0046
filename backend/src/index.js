const express = require('express');
const { connectDB, db } = require('./models');
const routes = require('./routes/v1');
require('dotenv').config();

const app = express();
app.use(express.json());

app.get('/', (_req, res) => {
  res.json({
    name: 'TernakKU API',
    health: '/health',
    apiBasePath: '/api/v1'
  });
});

app.get('/health', async (req, res) => {
  try {
    await db.sequelize.authenticate();
    
    res.status(200).json({
      status: 'UP',
      message: 'Server and Database are running smoothly',
      timestamp: new Date().toISOString(),
      database: 'Connected'
    });
  } catch {
    res.status(503).json({
      status: 'DOWN',
      message: 'Database connection failed',
      timestamp: new Date().toISOString()
    });
  }
});
app.use('/api/v1', routes);

const PORT = Number(process.env.PORT || 3000);
const HOST = process.env.HOST || '127.0.0.1';

async function start() {
  await connectDB();
  app.listen(PORT, HOST, () => {
    console.log(`Server running at http://${HOST}:${PORT}`);
  });
}

start().catch(async (error) => {
  console.error('Backend startup failed:', error);
  process.exitCode = 1;
  await db.sequelize.close();
});
