import request from '../utils/request'

export const getStatistics = () => {
  return request({
    url: '/statistics',
    method: 'get'
  })
}
