package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class A1 extends J4.AbstractServiceC1423k3 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final java.lang.String f7981e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final java.lang.String f7982f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final java.lang.String f7983g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final java.lang.String f7984h = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f7985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f7986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f7987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f7988d;

        static {
                int r0 = C3.d0.f1720a
                r0 = 0
                r1 = 36
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                J4.A1.a.f7981e = r0
                r0 = 1
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                J4.A1.a.f7982f = r0
                r0 = 2
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                J4.A1.a.f7983g = r0
                r0 = 3
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                J4.A1.a.f7984h = r0
                return
        }

        public a(android.os.Bundle r2, boolean r3, boolean r4, boolean r5) {
                r1 = this;
                r1.<init>()
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>(r2)
                r1.f7985a = r0
                r1.f7986b = r3
                r1.f7987c = r4
                r1.f7988d = r5
                return
        }

        public static J4.A1.a a(android.os.Bundle r5) {
                java.lang.String r0 = J4.A1.a.f7981e
                android.os.Bundle r0 = r5.getBundle(r0)
                android.os.Bundle r0 = C3.d0.n(r0)
                java.lang.String r1 = J4.A1.a.f7982f
                r2 = 0
                boolean r1 = r5.getBoolean(r1, r2)
                java.lang.String r3 = J4.A1.a.f7983g
                boolean r3 = r5.getBoolean(r3, r2)
                java.lang.String r4 = J4.A1.a.f7984h
                boolean r5 = r5.getBoolean(r4, r2)
                J4.A1$a r2 = new J4.A1$a
                if (r0 != 0) goto L23
                android.os.Bundle r0 = android.os.Bundle.EMPTY
            L23:
                r2.<init>(r0, r1, r3, r5)
                return r2
        }

        public final android.os.Bundle b() {
                r3 = this;
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                java.lang.String r1 = J4.A1.a.f7981e
                android.os.Bundle r2 = r3.f7985a
                r0.putBundle(r1, r2)
                java.lang.String r1 = J4.A1.a.f7982f
                boolean r2 = r3.f7986b
                r0.putBoolean(r1, r2)
                java.lang.String r1 = J4.A1.a.f7983g
                boolean r2 = r3.f7987c
                r0.putBoolean(r1, r2)
                java.lang.String r1 = J4.A1.a.f7984h
                boolean r3 = r3.f7988d
                r0.putBoolean(r1, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends J4.C1452q2 {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends J4.C1452q2.a<J4.A1.b, J4.A1.b.a, J4.A1.b.InterfaceC0072b> {

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public boolean f7989n;
        }

        /* JADX INFO: renamed from: J4.A1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public interface InterfaceC0072b extends J4.C1452q2.b {
            default Zf.v g(J4.A1.a r2, J4.A1.b r3, J4.C1452q2.e r4, java.lang.String r5) {
                    r1 = this;
                    Zf.o r1 = r1.o(r3, r4, r5)
                    J4.B1 r0 = new J4.B1
                    r0.<init>(r2, r3, r4, r5)
                    Zf.v r1 = C3.d0.d0(r1, r0)
                    return r1
            }

            default Zf.q l(J4.A1.b r1, J4.C1452q2.e r2, java.lang.String r3, int r4, J4.A1.a r5) {
                    r0 = this;
                    r0 = -6
                    J4.u r0 = J4.C1468u.b(r0)
                    Zf.o r0 = Zf.m.j1(r0)
                    return r0
            }

            default Zf.o m(J4.A1.b r1, J4.C1452q2.e r2, J4.A1.a r3) {
                    r0 = this;
                    r0 = -6
                    J4.u r0 = J4.C1468u.b(r0)
                    Zf.o r0 = Zf.m.j1(r0)
                    return r0
            }

            default Zf.q<J4.C1468u<Uf.E<p509z3.C7059w>>> n(J4.A1.b r1, J4.C1452q2.e r2, java.lang.String r3, int r4, int r5, J4.A1.a r6) {
                    r0 = this;
                    r0 = -6
                    J4.u r0 = J4.C1468u.b(r0)
                    Zf.o r0 = Zf.m.j1(r0)
                    return r0
            }

            default Zf.o o(J4.A1.b r1, J4.C1452q2.e r2, java.lang.String r3) {
                    r0 = this;
                    r0 = -6
                    J4.u r0 = J4.C1468u.b(r0)
                    Zf.o r0 = Zf.m.j1(r0)
                    return r0
            }

            default Zf.o q(J4.A1.b r9, J4.C1452q2.e r10, java.lang.String r11) {
                    r8 = this;
                    J4.u r0 = new J4.u
                    long r2 = android.os.SystemClock.elapsedRealtime()
                    r4 = 0
                    r5 = 0
                    r1 = 0
                    r6 = 0
                    r7 = 1
                    r0.<init>(r1, r2, r4, r5, r6, r7)
                    Zf.o r8 = Zf.m.j1(r0)
                    return r8
            }

            default Zf.q r(J4.A1.a r1, J4.A1.b r2, J4.C1452q2.e r3, java.lang.String r4) {
                    r0 = this;
                    r0 = -6
                    J4.u r0 = J4.C1468u.b(r0)
                    Zf.o r0 = Zf.m.j1(r0)
                    return r0
            }
        }

        @Override // J4.C1452q2
        public final J4.G2 b() {
                r0 = this;
                J4.G2 r0 = r0.f8937a
                J4.b2 r0 = (J4.C1377b2) r0
                return r0
        }

        public final void f(int r6, J4.A1.a r7) {
                r5 = this;
                java.lang.String r0 = "__RECENTS_ROOT__"
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                r2 = 1
                r1 = r1 ^ r2
                F3.m.n(r1)
                r1 = 0
                if (r6 < 0) goto Lf
                goto L10
            Lf:
                r2 = r1
            L10:
                F3.m.n(r2)
                J4.G2 r5 = r5.f8937a
                J4.b2 r5 = (J4.C1377b2) r5
                J4.A1$b r2 = r5.f8439G
                J4.G2 r2 = r2.f8937a
                Uf.l0 r2 = r2.h()
            L1f:
                int r3 = r2.f22822d
                if (r1 >= r3) goto L45
                java.lang.Object r3 = r2.get(r1)
                J4.q2$e r3 = (J4.C1452q2.e) r3
                boolean r4 = r5.f8073A
                if (r4 == 0) goto L3a
                boolean r4 = r5.o(r3)
                if (r4 == 0) goto L3a
                J4.q2$e r3 = r5.k()
                if (r3 != 0) goto L3a
                goto L42
            L3a:
                J4.X1 r4 = new J4.X1
                r4.<init>(r5, r0, r6, r7)
                r5.f(r3, r4)
            L42:
                int r1 = r1 + 1
                goto L1f
            L45:
                return
        }
    }

    public A1() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // J4.AbstractServiceC1423k3
    public /* bridge */ /* synthetic */ J4.A1.b f(J4.C1452q2.e r1) {
            r0 = this;
            J4.A1$b r0 = r0.j(r1)
            return r0
    }

    public abstract J4.A1.b j(J4.C1452q2.e r1);

    @Override // J4.AbstractServiceC1423k3, androidx.lifecycle.F, android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r0 = "androidx.media3.session.MediaLibraryService"
            java.lang.String r1 = r3.getAction()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L16
            J4.k3$b r2 = r2.f8676d
            r2.getClass()
            return r2
        L16:
            android.os.IBinder r2 = super.onBind(r3)
            return r2
    }
}
