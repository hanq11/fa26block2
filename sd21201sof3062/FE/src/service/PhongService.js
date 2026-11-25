const baseUrl = "http://localhost:8080/buoi4"

export const fetchAllPhong = async () => {
    const response = await fetch(`${baseUrl}/hien-thi`);
    if(!response.ok) {
        throw new Error(response.status + ": " + await response.text())
    }
    return await response.json();
}

// export const fetchAllLoaiPhong = async () => {
//     const response = await fetch(`${baseUrl}/loai-phong`);
//     if(!response.ok) {
//         throw new Error(response.status + ": " + await response.text())
//     }
//     return await response.json();
// }

// export const fetchPhongById = async (id) => {
//     const response = await fetch(`${baseUrl}/${id}`);
//     if(!response.ok) {
//         throw new Error(response.status + ": " + await response.text())
//     }
//     return await response.json();
// }

// export const addPhong = async (Phong) => {
//     const response = await fetch(`${baseUrl}/them`, {
//         method: "POST",
//         headers: {
//             "Content-Type": "application/json"
//         },
//         body: JSON.stringify(Phong)
//     });
//     if(!response.ok) {
//         throw new Error(response.status + ": " + await response.text())
//     }
// }

// export const updatePhong = async (Phong) => {
//     const response = await fetch(`${baseUrl}/sua`, {
//         method: "PUT",
//         headers: {
//             "Content-Type": "application/json"
//         },
//         body: JSON.stringify(Phong)
//     });
//     if(!response.ok) {
//         throw new Error(response.status + ": " + await response.text())
//     }
// }

// export const deletePhong = async (id) => {
//     const response = await fetch(`${baseUrl}/xoa?id=${id}`, {
//         method: "DELETE"
//     });
//     if(!response.ok) {
//         throw new Error(response.status + ": " + await response.text())
//     }
// }
