package p001if;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c extends p365rf.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public if.c.e f59844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p365rf.C6254b<com.google.android.material.chip.Chip> f59845h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final if.c.f f59847k;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p001if.c f59848a;

        public a(p001if.c r1) {
                r0 = this;
                r0.<init>()
                r0.f59848a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements if.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p001if.c f59849a;

        public b(p001if.c r1) {
                r0 = this;
                r0.<init>()
                r0.f59849a = r1
                return
        }
    }

    /* JADX INFO: renamed from: if.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0707c extends android.view.ViewGroup.MarginLayoutParams {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public interface d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements android.view.ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.view.ViewGroup.OnHierarchyChangeListener f59850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p001if.c f59851b;

        public f(p001if.c r1) {
                r0 = this;
                r0.<init>()
                r0.f59851b = r1
                return
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(android.view.View r5, android.view.View r6) {
                r4 = this;
                if.c r0 = r4.f59851b
                if (r5 != r0) goto L3b
                boolean r1 = r6 instanceof com.google.android.material.chip.Chip
                if (r1 == 0) goto L3b
                int r1 = r6.getId()
                r2 = -1
                if (r1 != r2) goto L18
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                int r1 = android.view.View.generateViewId()
                r6.setId(r1)
            L18:
                r1 = r6
                com.google.android.material.chip.Chip r1 = (com.google.android.material.chip.Chip) r1
                rf.b<com.google.android.material.chip.Chip> r0 = r0.f59845h
                java.util.HashMap r2 = r0.f74958a
                int r3 = r1.getId()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.put(r3, r1)
                boolean r2 = r1.isChecked()
                if (r2 == 0) goto L33
                r0.a(r1)
            L33:
                rf.a r2 = new rf.a
                r2.<init>(r0)
                r1.setInternalOnCheckedChangeListener(r2)
            L3b:
                android.view.ViewGroup$OnHierarchyChangeListener r4 = r4.f59850a
                if (r4 == 0) goto L42
                r4.onChildViewAdded(r5, r6)
            L42:
                return
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(android.view.View r5, android.view.View r6) {
                r4 = this;
                if.c r0 = r4.f59851b
                if (r5 != r0) goto L2e
                boolean r1 = r6 instanceof com.google.android.material.chip.Chip
                if (r1 == 0) goto L2e
                r1 = r6
                com.google.android.material.chip.Chip r1 = (com.google.android.material.chip.Chip) r1
                rf.b<com.google.android.material.chip.Chip> r0 = r0.f59845h
                r0.getClass()
                r2 = 0
                r1.setInternalOnCheckedChangeListener(r2)
                java.util.HashMap r2 = r0.f74958a
                int r3 = r1.getId()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.remove(r3)
                java.util.HashSet r0 = r0.f74959b
                int r1 = r1.getId()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.remove(r1)
            L2e:
                android.view.ViewGroup$OnHierarchyChangeListener r4 = r4.f59850a
                if (r4 == 0) goto L35
                r4.onChildViewRemoved(r5, r6)
            L35:
                return
        }
    }

    public c(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public c(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968854(0x7f040116, float:1.7546373E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public c(android.content.Context r9, android.util.AttributeSet r10, int r11) {
            r8 = this;
            r0 = 2132084139(0x7f1505ab, float:1.980844E38)
            android.content.Context r9 = If.a.a(r9, r10, r11, r0)
            r8.<init>(r9, r10, r11)
            rf.b r9 = new rf.b
            r9.<init>()
            r8.f59845h = r9
            if.c$f r0 = new if.c$f
            r0.<init>(r8)
            r8.f59847k = r0
            android.content.Context r1 = r8.getContext()
            int[] r3 = We.a.f25042k
            r7 = 0
            int[] r6 = new int[r7]
            r5 = 2132084139(0x7f1505ab, float:1.980844E38)
            r2 = r10
            r4 = r11
            android.content.res.TypedArray r10 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            r11 = 1
            int r1 = r10.getDimensionPixelOffset(r11, r7)
            r2 = 2
            int r2 = r10.getDimensionPixelOffset(r2, r1)
            r8.setChipSpacingHorizontal(r2)
            r2 = 3
            int r1 = r10.getDimensionPixelOffset(r2, r1)
            r8.setChipSpacingVertical(r1)
            r1 = 5
            boolean r1 = r10.getBoolean(r1, r7)
            r8.setSingleLine(r1)
            r1 = 6
            boolean r1 = r10.getBoolean(r1, r7)
            r8.setSingleSelection(r1)
            r1 = 4
            boolean r1 = r10.getBoolean(r1, r7)
            r8.setSelectionRequired(r1)
            r1 = -1
            int r1 = r10.getResourceId(r7, r1)
            r8.f59846j = r1
            r10.recycle()
            if.c$a r10 = new if.c$a
            r10.<init>(r8)
            r9.f74960c = r10
            super.setOnHierarchyChangeListener(r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            r8.setImportantForAccessibility(r11)
            return
    }

    private int getVisibleChipCount() {
            r3 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r3.getChildCount()
            if (r0 >= r2) goto L1f
            android.view.View r2 = r3.getChildAt(r0)
            boolean r2 = r2 instanceof com.google.android.material.chip.Chip
            if (r2 == 0) goto L1c
            android.view.View r2 = r3.getChildAt(r0)
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L1c
            int r1 = r1 + 1
        L1c:
            int r0 = r0 + 1
            goto L2
        L1f:
            return r1
    }

    @Override // p365rf.g
    public final boolean a() {
            r0 = this;
            boolean r0 = r0.f75043c
            return r0
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            boolean r0 = super.checkLayoutParams(r1)
            if (r0 == 0) goto Lc
            boolean r0 = r1 instanceof p001if.c.C0707c
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r1 = this;
            if.c$c r1 = new if.c$c
            r0 = -2
            r1.<init>(r0, r0)
            return r1
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r2) {
            r1 = this;
            if.c$c r0 = new if.c$c
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            if.c$c r0 = new if.c$c
            r0.<init>(r1)
            return r0
    }

    public int getCheckedChipId() {
            r0 = this;
            rf.b<com.google.android.material.chip.Chip> r0 = r0.f59845h
            int r0 = r0.c()
            return r0
    }

    public java.util.List<java.lang.Integer> getCheckedChipIds() {
            r1 = this;
            rf.b<com.google.android.material.chip.Chip> r0 = r1.f59845h
            java.util.ArrayList r1 = r0.b(r1)
            return r1
    }

    public int getChipSpacingHorizontal() {
            r0 = this;
            int r0 = r0.f59842e
            return r0
    }

    public int getChipSpacingVertical() {
            r0 = this;
            int r0 = r0.f59843f
            return r0
    }

    @Override // android.view.View
    public final void onFinishInflate() {
            r2 = this;
            super.onFinishInflate()
            r0 = -1
            int r1 = r2.f59846j
            if (r1 == r0) goto L22
            rf.b<com.google.android.material.chip.Chip> r2 = r2.f59845h
            java.util.HashMap r0 = r2.f74958a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            rf.i r0 = (p365rf.i) r0
            if (r0 != 0) goto L19
            goto L22
        L19:
            boolean r0 = r2.a(r0)
            if (r0 == 0) goto L22
            r2.d()
        L22:
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r3) {
            r2 = this;
            super.onInitializeAccessibilityNodeInfo(r3)
            boolean r0 = r2.f75043c
            if (r0 == 0) goto Lc
            int r0 = r2.getVisibleChipCount()
            goto Ld
        Lc:
            r0 = -1
        Ld:
            int r1 = r2.getRowCount()
            rf.b<com.google.android.material.chip.Chip> r2 = r2.f59845h
            boolean r2 = r2.f74961d
            if (r2 == 0) goto L19
            r2 = 1
            goto L1a
        L19:
            r2 = 2
        L1a:
            y2.j$d r2 = y2.j.d.a(r1, r0, r2)
            android.view.accessibility.AccessibilityNodeInfo$CollectionInfo r2 = r2.f84818a
            r3.setCollectionInfo(r2)
            return
    }

    public void setChipSpacing(int r1) {
            r0 = this;
            r0.setChipSpacingHorizontal(r1)
            r0.setChipSpacingVertical(r1)
            return
    }

    public void setChipSpacingHorizontal(int r2) {
            r1 = this;
            int r0 = r1.f59842e
            if (r0 == r2) goto Lc
            r1.f59842e = r2
            r1.setItemSpacing(r2)
            r1.requestLayout()
        Lc:
            return
    }

    public void setChipSpacingHorizontalResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelOffset(r2)
            r1.setChipSpacingHorizontal(r2)
            return
    }

    public void setChipSpacingResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelOffset(r2)
            r1.setChipSpacing(r2)
            return
    }

    public void setChipSpacingVertical(int r2) {
            r1 = this;
            int r0 = r1.f59843f
            if (r0 == r2) goto Lc
            r1.f59843f = r2
            r1.setLineSpacing(r2)
            r1.requestLayout()
        Lc:
            return
    }

    public void setChipSpacingVerticalResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelOffset(r2)
            r1.setChipSpacingVertical(r2)
            return
    }

    @java.lang.Deprecated
    public void setDividerDrawableHorizontal(android.graphics.drawable.Drawable r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing."
            r0.<init>(r1)
            throw r0
    }

    @java.lang.Deprecated
    public void setDividerDrawableVertical(android.graphics.drawable.Drawable r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing."
            r0.<init>(r1)
            throw r0
    }

    @java.lang.Deprecated
    public void setFlexWrap(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead."
            r0.<init>(r1)
            throw r0
    }

    @java.lang.Deprecated
    public void setOnCheckedChangeListener(if.c.d r1) {
            r0 = this;
            if (r1 != 0) goto L7
            r1 = 0
            r0.setOnCheckedStateChangeListener(r1)
            return
        L7:
            if.c$b r1 = new if.c$b
            r1.<init>(r0)
            r0.setOnCheckedStateChangeListener(r1)
            return
    }

    public void setOnCheckedStateChangeListener(if.c.e r1) {
            r0 = this;
            r0.f59844g = r1
            return
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(android.view.ViewGroup.OnHierarchyChangeListener r1) {
            r0 = this;
            if.c$f r0 = r0.f59847k
            r0.f59850a = r1
            return
    }

    public void setSelectionRequired(boolean r1) {
            r0 = this;
            rf.b<com.google.android.material.chip.Chip> r0 = r0.f59845h
            r0.f74962e = r1
            return
    }

    @java.lang.Deprecated
    public void setShowDividerHorizontal(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing."
            r0.<init>(r1)
            throw r0
    }

    @java.lang.Deprecated
    public void setShowDividerVertical(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing."
            r0.<init>(r1)
            throw r0
    }

    public void setSingleLine(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            boolean r2 = r0.getBoolean(r2)
            r1.setSingleLine(r2)
            return
    }

    @Override // p365rf.g
    public void setSingleLine(boolean r1) {
            r0 = this;
            super.setSingleLine(r1)
            return
    }

    public void setSingleSelection(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            boolean r2 = r0.getBoolean(r2)
            r1.setSingleSelection(r2)
            return
    }

    public void setSingleSelection(boolean r4) {
            r3 = this;
            rf.b<com.google.android.material.chip.Chip> r3 = r3.f59845h
            boolean r0 = r3.f74961d
            if (r0 == r4) goto L2e
            r3.f74961d = r4
            java.util.HashSet r4 = r3.f74959b
            boolean r4 = r4.isEmpty()
            java.util.HashMap r0 = r3.f74958a
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r0.next()
            rf.i r1 = (p365rf.i) r1
            r2 = 0
            r3.e(r1, r2)
            goto L18
        L29:
            if (r4 != 0) goto L2e
            r3.d()
        L2e:
            return
    }
}
