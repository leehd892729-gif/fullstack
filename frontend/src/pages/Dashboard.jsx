export default function Dashboard() {
  return (
    <div>
      <h1 className="text-3xl font-bold mb-6">대시보드</h1>
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        <div className="bg-white p-6 rounded-lg shadow">
          <h2 className="text-xl font-semibold mb-2">시스템관리</h2>
          <p className="text-gray-600">기준정보를 관리합니다</p>
        </div>
        <div className="bg-white p-6 rounded-lg shadow">
          <h2 className="text-xl font-semibold mb-2">주문관리</h2>
          <p className="text-gray-600">수주 및 발주를 관리합니다</p>
        </div>
        <div className="bg-white p-6 rounded-lg shadow">
          <h2 className="text-xl font-semibold mb-2">재고관리</h2>
          <p className="text-gray-600">입출고를 관리합니다</p>
        </div>
        <div className="bg-white p-6 rounded-lg shadow">
          <h2 className="text-xl font-semibold mb-2">통계</h2>
          <p className="text-gray-600">각종 통계를 확인합니다</p>
        </div>
      </div>
    </div>
  )
}
