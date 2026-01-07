-- Request 3: Test Data Preparation

-- 1. Partners (23+ entries)
-- Sales Partners (Customers) - 10
INSERT INTO partner (partner_name, representative_name, address, is_order_partner, is_purchase_partner, is_outsourcing_partner, responsible_person, contact, deleted) VALUES 
('Hyundai Mobis', 'Chung Eui-sun', 'Seoul, Korea', 1, 0, 0, 'Kim Manager', '010-1111-2222', 0),
('Kia Motors', 'Song Ho-sung', 'Seoul, Korea', 1, 0, 0, 'Lee Director', '010-3333-4444', 0),
('Hyundai WIA', 'Jung Jae-wook', 'Changwon, Korea', 1, 0, 0, 'Park Chief', '010-5555-6666', 0),
('Mando Corp', 'Cho Seong-hyeon', 'Pyeongtaek, Korea', 1, 0, 0, 'Choi Staff', '010-7777-8888', 0),
('Hyundai Glovis', 'Lee Kyu-bok', 'Seoul, Korea', 1, 0, 0, 'Jung Assistant', '010-9999-0000', 0),
('ZF Korea', 'Kim Yeon-ho', 'Incheon, Korea', 1, 0, 0, 'Kang Lead', '010-1212-3434', 0),
('SL Corp', 'Lee Sung-yeop', 'Daegu, Korea', 1, 0, 0, 'Yoon Senior', '010-5656-7878', 0),
('Denso Korea', 'Kim Kyung-seop', 'Changwon, Korea', 1, 0, 0, 'Jang Junior', '010-9090-1212', 0),
('Hanon Systems', 'Nerdal C', 'Daejeon, Korea', 1, 0, 0, 'Lim Rep', '010-3434-5656', 0),
('Seoyon E-Hwa', 'Yoo Yang-seok', 'Anyang, Korea', 1, 0, 0, 'Han Manager', '010-7878-9090', 0);

-- Purchase Partners (Suppliers) - 10
INSERT INTO partner (partner_name, representative_name, address, is_order_partner, is_purchase_partner, is_outsourcing_partner, responsible_person, contact, deleted) VALUES 
('POSCO', 'Choi Jeong-woo', 'Pohang, Korea', 0, 1, 0, 'Oh Supplier', '010-1122-3344', 0),
('Hyundai Steel', 'Ahn Tong-il', 'Incheon, Korea', 0, 1, 0, 'Seo Supplier', '010-5566-7788', 0),
('Dongkuk Steel', 'Jang Se-wook', 'Seoul, Korea', 0, 1, 0, 'Nam Supplier', '010-9900-1122', 0),
('Seah Steel', 'Lee Hwi-ryeong', 'Seoul, Korea', 0, 1, 0, 'Buk Supplier', '010-3344-5566', 0),
('Korea Bolt', 'Kim Bolt', 'Busan, Korea', 0, 1, 0, 'Bolt Man', '010-7788-9900', 0),
('3M Korea', 'Amit Laroya', 'Seoul, Korea', 0, 1, 0, 'Adhesive Rep', '010-1234-5678', 0),
('LG Chem', 'Shin Hak-cheol', 'Seoul, Korea', 0, 1, 0, 'Plastic Rep', '010-8765-4321', 0),
('SK Innovation', 'Kim Jun', 'Seoul, Korea', 0, 1, 0, 'Oil Rep', '010-1357-2468', 0),
('Hankook Tire', 'Lee Soo-il', 'Seongnam, Korea', 0, 1, 0, 'Rubber Rep', '010-2468-1357', 0),
('Kumho Petrochem', 'Park Chan-koo', 'Seoul, Korea', 0, 1, 0, 'Chemical Rep', '010-3690-2580', 0);

-- Outsourcing Partners - 3
INSERT INTO partner (partner_name, representative_name, address, is_order_partner, is_purchase_partner, is_outsourcing_partner, responsible_person, contact, deleted) VALUES 
('Daeseung Plating', 'Park Plating', 'Ansan, Korea', 0, 0, 1, 'Gold Finger', '010-1111-1111', 0),
('Alpha Heat Treat', 'Kim Heat', 'Siheung, Korea', 0, 0, 1, 'Hot Stuff', '010-2222-2222', 0),
('Beta Coating', 'Lee Coat', 'Hwaseong, Korea', 0, 0, 1, 'Paint Master', '010-3333-3333', 0);


