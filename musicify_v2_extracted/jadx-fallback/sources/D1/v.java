package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p243lb.b f2527b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2528a;

    public /* synthetic */ v(int r1) {
            r0 = this;
            r0.f2528a = r1
            r0.<init>()
            return
    }

    public static final void b(java.lang.String r25, O0.i r26, p506z0.InterfaceC6988n r27, int r28) {
            r0 = r25
            r1 = r26
            java.lang.String r2 = "modifier"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "text"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = 119727913(0x722e729, float:1.2255457E-34)
            r3 = r27
            z0.q r2 = r3.i(r2)
            boolean r3 = r2.O(r1)
            if (r3 == 0) goto L1f
            r3 = 4
            goto L20
        L1f:
            r3 = 2
        L20:
            r3 = r28 | r3
            boolean r4 = r2.O(r0)
            if (r4 == 0) goto L2b
            r4 = 32
            goto L2d
        L2b:
            r4 = 16
        L2d:
            r3 = r3 | r4
            r4 = r3 & 19
            r5 = 18
            if (r4 != r5) goto L41
            boolean r4 = r2.j()
            if (r4 != 0) goto L3b
            goto L41
        L3b:
            r2.I()
            r21 = r2
            goto L82
        L41:
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r2.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35717u
            z1.X r20 = r4.d(r2)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r2.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35615B
            int r6 = r3 >> 3
            r6 = r6 & 14
            int r3 = r3 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r22 = r6 | r3
            r18 = 0
            r19 = 0
            r21 = r2
            r2 = r4
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r23 = 0
            r24 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L82:
            z0.S0 r2 = r21.a0()
            if (r2 == 0) goto L91
            V.g r3 = new V.g
            r4 = r28
            r3.<init>(r4, r1, r0)
            r2.f85921d = r3
        L91:
            return
    }

    public static android.graphics.Typeface c(java.lang.String r2, D1.p r3, int r4) {
            if (r4 != 0) goto L15
            D1.p r0 = D1.p.f2517d
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L15
            if (r2 == 0) goto L12
            int r0 = r2.length()
            if (r0 != 0) goto L15
        L12:
            android.graphics.Typeface r2 = android.graphics.Typeface.DEFAULT
            return r2
        L15:
            r0 = 0
            if (r2 != 0) goto L1b
            android.graphics.Typeface r2 = android.graphics.Typeface.DEFAULT
            goto L1f
        L1b:
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r0)
        L1f:
            int r3 = r3.f2521a
            r1 = 1
            if (r4 != r1) goto L25
            r0 = r1
        L25:
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r3, r0)
            return r2
    }

    public static final androidx.lifecycle.g0 d(android.view.View r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
        L5:
            r0 = 0
            if (r3 == 0) goto L27
            r1 = 2131364706(0x7f0a0b62, float:1.8349257E38)
            java.lang.Object r1 = r3.getTag(r1)
            boolean r2 = r1 instanceof androidx.lifecycle.g0
            if (r2 == 0) goto L16
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            goto L17
        L16:
            r1 = r0
        L17:
            if (r1 == 0) goto L1a
            return r1
        L1a:
            android.view.ViewParent r3 = N5.b0.f(r3)
            boolean r1 = r3 instanceof android.view.View
            if (r1 == 0) goto L25
            android.view.View r3 = (android.view.View) r3
            goto L5
        L25:
            r3 = r0
            goto L5
        L27:
            return r0
    }

    public static final p243lb.b e() {
            java.lang.Class<lb.b> r0 = p243lb.b.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            lb.b r1 = D1.v.f2527b     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            lb.b r1 = new lb.b     // Catch: java.lang.Throwable -> L18
            r1.<init>()     // Catch: java.lang.Throwable -> L18
            D1.v.f2527b = r1     // Catch: java.lang.Throwable -> L18
            r1.d()     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r1 = move-exception
            goto L29
        L1a:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)
            lb.b r0 = D1.v.f2527b
            if (r0 == 0) goto L22
            return r0
        L22:
            java.lang.String r0 = "sStoreApiInstance"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
        L29:
            monitor-exit(r0)
            throw r1
    }

    public static final java.lang.Object f(p408tj.i r1, p445vi.l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "p"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.invoke()
            return r1
    }

    public static boolean g(android.net.Uri r2) {
            if (r2 == 0) goto L1c
            java.lang.String r0 = "content"
            java.lang.String r1 = r2.getScheme()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1c
            java.lang.String r0 = "media"
            java.lang.String r2 = r2.getAuthority()
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L1c
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public static final Qi.f i(Qi.i r2, Ui.d r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "annotationsOwner"
            kotlin.jvm.internal.l.g(r3, r0)
            Qi.f r0 = new Qi.f
            r1 = 0
            r0.<init>(r2, r3, r1)
            return r0
    }

    public static com.apple.android.music.common.activity.BaseActivity j(android.content.Context r2) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof android.app.Activity
            if (r1 == 0) goto L10
            boolean r1 = r2 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r1 != 0) goto Ld
            return r0
        Ld:
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            return r2
        L10:
            boolean r1 = r2 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L1f
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            com.apple.android.music.common.activity.BaseActivity r2 = j(r2)
            return r2
        L1f:
            return r0
    }

    public static final void k(android.view.View r1, androidx.lifecycle.g0 r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 2131364706(0x7f0a0b62, float:1.8349257E38)
            r1.setTag(r0, r2)
            return
    }

    public static boolean l(vj.b r7, p484xj.g r8, p484xj.g r9) {
            int r0 = r7.B(r8)
            int r1 = r7.B(r9)
            r2 = 0
            if (r0 != r1) goto L7a
            boolean r0 = r7.g0(r8)
            boolean r1 = r7.g0(r9)
            if (r0 != r1) goto L7a
            boolean r0 = r7.a0(r8)
            boolean r1 = r7.a0(r9)
            if (r0 != r1) goto L7a
            uj.Y r0 = r7.z(r8)
            uj.Y r1 = r7.z(r9)
            boolean r0 = r7.Z(r0, r1)
            if (r0 != 0) goto L2e
            goto L7a
        L2e:
            boolean r0 = r7.u(r8, r9)
            if (r0 == 0) goto L35
            goto L78
        L35:
            int r0 = r7.B(r8)
            r1 = r2
        L3a:
            if (r1 >= r0) goto L78
            xj.j r3 = r7.R(r8, r1)
            xj.j r4 = r7.R(r9, r1)
            boolean r5 = r7.p(r3)
            boolean r6 = r7.p(r4)
            if (r5 == r6) goto L4f
            goto L7a
        L4f:
            boolean r5 = r7.p(r3)
            if (r5 != 0) goto L75
            xj.q r5 = r7.D(r3)
            xj.q r6 = r7.D(r4)
            if (r5 == r6) goto L60
            goto L7a
        L60:
            uj.o0 r3 = r7.G(r3)
            kotlin.jvm.internal.l.d(r3)
            uj.o0 r4 = r7.G(r4)
            kotlin.jvm.internal.l.d(r4)
            boolean r3 = m(r7, r3, r4)
            if (r3 != 0) goto L75
            goto L7a
        L75:
            int r1 = r1 + 1
            goto L3a
        L78:
            r7 = 1
            return r7
        L7a:
            return r2
    }

    public static boolean m(vj.b r2, p484xj.f r3, p484xj.f r4) {
            if (r3 != r4) goto L3
            goto L3c
        L3:
            uj.H r0 = r2.E(r3)
            uj.H r1 = r2.E(r4)
            if (r0 == 0) goto L14
            if (r1 == 0) goto L14
            boolean r2 = l(r2, r0, r1)
            return r2
        L14:
            uj.t r3 = r2.n0(r3)
            uj.t r4 = r2.n0(r4)
            if (r3 == 0) goto L3e
            if (r4 == 0) goto L3e
            uj.H r0 = r2.l(r3)
            uj.H r1 = r2.l(r4)
            boolean r0 = l(r2, r0, r1)
            if (r0 == 0) goto L3e
            uj.H r3 = r2.X(r3)
            uj.H r4 = r2.X(r4)
            boolean r2 = l(r2, r3, r4)
            if (r2 == 0) goto L3e
        L3c:
            r2 = 1
            return r2
        L3e:
            r2 = 0
            return r2
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f2528a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.Z4 r2 = com.google.android.gms.internal.measurement.Z4.f53671b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.Y4 r2 = (com.google.android.gms.internal.measurement.Y4) r2
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L16:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.r()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    public void h(java.lang.String r1, int r2, java.lang.String r3, java.lang.Throwable r4) {
            r0 = this;
            if (r3 == 0) goto L5
            android.util.Log.println(r2, r1, r3)
        L5:
            if (r4 == 0) goto L1b
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            java.io.PrintWriter r3 = new java.io.PrintWriter
            r3.<init>(r0)
            r4.printStackTrace(r3)
            java.lang.String r0 = r0.toString()
            android.util.Log.println(r2, r1, r0)
        L1b:
            return
    }
}
