<template>
    <table class="table">
        <thead>
            <tr>
                <th scope="col">Id</th>
                <th scope="col">TenPhong</th>
                <th scope="col">GiaMoiDem</th>
                <th scope="col">ConTrong</th>
                <th scope="col">NgayCapNhat</th>
                <th scope="col">LoaiPhong</th>
            </tr>
        </thead>
        <tbody>
            <tr v-for="phong in listPhong" :key="phong.id">
                <td>{{ phong.id }}</td>
                <td>{{ phong.tenPhong }}</td>
                <td>{{ phong.giaMoiDem }}</td>
                <td>{{ phong.conTrong }}</td>
                <td>{{ phong.ngayCapNhat }}</td>
                <td>{{ phong.loaiPhong.tenLoai }}</td>
            </tr>
        </tbody>
    </table>
</template>

<script setup>
import { fetchAllPhong } from '@/service/PhongService';
import { onMounted, ref } from 'vue';

let listPhong = ref([])

onMounted(async () => {
    listPhong.value = await fetchAllPhong()
})
</script>
