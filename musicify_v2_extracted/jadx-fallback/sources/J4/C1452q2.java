package J4;

/* JADX INFO: renamed from: J4.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1452q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f8935b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, J4.C1452q2> f8936c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J4.G2 f8937a;

    /* JADX INFO: renamed from: J4.q2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<SessionT extends J4.C1452q2, BuilderT extends J4.C1452q2.a<SessionT, BuilderT, CallbackT>, CallbackT extends J4.C1452q2.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f8938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.F f8939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f8940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CallbackT f8941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.app.PendingIntent f8942e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final android.os.Bundle f8943f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.os.Bundle f8944g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public C3.InterfaceC0989g f8945h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f8946i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Uf.l0 f8947j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Uf.l0 f8948k;
        public final Uf.l0 l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f8949m;

        static {
                java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
                r1 = 0
                r0.<init>(r1)
                return
        }

        public a(com.apple.android.music.player.MediaPlaybackService r1, p509z3.F r2, J4.C1452q2.b r3) {
                r0 = this;
                r0.<init>()
                android.content.Context r1 = r1.getApplicationContext()
                r1.getClass()
                r0.f8938a = r1
                r2.getClass()
                r0.f8939b = r2
                boolean r1 = r2.e()
                F3.m.n(r1)
                java.lang.String r1 = ""
                r0.f8940c = r1
                r0.f8941d = r3
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                r0.f8943f = r1
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                r0.f8944g = r1
                Uf.E$b r1 = Uf.E.f22670b
                Uf.l0 r1 = Uf.l0.f22820e
                r0.f8947j = r1
                r0.f8948k = r1
                r2 = 1
                r0.f8946i = r2
                r0.f8949m = r2
                r0.l = r1
                return
        }
    }

    /* JADX INFO: renamed from: J4.q2$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        default Zf.o a(J4.C1452q2 r1, J4.C1452q2.e r2, J4.r4 r3, android.os.Bundle r4) {
                r0 = this;
                r0 = -6
                Zf.o r0 = F9.i.e(r0)
                return r0
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        default Zf.q m4a(J4.C1452q2 r1, J4.C1452q2.e r2, J4.r4 r3, android.os.Bundle r4) {
                r0 = this;
                Zf.o r0 = r0.a(r1, r2, r3, r4)
                return r0
        }

        @java.lang.Deprecated
        default Zf.o.a b(J4.C1452q2 r1, J4.C1452q2.e r2) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                Zf.o$a r1 = new Zf.o$a
                r1.<init>()
                r1.m(r0)
                return r1
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        default Zf.q m5b(J4.C1452q2 r1, J4.C1452q2.e r2) {
                r0 = this;
                Zf.o$a r0 = r0.b(r1, r2)
                return r0
        }

        default Zf.q c(J4.C1452q2 r1, J4.C1452q2.e r2, Uf.l0 r3) {
                r0 = this;
                r0 = 0
                Uf.E$b r0 = r3.B(r0)
            L5:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L23
                java.lang.Object r1 = r0.next()
                z3.w r1 = (p509z3.C7059w) r1
                z3.w$g r1 = r1.f86990b
                if (r1 != 0) goto L5
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                Zf.o$a r1 = new Zf.o$a
                r1.<init>()
                r1.m(r0)
                return r1
            L23:
                Zf.o r0 = Zf.m.j1(r3)
                return r0
        }

        default Zf.o d(J4.C1452q2 r1, J4.C1452q2.e r2, java.lang.String r3, p509z3.G r4) {
                r0 = this;
                r0 = -6
                Zf.o r0 = F9.i.e(r0)
                return r0
        }

        default Zf.o e(J4.C1452q2 r1, J4.C1452q2.e r2, p509z3.G r3) {
                r0 = this;
                r0 = -6
                Zf.o r0 = F9.i.e(r0)
                return r0
        }

        default J4.C1452q2.c f(J4.C1452q2 r2, J4.C1452q2.e r3) {
                r1 = this;
                z3.F$a r1 = J4.C1452q2.c.f8952g
                boolean r2 = r2 instanceof J4.A1.b
                if (r2 == 0) goto L9
                J4.s4 r2 = J4.C1452q2.c.f8951f
                goto Lb
            L9:
                J4.s4 r2 = J4.C1452q2.c.f8950e
            Lb:
                J4.q2$c r3 = new J4.q2$c
                r0 = 0
                r3.<init>(r2, r1, r0, r0)
                return r3
        }

        default Zf.q h(J4.C1452q2 r1, J4.C1452q2.e r2, Uf.l0 r3, int r4, long r5) {
                r0 = this;
                Zf.q r0 = r0.c(r1, r2, r3)
                J4.r2 r1 = new J4.r2
                r1.<init>(r4, r5)
                Zf.v r0 = C3.d0.d0(r0, r1)
                return r0
        }

        default void i(J4.C1452q2 r1, J4.C1452q2.e r2, android.content.Intent r3) {
                r0 = this;
                return
        }

        default void j(J4.C1452q2 r1, J4.C1452q2.e r2) {
                r0 = this;
                return
        }

        default void k(J4.C1452q2 r1, J4.C1452q2.e r2, z3.F.a r3) {
                r0 = this;
                return
        }

        default void p(J4.C1452q2 r1, J4.C1452q2.e r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: J4.q2$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final J4.s4 f8950e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final J4.s4 f8951f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final z3.F.a f8952g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J4.s4 f8953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z3.F.a f8954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uf.E<J4.C1394f> f8955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uf.E<J4.C1394f> f8956d;

        static {
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                Uf.l0 r1 = J4.r4.f8984d
                r2 = 0
                r3 = r2
            L9:
                int r4 = r1.f22822d
                if (r3 >= r4) goto L22
                J4.r4 r4 = new J4.r4
                java.lang.Object r5 = r1.get(r3)
                java.lang.Integer r5 = (java.lang.Integer) r5
                int r5 = r5.intValue()
                r4.<init>(r5)
                r0.add(r4)
                int r3 = r3 + 1
                goto L9
            L22:
                J4.s4 r3 = new J4.s4
                r3.<init>(r0)
                J4.C1452q2.c.f8950e = r3
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                Uf.l0 r3 = J4.r4.f8985e
                r4 = r2
            L31:
                int r5 = r3.f22822d
                if (r4 >= r5) goto L4a
                J4.r4 r5 = new J4.r4
                java.lang.Object r6 = r3.get(r4)
                java.lang.Integer r6 = (java.lang.Integer) r6
                int r6 = r6.intValue()
                r5.<init>(r6)
                r0.add(r5)
                int r4 = r4 + 1
                goto L31
            L4a:
                r3 = r2
            L4b:
                int r4 = r1.f22822d
                if (r3 >= r4) goto L64
                J4.r4 r4 = new J4.r4
                java.lang.Object r5 = r1.get(r3)
                java.lang.Integer r5 = (java.lang.Integer) r5
                int r5 = r5.intValue()
                r4.<init>(r5)
                r0.add(r4)
                int r3 = r3 + 1
                goto L4b
            L64:
                J4.s4 r1 = new J4.s4
                r1.<init>(r0)
                J4.C1452q2.c.f8951f = r1
                android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
                r0.<init>()
                int[] r1 = z3.F.a.C0915a.f86460b
                int r3 = r1.length
                r4 = r2
            L74:
                r5 = 1
                if (r4 >= r3) goto L84
                r6 = r1[r4]
                r7 = 0
                r7 = r7 ^ r5
                F3.m.y(r7)
                r0.append(r6, r5)
                int r4 = r4 + 1
                goto L74
            L84:
                z3.F$a r1 = new z3.F$a
                r2 = r2 ^ r5
                F3.m.y(r2)
                z3.q r2 = new z3.q
                r2.<init>(r0)
                r1.<init>(r2)
                J4.C1452q2.c.f8952g = r1
                return
        }

        public c(J4.s4 r1, z3.F.a r2, Uf.E r3, Uf.E r4) {
                r0 = this;
                r0.<init>()
                r0.f8953a = r1
                r0.f8954b = r2
                r0.f8955c = r3
                r0.f8956d = r4
                return
        }
    }

    /* JADX INFO: renamed from: J4.q2$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        default void B() {
                r0 = this;
                return
        }

        default void a(int r1, java.util.List<J4.C1394f> r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void b(int r1, J4.u4 r2, boolean r3, boolean r4, int r5) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void c(int r1, J4.v4 r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void d(int r1, J4.s4 r2, z3.F.a r3) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void e(int r1, J4.r4 r2, android.os.Bundle r3) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void f(int r1, android.os.Bundle r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void g(int r1, int r2, J4.A1.a r3, java.lang.String r4) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void h(int r1, z3.F.a r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void i(int r1, int r2, J4.A1.a r3, java.lang.String r4) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void j(int r1, J4.m4 r2, z3.F.a r3, boolean r4, boolean r5) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void k(int r1, J4.C1468u<?> r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void w(int r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        default void y(int r1, int r2, int r3) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: J4.q2$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.B.b f8957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f8959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final J4.C1452q2.d f8960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.os.Bundle f8961e;

        public e(K4.B.b r1, int r2, int r3, boolean r4, J4.C1452q2.d r5, android.os.Bundle r6) {
                r0 = this;
                r0.<init>()
                r0.f8957a = r1
                r0.f8958b = r2
                r0.f8959c = r3
                r0.f8960d = r5
                r0.f8961e = r6
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof J4.C1452q2.e
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L6:
                if (r2 != r3) goto La
                r2 = 1
                return r2
            La:
                J4.q2$e r3 = (J4.C1452q2.e) r3
                J4.q2$d r0 = r2.f8960d
                if (r0 != 0) goto L1e
                J4.q2$d r1 = r3.f8960d
                if (r1 == 0) goto L15
                goto L1e
            L15:
                K4.B$b r2 = r2.f8957a
                K4.B$b r3 = r3.f8957a
                boolean r2 = r2.equals(r3)
                return r2
            L1e:
                J4.q2$d r2 = r3.f8960d
                boolean r2 = java.util.Objects.equals(r0, r2)
                return r2
        }

        public final int hashCode() {
                r1 = this;
                J4.q2$d r0 = r1.f8960d
                K4.B$b r1 = r1.f8957a
                java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
                int r1 = java.util.Objects.hash(r1)
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ControllerInfo {pkg="
                r0.<init>(r1)
                K4.B$b r2 = r2.f8957a
                K4.B$c r1 = r2.f10503a
                java.lang.String r1 = r1.f10504a
                r0.append(r1)
                java.lang.String r1 = ", uid="
                r0.append(r1)
                K4.B$c r2 = r2.f10503a
                int r2 = r2.f10506c
                java.lang.String r1 = "}"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    /* JADX INFO: renamed from: J4.q2$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uf.E<p509z3.C7059w> f8962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f8964c;

        public f(java.util.List<p509z3.C7059w> r1, int r2, long r3) {
                r0 = this;
                r0.<init>()
                Uf.E r1 = Uf.E.y(r1)
                r0.f8962a = r1
                r0.f8963b = r2
                r0.f8964c = r3
                return
        }

        public final boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof J4.C1452q2.f
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                J4.q2$f r6 = (J4.C1452q2.f) r6
                Uf.E<z3.w> r1 = r6.f8962a
                Uf.E<z3.w> r3 = r5.f8962a
                boolean r1 = r3.equals(r1)
                if (r1 == 0) goto L25
                int r1 = r5.f8963b
                int r3 = r6.f8963b
                if (r1 != r3) goto L25
                long r3 = r5.f8964c
                long r5 = r6.f8964c
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 != 0) goto L25
                return r0
            L25:
                return r2
        }

        public final int hashCode() {
                r3 = this;
                Uf.E<z3.w> r0 = r3.f8962a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r3.f8963b
                int r0 = r0 + r1
                int r0 = r0 * 31
                long r1 = r3.f8964c
                int r3 = Yf.c.b(r1)
                int r3 = r3 + r0
                return r3
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            J4.C1452q2.f8935b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            J4.C1452q2.f8936c = r0
            return
    }

    public C1452q2(android.content.Context r17, java.lang.String r18, p509z3.F r19, android.app.PendingIntent r20, Uf.l0 r21, Uf.l0 r22, Uf.l0 r23, J4.C1452q2.b r24, android.os.Bundle r25, android.os.Bundle r26, C3.InterfaceC0989g r27, boolean r28, boolean r29) {
            r16 = this;
            r0 = r16
            r4 = r18
            java.lang.String r1 = "Session ID must be unique. ID="
            r0.<init>()
            java.lang.Object r2 = J4.C1452q2.f8935b
            monitor-enter(r2)
            java.util.HashMap<java.lang.String, J4.q2> r3 = J4.C1452q2.f8936c     // Catch: java.lang.Throwable -> L3d
            boolean r5 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L3d
            if (r5 != 0) goto L3f
            r3.put(r4, r0)     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3d
            r2 = r0
            J4.A1$b r2 = (J4.A1.b) r2
            J4.b2 r1 = new J4.b2
            r10 = r24
            J4.A1$b$b r10 = (J4.A1.b.InterfaceC0072b) r10
            r3 = r17
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r11 = r25
            r12 = r26
            r13 = r27
            r14 = r28
            r15 = r29
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0.f8937a = r1
            return
        L3d:
            r0 = move-exception
            goto L51
        L3f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3d
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L3d
            r3.append(r4)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L3d
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3d
            throw r0     // Catch: java.lang.Throwable -> L3d
        L51:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3d
            throw r0
    }

    public final void a(J4.r4 r3, android.os.Bundle r4) {
            r2 = this;
            r4.getClass()
            int r0 = r3.f8989a
            if (r0 != 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            java.lang.String r1 = "command must be a custom command"
            F3.m.m(r1, r0)
            J4.G2 r2 = r2.f8937a
            r2.getClass()
            J4.J0 r0 = new J4.J0
            r0.<init>(r3, r4)
            r2.g(r0)
            return
    }

    public J4.G2 b() {
            r0 = this;
            J4.G2 r0 = r0.f8937a
            return r0
    }

    public final p509z3.F c() {
            r0 = this;
            J4.G2 r0 = r0.f8937a
            J4.n4 r0 = r0.f8095t
            z3.F r0 = r0.f86971a
            return r0
    }

    public final void d(J4.C1452q2.e r5, J4.s4 r6, z3.F.a r7) {
            r4 = this;
            java.lang.String r0 = "sessionCommands must not be null"
            F3.m.u(r6, r0)
            J4.G2 r4 = r4.f8937a
            J4.i4 r0 = r4.f8083g
            J4.k<android.os.IBinder> r1 = r0.f8626h
            boolean r1 = r1.k(r5)
            J4.a3 r2 = r4.f8084h
            if (r1 == 0) goto L47
            boolean r1 = r4.o(r5)
            J4.k<android.os.IBinder> r0 = r0.f8626h
            if (r1 == 0) goto L2f
            r2.J(r6, r7)
            J4.q2$e r1 = r4.k()
            if (r1 == 0) goto L2f
            int r3 = r1.f8958b
            if (r3 != 0) goto L2b
            J4.k<K4.B$b> r2 = r2.f8388e
            goto L2c
        L2b:
            r2 = r0
        L2c:
            r2.p(r1, r6, r7)
        L2f:
            r0.p(r5, r6, r7)
            z3.F$a r7 = r0.e(r5)
            if (r7 == 0) goto L50
            J4.x2 r0 = new J4.x2
            r0.<init>(r6, r7)
            r4.f(r5, r0)
            J4.G2$c r4 = r4.f8079c
            r5 = 0
            r4.a(r5, r5)
            return
        L47:
            int r4 = r5.f8958b
            if (r4 != 0) goto L50
            J4.k<K4.B$b> r4 = r2.f8388e
            r4.p(r5, r6, r7)
        L50:
            return
    }

    public final void e(android.os.Bundle r3) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r3)
            J4.G2 r2 = r2.f8937a
            r2.f8076D = r0
            J4.G0 r3 = new J4.G0
            r1 = 2
            r3.<init>(r0, r1)
            r2.g(r3)
            return
    }
}
