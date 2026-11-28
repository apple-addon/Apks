package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class G extends android.widget.ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Rect f68674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f68675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q.G.d f68680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68681h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f68682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f68683k;
    public B2.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public q.G.f f68684x;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(android.view.View r0, float r1, float r2) {
                r0.drawableHotspotChanged(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.lang.reflect.Method f68685a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.lang.reflect.Method f68686b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.reflect.Method f68687c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final boolean f68688d = false;

        static {
                java.lang.Class<android.widget.AdapterView> r0 = android.widget.AdapterView.class
                java.lang.Class<android.widget.AbsListView> r1 = android.widget.AbsListView.class
                java.lang.String r2 = "positionSelector"
                java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L3d
                java.lang.Class<android.view.View> r4 = android.view.View.class
                java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch: java.lang.NoSuchMethodException -> L3d
                java.lang.Class r6 = java.lang.Float.TYPE     // Catch: java.lang.NoSuchMethodException -> L3d
                java.lang.Class[] r4 = new java.lang.Class[]{r3, r4, r5, r6, r6}     // Catch: java.lang.NoSuchMethodException -> L3d
                java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r4)     // Catch: java.lang.NoSuchMethodException -> L3d
                q.G.b.f68685a = r1     // Catch: java.lang.NoSuchMethodException -> L3d
                r2 = 1
                r1.setAccessible(r2)     // Catch: java.lang.NoSuchMethodException -> L3d
                java.lang.String r1 = "setSelectedPositionInt"
                java.lang.Class[] r4 = new java.lang.Class[]{r3}     // Catch: java.lang.NoSuchMethodException -> L3d
                java.lang.reflect.Method r1 = r0.getDeclaredMethod(r1, r4)     // Catch: java.lang.NoSuchMethodException -> L3d
                q.G.b.f68686b = r1     // Catch: java.lang.NoSuchMethodException -> L3d
                r1.setAccessible(r2)     // Catch: java.lang.NoSuchMethodException -> L3d
                java.lang.String r1 = "setNextSelectedPositionInt"
                java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.NoSuchMethodException -> L3d
                java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r3)     // Catch: java.lang.NoSuchMethodException -> L3d
                q.G.b.f68687c = r0     // Catch: java.lang.NoSuchMethodException -> L3d
                r0.setAccessible(r2)     // Catch: java.lang.NoSuchMethodException -> L3d
                q.G.b.f68688d = r2     // Catch: java.lang.NoSuchMethodException -> L3d
                return
            L3d:
                r0 = move-exception
                r0.printStackTrace()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static boolean a(android.widget.AbsListView r0) {
                boolean r0 = r0.isSelectedChildViewEnabled()
                return r0
        }

        public static void b(android.widget.AbsListView r0, boolean r1) {
                r0.setSelectedChildViewEnabled(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends p250m.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f68689b;

        @Override // p250m.a, android.graphics.drawable.Drawable
        public final void draw(android.graphics.Canvas r2) {
                r1 = this;
                boolean r0 = r1.f68689b
                if (r0 == 0) goto L7
                super.draw(r2)
            L7:
                return
        }

        @Override // p250m.a, android.graphics.drawable.Drawable
        public final void setHotspot(float r2, float r3) {
                r1 = this;
                boolean r0 = r1.f68689b
                if (r0 == 0) goto L7
                super.setHotspot(r2, r3)
            L7:
                return
        }

        @Override // p250m.a, android.graphics.drawable.Drawable
        public final void setHotspotBounds(int r2, int r3, int r4, int r5) {
                r1 = this;
                boolean r0 = r1.f68689b
                if (r0 == 0) goto L7
                super.setHotspotBounds(r2, r3, r4, r5)
            L7:
                return
        }

        @Override // android.graphics.drawable.Drawable
        public final boolean setState(int[] r2) {
                r1 = this;
                boolean r0 = r1.f68689b
                if (r0 == 0) goto Lb
                android.graphics.drawable.Drawable r1 = r1.f64606a
                boolean r1 = r1.setState(r2)
                return r1
            Lb:
                r1 = 0
                return r1
        }

        @Override // p250m.a, android.graphics.drawable.Drawable
        public final boolean setVisible(boolean r2, boolean r3) {
                r1 = this;
                boolean r0 = r1.f68689b
                if (r0 == 0) goto L9
                boolean r1 = super.setVisible(r2, r3)
                return r1
            L9:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.lang.reflect.Field f68690a = null;

        static {
                r0 = 0
                java.lang.Class<android.widget.AbsListView> r1 = android.widget.AbsListView.class
                java.lang.String r2 = "mIsChildViewEnabled"
                java.lang.reflect.Field r0 = r1.getDeclaredField(r2)     // Catch: java.lang.NoSuchFieldException -> Le
                r1 = 1
                r0.setAccessible(r1)     // Catch: java.lang.NoSuchFieldException -> Le
                goto L12
            Le:
                r1 = move-exception
                r1.printStackTrace()
            L12:
                q.G.e.f68690a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.G f68691a;

        public f(p330q.G r1) {
                r0 = this;
                r0.<init>()
                r0.f68691a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                r0 = 0
                q.G r1 = r1.f68691a
                r1.f68684x = r0
                r1.drawableStateChanged()
                return
        }
    }

    public G(android.content.Context r3, boolean r4) {
            r2 = this;
            r0 = 0
            r1 = 2130969100(0x7f04020c, float:1.7546872E38)
            r2.<init>(r3, r0, r1)
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r2.f68674a = r3
            r3 = 0
            r2.f68675b = r3
            r2.f68676c = r3
            r2.f68677d = r3
            r2.f68678e = r3
            r2.f68682j = r4
            r2.setCacheColorHint(r3)
            return
    }

    private void setSelectorEnabled(boolean r1) {
            r0 = this;
            q.G$d r0 = r0.f68680g
            if (r0 == 0) goto L6
            r0.f68689b = r1
        L6:
            return
    }

    public final int a(int r12, int r13) {
            r11 = this;
            int r0 = r11.getListPaddingTop()
            int r1 = r11.getListPaddingBottom()
            int r2 = r11.getDividerHeight()
            android.graphics.drawable.Drawable r3 = r11.getDivider()
            android.widget.ListAdapter r4 = r11.getAdapter()
            if (r4 != 0) goto L18
            int r0 = r0 + r1
            return r0
        L18:
            int r0 = r0 + r1
            r1 = 0
            if (r2 <= 0) goto L1f
            if (r3 == 0) goto L1f
            goto L20
        L1f:
            r2 = r1
        L20:
            int r3 = r4.getCount()
            r5 = 0
            r6 = r1
            r7 = r6
            r8 = r5
        L28:
            if (r6 >= r3) goto L66
            int r9 = r4.getItemViewType(r6)
            if (r9 == r7) goto L32
            r8 = r5
            r7 = r9
        L32:
            android.view.View r8 = r4.getView(r6, r8, r11)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            if (r9 != 0) goto L43
            android.view.ViewGroup$LayoutParams r9 = r11.generateDefaultLayoutParams()
            r8.setLayoutParams(r9)
        L43:
            int r9 = r9.height
            if (r9 <= 0) goto L4e
            r10 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r10)
            goto L52
        L4e:
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
        L52:
            r8.measure(r12, r9)
            r8.forceLayout()
            if (r6 <= 0) goto L5b
            int r0 = r0 + r2
        L5b:
            int r9 = r8.getMeasuredHeight()
            int r0 = r0 + r9
            if (r0 < r13) goto L63
            return r13
        L63:
            int r6 = r6 + 1
            goto L28
        L66:
            return r0
    }

    public final boolean b(android.view.MotionEvent r18, int r19) {
            r17 = this;
            r1 = r17
            r2 = r18
            int r3 = r2.getActionMasked()
            r4 = 1
            r5 = 0
            if (r3 == r4) goto L1a
            r0 = 2
            if (r3 == r0) goto L18
            r0 = 3
            if (r3 == r0) goto L15
            r0 = r4
            goto L145
        L15:
            r0 = r5
            goto L145
        L18:
            r0 = r4
            goto L1b
        L1a:
            r0 = r5
        L1b:
            int r6 = r18.findPointerIndex(r19)
            if (r6 >= 0) goto L22
            goto L15
        L22:
            float r7 = r2.getX(r6)
            int r7 = (int) r7
            float r6 = r2.getY(r6)
            int r6 = (int) r6
            int r8 = r1.pointToPosition(r7, r6)
            r9 = -1
            if (r8 != r9) goto L36
            r5 = r4
            goto L145
        L36:
            int r0 = r1.getFirstVisiblePosition()
            int r0 = r8 - r0
            android.view.View r10 = r1.getChildAt(r0)
            float r7 = (float) r7
            float r6 = (float) r6
            r1.f68683k = r4
            int r0 = android.os.Build.VERSION.SDK_INT
            q.G.a.a(r1, r7, r6)
            boolean r11 = r1.isPressed()
            if (r11 != 0) goto L52
            r1.setPressed(r4)
        L52:
            r1.layoutChildren()
            int r11 = r1.f68679f
            if (r11 == r9) goto L6f
            int r12 = r1.getFirstVisiblePosition()
            int r11 = r11 - r12
            android.view.View r11 = r1.getChildAt(r11)
            if (r11 == 0) goto L6f
            if (r11 == r10) goto L6f
            boolean r12 = r11.isPressed()
            if (r12 == 0) goto L6f
            r11.setPressed(r5)
        L6f:
            r1.f68679f = r8
            int r11 = r10.getLeft()
            float r11 = (float) r11
            float r11 = r7 - r11
            int r12 = r10.getTop()
            float r12 = (float) r12
            float r12 = r6 - r12
            q.G.a.a(r10, r11, r12)
            boolean r11 = r10.isPressed()
            if (r11 != 0) goto L8b
            r10.setPressed(r4)
        L8b:
            android.graphics.drawable.Drawable r11 = r1.getSelector()
            if (r11 == 0) goto L95
            if (r8 == r9) goto L95
            r12 = r4
            goto L96
        L95:
            r12 = r5
        L96:
            if (r12 == 0) goto L9b
            r11.setVisible(r5, r5)
        L9b:
            int r13 = r10.getLeft()
            int r14 = r10.getTop()
            int r15 = r10.getRight()
            r16 = r4
            int r4 = r10.getBottom()
            android.graphics.Rect r5 = r1.f68674a
            r5.set(r13, r14, r15, r4)
            int r4 = r5.left
            int r13 = r1.f68675b
            int r4 = r4 - r13
            r5.left = r4
            int r4 = r5.top
            int r13 = r1.f68676c
            int r4 = r4 - r13
            r5.top = r4
            int r4 = r5.right
            int r13 = r1.f68677d
            int r4 = r4 + r13
            r5.right = r4
            int r4 = r5.bottom
            int r13 = r1.f68678e
            int r4 = r4 + r13
            r5.bottom = r4
            r4 = 33
            if (r0 < r4) goto Ld7
            boolean r0 = q.G.c.a(r1)
            goto Le5
        Ld7:
            java.lang.reflect.Field r0 = q.G.e.f68690a
            if (r0 == 0) goto Le4
            boolean r0 = r0.getBoolean(r1)     // Catch: java.lang.IllegalAccessException -> Le0
            goto Le5
        Le0:
            r0 = move-exception
            r0.printStackTrace()
        Le4:
            r0 = 0
        Le5:
            boolean r13 = r10.isEnabled()
            if (r13 == r0) goto L10a
            r0 = r0 ^ 1
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 < r4) goto Lf5
            q.G.c.b(r1, r0)
            goto L105
        Lf5:
            java.lang.reflect.Field r4 = q.G.e.f68690a
            if (r4 == 0) goto L105
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.IllegalAccessException -> L101
            r4.set(r1, r0)     // Catch: java.lang.IllegalAccessException -> L101
            goto L105
        L101:
            r0 = move-exception
            r0.printStackTrace()
        L105:
            if (r8 == r9) goto L10a
            r1.refreshDrawableState()
        L10a:
            if (r12 == 0) goto L126
            float r0 = r5.exactCenterX()
            float r4 = r5.exactCenterY()
            int r5 = r1.getVisibility()
            if (r5 != 0) goto L11e
            r5 = r16
        L11c:
            r12 = 0
            goto L120
        L11e:
            r5 = 0
            goto L11c
        L120:
            r11.setVisible(r5, r12)
            r11.setHotspot(r0, r4)
        L126:
            android.graphics.drawable.Drawable r0 = r1.getSelector()
            if (r0 == 0) goto L131
            if (r8 == r9) goto L131
            r0.setHotspot(r7, r6)
        L131:
            r12 = 0
            r1.setSelectorEnabled(r12)
            r1.refreshDrawableState()
            r4 = r16
            if (r3 != r4) goto L143
            long r3 = r1.getItemIdAtPosition(r8)
            r1.performItemClick(r10, r8, r3)
        L143:
            r0 = 1
            r5 = 0
        L145:
            if (r0 == 0) goto L149
            if (r5 == 0) goto L162
        L149:
            r12 = 0
            r1.f68683k = r12
            r1.setPressed(r12)
            r1.drawableStateChanged()
            int r3 = r1.f68679f
            int r4 = r1.getFirstVisiblePosition()
            int r3 = r3 - r4
            android.view.View r3 = r1.getChildAt(r3)
            if (r3 == 0) goto L162
            r3.setPressed(r12)
        L162:
            if (r0 == 0) goto L17a
            B2.c r3 = r1.l
            if (r3 != 0) goto L16f
            B2.c r3 = new B2.c
            r3.<init>(r1)
            r1.l = r3
        L16f:
            B2.c r3 = r1.l
            boolean r4 = r3.f787M
            r4 = 1
            r3.f787M = r4
            r3.onTouch(r1, r2)
            goto L188
        L17a:
            B2.c r1 = r1.l
            if (r1 == 0) goto L188
            boolean r2 = r1.f787M
            if (r2 == 0) goto L185
            r1.d()
        L185:
            r12 = 0
            r1.f787M = r12
        L188:
            return r0
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r3) {
            r2 = this;
            android.graphics.Rect r0 = r2.f68674a
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L14
            android.graphics.drawable.Drawable r1 = r2.getSelector()
            if (r1 == 0) goto L14
            r1.setBounds(r0)
            r1.draw(r3)
        L14:
            super.dispatchDraw(r3)
            return
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
            r2 = this;
            q.G$f r0 = r2.f68684x
            if (r0 == 0) goto L5
            goto L23
        L5:
            super.drawableStateChanged()
            r0 = 1
            r2.setSelectorEnabled(r0)
            android.graphics.drawable.Drawable r0 = r2.getSelector()
            if (r0 == 0) goto L23
            boolean r1 = r2.f68683k
            if (r1 == 0) goto L23
            boolean r1 = r2.isPressed()
            if (r1 == 0) goto L23
            int[] r2 = r2.getDrawableState()
            r0.setState(r2)
        L23:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
            r1 = this;
            boolean r0 = r1.f68682j
            if (r0 != 0) goto Ld
            boolean r1 = super.hasFocus()
            if (r1 == 0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
            r1 = this;
            boolean r0 = r1.f68682j
            if (r0 != 0) goto Ld
            boolean r1 = super.hasWindowFocus()
            if (r1 == 0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    @Override // android.view.View
    public final boolean isFocused() {
            r1 = this;
            boolean r0 = r1.f68682j
            if (r0 != 0) goto Ld
            boolean r1 = super.isFocused()
            if (r1 == 0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
            r1 = this;
            boolean r0 = r1.f68682j
            if (r0 == 0) goto L8
            boolean r0 = r1.f68681h
            if (r0 != 0) goto Le
        L8:
            boolean r1 = super.isInTouchMode()
            if (r1 == 0) goto L10
        Le:
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            r0 = 0
            r1.f68684x = r0
            super.onDetachedFromWindow()
            return
    }

    @Override // android.view.View
    public boolean onHoverEvent(android.view.MotionEvent r8) {
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 10
            if (r0 != r1) goto L16
            q.G$f r1 = r7.f68684x
            if (r1 != 0) goto L16
            q.G$f r1 = new q.G$f
            r1.<init>(r7)
            r7.f68684x = r1
            r7.post(r1)
        L16:
            boolean r1 = super.onHoverEvent(r8)
            r2 = 9
            r3 = -1
            if (r0 == r2) goto L27
            r2 = 7
            if (r0 != r2) goto L23
            goto L27
        L23:
            r7.setSelection(r3)
            return r1
        L27:
            float r0 = r8.getX()
            int r0 = (int) r0
            float r8 = r8.getY()
            int r8 = (int) r8
            int r8 = r7.pointToPosition(r0, r8)
            if (r8 == r3) goto Lb5
            int r0 = r7.getSelectedItemPosition()
            if (r8 == r0) goto Lb5
            int r0 = r7.getFirstVisiblePosition()
            int r0 = r8 - r0
            android.view.View r0 = r7.getChildAt(r0)
            boolean r2 = r0.isEnabled()
            if (r2 == 0) goto L9e
            r7.requestFocus()
            boolean r2 = q.G.b.f68688d
            if (r2 == 0) goto L92
            java.lang.reflect.Method r2 = q.G.b.f68685a     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.Object[] r0 = new java.lang.Object[]{r4, r0, r5, r6, r3}     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            r2.invoke(r7, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.reflect.Method r0 = q.G.b.f68686b     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            r0.invoke(r7, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.reflect.Method r0 = q.G.b.f68687c     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            r0.invoke(r7, r8)     // Catch: java.lang.reflect.InvocationTargetException -> L86 java.lang.IllegalAccessException -> L88
            goto L9e
        L86:
            r8 = move-exception
            goto L8a
        L88:
            r8 = move-exception
            goto L8e
        L8a:
            r8.printStackTrace()
            goto L9e
        L8e:
            r8.printStackTrace()
            goto L9e
        L92:
            int r0 = r0.getTop()
            int r2 = r7.getTop()
            int r0 = r0 - r2
            r7.setSelectionFromTop(r8, r0)
        L9e:
            android.graphics.drawable.Drawable r8 = r7.getSelector()
            if (r8 == 0) goto Lb5
            boolean r0 = r7.f68683k
            if (r0 == 0) goto Lb5
            boolean r0 = r7.isPressed()
            if (r0 == 0) goto Lb5
            int[] r7 = r7.getDrawableState()
            r8.setState(r7)
        Lb5:
            return r1
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r4) {
            r3 = this;
            int r0 = r4.getAction()
            if (r0 == 0) goto L7
            goto L17
        L7:
            float r0 = r4.getX()
            int r0 = (int) r0
            float r1 = r4.getY()
            int r1 = (int) r1
            int r0 = r3.pointToPosition(r0, r1)
            r3.f68679f = r0
        L17:
            q.G$f r0 = r3.f68684x
            if (r0 == 0) goto L23
            q.G r1 = r0.f68691a
            r2 = 0
            r1.f68684x = r2
            r1.removeCallbacks(r0)
        L23:
            boolean r3 = super.onTouchEvent(r4)
            return r3
    }

    public void setListSelectionHidden(boolean r1) {
            r0 = this;
            r0.f68681h = r1
            return
    }

    @Override // android.widget.AbsListView
    public void setSelector(android.graphics.drawable.Drawable r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L18
            q.G$d r1 = new q.G$d
            r1.<init>()
            android.graphics.drawable.Drawable r2 = r1.f64606a
            if (r2 == 0) goto Lf
            r2.setCallback(r0)
        Lf:
            r1.f64606a = r4
            r4.setCallback(r1)
            r0 = 1
            r1.f68689b = r0
            r0 = r1
        L18:
            r3.f68680g = r0
            super.setSelector(r0)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            if (r4 == 0) goto L27
            r4.getPadding(r0)
        L27:
            int r4 = r0.left
            r3.f68675b = r4
            int r4 = r0.top
            r3.f68676c = r4
            int r4 = r0.right
            r3.f68677d = r4
            int r4 = r0.bottom
            r3.f68678e = r4
            return
    }
}
