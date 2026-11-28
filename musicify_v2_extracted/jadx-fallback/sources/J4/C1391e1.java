package J4;

/* JADX INFO: renamed from: J4.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1391e1 implements J4.B.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public android.view.Surface f8488A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public J4.i4.g f8489B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C3.L f8490C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public J4.r f8491D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public android.media.session.MediaController f8492E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f8493F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f8494G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public J4.m4 f8495H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public android.os.Bundle f8496I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J4.B f8497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J4.q4 f8498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J4.BinderC1495z1 f8499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.content.Context f8500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J4.w4 f8501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.Bundle f8502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J4.C1400g0 f8503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J4.C1391e1.e f8504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3.C1004w<z3.F.c> f8505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J4.C1391e1.a f8506j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final F.C1094b<java.lang.Integer> f8507k;
    public final android.util.SparseArray<J4.B.c> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final android.os.Handler f8508m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public J4.w4 f8509n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public J4.C1391e1.d f8510o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8511p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public J4.m4 f8512q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public android.app.PendingIntent f8513r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Uf.E<J4.C1394f> f8514s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Uf.E<J4.C1394f> f8515t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Uf.l0 f8516u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Uf.l0 f8517v;
    public J4.s4 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public z3.F.a f8518x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public z3.F.a f8519y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public z3.F.a f8520z;

    /* JADX INFO: renamed from: J4.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Handler f8521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J4.C1391e1 f8522b;

        public a(J4.C1391e1 r2, android.os.Looper r3) {
                r1 = this;
                r1.<init>()
                r1.f8522b = r2
                android.os.Handler r2 = new android.os.Handler
                J4.d1 r0 = new J4.d1
                r0.<init>(r1)
                r2.<init>(r3, r0)
                r1.f8521a = r2
                return
        }

        public final void a() {
                r1 = this;
                J4.e1 r1 = r1.f8522b
                J4.r r0 = r1.f8491D
                if (r0 == 0) goto L1e
                android.os.IBinder r0 = r0.asBinder()
                boolean r0 = r0.isBinderAlive()
                if (r0 == 0) goto L1e
                J4.r r0 = r1.f8491D     // Catch: android.os.RemoteException -> L18
                J4.z1 r1 = r1.f8499c     // Catch: android.os.RemoteException -> L18
                r0.y0(r1)     // Catch: android.os.RemoteException -> L18
                return
            L18:
                r1 = move-exception
                java.lang.String r0 = "Error in sending flushCommandQueue"
                C3.C1005x.h(r0, r1)
            L1e:
                return
        }
    }

    /* JADX INFO: renamed from: J4.e1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f8524b;

        public b(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f8523a = r1
                r0.f8524b = r2
                return
        }
    }

    /* JADX INFO: renamed from: J4.e1$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void e(J4.r r1, int r2) throws android.os.RemoteException;
    }

    /* JADX INFO: renamed from: J4.e1$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements android.content.ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f8525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J4.C1391e1 f8526b;

        public d(J4.C1391e1 r1, android.os.Bundle r2) {
                r0 = this;
                r0.<init>()
                r0.f8526b = r1
                r0.f8525a = r2
                return
        }

        @Override // android.content.ServiceConnection
        public final void onBindingDied(android.content.ComponentName r3) {
                r2 = this;
                J4.e1 r2 = r2.f8526b
                J4.B r3 = r2.t0()
                J4.B r2 = r2.t0()
                java.util.Objects.requireNonNull(r2)
                J4.m0 r0 = new J4.m0
                r1 = 0
                r0.<init>(r2, r1)
                r3.p0(r0)
                return
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(android.content.ComponentName r7, android.os.IBinder r8) {
                r6 = this;
                J4.e1 r0 = r6.f8526b
                java.lang.String r1 = "Service "
                java.lang.String r2 = "Expected connection to "
                J4.w4 r3 = r0.f8501e     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                J4.w4$a r3 = r3.f9097a     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                java.lang.String r3 = r3.v()     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                java.lang.String r4 = r7.getPackageName()     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                if (r3 != 0) goto L4e
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                r6.<init>(r2)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                J4.w4 r8 = r0.f8501e     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                J4.w4$a r8 = r8.f9097a     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                java.lang.String r8 = r8.v()     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                r6.append(r8)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                java.lang.String r8 = " but is connected to "
                r6.append(r8)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                r6.append(r7)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                C3.C1005x.d(r6)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                J4.B r6 = r0.t0()
                J4.B r7 = r0.t0()
                java.util.Objects.requireNonNull(r7)
                J4.m0 r8 = new J4.m0
                r0 = 0
                r8.<init>(r7, r0)
            L48:
                r6.p0(r8)
                return
            L4c:
                r6 = move-exception
                goto Lb4
            L4e:
                J4.s r8 = J4.InterfaceC1458s.a.s(r8)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                if (r8 != 0) goto L6b
                java.lang.String r6 = "Service interface is missing."
                C3.C1005x.d(r6)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                J4.B r6 = r0.t0()
                J4.B r7 = r0.t0()
                java.util.Objects.requireNonNull(r7)
                J4.m0 r8 = new J4.m0
                r0 = 0
                r8.<init>(r7, r0)
                goto L48
            L6b:
                J4.l r2 = new J4.l     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                android.content.Context r3 = r0.f8500d     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                int r4 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                android.os.Bundle r6 = r6.f8525a     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                J4.B r5 = r0.f8497a     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                r5.getClass()     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                r2.<init>(r3, r4, r6)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                J4.z1 r6 = r0.f8499c     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                android.os.Bundle r2 = r2.b()     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                r8.R1(r6, r2)     // Catch: java.lang.Throwable -> L4c android.os.RemoteException -> L8b
                return
            L8b:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
                r6.<init>(r1)     // Catch: java.lang.Throwable -> L4c
                r6.append(r7)     // Catch: java.lang.Throwable -> L4c
                java.lang.String r7 = " has died prematurely"
                r6.append(r7)     // Catch: java.lang.Throwable -> L4c
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L4c
                C3.C1005x.g(r6)     // Catch: java.lang.Throwable -> L4c
                J4.B r6 = r0.t0()
                J4.B r7 = r0.t0()
                java.util.Objects.requireNonNull(r7)
                J4.m0 r8 = new J4.m0
                r0 = 0
                r8.<init>(r7, r0)
                r6.p0(r8)
                return
            Lb4:
                J4.B r7 = r0.t0()
                J4.B r8 = r0.t0()
                java.util.Objects.requireNonNull(r8)
                J4.m0 r0 = new J4.m0
                r1 = 0
                r0.<init>(r8, r1)
                r7.p0(r0)
                throw r6
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(android.content.ComponentName r3) {
                r2 = this;
                J4.e1 r2 = r2.f8526b
                J4.B r3 = r2.t0()
                J4.B r2 = r2.t0()
                java.util.Objects.requireNonNull(r2)
                J4.m0 r0 = new J4.m0
                r1 = 0
                r0.<init>(r2, r1)
                r3.p0(r0)
                return
        }
    }

    /* JADX INFO: renamed from: J4.e1$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements android.view.SurfaceHolder.Callback, android.view.TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J4.C1391e1 f8527a;

        public e(J4.C1391e1 r1) {
                r0 = this;
                r0.<init>()
                r0.f8527a = r1
                return
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r1, int r2, int r3) {
                r0 = this;
                J4.e1 r0 = r0.f8527a
                r0.getClass()
                return
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture r1) {
                r0 = this;
                J4.e1 r0 = r0.f8527a
                r0.getClass()
                r0 = 1
                return r0
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r1, int r2, int r3) {
                r0 = this;
                J4.e1 r0 = r0.f8527a
                r0.getClass()
                return
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(android.graphics.SurfaceTexture r1) {
                r0 = this;
                return
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(android.view.SurfaceHolder r2, int r3, int r4, int r5) {
                r1 = this;
                J4.e1 r3 = r1.f8527a
                J4.i4$g r0 = r3.f8489B
                if (r0 != r2) goto L20
                boolean r2 = r3.k()
                if (r2 != 0) goto Ld
                goto L20
            Ld:
                int r2 = r3.x0()
                r0 = 8
                if (r2 < r0) goto L1d
                J4.f1 r2 = new J4.f1
                r2.<init>(r1, r4, r5)
                r3.i(r2)
            L1d:
                r3.G0(r4, r5)
            L20:
                return
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(android.view.SurfaceHolder r4) {
                r3 = this;
                J4.e1 r3 = r3.f8527a
                J4.i4$g r0 = r3.f8489B
                if (r0 == r4) goto L7
                return
            L7:
                android.view.Surface r0 = r4.getSurface()
                r3.f8488A = r0
                android.graphics.Rect r4 = r4.getSurfaceFrame()
                android.view.Surface r0 = r3.f8488A
                int r1 = r4.width()
                int r2 = r4.height()
                r3.Q0(r0, r1, r2)
                int r0 = r4.width()
                int r4 = r4.height()
                r3.G0(r0, r4)
                return
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(android.view.SurfaceHolder r2) {
                r1 = this;
                J4.e1 r1 = r1.f8527a
                J4.i4$g r0 = r1.f8489B
                if (r0 == r2) goto L7
                return
            L7:
                r2 = 0
                r1.f8488A = r2
                r0 = 0
                r1.Q0(r2, r0, r0)
                r1.G0(r0, r0)
                return
        }
    }

    public C1391e1(android.content.Context r5, J4.B r6, J4.w4 r7, android.os.Bundle r8, android.os.Looper r9) {
            r4 = this;
            r4.<init>()
            J4.m4 r0 = J4.m4.f8755H
            r4.f8512q = r0
            C3.L r0 = C3.L.f1641c
            r4.f8490C = r0
            J4.s4 r0 = J4.s4.f9000b
            r4.w = r0
            Uf.l0 r0 = Uf.l0.f22820e
            r4.f8514s = r0
            r4.f8515t = r0
            r4.f8516u = r0
            r4.f8517v = r0
            Uf.m0 r0 = Uf.m0.f22823g
            z3.F$a r0 = z3.F.a.f86457b
            r4.f8518x = r0
            r4.f8519y = r0
            z3.F$a r0 = r4.e(r0, r0)
            r4.f8520z = r0
            C3.w r0 = new C3.w
            C3.Q r1 = C3.InterfaceC0992j.f1768a
            I3.x r2 = new I3.x
            r3 = 1
            r2.<init>(r4, r3)
            r0.<init>(r9, r1, r2)
            r4.f8505i = r0
            android.os.Handler r0 = new android.os.Handler
            r0.<init>(r9)
            r4.f8508m = r0
            r4.f8497a = r6
            java.lang.String r6 = "context must not be null"
            F3.m.u(r5, r6)
            java.lang.String r6 = "token must not be null"
            F3.m.u(r7, r6)
            r4.f8500d = r5
            J4.q4 r5 = new J4.q4
            r5.<init>()
            r4.f8498b = r5
            J4.z1 r5 = new J4.z1
            r5.<init>(r4)
            r4.f8499c = r5
            F.b r5 = new F.b
            r6 = 0
            r5.<init>(r6)
            r4.f8507k = r5
            r4.f8501e = r7
            r4.f8502f = r8
            J4.g0 r5 = new J4.g0
            r5.<init>(r4)
            r4.f8503g = r5
            J4.e1$e r5 = new J4.e1$e
            r5.<init>(r4)
            r4.f8504h = r5
            android.os.Bundle r5 = android.os.Bundle.EMPTY
            r4.f8496I = r5
            J4.w4$a r5 = r7.f9097a
            int r5 = r5.getType()
            if (r5 != 0) goto L80
            goto L85
        L80:
            J4.e1$d r6 = new J4.e1$d
            r6.<init>(r4, r8)
        L85:
            r4.f8510o = r6
            J4.e1$a r5 = new J4.e1$a
            r5.<init>(r4, r9)
            r4.f8506j = r5
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.f8493F = r5
            r4.f8494G = r5
            android.util.SparseArray r5 = new android.util.SparseArray
            r5.<init>()
            r4.l = r5
            return
    }

    public static J4.m4 A0(J4.m4 r35, int r36, int r37, boolean r38, long r39, long r41) {
            r0 = r35
            r9 = r36
            r10 = r37
            z3.M r11 = r0.f8806j
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            r4 = r3
        L14:
            int r5 = r11.o()
            r6 = 0
            if (r4 >= r5) goto L2f
            if (r4 < r9) goto L20
            if (r4 < r10) goto L2c
        L20:
            z3.M$d r5 = new z3.M$d
            r5.<init>()
            z3.M$d r5 = r11.m(r4, r5, r6)
            r1.add(r5)
        L2c:
            int r4 = r4 + 1
            goto L14
        L2f:
            H0(r11, r1, r2)
            z3.M$c r1 = f(r1, r2)
            J4.u4 r2 = r0.f8799c
            z3.F$d r2 = r2.f9050a
            int r12 = r2.f86470b
            z3.M$d r4 = new z3.M$d
            r4.<init>()
            if (r12 < r9) goto L47
            if (r12 >= r10) goto L47
            r5 = 1
            goto L48
        L47:
            r5 = r3
        L48:
            boolean r8 = r1.p()
            r14 = -1
            if (r8 == 0) goto L53
            r2 = r14
            r16 = 1
            goto La9
        L53:
            if (r5 == 0) goto L85
            int r2 = r11.o()
            r8 = r12
        L5a:
            boolean r15 = r0.f8805i
            r16 = 1
            if (r3 >= r2) goto L71
            int r13 = r0.f8804h
            int r8 = r11.e(r8, r13, r15)
            if (r8 != r14) goto L69
            goto L71
        L69:
            if (r8 < r9) goto L72
            if (r8 < r10) goto L6e
            goto L72
        L6e:
            int r3 = r3 + 1
            goto L5a
        L71:
            r8 = r14
        L72:
            if (r8 != r14) goto L79
            int r8 = r1.a(r15)
            goto L7e
        L79:
            if (r8 < r10) goto L7e
            int r2 = r10 - r9
            int r8 = r8 - r2
        L7e:
            r1.m(r8, r4, r6)
            int r3 = r4.f86545o
        L83:
            r2 = r8
            goto La9
        L85:
            r16 = 1
            int r3 = r2.f86473e
            if (r12 < r10) goto La8
            int r2 = r10 - r9
            int r8 = r12 - r2
            if (r3 != r14) goto L92
            goto L83
        L92:
            r2 = r9
        L93:
            if (r2 >= r10) goto L83
            z3.M$d r4 = new z3.M$d
            r4.<init>()
            r11.n(r2, r4)
            int r13 = r4.f86546p
            int r4 = r4.f86545o
            int r13 = r13 - r4
            int r13 = r13 + 1
            int r3 = r3 - r13
            int r2 = r2 + 1
            goto L93
        La8:
            r2 = r12
        La9:
            r13 = 4
            if (r5 == 0) goto L11e
            if (r2 != r14) goto Lb8
            z3.F$d r2 = J4.u4.f9039k
            J4.u4 r3 = J4.u4.l
            J4.m4 r0 = C0(r0, r1, r2, r3, r13)
            goto L127
        Lb8:
            if (r38 == 0) goto Lc4
            r8 = 4
            r4 = r39
            r6 = r41
            J4.m4 r0 = B0(r0, r1, r2, r3, r4, r6, r8)
            goto L127
        Lc4:
            z3.M$d r4 = new z3.M$d
            r4.<init>()
            r1.m(r2, r4, r6)
            long r5 = r4.f86543m
            long r24 = C3.d0.e0(r5)
            long r5 = r4.f86544n
            long r5 = C3.d0.e0(r5)
            z3.F$d r17 = new z3.F$d
            z3.w r4 = r4.f86534c
            r18 = 0
            r21 = 0
            r27 = -1
            r28 = -1
            r23 = r24
            r25 = r23
            r19 = r2
            r22 = r3
            r20 = r4
            r17.<init>(r18, r19, r20, r21, r22, r23, r25, r27, r28)
            r2 = r23
            J4.u4 r4 = new J4.u4
            long r20 = android.os.SystemClock.elapsedRealtime()
            int r26 = J4.k4.b(r2, r5)
            r29 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r19 = 0
            r27 = 0
            r31 = r5
            r33 = r2
            r24 = r2
            r22 = r5
            r18 = r17
            r17 = r4
            r17.<init>(r18, r19, r20, r22, r24, r26, r27, r29, r31, r33)
            r3 = r17
            r2 = r18
            J4.m4 r0 = C0(r0, r1, r2, r3, r13)
            goto L127
        L11e:
            r8 = 4
            r4 = r39
            r6 = r41
            J4.m4 r0 = B0(r0, r1, r2, r3, r4, r6, r8)
        L127:
            int r1 = r0.f8790A
            r2 = r16
            if (r1 == r2) goto L13e
            if (r1 == r13) goto L13e
            if (r9 >= r10) goto L13e
            int r1 = r11.o()
            if (r10 != r1) goto L13e
            if (r12 < r9) goto L13e
            r1 = 0
            J4.m4 r0 = r0.f(r13, r1)
        L13e:
            return r0
    }

    public static J4.m4 B0(J4.m4 r20, z3.M.c r21, int r22, int r23, long r24, long r26, int r28) {
            r0 = r20
            r1 = r21
            z3.F$d r2 = new z3.F$d
            z3.M$d r3 = new z3.M$d
            r3.<init>()
            r4 = 0
            r6 = r22
            r1.m(r6, r3, r4)
            z3.w r5 = r3.f86534c
            J4.u4 r3 = r0.f8799c
            z3.F$d r3 = r3.f9050a
            int r12 = r3.f86476h
            r4 = 0
            r6 = 0
            int r13 = r3.f86477i
            r7 = r23
            r8 = r24
            r10 = r26
            r3 = r4
            r4 = r22
            r2.<init>(r3, r4, r5, r6, r7, r8, r10, r12, r13)
            J4.u4 r3 = new J4.u4
            J4.u4 r4 = r0.f8799c
            boolean r5 = r4.f9051b
            r7 = r5
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r8 = r4.f9058i
            long r10 = r4.f9059j
            r16 = r8
            r9 = r7
            long r7 = r4.f9053d
            r18 = r10
            r11 = r9
            long r9 = r4.f9054e
            r12 = r11
            int r11 = r4.f9055f
            r14 = r12
            long r12 = r4.f9056g
            r22 = r2
            r23 = r3
            long r2 = r4.f9057h
            r4 = r14
            r14 = r2
            r3 = r22
            r2 = r23
            r2.<init>(r3, r4, r5, r7, r9, r11, r12, r14, r16, r18)
            r4 = r2
            r2 = r28
            J4.m4 r0 = C0(r0, r1, r3, r4, r2)
            return r0
    }

    public static J4.m4 C0(J4.m4 r40, p509z3.M r41, z3.F.d r42, J4.u4 r43, int r44) {
            r0 = r40
            z3.D r1 = r0.f8797a
            J4.u4 r2 = r0.f8799c
            z3.F$d r4 = r2.f9050a
            boolean r2 = r41.p()
            r3 = r43
            if (r2 != 0) goto L1d
            z3.F$d r2 = r3.f9050a
            int r2 = r2.f86470b
            int r5 = r41.o()
            if (r2 >= r5) goto L1b
            goto L1d
        L1b:
            r2 = 0
            goto L1e
        L1d:
            r2 = 1
        L1e:
            F3.m.y(r2)
            J4.m4 r2 = new J4.m4
            z3.Q r5 = r0.f8795F
            z3.P r6 = r0.f8796G
            r7 = r2
            int r2 = r0.f8798b
            r8 = r7
            z3.E r7 = r0.f8803g
            r9 = r8
            int r8 = r0.f8804h
            r10 = r9
            boolean r9 = r0.f8805i
            r11 = r10
            z3.W r10 = r0.l
            int r12 = r0.f8807k
            z3.y r13 = r0.f8808m
            float r14 = r0.f8809n
            float r15 = r0.f8810o
            r16 = r1
            z3.f r1 = r0.f8812q
            r17 = r1
            int r1 = r0.f8811p
            r18 = r1
            B3.c r1 = r0.f8813r
            r19 = r1
            z3.o r1 = r0.f8814s
            r20 = r1
            int r1 = r0.f8815t
            r21 = r1
            boolean r1 = r0.f8816u
            r22 = r1
            boolean r1 = r0.f8817v
            r23 = r1
            int r1 = r0.w
            r24 = r1
            int r1 = r0.f8820z
            r25 = r1
            int r1 = r0.f8790A
            r26 = r1
            boolean r1 = r0.f8818x
            r27 = r1
            boolean r1 = r0.f8819y
            r28 = r1
            z3.y r1 = r0.f8791B
            r30 = r1
            r29 = r2
            long r1 = r0.f8792C
            r31 = r1
            long r1 = r0.f8793D
            r33 = r1
            long r0 = r0.f8794E
            r35 = r5
            r36 = r6
            r2 = r29
            r5 = r42
            r6 = r44
            r37 = r11
            r11 = r41
            r38 = r0
            r0 = r37
            r1 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r23
            r23 = r24
            r24 = r25
            r25 = r26
            r26 = r27
            r27 = r28
            r28 = r30
            r29 = r31
            r31 = r33
            r33 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r31, r33, r35, r36)
            r11 = r0
            return r11
    }

    public static void H0(p509z3.M r11, java.util.ArrayList r12, java.util.ArrayList r13) {
            r0 = 0
            r4 = r0
        L2:
            int r1 = r12.size()
            if (r4 >= r1) goto L5f
            java.lang.Object r1 = r12.get(r4)
            z3.M$d r1 = (z3.M.d) r1
            int r2 = r1.f86545o
            int r3 = r1.f86546p
            r5 = -1
            if (r2 == r5) goto L39
            if (r3 != r5) goto L18
            goto L39
        L18:
            int r5 = r13.size()
            r1.f86545o = r5
            int r5 = r13.size()
            int r6 = r3 - r2
            int r6 = r6 + r5
            r1.f86546p = r6
        L27:
            if (r2 > r3) goto L5c
            z3.M$b r1 = new z3.M$b
            r1.<init>()
            r11.f(r2, r1, r0)
            r1.f86506c = r4
            r13.add(r1)
            int r2 = r2 + 1
            goto L27
        L39:
            int r2 = r13.size()
            r1.f86545o = r2
            int r2 = r13.size()
            r1.f86546p = r2
            z3.M$b r1 = new z3.M$b
            r1.<init>()
            z3.a r9 = p509z3.C7038a.f86695f
            r3 = 0
            r10 = 1
            r2 = 0
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 0
            r1.i(r2, r3, r4, r5, r7, r9, r10)
            r13.add(r1)
        L5c:
            int r4 = r4 + 1
            goto L2
        L5f:
            return
    }

    public static Uf.l0 K0(Uf.l0 r2, java.util.List r3, android.os.Bundle r4, J4.s4 r5, z3.F.a r6, int r7) {
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Lb
            Uf.l0 r2 = J4.C1394f.g(r3, r5, r6)
            return r2
        Lb:
            java.lang.String r3 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"
            boolean r3 = r4.getBoolean(r3)
            r5 = 0
            r0 = 1
            if (r3 != 0) goto L25
            r3 = 6
            r1 = 7
            int[] r3 = new int[]{r3, r1}
            z3.q r1 = r6.f86459a
            boolean r3 = r1.a(r3)
            if (r3 != 0) goto L25
            r3 = r0
            goto L26
        L25:
            r3 = r5
        L26:
            java.lang.String r1 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"
            boolean r4 = r4.getBoolean(r1)
            if (r4 != 0) goto L3f
            r4 = 8
            r1 = 9
            int[] r4 = new int[]{r4, r1}
            z3.q r6 = r6.f86459a
            boolean r4 = r6.a(r4)
            if (r4 != 0) goto L3f
            r5 = r0
        L3f:
            Uf.l0 r2 = J4.C1394f.j(r2, r3, r5, r7)
            return r2
    }

    public static Uf.l0 L0(java.util.List r1, java.util.List r2, J4.s4 r3, z3.F.a r4, android.os.Bundle r5) {
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto La
            Uf.l0 r1 = J4.C1394f.k(r2, r4, r5)
        La:
            Uf.l0 r1 = J4.C1394f.g(r1, r3, r4)
            return r1
    }

    public static z3.M.c f(java.util.ArrayList r4, java.util.ArrayList r5) {
            z3.M$c r0 = new z3.M$c
            Uf.E$a r1 = new Uf.E$a
            r1.<init>()
            r1.e(r4)
            Uf.l0 r1 = r1.g()
            Uf.E$a r2 = new Uf.E$a
            r2.<init>()
            r2.e(r5)
            Uf.l0 r5 = r2.g()
            int r4 = r4.size()
            K4.g$b r2 = J4.k4.f8686a
            int[] r2 = new int[r4]
            r3 = 0
        L23:
            if (r3 >= r4) goto L2a
            r2[r3] = r3
            int r3 = r3 + 1
            goto L23
        L2a:
            r0.<init>(r1, r5, r2)
            return r0
    }

    public static int s0(J4.m4 r0) {
            J4.u4 r0 = r0.f8799c
            z3.F$d r0 = r0.f9050a
            int r0 = r0.f86470b
            return r0
    }

    public static J4.m4 z0(J4.m4 r31, int r32, java.util.List<p509z3.C7059w> r33, long r34, long r36) {
            r0 = r31
            r1 = r32
            z3.M r2 = r0.f8806j
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = 0
            r6 = r5
        L12:
            int r7 = r2.o()
            if (r6 >= r7) goto L29
            z3.M$d r7 = new z3.M$d
            r7.<init>()
            r8 = 0
            z3.M$d r7 = r2.m(r6, r7, r8)
            r3.add(r7)
            int r6 = r6 + 1
            goto L12
        L29:
            r6 = r5
        L2a:
            int r7 = r33.size()
            if (r6 >= r7) goto L67
            int r7 = r6 + r1
            r8 = r33
            java.lang.Object r9 = r8.get(r6)
            r12 = r9
            z3.w r12 = (p509z3.C7059w) r12
            z3.M$d r10 = new z3.M$d
            r10.<init>()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r5)
            r28 = -1
            r29 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r20 = 1
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r27 = -1
            r10.b(r11, r12, r13, r14, r16, r18, r20, r21, r22, r23, r25, r27, r28, r29)
            r3.add(r7, r10)
            int r6 = r6 + 1
            goto L2a
        L67:
            r8 = r33
            H0(r2, r3, r4)
            z3.M$c r2 = f(r3, r4)
            z3.M r3 = r0.f8806j
            boolean r3 = r3.p()
            if (r3 == 0) goto L7a
            r3 = r5
            goto L97
        L7a:
            J4.u4 r3 = r0.f8799c
            z3.F$d r4 = r3.f9050a
            int r4 = r4.f86470b
            if (r4 < r1) goto L88
            int r5 = r8.size()
            int r5 = r5 + r4
            goto L89
        L88:
            r5 = r4
        L89:
            z3.F$d r3 = r3.f9050a
            int r3 = r3.f86473e
            if (r3 < r1) goto L95
            int r1 = r8.size()
            int r1 = r1 + r3
            goto L96
        L95:
            r1 = r3
        L96:
            r3 = r1
        L97:
            r8 = 5
            r6 = r36
            r1 = r2
            r2 = r5
            r4 = r34
            J4.m4 r0 = B0(r0, r1, r2, r3, r4, r6, r8)
            return r0
    }

    @Override // J4.B.b
    public final p509z3.Q A() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.Q r0 = r0.f8795F
            return r0
    }

    @Override // J4.B.b
    public final boolean B() {
            r1 = this;
            int r1 = r1.u0()
            r0 = -1
            if (r1 == r0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // J4.B.b
    public final B3.c C() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            B3.c r0 = r0.f8813r
            return r0
    }

    @Override // J4.B.b
    @java.lang.Deprecated
    public final void D(boolean r3) {
            r2 = this;
            r0 = 26
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L2e
        L9:
            J4.l0 r0 = new J4.l0
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r0 = r2.f8512q
            boolean r1 = r0.f8816u
            if (r1 == r3) goto L2e
            int r1 = r0.f8815t
            J4.m4 r0 = r0.c(r1, r3)
            r2.f8512q = r0
            J4.n0 r0 = new J4.n0
            r0.<init>(r2, r3)
            r3 = 30
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r3, r0)
            r2.b()
        L2e:
            return
    }

    public final void D0(int r21, int r22, int r23) {
            r20 = this;
            r0 = r20
            r1 = r21
            J4.m4 r2 = r0.f8512q
            z3.M r2 = r2.f8806j
            int r3 = r2.o()
            r4 = r22
            int r4 = java.lang.Math.min(r4, r3)
            int r5 = r4 - r1
            int r6 = r3 - r5
            r7 = r23
            int r6 = java.lang.Math.min(r7, r6)
            if (r1 >= r3) goto La7
            if (r1 == r4) goto La7
            if (r1 != r6) goto L24
            goto La7
        L24:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r9 = 0
            r10 = r9
        L30:
            r11 = 0
            if (r10 >= r3) goto L43
            z3.M$d r13 = new z3.M$d
            r13.<init>()
            z3.M$d r11 = r2.m(r10, r13, r11)
            r7.add(r11)
            int r10 = r10 + 1
            goto L30
        L43:
            C3.d0.M(r1, r4, r6, r7)
            H0(r2, r7, r8)
            z3.M$c r3 = f(r7, r8)
            boolean r7 = r3.p()
            if (r7 != 0) goto La7
            J4.m4 r7 = r0.f8512q
            int r7 = s0(r7)
            if (r7 < r1) goto L62
            if (r7 >= r4) goto L62
            int r1 = r7 - r1
            int r1 = r1 + r6
        L60:
            r13 = r1
            goto L71
        L62:
            if (r4 > r7) goto L69
            if (r6 <= r7) goto L69
            int r1 = r7 - r5
            goto L60
        L69:
            if (r4 <= r7) goto L70
            if (r6 > r7) goto L70
            int r1 = r7 + r5
            goto L60
        L70:
            r13 = r7
        L71:
            z3.M$d r1 = new z3.M$d
            r1.<init>()
            J4.m4 r4 = r0.f8512q
            J4.u4 r4 = r4.f8799c
            z3.F$d r4 = r4.f9050a
            int r4 = r4.f86473e
            z3.M$d r2 = r2.m(r7, r1, r11)
            int r2 = r2.f86545o
            int r4 = r4 - r2
            r3.m(r13, r1, r11)
            int r1 = r1.f86545o
            int r14 = r1 + r4
            J4.m4 r11 = r0.f8512q
            long r15 = r0.getCurrentPosition()
            long r17 = r0.getContentPosition()
            r19 = 5
            r12 = r3
            J4.m4 r1 = B0(r11, r12, r13, r14, r15, r17, r19)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            r5 = 0
            r3 = 0
            r4 = 0
            r0.R0(r1, r2, r3, r4, r5)
        La7:
            return
    }

    @Override // J4.B.b
    public final void E(p509z3.y r3) {
            r2 = this;
            r0 = 19
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L33
        L9:
            J4.Q r0 = new J4.Q
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r0 = r2.f8512q
            z3.y r0 = r0.f8808m
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L33
            J4.m4 r0 = r2.f8512q
            J4.m4 r0 = r0.g(r3)
            r2.f8512q = r0
            J4.S r0 = new J4.S
            r1 = 0
            r0.<init>(r3, r1)
            r3 = 15
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r3, r0)
            r2.b()
        L33:
            return
    }

    public final void E0(J4.m4 r2, J4.m4 r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.Integer r6, java.lang.Integer r7) {
            r1 = this;
            C3.w<z3.F$c> r1 = r1.f8505i
            if (r4 == 0) goto Ld
            J4.E0 r0 = new J4.E0
            r0.<init>(r3, r4)
            r4 = 0
            r1.c(r4, r0)
        Ld:
            if (r6 == 0) goto L19
            J4.P r4 = new J4.P
            r4.<init>(r3, r6)
            r6 = 11
            r1.c(r6, r4)
        L19:
            z3.w r4 = r3.s()
            if (r7 == 0) goto L28
            J4.O0 r6 = new J4.O0
            r6.<init>(r4, r7)
            r4 = 1
            r1.c(r4, r6)
        L28:
            z3.D r4 = r2.f8797a
            z3.D r6 = r3.f8797a
            if (r4 == r6) goto L4d
            if (r4 == 0) goto L37
            boolean r4 = r4.a(r6)
            if (r4 == 0) goto L37
            goto L4d
        L37:
            G8.p r4 = new G8.p
            r7 = 1
            r4.<init>(r6, r7)
            r7 = 10
            r1.c(r7, r4)
            if (r6 == 0) goto L4d
            J4.P0 r4 = new J4.P0
            r0 = 0
            r4.<init>(r6, r0)
            r1.c(r7, r4)
        L4d:
            z3.Q r4 = r2.f8795F
            z3.Q r6 = r3.f8795F
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L61
            G8.r r4 = new G8.r
            r6 = 3
            r4.<init>(r3, r6)
            r6 = 2
            r1.c(r6, r4)
        L61:
            z3.y r4 = r2.f8791B
            z3.y r6 = r3.f8791B
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L76
            Ea.m r4 = new Ea.m
            r6 = 4
            r4.<init>(r3, r6)
            r6 = 14
            r1.c(r6, r4)
        L76:
            boolean r4 = r2.f8819y
            boolean r6 = r3.f8819y
            if (r4 == r6) goto L86
            G8.s r4 = new G8.s
            r6 = 2
            r4.<init>(r3, r6)
            r6 = 3
            r1.c(r6, r4)
        L86:
            int r4 = r2.f8790A
            int r6 = r3.f8790A
            if (r4 == r6) goto L96
            G8.t r4 = new G8.t
            r6 = 5
            r4.<init>(r3, r6)
            r6 = 4
            r1.c(r6, r4)
        L96:
            if (r5 == 0) goto La1
            J4.Q0 r4 = new J4.Q0
            r4.<init>(r3, r5)
            r5 = 5
            r1.c(r5, r4)
        La1:
            int r4 = r2.f8820z
            int r5 = r3.f8820z
            if (r4 == r5) goto Lb0
            J4.F0 r4 = new J4.F0
            r4.<init>(r3)
            r5 = 6
            r1.c(r5, r4)
        Lb0:
            boolean r4 = r2.f8818x
            boolean r5 = r3.f8818x
            if (r4 == r5) goto Lc0
            J4.G0 r4 = new J4.G0
            r5 = 0
            r4.<init>(r3, r5)
            r5 = 7
            r1.c(r5, r4)
        Lc0:
            z3.E r4 = r2.f8803g
            z3.E r5 = r3.f8803g
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Ld4
            J4.H0 r4 = new J4.H0
            r4.<init>(r3)
            r5 = 12
            r1.c(r5, r4)
        Ld4:
            int r4 = r2.f8804h
            int r5 = r3.f8804h
            if (r4 == r5) goto Le5
            Fd.b r4 = new Fd.b
            r5 = 1
            r4.<init>(r3, r5)
            r5 = 8
            r1.c(r5, r4)
        Le5:
            boolean r4 = r2.f8805i
            boolean r5 = r3.f8805i
            if (r4 == r5) goto Lf5
            J4.I0 r4 = new J4.I0
            r4.<init>(r3)
            r5 = 9
            r1.c(r5, r4)
        Lf5:
            z3.y r4 = r2.f8808m
            z3.y r5 = r3.f8808m
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L10a
            J3.g r4 = new J3.g
            r5 = 1
            r4.<init>(r3, r5)
            r5 = 15
            r1.c(r5, r4)
        L10a:
            float r4 = r2.f8809n
            float r5 = r3.f8809n
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 == 0) goto L11d
            J4.K r4 = new J4.K
            r5 = 1
            r4.<init>(r3, r5)
            r5 = 22
            r1.c(r5, r4)
        L11d:
            z3.f r4 = r2.f8812q
            z3.f r5 = r3.f8812q
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L131
            J4.K0 r4 = new J4.K0
            r4.<init>(r3)
            r5 = 20
            r1.c(r5, r4)
        L131:
            int r4 = r2.f8811p
            int r5 = r3.f8811p
            if (r4 == r5) goto L141
            J4.L0 r4 = new J4.L0
            r4.<init>(r3)
            r5 = 21
            r1.c(r5, r4)
        L141:
            B3.c r4 = r2.f8813r
            Uf.l0 r4 = r4.f872a
            B3.c r5 = r3.f8813r
            Uf.l0 r5 = r5.f872a
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L162
            J4.M0 r4 = new J4.M0
            r4.<init>(r3)
            r5 = 27
            r1.c(r5, r4)
            J3.n r4 = new J3.n
            r6 = 2
            r4.<init>(r3, r6)
            r1.c(r5, r4)
        L162:
            z3.o r4 = r2.f8814s
            z3.o r5 = r3.f8814s
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L177
            G8.g r4 = new G8.g
            r5 = 1
            r4.<init>(r3, r5)
            r5 = 29
            r1.c(r5, r4)
        L177:
            int r4 = r2.f8815t
            int r5 = r3.f8815t
            if (r4 != r5) goto L183
            boolean r4 = r2.f8816u
            boolean r5 = r3.f8816u
            if (r4 == r5) goto L18e
        L183:
            J4.S r4 = new J4.S
            r5 = 1
            r4.<init>(r3, r5)
            r5 = 30
            r1.c(r5, r4)
        L18e:
            z3.W r4 = r2.l
            z3.W r5 = r3.l
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L1a3
            G8.i r4 = new G8.i
            r5 = 1
            r4.<init>(r3, r5)
            r5 = 25
            r1.c(r5, r4)
        L1a3:
            long r4 = r2.f8792C
            long r6 = r3.f8792C
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L1b5
            J4.U r4 = new J4.U
            r4.<init>(r3)
            r5 = 16
            r1.c(r5, r4)
        L1b5:
            long r4 = r2.f8793D
            long r6 = r3.f8793D
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L1c7
            G8.k r4 = new G8.k
            r4.<init>(r3)
            r5 = 17
            r1.c(r5, r4)
        L1c7:
            long r4 = r2.f8794E
            long r6 = r3.f8794E
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L1da
            J4.N0 r4 = new J4.N0
            r5 = 0
            r4.<init>(r3, r5)
            r5 = 18
            r1.c(r5, r4)
        L1da:
            z3.P r2 = r2.f8796G
            z3.P r4 = r3.f8796G
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L1ef
            J4.Y r2 = new J4.Y
            r4 = 1
            r2.<init>(r3, r4)
            r3 = 19
            r1.c(r3, r2)
        L1ef:
            r1.b()
            return
    }

    @Override // J4.B.b
    public final void F() {
            r3 = this;
            r0 = 24
            boolean r0 = r3.y0(r0)
            if (r0 != 0) goto L9
            goto L31
        L9:
            I3.J r0 = new I3.J
            r1 = 1
            r0.<init>(r3, r1)
            r3.h(r0)
            J4.m4 r0 = r3.f8512q
            float r1 = r0.f8809n
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 == 0) goto L31
            J4.m4 r0 = r0.p(r2)
            r3.f8512q = r0
            G4.I r0 = new G4.I
            r1 = 2
            r0.<init>(r1)
            r1 = 22
            C3.w<z3.F$c> r3 = r3.f8505i
            r3.c(r1, r0)
            r3.b()
        L31:
            return
    }

    public final void F0(J4.m4 r12, J4.m4.a r13) {
            r11 = this;
            boolean r1 = r11.k()
            if (r1 != 0) goto L7
            goto L38
        L7:
            int r1 = r11.x0()
            r2 = 6
            r3 = 0
            r4 = 1
            if (r1 >= r2) goto L12
            r9 = r4
            goto L13
        L12:
            r9 = r3
        L13:
            J4.m4 r5 = r11.f8495H
            r1 = 0
            if (r5 == 0) goto L39
            z3.F$a r8 = r11.f8520z
            J4.w4 r10 = r11.f8509n
            r10.getClass()
            r6 = r12
            r7 = r13
            J4.m4 r2 = J4.k4.e(r5, r6, r7, r8, r9, r10)
            r11.f8495H = r2
            F.b<java.lang.Integer> r2 = r11.f8507k
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L38
            J4.m4 r2 = r11.f8495H
            J4.m4$a r5 = J4.m4.a.f8821c
            r11.f8495H = r1
            r6 = r2
            r7 = r5
            goto L3b
        L38:
            return
        L39:
            r6 = r12
            r7 = r13
        L3b:
            J4.m4 r5 = r11.f8512q
            z3.F$a r8 = r11.f8520z
            J4.w4 r10 = r11.f8509n
            r10.getClass()
            J4.m4 r2 = J4.k4.e(r5, r6, r7, r8, r9, r10)
            r11.f8512q = r2
            z3.F$d r7 = r5.f8800d
            z3.F$d r8 = r6.f8800d
            boolean r7 = r7.equals(r8)
            z3.F$d r8 = r5.f8801e
            if (r7 == 0) goto L61
            z3.F$d r6 = r6.f8801e
            boolean r6 = r8.equals(r6)
            if (r6 != 0) goto L5f
            goto L61
        L5f:
            r6 = r1
            goto L67
        L61:
            int r6 = r2.f8802f
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
        L67:
            z3.w r7 = r5.s()
            z3.w r9 = r2.s()
            boolean r7 = java.util.Objects.equals(r7, r9)
            if (r7 != 0) goto L7c
            int r9 = r2.f8798b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L7d
        L7c:
            r9 = r1
        L7d:
            if (r7 == 0) goto Lbb
            if (r6 == 0) goto Lbb
            int r7 = r6.intValue()
            if (r7 == 0) goto L8d
            int r7 = r6.intValue()
            if (r7 != r4) goto Lbb
        L8d:
            int r7 = r8.f86470b
            z3.F$d r8 = r2.f8801e
            int r10 = r8.f86470b
            if (r7 == r10) goto La2
            int r3 = r6.intValue()
            if (r3 != 0) goto L9c
            goto L9d
        L9c:
            r4 = 2
        L9d:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            goto Lbb
        La2:
            int r4 = r5.f8804h
            if (r4 == 0) goto Lbb
            int r4 = r6.intValue()
            if (r4 != 0) goto Lbb
            z3.F$d r4 = r5.f8800d
            int r4 = r4.f86476h
            r7 = -1
            if (r4 != r7) goto Lbb
            int r4 = r8.f86476h
            if (r4 != r7) goto Lbb
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
        Lbb:
            z3.M r3 = r5.f8806j
            z3.M r4 = r2.f8806j
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto Lcc
            int r3 = r2.f8807k
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto Lcd
        Lcc:
            r3 = r1
        Lcd:
            int r4 = r5.w
            int r7 = r2.w
            if (r4 != r7) goto Le0
            boolean r4 = r5.f8817v
            boolean r8 = r2.f8817v
            if (r4 == r8) goto Lda
            goto Le0
        Lda:
            r0 = r11
            r4 = r1
            r1 = r5
            r5 = r6
            r6 = r9
            goto Le5
        Le0:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            goto Lda
        Le5:
            r0.E0(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // J4.B.b
    @java.lang.Deprecated
    public final void G() {
            r3 = this;
            r0 = 26
            boolean r0 = r3.y0(r0)
            if (r0 != 0) goto L9
            goto L20
        L9:
            I3.u r0 = new I3.u
            r0.<init>(r3)
            r3.h(r0)
            J4.m4 r0 = r3.f8512q
            int r1 = r0.f8815t
            int r1 = r1 + 1
            z3.o r2 = r0.f8814s
            int r2 = r2.f86814c
            if (r2 == 0) goto L21
            if (r1 > r2) goto L20
            goto L21
        L20:
            return
        L21:
            boolean r2 = r0.f8816u
            J4.m4 r0 = r0.c(r1, r2)
            r3.f8512q = r0
            J4.f0 r0 = new J4.f0
            r0.<init>(r3, r1)
            r1 = 30
            C3.w<z3.F$c> r3 = r3.f8505i
            r3.c(r1, r0)
            r3.b()
            return
    }

    public final void G0(int r3, int r4) {
            r2 = this;
            C3.L r0 = r2.f8490C
            int r1 = r0.f1642a
            if (r1 != r3) goto Lc
            int r0 = r0.f1643b
            if (r0 == r4) goto Lb
            goto Lc
        Lb:
            return
        Lc:
            C3.L r0 = new C3.L
            r0.<init>(r3, r4)
            r2.f8490C = r0
            J4.s0 r0 = new J4.s0
            r0.<init>(r3, r4)
            C3.w<z3.F$c> r2 = r2.f8505i
            r3 = 24
            r2.f(r3, r0)
            return
    }

    @Override // J4.B.b
    public final p509z3.P H() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.P r0 = r0.f8796G
            return r0
    }

    @Override // J4.B.b
    public final void I() {
            r8 = this;
            r0 = 9
            boolean r0 = r8.y0(r0)
            if (r0 != 0) goto L9
            goto L5b
        L9:
            I3.v r0 = new I3.v
            r1 = 1
            r0.<init>(r8, r1)
            r8.h(r0)
            J4.m4 r0 = r8.f8512q
            z3.M r0 = r0.f8806j
            boolean r1 = r0.p()
            if (r1 != 0) goto L5b
            boolean r1 = r8.isPlayingAd()
            if (r1 == 0) goto L23
            goto L5b
        L23:
            boolean r1 = r8.B()
            r2 = 1
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 == 0) goto L37
            int r0 = r8.u0()
            r8.M0(r0, r2, r3)
            return
        L37:
            J4.m4 r1 = r8.f8512q
            int r1 = s0(r1)
            z3.M$d r5 = new z3.M$d
            r5.<init>()
            r6 = 0
            z3.M$d r0 = r0.m(r1, r5, r6)
            boolean r1 = r0.f86541j
            if (r1 == 0) goto L5b
            boolean r0 = r0.a()
            if (r0 == 0) goto L5b
            J4.m4 r0 = r8.f8512q
            int r0 = s0(r0)
            r8.M0(r0, r2, r3)
        L5b:
            return
    }

    public final void I0(int r13, int r14) {
            r12 = this;
            J4.m4 r1 = r12.f8512q
            z3.M r1 = r1.f8806j
            int r1 = r1.o()
            int r3 = java.lang.Math.min(r14, r1)
            if (r13 >= r1) goto L61
            if (r13 == r3) goto L61
            if (r1 != 0) goto L13
            goto L61
        L13:
            J4.m4 r1 = r12.f8512q
            int r1 = s0(r1)
            r9 = 1
            r10 = 0
            if (r1 < r13) goto L27
            J4.m4 r1 = r12.f8512q
            int r1 = s0(r1)
            if (r1 >= r3) goto L27
            r11 = r9
            goto L28
        L27:
            r11 = r10
        L28:
            J4.m4 r1 = r12.f8512q
            long r5 = r12.getCurrentPosition()
            long r7 = r12.getContentPosition()
            r4 = 0
            r2 = r13
            J4.m4 r1 = A0(r1, r2, r3, r4, r5, r7)
            J4.m4 r4 = r12.f8512q
            J4.u4 r4 = r4.f8799c
            z3.F$d r4 = r4.f9050a
            int r4 = r4.f86470b
            if (r4 < r13) goto L45
            if (r4 >= r3) goto L45
            goto L46
        L45:
            r9 = r10
        L46:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            r3 = 0
            if (r11 == 0) goto L53
            r4 = 4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L54
        L53:
            r4 = r3
        L54:
            if (r9 == 0) goto L5b
            r3 = 3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L5b:
            r5 = r3
            r3 = 0
            r0 = r12
            r0.R0(r1, r2, r3, r4, r5)
        L61:
            return
    }

    @Override // J4.B.b
    public final int J() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            int r0 = r0.f8815t
            return r0
    }

    public final void J0(int r17, int r18, java.util.List<p509z3.C7059w> r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            J4.m4 r2 = r0.f8512q
            z3.M r2 = r2.f8806j
            int r2 = r2.o()
            if (r1 <= r2) goto Lf
            return
        Lf:
            J4.m4 r3 = r0.f8512q
            z3.M r3 = r3.f8806j
            boolean r3 = r3.p()
            if (r3 == 0) goto L26
            r5 = 0
            r2 = -1
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1 = r19
            r0.O0(r1, r2, r3, r5)
            return
        L26:
            r8 = r0
            r0 = r18
            int r2 = java.lang.Math.min(r0, r2)
            J4.m4 r9 = r8.f8512q
            long r12 = r8.getCurrentPosition()
            long r14 = r8.getContentPosition()
            r11 = r19
            r10 = r2
            J4.m4 r0 = z0(r9, r10, r11, r12, r14)
            long r4 = r8.getCurrentPosition()
            long r6 = r8.getContentPosition()
            r3 = 1
            J4.m4 r0 = A0(r0, r1, r2, r3, r4, r6)
            J4.m4 r3 = r8.f8512q
            J4.u4 r3 = r3.f8799c
            z3.F$d r3 = r3.f9050a
            int r3 = r3.f86470b
            r4 = 0
            if (r3 < r1) goto L5a
            if (r3 >= r2) goto L5a
            r1 = 1
            goto L5b
        L5a:
            r1 = r4
        L5b:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r3 = 0
            if (r1 == 0) goto L68
            r4 = 4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L69
        L68:
            r4 = r3
        L69:
            if (r1 == 0) goto L70
            r1 = 3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
        L70:
            r5 = r3
            r3 = 0
            r1 = r0
            r0 = r8
            r0.R0(r1, r2, r3, r4, r5)
            return
    }

    @Override // J4.B.b
    public final long K() {
            r2 = this;
            J4.m4 r2 = r2.f8512q
            J4.u4 r2 = r2.f8799c
            long r0 = r2.f9057h
            return r0
    }

    @Override // J4.B.b
    public final z3.F.a L() {
            r0 = this;
            z3.F$a r0 = r0.f8520z
            return r0
    }

    @Override // J4.B.b
    public final void M(p509z3.P r3) {
            r2 = this;
            r0 = 29
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L2d
        L9:
            D9.j r0 = new D9.j
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r0 = r2.f8512q
            z3.P r1 = r0.f8796G
            if (r3 == r1) goto L2d
            J4.m4 r0 = r0.o(r3)
            r2.f8512q = r0
            D9.k r0 = new D9.k
            r1 = 1
            r0.<init>(r3, r1)
            r3 = 19
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r3, r0)
            r2.b()
        L2d:
            return
    }

    public final void M0(int r50, int r51, long r52) {
            r49 = this;
            r0 = r49
            r3 = r50
            r13 = r52
            J4.m4 r1 = r0.f8512q
            z3.M r1 = r1.f8806j
            boolean r2 = r1.p()
            if (r2 != 0) goto L16
            int r2 = r1.o()
            if (r3 >= r2) goto L203
        L16:
            boolean r2 = r0.isPlayingAd()
            if (r2 == 0) goto L1e
            goto L203
        L1e:
            J4.m4 r2 = r0.f8512q
            int r4 = r2.f8790A
            r15 = 1
            if (r4 != r15) goto L27
            r4 = r15
            goto L28
        L27:
            r4 = 2
        L28:
            z3.D r5 = r2.f8797a
            J4.m4 r2 = r2.f(r4, r5)
            J4.e1$b r4 = r0.v0(r1, r3, r13)
            r5 = 0
            r6 = 0
            if (r4 != 0) goto La3
            z3.F$d r1 = new z3.F$d
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r16 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            r9 = r6
            if (r16 != 0) goto L45
            r7 = r9
            goto L46
        L45:
            r7 = r13
        L46:
            r11 = r9
            if (r16 != 0) goto L4a
            goto L4b
        L4a:
            r9 = r13
        L4b:
            r4 = 0
            r2 = r5
            r5 = 0
            r6 = r2
            r2 = 0
            r17 = r11
            r11 = -1
            r12 = -1
            r19 = r6
            r6 = r50
            r13 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r9, r11, r12)
            J4.m4 r2 = r0.f8512q
            z3.M r3 = r2.f8806j
            r4 = r16
            J4.u4 r16 = new J4.u4
            J4.m4 r5 = r0.f8512q
            J4.u4 r5 = r5.f8799c
            boolean r5 = r5.f9051b
            long r19 = android.os.SystemClock.elapsedRealtime()
            J4.m4 r6 = r0.f8512q
            J4.u4 r6 = r6.f8799c
            long r7 = r6.f9053d
            if (r4 != 0) goto L7a
            r23 = r13
            goto L7c
        L7a:
            r23 = r52
        L7c:
            if (r4 != 0) goto L81
            r32 = r13
            goto L83
        L81:
            r32 = r52
        L83:
            r25 = 0
            r26 = 0
            long r9 = r6.f9057h
            long r11 = r6.f9058i
            r17 = r1
            r18 = r5
            r21 = r7
            r28 = r9
            r30 = r11
            r16.<init>(r17, r18, r19, r21, r23, r25, r26, r28, r30, r32)
            r4 = r16
            J4.m4 r1 = C0(r2, r3, r1, r4, r15)
            r2 = r1
            r1 = r15
            r6 = 0
            goto L1d3
        La3:
            r13 = r6
            J4.u4 r3 = r2.f8799c
            z3.F$d r5 = r3.f9050a
            int r5 = r5.f86473e
            z3.M$b r6 = new z3.M$b
            r6.<init>()
            r7 = 0
            r1.f(r5, r6, r7)
            z3.M$b r8 = new z3.M$b
            r8.<init>()
            int r9 = r4.f8523a
            r1.f(r9, r8, r7)
            if (r5 == r9) goto Lc1
            r10 = r15
            goto Lc2
        Lc1:
            r10 = r7
        Lc2:
            long r11 = r0.getCurrentPosition()
            long r11 = C3.d0.N(r11)
            long r13 = r6.f86508e
            long r11 = r11 - r13
            long r13 = r4.f8524b
            if (r10 != 0) goto Ld9
            int r4 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r4 != 0) goto Ld9
            r6 = r7
            r1 = r15
            goto L1d3
        Ld9:
            z3.F$d r3 = r3.f9050a
            int r4 = r3.f86476h
            r15 = -1
            if (r4 != r15) goto Le2
            r4 = 1
            goto Le3
        Le2:
            r4 = r7
        Le3:
            F3.m.y(r4)
            z3.F$d r16 = new z3.F$d
            int r4 = r6.f86506c
            z3.w r3 = r3.f86471c
            r50 = r8
            long r7 = r6.f86508e
            long r7 = r7 + r11
            long r22 = C3.d0.e0(r7)
            long r6 = r6.f86508e
            long r6 = r6 + r11
            long r24 = C3.d0.e0(r6)
            r26 = -1
            r27 = -1
            r17 = 0
            r20 = 0
            r19 = r3
            r18 = r4
            r21 = r5
            r16.<init>(r17, r18, r19, r20, r21, r22, r24, r26, r27)
            r3 = r16
            r4 = r50
            r6 = 0
            r1.f(r9, r4, r6)
            z3.M$d r5 = new z3.M$d
            r5.<init>()
            int r7 = r4.f86506c
            r1.n(r7, r5)
            long r7 = r4.f86508e
            long r7 = r7 + r13
            long r22 = C3.d0.e0(r7)
            z3.F$d r32 = new z3.F$d
            int r1 = r4.f86506c
            z3.w r7 = r5.f86534c
            r26 = -1
            r27 = -1
            r17 = 0
            r20 = 0
            r24 = r22
            r18 = r1
            r19 = r7
            r21 = r9
            r16 = r32
            r16.<init>(r17, r18, r19, r20, r21, r22, r24, r26, r27)
            r9 = r16
            r7 = r22
            r1 = 1
            J4.m4 r2 = r2.h(r3, r9, r1)
            if (r10 != 0) goto L150
            int r3 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r3 >= 0) goto L153
        L150:
            r32 = r9
            goto L1a2
        L153:
            J4.u4 r3 = r2.f8799c
            long r7 = r3.f9056g
            long r7 = C3.d0.N(r7)
            long r10 = r13 - r11
            long r7 = r7 - r10
            r11 = 0
            long r7 = java.lang.Math.max(r11, r7)
            long r3 = r4.f86508e
            long r3 = r3 + r13
            long r3 = r3 + r7
            long r3 = C3.d0.e0(r3)
            J4.u4 r31 = new J4.u4
            long r34 = android.os.SystemClock.elapsedRealtime()
            long r10 = r5.f86544n
            long r36 = C3.d0.e0(r10)
            long r10 = r5.f86544n
            long r10 = C3.d0.e0(r10)
            int r40 = J4.k4.b(r3, r10)
            long r41 = C3.d0.e0(r7)
            r33 = 0
            r43 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r45 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r47 = r3
            r38 = r3
            r32 = r9
            r31.<init>(r32, r33, r34, r36, r38, r40, r41, r43, r45, r47)
            r3 = r31
            J4.m4 r2 = r2.j(r3)
            goto L1d3
        L1a2:
            J4.u4 r31 = new J4.u4
            long r34 = android.os.SystemClock.elapsedRealtime()
            long r3 = r5.f86544n
            long r36 = C3.d0.e0(r3)
            long r3 = r5.f86544n
            long r3 = C3.d0.e0(r3)
            int r40 = J4.k4.b(r7, r3)
            r43 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r45 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r33 = 0
            r41 = 0
            r47 = r7
            r38 = r7
            r31.<init>(r32, r33, r34, r36, r38, r40, r41, r43, r45, r47)
            r3 = r31
            J4.m4 r2 = r2.j(r3)
        L1d3:
            J4.m4 r3 = r0.f8512q
            z3.M r3 = r3.f8806j
            boolean r3 = r3.p()
            J4.u4 r4 = r2.f8799c
            if (r3 != 0) goto L1ef
            z3.F$d r3 = r4.f9050a
            int r3 = r3.f86470b
            J4.m4 r5 = r0.f8512q
            J4.u4 r5 = r5.f8799c
            z3.F$d r5 = r5.f9050a
            int r5 = r5.f86470b
            if (r3 == r5) goto L1ef
            r15 = r1
            goto L1f0
        L1ef:
            r15 = r6
        L1f0:
            if (r15 != 0) goto L204
            z3.F$d r1 = r4.f9050a
            long r3 = r1.f86474f
            J4.m4 r1 = r0.f8512q
            J4.u4 r1 = r1.f8799c
            z3.F$d r1 = r1.f9050a
            long r5 = r1.f86474f
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L203
            goto L204
        L203:
            return
        L204:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r51)
            if (r15 == 0) goto L211
            java.lang.Integer r1 = java.lang.Integer.valueOf(r51)
        L20e:
            r5 = r1
            r1 = r2
            goto L213
        L211:
            r1 = 0
            goto L20e
        L213:
            r2 = 0
            r3 = 0
            r0.R0(r1, r2, r3, r4, r5)
            return
    }

    @Override // J4.B.b
    public final long N() {
            r2 = this;
            J4.m4 r2 = r2.f8512q
            long r0 = r2.f8794E
            return r0
    }

    public final void N0(int r5, long r6) {
            r4 = this;
            long r0 = r4.getCurrentPosition()
            long r0 = r0 + r6
            long r6 = r4.getDuration()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 == 0) goto L16
            long r0 = java.lang.Math.min(r0, r6)
        L16:
            r6 = 0
            long r6 = java.lang.Math.max(r0, r6)
            J4.m4 r0 = r4.f8512q
            int r0 = s0(r0)
            r4.M0(r0, r5, r6)
            return
    }

    @Override // J4.B.b
    public final p509z3.W O() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.W r0 = r0.l
            return r0
    }

    public final void O0(java.util.List<p509z3.C7059w> r35, int r36, long r37, boolean r39) {
            r34 = this;
            r0 = r34
            r1 = r35
            r2 = r36
            r3 = 1
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            r12 = r6
        L17:
            int r7 = r1.size()
            if (r12 >= r7) goto L68
            java.lang.Object r7 = r1.get(r12)
            r9 = r7
            z3.w r9 = (p509z3.C7059w) r9
            Uf.L<java.lang.String> r7 = J4.C1463t.f9003a
            z3.M$d r7 = new z3.M$d
            r7.<init>()
            r22 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r26 = 0
            r10 = 0
            r24 = r12
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 1
            r18 = 0
            r19 = 0
            r20 = 0
            r25 = r24
            r7.b(r8, r9, r10, r11, r13, r15, r17, r18, r19, r20, r22, r24, r25, r26)
            r4.add(r7)
            z3.M$b r9 = new z3.M$b
            r9.<init>()
            z3.a r17 = p509z3.C7038a.f86695f
            r11 = 0
            r18 = 1
            r10 = 0
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r15 = 0
            r12 = r24
            r9.i(r10, r11, r12, r13, r15, r17, r18)
            r5.add(r9)
            int r12 = r24 + 1
            goto L17
        L68:
            z3.M$c r4 = f(r4, r5)
            boolean r5 = r4.p()
            Uf.l0 r7 = r4.f86512e
            if (r5 != 0) goto L7f
            int r5 = r7.f22822d
            if (r2 >= r5) goto L79
            goto L7f
        L79:
            z3.u r0 = new z3.u
            r0.<init>()
            throw r0
        L7f:
            r5 = -1
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r39 == 0) goto L99
            boolean r2 = r4.p()
            if (r2 == 0) goto L8f
            r2 = r6
            goto L97
        L8f:
            J4.m4 r2 = r0.f8512q
            boolean r2 = r2.f8805i
            int r2 = r4.a(r2)
        L97:
            r12 = r9
            goto Lbd
        L99:
            if (r2 != r5) goto Lbb
            J4.m4 r2 = r0.f8512q
            J4.u4 r2 = r2.f8799c
            z3.F$d r2 = r2.f9050a
            int r11 = r2.f86470b
            boolean r12 = r4.p()
            if (r12 != 0) goto Lb7
            int r7 = r7.f22822d
            if (r11 < r7) goto Lb7
            J4.m4 r2 = r0.f8512q
            boolean r2 = r2.f8805i
            int r2 = r4.a(r2)
            r6 = r3
            goto L97
        Lb7:
            long r12 = r2.f86474f
            r2 = r11
            goto Lbd
        Lbb:
            r12 = r37
        Lbd:
            J4.e1$b r7 = r0.v0(r4, r2, r12)
            if (r7 != 0) goto L117
            z3.F$d r14 = new z3.F$d
            int r1 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            r9 = 0
            if (r1 != 0) goto Lce
            r20 = r9
            goto Ld0
        Lce:
            r20 = r12
        Ld0:
            if (r1 != 0) goto Ld5
            r22 = r9
            goto Ld7
        Ld5:
            r22 = r12
        Ld7:
            r17 = 0
            r18 = 0
            r15 = 0
            r24 = -1
            r25 = -1
            r19 = r2
            r16 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r22, r24, r25)
            J4.u4 r7 = new J4.u4
            long r17 = android.os.SystemClock.elapsedRealtime()
            if (r1 != 0) goto Lf2
            r21 = r9
            goto Lf4
        Lf2:
            r21 = r12
        Lf4:
            if (r1 != 0) goto Lf9
            r30 = r9
            goto Lfb
        Lf9:
            r30 = r12
        Lfb:
            r26 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r28 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r16 = 0
            r19 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r23 = 0
            r24 = 0
            r15 = r14
            r14 = r7
            r14.<init>(r15, r16, r17, r19, r21, r23, r24, r26, r28, r30)
            r14 = r15
            goto L165
        L117:
            z3.F$d r14 = new z3.F$d
            java.lang.Object r1 = r1.get(r2)
            r17 = r1
            z3.w r17 = (p509z3.C7059w) r17
            long r9 = r7.f8524b
            long r20 = C3.d0.e0(r9)
            long r22 = C3.d0.e0(r9)
            r18 = 0
            int r1 = r7.f8523a
            r15 = 0
            r24 = -1
            r25 = -1
            r19 = r1
            r16 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r22, r24, r25)
            J4.u4 r16 = new J4.u4
            long r19 = android.os.SystemClock.elapsedRealtime()
            long r23 = C3.d0.e0(r9)
            long r32 = C3.d0.e0(r9)
            r28 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r30 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r18 = 0
            r21 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r25 = 0
            r26 = 0
            r17 = r14
            r16.<init>(r17, r18, r19, r21, r23, r25, r26, r28, r30, r32)
            r7 = r16
        L165:
            J4.m4 r1 = r0.f8512q
            r9 = 4
            J4.m4 r1 = C0(r1, r4, r14, r7, r9)
            int r7 = r1.f8790A
            if (r2 == r5) goto L17e
            if (r7 == r3) goto L17e
            boolean r2 = r4.p()
            if (r2 != 0) goto L17d
            if (r6 == 0) goto L17b
            goto L17d
        L17b:
            r7 = 2
            goto L17e
        L17d:
            r7 = r9
        L17e:
            J4.m4 r2 = r0.f8512q
            z3.D r2 = r2.f8797a
            J4.m4 r1 = r1.f(r7, r2)
            J4.m4 r2 = r0.f8512q
            z3.M r2 = r2.f8806j
            boolean r2 = r2.p()
            r3 = 0
            if (r2 != 0) goto L197
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            r4 = r2
            goto L198
        L197:
            r4 = r3
        L198:
            J4.m4 r2 = r0.f8512q
            z3.M r2 = r2.f8806j
            boolean r2 = r2.p()
            if (r2 == 0) goto L1ad
            z3.M r2 = r1.f8806j
            boolean r2 = r2.p()
            if (r2 != 0) goto L1ab
            goto L1ad
        L1ab:
            r5 = r3
            goto L1b3
        L1ad:
            r2 = 3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            goto L1ab
        L1b3:
            r3 = 0
            r2 = r8
            r0.R0(r1, r2, r3, r4, r5)
            return
    }

    @Override // J4.B.b
    public final void P(p509z3.C7059w r2, int r3) {
            r1 = this;
            r0 = 20
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            if (r3 < 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            F3.m.n(r0)
            J4.W0 r0 = new J4.W0
            r0.<init>(r1, r3, r2)
            r1.h(r0)
            int r0 = r3 + 1
            Uf.l0 r2 = Uf.E.E(r2)
            r1.J0(r3, r0, r2)
            return
    }

    public final void P0(boolean r10) {
            r9 = this;
            J4.m4 r0 = r9.f8512q
            int r1 = r0.f8820z
            r7 = 1
            if (r1 != r7) goto La
            r2 = 0
            r8 = r2
            goto Lb
        La:
            r8 = r1
        Lb:
            boolean r2 = r0.f8817v
            if (r2 != r10) goto L12
            if (r1 != r8) goto L12
            return
        L12:
            long r1 = r9.f8493F
            long r3 = r9.f8494G
            J4.B r5 = r9.t0()
            long r5 = r5.f7999f
            long r0 = J4.k4.c(r0, r1, r3, r5)
            r9.f8493F = r0
            long r0 = android.os.SystemClock.elapsedRealtime()
            r9.f8494G = r0
            J4.m4 r0 = r9.f8512q
            J4.m4 r2 = r0.d(r7, r8, r10)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            r6 = 0
            r3 = 0
            r5 = 0
            r1 = r9
            r1.R0(r2, r3, r4, r5, r6)
            return
    }

    @Override // J4.B.b
    public final p509z3.C7052o Q() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.o r0 = r0.f8814s
            return r0
    }

    public final void Q0(android.view.Surface r3, int r4, int r5) {
            r2 = this;
            boolean r0 = r2.k()
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r2.x0()
            r1 = 8
            if (r0 < r1) goto L18
            J4.c1 r0 = new J4.c1
            r0.<init>(r2, r3, r4, r5)
            r2.i(r0)
            return
        L18:
            J4.P r4 = new J4.P
            r4.<init>(r2, r3)
            r2.i(r4)
            return
    }

    @Override // J4.B.b
    public final void R(int r3, int r4) {
            r2 = this;
            r0 = 33
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L3a
        L9:
            J4.V r0 = new J4.V
            r0.<init>(r2, r3, r4)
            r2.h(r0)
            J4.m4 r4 = r2.f8512q
            z3.o r0 = r4.f8814s
            int r1 = r4.f8815t
            if (r1 == r3) goto L3a
            int r1 = r0.f86813b
            if (r1 > r3) goto L3a
            int r0 = r0.f86814c
            if (r0 == 0) goto L23
            if (r3 > r0) goto L3a
        L23:
            boolean r0 = r4.f8816u
            J4.m4 r4 = r4.c(r3, r0)
            r2.f8512q = r4
            J4.W r4 = new J4.W
            r4.<init>(r2, r3)
            r3 = 30
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r3, r4)
            r2.b()
        L3a:
            return
    }

    public final void R0(J4.m4 r8, java.lang.Integer r9, java.lang.Integer r10, java.lang.Integer r11, java.lang.Integer r12) {
            r7 = this;
            J4.m4 r1 = r7.f8512q
            r7.f8512q = r8
            r0 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.E0(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // J4.B.b
    public final void S(p509z3.C7059w r9) {
            r8 = this;
            r0 = 31
            boolean r0 = r8.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            J4.M r0 = new J4.M
            r1 = 0
            r0.<init>(r8, r1, r9)
            r8.h(r0)
            java.util.List r3 = java.util.Collections.singletonList(r9)
            r4 = -1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 1
            r2 = r8
            r2.O0(r3, r4, r5, r7)
            return
    }

    @Override // J4.B.b
    public final void T(java.util.List<p509z3.C7059w> r9, int r10, long r11) {
            r8 = this;
            r0 = 20
            boolean r0 = r8.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            J4.F r1 = new J4.F
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5)
            r2.h(r1)
            r7 = 0
            r2.O0(r3, r4, r5, r7)
            return
    }

    @Override // J4.B.b
    public final long U() {
            r2 = this;
            J4.m4 r2 = r2.f8512q
            long r0 = r2.f8793D
            return r0
    }

    @Override // J4.B.b
    public final void V(int r2, java.util.List<p509z3.C7059w> r3) {
            r1 = this;
            r0 = 20
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            if (r2 < 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            F3.m.n(r0)
            J4.I r0 = new J4.I
            r0.<init>(r1, r2, r3)
            r1.h(r0)
            r1.c(r2, r3)
            return
    }

    @Override // J4.B.b
    public final void W(p509z3.C7059w r8, long r9) {
            r7 = this;
            r0 = 31
            boolean r0 = r7.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            J4.a1 r0 = new J4.a1
            r0.<init>(r7, r8, r9)
            r7.h(r0)
            java.util.List r2 = java.util.Collections.singletonList(r8)
            r3 = -1
            r6 = 0
            r1 = r7
            r4 = r9
            r1.O0(r2, r3, r4, r6)
            return
    }

    @Override // J4.B.b
    public final p509z3.y X() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.y r0 = r0.f8808m
            return r0
    }

    @Override // J4.B.b
    public final void Y(z3.F.c r1) {
            r0 = this;
            C3.w<z3.F$c> r0 = r0.f8505i
            r0.a(r1)
            return
    }

    @Override // J4.B.b
    public final int Z() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            int r0 = s0(r0)
            return r0
    }

    @Override // J4.B.b
    public final p509z3.D a() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.D r0 = r0.f8797a
            return r0
    }

    @Override // J4.B.b
    public final void a0(int r2, int r3) {
            r1 = this;
            r0 = 20
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            if (r2 < 0) goto Lf
            if (r3 < 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            F3.m.n(r0)
            J4.u0 r0 = new J4.u0
            r0.<init>(r1, r2, r3)
            r1.h(r0)
            int r0 = r2 + 1
            r1.D0(r2, r0, r3)
            return
    }

    @Override // J4.B.b
    public final void b(p509z3.E r3) {
            r2 = this;
            r0 = 13
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L33
        L9:
            J4.J0 r0 = new J4.J0
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r0 = r2.f8512q
            z3.E r0 = r0.f8803g
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L33
            J4.m4 r0 = r2.f8512q
            J4.m4 r0 = r0.e(r3)
            r2.f8512q = r0
            G8.l r0 = new G8.l
            r1 = 1
            r0.<init>(r3, r1)
            r3 = 12
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r3, r0)
            r2.b()
        L33:
            return
    }

    @Override // J4.B.b
    public final void b0(int r2, int r3, int r4) {
            r1 = this;
            r0 = 20
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            if (r2 < 0) goto L11
            if (r2 > r3) goto L11
            if (r4 < 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            F3.m.n(r0)
            J4.c0 r0 = new J4.c0
            r0.<init>(r1, r2, r3, r4)
            r1.h(r0)
            r1.D0(r2, r3, r4)
            return
    }

    public final void c(int r14, java.util.List<p509z3.C7059w> r15) {
            r13 = this;
            boolean r0 = r15.isEmpty()
            if (r0 == 0) goto L7
            return
        L7:
            J4.m4 r0 = r13.f8512q
            z3.M r0 = r0.f8806j
            boolean r0 = r0.p()
            if (r0 == 0) goto L1e
            r6 = 0
            r3 = -1
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1 = r13
            r2 = r15
            r1.O0(r2, r3, r4, r6)
            return
        L1e:
            r1 = r13
            r2 = r15
            J4.m4 r13 = r1.f8512q
            z3.M r13 = r13.f8806j
            int r13 = r13.o()
            int r3 = java.lang.Math.min(r14, r13)
            r4 = r2
            J4.m4 r2 = r1.f8512q
            long r5 = r1.getCurrentPosition()
            long r7 = r1.getContentPosition()
            J4.m4 r8 = z0(r2, r3, r4, r5, r7)
            J4.m4 r13 = r1.f8512q
            z3.M r13 = r13.f8806j
            boolean r13 = r13.p()
            if (r13 == 0) goto L4c
            r13 = 3
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
        L4a:
            r12 = r13
            goto L4e
        L4c:
            r13 = 0
            goto L4a
        L4e:
            r13 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r13)
            r10 = 0
            r11 = 0
            r7 = r1
            r7.R0(r8, r9, r10, r11, r12)
            return
    }

    @Override // J4.B.b
    public final void c0(java.util.List<p509z3.C7059w> r2) {
            r1 = this;
            r0 = 20
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            J4.N r0 = new J4.N
            r0.<init>(r1, r2)
            r1.h(r0)
            J4.m4 r0 = r1.f8512q
            z3.M r0 = r0.f8806j
            int r0 = r0.o()
            r1.c(r0, r2)
            return
    }

    public final void d() {
            r3 = this;
            J4.i4$g r0 = r3.f8489B
            r1 = 0
            if (r0 == 0) goto Lc
            J4.e1$e r2 = r3.f8504h
            r0.removeCallback(r2)
            r3.f8489B = r1
        Lc:
            android.view.Surface r0 = r3.f8488A
            if (r0 == 0) goto L12
            r3.f8488A = r1
        L12:
            return
    }

    @Override // J4.B.b
    public final boolean d0() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            boolean r0 = r0.f8816u
            return r0
    }

    public final z3.F.a e(z3.F.a r7, z3.F.a r8) {
            r6 = this;
            z3.F$a r7 = J4.k4.d(r7, r8)
            J4.m4 r6 = r6.f8512q
            z3.o r6 = r6.f8814s
            int r6 = r6.f86812a
            if (r6 != 0) goto Le
            r6 = 1
            goto Lf
        Le:
            r6 = 0
        Lf:
            r8 = 32
            boolean r0 = r7.a(r8)
            r1 = 34
            r2 = 26
            r3 = 33
            r4 = 25
            if (r0 == 0) goto L2e
            if (r6 == 0) goto L2d
            int[] r0 = new int[]{r4, r3, r2, r1}
            z3.q r5 = r7.f86459a
            boolean r0 = r5.a(r0)
            if (r0 != 0) goto L2e
        L2d:
            return r7
        L2e:
            z3.F$a$a r0 = new z3.F$a$a
            r0.<init>(r7)
            z3.q$a r7 = r0.f86461a
            r7.a(r8)
            r0.c(r4, r6)
            r0.c(r3, r6)
            r0.c(r2, r6)
            r0.c(r1, r6)
            z3.F$a r6 = r0.b()
            return r6
    }

    @Override // J4.B.b
    @java.lang.Deprecated
    public final void e0(int r4) {
            r3 = this;
            r0 = 25
            boolean r0 = r3.y0(r0)
            if (r0 != 0) goto L9
            goto L3a
        L9:
            J4.y0 r0 = new J4.y0
            r0.<init>(r3, r4)
            r3.h(r0)
            J4.m4 r0 = r3.f8512q
            z3.o r1 = r0.f8814s
            int r2 = r0.f8815t
            if (r2 == r4) goto L3a
            int r2 = r1.f86813b
            if (r2 > r4) goto L3a
            int r1 = r1.f86814c
            if (r1 == 0) goto L23
            if (r4 > r1) goto L3a
        L23:
            boolean r1 = r0.f8816u
            J4.m4 r0 = r0.c(r4, r1)
            r3.f8512q = r0
            J4.z0 r0 = new J4.z0
            r0.<init>(r3, r4)
            r4 = 30
            C3.w<z3.F$c> r3 = r3.f8505i
            r3.c(r4, r0)
            r3.b()
        L3a:
            return
    }

    @Override // J4.B.b
    public final void f0(J4.i4.g r5) {
            r4 = this;
            r0 = 27
            boolean r1 = r4.y0(r0)
            if (r1 != 0) goto L9
            goto L22
        L9:
            r1 = 0
            r2 = 0
            if (r5 != 0) goto L1e
            boolean r5 = r4.y0(r0)
            if (r5 != 0) goto L14
            goto L22
        L14:
            r4.d()
            r4.Q0(r1, r2, r2)
            r4.G0(r2, r2)
            return
        L1e:
            J4.i4$g r0 = r4.f8489B
            if (r0 != r5) goto L23
        L22:
            return
        L23:
            r4.d()
            r4.f8489B = r5
            J4.e1$e r0 = r4.f8504h
            r5.f8636c = r0
            android.view.Surface r0 = r5.f8634a
            if (r0 == 0) goto L51
            boolean r3 = r0.isValid()
            if (r3 == 0) goto L51
            r4.f8488A = r0
            android.graphics.Rect r5 = r5.f8635b
            int r1 = r5.width()
            int r2 = r5.height()
            r4.Q0(r0, r1, r2)
            int r0 = r5.width()
            int r5 = r5.height()
            r4.G0(r0, r5)
            return
        L51:
            r4.f8488A = r1
            r4.Q0(r1, r2, r2)
            r4.G0(r2, r2)
            return
    }

    public final Zf.q<J4.v4> g(J4.r r5, J4.C1391e1.c r6, boolean r7) {
            r4 = this;
            if (r5 == 0) goto L55
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L16
            android.media.session.MediaController r0 = r4.f8492E
            if (r0 == 0) goto L16
            android.media.session.MediaController$TransportControls r0 = r0.getTransportControls()
            java.lang.String r1 = "androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST"
            r2 = 0
            r0.sendCustomAction(r1, r2)
        L16:
            J4.v4 r0 = new J4.v4
            r1 = 1
            r0.<init>(r1)
            J4.q4 r1 = r4.f8498b
            J4.q4$a r0 = r1.a(r0)
            F.b<java.lang.Integer> r2 = r4.f8507k
            int r3 = r0.f8974h
            if (r7 == 0) goto L39
            boolean r7 = r2.isEmpty()
            if (r7 == 0) goto L32
            J4.m4 r7 = r4.f8512q
            r4.f8495H = r7
        L32:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r2.add(r4)
        L39:
            r6.e(r5, r3)     // Catch: android.os.RemoteException -> L3d
            return r0
        L3d:
            r4 = move-exception
            java.lang.String r5 = "Cannot connect to the service or the session is gone"
            C3.C1005x.h(r5, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r2.remove(r4)
            J4.v4 r4 = new J4.v4
            r5 = -100
            r4.<init>(r5)
            r1.d(r3, r4)
            return r0
        L55:
            r4 = -4
            Zf.o r4 = F9.i.e(r4)
            return r4
    }

    @Override // J4.B.b
    public final void g0() {
            r3 = this;
            r0 = 12
            boolean r0 = r3.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            J3.n r0 = new J3.n
            r1 = 1
            r0.<init>(r3, r1)
            r3.h(r0)
            J4.m4 r0 = r3.f8512q
            long r0 = r0.f8793D
            r2 = 1
            r3.N0(r2, r0)
            return
    }

    @Override // J4.B.b
    public final p509z3.C7043f getAudioAttributes() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.f r0 = r0.f8812q
            return r0
    }

    @Override // J4.B.b
    public final int getBufferedPercentage() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            J4.u4 r0 = r0.f8799c
            int r0 = r0.f9055f
            return r0
    }

    @Override // J4.B.b
    public final long getBufferedPosition() {
            r2 = this;
            J4.m4 r2 = r2.f8512q
            J4.u4 r2 = r2.f8799c
            long r0 = r2.f9054e
            return r0
    }

    @Override // J4.B.b
    public final long getContentBufferedPosition() {
            r2 = this;
            J4.m4 r2 = r2.f8512q
            J4.u4 r2 = r2.f8799c
            long r0 = r2.f9059j
            return r0
    }

    @Override // J4.B.b
    public final long getContentDuration() {
            r2 = this;
            J4.m4 r2 = r2.f8512q
            J4.u4 r2 = r2.f8799c
            long r0 = r2.f9058i
            return r0
    }

    @Override // J4.B.b
    public final long getContentPosition() {
            r2 = this;
            J4.m4 r0 = r2.f8512q
            J4.u4 r0 = r0.f8799c
            boolean r1 = r0.f9051b
            if (r1 != 0) goto Ld
            long r0 = r2.getCurrentPosition()
            return r0
        Ld:
            z3.F$d r2 = r0.f9050a
            long r0 = r2.f86475g
            return r0
    }

    @Override // J4.B.b
    public final int getCurrentAdGroupIndex() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            J4.u4 r0 = r0.f8799c
            z3.F$d r0 = r0.f9050a
            int r0 = r0.f86476h
            return r0
    }

    @Override // J4.B.b
    public final int getCurrentAdIndexInAdGroup() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            J4.u4 r0 = r0.f8799c
            z3.F$d r0 = r0.f9050a
            int r0 = r0.f86477i
            return r0
    }

    @Override // J4.B.b
    public final int getCurrentPeriodIndex() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            J4.u4 r0 = r0.f8799c
            z3.F$d r0 = r0.f9050a
            int r0 = r0.f86473e
            return r0
    }

    @Override // J4.B.b
    public final long getCurrentPosition() {
            r7 = this;
            J4.m4 r0 = r7.f8512q
            long r1 = r7.f8493F
            long r3 = r7.f8494G
            J4.B r5 = r7.t0()
            long r5 = r5.f7999f
            long r0 = J4.k4.c(r0, r1, r3, r5)
            r7.f8493F = r0
            return r0
    }

    @Override // J4.B.b
    public final p509z3.M getCurrentTimeline() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.M r0 = r0.f8806j
            return r0
    }

    @Override // J4.B.b
    public final long getDuration() {
            r2 = this;
            J4.m4 r2 = r2.f8512q
            J4.u4 r2 = r2.f8799c
            long r0 = r2.f9053d
            return r0
    }

    @Override // J4.B.b
    public final boolean getPlayWhenReady() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            boolean r0 = r0.f8817v
            return r0
    }

    @Override // J4.B.b
    public final p509z3.E getPlaybackParameters() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.E r0 = r0.f8803g
            return r0
    }

    @Override // J4.B.b
    public final int getPlaybackState() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            int r0 = r0.f8790A
            return r0
    }

    @Override // J4.B.b
    public final int getPlaybackSuppressionReason() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            int r0 = r0.f8820z
            return r0
    }

    @Override // J4.B.b
    public final int getRepeatMode() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            int r0 = r0.f8804h
            return r0
    }

    @Override // J4.B.b
    public final boolean getShuffleModeEnabled() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            boolean r0 = r0.f8805i
            return r0
    }

    @Override // J4.B.b
    public final long getTotalBufferedDuration() {
            r2 = this;
            J4.m4 r2 = r2.f8512q
            J4.u4 r2 = r2.f8799c
            long r0 = r2.f9056g
            return r0
    }

    @Override // J4.B.b
    public final float getVolume() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            float r0 = r0.f8809n
            return r0
    }

    public final void h(J4.C1391e1.c r4) {
            r3 = this;
            J4.e1$a r0 = r3.f8506j
            J4.e1 r1 = r0.f8522b
            J4.r r1 = r1.f8491D
            r2 = 1
            if (r1 == 0) goto L14
            android.os.Handler r0 = r0.f8521a
            boolean r1 = r0.hasMessages(r2)
            if (r1 != 0) goto L14
            r0.sendEmptyMessage(r2)
        L14:
            J4.r r0 = r3.f8491D
            r3.g(r0, r4, r2)
            return
    }

    @Override // J4.B.b
    public final void h0() {
            r3 = this;
            r0 = 11
            boolean r0 = r3.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            G8.v r0 = new G8.v
            r0.<init>(r3)
            r3.h(r0)
            J4.m4 r0 = r3.f8512q
            long r0 = r0.f8792C
            long r0 = -r0
            r2 = 7
            r3.N0(r2, r0)
            return
    }

    public final void i(J4.C1391e1.c r4) {
            r3 = this;
            J4.e1$a r0 = r3.f8506j
            J4.e1 r1 = r0.f8522b
            J4.r r1 = r1.f8491D
            r2 = 1
            if (r1 == 0) goto L14
            android.os.Handler r0 = r0.f8521a
            boolean r1 = r0.hasMessages(r2)
            if (r1 != 0) goto L14
            r0.sendEmptyMessage(r2)
        L14:
            J4.r r0 = r3.f8491D
            Zf.q r4 = r3.g(r0, r4, r2)
            J4.C1463t.v(r4)     // Catch: java.util.concurrent.TimeoutException -> L1e java.util.concurrent.ExecutionException -> L41
            return
        L1e:
            r0 = move-exception
            boolean r1 = r4 instanceof J4.q4.a
            if (r1 == 0) goto L3b
            J4.q4$a r4 = (J4.q4.a) r4
            int r4 = r4.f8974h
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            F.b<java.lang.Integer> r2 = r3.f8507k
            r2.remove(r1)
            J4.v4 r1 = new J4.v4
            r2 = -1
            r1.<init>(r2)
            J4.q4 r3 = r3.f8498b
            r3.d(r4, r1)
        L3b:
            java.lang.String r3 = "Synchronous command takes too long on the session side."
            C3.C1005x.h(r3, r0)
            return
        L41:
            r3 = move-exception
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>(r3)
            throw r4
    }

    @Override // J4.B.b
    public final p509z3.y i0() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            z3.y r0 = r0.f8791B
            return r0
    }

    @Override // J4.B.b
    public final boolean isLoading() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            boolean r0 = r0.f8819y
            return r0
    }

    @Override // J4.B.b
    public final boolean isPlaying() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            boolean r0 = r0.f8818x
            return r0
    }

    @Override // J4.B.b
    public final boolean isPlayingAd() {
            r0 = this;
            J4.m4 r0 = r0.f8512q
            J4.u4 r0 = r0.f8799c
            boolean r0 = r0.f9051b
            return r0
    }

    @Override // J4.B.b
    public final void j(float r3) {
            r2 = this;
            r0 = 13
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L3a
        L9:
            J4.X r0 = new J4.X
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r0 = r2.f8512q
            z3.E r0 = r0.f8803g
            float r1 = r0.f86454a
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L3a
            z3.E r1 = new z3.E
            float r0 = r0.f86455b
            r1.<init>(r3, r0)
            J4.m4 r3 = r2.f8512q
            J4.m4 r3 = r3.e(r1)
            r2.f8512q = r3
            J4.Y r3 = new J4.Y
            r0 = 0
            r3.<init>(r1, r0)
            r0 = 12
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r0, r3)
            r2.b()
        L3a:
            return
    }

    @Override // J4.B.b
    public final void j0(java.util.List r8) {
            r7 = this;
            r0 = 20
            boolean r0 = r7.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            J4.H r0 = new J4.H
            r0.<init>(r7, r8)
            r7.h(r0)
            r3 = -1
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            r1 = r7
            r2 = r8
            r1.O0(r2, r3, r4, r6)
            return
    }

    @Override // J4.B.b
    public final boolean k() {
            r0 = this;
            J4.r r0 = r0.f8491D
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // J4.B.b
    public final long k0() {
            r2 = this;
            J4.m4 r2 = r2.f8512q
            long r0 = r2.f8792C
            return r0
    }

    @Override // J4.B.b
    public final void l() {
            r2 = this;
            r0 = 20
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            I6.t r0 = new I6.t
            r1 = 1
            r0.<init>(r2, r1)
            r2.h(r0)
            r0 = 0
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2.I0(r0, r1)
            return
    }

    @Override // J4.B.b
    public final J4.s4 l0() {
            r0 = this;
            J4.s4 r0 = r0.w
            return r0
    }

    @Override // J4.B.b
    public final void m(z3.F.c r1) {
            r0 = this;
            C3.w<z3.F$c> r0 = r0.f8505i
            r0.e(r1)
            return
    }

    @Override // J4.B.b
    public final android.os.Bundle m0() {
            r0 = this;
            android.os.Bundle r0 = r0.f8496I
            return r0
    }

    @Override // J4.B.b
    public final void n() {
            r4 = this;
            r0 = 6
            boolean r0 = r4.y0(r0)
            if (r0 != 0) goto L8
            goto L25
        L8:
            J4.Z r0 = new J4.Z
            r1 = 0
            r0.<init>(r4, r1)
            r4.h(r0)
            int r0 = r4.w0()
            r1 = -1
            if (r0 == r1) goto L25
            int r0 = r4.w0()
            r1 = 1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.M0(r0, r1, r2)
        L25:
            return
    }

    @Override // J4.B.b
    public final void n0() {
            r7 = this;
            J4.w4 r0 = r7.f8501e
            J4.w4$a r1 = r0.f9097a
            int r1 = r1.getType()
            J4.w4$a r2 = r0.f9097a
            android.content.Context r3 = r7.f8500d
            android.os.Bundle r4 = r7.f8502f
            if (r1 != 0) goto L5d
            r0 = 0
            r7.f8510o = r0
            java.lang.Object r0 = r2.w()
            r0.getClass()
            android.os.IBinder r0 = (android.os.IBinder) r0
            int r1 = J4.r.a.f8976f
            java.lang.String r1 = "androidx.media3.session.IMediaSession"
            android.os.IInterface r1 = r0.queryLocalInterface(r1)
            if (r1 == 0) goto L2d
            boolean r2 = r1 instanceof J4.r
            if (r2 == 0) goto L2d
            J4.r r1 = (J4.r) r1
            goto L34
        L2d:
            J4.r$a$a r1 = new J4.r$a$a
            r1.<init>()
            r1.f8977f = r0
        L34:
            J4.q4 r0 = r7.f8498b
            int r0 = r0.b()
            J4.l r2 = new J4.l
            java.lang.String r3 = r3.getPackageName()
            int r5 = android.os.Process.myPid()
            J4.B r6 = r7.f8497a
            r6.getClass()
            r2.<init>(r3, r5, r4)
            J4.z1 r3 = r7.f8499c     // Catch: android.os.RemoteException -> L56
            android.os.Bundle r2 = r2.b()     // Catch: android.os.RemoteException -> L56
            r1.c1(r3, r0, r2)     // Catch: android.os.RemoteException -> L56
            return
        L56:
            r0 = move-exception
            java.lang.String r1 = "Failed to call connection request."
            C3.C1005x.h(r1, r0)
            goto Lad
        L5d:
            J4.e1$d r1 = new J4.e1$d
            r1.<init>(r7, r4)
            r7.f8510o = r1
            java.lang.String r1 = "bind to "
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r5 = "androidx.media3.session.MediaSessionService"
            r4.<init>(r5)
            java.lang.String r5 = r2.v()
            java.lang.String r2 = r2.x()
            r4.setClassName(r5, r2)
            J4.e1$d r2 = r7.f8510o     // Catch: java.lang.SecurityException -> L98
            r5 = 4097(0x1001, float:5.741E-42)
            boolean r2 = r3.bindService(r4, r2, r5)     // Catch: java.lang.SecurityException -> L98
            if (r2 == 0) goto L83
            goto Lc1
        L83:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.SecurityException -> L98
            r2.<init>(r1)     // Catch: java.lang.SecurityException -> L98
            r2.append(r0)     // Catch: java.lang.SecurityException -> L98
            java.lang.String r3 = " failed"
            r2.append(r3)     // Catch: java.lang.SecurityException -> L98
            java.lang.String r2 = r2.toString()     // Catch: java.lang.SecurityException -> L98
            C3.C1005x.g(r2)     // Catch: java.lang.SecurityException -> L98
            goto Lad
        L98:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            r3.append(r0)
            java.lang.String r0 = " not allowed"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            C3.C1005x.h(r0, r2)
        Lad:
            J4.B r0 = r7.t0()
            J4.B r7 = r7.t0()
            java.util.Objects.requireNonNull(r7)
            J4.m0 r1 = new J4.m0
            r2 = 0
            r1.<init>(r7, r2)
            r0.p0(r1)
        Lc1:
            return
    }

    @Override // J4.B.b
    public final void o(int r2, boolean r3) {
            r1 = this;
            r0 = 34
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            goto L2e
        L9:
            J4.a0 r0 = new J4.a0
            r0.<init>(r1, r3, r2)
            r1.h(r0)
            J4.m4 r2 = r1.f8512q
            boolean r0 = r2.f8816u
            if (r0 == r3) goto L2e
            int r0 = r2.f8815t
            J4.m4 r2 = r2.c(r0, r3)
            r1.f8512q = r2
            J4.b0 r2 = new J4.b0
            r2.<init>(r1, r3)
            r3 = 30
            C3.w<z3.F$c> r1 = r1.f8505i
            r1.c(r3, r2)
            r1.b()
        L2e:
            return
    }

    @Override // J4.B.b
    public final Uf.E<J4.C1394f> o0() {
            r0 = this;
            Uf.l0 r0 = r0.f8516u
            return r0
    }

    @Override // J4.B.b
    @java.lang.Deprecated
    public final void p() {
            r3 = this;
            r0 = 26
            boolean r0 = r3.y0(r0)
            if (r0 != 0) goto L9
            goto L34
        L9:
            C2.f r0 = new C2.f
            r0.<init>(r3)
            r3.h(r0)
            J4.m4 r0 = r3.f8512q
            int r1 = r0.f8815t
            int r1 = r1 + (-1)
            z3.o r2 = r0.f8814s
            int r2 = r2.f86813b
            if (r1 < r2) goto L34
            boolean r2 = r0.f8816u
            J4.m4 r0 = r0.c(r1, r2)
            r3.f8512q = r0
            J4.A0 r0 = new J4.A0
            r0.<init>(r3, r1)
            r1 = 30
            C3.w<z3.F$c> r3 = r3.f8505i
            r3.c(r1, r0)
            r3.b()
        L34:
            return
    }

    @Override // J4.B.b
    public final Zf.q<J4.v4> p0(J4.r4 r3, android.os.Bundle r4) {
            r2 = this;
            int r0 = r2.x0()
            r1 = 7
            if (r0 < r1) goto L1c
            int r0 = r2.x0()
            if (r0 >= r1) goto L12
            Zf.q r2 = r2.p0(r3, r4)
            return r2
        L12:
            J4.T0 r0 = new J4.T0
            r0.<init>(r2, r3, r4)
            Zf.q r2 = r2.r0(r3, r0)
            return r2
        L1c:
            J4.T r0 = new J4.T
            r0.<init>(r2, r3, r4)
            Zf.q r2 = r2.r0(r3, r0)
            return r2
    }

    @Override // J4.B.b
    public final void pause() {
            r2 = this;
            r0 = 1
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L8
            return
        L8:
            G8.w r0 = new G8.w
            r1 = 1
            r0.<init>(r2, r1)
            r2.h(r0)
            r0 = 0
            r2.P0(r0)
            return
    }

    @Override // J4.B.b
    public final void play() {
            r2 = this;
            r0 = 1
            boolean r1 = r2.y0(r0)
            if (r1 != 0) goto Ld
            java.lang.String r2 = "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground."
            C3.C1005x.g(r2)
            return
        Ld:
            I3.B r1 = new I3.B
            r1.<init>(r2)
            r2.h(r1)
            r2.P0(r0)
            return
    }

    @Override // J4.B.b
    public final void prepare() {
            r9 = this;
            r0 = 2
            boolean r1 = r9.y0(r0)
            if (r1 != 0) goto L8
            goto L2e
        L8:
            J4.k0 r1 = new J4.k0
            r2 = 0
            r1.<init>(r9, r2)
            r9.h(r1)
            J4.m4 r1 = r9.f8512q
            int r2 = r1.f8790A
            r3 = 1
            if (r2 != r3) goto L2e
            z3.M r2 = r1.f8806j
            boolean r2 = r2.p()
            if (r2 == 0) goto L21
            r0 = 4
        L21:
            r2 = 0
            J4.m4 r4 = r1.f(r0, r2)
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r3 = r9
            r3.R0(r4, r5, r6, r7, r8)
        L2e:
            return
    }

    @Override // J4.B.b
    public final void q(int r3) {
            r2 = this;
            r0 = 34
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L20
        L9:
            J4.h0 r0 = new J4.h0
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r3 = r2.f8512q
            int r0 = r3.f8815t
            int r0 = r0 + 1
            z3.o r1 = r3.f8814s
            int r1 = r1.f86814c
            if (r1 == 0) goto L21
            if (r0 > r1) goto L20
            goto L21
        L20:
            return
        L21:
            boolean r1 = r3.f8816u
            J4.m4 r3 = r3.c(r0, r1)
            r2.f8512q = r3
            J4.i0 r3 = new J4.i0
            r3.<init>(r2, r0)
            r0 = 30
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r0, r3)
            r2.b()
            return
    }

    @Override // J4.B.b
    public final android.os.Bundle q0() {
            r0 = this;
            android.os.Bundle r0 = r0.f8502f
            return r0
    }

    @Override // J4.B.b
    public final void r(p509z3.C7059w r9) {
            r8 = this;
            r0 = 31
            boolean r0 = r8.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            J4.X0 r0 = new J4.X0
            r1 = 0
            r0.<init>(r8, r1, r9)
            r8.h(r0)
            java.util.List r3 = java.util.Collections.singletonList(r9)
            r7 = 1
            r4 = -1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = r8
            r2.O0(r3, r4, r5, r7)
            return
    }

    public final Zf.q<J4.v4> r0(J4.r4 r3, J4.C1391e1.c r4) {
            r2 = this;
            int r0 = r3.f8989a
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            F3.m.n(r0)
            J4.s4 r0 = r2.w
            r0.getClass()
            Uf.L<J4.r4> r0 = r0.f9002a
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L2b
            java.lang.String r3 = r3.f8990b
            boolean r0 = J4.C1394f.n(r3)
            if (r0 != 0) goto L2b
            java.lang.String r0 = "Controller isn't allowed to call custom session command:"
            java.lang.String r3 = r0.concat(r3)
            C3.C1005x.g(r3)
            r3 = 0
            goto L2d
        L2b:
            J4.r r3 = r2.f8491D
        L2d:
            Zf.q r2 = r2.g(r3, r4, r1)
            return r2
    }

    @Override // J4.B.b
    public final void release() {
            r6 = this;
            J4.r r0 = r6.f8491D
            boolean r1 = r6.f8511p
            if (r1 == 0) goto L7
            goto L7a
        L7:
            r1 = 1
            r6.f8511p = r1
            r2 = 0
            r6.f8509n = r2
            android.os.Handler r3 = r6.f8508m
            r3.removeCallbacksAndMessages(r2)
            r6.d()
            J4.e1$a r3 = r6.f8506j
            android.os.Handler r4 = r3.f8521a
            boolean r1 = r4.hasMessages(r1)
            if (r1 == 0) goto L22
            r3.a()
        L22:
            r4.removeCallbacksAndMessages(r2)
            r6.f8491D = r2
            if (r0 == 0) goto L48
            android.os.IBinder r1 = r0.asBinder()
            boolean r1 = r1.isBinderAlive()
            if (r1 == 0) goto L48
            J4.q4 r1 = r6.f8498b
            int r1 = r1.b()
            android.os.IBinder r3 = r0.asBinder()     // Catch: android.os.RemoteException -> L48
            J4.g0 r4 = r6.f8503g     // Catch: android.os.RemoteException -> L48
            r5 = 0
            r3.unlinkToDeath(r4, r5)     // Catch: android.os.RemoteException -> L48
            J4.z1 r3 = r6.f8499c     // Catch: android.os.RemoteException -> L48
            r0.H(r3, r1)     // Catch: android.os.RemoteException -> L48
        L48:
            C3.w<z3.F$c> r0 = r6.f8505i
            r0.d()
            J4.q4 r0 = r6.f8498b
            J4.Y0 r1 = new J4.Y0
            r3 = 0
            r1.<init>(r6, r3)
            java.lang.Object r6 = r0.f8968a
            monitor-enter(r6)
            android.os.Handler r2 = C3.d0.p(r2)     // Catch: java.lang.Throwable -> L6c
            r0.f8972e = r2     // Catch: java.lang.Throwable -> L6c
            r0.f8971d = r1     // Catch: java.lang.Throwable -> L6c
            F.a<java.lang.Integer, J4.q4$a<?>> r1 = r0.f8970c     // Catch: java.lang.Throwable -> L6c
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L6e
            r0.c()     // Catch: java.lang.Throwable -> L6c
            goto L79
        L6c:
            r0 = move-exception
            goto L7b
        L6e:
            J4.p4 r1 = new J4.p4     // Catch: java.lang.Throwable -> L6c
            r3 = 0
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> L6c
            r3 = 30000(0x7530, double:1.4822E-319)
            r2.postDelayed(r1, r3)     // Catch: java.lang.Throwable -> L6c
        L79:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6c
        L7a:
            return
        L7b:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6c
            throw r0
    }

    @Override // J4.B.b
    public final void s(int r2, int r3, java.util.List<p509z3.C7059w> r4) {
            r1 = this;
            r0 = 20
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            if (r2 < 0) goto Lf
            if (r2 > r3) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            F3.m.n(r0)
            J4.b1 r0 = new J4.b1
            r0.<init>(r1, r4, r2, r3)
            r1.h(r0)
            r1.J0(r2, r3, r4)
            return
    }

    @Override // J4.B.b
    public final void seekTo(int r3, long r4) {
            r2 = this;
            r0 = 10
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            r0 = 1
            if (r3 < 0) goto Le
            r1 = r0
            goto Lf
        Le:
            r1 = 0
        Lf:
            F3.m.n(r1)
            J4.V0 r1 = new J4.V0
            r1.<init>(r2, r3, r4)
            r2.h(r1)
            r2.M0(r3, r0, r4)
            return
    }

    @Override // J4.B.b
    public final void seekTo(long r3) {
            r2 = this;
            r0 = 5
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L8
            return
        L8:
            J4.R0 r0 = new J4.R0
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r0 = r2.f8512q
            int r0 = s0(r0)
            r1 = 1
            r2.M0(r0, r1, r3)
            return
    }

    @Override // J4.B.b
    public final void seekToDefaultPosition() {
            r4 = this;
            r0 = 4
            boolean r0 = r4.y0(r0)
            if (r0 != 0) goto L8
            return
        L8:
            J4.U r0 = new J4.U
            r0.<init>(r4)
            r4.h(r0)
            J4.m4 r0 = r4.f8512q
            int r0 = s0(r0)
            r1 = 1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.M0(r0, r1, r2)
            return
    }

    @Override // J4.B.b
    public final void seekToDefaultPosition(int r4) {
            r3 = this;
            r0 = 10
            boolean r0 = r3.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            r0 = 1
            if (r4 < 0) goto Le
            r1 = r0
            goto Lf
        Le:
            r1 = 0
        Lf:
            F3.m.n(r1)
            J4.E r1 = new J4.E
            r1.<init>(r3, r4)
            r3.h(r1)
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.M0(r4, r0, r1)
            return
    }

    @Override // J4.B.b
    public final void setPlayWhenReady(boolean r2) {
            r1 = this;
            r0 = 1
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto Lf
            if (r2 == 0) goto Le
            java.lang.String r1 = "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground."
            C3.C1005x.g(r1)
        Le:
            return
        Lf:
            J4.t0 r0 = new J4.t0
            r0.<init>(r1, r2)
            r1.h(r0)
            r1.P0(r2)
            return
    }

    @Override // J4.B.b
    public final void setRepeatMode(int r3) {
            r2 = this;
            r0 = 15
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L2c
        L9:
            J4.w0 r0 = new J4.w0
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r0 = r2.f8512q
            int r1 = r0.f8804h
            if (r1 == r3) goto L2c
            J4.m4 r0 = r0.i(r3)
            r2.f8512q = r0
            J4.x0 r0 = new J4.x0
            r0.<init>(r3)
            r3 = 8
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r3, r0)
            r2.b()
        L2c:
            return
    }

    @Override // J4.B.b
    public final void setShuffleModeEnabled(boolean r3) {
            r2 = this;
            r0 = 14
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L2c
        L9:
            J4.d0 r0 = new J4.d0
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r0 = r2.f8512q
            boolean r1 = r0.f8805i
            if (r1 == r3) goto L2c
            J4.m4 r0 = r0.k(r3)
            r2.f8512q = r0
            J4.e0 r0 = new J4.e0
            r0.<init>(r3)
            r3 = 9
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r3, r0)
            r2.b()
        L2c:
            return
    }

    @Override // J4.B.b
    public final void setVideoSurface(android.view.Surface r2) {
            r1 = this;
            r0 = 27
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            r1.d()
            r1.f8488A = r2
            if (r2 != 0) goto L12
            r0 = 0
            goto L13
        L12:
            r0 = -1
        L13:
            r1.Q0(r2, r0, r0)
            r1.G0(r0, r0)
            return
    }

    @Override // J4.B.b
    public final void setVolume(float r3) {
            r2 = this;
            r0 = 24
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L2e
        L9:
            J4.o0 r0 = new J4.o0
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r0 = r2.f8512q
            float r1 = r0.f8809n
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L2e
            J4.m4 r0 = r0.p(r3)
            r2.f8512q = r0
            J4.p0 r0 = new J4.p0
            r0.<init>(r3)
            r3 = 22
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r3, r0)
            r2.b()
        L2e:
            return
    }

    @Override // J4.B.b
    public final void stop() {
            r27 = this;
            r0 = r27
            r1 = 3
            boolean r1 = r0.y0(r1)
            if (r1 != 0) goto Lb
            goto L7e
        Lb:
            J4.j0 r1 = new J4.j0
            r2 = 0
            r1.<init>(r0, r2)
            r0.h(r1)
            J4.m4 r1 = r0.f8512q
            J4.u4 r2 = new J4.u4
            J4.m4 r3 = r0.f8512q
            J4.u4 r3 = r3.f8799c
            z3.F$d r4 = r3.f9050a
            long r5 = android.os.SystemClock.elapsedRealtime()
            J4.m4 r7 = r0.f8512q
            J4.u4 r7 = r7.f8799c
            long r8 = r7.f9053d
            z3.F$d r7 = r7.f9050a
            long r10 = r7.f86474f
            r12 = r10
            int r11 = J4.k4.b(r12, r8)
            J4.m4 r7 = r0.f8512q
            J4.u4 r7 = r7.f8799c
            long r14 = r7.f9057h
            z3.F$d r10 = r7.f9050a
            r16 = r4
            r17 = r5
            long r4 = r10.f86474f
            r19 = r8
            r9 = r12
            r12 = 0
            boolean r3 = r3.f9051b
            long r6 = r7.f9058i
            r21 = r4
            r4 = r3
            r3 = r16
            r23 = r17
            r25 = r19
            r18 = r21
            r16 = r6
            r5 = r23
            r7 = r25
            r2.<init>(r3, r4, r5, r7, r9, r11, r12, r14, r16, r18)
            J4.m4 r1 = r1.j(r2)
            r0.f8512q = r1
            int r2 = r1.f8790A
            r3 = 1
            if (r2 == r3) goto L7e
            z3.D r2 = r1.f8797a
            J4.m4 r1 = r1.f(r3, r2)
            r0.f8512q = r1
            J3.A r1 = new J3.A
            r2 = 1
            r1.<init>(r2)
            r2 = 4
            C3.w<z3.F$c> r0 = r0.f8505i
            r0.c(r2, r1)
            r0.b()
        L7e:
            return
    }

    @Override // J4.B.b
    public final void t(int r2) {
            r1 = this;
            r0 = 20
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            if (r2 < 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            F3.m.n(r0)
            J4.S0 r0 = new J4.S0
            r0.<init>(r1, r2)
            r1.h(r0)
            int r0 = r2 + 1
            r1.I0(r2, r0)
            return
    }

    public J4.B t0() {
            r0 = this;
            J4.B r0 = r0.f8497a
            return r0
    }

    @Override // J4.B.b
    public final void u(p509z3.C7043f r2, boolean r3) {
            r1 = this;
            r0 = 35
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            goto L33
        L9:
            J4.B0 r0 = new J4.B0
            r0.<init>(r1, r2, r3)
            r1.h(r0)
            J4.m4 r3 = r1.f8512q
            z3.f r3 = r3.f8812q
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L33
            J4.m4 r3 = r1.f8512q
            J4.m4 r3 = r3.a(r2)
            r1.f8512q = r3
            D9.o r3 = new D9.o
            r0 = 1
            r3.<init>(r2, r0)
            r2 = 20
            C3.w<z3.F$c> r1 = r1.f8505i
            r1.c(r2, r3)
            r1.b()
        L33:
            return
    }

    public final int u0() {
            r4 = this;
            J4.m4 r0 = r4.f8512q
            z3.M r0 = r0.f8806j
            boolean r0 = r0.p()
            if (r0 == 0) goto Lc
            r4 = -1
            return r4
        Lc:
            J4.m4 r0 = r4.f8512q
            z3.M r1 = r0.f8806j
            int r0 = s0(r0)
            J4.m4 r4 = r4.f8512q
            int r2 = r4.f8804h
            r3 = 1
            if (r2 != r3) goto L1c
            r2 = 0
        L1c:
            boolean r4 = r4.f8805i
            int r4 = r1.e(r0, r2, r4)
            return r4
    }

    @Override // J4.B.b
    public final void v(int r2, int r3) {
            r1 = this;
            r0 = 20
            boolean r0 = r1.y0(r0)
            if (r0 != 0) goto L9
            return
        L9:
            if (r2 < 0) goto Lf
            if (r3 < r2) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            F3.m.n(r0)
            J4.D0 r0 = new J4.D0
            r0.<init>(r2, r3, r1)
            r1.h(r0)
            r1.I0(r2, r3)
            return
    }

    public final J4.C1391e1.b v0(p509z3.M r6, int r7, long r8) {
            r5 = this;
            boolean r0 = r6.p()
            if (r0 == 0) goto L7
            goto L4b
        L7:
            z3.M$d r0 = new z3.M$d
            r0.<init>()
            z3.M$b r1 = new z3.M$b
            r1.<init>()
            r2 = -1
            if (r7 == r2) goto L1a
            int r2 = r6.o()
            if (r7 < r2) goto L2e
        L1a:
            J4.m4 r5 = r5.f8512q
            boolean r5 = r5.f8805i
            int r7 = r6.a(r5)
            r8 = 0
            z3.M$d r5 = r6.m(r7, r0, r8)
            long r8 = r5.f86543m
            long r8 = C3.d0.e0(r8)
        L2e:
            long r8 = C3.d0.N(r8)
            int r5 = r6.o()
            F3.m.s(r7, r5)
            r6.n(r7, r0)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r5 != 0) goto L4d
            long r8 = r0.f86543m
            int r5 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r5 != 0) goto L4d
        L4b:
            r5 = 0
            return r5
        L4d:
            int r5 = r0.f86545o
            r7 = 0
            r6.f(r5, r1, r7)
        L53:
            int r2 = r0.f86546p
            if (r5 >= r2) goto L6b
            long r2 = r1.f86508e
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 == 0) goto L6b
            int r2 = r5 + 1
            z3.M$b r3 = r6.f(r2, r1, r7)
            long r3 = r3.f86508e
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 > 0) goto L6b
            r5 = r2
            goto L53
        L6b:
            r6.f(r5, r1, r7)
            long r6 = r1.f86508e
            long r8 = r8 - r6
            J4.e1$b r6 = new J4.e1$b
            r6.<init>(r5, r8)
            return r6
    }

    @Override // J4.B.b
    public final void w() {
            r10 = this;
            r0 = 7
            boolean r0 = r10.y0(r0)
            if (r0 != 0) goto L8
            goto L76
        L8:
            G8.t r0 = new G8.t
            r1 = 4
            r0.<init>(r10, r1)
            r10.h(r0)
            J4.m4 r0 = r10.f8512q
            z3.M r0 = r0.f8806j
            boolean r1 = r0.p()
            if (r1 != 0) goto L76
            boolean r1 = r10.isPlayingAd()
            if (r1 == 0) goto L22
            goto L76
        L22:
            int r1 = r10.w0()
            r2 = -1
            if (r1 == r2) goto L2b
            r1 = 1
            goto L2c
        L2b:
            r1 = 0
        L2c:
            J4.m4 r2 = r10.f8512q
            int r2 = s0(r2)
            z3.M$d r3 = new z3.M$d
            r3.<init>()
            r4 = 0
            z3.M$d r0 = r0.m(r2, r3, r4)
            boolean r2 = r0.f86541j
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = 1
            if (r2 == 0) goto L57
            boolean r0 = r0.a()
            if (r0 == 0) goto L57
            if (r1 == 0) goto L76
            int r0 = r10.w0()
            r10.M0(r0, r3, r6)
            return
        L57:
            if (r1 == 0) goto L6d
            long r0 = r10.getCurrentPosition()
            J4.m4 r2 = r10.f8512q
            long r8 = r2.f8794E
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 > 0) goto L6d
            int r0 = r10.w0()
            r10.M0(r0, r3, r6)
            return
        L6d:
            J4.m4 r0 = r10.f8512q
            int r0 = s0(r0)
            r10.M0(r0, r3, r4)
        L76:
            return
    }

    public final int w0() {
            r4 = this;
            J4.m4 r0 = r4.f8512q
            z3.M r0 = r0.f8806j
            boolean r0 = r0.p()
            if (r0 == 0) goto Lc
            r4 = -1
            return r4
        Lc:
            J4.m4 r0 = r4.f8512q
            z3.M r1 = r0.f8806j
            int r0 = s0(r0)
            J4.m4 r4 = r4.f8512q
            int r2 = r4.f8804h
            r3 = 1
            if (r2 != r3) goto L1c
            r2 = 0
        L1c:
            boolean r4 = r4.f8805i
            int r4 = r1.k(r0, r2, r4)
            return r4
    }

    @Override // J4.B.b
    public final void x() {
            r4 = this;
            r0 = 24
            boolean r0 = r4.y0(r0)
            if (r0 != 0) goto L9
            goto L39
        L9:
            J4.m4 r0 = r4.f8512q
            float r0 = r0.f8810o
            J4.q0 r1 = new J4.q0
            r1.<init>(r4, r0)
            r4.h(r1)
            J4.m4 r1 = r4.f8512q
            float r2 = r1.f8809n
            float r3 = r1.f8810o
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 == 0) goto L39
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L39
            J4.m4 r1 = r1.p(r0)
            r4.f8512q = r1
            J4.r0 r1 = new J4.r0
            r1.<init>(r0)
            r0 = 22
            C3.w<z3.F$c> r4 = r4.f8505i
            r4.c(r0, r1)
            r4.b()
        L39:
            return
    }

    public final int x0() {
            r0 = this;
            J4.w4 r0 = r0.f8509n
            r0.getClass()
            J4.w4$a r0 = r0.f9097a
            int r0 = r0.y()
            return r0
    }

    @Override // J4.B.b
    public final void y() {
            r4 = this;
            r0 = 8
            boolean r0 = r4.y0(r0)
            if (r0 != 0) goto L9
            goto L26
        L9:
            C2.c r0 = new C2.c
            r1 = 3
            r0.<init>(r4, r1)
            r4.h(r0)
            int r0 = r4.u0()
            r1 = -1
            if (r0 == r1) goto L26
            int r0 = r4.u0()
            r1 = 1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.M0(r0, r1, r2)
        L26:
            return
    }

    public final boolean y0(int r1) {
            r0 = this;
            z3.F$a r0 = r0.f8520z
            boolean r0 = r0.a(r1)
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Controller isn't allowed to call command= "
            A3.f.f(r1, r0)
            r0 = 0
            return r0
        Lf:
            r0 = 1
            return r0
    }

    @Override // J4.B.b
    public final void z(int r3) {
            r2 = this;
            r0 = 34
            boolean r0 = r2.y0(r0)
            if (r0 != 0) goto L9
            goto L34
        L9:
            J4.v0 r0 = new J4.v0
            r0.<init>(r2, r3)
            r2.h(r0)
            J4.m4 r3 = r2.f8512q
            int r0 = r3.f8815t
            int r0 = r0 + (-1)
            z3.o r1 = r3.f8814s
            int r1 = r1.f86813b
            if (r0 < r1) goto L34
            boolean r1 = r3.f8816u
            J4.m4 r3 = r3.c(r0, r1)
            r2.f8512q = r3
            J4.C0 r3 = new J4.C0
            r3.<init>(r2, r0)
            r0 = 30
            C3.w<z3.F$c> r2 = r2.f8505i
            r2.c(r0, r3)
            r2.b()
        L34:
            return
    }
}
