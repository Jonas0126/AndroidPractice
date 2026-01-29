# XML 說明（中文筆記）

這份文件用來替代 XML 內的註解，避免在編輯器出現紅字。

## 版面檔案用途

- `app/src/main/res/layout/activity_main.xml`
  - 主畫面：上方 `TabLayout`，下方 `ViewPager2`。
- `app/src/main/res/layout/fragment_blank1.xml`
  - Tab A：顯示模擬座標、時間、狀態與開始/暫停按鈕。
- `app/src/main/res/layout/fragment_blank2.xml`
  - Tab B 容器：只放一個 `FrameLayout`，用來承載 `GridFragment`/`DetailFragment`。
- `app/src/main/res/layout/fragment_grid.xml`
  - Tab B 的格子列表頁：只有一個 `RecyclerView`。
- `app/src/main/res/layout/item_grid_tile.xml`
  - 單一格子的卡片樣式（RecyclerView 每個 item 用它）。
- `app/src/main/res/layout/fragment_detail.xml`
  - 詳情頁：返回按鈕 + 大卡片內容。

## 常用屬性速查（重點版）

### 通用 View 屬性
- `android:id`：給程式碼 `findViewById` 或 `FragmentTransaction` 使用。
- `android:layout_width` / `android:layout_height`
  - `match_parent`：填滿父容器
  - `wrap_content`：依內容決定大小
  - `0dp`：搭配 `ConstraintLayout` 由約束決定大小
- `android:padding` / `android:paddingStart` / `android:paddingTop`：內距
- `android:layout_margin` / `android:layout_marginTop`：外距
- `android:background`：背景顏色或 drawable
- `android:visibility`：`visible` / `invisible` / `gone`

### TextView 常用
- `android:text`：顯示文字
- `android:textSize`：文字大小（sp）
- `android:textColor`：文字顏色
- `android:textStyle`：`bold` / `italic`
- `android:gravity`：文字在 TextView 內的對齊方式（center, start, end）
- `android:maxLines`：最大行數
- `android:ellipsize`：超出顯示 `end` / `middle` / `marquee`

### Button 常用
- `android:text`：按鈕文字
- `android:textColor`：文字顏色
- `android:background`：背景（可自訂形狀）
- `android:padding`：內距

### RecyclerView 常用
- `android:clipToPadding`：是否剪裁到 padding 區域
- `android:padding`：內距
- `android:overScrollMode`：`never`/`always`/`ifContentScrolls`
- `android:scrollbars`：`vertical`/`horizontal`/`none`

### LinearLayout 常用
- `android:orientation`：`vertical` / `horizontal`
- `android:gravity`：內容對齊
- `android:layout_weight`：分配剩餘空間（只在 LinearLayout 子元件使用）

### ConstraintLayout 常用（搭配 0dp）
- `app:layout_constraintStart_toStartOf`
- `app:layout_constraintEnd_toEndOf`
- `app:layout_constraintTop_toTopOf`
- `app:layout_constraintBottom_toBottomOf`

### FrameLayout 常用
- 多用於「容器」或「疊在一起」的簡單布局
- 子元件可用 `android:layout_gravity` 控制位置

### MaterialCardView 常用
- `app:cardCornerRadius`：圓角
- `app:cardElevation`：陰影高度
- `app:strokeColor` / `app:strokeWidth`：外框線
- `app:cardBackgroundColor`：背景色

### ViewPager2 常用
- `android:orientation`：`horizontal` / `vertical`

### TabLayout 常用
- `app:tabMode`：`fixed` / `scrollable`
- `app:tabIndicatorColor`：底線顏色
- `app:tabTextColor` / `app:tabSelectedTextColor`：文字顏色
