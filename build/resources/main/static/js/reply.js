async function get1(bno){
    const result = await axios.get(`/userReplies/userList/${bno}`)

    console.log(result)
}

async function getList({bno, page, size, goLast}){
    const result = await axios.get(`/userReplies/userList/${bno}`, {params:{page, size}})

    if(goLast){
        const total = result.data.total
        const lastPage = parseInt(Math.ceil(total/size))

        return getList({bno:bno, page:lastPage, size:size})
    }

    return result.data
}

async function addReply(replyObj){
    const response = await axios.post(`/userReplies/`,replyObj)

    return response.data
}

async function getReply(rno) {
    const response = await axios.get(`/userReplies/${rno}`)
    return response.data
} // 댓글 자세히보기 함수 종료

async function modifyReply(replyObj) {
    const response = await axios.put(`/userReplies/${replyObj.rno}`, replyObj)
    return response.data
} // 댓글 수정 함수 종료

async function removeReply(rno) {
    const response = await axios.delete(`/userReplies/${rno}`)
    return response.data
} // 댓글 삭제 함수 종료
