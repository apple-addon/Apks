package com.google.android.material.button;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialButtonToggleGroup extends android.widget.LinearLayout {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f54469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.material.button.MaterialButtonToggleGroup.e f54470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashSet<com.google.android.material.button.MaterialButtonToggleGroup.d> f54471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.button.MaterialButtonToggleGroup.a f54472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Integer[] f54473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f54474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f54475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f54476h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f54477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.util.HashSet f54478k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Comparator<com.google.android.material.button.MaterialButton> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.button.MaterialButtonToggleGroup f54479a;

        public a(com.google.android.material.button.MaterialButtonToggleGroup r1) {
                r0 = this;
                r0.<init>()
                r0.f54479a = r1
                return
        }

        @Override // java.util.Comparator
        public final int compare(com.google.android.material.button.MaterialButton r3, com.google.android.material.button.MaterialButton r4) {
                r2 = this;
                com.google.android.material.button.MaterialButton r3 = (com.google.android.material.button.MaterialButton) r3
                com.google.android.material.button.MaterialButton r4 = (com.google.android.material.button.MaterialButton) r4
                boolean r0 = r3.f54456L
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                boolean r1 = r4.f54456L
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                int r0 = r0.compareTo(r1)
                if (r0 == 0) goto L17
                return r0
            L17:
                boolean r0 = r3.isPressed()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                boolean r1 = r4.isPressed()
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                int r0 = r0.compareTo(r1)
                if (r0 == 0) goto L2e
                return r0
            L2e:
                com.google.android.material.button.MaterialButtonToggleGroup r2 = r2.f54479a
                int r3 = r2.indexOfChild(r3)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                int r2 = r2.indexOfChild(r4)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                int r2 = r3.compareTo(r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends p468x2.C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.button.MaterialButtonToggleGroup f54480d;

        public b(com.google.android.material.button.MaterialButtonToggleGroup r1) {
                r0 = this;
                r0.f54480d = r1
                r0.<init>()
                return
        }

        @Override // p468x2.C6757a
        public final void d(android.view.View r9, p488y2.j r10) {
                r8 = this;
                android.view.View$AccessibilityDelegate r0 = r8.f82839a
                android.view.accessibility.AccessibilityNodeInfo r1 = r10.f84798a
                r0.onInitializeAccessibilityNodeInfo(r9, r1)
                int r0 = com.google.android.material.button.MaterialButtonToggleGroup.l
                com.google.android.material.button.MaterialButtonToggleGroup r8 = r8.f54480d
                boolean r0 = r9 instanceof com.google.android.material.button.MaterialButton
                if (r0 != 0) goto L10
                goto L33
            L10:
                r0 = 0
                r1 = r0
            L12:
                int r2 = r8.getChildCount()
                if (r0 >= r2) goto L33
                android.view.View r2 = r8.getChildAt(r0)
                if (r2 != r9) goto L20
            L1e:
                r4 = r1
                goto L35
            L20:
                android.view.View r2 = r8.getChildAt(r0)
                boolean r2 = r2 instanceof com.google.android.material.button.MaterialButton
                if (r2 == 0) goto L30
                boolean r2 = r8.c(r0)
                if (r2 == 0) goto L30
                int r1 = r1 + 1
            L30:
                int r0 = r0 + 1
                goto L12
            L33:
                r1 = -1
                goto L1e
            L35:
                com.google.android.material.button.MaterialButton r9 = (com.google.android.material.button.MaterialButton) r9
                boolean r7 = r9.f54456L
                r5 = 1
                r6 = 0
                r2 = 0
                r3 = 1
                y2.j$e r8 = y2.j.e.a(r2, r3, r4, r5, r6, r7)
                r10.j(r8)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Bf.a f54481e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bf.c f54482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bf.c f54483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bf.c f54484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bf.c f54485d;

        static {
                Bf.a r0 = new Bf.a
                r1 = 0
                r0.<init>(r1)
                com.google.android.material.button.MaterialButtonToggleGroup.c.f54481e = r0
                return
        }

        public c(Bf.c r1, Bf.c r2, Bf.c r3, Bf.c r4) {
                r0 = this;
                r0.<init>()
                r0.f54482a = r1
                r0.f54483b = r3
                r0.f54484c = r4
                r0.f54485d = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements com.google.android.material.button.MaterialButton.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.button.MaterialButtonToggleGroup f54486a;

        public e(com.google.android.material.button.MaterialButtonToggleGroup r1) {
                r0 = this;
                r0.<init>()
                r0.f54486a = r1
                return
        }
    }

    public MaterialButtonToggleGroup(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public MaterialButtonToggleGroup(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969507(0x7f0403a3, float:1.7547698E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public MaterialButtonToggleGroup(android.content.Context r8, android.util.AttributeSet r9, int r10) {
            r7 = this;
            r0 = 2132084153(0x7f1505b9, float:1.9808469E38)
            android.content.Context r8 = If.a.a(r8, r9, r10, r0)
            r7.<init>(r8, r9, r10)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7.f54469a = r8
            com.google.android.material.button.MaterialButtonToggleGroup$e r8 = new com.google.android.material.button.MaterialButtonToggleGroup$e
            r8.<init>(r7)
            r7.f54470b = r8
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.f54471c = r8
            com.google.android.material.button.MaterialButtonToggleGroup$a r8 = new com.google.android.material.button.MaterialButtonToggleGroup$a
            r8.<init>(r7)
            r7.f54472d = r8
            r8 = 0
            r7.f54474f = r8
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r7.f54478k = r0
            android.content.Context r1 = r7.getContext()
            int[] r3 = We.a.f25055z
            r5 = 2132084153(0x7f1505b9, float:1.9808469E38)
            int[] r6 = new int[r8]
            r2 = r9
            r4 = r10
            android.content.res.TypedArray r9 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            r10 = 3
            boolean r10 = r9.getBoolean(r10, r8)
            r7.setSingleSelection(r10)
            r10 = 1
            r0 = -1
            int r0 = r9.getResourceId(r10, r0)
            r7.f54477j = r0
            r0 = 2
            boolean r0 = r9.getBoolean(r0, r8)
            r7.f54476h = r0
            r7.setChildrenDrawingOrderEnabled(r10)
            boolean r8 = r9.getBoolean(r8, r10)
            r7.setEnabled(r8)
            r9.recycle()
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            r7.setImportantForAccessibility(r10)
            return
    }

    private int getFirstVisibleChildIndex() {
            r3 = this;
            int r0 = r3.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L11
            boolean r2 = r3.c(r1)
            if (r2 == 0) goto Le
            return r1
        Le:
            int r1 = r1 + 1
            goto L5
        L11:
            r3 = -1
            return r3
    }

    private int getLastVisibleChildIndex() {
            r2 = this;
            int r0 = r2.getChildCount()
            int r0 = r0 + (-1)
        L6:
            if (r0 < 0) goto L12
            boolean r1 = r2.c(r0)
            if (r1 == 0) goto Lf
            return r0
        Lf:
            int r0 = r0 + (-1)
            goto L6
        L12:
            r2 = -1
            return r2
    }

    private int getVisibleButtonCount() {
            r3 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r3.getChildCount()
            if (r0 >= r2) goto L1b
            android.view.View r2 = r3.getChildAt(r0)
            boolean r2 = r2 instanceof com.google.android.material.button.MaterialButton
            if (r2 == 0) goto L18
            boolean r2 = r3.c(r0)
            if (r2 == 0) goto L18
            int r1 = r1 + 1
        L18:
            int r0 = r0 + 1
            goto L2
        L1b:
            return r1
    }

    private void setGeneratedIdIfNeeded(com.google.android.material.button.MaterialButton r2) {
            r1 = this;
            int r1 = r2.getId()
            r0 = -1
            if (r1 != r0) goto L10
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = android.view.View.generateViewId()
            r2.setId(r1)
        L10:
            return
    }

    private void setupButtonChild(com.google.android.material.button.MaterialButton r3) {
            r2 = this;
            r0 = 1
            r3.setMaxLines(r0)
            android.text.TextUtils$TruncateAt r1 = android.text.TextUtils.TruncateAt.END
            r3.setEllipsize(r1)
            r3.setCheckable(r0)
            com.google.android.material.button.MaterialButtonToggleGroup$e r2 = r2.f54470b
            r3.setOnPressedChangeListenerInternal(r2)
            r3.setShouldDrawSurfaceColorStroke(r0)
            return
    }

    public final void a() {
            r9 = this;
            int r0 = r9.getFirstVisibleChildIndex()
            r1 = -1
            if (r0 != r1) goto L9
            goto L8a
        L9:
            int r2 = r0 + 1
        Lb:
            int r3 = r9.getChildCount()
            r4 = 0
            if (r2 >= r3) goto L5f
            android.view.View r3 = r9.getChildAt(r2)
            com.google.android.material.button.MaterialButton r3 = (com.google.android.material.button.MaterialButton) r3
            int r5 = r2 + (-1)
            android.view.View r5 = r9.getChildAt(r5)
            com.google.android.material.button.MaterialButton r5 = (com.google.android.material.button.MaterialButton) r5
            int r6 = r3.getStrokeWidth()
            int r5 = r5.getStrokeWidth()
            int r5 = java.lang.Math.min(r6, r5)
            android.view.ViewGroup$LayoutParams r6 = r3.getLayoutParams()
            boolean r7 = r6 instanceof android.widget.LinearLayout.LayoutParams
            if (r7 == 0) goto L37
            android.widget.LinearLayout$LayoutParams r6 = (android.widget.LinearLayout.LayoutParams) r6
            goto L41
        L37:
            android.widget.LinearLayout$LayoutParams r7 = new android.widget.LinearLayout$LayoutParams
            int r8 = r6.width
            int r6 = r6.height
            r7.<init>(r8, r6)
            r6 = r7
        L41:
            int r7 = r9.getOrientation()
            if (r7 != 0) goto L51
            r6.setMarginEnd(r4)
            int r5 = -r5
            r6.setMarginStart(r5)
            r6.topMargin = r4
            goto L59
        L51:
            r6.bottomMargin = r4
            int r5 = -r5
            r6.topMargin = r5
            r6.setMarginStart(r4)
        L59:
            r3.setLayoutParams(r6)
            int r2 = r2 + 1
            goto Lb
        L5f:
            int r2 = r9.getChildCount()
            if (r2 == 0) goto L8a
            if (r0 != r1) goto L68
            goto L8a
        L68:
            android.view.View r0 = r9.getChildAt(r0)
            com.google.android.material.button.MaterialButton r0 = (com.google.android.material.button.MaterialButton) r0
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            int r9 = r9.getOrientation()
            r1 = 1
            if (r9 != r1) goto L80
            r0.topMargin = r4
            r0.bottomMargin = r4
            return
        L80:
            r0.setMarginEnd(r4)
            r0.setMarginStart(r4)
            r0.leftMargin = r4
            r0.rightMargin = r4
        L8a:
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r5, int r6, android.view.ViewGroup.LayoutParams r7) {
            r4 = this;
            boolean r0 = r5 instanceof com.google.android.material.button.MaterialButton
            if (r0 != 0) goto L5
            return
        L5:
            super.addView(r5, r6, r7)
            com.google.android.material.button.MaterialButton r5 = (com.google.android.material.button.MaterialButton) r5
            r4.setGeneratedIdIfNeeded(r5)
            r4.setupButtonChild(r5)
            int r6 = r5.getId()
            boolean r7 = r5.f54456L
            r4.b(r6, r7)
            Bf.j r6 = r5.getShapeAppearanceModel()
            java.util.ArrayList r7 = r4.f54469a
            com.google.android.material.button.MaterialButtonToggleGroup$c r0 = new com.google.android.material.button.MaterialButtonToggleGroup$c
            Bf.c r1 = r6.f1352e
            Bf.c r2 = r6.f1355h
            Bf.c r3 = r6.f1353f
            Bf.c r6 = r6.f1354g
            r0.<init>(r1, r2, r3, r6)
            r7.add(r0)
            boolean r6 = r4.isEnabled()
            r5.setEnabled(r6)
            com.google.android.material.button.MaterialButtonToggleGroup$b r6 = new com.google.android.material.button.MaterialButtonToggleGroup$b
            r6.<init>(r4)
            p468x2.E.k(r5, r6)
            return
    }

    public final void b(int r3, boolean r4) {
            r2 = this;
            r0 = -1
            if (r3 != r0) goto L4
            goto L4d
        L4:
            java.util.HashSet r0 = new java.util.HashSet
            java.util.HashSet r1 = r2.f54478k
            r0.<init>(r1)
            if (r4 == 0) goto L2c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r1 = r0.contains(r1)
            if (r1 != 0) goto L2c
            boolean r4 = r2.f54475g
            if (r4 == 0) goto L24
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L24
            r0.clear()
        L24:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
            goto L4a
        L2c:
            if (r4 != 0) goto L4d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L4d
            boolean r4 = r2.f54476h
            if (r4 == 0) goto L43
            int r4 = r0.size()
            r1 = 1
            if (r4 <= r1) goto L4a
        L43:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.remove(r3)
        L4a:
            r2.d(r0)
        L4d:
            return
    }

    public final boolean c(int r1) {
            r0 = this;
            android.view.View r0 = r0.getChildAt(r1)
            int r0 = r0.getVisibility()
            r1 = 8
            if (r0 == r1) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    public final void d(java.util.Set<java.lang.Integer> r8) {
            r7 = this;
            java.util.HashSet r0 = r7.f54478k
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>(r8)
            r7.f54478k = r1
            r1 = 0
            r2 = r1
        Lb:
            int r3 = r7.getChildCount()
            if (r2 >= r3) goto L67
            android.view.View r3 = r7.getChildAt(r2)
            com.google.android.material.button.MaterialButton r3 = (com.google.android.material.button.MaterialButton) r3
            int r3 = r3.getId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            boolean r4 = r8.contains(r4)
            android.view.View r5 = r7.findViewById(r3)
            boolean r6 = r5 instanceof com.google.android.material.button.MaterialButton
            if (r6 == 0) goto L35
            r6 = 1
            r7.f54474f = r6
            com.google.android.material.button.MaterialButton r5 = (com.google.android.material.button.MaterialButton) r5
            r5.setChecked(r4)
            r7.f54474f = r1
        L35:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            boolean r4 = r0.contains(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r5 = r8.contains(r5)
            if (r4 == r5) goto L64
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r8.contains(r3)
            java.util.LinkedHashSet<com.google.android.material.button.MaterialButtonToggleGroup$d> r3 = r7.f54471c
            java.util.Iterator r3 = r3.iterator()
        L54:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L64
            java.lang.Object r4 = r3.next()
            com.google.android.material.button.MaterialButtonToggleGroup$d r4 = (com.google.android.material.button.MaterialButtonToggleGroup.d) r4
            r4.a()
            goto L54
        L64:
            int r2 = r2 + 1
            goto Lb
        L67:
            r7.invalidate()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r7) {
            r6 = this;
            java.util.TreeMap r0 = new java.util.TreeMap
            com.google.android.material.button.MaterialButtonToggleGroup$a r1 = r6.f54472d
            r0.<init>(r1)
            int r1 = r6.getChildCount()
            r2 = 0
            r3 = r2
        Ld:
            if (r3 >= r1) goto L1f
            android.view.View r4 = r6.getChildAt(r3)
            com.google.android.material.button.MaterialButton r4 = (com.google.android.material.button.MaterialButton) r4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r0.put(r4, r5)
            int r3 = r3 + 1
            goto Ld
        L1f:
            java.util.Collection r0 = r0.values()
            java.lang.Integer[] r1 = new java.lang.Integer[r2]
            java.lang.Object[] r0 = r0.toArray(r1)
            java.lang.Integer[] r0 = (java.lang.Integer[]) r0
            r6.f54473e = r0
            super.dispatchDraw(r7)
            return
    }

    public final void e() {
            r11 = this;
            int r0 = r11.getChildCount()
            int r1 = r11.getFirstVisibleChildIndex()
            int r2 = r11.getLastVisibleChildIndex()
            r3 = 0
            r4 = r3
        Le:
            if (r4 >= r0) goto Lb2
            android.view.View r5 = r11.getChildAt(r4)
            com.google.android.material.button.MaterialButton r5 = (com.google.android.material.button.MaterialButton) r5
            int r6 = r5.getVisibility()
            r7 = 8
            if (r6 != r7) goto L20
            goto Lae
        L20:
            Bf.j r6 = r5.getShapeAppearanceModel()
            Bf.j$a r6 = r6.g()
            java.util.ArrayList r7 = r11.f54469a
            java.lang.Object r7 = r7.get(r4)
            com.google.android.material.button.MaterialButtonToggleGroup$c r7 = (com.google.android.material.button.MaterialButtonToggleGroup.c) r7
            if (r1 != r2) goto L33
            goto L90
        L33:
            int r8 = r11.getOrientation()
            if (r8 != 0) goto L3b
            r8 = 1
            goto L3c
        L3b:
            r8 = r3
        L3c:
            Bf.a r9 = com.google.android.material.button.MaterialButtonToggleGroup.c.f54481e
            if (r4 != r1) goto L67
            if (r8 == 0) goto L5d
            boolean r8 = p365rf.A.d(r11)
            if (r8 == 0) goto L53
            com.google.android.material.button.MaterialButtonToggleGroup$c r8 = new com.google.android.material.button.MaterialButtonToggleGroup$c
            Bf.c r10 = r7.f54483b
            Bf.c r7 = r7.f54484c
            r8.<init>(r9, r9, r10, r7)
        L51:
            r7 = r8
            goto L90
        L53:
            com.google.android.material.button.MaterialButtonToggleGroup$c r8 = new com.google.android.material.button.MaterialButtonToggleGroup$c
            Bf.c r10 = r7.f54482a
            Bf.c r7 = r7.f54485d
            r8.<init>(r10, r7, r9, r9)
            goto L51
        L5d:
            com.google.android.material.button.MaterialButtonToggleGroup$c r8 = new com.google.android.material.button.MaterialButtonToggleGroup$c
            Bf.c r10 = r7.f54482a
            Bf.c r7 = r7.f54483b
            r8.<init>(r10, r9, r7, r9)
            goto L51
        L67:
            if (r4 != r2) goto L8f
            if (r8 == 0) goto L85
            boolean r8 = p365rf.A.d(r11)
            if (r8 == 0) goto L7b
            com.google.android.material.button.MaterialButtonToggleGroup$c r8 = new com.google.android.material.button.MaterialButtonToggleGroup$c
            Bf.c r10 = r7.f54482a
            Bf.c r7 = r7.f54485d
            r8.<init>(r10, r7, r9, r9)
            goto L51
        L7b:
            com.google.android.material.button.MaterialButtonToggleGroup$c r8 = new com.google.android.material.button.MaterialButtonToggleGroup$c
            Bf.c r10 = r7.f54483b
            Bf.c r7 = r7.f54484c
            r8.<init>(r9, r9, r10, r7)
            goto L51
        L85:
            com.google.android.material.button.MaterialButtonToggleGroup$c r8 = new com.google.android.material.button.MaterialButtonToggleGroup$c
            Bf.c r10 = r7.f54485d
            Bf.c r7 = r7.f54484c
            r8.<init>(r9, r10, r9, r7)
            goto L51
        L8f:
            r7 = 0
        L90:
            if (r7 != 0) goto L97
            r7 = 0
            r6.c(r7)
            goto La7
        L97:
            Bf.c r8 = r7.f54482a
            r6.f1363e = r8
            Bf.c r8 = r7.f54485d
            r6.f1366h = r8
            Bf.c r8 = r7.f54483b
            r6.f1364f = r8
            Bf.c r7 = r7.f54484c
            r6.f1365g = r7
        La7:
            Bf.j r6 = r6.a()
            r5.setShapeAppearanceModel(r6)
        Lae:
            int r4 = r4 + 1
            goto Le
        Lb2:
            return
    }

    public int getCheckedButtonId() {
            r1 = this;
            boolean r0 = r1.f54475g
            if (r0 == 0) goto L1d
            java.util.HashSet r0 = r1.f54478k
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1d
            java.util.HashSet r1 = r1.f54478k
            java.util.Iterator r1 = r1.iterator()
            java.lang.Object r1 = r1.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            return r1
        L1d:
            r1 = -1
            return r1
    }

    public java.util.List<java.lang.Integer> getCheckedButtonIds() {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L6:
            int r2 = r5.getChildCount()
            if (r1 >= r2) goto L2c
            android.view.View r2 = r5.getChildAt(r1)
            com.google.android.material.button.MaterialButton r2 = (com.google.android.material.button.MaterialButton) r2
            int r2 = r2.getId()
            java.util.HashSet r3 = r5.f54478k
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L29
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
        L29:
            int r1 = r1 + 1
            goto L6
        L2c:
            return r0
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int r1, int r2) {
            r0 = this;
            java.lang.Integer[] r0 = r0.f54473e
            if (r0 == 0) goto Lf
            int r1 = r0.length
            if (r2 < r1) goto L8
            goto Lf
        L8:
            r0 = r0[r2]
            int r0 = r0.intValue()
            return r0
        Lf:
            return r2
    }

    @Override // android.view.View
    public final void onFinishInflate() {
            r2 = this;
            super.onFinishInflate()
            r0 = -1
            int r1 = r2.f54477j
            if (r1 == r0) goto L13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.util.Set r0 = java.util.Collections.singleton(r0)
            r2.d(r0)
        L13:
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r3) {
            r2 = this;
            super.onInitializeAccessibilityNodeInfo(r3)
            int r0 = r2.getVisibleButtonCount()
            boolean r2 = r2.f54475g
            r1 = 1
            if (r2 == 0) goto Le
            r2 = r1
            goto Lf
        Le:
            r2 = 2
        Lf:
            y2.j$d r2 = y2.j.d.a(r1, r0, r2)
            android.view.accessibility.AccessibilityNodeInfo$CollectionInfo r2 = r2.f84818a
            r3.setCollectionInfo(r2)
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            r0.e()
            r0.a()
            super.onMeasure(r1, r2)
            return
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(android.view.View r3) {
            r2 = this;
            super.onViewRemoved(r3)
            boolean r0 = r3 instanceof com.google.android.material.button.MaterialButton
            if (r0 == 0) goto Le
            r0 = r3
            com.google.android.material.button.MaterialButton r0 = (com.google.android.material.button.MaterialButton) r0
            r1 = 0
            r0.setOnPressedChangeListenerInternal(r1)
        Le:
            int r3 = r2.indexOfChild(r3)
            if (r3 < 0) goto L19
            java.util.ArrayList r0 = r2.f54469a
            r0.remove(r3)
        L19:
            r2.e()
            r2.a()
            return
    }

    @Override // android.view.View
    public void setEnabled(boolean r3) {
            r2 = this;
            super.setEnabled(r3)
            r0 = 0
        L4:
            int r1 = r2.getChildCount()
            if (r0 >= r1) goto L16
            android.view.View r1 = r2.getChildAt(r0)
            com.google.android.material.button.MaterialButton r1 = (com.google.android.material.button.MaterialButton) r1
            r1.setEnabled(r3)
            int r0 = r0 + 1
            goto L4
        L16:
            return
    }

    public void setSelectionRequired(boolean r1) {
            r0 = this;
            r0.f54476h = r1
            return
    }

    public void setSingleSelection(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            boolean r2 = r0.getBoolean(r2)
            r1.setSingleSelection(r2)
            return
    }

    public void setSingleSelection(boolean r3) {
            r2 = this;
            boolean r0 = r2.f54475g
            if (r0 == r3) goto Le
            r2.f54475g = r3
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            r2.d(r3)
        Le:
            r3 = 0
        Lf:
            int r0 = r2.getChildCount()
            if (r3 >= r0) goto L2f
            boolean r0 = r2.f54475g
            if (r0 == 0) goto L20
            java.lang.Class<android.widget.RadioButton> r0 = android.widget.RadioButton.class
        L1b:
            java.lang.String r0 = r0.getName()
            goto L23
        L20:
            java.lang.Class<android.widget.ToggleButton> r0 = android.widget.ToggleButton.class
            goto L1b
        L23:
            android.view.View r1 = r2.getChildAt(r3)
            com.google.android.material.button.MaterialButton r1 = (com.google.android.material.button.MaterialButton) r1
            r1.setA11yClassName(r0)
            int r3 = r3 + 1
            goto Lf
        L2f:
            return
    }
}
