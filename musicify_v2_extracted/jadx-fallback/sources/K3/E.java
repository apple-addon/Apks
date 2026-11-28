package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E implements K3.InterfaceC1606i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f10139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K3.N f10140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K3.J f10141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K3.E.b f10142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3.C1004w<K3.InterfaceC1606i.e> f10144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3.Q f10145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public K3.C1598a f10146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K3.C1600c f10147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.os.Looper f10148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.content.Context f10149k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f10150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K3.J f10151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public K3.N f10152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public K3.C1598a f10153d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f10154e;

        public a(android.content.Context r2) {
                r1 = this;
                r1.<init>()
                if (r2 == 0) goto La
                android.content.Context r0 = r2.getApplicationContext()
                goto Lb
            La:
                r0 = 0
            Lb:
                r1.f10150a = r0
                K3.N r0 = K3.M.b.f10244a
                r1.f10152c = r0
                if (r2 != 0) goto L17
                K3.a r2 = K3.C1598a.f10313f
                r1.f10153d = r2
            L17:
                r2 = 1090519040(0x41000000, float:8.0)
                r1.f10154e = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements K3.C1620x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K3.E f10155a;

        public b(K3.E r1) {
                r0 = this;
                r0.<init>()
                r0.f10155a = r1
                return
        }
    }

    public E(K3.E.a r3) {
            r2 = this;
            r2.<init>()
            android.content.Context r0 = r3.f10150a
            r2.f10139a = r0
            K3.J r1 = r3.f10151b
            r1.getClass()
            r2.f10141c = r1
            K3.N r1 = r3.f10152c
            r2.f10140b = r1
            K3.a r1 = r3.f10153d
            r2.f10146h = r1
            if (r0 != 0) goto L1a
            r0 = 0
            goto L1f
        L1a:
            K3.E$b r0 = new K3.E$b
            r0.<init>(r2)
        L1f:
            r2.f10142d = r0
            float r3 = r3.f10154e
            r2.f10143e = r3
            C3.Q r3 = C3.InterfaceC0992j.f1768a
            r2.f10145g = r3
            return
    }

    @Override // K3.InterfaceC1606i
    public final K3.InterfaceC1606i.c a(K3.InterfaceC1606i.b r7) {
            r6 = this;
            r6.f(r7)
            K3.J r0 = r6.f10141c
            z3.r r1 = r7.f10351a
            z3.f r7 = r7.f10352b
            K3.g r0 = r0.a(r1, r7)
            K3.i$c$a r2 = new K3.i$c$a
            r2.<init>()
            java.lang.String r3 = r1.f86915o
            java.lang.String r4 = "audio/raw"
            boolean r3 = java.util.Objects.equals(r3, r4)
            r4 = 0
            r5 = 2
            if (r3 == 0) goto L24
            int r6 = r1.f86887I
            if (r6 != r5) goto L2d
        L22:
            r4 = r5
            goto L2d
        L24:
            K3.a r6 = r6.f10146h
            android.util.Pair r6 = r6.c(r1, r7)
            if (r6 == 0) goto L2d
            goto L22
        L2d:
            r2.f10374d = r4
            boolean r6 = r0.f10343a
            r2.f10371a = r6
            boolean r6 = r0.f10344b
            r2.f10372b = r6
            boolean r6 = r0.f10345c
            r2.f10373c = r6
            K3.i$c r6 = r2.a()
            return r6
    }

    @Override // K3.InterfaceC1606i
    public final void b(K3.K r3) {
            r2 = this;
            r2.g()
            C3.w<K3.i$e> r0 = r2.f10144f
            if (r0 != 0) goto L12
            C3.w r0 = new C3.w
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r0.<init>(r1)
            r2.f10144f = r0
        L12:
            C3.w<K3.i$e> r2 = r2.f10144f
            r2.a(r3)
            return
    }

    @Override // K3.InterfaceC1606i
    public final K3.C1620x c(K3.InterfaceC1606i.f r9) throws K3.InterfaceC1606i.d {
            r8 = this;
            int r0 = r9.f10382h     // Catch: java.lang.Throwable -> Lb1
            r1 = -1
            r2 = 34
            int r3 = r9.f10383i
            if (r3 == r1) goto L28
            android.content.Context r1 = r8.f10139a
            if (r1 == 0) goto L28
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            if (r4 < r2) goto L28
            android.content.Context r0 = r8.f10149k     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            if (r0 == 0) goto L1b
            int r0 = K3.B.a(r0)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            if (r0 == r3) goto L21
        L1b:
            android.content.Context r0 = K3.C.a(r1, r3)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            r8.f10149k = r0     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
        L21:
            android.content.Context r0 = r8.f10149k     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            r1 = 0
            r7 = r1
            r1 = r0
            r0 = r7
            goto L29
        L28:
            r1 = 0
        L29:
            android.media.AudioFormat$Builder r3 = new android.media.AudioFormat$Builder     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            r3.<init>()     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            int r4 = r9.f10376b     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioFormat$Builder r3 = r3.setSampleRate(r4)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            int r4 = r9.f10377c     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioFormat$Builder r3 = r3.setChannelMask(r4)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            int r4 = r9.f10375a     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioFormat$Builder r3 = r3.setEncoding(r4)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioFormat r3 = r3.build()     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            z3.f r4 = r9.f10381g     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            boolean r5 = r9.f10378d     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            r6 = 1
            if (r5 == 0) goto L64
            android.media.AudioAttributes$Builder r4 = new android.media.AudioAttributes$Builder     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            r4.<init>()     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            r5 = 3
            android.media.AudioAttributes$Builder r4 = r4.setContentType(r5)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            r5 = 16
            android.media.AudioAttributes$Builder r4 = r4.setFlags(r5)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioAttributes$Builder r4 = r4.setUsage(r6)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioAttributes r4 = r4.build()     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            goto L68
        L64:
            android.media.AudioAttributes r4 = r4.c()     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
        L68:
            android.media.AudioTrack$Builder r5 = new android.media.AudioTrack$Builder     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            r5.<init>()     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioTrack$Builder r4 = r5.setAudioAttributes(r4)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioTrack$Builder r3 = r4.setAudioFormat(r3)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioTrack$Builder r3 = r3.setTransferMode(r6)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            int r4 = r9.f10380f     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioTrack$Builder r3 = r3.setBufferSizeInBytes(r4)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            android.media.AudioTrack$Builder r0 = r3.setSessionId(r0)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            boolean r4 = r9.f10379e     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            r0.setOffloadedPlayback(r4)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            if (r3 < r2) goto L91
            if (r1 == 0) goto L91
            K3.D.b(r0, r1)     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
        L91:
            android.media.AudioTrack r1 = r0.build()     // Catch: java.lang.Throwable -> Lb1 java.lang.Throwable -> Lb1
            int r0 = r1.getState()
            if (r0 != r6) goto La8
            K3.x r0 = new K3.x
            C3.Q r5 = r8.f10145g
            K3.E$b r3 = r8.f10142d
            float r4 = r8.f10143e
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        La8:
            r1.release()     // Catch: java.lang.Exception -> Lab
        Lab:
            K3.i$d r8 = new K3.i$d
            r8.<init>()
            throw r8
        Lb1:
            r0 = move-exception
            r8 = r0
            K3.i$d r9 = new K3.i$d
            r9.<init>(r8)
            throw r9
    }

    @Override // K3.InterfaceC1606i
    public final K3.InterfaceC1606i.f d(K3.InterfaceC1606i.b r24) throws K3.InterfaceC1606i.a {
            r23 = this;
            r0 = r23
            r1 = r24
            r23.f(r24)
            z3.r r2 = r1.f10351a
            java.lang.String r3 = r2.f86915o
            java.lang.String r4 = "audio/raw"
            boolean r3 = java.util.Objects.equals(r3, r4)
            r5 = -1
            r6 = 1
            z3.f r8 = r1.f10352b
            java.lang.String r9 = r2.f86915o
            int r10 = r2.f86885G
            if (r3 == 0) goto L31
            int r3 = r2.f86887I
            boolean r11 = C3.d0.I(r3)
            F3.m.n(r11)
            int r11 = C3.d0.r(r10)
            int r12 = C3.d0.s(r3)
            int r12 = r12 * r10
            r10 = 0
            r13 = 0
        L2f:
            r14 = 0
            goto L77
        L31:
            boolean r3 = r1.f10354d
            if (r3 == 0) goto L3c
            K3.J r11 = r0.f10141c
            K3.g r11 = r11.a(r2, r8)
            goto L3e
        L3c:
            K3.g r11 = K3.C1604g.f10342d
        L3e:
            if (r3 == 0) goto L5a
            boolean r3 = r11.f10343a
            if (r3 == 0) goto L5a
            r9.getClass()
            java.lang.String r3 = r2.f86912k
            int r3 = p509z3.A.c(r9, r3)
            int r10 = C3.d0.r(r10)
            boolean r11 = r11.f10344b
            r12 = r11
            r11 = r10
            r10 = r12
            r12 = r5
            r13 = r6
            r14 = r13
            goto L77
        L5a:
            K3.a r3 = r0.f10146h
            android.util.Pair r3 = r3.c(r2, r8)
            if (r3 == 0) goto L185
            java.lang.Object r10 = r3.first
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            java.lang.Object r3 = r3.second
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r11 = r3.intValue()
            r12 = r5
            r3 = r10
            r10 = 0
            r13 = 2
            goto L2f
        L77:
            java.lang.String r15 = "audio/vnd.dts.hd;profile=lbr"
            boolean r9 = java.util.Objects.equals(r9, r15)
            int r15 = r2.f86911j
            if (r9 == 0) goto L86
            if (r15 != r5) goto L86
            r15 = 768000(0xbb800, float:1.076197E-39)
        L86:
            int r2 = r2.f86886H
            int r9 = r1.f10358h
            if (r9 == r5) goto L90
            r18 = r6
            goto L152
        L90:
            int r9 = android.media.AudioTrack.getMinBufferSize(r2, r11, r3)
            r7 = -2
            if (r9 == r7) goto L99
            r7 = r6
            goto L9a
        L99:
            r7 = 0
        L9a:
            F3.m.y(r7)
            if (r12 == r5) goto La0
            goto La1
        La0:
            r12 = r6
        La1:
            if (r14 == 0) goto La7
            float r7 = r0.f10143e
            double r4 = (double) r7
            goto La9
        La7:
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        La9:
            K3.N r0 = r0.f10140b
            r0.getClass()
            r16 = 1000000(0xf4240, double:4.940656E-318)
            if (r13 == 0) goto L11a
            if (r13 == r6) goto Lf9
            r18 = r6
            r6 = 2
            if (r13 != r6) goto Lf3
            r6 = 5
            r0 = 8
            if (r3 != r6) goto Lc4
            r6 = 500000(0x7a120, float:7.00649E-40)
        Lc2:
            r7 = -1
            goto Lce
        Lc4:
            if (r3 != r0) goto Lca
            r6 = 1000000(0xf4240, float:1.401298E-39)
            goto Lc2
        Lca:
            r6 = 250000(0x3d090, float:3.50325E-40)
            goto Lc2
        Lce:
            if (r15 == r7) goto Ld7
            java.math.RoundingMode r7 = java.math.RoundingMode.CEILING
            int r0 = Wf.b.b(r15, r0)
            goto Le7
        Ld7:
            int r0 = Z3.q.b(r3)
            r7 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r0 == r7) goto Le3
            r7 = r18
            goto Le4
        Le3:
            r7 = 0
        Le4:
            F3.m.y(r7)
        Le7:
            long r6 = (long) r6
            r19 = r4
            long r4 = (long) r0
            long r6 = r6 * r4
            long r6 = r6 / r16
            int r0 = Yf.b.i1(r6)
            goto L144
        Lf3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        Lf9:
            r19 = r4
            r18 = r6
            int r0 = Z3.q.b(r3)
            r7 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r0 == r7) goto L109
            r4 = r18
            goto L10a
        L109:
            r4 = 0
        L10a:
            F3.m.y(r4)
            r4 = 50000000(0x2faf080, float:3.6872239E-37)
            long r4 = (long) r4
            long r6 = (long) r0
            long r4 = r4 * r6
            long r4 = r4 / r16
            int r0 = Yf.b.i1(r4)
            goto L144
        L11a:
            r19 = r4
            r18 = r6
            int r0 = r9 * 4
            r4 = 250000(0x3d090, float:3.50325E-40)
            long r4 = (long) r4
            long r6 = (long) r2
            long r4 = r4 * r6
            r21 = r4
            long r4 = (long) r12
            long r21 = r21 * r4
            long r21 = r21 / r16
            int r15 = Yf.b.i1(r21)
            r21 = r4
            r4 = 750000(0xb71b0, float:1.050974E-39)
            long r4 = (long) r4
            long r4 = r4 * r6
            long r4 = r4 * r21
            long r4 = r4 / r16
            int r4 = Yf.b.i1(r4)
            int r0 = C3.d0.j(r0, r15, r4)
        L144:
            double r4 = (double) r0
            double r4 = r4 * r19
            int r0 = (int) r4
            int r0 = java.lang.Math.max(r9, r0)
            int r0 = r0 + r12
            int r0 = r0 + (-1)
            int r0 = r0 / r12
            int r9 = r0 * r12
        L152:
            K3.i$f$a r0 = new K3.i$f$a
            r0.<init>()
            z3.f r4 = p509z3.C7043f.f86736i
            r7 = -1
            r0.f10394i = r7
            r0.f10387b = r2
            r0.f10388c = r11
            r0.f10386a = r3
            r0.f10391f = r9
            int r2 = r1.f10355e
            r0.f10393h = r2
            r0.f10392g = r8
            r2 = r18
            if (r13 != r2) goto L170
            r6 = r2
            goto L171
        L170:
            r6 = 0
        L171:
            r0.f10390e = r6
            boolean r2 = r1.f10357g
            r0.f10389d = r2
            r0.f10395j = r14
            r0.f10396k = r10
            int r1 = r1.f10356f
            r0.f10394i = r1
            K3.i$f r1 = new K3.i$f
            r1.<init>(r0)
            return r1
        L185:
            K3.i$a r0 = new K3.i$a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to configure passthrough for: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r1.getClass()
            r0.<init>(r1)
            throw r0
    }

    @Override // K3.InterfaceC1606i
    public final void e(C3.Q r1) {
            r0 = this;
            r0.f10145g = r1
            return
    }

    public final void f(K3.InterfaceC1606i.b r9) {
            r8 = this;
            r0 = 0
            r8.g()
            K3.c r1 = r8.f10147i
            r2 = 0
            java.lang.String r3 = "android.media.action.HDMI_AUDIO_PLUG"
            android.media.AudioDeviceInfo r4 = r9.f10353c
            z3.f r9 = r9.f10352b
            if (r1 != 0) goto L7e
            android.content.Context r5 = r8.f10139a
            if (r5 == 0) goto L7e
            K3.c r1 = new K3.c
            J4.j1 r6 = new J4.j1
            r6.<init>(r8)
            r1.<init>(r5, r6, r9, r4)
            r8.f10147i = r1
            boolean r9 = r1.f10336k
            if (r9 == 0) goto L29
            K3.a r9 = r1.f10333h
            r9.getClass()
            goto L7b
        L29:
            r9 = 1
            r1.f10336k = r9
            K3.c$b r9 = r1.f10331f
            if (r9 == 0) goto L37
            android.content.ContentResolver r4 = r9.f10338a
            android.net.Uri r5 = r9.f10339b
            r4.registerContentObserver(r5, r0, r9)
        L37:
            android.content.Context r9 = r1.f10326a
            android.media.AudioManager r4 = A3.j.a(r9)
            android.os.Handler r5 = r1.f10328c
            K3.c$a r6 = r1.f10329d
            r4.registerAudioDeviceCallback(r6, r5)
            int r4 = android.os.Build.VERSION.SDK_INT
            r6 = 32
            if (r4 < r6) goto L62
            W3.j r4 = r1.f10332g
            if (r4 != 0) goto L62
            boolean r4 = C3.d0.L(r9)
            W3.j r6 = new W3.j
            K3.b r7 = new K3.b
            r7.<init>(r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r6.<init>(r9, r7, r0)
            r1.f10332g = r6
        L62:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            r0.<init>(r3)
            K3.c$c r3 = r1.f10330e
            android.content.Intent r0 = r9.registerReceiver(r3, r0, r2, r5)
            Uf.l0 r2 = r1.a()
            z3.f r3 = r1.f10335j
            android.media.AudioDeviceInfo r4 = r1.f10334i
            K3.a r9 = K3.C1598a.b(r9, r0, r3, r4, r2)
            r1.f10333h = r9
        L7b:
            r8.f10146h = r9
            goto Lce
        L7e:
            if (r1 == 0) goto Lce
            if (r4 == 0) goto La7
            android.media.AudioDeviceInfo r0 = r1.f10334i
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L8b
            goto La7
        L8b:
            r1.f10334i = r4
            z3.f r0 = r1.f10335j
            Uf.l0 r5 = r1.a()
            Uf.l0 r6 = K3.C1598a.f10312e
            android.content.IntentFilter r6 = new android.content.IntentFilter
            r6.<init>(r3)
            android.content.Context r7 = r1.f10326a
            android.content.Intent r6 = r7.registerReceiver(r2, r6)
            K3.a r0 = K3.C1598a.b(r7, r6, r0, r4, r5)
            r1.b(r0)
        La7:
            K3.c r0 = r8.f10147i
            z3.f r1 = r0.f10335j
            boolean r1 = java.util.Objects.equals(r9, r1)
            if (r1 == 0) goto Lb2
            goto Lce
        Lb2:
            r0.f10335j = r9
            android.media.AudioDeviceInfo r1 = r0.f10334i
            Uf.l0 r4 = r0.a()
            Uf.l0 r5 = K3.C1598a.f10312e
            android.content.IntentFilter r5 = new android.content.IntentFilter
            r5.<init>(r3)
            android.content.Context r3 = r0.f10326a
            android.content.Intent r2 = r3.registerReceiver(r2, r5)
            K3.a r9 = K3.C1598a.b(r3, r2, r9, r1, r4)
            r0.b(r9)
        Lce:
            K3.a r8 = r8.f10146h
            r8.getClass()
            return
    }

    public final void g() {
            r4 = this;
            android.content.Context r0 = r4.f10139a
            if (r0 != 0) goto L5
            return
        L5:
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = r4.f10148j
            if (r1 == 0) goto L12
            if (r1 != r0) goto L10
            goto L12
        L10:
            r2 = 0
            goto L13
        L12:
            r2 = 1
        L13:
            java.lang.String r3 = "null"
            if (r1 != 0) goto L19
            r1 = r3
            goto L21
        L19:
            java.lang.Thread r1 = r1.getThread()
            java.lang.String r1 = r1.getName()
        L21:
            if (r0 != 0) goto L24
            goto L2c
        L24:
            java.lang.Thread r3 = r0.getThread()
            java.lang.String r3 = r3.getName()
        L2c:
            if (r2 == 0) goto L31
            r4.f10148j = r0
            return
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r3}
            java.lang.String r1 = "AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s"
            java.lang.String r0 = Bd.c.k(r1, r0)
            r4.<init>(r0)
            throw r4
    }

    @Override // K3.InterfaceC1606i
    public final void release() {
            r5 = this;
            C3.w<K3.i$e> r0 = r5.f10144f
            if (r0 == 0) goto L7
            r0.d()
        L7:
            K3.c r5 = r5.f10147i
            if (r5 == 0) goto L4e
            boolean r0 = r5.f10336k
            if (r0 != 0) goto L10
            goto L4e
        L10:
            r0 = 0
            r5.f10333h = r0
            android.content.Context r1 = r5.f10326a
            android.media.AudioManager r2 = A3.j.a(r1)
            K3.c$a r3 = r5.f10329d
            r2.unregisterAudioDeviceCallback(r3)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 32
            if (r2 < r3) goto L3d
            W3.j r2 = r5.f10332g
            if (r2 == 0) goto L3d
            android.media.Spatializer r3 = r2.f24737a
            if (r3 == 0) goto L3b
            W3.j$a r4 = r2.f24740d
            if (r4 == 0) goto L3b
            android.os.Handler r2 = r2.f24739c
            if (r2 != 0) goto L35
            goto L3b
        L35:
            W3.g.a(r3, r4)
            r2.removeCallbacksAndMessages(r0)
        L3b:
            r5.f10332g = r0
        L3d:
            K3.c$c r0 = r5.f10330e
            r1.unregisterReceiver(r0)
            K3.c$b r0 = r5.f10331f
            if (r0 == 0) goto L4b
            android.content.ContentResolver r1 = r0.f10338a
            r1.unregisterContentObserver(r0)
        L4b:
            r0 = 0
            r5.f10336k = r0
        L4e:
            return
    }
}
