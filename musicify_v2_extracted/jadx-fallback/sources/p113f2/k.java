package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends p113f2.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f57551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f57553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String f57554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f57555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.view.View f57557k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f57558m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f57559n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f57560o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f57561p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f57562q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f57563r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f57564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f57565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f57566u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public android.graphics.RectF f57567v;
    public android.graphics.RectF w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.reflect.Method> f57568x;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final android.util.SparseIntArray f57569a = null;

        static {
                android.util.SparseIntArray r0 = new android.util.SparseIntArray
                r0.<init>()
                f2.k.a.f57569a = r0
                r1 = 0
                r2 = 8
                r0.append(r1, r2)
                r1 = 4
                r0.append(r1, r1)
                r1 = 5
                r3 = 1
                r0.append(r1, r3)
                r4 = 6
                r5 = 2
                r0.append(r4, r5)
                r6 = 7
                r0.append(r3, r6)
                r0.append(r6, r4)
                r3 = 9
                r0.append(r3, r1)
                r1 = 3
                r0.append(r1, r3)
                r1 = 10
                r0.append(r5, r1)
                r3 = 11
                r0.append(r2, r3)
                r2 = 12
                r0.append(r1, r2)
                r1 = 13
                r0.append(r3, r1)
                r1 = 14
                r0.append(r2, r1)
                return
        }
    }

    public k() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f57551e = r0
            r1 = -1
            r2.f57552f = r1
            r2.f57553g = r0
            r2.f57554h = r0
            r2.f57555i = r1
            r2.f57556j = r1
            r2.f57557k = r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            r2.l = r0
            r0 = 1
            r2.f57558m = r0
            r2.f57559n = r0
            r2.f57560o = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            r2.f57561p = r0
            r0 = 0
            r2.f57563r = r0
            r2.f57564s = r1
            r2.f57565t = r1
            r2.f57566u = r1
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r2.f57567v = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r2.w = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f57568x = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f57488d = r0
            return
    }

    public static void i(android.graphics.RectF r1, android.view.View r2, boolean r3) {
            int r0 = r2.getTop()
            float r0 = (float) r0
            r1.top = r0
            int r0 = r2.getBottom()
            float r0 = (float) r0
            r1.bottom = r0
            int r0 = r2.getLeft()
            float r0 = (float) r0
            r1.left = r0
            int r0 = r2.getRight()
            float r0 = (float) r0
            r1.right = r0
            if (r3 == 0) goto L25
            android.graphics.Matrix r2 = r2.getMatrix()
            r2.mapRect(r1)
        L25:
            return
    }

    @Override // p113f2.d
    public final void a(java.util.HashMap<java.lang.String, p092e2.d> r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p113f2.d
    public final p113f2.d b() {
            r2 = this;
            f2.k r0 = new f2.k
            r0.<init>()
            super.c(r2)
            java.lang.String r1 = r2.f57551e
            r0.f57551e = r1
            int r1 = r2.f57552f
            r0.f57552f = r1
            java.lang.String r1 = r2.f57553g
            r0.f57553g = r1
            java.lang.String r1 = r2.f57554h
            r0.f57554h = r1
            int r1 = r2.f57555i
            r0.f57555i = r1
            int r1 = r2.f57556j
            r0.f57556j = r1
            android.view.View r1 = r2.f57557k
            r0.f57557k = r1
            float r1 = r2.l
            r0.l = r1
            boolean r1 = r2.f57558m
            r0.f57558m = r1
            boolean r1 = r2.f57559n
            r0.f57559n = r1
            boolean r1 = r2.f57560o
            r0.f57560o = r1
            float r1 = r2.f57561p
            r0.f57561p = r1
            float r1 = r2.f57562q
            r0.f57562q = r1
            boolean r1 = r2.f57563r
            r0.f57563r = r1
            android.graphics.RectF r1 = r2.f57567v
            r0.f57567v = r1
            android.graphics.RectF r1 = r2.w
            r0.w = r1
            java.util.HashMap<java.lang.String, java.lang.reflect.Method> r2 = r2.f57568x
            r0.f57568x = r2
            return r0
    }

    @Override // p113f2.d
    public final /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            f2.d r0 = r0.b()
            return r0
    }

    @Override // p113f2.d
    public final void d(java.util.HashSet<java.lang.String> r1) {
            r0 = this;
            return
    }

    @Override // p113f2.d
    public final void e(android.content.Context r5, android.util.AttributeSet r6) {
            r4 = this;
            int[] r0 = p134g2.d.f58516k
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r0)
            android.util.SparseIntArray r6 = f2.k.a.f57569a
            int r6 = r5.getIndexCount()
            r0 = 0
        Ld:
            if (r0 >= r6) goto Lca
            int r1 = r5.getIndex(r0)
            android.util.SparseIntArray r2 = f2.k.a.f57569a
            int r3 = r2.get(r1)
            switch(r3) {
                case 1: goto Lc0;
                case 2: goto Lb9;
                case 3: goto L1c;
                case 4: goto Lb2;
                case 5: goto La9;
                case 6: goto La0;
                case 7: goto L71;
                case 8: goto L5f;
                case 9: goto L56;
                case 10: goto L4c;
                case 11: goto L42;
                case 12: goto L38;
                case 13: goto L2e;
                case 14: goto L24;
                default: goto L1c;
            }
        L1c:
            java.lang.Integer.toHexString(r1)
            r2.get(r1)
            goto Lc6
        L24:
            int r2 = r4.f57565t
            int r1 = r5.getResourceId(r1, r2)
            r4.f57565t = r1
            goto Lc6
        L2e:
            int r2 = r4.f57564s
            int r1 = r5.getResourceId(r1, r2)
            r4.f57564s = r1
            goto Lc6
        L38:
            int r2 = r4.f57566u
            int r1 = r5.getResourceId(r1, r2)
            r4.f57566u = r1
            goto Lc6
        L42:
            int r2 = r4.f57552f
            int r1 = r5.getResourceId(r1, r2)
            r4.f57552f = r1
            goto Lc6
        L4c:
            boolean r2 = r4.f57563r
            boolean r1 = r5.getBoolean(r1, r2)
            r4.f57563r = r1
            goto Lc6
        L56:
            int r2 = r4.f57556j
            int r1 = r5.getResourceId(r1, r2)
            r4.f57556j = r1
            goto Lc6
        L5f:
            int r2 = r4.f57485a
            int r1 = r5.getInteger(r1, r2)
            r4.f57485a = r1
            float r1 = (float) r1
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r2
            r2 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r2
            r4.f57561p = r1
            goto Lc6
        L71:
            boolean r2 = p113f2.q.f57622i1
            if (r2 == 0) goto L87
            int r2 = r4.f57486b
            int r2 = r5.getResourceId(r1, r2)
            r4.f57486b = r2
            r3 = -1
            if (r2 != r3) goto Lc6
            java.lang.String r1 = r5.getString(r1)
            r4.f57487c = r1
            goto Lc6
        L87:
            android.util.TypedValue r2 = r5.peekValue(r1)
            int r2 = r2.type
            r3 = 3
            if (r2 != r3) goto L97
            java.lang.String r1 = r5.getString(r1)
            r4.f57487c = r1
            goto Lc6
        L97:
            int r2 = r4.f57486b
            int r1 = r5.getResourceId(r1, r2)
            r4.f57486b = r1
            goto Lc6
        La0:
            int r2 = r4.f57555i
            int r1 = r5.getResourceId(r1, r2)
            r4.f57555i = r1
            goto Lc6
        La9:
            float r2 = r4.l
            float r1 = r5.getFloat(r1, r2)
            r4.l = r1
            goto Lc6
        Lb2:
            java.lang.String r1 = r5.getString(r1)
            r4.f57551e = r1
            goto Lc6
        Lb9:
            java.lang.String r1 = r5.getString(r1)
            r4.f57554h = r1
            goto Lc6
        Lc0:
            java.lang.String r1 = r5.getString(r1)
            r4.f57553g = r1
        Lc6:
            int r0 = r0 + 1
            goto Ld
        Lca:
            return
    }

    public final void g(android.view.View r11, float r12) {
            r10 = this;
            int r0 = r10.f57556j
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 == r3) goto L62
            android.view.View r0 = r10.f57557k
            if (r0 != 0) goto L19
            android.view.ViewParent r0 = r11.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r4 = r10.f57556j
            android.view.View r0 = r0.findViewById(r4)
            r10.f57557k = r0
        L19:
            android.graphics.RectF r0 = r10.f57567v
            android.view.View r4 = r10.f57557k
            boolean r5 = r10.f57563r
            i(r0, r4, r5)
            android.graphics.RectF r0 = r10.w
            boolean r4 = r10.f57563r
            i(r0, r11, r4)
            android.graphics.RectF r0 = r10.f57567v
            android.graphics.RectF r4 = r10.w
            boolean r0 = r0.intersect(r4)
            if (r0 == 0) goto L48
            boolean r0 = r10.f57558m
            if (r0 == 0) goto L3b
            r10.f57558m = r2
            r0 = r1
            goto L3c
        L3b:
            r0 = r2
        L3c:
            boolean r4 = r10.f57560o
            if (r4 == 0) goto L44
            r10.f57560o = r2
            r4 = r1
            goto L45
        L44:
            r4 = r2
        L45:
            r10.f57559n = r1
            goto L5f
        L48:
            boolean r0 = r10.f57558m
            if (r0 != 0) goto L50
            r10.f57558m = r1
            r0 = r1
            goto L51
        L50:
            r0 = r2
        L51:
            boolean r4 = r10.f57559n
            if (r4 == 0) goto L59
            r10.f57559n = r2
            r4 = r1
            goto L5a
        L59:
            r4 = r2
        L5a:
            r10.f57560o = r1
            r9 = r4
            r4 = r2
            r2 = r9
        L5f:
            r1 = r4
            goto Ldb
        L62:
            boolean r0 = r10.f57558m
            r4 = 0
            if (r0 == 0) goto L77
            float r0 = r10.f57561p
            float r5 = r12 - r0
            float r6 = r10.f57562q
            float r6 = r6 - r0
            float r6 = r6 * r5
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 >= 0) goto L87
            r10.f57558m = r2
            r0 = r1
            goto L88
        L77:
            float r0 = r10.f57561p
            float r0 = r12 - r0
            float r0 = java.lang.Math.abs(r0)
            float r5 = r10.l
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L87
            r10.f57558m = r1
        L87:
            r0 = r2
        L88:
            boolean r5 = r10.f57559n
            if (r5 == 0) goto La0
            float r5 = r10.f57561p
            float r6 = r12 - r5
            float r7 = r10.f57562q
            float r7 = r7 - r5
            float r7 = r7 * r6
            int r5 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r5 >= 0) goto Lb0
            int r5 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r5 >= 0) goto Lb0
            r10.f57559n = r2
            r5 = r1
            goto Lb1
        La0:
            float r5 = r10.f57561p
            float r5 = r12 - r5
            float r5 = java.lang.Math.abs(r5)
            float r6 = r10.l
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto Lb0
            r10.f57559n = r1
        Lb0:
            r5 = r2
        Lb1:
            boolean r6 = r10.f57560o
            if (r6 == 0) goto Lc9
            float r6 = r10.f57561p
            float r7 = r12 - r6
            float r8 = r10.f57562q
            float r8 = r8 - r6
            float r8 = r8 * r7
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 >= 0) goto Ld9
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 <= 0) goto Ld9
            r10.f57560o = r2
        Lc7:
            r2 = r5
            goto Ldb
        Lc9:
            float r4 = r10.f57561p
            float r4 = r12 - r4
            float r4 = java.lang.Math.abs(r4)
            float r6 = r10.l
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto Ld9
            r10.f57560o = r1
        Ld9:
            r1 = r2
            goto Lc7
        Ldb:
            r10.f57562q = r12
            if (r2 != 0) goto Le3
            if (r0 != 0) goto Le3
            if (r1 == 0) goto L103
        Le3:
            android.view.ViewParent r12 = r11.getParent()
            f2.q r12 = (p113f2.q) r12
            f2.q$i r4 = r12.f57676q0
            java.util.concurrent.CopyOnWriteArrayList<f2.q$i> r12 = r12.f57630H0
            if (r12 == 0) goto L103
            java.util.Iterator r12 = r12.iterator()
        Lf3:
            boolean r4 = r12.hasNext()
            if (r4 == 0) goto L103
            java.lang.Object r4 = r12.next()
            f2.q$i r4 = (f2.q.i) r4
            r4.getClass()
            goto Lf3
        L103:
            int r12 = r10.f57552f
            if (r12 != r3) goto L109
            r12 = r11
            goto L115
        L109:
            android.view.ViewParent r12 = r11.getParent()
            f2.q r12 = (p113f2.q) r12
            int r4 = r10.f57552f
            android.view.View r12 = r12.findViewById(r4)
        L115:
            if (r2 == 0) goto L131
            java.lang.String r2 = r10.f57553g
            if (r2 == 0) goto L11e
            r10.h(r12, r2)
        L11e:
            int r2 = r10.f57564s
            if (r2 == r3) goto L131
            android.view.ViewParent r2 = r11.getParent()
            f2.q r2 = (p113f2.q) r2
            int r4 = r10.f57564s
            android.view.View[] r5 = new android.view.View[]{r12}
            r2.I(r4, r5)
        L131:
            if (r1 == 0) goto L14d
            java.lang.String r1 = r10.f57554h
            if (r1 == 0) goto L13a
            r10.h(r12, r1)
        L13a:
            int r1 = r10.f57565t
            if (r1 == r3) goto L14d
            android.view.ViewParent r1 = r11.getParent()
            f2.q r1 = (p113f2.q) r1
            int r2 = r10.f57565t
            android.view.View[] r4 = new android.view.View[]{r12}
            r1.I(r2, r4)
        L14d:
            if (r0 == 0) goto L169
            java.lang.String r0 = r10.f57551e
            if (r0 == 0) goto L156
            r10.h(r12, r0)
        L156:
            int r0 = r10.f57566u
            if (r0 == r3) goto L169
            android.view.ViewParent r11 = r11.getParent()
            f2.q r11 = (p113f2.q) r11
            int r10 = r10.f57566u
            android.view.View[] r12 = new android.view.View[]{r12}
            r11.I(r10, r12)
        L169:
            return
    }

    public final void h(android.view.View r9, java.lang.String r10) {
            r8 = this;
            if (r10 != 0) goto L4
            goto L16d
        L4:
            java.lang.String r0 = "."
            boolean r0 = r10.startsWith(r0)
            r1 = 0
            if (r0 == 0) goto L12e
            int r0 = r10.length()
            r2 = 1
            if (r0 != r2) goto L15
            r1 = r2
        L15:
            if (r1 != 0) goto L21
            java.lang.String r10 = r10.substring(r2)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r10 = r10.toLowerCase(r0)
        L21:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r8.f57488d
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L2b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L16d
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r3 = r2.toLowerCase(r3)
            if (r1 != 0) goto L45
            boolean r3 = r3.matches(r10)
            if (r3 == 0) goto L2b
        L45:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r3 = r8.f57488d
            java.lang.Object r2 = r3.get(r2)
            androidx.constraintlayout.widget.a r2 = (androidx.constraintlayout.widget.a) r2
            if (r2 == 0) goto L2b
            java.lang.Class r3 = r9.getClass()
            boolean r4 = r2.f30273a
            java.lang.String r5 = r2.f30274b
            if (r4 != 0) goto L5f
            java.lang.String r4 = "set"
            java.lang.String r5 = A.b.e(r4, r5)
        L5f:
            int[] r4 = androidx.constraintlayout.widget.a.C0350a.f30281a     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            androidx.constraintlayout.widget.a$b r6 = r2.f30275c     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            int r6 = r6.ordinal()     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r4 = r4[r6]     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Class r6 = java.lang.Integer.TYPE
            java.lang.Class r7 = java.lang.Float.TYPE
            switch(r4) {
                case 1: goto L108;
                case 2: goto Lef;
                case 3: goto Lda;
                case 4: goto Lc3;
                case 5: goto La6;
                case 6: goto L108;
                case 7: goto L90;
                case 8: goto L71;
                default: goto L70;
            }
        L70:
            goto L2b
        L71:
            java.lang.Class[] r4 = new java.lang.Class[]{r7}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            float r2 = r2.f30277e     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Float r2 = java.lang.Float.valueOf(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r3.invoke(r9, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            goto L2b
        L87:
            r2 = move-exception
            goto L11f
        L8a:
            r2 = move-exception
            goto L124
        L8d:
            r2 = move-exception
            goto L129
        L90:
            java.lang.Class[] r4 = new java.lang.Class[]{r7}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            float r2 = r2.f30277e     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Float r2 = java.lang.Float.valueOf(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r3.invoke(r9, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            goto L2b
        La6:
            java.lang.Class<android.graphics.drawable.Drawable> r4 = android.graphics.drawable.Drawable.class
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            android.graphics.drawable.ColorDrawable r4 = new android.graphics.drawable.ColorDrawable     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r4.<init>()     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            int r2 = r2.f30280h     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r4.setColor(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Object[] r2 = new java.lang.Object[]{r4}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r3.invoke(r9, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            goto L2b
        Lc3:
            java.lang.Class[] r4 = new java.lang.Class[]{r6}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            int r2 = r2.f30280h     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r3.invoke(r9, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            goto L2b
        Lda:
            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.String r2 = r2.f30278f     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r3.invoke(r9, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            goto L2b
        Lef:
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            boolean r2 = r2.f30279g     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r3.invoke(r9, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            goto L2b
        L108:
            java.lang.Class[] r4 = new java.lang.Class[]{r6}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            int r2 = r2.f30276d     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            r3.invoke(r9, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L87 java.lang.IllegalAccessException -> L8a java.lang.NoSuchMethodException -> L8d
            goto L2b
        L11f:
            r2.printStackTrace()
            goto L2b
        L124:
            r2.printStackTrace()
            goto L2b
        L129:
            r2.getMessage()
            goto L2b
        L12e:
            java.util.HashMap<java.lang.String, java.lang.reflect.Method> r0 = r8.f57568x
            boolean r0 = r0.containsKey(r10)
            r2 = 0
            if (r0 == 0) goto L142
            java.util.HashMap<java.lang.String, java.lang.reflect.Method> r0 = r8.f57568x
            java.lang.Object r0 = r0.get(r10)
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            if (r0 != 0) goto L143
            goto L16d
        L142:
            r0 = r2
        L143:
            if (r0 != 0) goto L161
            java.lang.Class r0 = r9.getClass()     // Catch: java.lang.NoSuchMethodException -> L155
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L155
            java.lang.reflect.Method r0 = r0.getMethod(r10, r3)     // Catch: java.lang.NoSuchMethodException -> L155
            java.util.HashMap<java.lang.String, java.lang.reflect.Method> r3 = r8.f57568x     // Catch: java.lang.NoSuchMethodException -> L155
            r3.put(r10, r0)     // Catch: java.lang.NoSuchMethodException -> L155
            goto L161
        L155:
            java.util.HashMap<java.lang.String, java.lang.reflect.Method> r8 = r8.f57568x
            r8.put(r10, r2)
            r9.getClass()
            p113f2.a.c(r9)
            return
        L161:
            java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L167
            r0.invoke(r9, r8)     // Catch: java.lang.Exception -> L167
            return
        L167:
            r9.getClass()
            p113f2.a.c(r9)
        L16d:
            return
    }
}
