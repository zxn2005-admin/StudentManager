import request from '../utils/request'

export const getStudentCoursePage = (params) => {
  return request({
    url: '/student-course/page',
    method: 'get',
    params
  })
}

export const getStudentCourseById = (id) => {
  return request({
    url: `/student-course/${id}`,
    method: 'get'
  })
}

export const getStudentCourseByStudent = (studentId) => {
  return request({
    url: `/student-course/student/${studentId}`,
    method: 'get'
  })
}

export const getStudentCourseByCourse = (courseId) => {
  return request({
    url: `/student-course/course/${courseId}`,
    method: 'get'
  })
}

export const addStudentCourse = (data) => {
  return request({
    url: '/student-course',
    method: 'post',
    data
  })
}

export const updateStudentCourse = (id, data) => {
  return request({
    url: `/student-course/${id}`,
    method: 'put',
    data
  })
}

export const deleteStudentCourse = (id) => {
  return request({
    url: `/student-course/${id}`,
    method: 'delete'
  })
}
