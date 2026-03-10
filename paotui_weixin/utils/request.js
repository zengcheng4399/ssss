import apiConfig from '@/config.js'

// 基础地址（区分开发/生产环境）
const baseUrl = process.env.NODE_ENV === "development" 
  ? apiConfig.dev.baseUrl 
  : apiConfig.prod.baseUrl; // 这里加分号

const request = (options = {}) => {
  // 检查token是否存在
  const user = uni.getStorageSync('xm-user');
  
  return new Promise((resolve, reject) => {
    if (!user?.token) {
      // 没有token，跳转到登录页面
      uni.navigateTo({
        url: '/pages/login/login'
      });
      reject(new Error('未登录，请先登录'));
      return;
    }
    uni.request({
      url: baseUrl + (options.url || ''),
      method: options.method || 'GET',
      data: options.data || {},
      header: {
        "Content-Type": "application/json",
        token: user.token,
        ...options.header
      }
    }).then(response => { // 修正：使用对象接收响应
      if (response.statusCode !== 200) {
        reject(new Error(`HTTP错误：${response.statusCode}`));
        return;
      }

      const data = response.data;
      if (data.code === '401') {
        uni.navigateTo({ url: '/pages/login/login' });
        reject(new Error('未授权，请重新登录'));
        return;
      }

      resolve(data);
    }).catch(err => {
      reject(err);
    });
  });
};

// GET 请求封装
const get = (url, data, options = {}) => {
  options.method = 'GET';
  options.data = data;
  options.url = url;
  return request(options);
}; // 加分号

// POST 请求封装
const post = (url, data, options = {}) => {
  options.method = 'POST';
  options.data = data;
  options.url = url;
  return request(options);
}; // 加分号

// PUT 请求封装
const put = (url, data, options = {}) => {
  options.method = 'PUT';
  options.data = data;
  options.url = url;
  return request(options);
}; // 加分号

// DELETE 请求封装（del 是关键字，建议用 deleteName 或保留 del，避免潜在冲突）
const del = (url, data, options = {}) => {
  options.method = 'DELETE';
  options.data = data;
  options.url = url;
  return request(options);
}; // 加分号

// 导出请求方法
export default {
  request,
  get,
  post,
  put,
  del
};