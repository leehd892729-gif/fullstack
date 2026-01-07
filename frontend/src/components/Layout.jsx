"use client"

import { Outlet, Link, useNavigate } from "react-router-dom"
import { useState } from "react"

export default function Layout() {
  const navigate = useNavigate()
  const [openMenu, setOpenMenu] = useState("")

  const handleLogout = () => {
    localStorage.removeItem("token")
    navigate("/login")
  }

  const toggleMenu = (menu) => {
    setOpenMenu(openMenu === menu ? "" : menu)
  }

  return (
    <div className="min-h-screen bg-gray-100">
      {/* Header */}
      <header className="bg-blue-600 text-white shadow-md">
        <div className="container mx-auto px-4 py-3 flex justify-between items-center">
          <h1 className="text-2xl font-bold">ERP 시스템</h1>
          <div className="flex gap-4">
            <button onClick={() => navigate("/change-password")} className="hover:underline">
              비밀번호 변경
            </button>
            <button onClick={handleLogout} className="hover:underline">
              로그아웃
            </button>
          </div>
        </div>
      </header>

      <div className="flex">
        {/* Sidebar */}
        <aside className="w-64 bg-white shadow-md min-h-[calc(100vh-60px)]">
          <nav className="p-4">
            {/* 시스템관리 */}
            <div className="mb-4">
              <button
                onClick={() => toggleMenu("system")}
                className="w-full text-left font-semibold text-lg mb-2 hover:text-blue-600"
              >
                시스템관리 {openMenu === "system" ? "▼" : "▶"}
              </button>
              {openMenu === "system" && (
                <ul className="ml-4 space-y-2">
                  <li>
                    <Link to="/system/clients" className="block hover:text-blue-600">
                      거래처정보 관리
                    </Link>
                  </li>
                  <li>
                    <Link to="/system/items" className="block hover:text-blue-600">
                      품목정보 관리
                    </Link>
                  </li>
                  <li>
                    <Link to="/system/workers" className="block hover:text-blue-600">
                      업무수행자정보 관리
                    </Link>
                  </li>
                  <li>
                    <Link to="/system/force-inventory" className="block hover:text-blue-600">
                      강제입출고
                    </Link>
                  </li>
                  <li>
                    <Link to="/system/bom" className="block hover:text-blue-600">
                      품목구성정보 관리
                    </Link>
                  </li>
                </ul>
              )}
            </div>

            {/* 주문관리 */}
            <div className="mb-4">
              <button
                onClick={() => toggleMenu("order")}
                className="w-full text-left font-semibold text-lg mb-2 hover:text-blue-600"
              >
                주문관리 {openMenu === "order" ? "▼" : "▶"}
              </button>
              {openMenu === "order" && (
                <ul className="ml-4 space-y-2">
                  <li>
                    <Link to="/order/sales-order" className="block hover:text-blue-600">
                      수주
                    </Link>
                  </li>
                  <li>
                    <Link to="/order/purchase-order" className="block hover:text-blue-600">
                      구매발주
                    </Link>
                  </li>
                  <li>
                    <Link to="/order/outsource-order" className="block hover:text-blue-600">
                      외주발주
                    </Link>
                  </li>
                </ul>
              )}
            </div>

            {/* 재고관리 */}
            <div className="mb-4">
              <button
                onClick={() => toggleMenu("inventory")}
                className="w-full text-left font-semibold text-lg mb-2 hover:text-blue-600"
              >
                재고관리 {openMenu === "inventory" ? "▼" : "▶"}
              </button>
              {openMenu === "inventory" && (
                <ul className="ml-4 space-y-2">
                  <li>
                    <Link to="/inventory/delivery" className="block hover:text-blue-600">
                      납품
                    </Link>
                  </li>
                  <li>
                    <Link to="/inventory/sales" className="block hover:text-blue-600">
                      판매
                    </Link>
                  </li>
                  <li>
                    <Link to="/inventory/purchase-receive" className="block hover:text-blue-600">
                      구매입고
                    </Link>
                  </li>
                  <li>
                    <Link to="/inventory/work-report" className="block hover:text-blue-600">
                      작업일보
                    </Link>
                  </li>
                  <li>
                    <Link to="/inventory/outsource-shipment" className="block hover:text-blue-600">
                      외주출고
                    </Link>
                  </li>
                  <li>
                    <Link to="/inventory/outsource-receive" className="block hover:text-blue-600">
                      외주입고
                    </Link>
                  </li>
                </ul>
              )}
            </div>

            {/* 통계 */}
            <div className="mb-4">
              <button
                onClick={() => toggleMenu("statistics")}
                className="w-full text-left font-semibold text-lg mb-2 hover:text-blue-600"
              >
                통계 {openMenu === "statistics" ? "▼" : "▶"}
              </button>
              {openMenu === "statistics" && (
                <ul className="ml-4 space-y-2">
                  <li>
                    <Link to="/statistics/trade" className="block hover:text-blue-600">
                      거래통계
                    </Link>
                  </li>
                  <li>
                    <Link to="/statistics/inventory" className="block hover:text-blue-600">
                      재고통계
                    </Link>
                  </li>
                  <li>
                    <Link to="/statistics/profit" className="block hover:text-blue-600">
                      손익통계
                    </Link>
                  </li>
                </ul>
              )}
            </div>
          </nav>
        </aside>

        {/* Main Content */}
        <main className="flex-1 p-6">
          <Outlet />
        </main>
      </div>
    </div>
  )
}
