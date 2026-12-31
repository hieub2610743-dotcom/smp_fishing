# SMP Fishing v2.0.0 — Fabric 1.20.1

## Lưu ý trước khi chơi
- Mặc định chỉ người có tag `smp_fisher` được chơi minigame (người khác bị thu phao khi cá cắn). Cấp tag: `/tag <người chơi> add smp_fisher`, hoặc đặt `requireFisherTag` thành `false` trong cấu hình.

## Nội dung mới
- 40 loài (7 boss T5), 12 cần mới + cần vanilla (bậc 1), 15 mồi, theo FISHING.xlsx.
- Cầm mồi ở tay còn lại khi câu. Mồi boss: 30% (Vạn Vương 60%), pity lần thứ 30.
- Cá nặng hơn tải trọng cần sẽ làm đứt dây ngay.
- Skill boss mới: Luân Hồi, Tinh Hà.
- Cấu hình nằm ở `config/smp_fishing_v2.json` (file cũ không còn dùng). Giá là đồng/kg (`pricesPerKg`).

## 4. Tương thích với `smp_market`
Mỗi con cá câu lên được gắn đồng thời:
- NBT root: `SmpForgeQuality` (`DEFECT` / `STANDARD` / `FINE` / `LEGENDARY`) & `quality` (`defect` / `standard` / `fine` / `legendary`), kèm `WeightKg`, `LengthCm`, `FishSpecies`, `FishTier`, `BossFish`.
- Dòng `display.Lore` tương thích bộ lọc của `ForgeQualityDetector`.

## 5. Lệnh `/smpfishing`
- `/smpfishing info` — Xem tỉ lệ hiệu dụng, giới hạn trần và trạng thái mồi giả / mất cá GĐ1.
- `/smpfishing rates` — Xem biome, độ may mắn, nước mở và danh sách loài cá đủ điều kiện tại vị trí đứng.
- `/smpfishing test <1..5> [ai]` *(OP 2)* — Chạy thử minigame theo Tier (tùy chọn ép AI).
- `/smpfishing testboss <species_id> [ai]` *(OP 2)* — Gọi thẳng Boss `32×32` để test (tùy chọn ép AI).
- `/smpfishing give <species_id|tangled_line> [defect|standard|fine|legendary]` *(OP 2)* — Trao cá mẫu.
- `/smpfishing reload` *(OP 2)* — Tải lại `config/smp_fishing_v2.json` và đồng bộ lại giá tham khảo cho toàn bộ người chơi đang online.

## 6. Build file `.jar` bằng GitHub Actions
1. Giải nén zip và đẩy toàn bộ nội dung trong thư mục `smp-fishing-fabric-1.20.1/` lên GitHub repo (giữ nguyên thư mục ẩn `.github/workflows/build.yml`; nếu upload web bị mất `.github`, tạo `.github/workflows/build.yml` và dán từ `smp-fishing-build.yml`).
2. Vào tab **Actions** → chạy workflow **Build SMP Fishing Mod (.jar)** → tải Artifact **`smp-fishing-1.20.1-jar`**.
3. Thả `smp-fishing-2.0.0.jar` cùng `fabric-api` (và tùy chọn `smp-market-1.0.0.jar`) vào thư mục `mods/` của cả server và client (MC 1.20.1).
