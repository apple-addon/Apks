package androidx.constraintlayout.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f30282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f30284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p048c2.j f30285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f30286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f30287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.view.View[] f30288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap<java.lang.Integer, java.lang.String> f30289h;

    public b(android.content.Context r3) {
            r2 = this;
            r2.<init>(r3)
            r0 = 32
            int[] r0 = new int[r0]
            r2.f30282a = r0
            r0 = 0
            r2.f30288g = r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2.f30289h = r1
            r2.f30284c = r3
            r2.h(r0)
            return
    }

    public b(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r1.<init>(r2, r3)
            r0 = 32
            int[] r0 = new int[r0]
            r1.f30282a = r0
            r0 = 0
            r1.f30288g = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f30289h = r0
            r1.f30284c = r2
            r1.h(r3)
            return
    }

    public b(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r3 = 32
            int[] r3 = new int[r3]
            r0.f30282a = r3
            r3 = 0
            r0.f30288g = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r0.f30289h = r3
            r0.f30284c = r1
            r0.h(r2)
            return
    }

    public final void a(java.lang.String r4) {
            r3 = this;
            if (r4 == 0) goto L32
            int r0 = r4.length()
            if (r0 != 0) goto L9
            goto L32
        L9:
            android.content.Context r0 = r3.f30284c
            if (r0 != 0) goto Le
            goto L32
        Le:
            java.lang.String r4 = r4.trim()
            android.view.ViewParent r0 = r3.getParent()
            boolean r0 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout
            if (r0 == 0) goto L20
            android.view.ViewParent r0 = r3.getParent()
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
        L20:
            int r0 = r3.g(r4)
            if (r0 == 0) goto L32
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.util.HashMap<java.lang.Integer, java.lang.String> r2 = r3.f30289h
            r2.put(r1, r4)
            r3.b(r0)
        L32:
            return
    }

    public final void b(int r4) {
            r3 = this;
            int r0 = r3.getId()
            if (r4 != r0) goto L7
            return
        L7:
            int r0 = r3.f30283b
            int r0 = r0 + 1
            int[] r1 = r3.f30282a
            int r2 = r1.length
            if (r0 <= r2) goto L19
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.f30282a = r0
        L19:
            int[] r0 = r3.f30282a
            int r1 = r3.f30283b
            r0[r1] = r4
            int r1 = r1 + 1
            r3.f30283b = r1
            return
    }

    public final void c(java.lang.String r7) {
            r6 = this;
            if (r7 == 0) goto L54
            int r0 = r7.length()
            if (r0 != 0) goto L9
            goto L54
        L9:
            android.content.Context r0 = r6.f30284c
            if (r0 != 0) goto Le
            goto L54
        Le:
            java.lang.String r7 = r7.trim()
            android.view.ViewParent r0 = r6.getParent()
            boolean r0 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout
            if (r0 == 0) goto L21
            android.view.ViewParent r0 = r6.getParent()
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            goto L22
        L21:
            r0 = 0
        L22:
            if (r0 != 0) goto L25
            return
        L25:
            int r1 = r0.getChildCount()
            r2 = 0
        L2a:
            if (r2 >= r1) goto L54
            android.view.View r3 = r0.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            boolean r5 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r5 == 0) goto L51
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            java.lang.String r4 = r4.f30220Y
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L51
            int r4 = r3.getId()
            r5 = -1
            if (r4 != r5) goto L4a
            goto L51
        L4a:
            int r3 = r3.getId()
            r6.b(r3)
        L51:
            int r2 = r2 + 1
            goto L2a
        L54:
            return
    }

    public final void d(androidx.constraintlayout.widget.ConstraintLayout r6) {
            r5 = this;
            int r0 = r5.getVisibility()
            float r1 = r5.getElevation()
            r2 = 0
        L9:
            int r3 = r5.f30283b
            if (r2 >= r3) goto L2a
            int[] r3 = r5.f30282a
            r3 = r3[r2]
            android.view.View r3 = r6.c(r3)
            if (r3 == 0) goto L27
            r3.setVisibility(r0)
            r4 = 0
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 <= 0) goto L27
            float r4 = r3.getTranslationZ()
            float r4 = r4 + r1
            r3.setTranslationZ(r4)
        L27:
            int r2 = r2 + 1
            goto L9
        L2a:
            return
    }

    public void e(androidx.constraintlayout.widget.ConstraintLayout r1) {
            r0 = this;
            return
    }

    public final int f(androidx.constraintlayout.widget.ConstraintLayout r7, java.lang.String r8) {
            r6 = this;
            r0 = 0
            if (r8 == 0) goto L36
            android.content.Context r6 = r6.f30284c
            android.content.res.Resources r6 = r6.getResources()
            if (r6 != 0) goto Lc
            goto L36
        Lc:
            int r1 = r7.getChildCount()
            r2 = r0
        L11:
            if (r2 >= r1) goto L36
            android.view.View r3 = r7.getChildAt(r2)
            int r4 = r3.getId()
            r5 = -1
            if (r4 == r5) goto L33
            int r4 = r3.getId()     // Catch: android.content.res.Resources.NotFoundException -> L27
            java.lang.String r4 = r6.getResourceEntryName(r4)     // Catch: android.content.res.Resources.NotFoundException -> L27
            goto L28
        L27:
            r4 = 0
        L28:
            boolean r4 = r8.equals(r4)
            if (r4 == 0) goto L33
            int r6 = r3.getId()
            return r6
        L33:
            int r2 = r2 + 1
            goto L11
        L36:
            return r0
    }

    public final int g(java.lang.String r5) {
            r4 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout
            r1 = 0
            if (r0 == 0) goto L10
            android.view.ViewParent r0 = r4.getParent()
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            goto L11
        L10:
            r0 = r1
        L11:
            boolean r2 = r4.isInEditMode()
            if (r2 == 0) goto L38
            if (r0 == 0) goto L38
            if (r5 == 0) goto L2c
            java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r0.f30194y
            if (r2 == 0) goto L2c
            boolean r2 = r2.containsKey(r5)
            if (r2 == 0) goto L2c
            java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r0.f30194y
            java.lang.Object r2 = r2.get(r5)
            goto L2d
        L2c:
            r2 = r1
        L2d:
            boolean r3 = r2 instanceof java.lang.Integer
            if (r3 == 0) goto L38
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            goto L39
        L38:
            r2 = 0
        L39:
            if (r2 != 0) goto L41
            if (r0 == 0) goto L41
            int r2 = r4.f(r0, r5)
        L41:
            if (r2 != 0) goto L4d
            java.lang.Class<g2.c> r0 = p134g2.c.class
            java.lang.reflect.Field r0 = r0.getField(r5)     // Catch: java.lang.Exception -> L4d
            int r2 = r0.getInt(r1)     // Catch: java.lang.Exception -> L4d
        L4d:
            if (r2 != 0) goto L5f
            android.content.Context r4 = r4.f30284c
            android.content.res.Resources r0 = r4.getResources()
            java.lang.String r1 = "id"
            java.lang.String r4 = r4.getPackageName()
            int r2 = r0.getIdentifier(r5, r1, r4)
        L5f:
            return r2
    }

    public int[] getReferencedIds() {
            r1 = this;
            int[] r0 = r1.f30282a
            int r1 = r1.f30283b
            int[] r1 = java.util.Arrays.copyOf(r0, r1)
            return r1
    }

    public void h(android.util.AttributeSet r5) {
            r4 = this;
            if (r5 == 0) goto L38
            android.content.Context r0 = r4.getContext()
            int[] r1 = p134g2.d.f58507b
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r1)
            int r0 = r5.getIndexCount()
            r1 = 0
        L11:
            if (r1 >= r0) goto L35
            int r2 = r5.getIndex(r1)
            r3 = 35
            if (r2 != r3) goto L25
            java.lang.String r2 = r5.getString(r2)
            r4.f30286e = r2
            r4.setIds(r2)
            goto L32
        L25:
            r3 = 36
            if (r2 != r3) goto L32
            java.lang.String r2 = r5.getString(r2)
            r4.f30287f = r2
            r4.setReferenceTags(r2)
        L32:
            int r1 = r1 + 1
            goto L11
        L35:
            r5.recycle()
        L38:
            return
    }

    public void i(androidx.constraintlayout.widget.c.a r7, p048c2.j r8, androidx.constraintlayout.widget.d.a r9, android.util.SparseArray r10) {
            r6 = this;
            androidx.constraintlayout.widget.c$b r7 = r7.f30303e
            int[] r9 = r7.f30364j0
            r0 = 0
            if (r9 == 0) goto Lb
            r6.setReferencedIds(r9)
            goto L49
        Lb:
            java.lang.String r9 = r7.f30366k0
            if (r9 == 0) goto L49
            int r9 = r9.length()
            if (r9 <= 0) goto L46
            java.lang.String r9 = r7.f30366k0
            java.lang.String r1 = ","
            java.lang.String[] r9 = r9.split(r1)
            r6.getContext()
            int r1 = r9.length
            int[] r1 = new int[r1]
            r2 = r0
            r3 = r2
        L25:
            int r4 = r9.length
            if (r2 >= r4) goto L3c
            r4 = r9[r2]
            java.lang.String r4 = r4.trim()
            int r4 = r6.g(r4)
            if (r4 == 0) goto L39
            int r5 = r3 + 1
            r1[r3] = r4
            r3 = r5
        L39:
            int r2 = r2 + 1
            goto L25
        L3c:
            int r6 = r9.length
            if (r3 == r6) goto L43
            int[] r1 = java.util.Arrays.copyOf(r1, r3)
        L43:
            r7.f30364j0 = r1
            goto L49
        L46:
            r6 = 0
            r7.f30364j0 = r6
        L49:
            r8.b()
            int[] r6 = r7.f30364j0
            if (r6 == 0) goto L65
        L50:
            int[] r6 = r7.f30364j0
            int r9 = r6.length
            if (r0 >= r9) goto L65
            r6 = r6[r0]
            java.lang.Object r6 = r10.get(r6)
            c2.e r6 = (p048c2.e) r6
            if (r6 == 0) goto L62
            r8.a(r6)
        L62:
            int r0 = r0 + 1
            goto L50
        L65:
            return
    }

    public void j(p048c2.e r1, boolean r2) {
            r0 = this;
            return
    }

    public final void k() {
            r2 = this;
            c2.j r0 = r2.f30285d
            if (r0 != 0) goto L5
            goto L13
        L5:
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            boolean r1 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto L13
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            c2.j r2 = r2.f30285d
            r0.f30254q0 = r2
        L13:
            return
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            java.lang.String r0 = r1.f30286e
            if (r0 == 0) goto La
            r1.setIds(r0)
        La:
            java.lang.String r0 = r1.f30287f
            if (r0 == 0) goto L11
            r1.setReferenceTags(r0)
        L11:
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    public void setIds(java.lang.String r4) {
            r3 = this;
            r3.f30286e = r4
            if (r4 != 0) goto L5
            return
        L5:
            r0 = 0
            r3.f30283b = r0
        L8:
            r1 = 44
            int r1 = r4.indexOf(r1, r0)
            r2 = -1
            if (r1 != r2) goto L19
            java.lang.String r4 = r4.substring(r0)
            r3.a(r4)
            return
        L19:
            java.lang.String r0 = r4.substring(r0, r1)
            r3.a(r0)
            int r0 = r1 + 1
            goto L8
    }

    public void setReferenceTags(java.lang.String r4) {
            r3 = this;
            r3.f30287f = r4
            if (r4 != 0) goto L5
            return
        L5:
            r0 = 0
            r3.f30283b = r0
        L8:
            r1 = 44
            int r1 = r4.indexOf(r1, r0)
            r2 = -1
            if (r1 != r2) goto L19
            java.lang.String r4 = r4.substring(r0)
            r3.c(r4)
            return
        L19:
            java.lang.String r0 = r4.substring(r0, r1)
            r3.c(r0)
            int r0 = r1 + 1
            goto L8
    }

    public void setReferencedIds(int[] r3) {
            r2 = this;
            r0 = 0
            r2.f30286e = r0
            r0 = 0
            r2.f30283b = r0
        L6:
            int r1 = r3.length
            if (r0 >= r1) goto L11
            r1 = r3[r0]
            r2.b(r1)
            int r0 = r0 + 1
            goto L6
        L11:
            return
    }

    @Override // android.view.View
    public final void setTag(int r1, java.lang.Object r2) {
            r0 = this;
            super.setTag(r1, r2)
            if (r2 != 0) goto Lc
            java.lang.String r2 = r0.f30286e
            if (r2 != 0) goto Lc
            r0.b(r1)
        Lc:
            return
    }
}