-- 2. Items (50+ entries)
-- Raw Materials (5)
INSERT INTO item (item_name, unit, specification, order_quantity_interval, is_sell_item, is_purchase_item, is_factory_item, is_outsourcing_item, is_raw_material, order_unit_price, purchase_unit_price, outsourcing_unit_price, safe_stock_quantity, deleted) VALUES
('Cold Rolled Steel Coil 1.2t', 'kg', '1.2mm x 1219mm', 1000, 0, 1, 0, 0, 1, 0, 1200, 0, 5000, 0),
('Aluminum Bar 50mm', 'm', 'Dia 50mm', 100, 0, 1, 0, 0, 1, 0, 5000, 0, 200, 0),
('Plastic Resin ABS', 'kg', 'Granule', 500, 0, 1, 0, 0, 1, 0, 3000, 0, 1000, 0),
('Steel Sheet 2.0t', 'sheet', '2.0mm x 4x8', 50, 0, 1, 0, 0, 1, 0, 45000, 0, 100, 0),
('Copper Wire 2mm', 'm', 'Dia 2mm', 1000, 0, 1, 0, 0, 1, 0, 800, 0, 5000, 0);

-- Main Finished Goods (Sell Items) (5) - Created from Factory
INSERT INTO item (item_name, unit, specification, order_quantity_interval, is_sell_item, is_purchase_item, is_factory_item, is_outsourcing_item, is_raw_material, order_unit_price, purchase_unit_price, outsourcing_unit_price, safe_stock_quantity, deleted) VALUES
('Complete Door Assembly LH', 'ea', 'Model A', 10, 1, 0, 1, 0, 0, 250000, 0, 0, 50, 0),
('Seat Assembly Set', 'set', 'Premium Leather', 5, 1, 0, 1, 0, 0, 800000, 0, 0, 20, 0),
('Pedal Box Assembly', 'ea', 'Manual Type', 20, 1, 0, 1, 0, 0, 150000, 0, 0, 100, 0),
('Steering System Module', 'ea', 'EPS Type', 10, 1, 0, 1, 0, 0, 450000, 0, 0, 30, 0),
('Exhaust System Complete', 'ea', 'Dual Pipe', 10, 1, 0, 1, 0, 0, 300000, 0, 0, 40, 0);

-- Purchased Parts (Consumables) (5)
INSERT INTO item (item_name, unit, specification, order_quantity_interval, is_sell_item, is_purchase_item, is_factory_item, is_outsourcing_item, is_raw_material, order_unit_price, purchase_unit_price, outsourcing_unit_price, safe_stock_quantity, deleted) VALUES
('Bolt M6', 'ea', 'M6 x 20mm', 1000, 0, 1, 0, 0, 0, 0, 50, 0, 10000, 0),
('Nut M6', 'ea', 'M6 Hex', 1000, 0, 1, 0, 0, 0, 0, 30, 0, 10000, 0),
('Washer M6', 'ea', 'M6 Flat', 2000, 0, 1, 0, 0, 0, 0, 10, 0, 20000, 0),
('Screw 4mm', 'ea', '4mm x 15mm', 1000, 0, 1, 0, 0, 0, 0, 20, 0, 5000, 0),
('Rubber O-Ring', 'ea', '10mm ID', 500, 0, 1, 0, 0, 0, 0, 100, 0, 2000, 0);

