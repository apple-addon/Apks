package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class G2 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final J4.v4 f8071E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Tf.r<java.lang.Integer> f8072F = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f8073A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Uf.l0 f8074B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Uf.l0 f8075C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public android.os.Bundle f8076D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f8077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.net.Uri f8078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J4.G2.c f8079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J4.G2.b f8080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J4.C1452q2.b f8081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.content.Context f8082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J4.i4 f8083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J4.C1373a3 f8084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f8085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J4.w4 f8086j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J4.C1452q2 f8087k;
    public final android.os.Handler l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C3.InterfaceC0989g f8088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final J4.B2 f8089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final android.os.Handler f8090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f8091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f8092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Uf.l0 f8093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public J4.m4 f8094s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public J4.n4 f8095t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final android.app.PendingIntent f8096u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public J4.G2.d f8097v;
    public J4.AbstractServiceC1423k3.a w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public J4.ServiceC1438n3 f8098x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8099y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long f8100z;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Zf.l<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J4.C1452q2.e f8101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f8102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J4.G2 f8103c;

        public a(J4.G2 r1, J4.C1452q2.e r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f8103c = r1
                r0.f8101a = r2
                r0.f8102b = r3
                return
        }

        @Override // Zf.l
        public final void a(java.lang.Throwable r1) {
                r0 = this;
                java.lang.String r0 = "Failed calling onPlayRequested"
                C3.C1005x.e(r0, r1)
                return
        }

        @Override // Zf.l
        public final void onSuccess(java.lang.Boolean r7) {
                r6 = this;
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L86
                J4.G2 r7 = r6.f8103c
                J4.n4 r0 = r7.f8095t
                r1 = 16
                boolean r0 = r0.h(r1)
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L20
                J4.n4 r0 = r7.f8095t
                z3.w r0 = r0.c()
                if (r0 == 0) goto L20
                r0 = r2
                goto L21
            L20:
                r0 = r1
            L21:
                J4.n4 r3 = r7.f8095t
                r4 = 31
                boolean r3 = r3.h(r4)
                if (r3 != 0) goto L35
                J4.n4 r3 = r7.f8095t
                r4 = 20
                boolean r3 = r3.h(r4)
                if (r3 == 0) goto L36
            L35:
                r1 = r2
            L36:
                J4.q2$e r3 = r6.f8101a
                J4.q2$e r3 = r7.z(r3)
                android.util.SparseBooleanArray r4 = new android.util.SparseBooleanArray
                r4.<init>()
                r4.append(r2, r2)
                z3.F$a r2 = new z3.F$a
                z3.q r5 = new z3.q
                r5.<init>(r4)
                r2.<init>(r5)
                boolean r6 = r6.f8102b
                if (r0 != 0) goto L75
                if (r1 != 0) goto L55
                goto L75
            L55:
                J4.q2$b r0 = r7.f8081e
                J4.q2 r1 = r7.f8087k
                Zf.q r0 = r0.m5b(r1, r3)
                java.lang.String r1 = "Callback.onPlaybackResumption must return a non-null future"
                F3.m.u(r0, r1)
                J4.H2 r1 = new J4.H2
                r1.<init>(r7, r3, r6, r2)
                J4.y2 r6 = new J4.y2
                r6.<init>(r7)
                Zf.m$a r7 = new Zf.m$a
                r7.<init>(r0, r1)
                r0.o(r7, r6)
                return
            L75:
                if (r0 != 0) goto L7c
                java.lang.String r0 = "Play requested without current MediaItem, but playback resumption prevented by missing available commands"
                C3.C1005x.g(r0)
            L7c:
                J4.n4 r0 = r7.f8095t
                C3.d0.E(r0)
                if (r6 == 0) goto L86
                r7.w(r3, r2)
            L86:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public J4.I2 f8104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J4.G2 f8105b;

        public b(J4.G2 r1, android.os.Looper r2) {
                r0 = this;
                r0.f8105b = r1
                r0.<init>(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f8107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J4.G2 f8108c;

        public c(J4.G2 r1, android.os.Looper r2) {
                r0 = this;
                r0.f8108c = r1
                r0.<init>(r2)
                r1 = 1
                r0.f8106a = r1
                r0.f8107b = r1
                return
        }

        public final void a(boolean r4, boolean r5) {
                r3 = this;
                boolean r0 = r3.f8106a
                r1 = 0
                r2 = 1
                if (r0 == 0) goto La
                if (r4 == 0) goto La
                r4 = r2
                goto Lb
            La:
                r4 = r1
            Lb:
                r3.f8106a = r4
                boolean r4 = r3.f8107b
                if (r4 == 0) goto L14
                if (r5 == 0) goto L14
                r1 = r2
            L14:
                r3.f8107b = r1
                boolean r4 = r3.hasMessages(r2)
                if (r4 != 0) goto L1f
                r3.sendEmptyMessage(r2)
            L1f:
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r17) {
                r16 = this;
                r1 = r16
                r0 = r17
                int r2 = r0.what
                r3 = 1
                if (r2 != r3) goto La9
                J4.G2 r2 = r1.f8108c
                J4.m4 r0 = r2.f8094s
                J4.n4 r4 = r2.f8095t
                z3.M r4 = r4.n0()
                J4.n4 r5 = r2.f8095t
                J4.u4 r5 = r5.g()
                J4.m4 r6 = r2.f8094s
                int r6 = r6.f8807k
                J4.m4 r0 = r0.n(r4, r5, r6)
                r2.f8094s = r0
                boolean r8 = r1.f8106a
                boolean r9 = r1.f8107b
                J4.i4 r10 = r2.f8083g
                J4.m4 r11 = r10.S3(r0)
                J4.k<android.os.IBinder> r12 = r10.f8626h
                Uf.E r13 = r12.f()
                r15 = 0
            L34:
                int r0 = r13.size()
                if (r15 >= r0) goto La4
                java.lang.Object r0 = r13.get(r15)
                r4 = r0
                J4.q2$e r4 = (J4.C1452q2.e) r4
                J4.q4 r0 = r12.j(r4)     // Catch: android.os.RemoteException -> L4d android.os.DeadObjectException -> L50
                if (r0 == 0) goto L52
                int r0 = r0.b()     // Catch: android.os.RemoteException -> L4d android.os.DeadObjectException -> L50
                r5 = r0
                goto L5a
            L4d:
                r0 = move-exception
                r14 = r4
                goto L8a
            L50:
                r14 = r4
                goto L9c
            L52:
                boolean r0 = r2.n(r4)     // Catch: android.os.RemoteException -> L4d android.os.DeadObjectException -> L50
                if (r0 != 0) goto L59
                goto La4
            L59:
                r5 = 0
            L5a:
                J4.m4 r0 = r12.i(r4)     // Catch: android.os.RemoteException -> L4d android.os.DeadObjectException -> L50
                if (r0 == 0) goto L61
                goto La1
            L61:
                r12.h(r4)     // Catch: android.os.RemoteException -> L4d android.os.DeadObjectException -> L50
                z3.F$a r6 = r12.e(r4)     // Catch: android.os.RemoteException -> L4d android.os.DeadObjectException -> L50
                J4.n4 r7 = r2.f8095t     // Catch: android.os.RemoteException -> L4d android.os.DeadObjectException -> L50
                z3.F$a r7 = r7.L()     // Catch: android.os.RemoteException -> L4d android.os.DeadObjectException -> L50
                z3.F$a r7 = J4.k4.d(r6, r7)     // Catch: android.os.RemoteException -> L4d android.os.DeadObjectException -> L50
                r6 = r4
                J4.q2$d r4 = r6.f8960d     // Catch: android.os.RemoteException -> L85 android.os.DeadObjectException -> L88
                r4.getClass()     // Catch: android.os.RemoteException -> L85 android.os.DeadObjectException -> L88
                if (r0 != 0) goto L7d
                r14 = r6
                r6 = r11
                goto L7f
            L7d:
                r14 = r6
                r6 = r0
            L7f:
                r4.j(r5, r6, r7, r8, r9)     // Catch: android.os.RemoteException -> L83 android.os.DeadObjectException -> L9c
                goto La1
            L83:
                r0 = move-exception
                goto L8a
            L85:
                r0 = move-exception
                r14 = r6
                goto L8a
            L88:
                r14 = r6
                goto L9c
            L8a:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "Exception in "
                r4.<init>(r5)
                r4.append(r14)
                java.lang.String r4 = r4.toString()
                C3.C1005x.h(r4, r0)
                goto La1
            L9c:
                J4.k<android.os.IBinder> r0 = r10.f8626h
                r0.o(r14)
            La1:
                int r15 = r15 + 1
                goto L34
            La4:
                r1.f8106a = r3
                r1.f8107b = r3
                return
            La9:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Invalid message what="
                r2.<init>(r3)
                int r0 = r0.what
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<J4.G2> f8109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.ref.WeakReference<J4.n4> f8110b;

        public d(J4.G2 r2, J4.n4 r3) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f8109a = r0
                java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
                r2.<init>(r3)
                r1.f8110b = r2
                return
        }

        public final J4.G2 i() {
                r0 = this;
                java.lang.ref.WeakReference<J4.G2> r0 = r0.f8109a
                java.lang.Object r0 = r0.get()
                J4.G2 r0 = (J4.G2) r0
                return r0
        }

        @Override // z3.F.c
        public final void onAudioAttributesChanged(p509z3.C7043f r3) {
                r2 = this;
                J4.G2 r0 = r2.i()
                if (r0 != 0) goto L7
                goto L49
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r2 = r2.f8110b
                java.lang.Object r2 = r2.get()
                J4.n4 r2 = (J4.n4) r2
                if (r2 != 0) goto L15
                goto L49
            L15:
                J4.m4 r2 = r0.f8094s
                J4.m4 r2 = r2.a(r3)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r1 = 1
                r2.a(r1, r1)
                J4.a3 r2 = r0.f8084h     // Catch: android.os.RemoteException -> L43
                J4.a3$d r2 = r2.f8391h     // Catch: android.os.RemoteException -> L43
                J4.a3 r2 = r2.f8417e     // Catch: android.os.RemoteException -> L43
                J4.G2 r0 = r2.f8389f     // Catch: android.os.RemoteException -> L43
                J4.n4 r0 = r0.f8095t     // Catch: android.os.RemoteException -> L43
                z3.o r0 = r0.Q()     // Catch: android.os.RemoteException -> L43
                int r0 = r0.f86812a     // Catch: android.os.RemoteException -> L43
                if (r0 != 0) goto L49
                K4.A r2 = r2.l     // Catch: android.os.RemoteException -> L43
                K4.A$f r2 = r2.f10471a     // Catch: android.os.RemoteException -> L43
                android.media.session.MediaSession r2 = r2.f10479a     // Catch: android.os.RemoteException -> L43
                android.media.AudioAttributes r3 = r3.c()     // Catch: android.os.RemoteException -> L43
                r2.setPlaybackToLocal(r3)     // Catch: android.os.RemoteException -> L43
                return
            L43:
                r2 = move-exception
                java.lang.String r3 = "Exception in using media1 API"
                C3.C1005x.e(r3, r2)
            L49:
                return
        }

        @Override // z3.F.c
        public final void onAudioSessionIdChanged(int r40) {
                r39 = this;
                J4.G2 r0 = r39.i()
                if (r0 != 0) goto L8
                goto Ld1
            L8:
                r0.B()
                r1 = r39
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L19
                goto Ld1
            L19:
                J4.m4 r1 = r0.f8094s
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L33
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L31
                goto L33
            L31:
                r2 = 0
                goto L34
            L33:
                r2 = r3
            L34:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r1.f8793D
                long r8 = r1.f8794E
                r4 = r3
                z3.D r3 = r1.f8797a
                r10 = r4
                int r4 = r1.f8798b
                r33 = r6
                z3.F$d r6 = r1.f8800d
                z3.F$d r7 = r1.f8801e
                r35 = r8
                int r8 = r1.f8802f
                z3.E r9 = r1.f8803g
                r11 = r10
                int r10 = r1.f8804h
                r12 = r11
                boolean r11 = r1.f8805i
                r14 = r12
                z3.W r12 = r1.l
                r15 = r14
                int r14 = r1.f8807k
                r16 = r15
                z3.y r15 = r1.f8808m
                r39 = r2
                float r2 = r1.f8809n
                r17 = r2
                float r2 = r1.f8810o
                r18 = r2
                z3.f r2 = r1.f8812q
                r19 = r2
                B3.c r2 = r1.f8813r
                r20 = r2
                z3.o r2 = r1.f8814s
                r21 = r2
                int r2 = r1.f8815t
                r22 = r2
                boolean r2 = r1.f8816u
                r23 = r2
                boolean r2 = r1.f8817v
                r24 = r2
                int r2 = r1.w
                r25 = r2
                int r2 = r1.f8820z
                r26 = r2
                int r2 = r1.f8790A
                r27 = r2
                boolean r2 = r1.f8818x
                r28 = r2
                boolean r2 = r1.f8819y
                r29 = r2
                z3.y r2 = r1.f8791B
                r31 = r2
                r30 = r3
                long r2 = r1.f8792C
                r37 = r2
                z3.Q r2 = r1.f8795F
                z3.P r1 = r1.f8796G
                r3 = r30
                r30 = r31
                r31 = r37
                r38 = r1
                r37 = r2
                r1 = r16
                r16 = r17
                r17 = r18
                r18 = r19
                r2 = r39
                r19 = r40
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r2.a(r1, r1)
                J4.a3 r0 = r0.f8084h     // Catch: android.os.RemoteException -> Lcb
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Lcb
                r0.getClass()     // Catch: android.os.RemoteException -> Lcb
                return
            Lcb:
                r0 = move-exception
                java.lang.String r1 = "Exception in using media1 API"
                C3.C1005x.e(r1, r0)
            Ld1:
                return
        }

        @Override // z3.F.c
        public final void onAvailableCommandsChanged(z3.F.a r2) {
                r1 = this;
                J4.G2 r0 = r1.i()
                if (r0 != 0) goto L7
                goto L14
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L15
            L14:
                return
            L15:
                r0.l(r2)
                return
        }

        @Override // z3.F.c
        public final void onCues(B3.c r40) {
                r39 = this;
                J4.G2 r0 = r39.i()
                if (r0 != 0) goto L7
                goto L16
            L7:
                r0.B()
                r1 = r39
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L17
            L16:
                return
            L17:
                J4.m4 r1 = r0.f8094s
                z3.D r3 = r1.f8797a
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                r4 = 1
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L33
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r6 = r13.o()
                if (r2 >= r6) goto L31
                goto L33
            L31:
                r2 = 0
                goto L34
            L33:
                r2 = r4
            L34:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                z3.Q r6 = r1.f8795F
                z3.P r7 = r1.f8796G
                r8 = r4
                int r4 = r1.f8798b
                r37 = r6
                z3.F$d r6 = r1.f8800d
                r38 = r7
                z3.F$d r7 = r1.f8801e
                r9 = r8
                int r8 = r1.f8802f
                r10 = r9
                z3.E r9 = r1.f8803g
                r11 = r10
                int r10 = r1.f8804h
                r12 = r11
                boolean r11 = r1.f8805i
                r14 = r12
                z3.W r12 = r1.l
                r15 = r14
                int r14 = r1.f8807k
                r16 = r15
                z3.y r15 = r1.f8808m
                r39 = r2
                float r2 = r1.f8809n
                r17 = r2
                float r2 = r1.f8810o
                r18 = r2
                z3.f r2 = r1.f8812q
                r19 = r2
                int r2 = r1.f8811p
                r20 = r2
                z3.o r2 = r1.f8814s
                r21 = r2
                int r2 = r1.f8815t
                r22 = r2
                boolean r2 = r1.f8816u
                r23 = r2
                boolean r2 = r1.f8817v
                r24 = r2
                int r2 = r1.w
                r25 = r2
                int r2 = r1.f8820z
                r26 = r2
                int r2 = r1.f8790A
                r27 = r2
                boolean r2 = r1.f8818x
                r28 = r2
                boolean r2 = r1.f8819y
                r29 = r2
                z3.y r2 = r1.f8791B
                r31 = r2
                r30 = r3
                long r2 = r1.f8792C
                r32 = r2
                long r2 = r1.f8793D
                r34 = r2
                long r1 = r1.f8794E
                r3 = r30
                r30 = r31
                r31 = r32
                r33 = r34
                r35 = r1
                r1 = r16
                r16 = r17
                r17 = r18
                r18 = r19
                r19 = r20
                r2 = r39
                r20 = r40
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r0 = r0.f8079c
                r0.a(r1, r1)
                return
        }

        @Override // z3.F.c
        public final void onDeviceInfoChanged(p509z3.C7052o r40) {
                r39 = this;
                J4.G2 r0 = r39.i()
                if (r0 != 0) goto L8
                goto Ld5
            L8:
                r0.B()
                r1 = r39
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L19
                goto Ld5
            L19:
                J4.m4 r1 = r0.f8094s
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L33
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L31
                goto L33
            L31:
                r2 = 0
                goto L34
            L33:
                r2 = r3
            L34:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r1.f8793D
                long r8 = r1.f8794E
                r4 = r3
                z3.D r3 = r1.f8797a
                r10 = r4
                int r4 = r1.f8798b
                r33 = r6
                z3.F$d r6 = r1.f8800d
                z3.F$d r7 = r1.f8801e
                r35 = r8
                int r8 = r1.f8802f
                z3.E r9 = r1.f8803g
                r11 = r10
                int r10 = r1.f8804h
                r12 = r11
                boolean r11 = r1.f8805i
                r14 = r12
                z3.W r12 = r1.l
                r15 = r14
                int r14 = r1.f8807k
                r16 = r15
                z3.y r15 = r1.f8808m
                r39 = r2
                float r2 = r1.f8809n
                r17 = r2
                float r2 = r1.f8810o
                r18 = r2
                z3.f r2 = r1.f8812q
                r19 = r2
                int r2 = r1.f8811p
                r20 = r2
                B3.c r2 = r1.f8813r
                r21 = r2
                int r2 = r1.f8815t
                r22 = r2
                boolean r2 = r1.f8816u
                r23 = r2
                boolean r2 = r1.f8817v
                r24 = r2
                int r2 = r1.w
                r25 = r2
                int r2 = r1.f8820z
                r26 = r2
                int r2 = r1.f8790A
                r27 = r2
                boolean r2 = r1.f8818x
                r28 = r2
                boolean r2 = r1.f8819y
                r29 = r2
                z3.y r2 = r1.f8791B
                r31 = r2
                r30 = r3
                long r2 = r1.f8792C
                r37 = r2
                z3.Q r2 = r1.f8795F
                z3.P r1 = r1.f8796G
                r3 = r30
                r30 = r31
                r31 = r37
                r38 = r1
                r37 = r2
                r1 = r16
                r16 = r17
                r17 = r18
                r18 = r19
                r19 = r20
                r20 = r21
                r2 = r39
                r21 = r40
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r2.a(r1, r1)
                J4.a3 r0 = r0.f8084h     // Catch: android.os.RemoteException -> Lcf
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Lcf
                r0.l()     // Catch: android.os.RemoteException -> Lcf
                return
            Lcf:
                r0 = move-exception
                java.lang.String r1 = "Exception in using media1 API"
                C3.C1005x.e(r1, r0)
            Ld5:
                return
        }

        @Override // z3.F.c
        public final void onDeviceVolumeChanged(int r8, boolean r9) {
                r7 = this;
                J4.G2 r0 = r7.i()
                if (r0 != 0) goto L7
                goto L53
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r7 = r7.f8110b
                java.lang.Object r7 = r7.get()
                J4.n4 r7 = (J4.n4) r7
                if (r7 != 0) goto L15
                goto L53
            L15:
                J4.m4 r7 = r0.f8094s
                J4.m4 r7 = r7.c(r8, r9)
                r0.f8094s = r7
                J4.G2$c r7 = r0.f8079c
                r1 = 1
                r7.a(r1, r1)
                J4.a3 r7 = r0.f8084h     // Catch: android.os.RemoteException -> L4c
                J4.a3$d r7 = r7.f8391h     // Catch: android.os.RemoteException -> L4c
                J4.a3 r7 = r7.f8417e     // Catch: android.os.RemoteException -> L4c
                J4.f3 r1 = r7.f8397o     // Catch: android.os.RemoteException -> L4c
                if (r1 == 0) goto L53
                if (r9 == 0) goto L30
                r8 = 0
            L30:
                r1.f10531d = r8     // Catch: android.os.RemoteException -> L4c
                K4.E r7 = r1.f10532e     // Catch: android.os.RemoteException -> L4c
                if (r7 != 0) goto L46
                K4.E r0 = new K4.E     // Catch: android.os.RemoteException -> L4c
                int r4 = r1.f10531d     // Catch: android.os.RemoteException -> L4c
                int r3 = r1.f10529b     // Catch: android.os.RemoteException -> L4c
                java.lang.String r5 = r1.f10530c     // Catch: android.os.RemoteException -> L4c
                int r2 = r1.f10528a     // Catch: android.os.RemoteException -> L4c
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: android.os.RemoteException -> L4c
                r1.f10532e = r0     // Catch: android.os.RemoteException -> L4c
            L46:
                K4.E r7 = r1.f10532e     // Catch: android.os.RemoteException -> L4c
                r7.setCurrentVolume(r8)     // Catch: android.os.RemoteException -> L4c
                return
            L4c:
                r0 = move-exception
                r7 = r0
                java.lang.String r8 = "Exception in using media1 API"
                C3.C1005x.e(r8, r7)
            L53:
                return
        }

        @Override // z3.F.c
        public final void onIsLoadingChanged(boolean r40) {
                r39 = this;
                J4.G2 r1 = r39.i()
                if (r1 != 0) goto L7
                goto L16
            L7:
                r1.B()
                r0 = r39
                java.lang.ref.WeakReference<J4.n4> r0 = r0.f8110b
                java.lang.Object r0 = r0.get()
                J4.n4 r0 = (J4.n4) r0
                if (r0 != 0) goto L17
            L16:
                return
            L17:
                J4.m4 r0 = r1.f8094s
                z3.M r13 = r0.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r0.f8799c
                if (r2 != 0) goto L31
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L2f
                goto L31
            L2f:
                r2 = 0
                goto L32
            L31:
                r2 = r3
            L32:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r0.f8793D
                long r8 = r0.f8794E
                r4 = r3
                z3.D r3 = r0.f8797a
                r10 = r4
                int r4 = r0.f8798b
                r33 = r6
                z3.F$d r6 = r0.f8800d
                z3.F$d r7 = r0.f8801e
                r35 = r8
                int r8 = r0.f8802f
                z3.E r9 = r0.f8803g
                r11 = r10
                int r10 = r0.f8804h
                r12 = r11
                boolean r11 = r0.f8805i
                r14 = r12
                z3.W r12 = r0.l
                r15 = r14
                int r14 = r0.f8807k
                r16 = r15
                z3.y r15 = r0.f8808m
                r39 = r2
                float r2 = r0.f8809n
                r17 = r2
                float r2 = r0.f8810o
                r18 = r2
                z3.f r2 = r0.f8812q
                r19 = r2
                int r2 = r0.f8811p
                r20 = r2
                B3.c r2 = r0.f8813r
                r21 = r2
                z3.o r2 = r0.f8814s
                r22 = r2
                int r2 = r0.f8815t
                r23 = r2
                boolean r2 = r0.f8816u
                r24 = r2
                boolean r2 = r0.f8817v
                r25 = r2
                int r2 = r0.w
                r26 = r2
                int r2 = r0.f8820z
                r27 = r2
                int r2 = r0.f8790A
                r28 = r2
                boolean r2 = r0.f8818x
                r29 = r2
                z3.y r2 = r0.f8791B
                r31 = r2
                r30 = r3
                long r2 = r0.f8792C
                r37 = r2
                z3.Q r2 = r0.f8795F
                z3.P r0 = r0.f8796G
                r3 = r30
                r30 = r31
                r31 = r37
                r38 = r0
                r37 = r2
                r0 = r16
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
                r28 = r29
                r2 = r39
                r29 = r40
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r1.f8094s = r2
                J4.G2$c r2 = r1.f8079c
                r2.a(r0, r0)
                J4.a3 r0 = r1.f8084h     // Catch: android.os.RemoteException -> Ldd
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Ldd
                r0.getClass()     // Catch: android.os.RemoteException -> Ldd
                goto Le3
            Ldd:
                r0 = move-exception
                java.lang.String r2 = "Exception in using media1 API"
                C3.C1005x.e(r2, r0)
            Le3:
                r1.A()
                return
        }

        @Override // z3.F.c
        public final void onIsPlayingChanged(boolean r40) {
                r39 = this;
                J4.G2 r1 = r39.i()
                if (r1 != 0) goto L7
                goto L16
            L7:
                r1.B()
                r0 = r39
                java.lang.ref.WeakReference<J4.n4> r0 = r0.f8110b
                java.lang.Object r0 = r0.get()
                J4.n4 r0 = (J4.n4) r0
                if (r0 != 0) goto L17
            L16:
                return
            L17:
                J4.m4 r0 = r1.f8094s
                z3.M r13 = r0.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r0.f8799c
                if (r2 != 0) goto L31
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L2f
                goto L31
            L2f:
                r2 = 0
                goto L32
            L31:
                r2 = r3
            L32:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r0.f8793D
                long r8 = r0.f8794E
                r4 = r3
                z3.D r3 = r0.f8797a
                r10 = r4
                int r4 = r0.f8798b
                r33 = r6
                z3.F$d r6 = r0.f8800d
                z3.F$d r7 = r0.f8801e
                r35 = r8
                int r8 = r0.f8802f
                z3.E r9 = r0.f8803g
                r11 = r10
                int r10 = r0.f8804h
                r12 = r11
                boolean r11 = r0.f8805i
                r14 = r12
                z3.W r12 = r0.l
                r15 = r14
                int r14 = r0.f8807k
                r16 = r15
                z3.y r15 = r0.f8808m
                r39 = r2
                float r2 = r0.f8809n
                r17 = r2
                float r2 = r0.f8810o
                r18 = r2
                z3.f r2 = r0.f8812q
                r19 = r2
                int r2 = r0.f8811p
                r20 = r2
                B3.c r2 = r0.f8813r
                r21 = r2
                z3.o r2 = r0.f8814s
                r22 = r2
                int r2 = r0.f8815t
                r23 = r2
                boolean r2 = r0.f8816u
                r24 = r2
                boolean r2 = r0.f8817v
                r25 = r2
                int r2 = r0.w
                r26 = r2
                int r2 = r0.f8820z
                r27 = r2
                int r2 = r0.f8790A
                r28 = r2
                boolean r2 = r0.f8819y
                r29 = r2
                z3.y r2 = r0.f8791B
                r31 = r2
                r30 = r3
                long r2 = r0.f8792C
                r37 = r2
                z3.Q r2 = r0.f8795F
                z3.P r0 = r0.f8796G
                r3 = r30
                r30 = r31
                r31 = r37
                r38 = r0
                r37 = r2
                r0 = r16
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
                r2 = r39
                r28 = r40
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r1.f8094s = r2
                J4.G2$c r2 = r1.f8079c
                r2.a(r0, r0)
                J4.a3 r0 = r1.f8084h     // Catch: android.os.RemoteException -> Le4
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Le4
                r0.t()     // Catch: android.os.RemoteException -> Le4
                J4.a3 r0 = r0.f8417e     // Catch: android.os.RemoteException -> Le4
                J4.G2 r2 = r0.f8389f     // Catch: android.os.RemoteException -> Le4
                J4.n4 r2 = r2.f8095t     // Catch: android.os.RemoteException -> Le4
                r0.N(r2)     // Catch: android.os.RemoteException -> Le4
                goto Lea
            Le4:
                r0 = move-exception
                java.lang.String r2 = "Exception in using media1 API"
                C3.C1005x.e(r2, r0)
            Lea:
                r1.A()
                return
        }

        @Override // z3.F.c
        public final void onMaxSeekToPreviousPositionChanged(long r40) {
                r39 = this;
                J4.G2 r0 = r39.i()
                if (r0 != 0) goto L7
                goto L16
            L7:
                r0.B()
                r1 = r39
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L17
            L16:
                return
            L17:
                J4.m4 r1 = r0.f8094s
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L31
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L2f
                goto L31
            L2f:
                r2 = 0
                goto L32
            L31:
                r2 = r3
            L32:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r1.f8792C
                long r8 = r1.f8793D
                r4 = r3
                z3.D r3 = r1.f8797a
                r10 = r4
                int r4 = r1.f8798b
                r31 = r6
                z3.F$d r6 = r1.f8800d
                z3.F$d r7 = r1.f8801e
                r33 = r8
                int r8 = r1.f8802f
                z3.E r9 = r1.f8803g
                r11 = r10
                int r10 = r1.f8804h
                r12 = r11
                boolean r11 = r1.f8805i
                r14 = r12
                z3.W r12 = r1.l
                r15 = r14
                int r14 = r1.f8807k
                r16 = r15
                z3.y r15 = r1.f8808m
                r39 = r2
                float r2 = r1.f8809n
                r17 = r2
                float r2 = r1.f8810o
                r18 = r2
                z3.f r2 = r1.f8812q
                r19 = r2
                int r2 = r1.f8811p
                r20 = r2
                B3.c r2 = r1.f8813r
                r21 = r2
                z3.o r2 = r1.f8814s
                r22 = r2
                int r2 = r1.f8815t
                r23 = r2
                boolean r2 = r1.f8816u
                r24 = r2
                boolean r2 = r1.f8817v
                r25 = r2
                int r2 = r1.w
                r26 = r2
                int r2 = r1.f8820z
                r27 = r2
                int r2 = r1.f8790A
                r28 = r2
                boolean r2 = r1.f8818x
                r29 = r2
                boolean r2 = r1.f8819y
                r30 = r2
                z3.y r2 = r1.f8791B
                r35 = r2
                z3.Q r2 = r1.f8795F
                z3.P r1 = r1.f8796G
                r38 = r1
                r37 = r2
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
                r28 = r29
                r29 = r30
                r30 = r35
                r2 = r39
                r35 = r40
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r0 = r0.f8079c
                r0.a(r1, r1)
                return
        }

        @Override // z3.F.c
        public final void onMediaItemTransition(p509z3.C7059w r40, int r41) {
                r39 = this;
                J4.G2 r0 = r39.i()
                if (r0 != 0) goto L8
                goto Lc7
            L8:
                r0.B()
                r1 = r39
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L19
                goto Lc7
            L19:
                J4.m4 r1 = r0.f8094s
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L33
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L31
                goto L33
            L31:
                r2 = 0
                goto L34
            L33:
                r2 = r3
            L34:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r1.f8793D
                long r8 = r1.f8794E
                r4 = r3
                z3.D r3 = r1.f8797a
                r33 = r6
                z3.F$d r6 = r1.f8800d
                z3.F$d r7 = r1.f8801e
                r35 = r8
                int r8 = r1.f8802f
                z3.E r9 = r1.f8803g
                int r10 = r1.f8804h
                boolean r11 = r1.f8805i
                z3.W r12 = r1.l
                int r14 = r1.f8807k
                z3.y r15 = r1.f8808m
                float r4 = r1.f8809n
                r16 = r2
                float r2 = r1.f8810o
                r17 = r2
                z3.f r2 = r1.f8812q
                r18 = r2
                int r2 = r1.f8811p
                r19 = r2
                B3.c r2 = r1.f8813r
                r20 = r2
                z3.o r2 = r1.f8814s
                r21 = r2
                int r2 = r1.f8815t
                r22 = r2
                boolean r2 = r1.f8816u
                r23 = r2
                boolean r2 = r1.f8817v
                r24 = r2
                int r2 = r1.w
                r25 = r2
                int r2 = r1.f8820z
                r26 = r2
                int r2 = r1.f8790A
                r27 = r2
                boolean r2 = r1.f8818x
                r28 = r2
                boolean r2 = r1.f8819y
                r29 = r2
                z3.y r2 = r1.f8791B
                r31 = r2
                r30 = r3
                long r2 = r1.f8792C
                r37 = r2
                z3.Q r2 = r1.f8795F
                z3.P r1 = r1.f8796G
                r3 = r30
                r30 = r31
                r31 = r37
                r38 = r1
                r37 = r2
                r2 = r16
                r1 = 1
                r16 = r4
                r4 = r41
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r2.a(r1, r1)
                J4.a3 r0 = r0.f8084h     // Catch: android.os.RemoteException -> Lc1
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Lc1
                r1 = r40
                r0.m(r1)     // Catch: android.os.RemoteException -> Lc1
                return
            Lc1:
                r0 = move-exception
                java.lang.String r1 = "Exception in using media1 API"
                C3.C1005x.e(r1, r0)
            Lc7:
                return
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y r42) {
                r41 = this;
                J4.G2 r0 = r41.i()
                if (r0 != 0) goto L8
                goto Le7
            L8:
                r0.B()
                r1 = r41
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L19
                goto Le7
            L19:
                J4.m4 r1 = r0.f8094s
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L33
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L31
                goto L33
            L31:
                r2 = 0
                goto L34
            L33:
                r2 = r3
            L34:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r1.f8793D
                long r8 = r1.f8794E
                r4 = r3
                z3.D r3 = r1.f8797a
                r10 = r4
                int r4 = r1.f8798b
                r33 = r6
                z3.F$d r6 = r1.f8800d
                z3.F$d r7 = r1.f8801e
                r35 = r8
                int r8 = r1.f8802f
                z3.E r9 = r1.f8803g
                r11 = r10
                int r10 = r1.f8804h
                r12 = r11
                boolean r11 = r1.f8805i
                r14 = r12
                z3.W r12 = r1.l
                r15 = r14
                int r14 = r1.f8807k
                r16 = r15
                z3.y r15 = r1.f8808m
                r41 = r2
                float r2 = r1.f8809n
                r17 = r2
                float r2 = r1.f8810o
                r18 = r2
                z3.f r2 = r1.f8812q
                r19 = r2
                int r2 = r1.f8811p
                r20 = r2
                B3.c r2 = r1.f8813r
                r21 = r2
                z3.o r2 = r1.f8814s
                r22 = r2
                int r2 = r1.f8815t
                r23 = r2
                boolean r2 = r1.f8816u
                r24 = r2
                boolean r2 = r1.f8817v
                r25 = r2
                int r2 = r1.w
                r26 = r2
                int r2 = r1.f8820z
                r27 = r2
                int r2 = r1.f8790A
                r28 = r2
                boolean r2 = r1.f8818x
                r29 = r2
                boolean r2 = r1.f8819y
                r31 = r2
                r30 = r3
                long r2 = r1.f8792C
                r37 = r2
                z3.Q r2 = r1.f8795F
                z3.P r1 = r1.f8796G
                r39 = r37
                r38 = r1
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
                r28 = r29
                r29 = r31
                r31 = r39
                r37 = r2
                r3 = r30
                r2 = r41
                r30 = r42
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r2.a(r1, r1)
                J4.a3 r0 = r0.f8084h     // Catch: android.os.RemoteException -> Le1
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Le1
                r0.n()     // Catch: android.os.RemoteException -> Le1
                return
            Le1:
                r0 = move-exception
                java.lang.String r1 = "Exception in using media1 API"
                C3.C1005x.e(r1, r0)
            Le7:
                return
        }

        @Override // z3.F.c
        public final void onPlayWhenReadyChanged(boolean r3, int r4) {
                r2 = this;
                J4.G2 r0 = r2.i()
                if (r0 != 0) goto L7
                goto L3c
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r2 = r2.f8110b
                java.lang.Object r2 = r2.get()
                J4.n4 r2 = (J4.n4) r2
                if (r2 != 0) goto L15
                goto L3c
            L15:
                J4.m4 r2 = r0.f8094s
                int r1 = r2.f8820z
                J4.m4 r2 = r2.d(r4, r1, r3)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r3 = 1
                r2.a(r3, r3)
                J4.a3 r2 = r0.f8084h     // Catch: android.os.RemoteException -> L36
                J4.a3$d r2 = r2.f8391h     // Catch: android.os.RemoteException -> L36
                r2.t()     // Catch: android.os.RemoteException -> L36
                J4.a3 r2 = r2.f8417e     // Catch: android.os.RemoteException -> L36
                J4.G2 r3 = r2.f8389f     // Catch: android.os.RemoteException -> L36
                J4.n4 r3 = r3.f8095t     // Catch: android.os.RemoteException -> L36
                r2.N(r3)     // Catch: android.os.RemoteException -> L36
                return
            L36:
                r2 = move-exception
                java.lang.String r3 = "Exception in using media1 API"
                C3.C1005x.e(r3, r2)
            L3c:
                return
        }

        @Override // z3.F.c
        public final void onPlaybackParametersChanged(p509z3.E r2) {
                r1 = this;
                J4.G2 r0 = r1.i()
                if (r0 != 0) goto L7
                goto L3a
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L15
                goto L3a
            L15:
                J4.m4 r1 = r0.f8094s
                J4.m4 r1 = r1.e(r2)
                r0.f8094s = r1
                J4.G2$c r1 = r0.f8079c
                r2 = 1
                r1.a(r2, r2)
                J4.a3 r1 = r0.f8084h     // Catch: android.os.RemoteException -> L34
                J4.a3$d r1 = r1.f8391h     // Catch: android.os.RemoteException -> L34
                r1.t()     // Catch: android.os.RemoteException -> L34
                J4.a3 r1 = r1.f8417e     // Catch: android.os.RemoteException -> L34
                J4.G2 r2 = r1.f8389f     // Catch: android.os.RemoteException -> L34
                J4.n4 r2 = r2.f8095t     // Catch: android.os.RemoteException -> L34
                r1.N(r2)     // Catch: android.os.RemoteException -> L34
                return
            L34:
                r1 = move-exception
                java.lang.String r2 = "Exception in using media1 API"
                C3.C1005x.e(r2, r1)
            L3a:
                return
        }

        @Override // z3.F.c
        public final void onPlaybackStateChanged(int r4) {
                r3 = this;
                J4.G2 r0 = r3.i()
                if (r0 != 0) goto L7
                goto L41
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r3 = r3.f8110b
                java.lang.Object r3 = r3.get()
                J4.n4 r3 = (J4.n4) r3
                if (r3 != 0) goto L15
                goto L41
            L15:
                J4.m4 r1 = r0.f8094s
                z3.D r2 = r3.a()
                J4.m4 r4 = r1.f(r4, r2)
                r0.f8094s = r4
                J4.G2$c r4 = r0.f8079c
                r1 = 1
                r4.a(r1, r1)
                J4.a3 r4 = r0.f8084h     // Catch: android.os.RemoteException -> L3b
                J4.a3$d r4 = r4.f8391h     // Catch: android.os.RemoteException -> L3b
                r3.a()     // Catch: android.os.RemoteException -> L3b
                r4.t()     // Catch: android.os.RemoteException -> L3b
                J4.a3 r3 = r4.f8417e     // Catch: android.os.RemoteException -> L3b
                J4.G2 r4 = r3.f8389f     // Catch: android.os.RemoteException -> L3b
                J4.n4 r4 = r4.f8095t     // Catch: android.os.RemoteException -> L3b
                r3.N(r4)     // Catch: android.os.RemoteException -> L3b
                return
            L3b:
                r3 = move-exception
                java.lang.String r4 = "Exception in using media1 API"
                C3.C1005x.e(r4, r3)
            L41:
                return
        }

        @Override // z3.F.c
        public final void onPlaybackSuppressionReasonChanged(int r4) {
                r3 = this;
                J4.G2 r0 = r3.i()
                if (r0 != 0) goto L7
                goto L3e
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r3 = r3.f8110b
                java.lang.Object r3 = r3.get()
                J4.n4 r3 = (J4.n4) r3
                if (r3 != 0) goto L15
                goto L3e
            L15:
                J4.m4 r3 = r0.f8094s
                boolean r1 = r3.f8817v
                int r2 = r3.w
                J4.m4 r3 = r3.d(r2, r4, r1)
                r0.f8094s = r3
                J4.G2$c r3 = r0.f8079c
                r4 = 1
                r3.a(r4, r4)
                J4.a3 r3 = r0.f8084h     // Catch: android.os.RemoteException -> L38
                J4.a3$d r3 = r3.f8391h     // Catch: android.os.RemoteException -> L38
                r3.t()     // Catch: android.os.RemoteException -> L38
                J4.a3 r3 = r3.f8417e     // Catch: android.os.RemoteException -> L38
                J4.G2 r4 = r3.f8389f     // Catch: android.os.RemoteException -> L38
                J4.n4 r4 = r4.f8095t     // Catch: android.os.RemoteException -> L38
                r3.N(r4)     // Catch: android.os.RemoteException -> L38
                return
            L38:
                r3 = move-exception
                java.lang.String r4 = "Exception in using media1 API"
                C3.C1005x.e(r4, r3)
            L3e:
                return
        }

        @Override // z3.F.c
        public final void onPlayerError(p509z3.D r42) {
                r41 = this;
                J4.G2 r0 = r41.i()
                if (r0 != 0) goto L8
                goto Lcc
            L8:
                r0.B()
                r1 = r41
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L19
                goto Lcc
            L19:
                J4.m4 r1 = r0.f8094s
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L32
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L30
                goto L32
            L30:
                r2 = 0
                goto L33
            L32:
                r2 = 1
            L33:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r1.f8793D
                long r8 = r1.f8794E
                int r4 = r1.f8798b
                r33 = r6
                z3.F$d r6 = r1.f8800d
                z3.F$d r7 = r1.f8801e
                r35 = r8
                int r8 = r1.f8802f
                z3.E r9 = r1.f8803g
                int r10 = r1.f8804h
                boolean r11 = r1.f8805i
                z3.W r12 = r1.l
                int r14 = r1.f8807k
                z3.y r15 = r1.f8808m
                float r3 = r1.f8809n
                r16 = r2
                float r2 = r1.f8810o
                r17 = r2
                z3.f r2 = r1.f8812q
                r18 = r2
                int r2 = r1.f8811p
                r19 = r2
                B3.c r2 = r1.f8813r
                r20 = r2
                z3.o r2 = r1.f8814s
                r21 = r2
                int r2 = r1.f8815t
                r22 = r2
                boolean r2 = r1.f8816u
                r23 = r2
                boolean r2 = r1.f8817v
                r24 = r2
                int r2 = r1.w
                r25 = r2
                int r2 = r1.f8820z
                r26 = r2
                int r2 = r1.f8790A
                r27 = r2
                boolean r2 = r1.f8818x
                r28 = r2
                boolean r2 = r1.f8819y
                r29 = r2
                z3.y r2 = r1.f8791B
                r31 = r2
                r30 = r3
                long r2 = r1.f8792C
                r37 = r2
                z3.Q r2 = r1.f8795F
                z3.P r1 = r1.f8796G
                r39 = r37
                r37 = r2
                r2 = r16
                r16 = r30
                r30 = r31
                r31 = r39
                r3 = r42
                r38 = r1
                r1 = 1
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r2.a(r1, r1)
                J4.a3 r0 = r0.f8084h     // Catch: android.os.RemoteException -> Lc6
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Lc6
                r0.t()     // Catch: android.os.RemoteException -> Lc6
                J4.a3 r0 = r0.f8417e     // Catch: android.os.RemoteException -> Lc6
                J4.G2 r1 = r0.f8389f     // Catch: android.os.RemoteException -> Lc6
                J4.n4 r1 = r1.f8095t     // Catch: android.os.RemoteException -> Lc6
                r0.N(r1)     // Catch: android.os.RemoteException -> Lc6
                return
            Lc6:
                r0 = move-exception
                java.lang.String r1 = "Exception in using media1 API"
                C3.C1005x.e(r1, r0)
            Lcc:
                return
        }

        @Override // z3.F.c
        public final void onPlaylistMetadataChanged(p509z3.y r3) {
                r2 = this;
                J4.G2 r2 = r2.i()
                if (r2 != 0) goto L7
                goto L26
            L7:
                r2.B()
                J4.m4 r0 = r2.f8094s
                J4.m4 r0 = r0.g(r3)
                r2.f8094s = r0
                J4.G2$c r0 = r2.f8079c
                r1 = 1
                r0.a(r1, r1)
                J4.a3 r2 = r2.f8084h     // Catch: android.os.RemoteException -> L20
                J4.a3$d r2 = r2.f8391h     // Catch: android.os.RemoteException -> L20
                r2.p(r3)     // Catch: android.os.RemoteException -> L20
                return
            L20:
                r2 = move-exception
                java.lang.String r3 = "Exception in using media1 API"
                C3.C1005x.e(r3, r2)
            L26:
                return
        }

        @Override // z3.F.c
        public final void onPositionDiscontinuity(z3.F.d r2, z3.F.d r3, int r4) {
                r1 = this;
                J4.G2 r0 = r1.i()
                if (r0 != 0) goto L7
                goto L3a
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L15
                goto L3a
            L15:
                J4.m4 r1 = r0.f8094s
                J4.m4 r1 = r1.h(r2, r3, r4)
                r0.f8094s = r1
                J4.G2$c r1 = r0.f8079c
                r2 = 1
                r1.a(r2, r2)
                J4.a3 r1 = r0.f8084h     // Catch: android.os.RemoteException -> L34
                J4.a3$d r1 = r1.f8391h     // Catch: android.os.RemoteException -> L34
                r1.t()     // Catch: android.os.RemoteException -> L34
                J4.a3 r1 = r1.f8417e     // Catch: android.os.RemoteException -> L34
                J4.G2 r2 = r1.f8389f     // Catch: android.os.RemoteException -> L34
                J4.n4 r2 = r2.f8095t     // Catch: android.os.RemoteException -> L34
                r1.N(r2)     // Catch: android.os.RemoteException -> L34
                return
            L34:
                r1 = move-exception
                java.lang.String r2 = "Exception in using media1 API"
                C3.C1005x.e(r2, r1)
            L3a:
                return
        }

        @Override // z3.F.c
        public final void onRenderedFirstFrame() {
                r5 = this;
                J4.G2 r5 = r5.i()
                if (r5 != 0) goto L7
                goto L2d
            L7:
                r5.B()
                J4.i4 r0 = r5.f8083g
                J4.k<android.os.IBinder> r0 = r0.f8626h
                Uf.E r1 = r0.f()
                r2 = 0
            L13:
                int r3 = r1.size()
                if (r2 >= r3) goto L2d
                java.lang.Object r3 = r1.get(r2)
                J4.q2$e r3 = (J4.C1452q2.e) r3
                r0.h(r3)
                G8.m r4 = new G8.m
                r4.<init>()
                r5.f(r3, r4)
                int r2 = r2 + 1
                goto L13
            L2d:
                return
        }

        @Override // z3.F.c
        public final void onRepeatModeChanged(int r3) {
                r2 = this;
                J4.G2 r0 = r2.i()
                if (r0 != 0) goto L7
                goto L31
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r2 = r2.f8110b
                java.lang.Object r2 = r2.get()
                J4.n4 r2 = (J4.n4) r2
                if (r2 != 0) goto L15
                goto L31
            L15:
                J4.m4 r2 = r0.f8094s
                J4.m4 r2 = r2.i(r3)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r1 = 1
                r2.a(r1, r1)
                J4.a3 r2 = r0.f8084h     // Catch: android.os.RemoteException -> L2b
                J4.a3$d r2 = r2.f8391h     // Catch: android.os.RemoteException -> L2b
                r2.q(r3)     // Catch: android.os.RemoteException -> L2b
                return
            L2b:
                r2 = move-exception
                java.lang.String r3 = "Exception in using media1 API"
                C3.C1005x.e(r3, r2)
            L31:
                return
        }

        @Override // z3.F.c
        public final void onSeekBackIncrementChanged(long r40) {
                r39 = this;
                J4.G2 r0 = r39.i()
                if (r0 != 0) goto L8
                goto Le1
            L8:
                r0.B()
                r1 = r39
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L19
                goto Le1
            L19:
                J4.m4 r1 = r0.f8094s
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L33
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L31
                goto L33
            L31:
                r2 = 0
                goto L34
            L33:
                r2 = r3
            L34:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r1.f8793D
                long r8 = r1.f8794E
                r4 = r3
                z3.D r3 = r1.f8797a
                r10 = r4
                int r4 = r1.f8798b
                r33 = r6
                z3.F$d r6 = r1.f8800d
                z3.F$d r7 = r1.f8801e
                r35 = r8
                int r8 = r1.f8802f
                z3.E r9 = r1.f8803g
                r11 = r10
                int r10 = r1.f8804h
                r12 = r11
                boolean r11 = r1.f8805i
                r14 = r12
                z3.W r12 = r1.l
                r15 = r14
                int r14 = r1.f8807k
                r16 = r15
                z3.y r15 = r1.f8808m
                r39 = r2
                float r2 = r1.f8809n
                r17 = r2
                float r2 = r1.f8810o
                r18 = r2
                z3.f r2 = r1.f8812q
                r19 = r2
                int r2 = r1.f8811p
                r20 = r2
                B3.c r2 = r1.f8813r
                r21 = r2
                z3.o r2 = r1.f8814s
                r22 = r2
                int r2 = r1.f8815t
                r23 = r2
                boolean r2 = r1.f8816u
                r24 = r2
                boolean r2 = r1.f8817v
                r25 = r2
                int r2 = r1.w
                r26 = r2
                int r2 = r1.f8820z
                r27 = r2
                int r2 = r1.f8790A
                r28 = r2
                boolean r2 = r1.f8818x
                r29 = r2
                boolean r2 = r1.f8819y
                r30 = r2
                z3.y r2 = r1.f8791B
                r31 = r2
                z3.Q r2 = r1.f8795F
                z3.P r1 = r1.f8796G
                r38 = r1
                r37 = r2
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
                r28 = r29
                r29 = r30
                r30 = r31
                r2 = r39
                r31 = r40
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r2.a(r1, r1)
                J4.a3 r0 = r0.f8084h     // Catch: android.os.RemoteException -> Ldb
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Ldb
                r0.getClass()     // Catch: android.os.RemoteException -> Ldb
                return
            Ldb:
                r0 = move-exception
                java.lang.String r1 = "Exception in using media1 API"
                C3.C1005x.e(r1, r0)
            Le1:
                return
        }

        @Override // z3.F.c
        public final void onSeekForwardIncrementChanged(long r40) {
                r39 = this;
                J4.G2 r0 = r39.i()
                if (r0 != 0) goto L8
                goto Le1
            L8:
                r0.B()
                r1 = r39
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L19
                goto Le1
            L19:
                J4.m4 r1 = r0.f8094s
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L33
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L31
                goto L33
            L31:
                r2 = 0
                goto L34
            L33:
                r2 = r3
            L34:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r1.f8792C
                long r8 = r1.f8794E
                r4 = r3
                z3.D r3 = r1.f8797a
                r10 = r4
                int r4 = r1.f8798b
                r31 = r6
                z3.F$d r6 = r1.f8800d
                z3.F$d r7 = r1.f8801e
                r35 = r8
                int r8 = r1.f8802f
                z3.E r9 = r1.f8803g
                r11 = r10
                int r10 = r1.f8804h
                r12 = r11
                boolean r11 = r1.f8805i
                r14 = r12
                z3.W r12 = r1.l
                r15 = r14
                int r14 = r1.f8807k
                r16 = r15
                z3.y r15 = r1.f8808m
                r39 = r2
                float r2 = r1.f8809n
                r17 = r2
                float r2 = r1.f8810o
                r18 = r2
                z3.f r2 = r1.f8812q
                r19 = r2
                int r2 = r1.f8811p
                r20 = r2
                B3.c r2 = r1.f8813r
                r21 = r2
                z3.o r2 = r1.f8814s
                r22 = r2
                int r2 = r1.f8815t
                r23 = r2
                boolean r2 = r1.f8816u
                r24 = r2
                boolean r2 = r1.f8817v
                r25 = r2
                int r2 = r1.w
                r26 = r2
                int r2 = r1.f8820z
                r27 = r2
                int r2 = r1.f8790A
                r28 = r2
                boolean r2 = r1.f8818x
                r29 = r2
                boolean r2 = r1.f8819y
                r30 = r2
                z3.y r2 = r1.f8791B
                r33 = r2
                z3.Q r2 = r1.f8795F
                z3.P r1 = r1.f8796G
                r38 = r1
                r37 = r2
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
                r28 = r29
                r29 = r30
                r30 = r33
                r2 = r39
                r33 = r40
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r2.a(r1, r1)
                J4.a3 r0 = r0.f8084h     // Catch: android.os.RemoteException -> Ldb
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Ldb
                r0.getClass()     // Catch: android.os.RemoteException -> Ldb
                return
            Ldb:
                r0 = move-exception
                java.lang.String r1 = "Exception in using media1 API"
                C3.C1005x.e(r1, r0)
            Le1:
                return
        }

        @Override // z3.F.c
        public final void onShuffleModeEnabledChanged(boolean r3) {
                r2 = this;
                J4.G2 r0 = r2.i()
                if (r0 != 0) goto L7
                goto L31
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r2 = r2.f8110b
                java.lang.Object r2 = r2.get()
                J4.n4 r2 = (J4.n4) r2
                if (r2 != 0) goto L15
                goto L31
            L15:
                J4.m4 r2 = r0.f8094s
                J4.m4 r2 = r2.k(r3)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r1 = 1
                r2.a(r1, r1)
                J4.a3 r2 = r0.f8084h     // Catch: android.os.RemoteException -> L2b
                J4.a3$d r2 = r2.f8391h     // Catch: android.os.RemoteException -> L2b
                r2.r(r3)     // Catch: android.os.RemoteException -> L2b
                return
            L2b:
                r2 = move-exception
                java.lang.String r3 = "Exception in using media1 API"
                C3.C1005x.e(r3, r2)
            L31:
                return
        }

        @Override // z3.F.c
        public final void onSurfaceSizeChanged(int r2, int r3) {
                r1 = this;
                J4.G2 r0 = r1.i()
                if (r0 != 0) goto L7
                goto L14
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L15
            L14:
                return
            L15:
                J4.J2 r1 = new J4.J2
                r1.<init>(r2, r3)
                r0.g(r1)
                return
        }

        @Override // z3.F.c
        public final void onTimelineChanged(p509z3.M r3, int r4) {
                r2 = this;
                J4.G2 r0 = r2.i()
                if (r0 != 0) goto L7
                goto L36
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r2 = r2.f8110b
                java.lang.Object r2 = r2.get()
                J4.n4 r2 = (J4.n4) r2
                if (r2 != 0) goto L15
                goto L36
            L15:
                J4.m4 r1 = r0.f8094s
                J4.u4 r2 = r2.g()
                J4.m4 r2 = r1.n(r3, r2, r4)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r4 = 0
                r1 = 1
                r2.a(r4, r1)
                J4.a3 r2 = r0.f8084h     // Catch: android.os.RemoteException -> L30
                J4.a3$d r2 = r2.f8391h     // Catch: android.os.RemoteException -> L30
                r2.s(r3)     // Catch: android.os.RemoteException -> L30
                return
            L30:
                r2 = move-exception
                java.lang.String r3 = "Exception in using media1 API"
                C3.C1005x.e(r3, r2)
            L36:
                return
        }

        @Override // z3.F.c
        public final void onTrackSelectionParametersChanged(p509z3.P r2) {
                r1 = this;
                J4.G2 r0 = r1.i()
                if (r0 != 0) goto L7
                goto L14
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r1 = r1.f8110b
                java.lang.Object r1 = r1.get()
                J4.n4 r1 = (J4.n4) r1
                if (r1 != 0) goto L15
            L14:
                return
            L15:
                J4.m4 r1 = r0.f8094s
                J4.m4 r1 = r1.o(r2)
                r0.f8094s = r1
                J4.G2$c r1 = r0.f8079c
                r2 = 1
                r1.a(r2, r2)
                J3.q r1 = new J3.q
                r1.<init>()
                r0.g(r1)
                return
        }

        @Override // z3.F.c
        public final void onTracksChanged(p509z3.Q r3) {
                r2 = this;
                J4.G2 r0 = r2.i()
                if (r0 != 0) goto L7
                goto L14
            L7:
                r0.B()
                java.lang.ref.WeakReference<J4.n4> r2 = r2.f8110b
                java.lang.Object r2 = r2.get()
                J4.n4 r2 = (J4.n4) r2
                if (r2 != 0) goto L15
            L14:
                return
            L15:
                J4.m4 r2 = r0.f8094s
                J4.m4 r2 = r2.b(r3)
                r0.f8094s = r2
                r2 = 0
                J4.G2$c r3 = r0.f8079c
                r1 = 1
                r3.a(r1, r2)
                J3.r r2 = new J3.r
                r2.<init>()
                r0.g(r2)
                return
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W r40) {
                r39 = this;
                J4.G2 r0 = r39.i()
                if (r0 != 0) goto L8
                goto Lba
            L8:
                r0.B()
                J4.m4 r1 = r0.f8094s
                z3.M r13 = r1.f8806j
                boolean r2 = r13.p()
                r3 = 1
                J4.u4 r5 = r1.f8799c
                if (r2 != 0) goto L25
                z3.F$d r2 = r5.f9050a
                int r2 = r2.f86470b
                int r4 = r13.o()
                if (r2 >= r4) goto L23
                goto L25
            L23:
                r2 = 0
                goto L26
            L25:
                r2 = r3
            L26:
                F3.m.y(r2)
                J4.m4 r2 = new J4.m4
                long r6 = r1.f8793D
                long r8 = r1.f8794E
                r4 = r3
                z3.D r3 = r1.f8797a
                r10 = r4
                int r4 = r1.f8798b
                r33 = r6
                z3.F$d r6 = r1.f8800d
                z3.F$d r7 = r1.f8801e
                r35 = r8
                int r8 = r1.f8802f
                z3.E r9 = r1.f8803g
                r11 = r10
                int r10 = r1.f8804h
                r12 = r11
                boolean r11 = r1.f8805i
                int r14 = r1.f8807k
                z3.y r15 = r1.f8808m
                float r12 = r1.f8809n
                r16 = r2
                float r2 = r1.f8810o
                r17 = r2
                z3.f r2 = r1.f8812q
                r18 = r2
                int r2 = r1.f8811p
                r19 = r2
                B3.c r2 = r1.f8813r
                r20 = r2
                z3.o r2 = r1.f8814s
                r21 = r2
                int r2 = r1.f8815t
                r22 = r2
                boolean r2 = r1.f8816u
                r23 = r2
                boolean r2 = r1.f8817v
                r24 = r2
                int r2 = r1.w
                r25 = r2
                int r2 = r1.f8820z
                r26 = r2
                int r2 = r1.f8790A
                r27 = r2
                boolean r2 = r1.f8818x
                r28 = r2
                boolean r2 = r1.f8819y
                r29 = r2
                z3.y r2 = r1.f8791B
                r31 = r2
                r30 = r3
                long r2 = r1.f8792C
                r37 = r2
                z3.Q r2 = r1.f8795F
                z3.P r1 = r1.f8796G
                r3 = r30
                r30 = r31
                r31 = r37
                r38 = r1
                r37 = r2
                r2 = r16
                r1 = 1
                r16 = r12
                r12 = r40
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r38)
                r0.f8094s = r2
                J4.G2$c r2 = r0.f8079c
                r2.a(r1, r1)
                J4.a3 r0 = r0.f8084h     // Catch: android.os.RemoteException -> Lb4
                J4.a3$d r0 = r0.f8391h     // Catch: android.os.RemoteException -> Lb4
                r0.getClass()     // Catch: android.os.RemoteException -> Lb4
                return
            Lb4:
                r0 = move-exception
                java.lang.String r1 = "Exception in using media1 API"
                C3.C1005x.e(r1, r0)
            Lba:
                return
        }

        @Override // z3.F.c
        public final void onVolumeChanged(float r2) {
                r1 = this;
                J4.G2 r1 = r1.i()
                if (r1 != 0) goto L7
                goto L26
            L7:
                r1.B()
                J4.m4 r0 = r1.f8094s
                J4.m4 r2 = r0.p(r2)
                r1.f8094s = r2
                J4.G2$c r2 = r1.f8079c
                r0 = 1
                r2.a(r0, r0)
                J4.a3 r1 = r1.f8084h     // Catch: android.os.RemoteException -> L20
                J4.a3$d r1 = r1.f8391h     // Catch: android.os.RemoteException -> L20
                r1.getClass()     // Catch: android.os.RemoteException -> L20
                return
            L20:
                r1 = move-exception
                java.lang.String r2 = "Exception in using media1 API"
                C3.C1005x.e(r2, r1)
            L26:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        void c(J4.C1452q2.d r1, int r2) throws android.os.RemoteException;
    }

    static {
            J4.v4 r0 = new J4.v4
            r1 = 1
            r0.<init>(r1)
            J4.G2.f8071E = r0
            J4.D2 r0 = new J4.D2
            r0.<init>()
            Tf.r r0 = Tf.s.a(r0)
            J4.G2.f8072F = r0
            return
    }

    public G2(J4.C1452q2 r13, android.content.Context r14, java.lang.String r15, p509z3.F r16, android.app.PendingIntent r17, Uf.l0 r18, Uf.l0 r19, Uf.l0 r20, J4.C1452q2.b r21, android.os.Bundle r22, android.os.Bundle r23, C3.InterfaceC0989g r24, boolean r25, boolean r26) {
            r12 = this;
            r12.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r12.f8077a = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Init "
            r0.<init>(r1)
            int r1 = java.lang.System.identityHashCode(r12)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " [AndroidXMedia3/1.10.1] ["
            r0.append(r1)
            java.lang.String r1 = C3.d0.f1724e
            r0.append(r1)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.f(r0)
            r12.f8087k = r13
            r12.f8082f = r14
            r12.f8085i = r15
            r0 = r17
            r12.f8096u = r0
            r6 = r18
            r12.f8074B = r6
            r7 = r19
            r12.f8075C = r7
            r0 = r20
            r12.f8093r = r0
            r0 = r21
            r12.f8081e = r0
            r10 = r23
            r12.f8076D = r10
            r0 = r24
            r12.f8088m = r0
            r5 = r25
            r12.f8091p = r5
            r0 = r26
            r12.f8092q = r0
            J4.i4 r11 = new J4.i4
            r11.<init>(r12)
            r12.f8083g = r11
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r12.f8090o = r0
            android.os.Looper r0 = r16.getApplicationLooper()
            android.os.Handler r3 = new android.os.Handler
            r3.<init>(r0)
            r12.l = r3
            J4.m4 r1 = J4.m4.f8755H
            r12.f8094s = r1
            J4.G2$c r1 = new J4.G2$c
            r1.<init>(r12, r0)
            r12.f8079c = r1
            J4.G2$b r1 = new J4.G2$b
            r1.<init>(r12, r0)
            r12.f8080d = r1
            android.net.Uri r2 = d(r15)
            r12.f8078b = r2
            z3.F$a r9 = J4.C1452q2.c.f8952g
            boolean r13 = r13 instanceof J4.A1.b
            if (r13 == 0) goto L9b
            J4.s4 r13 = J4.C1452q2.c.f8951f
        L99:
            r8 = r13
            goto L9e
        L9b:
            J4.s4 r13 = J4.C1452q2.c.f8950e
            goto L99
        L9e:
            J4.q2$c r13 = new J4.q2$c
            J4.a3 r0 = new J4.a3
            r1 = r12
            r4 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r15 = r3
            r12.f8084h = r0
            K4.A r0 = r0.l
            K4.A$f r0 = r0.f10471a
            K4.A$h r0 = r0.f10481c
            android.media.session.MediaSession$Token r7 = r0.f10495b
            J4.w4 r0 = new J4.w4
            int r1 = android.os.Process.myUid()
            java.lang.String r4 = r14.getPackageName()
            r2 = 1010001300(0x3c336594, float:0.010949511)
            r3 = 9
            r6 = r22
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r12.f8086j = r0
            J4.n4 r14 = new J4.n4
            r0 = r16
            r14.<init>(r0)
            r12.f8095t = r14
            C3.B r0 = new C3.B
            r1 = 1
            r0.<init>(r12, r1, r14)
            C3.d0.S(r15, r0)
            r0 = 3000(0xbb8, double:1.482E-320)
            r12.f8100z = r0
            J4.B2 r14 = new J4.B2
            r0 = 0
            r14.<init>(r12, r0)
            r12.f8089n = r14
            J4.C2 r14 = new J4.C2
            r14.<init>(r12, r0)
            C3.d0.S(r15, r14)
            return
    }

    public static void a(J4.G2 r8) {
            java.lang.Object r1 = r8.f8077a
            monitor-enter(r1)
            boolean r0 = r8.f8099y     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto Lc
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r0 = move-exception
            r8 = r0
            goto L6b
        Lc:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            J4.n4 r0 = r8.f8095t
            J4.u4 r3 = r0.g()
            J4.G2$c r0 = r8.f8079c
            r1 = 1
            boolean r0 = r0.hasMessages(r1)
            if (r0 != 0) goto L67
            J4.m4 r0 = r8.f8094s
            J4.u4 r0 = r0.f8799c
            boolean r0 = J4.k4.a(r3, r0)
            if (r0 == 0) goto L67
            J4.i4 r0 = r8.f8083g
            J4.k<android.os.IBinder> r0 = r0.f8626h
            Uf.E r1 = r0.f()
            r2 = 0
        L2f:
            int r4 = r1.size()
            if (r2 >= r4) goto L55
            java.lang.Object r4 = r1.get(r2)
            J4.q2$e r4 = (J4.C1452q2.e) r4
            r0.h(r4)
            r5 = 16
            boolean r5 = r0.l(r4, r5)
            r6 = 17
            boolean r6 = r0.l(r4, r6)
            J4.w2 r7 = new J4.w2
            r7.<init>(r3, r5, r6, r4)
            r8.f(r4, r7)
            int r2 = r2 + 1
            goto L2f
        L55:
            J4.a3 r0 = r8.f8084h     // Catch: android.os.RemoteException -> L61
            J4.a3$d r1 = r0.f8391h     // Catch: android.os.RemoteException -> L61
            r2 = 0
            r4 = 1
            r5 = 1
            r6 = 0
            r1.b(r2, r3, r4, r5, r6)     // Catch: android.os.RemoteException -> L61
            goto L67
        L61:
            r0 = move-exception
            java.lang.String r1 = "Exception in using media1 API"
            C3.C1005x.e(r1, r0)
        L67:
            r8.A()
            return
        L6b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r8
    }

    public static android.net.Uri d(java.lang.String r2) {
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            java.lang.String r1 = "androidx"
            android.net.Uri$Builder r0 = r0.scheme(r1)
            java.lang.String r1 = "media3.session"
            android.net.Uri$Builder r0 = r0.authority(r1)
            if (r2 != 0) goto L15
            java.lang.String r2 = ""
        L15:
            android.net.Uri$Builder r2 = r0.appendPath(r2)
            android.net.Uri r2 = r2.build()
            return r2
    }

    public static boolean q(J4.C1452q2.e r1) {
            if (r1 == 0) goto L12
            K4.B$b r1 = r1.f8957a
            K4.B$c r1 = r1.f10503a
            java.lang.String r1 = r1.f10504a
            java.lang.String r0 = "com.android.systemui"
            boolean r1 = java.util.Objects.equals(r1, r0)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final void A() {
            r6 = this;
            android.os.Handler r0 = r6.l
            J4.B2 r1 = r6.f8089n
            r0.removeCallbacks(r1)
            boolean r2 = r6.f8092q
            if (r2 == 0) goto L26
            long r2 = r6.f8100z
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto L26
            J4.n4 r4 = r6.f8095t
            boolean r4 = r4.isPlaying()
            if (r4 != 0) goto L23
            J4.n4 r6 = r6.f8095t
            boolean r6 = r6.isLoading()
            if (r6 == 0) goto L26
        L23:
            r0.postDelayed(r1, r2)
        L26:
            return
    }

    public final void B() {
            r1 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r1 = r1.l
            android.os.Looper r1 = r1.getLooper()
            if (r0 != r1) goto Ld
            return
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Player callback method is called from a wrong thread. See javadoc of MediaSession for details."
            r1.<init>(r0)
            throw r1
    }

    public final boolean b(android.view.KeyEvent r4, boolean r5, boolean r6) {
            r3 = this;
            J4.q2 r0 = r3.f8087k
            J4.G2 r0 = r0.f8937a
            J4.q2$e r0 = r0.i()
            if (r0 != 0) goto Lb
            goto L30
        Lb:
            int r4 = r4.getKeyCode()
            r1 = 85
            r2 = 79
            if (r4 == r1) goto L17
            if (r4 != r2) goto L1b
        L17:
            if (r5 == 0) goto L1b
            r4 = 87
        L1b:
            if (r4 == r2) goto L63
            r5 = 126(0x7e, float:1.77E-43)
            if (r4 == r5) goto L5c
            r5 = 127(0x7f, float:1.78E-43)
            if (r4 == r5) goto L55
            r5 = 272(0x110, float:3.81E-43)
            if (r4 == r5) goto L4e
            r5 = 273(0x111, float:3.83E-43)
            if (r4 == r5) goto L47
            switch(r4) {
                case 85: goto L63;
                case 86: goto L40;
                case 87: goto L4e;
                case 88: goto L47;
                case 89: goto L39;
                case 90: goto L32;
                default: goto L30;
            }
        L30:
            r3 = 0
            return r3
        L32:
            C3.c r4 = new C3.c
            r5 = 1
            r4.<init>(r3, r5, r0)
            goto L78
        L39:
            C3.d r4 = new C3.d
            r5 = 1
            r4.<init>(r3, r5, r0)
            goto L78
        L40:
            C3.e r4 = new C3.e
            r5 = 2
            r4.<init>(r3, r5, r0)
            goto L78
        L47:
            J4.u2 r4 = new J4.u2
            r5 = 0
            r4.<init>(r3, r5, r0)
            goto L78
        L4e:
            J4.w r4 = new J4.w
            r5 = 1
            r4.<init>(r3, r5, r0)
            goto L78
        L55:
            J4.v r4 = new J4.v
            r5 = 1
            r4.<init>(r3, r5, r0)
            goto L78
        L5c:
            J4.t2 r4 = new J4.t2
            r5 = 0
            r4.<init>(r3, r5, r0)
            goto L78
        L63:
            J4.n4 r4 = r3.f8095t
            boolean r4 = r4.getPlayWhenReady()
            if (r4 == 0) goto L72
            J4.E2 r4 = new J4.E2
            r5 = 0
            r4.<init>(r3, r5, r0)
            goto L78
        L72:
            J4.F2 r4 = new J4.F2
            r5 = 0
            r4.<init>(r3, r5, r0)
        L78:
            android.os.Handler r5 = r3.l
            J4.v2 r1 = new J4.v2
            r1.<init>(r3, r6, r0, r4)
            C3.d0.S(r5, r1)
            r3 = 1
            return r3
    }

    public J4.ServiceC1438n3 c(K4.A.h r2) {
            r1 = this;
            J4.n3 r0 = new J4.n3
            r0.<init>(r1)
            r0.l(r2)
            return r0
    }

    public final Zf.q<J4.v4> e(J4.C1452q2.e r5, J4.G2.e r6) {
            r4 = this;
            J4.i4 r0 = r4.f8083g
            r1 = -100
            J4.k<android.os.IBinder> r2 = r0.f8626h     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            J4.q4 r2 = r2.j(r5)     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            if (r2 == 0) goto L17
            J4.v4 r4 = J4.G2.f8071E     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            J4.q4$a r4 = r2.a(r4)     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            int r2 = r4.f8974h     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            goto L31
        L15:
            r4 = move-exception
            goto L39
        L17:
            boolean r4 = r4.n(r5)     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            if (r4 != 0) goto L27
            J4.v4 r4 = new J4.v4     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            r4.<init>(r1)     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            Zf.o r4 = Zf.m.j1(r4)     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            return r4
        L27:
            J4.v4 r4 = new J4.v4     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            r2 = 0
            r4.<init>(r2)     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            Zf.o r4 = Zf.m.j1(r4)     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
        L31:
            J4.q2$d r3 = r5.f8960d     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
            if (r3 == 0) goto L38
            r6.c(r3, r2)     // Catch: android.os.RemoteException -> L15 android.os.DeadObjectException -> L55
        L38:
            return r4
        L39:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Exception in "
            r6.<init>(r0)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            C3.C1005x.h(r5, r4)
            J4.v4 r4 = new J4.v4
            r5 = -1
            r4.<init>(r5)
            Zf.o r4 = Zf.m.j1(r4)
            return r4
        L55:
            J4.k<android.os.IBinder> r4 = r0.f8626h
            r4.o(r5)
            J4.v4 r4 = new J4.v4
            r4.<init>(r1)
            Zf.o r4 = Zf.m.j1(r4)
            return r4
    }

    public final void f(J4.C1452q2.e r3, J4.G2.e r4) {
            r2 = this;
            J4.i4 r0 = r2.f8083g
            J4.k<android.os.IBinder> r1 = r0.f8626h     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L33
            J4.q4 r1 = r1.j(r3)     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L33
            if (r1 == 0) goto L11
            int r2 = r1.b()     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L33
            goto L19
        Lf:
            r2 = move-exception
            goto L21
        L11:
            boolean r2 = r2.n(r3)     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L33
            if (r2 != 0) goto L18
            goto L38
        L18:
            r2 = 0
        L19:
            J4.q2$d r1 = r3.f8960d     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L33
            if (r1 == 0) goto L38
            r4.c(r1, r2)     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L33
            return
        L21:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Exception in "
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            C3.C1005x.h(r3, r2)
            goto L38
        L33:
            J4.k<android.os.IBinder> r2 = r0.f8626h
            r2.o(r3)
        L38:
            return
    }

    public final void g(J4.G2.e r5) {
            r4 = this;
            J4.i4 r0 = r4.f8083g
            J4.k<android.os.IBinder> r0 = r0.f8626h
            Uf.E r0 = r0.f()
            r1 = 0
            r2 = r1
        La:
            int r3 = r0.size()
            if (r2 >= r3) goto L1c
            java.lang.Object r3 = r0.get(r2)
            J4.q2$e r3 = (J4.C1452q2.e) r3
            r4.f(r3, r5)
            int r2 = r2 + 1
            goto La
        L1c:
            J4.a3 r4 = r4.f8084h     // Catch: android.os.RemoteException -> L24
            J4.a3$d r4 = r4.f8391h     // Catch: android.os.RemoteException -> L24
            r5.c(r4, r1)     // Catch: android.os.RemoteException -> L24
            return
        L24:
            r4 = move-exception
            java.lang.String r5 = "Exception in using media1 API"
            C3.C1005x.e(r5, r4)
            return
    }

    public Uf.l0 h() {
            r6 = this;
            J4.i4 r0 = r6.f8083g
            J4.k<android.os.IBinder> r0 = r0.f8626h
            Uf.E r0 = r0.f()
            J4.a3 r1 = r6.f8084h
            J4.k<K4.B$b> r1 = r1.f8388e
            Uf.E r1 = r1.f()
            int r2 = r0.size()
            int r3 = r1.size()
            int r3 = r3 + r2
            Uf.E$a r2 = Uf.E.u(r3)
            boolean r6 = r6.f8073A
            if (r6 != 0) goto L2c
            r2.e(r0)
            r2.e(r1)
            Uf.l0 r6 = r2.g()
            return r6
        L2c:
            r6 = 0
            r3 = r6
        L2e:
            int r4 = r0.size()
            if (r3 >= r4) goto L46
            java.lang.Object r4 = r0.get(r3)
            J4.q2$e r4 = (J4.C1452q2.e) r4
            boolean r5 = q(r4)
            if (r5 != 0) goto L43
            r2.c(r4)
        L43:
            int r3 = r3 + 1
            goto L2e
        L46:
            int r0 = r1.size()
            if (r6 >= r0) goto L5e
            java.lang.Object r0 = r1.get(r6)
            J4.q2$e r0 = (J4.C1452q2.e) r0
            boolean r3 = q(r0)
            if (r3 != 0) goto L5b
            r2.c(r0)
        L5b:
            int r6 = r6 + 1
            goto L46
        L5e:
            Uf.l0 r6 = r2.g()
            return r6
    }

    public final J4.C1452q2.e i() {
            r4 = this;
            J4.i4 r0 = r4.f8083g
            J4.k<android.os.IBinder> r0 = r0.f8626h
            Uf.E r0 = r0.f()
            r1 = 0
        L9:
            int r2 = r0.size()
            if (r1 >= r2) goto L1f
            java.lang.Object r2 = r0.get(r1)
            J4.q2$e r2 = (J4.C1452q2.e) r2
            boolean r3 = r4.o(r2)
            if (r3 == 0) goto L1c
            return r2
        L1c:
            int r1 = r1 + 1
            goto L9
        L1f:
            r4 = 0
            return r4
    }

    public final android.media.session.MediaSession.Token j() {
            r0 = this;
            J4.a3 r0 = r0.f8084h
            K4.A r0 = r0.l
            K4.A$f r0 = r0.f10471a
            K4.A$h r0 = r0.f10481c
            android.media.session.MediaSession$Token r0 = r0.f10495b
            return r0
    }

    public final J4.C1452q2.e k() {
            r5 = this;
            J4.a3 r0 = r5.f8084h
            J4.k<K4.B$b> r0 = r0.f8388e
            Uf.E r0 = r0.f()
            r1 = 0
            r2 = r1
        La:
            int r3 = r0.size()
            if (r2 >= r3) goto L20
            java.lang.Object r3 = r0.get(r2)
            J4.q2$e r3 = (J4.C1452q2.e) r3
            boolean r4 = q(r3)
            if (r4 == 0) goto L1d
            return r3
        L1d:
            int r2 = r2 + 1
            goto La
        L20:
            J4.i4 r5 = r5.f8083g
            J4.k<android.os.IBinder> r5 = r5.f8626h
            Uf.E r5 = r5.f()
        L28:
            int r0 = r5.size()
            if (r1 >= r0) goto L3e
            java.lang.Object r0 = r5.get(r1)
            J4.q2$e r0 = (J4.C1452q2.e) r0
            boolean r2 = q(r0)
            if (r2 == 0) goto L3b
            return r0
        L3b:
            int r1 = r1 + 1
            goto L28
        L3e:
            r5 = 0
            return r5
    }

    public final void l(z3.F.a r3) {
            r2 = this;
            J4.G2$c r0 = r2.f8079c
            r1 = 0
            r0.a(r1, r1)
            J4.H0 r0 = new J4.H0
            r0.<init>(r3)
            r2.g(r0)
            J4.a3 r3 = r2.f8084h     // Catch: android.os.RemoteException -> L1a
            J4.a3$d r3 = r3.f8391h     // Catch: android.os.RemoteException -> L1a
            J4.m4 r2 = r2.f8094s     // Catch: android.os.RemoteException -> L1a
            z3.o r2 = r2.f8814s     // Catch: android.os.RemoteException -> L1a
            r3.l()     // Catch: android.os.RemoteException -> L1a
            return
        L1a:
            r2 = move-exception
            java.lang.String r3 = "Exception in using media1 API"
            C3.C1005x.e(r3, r2)
            return
    }

    public final void m(J4.C1452q2.e r3, boolean r4) {
            r2 = this;
            J4.k3$a r0 = r2.w
            if (r0 == 0) goto Lb
            J4.q2 r1 = r2.f8087k
            Zf.q r0 = r0.a(r1)
            goto L11
        Lb:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            Zf.o r0 = Zf.m.j1(r0)
        L11:
            J4.G2$a r1 = new J4.G2$a
            r1.<init>(r2, r3, r4)
            J4.y2 r3 = new J4.y2
            r3.<init>(r2)
            Zf.m$a r2 = new Zf.m$a
            r2.<init>(r0, r1)
            r0.o(r2, r3)
            return
    }

    public boolean n(J4.C1452q2.e r2) {
            r1 = this;
            J4.i4 r0 = r1.f8083g
            J4.k<android.os.IBinder> r0 = r0.f8626h
            boolean r0 = r0.k(r2)
            if (r0 != 0) goto L17
            J4.a3 r1 = r1.f8084h
            J4.k<K4.B$b> r1 = r1.f8388e
            boolean r1 = r1.k(r2)
            if (r1 == 0) goto L15
            goto L17
        L15:
            r1 = 0
            return r1
        L17:
            r1 = 1
            return r1
    }

    public final boolean o(J4.C1452q2.e r2) {
            r1 = this;
            K4.B$b r0 = r2.f8957a
            K4.B$c r0 = r0.f10503a
            java.lang.String r0 = r0.f10504a
            android.content.Context r1 = r1.f8082f
            java.lang.String r1 = r1.getPackageName()
            boolean r1 = java.util.Objects.equals(r0, r1)
            r0 = 0
            if (r1 == 0) goto L28
            int r1 = r2.f8958b
            if (r1 == 0) goto L28
            android.os.Bundle r1 = new android.os.Bundle
            android.os.Bundle r2 = r2.f8961e
            r1.<init>(r2)
            java.lang.String r2 = "androidx.media3.session.MediaNotificationManager"
            boolean r1 = r1.getBoolean(r2, r0)
            if (r1 == 0) goto L28
            r1 = 1
            return r1
        L28:
            return r0
    }

    public final boolean p() {
            r1 = this;
            java.lang.Object r0 = r1.f8077a
            monitor-enter(r0)
            boolean r1 = r1.f8099y     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            throw r1
    }

    public final Zf.q r(J4.C1452q2.e r2, Uf.l0 r3) {
            r1 = this;
            J4.q2$e r2 = r1.z(r2)
            J4.q2$b r0 = r1.f8081e
            J4.q2 r1 = r1.f8087k
            Zf.q r1 = r0.c(r1, r2, r3)
            return r1
    }

    public final J4.C1452q2.c s(J4.C1452q2.e r5) {
            r4 = this;
            boolean r0 = r4.f8073A
            J4.q2 r1 = r4.f8087k
            J4.a3 r2 = r4.f8084h
            if (r0 == 0) goto L46
            boolean r0 = q(r5)
            if (r0 == 0) goto L46
            r2.getClass()
            J4.s4 r4 = J4.C1452q2.c.f8950e
            boolean r4 = r1 instanceof J4.A1.b
            J4.s4 r4 = r2.f8405x
            r4.getClass()
            z3.F$a r5 = r2.f8406y
            r5.getClass()
            Uf.E<J4.f> r0 = r2.w
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L33
            Uf.E<J4.f> r0 = r2.w
            if (r0 != 0) goto L2e
            r0 = r1
            goto L40
        L2e:
            Uf.E r0 = Uf.E.y(r0)
            goto L40
        L33:
            Uf.E<J4.f> r0 = r2.f8404v
            if (r0 != 0) goto L39
            r0 = r1
            goto L3d
        L39:
            Uf.E r0 = Uf.E.y(r0)
        L3d:
            r3 = r1
            r1 = r0
            r0 = r3
        L40:
            J4.q2$c r2 = new J4.q2$c
            r2.<init>(r4, r5, r1, r0)
            return r2
        L46:
            J4.q2$b r0 = r4.f8081e
            J4.q2$c r0 = r0.f(r1, r5)
            boolean r5 = r4.o(r5)
            if (r5 == 0) goto L7c
            r5 = 1
            r4.f8073A = r5
            Uf.E<J4.f> r4 = r0.f8956d
            if (r4 == 0) goto L5a
            goto L5e
        L5a:
            J4.G2 r4 = r1.f8937a
            Uf.l0 r4 = r4.f8075C
        L5e:
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L70
            Uf.E<J4.f> r4 = r0.f8955c
            if (r4 == 0) goto L69
            goto L6d
        L69:
            J4.G2 r4 = r1.f8937a
            Uf.l0 r4 = r4.f8074B
        L6d:
            r2.f8404v = r4
            goto L75
        L70:
            r2.w = r4
            r2.M()
        L75:
            J4.s4 r4 = r0.f8953a
            z3.F$a r5 = r0.f8954b
            r2.J(r4, r5)
        L7c:
            return r0
    }

    public final Zf.q t(J4.C1452q2.e r2, J4.r4 r3, android.os.Bundle r4) {
            r1 = this;
            J4.q2$e r2 = r1.z(r2)
            J4.q2$b r0 = r1.f8081e
            J4.q2 r1 = r1.f8087k
            Zf.q r1 = r0.m4a(r1, r2, r3, r4)
            java.lang.String r2 = "Callback.onCustomCommandOnHandler must return non-null future"
            F3.m.u(r1, r2)
            return r1
    }

    public void u(J4.C1452q2.e r2) {
            r1 = this;
            boolean r0 = r1.f8073A
            if (r0 == 0) goto L14
            boolean r0 = q(r2)
            if (r0 == 0) goto Lb
            return
        Lb:
            boolean r0 = r1.o(r2)
            if (r0 == 0) goto L14
            r0 = 0
            r1.f8073A = r0
        L14:
            J4.q2$b r0 = r1.f8081e
            J4.q2 r1 = r1.f8087k
            r0.j(r1, r2)
            return
    }

    public final boolean v(J4.C1452q2.e r11, android.content.Intent r12) {
            r10 = this;
            android.os.Bundle r0 = r12.getExtras()
            r1 = 0
            if (r0 == 0) goto L16
            java.lang.String r2 = "android.intent.extra.KEY_EVENT"
            boolean r3 = r0.containsKey(r2)
            if (r3 == 0) goto L16
            android.os.Parcelable r0 = r0.getParcelable(r2)
            android.view.KeyEvent r0 = (android.view.KeyEvent) r0
            goto L17
        L16:
            r0 = r1
        L17:
            android.content.ComponentName r2 = r12.getComponent()
            java.lang.String r3 = r12.getAction()
            java.lang.String r4 = "android.intent.action.MEDIA_BUTTON"
            boolean r3 = java.util.Objects.equals(r3, r4)
            r4 = 0
            if (r3 == 0) goto L102
            android.content.Context r3 = r10.f8082f
            if (r2 == 0) goto L3a
            java.lang.String r2 = r2.getPackageName()
            java.lang.String r5 = r3.getPackageName()
            boolean r2 = java.util.Objects.equals(r2, r5)
            if (r2 == 0) goto L102
        L3a:
            if (r0 != 0) goto L3e
            goto L102
        L3e:
            r10.B()
            J4.q2$b r2 = r10.f8081e
            J4.q2 r5 = r10.f8087k
            r2.i(r5, r11, r12)
            int r2 = r0.getAction()
            r5 = 1
            r6 = 79
            if (r2 == 0) goto L6c
            int r10 = r0.getKeyCode()
            if (r10 == r6) goto L101
            r11 = 126(0x7e, float:1.77E-43)
            if (r10 == r11) goto L101
            r11 = 127(0x7f, float:1.78E-43)
            if (r10 == r11) goto L101
            r11 = 272(0x110, float:3.81E-43)
            if (r10 == r11) goto L101
            r11 = 273(0x111, float:3.83E-43)
            if (r10 == r11) goto L101
            switch(r10) {
                case 85: goto L101;
                case 86: goto L101;
                case 87: goto L101;
                case 88: goto L101;
                case 89: goto L101;
                case 90: goto L101;
                default: goto L6a;
            }
        L6a:
            goto L102
        L6c:
            int r2 = r0.getKeyCode()
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            java.lang.String r7 = "android.software.leanback"
            boolean r3 = r3.hasSystemFeature(r7)
            int r7 = r11.f8958b
            r8 = 85
            J4.G2$b r9 = r10.f8080d
            if (r2 == r6) goto L96
            if (r2 == r8) goto L96
            J4.I2 r11 = r9.f8104a
            if (r11 == 0) goto L90
            r9.removeCallbacks(r11)
            J4.I2 r11 = r9.f8104a
            r9.f8104a = r1
            r1 = r11
        L90:
            if (r1 == 0) goto Ld0
            C3.d0.S(r9, r1)
            goto Ld0
        L96:
            if (r3 != 0) goto Lbf
            if (r7 != 0) goto Lbf
            int r3 = r0.getRepeatCount()
            if (r3 == 0) goto La1
            goto Lbf
        La1:
            J4.I2 r3 = r9.f8104a
            if (r3 == 0) goto Lae
            if (r3 == 0) goto Lac
            r9.removeCallbacks(r3)
            r9.f8104a = r1
        Lac:
            r11 = r5
            goto Ld1
        Lae:
            J4.I2 r10 = new J4.I2
            r12 = 0
            r10.<init>(r9, r11, r0, r12)
            r9.f8104a = r10
            int r11 = android.view.ViewConfiguration.getDoubleTapTimeout()
            long r11 = (long) r11
            r9.postDelayed(r10, r11)
            return r5
        Lbf:
            J4.I2 r11 = r9.f8104a
            if (r11 == 0) goto Lcb
            r9.removeCallbacks(r11)
            J4.I2 r11 = r9.f8104a
            r9.f8104a = r1
            r1 = r11
        Lcb:
            if (r1 == 0) goto Ld0
            C3.d0.S(r9, r1)
        Ld0:
            r11 = r4
        Ld1:
            boolean r1 = r10.f8073A
            if (r1 != 0) goto Lef
            J4.a3 r10 = r10.f8084h
            if (r2 == r8) goto Ldb
            if (r2 != r6) goto Le1
        Ldb:
            if (r11 == 0) goto Le1
            r10.x()
            return r5
        Le1:
            if (r7 == 0) goto L102
            K4.A r10 = r10.l
            K4.x r10 = r10.f10472b
            K4.x$c r10 = r10.f10650a
            android.media.session.MediaController r10 = r10.f10659a
            r10.dispatchMediaButtonEvent(r0)
            return r5
        Lef:
            java.lang.String r1 = "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"
            boolean r12 = r12.getBooleanExtra(r1, r4)
            int r1 = r0.getRepeatCount()
            if (r1 > 0) goto L101
            boolean r10 = r10.b(r0, r11, r12)
            if (r10 == 0) goto L102
        L101:
            return r5
        L102:
            return r4
    }

    public final void w(J4.C1452q2.e r2, z3.F.a r3) {
            r1 = this;
            J4.q2$e r2 = r1.z(r2)
            J4.q2$b r0 = r1.f8081e
            J4.q2 r1 = r1.f8087k
            r0.k(r1, r2, r3)
            return
    }

    public final Zf.q x(J4.C1452q2.e r8, Uf.l0 r9, int r10, long r11) {
            r7 = this;
            J4.q2$e r2 = r7.z(r8)
            J4.q2$b r0 = r7.f8081e
            J4.q2 r1 = r7.f8087k
            r3 = r9
            r4 = r10
            r5 = r11
            Zf.q r7 = r0.h(r1, r2, r3, r4, r5)
            return r7
    }

    public final void y() {
            r10 = this;
            r0 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Release "
            r1.<init>(r2)
            int r2 = java.lang.System.identityHashCode(r10)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r1.append(r2)
            java.lang.String r2 = " [AndroidXMedia3/1.10.1] ["
            r1.append(r2)
            java.lang.String r2 = C3.d0.f1724e
            r1.append(r2)
            java.lang.String r2 = "] ["
            r1.append(r2)
            java.util.HashSet<java.lang.String> r2 = p509z3.x.f87120a
            java.lang.Class<z3.x> r2 = p509z3.x.class
            monitor-enter(r2)
            java.lang.String r3 = p509z3.x.f87121b     // Catch: java.lang.Throwable -> L11c
            monitor-exit(r2)
            r1.append(r3)
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            C3.C1005x.f(r1)
            java.lang.Object r1 = r10.f8077a
            monitor-enter(r1)
            boolean r2 = r10.f8099y     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L45
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L42
            return
        L42:
            r10 = move-exception
            goto L11a
        L45:
            r2 = 1
            r10.f8099y = r2     // Catch: java.lang.Throwable -> L42
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L42
            J4.G2$b r1 = r10.f8080d
            J4.I2 r3 = r1.f8104a
            r4 = 0
            if (r3 == 0) goto L55
            r1.removeCallbacks(r3)
            r1.f8104a = r4
        L55:
            android.os.Handler r1 = r10.l
            r1.removeCallbacksAndMessages(r4)
            android.os.Handler r1 = r10.l     // Catch: java.lang.Exception -> L65
            J4.s2 r3 = new J4.s2     // Catch: java.lang.Exception -> L65
            r3.<init>(r10)     // Catch: java.lang.Exception -> L65
            C3.d0.S(r1, r3)     // Catch: java.lang.Exception -> L65
            goto L6b
        L65:
            r1 = move-exception
            java.lang.String r3 = "Exception thrown while closing"
            C3.C1005x.h(r3, r1)
        L6b:
            J4.a3 r1 = r10.f8084h
            int r3 = android.os.Build.VERSION.SDK_INT
            J4.G2 r5 = r1.f8389f
            K4.A r6 = r1.l
            r7 = 31
            if (r3 >= r7) goto L9e
            android.content.ComponentName r3 = r1.f8396n
            if (r3 != 0) goto L83
            K4.A$f r3 = r6.f10471a
            android.media.session.MediaSession r3 = r3.f10479a
            r3.setMediaButtonReceiver(r4)
            goto L9e
        L83:
            android.content.Intent r7 = new android.content.Intent
            android.net.Uri r8 = r5.f8078b
            java.lang.String r9 = "android.intent.action.MEDIA_BUTTON"
            r7.<init>(r9, r8)
            r7.setComponent(r3)
            android.content.Context r3 = r5.f8082f
            int r8 = J4.C1373a3.f8387z
            android.app.PendingIntent r3 = android.app.PendingIntent.getBroadcast(r3, r0, r7, r8)
            K4.A$f r7 = r6.f10471a
            android.media.session.MediaSession r7 = r7.f10479a
            r7.setMediaButtonReceiver(r3)
        L9e:
            J4.a3$f r3 = r1.f8395m
            if (r3 == 0) goto La7
            android.content.Context r5 = r5.f8082f
            r5.unregisterReceiver(r3)
        La7:
            J4.d r1 = r1.f8394k
            if (r1 == 0) goto Lbe
            java.util.concurrent.atomic.AtomicBoolean r3 = r1.f8472f
            boolean r2 = r3.getAndSet(r2)
            if (r2 == 0) goto Lb4
            goto Lbe
        Lb4:
            J4.a r2 = new J4.a
            r2.<init>(r1, r0)
            java.util.concurrent.Executor r0 = r1.f8469c
            r0.execute(r2)
        Lbe:
            K4.A$f r0 = r6.f10471a
            android.os.RemoteCallbackList<K4.a> r1 = r0.f10484f
            r1.kill()
            android.media.session.MediaSession r1 = r0.f10479a
            r1.setCallback(r4)
            K4.A$d$a r0 = r0.f10480b
            java.lang.ref.WeakReference<K4.A$d> r0 = r0.f10490g
            r0.clear()
            r1.release()
            J4.i4 r10 = r10.f8083g
            J4.k<android.os.IBinder> r0 = r10.f8626h
            Uf.E r1 = r0.f()
            java.util.Iterator r1 = r1.iterator()
        Le0:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lf7
            java.lang.Object r2 = r1.next()
            J4.q2$e r2 = (J4.C1452q2.e) r2
            r0.o(r2)
            J4.q2$d r2 = r2.f8960d
            if (r2 == 0) goto Le0
            r2.B()
            goto Le0
        Lf7:
            java.util.Set<J4.q2$e> r0 = r10.f8627i
            java.util.Iterator r1 = r0.iterator()
        Lfd:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L111
            java.lang.Object r2 = r1.next()
            J4.q2$e r2 = (J4.C1452q2.e) r2
            J4.q2$d r2 = r2.f8960d
            if (r2 == 0) goto Lfd
            r2.B()
            goto Lfd
        L111:
            r0.clear()
            java.lang.ref.WeakReference<J4.G2> r10 = r10.f8625g
            r10.clear()
            return
        L11a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L42
            throw r10
        L11c:
            r10 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11c
            throw r10
    }

    public final J4.C1452q2.e z(J4.C1452q2.e r2) {
            r1 = this;
            boolean r0 = r1.f8073A
            if (r0 == 0) goto L11
            boolean r0 = q(r2)
            if (r0 == 0) goto L11
            J4.q2$e r1 = r1.i()
            if (r1 == 0) goto L11
            return r1
        L11:
            return r2
    }
}
