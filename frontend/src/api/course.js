import request from '../utils/request'

export const getCoursePage = (params) => {
  return request({
    url: '/course/page',
    method: 'get',
    params
  })
}

export const getCourseList = () => {
  return request({
    url: '/course/list',
    method: 'get'
  })
}

export const getCourseById = (id) => {
  return request({
    url: `/course/${id}`,
    method: 'get'
  })
}

export const addCourse = (data) => {
  return request({
    url: '/course',
    method: 'post',
    data
  })
}

export const updateCourse = (id, data) => {
  return request({
    url: `/course/${id}`,
    method: 'put',
    data
  })
}

export const deleteCourse = (id) => {
  return request({
    url: `/course/${id}`,
    method: 'delete'
  })
}
