import request from '../utils/request'

export const getStudentPage = (params) => {
  return request({
    url: '/student/page',
    method: 'get',
    params
  })
}

export const getStudentList = () => {
  return request({
    url: '/student/list',
    method: 'get'
  })
}

export const getStudentById = (id) => {
  return request({
    url: `/student/${id}`,
    method: 'get'
  })
}

export const addStudent = (data) => {
  return request({
    url: '/student',
    method: 'post',
    data
  })
}

export const updateStudent = (id, data) => {
  return request({
    url: `/student/${id}`,
    method: 'put',
    data
  })
}

export const deleteStudent = (id) => {
  return request({
    url: `/student/${id}`,
    method: 'delete'
  })
}
