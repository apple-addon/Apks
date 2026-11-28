package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i4 extends J4.r.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.ref.WeakReference<J4.G2> f8625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J4.C1419k<android.os.IBinder> f8626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.Set<J4.C1452q2.e> f8627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Uf.k0 f8628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Uf.m0 f8629k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public J4.i4.g f8630m;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements J4.C1452q2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J4.InterfaceC1449q f8631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8632b;

        public a(J4.InterfaceC1449q r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f8631a = r1
                r0.f8632b = r2
                return
        }

        @Override // J4.C1452q2.d
        public final void B() {
                r0 = this;
                J4.q r0 = r0.f8631a
                com.apple.android.music.library3.librarypin.o.h(r0)
                return
        }

        @Override // J4.C1452q2.d
        public final void a(int r6, java.util.List<J4.C1394f> r7) throws android.os.RemoteException {
                r5 = this;
                r0 = 1
                r1 = 0
                int r2 = r5.f8632b
                r3 = 7
                J4.q r5 = r5.f8631a
                if (r2 < r3) goto L2d
                Uf.E$b r3 = Uf.E.f22670b
                Uf.E$a r3 = new Uf.E$a
                r3.<init>()
            L10:
                int r4 = r7.size()
                if (r1 >= r4) goto L25
                java.lang.Object r4 = r7.get(r1)
                J4.f r4 = (J4.C1394f) r4
                android.os.Bundle r4 = r4.o(r2)
                r3.c(r4)
                int r1 = r1 + r0
                goto L10
            L25:
                Uf.l0 r7 = r3.g()
                r5.R0(r6, r7)
                return
            L2d:
                r3 = 9
                Uf.l0 r7 = J4.C1394f.j(r7, r0, r0, r3)
                Uf.E$b r3 = Uf.E.f22670b
                Uf.E$a r3 = new Uf.E$a
                r3.<init>()
            L3a:
                int r4 = r7.size()
                if (r1 >= r4) goto L4f
                java.lang.Object r4 = r7.get(r1)
                J4.f r4 = (J4.C1394f) r4
                android.os.Bundle r4 = r4.o(r2)
                r3.c(r4)
                int r1 = r1 + r0
                goto L3a
            L4f:
                Uf.l0 r7 = r3.g()
                r5.G(r6, r7)
                return
        }

        @Override // J4.C1452q2.d
        public final void b(int r1, J4.u4 r2, boolean r3, boolean r4, int r5) throws android.os.RemoteException {
                r0 = this;
                J4.u4 r2 = r2.a(r3, r4)
                android.os.Bundle r2 = r2.c(r5)
                J4.q r0 = r0.f8631a
                r0.M2(r1, r2)
                return
        }

        @Override // J4.C1452q2.d
        public final void c(int r1, J4.v4 r2) throws android.os.RemoteException {
                r0 = this;
                android.os.Bundle r2 = r2.b()
                J4.q r0 = r0.f8631a
                r0.L1(r1, r2)
                return
        }

        @Override // J4.C1452q2.d
        public final void d(int r1, J4.s4 r2, z3.F.a r3) throws android.os.RemoteException {
                r0 = this;
                android.os.Bundle r2 = r2.b()
                android.os.Bundle r3 = r3.c()
                J4.q r0 = r0.f8631a
                r0.Y2(r1, r2, r3)
                return
        }

        @Override // J4.C1452q2.d
        public final void e(int r1, J4.r4 r2, android.os.Bundle r3) throws android.os.RemoteException {
                r0 = this;
                android.os.Bundle r2 = r2.b()
                J4.q r0 = r0.f8631a
                r0.P2(r1, r2, r3)
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                r2 = 1
                return r2
            L4:
                if (r3 == 0) goto L22
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<J4.i4$a> r1 = J4.i4.a.class
                if (r0 == r1) goto Lf
                goto L22
            Lf:
                J4.i4$a r3 = (J4.i4.a) r3
                J4.q r2 = r2.f8631a
                android.os.IBinder r2 = r2.asBinder()
                J4.q r3 = r3.f8631a
                android.os.IBinder r3 = r3.asBinder()
                boolean r2 = java.util.Objects.equals(r2, r3)
                return r2
            L22:
                r2 = 0
                return r2
        }

        @Override // J4.C1452q2.d
        public final void f(int r1, android.os.Bundle r2) throws android.os.RemoteException {
                r0 = this;
                J4.q r0 = r0.f8631a
                r0.z3(r1, r2)
                return
        }

        @Override // J4.C1452q2.d
        public final void g(int r1, int r2, J4.A1.a r3, java.lang.String r4) throws android.os.RemoteException {
                r0 = this;
                if (r3 != 0) goto L4
                r3 = 0
                goto L8
            L4:
                android.os.Bundle r3 = r3.b()
            L8:
                J4.q r0 = r0.f8631a
                r0.O2(r1, r2, r3, r4)
                return
        }

        @Override // J4.C1452q2.d
        public final void h(int r1, z3.F.a r2) throws android.os.RemoteException {
                r0 = this;
                android.os.Bundle r2 = r2.c()
                J4.q r0 = r0.f8631a
                r0.J2(r1, r2)
                return
        }

        public final int hashCode() {
                r0 = this;
                J4.q r0 = r0.f8631a
                android.os.IBinder r0 = r0.asBinder()
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                int r0 = java.util.Objects.hash(r0)
                return r0
        }

        @Override // J4.C1452q2.d
        public final void i(int r1, int r2, J4.A1.a r3, java.lang.String r4) throws android.os.RemoteException {
                r0 = this;
                if (r3 != 0) goto L4
                r3 = 0
                goto L8
            L4:
                android.os.Bundle r3 = r3.b()
            L8:
                J4.q r0 = r0.f8631a
                r0.t3(r1, r2, r3, r4)
                return
        }

        @Override // J4.C1452q2.d
        public final void j(int r6, J4.m4 r7, z3.F.a r8, boolean r9, boolean r10) throws android.os.RemoteException {
                r5 = this;
                r0 = 0
                r1 = 1
                int r2 = r5.f8632b
                if (r2 == 0) goto L8
                r3 = r1
                goto L9
            L8:
                r3 = r0
            L9:
                F3.m.y(r3)
                if (r9 != 0) goto L19
                r3 = 17
                boolean r3 = r8.a(r3)
                if (r3 != 0) goto L17
                goto L19
            L17:
                r3 = r0
                goto L1a
            L19:
                r3 = r1
            L1a:
                if (r10 != 0) goto L24
                r4 = 30
                boolean r4 = r8.a(r4)
                if (r4 != 0) goto L25
            L24:
                r0 = r1
            L25:
                r4 = 2
                J4.q r5 = r5.f8631a
                if (r2 < r4) goto L5b
                J4.m4 r7 = r7.q(r8, r9, r10)
                boolean r8 = r5 instanceof J4.BinderC1495z1
                if (r8 == 0) goto L42
                android.os.Bundle r8 = new android.os.Bundle
                r8.<init>()
                J4.m4$b r9 = new J4.m4$b
                r9.<init>(r7)
                java.lang.String r7 = J4.m4.f8788o0
                r8.putBinder(r7, r9)
                goto L46
            L42:
                android.os.Bundle r8 = r7.t(r2)
            L46:
                J4.m4$a r7 = new J4.m4$a
                android.os.Bundle r7 = new android.os.Bundle
                r7.<init>()
                java.lang.String r9 = J4.m4.a.f8822d
                r7.putBoolean(r9, r3)
                java.lang.String r9 = J4.m4.a.f8823e
                r7.putBoolean(r9, r0)
                r5.Q2(r6, r8, r7)
                return
            L5b:
                J4.m4 r7 = r7.q(r8, r9, r1)
                android.os.Bundle r7 = r7.t(r2)
                r5.C3(r6, r7, r3)
                return
        }

        @Override // J4.C1452q2.d
        public final void k(int r10, J4.C1468u<?> r11) throws android.os.RemoteException {
                r9 = this;
                r0 = 1
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                java.lang.String r2 = J4.C1468u.f9018g
                int r3 = r11.f9023a
                r1.putInt(r2, r3)
                java.lang.String r2 = J4.C1468u.f9019h
                long r3 = r11.f9024b
                r1.putLong(r2, r3)
                J4.A1$a r2 = r11.f9027e
                if (r2 == 0) goto L21
                android.os.Bundle r2 = r2.b()
                java.lang.String r3 = J4.C1468u.f9020i
                r1.putBundle(r3, r2)
            L21:
                J4.t4 r2 = r11.f9028f
                if (r2 == 0) goto L2e
                android.os.Bundle r2 = r2.b()
                java.lang.String r3 = J4.C1468u.l
                r1.putBundle(r3, r2)
            L2e:
                java.lang.String r2 = J4.C1468u.f9022k
                int r3 = r11.f9026d
                r1.putInt(r2, r3)
                V r11 = r11.f9025c
                if (r11 != 0) goto L3a
                goto L80
            L3a:
                if (r3 == r0) goto L86
                java.lang.String r2 = J4.C1468u.f9021j
                r4 = 2
                r5 = 0
                int r6 = r9.f8632b
                if (r3 == r4) goto L77
                r4 = 3
                if (r3 == r4) goto L4b
                r11 = 4
                if (r3 == r11) goto L86
                goto L80
            L4b:
                z3.i r3 = new z3.i
                Uf.E r11 = (Uf.E) r11
                Uf.E$b r4 = Uf.E.f22670b
                Uf.E$a r4 = new Uf.E$a
                r4.<init>()
                r7 = r5
            L57:
                int r8 = r11.size()
                if (r7 >= r8) goto L6c
                java.lang.Object r8 = r11.get(r7)
                z3.w r8 = (p509z3.C7059w) r8
                android.os.Bundle r8 = r8.d(r6, r5)
                r4.c(r8)
                int r7 = r7 + r0
                goto L57
            L6c:
                Uf.l0 r11 = r4.g()
                r3.<init>(r11)
                r1.putBinder(r2, r3)
                goto L80
            L77:
                z3.w r11 = (p509z3.C7059w) r11
                android.os.Bundle r11 = r11.d(r6, r5)
                r1.putBundle(r2, r11)
            L80:
                J4.q r9 = r9.f8631a
                r9.W0(r10, r1)
                return
            L86:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>()
                throw r9
        }

        @Override // J4.C1452q2.d
        public final void w(int r1) throws android.os.RemoteException {
                r0 = this;
                J4.q r0 = r0.f8631a
                r0.w(r1)
                return
        }

        @Override // J4.C1452q2.d
        public final void y(int r1, int r2, int r3) throws android.os.RemoteException {
                r0 = this;
                J4.q r0 = r0.f8631a
                r0.y(r1, r2, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(J4.n4 r1, J4.C1452q2.e r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void b(J4.n4 r1, J4.C1452q2.e r2, java.util.List<p509z3.C7059w> r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(J4.n4 r1, J4.C1452q2.f r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zf.q<J4.v4> f8633a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f<T, K extends J4.G2> {
        T g(K r1, J4.C1452q2.e r2, int r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g implements android.view.SurfaceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.Surface f8634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.graphics.Rect f8635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.view.SurfaceHolder.Callback f8636c;

        public g(android.view.Surface r2) {
                r1 = this;
                r1.<init>()
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r1.f8635b = r0
                r1.f8634a = r2
                return
        }

        public g(android.view.Surface r2, int r3, int r4) {
                r1 = this;
                r1.<init>()
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r1.f8635b = r0
                r1.f8634a = r2
                r1 = 0
                r0.set(r1, r1, r3, r4)
                return
        }

        @Override // android.view.SurfaceHolder
        public final void addCallback(android.view.SurfaceHolder.Callback r1) {
                r0 = this;
                r0.f8636c = r1
                return
        }

        @Override // android.view.SurfaceHolder
        public final android.view.Surface getSurface() {
                r0 = this;
                android.view.Surface r0 = r0.f8634a
                return r0
        }

        @Override // android.view.SurfaceHolder
        public final android.graphics.Rect getSurfaceFrame() {
                r0 = this;
                android.graphics.Rect r0 = r0.f8635b
                return r0
        }

        @Override // android.view.SurfaceHolder
        public final boolean isCreating() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.view.SurfaceHolder
        public final android.graphics.Canvas lockCanvas() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // android.view.SurfaceHolder
        public final android.graphics.Canvas lockCanvas(android.graphics.Rect r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // android.view.SurfaceHolder
        public final void removeCallback(android.view.SurfaceHolder.Callback r2) {
                r1 = this;
                android.view.SurfaceHolder$Callback r0 = r1.f8636c
                if (r0 != r2) goto L7
                r2 = 0
                r1.f8636c = r2
            L7:
                return
        }

        @Override // android.view.SurfaceHolder
        public final void setFixedSize(int r3, int r4) {
                r2 = this;
                android.graphics.Rect r0 = r2.f8635b
                r1 = 0
                r0.set(r1, r1, r3, r4)
                android.view.SurfaceHolder$Callback r0 = r2.f8636c
                if (r0 == 0) goto Le
                r1 = 1
                r0.surfaceChanged(r2, r1, r3, r4)
            Le:
                return
        }

        @Override // android.view.SurfaceHolder
        public final void setFormat(int r1) {
                r0 = this;
                return
        }

        @Override // android.view.SurfaceHolder
        public final void setKeepScreenOn(boolean r1) {
                r0 = this;
                return
        }

        @Override // android.view.SurfaceHolder
        public final void setSizeFromLayout() {
                r0 = this;
                return
        }

        @Override // android.view.SurfaceHolder
        public final void setType(int r1) {
                r0 = this;
                return
        }

        @Override // android.view.SurfaceHolder
        public final void unlockCanvasAndPost(android.graphics.Canvas r1) {
                r0 = this;
                return
        }
    }

    public i4(J4.G2 r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "androidx.media3.session.IMediaSession"
            r1.attachInterface(r1, r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f8625g = r0
            J4.k r0 = new J4.k
            r0.<init>(r2)
            r1.f8626h = r0
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.Set r2 = java.util.Collections.synchronizedSet(r2)
            r1.f8627i = r2
            Uf.k0<java.lang.Object, java.lang.Object> r2 = Uf.k0.f22814j
            r1.f8628j = r2
            Uf.m0 r2 = Uf.m0.f22823g
            r1.f8629k = r2
            return
    }

    public static void Q3(J4.G2 r1, J4.C1452q2.e r2, int r3, J4.v4 r4) {
            J4.q2$d r0 = r2.f8960d     // Catch: android.os.RemoteException -> Lf
            r0.getClass()     // Catch: android.os.RemoteException -> Lf
            r0.c(r3, r4)     // Catch: android.os.RemoteException -> Lf
            J4.G2$c r1 = r1.f8079c     // Catch: android.os.RemoteException -> Lf
            r3 = 1
            r1.a(r3, r3)     // Catch: android.os.RemoteException -> Lf
            return
        Lf:
            r1 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to send result to controller "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            C3.C1005x.h(r2, r1)
            return
    }

    public static D9.o R3(C3.InterfaceC0997o r2) {
            J4.G0 r0 = new J4.G0
            r1 = 3
            r0.<init>(r2, r1)
            D9.o r2 = new D9.o
            r1 = 3
            r2.<init>(r0, r1)
            return r2
    }

    public static <T, K extends J4.G2> Zf.q<java.lang.Void> j1(K r1, J4.C1452q2.e r2, int r3, J4.i4.f<Zf.q<T>, K> r4, C3.InterfaceC0997o<Zf.q<T>> r5) {
            boolean r0 = r1.p()
            if (r0 == 0) goto L9
            Zf.o r1 = Zf.o.f28426b
            return r1
        L9:
            java.lang.Object r2 = r4.g(r1, r2, r3)
            Zf.q r2 = (Zf.q) r2
            Zf.v r3 = new Zf.v
            r3.<init>()
            J4.f4 r4 = new J4.f4
            r4.<init>(r1, r3, r5, r2)
            Zf.h r1 = Zf.h.INSTANCE
            r2.o(r4, r1)
            return r3
    }

    public final <K extends J4.G2> void A(J4.InterfaceC1449q r12, int r13, J4.r4 r14, int r15, J4.i4.f<Zf.q<java.lang.Void>, K> r16) {
            r11 = this;
            long r1 = android.os.Binder.clearCallingIdentity()
            java.lang.ref.WeakReference<J4.G2> r0 = r11.f8625g     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L3a
            r7 = r0
            J4.G2 r7 = (J4.G2) r7     // Catch: java.lang.Throwable -> L3a
            if (r7 == 0) goto L3d
            boolean r0 = r7.p()     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L16
            goto L3d
        L16:
            J4.k<android.os.IBinder> r0 = r11.f8626h     // Catch: java.lang.Throwable -> L3a
            android.os.IBinder r12 = r12.asBinder()     // Catch: java.lang.Throwable -> L3a
            J4.q2$e r5 = r0.g(r12)     // Catch: java.lang.Throwable -> L3a
            if (r5 != 0) goto L26
            android.os.Binder.restoreCallingIdentity(r1)
            return
        L26:
            android.os.Handler r12 = r7.l     // Catch: java.lang.Throwable -> L3a
            J4.U3 r3 = new J4.U3     // Catch: java.lang.Throwable -> L3a
            r4 = r11
            r8 = r13
            r6 = r14
            r9 = r15
            r10 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L3a
            C3.d0.S(r12, r3)     // Catch: java.lang.Throwable -> L3a
            android.os.Binder.restoreCallingIdentity(r1)
            return
        L3a:
            r0 = move-exception
            r11 = r0
            goto L41
        L3d:
            android.os.Binder.restoreCallingIdentity(r1)
            return
        L41:
            android.os.Binder.restoreCallingIdentity(r1)
            throw r11
    }

    @Override // J4.r
    public final void A2(J4.InterfaceC1449q r2, int r3, boolean r4, int r5) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.O3 r0 = new J4.O3
            r0.<init>(r4, r5)
            D9.o r4 = R3(r0)
            r5 = 34
            r1.O3(r2, r3, r5, r4)
            return
    }

    @Override // J4.r
    public final void B1(J4.InterfaceC1449q r3, int r4, int r5, android.os.Bundle r6) {
            r2 = this;
            if (r3 == 0) goto L3c
            if (r6 == 0) goto L3c
            if (r5 >= 0) goto L7
            goto L3c
        L7:
            J4.k<android.os.IBinder> r0 = r2.f8626h
            android.os.IBinder r3 = r3.asBinder()
            J4.q2$e r3 = r0.g(r3)
            if (r3 != 0) goto L14
            goto L3c
        L14:
            int r0 = r3.f8959c     // Catch: java.lang.RuntimeException -> L36
            z3.w r6 = p509z3.C7059w.b(r0, r6)     // Catch: java.lang.RuntimeException -> L36
            G8.g r0 = new G8.g
            r1 = 2
            r0.<init>(r6, r1)
            J4.x3 r6 = new J4.x3
            r6.<init>(r2, r5)
            J4.X3 r5 = new J4.X3
            r5.<init>(r0, r6)
            Fd.b r6 = new Fd.b
            r0 = 4
            r6.<init>(r5, r0)
            r5 = 20
            r2.P3(r3, r4, r5, r6)
            return
        L36:
            r2 = move-exception
            java.lang.String r3 = "Ignoring malformed Bundle for MediaItem"
            C3.C1005x.h(r3, r2)
        L3c:
            return
    }

    @Override // J4.r
    public final void B2(J4.InterfaceC1449q r2, int r3, android.os.Bundle r4, long r5) {
            r1 = this;
            if (r2 == 0) goto L39
            if (r4 != 0) goto L5
            goto L39
        L5:
            J4.k<android.os.IBinder> r0 = r1.f8626h
            android.os.IBinder r2 = r2.asBinder()
            J4.q2$e r2 = r0.g(r2)
            if (r2 != 0) goto L12
            goto L39
        L12:
            int r0 = r2.f8959c     // Catch: java.lang.RuntimeException -> L33
            z3.w r4 = p509z3.C7059w.b(r0, r4)     // Catch: java.lang.RuntimeException -> L33
            J4.P3 r0 = new J4.P3
            r0.<init>(r4, r5)
            J3.r r4 = new J3.r
            r4.<init>()
            J4.x2 r5 = new J4.x2
            r5.<init>(r0, r4)
            Fd.b r4 = new Fd.b
            r6 = 4
            r4.<init>(r5, r6)
            r5 = 31
            r1.P3(r2, r3, r5, r4)
            return
        L33:
            r1 = move-exception
            java.lang.String r2 = "Ignoring malformed Bundle for MediaItem"
            C3.C1005x.h(r2, r1)
        L39:
            return
    }

    @Override // J4.r
    public final void B3(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            I.W r0 = new I.W
            r1 = 2
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 26
            r2.O3(r3, r4, r1, r0)
            return
    }

    @Override // J4.r
    public final void F(J4.InterfaceC1449q r3, int r4, int r5) {
            r2 = this;
            if (r3 == 0) goto L15
            if (r5 >= 0) goto L5
            goto L15
        L5:
            J4.T3 r0 = new J4.T3
            r0.<init>(r2, r5)
            D9.o r5 = new D9.o
            r1 = 3
            r5.<init>(r0, r1)
            r0 = 20
            r2.O3(r3, r4, r0, r5)
        L15:
            return
    }

    @Override // J4.r
    public final void F1(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L1d
        L3:
            J4.k<android.os.IBinder> r0 = r2.f8626h
            android.os.IBinder r3 = r3.asBinder()
            J4.q2$e r3 = r0.g(r3)
            if (r3 == 0) goto L1d
            H4.a r0 = new H4.a
            r0.<init>()
            D9.o r0 = R3(r0)
            r1 = 11
            r2.P3(r3, r4, r1, r0)
        L1d:
            return
    }

    @Override // J4.r
    public final void G2(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            J3.I r0 = new J3.I
            r1 = 1
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 2
            r2.O3(r3, r4, r1, r0)
            return
    }

    @Override // J4.r
    public final void H(J4.InterfaceC1449q r5, int r6) {
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            long r0 = android.os.Binder.clearCallingIdentity()
            java.lang.ref.WeakReference<J4.G2> r6 = r4.f8625g     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L27
            J4.G2 r6 = (J4.G2) r6     // Catch: java.lang.Throwable -> L27
            if (r6 == 0) goto L29
            boolean r2 = r6.p()     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L18
            goto L29
        L18:
            android.os.Handler r6 = r6.l     // Catch: java.lang.Throwable -> L27
            I3.Z r2 = new I3.Z     // Catch: java.lang.Throwable -> L27
            r3 = 1
            r2.<init>(r4, r3, r5)     // Catch: java.lang.Throwable -> L27
            C3.d0.S(r6, r2)     // Catch: java.lang.Throwable -> L27
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L27:
            r4 = move-exception
            goto L2d
        L29:
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L2d:
            android.os.Binder.restoreCallingIdentity(r0)
            throw r4
    }

    @Override // J4.r
    public final void H0(J4.InterfaceC1449q r2, int r3, int r4, long r5) {
            r1 = this;
            if (r2 == 0) goto L15
            if (r4 >= 0) goto L5
            goto L15
        L5:
            J4.v3 r0 = new J4.v3
            r0.<init>(r1, r4, r5)
            D9.o r4 = new D9.o
            r5 = 3
            r4.<init>(r0, r5)
            r5 = 10
            r1.O3(r2, r3, r5, r4)
        L15:
            return
    }

    @Override // J4.r
    public final void H1(J4.InterfaceC1449q r2, int r3, int r4, int r5) {
            r1 = this;
            if (r2 == 0) goto L17
            if (r4 < 0) goto L17
            if (r5 >= r4) goto L7
            goto L17
        L7:
            J4.D0 r0 = new J4.D0
            r0.<init>(r4, r5, r1)
            D9.o r4 = new D9.o
            r5 = 3
            r4.<init>(r0, r5)
            r5 = 20
            r1.O3(r2, r3, r5, r4)
        L17:
            return
    }

    @Override // J4.r
    public final void I1(J4.InterfaceC1449q r5, int r6, android.os.IBinder r7, boolean r8) {
            r4 = this;
            if (r5 == 0) goto L5e
            if (r7 != 0) goto L5
            goto L5e
        L5:
            J4.k<android.os.IBinder> r0 = r4.f8626h
            android.os.IBinder r5 = r5.asBinder()
            J4.q2$e r5 = r0.g(r5)
            if (r5 != 0) goto L12
            goto L5e
        L12:
            Uf.E r7 = p509z3.BinderC7046i.a(r7)     // Catch: java.lang.RuntimeException -> L58
            Uf.E$b r0 = Uf.E.f22670b     // Catch: java.lang.RuntimeException -> L58
            Uf.E$a r0 = new Uf.E$a     // Catch: java.lang.RuntimeException -> L58
            r0.<init>()     // Catch: java.lang.RuntimeException -> L58
            r1 = 0
        L1e:
            int r2 = r7.size()     // Catch: java.lang.RuntimeException -> L58
            if (r1 >= r2) goto L39
            java.lang.Object r2 = r7.get(r1)     // Catch: java.lang.RuntimeException -> L58
            android.os.Bundle r2 = (android.os.Bundle) r2     // Catch: java.lang.RuntimeException -> L58
            r2.getClass()     // Catch: java.lang.RuntimeException -> L58
            int r3 = r5.f8959c     // Catch: java.lang.RuntimeException -> L58
            z3.w r2 = p509z3.C7059w.b(r3, r2)     // Catch: java.lang.RuntimeException -> L58
            r0.c(r2)     // Catch: java.lang.RuntimeException -> L58
            int r1 = r1 + 1
            goto L1e
        L39:
            Uf.l0 r7 = r0.g()     // Catch: java.lang.RuntimeException -> L58
            J4.Y3 r0 = new J4.Y3
            r0.<init>(r7, r8)
            J3.r r7 = new J3.r
            r7.<init>()
            J4.x2 r8 = new J4.x2
            r8.<init>(r0, r7)
            Fd.b r7 = new Fd.b
            r0 = 4
            r7.<init>(r8, r0)
            r8 = 20
            r4.P3(r5, r6, r8, r7)
            return
        L58:
            r4 = move-exception
            java.lang.String r5 = "Ignoring malformed Bundle for MediaItem"
            C3.C1005x.h(r5, r4)
        L5e:
            return
    }

    @Override // J4.r
    public final void I2(J4.InterfaceC1449q r2, int r3, boolean r4) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.t3 r0 = new J4.t3
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r0 = 1
            r1.O3(r2, r3, r0, r4)
            return
    }

    @Override // J4.r
    public final void J1(J4.InterfaceC1449q r5, int r6, int r7, int r8, android.os.IBinder r9) {
            r4 = this;
            if (r5 == 0) goto L63
            if (r9 == 0) goto L63
            if (r7 < 0) goto L63
            if (r8 >= r7) goto L9
            goto L63
        L9:
            J4.k<android.os.IBinder> r0 = r4.f8626h
            android.os.IBinder r5 = r5.asBinder()
            J4.q2$e r5 = r0.g(r5)
            if (r5 != 0) goto L16
            goto L63
        L16:
            Uf.E r9 = p509z3.BinderC7046i.a(r9)     // Catch: java.lang.RuntimeException -> L5d
            Uf.E$b r0 = Uf.E.f22670b     // Catch: java.lang.RuntimeException -> L5d
            Uf.E$a r0 = new Uf.E$a     // Catch: java.lang.RuntimeException -> L5d
            r0.<init>()     // Catch: java.lang.RuntimeException -> L5d
            r1 = 0
        L22:
            int r2 = r9.size()     // Catch: java.lang.RuntimeException -> L5d
            if (r1 >= r2) goto L3d
            java.lang.Object r2 = r9.get(r1)     // Catch: java.lang.RuntimeException -> L5d
            android.os.Bundle r2 = (android.os.Bundle) r2     // Catch: java.lang.RuntimeException -> L5d
            r2.getClass()     // Catch: java.lang.RuntimeException -> L5d
            int r3 = r5.f8959c     // Catch: java.lang.RuntimeException -> L5d
            z3.w r2 = p509z3.C7059w.b(r3, r2)     // Catch: java.lang.RuntimeException -> L5d
            r0.c(r2)     // Catch: java.lang.RuntimeException -> L5d
            int r1 = r1 + 1
            goto L22
        L3d:
            Uf.l0 r9 = r0.g()     // Catch: java.lang.RuntimeException -> L5d
            Fd.b r0 = new Fd.b
            r1 = 3
            r0.<init>(r9, r1)
            J4.q3 r9 = new J4.q3
            r9.<init>(r4, r7, r8)
            J4.X3 r7 = new J4.X3
            r7.<init>(r0, r9)
            Fd.b r8 = new Fd.b
            r9 = 4
            r8.<init>(r7, r9)
            r7 = 20
            r4.P3(r5, r6, r7, r8)
            return
        L5d:
            r4 = move-exception
            java.lang.String r5 = "Ignoring malformed Bundle for MediaItem"
            C3.C1005x.h(r5, r4)
        L63:
            return
    }

    @Override // J4.r
    public final void K1(J4.InterfaceC1449q r8, int r9, android.os.Bundle r10, android.os.Bundle r11, boolean r12) {
            r7 = this;
            android.os.Bundle r11 = C3.d0.n(r11)
            if (r8 == 0) goto L74
            if (r10 == 0) goto L74
            if (r11 != 0) goto Lc
            goto L74
        Lc:
            J4.r4 r3 = J4.r4.a(r10)     // Catch: java.lang.RuntimeException -> L6d
            java.lang.String r10 = r3.f8990b
            boolean r10 = J4.C1394f.n(r10)
            if (r10 == 0) goto L5a
            long r10 = android.os.Binder.clearCallingIdentity()
            java.lang.ref.WeakReference<J4.G2> r12 = r7.f8625g     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r12 = r12.get()     // Catch: java.lang.Throwable -> L4f
            r4 = r12
            J4.G2 r4 = (J4.G2) r4     // Catch: java.lang.Throwable -> L4f
            if (r4 == 0) goto L52
            boolean r12 = r4.p()     // Catch: java.lang.Throwable -> L4f
            if (r12 == 0) goto L2e
            goto L52
        L2e:
            J4.k<android.os.IBinder> r12 = r7.f8626h     // Catch: java.lang.Throwable -> L4f
            android.os.IBinder r0 = r8.asBinder()     // Catch: java.lang.Throwable -> L4f
            J4.q2$e r2 = r12.g(r0)     // Catch: java.lang.Throwable -> L4f
            if (r2 != 0) goto L3e
            android.os.Binder.restoreCallingIdentity(r10)
            return
        L3e:
            android.os.Handler r12 = r4.l     // Catch: java.lang.Throwable -> L4f
            J4.W3 r0 = new J4.W3     // Catch: java.lang.Throwable -> L4f
            r1 = r7
            r6 = r8
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4f
            C3.d0.S(r12, r0)     // Catch: java.lang.Throwable -> L4f
            android.os.Binder.restoreCallingIdentity(r10)
            return
        L4f:
            r0 = move-exception
            r7 = r0
            goto L56
        L52:
            android.os.Binder.restoreCallingIdentity(r10)
            return
        L56:
            android.os.Binder.restoreCallingIdentity(r10)
            throw r7
        L5a:
            r0 = r7
            r1 = r8
            r2 = r9
            J4.z3 r7 = new J4.z3
            r7.<init>(r12, r3, r11)
            Fd.b r5 = new Fd.b
            r8 = 4
            r5.<init>(r7, r8)
            r4 = 0
            r0.A(r1, r2, r3, r4, r5)
            return
        L6d:
            r0 = move-exception
            r7 = r0
            java.lang.String r8 = "Ignoring malformed Bundle for SessionCommand"
            C3.C1005x.h(r8, r7)
        L74:
            return
    }

    @Override // J4.r
    public final void L(J4.InterfaceC1449q r2, int r3, android.view.Surface r4, int r5, int r6) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.w3 r0 = new J4.w3
            r0.<init>(r1, r4, r5, r6)
            D9.o r4 = R3(r0)
            r5 = 27
            r1.O3(r2, r3, r5, r4)
            return
    }

    @Override // J4.r
    public final void L3(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L1e
        L3:
            J4.k<android.os.IBinder> r0 = r2.f8626h
            android.os.IBinder r3 = r3.asBinder()
            J4.q2$e r3 = r0.g(r3)
            if (r3 == 0) goto L1e
            Hd.b r0 = new Hd.b
            r1 = 2
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 9
            r2.P3(r3, r4, r1, r0)
        L1e:
            return
    }

    @Override // J4.r
    public final void M(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            J3.y r0 = new J3.y
            r0.<init>()
            D9.o r0 = R3(r0)
            r1 = 6
            r2.O3(r3, r4, r1, r0)
            return
    }

    public final int M3(J4.C1452q2.e r3, J4.n4 r4, int r5) {
            r2 = this;
            r0 = 17
            boolean r1 = r4.h(r0)
            if (r1 == 0) goto L1e
            J4.k<android.os.IBinder> r2 = r2.f8626h
            boolean r0 = r2.l(r3, r0)
            if (r0 != 0) goto L1e
            r0 = 16
            boolean r2 = r2.l(r3, r0)
            if (r2 == 0) goto L1e
            int r2 = r4.Z()
            int r2 = r2 + r5
            return r2
        L1e:
            return r5
    }

    @Override // J4.r
    public final void N2(J4.InterfaceC1449q r2, int r3, int r4, int r5) {
            r1 = this;
            if (r2 == 0) goto L15
            if (r4 < 0) goto L15
            if (r5 >= 0) goto L7
            goto L15
        L7:
            J4.Q3 r0 = new J4.Q3
            r0.<init>(r4, r5)
            D9.o r4 = R3(r0)
            r5 = 20
            r1.O3(r2, r3, r5, r4)
        L15:
            return
    }

    public final void N3(J4.C1452q2.e r3, int r4) {
            r2 = this;
            J4.Q0 r0 = new J4.Q0
            r0.<init>(r2, r3)
            D9.o r0 = R3(r0)
            r1 = 1
            r2.P3(r3, r4, r1, r0)
            return
    }

    @Override // J4.r
    public final void O(J4.InterfaceC1449q r4, int r5, android.os.Bundle r6) {
            r3 = this;
            if (r4 == 0) goto L2e
            if (r6 != 0) goto L5
            goto L2e
        L5:
            java.lang.String r0 = p509z3.E.f86452e     // Catch: java.lang.RuntimeException -> L28
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r6.getFloat(r0, r1)     // Catch: java.lang.RuntimeException -> L28
            java.lang.String r2 = p509z3.E.f86453f     // Catch: java.lang.RuntimeException -> L28
            float r6 = r6.getFloat(r2, r1)     // Catch: java.lang.RuntimeException -> L28
            z3.E r1 = new z3.E     // Catch: java.lang.RuntimeException -> L28
            r1.<init>(r0, r6)     // Catch: java.lang.RuntimeException -> L28
            G8.r r6 = new G8.r
            r0 = 5
            r6.<init>(r1, r0)
            D9.o r6 = R3(r6)
            r0 = 13
            r3.O3(r4, r5, r0, r6)
            return
        L28:
            r3 = move-exception
            java.lang.String r4 = "Ignoring malformed Bundle for PlaybackParameters"
            C3.C1005x.h(r4, r3)
        L2e:
            return
    }

    @Override // J4.r
    public final void O0(J4.InterfaceC1449q r3, int r4, int r5) {
            r2 = this;
            if (r3 == 0) goto L15
            if (r5 >= 0) goto L5
            goto L15
        L5:
            J4.s3 r0 = new J4.s3
            r0.<init>(r2, r5)
            D9.o r5 = new D9.o
            r1 = 3
            r5.<init>(r0, r1)
            r0 = 10
            r2.O3(r3, r4, r0, r5)
        L15:
            return
    }

    public final void O3(J4.InterfaceC1449q r2, int r3, int r4, D9.o r5) {
            r1 = this;
            J4.k<android.os.IBinder> r0 = r1.f8626h
            android.os.IBinder r2 = r2.asBinder()
            J4.q2$e r2 = r0.g(r2)
            if (r2 == 0) goto Lf
            r1.P3(r2, r3, r4, r5)
        Lf:
            return
    }

    @Override // J4.r
    public final void P0(J4.InterfaceC1449q r7, int r8, android.os.Bundle r9, android.os.Bundle r10) {
            r6 = this;
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.K1(r1, r2, r3, r4, r5)
            return
    }

    public final <K extends J4.G2> void P3(J4.C1452q2.e r11, int r12, int r13, J4.i4.f<Zf.q<java.lang.Void>, K> r14) {
            r10 = this;
            long r1 = android.os.Binder.clearCallingIdentity()
            java.lang.ref.WeakReference<J4.G2> r0 = r10.f8625g     // Catch: java.lang.Throwable -> L29
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L29
            r7 = r0
            J4.G2 r7 = (J4.G2) r7     // Catch: java.lang.Throwable -> L29
            if (r7 == 0) goto L2c
            boolean r0 = r7.p()     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L16
            goto L2c
        L16:
            android.os.Handler r0 = r7.l     // Catch: java.lang.Throwable -> L29
            J4.V3 r3 = new J4.V3     // Catch: java.lang.Throwable -> L29
            r4 = r10
            r5 = r11
            r8 = r12
            r6 = r13
            r9 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L29
            C3.d0.S(r0, r3)     // Catch: java.lang.Throwable -> L29
            android.os.Binder.restoreCallingIdentity(r1)
            return
        L29:
            r0 = move-exception
            r10 = r0
            goto L30
        L2c:
            android.os.Binder.restoreCallingIdentity(r1)
            return
        L30:
            android.os.Binder.restoreCallingIdentity(r1)
            throw r10
    }

    @Override // J4.r
    public final void S(J4.InterfaceC1449q r2, int r3, int r4, int r5) {
            r1 = this;
            if (r2 == 0) goto L13
            if (r4 >= 0) goto L5
            goto L13
        L5:
            J4.J3 r0 = new J4.J3
            r0.<init>(r4, r5)
            D9.o r4 = R3(r0)
            r5 = 33
            r1.O3(r2, r3, r5, r4)
        L13:
            return
    }

    public final J4.m4 S3(J4.m4 r10) {
            r9 = this;
            z3.Q r0 = r10.f8795F
            Uf.E<z3.Q$a> r0 = r0.f86676a
            Uf.B$a r1 = new Uf.B$a
            r2 = 4
            r1.<init>(r2)
            Uf.G$a r2 = Uf.G.a()
            r3 = 0
            r4 = r3
        L10:
            int r5 = r0.size()
            if (r4 >= r5) goto L57
            java.lang.Object r5 = r0.get(r4)
            z3.Q$a r5 = (z3.Q.a) r5
            z3.N r5 = r5.f86682b
            Uf.k0 r6 = r9.f8628j
            java.lang.Object r6 = r6.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L4c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r7 = r9.l
            int r8 = r7 + 1
            r9.l = r8
            int r8 = C3.d0.f1720a
            r8 = 36
            java.lang.String r7 = java.lang.Integer.toString(r7, r8)
            r6.append(r7)
            java.lang.String r7 = "-"
            r6.append(r7)
            java.lang.String r7 = r5.f86551b
            r6.append(r7)
            java.lang.String r6 = r6.toString()
        L4c:
            r1.h(r5, r6)
            java.lang.String r5 = r5.f86551b
            r2.d(r5, r6)
            int r4 = r4 + 1
            goto L10
        L57:
            Uf.k0 r1 = r1.g()
            r9.f8628j = r1
            Uf.m0 r1 = r2.a(r3)
            r9.f8629k = r1
            Uf.E$a r1 = new Uf.E$a
            r1.<init>()
        L68:
            int r2 = r0.size()
            if (r3 >= r2) goto L8b
            java.lang.Object r2 = r0.get(r3)
            z3.Q$a r2 = (z3.Q.a) r2
            z3.N r4 = r2.f86682b
            z3.N r4 = r9.T3(r4)
            z3.Q$a r5 = new z3.Q$a
            boolean r6 = r2.f86683c
            int[] r7 = r2.f86684d
            boolean[] r2 = r2.f86685e
            r5.<init>(r4, r6, r7, r2)
            r1.c(r5)
            int r3 = r3 + 1
            goto L68
        L8b:
            z3.Q r0 = new z3.Q
            Uf.l0 r1 = r1.g()
            r0.<init>(r1)
            J4.m4 r10 = r10.b(r0)
            z3.P r0 = r10.f8796G
            Uf.G<z3.N, z3.O> r1 = r0.f86605H
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto La3
            return r10
        La3:
            z3.P$b r1 = r0.a()
            z3.P$b r1 = r1.c()
            Uf.G<z3.N, z3.O> r0 = r0.f86605H
            Uf.C r0 = r0.i()
            Uf.z0 r0 = r0.r()
        Lb5:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Ld2
            java.lang.Object r2 = r0.next()
            z3.O r2 = (p509z3.O) r2
            z3.N r3 = r2.f86557a
            z3.N r3 = r9.T3(r3)
            z3.O r4 = new z3.O
            Uf.E<java.lang.Integer> r2 = r2.f86558b
            r4.<init>(r3, r2)
            r1.a(r4)
            goto Lb5
        Ld2:
            z3.P r9 = r1.b()
            J4.m4 r9 = r10.o(r9)
            return r9
    }

    @Override // J4.r
    public final void T2(J4.InterfaceC1449q r3, int r4, int r5, android.os.Bundle r6) {
            r2 = this;
            if (r3 == 0) goto L3c
            if (r6 == 0) goto L3c
            if (r5 >= 0) goto L7
            goto L3c
        L7:
            J4.k<android.os.IBinder> r0 = r2.f8626h
            android.os.IBinder r3 = r3.asBinder()
            J4.q2$e r3 = r0.g(r3)
            if (r3 != 0) goto L14
            goto L3c
        L14:
            int r0 = r3.f8959c     // Catch: java.lang.RuntimeException -> L36
            z3.w r6 = p509z3.C7059w.b(r0, r6)     // Catch: java.lang.RuntimeException -> L36
            J4.N0 r0 = new J4.N0
            r1 = 2
            r0.<init>(r6, r1)
            J4.B3 r6 = new J4.B3
            r6.<init>(r2, r5)
            J4.X3 r5 = new J4.X3
            r5.<init>(r0, r6)
            Fd.b r6 = new Fd.b
            r0 = 4
            r6.<init>(r5, r0)
            r5 = 20
            r2.P3(r3, r4, r5, r6)
            return
        L36:
            r2 = move-exception
            java.lang.String r3 = "Ignoring malformed Bundle for MediaItem"
            C3.C1005x.h(r3, r2)
        L3c:
            return
    }

    public final p509z3.N T3(p509z3.N r8) {
            r7 = this;
            Uf.k0 r0 = r7.f8628j
            java.lang.Object r0 = r0.get(r8)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Lc
            java.lang.String r0 = r8.f86551b
        Lc:
            r1 = 0
            r2 = r1
        Le:
            int r3 = r8.f86550a
            z3.r[] r4 = r8.f86553d
            if (r2 >= r3) goto L4e
            r5 = r4[r2]
            java.lang.String r5 = r5.f86913m
            if (r5 == 0) goto L4b
            z3.r[] r2 = new p509z3.r[r3]
        L1c:
            int r3 = r8.f86550a
            if (r1 >= r3) goto L45
            r3 = r4[r1]
            java.lang.String r5 = r3.f86913m
            if (r5 == 0) goto L2f
            Uf.m0 r6 = r7.f8629k
            java.lang.Object r5 = r6.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            goto L30
        L2f:
            r5 = 0
        L30:
            if (r5 == 0) goto L40
            z3.r$a r3 = r3.a()
            r3.l = r5
            z3.r r5 = new z3.r
            r5.<init>(r3)
            r2[r1] = r5
            goto L42
        L40:
            r2[r1] = r3
        L42:
            int r1 = r1 + 1
            goto L1c
        L45:
            z3.N r7 = new z3.N
            r7.<init>(r0, r2)
            return r7
        L4b:
            int r2 = r2 + 1
            goto Le
        L4e:
            z3.N r7 = new z3.N
            r7.<init>(r0, r4)
            return r7
    }

    @Override // J4.r
    public final void U(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L1e
        L3:
            J4.k<android.os.IBinder> r0 = r2.f8626h
            android.os.IBinder r3 = r3.asBinder()
            J4.q2$e r3 = r0.g(r3)
            if (r3 == 0) goto L1e
            Hd.a r0 = new Hd.a
            r1 = 2
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 12
            r2.P3(r3, r4, r1, r0)
        L1e:
            return
    }

    @Override // J4.r
    public final void U2(J4.InterfaceC1449q r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            if (r2 == 0) goto L17
            if (r4 < 0) goto L17
            if (r5 < r4) goto L17
            if (r6 >= 0) goto L9
            goto L17
        L9:
            J4.G3 r0 = new J4.G3
            r0.<init>(r4, r5, r6)
            D9.o r4 = R3(r0)
            r5 = 20
            r1.O3(r2, r3, r5, r4)
        L17:
            return
    }

    @Override // J4.r
    public final void V(J4.InterfaceC1449q r2, int r3, android.view.Surface r4) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.N3 r0 = new J4.N3
            r0.<init>(r1, r4)
            D9.o r4 = R3(r0)
            r0 = 27
            r1.O3(r2, r3, r0, r4)
            return
    }

    @Override // J4.r
    public final void X(J4.InterfaceC1449q r2, int r3, int r4) {
            r1 = this;
            if (r2 != 0) goto L3
            goto Lb
        L3:
            r0 = 2
            if (r4 == r0) goto Lc
            if (r4 == 0) goto Lc
            r0 = 1
            if (r4 == r0) goto Lc
        Lb:
            return
        Lc:
            J4.K3 r0 = new J4.K3
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r0 = 15
            r1.O3(r2, r3, r0, r4)
            return
    }

    @Override // J4.r
    public final void X2(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            J3.q r0 = new J3.q
            r0.<init>()
            D9.o r0 = R3(r0)
            r1 = 8
            r2.O3(r3, r4, r1, r0)
            return
    }

    @Override // J4.r
    public final void Y(J4.InterfaceC1449q r5, int r6, android.os.IBinder r7) {
            r4 = this;
            if (r5 == 0) goto L5f
            if (r7 != 0) goto L5
            goto L5f
        L5:
            J4.k<android.os.IBinder> r0 = r4.f8626h
            android.os.IBinder r5 = r5.asBinder()
            J4.q2$e r5 = r0.g(r5)
            if (r5 != 0) goto L12
            goto L5f
        L12:
            Uf.E r7 = p509z3.BinderC7046i.a(r7)     // Catch: java.lang.RuntimeException -> L59
            Uf.E$b r0 = Uf.E.f22670b     // Catch: java.lang.RuntimeException -> L59
            Uf.E$a r0 = new Uf.E$a     // Catch: java.lang.RuntimeException -> L59
            r0.<init>()     // Catch: java.lang.RuntimeException -> L59
            r1 = 0
        L1e:
            int r2 = r7.size()     // Catch: java.lang.RuntimeException -> L59
            if (r1 >= r2) goto L39
            java.lang.Object r2 = r7.get(r1)     // Catch: java.lang.RuntimeException -> L59
            android.os.Bundle r2 = (android.os.Bundle) r2     // Catch: java.lang.RuntimeException -> L59
            r2.getClass()     // Catch: java.lang.RuntimeException -> L59
            int r3 = r5.f8959c     // Catch: java.lang.RuntimeException -> L59
            z3.w r2 = p509z3.C7059w.b(r3, r2)     // Catch: java.lang.RuntimeException -> L59
            r0.c(r2)     // Catch: java.lang.RuntimeException -> L59
            int r1 = r1 + 1
            goto L1e
        L39:
            Uf.l0 r7 = r0.g()     // Catch: java.lang.RuntimeException -> L59
            I3.F r0 = new I3.F
            r1 = 3
            r0.<init>(r7, r1)
            G4.c r7 = new G4.c
            r7.<init>()
            J4.X3 r1 = new J4.X3
            r1.<init>(r0, r7)
            Fd.b r7 = new Fd.b
            r0 = 4
            r7.<init>(r1, r0)
            r0 = 20
            r4.P3(r5, r6, r0, r7)
            return
        L59:
            r4 = move-exception
            java.lang.String r5 = "Ignoring malformed Bundle for MediaItem"
            C3.C1005x.h(r5, r4)
        L5f:
            return
    }

    @Override // J4.r
    public final void a0(J4.InterfaceC1449q r2, int r3, boolean r4) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.C3 r0 = new J4.C3
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r0 = 26
            r1.O3(r2, r3, r0, r4)
            return
    }

    @Override // J4.r
    public final void b1(J4.InterfaceC1449q r2, int r3, int r4) {
            r1 = this;
            if (r2 == 0) goto L13
            if (r4 >= 0) goto L5
            goto L13
        L5:
            J4.R3 r0 = new J4.R3
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r0 = 25
            r1.O3(r2, r3, r0, r4)
        L13:
            return
    }

    @Override // J4.r
    public final void b3(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            G4.I r0 = new G4.I
            r1 = 3
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 24
            r2.O3(r3, r4, r1, r0)
            return
    }

    @Override // J4.r
    public final void c1(J4.InterfaceC1449q r13, int r14, android.os.Bundle r15) {
            r12 = this;
            java.lang.ref.WeakReference<J4.G2> r14 = r12.f8625g
            java.lang.Object r14 = r14.get()
            J4.G2 r14 = (J4.G2) r14
            if (r13 == 0) goto L83
            if (r15 == 0) goto L83
            if (r14 != 0) goto Lf
            goto L83
        Lf:
            android.content.Context r14 = r14.f8082f     // Catch: java.lang.RuntimeException -> L7b
            J4.l r15 = J4.C1424l.a(r15)     // Catch: java.lang.RuntimeException -> L7b
            int r0 = android.os.Binder.getCallingUid()
            int r1 = android.os.Binder.getCallingPid()
            java.lang.String r2 = r15.f8694c
            int r3 = com.apple.android.music.library3.librarypin.o.e(r0, r14, r2)
            r4 = 1
            if (r3 != r4) goto L48
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r14 = "Ignoring connection from invalid package name "
            r12.<init>(r14)
            r12.append(r2)
            java.lang.String r14 = " (uid="
            r12.append(r14)
            r12.append(r0)
            java.lang.String r14 = ")"
            r12.append(r14)
            java.lang.String r12 = r12.toString()
            C3.C1005x.g(r12)
            com.apple.android.music.library3.librarypin.o.h(r13)
            return
        L48:
            long r3 = android.os.Binder.clearCallingIdentity()
            if (r1 == 0) goto L4f
            goto L51
        L4f:
            int r1 = r15.f8695d
        L51:
            K4.B$b r6 = new K4.B$b     // Catch: java.lang.Throwable -> L75
            r6.<init>(r2, r1, r0)     // Catch: java.lang.Throwable -> L75
            K4.B r14 = K4.B.a(r14)     // Catch: java.lang.Throwable -> L75
            boolean r9 = r14.b(r6)     // Catch: java.lang.Throwable -> L75
            J4.q2$e r5 = new J4.q2$e     // Catch: java.lang.Throwable -> L75
            int r7 = r15.f8692a     // Catch: java.lang.Throwable -> L75
            int r8 = r15.f8693b     // Catch: java.lang.Throwable -> L75
            J4.i4$a r10 = new J4.i4$a     // Catch: java.lang.Throwable -> L75
            r10.<init>(r13, r8)     // Catch: java.lang.Throwable -> L75
            android.os.Bundle r11 = r15.f8696e     // Catch: java.lang.Throwable -> L75
            r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L75
            r12.s(r13, r5)     // Catch: java.lang.Throwable -> L75
            android.os.Binder.restoreCallingIdentity(r3)
            return
        L75:
            r0 = move-exception
            r12 = r0
            android.os.Binder.restoreCallingIdentity(r3)
            throw r12
        L7b:
            r0 = move-exception
            r12 = r0
            java.lang.String r13 = "Ignoring malformed Bundle for ConnectionRequest"
            C3.C1005x.h(r13, r12)
            return
        L83:
            com.apple.android.music.library3.librarypin.o.h(r13)
            return
    }

    @Override // J4.r
    public final void d1(J4.InterfaceC1449q r2, int r3) {
            r1 = this;
            if (r2 != 0) goto L3
            goto L12
        L3:
            J4.k<android.os.IBinder> r0 = r1.f8626h
            android.os.IBinder r2 = r2.asBinder()
            J4.q2$e r2 = r0.g(r2)
            if (r2 == 0) goto L12
            r1.N3(r2, r3)
        L12:
            return
    }

    @Override // J4.r
    public final void e0(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            F9.g r0 = new F9.g
            r1 = 6
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 20
            r2.O3(r3, r4, r1, r0)
            return
    }

    @Override // J4.r
    public final void e1(J4.InterfaceC1449q r2, int r3, android.os.Bundle r4) {
            r1 = this;
            r0 = 1
            r1.f3(r2, r3, r4, r0)
            return
    }

    @Override // J4.r
    public final void e3(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L1d
        L3:
            J4.k<android.os.IBinder> r0 = r2.f8626h
            android.os.IBinder r3 = r3.asBinder()
            J4.q2$e r3 = r0.g(r3)
            if (r3 == 0) goto L1d
            J3.v r0 = new J3.v
            r1 = 1
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 7
            r2.P3(r3, r4, r1, r0)
        L1d:
            return
    }

    @Override // J4.r
    public final void f0(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            J3.G r0 = new J3.G
            r1 = 1
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 4
            r2.O3(r3, r4, r1, r0)
            return
    }

    @Override // J4.r
    public final void f1(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L1c
        L3:
            J4.k<android.os.IBinder> r0 = r2.f8626h
            android.os.IBinder r3 = r3.asBinder()
            J4.q2$e r3 = r0.g(r3)
            if (r3 == 0) goto L1c
            A6.m r0 = new A6.m
            r0.<init>()
            D9.o r0 = R3(r0)
            r1 = 3
            r2.P3(r3, r4, r1, r0)
        L1c:
            return
    }

    @Override // J4.r
    public final void f3(J4.InterfaceC1449q r2, int r3, android.os.Bundle r4, boolean r5) {
            r1 = this;
            if (r2 == 0) goto L39
            if (r4 != 0) goto L5
            goto L39
        L5:
            J4.k<android.os.IBinder> r0 = r1.f8626h
            android.os.IBinder r2 = r2.asBinder()
            J4.q2$e r2 = r0.g(r2)
            if (r2 != 0) goto L12
            goto L39
        L12:
            int r0 = r2.f8959c     // Catch: java.lang.RuntimeException -> L33
            z3.w r4 = p509z3.C7059w.b(r0, r4)     // Catch: java.lang.RuntimeException -> L33
            J4.r3 r0 = new J4.r3
            r0.<init>(r4, r5)
            J3.r r4 = new J3.r
            r4.<init>()
            J4.x2 r5 = new J4.x2
            r5.<init>(r0, r4)
            Fd.b r4 = new Fd.b
            r0 = 4
            r4.<init>(r5, r0)
            r5 = 31
            r1.P3(r2, r3, r5, r4)
            return
        L33:
            r1 = move-exception
            java.lang.String r2 = "Ignoring malformed Bundle for MediaItem"
            C3.C1005x.h(r2, r1)
        L39:
            return
    }

    @Override // J4.r
    public final void g3(J4.InterfaceC1449q r2, int r3, float r4) {
            r1 = this;
            if (r2 == 0) goto L16
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L8
            goto L16
        L8:
            J4.u3 r0 = new J4.u3
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r0 = 13
            r1.O3(r2, r3, r0, r4)
        L16:
            return
    }

    @Override // J4.r
    public final void i0(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5) {
            r2 = this;
            if (r3 == 0) goto L2e
            if (r5 != 0) goto L5
            goto L2e
        L5:
            J4.k<android.os.IBinder> r0 = r2.f8626h
            android.os.IBinder r3 = r3.asBinder()
            J4.q2$e r3 = r0.g(r3)
            if (r3 != 0) goto L12
            goto L2e
        L12:
            int r0 = r3.f8959c     // Catch: java.lang.RuntimeException -> L28
            z3.y r5 = p509z3.y.b(r0, r5)     // Catch: java.lang.RuntimeException -> L28
            C2.c r0 = new C2.c
            r1 = 5
            r0.<init>(r5, r1)
            D9.o r5 = R3(r0)
            r0 = 19
            r2.P3(r3, r4, r0, r5)
            return
        L28:
            r2 = move-exception
            java.lang.String r3 = "Ignoring malformed Bundle for MediaMetadata"
            C3.C1005x.h(r3, r2)
        L2e:
            return
    }

    @Override // J4.r
    public final void j0(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L1c
        L3:
            J4.k<android.os.IBinder> r0 = r2.f8626h
            android.os.IBinder r3 = r3.asBinder()
            J4.q2$e r3 = r0.g(r3)
            if (r3 == 0) goto L1c
            J4.w1 r0 = new J4.w1
            r0.<init>()
            D9.o r0 = R3(r0)
            r1 = 1
            r2.P3(r3, r4, r1, r0)
        L1c:
            return
    }

    @Override // J4.r
    public final void k2(J4.InterfaceC1449q r2, int r3, boolean r4) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.M3 r0 = new J4.M3
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r0 = 14
            r1.O3(r2, r3, r0, r4)
            return
    }

    @Override // J4.r
    public final void l2(J4.InterfaceC1449q r5, int r6, android.os.IBinder r7, int r8, long r9) {
            r4 = this;
            if (r5 == 0) goto L63
            if (r7 == 0) goto L63
            r0 = -1
            if (r8 == r0) goto La
            if (r8 >= 0) goto La
            goto L63
        La:
            J4.k<android.os.IBinder> r0 = r4.f8626h
            android.os.IBinder r5 = r5.asBinder()
            J4.q2$e r5 = r0.g(r5)
            if (r5 != 0) goto L17
            goto L63
        L17:
            Uf.E r7 = p509z3.BinderC7046i.a(r7)     // Catch: java.lang.RuntimeException -> L5d
            Uf.E$b r0 = Uf.E.f22670b     // Catch: java.lang.RuntimeException -> L5d
            Uf.E$a r0 = new Uf.E$a     // Catch: java.lang.RuntimeException -> L5d
            r0.<init>()     // Catch: java.lang.RuntimeException -> L5d
            r1 = 0
        L23:
            int r2 = r7.size()     // Catch: java.lang.RuntimeException -> L5d
            if (r1 >= r2) goto L3e
            java.lang.Object r2 = r7.get(r1)     // Catch: java.lang.RuntimeException -> L5d
            android.os.Bundle r2 = (android.os.Bundle) r2     // Catch: java.lang.RuntimeException -> L5d
            r2.getClass()     // Catch: java.lang.RuntimeException -> L5d
            int r3 = r5.f8959c     // Catch: java.lang.RuntimeException -> L5d
            z3.w r2 = p509z3.C7059w.b(r3, r2)     // Catch: java.lang.RuntimeException -> L5d
            r0.c(r2)     // Catch: java.lang.RuntimeException -> L5d
            int r1 = r1 + 1
            goto L23
        L3e:
            Uf.l0 r7 = r0.g()     // Catch: java.lang.RuntimeException -> L5d
            J4.H3 r0 = new J4.H3
            r0.<init>(r7, r8, r9)
            J3.r r7 = new J3.r
            r7.<init>()
            J4.x2 r8 = new J4.x2
            r8.<init>(r0, r7)
            Fd.b r7 = new Fd.b
            r9 = 4
            r7.<init>(r8, r9)
            r8 = 20
            r4.P3(r5, r6, r8, r7)
            return
        L5d:
            r4 = move-exception
            java.lang.String r5 = "Ignoring malformed Bundle for MediaItem"
            C3.C1005x.h(r5, r4)
        L63:
            return
    }

    @Override // J4.r
    public final void p0(J4.InterfaceC1449q r2, int r3, android.os.Bundle r4) {
            r1 = this;
            if (r2 == 0) goto L1e
            if (r4 != 0) goto L5
            goto L1e
        L5:
            z3.P r4 = p509z3.P.b(r4)     // Catch: java.lang.RuntimeException -> L18
            J4.N r0 = new J4.N
            r0.<init>(r1, r4)
            D9.o r4 = R3(r0)
            r0 = 29
            r1.O3(r2, r3, r0, r4)
            return
        L18:
            r1 = move-exception
            java.lang.String r2 = "Ignoring malformed Bundle for TrackSelectionParameters"
            C3.C1005x.h(r2, r1)
        L1e:
            return
    }

    @Override // J4.r
    public final void p1(J4.InterfaceC1449q r2, int r3, int r4) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.E3 r0 = new J4.E3
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r0 = 34
            r1.O3(r2, r3, r0, r4)
            return
    }

    @Override // J4.r
    public final void p3(J4.InterfaceC1449q r2, int r3, int r4) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.A3 r0 = new J4.A3
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r0 = 34
            r1.O3(r2, r3, r0, r4)
            return
    }

    @Override // J4.r
    public final void q1(J4.InterfaceC1449q r5, int r6, int r7, android.os.IBinder r8) {
            r4 = this;
            if (r5 == 0) goto L61
            if (r8 == 0) goto L61
            if (r7 >= 0) goto L7
            goto L61
        L7:
            J4.k<android.os.IBinder> r0 = r4.f8626h
            android.os.IBinder r5 = r5.asBinder()
            J4.q2$e r5 = r0.g(r5)
            if (r5 != 0) goto L14
            goto L61
        L14:
            Uf.E r8 = p509z3.BinderC7046i.a(r8)     // Catch: java.lang.RuntimeException -> L5b
            Uf.E$b r0 = Uf.E.f22670b     // Catch: java.lang.RuntimeException -> L5b
            Uf.E$a r0 = new Uf.E$a     // Catch: java.lang.RuntimeException -> L5b
            r0.<init>()     // Catch: java.lang.RuntimeException -> L5b
            r1 = 0
        L20:
            int r2 = r8.size()     // Catch: java.lang.RuntimeException -> L5b
            if (r1 >= r2) goto L3b
            java.lang.Object r2 = r8.get(r1)     // Catch: java.lang.RuntimeException -> L5b
            android.os.Bundle r2 = (android.os.Bundle) r2     // Catch: java.lang.RuntimeException -> L5b
            r2.getClass()     // Catch: java.lang.RuntimeException -> L5b
            int r3 = r5.f8959c     // Catch: java.lang.RuntimeException -> L5b
            z3.w r2 = p509z3.C7059w.b(r3, r2)     // Catch: java.lang.RuntimeException -> L5b
            r0.c(r2)     // Catch: java.lang.RuntimeException -> L5b
            int r1 = r1 + 1
            goto L20
        L3b:
            Uf.l0 r8 = r0.g()     // Catch: java.lang.RuntimeException -> L5b
            G8.s r0 = new G8.s
            r1 = 3
            r0.<init>(r8, r1)
            J4.D3 r8 = new J4.D3
            r8.<init>(r4, r7)
            J4.X3 r7 = new J4.X3
            r7.<init>(r0, r8)
            Fd.b r8 = new Fd.b
            r0 = 4
            r8.<init>(r7, r0)
            r7 = 20
            r4.P3(r5, r6, r7, r8)
            return
        L5b:
            r4 = move-exception
            java.lang.String r5 = "Ignoring malformed Bundle for MediaItem"
            C3.C1005x.h(r5, r4)
        L61:
            return
    }

    public final void s(J4.InterfaceC1449q r3, J4.C1452q2.e r4) {
            r2 = this;
            if (r3 == 0) goto L27
            java.lang.ref.WeakReference<J4.G2> r0 = r2.f8625g
            java.lang.Object r0 = r0.get()
            J4.G2 r0 = (J4.G2) r0
            if (r0 == 0) goto L23
            boolean r1 = r0.p()
            if (r1 == 0) goto L13
            goto L23
        L13:
            java.util.Set<J4.q2$e> r1 = r2.f8627i
            r1.add(r4)
            J4.F3 r1 = new J4.F3
            r1.<init>(r2, r4, r0, r3)
            android.os.Handler r2 = r0.l
            C3.d0.S(r2, r1)
            return
        L23:
            com.apple.android.music.library3.librarypin.o.h(r3)
            return
        L27:
            com.apple.android.music.library3.librarypin.o.h(r3)
            return
    }

    @Override // J4.r
    public final void s3(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            A.e r0 = new A.e
            r1 = 3
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 24
            r2.O3(r3, r4, r1, r0)
            return
    }

    @Override // J4.r
    public final void t1(J4.InterfaceC1449q r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            Hd.w r0 = new Hd.w
            r1 = 2
            r0.<init>(r1)
            D9.o r0 = R3(r0)
            r1 = 26
            r2.O3(r3, r4, r1, r0)
            return
    }

    @Override // J4.r
    public final void t2(J4.InterfaceC1449q r2, int r3, long r4) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.S3 r0 = new J4.S3
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r5 = 5
            r1.O3(r2, r3, r5, r4)
            return
    }

    @Override // J4.r
    public final void u1(J4.InterfaceC1449q r2, int r3, android.os.Bundle r4, boolean r5) {
            r1 = this;
            if (r2 == 0) goto L1e
            if (r4 != 0) goto L5
            goto L1e
        L5:
            z3.f r4 = p509z3.C7043f.a(r4)     // Catch: java.lang.RuntimeException -> L18
            J4.L3 r0 = new J4.L3
            r0.<init>(r4, r5)
            D9.o r4 = R3(r0)
            r5 = 35
            r1.O3(r2, r3, r5, r4)
            return
        L18:
            r1 = move-exception
            java.lang.String r2 = "Ignoring malformed Bundle for AudioAttributes"
            C3.C1005x.h(r2, r1)
        L1e:
            return
    }

    @Override // J4.r
    public final void x2(J4.InterfaceC1449q r2, int r3, int r4, int r5) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.y3 r0 = new J4.y3
            r0.<init>(r1, r4, r5)
            D9.o r4 = R3(r0)
            r5 = 27
            r1.O3(r2, r3, r5, r4)
            return
    }

    @Override // J4.r
    public final void y0(J4.InterfaceC1449q r6) {
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            long r0 = android.os.Binder.clearCallingIdentity()
            java.lang.ref.WeakReference<J4.G2> r2 = r5.f8625g     // Catch: java.lang.Throwable -> L30
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L30
            J4.G2 r2 = (J4.G2) r2     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L36
            boolean r3 = r2.p()     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L18
            goto L36
        L18:
            J4.k<android.os.IBinder> r3 = r5.f8626h     // Catch: java.lang.Throwable -> L30
            android.os.IBinder r6 = r6.asBinder()     // Catch: java.lang.Throwable -> L30
            J4.q2$e r6 = r3.g(r6)     // Catch: java.lang.Throwable -> L30
            if (r6 == 0) goto L32
            android.os.Handler r2 = r2.l     // Catch: java.lang.Throwable -> L30
            C3.k0 r3 = new C3.k0     // Catch: java.lang.Throwable -> L30
            r4 = 1
            r3.<init>(r5, r4, r6)     // Catch: java.lang.Throwable -> L30
            C3.d0.S(r2, r3)     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r5 = move-exception
            goto L3a
        L32:
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L36:
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L3a:
            android.os.Binder.restoreCallingIdentity(r0)
            throw r5
    }

    @Override // J4.r
    public final void y2(J4.InterfaceC1449q r2, int r3, float r4) {
            r1 = this;
            if (r2 == 0) goto L1c
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L1c
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto Le
            goto L1c
        Le:
            J4.r0 r0 = new J4.r0
            r0.<init>(r4)
            D9.o r4 = R3(r0)
            r0 = 24
            r1.O3(r2, r3, r0, r4)
        L1c:
            return
    }

    @Override // J4.r
    public final void z2(J4.InterfaceC1449q r5, int r6, android.os.Bundle r7) {
            r4 = this;
            if (r5 == 0) goto L49
            if (r7 != 0) goto L5
            goto L49
        L5:
            J4.v4 r7 = J4.v4.a(r7)     // Catch: java.lang.RuntimeException -> L43
            long r0 = android.os.Binder.clearCallingIdentity()
            J4.k<android.os.IBinder> r4 = r4.f8626h     // Catch: java.lang.Throwable -> L3b
            android.os.IBinder r5 = r5.asBinder()     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r2 = r4.f8651a     // Catch: java.lang.Throwable -> L3b
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L3b
            J4.q2$e r5 = r4.g(r5)     // Catch: java.lang.Throwable -> L26
            r3 = 0
            if (r5 == 0) goto L28
            F.a<J4.q2$e, J4.k$b<T>> r4 = r4.f8653c     // Catch: java.lang.Throwable -> L26
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L26
            J4.k$b r4 = (J4.C1419k.b) r4     // Catch: java.lang.Throwable -> L26
            goto L29
        L26:
            r4 = move-exception
            goto L3d
        L28:
            r4 = r3
        L29:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            if (r4 == 0) goto L2e
            J4.q4 r3 = r4.f8656b     // Catch: java.lang.Throwable -> L3b
        L2e:
            if (r3 != 0) goto L34
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L34:
            r3.d(r6, r7)     // Catch: java.lang.Throwable -> L3b
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L3b:
            r4 = move-exception
            goto L3f
        L3d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            throw r4     // Catch: java.lang.Throwable -> L3b
        L3f:
            android.os.Binder.restoreCallingIdentity(r0)
            throw r4
        L43:
            r4 = move-exception
            java.lang.String r5 = "Ignoring malformed Bundle for SessionResult"
            C3.C1005x.h(r5, r4)
        L49:
            return
    }
}
