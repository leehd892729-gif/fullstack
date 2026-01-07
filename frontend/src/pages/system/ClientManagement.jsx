"use client"

import { useState } from "react"
import { useQuery, useMutation, useQueryClient } from "@tanstack/react-query"
import axios from "axios"
import Dialog from "../../components/Dialog"

export default function ClientManagement() {
  const [isAddDialogOpen, setIsAddDialogOpen] = useState(false)
  const [isEditDialogOpen, setIsEditDialogOpen] = useState(false)
  const [selectedClient, setSelectedClient] = useState(null)
  const [formData, setFormData] = useState({
    name: "",
    type: "",
    contact: "",
    address: "",
  })
  const [nameCheckResult, setNameCheckResult] = useState(null)

  const queryClient = useQueryClient()

  const { data: clients = [], isLoading } = useQuery({
    queryKey: ["clients"],
    queryFn: async () => {
      const response = await axios.get("/api/clients")
      return response.data.filter((client) => !client.deleted)
    },
  })

  const addMutation = useMutation({
    mutationFn: (newClient) => axios.post("/api/clients", newClient),
    onSuccess: () => {
      queryClient.invalidateQueries(["clients"])
      setIsAddDialogOpen(false)
      resetForm()
    },
  })

  const updateMutation = useMutation({
    mutationFn: ({ id, data }) => axios.put(`/api/clients/${id}`, data),
    onSuccess: () => {
      queryClient.invalidateQueries(["clients"])
      setIsEditDialogOpen(false)
      resetForm()
    },
  })

  const deleteMutation = useMutation({
    mutationFn: (id) => axios.patch(`/api/clients/${id}`, { deleted: true }),
    onSuccess: () => {
      queryClient.invalidateQueries(["clients"])
    },
  })

  const checkNameAvailability = async () => {
    try {
      const response = await axios.get(`/api/clients/check-name?name=${formData.name}`)
      setNameCheckResult(response.data.available)
    } catch (error) {
      setNameCheckResult(false)
    }
  }

  const resetForm = () => {
    setFormData({ name: "", type: "", contact: "", address: "" })
    setNameCheckResult(null)
    setSelectedClient(null)
  }

  const handleAdd = () => {
    if (!nameCheckResult) {
      alert("거래처명 사용가능 체크를 해주세요.")
      return
    }
    if (!formData.name || !formData.type) {
      alert("필수 항목을 입력해주세요.")
      return
    }
    addMutation.mutate(formData)
  }

  const handleEdit = (client) => {
    setSelectedClient(client)
    setFormData({
      name: client.name,
      type: client.type,
      contact: client.contact || "",
      address: client.address || "",
    })
    setIsEditDialogOpen(true)
  }

  const handleUpdate = () => {
    if (!formData.name || !formData.type) {
      alert("필수 항목을 입력해주세요.")
      return
    }
    updateMutation.mutate({ id: selectedClient.id, data: formData })
  }

  const handleDelete = (id) => {
    if (window.confirm("정말 삭제하시겠습니까?")) {
      deleteMutation.mutate(id)
    }
  }

  if (isLoading) return <div>로딩 중...</div>

  return (
    <div>
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-3xl font-bold">거래처정보 관리</h1>
        <button onClick={() => setIsAddDialogOpen(true)} className="btn-primary">
          추가
        </button>
      </div>

      <div className="bg-white rounded-lg shadow overflow-hidden">
        <table className="min-w-full divide-y divide-gray-200">
          <thead className="bg-gray-50">
            <tr>
              <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase">거래처명</th>
              <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase">구분</th>
              <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase">연락처</th>
              <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase">주소</th>
              <th className="px-6 py-3 text-right text-xs font-medium text-gray-500 uppercase">작업</th>
            </tr>
          </thead>
          <tbody className="bg-white divide-y divide-gray-200">
            {clients.map((client) => (
              <tr key={client.id}>
                <td className="px-6 py-4 whitespace-nowrap">{client.name}</td>
                <td className="px-6 py-4 whitespace-nowrap">{client.type}</td>
                <td className="px-6 py-4 whitespace-nowrap">{client.contact}</td>
                <td className="px-6 py-4 whitespace-nowrap">{client.address}</td>
                <td className="px-6 py-4 whitespace-nowrap text-right space-x-2">
                  <button onClick={() => handleEdit(client)} className="btn-secondary text-sm">
                    수정
                  </button>
                  <button onClick={() => handleDelete(client.id)} className="btn-danger text-sm">
                    삭제
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {/* Add Dialog */}
      <Dialog
        isOpen={isAddDialogOpen}
        onClose={() => {
          setIsAddDialogOpen(false)
          resetForm()
        }}
        title="거래처 추가"
      >
        <div className="space-y-4">
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">
              거래처명 <span className="text-red-500">*</span>
            </label>
            <div className="flex gap-2">
              <input
                type="text"
                value={formData.name}
                onChange={(e) => {
                  setFormData({ ...formData, name: e.target.value })
                  setNameCheckResult(null)
                }}
                className="input-field flex-1"
              />
              <button onClick={checkNameAvailability} className="btn-secondary">
                사용가능체크
              </button>
            </div>
            {nameCheckResult !== null && (
              <p className={`text-sm mt-1 ${nameCheckResult ? "text-green-600" : "text-red-600"}`}>
                {nameCheckResult ? "사용 가능한 이름입니다." : "이미 사용 중인 이름입니다."}
              </p>
            )}
          </div>
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">
              구분 <span className="text-red-500">*</span>
            </label>
            <select
              value={formData.type}
              onChange={(e) => setFormData({ ...formData, type: e.target.value })}
              className="input-field w-full"
            >
              <option value="">선택하세요</option>
              <option value="고객">고객</option>
              <option value="공급업체">공급업체</option>
              <option value="외주업체">외주업체</option>
            </select>
          </div>
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">연락처</label>
            <input
              type="text"
              value={formData.contact}
              onChange={(e) => setFormData({ ...formData, contact: e.target.value })}
              className="input-field w-full"
            />
          </div>
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">주소</label>
            <input
              type="text"
              value={formData.address}
              onChange={(e) => setFormData({ ...formData, address: e.target.value })}
              className="input-field w-full"
            />
          </div>
          <div className="flex justify-end gap-2">
            <button
              onClick={() => {
                setIsAddDialogOpen(false)
                resetForm()
              }}
              className="btn-secondary"
            >
              취소
            </button>
            <button onClick={handleAdd} className="btn-primary">
              확인
            </button>
          </div>
        </div>
      </Dialog>

      {/* Edit Dialog */}
      <Dialog
        isOpen={isEditDialogOpen}
        onClose={() => {
          setIsEditDialogOpen(false)
          resetForm()
        }}
        title="거래처 수정"
      >
        <div className="space-y-4">
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">
              거래처명 <span className="text-red-500">*</span>
            </label>
            <input
              type="text"
              value={formData.name}
              onChange={(e) => setFormData({ ...formData, name: e.target.value })}
              className="input-field w-full"
            />
          </div>
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">
              구분 <span className="text-red-500">*</span>
            </label>
            <select
              value={formData.type}
              onChange={(e) => setFormData({ ...formData, type: e.target.value })}
              className="input-field w-full"
            >
              <option value="">선택하세요</option>
              <option value="고객">고객</option>
              <option value="공급업체">공급업체</option>
              <option value="외주업체">외주업체</option>
            </select>
          </div>
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">연락처</label>
            <input
              type="text"
              value={formData.contact}
              onChange={(e) => setFormData({ ...formData, contact: e.target.value })}
              className="input-field w-full"
            />
          </div>
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">주소</label>
            <input
              type="text"
              value={formData.address}
              onChange={(e) => setFormData({ ...formData, address: e.target.value })}
              className="input-field w-full"
            />
          </div>
          <div className="flex justify-end gap-2">
            <button
              onClick={() => {
                setIsEditDialogOpen(false)
                resetForm()
              }}
              className="btn-secondary"
            >
              취소
            </button>
            <button onClick={handleUpdate} className="btn-primary">
              확인
            </button>
          </div>
        </div>
      </Dialog>
    </div>
  )
}
