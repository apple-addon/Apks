package C3;

/* JADX INFO: renamed from: C3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0984b implements Re.Q, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.util.concurrent.ExecutorService f1709b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1710a;

    public /* synthetic */ C0984b(int r1) {
            r0 = this;
            r0.f1710a = r1
            r0.<init>()
            return
    }

    public C0984b(X.U r1) {
            r0 = this;
            r1 = 7
            r0.f1710a = r1
            r0.<init>()
            return
    }

    public static final O1.k b(long r7, long r9) {
            O1.k r0 = new O1.k
            r1 = 32
            long r2 = r7 >> r1
            int r2 = (int) r2
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r3
            int r7 = (int) r7
            long r5 = r9 >> r1
            int r8 = (int) r5
            int r8 = r8 + r2
            long r9 = r9 & r3
            int r9 = (int) r9
            int r9 = r9 + r7
            r0.<init>(r2, r7, r8, r9)
            return r0
    }

    public static final void c(H0.h r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = -709502251(0xffffffffd5b5dad5, float:-2.4993935E13)
            z0.q r11 = r11.i(r0)
            r0 = r12 & 3
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == r2) goto L10
            r0 = r3
            goto L11
        L10:
            r0 = r1
        L11:
            r2 = r12 & 1
            boolean r0 = r11.s(r2, r0)
            if (r0 == 0) goto L9f
            z0.E1 r0 = L0.q.f11351a
            java.lang.Object r2 = r11.y(r0)
            L0.n r2 = (L0.n) r2
            r4 = 1967007413(0x753e26b5, float:2.4104528E32)
            r11.P(r4)
            java.lang.Object[] r4 = new java.lang.Object[r1]
            L0.u r5 = L0.l.f11338e
            java.lang.Object r6 = r11.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r7) goto L3c
            L0.m r6 = new L0.m
            r8 = 0
            r6.<init>(r8)
            r11.t(r6)
        L3c:
            oi.a r6 = (p308oi.a) r6
            r8 = 384(0x180, float:5.38E-43)
            java.lang.Object r4 = L0.d.b(r4, r5, r6, r11, r8)
            L0.l r4 = (L0.l) r4
            java.lang.Object r5 = r11.y(r0)
            L0.n r5 = (L0.n) r5
            r4.f11341c = r5
            r11.Y(r1)
            java.lang.Object[] r5 = new java.lang.Object[]{r2}
            W.t0 r6 = new W.t0
            r8 = 0
            r6.<init>(r8)
            Aa.h r8 = new Aa.h
            r9 = 3
            r8.<init>(r2, r9, r4)
            L0.u r9 = new L0.u
            r9.<init>(r6, r8)
            boolean r6 = r11.C(r2)
            boolean r8 = r11.C(r4)
            r6 = r6 | r8
            java.lang.Object r8 = r11.A()
            if (r6 != 0) goto L77
            if (r8 != r7) goto L80
        L77:
            Ba.F r8 = new Ba.F
            r6 = 2
            r8.<init>(r2, r6, r4)
            r11.t(r8)
        L80:
            oi.a r8 = (p308oi.a) r8
            java.lang.Object r1 = L0.d.b(r5, r9, r8, r11, r1)
            W.v0 r1 = (W.v0) r1
            z0.P0 r0 = r0.b(r1)
            W.w0 r2 = new W.w0
            r4 = 0
            r2.<init>(r10, r1, r4)
            r1 = -412824043(0xffffffffe764ce15, float:-1.0805011E24)
            H0.h r1 = H0.i.c(r1, r3, r2, r11)
            r2 = 56
            p506z0.F.a(r0, r1, r11, r2)
            goto La2
        L9f:
            r11.I()
        La2:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto Lb0
            W.x0 r0 = new W.x0
            r1 = 0
            r0.<init>(r10, r12, r1)
            r11.f85921d = r0
        Lb0:
            return
    }

    public static java.util.concurrent.CompletableFuture d(p308oi.p r4) {
            ei.f r0 = p108ei.f.f57341a
            Nj.I r1 = Nj.I.DEFAULT
            r1.getClass()
            Nj.I r2 = Nj.I.LAZY
            if (r1 == r2) goto L31
            r2 = 1
            ei.e r0 = Nj.A.a(r0, r0, r2)
            Xj.c r2 = Nj.Y.f13596a
            if (r0 == r2) goto L20
            ei.d$a r3 = ei.d.a.f57340a
            ei.e$a r3 = r0.get(r3)
            if (r3 != 0) goto L20
            ei.e r0 = r0.plus(r2)
        L20:
            java.util.concurrent.CompletableFuture r2 = new java.util.concurrent.CompletableFuture
            r2.<init>()
            Sj.a r3 = new Sj.a
            r3.<init>(r0, r2)
            r2.handle(r3)
            r3.B0(r1, r3, r4)
            return r2
        L31:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r0 = " start is not supported"
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public static synchronized java.util.concurrent.Executor e() {
            java.lang.Class<C3.b> r0 = C3.C0984b.class
            monitor-enter(r0)
            java.util.concurrent.ExecutorService r1 = C3.C0984b.f1709b     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L19
            java.lang.String r1 = "ExoPlayer:BackgroundExecutor"
            int r2 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L17
            C3.Z r2 = new C3.Z     // Catch: java.lang.Throwable -> L17
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L17
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.newSingleThreadExecutor(r2)     // Catch: java.lang.Throwable -> L17
            C3.C0984b.f1709b = r1     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r1 = move-exception
            goto L1d
        L19:
            java.util.concurrent.ExecutorService r1 = C3.C0984b.f1709b     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            return r1
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r1
    }

    public static final java.lang.String f(java.lang.Object r0) {
            if (r0 == 0) goto Lb
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            return r0
        Lb:
            java.lang.String r0 = ""
            return r0
    }

    public static final p044bk.c h(java.lang.Object r4, p044bk.c... r5) {
            int r0 = r5.length     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            r1 = 0
            if (r0 != 0) goto L7
            java.lang.Class[] r0 = new java.lang.Class[r1]     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            goto L14
        L7:
            int r0 = r5.length     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            java.lang.Class[] r2 = new java.lang.Class[r0]     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
        La:
            if (r1 >= r0) goto L13
            java.lang.Class<bk.c> r3 = p044bk.c.class
            r2[r1] = r3     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            int r1 = r1 + 1
            goto La
        L13:
            r0 = r2
        L14:
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            java.lang.String r2 = "serializer"
            int r3 = r0.length     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r3)     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            java.lang.Class[] r0 = (java.lang.Class[]) r0     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            java.lang.reflect.Method r0 = r1.getDeclaredMethod(r2, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            int r1 = r5.length     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            java.lang.Object r4 = r0.invoke(r4, r5)     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            boolean r5 = r4 instanceof p044bk.c     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            if (r5 == 0) goto L4d
            bk.c r4 = (p044bk.c) r4     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.NoSuchMethodException -> L4d
            return r4
        L35:
            r4 = move-exception
            java.lang.Throwable r5 = r4.getCause()
            if (r5 == 0) goto L4c
            java.lang.reflect.InvocationTargetException r0 = new java.lang.reflect.InvocationTargetException
            java.lang.String r1 = r5.getMessage()
            if (r1 != 0) goto L48
            java.lang.String r1 = r4.getMessage()
        L48:
            r0.<init>(r5, r1)
            throw r0
        L4c:
            throw r4
        L4d:
            r4 = 0
            return r4
    }

    public static final void i(java.lang.Object r1, p308oi.a r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = "message"
            kotlin.jvm.internal.l.g(r2, r1)
            return
    }

    public static final void j(java.lang.Object r1, p308oi.a r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = "message"
            kotlin.jvm.internal.l.g(r2, r1)
            return
    }

    public static final long k(long r1, float r3) {
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 != 0) goto L16
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto Ld
            goto L16
        Ld:
            float r0 = V0.C2558y.d(r1)
            float r0 = r0 * r3
            long r1 = V0.C2558y.b(r1, r0)
        L16:
            return r1
    }

    public static final O1.k l(U0.d r4) {
            O1.k r0 = new O1.k
            float r1 = r4.f21745a
            int r1 = java.lang.Math.round(r1)
            float r2 = r4.f21746b
            int r2 = java.lang.Math.round(r2)
            float r3 = r4.f21747c
            int r3 = java.lang.Math.round(r3)
            float r4 = r4.f21748d
            int r4 = java.lang.Math.round(r4)
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static void m(com.google.android.gms.common.api.Status r1, java.lang.Object r2, Ve.l r3) {
            boolean r0 = r1.a0()
            if (r0 == 0) goto La
            r3.b(r2)
            return
        La:
            ke.b r1 = O2.j.g(r1)
            r3.a(r1)
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f1710a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.f()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.U4 r2 = com.google.android.gms.internal.measurement.U4.f53616b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.X4 r2 = (com.google.android.gms.internal.measurement.X4) r2
            boolean r2 = r2.b()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // com.airbnb.epoxy.i0
    public /* bridge */ /* synthetic */ void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            return
    }
}