-- Factory Items (In-House / Internal Process Parts) (30)
INSERT INTO item (item_name, unit, specification, order_quantity_interval, is_sell_item, is_purchase_item, is_factory_item, is_outsourcing_item, is_raw_material, order_unit_price, purchase_unit_price, outsourcing_unit_price, safe_stock_quantity, deleted) VALUES
('Front Door Panel', 'ea', 'Stamped Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 100, 0),
('Rear Door Panel', 'ea', 'Stamped Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 100, 0),
('Bumper Bracket', 'ea', 'Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 200, 0),
('Seat Frame A', 'ea', 'Upper', 0, 0, 0, 1, 0, 0, 0, 0, 0, 150, 0),
('Seat Frame B', 'ea', 'Lower', 0, 0, 0, 1, 0, 0, 0, 0, 0, 150, 0),
('Engine Mount Bracket', 'ea', 'Cast Iron', 0, 0, 0, 1, 0, 0, 0, 0, 0, 100, 0),
('Brake Pedal Arm', 'ea', 'Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 300, 0),
('Clutch Pedal Arm', 'ea', 'Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 200, 0),
('Gear Box Case', 'ea', 'Aluminum', 0, 0, 0, 1, 0, 0, 0, 0, 0, 50, 0),
('Oil Pan', 'ea', 'Stamped', 0, 0, 0, 1, 0, 0, 0, 0, 0, 80, 0),
('Exhaust Pipe A', 'ea', 'Front Section', 0, 0, 0, 1, 0, 0, 0, 0, 0, 80, 0),
('Exhaust Pipe B', 'ea', 'Rear Section', 0, 0, 0, 1, 0, 0, 0, 0, 0, 80, 0),
('Dashboard Frame', 'ea', 'Plastic/Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 40, 0),
('Steering Column Lower', 'ea', 'Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 100, 0),
('Steering Column Upper', 'ea', 'Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 100, 0),
('Wheel Rim 15inch', 'ea', 'Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 200, 0),
('Wheel Rim 16inch', 'ea', 'Aluminum', 0, 0, 0, 1, 0, 0, 0, 0, 0, 150, 0),
('Chassis Crossmember', 'ea', 'Welded', 0, 0, 0, 1, 0, 0, 0, 0, 0, 30, 0),
('Suspension Arm Lower', 'ea', 'Forged', 0, 0, 0, 1, 0, 0, 0, 0, 0, 100, 0),
('Suspension Arm Upper', 'ea', 'Forged', 0, 0, 0, 1, 0, 0, 0, 0, 0, 100, 0),
('Door Hinge A', 'ea', 'Upper', 0, 0, 0, 1, 0, 0, 0, 0, 0, 500, 0),
('Door Hinge B', 'ea', 'Lower', 0, 0, 0, 1, 0, 0, 0, 0, 0, 500, 0),
('Hood Stay', 'ea', 'Rod', 0, 0, 0, 1, 0, 0, 0, 0, 0, 200, 0),
('Trunk Lid Stay', 'ea', 'Rod', 0, 0, 0, 1, 0, 0, 0, 0, 0, 200, 0),
('Radiator Support', 'ea', 'Plastic/Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 60, 0),
('Fuel Tank', 'ea', 'Plastic', 0, 0, 0, 1, 0, 0, 0, 0, 0, 40, 0),
('Wiper Linkage', 'ea', 'Assembly', 0, 0, 0, 1, 0, 0, 0, 0, 0, 100, 0),
('Air Filter Housing', 'ea', 'Plastic', 0, 0, 0, 1, 0, 0, 0, 0, 0, 100, 0),
('Battery Tray', 'ea', 'Steel', 0, 0, 0, 1, 0, 0, 0, 0, 0, 150, 0),
('Window Regulator', 'ea', 'Mechanism', 0, 0, 0, 1, 0, 0, 0, 0, 0, 80, 0);

-- Outsourcing Items (Result of Outsourcing Process) (5)
INSERT INTO item (item_name, unit, specification, order_quantity_interval, is_sell_item, is_purchase_item, is_factory_item, is_outsourcing_item, is_raw_material, order_unit_price, purchase_unit_price, outsourcing_unit_price, safe_stock_quantity, deleted) VALUES
('Plated Door Handle', 'ea', 'Chrome', 0, 0, 0, 0, 1, 0, 0, 0, 500, 200, 0),
('Heat Treated Gear', 'ea', 'HRC 60', 0, 0, 0, 0, 1, 0, 0, 0, 300, 200, 0),
('Coated Spring', 'ea', 'Powder Coat', 0, 0, 0, 0, 1, 0, 0, 0, 100, 1000, 0),
('Painted Bumper', 'ea', 'Color Match', 0, 0, 0, 0, 1, 0, 0, 0, 5000, 50, 0),
('Anodized Aluminum Frame', 'ea', 'Black', 0, 0, 0, 0, 1, 0, 0, 0, 2000, 100, 0);


-- 3. Workers (13+ entries)
-- Admin
INSERT INTO worker (is_worker, is_user, user_name, login_name, password, role, deleted) VALUES
(0, 1, 'Administrator', 'admin', 'admin1234', 'ADMIN', 0);

-- Users (2)
INSERT INTO worker (is_worker, is_user, user_name, login_name, password, role, deleted) VALUES
(0, 1, 'Ms. Kim (Office)', 'user1', 'user1234', 'USER', 0),
(0, 1, 'Mr. Lee (Sales)', 'user2', 'user1234', 'USER', 0);

-- Workers (10) - Field workers, also users for mobile app
INSERT INTO worker (is_worker, is_user, user_name, login_name, password, role, deleted) VALUES
(1, 1, 'Worker Park', 'worker1', '1234', 'USER', 0),
(1, 1, 'Worker Choi', 'worker2', '1234', 'USER', 0),
(1, 1, 'Worker Jung', 'worker3', '1234', 'USER', 0),
(1, 1, 'Worker Kang', 'worker4', '1234', 'USER', 0),
(1, 1, 'Worker Yoon', 'worker5', '1234', 'USER', 0),
(1, 1, 'Worker Jang', 'worker6', '1234', 'USER', 0),
(1, 1, 'Worker Lim', 'worker7', '1234', 'USER', 0),
(1, 1, 'Worker Han', 'worker8', '1234', 'USER', 0),
(1, 1, 'Worker Oh', 'worker9', '1234', 'USER', 0),
(1, 1, 'Worker Seo', 'worker10', '1234', 'USER', 0);


-- 4. State Data - Warehouse (Initial Setup)
-- Factory Warehouses for ALL Items
INSERT INTO warehouse (item_id, is_factory_warehouse, current_quantity)
SELECT id, 1, safe_stock_quantity + 100
FROM item;

-- Outsourcing Warehouses (For Raw Materials used in Outsourcing)
-- We will insert these based on the logic that they are used in Outsourcing BOMs, 
-- but since we are inserting data manually, we define which Raw Materials go to Outsourcers here.
-- Items: 'Cold Rolled Steel Coil 1.2t', 'Aluminum Bar 50mm', 'Plastic Resin ABS', 'Steel Sheet 2.0t', 'Copper Wire 2mm'
INSERT INTO warehouse (item_id, is_factory_warehouse, current_quantity)
SELECT id, 0, 1000
FROM item
WHERE item_name IN (
    'Cold Rolled Steel Coil 1.2t', 
    'Aluminum Bar 50mm', 
    'Plastic Resin ABS', 
    'Steel Sheet 2.0t', 
    'Copper Wire 2mm'
);


-- 5. State Data - ItemComposition (BOM)
-- Schema: Outsourcing Item (Parent) <- Raw Material (Child)

-- 1. 'Plated Door Handle' (Outsourcing) <- 'Steel Sheet 2.0t' (Raw)
-- Assuming 1 Sheet produces 10 Handles (just an example ratio), and 100% material usage (ratio 1.0)
INSERT INTO item_composition (parent_item_id, child_item_id, child_quantity, parent_quantity, parent_ratio) VALUES
((SELECT id FROM item WHERE item_name='Plated Door Handle'), (SELECT id FROM item WHERE item_name='Steel Sheet 2.0t'), 1, 10, 1.0);

-- 2. 'Heat Treated Gear' (Outsourcing) <- 'Cold Rolled Steel Coil 1.2t' (Raw)
INSERT INTO item_composition (parent_item_id, child_item_id, child_quantity, parent_quantity, parent_ratio) VALUES
((SELECT id FROM item WHERE item_name='Heat Treated Gear'), (SELECT id FROM item WHERE item_name='Cold Rolled Steel Coil 1.2t'), 2, 1, 1.0);

-- 3. 'Coated Spring' (Outsourcing) <- 'Copper Wire 2mm' (Raw)
INSERT INTO item_composition (parent_item_id, child_item_id, child_quantity, parent_quantity, parent_ratio) VALUES
((SELECT id FROM item WHERE item_name='Coated Spring'), (SELECT id FROM item WHERE item_name='Copper Wire 2mm'), 5, 1, 1.0);

-- 4. 'Painted Bumper' (Outsourcing) <- 'Plastic Resin ABS' (Raw)
INSERT INTO item_composition (parent_item_id, child_item_id, child_quantity, parent_quantity, parent_ratio) VALUES
((SELECT id FROM item WHERE item_name='Painted Bumper'), (SELECT id FROM item WHERE item_name='Plastic Resin ABS'), 3, 1, 1.0);

-- 5. 'Anodized Aluminum Frame' (Outsourcing) <- 'Aluminum Bar 50mm' (Raw)
INSERT INTO item_composition (parent_item_id, child_item_id, child_quantity, parent_quantity, parent_ratio) VALUES
((SELECT id FROM item WHERE item_name='Anodized Aluminum Frame'), (SELECT id FROM item WHERE item_name='Aluminum Bar 50mm'), 2, 1, 1.0);

-- Additional Normal BOM (Factory Item <- Factory/Purchase Item)
-- 'Complete Door Assembly LH' (Factory) <- 'Plated Door Handle' (Outsourcing) + 'Bolt M6' (Purchase)
INSERT INTO item_composition (parent_item_id, child_item_id, child_quantity, parent_quantity, parent_ratio) VALUES
((SELECT id FROM item WHERE item_name='Complete Door Assembly LH'), (SELECT id FROM item WHERE item_name='Plated Door Handle'), 1, 1, 1.0),
((SELECT id FROM item WHERE item_name='Complete Door Assembly LH'), (SELECT id FROM item WHERE item_name='Bolt M6'), 4, 1, 1.0);

