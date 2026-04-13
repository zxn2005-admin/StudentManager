import request from '../utils/request'

export const getClazzPage = (params) => {
  return request({
    url: '/clazz/page',
    method: 'get',
    params
  })
}

export const getClazzList = () => {
  return request({
    url: '/clazz/list',
    method: 'get'
  })
}

export const getClazzById = (id) => {
  return request({
    url: `/clazz/${id}`,
    method: 'get'
  })
}

export const addClazz = (data) => {
  return request({
    url: '/clazz',
    method: 'post',
    data
  })
}

export const updateClazz = (id, data) => {
  return request({
    url: `/clazz/${id}`,
    method: 'put',
    data
  })
}

export const deleteClazz = (id) => {
  return request({
    url: `/clazz/${id}`,
    method: 'delete'
  })
}
