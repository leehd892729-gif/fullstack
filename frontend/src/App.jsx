import { Routes, Route, Navigate } from "react-router-dom"
import Layout from "./components/Layout"
import Login from "./pages/Login"
import Dashboard from "./pages/Dashboard"

// 시스템관리
import ClientManagement from "./pages/system/ClientManagement"
import ItemManagement from "./pages/system/ItemManagement"
import WorkerManagement from "./pages/system/WorkerManagement"
import ForceInventory from "./pages/system/ForceInventory"
import BomManagement from "./pages/system/BomManagement"

// 주문관리
import ClientOrderManagement from "./pages/order/ClientOrderManagement"
import ItemOrderManagement from "./pages/order/ItemOrderManagement"

// 재고관리
import OrderFulfillment from "./pages/inventory/OrderFulfillment"
import Sales from "./pages/inventory/Sales"
import WorkReport from "./pages/inventory/WorkReport"
import OutsourceShipment from "./pages/inventory/OutsourceShipment"

// 통계
import TradeStatistics from "./pages/statistics/TradeStatistics"
import InventoryStatistics from "./pages/statistics/InventoryStatistics"
import ProfitStatistics from "./pages/statistics/ProfitStatistics"

function App() {
  return (
    <Routes>
      <Route path="/login" element={<Login />} />
      <Route path="/" element={<Layout />}>
        <Route index element={<Dashboard />} />

        {/* 시스템관리 */}
        <Route path="system/clients" element={<ClientManagement />} />
        <Route path="system/items" element={<ItemManagement />} />
        <Route path="system/workers" element={<WorkerManagement />} />
        <Route path="system/force-inventory" element={<ForceInventory />} />
        <Route path="system/bom" element={<BomManagement />} />

        {/* 주문관리 */}
        <Route path="order/sales-order" element={<ClientOrderManagement orderType="수주" />} />
        <Route path="order/purchase-order" element={<ClientOrderManagement orderType="구매발주" />} />
        <Route path="order/outsource-order" element={<ClientOrderManagement orderType="외주발주" />} />
        <Route path="order/:orderId/items" element={<ItemOrderManagement />} />

        {/* 재고관리 */}
        <Route path="inventory/delivery" element={<OrderFulfillment type="납품" />} />
        <Route path="inventory/purchase-receive" element={<OrderFulfillment type="구매입고" />} />
        <Route path="inventory/outsource-receive" element={<OrderFulfillment type="외주입고" />} />
        <Route path="inventory/sales" element={<Sales />} />
        <Route path="inventory/work-report" element={<WorkReport />} />
        <Route path="inventory/outsource-shipment" element={<OutsourceShipment />} />

        {/* 통계 */}
        <Route path="statistics/trade" element={<TradeStatistics />} />
        <Route path="statistics/inventory" element={<InventoryStatistics />} />
        <Route path="statistics/profit" element={<ProfitStatistics />} />
      </Route>
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  )
}

export default App
