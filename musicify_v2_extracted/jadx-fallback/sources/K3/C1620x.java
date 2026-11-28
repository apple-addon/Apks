package K3;

/* JADX INFO: renamed from: K3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1620x implements K3.InterfaceC1605h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final java.lang.Object f10442q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static java.util.concurrent.ScheduledExecutorService f10443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f10444s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.media.AudioTrack f10445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K3.InterfaceC1606i.f f10446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K3.C1620x.a f10448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public K3.C1620x.b f10449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K3.F f10450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K3.C1620x.d f10453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3.C1004w<K3.InterfaceC1605h.a> f10454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10455k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f10456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f10457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10459p;

    /* JADX INFO: renamed from: K3.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: K3.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.AudioTrack f10460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K3.C1620x.a f10461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.os.Handler f10462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public K3.y f10463d;

        public b(android.media.AudioTrack r2, K3.C1620x.a r3) {
                r1 = this;
                r1.<init>()
                r1.f10460a = r2
                r1.f10461b = r3
                r3 = 0
                android.os.Handler r3 = C3.d0.p(r3)
                r1.f10462c = r3
                K3.y r0 = new K3.y
                r0.<init>(r1)
                r1.f10463d = r0
                r2.addOnRoutingChangedListener(r0, r3)
                return
        }
    }

    /* JADX INFO: renamed from: K3.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K3.C1620x f10464a;

        public c(K3.C1620x r1) {
                r0 = this;
                r0.<init>()
                r0.f10464a = r1
                return
        }
    }

    /* JADX INFO: renamed from: K3.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Handler f10465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K3.C1620x.d.a f10466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ K3.C1620x f10467c;

        /* JADX INFO: renamed from: K3.x$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.media.AudioTrack.StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ K3.C1620x.d f10468a;

            public a(K3.C1620x.d r1) {
                    r0 = this;
                    r0.f10468a = r1
                    r0.<init>()
                    return
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onDataRequest(android.media.AudioTrack r1, int r2) {
                    r0 = this;
                    K3.x$d r0 = r0.f10468a
                    K3.x r0 = r0.f10467c
                    C3.w<K3.h$a> r0 = r0.f10454j
                    Cg.a r1 = new Cg.a
                    r2 = 1
                    r1.<init>(r2)
                    r2 = -1
                    r0.f(r2, r1)
                    return
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onPresentationEnded(android.media.AudioTrack r2) {
                    r1 = this;
                    K3.x$d r1 = r1.f10468a
                    K3.x r1 = r1.f10467c
                    C3.w<K3.h$a> r1 = r1.f10454j
                    G4.A r2 = new G4.A
                    r0 = 2
                    r2.<init>(r0)
                    r0 = -1
                    r1.f(r0, r2)
                    return
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onTearDown(android.media.AudioTrack r2) {
                    r1 = this;
                    K3.x$d r1 = r1.f10468a
                    K3.x r1 = r1.f10467c
                    C3.w<K3.h$a> r1 = r1.f10454j
                    Cg.a r2 = new Cg.a
                    r0 = 1
                    r2.<init>(r0)
                    r0 = -1
                    r1.f(r0, r2)
                    return
            }
        }

        public d(K3.C1620x r3) {
                r2 = this;
                r2.<init>()
                r2.f10467c = r3
                r0 = 0
                android.os.Handler r0 = C3.d0.p(r0)
                r2.f10465a = r0
                K3.x$d$a r1 = new K3.x$d$a
                r1.<init>(r2)
                r2.f10466b = r1
                android.media.AudioTrack r2 = r3.f10445a
                K3.A r3 = new K3.A
                r3.<init>(r0)
                r2.registerStreamEventCallback(r3, r1)
                return
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            K3.C1620x.f10442q = r0
            return
    }

    public C1620x(android.media.AudioTrack r8, K3.InterfaceC1606i.f r9, K3.C1620x.a r10, float r11, C3.Q r12) {
            r7 = this;
            r7.<init>()
            r7.f10445a = r8
            r7.f10446b = r9
            r7.f10447c = r11
            r7.f10448d = r10
            C3.w r11 = new C3.w
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r11.<init>(r0)
            r7.f10454j = r11
            int r11 = r9.f10375a
            boolean r11 = C3.d0.I(r11)
            r7.f10451g = r11
            if (r11 == 0) goto L30
            int r11 = r9.f10377c
            int r11 = java.lang.Integer.bitCount(r11)
            int r0 = r9.f10375a
            int r0 = C3.d0.s(r0)
            int r0 = r0 * r11
            r7.f10452h = r0
            goto L33
        L30:
            r11 = -1
            r7.f10452h = r11
        L33:
            K3.F r0 = new K3.F
            K3.x$c r1 = new K3.x$c
            r1.<init>(r7)
            int r5 = r7.f10452h
            int r6 = r9.f10380f
            int r4 = r9.f10375a
            r3 = r8
            r2 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f10450f = r0
            if (r10 == 0) goto L50
            K3.x$b r8 = new K3.x$b
            r8.<init>(r3, r10)
            r7.f10449e = r8
        L50:
            boolean r8 = r7.g()
            if (r8 == 0) goto L5c
            K3.x$d r8 = new K3.x$d
            r8.<init>(r7)
            goto L5d
        L5c:
            r8 = 0
        L5d:
            r7.f10453i = r8
            return
    }

    @Override // K3.InterfaceC1605h
    public final void a(android.media.AudioDeviceInfo r1) {
            r0 = this;
            android.media.AudioTrack r0 = r0.f10445a
            r0.setPreferredDevice(r1)
            return
    }

    @Override // K3.InterfaceC1605h
    public final void b(p509z3.E r6) {
            r5 = this;
            android.media.AudioTrack r0 = r5.f10445a
            android.media.PlaybackParams r1 = new android.media.PlaybackParams
            r1.<init>()
            android.media.PlaybackParams r1 = r1.allowDefaults()
            float r2 = r6.f86454a
            r3 = 1036831949(0x3dcccccd, float:0.1)
            float r4 = r5.f10447c
            float r2 = C3.d0.i(r2, r3, r4)
            android.media.PlaybackParams r1 = r1.setSpeed(r2)
            float r6 = r6.f86455b
            r2 = 1090519040(0x41000000, float:8.0)
            float r6 = C3.d0.i(r6, r3, r2)
            android.media.PlaybackParams r6 = r1.setPitch(r6)
            r1 = 2
            android.media.PlaybackParams r6 = r6.setAudioFallbackMode(r1)
            r0.setPlaybackParams(r6)     // Catch: java.lang.IllegalArgumentException -> L2f
            goto L35
        L2f:
            r6 = move-exception
            java.lang.String r1 = "Failed to set playback params"
            C3.C1005x.h(r1, r6)
        L35:
            android.media.PlaybackParams r6 = r0.getPlaybackParams()
            float r6 = r6.getSpeed()
            K3.F r5 = r5.f10450f
            r5.f10166i = r6
            K3.v r6 = r5.f10165h
            r0 = 0
            r6.a(r0)
            r1 = 0
            r5.f10168k = r1
            r5.f10176t = r0
            r5.f10175s = r0
            r5.l = r1
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f10180y = r0
            r5.f10181z = r0
            return
    }

    @Override // K3.InterfaceC1605h
    public final boolean c() {
            r6 = this;
            long r0 = r6.j()
            K3.F r6 = r6.f10450f
            long r2 = r6.f10178v
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L2b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2b
            C3.Q r0 = r6.f10159b
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r6.f10178v
            long r0 = r0 - r2
            r2 = 200(0xc8, double:9.9E-322)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 < 0) goto L2b
            r6 = 1
            return r6
        L2b:
            r6 = 0
            return r6
    }

    @Override // K3.InterfaceC1605h
    public final void d() {
            r3 = this;
            android.media.AudioTrack r0 = r3.f10445a
            int r1 = r0.getPlayState()
            r2 = 3
            if (r1 == r2) goto La
            return
        La:
            r0.setOffloadEndOfStream()
            K3.F r3 = r3.f10450f
            r0 = 1
            r3.f10156A = r0
            K3.v r3 = r3.f10165h
            K3.v$a r3 = r3.f10425a
            r3.f10439f = r0
            return
    }

    @Override // K3.InterfaceC1605h
    public final void e(J3.R0 r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 >= r1) goto L7
            goto L19
        L7:
            android.media.metrics.LogSessionId r3 = r3.a()
            J3.P0.a()
            boolean r0 = J3.Q0.a(r3)
            if (r0 != 0) goto L19
            android.media.AudioTrack r2 = r2.f10445a
            J3.B0.a(r2, r3)
        L19:
            return
    }

    @Override // K3.InterfaceC1605h
    public final void f(int r1, int r2) {
            r0 = this;
            android.media.AudioTrack r0 = r0.f10445a
            r0.setOffloadDelayPadding(r1, r2)
            return
    }

    @Override // K3.InterfaceC1605h
    public final boolean g() {
            r0 = this;
            android.media.AudioTrack r0 = r0.f10445a
            boolean r0 = r0.isOffloadedPlayback()
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // K3.InterfaceC1605h
    public final int getAudioSessionId() {
            r0 = this;
            android.media.AudioTrack r0 = r0.f10445a
            int r0 = r0.getAudioSessionId()
            return r0
    }

    @Override // K3.InterfaceC1605h
    public final p509z3.E getPlaybackParameters() {
            r2 = this;
            android.media.AudioTrack r2 = r2.f10445a
            android.media.PlaybackParams r2 = r2.getPlaybackParams()
            z3.E r0 = new z3.E
            float r1 = r2.getSpeed()
            float r2 = r2.getPitch()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // K3.InterfaceC1605h
    public final long getPositionUs() {
            r33 = this;
            r0 = 1
            r1 = r33
            K3.F r1 = r1.f10450f
            android.media.AudioTrack r2 = r1.f10161d
            int r3 = r2.getPlayState()
            K3.v r4 = r1.f10165h
            r5 = 1000(0x3e8, double:4.94E-321)
            r8 = 0
            r10 = 0
            C3.Q r11 = r1.f10159b
            r12 = 3
            if (r3 != r12) goto L2d4
            r11.getClass()
            long r13 = java.lang.System.nanoTime()
            long r13 = r13 / r5
            r15 = r5
            long r5 = r1.l
            long r5 = r13 - r5
            r17 = 30000(0x7530, double:1.4822E-319)
            int r3 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r3 < 0) goto L7e
            long r5 = r1.a()
            int r3 = r1.f10162e
            long r5 = C3.d0.T(r3, r5)
            int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r3 != 0) goto L45
            r24 = r1
            r19 = r2
            r26 = r8
            r6 = r10
            r28 = r11
            r17 = r15
            goto L2df
        L45:
            int r3 = r1.f10175s
            r17 = r15
            float r15 = r1.f10166i
            long r5 = C3.d0.B(r5, r15)
            long r5 = r5 - r13
            long[] r15 = r1.f10160c
            r15[r3] = r5
            int r3 = r1.f10175s
            int r3 = r3 + r0
            r5 = 10
            int r3 = r3 % r5
            r1.f10175s = r3
            int r3 = r1.f10176t
            if (r3 >= r5) goto L63
            int r3 = r3 + r0
            r1.f10176t = r3
        L63:
            r1.l = r13
            r1.f10168k = r8
            r3 = r10
        L68:
            int r5 = r1.f10176t
            r19 = r13
            if (r3 >= r5) goto L82
            long r12 = r1.f10168k
            r21 = r15[r3]
            long r5 = (long) r5
            long r21 = r21 / r5
            long r5 = r21 + r12
            r1.f10168k = r5
            int r3 = r3 + r0
            r13 = r19
            r12 = 3
            goto L68
        L7e:
            r17 = r15
            r19 = r13
        L82:
            long r5 = r1.f10170n
            boolean r3 = r1.f10164g
            r12 = 500000(0x7a120, double:2.47033E-318)
            if (r3 == 0) goto Ldc
            java.lang.reflect.Method r3 = r1.f10169m
            if (r3 == 0) goto Ldc
            long r14 = r1.f10171o
            long r14 = r19 - r14
            int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r14 < 0) goto Ldc
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> Ld2
            java.lang.Object r3 = r3.invoke(r2, r14)     // Catch: java.lang.Exception -> Ld2
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Exception -> Ld2
            int r14 = C3.d0.f1720a     // Catch: java.lang.Exception -> Ld2
            int r3 = r3.intValue()     // Catch: java.lang.Exception -> Ld2
            long r14 = (long) r3
            long r14 = r14 * r17
            r21 = r12
            long r12 = r1.f10163f     // Catch: java.lang.Exception -> Ld4
            long r14 = r14 - r12
            r1.f10170n = r14     // Catch: java.lang.Exception -> Ld4
            long r12 = java.lang.Math.max(r14, r8)     // Catch: java.lang.Exception -> Ld4
            r1.f10170n = r12     // Catch: java.lang.Exception -> Ld4
            r14 = 10000000(0x989680, double:4.9406565E-317)
            int r3 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r3 <= 0) goto Lcf
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld4
            java.lang.String r14 = "Ignoring impossibly large audio latency: "
            r3.<init>(r14)     // Catch: java.lang.Exception -> Ld4
            r3.append(r12)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> Ld4
            C3.C1005x.g(r3)     // Catch: java.lang.Exception -> Ld4
            r1.f10170n = r8     // Catch: java.lang.Exception -> Ld4
        Lcf:
            r13 = r19
            goto Ld8
        Ld2:
            r21 = r12
        Ld4:
            r3 = 0
            r1.f10169m = r3
            goto Lcf
        Ld8:
            r1.f10171o = r13
        Lda:
            r15 = r8
            goto Le1
        Ldc:
            r21 = r12
            r13 = r19
            goto Lda
        Le1:
            long r8 = r1.f10170n
            int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r3 == 0) goto Le9
            r3 = r0
            goto Lea
        Le9:
            r3 = r10
        Lea:
            float r5 = r1.f10166i
            long r8 = r1.b(r13)
            r6 = r1
            if (r3 != 0) goto L10a
            long r0 = r4.f10431g
            long r0 = r13 - r0
            r19 = r8
            long r7 = r4.f10430f
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 >= 0) goto L10c
            r19 = r2
            r24 = r6
            r6 = r10
            r28 = r11
            r26 = r15
            goto L2df
        L10a:
            r19 = r8
        L10c:
            r4.f10431g = r13
            K3.v$a r0 = r4.f10425a
            android.media.AudioTrack r1 = r0.f10434a
            android.media.AudioTimestamp r7 = r0.f10435b
            boolean r1 = r1.getTimestamp(r7)
            if (r1 == 0) goto L14c
            long r8 = r7.framePosition
            r23 = r13
            long r12 = r0.f10437d
            int r25 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r25 <= 0) goto L13c
            boolean r3 = r0.f10439f
            if (r3 == 0) goto L132
            r26 = r15
            long r14 = r0.f10440g
            long r14 = r14 + r12
            r0.f10440g = r14
            r0.f10439f = r10
            goto L13e
        L132:
            r26 = r15
            long r12 = r0.f10436c
            r14 = 1
            long r12 = r12 + r14
            r0.f10436c = r12
            goto L13e
        L13c:
            r26 = r15
        L13e:
            r0.f10437d = r8
            long r12 = r0.f10440g
            long r8 = r8 + r12
            long r12 = r0.f10436c
            r14 = 32
            long r12 = r12 << r14
            long r8 = r8 + r12
            r0.f10438e = r8
            goto L150
        L14c:
            r23 = r13
            r26 = r15
        L150:
            int r8 = r4.f10426b
            if (r1 == 0) goto L21b
            long r12 = r7.nanoTime
            long r12 = r12 / r17
            long r14 = r0.f10438e
            android.media.AudioTimestamp r3 = r0.f10435b
            r28 = r11
            long r10 = r3.nanoTime
            long r10 = r10 / r17
            long r14 = C3.d0.T(r8, r14)
            long r10 = r23 - r10
            long r10 = C3.d0.y(r10, r5)
            long r10 = r10 + r14
            long r14 = r12 - r23
            long r14 = java.lang.Math.abs(r14)
            r29 = 5000000(0x4c4b40, double:2.470328E-317)
            int r3 = (r14 > r29 ? 1 : (r14 == r29 ? 0 : -1))
            java.lang.String r14 = ", "
            K3.x$c r15 = r4.f10427c
            if (r3 <= 0) goto L1bf
            long r10 = r0.f10438e
            r15.getClass()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r9 = "Spurious audio timestamp (system clock mismatch): "
            r3.<init>(r9)
            r3.append(r10)
            r3.append(r14)
            r3.append(r12)
            r9 = r23
            J3.B.c(r3, r14, r9, r14)
            r11 = r19
            r3.append(r11)
            r3.append(r14)
            K3.x r11 = r15.f10464a
            long r11 = r11.j()
            r3.append(r11)
            java.lang.String r3 = r3.toString()
            C3.C1005x.g(r3)
            r3 = 4
            r4.a(r3)
            r20 = r1
            r19 = r2
            r24 = r6
            r23 = r7
            r1 = r9
            goto L227
        L1bf:
            r31 = r19
            r20 = r1
            r19 = r2
            r1 = r23
            r23 = r10
            r9 = r31
            long r23 = r23 - r9
            long r23 = java.lang.Math.abs(r23)
            int r3 = (r23 > r29 ? 1 : (r23 == r29 ? 0 : -1))
            if (r3 <= 0) goto L20d
            r11 = r6
            r23 = r7
            long r6 = r0.f10438e
            r15.getClass()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r24 = r11
            java.lang.String r11 = "Spurious audio timestamp (frame position mismatch): "
            r3.<init>(r11)
            r3.append(r6)
            r3.append(r14)
            r3.append(r12)
            J3.B.c(r3, r14, r1, r14)
            r3.append(r9)
            r3.append(r14)
            K3.x r6 = r15.f10464a
            long r6 = r6.j()
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            C3.C1005x.g(r3)
            r3 = 4
            r4.a(r3)
            goto L227
        L20d:
            r24 = r6
            r23 = r7
            r3 = 4
            int r6 = r4.f10428d
            if (r6 != r3) goto L227
            r3 = 0
            r4.a(r3)
            goto L227
        L21b:
            r20 = r1
            r19 = r2
            r28 = r11
            r1 = r23
            r24 = r6
            r23 = r7
        L227:
            int r6 = r4.f10428d
            if (r6 == 0) goto L2ab
            r3 = 1
            if (r6 == r3) goto L250
            r12 = 2
            if (r6 == r12) goto L247
            r0 = 3
            if (r6 == r0) goto L240
            r0 = 4
            if (r6 != r0) goto L23a
        L237:
            r6 = 0
            goto L2df
        L23a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L240:
            if (r20 == 0) goto L237
            r0 = 0
            r4.a(r0)
            goto L24d
        L247:
            r0 = 0
            if (r20 != 0) goto L24d
            r4.a(r0)
        L24d:
            r6 = r0
            goto L2df
        L250:
            if (r20 == 0) goto L2a6
            long r6 = r0.f10438e
            long r9 = r4.f10432h
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 > 0) goto L25b
            goto L289
        L25b:
            long r6 = r4.f10433i
            long r9 = C3.d0.T(r8, r9)
            long r13 = r1 - r6
            long r6 = C3.d0.y(r13, r5)
            long r6 = r6 + r9
            long r9 = r0.f10438e
            android.media.AudioTimestamp r11 = r0.f10435b
            long r13 = r11.nanoTime
            long r13 = r13 / r17
            long r8 = C3.d0.T(r8, r9)
            long r13 = r1 - r13
            long r10 = C3.d0.y(r13, r5)
            long r10 = r10 + r8
            long r10 = r10 - r6
            long r5 = java.lang.Math.abs(r10)
            int r5 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r5 >= 0) goto L289
            r12 = 2
            r4.a(r12)
            goto L237
        L289:
            long r5 = r4.f10429e
            long r13 = r1 - r5
            r1 = 2000000(0x1e8480, double:9.881313E-318)
            int r1 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r1 <= 0) goto L299
            r1 = 3
            r4.a(r1)
            goto L237
        L299:
            long r0 = r0.f10438e
            r4.f10432h = r0
            r5 = r23
            long r0 = r5.nanoTime
            long r0 = r0 / r17
            r4.f10433i = r0
            goto L237
        L2a6:
            r6 = 0
            r4.a(r6)
            goto L2df
        L2ab:
            r5 = r23
            r6 = 0
            if (r20 == 0) goto L2c7
            long r1 = r5.nanoTime
            long r7 = r1 / r17
            long r9 = r4.f10429e
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 < 0) goto L2df
            long r7 = r0.f10438e
            r4.f10432h = r7
            long r1 = r1 / r17
            r4.f10433i = r1
            r3 = 1
            r4.a(r3)
            goto L2df
        L2c7:
            long r7 = r4.f10429e
            long r13 = r1 - r7
            int r0 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r0 <= 0) goto L2df
            r0 = 3
            r4.a(r0)
            goto L2df
        L2d4:
            r24 = r1
            r19 = r2
            r17 = r5
            r26 = r8
            r6 = r10
            r28 = r11
        L2df:
            r28.getClass()
            long r0 = java.lang.System.nanoTime()
            long r0 = r0 / r17
            int r2 = r4.f10428d
            r12 = 2
            if (r2 != r12) goto L2ef
            r10 = 1
            goto L2f0
        L2ef:
            r10 = r6
        L2f0:
            if (r10 == 0) goto L30f
            r6 = r24
            float r2 = r6.f10166i
            K3.v$a r5 = r4.f10425a
            long r7 = r5.f10438e
            android.media.AudioTimestamp r5 = r5.f10435b
            long r11 = r5.nanoTime
            long r11 = r11 / r17
            int r5 = r4.f10426b
            long r7 = C3.d0.T(r5, r7)
            long r11 = r0 - r11
            long r11 = C3.d0.y(r11, r2)
            long r11 = r11 + r7
        L30d:
            r13 = r11
            goto L316
        L30f:
            r6 = r24
            long r11 = r6.b(r0)
            goto L30d
        L316:
            int r2 = r19.getPlayState()
            r5 = 3
            if (r2 != r5) goto L368
            if (r10 != 0) goto L327
            int r2 = r4.f10428d
            if (r2 == 0) goto L32a
            r3 = 1
            if (r2 != r3) goto L327
            goto L32a
        L327:
            r6.d(r13)
        L32a:
            long r2 = r6.f10181z
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L363
            long r2 = r0 - r2
            long r4 = r6.f10180y
            long r4 = r13 - r4
            float r7 = r6.f10166i
            long r2 = C3.d0.y(r2, r7)
            long r7 = r6.f10180y
            long r7 = r7 + r2
            long r9 = r7 - r13
            long r9 = java.lang.Math.abs(r9)
            int r4 = (r4 > r26 ? 1 : (r4 == r26 ? 0 : -1))
            if (r4 == 0) goto L363
            r4 = 1000000(0xf4240, double:4.940656E-318)
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 >= 0) goto L363
            r4 = 10
            long r2 = r2 * r4
            r4 = 100
            long r2 = r2 / r4
            long r15 = r7 - r2
            long r17 = r7 + r2
            long r13 = C3.d0.k(r13, r15, r17)
        L363:
            r6.f10181z = r0
            r6.f10180y = r13
            goto L36e
        L368:
            r3 = 1
            if (r2 != r3) goto L36e
            r6.d(r13)
        L36e:
            return r13
    }

    @Override // K3.InterfaceC1605h
    public final int getSampleRate() {
            r0 = this;
            android.media.AudioTrack r0 = r0.f10445a
            int r0 = r0.getSampleRate()
            return r0
    }

    @Override // K3.InterfaceC1605h
    public final boolean h(long r13, int r15, java.nio.ByteBuffer r16) throws K3.InterfaceC1605h.b {
            r12 = this;
            r1 = r16
            K3.i$f r0 = r12.f10446b
            boolean r6 = r12.f10451g
            if (r6 != 0) goto L14
            int r2 = r12.f10458o
            if (r2 != 0) goto L14
            int r2 = r0.f10375a
            int r2 = K3.M.i(r2, r1)
            r12.f10458o = r2
        L14:
            C3.w<K3.h$a> r2 = r12.f10454j
            r2.getClass()
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread r4 = r2.f1819b
            r7 = 0
            r8 = 1
            if (r3 != r4) goto L25
            r3 = r8
            goto L26
        L25:
            r3 = r7
        L26:
            android.media.AudioTrack r4 = r12.f10445a
            if (r3 == 0) goto L46
            r12.j()
            int r3 = r4.getUnderrunCount()
            int r5 = r12.f10459p
            if (r3 <= r5) goto L37
            r5 = r8
            goto L38
        L37:
            r5 = r7
        L38:
            r12.f10459p = r3
            if (r5 == 0) goto L46
            Hd.b r3 = new Hd.b
            r5 = 3
            r3.<init>(r5)
            r5 = -1
            r2.f(r5, r3)
        L46:
            int r9 = r1.remaining()
            boolean r0 = r0.f10378d
            if (r0 == 0) goto L68
            r2 = -9223372036854775808
            int r0 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r0 != 0) goto L57
            long r13 = r12.f10457n
            goto L59
        L57:
            r12.f10457n = r13
        L59:
            int r2 = r1.remaining()
            r10 = 1000(0x3e8, double:4.94E-321)
            long r13 = r13 * r10
            r3 = 1
            r0 = r4
            r4 = r13
            int r13 = r0.write(r1, r2, r3, r4)
            goto L71
        L68:
            r0 = r4
            int r13 = r1.remaining()
            int r13 = r0.write(r1, r13, r8)
        L71:
            if (r13 >= 0) goto L96
            r14 = -6
            if (r13 == r14) goto L7a
            r14 = -32
            if (r13 != r14) goto L7b
        L7a:
            r7 = r8
        L7b:
            if (r7 == 0) goto L90
            K3.x$a r12 = r12.f10448d
            if (r12 == 0) goto L90
            K3.E$b r12 = (K3.E.b) r12
            K3.E r12 = r12.f10155a
            K3.c r14 = r12.f10147i
            if (r14 == 0) goto L90
            K3.a r15 = K3.C1598a.f10313f
            r12.f10146h = r15
            r14.b(r15)
        L90:
            K3.h$b r12 = new K3.h$b
            r12.<init>(r13, r7)
            throw r12
        L96:
            if (r13 != r9) goto L99
            r7 = r8
        L99:
            if (r6 == 0) goto La2
            long r14 = r12.l
            long r0 = (long) r13
            long r14 = r14 + r0
            r12.l = r14
            return r7
        La2:
            if (r7 == 0) goto Lae
            long r13 = r12.f10456m
            int r0 = r12.f10458o
            long r0 = (long) r0
            long r2 = (long) r15
            long r0 = r0 * r2
            long r0 = r0 + r13
            r12.f10456m = r0
        Lae:
            return r7
    }

    @Override // K3.InterfaceC1605h
    public final long i() {
            r2 = this;
            android.media.AudioTrack r2 = r2.f10445a
            int r2 = r2.getBufferSizeInFrames()
            long r0 = (long) r2
            return r0
    }

    public final long j() {
            r6 = this;
            boolean r0 = r6.f10451g
            if (r0 == 0) goto L11
            long r0 = r6.l
            int r6 = r6.f10452h
            long r2 = (long) r6
            int r6 = C3.d0.f1720a
            long r0 = r0 + r2
            r4 = 1
            long r0 = r0 - r4
            long r0 = r0 / r2
            return r0
        L11:
            long r0 = r6.f10456m
            return r0
    }

    @Override // K3.InterfaceC1605h
    public final void pause() {
            r6 = this;
            K3.F r0 = r6.f10450f
            r1 = 0
            r0.f10168k = r1
            r3 = 0
            r0.f10176t = r3
            r0.f10175s = r3
            r0.l = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f10180y = r1
            r0.f10181z = r1
            long r4 = r0.f10177u
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto L21
            K3.v r1 = r0.f10165h
            r1.a(r3)
        L21:
            long r1 = r0.a()
            r0.w = r1
            boolean r0 = r6.f10455k
            if (r0 == 0) goto L33
            boolean r0 = r6.g()
            if (r0 == 0) goto L32
            goto L33
        L32:
            return
        L33:
            android.media.AudioTrack r6 = r6.f10445a
            r6.pause()
            return
    }

    @Override // K3.InterfaceC1605h
    public final void play() {
            r5 = this;
            K3.F r0 = r5.f10450f
            long r1 = r0.f10177u
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L1c
            C3.Q r1 = r0.f10159b
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r1 = C3.d0.N(r1)
            r0.f10177u = r1
        L1c:
            long r1 = r0.a()
            int r3 = r0.f10162e
            long r1 = C3.d0.T(r3, r1)
            r0.f10167j = r1
            r1 = 0
            K3.v r0 = r0.f10165h
            r0.a(r1)
            boolean r0 = r5.f10455k
            if (r0 == 0) goto L3a
            boolean r0 = r5.g()
            if (r0 == 0) goto L39
            goto L3a
        L39:
            return
        L3a:
            android.media.AudioTrack r5 = r5.f10445a
            r5.play()
            return
    }

    @Override // K3.InterfaceC1605h
    public final void release() {
            r6 = this;
            K3.F r0 = r6.f10450f
            android.media.AudioTrack r0 = r0.f10161d
            int r0 = r0.getPlayState()
            r1 = 3
            if (r0 != r1) goto L10
            android.media.AudioTrack r0 = r6.f10445a
            r0.pause()
        L10:
            boolean r0 = r6.g()
            r1 = 0
            if (r0 == 0) goto L2a
            K3.x$d r0 = r6.f10453i
            r0.getClass()
            K3.x r2 = r0.f10467c
            android.media.AudioTrack r2 = r2.f10445a
            K3.x$d$a r3 = r0.f10466b
            r2.unregisterStreamEventCallback(r3)
            android.os.Handler r0 = r0.f10465a
            r0.removeCallbacksAndMessages(r1)
        L2a:
            K3.x$b r0 = r6.f10449e
            if (r0 == 0) goto L3c
            K3.y r2 = r0.f10463d
            r2.getClass()
            android.media.AudioTrack r3 = r0.f10460a
            r3.removeOnRoutingChangedListener(r2)
            r0.f10463d = r1
            r6.f10449e = r1
        L3c:
            android.media.AudioTrack r0 = r6.f10445a
            C3.w<K3.h$a> r6 = r6.f10454j
            android.os.Handler r1 = C3.d0.p(r1)
            java.lang.Object r2 = K3.C1620x.f10442q
            monitor-enter(r2)
            java.util.concurrent.ScheduledExecutorService r3 = K3.C1620x.f10443r     // Catch: java.lang.Throwable -> L57
            if (r3 != 0) goto L59
            C3.a0 r3 = new C3.a0     // Catch: java.lang.Throwable -> L57
            r3.<init>()     // Catch: java.lang.Throwable -> L57
            java.util.concurrent.ScheduledExecutorService r3 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(r3)     // Catch: java.lang.Throwable -> L57
            K3.C1620x.f10443r = r3     // Catch: java.lang.Throwable -> L57
            goto L59
        L57:
            r6 = move-exception
            goto L70
        L59:
            int r3 = K3.C1620x.f10444s     // Catch: java.lang.Throwable -> L57
            int r3 = r3 + 1
            K3.C1620x.f10444s = r3     // Catch: java.lang.Throwable -> L57
            java.util.concurrent.ScheduledExecutorService r3 = K3.C1620x.f10443r     // Catch: java.lang.Throwable -> L57
            J6.m r4 = new J6.m     // Catch: java.lang.Throwable -> L57
            r5 = 1
            r4.<init>(r0, r1, r6, r5)     // Catch: java.lang.Throwable -> L57
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L57
            r0 = 20
            r3.schedule(r4, r0, r6)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L57
            return
        L70:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L57
            throw r6
    }

    @Override // K3.InterfaceC1605h
    public final void setVolume(float r1) {
            r0 = this;
            android.media.AudioTrack r0 = r0.f10445a
            r0.setVolume(r1)
            return
    }

    @Override // K3.InterfaceC1605h
    public final void stop() {
            r5 = this;
            boolean r0 = r5.f10455k
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r5.f10455k = r0
            long r0 = r5.j()
            K3.F r2 = r5.f10450f
            long r3 = r2.a()
            r2.w = r3
            C3.Q r3 = r2.f10159b
            r3.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r3 = C3.d0.N(r3)
            r2.f10177u = r3
            r2.f10179x = r0
            android.media.AudioTrack r5 = r5.f10445a
            r5.stop()
            return
    }
}
