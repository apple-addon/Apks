package p394t4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f75874a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f75875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f75876b;

        public a(long r1, long r3) {
                r0 = this;
                r0.<init>()
                r0.f75875a = r1
                r0.f75876b = r3
                return
        }
    }

    /* JADX INFO: renamed from: t4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0827b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f75878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f75879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f75880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f75881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C3.K f75882f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final C3.K f75883g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f75884h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f75885i;

        public C0827b(C3.K r1, C3.K r2, boolean r3) throws p509z3.B {
                r0 = this;
                r0.<init>()
                r0.f75883g = r1
                r0.f75882f = r2
                r0.f75881e = r3
                r3 = 12
                r2.N(r3)
                int r2 = r2.E()
                r0.f75877a = r2
                r1.N(r3)
                int r2 = r1.E()
                r0.f75885i = r2
                int r1 = r1.m()
                r2 = 1
                if (r1 != r2) goto L25
                goto L26
            L25:
                r2 = 0
            L26:
                java.lang.String r1 = "first_chunk must be 1"
                Z3.q.a(r1, r2)
                r1 = -1
                r0.f75878b = r1
                return
        }

        public final boolean a() {
                r4 = this;
                int r0 = r4.f75878b
                r1 = 1
                int r0 = r0 + r1
                r4.f75878b = r0
                int r2 = r4.f75877a
                if (r0 != r2) goto Lc
                r4 = 0
                return r4
            Lc:
                boolean r0 = r4.f75881e
                C3.K r2 = r4.f75882f
                if (r0 == 0) goto L17
                long r2 = r2.G()
                goto L1b
            L17:
                long r2 = r2.C()
            L1b:
                r4.f75880d = r2
                int r0 = r4.f75878b
                int r2 = r4.f75884h
                if (r0 != r2) goto L3f
                C3.K r0 = r4.f75883g
                int r2 = r0.E()
                r4.f75879c = r2
                r2 = 4
                r0.O(r2)
                int r2 = r4.f75885i
                int r2 = r2 - r1
                r4.f75885i = r2
                if (r2 <= 0) goto L3c
                int r0 = r0.E()
                int r0 = r0 - r1
                goto L3d
            L3c:
                r0 = -1
            L3d:
                r4.f75884h = r0
            L3f:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f75886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f75887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f75888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f75889d;

        public c(java.lang.String r1, byte[] r2, long r3, long r5) {
                r0 = this;
                r0.<init>()
                r0.f75886a = r1
                r0.f75887b = r2
                r0.f75888c = r3
                r0.f75889d = r5
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t4.b.f f75890a;

        public d(t4.b.f r1) {
                r0 = this;
                r0.<init>()
                r0.f75890a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        int a();

        int getSampleCount();

        int readNextSampleSize();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f75891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f75892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f75893c;

        public f(boolean r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f75891a = r1
                r0.f75892b = r2
                r0.f75893c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p394t4.m[] f75894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p509z3.r f75895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f75896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f75897d;

        public g(int r1) {
                r0 = this;
                r0.<init>()
                t4.m[] r1 = new p394t4.m[r1]
                r0.f75894a = r1
                r1 = 0
                r0.f75897d = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements t4.b.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C3.K f75900c;

        public h(D3.d.b r4, p509z3.r r5) {
                r3 = this;
                r3.<init>()
                C3.K r4 = r4.f2551b
                r3.f75900c = r4
                r0 = 12
                r4.N(r0)
                int r0 = r4.E()
                java.lang.String r1 = r5.f86915o
                java.lang.String r2 = "audio/raw"
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L41
                int r1 = r5.f86887I
                int r1 = C3.d0.s(r1)
                int r5 = r5.f86885G
                int r1 = r1 * r5
                int r5 = r0 % r1
                if (r5 == 0) goto L41
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r2 = "Audio sample size mismatch. stsd sample size: "
                r5.<init>(r2)
                r5.append(r1)
                java.lang.String r2 = ", stsz sample size: "
                r5.append(r2)
                r5.append(r0)
                java.lang.String r5 = r5.toString()
                C3.C1005x.g(r5)
                r0 = r1
            L41:
                if (r0 != 0) goto L44
                r0 = -1
            L44:
                r3.f75898a = r0
                int r4 = r4.E()
                r3.f75899b = r4
                return
        }

        @Override // t4.b.e
        public final int a() {
                r0 = this;
                int r0 = r0.f75898a
                return r0
        }

        @Override // t4.b.e
        public final int getSampleCount() {
                r0 = this;
                int r0 = r0.f75899b
                return r0
        }

        @Override // t4.b.e
        public final int readNextSampleSize() {
                r2 = this;
                r0 = -1
                int r1 = r2.f75898a
                if (r1 != r0) goto Lc
                C3.K r2 = r2.f75900c
                int r2 = r2.E()
                return r2
            Lc:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements t4.b.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3.K f75901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f75904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f75905e;

        public i(D3.d.b r2) {
                r1 = this;
                r1.<init>()
                C3.K r2 = r2.f2551b
                r1.f75901a = r2
                r0 = 12
                r2.N(r0)
                int r0 = r2.E()
                r0 = r0 & 255(0xff, float:3.57E-43)
                r1.f75903c = r0
                int r2 = r2.E()
                r1.f75902b = r2
                return
        }

        @Override // t4.b.e
        public final int a() {
                r0 = this;
                r0 = -1
                return r0
        }

        @Override // t4.b.e
        public final int getSampleCount() {
                r0 = this;
                int r0 = r0.f75902b
                return r0
        }

        @Override // t4.b.e
        public final int readNextSampleSize() {
                r3 = this;
                r0 = 8
                C3.K r1 = r3.f75901a
                int r2 = r3.f75903c
                if (r2 != r0) goto Ld
                int r3 = r1.A()
                return r3
            Ld:
                r0 = 16
                if (r2 != r0) goto L16
                int r3 = r1.H()
                return r3
            L16:
                int r0 = r3.f75904d
                int r2 = r0 + 1
                r3.f75904d = r2
                int r0 = r0 % 2
                if (r0 != 0) goto L2b
                int r0 = r1.A()
                r3.f75905e = r0
                r3 = r0 & 240(0xf0, float:3.36E-43)
                int r3 = r3 >> 4
                return r3
            L2b:
                int r3 = r3.f75905e
                r3 = r3 & 15
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t4.b.d f75906a;

        public j(t4.b.d r1) {
                r0 = this;
                r0.<init>()
                r0.f75906a = r1
                return
        }
    }

    static {
            int r0 = C3.d0.f1720a
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r1 = "OpusHead"
            byte[] r0 = r1.getBytes(r0)
            p394t4.b.f75874a = r0
            return
    }

    public static void a(C3.K r3) {
            int r0 = r3.f1639b
            r1 = 4
            r3.O(r1)
            int r1 = r3.m()
            r2 = 1751411826(0x68646c72, float:4.3148E24)
            if (r1 == r2) goto L11
            int r0 = r0 + 4
        L11:
            r3.N(r0)
            return
    }

    public static void b(C3.K r49, int r50, int r51, int r52, int r53, java.lang.String r54, boolean r55, p509z3.C7053p r56, t4.b.g r57, int r58) throws p509z3.B {
            r0 = r49
            r1 = r50
            r2 = r51
            r3 = r52
            r4 = r54
            r5 = r56
            r6 = r57
            r14 = 2
            r15 = 1
            r7 = 16
            int r13 = r2 + 16
            r0.N(r13)
            r13 = 6
            r8 = 8
            if (r55 == 0) goto L26
            int r19 = r0.H()
            r0.O(r13)
            r10 = r19
            goto L2a
        L26:
            r0.O(r8)
            r10 = 0
        L2a:
            r11 = 4
            r20 = 21
            r21 = 268435456(0x10000000, float:2.524355E-29)
            r12 = 24
            r9 = 32
            if (r10 == 0) goto L37
            if (r10 != r15) goto L3b
        L37:
            r26 = r14
            goto La2
        L3b:
            if (r10 != r14) goto Ld31
            r0.O(r7)
            long r24 = r0.u()
            double r24 = java.lang.Double.longBitsToDouble(r24)
            r26 = r14
            long r13 = java.lang.Math.round(r24)
            int r10 = (int) r13
            int r13 = r0.E()
            r0.O(r11)
            int r14 = r0.E()
            int r24 = r0.E()
            r25 = r24 & 1
            if (r25 == 0) goto L65
            r25 = r15
            goto L67
        L65:
            r25 = 0
        L67:
            r24 = r24 & 2
            if (r24 == 0) goto L6e
            r24 = r15
            goto L70
        L6e:
            r24 = 0
        L70:
            if (r25 != 0) goto L94
            if (r14 != r8) goto L76
            r14 = 3
            goto L9b
        L76:
            if (r14 != r7) goto L80
            if (r24 == 0) goto L7d
            r14 = r21
            goto L9b
        L7d:
            r14 = r26
            goto L9b
        L80:
            if (r14 != r12) goto L8a
            if (r24 == 0) goto L87
            r14 = 1342177280(0x50000000, float:8.589935E9)
            goto L9b
        L87:
            r14 = r20
            goto L9b
        L8a:
            if (r14 != r9) goto L9a
            if (r24 == 0) goto L91
            r14 = 1610612736(0x60000000, float:3.689349E19)
            goto L9b
        L91:
            r14 = 22
            goto L9b
        L94:
            if (r24 != 0) goto L9a
            if (r14 != r9) goto L9a
            r14 = r11
            goto L9b
        L9a:
            r14 = -1
        L9b:
            r0.O(r8)
            r24 = r9
            r9 = 0
            goto Lc1
        La2:
            int r13 = r0.H()
            r14 = 6
            r0.O(r14)
            int r14 = r0.B()
            r24 = r9
            int r9 = r0.f1639b
            int r9 = r9 - r11
            r0.N(r9)
            int r9 = r0.m()
            if (r10 != r15) goto Lbf
            r0.O(r7)
        Lbf:
            r10 = r14
            r14 = -1
        Lc1:
            r12 = 1935767394(0x73617762, float:1.7863284E31)
            r27 = r8
            r8 = 1935764850(0x73616d72, float:1.7860208E31)
            r11 = 1767992678(0x69616d66, float:1.7032808E25)
            if (r1 != r11) goto Ld3
            r28 = r15
            r10 = -1
            r13 = -1
            goto Le2
        Ld3:
            if (r1 != r8) goto Ldb
            r10 = 8000(0x1f40, float:1.121E-41)
        Ld7:
            r13 = r15
            r28 = r13
            goto Le2
        Ldb:
            if (r1 != r12) goto Le0
            r10 = 16000(0x3e80, float:2.2421E-41)
            goto Ld7
        Le0:
            r28 = r15
        Le2:
            int r15 = r0.f1639b
            r11 = 1701733217(0x656e6361, float:7.0359778E22)
            if (r1 != r11) goto L16d
            android.util.Pair r11 = h(r0, r2, r3)
            if (r11 == 0) goto L168
            java.lang.Object r1 = r11.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r5 != 0) goto Lfb
            r12 = 0
            goto L106
        Lfb:
            java.lang.Object r12 = r11.second
            t4.m r12 = (p394t4.m) r12
            java.lang.String r12 = r12.f76032b
            z3.p r5 = r5.a(r12)
            r12 = r5
        L106:
            if (r12 == 0) goto L15b
            r5 = 0
        L109:
            int r8 = r12.f86823d
            if (r5 >= r8) goto L15b
            z3.p$b[] r8 = r12.f86820a
            r8 = r8[r5]
            java.util.UUID r7 = p509z3.C7048k.f86768e
            r50 = r1
            java.util.UUID r1 = r8.f86825b
            boolean r1 = r7.equals(r1)
            java.lang.Object r7 = r11.second
            t4.m r7 = (p394t4.m) r7
            r56 = r1
            boolean r1 = r7.f76031a
            byte[] r8 = r8.f86828e
            if (r8 == 0) goto L12a
            r32 = r28
            goto L12c
        L12a:
            r32 = 0
        L12c:
            Z3.M$a r7 = r7.f76033c
            byte[] r7 = r7.f27996b
            r33 = r1
            r1 = 16
            byte[] r2 = new byte[r1]
            boolean r2 = java.util.Arrays.equals(r7, r2)
            if (r56 == 0) goto L152
            if (r33 == 0) goto L152
            if (r32 == 0) goto L152
            if (r2 == 0) goto L152
            byte[] r2 = p394t4.i.b(r8)
            java.lang.Object r7 = r11.second
            t4.m r7 = (p394t4.m) r7
            Z3.M$a r7 = r7.f76033c
            byte[] r7 = r7.f27996b
            r8 = 0
            java.lang.System.arraycopy(r2, r8, r7, r8, r1)
        L152:
            int r5 = r5 + 1
            r1 = r50
            r2 = r51
            r7 = 16
            goto L109
        L15b:
            r50 = r1
            t4.m[] r1 = r6.f75894a
            java.lang.Object r2 = r11.second
            t4.m r2 = (p394t4.m) r2
            r1[r58] = r2
            r1 = r50
            goto L169
        L168:
            r12 = r5
        L169:
            r0.N(r15)
            goto L16e
        L16d:
            r12 = r5
        L16e:
            java.lang.String r5 = "audio/mhm1"
            java.lang.String r7 = "audio/ac4"
            java.lang.String r8 = "audio/eac3"
            java.lang.String r11 = "audio/ac3"
            r2 = 1633889587(0x61632d33, float:2.6191674E20)
            java.lang.String r32 = "audio/raw"
            if (r1 != r2) goto L182
            r2 = r11
        L17e:
            r21 = r14
            goto L246
        L182:
            r2 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r1 != r2) goto L189
            r2 = r8
            goto L17e
        L189:
            r2 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r1 != r2) goto L190
            r2 = r7
            goto L17e
        L190:
            r2 = 1685353315(0x64747363, float:1.803728E22)
            if (r1 != r2) goto L198
            java.lang.String r2 = "audio/vnd.dts"
            goto L17e
        L198:
            r2 = 1685353320(0x64747368, float:1.8037286E22)
            if (r1 == r2) goto L242
            r2 = 1685353324(0x6474736c, float:1.803729E22)
            if (r1 != r2) goto L1a4
            goto L242
        L1a4:
            r2 = 1685353317(0x64747365, float:1.8037282E22)
            if (r1 != r2) goto L1ac
            java.lang.String r2 = "audio/vnd.dts.hd;profile=lbr"
            goto L17e
        L1ac:
            r2 = 1685353336(0x64747378, float:1.8037304E22)
            if (r1 != r2) goto L1b4
            java.lang.String r2 = "audio/vnd.dts.uhd;profile=p2"
            goto L17e
        L1b4:
            r2 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r1 != r2) goto L1bc
            java.lang.String r2 = "audio/3gpp"
            goto L17e
        L1bc:
            r2 = 1935767394(0x73617762, float:1.7863284E31)
            if (r1 != r2) goto L1c4
            java.lang.String r2 = "audio/amr-wb"
            goto L17e
        L1c4:
            r2 = 1936684916(0x736f7774, float:1.89725E31)
            if (r1 != r2) goto L1cf
        L1c9:
            r21 = r26
        L1cb:
            r2 = r32
            goto L246
        L1cf:
            r2 = 1953984371(0x74776f73, float:7.841539E31)
            if (r1 != r2) goto L1d5
            goto L1cb
        L1d5:
            r2 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r1 != r2) goto L1e1
            r2 = -1
            if (r14 != r2) goto L1de
            goto L1c9
        L1de:
            r21 = r14
            goto L1cb
        L1e1:
            r2 = 778924082(0x2e6d7032, float:5.398721E-11)
            if (r1 == r2) goto L23e
            r2 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r1 != r2) goto L1ec
            goto L23e
        L1ec:
            r2 = 1835557169(0x6d686131, float:4.4948762E27)
            if (r1 != r2) goto L1f4
            java.lang.String r2 = "audio/mha1"
            goto L17e
        L1f4:
            r2 = 1835560241(0x6d686d31, float:4.495783E27)
            if (r1 != r2) goto L1fb
            r2 = r5
            goto L17e
        L1fb:
            r2 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r1 != r2) goto L204
            java.lang.String r2 = "audio/alac"
            goto L17e
        L204:
            r2 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r1 != r2) goto L20d
            java.lang.String r2 = "audio/g711-alaw"
            goto L17e
        L20d:
            r2 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r1 != r2) goto L216
            java.lang.String r2 = "audio/g711-mlaw"
            goto L17e
        L216:
            r2 = 1332770163(0x4f707573, float:4.034229E9)
            if (r1 != r2) goto L21f
            java.lang.String r2 = "audio/opus"
            goto L17e
        L21f:
            r2 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r1 != r2) goto L228
            java.lang.String r2 = "audio/flac"
            goto L17e
        L228:
            r2 = 1835823201(0x6d6c7061, float:4.573395E27)
            if (r1 != r2) goto L231
            java.lang.String r2 = "audio/true-hd"
            goto L17e
        L231:
            r2 = 1767992678(0x69616d66, float:1.7032808E25)
            if (r1 != r2) goto L23a
            java.lang.String r2 = "audio/iamf"
            goto L17e
        L23a:
            r21 = r14
            r2 = 0
            goto L246
        L23e:
            java.lang.String r2 = "audio/mpeg"
            goto L17e
        L242:
            java.lang.String r2 = "audio/vnd.dts.hd"
            goto L17e
        L246:
            r56 = r7
            r58 = r8
            r14 = r21
            r7 = 0
            r8 = 0
            r29 = 0
            r34 = 0
            r21 = r11
        L254:
            int r11 = r15 - r51
            if (r11 >= r3) goto Lccc
            r0.N(r15)
            int r11 = r0.m()
            if (r11 <= 0) goto L266
            r3 = r28
        L263:
            r30 = r14
            goto L268
        L266:
            r3 = 0
            goto L263
        L268:
            java.lang.String r14 = "childAtomSize must be positive"
            Z3.q.a(r14, r3)
            int r3 = r0.m()
            r31 = r7
            r7 = 1835557187(0x6d686143, float:4.4948815E27)
            if (r3 != r7) goto L2e1
            int r3 = r15 + 8
            r0.N(r3)
            r3 = r28
            r0.O(r3)
            int r7 = r0.A()
            r0.O(r3)
            boolean r3 = java.util.Objects.equals(r2, r5)
            if (r3 == 0) goto L29f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r7 = "mhm1.%02X"
            java.lang.String r3 = java.lang.String.format(r7, r3)
        L29d:
            r7 = r3
            goto L2ae
        L29f:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r7 = "mha1.%02X"
            java.lang.String r3 = java.lang.String.format(r7, r3)
            goto L29d
        L2ae:
            int r3 = r0.H()
            byte[] r14 = new byte[r3]
            r33 = r2
            r2 = 0
            r0.k(r14, r2, r3)
            if (r8 != 0) goto L2c2
            Uf.l0 r3 = Uf.E.E(r14)
            r8 = r3
            goto L2cd
        L2c2:
            java.lang.Object r3 = r8.get(r2)
            byte[] r3 = (byte[]) r3
            Uf.l0 r2 = Uf.E.F(r14, r3)
            r8 = r2
        L2cd:
            r37 = r5
            r35 = r8
            r8 = r11
            r3 = r15
            r14 = r30
        L2d5:
            r2 = 0
            r16 = 12
            r18 = 9
            r22 = 3
            r25 = 24
            r5 = r1
            goto Lcb7
        L2e1:
            r33 = r2
            r2 = 1835557200(0x6d686150, float:4.4948854E27)
            if (r3 != r2) goto L315
            int r2 = r15 + 8
            r0.N(r2)
            int r2 = r0.A()
            if (r2 <= 0) goto L30a
            byte[] r3 = new byte[r2]
            r7 = 0
            r0.k(r3, r7, r2)
            if (r8 != 0) goto L300
            Uf.l0 r8 = Uf.E.E(r3)
            goto L30a
        L300:
            java.lang.Object r2 = r8.get(r7)
            byte[] r2 = (byte[]) r2
            Uf.l0 r8 = Uf.E.F(r2, r3)
        L30a:
            r37 = r5
            r35 = r8
            r8 = r11
        L30f:
            r3 = r15
            r14 = r30
            r7 = r31
            goto L2d5
        L315:
            r2 = 1702061171(0x65736473, float:7.183675E22)
            if (r3 == r2) goto L321
            if (r55 == 0) goto L33c
            r7 = 2002876005(0x77617665, float:4.5729223E33)
            if (r3 != r7) goto L33c
        L321:
            r37 = r5
            r35 = r8
            r38 = r11
            r41 = r15
            r7 = r24
            r8 = 6
            r15 = 16
            r16 = 12
            r18 = 9
            r22 = 3
            r25 = 24
            r5 = r1
            r11 = r10
            r10 = r13
            r13 = 4
            goto Lbc0
        L33c:
            r2 = 1651798644(0x62747274, float:1.1273132E21)
            if (r3 != r2) goto L35f
            int r2 = r15 + 8
            r0.N(r2)
            r2 = 4
            r0.O(r2)
            long r2 = r0.C()
            r35 = r8
            long r7 = r0.C()
            t4.b$a r14 = new t4.b$a
            r14.<init>(r7, r2)
            r37 = r5
            r8 = r11
            r34 = r14
            goto L30f
        L35f:
            r35 = r8
            int[] r2 = Z3.C2794b.f28027d
            int[] r7 = Z3.C2794b.f28025b
            r8 = 1684103987(0x64616333, float:1.6630662E22)
            if (r3 != r8) goto L3e7
            int r8 = r15 + 8
            r0.N(r8)
            java.lang.String r3 = java.lang.Integer.toString(r53)
            C3.I r8 = new C3.I
            r8.<init>()
            r8.k(r0)
            r14 = r26
            int r37 = r8.g(r14)
            r7 = r7[r37]
            r14 = r27
            r8.o(r14)
            r14 = 3
            int r37 = r8.g(r14)
            r2 = r2[r37]
            r14 = 1
            int r28 = r8.g(r14)
            if (r28 == 0) goto L397
            int r2 = r2 + r14
        L397:
            r14 = 5
            int r14 = r8.g(r14)
            int[] r36 = Z3.C2794b.f28028e
            r14 = r36[r14]
            int r14 = r14 * 1000
            r8.c()
            int r8 = r8.d()
            r0.N(r8)
            z3.r$a r8 = new z3.r$a
            r8.<init>()
            r8.f86947a = r3
            java.lang.String r3 = p509z3.A.n(r21)
            r8.f86959n = r3
            r8.f86931F = r2
            r8.f86932G = r7
            r8.f86963r = r12
            r8.f86950d = r4
            r8.f86954h = r14
            r8.f86955i = r14
            z3.r r2 = new z3.r
            r2.<init>(r8)
            r6.f75895b = r2
            r37 = r5
            r38 = r11
            r41 = r15
            r7 = r24
            r8 = 6
            r14 = 24
            r15 = 16
            r16 = 12
            r18 = 9
            r22 = 3
            r27 = 8
            r5 = r1
            r11 = r10
            r10 = r13
            r13 = 4
            goto Lbb1
        L3e7:
            r8 = 1684366131(0x64656333, float:1.692581E22)
            r14 = 13
            if (r3 != r8) goto L4aa
            r27 = 8
            int r8 = r15 + 8
            r0.N(r8)
            java.lang.String r3 = java.lang.Integer.toString(r53)
            C3.I r8 = new C3.I
            r8.<init>()
            r8.k(r0)
            int r14 = r8.g(r14)
            int r14 = r14 * 1000
            r37 = r2
            r2 = 3
            r8.o(r2)
            r2 = 2
            int r36 = r8.g(r2)
            r2 = r7[r36]
            r7 = 10
            r8.o(r7)
            r7 = 3
            int r22 = r8.g(r7)
            r22 = r37[r22]
            r7 = 1
            int r28 = r8.g(r7)
            if (r28 == 0) goto L429
            int r22 = r22 + 1
        L429:
            r28 = r22
            r7 = 3
            r8.o(r7)
            r7 = 4
            int r37 = r8.g(r7)
            r7 = 1
            r8.o(r7)
            if (r37 <= 0) goto L450
            r37 = r5
            r5 = 6
            r8.o(r5)
            int r5 = r8.g(r7)
            if (r5 == 0) goto L44a
            r26 = 2
            int r28 = r28 + 2
        L44a:
            r8.o(r7)
        L44d:
            r5 = r28
            goto L453
        L450:
            r37 = r5
            goto L44d
        L453:
            int r7 = r8.b()
            r38 = r11
            r11 = 7
            if (r7 <= r11) goto L469
            r8.o(r11)
            r7 = 1
            int r11 = r8.g(r7)
            if (r11 == 0) goto L469
            java.lang.String r7 = "audio/eac3-joc"
            goto L46b
        L469:
            r7 = r58
        L46b:
            r8.c()
            int r8 = r8.d()
            r0.N(r8)
            z3.r$a r8 = new z3.r$a
            r8.<init>()
            r8.f86947a = r3
            java.lang.String r3 = p509z3.A.n(r7)
            r8.f86959n = r3
            r8.f86931F = r5
            r8.f86932G = r2
            r8.f86963r = r12
            r8.f86950d = r4
            r8.f86955i = r14
            z3.r r2 = new z3.r
            r2.<init>(r8)
            r6.f75895b = r2
            r5 = r1
            r11 = r10
            r10 = r13
            r41 = r15
            r7 = r24
            r8 = 6
            r13 = 4
            r14 = 24
            r15 = 16
        L4a0:
            r16 = 12
            r18 = 9
            r22 = 3
            r27 = 8
            goto Lbb1
        L4aa:
            r37 = r5
            r38 = r11
            r5 = 1684103988(0x64616334, float:1.6630663E22)
            if (r3 != r5) goto L8be
            r27 = 8
            int r8 = r15 + 8
            r0.N(r8)
            java.lang.String r3 = java.lang.Integer.toString(r53)
            C3.I r5 = new C3.I
            r5.<init>()
            r5.k(r0)
            int r7 = r5.b()
            r8 = 3
            int r11 = r5.g(r8)
            r8 = 1
            if (r11 > r8) goto L8ab
            r14 = 7
            int r2 = r5.g(r14)
            boolean r14 = r5.f()
            if (r14 == 0) goto L4e2
            r14 = 48000(0xbb80, float:6.7262E-41)
        L4e0:
            r8 = 4
            goto L4e6
        L4e2:
            r14 = 44100(0xac44, float:6.1797E-41)
            goto L4e0
        L4e6:
            r5.o(r8)
            r40 = r7
            r8 = 9
            int r7 = r5.g(r8)
            r8 = 1
            if (r2 <= r8) goto L521
            if (r11 == 0) goto L50e
            boolean r8 = r5.f()
            if (r8 == 0) goto L50c
            r8 = 16
            r5.o(r8)
            boolean r8 = r5.f()
            if (r8 == 0) goto L50c
            r8 = 128(0x80, float:1.8E-43)
            r5.o(r8)
        L50c:
            r8 = 1
            goto L521
        L50e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid AC-4 DSI version: "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L521:
            if (r11 != r8) goto L53b
            int r8 = r5.b()
            r39 = r2
            r2 = 66
            if (r8 < r2) goto L534
            r5.o(r2)
            r5.c()
            goto L53d
        L534:
            java.lang.String r0 = "Invalid AC-4 DSI bitrate."
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L53b:
            r39 = r2
        L53d:
            Z3.c$a r2 = new Z3.c$a
            r2.<init>()
            r8 = 1
            r2.f28031a = r8
            r8 = -1
            r2.f28032b = r8
            r2.f28033c = r8
            r8 = 1
            r2.f28034d = r8
            r41 = r15
            r15 = 2
            r2.f28035e = r15
            r2.f28036f = r8
            r8 = 0
            r2.f28037g = r8
            r8 = 0
        L558:
            if (r8 >= r7) goto L799
            if (r11 != 0) goto L577
            boolean r7 = r5.f()
            r15 = 5
            int r42 = r5.g(r15)
            int r43 = r5.g(r15)
            r44 = r7
            r7 = r42
            r15 = r43
            r43 = 0
            r45 = 0
            r42 = r10
            r10 = 0
            goto L5c8
        L577:
            r27 = r7
            r15 = 8
            int r7 = r5.g(r15)
            r42 = r10
            int r10 = r5.g(r15)
            r43 = r15
            r15 = 255(0xff, float:3.57E-43)
            if (r10 != r15) goto L595
            r15 = 16
            int r44 = r5.g(r15)
            int r44 = r44 + r10
        L593:
            r15 = 2
            goto L598
        L595:
            r44 = r10
            goto L593
        L598:
            if (r7 <= r15) goto L5a8
            int r7 = r44 * 8
            r5.o(r7)
            r28 = 1
            int r8 = r8 + 1
            r7 = r27
            r10 = r42
            goto L558
        L5a8:
            int r10 = r5.b()
            int r10 = r40 - r10
            int r10 = r10 / 8
            r43 = r7
            r15 = 5
            int r7 = r5.g(r15)
            r15 = 31
            if (r7 != r15) goto L5bd
            r15 = 1
            goto L5be
        L5bd:
            r15 = 0
        L5be:
            r45 = r15
            r15 = r43
            r43 = r10
            r10 = r44
            r44 = 0
        L5c8:
            r2.f28036f = r15
            r46 = r13
            if (r44 != 0) goto L5da
            if (r45 != 0) goto L5da
            r13 = 6
            if (r7 != r13) goto L5da
            r47 = r1
            r48 = r15
            r1 = 1
            goto L6f7
        L5da:
            r47 = r1
            r13 = 3
            int r1 = r5.g(r13)
            r2.f28037g = r1
            boolean r1 = r5.f()
            if (r1 == 0) goto L5ed
            r1 = 5
            r5.o(r1)
        L5ed:
            r1 = 2
            r5.o(r1)
            r13 = 1
            if (r11 != r13) goto L5f9
            if (r15 == r13) goto L5fb
            if (r15 != r1) goto L5f9
            goto L5fb
        L5f9:
            r1 = 5
            goto L5ff
        L5fb:
            r5.o(r1)
            goto L5f9
        L5ff:
            r5.o(r1)
            r1 = 10
            r5.o(r1)
            if (r11 != r13) goto L67d
            if (r15 <= 0) goto L611
            boolean r1 = r5.f()
            r2.f28031a = r1
        L611:
            boolean r1 = r2.f28031a
            if (r1 == 0) goto L648
            if (r15 == r13) goto L61a
            r1 = 2
            if (r15 != r1) goto L61c
        L61a:
            r1 = 5
            goto L61f
        L61c:
            r13 = 24
            goto L643
        L61f:
            int r13 = r5.g(r1)
            if (r13 < 0) goto L62b
            r1 = 15
            if (r13 > r1) goto L62b
            r2.f28032b = r13
        L62b:
            r1 = 11
            if (r13 < r1) goto L641
            r1 = 14
            if (r13 > r1) goto L641
            boolean r1 = r5.f()
            r2.f28034d = r1
            r1 = 2
            int r13 = r5.g(r1)
            r2.f28035e = r13
            goto L61c
        L641:
            r1 = 2
            goto L61c
        L643:
            r5.o(r13)
            r13 = 1
            goto L649
        L648:
            r1 = 2
        L649:
            if (r15 == r13) goto L652
            if (r15 != r1) goto L64e
            goto L652
        L64e:
            r48 = r15
        L650:
            r1 = 1
            goto L680
        L652:
            boolean r13 = r5.f()
            if (r13 == 0) goto L661
            boolean r13 = r5.f()
            if (r13 == 0) goto L661
            r5.o(r1)
        L661:
            boolean r1 = r5.f()
            if (r1 == 0) goto L64e
            r5.n()
            r1 = 8
            int r13 = r5.g(r1)
            r48 = r15
            r15 = 0
        L673:
            if (r15 >= r13) goto L650
            r5.o(r1)
            r1 = 1
            int r15 = r15 + r1
            r1 = 8
            goto L673
        L67d:
            r1 = r13
            r48 = r15
        L680:
            if (r44 != 0) goto L6e7
            if (r45 == 0) goto L686
            goto L6e7
        L686:
            r5.n()
            if (r7 == 0) goto L6d3
            if (r7 == r1) goto L6d3
            r15 = 2
            if (r7 == r15) goto L6d3
            r13 = 3
            if (r7 == r13) goto L6bf
            r13 = 4
            if (r7 == r13) goto L6bf
            r15 = 5
            if (r7 == r15) goto L6a8
            r7 = 7
            int r13 = r5.g(r7)
            r7 = 0
        L69f:
            if (r7 >= r13) goto L6f0
            r15 = 8
            r5.o(r15)
            int r7 = r7 + r1
            goto L69f
        L6a8:
            if (r48 != 0) goto L6ae
            Z3.C2795c.c(r5, r2)
            goto L6f0
        L6ae:
            r7 = 3
            int r13 = r5.g(r7)
            r7 = 0
        L6b4:
            r26 = 2
            int r15 = r13 + 2
            if (r7 >= r15) goto L6f0
            Z3.C2795c.d(r5, r2)
            int r7 = r7 + r1
            goto L6b4
        L6bf:
            if (r48 != 0) goto L6ca
            r7 = 0
            r13 = 3
        L6c3:
            if (r7 >= r13) goto L6f0
            Z3.C2795c.c(r5, r2)
            int r7 = r7 + r1
            goto L6c3
        L6ca:
            r7 = 0
        L6cb:
            r13 = 3
            if (r7 >= r13) goto L6f0
            Z3.C2795c.d(r5, r2)
            int r7 = r7 + r1
            goto L6cb
        L6d3:
            if (r48 != 0) goto L6de
            r7 = 0
            r15 = 2
        L6d7:
            if (r7 >= r15) goto L6f0
            Z3.C2795c.c(r5, r2)
            int r7 = r7 + r1
            goto L6d7
        L6de:
            r7 = 0
        L6df:
            r15 = 2
            if (r7 >= r15) goto L6f0
            Z3.C2795c.d(r5, r2)
            int r7 = r7 + r1
            goto L6df
        L6e7:
            if (r48 != 0) goto L6ed
            Z3.C2795c.c(r5, r2)
            goto L6f0
        L6ed:
            Z3.C2795c.d(r5, r2)
        L6f0:
            r5.n()
            boolean r1 = r5.f()
        L6f7:
            r7 = 7
            if (r1 == 0) goto L70b
            int r1 = r5.g(r7)
            r13 = 0
        L6ff:
            if (r13 >= r1) goto L70b
            r15 = 15
            r5.o(r15)
            r28 = 1
            int r13 = r13 + 1
            goto L6ff
        L70b:
            if (r48 <= 0) goto L75b
            boolean r1 = r5.f()
            if (r1 == 0) goto L72b
            int r1 = r5.b()
            r13 = 66
            if (r1 >= r13) goto L71d
            r1 = 0
            goto L721
        L71d:
            r5.o(r13)
            r1 = 1
        L721:
            if (r1 == 0) goto L724
            goto L72d
        L724:
            java.lang.String r0 = "Can't parse bitrate DSI."
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L72b:
            r13 = 66
        L72d:
            boolean r1 = r5.f()
            if (r1 == 0) goto L75b
            r5.c()
            r15 = 16
            int r1 = r5.g(r15)
            r5.p(r1)
            r1 = 5
            int r7 = r5.g(r1)
            r1 = 0
        L745:
            if (r1 >= r7) goto L757
            r13 = 3
            r5.o(r13)
            r13 = 8
            r5.o(r13)
            r27 = r13
            r13 = 1
            int r1 = r1 + r13
            r13 = 66
            goto L745
        L757:
            r13 = 1
        L758:
            r27 = 8
            goto L75f
        L75b:
            r13 = 1
            r15 = 16
            goto L758
        L75f:
            r5.c()
            if (r11 != r13) goto L77c
            int r1 = r5.b()
            int r7 = r40 - r1
            int r7 = r7 / 8
            int r7 = r7 - r43
            if (r10 < r7) goto L775
            int r10 = r10 - r7
            r5.p(r10)
            goto L77c
        L775:
            java.lang.String r0 = "pres_bytes is smaller than presentation bytes read."
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L77c:
            boolean r1 = r2.f28031a
            if (r1 == 0) goto L7a1
            int r1 = r2.f28032b
            r5 = -1
            if (r1 == r5) goto L786
            goto L7a1
        L786:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Can't determine channel mode of presentation "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L799:
            r47 = r1
            r42 = r10
            r46 = r13
            r15 = 16
        L7a1:
            boolean r1 = r2.f28031a
            if (r1 == 0) goto L812
            int r1 = r2.f28032b
            boolean r5 = r2.f28034d
            int r7 = r2.f28035e
            switch(r1) {
                case 0: goto L7ea;
                case 1: goto L7e5;
                case 2: goto L7e0;
                case 3: goto L7db;
                case 4: goto L7d6;
                case 5: goto L7d1;
                case 6: goto L7cc;
                case 7: goto L7d1;
                case 8: goto L7cc;
                case 9: goto L7d1;
                case 10: goto L7cc;
                case 11: goto L7c7;
                case 12: goto L7c2;
                case 13: goto L7bd;
                case 14: goto L7b8;
                case 15: goto L7b3;
                default: goto L7ae;
            }
        L7ae:
            r8 = 11
            r36 = -1
            goto L7ee
        L7b3:
            r8 = 11
            r36 = 24
            goto L7ee
        L7b8:
            r8 = 11
            r36 = 14
            goto L7ee
        L7bd:
            r8 = 11
            r36 = 13
            goto L7ee
        L7c2:
            r8 = 11
            r36 = 12
            goto L7ee
        L7c7:
            r8 = 11
            r36 = 11
            goto L7ee
        L7cc:
            r8 = 11
            r36 = 8
            goto L7ee
        L7d1:
            r8 = 11
            r36 = 7
            goto L7ee
        L7d6:
            r8 = 11
            r36 = 6
            goto L7ee
        L7db:
            r8 = 11
            r36 = 5
            goto L7ee
        L7e0:
            r8 = 11
            r36 = 3
            goto L7ee
        L7e5:
            r8 = 11
            r36 = 2
            goto L7ee
        L7ea:
            r8 = 11
            r36 = 1
        L7ee:
            if (r1 == r8) goto L7ff
            r8 = 12
            if (r1 == r8) goto L7ff
            r8 = 13
            if (r1 == r8) goto L7ff
            r8 = 14
            if (r1 != r8) goto L7fd
            goto L7ff
        L7fd:
            r8 = 1
            goto L80f
        L7ff:
            if (r5 != 0) goto L803
            int r36 = r36 + (-2)
        L803:
            if (r7 == 0) goto L80c
            r8 = 1
            if (r7 == r8) goto L809
            goto L80f
        L809:
            int r36 = r36 + (-2)
            goto L80f
        L80c:
            r8 = 1
            int r36 = r36 + (-4)
        L80f:
            r1 = r36
            goto L858
        L812:
            r8 = 1
            int r1 = r2.f28033c
            if (r1 <= 0) goto L824
            int r1 = r1 + r8
            int r5 = r2.f28037g
            r7 = 4
            if (r5 != r7) goto L858
            r5 = 17
            if (r1 != r5) goto L858
            r1 = r20
            goto L858
        L824:
            int r1 = r2.f28037g
            if (r1 == 0) goto L84c
            r8 = 1
            if (r1 == r8) goto L857
            r5 = 2
            if (r1 == r5) goto L854
            r13 = 3
            if (r1 == r13) goto L851
            r7 = 4
            if (r1 == r7) goto L84e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "AC-4 level "
            r1.<init>(r5)
            int r5 = r2.f28037g
            r1.append(r5)
            java.lang.String r5 = " has not been defined."
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            C3.C1005x.g(r1)
        L84c:
            r1 = 2
            goto L858
        L84e:
            r1 = 12
            goto L858
        L851:
            r1 = 10
            goto L858
        L854:
            r1 = 8
            goto L858
        L857:
            r1 = 6
        L858:
            if (r1 <= 0) goto L8a4
            int r5 = r2.f28036f
            int r2 = r2.f28037g
            java.lang.Integer r7 = java.lang.Integer.valueOf(r39)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r7, r5, r2}
            int r5 = C3.d0.f1720a
            java.util.Locale r5 = java.util.Locale.US
            java.lang.String r7 = "ac-4.%02d.%02d.%02d"
            java.lang.String r2 = java.lang.String.format(r5, r7, r2)
            z3.r$a r5 = new z3.r$a
            r5.<init>()
            r5.f86947a = r3
            java.lang.String r3 = p509z3.A.n(r56)
            r5.f86959n = r3
            r5.f86931F = r1
            r5.f86932G = r14
            r5.f86963r = r12
            r5.f86950d = r4
            r5.f86956j = r2
            z3.r r1 = new z3.r
            r1.<init>(r5)
            r6.f75895b = r1
            r7 = r24
            r11 = r42
            r10 = r46
            r5 = r47
            r8 = 6
            r13 = 4
            r14 = 24
            goto L4a0
        L8a4:
            java.lang.String r0 = "Cannot determine channel count of presentation."
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L8ab:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported AC-4 DSI version: "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L8be:
            r47 = r1
            r42 = r10
            r46 = r13
            r41 = r15
            r15 = 16
            r1 = 1684892784(0x646d6c70, float:1.7518768E22)
            if (r3 != r1) goto L8fc
            if (r9 <= 0) goto L8e8
            r10 = r9
            r14 = r30
            r7 = r31
            r8 = r38
            r3 = r41
            r5 = r47
            r2 = 0
            r13 = 2
            r16 = 12
            r18 = 9
            r22 = 3
            r25 = 24
            r27 = 8
            goto Lcb7
        L8e8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid sample rate for Dolby TrueHD MLP stream: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L8fc:
            r1 = 1684305011(0x64647473, float:1.6856995E22)
            if (r3 == r1) goto L906
            r1 = 1969517683(0x75647473, float:2.8960097E32)
            if (r3 != r1) goto L918
        L906:
            r7 = r24
            r5 = r47
            r8 = 6
            r13 = 4
            r14 = 24
            r16 = 12
            r18 = 9
            r22 = 3
            r27 = 8
            goto Lb8d
        L918:
            r1 = 1682927731(0x644f7073, float:1.5306315E22)
            if (r3 != r1) goto L951
            r27 = 8
            int r11 = r38 + (-8)
            byte[] r1 = p394t4.b.f75874a
            int r2 = r1.length
            int r2 = r2 + r11
            byte[] r2 = java.util.Arrays.copyOf(r1, r2)
            int r3 = r41 + 8
            r0.N(r3)
            int r1 = r1.length
            r0.k(r2, r1, r11)
            java.util.ArrayList r8 = Nj.K.d(r2)
            r35 = r8
            r14 = r30
            r7 = r31
            r8 = r38
            r3 = r41
            r10 = r42
            r13 = r46
        L944:
            r5 = r47
            r2 = 0
            r16 = 12
        L949:
            r18 = 9
            r22 = 3
            r25 = 24
            goto Lcb7
        L951:
            r27 = 8
            r1 = 1684425825(0x64664c61, float:1.6993019E22)
            if (r3 != r1) goto L997
            r16 = 12
            int r11 = r38 + (-12)
            int r1 = r38 + (-8)
            byte[] r1 = new byte[r1]
            r2 = 102(0x66, float:1.43E-43)
            r23 = 0
            r1[r23] = r2
            r2 = 76
            r28 = 1
            r1[r28] = r2
            r2 = 97
            r26 = 2
            r1[r26] = r2
            r2 = 67
            r22 = 3
            r1[r22] = r2
            int r2 = r41 + 12
            r0.N(r2)
            r7 = 4
            r0.k(r1, r7, r11)
            Uf.l0 r8 = Uf.E.E(r1)
            r35 = r8
            r14 = r30
            r7 = r31
            r8 = r38
            r3 = r41
            r10 = r42
            r13 = r46
            r5 = r47
            r2 = 0
            goto L949
        L997:
            r1 = 1634492771(0x616c6163, float:2.7252807E20)
            r16 = 12
            if (r3 != r1) goto L9f5
            int r11 = r38 + (-12)
            byte[] r2 = new byte[r11]
            int r3 = r41 + 12
            r0.N(r3)
            r8 = 0
            r0.k(r2, r8, r11)
            byte[] r3 = C3.C0994l.f1775a
            C3.K r3 = new C3.K
            r3.<init>(r2)
            r14 = 5
            r3.N(r14)
            int r5 = r3.A()
            r8 = 9
            r3.N(r8)
            int r7 = r3.A()
            r8 = 20
            r3.N(r8)
            int r3 = r3.E()
            int[] r3 = new int[]{r3, r7, r5}
            r23 = 0
            r5 = r3[r23]
            r28 = 1
            r7 = r3[r28]
            r26 = 2
            r3 = r3[r26]
            int r8 = C3.d0.f1720a
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN
            int r3 = C3.d0.A(r3, r8)
            Uf.l0 r8 = Uf.E.E(r2)
            r14 = r3
            r10 = r5
            r13 = r7
            r35 = r8
            r7 = r31
            r8 = r38
            r3 = r41
            goto L944
        L9f5:
            r2 = 1767990114(0x69616362, float:1.7029852E25)
            if (r3 != r2) goto Lb22
            r18 = 9
            int r2 = r41 + 9
            r0.N(r2)
            int r2 = r0.F()
            byte[] r3 = new byte[r2]
            r8 = 0
            r0.k(r3, r8, r2)
            byte[] r2 = C3.C0994l.f1775a
            C3.K r2 = new C3.K
            r2.<init>(r3)
            r5 = 0
            r7 = 0
        La14:
            int r8 = r2.a()
            if (r8 <= 0) goto La1f
            if (r5 == 0) goto La27
            if (r7 != 0) goto La1f
            goto La27
        La1f:
            r8 = 6
            r13 = 4
            r14 = 24
            r22 = 3
            goto Lafc
        La27:
            int r8 = r2.A()
            r22 = 3
            int r10 = r8 >> 3
            r26 = 2
            r11 = r8 & 2
            if (r11 == 0) goto La39
            r11 = 1
        La36:
            r28 = 1
            goto La3b
        La39:
            r11 = 0
            goto La36
        La3b:
            r8 = r8 & 1
            if (r8 == 0) goto La41
            r8 = 1
            goto La42
        La41:
            r8 = 0
        La42:
            int r13 = r2.F()
            r14 = 4
            if (r10 <= r14) goto La66
            r14 = 24
            if (r10 >= r14) goto La68
            if (r11 == 0) goto La68
        La4f:
            int r11 = r2.A()
            r1 = 128(0x80, float:1.8E-43)
            r11 = r11 & r1
            if (r11 == 0) goto La5c
            r1 = 1634492771(0x616c6163, float:2.7252807E20)
            goto La4f
        La5c:
            int r11 = r2.A()
            r11 = r11 & r1
            if (r11 == 0) goto La68
            r1 = 128(0x80, float:1.8E-43)
            goto La5c
        La66:
            r14 = 24
        La68:
            if (r8 == 0) goto La71
            int r1 = r2.F()
            r2.O(r1)
        La71:
            int r1 = r2.f1639b
            int r1 = r1 + r13
            r8 = 31
            if (r10 != r8) goto La9d
            r8 = 4
            r2.O(r8)
            int r5 = r2.A()
            int r8 = r2.A()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r8}
            int r8 = C3.d0.f1720a
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r10 = "iamf.%03X.%03X"
            java.lang.String r5 = java.lang.String.format(r8, r10, r5)
        La9a:
            r8 = 6
            r13 = 4
            goto Laf4
        La9d:
            if (r10 != 0) goto La9a
        La9f:
            int r7 = r2.A()
            r8 = 128(0x80, float:1.8E-43)
            r7 = r7 & r8
            if (r7 == 0) goto Laa9
            goto La9f
        Laa9:
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            r13 = 4
            java.lang.String r7 = r2.y(r13, r7)
            java.lang.String r10 = "mp4a"
            boolean r10 = r7.equals(r10)
            if (r10 == 0) goto Laf3
        Lab8:
            int r10 = r2.A()
            r10 = r10 & r8
            if (r10 == 0) goto Lac0
            goto Lab8
        Lac0:
            r10 = 2
            r2.O(r10)
            C3.I r11 = new C3.I
            r11.<init>()
            r11.k(r2)
            r8 = 5
            int r10 = r11.g(r8)
            r8 = 31
            if (r10 != r8) goto Ladd
            r8 = 6
            int r10 = r11.g(r8)
            int r10 = r10 + 32
            goto Lade
        Ladd:
            r8 = 6
        Lade:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r7)
            java.lang.String r7 = ".40."
            r11.append(r7)
            r11.append(r10)
            java.lang.String r7 = r11.toString()
            goto Laf4
        Laf3:
            r8 = 6
        Laf4:
            r2.N(r1)
            r1 = 1634492771(0x616c6163, float:2.7252807E20)
            goto La14
        Lafc:
            if (r5 == 0) goto Lb08
            if (r7 == 0) goto Lb08
            java.lang.String r1 = "."
            java.lang.String r1 = J3.C1334e.a(r5, r1, r7)
            r7 = r1
            goto Lb09
        Lb08:
            r7 = 0
        Lb09:
            Uf.l0 r1 = Uf.E.E(r3)
            r35 = r1
            r25 = r14
            r14 = r30
            r8 = r38
            r3 = r41
            r10 = r42
            r13 = r46
            r5 = r47
            r2 = 0
            r16 = 12
            goto Lcb7
        Lb22:
            r8 = 6
            r13 = 4
            r14 = 24
            r18 = 9
            r22 = 3
            r1 = 1885564227(0x70636d43, float:2.8154075E29)
            if (r3 != r1) goto Lb82
            r16 = 12
            int r1 = r41 + 12
            r0.N(r1)
            int r1 = r0.A()
            r28 = 1
            r1 = r1 & 1
            if (r1 == 0) goto Lb43
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            goto Lb45
        Lb43:
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
        Lb45:
            int r2 = r0.A()
            r3 = 1768973165(0x6970636d, float:1.8163233E25)
            r5 = r47
            if (r5 != r3) goto Lb58
            int r1 = C3.d0.A(r2, r1)
            r7 = r24
        Lb56:
            r2 = -1
            goto Lb6e
        Lb58:
            r3 = 1718641517(0x6670636d, float:2.8380051E23)
            r7 = r24
            if (r5 != r3) goto Lb6b
            if (r2 != r7) goto Lb6b
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lb6b
            r1 = r13
            goto Lb56
        Lb6b:
            r1 = r30
            goto Lb56
        Lb6e:
            r25 = r14
            r7 = r31
            if (r1 == r2) goto Lb76
            r33 = r32
        Lb76:
            r8 = r38
            r3 = r41
            r10 = r42
            r13 = r46
            r2 = 0
            r14 = r1
            goto Lcb7
        Lb82:
            r7 = r24
            r5 = r47
            r16 = 12
            r11 = r42
            r10 = r46
            goto Lbb1
        Lb8d:
            z3.r$a r1 = new z3.r$a
            r1.<init>()
            java.lang.String r2 = java.lang.Integer.toString(r53)
            r1.f86947a = r2
            java.lang.String r2 = p509z3.A.n(r33)
            r1.f86959n = r2
            r10 = r46
            r1.f86931F = r10
            r11 = r42
            r1.f86932G = r11
            r1.f86963r = r12
            r1.f86950d = r4
            z3.r r2 = new z3.r
            r2.<init>(r1)
            r6.f75895b = r2
        Lbb1:
            r13 = r10
            r10 = r11
            r25 = r14
            r14 = r30
            r7 = r31
            r8 = r38
            r3 = r41
            r2 = 0
            goto Lcb7
        Lbc0:
            if (r3 != r2) goto Lbc9
            r8 = r38
            r2 = r41
            r3 = r2
        Lbc7:
            r1 = -1
            goto Lbfc
        Lbc9:
            int r1 = r0.f1639b
            r3 = r41
            if (r1 < r3) goto Lbd2
            r7 = 1
        Lbd0:
            r8 = 0
            goto Lbd4
        Lbd2:
            r7 = 0
            goto Lbd0
        Lbd4:
            Z3.q.a(r8, r7)
        Lbd7:
            int r7 = r1 - r3
            r8 = r38
            if (r7 >= r8) goto Lbfa
            r0.N(r1)
            int r7 = r0.m()
            if (r7 <= 0) goto Lbe8
            r13 = 1
            goto Lbe9
        Lbe8:
            r13 = 0
        Lbe9:
            Z3.q.a(r14, r13)
            int r13 = r0.m()
            if (r13 != r2) goto Lbf4
            r2 = r1
            goto Lbc7
        Lbf4:
            int r1 = r1 + r7
            r38 = r8
            r8 = 0
            r13 = 4
            goto Lbd7
        Lbfa:
            r2 = -1
            goto Lbc7
        Lbfc:
            if (r2 == r1) goto Lca8
            t4.b$c r2 = c(r2, r0)
            java.lang.String r7 = r2.f75886a
            byte[] r13 = r2.f75887b
            if (r13 == 0) goto Lca2
            java.lang.String r14 = "audio/vorbis"
            boolean r14 = r14.equals(r7)
            if (r14 == 0) goto Lc77
            C3.K r14 = new C3.K
            r14.<init>(r13)
            r1 = 1
            r14.O(r1)
            r15 = 0
        Lc1a:
            int r28 = r14.a()
            if (r28 <= 0) goto Lc30
            int r1 = r14.j()
            r0 = 255(0xff, float:3.57E-43)
            if (r1 != r0) goto Lc32
            int r15 = r15 + r0
            r1 = 1
            r14.O(r1)
            r0 = r49
            goto Lc1a
        Lc30:
            r0 = 255(0xff, float:3.57E-43)
        Lc32:
            int r1 = r14.A()
            int r1 = r1 + r15
            r15 = 0
        Lc38:
            int r17 = r14.a()
            if (r17 <= 0) goto Lc50
            r17 = r2
            int r2 = r14.j()
            if (r2 != r0) goto Lc4e
            int r15 = r15 + r0
            r2 = 1
            r14.O(r2)
            r2 = r17
            goto Lc38
        Lc4e:
            r2 = 1
            goto Lc53
        Lc50:
            r17 = r2
            goto Lc4e
        Lc53:
            int r28 = r14.A()
            int r28 = r28 + r15
            byte[] r15 = new byte[r1]
            int r14 = r14.f1639b
            r0 = 0
            java.lang.System.arraycopy(r13, r14, r15, r0, r1)
            int r14 = r14 + r1
            int r14 = r14 + r28
            int r1 = r13.length
            int r1 = r1 - r14
            byte[] r2 = new byte[r1]
            java.lang.System.arraycopy(r13, r14, r2, r0, r1)
            Uf.l0 r0 = Uf.E.F(r15, r2)
            r35 = r0
            r13 = r10
            r10 = r11
            r11 = r17
            r2 = 0
            goto Lcaf
        Lc77:
            r17 = r2
            java.lang.String r0 = "audio/mp4a-latm"
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto Lc95
            C3.I r0 = new C3.I
            int r1 = r13.length
            r0.<init>(r13, r1)
            r2 = 0
            Z3.a$a r0 = Z3.C2793a.b(r0, r2)
            int r10 = r0.f28021a
            int r1 = r0.f28022b
            java.lang.String r0 = r0.f28023c
            r31 = r0
            goto Lc98
        Lc95:
            r2 = 0
            r1 = r10
            r10 = r11
        Lc98:
            Uf.l0 r0 = Uf.E.E(r13)
            r35 = r0
            r13 = r1
        Lc9f:
            r11 = r17
            goto Lcaf
        Lca2:
            r17 = r2
            r2 = 0
            r13 = r10
            r10 = r11
            goto Lc9f
        Lca8:
            r2 = 0
            r13 = r10
            r10 = r11
            r11 = r29
            r7 = r33
        Lcaf:
            r33 = r7
            r29 = r11
            r14 = r30
            r7 = r31
        Lcb7:
            int r15 = r3 + r8
            r24 = 32
            r26 = 2
            r0 = r49
            r3 = r52
            r1 = r5
            r2 = r33
            r8 = r35
            r5 = r37
            r28 = 1
            goto L254
        Lccc:
            r33 = r2
            r31 = r7
            r35 = r8
            r11 = r10
            r10 = r13
            r30 = r14
            z3.r r0 = r6.f75895b
            if (r0 != 0) goto Ld31
            if (r33 == 0) goto Ld31
            z3.r$a r0 = new z3.r$a
            r0.<init>()
            java.lang.String r1 = java.lang.Integer.toString(r53)
            r0.f86947a = r1
            java.lang.String r1 = p509z3.A.n(r33)
            r0.f86959n = r1
            r7 = r31
            r0.f86956j = r7
            r0.f86931F = r10
            r0.f86932G = r11
            r14 = r30
            r0.f86933H = r14
            r1 = r35
            r0.f86962q = r1
            r0.f86963r = r12
            r0.f86950d = r4
            if (r29 == 0) goto Ld16
            r1 = r29
            long r2 = r1.f75888c
            int r2 = Yf.b.m1(r2)
            r0.f86954h = r2
            long r1 = r1.f75889d
            int r1 = Yf.b.m1(r1)
            r0.f86955i = r1
            goto Ld2a
        Ld16:
            r1 = r34
            if (r1 == 0) goto Ld2a
            long r2 = r1.f75875a
            int r2 = Yf.b.m1(r2)
            r0.f86954h = r2
            long r1 = r1.f75876b
            int r1 = Yf.b.m1(r1)
            r0.f86955i = r1
        Ld2a:
            z3.r r1 = new z3.r
            r1.<init>(r0)
            r6.f75895b = r1
        Ld31:
            return
    }

    public static t4.b.c c(int r10, C3.K r11) {
            int r10 = r10 + 12
            r11.N(r10)
            r10 = 1
            r11.O(r10)
            d(r11)
            r0 = 2
            r11.O(r0)
            int r1 = r11.A()
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L1b
            r11.O(r0)
        L1b:
            r2 = r1 & 64
            if (r2 == 0) goto L26
            int r2 = r11.A()
            r11.O(r2)
        L26:
            r1 = r1 & 32
            if (r1 == 0) goto L2d
            r11.O(r0)
        L2d:
            r11.O(r10)
            d(r11)
            int r0 = r11.A()
            java.lang.String r2 = p509z3.A.e(r0)
            java.lang.String r0 = "audio/mpeg"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L86
            java.lang.String r0 = "audio/vnd.dts"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L86
            java.lang.String r0 = "audio/vnd.dts.hd"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L54
            goto L86
        L54:
            r0 = 4
            r11.O(r0)
            long r0 = r11.C()
            long r3 = r11.C()
            r11.O(r10)
            int r10 = d(r11)
            r4 = r3
            byte[] r3 = new byte[r10]
            r6 = 0
            r11.k(r3, r6, r10)
            r10 = r0
            t4.b$c r1 = new t4.b$c
            r6 = 0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r8 = -1
            if (r0 <= 0) goto L7a
            goto L7b
        L7a:
            r4 = r8
        L7b:
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 <= 0) goto L81
            r6 = r10
            goto L82
        L81:
            r6 = r8
        L82:
            r1.<init>(r2, r3, r4, r6)
            return r1
        L86:
            t4.b$c r1 = new t4.b$c
            r4 = -1
            r6 = -1
            r3 = 0
            r1.<init>(r2, r3, r4, r6)
            return r1
    }

    public static int d(C3.K r3) {
            int r0 = r3.A()
            r1 = r0 & 127(0x7f, float:1.78E-43)
        L6:
            r2 = 128(0x80, float:1.8E-43)
            r0 = r0 & r2
            if (r0 != r2) goto L15
            int r0 = r3.A()
            int r1 = r1 << 7
            r2 = r0 & 127(0x7f, float:1.78E-43)
            r1 = r1 | r2
            goto L6
        L15:
            return r1
    }

    public static int e(int r0) {
            int r0 = r0 >> 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    public static p509z3.z f(D3.d.a r14) {
            r0 = 1751411826(0x68646c72, float:4.3148E24)
            D3.d$b r0 = r14.c(r0)
            r1 = 1801812339(0x6b657973, float:2.7741754E26)
            D3.d$b r1 = r14.c(r1)
            r2 = 1768715124(0x696c7374, float:1.7865732E25)
            D3.d$b r14 = r14.c(r2)
            r2 = 0
            if (r0 == 0) goto Lc7
            if (r1 == 0) goto Lc7
            if (r14 == 0) goto Lc7
            C3.K r0 = r0.f2551b
            r3 = 16
            r0.N(r3)
            int r0 = r0.m()
            r3 = 1835299937(0x6d647461, float:4.4189547E27)
            if (r0 == r3) goto L2e
            goto Lc7
        L2e:
            C3.K r0 = r1.f2551b
            r1 = 12
            r0.N(r1)
            int r1 = r0.m()
            java.lang.String[] r3 = new java.lang.String[r1]
            r4 = 0
            r5 = r4
        L3d:
            r6 = 8
            if (r5 >= r1) goto L55
            int r7 = r0.m()
            r8 = 4
            r0.O(r8)
            int r7 = r7 - r6
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r6 = r0.y(r7, r6)
            r3[r5] = r6
            int r5 = r5 + 1
            goto L3d
        L55:
            C3.K r14 = r14.f2551b
            r14.N(r6)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5f:
            int r5 = r14.a()
            if (r5 <= r6) goto Lbb
            int r5 = r14.f1639b
            int r7 = r14.m()
            int r8 = r14.m()
            int r8 = r8 + (-1)
            if (r8 < 0) goto Lb1
            if (r8 >= r1) goto Lb1
            r8 = r3[r8]
            int r9 = r5 + r7
        L79:
            int r10 = r14.f1639b
            if (r10 >= r9) goto Laa
            int r11 = r14.m()
            int r12 = r14.m()
            r13 = 1684108385(0x64617461, float:1.6635614E22)
            if (r12 != r13) goto La5
            int r9 = r14.m()
            int r10 = r14.m()
            int r11 = r11 + (-16)
            byte[] r12 = new byte[r11]
            r14.k(r12, r4, r11)
            D3.b r11 = new D3.b     // Catch: java.lang.Exception -> L9f
            r11.<init>(r8, r12, r10, r9)     // Catch: java.lang.Exception -> L9f
            goto Lab
        L9f:
            java.lang.String r9 = "Failed to parse metadata entry with key: "
            C3.C0993k.g(r9, r8)
            goto Laa
        La5:
            int r10 = r10 + r11
            r14.N(r10)
            goto L79
        Laa:
            r11 = r2
        Lab:
            if (r11 == 0) goto Lb6
            r0.add(r11)
            goto Lb6
        Lb1:
            java.lang.String r9 = "Skipped metadata with unknown key index: "
            A3.f.f(r8, r9)
        Lb6:
            int r5 = r5 + r7
            r14.N(r5)
            goto L5f
        Lbb:
            boolean r14 = r0.isEmpty()
            if (r14 == 0) goto Lc2
            goto Lc7
        Lc2:
            z3.z r2 = new z3.z
            r2.<init>(r0)
        Lc7:
            return r2
    }

    public static D3.f g(C3.K r11) {
            r0 = 8
            r11.N(r0)
            int r0 = r11.m()
            int r0 = e(r0)
            if (r0 != 0) goto L1a
            long r0 = r11.C()
            long r2 = r11.C()
        L17:
            r5 = r0
            r7 = r2
            goto L23
        L1a:
            long r0 = r11.u()
            long r2 = r11.u()
            goto L17
        L23:
            long r9 = r11.C()
            D3.f r4 = new D3.f
            r4.<init>(r5, r7, r9)
            return r4
    }

    public static android.util.Pair<java.lang.Integer, p394t4.m> h(C3.K r17, int r18, int r19) throws p509z3.B {
            r0 = r17
            int r1 = r0.f1639b
        L4:
            int r2 = r1 - r18
            r4 = r19
            if (r2 >= r4) goto L11b
            r0.N(r1)
            int r2 = r0.m()
            r5 = 0
            r6 = 1
            if (r2 <= 0) goto L17
            r7 = r6
            goto L18
        L17:
            r7 = r5
        L18:
            java.lang.String r8 = "childAtomSize must be positive"
            Z3.q.a(r8, r7)
            int r7 = r0.m()
            r8 = 1936289382(0x73696e66, float:1.8494329E31)
            if (r7 != r8) goto L118
            int r7 = r1 + 8
            r8 = -1
            r12 = r5
            r9 = r8
            r10 = 0
            r11 = 0
        L2d:
            int r13 = r7 - r1
            r14 = 4
            if (r13 >= r2) goto L65
            r0.N(r7)
            int r13 = r0.m()
            int r15 = r0.m()
            r16 = 0
            r3 = 1718775137(0x66726d61, float:2.862076E23)
            if (r15 != r3) goto L4d
            int r3 = r0.m()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            goto L63
        L4d:
            r3 = 1935894637(0x7363686d, float:1.8017111E31)
            if (r15 != r3) goto L5c
            r0.O(r14)
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r11 = r0.y(r14, r3)
            goto L63
        L5c:
            r3 = 1935894633(0x73636869, float:1.8017106E31)
            if (r15 != r3) goto L63
            r9 = r7
            r12 = r13
        L63:
            int r7 = r7 + r13
            goto L2d
        L65:
            r16 = 0
            java.lang.String r3 = "cenc"
            boolean r3 = r3.equals(r11)
            if (r3 != 0) goto L8c
            java.lang.String r3 = "cbc1"
            boolean r3 = r3.equals(r11)
            if (r3 != 0) goto L8c
            java.lang.String r3 = "cens"
            boolean r3 = r3.equals(r11)
            if (r3 != 0) goto L8c
            java.lang.String r3 = "cbcs"
            boolean r3 = r3.equals(r11)
            if (r3 == 0) goto L88
            goto L8c
        L88:
            r3 = r16
            goto L115
        L8c:
            if (r10 == 0) goto L90
            r3 = r6
            goto L91
        L90:
            r3 = r5
        L91:
            java.lang.String r7 = "frma atom is mandatory"
            Z3.q.a(r7, r3)
            if (r9 == r8) goto L9a
            r3 = r6
            goto L9b
        L9a:
            r3 = r5
        L9b:
            java.lang.String r7 = "schi atom is mandatory"
            Z3.q.a(r7, r3)
            int r3 = r9 + 8
        La2:
            int r7 = r3 - r9
            if (r7 >= r12) goto L104
            r0.N(r3)
            int r7 = r0.m()
            int r8 = r0.m()
            r13 = 1952804451(0x74656e63, float:7.270965E31)
            if (r8 != r13) goto L101
            int r3 = r0.m()
            int r3 = e(r3)
            r0.O(r6)
            if (r3 != 0) goto Lc9
            r0.O(r6)
            r14 = r5
            r15 = r14
            goto Ld4
        Lc9:
            int r3 = r0.A()
            r7 = r3 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r14
            r3 = r3 & 15
            r15 = r3
            r14 = r7
        Ld4:
            int r3 = r0.A()
            if (r3 != r6) goto Ldd
            r3 = r10
            r10 = r6
            goto Ldf
        Ldd:
            r3 = r10
            r10 = r5
        Ldf:
            int r12 = r0.A()
            r7 = 16
            byte[] r13 = new byte[r7]
            r0.k(r13, r5, r7)
            if (r10 == 0) goto Lf9
            if (r12 != 0) goto Lf9
            int r7 = r0.A()
            byte[] r8 = new byte[r7]
            r0.k(r8, r5, r7)
            r16 = r8
        Lf9:
            t4.m r9 = new t4.m
            r8 = r3
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r3 = r9
            goto L107
        L101:
            r8 = r10
            int r3 = r3 + r7
            goto La2
        L104:
            r8 = r10
            r3 = r16
        L107:
            if (r3 == 0) goto L10a
            r5 = r6
        L10a:
            java.lang.String r6 = "tenc atom is mandatory"
            Z3.q.a(r6, r5)
            int r5 = C3.d0.f1720a
            android.util.Pair r3 = android.util.Pair.create(r8, r3)
        L115:
            if (r3 == 0) goto L118
            return r3
        L118:
            int r1 = r1 + r2
            goto L4
        L11b:
            r16 = 0
            return r16
    }

    public static java.util.ArrayList i(D3.d.a r62, Z3.z r63, long r64, p509z3.C7053p r66, boolean r67, boolean r68, Tf.e r69, boolean r70) throws p509z3.B {
            r0 = r62
            r2 = 10
            r3 = 8
            r4 = 4
            r8 = 16
            r9 = -1
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r13 = 0
        L10:
            java.util.ArrayList r14 = r0.f2550d
            int r15 = r14.size()
            if (r13 >= r15) goto Lea2
            java.lang.Object r14 = r14.get(r13)
            D3.d$a r14 = (D3.d.a) r14
            int r15 = r14.f2547a
            r16 = 5
            r5 = 1953653099(0x7472616b, float:7.681346E31)
            if (r15 == r5) goto L3a
            r46 = r2
            r47 = r4
            r45 = r8
            r48 = r9
            r1 = r11
            r52 = r13
            r17 = 1
            r19 = 0
            r38 = 3
            goto Le89
        L3a:
            r5 = 1836476516(0x6d766864, float:4.7662196E27)
            D3.d$b r5 = r0.c(r5)
            r5.getClass()
            r15 = 1835297121(0x6d646961, float:4.4181236E27)
            r17 = 1
            D3.d$a r10 = r14.b(r15)
            r10.getClass()
            r15 = 1751411826(0x68646c72, float:4.3148E24)
            D3.d$b r15 = r10.c(r15)
            r15.getClass()
            C3.K r15 = r15.f2551b
            r15.N(r8)
            int r15 = r15.m()
            r19 = 0
            r12 = 1936684398(0x736f756e, float:1.8971874E31)
            if (r15 != r12) goto L6d
            r12 = r17
            goto L99
        L6d:
            r12 = 1986618469(0x76696465, float:1.1834389E33)
            if (r15 != r12) goto L74
            r12 = 2
            goto L99
        L74:
            r12 = 1952807028(0x74657874, float:7.272211E31)
            if (r15 == r12) goto L98
            r12 = 1935832172(0x7362746c, float:1.7941596E31)
            if (r15 == r12) goto L98
            r12 = 1937072756(0x73756274, float:1.944137E31)
            if (r15 == r12) goto L98
            r12 = 1668047728(0x636c6370, float:4.3605968E21)
            if (r15 == r12) goto L98
            r12 = 1937072752(0x73756270, float:1.9441365E31)
            if (r15 != r12) goto L8e
            goto L98
        L8e:
            r12 = 1835365473(0x6d657461, float:4.4382975E27)
            if (r15 != r12) goto L96
            r12 = r16
            goto L99
        L96:
            r12 = r9
            goto L99
        L98:
            r12 = 3
        L99:
            r41 = 0
            if (r12 != r9) goto Lab
            r0 = r69
            r46 = r2
            r10 = r3
            r45 = r8
            r52 = r13
            r6 = 0
            r38 = 3
            goto L749
        Lab:
            r7 = 1953196132(0x746b6864, float:7.46037E31)
            D3.d$b r7 = r14.c(r7)
            r7.getClass()
            C3.K r7 = r7.f2551b
            r7.N(r3)
            int r20 = r7.m()
            int r20 = e(r20)
            if (r20 != 0) goto Lc6
            r6 = r3
            goto Lc7
        Lc6:
            r6 = r8
        Lc7:
            r7.O(r6)
            int r25 = r7.m()
            r7.O(r4)
            int r6 = r7.f1639b
            if (r20 != 0) goto Ld6
            r3 = r4
        Ld6:
            r15 = r19
        Ld8:
            r21 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r15 >= r3) goto Lfe
            byte[] r8 = r7.f1638a
            int r23 = r6 + r15
            r8 = r8[r23]
            if (r8 == r9) goto Lf9
            if (r20 != 0) goto Lee
            long r23 = r7.C()
            goto Lf2
        Lee:
            long r23 = r7.G()
        Lf2:
            int r3 = (r23 > r41 ? 1 : (r23 == r41 ? 0 : -1))
            if (r3 != 0) goto L102
        Lf6:
            r23 = r21
            goto L102
        Lf9:
            int r15 = r15 + 1
            r8 = 16
            goto Ld8
        Lfe:
            r7.O(r3)
            goto Lf6
        L102:
            r7.O(r2)
            int r3 = r7.H()
            r7.O(r4)
            int r6 = r7.m()
            int r8 = r7.m()
            r7.O(r4)
            int r15 = r7.m()
            r46 = r2
            int r2 = r7.m()
            r4 = -65536(0xffffffffffff0000, float:NaN)
            r9 = 65536(0x10000, float:9.1835E-41)
            if (r6 != 0) goto L134
            if (r8 != r9) goto L134
            if (r15 == r4) goto L12d
            if (r15 != r9) goto L134
        L12d:
            if (r2 != 0) goto L134
            r2 = 90
        L131:
            r4 = 16
            goto L151
        L134:
            if (r6 != 0) goto L141
            if (r8 != r4) goto L141
            if (r15 == r9) goto L13c
            if (r15 != r4) goto L141
        L13c:
            if (r2 != 0) goto L141
            r2 = 270(0x10e, float:3.78E-43)
            goto L131
        L141:
            if (r6 == r4) goto L145
            if (r6 != r9) goto L14e
        L145:
            if (r8 != 0) goto L14e
            if (r15 != 0) goto L14e
            if (r2 != r4) goto L14e
            r2 = 180(0xb4, float:2.52E-43)
            goto L131
        L14e:
            r2 = r19
            goto L131
        L151:
            r7.O(r4)
            short r4 = r7.x()
            r6 = 2
            r7.O(r6)
            short r6 = r7.x()
            int r7 = (r64 > r21 ? 1 : (r64 == r21 ? 0 : -1))
            if (r7 != 0) goto L167
            r26 = r23
            goto L169
        L167:
            r26 = r64
        L169:
            C3.K r5 = r5.f2551b
            D3.f r5 = g(r5)
            int r7 = (r26 > r21 ? 1 : (r26 == r21 ? 0 : -1))
            long r8 = r5.f2556c
            if (r7 != 0) goto L17d
            r31 = r8
            r7 = r21
        L179:
            r5 = 1835626086(0x6d696e66, float:4.515217E27)
            goto L18d
        L17d:
            int r5 = C3.d0.f1720a
            java.math.RoundingMode r32 = java.math.RoundingMode.DOWN
            r28 = 1000000(0xf4240, double:4.940656E-318)
            r30 = r8
            long r7 = C3.d0.V(r26, r28, r30, r32)
            r31 = r30
            goto L179
        L18d:
            D3.d$a r9 = r10.b(r5)
            r9.getClass()
            r5 = 1937007212(0x7374626c, float:1.9362132E31)
            D3.d$a r9 = r9.b(r5)
            r9.getClass()
            r5 = 1835296868(0x6d646864, float:4.418049E27)
            D3.d$b r5 = r10.c(r5)
            r5.getClass()
            C3.K r5 = r5.f2551b
            r10 = 8
            r5.N(r10)
            int r10 = r5.m()
            int r10 = e(r10)
            if (r10 != 0) goto L1bc
            r15 = 8
            goto L1be
        L1bc:
            r15 = 16
        L1be:
            r5.O(r15)
            long r23 = r5.C()
            int r15 = r5.f1639b
            if (r10 != 0) goto L1cb
            r0 = 4
            goto L1cd
        L1cb:
            r0 = 8
        L1cd:
            r20 = r2
            r2 = r19
        L1d1:
            if (r2 >= r0) goto L20e
            r26 = r2
            byte[] r2 = r5.f1638a
            int r27 = r15 + r26
            r2 = r2[r27]
            r33 = r7
            r7 = -1
            if (r2 == r7) goto L207
            if (r10 != 0) goto L1e9
            long r7 = r5.C()
        L1e6:
            r49 = r7
            goto L1ee
        L1e9:
            long r7 = r5.G()
            goto L1e6
        L1ee:
            int r0 = (r49 > r41 ? 1 : (r49 == r41 ? 0 : -1))
            if (r0 != 0) goto L1f7
            r7 = r21
            r53 = r23
            goto L216
        L1f7:
            int r0 = C3.d0.f1720a
            java.math.RoundingMode r55 = java.math.RoundingMode.DOWN
            r51 = 1000000(0xf4240, double:4.940656E-318)
            r53 = r23
            long r21 = C3.d0.V(r49, r51, r53, r55)
        L204:
            r7 = r21
            goto L216
        L207:
            r53 = r23
            int r2 = r26 + 1
            r7 = r33
            goto L1d1
        L20e:
            r33 = r7
            r53 = r23
            r5.O(r0)
            goto L204
        L216:
            int r0 = r5.H()
            int r2 = r0 >> 10
            r2 = r2 & 31
            int r2 = r2 + 96
            char r2 = (char) r2
            int r5 = r0 >> 5
            r5 = r5 & 31
            int r5 = r5 + 96
            char r5 = (char) r5
            r0 = r0 & 31
            int r0 = r0 + 96
            char r0 = (char) r0
            r10 = 3
            char[] r15 = new char[r10]
            r15[r19] = r2
            r15[r17] = r5
            r39 = 2
            r15[r39] = r0
            r0 = r19
        L23a:
            if (r0 >= r10) goto L24d
            char r2 = r15[r0]
            r5 = 97
            if (r2 < r5) goto L24b
            r5 = 122(0x7a, float:1.71E-43)
            if (r2 <= r5) goto L247
            goto L24b
        L247:
            int r0 = r0 + 1
            r10 = 3
            goto L23a
        L24b:
            r0 = 0
            goto L252
        L24d:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r15)
        L252:
            r2 = 1937011556(0x73747364, float:1.9367383E31)
            D3.d$b r2 = r9.c(r2)
            if (r2 != 0) goto L26d
            java.lang.String r0 = "Ignoring track where sample table (stbl) box is missing a sample description (stsd)."
            C3.C1005x.g(r0)
            r0 = r69
            r52 = r13
            r6 = 0
            r10 = 8
            r38 = 3
            r45 = 16
            goto L749
        L26d:
            C3.K r2 = r2.f2551b
            r5 = 12
            r2.N(r5)
            int r5 = r2.m()
            t4.b$g r9 = new t4.b$g
            r9.<init>(r5)
            r10 = r19
        L27f:
            if (r10 >= r5) goto L667
            int r15 = r2.f1639b
            int r24 = r2.m()
            r35 = r5
            if (r24 <= 0) goto L290
            r5 = r17
        L28d:
            r49 = r7
            goto L293
        L290:
            r5 = r19
            goto L28d
        L293:
            java.lang.String r7 = "childAtomSize must be positive"
            Z3.q.a(r7, r5)
            int r5 = r2.m()
            r7 = 1635148593(0x61766331, float:2.840654E20)
            if (r5 == r7) goto L62e
            r7 = 1635148595(0x61766333, float:2.8406544E20)
            if (r5 == r7) goto L62e
            r7 = 1701733238(0x656e6376, float:7.035987E22)
            if (r5 == r7) goto L62e
            r7 = 1831958048(0x6d317620, float:3.4326032E27)
            if (r5 == r7) goto L62e
            r7 = 1836070006(0x6d703476, float:4.646239E27)
            if (r5 == r7) goto L62e
            r7 = 1752589105(0x68766331, float:4.6541277E24)
            if (r5 == r7) goto L62e
            r7 = 1751479857(0x68657631, float:4.3344087E24)
            if (r5 == r7) goto L62e
            r7 = 1987470129(0x76766331, float:1.2493329E33)
            if (r5 == r7) goto L62e
            r7 = 1987471665(0x76766931, float:1.2494517E33)
            if (r5 == r7) goto L62e
            r7 = 1932670515(0x73323633, float:1.4119387E31)
            if (r5 == r7) goto L62e
            r7 = 1211250227(0x48323633, float:182488.8)
            if (r5 == r7) goto L62e
            r7 = 1748121139(0x68323633, float:3.366324E24)
            if (r5 == r7) goto L62e
            r7 = 1987063864(0x76703038, float:1.21789965E33)
            if (r5 == r7) goto L62e
            r7 = 1987063865(0x76703039, float:1.2178997E33)
            if (r5 == r7) goto L62e
            r7 = 1635135537(0x61763031, float:2.8383572E20)
            if (r5 == r7) goto L62e
            r7 = 1685479798(0x64766176, float:1.8179687E22)
            if (r5 == r7) goto L62e
            r7 = 1685479729(0x64766131, float:1.817961E22)
            if (r5 == r7) goto L62e
            r7 = 1685481573(0x64766865, float:1.8181686E22)
            if (r5 == r7) goto L62e
            r7 = 1685481521(0x64766831, float:1.8181627E22)
            if (r5 == r7) goto L62e
            r7 = 1634760241(0x61707631, float:2.7723345E20)
            if (r5 == r7) goto L62e
            r7 = 1684108849(0x64617631, float:1.6636136E22)
            if (r5 != r7) goto L31f
            r28 = r66
            r26 = r0
            r21 = r2
            r22 = r5
            r29 = r9
            r30 = r10
            r51 = r12
            r52 = r13
            r23 = r15
            r27 = r20
            r38 = 3
            r45 = 16
            goto L646
        L31f:
            r7 = 1836069985(0x6d703461, float:4.6462328E27)
            if (r5 == r7) goto L60c
            r7 = 1701733217(0x656e6361, float:7.0359778E22)
            if (r5 == r7) goto L60c
            r7 = 1633889587(0x61632d33, float:2.6191674E20)
            if (r5 == r7) goto L60c
            r7 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r5 == r7) goto L60c
            r7 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r5 == r7) goto L60c
            r7 = 1835823201(0x6d6c7061, float:4.573395E27)
            if (r5 == r7) goto L60c
            r7 = 1685353315(0x64747363, float:1.803728E22)
            if (r5 == r7) goto L60c
            r7 = 1685353317(0x64747365, float:1.8037282E22)
            if (r5 == r7) goto L60c
            r7 = 1685353320(0x64747368, float:1.8037286E22)
            if (r5 == r7) goto L60c
            r7 = 1685353324(0x6474736c, float:1.803729E22)
            if (r5 == r7) goto L60c
            r7 = 1685353336(0x64747378, float:1.8037304E22)
            if (r5 == r7) goto L60c
            r7 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r5 == r7) goto L60c
            r7 = 1935767394(0x73617762, float:1.7863284E31)
            if (r5 == r7) goto L60c
            r7 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r5 == r7) goto L60c
            r7 = 1936684916(0x736f7774, float:1.89725E31)
            if (r5 == r7) goto L60c
            r7 = 1953984371(0x74776f73, float:7.841539E31)
            if (r5 == r7) goto L60c
            r7 = 778924082(0x2e6d7032, float:5.398721E-11)
            if (r5 == r7) goto L60c
            r7 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r5 == r7) goto L60c
            r7 = 1835557169(0x6d686131, float:4.4948762E27)
            if (r5 == r7) goto L60c
            r7 = 1835560241(0x6d686d31, float:4.495783E27)
            if (r5 == r7) goto L60c
            r7 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r5 == r7) goto L60c
            r7 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r5 == r7) goto L60c
            r7 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r5 == r7) goto L60c
            r7 = 1332770163(0x4f707573, float:4.034229E9)
            if (r5 == r7) goto L60c
            r7 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r5 == r7) goto L60c
            r7 = 1767992678(0x69616d66, float:1.7032808E25)
            if (r5 == r7) goto L60c
            r7 = 1768973165(0x6970636d, float:1.8163233E25)
            if (r5 == r7) goto L60c
            r7 = 1718641517(0x6670636d, float:2.8380051E23)
            if (r5 != r7) goto L3c5
            r28 = r66
            r27 = r68
            r26 = r0
            r21 = r2
            r22 = r5
            r29 = r9
            r30 = r10
            r51 = r12
            r52 = r13
            r23 = r15
            r38 = 3
            r45 = 16
            goto L624
        L3c5:
            r7 = 1954034535(0x74783367, float:7.865797E31)
            r8 = 1414810956(0x54544d4c, float:3.6473196E12)
            if (r5 == r8) goto L3e3
            if (r5 == r7) goto L3e3
            r7 = 2004251764(0x77767474, float:4.998699E33)
            if (r5 == r7) goto L3e3
            r7 = 1937010800(0x73747070, float:1.9366469E31)
            if (r5 == r7) goto L3e3
            r7 = 1664495672(0x63363038, float:3.360782E21)
            if (r5 == r7) goto L3e3
            r7 = 1836070003(0x6d703473, float:4.646238E27)
            if (r5 != r7) goto L3e6
        L3e3:
            r45 = 16
            goto L449
        L3e6:
            r7 = 1835365492(0x6d657474, float:4.4383032E27)
            if (r5 != r7) goto L429
            r45 = 16
            int r8 = r15 + 16
            r2.N(r8)
            if (r5 != r7) goto L415
            r2.v()
            java.lang.String r5 = r2.v()
            if (r5 == 0) goto L415
            z3.r$a r7 = new z3.r$a
            r7.<init>()
            java.lang.String r8 = java.lang.Integer.toString(r25)
            r7.f86947a = r8
            java.lang.String r5 = p509z3.A.n(r5)
            r7.f86959n = r5
            z3.r r5 = new z3.r
            r5.<init>(r7)
            r9.f75895b = r5
        L415:
            r26 = r0
            r0 = r2
            r2 = r9
            r30 = r10
            r51 = r12
            r52 = r13
            r23 = r15
            r27 = r20
            r38 = 3
            r45 = 16
            goto L64a
        L429:
            r7 = 1667329389(0x63616d6d, float:4.1584024E21)
            if (r5 != r7) goto L415
            z3.r$a r5 = new z3.r$a
            r5.<init>()
            java.lang.String r7 = java.lang.Integer.toString(r25)
            r5.f86947a = r7
            java.lang.String r7 = "application/x-camera-motion"
            java.lang.String r7 = p509z3.A.n(r7)
            r5.f86959n = r7
            z3.r r7 = new z3.r
            r7.<init>(r5)
            r9.f75895b = r7
            goto L415
        L449:
            int r7 = r15 + 16
            r2.N(r7)
            java.lang.String r7 = "application/ttml+xml"
            r28 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r5 != r8) goto L466
            r21 = r2
            r30 = r10
            r51 = r12
            r52 = r13
            r12 = r28
            r5 = 0
            r38 = 3
            goto L5dc
        L466:
            r8 = 1954034535(0x74783367, float:7.865797E31)
            if (r5 != r8) goto L48a
            int r5 = r24 + (-16)
            byte[] r7 = new byte[r5]
            r8 = r19
            r2.k(r7, r8, r5)
            Uf.l0 r5 = Uf.E.E(r7)
            java.lang.String r7 = "application/x-quicktime-tx3g"
            r21 = r2
            r30 = r10
            r51 = r12
            r52 = r13
            r12 = r28
        L484:
            r38 = 3
            r45 = 16
            goto L5dc
        L48a:
            r8 = 2004251764(0x77767474, float:4.998699E33)
            if (r5 != r8) goto L49d
            java.lang.String r7 = "application/x-mp4-vtt"
        L491:
            r21 = r2
            r30 = r10
            r51 = r12
            r52 = r13
            r12 = r28
        L49b:
            r5 = 0
            goto L484
        L49d:
            r8 = 1937010800(0x73747070, float:1.9366469E31)
            if (r5 != r8) goto L4ad
            r21 = r2
            r30 = r10
            r51 = r12
            r52 = r13
            r12 = r41
            goto L49b
        L4ad:
            r7 = 1664495672(0x63363038, float:3.360782E21)
            if (r5 != r7) goto L4b9
            r7 = r17
            r9.f75897d = r7
            java.lang.String r7 = "application/x-mp4-cea-608"
            goto L491
        L4b9:
            r7 = 1836070003(0x6d703473, float:4.646238E27)
            if (r5 != r7) goto L606
            int r5 = r2.f1639b
            r7 = 4
            r2.O(r7)
            int r7 = r2.m()
            r8 = 1702061171(0x65736473, float:7.183675E22)
            if (r7 != r8) goto L5cc
            t4.b$c r5 = c(r5, r2)
            byte[] r5 = r5.f75887b
            if (r5 == 0) goto L4da
            int r7 = r5.length
            r8 = 64
            if (r7 == r8) goto L4e8
        L4da:
            r21 = r2
            r30 = r10
            r51 = r12
            r52 = r13
            r38 = 3
            r45 = 16
            goto L5fc
        L4e8:
            int r7 = r5.length
            if (r7 != r8) goto L4ed
            r7 = 1
            goto L4ee
        L4ed:
            r7 = 0
        L4ee:
            F3.m.y(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r8 = 16
            r7.<init>(r8)
            r21 = r2
            r8 = 0
        L4fb:
            int r2 = r5.length
            r38 = 3
            int r2 = r2 + (-3)
            if (r8 >= r2) goto L586
            r2 = r5[r8]
            r17 = 1
            int r22 = r8 + 1
            r23 = r5
            r5 = r23[r22]
            r39 = 2
            int r22 = r8 + 2
            r26 = r8
            r8 = r23[r22]
            int r22 = r26 + 3
            r30 = r10
            r10 = r23[r22]
            int r2 = Yf.b.k1(r2, r5, r8, r10)
            r45 = 16
            int r5 = r2 >> 16
            r8 = 255(0xff, float:3.57E-43)
            r5 = r5 & r8
            r44 = 8
            int r10 = r2 >> 8
            r10 = r10 & r8
            r2 = r2 & r8
            int r10 = r10 + (-128)
            r8 = 14075(0x36fb, float:1.9723E-41)
            r27 = r2
            r2 = 10000(0x2710, float:1.4013E-41)
            int r8 = J3.F.a(r10, r8, r2, r5)
            int r2 = r27 + (-128)
            r51 = r12
            int r12 = r2 * 3455
            r52 = r13
            r13 = 10000(0x2710, float:1.4013E-41)
            int r12 = r12 / r13
            int r12 = r5 - r12
            int r10 = r10 * 7169
            int r10 = r10 / r13
            int r12 = r12 - r10
            r10 = 17790(0x457e, float:2.4929E-41)
            int r2 = J3.F.a(r2, r10, r13, r5)
            r5 = 0
            r10 = 255(0xff, float:3.57E-43)
            int r8 = C3.d0.j(r8, r5, r10)
            r45 = 16
            int r8 = r8 << 16
            int r12 = C3.d0.j(r12, r5, r10)
            r44 = 8
            int r12 = r12 << 8
            r8 = r8 | r12
            int r2 = C3.d0.j(r2, r5, r10)
            r2 = r2 | r8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r5 = "%06x"
            java.lang.String r2 = java.lang.String.format(r5, r2)
            r7.add(r2)
            r47 = 4
            int r8 = r26 + 4
            r5 = r23
            r10 = r30
            r12 = r51
            r13 = r52
            goto L4fb
        L586:
            r30 = r10
            r51 = r12
            r52 = r13
            r45 = 16
            java.lang.String r2 = "size: "
            java.lang.String r5 = "x"
            java.lang.String r8 = "\npalette: "
            java.lang.StringBuilder r2 = A.e.d(r2, r4, r5, r6, r8)
            Tf.f r5 = new Tf.f
            java.lang.String r8 = ", "
            r5.<init>(r8)
            java.util.Iterator r7 = r7.iterator()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r5.a(r8, r7)
            java.lang.String r5 = r8.toString()
            r2.append(r5)
            java.lang.String r5 = "\n"
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            int r5 = C3.d0.f1720a
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r2 = r2.getBytes(r5)
            Uf.l0 r2 = Uf.E.E(r2)
            java.lang.String r5 = "application/vobsub"
            r7 = r5
            r5 = r2
            goto L5da
        L5cc:
            r21 = r2
            r30 = r10
            r51 = r12
            r52 = r13
            r38 = 3
            r45 = 16
            r5 = 0
            r7 = 0
        L5da:
            r12 = r28
        L5dc:
            if (r7 == 0) goto L5fc
            z3.r$a r2 = new z3.r$a
            r2.<init>()
            java.lang.String r8 = java.lang.Integer.toString(r25)
            r2.f86947a = r8
            java.lang.String r7 = p509z3.A.n(r7)
            r2.f86959n = r7
            r2.f86950d = r0
            r2.f86964s = r12
            r2.f86962q = r5
            z3.r r5 = new z3.r
            r5.<init>(r2)
            r9.f75895b = r5
        L5fc:
            r26 = r0
            r2 = r9
            r23 = r15
            r27 = r20
            r0 = r21
            goto L64a
        L606:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L60c:
            r51 = r12
            r52 = r13
            r38 = 3
            r45 = 16
            r28 = r66
            r27 = r68
            r26 = r0
            r21 = r2
            r22 = r5
            r29 = r9
            r30 = r10
            r23 = r15
        L624:
            b(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r27 = r20
        L629:
            r0 = r21
            r2 = r29
            goto L64a
        L62e:
            r51 = r12
            r52 = r13
            r38 = 3
            r45 = 16
            r28 = r66
            r26 = r0
            r21 = r2
            r22 = r5
            r29 = r9
            r30 = r10
            r23 = r15
            r27 = r20
        L646:
            k(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            goto L629
        L64a:
            int r15 = r23 + r24
            r0.N(r15)
            r17 = 1
            int r10 = r30 + 1
            r9 = r2
            r20 = r27
            r5 = r35
            r7 = r49
            r12 = r51
            r13 = r52
            r17 = 1
            r19 = 0
            r2 = r0
            r0 = r26
            goto L27f
        L667:
            r49 = r7
            r2 = r9
            r51 = r12
            r52 = r13
            r38 = 3
            r45 = 16
            if (r67 != 0) goto L6e7
            r0 = 1701082227(0x65647473, float:6.742798E22)
            D3.d$a r0 = r14.b(r0)
            if (r0 == 0) goto L6e7
            r4 = 1701606260(0x656c7374, float:6.9788014E22)
            D3.d$b r0 = r0.c(r4)
            if (r0 != 0) goto L68a
            r0 = 0
            r10 = 8
            goto L6d8
        L68a:
            C3.K r0 = r0.f2551b
            r10 = 8
            r0.N(r10)
            int r4 = r0.m()
            int r4 = e(r4)
            int r5 = r0.E()
            long[] r6 = new long[r5]
            long[] r7 = new long[r5]
            r8 = 0
        L6a2:
            if (r8 >= r5) goto L6d4
            r9 = 1
            if (r4 != r9) goto L6ac
            long r12 = r0.G()
            goto L6b0
        L6ac:
            long r12 = r0.C()
        L6b0:
            r6[r8] = r12
            if (r4 != r9) goto L6b9
            long r12 = r0.u()
            goto L6be
        L6b9:
            int r12 = r0.m()
            long r12 = (long) r12
        L6be:
            r7[r8] = r12
            short r12 = r0.x()
            if (r12 != r9) goto L6cc
            r12 = 2
            r0.O(r12)
            int r8 = r8 + r9
            goto L6a2
        L6cc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unsupported media rate."
            r0.<init>(r1)
            throw r0
        L6d4:
            android.util.Pair r0 = android.util.Pair.create(r6, r7)
        L6d8:
            if (r0 == 0) goto L6e9
            java.lang.Object r4 = r0.first
            long[] r4 = (long[]) r4
            java.lang.Object r0 = r0.second
            long[] r0 = (long[]) r0
            r36 = r0
            r35 = r4
            goto L6ed
        L6e7:
            r10 = 8
        L6e9:
            r35 = 0
            r36 = 0
        L6ed:
            z3.r r0 = r2.f75895b
            if (r0 != 0) goto L6f5
            r0 = r69
            r6 = 0
            goto L749
        L6f5:
            if (r3 == 0) goto L726
            D3.c r4 = new D3.c
            r4.<init>(r3)
            z3.r$a r0 = r0.a()
            z3.r r3 = r2.f75895b
            z3.z r3 = r3.l
            if (r3 == 0) goto L712
            r7 = 1
            z3.z$a[] r5 = new z3.z.a[r7]
            r19 = 0
            r5[r19] = r4
            z3.z r3 = r3.a(r5)
            goto L71e
        L712:
            r7 = 1
            r19 = 0
            z3.z r3 = new z3.z
            z3.z$a[] r5 = new z3.z.a[r7]
            r5[r19] = r4
            r3.<init>(r5)
        L71e:
            r0.f86957k = r3
            z3.r r3 = new z3.r
            r3.<init>(r0)
            r0 = r3
        L726:
            t4.l r20 = new t4.l
            int r3 = r2.f75897d
            t4.m[] r4 = r2.f75894a
            int r2 = r2.f75896c
            r21 = r25
            r25 = r31
            r27 = r33
            r29 = r49
            r22 = r51
            r23 = r53
            r31 = r0
            r34 = r2
            r32 = r3
            r33 = r4
            r20.<init>(r21, r22, r23, r25, r27, r29, r31, r32, r33, r34, r35, r36)
            r0 = r69
            r6 = r20
        L749:
            java.lang.Object r2 = r0.apply(r6)
            t4.l r2 = (p394t4.l) r2
            if (r2 != 0) goto L75c
            r1 = r11
            r17 = 1
            r19 = 0
            r47 = 4
            r48 = -1
            goto Le89
        L75c:
            r3 = 1835297121(0x6d646961, float:4.4181236E27)
            D3.d$a r3 = r14.b(r3)
            r3.getClass()
            r5 = 1835626086(0x6d696e66, float:4.515217E27)
            D3.d$a r3 = r3.b(r5)
            r3.getClass()
            r5 = 1937007212(0x7374626c, float:1.9362132E31)
            D3.d$a r3 = r3.b(r5)
            r3.getClass()
            r4 = 1937011578(0x7374737a, float:1.936741E31)
            D3.d$b r4 = r3.c(r4)
            z3.r r5 = r2.f76026g
            if (r4 == 0) goto L78b
            t4.b$h r6 = new t4.b$h
            r6.<init>(r4, r5)
            goto L799
        L78b:
            r4 = 1937013298(0x73747a32, float:1.9369489E31)
            D3.d$b r4 = r3.c(r4)
            if (r4 == 0) goto Le9a
            t4.b$i r6 = new t4.b$i
            r6.<init>(r4)
        L799:
            int r4 = r6.getSampleCount()
            if (r4 != 0) goto L7ce
            t4.o r20 = new t4.o
            r8 = 0
            long[] r3 = new long[r8]
            int[] r4 = new int[r8]
            long[] r5 = new long[r8]
            int[] r6 = new int[r8]
            int[] r7 = new int[r8]
            r29 = 0
            r31 = 0
            r24 = 0
            r28 = 0
            r21 = r2
            r22 = r3
            r23 = r4
            r25 = r5
            r26 = r6
            r27 = r7
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r29, r31)
            r1 = r11
            r0 = r20
            r19 = 0
            r47 = 4
            r48 = -1
            goto Le84
        L7ce:
            int r7 = r2.f76021b
            r12 = 2
            if (r7 != r12) goto L7ef
            long r7 = r2.f76025f
            int r9 = (r7 > r41 ? 1 : (r7 == r41 ? 0 : -1))
            if (r9 <= 0) goto L7ef
            float r9 = (float) r4
            float r7 = (float) r7
            r8 = 1232348160(0x49742400, float:1000000.0)
            float r7 = r7 / r8
            float r9 = r9 / r7
            z3.r$a r5 = r5.a()
            r5.f86969y = r9
            z3.r r7 = new z3.r
            r7.<init>(r5)
            t4.l r2 = r2.a(r7)
        L7ef:
            r5 = 1937007471(0x7374636f, float:1.9362445E31)
            D3.d$b r5 = r3.c(r5)
            if (r5 != 0) goto L804
            r5 = 1668232756(0x636f3634, float:4.4126776E21)
            D3.d$b r5 = r3.c(r5)
            r5.getClass()
            r7 = 1
            goto L805
        L804:
            r7 = 0
        L805:
            r8 = 1937011555(0x73747363, float:1.9367382E31)
            D3.d$b r8 = r3.c(r8)
            r8.getClass()
            r9 = 1937011827(0x73747473, float:1.9367711E31)
            D3.d$b r9 = r3.c(r9)
            r9.getClass()
            r12 = 1937011571(0x73747373, float:1.9367401E31)
            D3.d$b r12 = r3.c(r12)
            if (r12 == 0) goto L825
            C3.K r12 = r12.f2551b
            goto L826
        L825:
            r12 = 0
        L826:
            r13 = 1668576371(0x63747473, float:4.5093966E21)
            D3.d$b r3 = r3.c(r13)
            if (r3 == 0) goto L832
            C3.K r3 = r3.f2551b
            goto L833
        L832:
            r3 = 0
        L833:
            t4.b$b r13 = new t4.b$b
            C3.K r8 = r8.f2551b
            C3.K r5 = r5.f2551b
            r13.<init>(r8, r5, r7)
            C3.K r5 = r9.f2551b
            r7 = 12
            r5.N(r7)
            int r8 = r5.E()
            r17 = 1
            int r8 = r8 + (-1)
            int r9 = r5.E()
            int r14 = r5.E()
            if (r3 == 0) goto L85d
            r3.N(r7)
            int r15 = r3.E()
            goto L85e
        L85d:
            r15 = 0
        L85e:
            if (r12 == 0) goto L876
            r12.N(r7)
            int r7 = r12.E()
            if (r7 <= 0) goto L872
            int r18 = r12.E()
            r17 = 1
            int r18 = r18 + (-1)
            goto L878
        L872:
            r12 = 0
        L873:
            r18 = -1
            goto L878
        L876:
            r7 = 0
            goto L873
        L878:
            int r10 = r6.a()
            z3.r r0 = r2.f76026g
            r20 = r3
            java.lang.String r3 = r0.f86915o
            r21 = r0
            r0 = -1
            if (r10 == r0) goto L8a7
            java.lang.String r0 = "audio/raw"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L89f
            java.lang.String r0 = "audio/g711-mlaw"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L89f
            java.lang.String r0 = "audio/g711-alaw"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L8a7
        L89f:
            if (r8 != 0) goto L8a7
            if (r15 != 0) goto L8a7
            if (r7 != 0) goto L8a7
            r0 = 1
            goto L8a8
        L8a7:
            r0 = 0
        L8a8:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            if (r12 != 0) goto L8b2
            r30 = 1
            goto L8b4
        L8b2:
            r30 = 0
        L8b4:
            if (r0 == 0) goto L963
            int r0 = r13.f75877a
            long[] r4 = new long[r0]
            int[] r5 = new int[r0]
        L8bc:
            boolean r6 = r13.a()
            if (r6 == 0) goto L8cd
            int r6 = r13.f75878b
            long r7 = r13.f75880d
            r4[r6] = r7
            int r7 = r13.f75879c
            r5[r6] = r7
            goto L8bc
        L8cd:
            long r6 = (long) r14
            r8 = 8192(0x2000, float:1.148E-41)
            int r8 = r8 / r10
            r9 = 0
            r12 = 0
        L8d3:
            if (r9 >= r0) goto L8e1
            r13 = r5[r9]
            int r13 = C3.d0.g(r13, r8)
            int r12 = r12 + r13
            r17 = 1
            int r9 = r9 + 1
            goto L8d3
        L8e1:
            long[] r9 = new long[r12]
            int[] r13 = new int[r12]
            long[] r14 = new long[r12]
            int[] r15 = new int[r12]
            r18 = r4
            r20 = r5
            r23 = r6
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r22 = 0
        L8f5:
            if (r4 >= r0) goto L942
            r25 = r20[r4]
            r26 = r18[r4]
            r27 = r26
            r26 = r4
            r4 = r25
            r25 = r0
            r0 = r22
        L905:
            if (r4 <= 0) goto L933
            int r22 = java.lang.Math.min(r8, r4)
            r9[r7] = r27
            r29 = r4
            int r4 = r10 * r22
            r13[r7] = r4
            int r6 = r6 + r4
            int r0 = java.lang.Math.max(r0, r4)
            r31 = r6
            r4 = r7
            long r6 = (long) r5
            long r6 = r6 * r23
            r14[r4] = r6
            r17 = 1
            r15[r4] = r17
            r6 = r13[r4]
            long r6 = (long) r6
            long r27 = r27 + r6
            int r5 = r5 + r22
            int r6 = r29 - r22
            int r7 = r4 + 1
            r4 = r6
            r6 = r31
            goto L905
        L933:
            r4 = r7
            r17 = 1
            int r7 = r26 + 1
            r22 = r7
            r7 = r4
            r4 = r22
            r22 = r0
            r0 = r25
            goto L8f5
        L942:
            long r4 = (long) r5
            long r4 = r4 * r23
            long r6 = (long) r6
            r0 = 0
            if (r70 == 0) goto L94b
            long[] r9 = new long[r0]
        L94b:
            if (r70 == 0) goto L94f
            int[] r13 = new int[r0]
        L94f:
            if (r70 == 0) goto L953
            long[] r14 = new long[r0]
        L953:
            if (r70 == 0) goto L957
            int[] r15 = new int[r0]
        L957:
            r34 = r11
            r33 = r12
            r18 = r22
            r48 = -1
            r22 = r4
            goto Laec
        L963:
            r0 = 0
            if (r70 == 0) goto L969
            long[] r10 = new long[r0]
            goto L96b
        L969:
            long[] r10 = new long[r4]
        L96b:
            r22 = r5
            if (r70 == 0) goto L972
            int[] r5 = new int[r0]
            goto L974
        L972:
            int[] r5 = new int[r4]
        L974:
            r23 = r6
            if (r70 == 0) goto L97b
            long[] r6 = new long[r0]
            goto L97d
        L97b:
            long[] r6 = new long[r4]
        L97d:
            r24 = r7
            if (r70 == 0) goto L984
            int[] r7 = new int[r0]
            goto L986
        L984:
            int[] r7 = new int[r4]
        L986:
            r0 = r18
            r18 = r12
            r12 = r0
            r34 = r11
            r0 = r24
            r27 = r41
            r31 = r27
            r35 = r31
            r1 = 0
            r11 = 0
            r25 = 0
            r26 = 0
            r24 = r15
            r15 = 0
        L99e:
            if (r15 >= r4) goto La70
            r29 = r25
            r25 = 1
        L9a4:
            if (r29 != 0) goto L9c1
            boolean r25 = r13.a()
            if (r25 == 0) goto L9c1
            r33 = r8
            r37 = r9
            long r8 = r13.f75880d
            r40 = r4
            int r4 = r13.f75879c
            r29 = r4
            r35 = r8
            r8 = r33
            r9 = r37
            r4 = r40
            goto L9a4
        L9c1:
            r40 = r4
            r33 = r8
            r37 = r9
            if (r25 != 0) goto L9ed
            java.lang.String r4 = "Unexpected end of chunk data"
            C3.C1005x.g(r4)
            if (r70 != 0) goto L9e9
            long[] r4 = java.util.Arrays.copyOf(r10, r15)
            int[] r5 = java.util.Arrays.copyOf(r5, r15)
            long[] r6 = java.util.Arrays.copyOf(r6, r15)
            int[] r7 = java.util.Arrays.copyOf(r7, r15)
            r9 = r4
            r13 = r5
            r14 = r6
        L9e3:
            r4 = r15
            r5 = r29
            r15 = r7
            goto La7f
        L9e9:
            r13 = r5
            r14 = r6
            r9 = r10
            goto L9e3
        L9ed:
            if (r20 == 0) goto La04
        L9ef:
            if (r26 != 0) goto La00
            if (r24 <= 0) goto La00
            int r26 = r20.E()
            int r11 = r20.m()
            r48 = -1
            int r24 = r24 + (-1)
            goto L9ef
        La00:
            r48 = -1
            int r26 = r26 + (-1)
        La04:
            int r4 = r23.readNextSampleSize()
            long r8 = (long) r4
            long r31 = r31 + r8
            if (r4 <= r1) goto La0e
            r1 = r4
        La0e:
            if (r70 != 0) goto La30
            r10[r15] = r35
            r5[r15] = r4
            r43 = r5
            long r4 = (long) r11
            long r4 = r27 + r4
            r6[r15] = r4
            if (r18 != 0) goto La1f
            r4 = 1
            goto La20
        La1f:
            r4 = 0
        La20:
            r7[r15] = r4
            r17 = 1
            if (r15 != r12) goto La34
            r7[r15] = r17
            java.lang.Integer r4 = java.lang.Integer.valueOf(r15)
            r3.add(r4)
            goto La34
        La30:
            r43 = r5
            r17 = 1
        La34:
            if (r18 == 0) goto La46
            if (r15 != r12) goto La46
            r48 = -1
            int r0 = r0 + (-1)
            if (r0 <= 0) goto La48
            int r4 = r18.E()
            int r4 = r4 + (-1)
            r12 = r4
            goto La48
        La46:
            r48 = -1
        La48:
            long r4 = (long) r14
            long r27 = r27 + r4
            int r4 = r37 + (-1)
            if (r4 != 0) goto La5c
            if (r33 <= 0) goto La5c
            int r4 = r22.E()
            int r5 = r22.m()
            int r14 = r33 + (-1)
            goto La5f
        La5c:
            r5 = r14
            r14 = r33
        La5f:
            long r35 = r35 + r8
            int r25 = r29 + (-1)
            r17 = 1
            int r15 = r15 + 1
            r9 = r4
            r8 = r14
            r4 = r40
            r14 = r5
            r5 = r43
            goto L99e
        La70:
            r40 = r4
            r43 = r5
            r33 = r8
            r37 = r9
            r14 = r6
            r15 = r7
            r9 = r10
            r5 = r25
            r13 = r43
        La7f:
            long r6 = (long) r11
            long r6 = r27 + r6
            if (r20 == 0) goto La98
        La84:
            if (r24 <= 0) goto La98
            int r8 = r20.E()
            if (r8 == 0) goto La90
            r8 = 0
            r48 = -1
            goto La9b
        La90:
            r20.m()
            r48 = -1
            int r24 = r24 + (-1)
            goto La84
        La98:
            r48 = -1
            r8 = 1
        La9b:
            if (r0 != 0) goto Laab
            if (r37 != 0) goto Laab
            if (r5 != 0) goto Laab
            if (r33 != 0) goto Laab
            if (r26 != 0) goto Laab
            if (r8 != 0) goto Laa8
            goto Laab
        Laa8:
            r18 = r1
            goto Lae6
        Laab:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Inconsistent stbl box for track "
            r10.<init>(r11)
            int r11 = r2.f76020a
            java.lang.String r12 = ": remainingSynchronizationSamples "
            r18 = r1
            java.lang.String r1 = ", remainingSamplesAtTimestampDelta "
            I3.C1283d.f(r10, r11, r12, r0, r1)
            java.lang.String r0 = ", remainingSamplesInChunk "
            java.lang.String r1 = ", remainingTimestampDeltaChanges "
            r11 = r37
            I3.C1283d.f(r10, r11, r0, r5, r1)
            r0 = r33
            r10.append(r0)
            java.lang.String r0 = ", remainingSamplesAtTimestampOffset "
            r10.append(r0)
            r0 = r26
            r10.append(r0)
            if (r8 != 0) goto Lada
            java.lang.String r0 = ", ctts invalid"
            goto Ladc
        Lada:
            java.lang.String r0 = ""
        Ladc:
            r10.append(r0)
            java.lang.String r0 = r10.toString()
            C3.C1005x.g(r0)
        Lae6:
            r33 = r4
            r22 = r6
            r6 = r31
        Laec:
            long r0 = r2.f76025f
            int r4 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            r10 = 2147483647(0x7fffffff, double:1.060997895E-314)
            if (r4 <= 0) goto Lb1b
            r4 = 8
            long r53 = r6 * r4
            r55 = 1000000(0xf4240, double:4.940656E-318)
            java.math.RoundingMode r59 = java.math.RoundingMode.HALF_DOWN
            r57 = r0
            long r0 = C3.d0.V(r53, r55, r57, r59)
            int r4 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r4 <= 0) goto Lb1b
            int r4 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r4 >= 0) goto Lb1b
            z3.r$a r4 = r21.a()
            int r0 = (int) r0
            r4.f86954h = r0
            z3.r r0 = r4.a()
            t4.l r2 = r2.a(r0)
        Lb1b:
            java.math.RoundingMode r59 = java.math.RoundingMode.DOWN
            r24 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r2.f76022c
            r26 = r0
            r28 = r59
            long r31 = C3.d0.V(r22, r24, r26, r28)
            int[] r29 = Yf.b.n1(r3)
            long r0 = r2.f76022c
            long[] r4 = r2.f76028i
            if (r4 != 0) goto Lb54
            if (r70 != 0) goto Lb39
            C3.d0.U(r14, r0)
        Lb39:
            t4.o r22 = new t4.o
            r23 = r2
            r24 = r9
            r25 = r13
            r27 = r14
            r28 = r15
            r26 = r18
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r33)
        Lb4a:
            r0 = r22
            r1 = r34
            r19 = 0
            r47 = 4
            goto Le84
        Lb54:
            r24 = r9
            r25 = r13
            r27 = r14
            r28 = r15
            r26 = r18
            r5 = -1
            long[] r7 = r2.f76029j
            if (r70 == 0) goto Lbae
            r7.getClass()
            int r0 = r4.length
            r9 = 1
            if (r0 != r9) goto Lb85
            r19 = 0
            r0 = r4[r19]
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 != 0) goto Lb85
            r0 = r7[r19]
            long r53 = r22 - r0
            r55 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r2.f76022c
            r57 = r0
            long r0 = C3.d0.V(r53, r55, r57, r59)
        Lb82:
            r31 = r0
            goto Lba6
        Lb85:
            r0 = 0
        Lb86:
            int r1 = r4.length
            if (r0 >= r1) goto Lb98
            r8 = r7[r0]
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 == 0) goto Lb93
            r8 = r4[r0]
            long r41 = r41 + r8
        Lb93:
            r17 = 1
            int r0 = r0 + 1
            goto Lb86
        Lb98:
            java.math.RoundingMode r9 = java.math.RoundingMode.DOWN
            r5 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r2.f76023d
            r3 = r41
            long r0 = C3.d0.V(r3, r5, r7, r9)
            goto Lb82
        Lba6:
            t4.o r22 = new t4.o
            r23 = r2
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r33)
            goto Lb4a
        Lbae:
            r14 = r27
            int r8 = r4.length
            int r9 = r2.f76021b
            z3.r r12 = r2.f76026g
            r13 = 1
            if (r8 != r13) goto Lc7e
            if (r9 != r13) goto Lc7e
            int r8 = r14.length
            r13 = 2
            if (r8 < r13) goto Lc7e
            r7.getClass()
            r8 = 0
            r20 = r7[r8]
            r53 = r4[r8]
            r31 = r5
            long r5 = r2.f76022c
            r35 = r10
            long r10 = r2.f76023d
            r55 = r5
            r57 = r10
            long r5 = C3.d0.V(r53, r55, r57, r59)
            long r5 = r20 + r5
            int r10 = r14.length
            r17 = 1
            int r10 = r10 + (-1)
            r11 = 4
            int r15 = C3.d0.j(r11, r8, r10)
            r47 = r11
            int r11 = r14.length
            int r11 = r11 + (-4)
            int r10 = C3.d0.j(r11, r8, r10)
            r39 = r14[r8]
            int r8 = (r39 > r20 ? 1 : (r39 == r20 ? 0 : -1))
            if (r8 > 0) goto Lc07
            r39 = r14[r15]
            int r8 = (r20 > r39 ? 1 : (r20 == r39 ? 0 : -1))
            if (r8 >= 0) goto Lc07
            r10 = r14[r10]
            int r8 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r8 >= 0) goto Lc07
            r10 = 2
            long r10 = r22 + r10
            int r8 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r8 > 0) goto Lc07
            r8 = 1
            goto Lc08
        Lc07:
            r8 = 0
        Lc08:
            if (r8 == 0) goto Lc7b
            long r5 = r22 - r5
            r10 = r41
            long r5 = java.lang.Math.max(r10, r5)
            r19 = 0
            r10 = r14[r19]
            long r53 = r20 - r10
            int r8 = r12.f86886H
            long r10 = (long) r8
            r27 = r14
            long r13 = r2.f76022c
            r55 = r10
            r57 = r13
            long r10 = C3.d0.V(r53, r55, r57, r59)
            int r8 = r12.f86886H
            long r13 = (long) r8
            r53 = r5
            long r5 = r2.f76022c
            r57 = r5
            r55 = r13
            long r5 = C3.d0.V(r53, r55, r57, r59)
            r41 = 0
            int r8 = (r10 > r41 ? 1 : (r10 == r41 ? 0 : -1))
            if (r8 != 0) goto Lc46
            int r8 = (r5 > r41 ? 1 : (r5 == r41 ? 0 : -1))
            if (r8 == 0) goto Lc41
            goto Lc46
        Lc41:
            r8 = r63
            r14 = r27
            goto Lc84
        Lc46:
            int r8 = (r10 > r35 ? 1 : (r10 == r35 ? 0 : -1))
            if (r8 > 0) goto Lc41
            int r8 = (r5 > r35 ? 1 : (r5 == r35 ? 0 : -1))
            if (r8 > 0) goto Lc41
            int r3 = (int) r10
            r8 = r63
            r8.f28140a = r3
            int r3 = (int) r5
            r8.f28141b = r3
            r14 = r27
            C3.d0.U(r14, r0)
            r19 = 0
            r53 = r4[r19]
            r55 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r2.f76023d
            r57 = r0
            long r31 = C3.d0.V(r53, r55, r57, r59)
            t4.o r22 = new t4.o
            r23 = r2
            r27 = r14
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r33)
        Lc73:
            r0 = r22
            r1 = r34
            r19 = 0
            goto Le84
        Lc7b:
            r8 = r63
            goto Lc84
        Lc7e:
            r8 = r63
            r31 = r5
            r47 = 4
        Lc84:
            int r0 = r4.length
            r13 = 1
            if (r0 != r13) goto Lccc
            r19 = 0
            r0 = r4[r19]
            r41 = 0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 != 0) goto Lccc
            r7.getClass()
            r0 = r7[r19]
            r3 = 0
        Lc98:
            int r4 = r14.length
            if (r3 >= r4) goto Lcb3
            r4 = r14[r3]
            long r53 = r4 - r0
            java.math.RoundingMode r59 = java.math.RoundingMode.DOWN
            r55 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r2.f76022c
            r57 = r4
            long r4 = C3.d0.V(r53, r55, r57, r59)
            r14[r3] = r4
            r17 = 1
            int r3 = r3 + 1
            goto Lc98
        Lcb3:
            long r53 = r22 - r0
            java.math.RoundingMode r59 = java.math.RoundingMode.DOWN
            r55 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r2.f76022c
            r57 = r0
            long r31 = C3.d0.V(r53, r55, r57, r59)
            t4.o r22 = new t4.o
            r23 = r2
            r27 = r14
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r33)
            goto Lc73
        Lccc:
            r0 = r24
            r13 = r25
            r15 = r28
            r1 = r33
            r5 = 1
            if (r9 != r5) goto Lcd9
            r5 = 1
            goto Lcda
        Lcd9:
            r5 = 0
        Lcda:
            int r6 = r4.length
            int[] r6 = new int[r6]
            int r9 = r4.length
            int[] r9 = new int[r9]
            r7.getClass()
            r18 = r3
            r20 = r6
            r21 = r7
            r3 = 0
            r6 = 0
            r10 = 0
            r11 = 0
        Lced:
            int r7 = r4.length
            if (r10 >= r7) goto Ld8f
            r7 = r21[r10]
            int r22 = (r7 > r31 ? 1 : (r7 == r31 ? 0 : -1))
            if (r22 == 0) goto Ld7e
            r53 = r4[r10]
            java.math.RoundingMode r59 = java.math.RoundingMode.DOWN
            r22 = r9
            r23 = r10
            long r9 = r2.f76022c
            r55 = r9
            long r9 = r2.f76023d
            r57 = r9
            long r9 = C3.d0.V(r53, r55, r57, r59)
            long r9 = r9 + r7
            r24 = r11
            r11 = 1
            int r7 = C3.d0.f(r14, r7, r11)
            r20[r23] = r7
            int r7 = C3.d0.b(r14, r9, r5)
            int r8 = r7 + (-1)
            r17 = r8
            r25 = r11
            r8 = 0
        Ld1f:
            int r11 = r14.length
            if (r7 >= r11) goto Ld35
            r27 = r14[r7]
            int r11 = (r27 > r9 ? 1 : (r27 == r9 ? 0 : -1))
            if (r11 >= 0) goto Ld2b
            r17 = r7
            goto Ld32
        Ld2b:
            int r8 = r8 + 1
            int r11 = r12.f86917q
            if (r8 <= r11) goto Ld32
            goto Ld35
        Ld32:
            int r7 = r7 + 1
            goto Ld1f
        Ld35:
            int r17 = r17 + 1
            r22[r23] = r17
            r7 = r20[r23]
        Ld3b:
            r8 = r20[r23]
            if (r8 <= 0) goto Ld4a
            r9 = r15[r8]
            r9 = r9 & 1
            if (r9 != 0) goto Ld4a
            int r8 = r8 + (-1)
            r20[r23] = r8
            goto Ld3b
        Ld4a:
            r19 = 0
            if (r8 != 0) goto Ld69
            r8 = r15[r19]
            r8 = r8 & 1
            if (r8 != 0) goto Ld69
            r20[r23] = r7
        Ld56:
            r7 = r20[r23]
            r8 = r22[r23]
            if (r7 >= r8) goto Ld69
            r8 = r15[r7]
            r8 = r8 & 1
            if (r8 != 0) goto Ld69
            int r7 = r7 + 1
            r20[r23] = r7
            r25 = 1
            goto Ld56
        Ld69:
            r7 = r22[r23]
            r8 = r20[r23]
            int r9 = r7 - r8
            int r9 = r9 + r3
            if (r6 == r8) goto Ld74
            r3 = 1
            goto Ld76
        Ld74:
            r3 = r19
        Ld76:
            r3 = r24 | r3
            r11 = r3
            r6 = r7
            r3 = r9
        Ld7b:
            r17 = 1
            goto Ld87
        Ld7e:
            r22 = r9
            r23 = r10
            r24 = r11
            r19 = 0
            goto Ld7b
        Ld87:
            int r10 = r23 + 1
            r8 = r63
            r9 = r22
            goto Lced
        Ld8f:
            r22 = r9
            r24 = r11
            r19 = 0
            if (r3 == r1) goto Ld99
            r1 = 1
            goto Ld9b
        Ld99:
            r1 = r19
        Ld9b:
            r1 = r24 | r1
            if (r1 == 0) goto Lda2
            long[] r9 = new long[r3]
            goto Lda3
        Lda2:
            r9 = r0
        Lda3:
            if (r1 == 0) goto Lda8
            int[] r5 = new int[r3]
            goto Lda9
        Lda8:
            r5 = r13
        Lda9:
            if (r1 == 0) goto Ldae
            r8 = r19
            goto Ldb0
        Ldae:
            r8 = r26
        Ldb0:
            if (r1 == 0) goto Ldb5
            int[] r6 = new int[r3]
            goto Ldb6
        Ldb5:
            r6 = r15
        Ldb6:
            if (r1 == 0) goto Ldbe
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            goto Ldc0
        Ldbe:
            r7 = r18
        Ldc0:
            long[] r3 = new long[r3]
            r18 = r1
            r26 = r8
            r8 = r19
            r10 = r8
            r11 = r10
            r53 = 0
        Ldcc:
            int r1 = r4.length
            if (r8 >= r1) goto Le4c
            r23 = r21[r8]
            r1 = r20[r8]
            r27 = r3
            r3 = r22[r8]
            r25 = r4
            if (r18 == 0) goto Lde6
            int r4 = r3 - r1
            java.lang.System.arraycopy(r0, r1, r9, r11, r4)
            java.lang.System.arraycopy(r13, r1, r5, r11, r4)
            java.lang.System.arraycopy(r15, r1, r6, r11, r4)
        Lde6:
            r4 = r26
        Lde8:
            if (r1 >= r3) goto Le3b
            java.math.RoundingMode r59 = java.math.RoundingMode.DOWN
            r55 = 1000000(0xf4240, double:4.940656E-318)
            r28 = r0
            r26 = r1
            long r0 = r2.f76023d
            r57 = r0
            long r0 = C3.d0.V(r53, r55, r57, r59)
            r31 = r14[r26]
            long r55 = r31 - r23
            r57 = 1000000(0xf4240, double:4.940656E-318)
            r31 = r0
            long r0 = r2.f76022c
            r61 = r59
            r59 = r0
            long r0 = C3.d0.V(r55, r57, r59, r61)
            r41 = 0
            int r29 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r29 >= 0) goto Le15
            r10 = 1
        Le15:
            long r0 = r31 + r0
            r27[r11] = r0
            if (r18 == 0) goto Le21
            r0 = r5[r11]
            if (r0 <= r4) goto Le21
            r4 = r13[r26]
        Le21:
            if (r18 == 0) goto Le33
            if (r30 != 0) goto Le33
            r0 = r6[r11]
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Le34
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r7.add(r0)
            goto Le34
        Le33:
            r1 = 1
        Le34:
            int r11 = r11 + r1
            int r0 = r26 + 1
            r1 = r0
            r0 = r28
            goto Lde8
        Le3b:
            r28 = r0
            r1 = 1
            r41 = 0
            r23 = r25[r8]
            long r53 = r53 + r23
            int r8 = r8 + r1
            r26 = r4
            r4 = r25
            r3 = r27
            goto Ldcc
        Le4c:
            r27 = r3
            r1 = 1
            java.math.RoundingMode r59 = java.math.RoundingMode.DOWN
            r55 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r2.f76023d
            r57 = r3
            long r31 = C3.d0.V(r53, r55, r57, r59)
            if (r10 == 0) goto Le6c
            z3.r$a r0 = r12.a()
            r0.f86965t = r1
            z3.r r0 = r0.a()
            t4.l r2 = r2.a(r0)
        Le6c:
            r23 = r2
            t4.o r22 = new t4.o
            int[] r29 = Yf.b.n1(r7)
            int r0 = r9.length
            r33 = r0
            r25 = r5
            r28 = r6
            r24 = r9
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r33)
            r0 = r22
            r1 = r34
        Le84:
            r1.add(r0)
            r17 = 1
        Le89:
            int r13 = r52 + 1
            r0 = r62
            r11 = r1
            r8 = r45
            r2 = r46
            r4 = r47
            r9 = r48
            r3 = 8
            goto L10
        Le9a:
            java.lang.String r0 = "Track has no sample table size information"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        Lea2:
            r1 = r11
            return r1
    }

    public static p509z3.z j(D3.d.b r19) {
            r2 = 1
            r3 = r19
            C3.K r3 = r3.f2551b
            r4 = 8
            r3.N(r4)
            z3.z r5 = new z3.z
            r6 = 0
            z3.z$a[] r7 = new z3.z.a[r6]
            r5.<init>(r7)
        L12:
            int r7 = r3.a()
            if (r7 < r4) goto L3f8
            int r7 = r3.f1639b
            int r8 = r3.m()
            int r9 = r3.m()
            r10 = 0
            r11 = 1835365473(0x6d657461, float:4.4382975E27)
            r12 = 4
            if (r9 != r11) goto L2e4
            r3.N(r7)
            int r9 = r7 + r8
            r3.O(r4)
            a(r3)
        L34:
            int r11 = r3.f1639b
            if (r11 >= r9) goto L2d4
            int r14 = r3.m()
            int r15 = r3.m()
            r16 = 12
            r1 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r15 != r1) goto L2c9
            r3.N(r11)
            int r11 = r11 + r14
            r3.O(r4)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L53:
            int r9 = r3.f1639b
            if (r9 >= r11) goto L2bb
            java.lang.String r14 = "Skipped unknown metadata entry: "
            int r15 = r3.m()
            int r15 = r15 + r9
            int r9 = r3.m()
            int r4 = r9 >> 24
            r4 = r4 & 255(0xff, float:3.57E-43)
            r13 = 169(0xa9, float:2.37E-43)
            java.lang.String r0 = "TCON"
            if (r4 == r13) goto L70
            r13 = 253(0xfd, float:3.55E-43)
            if (r4 != r13) goto L73
        L70:
            r10 = -1
            goto L1b9
        L73:
            r4 = 1735291493(0x676e7265, float:1.1260334E24)
            if (r9 != r4) goto L99
            int r4 = p394t4.f.c(r3)     // Catch: java.lang.Throwable -> La5
            int r4 = r4 - r2
            java.lang.String r4 = p274n4.i.a(r4)     // Catch: java.lang.Throwable -> La5
            if (r4 == 0) goto L8d
            n4.m r9 = new n4.m     // Catch: java.lang.Throwable -> La5
            Uf.l0 r4 = Uf.E.E(r4)     // Catch: java.lang.Throwable -> La5
            r9.<init>(r0, r10, r4)     // Catch: java.lang.Throwable -> La5
            goto L93
        L8d:
            java.lang.String r0 = "Failed to parse standard genre code"
            C3.C1005x.g(r0)     // Catch: java.lang.Throwable -> La5
            r9 = r10
        L93:
            r3.N(r15)
            r10 = -1
            goto L2ac
        L99:
            r0 = 1684632427(0x6469736b, float:1.7225632E22)
            if (r9 != r0) goto La8
            java.lang.String r0 = "TPOS"
            n4.m r9 = p394t4.f.b(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        La5:
            r0 = move-exception
            goto L2b7
        La8:
            r0 = 1953655662(0x74726b6e, float:7.6825853E31)
            if (r9 != r0) goto Lb4
            java.lang.String r0 = "TRCK"
            n4.m r9 = p394t4.f.b(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        Lb4:
            r0 = 1953329263(0x746d706f, float:7.5247484E31)
            if (r9 != r0) goto Lc0
            java.lang.String r0 = "TBPM"
            n4.h r9 = p394t4.f.d(r9, r0, r3, r2, r6)     // Catch: java.lang.Throwable -> La5
            goto L93
        Lc0:
            r0 = 1668311404(0x6370696c, float:4.434815E21)
            if (r9 != r0) goto Lcc
            java.lang.String r0 = "TCMP"
            n4.h r9 = p394t4.f.d(r9, r0, r3, r2, r2)     // Catch: java.lang.Throwable -> La5
            goto L93
        Lcc:
            r0 = 1668249202(0x636f7672, float:4.4173067E21)
            if (r9 != r0) goto Ld6
            n4.a r9 = p394t4.f.a(r3)     // Catch: java.lang.Throwable -> La5
            goto L93
        Ld6:
            r0 = 1631670868(0x61415254, float:2.2288462E20)
            if (r9 != r0) goto Le2
            java.lang.String r0 = "TPE2"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        Le2:
            r0 = 1936682605(0x736f6e6d, float:1.8969706E31)
            if (r9 != r0) goto Lee
            java.lang.String r0 = "TSOT"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        Lee:
            r0 = 1936679276(0x736f616c, float:1.8965681E31)
            if (r9 != r0) goto Lfa
            java.lang.String r0 = "TSOA"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        Lfa:
            r0 = 1936679282(0x736f6172, float:1.8965689E31)
            if (r9 != r0) goto L106
            java.lang.String r0 = "TSOP"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        L106:
            r0 = 1936679265(0x736f6161, float:1.8965668E31)
            if (r9 != r0) goto L112
            java.lang.String r0 = "TSO2"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        L112:
            r0 = 1936679791(0x736f636f, float:1.8966304E31)
            if (r9 != r0) goto L11f
            java.lang.String r0 = "TSOC"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        L11f:
            r0 = 1920233063(0x72746e67, float:4.84146E30)
            if (r9 != r0) goto L12c
            java.lang.String r0 = "ITUNESADVISORY"
            n4.h r9 = p394t4.f.d(r9, r0, r3, r6, r6)     // Catch: java.lang.Throwable -> La5
            goto L93
        L12c:
            r0 = 1885823344(0x70676170, float:2.8643533E29)
            if (r9 != r0) goto L139
            java.lang.String r0 = "ITUNESGAPLESS"
            n4.h r9 = p394t4.f.d(r9, r0, r3, r6, r2)     // Catch: java.lang.Throwable -> La5
            goto L93
        L139:
            r0 = 1936683886(0x736f736e, float:1.8971255E31)
            if (r9 != r0) goto L146
            java.lang.String r0 = "TVSHOWSORT"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        L146:
            r0 = 1953919848(0x74767368, float:7.810338E31)
            if (r9 != r0) goto L153
            java.lang.String r0 = "TVSHOW"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L93
        L153:
            r0 = 757935405(0x2d2d2d2d, float:9.8439425E-12)
            if (r9 != r0) goto L1b6
            r0 = r10
            r4 = r0
            r9 = -1
            r13 = -1
        L15c:
            int r14 = r3.f1639b     // Catch: java.lang.Throwable -> La5
            if (r14 >= r15) goto L193
            int r18 = r3.m()     // Catch: java.lang.Throwable -> La5
            int r10 = r3.m()     // Catch: java.lang.Throwable -> La5
            r3.O(r12)     // Catch: java.lang.Throwable -> La5
            r12 = 1835360622(0x6d65616e, float:4.4368658E27)
            if (r10 != r12) goto L177
            int r0 = r18 + (-12)
            java.lang.String r0 = r3.w(r0)     // Catch: java.lang.Throwable -> La5
            goto L190
        L177:
            r12 = 1851878757(0x6e616d65, float:1.7441594E28)
            if (r10 != r12) goto L183
            int r4 = r18 + (-12)
            java.lang.String r4 = r3.w(r4)     // Catch: java.lang.Throwable -> La5
            goto L190
        L183:
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            if (r10 != r12) goto L18b
            r9 = r14
            r13 = r18
        L18b:
            int r10 = r18 + (-12)
            r3.O(r10)     // Catch: java.lang.Throwable -> La5
        L190:
            r10 = 0
            r12 = 4
            goto L15c
        L193:
            if (r0 == 0) goto L1af
            if (r4 == 0) goto L1af
            r10 = -1
            if (r9 != r10) goto L19b
            goto L1b0
        L19b:
            r3.N(r9)     // Catch: java.lang.Throwable -> La5
            r9 = 16
            r3.O(r9)     // Catch: java.lang.Throwable -> La5
            int r13 = r13 - r9
            java.lang.String r9 = r3.w(r13)     // Catch: java.lang.Throwable -> La5
            n4.j r12 = new n4.j     // Catch: java.lang.Throwable -> La5
            r12.<init>(r0, r4, r9)     // Catch: java.lang.Throwable -> La5
            r9 = r12
            goto L1b1
        L1af:
            r10 = -1
        L1b0:
            r9 = 0
        L1b1:
            r3.N(r15)
            goto L2ac
        L1b6:
            r10 = -1
            goto L284
        L1b9:
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            r4 = r4 & r9
            r12 = 6516084(0x636d74, float:9.130979E-39)
            if (r4 != r12) goto L1fb
            int r0 = r3.m()     // Catch: java.lang.Throwable -> La5
            int r4 = r3.m()     // Catch: java.lang.Throwable -> La5
            r12 = 1684108385(0x64617461, float:1.6635614E22)
            if (r4 != r12) goto L1e5
            r4 = 8
            r3.O(r4)     // Catch: java.lang.Throwable -> La5
            r17 = 16
            int r0 = r0 + (-16)
            java.lang.String r0 = r3.w(r0)     // Catch: java.lang.Throwable -> La5
            n4.e r4 = new n4.e     // Catch: java.lang.Throwable -> La5
            java.lang.String r9 = "und"
            r4.<init>(r9, r0, r0)     // Catch: java.lang.Throwable -> La5
            r9 = r4
            goto L1b1
        L1e5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La5
            java.lang.String r4 = "Failed to parse comment attribute: "
            r0.<init>(r4)     // Catch: java.lang.Throwable -> La5
            java.lang.String r4 = D3.d.a(r9)     // Catch: java.lang.Throwable -> La5
            r0.append(r4)     // Catch: java.lang.Throwable -> La5
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> La5
            C3.C1005x.g(r0)     // Catch: java.lang.Throwable -> La5
            goto L1b0
        L1fb:
            r12 = 7233901(0x6e616d, float:1.0136854E-38)
            if (r4 == r12) goto L2a4
            r12 = 7631467(0x74726b, float:1.0693963E-38)
            if (r4 != r12) goto L207
            goto L2a4
        L207:
            r12 = 6516589(0x636f6d, float:9.131686E-39)
            if (r4 == r12) goto L29c
            r12 = 7828084(0x777274, float:1.0969482E-38)
            if (r4 != r12) goto L213
            goto L29c
        L213:
            r12 = 6578553(0x646179, float:9.218516E-39)
            if (r4 != r12) goto L21f
            java.lang.String r0 = "TDRC"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L21f:
            r12 = 4280916(0x415254, float:5.998841E-39)
            if (r4 != r12) goto L22b
            java.lang.String r0 = "TPE1"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L22b:
            r12 = 7630703(0x746f6f, float:1.0692892E-38)
            if (r4 != r12) goto L238
            java.lang.String r0 = "TSSE"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L238:
            r12 = 6384738(0x616c62, float:8.946924E-39)
            if (r4 != r12) goto L245
            java.lang.String r0 = "TALB"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L245:
            r12 = 7108978(0x6c7972, float:9.9618E-39)
            if (r4 != r12) goto L252
            java.lang.String r0 = "USLT"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L252:
            r12 = 6776174(0x67656e, float:9.495442E-39)
            if (r4 != r12) goto L25d
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L25d:
            r0 = 6779504(0x677270, float:9.500109E-39)
            if (r4 != r0) goto L26a
            java.lang.String r0 = "TIT1"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L26a:
            r0 = 7173742(0x6d766e, float:1.0052554E-38)
            if (r4 != r0) goto L277
            java.lang.String r0 = "MVNM"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L277:
            r0 = 7173737(0x6d7669, float:1.0052547E-38)
            if (r4 != r0) goto L284
            java.lang.String r0 = "MVIN"
            n4.h r9 = p394t4.f.d(r9, r0, r3, r2, r6)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L284:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La5
            r0.<init>(r14)     // Catch: java.lang.Throwable -> La5
            java.lang.String r4 = D3.d.a(r9)     // Catch: java.lang.Throwable -> La5
            r0.append(r4)     // Catch: java.lang.Throwable -> La5
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> La5
            C3.C1005x.b(r0)     // Catch: java.lang.Throwable -> La5
            r3.N(r15)
            r9 = 0
            goto L2ac
        L29c:
            java.lang.String r0 = "TCOM"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L2a4:
            java.lang.String r0 = "TIT2"
            n4.m r9 = p394t4.f.e(r9, r3, r0)     // Catch: java.lang.Throwable -> La5
            goto L1b1
        L2ac:
            if (r9 == 0) goto L2b1
            r1.add(r9)
        L2b1:
            r4 = 8
            r10 = 0
            r12 = 4
            goto L53
        L2b7:
            r3.N(r15)
            throw r0
        L2bb:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L2c3
        L2c1:
            r10 = 0
            goto L2d7
        L2c3:
            z3.z r10 = new z3.z
            r10.<init>(r1)
            goto L2d7
        L2c9:
            r10 = -1
            int r11 = r11 + r14
            r3.N(r11)
            r4 = 8
            r10 = 0
            r12 = 4
            goto L34
        L2d4:
            r16 = 12
            goto L2c1
        L2d7:
            z3.z r0 = r5.b(r10)
            r5 = r0
            r14 = r16
            r11 = 16
            r13 = 8
            goto L3f1
        L2e4:
            r10 = -1
            r16 = 12
            r0 = 1936553057(0x736d7461, float:1.8813092E31)
            r1 = 2
            if (r9 != r0) goto L39e
            r3.N(r7)
            int r0 = r7 + r8
            r4 = r16
            r3.O(r4)
        L2f7:
            int r4 = r3.f1639b
            if (r4 >= r0) goto L391
            int r9 = r3.m()
            int r11 = r3.m()
            r12 = 1935766900(0x73617574, float:1.7862687E31)
            if (r11 != r12) goto L384
            r11 = 16
            if (r9 >= r11) goto L313
            r10 = 0
            r13 = 8
            r14 = 12
            goto L398
        L313:
            r12 = 4
            r3.O(r12)
            r4 = r6
            r9 = r4
            r13 = r10
        L31a:
            if (r4 >= r1) goto L32d
            int r10 = r3.A()
            int r12 = r3.A()
            if (r10 != 0) goto L328
            r13 = r12
            goto L32b
        L328:
            if (r10 != r2) goto L32b
            r9 = r12
        L32b:
            int r4 = r4 + r2
            goto L31a
        L32d:
            r1 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            r4 = 12
            if (r13 != r4) goto L33b
            r0 = 240(0xf0, float:3.36E-43)
        L336:
            r13 = 8
            r14 = 12
            goto L370
        L33b:
            r4 = 13
            if (r13 != r4) goto L342
            r0 = 120(0x78, float:1.68E-43)
            goto L336
        L342:
            r4 = 21
            if (r13 == r4) goto L348
            r0 = r1
            goto L336
        L348:
            int r4 = r3.a()
            r13 = 8
            if (r4 < r13) goto L355
            int r4 = r3.f1639b
            int r4 = r4 + r13
            if (r4 <= r0) goto L358
        L355:
            r14 = 12
            goto L36f
        L358:
            int r0 = r3.m()
            int r4 = r3.m()
            r14 = 12
            if (r0 < r14) goto L36f
            r0 = 1936877170(0x73726672, float:1.9204921E31)
            if (r4 == r0) goto L36a
            goto L36f
        L36a:
            int r0 = r3.B()
            goto L370
        L36f:
            r0 = r1
        L370:
            if (r0 != r1) goto L374
        L372:
            r10 = 0
            goto L398
        L374:
            z3.z r10 = new z3.z
            o4.c r1 = new o4.c
            float r0 = (float) r0
            r1.<init>(r0, r9)
            z3.z$a[] r0 = new z3.z.a[r2]
            r0[r6] = r1
            r10.<init>(r0)
            goto L398
        L384:
            r11 = 16
            r12 = 4
            r13 = 8
            r14 = 12
            int r4 = r4 + r9
            r3.N(r4)
            goto L2f7
        L391:
            r11 = 16
            r13 = 8
            r14 = 12
            goto L372
        L398:
            z3.z r0 = r5.b(r10)
        L39c:
            r5 = r0
            goto L3f1
        L39e:
            r14 = r16
            r11 = 16
            r13 = 8
            r0 = -1451722374(0xffffffffa978797a, float:-5.5172426E-14)
            if (r9 != r0) goto L3f1
            short r0 = r3.x()
            r3.O(r1)
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r0 = r3.y(r0, r1)
            r1 = 43
            int r1 = r0.lastIndexOf(r1)
            r4 = 45
            int r4 = r0.lastIndexOf(r4)
            int r1 = java.lang.Math.max(r1, r4)
            java.lang.String r4 = r0.substring(r6, r1)     // Catch: java.lang.Throwable -> L3eb
            float r4 = java.lang.Float.parseFloat(r4)     // Catch: java.lang.Throwable -> L3eb
            int r9 = r0.length()     // Catch: java.lang.Throwable -> L3eb
            int r9 = r9 - r2
            java.lang.String r0 = r0.substring(r1, r9)     // Catch: java.lang.Throwable -> L3eb
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> L3eb
            z3.z r1 = new z3.z     // Catch: java.lang.Throwable -> L3eb
            D3.e r9 = new D3.e     // Catch: java.lang.Throwable -> L3eb
            r9.<init>(r4, r0)     // Catch: java.lang.Throwable -> L3eb
            z3.z$a[] r0 = new z3.z.a[r2]     // Catch: java.lang.Throwable -> L3eb
            r0[r6] = r9     // Catch: java.lang.Throwable -> L3eb
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3eb
            r10 = r1
            goto L3ec
        L3eb:
            r10 = 0
        L3ec:
            z3.z r0 = r5.b(r10)
            goto L39c
        L3f1:
            int r7 = r7 + r8
            r3.N(r7)
            r4 = r13
            goto L12
        L3f8:
            return r5
    }

    public static void k(C3.K r61, int r62, int r63, int r64, int r65, java.lang.String r66, int r67, p509z3.C7053p r68, t4.b.g r69, int r70) throws p509z3.B {
            r0 = r61
            r1 = r63
            r2 = r64
            r3 = r68
            r4 = r69
            r16 = 10
            r17 = 11
            r5 = 16
            r18 = 7
            int r11 = r1 + 16
            r0.N(r11)
            r0.O(r5)
            int r11 = r0.H()
            r19 = 5
            int r7 = r0.H()
            r20 = 3
            r10 = 50
            r0.O(r10)
            int r10 = r0.f1639b
            r21 = 8
            r15 = 1701733238(0x656e6376, float:7.035987E22)
            r22 = 4
            r13 = r62
            if (r13 != r15) goto Lb0
            android.util.Pair r15 = h(r0, r1, r2)
            if (r15 == 0) goto Laa
            java.lang.Object r13 = r15.first
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            if (r3 != 0) goto L4a
            r3 = 0
            goto L54
        L4a:
            java.lang.Object r8 = r15.second
            t4.m r8 = (p394t4.m) r8
            java.lang.String r8 = r8.f76032b
            z3.p r3 = r3.a(r8)
        L54:
            if (r3 == 0) goto L9f
            r8 = 0
            r25 = 1
        L59:
            int r6 = r3.f86823d
            if (r8 >= r6) goto La1
            z3.p$b[] r6 = r3.f86820a
            r6 = r6[r8]
            java.util.UUID r12 = p509z3.C7048k.f86768e
            java.util.UUID r14 = r6.f86825b
            boolean r12 = r12.equals(r14)
            java.lang.Object r14 = r15.second
            t4.m r14 = (p394t4.m) r14
            boolean r9 = r14.f76031a
            Z3.M$a r14 = r14.f76033c
            byte[] r14 = r14.f27996b
            byte[] r1 = new byte[r5]
            boolean r1 = java.util.Arrays.equals(r14, r1)
            byte[] r6 = r6.f86828e
            if (r6 == 0) goto L80
            r14 = r25
            goto L81
        L80:
            r14 = 0
        L81:
            if (r12 == 0) goto L9a
            if (r9 == 0) goto L9a
            if (r14 == 0) goto L9a
            if (r1 == 0) goto L9a
            byte[] r1 = p394t4.i.b(r6)
            java.lang.Object r6 = r15.second
            t4.m r6 = (p394t4.m) r6
            Z3.M$a r6 = r6.f76033c
            byte[] r6 = r6.f27996b
            r8 = 0
            java.lang.System.arraycopy(r1, r8, r6, r8, r5)
            goto La1
        L9a:
            int r8 = r8 + 1
            r1 = r63
            goto L59
        L9f:
            r25 = 1
        La1:
            t4.m[] r1 = r4.f75894a
            java.lang.Object r6 = r15.second
            t4.m r6 = (p394t4.m) r6
            r1[r70] = r6
            goto Lac
        Laa:
            r25 = 1
        Lac:
            r0.N(r10)
            goto Lb2
        Lb0:
            r25 = 1
        Lb2:
            r1 = 1831958048(0x6d317620, float:3.4326032E27)
            java.lang.String r6 = "video/3gpp"
            if (r13 != r1) goto Lbc
            java.lang.String r1 = "video/mpeg"
            goto Lc4
        Lbc:
            r1 = 1211250227(0x48323633, float:182488.8)
            if (r13 != r1) goto Lc3
            r1 = r6
            goto Lc4
        Lc3:
            r1 = 0
        Lc4:
            r9 = 1065353216(0x3f800000, float:1.0)
            r12 = r10
            r39 = r21
            r40 = r39
            r5 = 0
            r14 = 0
            r15 = 0
            r29 = 0
            r30 = 0
            r31 = -1
            r32 = -1
            r33 = -1
            r34 = -1
            r35 = -1
            r36 = -1
            r37 = -1
            r38 = -1
            r41 = 0
            r42 = 0
            r43 = 0
            r10 = r9
            r9 = 0
        Lea:
            int r8 = r12 - r63
            if (r8 >= r2) goto L103
            r0.N(r12)
            int r8 = r0.f1639b
            r68 = r6
            int r6 = r0.m()
            r70 = r9
            if (r6 != 0) goto L121
            int r9 = r0.f1639b
            int r9 = r9 - r63
            if (r9 != r2) goto L121
        L103:
            r43 = r5
            r49 = r7
            r48 = r10
            r50 = r11
            r45 = r14
            r51 = r15
            r2 = r31
            r14 = r36
            r36 = r37
            r7 = r38
            r38 = r39
            r39 = r40
            r37 = r1
            r40 = r3
            goto Lc29
        L121:
            if (r6 <= 0) goto L126
            r9 = r25
            goto L127
        L126:
            r9 = 0
        L127:
            java.lang.String r2 = "childAtomSize must be positive"
            Z3.q.a(r2, r9)
            int r9 = r0.m()
            r44 = r12
            r12 = 1635148611(0x61766343, float:2.8406573E20)
            if (r9 != r12) goto L195
            if (r1 != 0) goto L13d
            r1 = r25
        L13b:
            r2 = 0
            goto L13f
        L13d:
            r1 = 0
            goto L13b
        L13f:
            Z3.q.a(r2, r1)
            int r8 = r8 + 8
            r0.N(r8)
            Z3.d r1 = Z3.C2796d.a(r0)
            int r2 = r1.f28042b
            r4.f75896c = r2
            if (r70 != 0) goto L153
            float r10 = r1.f28051k
        L153:
            java.util.ArrayList r5 = r1.f28041a
            java.lang.String r2 = "video/avc"
            java.lang.String r8 = r1.l
            int r9 = r1.f28050j
            int r12 = r1.f28047g
            r29 = r2
            int r2 = r1.f28048h
            r32 = r2
            int r2 = r1.f28049i
            r36 = r2
            int r2 = r1.f28045e
            int r1 = r1.f28046f
            r39 = r2
            r40 = r3
            r49 = r7
            r50 = r11
            r51 = r15
            r15 = r21
            r3 = r25
            r37 = r29
            r7 = r32
            r38 = r36
            r2 = r43
            r11 = 2
            r23 = 12
            r43 = r5
            r29 = r8
            r32 = r9
            r36 = r12
            r5 = r20
            r8 = 0
            r9 = r70
            r12 = r1
        L192:
            r1 = -1
            goto Lc04
        L195:
            r12 = 1752589123(0x68766343, float:4.6541328E24)
            r45 = r14
            java.lang.String r14 = "video/hevc"
            if (r9 != r12) goto L217
            if (r1 != 0) goto L1a4
            r1 = r25
        L1a2:
            r2 = 0
            goto L1a6
        L1a4:
            r1 = 0
            goto L1a2
        L1a6:
            Z3.q.a(r2, r1)
            int r8 = r8 + 8
            r0.N(r8)
            r8 = 0
            Z3.A r1 = Z3.A.a(r0, r8, r2)
            int r2 = r1.f27943b
            r4.f75896c = r2
            if (r70 != 0) goto L1bb
            float r10 = r1.l
        L1bb:
            int r2 = r1.f27952k
            r5 = -1
            if (r2 == r5) goto L1c2
            r31 = r2
        L1c2:
            java.util.List<byte[]> r5 = r1.f27942a
            int r2 = r1.f27953m
            int r8 = r1.f27944c
            java.lang.String r9 = r1.f27954n
            int r12 = r1.f27945d
            r29 = r2
            int r2 = r1.f27946e
            r32 = r2
            int r2 = r1.f27949h
            r33 = r2
            int r2 = r1.f27950i
            r34 = r2
            int r2 = r1.f27951j
            r35 = r2
            int r2 = r1.f27947f
            r36 = r2
            int r2 = r1.f27948g
            D3.g$k r1 = r1.f27955o
            r40 = r3
            r43 = r5
            r49 = r7
            r50 = r11
            r37 = r14
            r51 = r15
            r5 = r20
            r15 = r21
            r3 = r25
            r7 = r34
            r38 = r35
            r39 = r36
            r14 = r45
            r11 = 2
            r23 = 12
            r34 = r12
            r35 = r32
            r36 = r33
            r12 = r2
            r33 = r8
            r32 = r29
            r8 = 0
            r2 = r1
            r29 = r9
            r1 = -1
        L213:
            r9 = r70
            goto Lc04
        L217:
            r12 = 1818785347(0x6c687643, float:1.12411706E27)
            if (r9 != r12) goto L2f8
            boolean r1 = r14.equals(r1)
            java.lang.String r2 = "lhvC must follow hvcC atom"
            Z3.q.a(r2, r1)
            r12 = r43
            if (r12 == 0) goto L235
            Uf.E<D3.g$a> r1 = r12.f2599a
            int r1 = r1.size()
            r2 = 2
            if (r1 < r2) goto L235
            r1 = r25
            goto L236
        L235:
            r1 = 0
        L236:
            java.lang.String r2 = "must have at least two layers"
            Z3.q.a(r2, r1)
            int r8 = r8 + 8
            r0.N(r8)
            r12.getClass()
            r1 = r25
            Z3.A r2 = Z3.A.a(r0, r1, r12)
            int r1 = r4.f75896c
            int r8 = r2.f27943b
            if (r1 != r8) goto L251
            r1 = 1
            goto L252
        L251:
            r1 = 0
        L252:
            java.lang.String r8 = "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms"
            Z3.q.a(r8, r1)
            int r1 = r2.f27949h
            r8 = -1
            r14 = r36
            if (r1 == r8) goto L268
            if (r14 != r1) goto L262
            r1 = 1
            goto L263
        L262:
            r1 = 0
        L263:
            java.lang.String r9 = "colorSpace must be the same for both views"
            Z3.q.a(r9, r1)
        L268:
            int r1 = r2.f27950i
            r9 = r37
            if (r1 == r8) goto L278
            if (r9 != r1) goto L272
            r1 = 1
            goto L273
        L272:
            r1 = 0
        L273:
            java.lang.String r8 = "colorRange must be the same for both views"
            Z3.q.a(r8, r1)
        L278:
            int r1 = r2.f27951j
            r8 = -1
            if (r1 == r8) goto L28d
            r8 = r38
            if (r8 != r1) goto L285
            r1 = 1
        L282:
            r29 = r8
            goto L287
        L285:
            r1 = 0
            goto L282
        L287:
            java.lang.String r8 = "colorTransfer must be the same for both views"
            Z3.q.a(r8, r1)
            goto L28f
        L28d:
            r29 = r38
        L28f:
            int r1 = r2.f27947f
            r8 = r39
            if (r8 != r1) goto L299
            r1 = 1
        L296:
            r36 = r8
            goto L29b
        L299:
            r1 = 0
            goto L296
        L29b:
            java.lang.String r8 = "bitdepthLuma must be the same for both views"
            Z3.q.a(r8, r1)
            int r1 = r2.f27948g
            r8 = r40
            if (r8 != r1) goto L2aa
            r1 = 1
        L2a7:
            r37 = r8
            goto L2ac
        L2aa:
            r1 = 0
            goto L2a7
        L2ac:
            java.lang.String r8 = "bitdepthChroma must be the same for both views"
            Z3.q.a(r8, r1)
            if (r5 == 0) goto L2c7
            Uf.E$b r1 = Uf.E.f22670b
            Uf.E$a r1 = new Uf.E$a
            r1.<init>()
            r1.e(r5)
            java.util.List<byte[]> r5 = r2.f27942a
            r1.e(r5)
            Uf.l0 r5 = r1.g()
            goto L2cd
        L2c7:
            java.lang.String r1 = "initializationData must be already set from hvcC atom"
            r8 = 0
            Z3.q.a(r1, r8)
        L2cd:
            java.lang.String r1 = "video/mv-hevc"
            java.lang.String r2 = r2.f27954n
            r40 = r3
            r43 = r5
            r49 = r7
            r7 = r9
            r50 = r11
            r51 = r15
            r5 = r20
            r15 = r21
            r38 = r29
            r39 = r36
            r3 = 1
            r8 = 0
            r11 = 2
            r23 = 12
            r9 = r70
            r29 = r2
            r2 = r12
            r36 = r14
            r12 = r37
            r14 = r45
        L2f4:
            r37 = r1
            goto L192
        L2f8:
            r14 = r36
            r36 = r37
            r12 = r43
            r37 = r1
            r1 = r38
            r38 = r39
            r39 = r40
            r40 = r3
            r3 = 1987470147(0x76766343, float:1.2493343E33)
            r43 = r5
            if (r9 != r3) goto L4a6
            if (r37 != 0) goto L314
            r2 = 1
        L312:
            r3 = 0
            goto L316
        L314:
            r2 = 0
            goto L312
        L316:
            Z3.q.a(r3, r2)
            int r8 = r8 + 8
            r0.N(r8)
            int r2 = r0.m()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            if (r2 != 0) goto L496
            int r2 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r3 = 1
            int r8 = r2 >> 1
            r8 = r8 & 3
            r2 = r2 & r3
            if (r2 == 0) goto L333
            r25 = r3
            goto L335
        L333:
            r25 = 0
        L335:
            int r8 = r8 + r3
            java.lang.String r2 = "L"
            if (r25 == 0) goto L3a8
            r0.O(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            int r3 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            int r3 = r3 >> 4
            r3 = r3 & 7
            int r9 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            int r9 = r9 >> 5
            r9 = r9 & 7
            int r29 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r47 = 127(0x7f, float:1.78E-43)
            r5 = r29 & 63
            int r29 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r25 = 1
            int r32 = r29 >> 1
            r32 = r32 & 127(0x7f, float:1.78E-43)
            r29 = r29 & 1
            if (r29 == 0) goto L365
            java.lang.String r2 = "H"
        L365:
            int r29 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r0.O(r5)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r5 = 1
            if (r3 <= r5) goto L390
            int r37 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r38 = r2
            r25 = r5
            r5 = 0
        L378:
            int r2 = r3 + (-1)
            if (r5 >= r2) goto L392
            int r2 = 7 - r5
            int r2 = r37 >> r2
            r2 = r2 & 1
            if (r2 == 0) goto L38a
            r2 = r25
            r0.O(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            goto L38c
        L38a:
            r2 = r25
        L38c:
            int r5 = r5 + r2
            r25 = r2
            goto L378
        L390:
            r38 = r2
        L392:
            int r2 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            int r2 = r2 * 4
            r0.O(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r2 = 6
            r0.O(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r5 = r29
            r3 = r32
            r2 = r38
            r29 = r9
            goto L3ac
        L3a8:
            r3 = 0
            r5 = 0
            r29 = 0
        L3ac:
            int r9 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r48 = r10
            int r10 = r0.f1639b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r49 = r7
            r50 = r11
            r7 = 0
            r11 = 0
        L3ba:
            if (r7 >= r9) goto L3f2
            int r32 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r37 = r7
            r7 = r32 & 31
            r51 = r15
            r15 = 13
            if (r7 == r15) goto L3d3
            r15 = 12
            if (r7 == r15) goto L3d3
            int r7 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            goto L3d4
        L3d3:
            r7 = 1
        L3d4:
            r15 = 0
        L3d5:
            if (r15 >= r7) goto L3eb
            r32 = r7
            int r7 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            int r38 = r7 + 4
            int r11 = r38 + r11
            r0.O(r7)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r25 = 1
            int r15 = r15 + 1
            r7 = r32
            goto L3d5
        L3eb:
            r25 = 1
            int r7 = r37 + 1
            r15 = r51
            goto L3ba
        L3f2:
            r51 = r15
            r0.N(r10)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            byte[] r7 = new byte[r11]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r10 = 0
            r11 = 0
        L3fb:
            if (r10 >= r9) goto L449
            int r15 = r0.A()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r15 = r15 & 31
            r32 = r9
            r9 = 13
            if (r15 == r9) goto L412
            r9 = 12
            if (r15 == r9) goto L412
            int r9 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            goto L413
        L412:
            r9 = 1
        L413:
            r15 = 0
        L414:
            if (r15 >= r9) goto L43c
            r37 = r9
            int r9 = r0.H()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r38 = r10
            byte[] r10 = D3.g.f2557a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r52 = r1
            r39 = r15
            r15 = r22
            r1 = 0
            java.lang.System.arraycopy(r10, r1, r7, r11, r15)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            int r11 = r11 + r15
            r0.k(r7, r11, r9)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            int r11 = r11 + r9
            r25 = 1
            int r15 = r39 + 1
            r9 = r37
            r10 = r38
            r1 = r52
            r22 = 4
            goto L414
        L43c:
            r52 = r1
            r38 = r10
            r25 = 1
            int r10 = r38 + 1
            r9 = r32
            r22 = 4
            goto L3fb
        L449:
            r52 = r1
            java.util.Locale r1 = java.util.Locale.US     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r1.<init>()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            java.lang.String r9 = "vvc1."
            r1.append(r9)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r1.append(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            java.lang.String r3 = "."
            r1.append(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r1.append(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            r1.append(r5)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            java.lang.String r1 = r1.toString()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            Uf.l0 r5 = Uf.E.E(r7)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            int r39 = r29 + 8
            r4.f75896c = r8
            java.lang.String r2 = "video/vvc"
            r9 = r70
            r29 = r1
            r37 = r2
            r43 = r5
            r2 = r12
            r5 = r20
            r15 = r21
            r7 = r36
            r12 = r39
            r10 = r48
            r38 = r52
            r1 = -1
            r3 = 1
            r8 = 0
            r11 = 2
            r23 = 12
            r32 = 16
        L490:
            r36 = r14
            r14 = r45
            goto Lc04
        L496:
            java.lang.String r0 = "Unsupported VVC version"
            r2 = 0
            z3.B r0 = p509z3.B.a(r2, r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
            throw r0     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L49e
        L49e:
            r0 = move-exception
            java.lang.String r1 = "Error parsing VVC configuration"
            z3.B r0 = p509z3.B.a(r0, r1)
            throw r0
        L4a6:
            r52 = r1
            r49 = r7
            r48 = r10
            r50 = r11
            r51 = r15
            r47 = 127(0x7f, float:1.78E-43)
            r1 = 1986361461(0x76657875, float:1.16355385E33)
            if (r9 != r1) goto L59c
            int r15 = r8 + 8
            r0.N(r15)
            int r1 = r0.f1639b
            r3 = 0
        L4bf:
            int r5 = r1 - r8
            if (r5 >= r6) goto L535
            r0.N(r1)
            int r5 = r0.m()
            if (r5 <= 0) goto L4ce
            r7 = 1
            goto L4cf
        L4ce:
            r7 = 0
        L4cf:
            Z3.q.a(r2, r7)
            int r7 = r0.m()
            r9 = 1702454643(0x65796573, float:7.360879E22)
            if (r7 != r9) goto L531
            int r15 = r1 + 8
            r0.N(r15)
            int r3 = r0.f1639b
        L4e2:
            int r7 = r3 - r1
            if (r7 >= r5) goto L52f
            r0.N(r3)
            int r7 = r0.m()
            if (r7 <= 0) goto L4f1
            r9 = 1
            goto L4f2
        L4f1:
            r9 = 0
        L4f2:
            Z3.q.a(r2, r9)
            int r9 = r0.m()
            r10 = 1937011305(0x73747269, float:1.936708E31)
            if (r9 != r10) goto L52b
            r15 = 4
            r0.O(r15)
            int r3 = r0.A()
            t4.b$d r7 = new t4.b$d
            t4.b$f r9 = new t4.b$f
            r10 = 1
            r11 = r3 & 1
            if (r11 != r10) goto L512
            r10 = 1
        L510:
            r11 = 2
            goto L514
        L512:
            r10 = 0
            goto L510
        L514:
            r15 = r3 & 2
            if (r15 != r11) goto L51a
            r11 = 1
            goto L51b
        L51a:
            r11 = 0
        L51b:
            r3 = r3 & 8
            r15 = r21
            if (r3 != r15) goto L523
            r3 = 1
            goto L524
        L523:
            r3 = 0
        L524:
            r9.<init>(r10, r11, r3)
            r7.<init>(r9)
            goto L530
        L52b:
            int r3 = r3 + r7
            r21 = 8
            goto L4e2
        L52f:
            r7 = 0
        L530:
            r3 = r7
        L531:
            int r1 = r1 + r5
            r21 = 8
            goto L4bf
        L535:
            if (r3 != 0) goto L539
            r1 = 0
            goto L53e
        L539:
            t4.b$j r1 = new t4.b$j
            r1.<init>(r3)
        L53e:
            if (r1 == 0) goto L56a
            t4.b$d r1 = r1.f75906a
            t4.b$f r1 = r1.f75890a
            if (r12 == 0) goto L56d
            Uf.E<D3.g$a> r2 = r12.f2599a
            int r2 = r2.size()
            r11 = 2
            if (r2 < r11) goto L56d
            boolean r2 = r1.f75891a
            if (r2 == 0) goto L559
            boolean r2 = r1.f75892b
            if (r2 == 0) goto L559
            r2 = 1
            goto L55a
        L559:
            r2 = 0
        L55a:
            java.lang.String r3 = "both eye views must be marked as available"
            Z3.q.a(r3, r2)
            boolean r1 = r1.f75893c
            r25 = 1
            r1 = r1 ^ 1
            java.lang.String r2 = "for MV-HEVC, eye_views_reversed must be set to false"
            Z3.q.a(r2, r1)
        L56a:
            r2 = r31
            goto L57d
        L56d:
            r2 = r31
            r8 = -1
            if (r2 != r8) goto L57d
            boolean r1 = r1.f75893c
            if (r1 == 0) goto L579
            r1 = r19
            goto L57a
        L579:
            r1 = 4
        L57a:
            r31 = r1
            goto L57f
        L57d:
            r31 = r2
        L57f:
            r9 = r70
            r2 = r12
            r5 = r20
            r7 = r36
            r12 = r39
            r10 = r48
            r1 = -1
            r3 = 1
            r8 = 0
            r11 = 2
            r15 = 8
        L590:
            r23 = 12
            r36 = r14
            r39 = r38
            r14 = r45
            r38 = r52
            goto Lc04
        L59c:
            r2 = r31
            r1 = 1685480259(0x64766343, float:1.8180206E22)
            if (r9 == r1) goto L5ad
            r1 = 1685485123(0x64767643, float:1.8185683E22)
            if (r9 == r1) goto L5ad
            r1 = 1685485379(0x64767743, float:1.8185971E22)
            if (r9 != r1) goto L5bd
        L5ad:
            r31 = r12
            r5 = r20
            r7 = r52
            r1 = -1
            r3 = 1
            r8 = 0
            r11 = 2
            r15 = 8
            r23 = 12
            goto Lbf2
        L5bd:
            r1 = 1987076931(0x76706343, float:1.21891066E33)
            if (r9 != r1) goto L66a
            if (r37 != 0) goto L5c7
            r1 = 1
        L5c5:
            r3 = 0
            goto L5c9
        L5c7:
            r1 = 0
            goto L5c5
        L5c9:
            Z3.q.a(r3, r1)
            r1 = 1987063864(0x76703038, float:1.21789965E33)
            java.lang.String r3 = "video/x-vnd.on2.vp9"
            if (r13 != r1) goto L5d8
            java.lang.String r1 = "video/x-vnd.on2.vp8"
        L5d5:
            r23 = 12
            goto L5da
        L5d8:
            r1 = r3
            goto L5d5
        L5da:
            int r8 = r8 + 12
            r0.N(r8)
            int r5 = r0.A()
            byte r5 = (byte) r5
            int r7 = r0.A()
            byte r7 = (byte) r7
            int r8 = r0.A()
            r22 = 4
            int r9 = r8 >> 4
            r25 = 1
            int r10 = r8 >> 1
            r10 = r10 & 7
            byte r10 = (byte) r10
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L62e
            byte r3 = (byte) r9
            byte[] r11 = C3.C0994l.f1775a
            r15 = 12
            byte[] r11 = new byte[r15]
            r28 = 0
            r11[r28] = r25
            r11[r25] = r25
            r26 = 2
            r11[r26] = r5
            r11[r20] = r26
            r22 = 4
            r11[r22] = r25
            r11[r19] = r7
            r24 = 6
            r11[r24] = r20
            r11[r18] = r25
            r21 = 8
            r11[r21] = r3
            r3 = 9
            r11[r3] = r22
            r11[r16] = r25
            r11[r17] = r10
            Uf.l0 r5 = Uf.E.E(r11)
            goto L630
        L62e:
            r5 = r43
        L630:
            r3 = r8 & 1
            if (r3 == 0) goto L636
            r3 = 1
            goto L637
        L636:
            r3 = 0
        L637:
            int r7 = r0.A()
            int r8 = r0.A()
            int r36 = p509z3.C7049l.f(r7)
            if (r3 == 0) goto L647
            r3 = 1
            goto L648
        L647:
            r3 = 2
        L648:
            int r38 = p509z3.C7049l.g(r8)
            r37 = r1
            r31 = r2
            r7 = r3
            r43 = r5
            r39 = r9
            r2 = r12
            r5 = r20
            r14 = r45
            r10 = r48
            r1 = -1
            r3 = 1
            r8 = 0
            r11 = 2
            r15 = 8
            r23 = 12
            r9 = r70
            r12 = r39
            goto Lc04
        L66a:
            r1 = 1635135811(0x61763143, float:2.8384055E20)
            if (r9 != r1) goto L897
            r21 = 8
            int r1 = r6 + (-8)
            byte[] r3 = new byte[r1]
            r5 = 0
            r0.k(r3, r5, r1)
            Uf.l0 r5 = Uf.E.E(r3)
            int r8 = r8 + 8
            r0.N(r8)
            C3.I r1 = new C3.I
            byte[] r3 = r0.f1638a
            int r7 = r3.length
            r1.<init>(r3, r7)
            int r3 = r0.f1639b
            r21 = 8
            int r3 = r3 * 8
            r1.m(r3)
            r10 = 1
            r1.p(r10)
            r3 = r20
            int r7 = r1.g(r3)
            r3 = 6
            r1.o(r3)
            boolean r3 = r1.f()
            boolean r8 = r1.f()
            r53 = -1
            r11 = 2
            if (r7 != r11) goto L6c5
            if (r3 == 0) goto L6c5
            if (r8 == 0) goto L6b5
            r3 = 12
            goto L6b7
        L6b5:
            r3 = r16
        L6b7:
            if (r8 == 0) goto L6bc
            r7 = 12
            goto L6be
        L6bc:
            r7 = r16
        L6be:
            r56 = r3
            r57 = r7
        L6c2:
            r9 = 13
            goto L6df
        L6c5:
            if (r7 > r11) goto L6da
            if (r3 == 0) goto L6cc
            r7 = r16
            goto L6ce
        L6cc:
            r7 = 8
        L6ce:
            if (r3 == 0) goto L6d3
            r3 = r16
            goto L6d5
        L6d3:
            r3 = 8
        L6d5:
            r57 = r3
            r56 = r7
            goto L6c2
        L6da:
            r56 = r53
            r57 = r56
            goto L6c2
        L6df:
            r1.o(r9)
            r1.n()
            r15 = 4
            int r3 = r1.g(r15)
            r58 = 0
            r10 = 1
            if (r3 == r10) goto L70d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "Unsupported obu_type: "
            r1.<init>(r7)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            C3.C1005x.f(r1)
            z3.l r52 = new z3.l
            r54 = r53
            r55 = r53
            r52.<init>(r53, r54, r55, r56, r57, r58)
        L709:
            r1 = r52
            goto L867
        L70d:
            boolean r3 = r1.f()
            if (r3 == 0) goto L722
            java.lang.String r1 = "Unsupported obu_extension_flag"
            C3.C1005x.f(r1)
            z3.l r52 = new z3.l
            r54 = r53
            r55 = r53
            r52.<init>(r53, r54, r55, r56, r57, r58)
            goto L709
        L722:
            boolean r3 = r1.f()
            r1.n()
            if (r3 == 0) goto L744
            r15 = 8
            int r3 = r1.g(r15)
            r7 = r47
            if (r3 <= r7) goto L744
            java.lang.String r1 = "Excessive obu_size"
            C3.C1005x.f(r1)
            z3.l r52 = new z3.l
            r54 = r53
            r55 = r53
            r52.<init>(r53, r54, r55, r56, r57, r58)
            goto L709
        L744:
            r3 = 3
            int r7 = r1.g(r3)
            r1.n()
            boolean r3 = r1.f()
            if (r3 == 0) goto L761
            java.lang.String r1 = "Unsupported reduced_still_picture_header"
            C3.C1005x.f(r1)
            z3.l r52 = new z3.l
            r54 = r53
            r55 = r53
            r52.<init>(r53, r54, r55, r56, r57, r58)
            goto L709
        L761:
            boolean r3 = r1.f()
            if (r3 == 0) goto L776
            java.lang.String r1 = "Unsupported timing_info_present_flag"
            C3.C1005x.f(r1)
            z3.l r52 = new z3.l
            r54 = r53
            r55 = r53
            r52.<init>(r53, r54, r55, r56, r57, r58)
            goto L709
        L776:
            boolean r3 = r1.f()
            if (r3 == 0) goto L78c
            java.lang.String r1 = "Unsupported initial_display_delay_present_flag"
            C3.C1005x.f(r1)
            z3.l r52 = new z3.l
            r54 = r53
            r55 = r53
            r52.<init>(r53, r54, r55, r56, r57, r58)
            goto L709
        L78c:
            r3 = r19
            int r8 = r1.g(r3)
            r9 = 0
        L793:
            if (r9 > r8) goto L7ad
            r15 = 12
            r1.o(r15)
            int r10 = r1.g(r3)
            r3 = r18
            if (r10 <= r3) goto L7a5
            r1.n()
        L7a5:
            r25 = 1
            int r9 = r9 + 1
            r3 = 5
            r18 = 7
            goto L793
        L7ad:
            r15 = 4
            r25 = 1
            int r3 = r1.g(r15)
            int r8 = r1.g(r15)
            int r3 = r3 + 1
            r1.o(r3)
            int r8 = r8 + 1
            r1.o(r8)
            boolean r3 = r1.f()
            if (r3 == 0) goto L7cd
            r3 = 7
            r1.o(r3)
            goto L7ce
        L7cd:
            r3 = 7
        L7ce:
            r1.o(r3)
            boolean r3 = r1.f()
            if (r3 == 0) goto L7db
            r11 = 2
            r1.o(r11)
        L7db:
            boolean r8 = r1.f()
            if (r8 == 0) goto L7e4
            r8 = 2
            r10 = 1
            goto L7e9
        L7e4:
            r10 = 1
            int r8 = r1.g(r10)
        L7e9:
            if (r8 <= 0) goto L7f4
            boolean r8 = r1.f()
            if (r8 != 0) goto L7f4
            r1.o(r10)
        L7f4:
            if (r3 == 0) goto L7fb
            r3 = 3
            r1.o(r3)
            goto L7fc
        L7fb:
            r3 = 3
        L7fc:
            r1.o(r3)
            boolean r3 = r1.f()
            r11 = 2
            if (r7 != r11) goto L80b
            if (r3 == 0) goto L80b
            r1.n()
        L80b:
            r10 = 1
            if (r7 == r10) goto L816
            boolean r3 = r1.f()
            if (r3 == 0) goto L816
            r3 = 1
            goto L817
        L816:
            r3 = 0
        L817:
            boolean r7 = r1.f()
            if (r7 == 0) goto L854
            r15 = 8
            int r7 = r1.g(r15)
            int r8 = r1.g(r15)
            int r9 = r1.g(r15)
            r10 = 1
            if (r3 != 0) goto L838
            if (r7 != r10) goto L838
            r15 = 13
            if (r8 != r15) goto L838
            if (r9 != 0) goto L838
            r1 = r10
            goto L83e
        L838:
            int r25 = r1.g(r10)
            r1 = r25
        L83e:
            int r53 = p509z3.C7049l.f(r7)
            if (r1 != r10) goto L846
            r1 = 1
            goto L847
        L846:
            r1 = 2
        L847:
            int r3 = p509z3.C7049l.g(r8)
            r55 = r53
            r59 = r57
            r53 = r1
            r57 = r3
            goto L85a
        L854:
            r55 = r53
            r59 = r57
            r57 = r55
        L85a:
            z3.l r54 = new z3.l
            r60 = r58
            r58 = r56
            r56 = r53
            r54.<init>(r55, r56, r57, r58, r59, r60)
            r1 = r54
        L867:
            java.lang.String r3 = "video/av01"
            int r7 = r1.f86781e
            int r8 = r1.f86782f
            int r9 = r1.f86777a
            int r10 = r1.f86778b
            int r1 = r1.f86779c
            r38 = r1
            r31 = r2
            r37 = r3
            r43 = r5
            r39 = r7
            r36 = r9
            r7 = r10
            r2 = r12
            r14 = r45
            r10 = r48
            r1 = -1
            r3 = 1
            r5 = 3
            r11 = 2
            r15 = 8
            r18 = 7
            r19 = 5
            r23 = 12
            r9 = r70
            r12 = r8
            r8 = 0
            goto Lc04
        L897:
            r1 = 1668050025(0x636c6c69, float:4.3612434E21)
            r3 = 25
            if (r9 != r1) goto L8e0
            if (r45 != 0) goto L8ab
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r3)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r1 = r1.order(r3)
            goto L8ad
        L8ab:
            r1 = r45
        L8ad:
            r3 = 21
            r1.position(r3)
            short r3 = r0.x()
            r1.putShort(r3)
            short r3 = r0.x()
            r1.putShort(r3)
            r9 = r70
            r31 = r2
            r2 = r12
        L8c5:
            r7 = r36
            r12 = r39
            r10 = r48
            r3 = 1
            r5 = 3
            r8 = 0
            r11 = 2
            r15 = 8
            r18 = 7
            r19 = 5
            r23 = 12
            r36 = r14
            r39 = r38
            r38 = r52
            r14 = r1
            goto L192
        L8e0:
            r1 = 1835295606(0x6d646376, float:4.4176764E27)
            if (r9 != r1) goto L953
            if (r45 != 0) goto L8f2
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r3)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r1 = r1.order(r3)
            goto L8f4
        L8f2:
            r1 = r45
        L8f4:
            short r3 = r0.x()
            short r5 = r0.x()
            short r7 = r0.x()
            short r8 = r0.x()
            short r9 = r0.x()
            short r10 = r0.x()
            short r11 = r0.x()
            short r15 = r0.x()
            long r45 = r0.C()
            long r53 = r0.C()
            r31 = r12
            r12 = 1
            r1.position(r12)
            r1.putShort(r9)
            r1.putShort(r10)
            r1.putShort(r3)
            r1.putShort(r5)
            r1.putShort(r7)
            r1.putShort(r8)
            r1.putShort(r11)
            r1.putShort(r15)
            r7 = 10000(0x2710, double:4.9407E-320)
            long r9 = r45 / r7
            int r3 = (int) r9
            short r3 = (short) r3
            r1.putShort(r3)
            long r7 = r53 / r7
            int r3 = (int) r7
            short r3 = (short) r3
            r1.putShort(r3)
            r3 = r31
            r31 = r2
            r2 = r3
            r9 = r70
            goto L8c5
        L953:
            r31 = r12
            r1 = 1681012275(0x64323633, float:1.3149704E22)
            if (r9 != r1) goto L980
            if (r37 != 0) goto L95f
            r1 = 1
        L95d:
            r3 = 0
            goto L961
        L95f:
            r1 = 0
            goto L95d
        L961:
            Z3.q.a(r3, r1)
            r1 = r31
            r31 = r2
            r2 = r1
            r37 = r68
        L96b:
            r9 = r70
        L96d:
            r7 = r36
            r12 = r39
            r10 = r48
            r1 = -1
            r3 = 1
            r5 = 3
        L976:
            r8 = 0
            r11 = 2
            r15 = 8
        L97a:
            r18 = 7
            r19 = 5
            goto L590
        L980:
            r3 = 0
            r1 = 1702061171(0x65736473, float:7.183675E22)
            if (r9 != r1) goto L9ad
            if (r37 != 0) goto L98a
            r1 = 1
            goto L98b
        L98a:
            r1 = 0
        L98b:
            Z3.q.a(r3, r1)
            t4.b$c r1 = c(r8, r0)
            byte[] r5 = r1.f75887b
            if (r5 == 0) goto L99b
            Uf.l0 r5 = Uf.E.E(r5)
            goto L99d
        L99b:
            r5 = r43
        L99d:
            java.lang.String r7 = r1.f75886a
            r3 = r31
            r31 = r2
            r2 = r3
            r9 = r70
            r42 = r1
            r43 = r5
            r37 = r7
            goto L96d
        L9ad:
            r1 = 1651798644(0x62747274, float:1.1273132E21)
            if (r9 != r1) goto L9e1
            r21 = 8
            int r8 = r8 + 8
            r0.N(r8)
            r15 = 4
            r0.O(r15)
            long r7 = r0.C()
            long r9 = r0.C()
            t4.b$a r1 = new t4.b$a
            r1.<init>(r9, r7)
            r3 = r31
            r31 = r2
            r2 = r3
            r9 = r70
            r41 = r1
            r15 = r21
            r7 = r36
            r12 = r39
            r10 = r48
            r1 = -1
            r3 = 1
            r5 = 3
            r8 = 0
        L9df:
            r11 = 2
            goto L97a
        L9e1:
            r21 = 8
            r1 = 1885434736(0x70617370, float:2.7909473E29)
            if (r9 != r1) goto La0a
            int r8 = r8 + 8
            r0.N(r8)
            int r1 = r0.E()
            int r5 = r0.E()
            float r1 = (float) r1
            float r5 = (float) r5
            float r1 = r1 / r5
            r3 = r31
            r31 = r2
            r2 = r3
            r10 = r1
            r15 = r21
            r7 = r36
            r12 = r39
            r1 = -1
            r3 = 1
            r5 = 3
            r8 = 0
            r9 = 1
            goto L9df
        La0a:
            r1 = 1937126244(0x73763364, float:1.9506033E31)
            if (r9 != r1) goto La3a
            int r15 = r8 + 8
        La11:
            int r1 = r15 - r8
            if (r1 >= r6) goto La31
            r0.N(r15)
            int r1 = r0.m()
            int r5 = r0.m()
            r7 = 1886547818(0x70726f6a, float:3.0012025E29)
            if (r5 != r7) goto La2f
            byte[] r5 = r0.f1638a
            int r1 = r1 + r15
            byte[] r1 = java.util.Arrays.copyOfRange(r5, r15, r1)
            r30 = r1
            goto La33
        La2f:
            int r15 = r15 + r1
            goto La11
        La31:
            r30 = r3
        La33:
            r1 = r31
            r31 = r2
            r2 = r1
            goto L96b
        La3a:
            r1 = 1936995172(0x73743364, float:1.9347576E31)
            if (r9 != r1) goto La70
            int r1 = r0.A()
            r5 = 3
            r0.O(r5)
            if (r1 != 0) goto La5f
            int r1 = r0.A()
            if (r1 == 0) goto La5e
            r10 = 1
            if (r1 == r10) goto La5c
            r11 = 2
            if (r1 == r11) goto La5a
            if (r1 == r5) goto La58
            goto La5f
        La58:
            r2 = r5
            goto La5f
        La5a:
            r2 = 2
            goto La5f
        La5c:
            r2 = 1
            goto La5f
        La5e:
            r2 = 0
        La5f:
            r1 = r31
            r31 = r2
            r2 = r1
            r9 = r70
            r7 = r36
            r12 = r39
            r10 = r48
            r1 = -1
            r3 = 1
            goto L976
        La70:
            r5 = 3
            r1 = 1634760259(0x61707643, float:2.7723376E20)
            if (r9 != r1) goto Lb66
            r23 = 12
            int r1 = r6 + (-12)
            byte[] r7 = new byte[r1]
            int r8 = r8 + 12
            r0.N(r8)
            r8 = 0
            r0.k(r7, r8, r1)
            byte[] r9 = C3.C0994l.f1775a
            r9 = 17
            if (r1 < r9) goto La8d
            r9 = 1
            goto La8e
        La8d:
            r9 = r8
        La8e:
            java.lang.String r10 = "Invalid APV CSD length: %s"
            F3.m.k(r1, r10, r9)
            r9 = r7[r8]
            r10 = 1
            if (r9 != r10) goto La9a
            r10 = 1
            goto La9b
        La9a:
            r10 = r8
        La9b:
            java.lang.String r11 = "Invalid APV CSD version: %s"
            F3.m.k(r9, r11, r10)
            r19 = 5
            r9 = r7[r19]
            r9 = r9 & 255(0xff, float:3.57E-43)
            r24 = 6
            r10 = r7[r24]
            r10 = r10 & 255(0xff, float:3.57E-43)
            r18 = 7
            r11 = r7[r18]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r12 = C3.d0.f1720a
            java.util.Locale r12 = java.util.Locale.US
            java.lang.String r12 = "apv1.apvf"
            java.lang.String r14 = ".apvl"
            java.lang.String r15 = ".apvb"
            java.lang.StringBuilder r9 = A.e.d(r12, r9, r14, r10, r15)
            r9.append(r11)
            java.lang.String r29 = r9.toString()
            Uf.l0 r9 = Uf.E.E(r7)
            C3.K r10 = new C3.K
            r10.<init>(r7)
            C3.I r11 = new C3.I
            r11.<init>(r7, r1)
            int r1 = r10.f1639b
            r15 = 8
            int r1 = r1 * r15
            r11.m(r1)
            r10 = 1
            r11.p(r10)
            int r1 = r11.g(r15)
            r7 = r8
            r12 = -1
            r36 = -1
            r37 = -1
            r38 = -1
            r39 = -1
        Laef:
            if (r7 >= r1) goto Lb4f
            r11.p(r10)
            int r10 = r11.g(r15)
            r14 = r12
            r12 = r8
        Lafa:
            if (r12 >= r10) goto Lb47
            r3 = 6
            r11.o(r3)
            boolean r14 = r11.f()
            r11.n()
            r3 = r17
            r11.p(r3)
            r3 = 4
            r11.o(r3)
            int r20 = r11.g(r3)
            int r39 = r20 + 8
            r3 = 1
            r11.p(r3)
            if (r14 == 0) goto Lb40
            int r14 = r11.g(r15)
            int r20 = r11.g(r15)
            r11.p(r3)
            boolean r21 = r11.f()
            int r14 = p509z3.C7049l.f(r14)
            if (r21 == 0) goto Lb34
            r21 = r3
            goto Lb36
        Lb34:
            r21 = 2
        Lb36:
            int r20 = p509z3.C7049l.g(r20)
            r36 = r14
            r38 = r20
            r37 = r21
        Lb40:
            int r12 = r12 + r3
            r14 = r39
            r3 = 0
            r17 = 11
            goto Lafa
        Lb47:
            r3 = 1
            int r7 = r7 + r3
            r10 = r3
            r12 = r14
            r3 = 0
            r17 = 11
            goto Laef
        Lb4f:
            r3 = r10
            z3.l r1 = new z3.l
            java.lang.String r1 = "video/apv"
            r7 = r31
            r31 = r2
            r2 = r7
            r43 = r9
            r7 = r37
            r14 = r45
            r10 = r48
            r11 = 2
            r9 = r70
            goto L2f4
        Lb66:
            r3 = 1
            r8 = 0
            r15 = 8
            r18 = 7
            r19 = 5
            r23 = 12
            r1 = 1668246642(0x636f6c72, float:4.4165861E21)
            if (r9 != r1) goto Lbdb
            r1 = -1
            r7 = r52
            if (r14 != r1) goto Lba0
            if (r7 != r1) goto Lba0
            int r9 = r0.m()
            r10 = 1852009592(0x6e636c78, float:1.7596057E28)
            if (r9 == r10) goto Lba2
            r10 = 1852009571(0x6e636c63, float:1.7596032E28)
            if (r9 != r10) goto Lb8b
            goto Lba2
        Lb8b:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Unsupported color type: "
            r10.<init>(r11)
            java.lang.String r9 = D3.d.a(r9)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            C3.C1005x.g(r9)
        Lba0:
            r11 = 2
            goto Lbdf
        Lba2:
            int r7 = r0.H()
            int r9 = r0.H()
            r11 = 2
            r0.O(r11)
            r10 = 19
            if (r6 != r10) goto Lbbc
            int r10 = r0.A()
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto Lbbc
            r10 = r3
            goto Lbbd
        Lbbc:
            r10 = r8
        Lbbd:
            int r36 = p509z3.C7049l.f(r7)
            if (r10 == 0) goto Lbc5
            r7 = r3
            goto Lbc6
        Lbc5:
            r7 = r11
        Lbc6:
            int r9 = p509z3.C7049l.g(r9)
            r10 = r31
            r31 = r2
            r2 = r10
            r12 = r39
            r14 = r45
            r10 = r48
            r39 = r38
            r38 = r9
            goto L213
        Lbdb:
            r7 = r52
            r1 = -1
            goto Lba0
        Lbdf:
            r9 = r31
            r31 = r2
            r2 = r9
            r9 = r70
            r12 = r39
            r10 = r48
        Lbea:
            r39 = r38
            r38 = r7
            r7 = r36
            goto L490
        Lbf2:
            D3.a r9 = D3.a.a(r0)
            r10 = r31
            r31 = r2
            r2 = r10
            r51 = r9
            r12 = r39
            r10 = r48
            r9 = r70
            goto Lbea
        Lc04:
            int r6 = r44 + r6
            r25 = r3
            r20 = r5
            r21 = r15
            r1 = r37
            r3 = r40
            r5 = r43
            r11 = r50
            r15 = r51
            r17 = 11
            r22 = 4
            r43 = r2
            r37 = r7
            r40 = r12
            r7 = r49
            r2 = r64
            r12 = r6
            r6 = r68
            goto Lea
        Lc29:
            if (r51 == 0) goto Lc32
            java.lang.String r1 = "video/dolby-vision"
            r0 = r51
            java.lang.String r0 = r0.f2541a
            goto Lc36
        Lc32:
            r0 = r29
            r1 = r37
        Lc36:
            if (r1 != 0) goto Lc39
            return
        Lc39:
            z3.r$a r3 = new z3.r$a
            r3.<init>()
            java.lang.String r5 = java.lang.Integer.toString(r65)
            r3.f86947a = r5
            java.lang.String r1 = p509z3.A.n(r1)
            r3.f86959n = r1
            r3.f86956j = r0
            r0 = r50
            r3.f86966u = r0
            r0 = r49
            r3.f86967v = r0
            r8 = r34
            r3.w = r8
            r8 = r35
            r3.f86968x = r8
            r9 = r48
            r3.f86926A = r9
            r0 = r67
            r3.f86970z = r0
            r0 = r30
            r3.f86927B = r0
            r3.f86928C = r2
            r0 = r43
            r3.f86962q = r0
            r8 = r32
            r3.f86961p = r8
            r8 = r33
            r3.f86930E = r8
            r0 = r40
            r3.f86963r = r0
            r0 = r66
            r3.f86950d = r0
            if (r45 == 0) goto Lc87
            byte[] r0 = r45.array()
            r27 = r0
            goto Lc89
        Lc87:
            r27 = 0
        Lc89:
            z3.l r0 = new z3.l
            r61 = r0
            r64 = r7
            r62 = r14
            r67 = r27
            r63 = r36
            r65 = r38
            r66 = r39
            r61.<init>(r62, r63, r64, r65, r66, r67)
            r0 = r61
            r3.f86929D = r0
            r0 = r41
            if (r0 == 0) goto Lcb5
            long r1 = r0.f75875a
            int r1 = Yf.b.m1(r1)
            r3.f86954h = r1
            long r0 = r0.f75876b
            int r0 = Yf.b.m1(r0)
            r3.f86955i = r0
            goto Lcc9
        Lcb5:
            r0 = r42
            if (r0 == 0) goto Lcc9
            long r1 = r0.f75888c
            int r1 = Yf.b.m1(r1)
            r3.f86954h = r1
            long r0 = r0.f75889d
            int r0 = Yf.b.m1(r0)
            r3.f86955i = r0
        Lcc9:
            z3.r r0 = new z3.r
            r0.<init>(r3)
            r4.f75895b = r0
            return
    }
}
