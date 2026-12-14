import Vue from 'vue'
import App from './App.vue'
import router from './router'
import BootstrapVue from 'bootstrap-vue'
import Axios from 'axios'

import "bootswatch/dist/superhero/bootstrap.min.css"

Vue.use(BootstrapVue)

// Set base URL based on environment
let baseUrl = process.env.VUE_APP_BASE_URL
Axios.defaults.baseURL = ("https://cranachan.hutton.ac.uk/api/")

Vue.config.productionTip = false

new Vue({
  router,
  baseUrl,
  render: function (h) { return h(App) }
}).$mount('#app')
