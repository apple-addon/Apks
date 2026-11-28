package p028b4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f35028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p028b4.b.C0417b f35029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p450w4.e f35031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.InterfaceC2808p f35033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p028b4.c f35034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f35035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p028b4.e[] f35036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f35037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p028b4.e f35038k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f35039m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f35040n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f35041o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f35042p;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Z3.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f35043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p028b4.b f35044b;

        public a(p028b4.b r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f35044b = r1
                r0.f35043a = r2
                return
        }

        @Override // Z3.F
        public final long getDurationUs() {
                r2 = this;
                long r0 = r2.f35043a
                return r0
        }

        @Override // Z3.F
        public final Z3.F.a getSeekPoints(long r8) {
                r7 = this;
                b4.b r7 = r7.f35044b
                b4.e[] r0 = r7.f35036i
                r1 = 0
                r0 = r0[r1]
                Z3.F$a r0 = r0.b(r8)
                r1 = 1
            Lc:
                b4.e[] r2 = r7.f35036i
                int r3 = r2.length
                if (r1 >= r3) goto L27
                r2 = r2[r1]
                Z3.F$a r2 = r2.b(r8)
                Z3.G r3 = r2.f27975a
                long r3 = r3.f27981b
                Z3.G r5 = r0.f27975a
                long r5 = r5.f27981b
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 >= 0) goto L24
                r0 = r2
            L24:
                int r1 = r1 + 1
                goto Lc
            L27:
                return r0
        }

        @Override // Z3.F
        public final boolean isSeekable() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: renamed from: b4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0417b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f35046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f35047c;
    }

    public b(int r2, p450w4.e r3) {
            r1 = this;
            r1.<init>()
            r1.f35031d = r3
            r3 = 1
            r2 = r2 & r3
            r0 = 0
            if (r2 != 0) goto Lb
            goto Lc
        Lb:
            r3 = r0
        Lc:
            r1.f35030c = r3
            C3.K r2 = new C3.K
            r3 = 12
            r2.<init>(r3)
            r1.f35028a = r2
            b4.b$b r2 = new b4.b$b
            r2.<init>()
            r1.f35029b = r2
            M5.c r2 = new M5.c
            r3 = 4
            r2.<init>(r3)
            r1.f35033f = r2
            b4.e[] r2 = new p028b4.e[r0]
            r1.f35036i = r2
            r2 = -1
            r1.f35039m = r2
            r1.f35040n = r2
            r2 = -1
            r1.l = r2
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.f35035h = r2
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r3) {
            r2 = this;
            r0 = 0
            r2.f35032e = r0
            boolean r0 = r2.f35030c
            if (r0 == 0) goto Lf
            w4.o r0 = new w4.o
            w4.e r1 = r2.f35031d
            r0.<init>(r3, r1)
            r3 = r0
        Lf:
            r2.f35033f = r3
            r0 = -1
            r2.f35037j = r0
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r4) throws java.io.IOException {
            r3 = this;
            C3.K r3 = r3.f35028a
            byte[] r0 = r3.f1638a
            Z3.j r4 = (Z3.C2802j) r4
            r1 = 0
            r2 = 12
            r4.peekFully(r0, r1, r2, r1)
            r3.N(r1)
            int r4 = r3.o()
            r0 = 1179011410(0x46464952, float:12690.33)
            if (r4 == r0) goto L19
            goto L28
        L19:
            r4 = 4
            r3.O(r4)
            int r3 = r3.o()
            r4 = 541677121(0x20495641, float:1.7053901E-19)
            if (r3 != r4) goto L28
            r3 = 1
            return r3
        L28:
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r24, Z3.E r25) throws java.io.IOException {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = 1
            long r3 = r0.f35037j
            r5 = -1
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L2f
            r7 = r1
            Z3.j r7 = (Z3.C2802j) r7
            long r9 = r7.f28092d
            int r7 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r7 < 0) goto L1f
            r11 = 262144(0x40000, double:1.295163E-318)
            long r11 = r11 + r9
            int r7 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r7 <= 0) goto L22
        L1f:
            r7 = r25
            goto L2b
        L22:
            long r3 = r3 - r9
            int r3 = (int) r3
            r4 = r1
            Z3.j r4 = (Z3.C2802j) r4
            r4.h(r3, r8)
            goto L2f
        L2b:
            r7.f27974a = r3
            r3 = r2
            goto L30
        L2f:
            r3 = r8
        L30:
            r0.f35037j = r5
            if (r3 == 0) goto L35
            return r2
        L35:
            int r3 = r0.f35032e
            r4 = 0
            r7 = 1819436136(0x6c726468, float:1.1721368E27)
            r9 = 6
            r11 = 16
            r12 = 1769369453(0x69766f6d, float:1.8620122E25)
            r14 = 4
            r15 = 8
            r16 = r5
            r18 = 8
            r25 = 3
            b4.b$b r10 = r0.f35029b
            r20 = 2
            C3.K r13 = r0.f35028a
            switch(r3) {
                case 0: goto L459;
                case 1: goto L3f8;
                case 2: goto L2e7;
                case 3: goto L250;
                case 4: goto L225;
                case 5: goto L118;
                case 6: goto L59;
                default: goto L53;
            }
        L53:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L59:
            r3 = r1
            Z3.j r3 = (Z3.C2802j) r3
            long r9 = r3.f28092d
            long r5 = r0.f35040n
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 < 0) goto L66
            r0 = -1
            return r0
        L66:
            b4.e r5 = r0.f35038k
            if (r5 == 0) goto Lab
            int r3 = r5.f35064h
            Z3.M r6 = r5.f35058b
            int r1 = r6.a(r1, r3, r8)
            int r3 = r3 - r1
            r5.f35064h = r3
            if (r3 != 0) goto L79
            r1 = r2
            goto L7a
        L79:
            r1 = r8
        L7a:
            if (r1 == 0) goto La6
            int r3 = r5.f35063g
            if (r3 <= 0) goto La1
            int r3 = r5.f35065i
            long r6 = r5.f35061e
            long r9 = (long) r3
            long r6 = r6 * r9
            int r9 = r5.f35062f
            long r9 = (long) r9
            long r12 = r6 / r9
            int[] r6 = r5.f35069n
            int r3 = java.util.Arrays.binarySearch(r6, r3)
            if (r3 < 0) goto L95
            r14 = r2
            goto L96
        L95:
            r14 = r8
        L96:
            int r15 = r5.f35063g
            r16 = 0
            r17 = 0
            Z3.M r11 = r5.f35058b
            r11.e(r12, r14, r15, r16, r17)
        La1:
            int r3 = r5.f35065i
            int r3 = r3 + r2
            r5.f35065i = r3
        La6:
            if (r1 == 0) goto Laa
            r0.f35038k = r4
        Laa:
            return r8
        Lab:
            Z3.j r1 = (Z3.C2802j) r1
            long r5 = r1.f28092d
            r9 = 1
            long r5 = r5 & r9
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto Lb9
            r1.h(r2, r8)
        Lb9:
            byte[] r5 = r13.f1638a
            r6 = 12
            r1.peekFully(r5, r8, r6, r8)
            r13.N(r8)
            int r5 = r13.o()
            r3 = 1414744396(0x5453494c, float:3.6298713E12)
            if (r5 != r3) goto Ldd
            r13.N(r15)
            int r0 = r13.o()
            if (r0 != r12) goto Ld7
            r15 = 12
        Ld7:
            r1.h(r15, r8)
            r1.f28094f = r8
            return r8
        Ldd:
            int r3 = r13.o()
            r6 = 1263424842(0x4b4e554a, float:1.352225E7)
            if (r5 != r6) goto Lef
            long r1 = r1.f28092d
            long r3 = (long) r3
            long r1 = r1 + r3
            long r1 = r1 + r18
            r0.f35037j = r1
            return r8
        Lef:
            r1.h(r15, r8)
            r1.f28094f = r8
            b4.e[] r6 = r0.f35036i
            int r7 = r6.length
            r9 = r8
        Lf8:
            if (r9 >= r7) goto L108
            r10 = r6[r9]
            int r11 = r10.f35059c
            if (r11 == r5) goto L107
            int r11 = r10.f35060d
            if (r11 != r5) goto L105
            goto L107
        L105:
            int r9 = r9 + r2
            goto Lf8
        L107:
            r4 = r10
        L108:
            if (r4 != 0) goto L111
            long r1 = r1.f28092d
            long r3 = (long) r3
            long r1 = r1 + r3
            r0.f35037j = r1
            return r8
        L111:
            r4.f35063g = r3
            r4.f35064h = r3
            r0.f35038k = r4
            return r8
        L118:
            C3.K r3 = new C3.K
            int r5 = r0.f35041o
            r3.<init>(r5)
            byte[] r5 = r3.f1638a
            int r6 = r0.f35041o
            Z3.j r1 = (Z3.C2802j) r1
            r1.readFully(r5, r8, r6, r8)
            int r1 = r3.a()
            if (r1 >= r11) goto L131
            r5 = 0
            goto L149
        L131:
            int r1 = r3.f1639b
            r3.O(r15)
            int r7 = r3.o()
            long r12 = (long) r7
            long r5 = r0.f35039m
            int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r7 <= 0) goto L144
            r5 = 0
            goto L146
        L144:
            long r5 = r5 + r18
        L146:
            r3.N(r1)
        L149:
            int r1 = r3.a()
            if (r1 < r11) goto L1ca
            int r1 = r3.o()
            int r7 = r3.o()
            int r10 = r3.o()
            long r12 = (long) r10
            long r12 = r12 + r5
            r3.O(r14)
            b4.e[] r10 = r0.f35036i
            int r15 = r10.length
            r4 = r8
        L164:
            if (r4 >= r15) goto L178
            r14 = r10[r4]
            r22 = r8
            int r8 = r14.f35059c
            if (r8 == r1) goto L17b
            int r8 = r14.f35060d
            if (r8 != r1) goto L173
            goto L17b
        L173:
            int r4 = r4 + r2
            r8 = r22
            r14 = 4
            goto L164
        L178:
            r22 = r8
            r14 = 0
        L17b:
            if (r14 != 0) goto L182
        L17d:
            r8 = r22
            r4 = 0
            r14 = 4
            goto L149
        L182:
            r1 = r7 & 16
            if (r1 != r11) goto L188
            r1 = r2
            goto L18a
        L188:
            r1 = r22
        L18a:
            long r7 = r14.l
            int r4 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r4 != 0) goto L192
            r14.l = r12
        L192:
            if (r1 == 0) goto L1c4
            int r1 = r14.f35067k
            int[] r4 = r14.f35069n
            int r4 = r4.length
            if (r1 != r4) goto L1b5
            long[] r1 = r14.f35068m
            int r4 = r1.length
            int r4 = r4 * 3
            int r4 = r4 / 2
            long[] r1 = java.util.Arrays.copyOf(r1, r4)
            r14.f35068m = r1
            int[] r1 = r14.f35069n
            int r4 = r1.length
            int r4 = r4 * 3
            int r4 = r4 / 2
            int[] r1 = java.util.Arrays.copyOf(r1, r4)
            r14.f35069n = r1
        L1b5:
            long[] r1 = r14.f35068m
            int r4 = r14.f35067k
            r1[r4] = r12
            int[] r1 = r14.f35069n
            int r7 = r14.f35066j
            r1[r4] = r7
            int r4 = r4 + r2
            r14.f35067k = r4
        L1c4:
            int r1 = r14.f35066j
            int r1 = r1 + r2
            r14.f35066j = r1
            goto L17d
        L1ca:
            r22 = r8
            b4.e[] r1 = r0.f35036i
            int r3 = r1.length
            r4 = r22
        L1d1:
            if (r4 >= r3) goto L1fe
            r5 = r1[r4]
            long[] r6 = r5.f35068m
            int r7 = r5.f35067k
            long[] r6 = java.util.Arrays.copyOf(r6, r7)
            r5.f35068m = r6
            int[] r6 = r5.f35069n
            int r7 = r5.f35067k
            int[] r6 = java.util.Arrays.copyOf(r6, r7)
            r5.f35069n = r6
            int r6 = r5.f35059c
            r7 = 1651965952(0x62770000, float:1.13908645E21)
            r6 = r6 & r7
            if (r6 != r7) goto L1fc
            b4.d r6 = r5.f35057a
            int r6 = r6.f35056f
            if (r6 == 0) goto L1fc
            int r6 = r5.f35067k
            if (r6 <= 0) goto L1fc
            r5.f35062f = r6
        L1fc:
            int r4 = r4 + r2
            goto L1d1
        L1fe:
            r0.f35042p = r2
            b4.e[] r1 = r0.f35036i
            int r1 = r1.length
            if (r1 != 0) goto L212
            Z3.p r1 = r0.f35033f
            Z3.F$b r2 = new Z3.F$b
            long r3 = r0.f35035h
            r2.<init>(r3)
            r1.b(r2)
            goto L21e
        L212:
            Z3.p r1 = r0.f35033f
            b4.b$a r2 = new b4.b$a
            long r3 = r0.f35035h
            r2.<init>(r0, r3)
            r1.b(r2)
        L21e:
            r0.f35032e = r9
            long r1 = r0.f35039m
            r0.f35037j = r1
            return r22
        L225:
            r22 = r8
            byte[] r2 = r13.f1638a
            r3 = r1
            Z3.j r3 = (Z3.C2802j) r3
            r4 = r22
            r3.readFully(r2, r4, r15, r4)
            r13.N(r4)
            int r2 = r13.o()
            int r3 = r13.o()
            r5 = 829973609(0x31786469, float:3.6145826E-9)
            if (r2 != r5) goto L247
            r1 = 5
            r0.f35032e = r1
            r0.f35041o = r3
            return r4
        L247:
            Z3.j r1 = (Z3.C2802j) r1
            long r1 = r1.f28092d
            long r5 = (long) r3
            long r1 = r1 + r5
            r0.f35037j = r1
            return r4
        L250:
            r4 = r8
            long r5 = r0.f35039m
            int r7 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r7 == 0) goto L263
            r7 = r1
            Z3.j r7 = (Z3.C2802j) r7
            long r7 = r7.f28092d
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L263
            r0.f35037j = r5
            return r4
        L263:
            byte[] r5 = r13.f1638a
            r6 = r1
            Z3.j r6 = (Z3.C2802j) r6
            r7 = 12
            r6.peekFully(r5, r4, r7, r4)
            Z3.j r1 = (Z3.C2802j) r1
            r1.f28094f = r4
            r13.N(r4)
            r10.getClass()
            int r5 = r13.o()
            r10.f35045a = r5
            int r5 = r13.o()
            r10.f35046b = r5
            r10.f35047c = r4
            int r5 = r13.o()
            int r6 = r10.f35045a
            r7 = 1179011410(0x46464952, float:12690.33)
            if (r6 != r7) goto L296
            r7 = 12
            r1.h(r7, r4)
            return r4
        L296:
            r3 = 1414744396(0x5453494c, float:3.6298713E12)
            if (r6 != r3) goto L29d
            if (r5 == r12) goto L29f
        L29d:
            r4 = 0
            goto L2dc
        L29f:
            long r3 = r1.f28092d
            r0.f35039m = r3
            int r5 = r10.f35046b
            long r5 = (long) r5
            long r3 = r3 + r5
            long r3 = r3 + r18
            r0.f35040n = r3
            boolean r3 = r0.f35042p
            if (r3 != 0) goto L2d1
            b4.c r3 = r0.f35034g
            r3.getClass()
            int r3 = r3.f35049b
            r3 = r3 & r11
            if (r3 != r11) goto L2c3
            r3 = 4
            r0.f35032e = r3
            long r1 = r0.f35040n
            r0.f35037j = r1
            r22 = 0
            return r22
        L2c3:
            Z3.p r3 = r0.f35033f
            Z3.F$b r4 = new Z3.F$b
            long r5 = r0.f35035h
            r4.<init>(r5)
            r3.b(r4)
            r0.f35042p = r2
        L2d1:
            long r1 = r1.f28092d
            r3 = 12
            long r1 = r1 + r3
            r0.f35037j = r1
            r0.f35032e = r9
            r4 = 0
            return r4
        L2dc:
            long r1 = r1.f28092d
            int r3 = r10.f35046b
            long r5 = (long) r3
            long r1 = r1 + r5
            long r1 = r1 + r18
            r0.f35037j = r1
            return r4
        L2e7:
            r4 = r8
            int r3 = r0.l
            r21 = 4
            int r3 = r3 + (-4)
            C3.K r5 = new C3.K
            r5.<init>(r3)
            byte[] r6 = r5.f1638a
            Z3.j r1 = (Z3.C2802j) r1
            r1.readFully(r6, r4, r3, r4)
            b4.f r1 = p028b4.f.b(r7, r5)
            int r3 = r1.f35071b
            if (r3 != r7) goto L3e4
            java.lang.Class<b4.c> r3 = p028b4.c.class
            b4.a r3 = r1.a(r3)
            b4.c r3 = (p028b4.c) r3
            if (r3 == 0) goto L3dc
            r0.f35034g = r3
            int r4 = r3.f35050c
            long r4 = (long) r4
            int r3 = r3.f35048a
            long r6 = (long) r3
            long r4 = r4 * r6
            r0.f35035h = r4
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            Uf.l0 r1 = r1.f35070a
            r4 = 0
            Uf.E$b r1 = r1.B(r4)
            r4 = 0
        L324:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L3c7
            java.lang.Object r5 = r1.next()
            b4.a r5 = (p028b4.a) r5
            int r6 = r5.getType()
            r7 = 1819440243(0x6c727473, float:1.17243986E27)
            if (r6 != r7) goto L3c3
            b4.f r5 = (p028b4.f) r5
            int r6 = r4 + 1
            java.lang.Class<b4.d> r7 = p028b4.d.class
            b4.a r7 = r5.a(r7)
            b4.d r7 = (p028b4.d) r7
            java.lang.Class<b4.g> r8 = p028b4.g.class
            b4.a r8 = r5.a(r8)
            b4.g r8 = (p028b4.g) r8
            if (r7 != 0) goto L356
            java.lang.String r4 = "Missing Stream Header"
            C3.C1005x.g(r4)
        L354:
            r8 = 0
            goto L3bd
        L356:
            if (r8 != 0) goto L35e
            java.lang.String r4 = "Missing Stream Format"
            C3.C1005x.g(r4)
            goto L354
        L35e:
            int r9 = r7.f35054d
            long r10 = (long) r9
            int r9 = r7.f35052b
            long r12 = (long) r9
            r14 = 1000000(0xf4240, double:4.940656E-318)
            long r12 = r12 * r14
            int r9 = r7.f35053c
            long r14 = (long) r9
            int r9 = C3.d0.f1720a
            java.math.RoundingMode r16 = java.math.RoundingMode.DOWN
            long r9 = C3.d0.V(r10, r12, r14, r16)
            z3.r r8 = r8.f35072a
            z3.r$a r11 = r8.a()
            java.lang.String r12 = java.lang.Integer.toString(r4)
            r11.f86947a = r12
            int r12 = r7.f35055e
            if (r12 == 0) goto L385
            r11.f86960o = r12
        L385:
            java.lang.Class<b4.h> r12 = p028b4.h.class
            b4.a r5 = r5.a(r12)
            b4.h r5 = (p028b4.h) r5
            if (r5 == 0) goto L393
            java.lang.String r5 = r5.f35073a
            r11.f86948b = r5
        L393:
            java.lang.String r5 = r8.f86915o
            int r5 = p509z3.A.h(r5)
            if (r5 == r2) goto L39f
            r8 = r20
            if (r5 != r8) goto L354
        L39f:
            Z3.p r8 = r0.f35033f
            Z3.M r5 = r8.track(r4, r5)
            z3.r r8 = new z3.r
            r8.<init>(r11)
            r5.f(r8)
            r5.g(r9)
            long r11 = r0.f35035h
            long r8 = java.lang.Math.max(r11, r9)
            r0.f35035h = r8
            b4.e r8 = new b4.e
            r8.<init>(r4, r7, r5)
        L3bd:
            if (r8 == 0) goto L3c2
            r3.add(r8)
        L3c2:
            r4 = r6
        L3c3:
            r20 = 2
            goto L324
        L3c7:
            r4 = 0
            b4.e[] r1 = new p028b4.e[r4]
            java.lang.Object[] r1 = r3.toArray(r1)
            b4.e[] r1 = (p028b4.e[]) r1
            r0.f35036i = r1
            Z3.p r1 = r0.f35033f
            r1.endTracks()
            r1 = r25
            r0.f35032e = r1
            return r4
        L3dc:
            java.lang.String r0 = "AviHeader not found"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L3e4:
            r1 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected header list type "
            r0.<init>(r2)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L3f8:
            byte[] r2 = r13.f1638a
            Z3.j r1 = (Z3.C2802j) r1
            r4 = 0
            r6 = 12
            r1.readFully(r2, r4, r6, r4)
            r13.N(r4)
            r10.getClass()
            int r1 = r13.o()
            r10.f35045a = r1
            int r1 = r13.o()
            r10.f35046b = r1
            r10.f35047c = r4
            int r1 = r10.f35045a
            r3 = 1414744396(0x5453494c, float:3.6298713E12)
            if (r1 != r3) goto L443
            int r1 = r13.o()
            r10.f35047c = r1
            if (r1 != r7) goto L42d
            int r1 = r10.f35046b
            r0.l = r1
            r8 = 2
            r0.f35032e = r8
            return r4
        L42d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "hdrl expected, found: "
            r0.<init>(r1)
            int r1 = r10.f35047c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3 = 0
            z3.B r0 = p509z3.B.a(r3, r0)
            throw r0
        L443:
            r3 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LIST expected, found: "
            r0.<init>(r1)
            int r1 = r10.f35045a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            z3.B r0 = p509z3.B.a(r3, r0)
            throw r0
        L459:
            r3 = r4
            boolean r4 = r23.b(r24)
            if (r4 == 0) goto L46b
            Z3.j r1 = (Z3.C2802j) r1
            r4 = 0
            r6 = 12
            r1.h(r6, r4)
            r0.f35032e = r2
            return r4
        L46b:
            java.lang.String r0 = "AVI Header List not found"
            z3.B r0 = p509z3.B.a(r3, r0)
            throw r0
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r6, long r8) {
            r5 = this;
            r8 = -1
            r5.f35037j = r8
            r8 = 0
            r5.f35038k = r8
            b4.e[] r8 = r5.f35036i
            int r9 = r8.length
            r0 = 0
            r1 = r0
        Lc:
            if (r1 >= r9) goto L27
            r2 = r8[r1]
            int r3 = r2.f35067k
            if (r3 != 0) goto L17
            r2.f35065i = r0
            goto L24
        L17:
            long[] r3 = r2.f35068m
            r4 = 1
            int r3 = C3.d0.f(r3, r6, r4)
            int[] r4 = r2.f35069n
            r3 = r4[r3]
            r2.f35065i = r3
        L24:
            int r1 = r1 + 1
            goto Lc
        L27:
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L39
            b4.e[] r6 = r5.f35036i
            int r6 = r6.length
            if (r6 != 0) goto L35
            r5.f35032e = r0
            return
        L35:
            r6 = 3
            r5.f35032e = r6
            return
        L39:
            r6 = 6
            r5.f35032e = r6
            return
    }
}
