import axios from 'axios';
const axiosInstance = axios.create({
     baseURL : 'http://localhost:9000'
})

axiosInstance.interceptors.request.use((config) => {
  // Add token or headers if needed
  console.log('Intercepted config:', config);
  
  return config;
});

export default axiosInstance;