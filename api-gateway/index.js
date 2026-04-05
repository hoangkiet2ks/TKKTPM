const express = require('express');
const { createProxyMiddleware } = require('http-proxy-middleware');
const cors = require('cors');

const app = express();
const PORT = 8080;

app.use(cors());

app.use('/products', createProxyMiddleware({ 
    target: 'http://product-service:3001',
    changeOrigin: true,
}));

app.use('/orders', createProxyMiddleware({ 
    target: 'http://order-service:3002', 
    changeOrigin: true,
}));

app.use('/customers', createProxyMiddleware({ 
    target: 'http://customer-service:3003', 
    changeOrigin: true,
}));

app.listen(PORT, () => {
    console.log(`API Gateway is running on port ${PORT}`);
});