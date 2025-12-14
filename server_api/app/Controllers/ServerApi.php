<?php

namespace App\Controllers;

use CodeIgniter\Controller;

class ServerApi extends Controller
{
    protected $db;

    public function __construct()
    {
        $this->db = \Config\Database::connect();
    }

    // 1. CREATE (Tambah Data)
    public function addStaff()
    {
        $data = [
            'staff_name'   => $this->request->getPost('name'),
            'staff_hp'     => $this->request->getPost('hp'),
            'staff_alamat' => $this->request->getPost('alamat')
        ];

        $insert = $this->db->table('tb_staff')->insert($data);

        if ($insert) {
            $response = ['pesan' => 'insert berhasil', 'status' => 200];
        } else {
            $response = ['pesan' => 'insert error', 'status' => 404];
        }
        return $this->response->setJSON($response);
    }

    // 2. READ (Ambil Data)
    public function getDataStaff()
    {
        $query = $this->db->table('tb_staff')->get();

        if ($query->getNumRows() > 0) {
            $response = [
                'pesan' => 'data ada',
                'status' => 200,
                'staff' => $query->getResult()
            ];
        } else {
            $response = ['pesan' => 'data tidak ada', 'status' => 404];
        }
        return $this->response->setJSON($response);
    }

    // 3. DELETE (Hapus Data)
    public function deleteStaff()
    {
        $id = $this->request->getPost('id');
        $hapus = $this->db->table('tb_staff')->where('staff_id', $id)->delete();

        if ($hapus) {
            $response = ['pesan' => 'hapus berhasil', 'status' => 200];
        } else {
            $response = ['pesan' => 'hapus error', 'status' => 404];
        }
        return $this->response->setJSON($response);
    }

    // 4. UPDATE (Edit Data)
    public function updateStaff()
    {
        $id = $this->request->getPost('id');
        $data = [
            'staff_name'   => $this->request->getPost('name'),
            'staff_hp'     => $this->request->getPost('hp'),
            'staff_alamat' => $this->request->getPost('alamat')
        ];

        $update = $this->db->table('tb_staff')->where('staff_id', $id)->update($data);

        if ($update) {
            $response = ['pesan' => 'update berhasil', 'status' => 200];
        } else {
            $response = ['pesan' => 'update error', 'status' => 404];
        }
        return $this->response->setJSON($response);
    }
}