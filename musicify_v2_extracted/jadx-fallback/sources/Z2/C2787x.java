package Z2;

/* JADX INFO: renamed from: Z2.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2787x {

    /* JADX INFO: renamed from: Z2.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27923a = null;

        static {
                X2.G[] r0 = X2.G.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                X2.G r1 = X2.G.Visible     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                X2.G r1 = X2.G.Invisible     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                X2.G r1 = X2.G.Gone     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Z2.C2787x.a.f27923a = r0
                return
        }
    }

    public static final void a(Z2.o1 r23, android.widget.RemoteViews r24, X2.s r25, Z2.C2788x0 r26) {
            r10 = r23
            android.content.Context r4 = r10.f27841a
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
            r3.<init>()
            kotlin.jvm.internal.F r7 = new kotlin.jvm.internal.F
            r7.<init>()
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
            r9.<init>()
            kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
            r8.<init>()
            X2.G r0 = X2.G.Visible
            r8.f62969a = r0
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            kotlin.jvm.internal.F r12 = new kotlin.jvm.internal.F
            r12.<init>()
            kotlin.jvm.internal.F r11 = new kotlin.jvm.internal.F
            r11.<init>()
            kotlin.jvm.internal.F r13 = new kotlin.jvm.internal.F
            r13.<init>()
            kotlin.Unit r15 = kotlin.Unit.f62964a
            Z2.w r0 = new Z2.w
            r5 = r24
            r6 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14 = r0
            r0 = r5
            r5 = r1
            r1 = r25
            r1.b(r15, r14)
            T r1 = r2.f62969a
            g3.E r1 = (p135g3.E) r1
            T r2 = r3.f62969a
            g3.r r2 = (p135g3.r) r2
            java.lang.Object r3 = Z2.D0.f27627a
            android.content.Context r3 = r10.f27841a
            int r15 = r6.f27925b
            r14 = -1
            r16 = r8
            int r8 = r6.f27924a
            if (r15 != r14) goto L6d
            if (r1 == 0) goto L62
            c(r3, r0, r1, r8)
        L62:
            if (r2 == 0) goto L67
            b(r3, r0, r2, r8)
        L67:
            r20 = r4
            r18 = r13
            goto L180
        L6d:
            int r14 = android.os.Build.VERSION.SDK_INT
            r15 = 31
            if (r14 >= r15) goto L2df
            if (r1 == 0) goto L78
            m3.b r1 = r1.f58545a
            goto L79
        L78:
            r1 = 0
        L79:
            if (r2 == 0) goto L7e
            m3.b r2 = r2.f58581a
            goto L7f
        L7e:
            r2 = 0
        L7f:
            boolean r14 = d(r1)
            if (r14 != 0) goto L8c
            boolean r14 = d(r2)
            if (r14 != 0) goto L8c
            goto L67
        L8c:
            boolean r14 = r1 instanceof m3.b.c
            if (r14 != 0) goto L97
            boolean r14 = r1 instanceof p254m3.b.C0770b
            if (r14 == 0) goto L95
            goto L97
        L95:
            r14 = 0
            goto L98
        L97:
            r14 = 1
        L98:
            boolean r15 = r2 instanceof m3.b.c
            if (r15 != 0) goto La3
            boolean r15 = r2 instanceof p254m3.b.C0770b
            if (r15 == 0) goto La1
            goto La3
        La1:
            r15 = 0
            goto La4
        La3:
            r15 = 1
        La4:
            if (r14 == 0) goto Lac
            if (r15 == 0) goto Lac
            r14 = 2131560244(0x7f0d0734, float:1.8745855E38)
            goto Lbb
        Lac:
            if (r14 == 0) goto Lb2
            r14 = 2131560245(0x7f0d0735, float:1.8745857E38)
            goto Lbb
        Lb2:
            if (r15 == 0) goto Lb8
            r14 = 2131560246(0x7f0d0736, float:1.8745859E38)
            goto Lbb
        Lb8:
            r14 = 2131560247(0x7f0d0737, float:1.874586E38)
        Lbb:
            r15 = 2131364341(0x7f0a09f5, float:1.8348516E38)
            r18 = r13
            r13 = 8
            int r14 = Re.M.f(r0, r10, r15, r14, r13)
            boolean r15 = r1 instanceof m3.b.a
            java.lang.String r13 = "setWidth"
            r19 = r3
            java.lang.String r3 = "<this>"
            if (r15 == 0) goto Leb
            m3.b$a r1 = (m3.b.a) r1
            float r1 = r1.f65078a
            android.content.res.Resources r15 = r19.getResources()
            android.util.DisplayMetrics r15 = r15.getDisplayMetrics()
            r20 = r4
            r4 = 1
            float r1 = android.util.TypedValue.applyDimension(r4, r1, r15)
            int r1 = (int) r1
            kotlin.jvm.internal.l.g(r0, r3)
            r0.setInt(r14, r13, r1)
            goto L127
        Leb:
            r20 = r4
            boolean r4 = r1 instanceof m3.b.d
            if (r4 == 0) goto L106
            m3.b$d r1 = (m3.b.d) r1
            android.content.res.Resources r4 = r19.getResources()
            r1.getClass()
            r1 = 0
            int r4 = r4.getDimensionPixelSize(r1)
            kotlin.jvm.internal.l.g(r0, r3)
            r0.setInt(r14, r13, r4)
            goto L127
        L106:
            m3.b$b r4 = p254m3.b.C0770b.f65079a
            boolean r4 = kotlin.jvm.internal.l.c(r1, r4)
            if (r4 != 0) goto L127
            m3.b$c r4 = m3.b.c.f65080a
            boolean r4 = kotlin.jvm.internal.l.c(r1, r4)
            if (r4 != 0) goto L127
            m3.b$e r4 = m3.b.e.f65081a
            boolean r4 = kotlin.jvm.internal.l.c(r1, r4)
            if (r4 != 0) goto L127
            if (r1 != 0) goto L121
            goto L127
        L121:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L127:
            boolean r1 = r2 instanceof m3.b.a
            java.lang.String r4 = "setHeight"
            if (r1 == 0) goto L146
            m3.b$a r2 = (m3.b.a) r2
            float r1 = r2.f65078a
            android.content.res.Resources r2 = r19.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            r13 = 1
            float r1 = android.util.TypedValue.applyDimension(r13, r1, r2)
            int r1 = (int) r1
            kotlin.jvm.internal.l.g(r0, r3)
            r0.setInt(r14, r4, r1)
            goto L180
        L146:
            boolean r1 = r2 instanceof m3.b.d
            if (r1 == 0) goto L15f
            m3.b$d r2 = (m3.b.d) r2
            android.content.res.Resources r1 = r19.getResources()
            r2.getClass()
            r2 = 0
            int r1 = r1.getDimensionPixelSize(r2)
            kotlin.jvm.internal.l.g(r0, r3)
            r0.setInt(r14, r4, r1)
            goto L180
        L15f:
            m3.b$b r1 = p254m3.b.C0770b.f65079a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L180
            m3.b$c r1 = m3.b.c.f65080a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L180
            m3.b$e r1 = m3.b.e.f65081a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L180
            if (r2 != 0) goto L17a
            goto L180
        L17a:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L180:
            T r1 = r5.f62969a
            Y2.b r1 = (Y2.b) r1
            if (r1 == 0) goto L1d6
            Y2.a r1 = r1.f26602a
            java.lang.Integer r2 = r10.f27852m
            if (r2 == 0) goto L191
            int r2 = r2.intValue()
            goto L192
        L191:
            r2 = r8
        L192:
            boolean r3 = r10.f27846f     // Catch: java.lang.Throwable -> L1ae
            if (r3 == 0) goto L1b4
            Sa.T r3 = new Sa.T     // Catch: java.lang.Throwable -> L1ae
            r4 = 4
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L1ae
            android.content.Intent r3 = androidx.glance.appwidget.action.a.b(r1, r10, r2, r3)     // Catch: java.lang.Throwable -> L1ae
            boolean r4 = r1 instanceof p005a3.f     // Catch: java.lang.Throwable -> L1ae
            if (r4 == 0) goto L1b0
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L1ae
            r15 = 31
            if (r4 < r15) goto L1b0
            p005a3.e.b(r0, r2, r3)     // Catch: java.lang.Throwable -> L1ae
            goto L1d6
        L1ae:
            r13 = 4
            goto L1d2
        L1b0:
            r0.setOnClickFillInIntent(r2, r3)     // Catch: java.lang.Throwable -> L1ae
            goto L1d6
        L1b4:
            Sa.T r3 = new Sa.T     // Catch: java.lang.Throwable -> L1ae
            r13 = 4
            r3.<init>(r13)     // Catch: java.lang.Throwable -> L1d2
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r3 = androidx.glance.appwidget.action.a.c(r1, r10, r2, r3, r4)     // Catch: java.lang.Throwable -> L1d2
            boolean r4 = r1 instanceof p005a3.f     // Catch: java.lang.Throwable -> L1d2
            if (r4 == 0) goto L1ce
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L1d2
            r15 = 31
            if (r4 < r15) goto L1ce
            p005a3.e.a(r0, r2, r3)     // Catch: java.lang.Throwable -> L1d2
            goto L1d7
        L1ce:
            r0.setOnClickPendingIntent(r2, r3)     // Catch: java.lang.Throwable -> L1d2
            goto L1d7
        L1d2:
            java.util.Objects.toString(r1)
            goto L1d7
        L1d6:
            r13 = 4
        L1d7:
            T r1 = r9.f62969a
            m3.b r1 = (p254m3.b) r1
            if (r1 == 0) goto L1e6
            int r2 = android.os.Build.VERSION.SDK_INT
            r15 = 31
            if (r2 < r15) goto L1e6
            Z2.C2783v.a(r0, r8, r1)
        L1e6:
            T r1 = r7.f62969a
            g3.u r1 = (p135g3.u) r1
            if (r1 == 0) goto L267
            android.content.res.Resources r2 = r20.getResources()
            g3.s r3 = r1.f58584a
            float r4 = r3.f58582a
            java.util.List<java.lang.Integer> r3 = r3.f58583b
            float r3 = p135g3.t.a(r3, r2)
            float r3 = r3 + r4
            g3.s r4 = r1.f58585b
            float r5 = r4.f58582a
            java.util.List<java.lang.Integer> r4 = r4.f58583b
            float r4 = p135g3.t.a(r4, r2)
            float r4 = r4 + r5
            g3.s r5 = r1.f58586c
            float r7 = r5.f58582a
            java.util.List<java.lang.Integer> r5 = r5.f58583b
            float r5 = p135g3.t.a(r5, r2)
            float r5 = r5 + r7
            g3.s r7 = r1.f58587d
            float r9 = r7.f58582a
            java.util.List<java.lang.Integer> r7 = r7.f58583b
            float r7 = p135g3.t.a(r7, r2)
            float r7 = r7 + r9
            g3.s r9 = r1.f58588e
            float r14 = r9.f58582a
            java.util.List<java.lang.Integer> r9 = r9.f58583b
            float r9 = p135g3.t.a(r9, r2)
            float r9 = r9 + r14
            g3.s r1 = r1.f58589f
            float r14 = r1.f58582a
            java.util.List<java.lang.Integer> r1 = r1.f58583b
            float r1 = p135g3.t.a(r1, r2)
            float r1 = r1 + r14
            boolean r2 = r10.f27843c
            if (r2 == 0) goto L238
            r10 = r9
            goto L239
        L238:
            r10 = r4
        L239:
            float r3 = r3 + r10
            if (r2 == 0) goto L23d
            goto L23e
        L23d:
            r4 = r9
        L23e:
            float r7 = r7 + r4
            android.content.res.Resources r2 = r20.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            r4 = 1
            float r3 = android.util.TypedValue.applyDimension(r4, r3, r2)
            int r3 = (int) r3
            float r5 = android.util.TypedValue.applyDimension(r4, r5, r2)
            int r5 = (int) r5
            float r7 = android.util.TypedValue.applyDimension(r4, r7, r2)
            int r7 = (int) r7
            float r1 = android.util.TypedValue.applyDimension(r4, r1, r2)
            int r1 = (int) r1
            int r2 = r6.f27924a
            r4 = r5
            r5 = r1
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r7
            r0.setViewPadding(r1, r2, r3, r4, r5)
        L267:
            T r1 = r11.f62969a
            Z2.z r1 = (Z2.C2791z) r1
            if (r1 == 0) goto L27a
            int r1 = android.os.Build.VERSION.SDK_INT
            r15 = 31
            if (r1 < r15) goto L27a
            java.lang.String r1 = "setClipToOutline"
            r2 = 0
            r0.setBoolean(r8, r1, r2)
            goto L27b
        L27a:
            r2 = 0
        L27b:
            T r1 = r12.f62969a
            Z2.U r1 = (Z2.U) r1
            if (r1 == 0) goto L288
            java.lang.String r3 = "setEnabled"
            boolean r1 = r1.f27685a
            r0.setBoolean(r8, r3, r1)
        L288:
            r1 = r18
            T r1 = r1.f62969a
            i3.b r1 = (p175i3.b) r1
            if (r1 == 0) goto L2b8
            i3.a r1 = r1.f59558a
            D1.b r3 = p175i3.c.f59559a
            java.util.LinkedHashMap r1 = r1.f59557a
            java.lang.Object r1 = r1.get(r3)
            if (r1 != 0) goto L29e
            r15 = 0
            goto L29f
        L29e:
            r15 = r1
        L29f:
            java.util.List r15 = (java.util.List) r15
            if (r15 == 0) goto L2b8
            r17 = r15
            java.lang.Iterable r17 = (java.lang.Iterable) r17
            r20 = 0
            r21 = 0
            r18 = 0
            r19 = 0
            r22 = 63
            java.lang.String r1 = p042bi.v.j0(r17, r18, r19, r20, r21, r22)
            r0.setContentDescription(r8, r1)
        L2b8:
            r1 = r16
            T r1 = r1.f62969a
            X2.G r1 = (X2.G) r1
            int[] r3 = Z2.C2787x.a.f27923a
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r4 = 1
            if (r1 == r4) goto L2da
            r2 = 2
            if (r1 == r2) goto L2d8
            r2 = 3
            if (r1 != r2) goto L2d2
            r14 = 8
            goto L2db
        L2d2:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L2d8:
            r14 = r13
            goto L2db
        L2da:
            r14 = r2
        L2db:
            r0.setViewVisibility(r8, r14)
            return
        L2df:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "There is currently no valid use case where a complex view is used on Android S"
            r0.<init>(r1)
            throw r0
    }

    public static final void b(android.content.Context r5, android.widget.RemoteViews r6, p135g3.r r7, int r8) {
            r0 = 2
            r1 = 1
            r2 = 0
            m3.b r7 = r7.f58581a
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r3 >= r4) goto L42
            r6 = 3
            m3.b[] r6 = new p254m3.b[r6]
            m3.b$e r8 = m3.b.e.f65081a
            r6[r2] = r8
            m3.b$c r8 = m3.b.c.f65080a
            r6[r1] = r8
            m3.b$b r8 = p254m3.b.C0770b.f65079a
            r6[r0] = r8
            java.util.List r6 = p042bi.o.t(r6)
            m3.b r5 = Z2.D0.e(r7, r5)
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L29
            goto L5a
        L29:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "Using a height of "
            r6.<init>(r8)
            r6.append(r7)
            java.lang.String r7 = " requires a complex layout before API 31"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L42:
            r5 = 33
            if (r3 >= r5) goto L5b
            m3.b[] r5 = new p254m3.b[r0]
            m3.b$e r0 = m3.b.e.f65081a
            r5[r2] = r0
            m3.b$b r0 = p254m3.b.C0770b.f65079a
            r5[r1] = r0
            java.util.List r5 = p042bi.o.t(r5)
            boolean r5 = r5.contains(r7)
            if (r5 == 0) goto L5b
        L5a:
            return
        L5b:
            Z2.C2783v.b(r6, r8, r7)
            return
    }

    public static final void c(android.content.Context r5, android.widget.RemoteViews r6, p135g3.E r7, int r8) {
            r0 = 2
            r1 = 1
            r2 = 0
            m3.b r7 = r7.f58545a
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r3 >= r4) goto L42
            r6 = 3
            m3.b[] r6 = new p254m3.b[r6]
            m3.b$e r8 = m3.b.e.f65081a
            r6[r2] = r8
            m3.b$c r8 = m3.b.c.f65080a
            r6[r1] = r8
            m3.b$b r8 = p254m3.b.C0770b.f65079a
            r6[r0] = r8
            java.util.List r6 = p042bi.o.t(r6)
            m3.b r5 = Z2.D0.e(r7, r5)
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L29
            goto L5a
        L29:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "Using a width of "
            r6.<init>(r8)
            r6.append(r7)
            java.lang.String r7 = " requires a complex layout before API 31"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L42:
            r5 = 33
            if (r3 >= r5) goto L5b
            m3.b[] r5 = new p254m3.b[r0]
            m3.b$e r0 = m3.b.e.f65081a
            r5[r2] = r0
            m3.b$b r0 = p254m3.b.C0770b.f65079a
            r5[r1] = r0
            java.util.List r5 = p042bi.o.t(r5)
            boolean r5 = r5.contains(r7)
            if (r5 == 0) goto L5b
        L5a:
            return
        L5b:
            Z2.C2783v.c(r6, r8, r7)
            return
    }

    public static final boolean d(p254m3.b r1) {
            boolean r0 = r1 instanceof m3.b.a
            if (r0 != 0) goto L2c
            boolean r0 = r1 instanceof m3.b.d
            if (r0 == 0) goto L9
            goto L2c
        L9:
            m3.b$b r0 = p254m3.b.C0770b.f65079a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L2a
            m3.b$c r0 = m3.b.c.f65080a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L2a
            m3.b$e r0 = m3.b.e.f65081a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L2a
            if (r1 != 0) goto L24
            goto L2a
        L24:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L2a:
            r1 = 0
            return r1
        L2c:
            r1 = 1
            return r1
    }
}
