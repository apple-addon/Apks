package J4;

/* JADX INFO: renamed from: J4.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1373a3 extends K4.A.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f8387z = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J4.C1419k<K4.B.b> f8388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J4.G2 f8389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K4.B f8390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J4.C1373a3.d f8391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J4.C1373a3.b f8392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f8393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J4.C1384d f8394k;
    public final K4.A l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J4.C1373a3.f f8395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final android.content.ComponentName f8396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public J4.C1398f3 f8397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f8398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f8399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public J4.C1373a3.d.a f8400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public J4.C1373a3.e f8402t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public android.os.Bundle f8403u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Uf.E<J4.C1394f> f8404v;
    public Uf.E<J4.C1394f> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public J4.s4 f8405x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public z3.F.a f8406y;

    /* JADX INFO: renamed from: J4.a3$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Zf.l<J4.C1452q2.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J4.C1452q2.e f8407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f8408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f8409c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ J4.C1373a3 f8410d;

        public a(J4.C1373a3 r1, J4.C1452q2.e r2, boolean r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.f8410d = r1
                r0.f8407a = r2
                r0.f8408b = r3
                r0.f8409c = r4
                return
        }

        @Override // Zf.l
        public final void a(java.lang.Throwable r1) {
                r0 = this;
                return
        }

        @Override // Zf.l
        public final void onSuccess(J4.C1452q2.f r8) {
                r7 = this;
                r2 = r8
                J4.q2$f r2 = (J4.C1452q2.f) r2
                J4.a3 r8 = r7.f8410d
                J4.G2 r8 = r8.f8389f
                android.os.Handler r6 = r8.l
                J4.Z2 r0 = new J4.Z2
                J4.q2$e r5 = r7.f8407a
                boolean r3 = r7.f8408b
                boolean r4 = r7.f8409c
                r1 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                J4.A2 r7 = new J4.A2
                r7.<init>(r8, r5, r0)
                C3.d0.S(r6, r7)
                return
        }
    }

    /* JADX INFO: renamed from: J4.a3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J4.C1419k<K4.B.b> f8411a;

        public b(android.os.Looper r1, J4.C1419k<K4.B.b> r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f8411a = r2
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r2) {
                r1 = this;
                java.lang.Object r2 = r2.obj
                J4.q2$e r2 = (J4.C1452q2.e) r2
                J4.k<K4.B$b> r1 = r1.f8411a
                boolean r0 = r1.k(r2)
                if (r0 == 0) goto L17
                J4.q2$d r0 = r2.f8960d
                r0.getClass()
                r0.B()
                r1.o(r2)
            L17:
                return
        }
    }

    /* JADX INFO: renamed from: J4.a3$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements J4.C1452q2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.B.b f8412a;

        public c(K4.B.b r1) {
                r0 = this;
                r0.<init>()
                r0.f8412a = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                r2 = 1
                return r2
            L4:
                if (r3 == 0) goto L1a
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<J4.a3$c> r1 = J4.C1373a3.c.class
                if (r0 == r1) goto Lf
                goto L1a
            Lf:
                J4.a3$c r3 = (J4.C1373a3.c) r3
                K4.B$b r2 = r2.f8412a
                K4.B$b r3 = r3.f8412a
                boolean r2 = java.util.Objects.equals(r2, r3)
                return r2
            L1a:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r0 = this;
                K4.B$b r0 = r0.f8412a
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                int r0 = java.util.Objects.hash(r0)
                return r0
        }
    }

    /* JADX INFO: renamed from: J4.a3$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d implements J4.C1452q2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p509z3.y f8413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f8414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.net.Uri f8415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f8416d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ J4.C1373a3 f8417e;

        /* JADX INFO: renamed from: J4.a3$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Zf.l<android.graphics.Bitmap> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p509z3.y f8418a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f8419b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ android.net.Uri f8420c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ long f8421d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ J4.C1373a3.d f8422e;

            public a(J4.C1373a3.d r1, p509z3.y r2, java.lang.String r3, android.net.Uri r4, long r5) {
                    r0 = this;
                    r0.<init>()
                    r0.f8422e = r1
                    r0.f8418a = r2
                    r0.f8419b = r3
                    r0.f8420c = r4
                    r0.f8421d = r5
                    return
            }

            @Override // Zf.l
            public final void a(java.lang.Throwable r2) {
                    r1 = this;
                    J4.a3$d r0 = r1.f8422e
                    J4.a3 r0 = r0.f8417e
                    J4.a3$d$a r0 = r0.f8400r
                    if (r1 == r0) goto L9
                    return
                L9:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r0 = "Failed to load bitmap: "
                    r1.<init>(r0)
                    java.lang.String r2 = r2.getMessage()
                    r1.append(r2)
                    java.lang.String r1 = r1.toString()
                    C3.C1005x.g(r1)
                    return
            }

            @Override // Zf.l
            public final void onSuccess(android.graphics.Bitmap r8) {
                    r7 = this;
                    r5 = r8
                    android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
                    J4.a3$d r8 = r7.f8422e
                    J4.a3 r6 = r8.f8417e
                    J4.a3$d$a r0 = r6.f8400r
                    if (r7 == r0) goto Lc
                    return
                Lc:
                    android.net.Uri r2 = r7.f8420c
                    long r3 = r7.f8421d
                    z3.y r0 = r7.f8418a
                    java.lang.String r1 = r7.f8419b
                    K4.z r7 = J4.C1463t.n(r0, r1, r2, r3, r5)
                    K4.A r0 = r6.l
                    J4.C1373a3.C(r0, r7)
                    J4.a3 r7 = r8.f8417e
                    J4.G2 r7 = r7.f8389f
                    android.os.Handler r8 = r7.f8090o
                    J4.z2 r0 = new J4.z2
                    r1 = 0
                    r0.<init>(r7, r1)
                    C3.d0.S(r8, r0)
                    return
            }
        }

        public d(J4.C1373a3 r3) {
                r2 = this;
                r2.<init>()
                r2.f8417e = r3
                z3.y r3 = p509z3.y.f87122L
                r2.f8413a = r3
                java.lang.String r3 = ""
                r2.f8414b = r3
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.f8416d = r0
                return
        }

        @Override // J4.C1452q2.d
        public final void B() {
                r0 = this;
                return
        }

        @Override // J4.C1452q2.d
        public final void a(int r1, java.util.List<J4.C1394f> r2) {
                r0 = this;
                J4.a3 r0 = r0.f8417e
                J4.G2 r1 = r0.f8389f
                J4.n4 r1 = r1.f8095t
                r0.N(r1)
                return
        }

        @Override // J4.C1452q2.d
        public final void b(int r1, J4.u4 r2, boolean r3, boolean r4, int r5) {
                r0 = this;
                r0.t()
                J4.a3 r0 = r0.f8417e
                J4.G2 r1 = r0.f8389f
                J4.n4 r1 = r1.f8095t
                r0.N(r1)
                return
        }

        @Override // J4.C1452q2.d
        public final void e(int r2, J4.r4 r3, android.os.Bundle r4) {
                r1 = this;
                boolean r2 = r4.isEmpty()
                android.os.Bundle r0 = r3.f8991c
                if (r2 == 0) goto La
                r4 = r0
                goto L1a
            La:
                boolean r2 = r0.isEmpty()
                if (r2 == 0) goto L11
                goto L1a
            L11:
                android.os.Bundle r2 = new android.os.Bundle
                r2.<init>(r0)
                r2.putAll(r4)
                r4 = r2
            L1a:
                J4.a3 r1 = r1.f8417e
                K4.A r1 = r1.l
                r1.getClass()
                java.lang.String r2 = r3.f8990b
                boolean r3 = android.text.TextUtils.isEmpty(r2)
                if (r3 != 0) goto L31
                K4.A$f r1 = r1.f10471a
                android.media.session.MediaSession r1 = r1.f10479a
                r1.sendSessionEvent(r2, r4)
                return
            L31:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "event cannot be null or empty"
                r1.<init>(r2)
                throw r1
        }

        @Override // J4.C1452q2.d
        public final void f(int r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r1 = "EXO_SPEED"
                boolean r1 = r2.containsKey(r1)
                r1 = r1 ^ 1
                F3.m.n(r1)
                java.lang.String r1 = "androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID"
                boolean r1 = r2.containsKey(r1)
                r1 = r1 ^ 1
                F3.m.n(r1)
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>(r2)
                J4.a3 r0 = r0.f8417e
                r0.f8403u = r1
                Uf.E<J4.f> r1 = r0.w
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L2a
                r0.L()
            L2a:
                android.os.Bundle r1 = r0.f8403u
                K4.A r2 = r0.l
                K4.A$f r2 = r2.f10471a
                android.media.session.MediaSession r2 = r2.f10479a
                r2.setExtras(r1)
                J4.G2 r1 = r0.f8389f
                J4.n4 r1 = r1.f8095t
                r0.N(r1)
                return
        }

        @Override // J4.C1452q2.d
        public final void h(int r2, z3.F.a r3) {
                r1 = this;
                r1.t()
                J4.a3 r1 = r1.f8417e
                J4.G2 r2 = r1.f8389f
                J4.n4 r2 = r2.f8095t
                r3 = 20
                boolean r3 = r2.h(r3)
                if (r3 == 0) goto L13
                r3 = 4
                goto L14
            L13:
                r3 = 0
            L14:
                int r0 = r1.f8401s
                if (r0 == r3) goto L25
                r1.f8401s = r3
                K4.A r0 = r1.l
                K4.A$f r0 = r0.f10471a
                r3 = r3 | 3
                android.media.session.MediaSession r0 = r0.f10479a
                r0.setFlags(r3)
            L25:
                r1.N(r2)
                return
        }

        public final void l() {
                r15 = this;
                J4.a3 r15 = r15.f8417e
                J4.G2 r0 = r15.f8389f
                J4.n4 r7 = r0.f8095t
                z3.o r0 = r7.Q()
                int r0 = r0.f86812a
                if (r0 != 0) goto L11
                r0 = 0
                r9 = r0
                goto L63
            L11:
                z3.F$a r0 = r7.L()
                r1 = 26
                r2 = 34
                int[] r1 = new int[]{r1, r2}
                z3.q r2 = r0.f86459a
                boolean r1 = r2.a(r1)
                r2 = 0
                if (r1 == 0) goto L3a
                r1 = 25
                r3 = 33
                int[] r1 = new int[]{r1, r3}
                z3.q r0 = r0.f86459a
                boolean r0 = r0.a(r1)
                if (r0 == 0) goto L38
                r0 = 2
                goto L3b
            L38:
                r0 = 1
                goto L3b
            L3a:
                r0 = r2
            L3b:
                android.os.Handler r6 = new android.os.Handler
                z3.F r1 = r7.f86971a
                android.os.Looper r1 = r1.getApplicationLooper()
                r6.<init>(r1)
                r1 = 23
                boolean r1 = r7.h(r1)
                if (r1 == 0) goto L52
                int r2 = r7.J()
            L52:
                r4 = r2
                z3.o r1 = r7.Q()
                r2 = r1
                J4.f3 r1 = new J4.f3
                int r3 = r2.f86814c
                java.lang.String r5 = r2.f86815d
                r2 = r0
                r1.<init>(r2, r3, r4, r5, r6, r7)
                r9 = r1
            L63:
                r15.f8397o = r9
                K4.A r15 = r15.l
                if (r9 != 0) goto L84
                r0 = 21
                boolean r0 = r7.h(r0)
                if (r0 == 0) goto L76
                z3.f r0 = r7.getAudioAttributes()
                goto L78
            L76:
                z3.f r0 = p509z3.C7043f.f86736i
            L78:
                K4.A$f r15 = r15.f10471a
                android.media.session.MediaSession r15 = r15.f10479a
                android.media.AudioAttributes r0 = r0.c()
                r15.setPlaybackToLocal(r0)
                return
            L84:
                K4.A$f r15 = r15.f10471a
                r15.getClass()
                K4.E r0 = r9.f10532e
                if (r0 != 0) goto L9d
                K4.E r8 = new K4.E
                int r12 = r9.f10531d
                int r11 = r9.f10529b
                java.lang.String r13 = r9.f10530c
                int r10 = r9.f10528a
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r9.f10532e = r8
            L9d:
                K4.E r0 = r9.f10532e
                android.media.session.MediaSession r15 = r15.f10479a
                r15.setPlaybackToRemote(r0)
                return
        }

        public final void m(p509z3.C7059w r2) {
                r1 = this;
                r1.t()
                r1.u()
                J4.a3 r1 = r1.f8417e
                if (r2 != 0) goto L15
                K4.A r2 = r1.l
                K4.A$f r2 = r2.f10471a
                android.media.session.MediaSession r2 = r2.f10479a
                r0 = 0
                r2.setRatingType(r0)
                goto L26
            L15:
                K4.A r0 = r1.l
                z3.y r2 = r2.f86992d
                z3.G r2 = r2.f87177i
                int r2 = J4.C1463t.w(r2)
                K4.A$f r0 = r0.f10471a
                android.media.session.MediaSession r0 = r0.f10479a
                r0.setRatingType(r2)
            L26:
                J4.G2 r2 = r1.f8389f
                J4.n4 r2 = r2.f8095t
                r1.N(r2)
                return
        }

        public final void n() {
                r0 = this;
                r0.t()
                r0.u()
                return
        }

        public final void o(int r3, J4.n4 r4) throws android.os.RemoteException {
                r2 = this;
                z3.M r3 = r4.n0()
                r2.s(r3)
                r3 = 18
                boolean r3 = r4.h(r3)
                if (r3 == 0) goto L14
                z3.y r3 = r4.X()
                goto L16
            L14:
                z3.y r3 = p509z3.y.f87122L
            L16:
                r2.p(r3)
                r4.o0()
                r2.n()
                boolean r3 = r4.getShuffleModeEnabled()
                r2.r(r3)
                int r3 = r4.getRepeatMode()
                r2.q(r3)
                r4.Q()
                r2.l()
                J4.a3 r3 = r2.f8417e
                r3.getClass()
                r0 = 20
                boolean r0 = r4.h(r0)
                if (r0 == 0) goto L42
                r0 = 4
                goto L43
            L42:
                r0 = 0
            L43:
                int r1 = r3.f8401s
                if (r1 == r0) goto L54
                r3.f8401s = r0
                K4.A r3 = r3.l
                K4.A$f r3 = r3.f10471a
                r0 = r0 | 3
                android.media.session.MediaSession r3 = r3.f10479a
                r3.setFlags(r0)
            L54:
                z3.w r3 = r4.m0()
                r2.m(r3)
                return
        }

        public final void p(p509z3.y r4) {
                r3 = this;
                r3.t()
                J4.a3 r3 = r3.f8417e
                K4.A r0 = r3.l
                K4.x r0 = r0.f10472b
                K4.x$c r0 = r0.f10650a
                android.media.session.MediaController r0 = r0.f10659a
                java.lang.CharSequence r0 = r0.getQueueTitle()
                java.lang.CharSequence r4 = r4.f87169a
                boolean r0 = android.text.TextUtils.equals(r0, r4)
                if (r0 != 0) goto L3c
                J4.G2 r0 = r3.f8389f
                J4.n4 r0 = r0.f8095t
                z3.F$a r1 = r3.f8406y
                r2 = 17
                boolean r1 = r1.a(r2)
                if (r1 == 0) goto L32
                z3.F$a r0 = r0.L()
                boolean r0 = r0.a(r2)
                if (r0 == 0) goto L32
                goto L33
            L32:
                r4 = 0
            L33:
                K4.A r3 = r3.l
                K4.A$f r3 = r3.f10471a
                android.media.session.MediaSession r3 = r3.f10479a
                r3.setQueueTitle(r4)
            L3c:
                return
        }

        public final void q(int r5) throws android.os.RemoteException {
                r4 = this;
                J4.a3 r4 = r4.f8417e
                K4.A r4 = r4.l
                int r5 = J4.C1463t.p(r5)
                K4.A$f r4 = r4.f10471a
                int r0 = r4.f10488j
                if (r0 == r5) goto L3d
                r4.f10488j = r5
                java.lang.Object r0 = r4.f10482d
                monitor-enter(r0)
                android.os.RemoteCallbackList<K4.a> r1 = r4.f10484f     // Catch: java.lang.Throwable -> L29
                int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L29
                int r1 = r1 + (-1)
            L1b:
                if (r1 < 0) goto L34
                android.os.RemoteCallbackList<K4.a> r2 = r4.f10484f     // Catch: java.lang.Throwable -> L29
                android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L29
                K4.a r2 = (K4.InterfaceC1621a) r2     // Catch: java.lang.Throwable -> L29
                r2.onRepeatModeChanged(r5)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2b
                goto L31
            L29:
                r4 = move-exception
                goto L3b
            L2b:
                r2 = move-exception
                java.lang.String r3 = "Dead object in setRepeatMode."
                C3.C1005x.e(r3, r2)     // Catch: java.lang.Throwable -> L29
            L31:
                int r1 = r1 + (-1)
                goto L1b
            L34:
                android.os.RemoteCallbackList<K4.a> r4 = r4.f10484f     // Catch: java.lang.Throwable -> L29
                r4.finishBroadcast()     // Catch: java.lang.Throwable -> L29
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
                goto L3d
            L3b:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
                throw r4
            L3d:
                return
        }

        public final void r(boolean r5) {
                r4 = this;
                J4.a3 r4 = r4.f8417e
                K4.A r4 = r4.l
                Uf.L<java.lang.String> r0 = J4.C1463t.f9003a
                K4.A$f r4 = r4.f10471a
                int r0 = r4.f10489k
                if (r0 == r5) goto L3b
                r4.f10489k = r5
                java.lang.Object r0 = r4.f10482d
                monitor-enter(r0)
                android.os.RemoteCallbackList<K4.a> r1 = r4.f10484f     // Catch: java.lang.Throwable -> L27
                int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L27
                int r1 = r1 + (-1)
            L19:
                if (r1 < 0) goto L32
                android.os.RemoteCallbackList<K4.a> r2 = r4.f10484f     // Catch: java.lang.Throwable -> L27
                android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L27
                K4.a r2 = (K4.InterfaceC1621a) r2     // Catch: java.lang.Throwable -> L27
                r2.l1(r5)     // Catch: java.lang.Throwable -> L27 java.lang.Throwable -> L29
                goto L2f
            L27:
                r4 = move-exception
                goto L39
            L29:
                r2 = move-exception
                java.lang.String r3 = "Dead object in setShuffleMode."
                C3.C1005x.e(r3, r2)     // Catch: java.lang.Throwable -> L27
            L2f:
                int r1 = r1 + (-1)
                goto L19
            L32:
                android.os.RemoteCallbackList<K4.a> r4 = r4.f10484f     // Catch: java.lang.Throwable -> L27
                r4.finishBroadcast()     // Catch: java.lang.Throwable -> L27
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
                goto L3b
            L39:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
                throw r4
            L3b:
                return
        }

        public final void s(p509z3.M r1) {
                r0 = this;
                r0.t()
                r0.v(r1)
                r0.u()
                return
        }

        public final void t() {
                r0 = this;
                J4.a3 r0 = r0.f8417e
                r0.getClass()
                return
        }

        public final void u() {
                r11 = this;
                J4.a3 r1 = r11.f8417e
                J4.G2 r0 = r1.f8389f
                J4.n4 r0 = r0.f8095t
                z3.w r2 = r0.m0()
                z3.y r3 = r0.o0()
                r4 = 16
                boolean r5 = r0.h(r4)
                r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                if (r5 == 0) goto L22
                boolean r5 = r0.l0()
                if (r5 == 0) goto L22
                goto L2c
            L22:
                boolean r4 = r0.h(r4)
                if (r4 == 0) goto L2c
                long r6 = r0.getDuration()
            L2c:
                if (r2 == 0) goto L32
                java.lang.String r0 = r2.f86989a
            L30:
                r4 = r0
                goto L35
            L32:
                java.lang.String r0 = ""
                goto L30
            L35:
                r10 = 0
                if (r2 == 0) goto L40
                z3.w$h r0 = r2.f86994f
                android.net.Uri r0 = r0.f87094a
                if (r0 == 0) goto L40
                r5 = r0
                goto L41
            L40:
                r5 = r10
            L41:
                z3.y r0 = r11.f8413a
                boolean r0 = java.util.Objects.equals(r0, r3)
                if (r0 == 0) goto L60
                java.lang.String r0 = r11.f8414b
                boolean r0 = java.util.Objects.equals(r0, r4)
                if (r0 == 0) goto L60
                android.net.Uri r0 = r11.f8415c
                boolean r0 = java.util.Objects.equals(r0, r5)
                if (r0 == 0) goto L60
                long r8 = r11.f8416d
                int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r0 != 0) goto L60
                return
            L60:
                r11.f8414b = r4
                r11.f8415c = r5
                r11.f8413a = r3
                r11.f8416d = r6
                J4.G2 r0 = r1.f8389f
                C3.g r2 = r0.f8088m
                Zf.q r2 = r2.a(r3)
                if (r2 == 0) goto L99
                r1.f8400r = r10
                boolean r8 = r2.isDone()
                if (r8 == 0) goto L9d
                java.lang.Object r11 = Zf.m.i1(r2)     // Catch: java.lang.Throwable -> L82
                android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11     // Catch: java.lang.Throwable -> L82
                r8 = r11
                goto Lc0
            L82:
                r0 = move-exception
                r11 = r0
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "Failed to load bitmap: "
                r0.<init>(r2)
                java.lang.String r11 = r11.getMessage()
                r0.append(r11)
                java.lang.String r11 = r0.toString()
                C3.C1005x.g(r11)
            L99:
                r8 = r6
                r7 = r5
                r5 = r3
                goto Lbc
            L9d:
                r8 = r6
                r7 = r5
                r5 = r3
                J4.a3$d$a r3 = new J4.a3$d$a
                r6 = r4
                r4 = r11
                r3.<init>(r4, r5, r6, r7, r8)
                r4 = r6
                r1.f8400r = r3
                android.os.Handler r11 = r0.l
                java.util.Objects.requireNonNull(r11)
                K3.A r0 = new K3.A
                r0.<init>(r11)
                Zf.m$a r11 = new Zf.m$a
                r11.<init>(r2, r3)
                r2.o(r11, r0)
            Lbc:
                r3 = r5
                r5 = r7
                r6 = r8
                r8 = r10
            Lc0:
                K4.z r11 = J4.C1463t.n(r3, r4, r5, r6, r8)
                K4.A r0 = r1.l
                J4.C1373a3.C(r0, r11)
                return
        }

        public final void v(p509z3.M r10) {
                r9 = this;
                r0 = 1
                J4.a3 r1 = r9.f8417e
                J4.G2 r2 = r1.f8389f
                J4.n4 r2 = r2.f8095t
                z3.F$a r3 = r1.f8406y
                r4 = 17
                boolean r3 = r3.a(r4)
                r5 = 0
                if (r3 == 0) goto L1e
                z3.F$a r2 = r2.L()
                boolean r2 = r2.a(r4)
                if (r2 == 0) goto L1e
                r2 = r0
                goto L1f
            L1e:
                r2 = r5
            L1f:
                r3 = 0
                if (r2 == 0) goto L8c
                boolean r2 = r10.p()
                if (r2 == 0) goto L29
                goto L8c
            L29:
                Uf.L<java.lang.String> r2 = J4.C1463t.f9003a
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                z3.M$d r4 = new z3.M$d
                r4.<init>()
                r6 = r5
            L36:
                int r7 = r10.o()
                if (r6 >= r7) goto L49
                r7 = 0
                z3.M$d r7 = r10.m(r6, r4, r7)
                z3.w r7 = r7.f86534c
                r2.add(r7)
                int r6 = r6 + r0
                goto L36
            L49:
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>()
                java.util.concurrent.atomic.AtomicInteger r4 = new java.util.concurrent.atomic.AtomicInteger
                r4.<init>(r5)
                J4.h3 r6 = new J4.h3
                r6.<init>(r9, r4, r2, r10)
            L58:
                int r9 = r2.size()
                if (r5 >= r9) goto L8b
                java.lang.Object r9 = r2.get(r5)
                z3.w r9 = (p509z3.C7059w) r9
                z3.y r9 = r9.f86992d
                byte[] r9 = r9.f87179k
                if (r9 != 0) goto L71
                r10.add(r3)
                r6.run()
                goto L89
            L71:
                J4.G2 r4 = r1.f8389f
                C3.g r7 = r4.f8088m
                Zf.q r9 = r7.c(r9)
                r10.add(r9)
                android.os.Handler r4 = r4.l
                java.util.Objects.requireNonNull(r4)
                K3.A r7 = new K3.A
                r7.<init>(r4)
                r9.o(r6, r7)
            L89:
                int r5 = r5 + r0
                goto L58
            L8b:
                return
            L8c:
                K4.A r9 = r1.l
                J4.C1373a3.B(r9, r3)
                return
        }
    }

    /* JADX INFO: renamed from: J4.a3$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f8423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f8425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.os.Bundle f8426d;

        public e(boolean r1, int r2, java.lang.String r3, android.os.Bundle r4) {
                r0 = this;
                r0.<init>()
                r0.f8423a = r1
                r0.f8424b = r2
                r0.f8425c = r3
                if (r4 == 0) goto Lc
                goto Le
            Lc:
                android.os.Bundle r4 = android.os.Bundle.EMPTY
            Le:
                r0.f8426d = r4
                return
        }
    }

    /* JADX INFO: renamed from: J4.a3$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J4.C1373a3 f8427a;

        public f(J4.C1373a3 r1) {
                r0 = this;
                r0.f8427a = r1
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r2, android.content.Intent r3) {
                r1 = this;
                java.lang.String r2 = r3.getAction()
                java.lang.String r0 = "android.intent.action.MEDIA_BUTTON"
                boolean r2 = java.util.Objects.equals(r2, r0)
                if (r2 != 0) goto Ld
                goto L17
            Ld:
                java.lang.String r2 = "android.intent.extra.KEY_EVENT"
                android.os.Parcelable r2 = r3.getParcelableExtra(r2)
                android.view.KeyEvent r2 = (android.view.KeyEvent) r2
                if (r2 != 0) goto L18
            L17:
                return
            L18:
                J4.a3 r1 = r1.f8427a
                K4.A r1 = r1.l
                K4.x r1 = r1.f10472b
                K4.x$c r1 = r1.f10650a
                android.media.session.MediaController r1 = r1.f10659a
                r1.dispatchMediaButtonEvent(r2)
                return
        }
    }

    /* JADX INFO: renamed from: J4.a3$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void f(J4.C1452q2.e r1) throws android.os.RemoteException;
    }

    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L9
            r0 = 33554432(0x2000000, float:9.403955E-38)
            goto La
        L9:
            r0 = 0
        La:
            J4.C1373a3.f8387z = r0
            return
    }

    public C1373a3(J4.G2 r17, android.net.Uri r18, android.os.Handler r19, android.os.Bundle r20, boolean r21, Uf.l0 r22, Uf.l0 r23, J4.s4 r24, z3.F.a r25, android.os.Bundle r26) {
            r16 = this;
            r1 = r16
            r2 = r17
            r3 = 1
            r1.<init>()
            r1.f8389f = r2
            r0 = r21
            r1.f8398p = r0
            r0 = r22
            r1.f8404v = r0
            r0 = r23
            r1.w = r0
            r4 = r24
            r1.f8405x = r4
            r4 = r25
            r1.f8406y = r4
            android.os.Bundle r4 = new android.os.Bundle
            r5 = r26
            r4.<init>(r5)
            r1.f8403u = r4
            android.content.Context r4 = r2.f8082f
            K4.B r5 = K4.B.a(r4)
            r1.f8390g = r5
            J4.a3$d r5 = new J4.a3$d
            r5.<init>(r1)
            r1.f8391h = r5
            J4.k r5 = new J4.k
            r5.<init>(r2)
            r1.f8388e = r5
            r6 = 300000(0x493e0, double:1.482197E-318)
            r1.f8399q = r6
            J4.a3$b r6 = new J4.a3$b
            android.os.Handler r7 = r2.l
            android.os.Looper r7 = r7.getLooper()
            r6.<init>(r7, r5)
            r1.f8392i = r6
            int r5 = android.os.Build.VERSION.SDK_INT
            java.lang.String r6 = "motorola"
            r7 = 33
            r8 = 0
            if (r5 >= r7) goto L5a
        L58:
            r9 = r8
            goto L9a
        L5a:
            int r9 = C3.d0.f1720a
            android.content.pm.PackageManager r9 = r4.getPackageManager()
            java.lang.String r10 = "android.hardware.type.automotive"
            boolean r9 = r9.hasSystemFeature(r10)
            if (r9 == 0) goto L69
            goto L58
        L69:
            java.lang.String r9 = android.os.Build.MANUFACTURER
            java.lang.String r10 = "Google"
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L99
            boolean r10 = r9.equals(r6)
            if (r10 != 0) goto L99
            java.lang.String r10 = "vivo"
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L99
            java.lang.String r10 = "Sony"
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L99
            java.lang.String r10 = "Nothing"
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L99
            java.lang.String r10 = "unknown"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L58
        L99:
            r9 = r3
        L9a:
            r1.f8393j = r9
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto La5
            r1.L()
        La5:
            android.content.pm.PackageManager r0 = r4.getPackageManager()
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r10 = "android.intent.action.MEDIA_BUTTON"
            r9.<init>(r10)
            java.lang.String r11 = r4.getPackageName()
            r9.setPackage(r11)
            java.util.List r0 = r0.queryBroadcastReceivers(r9, r8)
            int r9 = r0.size()
            r11 = 0
            if (r9 != r3) goto Ld4
            java.lang.Object r0 = r0.get(r8)
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0
            android.content.ComponentName r9 = new android.content.ComponentName
            android.content.pm.ActivityInfo r0 = r0.activityInfo
            java.lang.String r12 = r0.packageName
            java.lang.String r0 = r0.name
            r9.<init>(r12, r0)
            goto Ldb
        Ld4:
            boolean r9 = r0.isEmpty()
            if (r9 == 0) goto L1f8
            r9 = r11
        Ldb:
            r1.f8396n = r9
            r0 = 31
            if (r9 == 0) goto Le7
            if (r5 >= r0) goto Le4
            goto Le7
        Le4:
            r13 = r8
            r12 = r9
            goto L100
        Le7:
            java.lang.String r12 = "androidx.media3.session.MediaLibraryService"
            android.content.ComponentName r12 = H(r4, r12)
            if (r12 != 0) goto Lf5
            java.lang.String r12 = "androidx.media3.session.MediaSessionService"
            android.content.ComponentName r12 = H(r4, r12)
        Lf5:
            if (r12 == 0) goto Lff
            boolean r13 = r12.equals(r9)
            if (r13 != 0) goto Lff
            r13 = r3
            goto L100
        Lff:
            r13 = r8
        L100:
            android.content.Intent r14 = new android.content.Intent
            r15 = r18
            r14.<init>(r10, r15)
            if (r12 != 0) goto L13f
            J4.a3$f r12 = new J4.a3$f
            r12.<init>(r1)
            r1.f8395m = r12
            android.content.IntentFilter r13 = new android.content.IntentFilter
            r13.<init>(r10)
            java.lang.String r10 = r15.getScheme()
            int r15 = C3.d0.f1720a
            r13.addDataScheme(r10)
            if (r5 >= r7) goto L124
            r4.registerReceiver(r12, r13)
            goto L128
        L124:
            r7 = 4
            r4.registerReceiver(r12, r13, r7)
        L128:
            java.lang.String r7 = r4.getPackageName()
            r14.setPackage(r7)
            int r7 = J4.C1373a3.f8387z
            android.app.PendingIntent r7 = android.app.PendingIntent.getBroadcast(r4, r8, r14, r7)
            android.content.ComponentName r12 = new android.content.ComponentName
            java.lang.Class r8 = r4.getClass()
            r12.<init>(r4, r8)
            goto L153
        L13f:
            r14.setComponent(r12)
            if (r13 == 0) goto L14b
            int r7 = J4.C1373a3.f8387z
            android.app.PendingIntent r7 = android.app.PendingIntent.getForegroundService(r4, r8, r14, r7)
            goto L151
        L14b:
            int r7 = J4.C1373a3.f8387z
            android.app.PendingIntent r7 = android.app.PendingIntent.getBroadcast(r4, r8, r14, r7)
        L151:
            r1.f8395m = r11
        L153:
            java.lang.String r8 = r2.f8085i
            java.lang.String r10 = "androidx.media3.session.id"
            java.lang.String[] r8 = new java.lang.String[]{r10, r8}
            java.lang.String r10 = "."
            java.lang.String r8 = android.text.TextUtils.join(r10, r8)
            K4.A r10 = new K4.A
            if (r5 >= r0) goto L166
            goto L167
        L166:
            r12 = r11
        L167:
            if (r5 >= r0) goto L176
            r25 = r7
        L16b:
            r26 = r20
            r22 = r4
            r23 = r8
            r21 = r10
            r24 = r12
            goto L179
        L176:
            r25 = r11
            goto L16b
        L179:
            r21.<init>(r22, r23, r24, r25, r26)
            r7 = r21
            r4 = r22
            r1.l = r7
            if (r5 < r0) goto L1a1
            if (r9 == 0) goto L1a1
            K4.A$f r0 = r7.f10471a     // Catch: java.lang.IllegalArgumentException -> L191
            android.media.session.MediaSession r0 = r0.f10479a     // Catch: java.lang.IllegalArgumentException -> L191
            r0.getClass()     // Catch: java.lang.IllegalArgumentException -> L191
            J4.C1403g3.b(r0, r9)     // Catch: java.lang.IllegalArgumentException -> L191
            goto L1a1
        L191:
            r0 = move-exception
            java.lang.String r5 = android.os.Build.MANUFACTURER
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L1a0
            java.lang.String r5 = "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details."
            C3.C1005x.e(r5, r0)
            goto L1a1
        L1a0:
            throw r0
        L1a1:
            android.app.PendingIntent r0 = r2.f8096u
            if (r0 == 0) goto L1ae
            K4.A r2 = r1.l
            K4.A$f r2 = r2.f10471a
            android.media.session.MediaSession r2 = r2.f10479a
            r2.setSessionActivity(r0)
        L1ae:
            K4.A r0 = r1.l
            K4.A$f r0 = r0.f10471a
            java.lang.Object r2 = r0.f10482d
            monitor-enter(r2)
            r0.l = r1     // Catch: java.lang.Throwable -> L1f2
            android.media.session.MediaSession r5 = r0.f10479a     // Catch: java.lang.Throwable -> L1f2
            K4.A$b$b r6 = r1.f10474b     // Catch: java.lang.Throwable -> L1f2
            r7 = r19
            r5.setCallback(r6, r7)     // Catch: java.lang.Throwable -> L1f2
            java.lang.Object r5 = r1.f10473a     // Catch: java.lang.Throwable -> L1f2
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L1f2
            java.lang.ref.WeakReference r6 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L1d2
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L1d2
            r1.f10475c = r6     // Catch: java.lang.Throwable -> L1d2
            K4.A$b$a r0 = r1.f10476d     // Catch: java.lang.Throwable -> L1d2
            if (r0 == 0) goto L1d4
            r0.removeCallbacksAndMessages(r11)     // Catch: java.lang.Throwable -> L1d2
            goto L1d4
        L1d2:
            r0 = move-exception
            goto L1f4
        L1d4:
            K4.A$b$a r0 = new K4.A$b$a     // Catch: java.lang.Throwable -> L1d2
            android.os.Looper r6 = r7.getLooper()     // Catch: java.lang.Throwable -> L1d2
            r0.<init>(r1, r6)     // Catch: java.lang.Throwable -> L1d2
            r1.f10476d = r0     // Catch: java.lang.Throwable -> L1d2
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d2
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f2
            boolean r0 = r1.f8393j
            if (r0 == 0) goto L1ef
            J4.d r11 = new J4.d
            A3.a r0 = new A3.a
            r0.<init>(r1, r3)
            r11.<init>(r4, r0)
        L1ef:
            r1.f8394k = r11
            return
        L1f2:
            r0 = move-exception
            goto L1f6
        L1f4:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d2
            throw r0     // Catch: java.lang.Throwable -> L1f2
        L1f6:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f2
            throw r0
        L1f8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found "
            r2.<init>(r3)
            int r0 = r0.size()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
    }

    public static void B(K4.A r7, java.util.ArrayList r8) {
            if (r8 == 0) goto L40
            r7.getClass()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Iterator r1 = r8.iterator()
        Le:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L40
            java.lang.Object r2 = r1.next()
            K4.A$g r2 = (K4.A.g) r2
            long r3 = r2.f10492b
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            boolean r3 = r0.contains(r3)
            long r4 = r2.f10492b
            if (r3 == 0) goto L38
            java.lang.String r2 = "Found duplicate queue id: "
            java.lang.String r2 = C3.J.b(r4, r2)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "id of each queue item should be unique"
            r3.<init>(r6)
            C3.C1005x.e(r2, r3)
        L38:
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            r0.add(r2)
            goto Le
        L40:
            K4.A$f r7 = r7.f10471a
            r7.f10486h = r8
            android.media.session.MediaSession r7 = r7.f10479a
            if (r8 != 0) goto L4d
            r8 = 0
            r7.setQueue(r8)
            return
        L4d:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            java.util.Iterator r8 = r8.iterator()
        L5a:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L7f
            java.lang.Object r1 = r8.next()
            K4.A$g r1 = (K4.A.g) r1
            android.media.session.MediaSession$QueueItem r2 = r1.f10493c
            if (r2 == 0) goto L6b
            goto L7b
        L6b:
            K4.y r2 = r1.f10491a
            android.media.MediaDescription r2 = r2.b()
            android.media.session.MediaSession$QueueItem r3 = new android.media.session.MediaSession$QueueItem
            long r4 = r1.f10492b
            r3.<init>(r2, r4)
            r1.f10493c = r3
            r2 = r3
        L7b:
            r0.add(r2)
            goto L5a
        L7f:
            r7.setQueue(r0)
            return
    }

    public static void C(K4.A r6, K4.z r7) {
            K4.A$f r6 = r6.f10471a
            r6.f10487i = r7
            android.media.MediaMetadata r0 = r7.f10685b
            if (r0 != 0) goto L8a
            android.media.MediaMetadata$Builder r0 = new android.media.MediaMetadata$Builder
            r0.<init>()
            android.os.Bundle r1 = r7.f10684a
            java.util.Set r2 = r1.keySet()
            java.util.Iterator r2 = r2.iterator()
        L17:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L84
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            F.a<java.lang.String, java.lang.Integer> r4 = K4.z.f10682d
            java.lang.Object r4 = r4.get(r3)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 != 0) goto L32
            r4 = -1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L32:
            int r4 = r4.intValue()
            if (r4 == 0) goto L7c
            r5 = 1
            if (r4 == r5) goto L74
            r5 = 2
            if (r4 == r5) goto L6a
            r5 = 3
            if (r4 == r5) goto L60
            java.lang.Object r4 = r1.get(r3)
            if (r4 == 0) goto L5a
            boolean r5 = r4 instanceof java.lang.CharSequence
            if (r5 == 0) goto L4c
            goto L5a
        L4c:
            boolean r5 = r4 instanceof java.lang.Long
            if (r5 == 0) goto L17
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            r0.putLong(r3, r4)
            goto L17
        L5a:
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r0.putText(r3, r4)
            goto L17
        L60:
            android.os.Parcelable r4 = r1.getParcelable(r3)
            android.media.Rating r4 = (android.media.Rating) r4
            r0.putRating(r3, r4)
            goto L17
        L6a:
            android.os.Parcelable r4 = r1.getParcelable(r3)
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            r0.putBitmap(r3, r4)
            goto L17
        L74:
            java.lang.CharSequence r4 = r1.getCharSequence(r3)
            r0.putText(r3, r4)
            goto L17
        L7c:
            long r4 = r1.getLong(r3)
            r0.putLong(r3, r4)
            goto L17
        L84:
            android.media.MediaMetadata r0 = r0.build()
            r7.f10685b = r0
        L8a:
            android.media.MediaMetadata r7 = r7.f10685b
            android.media.session.MediaSession r6 = r6.f10479a
            r6.setMetadata(r7)
            return
    }

    public static p509z3.C7059w D(java.lang.String r9, android.net.Uri r10, java.lang.String r11, android.os.Bundle r12) {
            z3.w$c$a r0 = new z3.w$c$a
            r0.<init>()
            Uf.m0 r1 = Uf.m0.f22823g
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            Uf.l0 r1 = Uf.l0.f22820e
            z3.w$f$a r1 = new z3.w$f$a
            r1.<init>()
            z3.w$h r2 = p509z3.C7059w.h.f87090d
            if (r9 != 0) goto L1a
            java.lang.String r9 = ""
        L1a:
            r3 = r9
            z3.w$h$a r9 = new z3.w$h$a
            r9.<init>()
            r9.f87097a = r10
            r9.f87098b = r11
            r9.f87099c = r12
            z3.w$h r8 = new z3.w$h
            r8.<init>(r9)
            z3.w r2 = new z3.w
            z3.w$d r4 = new z3.w$d
            r4.<init>(r0)
            z3.w$f r6 = new z3.w$f
            r6.<init>(r1)
            z3.y r7 = p509z3.y.f87122L
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    public static android.content.ComponentName H(android.content.Context r2, java.lang.String r3) {
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r3)
            java.lang.String r2 = r2.getPackageName()
            r1.setPackage(r2)
            r2 = 0
            java.util.List r3 = r0.queryIntentServices(r1, r2)
            if (r3 == 0) goto L30
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L1e
            goto L30
        L1e:
            java.lang.Object r2 = r3.get(r2)
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2
            android.content.ComponentName r3 = new android.content.ComponentName
            android.content.pm.ServiceInfo r2 = r2.serviceInfo
            java.lang.String r0 = r2.packageName
            java.lang.String r2 = r2.name
            r3.<init>(r0, r2)
            return r3
        L30:
            r2 = 0
            return r2
    }

    @Override // K4.A.b
    public final void A() {
            r4 = this;
            I3.B r0 = new I3.B
            r0.<init>(r4)
            K4.A r1 = r4.l
            K4.B$b r1 = r1.a()
            r2 = 1
            r3 = 3
            r4.F(r3, r0, r1, r2)
            return
    }

    public final K4.C E(J4.n4 r30) {
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = 1
            J4.a3$e r3 = r0.f8402t
            if (r3 == 0) goto L3d
            boolean r4 = r3.f8423a
            if (r4 == 0) goto L3d
            android.os.Bundle r1 = new android.os.Bundle
            android.os.Bundle r2 = r3.f8426d
            r1.<init>(r2)
            android.os.Bundle r0 = r0.f8403u
            r1.putAll(r0)
            java.util.ArrayList r17 = new java.util.ArrayList
            r17.<init>()
            long r15 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r14 = r3.f8425c
            r14.getClass()
            K4.C r4 = new K4.C
            r18 = -1
            android.os.Bundle r0 = r3.f8426d
            r5 = 7
            r6 = -1
            r8 = 0
            r10 = 0
            r11 = 0
            int r13 = r3.f8424b
            r20 = r0
            r4.<init>(r5, r6, r8, r10, r11, r13, r14, r15, r17, r18, r20)
            return r4
        L3d:
            z3.D r4 = r1.a()
            r5 = 16
            boolean r5 = r1.h(r5)
            if (r5 == 0) goto L51
            boolean r5 = r1.l0()
            if (r5 != 0) goto L51
            r5 = r2
            goto L52
        L51:
            r5 = 0
        L52:
            if (r4 != 0) goto L5f
            boolean r7 = r0.f8398p
            boolean r7 = C3.d0.X(r1, r7)
            if (r7 == 0) goto L5d
            goto L5f
        L5d:
            r7 = 0
            goto L60
        L5f:
            r7 = r2
        L60:
            r8 = 7
            r9 = 3
            r10 = 2
            if (r4 == 0) goto L67
        L65:
            r12 = r8
            goto L98
        L67:
            Uf.L<java.lang.String> r11 = J4.C1463t.f9003a
            z3.D r11 = r1.a()
            if (r11 == 0) goto L70
            goto L65
        L70:
            int r8 = r1.getPlaybackState()
            if (r8 == r2) goto L96
            if (r8 == r10) goto L91
            if (r8 == r9) goto L8b
            r11 = 4
            if (r8 != r11) goto L7f
            r8 = r2
            goto L65
        L7f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unrecognized State: "
            java.lang.String r1 = F9.c.a(r8, r1)
            r0.<init>(r1)
            throw r0
        L8b:
            if (r7 == 0) goto L8f
        L8d:
            r8 = r10
            goto L65
        L8f:
            r8 = r9
            goto L65
        L91:
            if (r7 == 0) goto L94
            goto L8d
        L94:
            r8 = 6
            goto L65
        L96:
            r8 = 0
            goto L65
        L98:
            z3.F$a r8 = r1.L()
            z3.F$a r11 = r0.f8406y
            z3.F$a r8 = J4.k4.d(r11, r8)
            r13 = 128(0x80, double:6.3E-322)
            r11 = 0
        La5:
            z3.q r15 = r8.f86459a
            android.util.SparseBooleanArray r15 = r15.f86832a
            int r15 = r15.size()
            if (r11 >= r15) goto L103
            z3.q r15 = r8.f86459a
            int r15 = r15.b(r11)
            if (r15 == r2) goto Lf3
            if (r15 == r10) goto Lee
            if (r15 == r9) goto Le9
            r16 = r2
            r2 = 31
            if (r15 == r2) goto Le5
            switch(r15) {
                case 5: goto Le2;
                case 6: goto Ldf;
                case 7: goto Ldf;
                case 8: goto Ldc;
                case 9: goto Ldc;
                case 10: goto Ld9;
                case 11: goto Ld6;
                case 12: goto Ld3;
                case 13: goto Lcf;
                case 14: goto Lcb;
                case 15: goto Lc7;
                default: goto Lc4;
            }
        Lc4:
            r17 = 0
            goto Lfc
        Lc7:
            r17 = 262144(0x40000, double:1.295163E-318)
            goto Lfc
        Lcb:
            r17 = 2621440(0x280000, double:1.2951634E-317)
            goto Lfc
        Lcf:
            r17 = 4194304(0x400000, double:2.0722615E-317)
            goto Lfc
        Ld3:
            r17 = 64
            goto Lfc
        Ld6:
            r17 = 8
            goto Lfc
        Ld9:
            r17 = 4096(0x1000, double:2.0237E-320)
            goto Lfc
        Ldc:
            r17 = 32
            goto Lfc
        Ldf:
            r17 = 16
            goto Lfc
        Le2:
            r17 = 256(0x100, double:1.265E-321)
            goto Lfc
        Le5:
            r17 = 240640(0x3ac00, double:1.18892E-318)
            goto Lfc
        Le9:
            r16 = r2
            r17 = 1
            goto Lfc
        Lee:
            r16 = r2
            r17 = 16384(0x4000, double:8.095E-320)
            goto Lfc
        Lf3:
            r16 = r2
            if (r7 == 0) goto Lfa
            r17 = 516(0x204, double:2.55E-321)
            goto Lfc
        Lfa:
            r17 = 514(0x202, double:2.54E-321)
        Lfc:
            long r13 = r13 | r17
            int r11 = r11 + 1
            r2 = r16
            goto La5
        L103:
            r16 = r2
            Uf.E<J4.f> r2 = r0.w
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L118
            Uf.E<J4.f> r2 = r0.f8404v
            boolean r2 = J4.C1394f.c(r10, r2)
            if (r2 == 0) goto L118
            r10 = -17
            long r13 = r13 & r10
        L118:
            Uf.E<J4.f> r2 = r0.w
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L12b
            Uf.E<J4.f> r2 = r0.f8404v
            boolean r2 = J4.C1394f.c(r9, r2)
            if (r2 == 0) goto L12b
            r9 = -33
            long r13 = r13 & r9
        L12b:
            if (r5 != 0) goto L130
            r9 = -257(0xfffffffffffffeff, double:NaN)
            long r13 = r13 & r9
        L130:
            r18 = r13
            r2 = 17
            boolean r2 = r1.h(r2)
            r7 = -1
            r9 = -1
            if (r2 == 0) goto L14b
            int r2 = r1.Z()
            Uf.L<java.lang.String> r11 = J4.C1463t.f9003a
            if (r2 != r7) goto L147
            r13 = r9
            goto L148
        L147:
            long r13 = (long) r2
        L148:
            r25 = r13
            goto L14d
        L14b:
            r25 = r9
        L14d:
            z3.E r2 = r1.getPlaybackParameters()
            float r2 = r2.f86454a
            boolean r11 = r1.isPlaying()
            if (r11 == 0) goto L15e
            if (r5 == 0) goto L15e
            r17 = r2
            goto L161
        L15e:
            r11 = 0
            r17 = r11
        L161:
            android.os.Bundle r11 = new android.os.Bundle
            if (r4 == 0) goto L16b
            android.os.Bundle r13 = r4.f86450c
            r11.<init>(r13)
            goto L16e
        L16b:
            r11.<init>()
        L16e:
            if (r4 != 0) goto L177
            if (r3 == 0) goto L177
            android.os.Bundle r13 = r3.f8426d
            r11.putAll(r13)
        L177:
            android.os.Bundle r13 = r0.f8403u
            r11.putAll(r13)
            java.lang.String r13 = "EXO_SPEED"
            r11.putFloat(r13, r2)
            z3.w r2 = r1.m0()
            if (r2 == 0) goto L196
            java.lang.String r13 = ""
            java.lang.String r2 = r2.f86989a
            boolean r13 = r13.equals(r2)
            if (r13 != 0) goto L196
            java.lang.String r13 = "androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID"
            r11.putString(r13, r2)
        L196:
            if (r5 == 0) goto L19d
            long r13 = r1.getCurrentPosition()
            goto L19e
        L19d:
            r13 = r9
        L19e:
            if (r5 == 0) goto L1a4
            long r9 = r1.getBufferedPosition()
        L1a4:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            long r22 = android.os.SystemClock.elapsedRealtime()
            r2 = 0
        L1ae:
            Uf.E<J4.f> r5 = r0.f8404v
            int r5 = r5.size()
            if (r2 >= r5) goto L27d
            Uf.E<J4.f> r5 = r0.f8404v
            java.lang.Object r5 = r5.get(r2)
            J4.f r5 = (J4.C1394f) r5
            J4.r4 r15 = r5.f8543a
            if (r15 == 0) goto L1f2
            boolean r6 = r5.f8551i
            if (r6 == 0) goto L1f2
            int r6 = r15.f8989a
            if (r6 != 0) goto L1f2
            J4.s4 r6 = r0.f8405x
            if (r15 == 0) goto L1d9
            r6.getClass()
            Uf.L<J4.r4> r6 = r6.f9002a
            boolean r6 = r6.contains(r15)
            if (r6 != 0) goto L1e3
        L1d9:
            int r6 = r5.f8544b
            if (r6 == r7) goto L1e6
            boolean r6 = r8.a(r6)
            if (r6 == 0) goto L1e6
        L1e3:
            r6 = r16
            goto L1e7
        L1e6:
            r6 = 0
        L1e7:
            java.lang.String r7 = r15.f8990b
            if (r6 != 0) goto L1f6
            boolean r6 = J4.C1394f.n(r7)
            if (r6 == 0) goto L1f2
            goto L1f6
        L1f2:
            r28 = r2
            goto L276
        L1f6:
            int r6 = r5.f8545c
            if (r6 == 0) goto L1fd
            r24 = r16
            goto L1ff
        L1fd:
            r24 = 0
        L1ff:
            android.net.Uri r0 = r5.f8547e
            if (r0 == 0) goto L208
            r27 = r16
        L205:
            r30 = r0
            goto L20b
        L208:
            r27 = 0
            goto L205
        L20b:
            android.os.Bundle r0 = r5.f8549g
            android.os.Bundle r15 = r15.f8991c
            if (r24 != 0) goto L219
            if (r27 != 0) goto L219
            boolean r28 = r0.isEmpty()
            if (r28 != 0) goto L21c
        L219:
            r28 = r2
            goto L21f
        L21c:
            r28 = r2
            goto L225
        L21f:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>(r15)
            r15 = r2
        L225:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L22e
            r15.putAll(r0)
        L22e:
            if (r24 == 0) goto L235
            java.lang.String r0 = "androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT"
            r15.putInt(r0, r6)
        L235:
            if (r27 == 0) goto L243
            r30.getClass()
            java.lang.String r0 = r30.toString()
            java.lang.String r2 = "androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT"
            r15.putString(r2, r0)
        L243:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L26e
            java.lang.CharSequence r0 = r5.f8548f
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L266
            int r2 = r5.f8546d
            if (r2 == 0) goto L25e
            K4.C$b r5 = new K4.C$b
            r5.<init>(r7, r0, r2, r15)
            r1.add(r5)
            goto L276
        L25e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "You must specify an icon resource id to build a CustomAction"
            r0.<init>(r1)
            throw r0
        L266:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "You must specify a name to build a CustomAction"
            r0.<init>(r1)
            throw r0
        L26e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "You must specify an action to build a CustomAction"
            r0.<init>(r1)
            throw r0
        L276:
            int r2 = r28 + 1
            r0 = r29
            r7 = -1
            goto L1ae
        L27d:
            if (r4 == 0) goto L292
            Uf.L<java.lang.String> r0 = J4.C1463t.f9003a
            int r0 = r4.f86448a
            int r6 = J4.C1463t.g(r0)
            java.lang.String r0 = r4.getMessage()
        L28b:
            r21 = r0
            r20 = r6
            r27 = r11
            goto L2a0
        L292:
            if (r3 == 0) goto L299
            int r6 = r3.f8424b
            java.lang.String r0 = r3.f8425c
            goto L28b
        L299:
            r0 = 0
            r21 = r0
            r27 = r11
            r20 = 0
        L2a0:
            K4.C r11 = new K4.C
            r24 = r1
            r15 = r9
            r11.<init>(r12, r13, r15, r17, r18, r20, r21, r22, r24, r25, r27)
            return r11
    }

    public final void F(int r8, J4.C1373a3.g r9, K4.B.b r10, boolean r11) {
            r7 = this;
            J4.G2 r0 = r7.f8389f
            boolean r1 = r0.p()
            if (r1 == 0) goto L9
            return
        L9:
            if (r10 != 0) goto L1d
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "RemoteUserInfo is null, ignoring command="
            r7.<init>(r9)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            C3.C1005x.b(r7)
            return
        L1d:
            android.os.Handler r0 = r0.l
            J4.Y2 r1 = new J4.Y2
            r2 = r7
            r3 = r8
            r5 = r9
            r4 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            C3.d0.S(r0, r1)
            return
    }

    public final void G(J4.r4 r8, int r9, J4.C1373a3.g r10, K4.B.b r11) {
            r7 = this;
            if (r11 != 0) goto L1a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r10 = "RemoteUserInfo is null, ignoring command="
            r7.<init>(r10)
            if (r8 != 0) goto Lf
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
        Lf:
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            C3.C1005x.b(r7)
            return
        L1a:
            J4.G2 r0 = r7.f8389f
            android.os.Handler r0 = r0.l
            J4.S2 r1 = new J4.S2
            r2 = r7
            r3 = r8
            r4 = r9
            r6 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            C3.d0.S(r0, r1)
            return
    }

    public final void I(p509z3.C7059w r2, boolean r3, boolean r4) {
            r1 = this;
            J4.L2 r0 = new J4.L2
            r0.<init>(r1, r2, r3, r4)
            K4.A r2 = r1.l
            K4.B$b r2 = r2.a()
            r3 = 0
            r4 = 31
            r1.F(r4, r0, r2, r3)
            return
    }

    public final void J(J4.s4 r3, z3.F.a r4) {
            r2 = this;
            z3.F$a r0 = r2.f8406y
            r1 = 17
            boolean r0 = r0.a(r1)
            boolean r1 = r4.a(r1)
            if (r0 == r1) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            r2.f8405x = r3
            r2.f8406y = r4
            Uf.E<J4.f> r3 = r2.w
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L20
            r2.M()
        L20:
            J4.G2 r3 = r2.f8389f
            if (r0 == 0) goto L32
            J4.n4 r4 = r3.f8095t
            android.os.Handler r3 = r3.l
            J4.V2 r0 = new J4.V2
            r1 = 0
            r0.<init>(r2, r1, r4)
            C3.d0.S(r3, r0)
            return
        L32:
            J4.n4 r3 = r3.f8095t
            r2.N(r3)
            return
    }

    public final J4.C1452q2.e K(K4.B.b r9) {
            r8 = this;
            J4.k<K4.B$b> r0 = r8.f8388e
            J4.q2$e r0 = r0.g(r9)
            if (r0 != 0) goto L41
            J4.a3$c r6 = new J4.a3$c
            r6.<init>(r9)
            J4.q2$e r1 = new J4.q2$e
            K4.B r0 = r8.f8390g
            boolean r5 = r0.b(r9)
            android.os.Bundle r7 = android.os.Bundle.EMPTY
            r3 = 0
            r4 = 0
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            J4.G2 r9 = r8.f8389f
            J4.q2$c r9 = r9.s(r1)
            J4.k<K4.B$b> r0 = r8.f8388e
            J4.s4 r3 = r9.f8953a
            z3.F$a r9 = r9.f8954b
            r0.a(r2, r1, r3, r9)
            J4.G2 r9 = r8.f8389f
            boolean r0 = r9.f8073A
            if (r0 == 0) goto L39
            boolean r0 = J4.G2.q(r1)
            if (r0 == 0) goto L39
            goto L40
        L39:
            J4.q2$b r0 = r9.f8081e
            J4.q2 r9 = r9.f8087k
            r0.p(r9, r1)
        L40:
            r0 = r1
        L41:
            J4.a3$b r9 = r8.f8392i
            long r1 = r8.f8399q
            r8 = 1001(0x3e9, float:1.403E-42)
            r9.removeMessages(r8, r0)
            android.os.Message r8 = r9.obtainMessage(r8, r0)
            r9.sendMessageDelayed(r8, r1)
            return r0
    }

    public final void L() {
            r6 = this;
            Uf.E<J4.f> r0 = r6.w
            J4.s4 r1 = r6.f8405x
            z3.F$a r2 = r6.f8406y
            Uf.l0 r0 = J4.C1394f.g(r0, r1, r2)
            r1 = 1
            r2 = 9
            Uf.l0 r0 = J4.C1394f.j(r0, r1, r1, r2)
            r6.f8404v = r0
            boolean r0 = r6.f8393j
            java.lang.String r2 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"
            java.lang.String r3 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"
            r4 = 2
            if (r0 != 0) goto L1d
            goto L2a
        L1d:
            J4.d r0 = r6.f8394k
            if (r0 == 0) goto L44
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f8471e
            boolean r0 = r0.get()
            if (r0 != 0) goto L2a
            goto L44
        L2a:
            android.os.Bundle r0 = r6.f8403u
            Uf.E<J4.f> r5 = r6.f8404v
            boolean r4 = J4.C1394f.c(r4, r5)
            r4 = r4 ^ r1
            r0.putBoolean(r3, r4)
            android.os.Bundle r0 = r6.f8403u
            Uf.E<J4.f> r6 = r6.f8404v
            r3 = 3
            boolean r6 = J4.C1394f.c(r3, r6)
            r6 = r6 ^ r1
            r0.putBoolean(r2, r6)
            return
        L44:
            Uf.E<J4.f> r0 = r6.f8404v
            boolean r0 = r0.isEmpty()
            r5 = 0
            if (r0 != 0) goto L56
            Uf.E<J4.f> r0 = r6.f8404v
            boolean r0 = J4.C1394f.c(r4, r0)
            if (r0 != 0) goto L56
            goto L57
        L56:
            r1 = r5
        L57:
            android.os.Bundle r0 = r6.f8403u
            r0.putBoolean(r3, r1)
            android.os.Bundle r6 = r6.f8403u
            r6.putBoolean(r2, r5)
            return
    }

    public final void M() {
            r6 = this;
            android.os.Bundle r0 = r6.f8403u
            java.lang.String r1 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"
            r2 = 0
            boolean r0 = r0.getBoolean(r1, r2)
            android.os.Bundle r3 = r6.f8403u
            java.lang.String r4 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"
            boolean r3 = r3.getBoolean(r4, r2)
            r6.L()
            android.os.Bundle r5 = r6.f8403u
            boolean r1 = r5.getBoolean(r1, r2)
            if (r1 != r0) goto L26
            android.os.Bundle r0 = r6.f8403u
            boolean r0 = r0.getBoolean(r4, r2)
            if (r0 == r3) goto L25
            goto L26
        L25:
            return
        L26:
            android.os.Bundle r0 = r6.f8403u
            K4.A r6 = r6.l
            K4.A$f r6 = r6.f10471a
            android.media.session.MediaSession r6 = r6.f10479a
            r6.setExtras(r0)
            return
    }

    public final void N(J4.n4 r4) {
            r3 = this;
            J4.G2 r0 = r3.f8389f
            android.os.Handler r0 = r0.l
            J4.D1 r1 = new J4.D1
            r2 = 1
            r1.<init>(r3, r2, r4)
            C3.d0.S(r0, r1)
            return
    }

    @Override // K4.A.b
    public final void a(K4.y r4) {
            r3 = this;
            if (r4 == 0) goto L14
            J4.O2 r0 = new J4.O2
            r1 = -1
            r0.<init>(r3, r4, r1)
            K4.A r4 = r3.l
            K4.B$b r4 = r4.a()
            r1 = 0
            r2 = 20
            r3.F(r2, r0, r4, r1)
        L14:
            return
    }

    @Override // K4.A.b
    public final void b(K4.y r3, int r4) {
            r2 = this;
            if (r3 == 0) goto L19
            r0 = -1
            if (r4 == r0) goto L8
            if (r4 >= 0) goto L8
            goto L19
        L8:
            J4.O2 r0 = new J4.O2
            r0.<init>(r2, r3, r4)
            K4.A r3 = r2.l
            K4.B$b r3 = r3.a()
            r4 = 0
            r1 = 20
            r2.F(r1, r0, r3, r4)
        L19:
            return
    }

    @Override // K4.A.b
    public final void c(java.lang.String r4, android.os.Bundle r5, android.os.ResultReceiver r6) {
            r3 = this;
            java.lang.String r0 = "androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L9
            return
        L9:
            java.lang.String r0 = "androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN"
            boolean r0 = r4.equals(r0)
            r1 = 0
            if (r0 == 0) goto L20
            if (r6 == 0) goto L20
            J4.G2 r3 = r3.f8389f
            J4.w4 r3 = r3.f8086j
            android.os.Bundle r3 = r3.b()
            r6.send(r1, r3)
            return
        L20:
            J4.r4 r0 = new J4.r4
            android.os.Bundle r2 = android.os.Bundle.EMPTY
            r0.<init>(r4, r2)
            J4.Q2 r4 = new J4.Q2
            r4.<init>(r3, r0, r5, r6)
            K4.A r5 = r3.l
            K4.B$b r5 = r5.a()
            r3.G(r0, r1, r4, r5)
            return
    }

    @Override // K4.A.b
    public final void d(java.lang.String r6, android.os.Bundle r7) {
            r5 = this;
            java.lang.String r0 = "androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto La
            goto Lae
        La:
            if (r7 == 0) goto Ld
            goto Lf
        Ld:
            android.os.Bundle r7 = android.os.Bundle.EMPTY
        Lf:
            J4.r4 r0 = new J4.r4
            r0.<init>(r6, r7)
            boolean r1 = J4.C1394f.n(r6)
            K4.A r2 = r5.l
            r3 = 0
            if (r1 == 0) goto Laf
            J4.f r7 = J4.C1394f.d(r0)     // Catch: java.lang.RuntimeException -> L9a
            boolean r0 = r7.b()
            if (r0 != 0) goto L31
            java.lang.String r5 = "Can't execute predefined custom command: "
            java.lang.String r5 = r5.concat(r6)
            C3.C1005x.g(r5)
            return
        L31:
            r6 = 1
            java.lang.Object r0 = r7.f8552j
            J4.r4 r1 = r7.f8543a
            if (r1 == 0) goto L56
            int r7 = r1.f8989a
            r1 = 40010(0x9c4a, float:5.6066E-41)
            if (r7 != r1) goto L40
            r3 = r6
        L40:
            F3.m.y(r3)
            r0.getClass()
            z3.G r0 = (p509z3.G) r0
            J4.Q0 r6 = new J4.Q0
            r6.<init>(r5, r0)
            K4.B$b r7 = r2.a()
            r0 = 0
            r5.G(r0, r1, r6, r7)
            return
        L56:
            J4.G2 r1 = r5.f8389f
            J4.n4 r1 = r1.f8095t
            int r4 = r7.f8544b
            if (r4 == r6) goto L60
        L5e:
            r1 = r3
            goto L71
        L60:
            if (r0 != 0) goto L6a
            boolean r1 = r1.getPlayWhenReady()
            if (r1 != 0) goto L5e
            r1 = r6
            goto L71
        L6a:
            r1 = r0
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
        L71:
            if (r1 == 0) goto L80
            J4.P2 r7 = new J4.P2
            r7.<init>(r5)
            K4.B$b r0 = r2.a()
            r5.F(r6, r7, r0, r3)
            return
        L80:
            r1 = 31
            if (r4 != r1) goto L8d
            r0.getClass()
            z3.w r0 = (p509z3.C7059w) r0
            r5.I(r0, r3, r3)
            return
        L8d:
            J4.T2 r0 = new J4.T2
            r0.<init>(r5, r7)
            K4.B$b r7 = r2.a()
            r5.F(r4, r0, r7, r6)
            return
        L9a:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Failed to convert predefined custom command: "
            r6.<init>(r7)
            java.lang.String r7 = r0.f8990b
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            C3.C1005x.h(r6, r5)
        Lae:
            return
        Laf:
            J4.N2 r6 = new J4.N2
            r6.<init>(r5, r0, r7)
            K4.B$b r7 = r2.a()
            r5.G(r0, r3, r6, r7)
            return
    }

    @Override // K4.A.b
    public final void e() {
            r4 = this;
            I3.G r0 = new I3.G
            r1 = 2
            r0.<init>(r4, r1)
            K4.A r1 = r4.l
            K4.B$b r1 = r1.a()
            r2 = 1
            r3 = 12
            r4.F(r3, r0, r1, r2)
            return
    }

    @Override // K4.A.b
    public final boolean f(android.content.Intent r8) {
            r7 = this;
            J4.q2$e r0 = new J4.q2$e
            K4.A r1 = r7.l
            K4.B$b r1 = r1.a()
            android.os.Bundle r6 = android.os.Bundle.EMPTY
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            J4.G2 r7 = r7.f8389f
            boolean r7 = r7.v(r0, r8)
            return r7
    }

    @Override // K4.A.b
    public final void g() {
            r3 = this;
            J4.Z r0 = new J4.Z
            r1 = 1
            r0.<init>(r3, r1)
            K4.A r1 = r3.l
            K4.B$b r1 = r1.a()
            r2 = 1
            r3.F(r2, r0, r1, r2)
            return
    }

    @Override // K4.A.b
    public final void h() {
            r4 = this;
            J4.P2 r0 = new J4.P2
            r0.<init>(r4)
            K4.A r1 = r4.l
            K4.B$b r1 = r1.a()
            r2 = 0
            r3 = 1
            r4.F(r3, r0, r1, r2)
            return
    }

    @Override // K4.A.b
    public final void i(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 0
            z3.w r2 = D(r2, r0, r0, r3)
            r3 = 1
            r1.I(r2, r3, r3)
            return
    }

    @Override // K4.A.b
    public final void j(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 0
            z3.w r2 = D(r0, r0, r2, r3)
            r3 = 1
            r1.I(r2, r3, r3)
            return
    }

    @Override // K4.A.b
    public final void k(android.net.Uri r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 0
            z3.w r2 = D(r0, r2, r0, r3)
            r3 = 1
            r1.I(r2, r3, r3)
            return
    }

    @Override // K4.A.b
    public final void l() {
            r4 = this;
            J4.R2 r0 = new J4.R2
            r0.<init>(r4)
            K4.A r1 = r4.l
            K4.B$b r1 = r1.a()
            r2 = 1
            r3 = 2
            r4.F(r3, r0, r1, r2)
            return
    }

    @Override // K4.A.b
    public final void m(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 0
            z3.w r2 = D(r2, r0, r0, r3)
            r3 = 1
            r0 = 0
            r1.I(r2, r3, r0)
            return
    }

    @Override // K4.A.b
    public final void n(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 0
            z3.w r2 = D(r0, r0, r2, r3)
            r3 = 1
            r0 = 0
            r1.I(r2, r3, r0)
            return
    }

    @Override // K4.A.b
    public final void o(android.net.Uri r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 0
            z3.w r2 = D(r0, r2, r0, r3)
            r3 = 1
            r0 = 0
            r1.I(r2, r3, r0)
            return
    }

    @Override // K4.A.b
    public final void p(K4.y r4) {
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            J4.W2 r0 = new J4.W2
            r0.<init>(r3, r4)
            K4.A r4 = r3.l
            K4.B$b r4 = r4.a()
            r1 = 1
            r2 = 20
            r3.F(r2, r0, r4, r1)
            return
    }

    @Override // K4.A.b
    public final void q() {
            r4 = this;
            I3.x r0 = new I3.x
            r1 = 2
            r0.<init>(r4, r1)
            K4.A r1 = r4.l
            K4.B$b r1 = r1.a()
            r2 = 1
            r3 = 11
            r4.F(r3, r0, r1, r2)
            return
    }

    @Override // K4.A.b
    public final void r(long r3) {
            r2 = this;
            J4.X2 r0 = new J4.X2
            r0.<init>(r2, r3)
            K4.A r3 = r2.l
            K4.B$b r3 = r3.a()
            r4 = 1
            r1 = 5
            r2.F(r1, r0, r3, r4)
            return
    }

    @Override // K4.A.b
    public final void s(float r4) {
            r3 = this;
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L6
            return
        L6:
            J4.K2 r0 = new J4.K2
            r0.<init>(r3, r4)
            K4.A r4 = r3.l
            K4.B$b r4 = r4.a()
            r1 = 1
            r2 = 13
            r3.F(r2, r0, r4, r1)
            return
    }

    @Override // K4.A.b
    public final void t(K4.D r1) {
            r0 = this;
            r0.u(r1)
            return
    }

    @Override // K4.A.b
    public final void u(K4.D r4) {
            r3 = this;
            z3.G r0 = J4.C1463t.q(r4)
            if (r0 != 0) goto L18
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Ignoring invalid RatingCompat "
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            C3.C1005x.g(r3)
            return
        L18:
            J4.Q0 r4 = new J4.Q0
            r4.<init>(r3, r0)
            K4.A r0 = r3.l
            K4.B$b r0 = r0.a()
            r1 = 0
            r2 = 40010(0x9c4a, float:5.6066E-41)
            r3.G(r1, r2, r4, r0)
            return
    }

    @Override // K4.A.b
    public final void v(int r4) {
            r3 = this;
            J4.f0 r0 = new J4.f0
            r0.<init>(r3, r4)
            K4.A r4 = r3.l
            K4.B$b r4 = r4.a()
            r1 = 1
            r2 = 15
            r3.F(r2, r0, r4, r1)
            return
    }

    @Override // K4.A.b
    public final void w(int r4) {
            r3 = this;
            I3.I r0 = new I3.I
            r0.<init>(r3, r4)
            K4.A r4 = r3.l
            K4.B$b r4 = r4.a()
            r1 = 1
            r2 = 14
            r3.F(r2, r0, r4, r1)
            return
    }

    @Override // K4.A.b
    public final void x() {
            r5 = this;
            J4.G2 r0 = r5.f8389f
            J4.n4 r0 = r0.f8095t
            r1 = 9
            boolean r0 = r0.h(r1)
            r2 = 1
            K4.A r3 = r5.l
            if (r0 == 0) goto L1d
            A6.e r0 = new A6.e
            r4 = 1
            r0.<init>(r5, r4)
            K4.B$b r3 = r3.a()
            r5.F(r1, r0, r3, r2)
            return
        L1d:
            I3.F r0 = new I3.F
            r1 = 2
            r0.<init>(r5, r1)
            K4.B$b r1 = r3.a()
            r3 = 8
            r5.F(r3, r0, r1, r2)
            return
    }

    @Override // K4.A.b
    public final void y() {
            r4 = this;
            J4.G2 r0 = r4.f8389f
            J4.n4 r0 = r0.f8095t
            r1 = 7
            boolean r0 = r0.h(r1)
            r2 = 1
            K4.A r3 = r4.l
            if (r0 == 0) goto L1b
            G8.v r0 = new G8.v
            r0.<init>(r4)
            K4.B$b r3 = r3.a()
            r4.F(r1, r0, r3, r2)
            return
        L1b:
            G8.w r0 = new G8.w
            r1 = 2
            r0.<init>(r4, r1)
            K4.B$b r1 = r3.a()
            r3 = 6
            r4.F(r3, r0, r1, r2)
            return
    }

    @Override // K4.A.b
    public final void z(long r3) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L7
            return
        L7:
            J4.M2 r0 = new J4.M2
            r0.<init>(r2, r3)
            K4.A r3 = r2.l
            K4.B$b r3 = r3.a()
            r4 = 1
            r1 = 10
            r2.F(r1, r0, r3, r4)
            return
    }
}
