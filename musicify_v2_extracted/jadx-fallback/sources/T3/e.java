package T3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.media3.exoplayer.a implements android.os.Handler.Callback {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p450w4.a f20818U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final H3.f f20819V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public T3.a f20820W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final T3.d.a f20821X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f20822Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f20823Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p450w4.i f20824a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p450w4.l f20825b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public p450w4.m f20826c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public p450w4.m f20827d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f20828e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.os.Handler f20829f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final androidx.media3.exoplayer.c.b f20830g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final I3.C1281b0 f20831h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f20832i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f20833j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public p509z3.r f20834k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f20835l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f20836m0;

    public e(androidx.media3.exoplayer.c.b r3, android.os.Looper r4) {
            r2 = this;
            T3.d$a r0 = T3.d.f20816a
            r1 = 3
            r2.<init>(r1)
            r2.f20830g0 = r3
            if (r4 != 0) goto Lc
            r3 = 0
            goto L13
        Lc:
            int r3 = C3.d0.f1720a
            android.os.Handler r3 = new android.os.Handler
            r3.<init>(r4, r2)
        L13:
            r2.f20829f0 = r3
            r2.f20821X = r0
            w4.a r3 = new w4.a
            r3.<init>()
            r2.f20818U = r3
            H3.f r3 = new H3.f
            r4 = 1
            r3.<init>(r4)
            r2.f20819V = r3
            I3.b0 r3 = new I3.b0
            r3.<init>()
            r2.f20831h0 = r3
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f20836m0 = r3
            r2.f20835l0 = r3
            return
    }

    public final long A() {
            r4 = this;
            int r0 = r4.f20828e0
            r1 = -1
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 != r1) goto Lb
            return r2
        Lb:
            w4.m r0 = r4.f20826c0
            r0.getClass()
            int r0 = r4.f20828e0
            w4.m r1 = r4.f20826c0
            int r1 = r1.getEventTimeCount()
            if (r0 < r1) goto L1b
            return r2
        L1b:
            w4.m r0 = r4.f20826c0
            int r4 = r4.f20828e0
            long r0 = r0.getEventTime(r4)
            return r0
    }

    public final long B(long r3) {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            F3.m.y(r0)
            long r0 = r2.l
            long r3 = r3 - r0
            return r3
    }

    public final void C() {
            r7 = this;
            r0 = 1
            r7.f20822Y = r0
            z3.r r1 = r7.f20834k0
            r1.getClass()
            T3.d$a r2 = r7.f20821X
            r2.getClass()
            java.lang.String r3 = r1.f86915o
            if (r3 == 0) goto L4d
            int r4 = r1.f86890L
            r5 = -1
            int r6 = r3.hashCode()
            switch(r6) {
                case 930165504: goto L31;
                case 1566015601: goto L28;
                case 1566016562: goto L1d;
                default: goto L1b;
            }
        L1b:
            r0 = r5
            goto L3b
        L1d:
            java.lang.String r0 = "application/cea-708"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L26
            goto L1b
        L26:
            r0 = 2
            goto L3b
        L28:
            java.lang.String r6 = "application/cea-608"
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L3b
            goto L1b
        L31:
            java.lang.String r0 = "application/x-mp4-cea-608"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L3a
            goto L1b
        L3a:
            r0 = 0
        L3b:
            switch(r0) {
                case 0: goto L47;
                case 1: goto L47;
                case 2: goto L3f;
                default: goto L3e;
            }
        L3e:
            goto L4d
        L3f:
            x4.b r0 = new x4.b
            java.util.List<byte[]> r1 = r1.f86918r
            r0.<init>(r4, r1)
            goto L6c
        L47:
            x4.a r0 = new x4.a
            r0.<init>(r4)
            goto L6c
        L4d:
            w4.e r0 = r2.f20817b
            boolean r2 = r0.a(r1)
            if (r2 == 0) goto L74
            w4.n r0 = r0.c(r1)
            T3.b r1 = new T3.b
            java.lang.Class r2 = r0.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "Decoder"
            r2.concat(r3)
            r1.<init>(r0)
            r0 = r1
        L6c:
            r7.f20824a0 = r0
            long r1 = r7.f31658x
            r0.a(r1)
            return
        L74:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Attempted to create decoder for unsupported MIME type: "
            java.lang.String r0 = A.b.e(r0, r3)
            r7.<init>(r0)
            throw r7
    }

    public final void D() {
            r2 = this;
            r0 = 0
            r2.f20825b0 = r0
            r1 = -1
            r2.f20828e0 = r1
            w4.m r1 = r2.f20826c0
            if (r1 == 0) goto Lf
            r1.n()
            r2.f20826c0 = r0
        Lf:
            w4.m r1 = r2.f20827d0
            if (r1 == 0) goto L18
            r1.n()
            r2.f20827d0 = r0
        L18:
            return
    }

    @Override // androidx.media3.exoplayer.k
    public final int a(p509z3.r r3) {
            r2 = this;
            java.lang.String r0 = r3.f86915o
            java.lang.String r1 = "application/x-media3-cues"
            boolean r0 = java.util.Objects.equals(r0, r1)
            r1 = 0
            if (r0 != 0) goto L44
            T3.d$a r2 = r2.f20821X
            r2.getClass()
            w4.e r2 = r2.f20817b
            boolean r2 = r2.a(r3)
            if (r2 != 0) goto L44
            java.lang.String r2 = r3.f86915o
            java.lang.String r0 = "application/cea-608"
            boolean r0 = java.util.Objects.equals(r2, r0)
            if (r0 != 0) goto L44
            java.lang.String r0 = "application/x-mp4-cea-608"
            boolean r0 = java.util.Objects.equals(r2, r0)
            if (r0 != 0) goto L44
            java.lang.String r0 = "application/cea-708"
            boolean r0 = java.util.Objects.equals(r2, r0)
            if (r0 == 0) goto L33
            goto L44
        L33:
            boolean r2 = p509z3.A.l(r2)
            if (r2 == 0) goto L3f
            r2 = 1
            int r2 = androidx.media3.exoplayer.k.e(r2, r1, r1, r1)
            return r2
        L3f:
            int r2 = androidx.media3.exoplayer.k.e(r1, r1, r1, r1)
            return r2
        L44:
            int r2 = r3.f86894P
            if (r2 != 0) goto L4a
            r2 = 4
            goto L4b
        L4a:
            r2 = 2
        L4b:
            int r2 = androidx.media3.exoplayer.k.e(r2, r1, r1, r1)
            return r2
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = "TextRenderer"
            return r0
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r6) {
            r5 = this;
            int r0 = r6.what
            r1 = 1
            if (r0 != r1) goto L2c
            java.lang.Object r6 = r6.obj
            B3.c r6 = (B3.c) r6
            Uf.l0 r0 = r6.f872a
            androidx.media3.exoplayer.c$b r5 = r5.f20830g0
            androidx.media3.exoplayer.c r2 = r5.f31752a
            C3.w<z3.F$c> r2 = r2.f31732m
            C2.b r3 = new C2.b
            r4 = 2
            r3.<init>(r0, r4)
            r0 = 27
            r2.f(r0, r3)
            androidx.media3.exoplayer.c r5 = r5.f31752a
            r5.f31716d0 = r6
            G4.M r2 = new G4.M
            r3 = 1
            r2.<init>(r6, r3)
            C3.w<z3.F$c> r5 = r5.f31732m
            r5.f(r0, r2)
            return r1
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>()
            throw r5
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final boolean isEnded() {
            r0 = this;
            boolean r0 = r0.f20833j0
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
            r6 = this;
            z3.r r0 = r6.f20834k0
            r1 = 1
            if (r0 != 0) goto L6
            goto L66
        L6:
            java.lang.String r0 = r0.f86915o
            java.lang.String r2 = "application/x-media3-cues"
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 == 0) goto L26
            T3.a r0 = r6.f20820W
            r0.getClass()
            long r2 = r6.f20835l0
            long r2 = r0.d(r2)
            r4 = -9223372036854775808
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L22
            goto L66
        L22:
            r6.maybeThrowStreamError()     // Catch: java.io.IOException -> L67
            return r1
        L26:
            boolean r0 = r6.f20833j0
            if (r0 != 0) goto L67
            boolean r0 = r6.f20832i0
            if (r0 == 0) goto L66
            w4.m r0 = r6.f20826c0
            long r2 = r6.f20835l0
            if (r0 == 0) goto L48
            int r4 = r0.getEventTimeCount()
            if (r4 <= 0) goto L48
            int r4 = r0.getEventTimeCount()
            int r4 = r4 - r1
            long r4 = r0.getEventTime(r4)
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L48
            goto L66
        L48:
            w4.m r0 = r6.f20827d0
            long r2 = r6.f20835l0
            if (r0 == 0) goto L62
            int r4 = r0.getEventTimeCount()
            if (r4 <= 0) goto L62
            int r4 = r0.getEventTimeCount()
            int r4 = r4 - r1
            long r4 = r0.getEventTime(r4)
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L62
            goto L66
        L62:
            w4.l r6 = r6.f20825b0
            if (r6 != 0) goto L67
        L66:
            return r1
        L67:
            r6 = 0
            return r6
    }

    @Override // androidx.media3.exoplayer.a
    public final void p() {
            r9 = this;
            r0 = 0
            r9.f20834k0 = r0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9.f20836m0 = r1
            B3.c r3 = new B3.c
            Uf.l0 r4 = Uf.l0.f22820e
            long r5 = r9.f20835l0
            long r5 = r9.B(r5)
            r3.<init>(r5, r4)
            android.os.Handler r4 = r9.f20829f0
            if (r4 == 0) goto L24
            r5 = 1
            android.os.Message r3 = r4.obtainMessage(r5, r3)
            r3.sendToTarget()
            goto L46
        L24:
            androidx.media3.exoplayer.c$b r4 = r9.f20830g0
            androidx.media3.exoplayer.c r5 = r4.f31752a
            C3.w<z3.F$c> r5 = r5.f31732m
            C2.b r6 = new C2.b
            Uf.l0 r7 = r3.f872a
            r8 = 2
            r6.<init>(r7, r8)
            r7 = 27
            r5.f(r7, r6)
            androidx.media3.exoplayer.c r4 = r4.f31752a
            r4.f31716d0 = r3
            G4.M r5 = new G4.M
            r6 = 1
            r5.<init>(r3, r6)
            C3.w<z3.F$c> r3 = r4.f31732m
            r3.f(r7, r5)
        L46:
            r9.f20835l0 = r1
            w4.i r1 = r9.f20824a0
            if (r1 == 0) goto L5c
            r9.D()
            w4.i r1 = r9.f20824a0
            r1.getClass()
            r1.release()
            r9.f20824a0 = r0
            r0 = 0
            r9.f20823Z = r0
        L5c:
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void r(long r3, boolean r5, boolean r6) {
            r2 = this;
            r2.f20835l0 = r3
            T3.a r3 = r2.f20820W
            if (r3 == 0) goto L9
            r3.clear()
        L9:
            B3.c r3 = new B3.c
            Uf.l0 r4 = Uf.l0.f22820e
            long r5 = r2.f20835l0
            long r5 = r2.B(r5)
            r3.<init>(r5, r4)
            android.os.Handler r4 = r2.f20829f0
            if (r4 == 0) goto L23
            r5 = 1
            android.os.Message r3 = r4.obtainMessage(r5, r3)
            r3.sendToTarget()
            goto L45
        L23:
            androidx.media3.exoplayer.c$b r4 = r2.f20830g0
            androidx.media3.exoplayer.c r5 = r4.f31752a
            C3.w<z3.F$c> r5 = r5.f31732m
            C2.b r6 = new C2.b
            Uf.l0 r0 = r3.f872a
            r1 = 2
            r6.<init>(r0, r1)
            r0 = 27
            r5.f(r0, r6)
            androidx.media3.exoplayer.c r4 = r4.f31752a
            r4.f31716d0 = r3
            G4.M r5 = new G4.M
            r6 = 1
            r5.<init>(r3, r6)
            C3.w<z3.F$c> r3 = r4.f31732m
            r3.f(r0, r5)
        L45:
            r3 = 0
            r2.f20832i0 = r3
            r2.f20833j0 = r3
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f20836m0 = r4
            z3.r r4 = r2.f20834k0
            if (r4 == 0) goto L87
            java.lang.String r4 = r4.f86915o
            java.lang.String r5 = "application/x-media3-cues"
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 != 0) goto L87
            int r4 = r2.f20823Z
            if (r4 == 0) goto L77
            r2.D()
            w4.i r4 = r2.f20824a0
            r4.getClass()
            r4.release()
            r4 = 0
            r2.f20824a0 = r4
            r2.f20823Z = r3
            r2.C()
            return
        L77:
            r2.D()
            w4.i r3 = r2.f20824a0
            r3.getClass()
            r3.flush()
            long r4 = r2.f31658x
            r3.a(r4)
        L87:
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void render(long r19, long r21) {
            r18 = this;
            r1 = r18
            r2 = r19
            r4 = 2
            r5 = 1
            boolean r0 = r1.f31643H
            if (r0 == 0) goto L1e
            long r6 = r1.f20836m0
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 == 0) goto L1e
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 < 0) goto L1e
            r1.D()
            r1.f20833j0 = r5
        L1e:
            boolean r0 = r1.f20833j0
            if (r0 == 0) goto L24
            goto L353
        L24:
            z3.r r0 = r1.f20834k0
            r0.getClass()
            java.lang.String r0 = r0.f86915o
            java.lang.String r6 = "application/x-media3-cues"
            boolean r0 = java.util.Objects.equals(r0, r6)
            androidx.media3.exoplayer.c$b r7 = r1.f20830g0
            android.os.Handler r8 = r1.f20829f0
            r9 = 0
            r10 = 4
            r11 = -4
            I3.b0 r12 = r1.f20831h0
            if (r0 == 0) goto L132
            T3.a r0 = r1.f20820W
            r0.getClass()
            boolean r0 = r1.f20832i0
            if (r0 == 0) goto L47
            goto Lce
        L47:
            H3.f r0 = r1.f20819V
            int r12 = r1.y(r12, r0, r9)
            if (r12 == r11) goto L51
            goto Lce
        L51:
            boolean r10 = r0.e(r10)
            if (r10 == 0) goto L5a
            r1.f20832i0 = r5
            goto Lce
        L5a:
            r0.p()
            java.nio.ByteBuffer r10 = r0.f6068d
            r10.getClass()
            long r13 = r0.f6070f
            byte[] r11 = r10.array()
            int r12 = r10.arrayOffset()
            int r10 = r10.limit()
            w4.a r15 = r1.f20818U
            r15.getClass()
            android.os.Parcel r15 = android.os.Parcel.obtain()
            r15.unmarshall(r11, r12, r10)
            r15.setDataPosition(r9)
            java.lang.Class<android.os.Bundle> r10 = android.os.Bundle.class
            java.lang.ClassLoader r10 = r10.getClassLoader()
            android.os.Bundle r10 = r15.readBundle(r10)
            r15.recycle()
            java.lang.String r11 = "c"
            java.util.ArrayList r11 = r10.getParcelableArrayList(r11)
            r11.getClass()
            w4.c r12 = new w4.c
            Uf.E$b r15 = Uf.E.f22670b
            Uf.E$a r15 = new Uf.E$a
            r15.<init>()
        L9e:
            int r6 = r11.size()
            if (r9 >= r6) goto Lb6
            java.lang.Object r6 = r11.get(r9)
            android.os.Bundle r6 = (android.os.Bundle) r6
            r6.getClass()
            B3.a r6 = B3.a.b(r6)
            r15.c(r6)
            int r9 = r9 + r5
            goto L9e
        Lb6:
            Uf.l0 r6 = r15.g()
            java.lang.String r9 = "d"
            long r15 = r10.getLong(r9)
            r11 = r12
            r12 = r6
            r11.<init>(r12, r13, r15)
            r0.g()
            T3.a r0 = r1.f20820W
            boolean r9 = r0.c(r11, r2)
        Lce:
            T3.a r0 = r1.f20820W
            long r10 = r1.f20835l0
            long r10 = r0.d(r10)
            r12 = -9223372036854775808
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 != 0) goto Le4
            boolean r6 = r1.f20832i0
            if (r6 == 0) goto Le4
            if (r9 != 0) goto Le4
            r1.f20833j0 = r5
        Le4:
            if (r0 == 0) goto Leb
            int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r0 > 0) goto Leb
            r9 = r5
        Leb:
            if (r9 == 0) goto L12f
            T3.a r0 = r1.f20820W
            Uf.E r0 = r0.a(r2)
            T3.a r6 = r1.f20820W
            long r9 = r6.b(r2)
            B3.c r6 = new B3.c
            long r11 = r1.B(r9)
            r6.<init>(r11, r0)
            if (r8 == 0) goto L10c
            android.os.Message r0 = r8.obtainMessage(r5, r6)
            r0.sendToTarget()
            goto L12a
        L10c:
            androidx.media3.exoplayer.c r0 = r7.f31752a
            C3.w<z3.F$c> r0 = r0.f31732m
            C2.b r8 = new C2.b
            Uf.l0 r11 = r6.f872a
            r8.<init>(r11, r4)
            r4 = 27
            r0.f(r4, r8)
            androidx.media3.exoplayer.c r0 = r7.f31752a
            r0.f31716d0 = r6
            G4.M r7 = new G4.M
            r7.<init>(r6, r5)
            C3.w<z3.F$c> r0 = r0.f31732m
            r0.f(r4, r7)
        L12a:
            T3.a r0 = r1.f20820W
            r0.e(r9)
        L12f:
            r1.f20835l0 = r2
            return
        L132:
            r1.z()
            r1.f20835l0 = r2
            w4.m r0 = r1.f20827d0
            java.lang.String r6 = "Subtitle decoding failed. streamFormat="
            r13 = 0
            if (r0 != 0) goto L1af
            w4.i r0 = r1.f20824a0
            r0.getClass()
            r0.setPositionUs(r2)
            w4.i r0 = r1.f20824a0     // Catch: p450w4.j -> L154
            r0.getClass()     // Catch: p450w4.j -> L154
            java.lang.Object r0 = r0.dequeueOutputBuffer()     // Catch: p450w4.j -> L154
            w4.m r0 = (p450w4.m) r0     // Catch: p450w4.j -> L154
            r1.f20827d0 = r0     // Catch: p450w4.j -> L154
            goto L1af
        L154:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            z3.r r3 = r1.f20834k0
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            C3.C1005x.e(r2, r0)
            B3.c r0 = new B3.c
            Uf.l0 r2 = Uf.l0.f22820e
            long r10 = r1.f20835l0
            long r10 = r1.B(r10)
            r0.<init>(r10, r2)
            if (r8 == 0) goto L17d
            android.os.Message r0 = r8.obtainMessage(r5, r0)
            r0.sendToTarget()
            goto L19b
        L17d:
            androidx.media3.exoplayer.c r2 = r7.f31752a
            C3.w<z3.F$c> r2 = r2.f31732m
            C2.b r3 = new C2.b
            Uf.l0 r6 = r0.f872a
            r3.<init>(r6, r4)
            r4 = 27
            r2.f(r4, r3)
            androidx.media3.exoplayer.c r2 = r7.f31752a
            r2.f31716d0 = r0
            G4.M r3 = new G4.M
            r3.<init>(r0, r5)
            C3.w<z3.F$c> r0 = r2.f31732m
            r0.f(r4, r3)
        L19b:
            r1.D()
            w4.i r0 = r1.f20824a0
            r0.getClass()
            r0.release()
            r1.f20824a0 = r13
            r1.f20823Z = r9
            r1.C()
            goto L353
        L1af:
            int r0 = r1.f31655h
            if (r0 == r4) goto L1b5
            goto L353
        L1b5:
            w4.m r0 = r1.f20826c0
            if (r0 == 0) goto L1cd
            long r14 = r1.A()
            r0 = r9
        L1be:
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 > 0) goto L1ce
            int r0 = r1.f20828e0
            int r0 = r0 + r5
            r1.f20828e0 = r0
            long r14 = r1.A()
            r0 = r5
            goto L1be
        L1cd:
            r0 = r9
        L1ce:
            w4.m r14 = r1.f20827d0
            if (r14 == 0) goto L1fd
            boolean r15 = r14.e(r10)
            if (r15 == 0) goto L205
            if (r0 != 0) goto L1fd
            long r14 = r1.A()
            r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 != 0) goto L1fd
            int r14 = r1.f20823Z
            if (r14 != r4) goto L1ff
            r1.D()
            w4.i r14 = r1.f20824a0
            r14.getClass()
            r14.release()
            r1.f20824a0 = r13
            r1.f20823Z = r9
            r1.C()
        L1fd:
            r15 = r12
            goto L21e
        L1ff:
            r1.D()
            r1.f20833j0 = r5
            goto L1fd
        L205:
            r15 = r12
            long r11 = r14.f6073b
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 > 0) goto L21e
            w4.m r0 = r1.f20826c0
            if (r0 == 0) goto L213
            r0.n()
        L213:
            int r0 = r14.getNextEventTimeIndex(r2)
            r1.f20828e0 = r0
            r1.f20826c0 = r14
            r1.f20827d0 = r13
            r0 = r5
        L21e:
            if (r0 == 0) goto L288
            w4.m r0 = r1.f20826c0
            r0.getClass()
            w4.m r0 = r1.f20826c0
            int r0 = r0.getNextEventTimeIndex(r2)
            if (r0 == 0) goto L24d
            w4.m r11 = r1.f20826c0
            int r11 = r11.getEventTimeCount()
            if (r11 != 0) goto L236
            goto L24d
        L236:
            r11 = -1
            if (r0 != r11) goto L245
            w4.m r0 = r1.f20826c0
            int r11 = r0.getEventTimeCount()
            int r11 = r11 - r5
            long r11 = r0.getEventTime(r11)
            goto L251
        L245:
            w4.m r11 = r1.f20826c0
            int r0 = r0 - r5
            long r11 = r11.getEventTime(r0)
            goto L251
        L24d:
            w4.m r0 = r1.f20826c0
            long r11 = r0.f6073b
        L251:
            long r11 = r1.B(r11)
            B3.c r0 = new B3.c
            w4.m r14 = r1.f20826c0
            java.util.List r2 = r14.getCues(r2)
            r0.<init>(r11, r2)
            if (r8 == 0) goto L26a
            android.os.Message r0 = r8.obtainMessage(r5, r0)
            r0.sendToTarget()
            goto L288
        L26a:
            androidx.media3.exoplayer.c r2 = r7.f31752a
            C3.w<z3.F$c> r2 = r2.f31732m
            C2.b r3 = new C2.b
            Uf.l0 r11 = r0.f872a
            r3.<init>(r11, r4)
            r11 = 27
            r2.f(r11, r3)
            androidx.media3.exoplayer.c r2 = r7.f31752a
            r2.f31716d0 = r0
            G4.M r3 = new G4.M
            r3.<init>(r0, r5)
            C3.w<z3.F$c> r0 = r2.f31732m
            r0.f(r11, r3)
        L288:
            int r0 = r1.f20823Z
            if (r0 != r4) goto L28e
            goto L353
        L28e:
            boolean r0 = r1.f20832i0     // Catch: p450w4.j -> L2a8
            if (r0 != 0) goto L353
            w4.l r0 = r1.f20825b0     // Catch: p450w4.j -> L2a8
            if (r0 != 0) goto L2aa
            w4.i r0 = r1.f20824a0     // Catch: p450w4.j -> L2a8
            r0.getClass()     // Catch: p450w4.j -> L2a8
            java.lang.Object r0 = r0.dequeueInputBuffer()     // Catch: p450w4.j -> L2a8
            w4.l r0 = (p450w4.l) r0     // Catch: p450w4.j -> L2a8
            if (r0 != 0) goto L2a5
            goto L353
        L2a5:
            r1.f20825b0 = r0     // Catch: p450w4.j -> L2a8
            goto L2aa
        L2a8:
            r0 = move-exception
            goto L2fb
        L2aa:
            int r2 = r1.f20823Z     // Catch: p450w4.j -> L2a8
            if (r2 != r5) goto L2bd
            r0.f6053a = r10     // Catch: p450w4.j -> L2a8
            w4.i r2 = r1.f20824a0     // Catch: p450w4.j -> L2a8
            r2.getClass()     // Catch: p450w4.j -> L2a8
            r2.b(r0)     // Catch: p450w4.j -> L2a8
            r1.f20825b0 = r13     // Catch: p450w4.j -> L2a8
            r1.f20823Z = r4     // Catch: p450w4.j -> L2a8
            return
        L2bd:
            int r2 = r1.y(r15, r0, r9)     // Catch: p450w4.j -> L2a8
            r3 = -4
            if (r2 != r3) goto L2f7
            boolean r2 = r0.e(r10)     // Catch: p450w4.j -> L2a8
            if (r2 == 0) goto L2cf
            r1.f20832i0 = r5     // Catch: p450w4.j -> L2a8
            r1.f20822Y = r9     // Catch: p450w4.j -> L2a8
            goto L2e8
        L2cf:
            java.lang.Object r2 = r15.f7018b     // Catch: p450w4.j -> L2a8
            z3.r r2 = (p509z3.r) r2     // Catch: p450w4.j -> L2a8
            if (r2 != 0) goto L2d7
            goto L353
        L2d7:
            long r11 = r2.f86920t     // Catch: p450w4.j -> L2a8
            r0.f80230j = r11     // Catch: p450w4.j -> L2a8
            r0.p()     // Catch: p450w4.j -> L2a8
            boolean r2 = r1.f20822Y     // Catch: p450w4.j -> L2a8
            boolean r11 = r0.e(r5)     // Catch: p450w4.j -> L2a8
            r11 = r11 ^ r5
            r2 = r2 & r11
            r1.f20822Y = r2     // Catch: p450w4.j -> L2a8
        L2e8:
            boolean r2 = r1.f20822Y     // Catch: p450w4.j -> L2a8
            if (r2 != 0) goto L28e
            w4.i r2 = r1.f20824a0     // Catch: p450w4.j -> L2a8
            r2.getClass()     // Catch: p450w4.j -> L2a8
            r2.b(r0)     // Catch: p450w4.j -> L2a8
            r1.f20825b0 = r13     // Catch: p450w4.j -> L2a8
            goto L28e
        L2f7:
            r0 = -3
            if (r2 != r0) goto L28e
            goto L353
        L2fb:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            z3.r r3 = r1.f20834k0
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            C3.C1005x.e(r2, r0)
            B3.c r0 = new B3.c
            Uf.l0 r2 = Uf.l0.f22820e
            long r10 = r1.f20835l0
            long r10 = r1.B(r10)
            r0.<init>(r10, r2)
            if (r8 == 0) goto L323
            android.os.Message r0 = r8.obtainMessage(r5, r0)
            r0.sendToTarget()
            goto L341
        L323:
            androidx.media3.exoplayer.c r2 = r7.f31752a
            C3.w<z3.F$c> r2 = r2.f31732m
            C2.b r3 = new C2.b
            Uf.l0 r6 = r0.f872a
            r3.<init>(r6, r4)
            r4 = 27
            r2.f(r4, r3)
            androidx.media3.exoplayer.c r2 = r7.f31752a
            r2.f31716d0 = r0
            G4.M r3 = new G4.M
            r3.<init>(r0, r5)
            C3.w<z3.F$c> r0 = r2.f31732m
            r0.f(r4, r3)
        L341:
            r1.D()
            w4.i r0 = r1.f20824a0
            r0.getClass()
            r0.release()
            r1.f20824a0 = r13
            r1.f20823Z = r9
            r1.C()
        L353:
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void w(p509z3.r[] r1, long r2, long r4, R3.InterfaceC1871v.b r6) {
            r0 = this;
            r2 = 0
            r1 = r1[r2]
            r0.f20834k0 = r1
            java.lang.String r1 = r1.f86915o
            java.lang.String r2 = "application/x-media3-cues"
            boolean r1 = java.util.Objects.equals(r1, r2)
            r2 = 1
            if (r1 != 0) goto L1e
            r0.z()
            w4.i r1 = r0.f20824a0
            if (r1 == 0) goto L1a
            r0.f20823Z = r2
            return
        L1a:
            r0.C()
            return
        L1e:
            z3.r r1 = r0.f20834k0
            int r1 = r1.f86891M
            if (r1 != r2) goto L2a
            T3.c r1 = new T3.c
            r1.<init>()
            goto L2f
        L2a:
            Dg.i r1 = new Dg.i
            r1.<init>()
        L2f:
            r0.f20820W = r1
            return
    }

    public final void z() {
            r2 = this;
            z3.r r0 = r2.f20834k0
            java.lang.String r0 = r0.f86915o
            java.lang.String r1 = "application/cea-608"
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 != 0) goto L27
            z3.r r0 = r2.f20834k0
            java.lang.String r0 = r0.f86915o
            java.lang.String r1 = "application/x-mp4-cea-608"
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 != 0) goto L27
            z3.r r0 = r2.f20834k0
            java.lang.String r0 = r0.f86915o
            java.lang.String r1 = "application/cea-708"
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L25
            goto L27
        L25:
            r0 = 0
            goto L28
        L27:
            r0 = 1
        L28:
            z3.r r2 = r2.f20834k0
            java.lang.String r2 = r2.f86915o
            if (r0 == 0) goto L2f
            return
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "application/x-media3-cues"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r1}
            java.lang.String r1 = "Legacy decoding is disabled, can't handle %s samples (expected %s)."
            java.lang.String r2 = Bd.c.k(r1, r2)
            r0.<init>(r2)
            throw r0
    }
}
