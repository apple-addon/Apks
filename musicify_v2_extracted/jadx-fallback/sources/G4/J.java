package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<C3.U> f4677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.K f4678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.util.SparseIntArray f4679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G4.C1141i f4680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w4.n.a f4681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.util.SparseArray<G4.K> f4682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final android.util.SparseBooleanArray f4683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.util.SparseBooleanArray f4684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final G4.H f4685k;
    public G4.G l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Z3.InterfaceC2808p f4686m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4687n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4688o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4689p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4690q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public G4.K f4691r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4692s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4693t;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements G4.C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3.I f4694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ G4.J f4695b;

        public a(G4.J r3) {
                r2 = this;
                r2.<init>()
                r2.f4695b = r3
                C3.I r3 = new C3.I
                r0 = 4
                byte[] r1 = new byte[r0]
                r3.<init>(r1, r0)
                r2.f4694a = r3
                return
        }

        @Override // G4.C
        public final void a(C3.U r1, Z3.InterfaceC2808p r2, G4.K.c r3) {
                r0 = this;
                return
        }

        @Override // G4.C
        public final void b(C3.K r10) {
                r9 = this;
                int r0 = r10.A()
                if (r0 == 0) goto L7
                goto L6a
            L7:
                int r0 = r10.A()
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 != 0) goto L10
                goto L6a
            L10:
                r0 = 6
                r10.O(r0)
                int r0 = r10.a()
                r1 = 4
                int r0 = r0 / r1
                r2 = 0
                r3 = r2
            L1c:
                G4.J r4 = r9.f4695b
                if (r3 >= r0) goto L60
                C3.I r5 = r9.f4694a
                byte[] r6 = r5.f1630a
                r10.k(r6, r2, r1)
                r5.m(r2)
                r6 = 16
                int r6 = r5.g(r6)
                r7 = 3
                r5.o(r7)
                r7 = 13
                if (r6 != 0) goto L3c
                r5.o(r7)
                goto L5d
            L3c:
                int r5 = r5.g(r7)
                android.util.SparseArray<G4.K> r6 = r4.f4682h
                java.lang.Object r6 = r6.get(r5)
                if (r6 != 0) goto L5d
                android.util.SparseArray<G4.K> r6 = r4.f4682h
                G4.D r7 = new G4.D
                G4.J$b r8 = new G4.J$b
                r8.<init>(r4, r5)
                r7.<init>(r8)
                r6.put(r5, r7)
                int r5 = r4.f4687n
                int r5 = r5 + 1
                r4.f4687n = r5
            L5d:
                int r3 = r3 + 1
                goto L1c
            L60:
                int r9 = r4.f4675a
                r10 = 2
                if (r9 == r10) goto L6a
                android.util.SparseArray<G4.K> r9 = r4.f4682h
                r9.remove(r2)
            L6a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements G4.C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3.I f4696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.util.SparseArray<G4.K> f4697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.util.SparseIntArray f4698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ G4.J f4700e;

        public b(G4.J r3, int r4) {
                r2 = this;
                r2.<init>()
                r2.f4700e = r3
                C3.I r3 = new C3.I
                r0 = 5
                byte[] r1 = new byte[r0]
                r3.<init>(r1, r0)
                r2.f4696a = r3
                android.util.SparseArray r3 = new android.util.SparseArray
                r3.<init>()
                r2.f4697b = r3
                android.util.SparseIntArray r3 = new android.util.SparseIntArray
                r3.<init>()
                r2.f4698c = r3
                r2.f4699d = r4
                return
        }

        @Override // G4.C
        public final void a(C3.U r1, Z3.InterfaceC2808p r2, G4.K.c r3) {
                r0 = this;
                return
        }

        @Override // G4.C
        public final void b(C3.K r36) {
                r35 = this;
                r0 = r35
                r1 = r36
                int r2 = r1.A()
                r3 = 2
                if (r2 == r3) goto Ld
                goto L2d6
            Ld:
                G4.J r2 = r0.f4700e
                int r4 = r2.f4675a
                r5 = 1
                r6 = 0
                java.util.List<C3.U> r7 = r2.f4677c
                if (r4 == r5) goto L31
                if (r4 == r3) goto L31
                int r4 = r2.f4687n
                if (r4 != r5) goto L1e
                goto L31
            L1e:
                C3.U r4 = new C3.U
                java.lang.Object r8 = r7.get(r6)
                C3.U r8 = (C3.U) r8
                long r8 = r8.d()
                r4.<init>(r8)
                r7.add(r4)
                goto L37
            L31:
                java.lang.Object r4 = r7.get(r6)
                C3.U r4 = (C3.U) r4
            L37:
                int r7 = r1.A()
                r7 = r7 & 128(0x80, float:1.8E-43)
                if (r7 != 0) goto L41
                goto L2d6
            L41:
                r1.O(r5)
                int r7 = r1.H()
                r8 = 3
                r1.O(r8)
                C3.I r9 = r0.f4696a
                byte[] r10 = r9.f1630a
                r1.k(r10, r6, r3)
                r9.m(r6)
                r9.o(r8)
                r10 = 13
                int r11 = r9.g(r10)
                r2.f4693t = r11
                byte[] r11 = r9.f1630a
                r1.k(r11, r6, r3)
                r9.m(r6)
                r11 = 4
                r9.o(r11)
                r12 = 12
                int r13 = r9.g(r12)
                r1.O(r13)
                G4.i r13 = r2.f4680f
                int r14 = r2.f4675a
                r15 = 8192(0x2000, float:1.148E-41)
                r5 = 21
                if (r14 != r3) goto La7
                G4.K r3 = r2.f4691r
                if (r3 != 0) goto La7
                G4.K$b r16 = new G4.K$b
                byte[] r21 = C3.d0.f1725f
                r18 = 0
                r19 = 0
                r17 = 21
                r20 = 0
                r16.<init>(r17, r18, r19, r20, r21)
                r3 = r16
                G4.K r3 = r13.a(r5, r3)
                r2.f4691r = r3
                if (r3 == 0) goto La7
                Z3.p r12 = r2.f4686m
                G4.K$c r11 = new G4.K$c
                r11.<init>(r7, r5, r15)
                r3.a(r4, r12, r11)
            La7:
                android.util.SparseArray<G4.K> r3 = r0.f4697b
                r3.clear()
                android.util.SparseIntArray r11 = r0.f4698c
                r11.clear()
                int r12 = r1.a()
            Lb5:
                android.util.SparseBooleanArray r15 = r2.f4683i
                if (r12 <= 0) goto L256
                byte[] r5 = r9.f1630a
                r10 = 5
                r1.k(r5, r6, r10)
                r9.m(r6)
                r5 = 8
                int r5 = r9.g(r5)
                r9.o(r8)
                r6 = 13
                int r8 = r9.g(r6)
                r6 = 4
                r9.o(r6)
                r6 = 12
                int r16 = r9.g(r6)
                int r6 = r1.f1639b
                int r10 = r6 + r16
                r22 = 0
                r23 = -1
                r26 = r22
                r28 = r26
                r25 = r23
                r27 = 0
                r22 = r9
            Led:
                int r9 = r1.f1639b
                if (r9 >= r10) goto L1fa
                int r9 = r1.A()
                int r23 = r1.A()
                r30 = r12
                int r12 = r1.f1639b
                int r12 = r12 + r23
                if (r12 <= r10) goto L108
            L101:
                r17 = r4
                r31 = r7
                r12 = 4
                goto L1fe
            L108:
                r23 = 172(0xac, float:2.41E-43)
                r24 = 135(0x87, float:1.89E-43)
                r29 = 129(0x81, float:1.81E-43)
                r0 = 5
                if (r9 != r0) goto L145
                long r31 = r1.C()
                r33 = 1094921523(0x41432d33, double:5.409631094E-315)
                int r0 = (r31 > r33 ? 1 : (r31 == r33 ? 0 : -1))
                if (r0 != 0) goto L11f
                r25 = r29
                goto L13c
            L11f:
                r33 = 1161904947(0x45414333, double:5.74057318E-315)
                int r0 = (r31 > r33 ? 1 : (r31 == r33 ? 0 : -1))
                if (r0 != 0) goto L129
                r25 = r24
                goto L13c
            L129:
                r33 = 1094921524(0x41432d34, double:5.4096311E-315)
                int r0 = (r31 > r33 ? 1 : (r31 == r33 ? 0 : -1))
                if (r0 != 0) goto L133
            L130:
                r25 = r23
                goto L13c
            L133:
                r23 = 1212503619(0x48455643, double:5.990563836E-315)
                int r0 = (r31 > r23 ? 1 : (r31 == r23 ? 0 : -1))
                if (r0 != 0) goto L13c
                r25 = 36
            L13c:
                r17 = r4
                r31 = r7
            L140:
                r24 = r12
            L142:
                r12 = 4
                goto L1e9
            L145:
                r0 = 106(0x6a, float:1.49E-43)
                if (r9 != r0) goto L152
                r17 = r4
                r31 = r7
                r24 = r12
                r25 = r29
                goto L142
            L152:
                r0 = 122(0x7a, float:1.71E-43)
                if (r9 != r0) goto L15d
                r17 = r4
                r31 = r7
                r25 = r24
                goto L140
            L15d:
                r0 = 127(0x7f, float:1.78E-43)
                if (r9 != r0) goto L178
                int r0 = r1.A()
                r9 = 21
                if (r0 != r9) goto L16a
                goto L130
            L16a:
                r9 = 14
                if (r0 != r9) goto L171
                r25 = 136(0x88, float:1.9E-43)
                goto L13c
            L171:
                r9 = 33
                if (r0 != r9) goto L13c
                r25 = 139(0x8b, float:1.95E-43)
                goto L13c
            L178:
                r0 = 123(0x7b, float:1.72E-43)
                if (r9 != r0) goto L181
                r0 = 138(0x8a, float:1.93E-43)
                r25 = r0
                goto L13c
            L181:
                r0 = 10
                if (r9 != r0) goto L197
                java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
                r9 = 3
                java.lang.String r0 = r1.y(r9, r0)
                java.lang.String r0 = r0.trim()
                int r27 = r1.A()
                r26 = r0
                goto L13c
            L197:
                r0 = 89
                if (r9 != r0) goto L1da
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>()
            L1a0:
                int r0 = r1.f1639b
                if (r0 >= r12) goto L1ce
                java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
                r24 = r12
                r12 = 3
                java.lang.String r0 = r1.y(r12, r0)
                java.lang.String r0 = r0.trim()
                r1.A()
                r17 = r4
                r12 = 4
                byte[] r4 = new byte[r12]
                r31 = r7
                r7 = 0
                r1.k(r4, r7, r12)
                G4.K$a r7 = new G4.K$a
                r7.<init>(r0, r4)
                r9.add(r7)
                r4 = r17
                r12 = r24
                r7 = r31
                goto L1a0
            L1ce:
                r17 = r4
                r31 = r7
                r24 = r12
                r12 = 4
                r28 = r9
                r25 = 89
                goto L1e9
            L1da:
                r17 = r4
                r31 = r7
                r24 = r12
                r12 = 4
                r0 = 111(0x6f, float:1.56E-43)
                if (r9 != r0) goto L1e9
                r0 = 257(0x101, float:3.6E-43)
                r25 = r0
            L1e9:
                int r0 = r1.f1639b
                int r0 = r24 - r0
                r1.O(r0)
                r0 = r35
                r4 = r17
                r12 = r30
                r7 = r31
                goto Led
            L1fa:
                r30 = r12
                goto L101
            L1fe:
                r1.N(r10)
                G4.K$b r24 = new G4.K$b
                byte[] r0 = r1.f1638a
                byte[] r29 = java.util.Arrays.copyOfRange(r0, r6, r10)
                r24.<init>(r25, r26, r27, r28, r29)
                r0 = r24
                r4 = 6
                if (r5 == r4) goto L214
                r4 = 5
                if (r5 != r4) goto L216
            L214:
                r5 = r25
            L216:
                int r16 = r16 + 5
                int r4 = r30 - r16
                r6 = 2
                if (r14 != r6) goto L21f
                r7 = r5
                goto L220
            L21f:
                r7 = r8
            L220:
                boolean r9 = r15.get(r7)
                if (r9 == 0) goto L229
                r9 = 21
                goto L246
            L229:
                r9 = 21
                if (r14 != r6) goto L232
                if (r5 != r9) goto L232
                G4.K r0 = r2.f4691r
                goto L236
            L232:
                G4.K r0 = r13.a(r5, r0)
            L236:
                if (r14 != r6) goto L240
                r5 = 8192(0x2000, float:1.148E-41)
                int r6 = r11.get(r7, r5)
                if (r8 >= r6) goto L246
            L240:
                r11.put(r7, r8)
                r3.put(r7, r0)
            L246:
                r0 = r35
                r12 = r4
                r5 = r9
                r4 = r17
                r9 = r22
                r7 = r31
                r6 = 0
                r8 = 3
                r10 = 13
                goto Lb5
            L256:
                r17 = r4
                r31 = r7
                int r0 = r11.size()
                r7 = 0
            L25f:
                android.util.SparseArray<G4.K> r1 = r2.f4682h
                if (r7 >= r0) goto L2a8
                int r4 = r11.keyAt(r7)
                int r5 = r11.valueAt(r7)
                r6 = 1
                r15.put(r4, r6)
                android.util.SparseBooleanArray r8 = r2.f4684j
                r8.put(r5, r6)
                java.lang.Object r6 = r3.valueAt(r7)
                G4.K r6 = (G4.K) r6
                if (r6 == 0) goto L29b
                G4.K r8 = r2.f4691r
                if (r6 == r8) goto L291
                Z3.p r8 = r2.f4686m
                G4.K$c r9 = new G4.K$c
                r10 = r31
                r12 = 8192(0x2000, float:1.148E-41)
                r9.<init>(r10, r4, r12)
                r4 = r17
                r6.a(r4, r8, r9)
                goto L297
            L291:
                r4 = r17
                r10 = r31
                r12 = 8192(0x2000, float:1.148E-41)
            L297:
                r1.put(r5, r6)
                goto L2a1
            L29b:
                r4 = r17
                r10 = r31
                r12 = 8192(0x2000, float:1.148E-41)
            L2a1:
                int r7 = r7 + 1
                r17 = r4
                r31 = r10
                goto L25f
            L2a8:
                r6 = 2
                if (r14 != r6) goto L2bb
                boolean r0 = r2.f4688o
                if (r0 != 0) goto L2d6
                Z3.p r0 = r2.f4686m
                r0.endTracks()
                r7 = 0
                r2.f4687n = r7
                r6 = 1
                r2.f4688o = r6
                return
            L2bb:
                r0 = r35
                r6 = 1
                r7 = 0
                int r0 = r0.f4699d
                r1.remove(r0)
                if (r14 != r6) goto L2c8
                r0 = r7
                goto L2cb
            L2c8:
                int r0 = r2.f4687n
                int r0 = r0 - r6
            L2cb:
                r2.f4687n = r0
                if (r0 != 0) goto L2d6
                Z3.p r0 = r2.f4686m
                r0.endTracks()
                r2.f4688o = r6
            L2d6:
                return
        }
    }

    static {
            return
    }

    public J(int r3, int r4, w4.n.a r5, C3.U r6, G4.C1141i r7) {
            r2 = this;
            r2.<init>()
            r2.f4680f = r7
            r2.f4675a = r3
            r2.f4676b = r4
            r2.f4681g = r5
            r4 = 1
            if (r3 == r4) goto L1d
            r4 = 2
            if (r3 != r4) goto L12
            goto L1d
        L12:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f4677c = r3
            r3.add(r6)
            goto L23
        L1d:
            java.util.List r3 = java.util.Collections.singletonList(r6)
            r2.f4677c = r3
        L23:
            C3.K r3 = new C3.K
            r4 = 9400(0x24b8, float:1.3172E-41)
            byte[] r4 = new byte[r4]
            r5 = 0
            r3.<init>(r4, r5)
            r2.f4678d = r3
            android.util.SparseBooleanArray r3 = new android.util.SparseBooleanArray
            r3.<init>()
            r2.f4683i = r3
            android.util.SparseBooleanArray r4 = new android.util.SparseBooleanArray
            r4.<init>()
            r2.f4684j = r4
            android.util.SparseArray r4 = new android.util.SparseArray
            r4.<init>()
            r2.f4682h = r4
            android.util.SparseIntArray r6 = new android.util.SparseIntArray
            r6.<init>()
            r2.f4679e = r6
            G4.H r6 = new G4.H
            r6.<init>()
            r2.f4685k = r6
            Z3.p$a r6 = Z3.InterfaceC2808p.f28120q
            r2.f4686m = r6
            r6 = -1
            r2.f4693t = r6
            r3.clear()
            r4.clear()
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>()
            int r6 = r3.size()
            r7 = r5
        L69:
            if (r7 >= r6) goto L7b
            int r0 = r3.keyAt(r7)
            java.lang.Object r1 = r3.valueAt(r7)
            G4.K r1 = (G4.K) r1
            r4.put(r0, r1)
            int r7 = r7 + 1
            goto L69
        L7b:
            G4.D r3 = new G4.D
            G4.J$a r6 = new G4.J$a
            r6.<init>(r2)
            r3.<init>(r6)
            r4.put(r5, r3)
            r3 = 0
            r2.f4691r = r3
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r3) {
            r2 = this;
            int r0 = r2.f4676b
            r0 = r0 & 1
            if (r0 != 0) goto Le
            w4.o r0 = new w4.o
            w4.n$a r1 = r2.f4681g
            r0.<init>(r3, r1)
            r3 = r0
        Le:
            r2.f4686m = r3
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r6) throws java.io.IOException {
            r5 = this;
            C3.K r5 = r5.f4678d
            byte[] r5 = r5.f1638a
            Z3.j r6 = (Z3.C2802j) r6
            r0 = 0
            r1 = 940(0x3ac, float:1.317E-42)
            r6.peekFully(r5, r0, r1, r0)
            r1 = r0
        Ld:
            r2 = 188(0xbc, float:2.63E-43)
            if (r1 >= r2) goto L29
            r2 = r0
        L12:
            r3 = 5
            if (r2 >= r3) goto L24
            int r3 = r2 * 188
            int r3 = r3 + r1
            r3 = r5[r3]
            r4 = 71
            if (r3 == r4) goto L21
            int r1 = r1 + 1
            goto Ld
        L21:
            int r2 = r2 + 1
            goto L12
        L24:
            r6.h(r1, r0)
            r5 = 1
            return r5
        L29:
            return r0
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r27, Z3.E r28) throws java.io.IOException {
            r26 = this;
            r0 = r26
            r1 = r28
            r2 = r27
            Z3.j r2 = (Z3.C2802j) r2
            long r12 = r2.f28091c
            r2 = 0
            r3 = 1
            int r4 = r0.f4675a
            r5 = 2
            if (r4 != r5) goto L14
            r17 = r3
            goto L16
        L14:
            r17 = r2
        L16:
            boolean r6 = r0.f4688o
            r7 = 71
            r18 = -1
            if (r6 == 0) goto L18b
            int r6 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            G4.H r10 = r0.f4685k
            if (r6 == 0) goto L110
            if (r17 != 0) goto L110
            boolean r6 = r10.f4668c
            if (r6 != 0) goto L110
            int r0 = r0.f4693t
            if (r0 > 0) goto L3b
            r0 = r27
            Z3.j r0 = (Z3.C2802j) r0
            r10.a(r0)
            return r2
        L3b:
            boolean r4 = r10.f4670e
            C3.K r5 = r10.f4667b
            r6 = 112800(0x1b8a0, float:1.58066E-40)
            if (r4 != 0) goto L9a
            r4 = r27
            Z3.j r4 = (Z3.C2802j) r4
            long r11 = (long) r6
            long r13 = r4.f28091c
            long r11 = java.lang.Math.min(r11, r13)
            int r6 = (int) r11
            long r11 = (long) r6
            long r13 = r13 - r11
            long r11 = r4.f28092d
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L5b
            r1.f27974a = r13
            return r3
        L5b:
            r5.K(r6)
            r4.f28094f = r2
            byte[] r1 = r5.f1638a
            r4.peekFully(r1, r2, r6, r2)
            int r1 = r5.f1639b
            int r4 = r5.f1640c
            int r6 = r4 + (-188)
        L6b:
            if (r6 < r1) goto L95
            byte[] r11 = r5.f1638a
            r12 = -4
            r13 = r2
        L71:
            r14 = 4
            if (r12 > r14) goto L92
            int r14 = r12 * 188
            int r14 = r14 + r6
            if (r14 < r1) goto L8e
            if (r14 >= r4) goto L8e
            r14 = r11[r14]
            if (r14 == r7) goto L80
            goto L8e
        L80:
            int r13 = r13 + r3
            r14 = 5
            if (r13 != r14) goto L8f
            long r11 = G4.L.e(r5, r6, r0)
            int r13 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r13 == 0) goto L92
            r8 = r11
            goto L95
        L8e:
            r13 = r2
        L8f:
            int r12 = r12 + 1
            goto L71
        L92:
            int r6 = r6 + (-1)
            goto L6b
        L95:
            r10.f4672g = r8
            r10.f4670e = r3
            return r2
        L9a:
            long r11 = r10.f4672g
            int r4 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r4 != 0) goto La8
            r0 = r27
            Z3.j r0 = (Z3.C2802j) r0
            r10.a(r0)
            return r2
        La8:
            boolean r4 = r10.f4669d
            if (r4 != 0) goto Leb
            long r11 = (long) r6
            r4 = r27
            Z3.j r4 = (Z3.C2802j) r4
            long r13 = r4.f28091c
            long r11 = java.lang.Math.min(r11, r13)
            int r6 = (int) r11
            long r11 = r4.f28092d
            long r13 = (long) r2
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto Lc2
            r1.f27974a = r13
            return r3
        Lc2:
            r5.K(r6)
            r4.f28094f = r2
            byte[] r1 = r5.f1638a
            r4.peekFully(r1, r2, r6, r2)
            int r1 = r5.f1639b
            int r4 = r5.f1640c
        Ld0:
            if (r1 >= r4) goto Le6
            byte[] r6 = r5.f1638a
            r6 = r6[r1]
            if (r6 == r7) goto Ld9
            goto Le3
        Ld9:
            long r11 = G4.L.e(r5, r1, r0)
            int r6 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r6 == 0) goto Le3
            r8 = r11
            goto Le6
        Le3:
            int r1 = r1 + 1
            goto Ld0
        Le6:
            r10.f4671f = r8
            r10.f4669d = r3
            return r2
        Leb:
            long r0 = r10.f4671f
            int r3 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r3 != 0) goto Lf9
            r0 = r27
            Z3.j r0 = (Z3.C2802j) r0
            r10.a(r0)
            return r2
        Lf9:
            C3.U r3 = r10.f4666a
            long r0 = r3.b(r0)
            long r4 = r10.f4672g
            long r3 = r3.c(r4)
            long r3 = r3 - r0
            r10.f4673h = r3
            r0 = r27
            Z3.j r0 = (Z3.C2802j) r0
            r10.a(r0)
            return r2
        L110:
            boolean r6 = r0.f4689p
            if (r6 != 0) goto L15e
            r0.f4689p = r3
            r11 = r7
            long r6 = r10.f4673h
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 == 0) goto L151
            r8 = r3
            G4.G r3 = new G4.G
            int r9 = r0.f4693t
            r14 = r4
            Z3.e$b r4 = new Z3.e$b
            r4.<init>()
            r15 = r5
            G4.G$a r5 = new G4.G$a
            C3.U r10 = r10.f4666a
            r5.<init>(r9, r10)
            r9 = 1
            long r9 = r9 + r6
            r16 = 940(0x3ac, float:1.317E-42)
            r20 = r9
            r9 = r11
            r10 = 0
            r22 = r14
            r23 = r15
            r14 = 188(0xbc, double:9.3E-322)
            r8 = r20
            r25 = r22
            r3.<init>(r4, r5, r6, r8, r10, r12, r14, r16)
            r0.l = r3
            Z3.p r4 = r0.f4686m
            Z3.e$a r3 = r3.f28052a
            r4.b(r3)
            goto L160
        L151:
            r25 = r4
            Z3.p r3 = r0.f4686m
            Z3.F$b r4 = new Z3.F$b
            r4.<init>(r6)
            r3.b(r4)
            goto L160
        L15e:
            r25 = r4
        L160:
            boolean r3 = r0.f4690q
            if (r3 == 0) goto L179
            r0.f4690q = r2
            r3 = 0
            r0.seek(r3, r3)
            r5 = r27
            Z3.j r5 = (Z3.C2802j) r5
            long r5 = r5.f28092d
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L179
            r1.f27974a = r3
            r8 = 1
            return r8
        L179:
            r8 = 1
            G4.G r3 = r0.l
            if (r3 == 0) goto L18e
            Z3.e$c r4 = r3.f28054c
            if (r4 == 0) goto L18e
            r0 = r27
            Z3.j r0 = (Z3.C2802j) r0
            int r0 = r3.a(r0, r1)
            return r0
        L18b:
            r8 = r3
            r25 = r4
        L18e:
            C3.K r1 = r0.f4678d
            byte[] r3 = r1.f1638a
            int r4 = r1.f1639b
            int r4 = 9400 - r4
            r5 = 188(0xbc, float:2.63E-43)
            if (r4 >= r5) goto L1a8
            int r4 = r1.a()
            if (r4 <= 0) goto L1a5
            int r6 = r1.f1639b
            java.lang.System.arraycopy(r3, r6, r3, r2, r4)
        L1a5:
            r1.L(r3, r4)
        L1a8:
            int r4 = r1.a()
            android.util.SparseArray<G4.K> r6 = r0.f4682h
            if (r4 >= r5) goto L202
            int r4 = r1.f1640c
            int r7 = 9400 - r4
            r9 = r27
            Z3.j r9 = (Z3.C2802j) r9
            int r7 = r9.read(r3, r4, r7)
            r9 = -1
            if (r7 != r9) goto L1fd
            r0 = r2
        L1c0:
            int r1 = r6.size()
            if (r0 >= r1) goto L1fc
            java.lang.Object r1 = r6.valueAt(r0)
            G4.K r1 = (G4.K) r1
            boolean r3 = r1 instanceof G4.x
            if (r3 == 0) goto L1f9
            G4.x r1 = (G4.x) r1
            if (r17 == 0) goto L1dd
            boolean r3 = r1.d()
            if (r3 == 0) goto L1db
            goto L1dd
        L1db:
            r3 = r2
            goto L1de
        L1dd:
            r3 = r8
        L1de:
            int r4 = r1.f4997c
            r5 = 3
            if (r4 != r5) goto L1f9
            int r4 = r1.f5004j
            if (r4 != r9) goto L1f9
            if (r17 == 0) goto L1ef
            G4.l r4 = r1.f4995a
            boolean r4 = r4 instanceof G4.C1145m
            if (r4 != 0) goto L1f9
        L1ef:
            if (r3 == 0) goto L1f9
            C3.K r3 = new C3.K
            r3.<init>()
            r1.b(r8, r3)
        L1f9:
            int r0 = r0 + 1
            goto L1c0
        L1fc:
            return r9
        L1fd:
            int r4 = r4 + r7
            r1.M(r4)
            goto L1a8
        L202:
            int r3 = r1.f1639b
            int r4 = r1.f1640c
            byte[] r5 = r1.f1638a
            r7 = r3
        L209:
            if (r7 >= r4) goto L214
            r9 = r5[r7]
            r11 = 71
            if (r9 == r11) goto L214
            int r7 = r7 + 1
            goto L209
        L214:
            r1.N(r7)
            int r5 = r7 + 188
            r9 = 0
            if (r5 <= r4) goto L233
            int r4 = r0.f4692s
            int r7 = r7 - r3
            int r7 = r7 + r4
            r0.f4692s = r7
            r14 = r25
            r15 = 2
            if (r14 != r15) goto L238
            r3 = 376(0x178, float:5.27E-43)
            if (r7 > r3) goto L22c
            goto L238
        L22c:
            java.lang.String r0 = "Cannot find sync byte. Most likely not a Transport Stream."
            z3.B r0 = p509z3.B.a(r9, r0)
            throw r0
        L233:
            r14 = r25
            r15 = 2
            r0.f4692s = r2
        L238:
            int r3 = r1.f1640c
            if (r5 <= r3) goto L23d
            return r2
        L23d:
            int r4 = r1.m()
            r7 = 8388608(0x800000, float:1.1754944E-38)
            r7 = r7 & r4
            if (r7 == 0) goto L24a
            r1.N(r5)
            return r2
        L24a:
            r7 = 4194304(0x400000, float:5.877472E-39)
            r7 = r7 & r4
            if (r7 == 0) goto L251
            r7 = r8
            goto L252
        L251:
            r7 = r2
        L252:
            r10 = 2096896(0x1fff00, float:2.938377E-39)
            r10 = r10 & r4
            int r10 = r10 >> 8
            r11 = r4 & 32
            if (r11 == 0) goto L25e
            r11 = r8
            goto L25f
        L25e:
            r11 = r2
        L25f:
            r16 = r4 & 16
            if (r16 == 0) goto L26a
            java.lang.Object r6 = r6.get(r10)
            r9 = r6
            G4.K r9 = (G4.K) r9
        L26a:
            if (r9 != 0) goto L270
            r1.N(r5)
            return r2
        L270:
            if (r14 == r15) goto L291
            r4 = r4 & 15
            android.util.SparseIntArray r6 = r0.f4679e
            r24 = r8
            int r8 = r4 + (-1)
            int r8 = r6.get(r10, r8)
            r6.put(r10, r4)
            if (r8 != r4) goto L287
            r1.N(r5)
            return r2
        L287:
            int r8 = r8 + 1
            r6 = r8 & 15
            if (r4 == r6) goto L293
            r9.seek()
            goto L293
        L291:
            r24 = r8
        L293:
            if (r11 == 0) goto L2aa
            int r4 = r1.A()
            int r6 = r1.A()
            r6 = r6 & 64
            if (r6 == 0) goto L2a3
            r6 = r15
            goto L2a4
        L2a3:
            r6 = r2
        L2a4:
            r7 = r7 | r6
            int r4 = r4 + (-1)
            r1.O(r4)
        L2aa:
            boolean r4 = r0.f4688o
            if (r14 == r15) goto L2b8
            if (r4 != 0) goto L2b8
            android.util.SparseBooleanArray r6 = r0.f4684j
            boolean r6 = r6.get(r10, r2)
            if (r6 != 0) goto L2c1
        L2b8:
            r1.M(r5)
            r9.b(r7, r1)
            r1.M(r3)
        L2c1:
            if (r14 == r15) goto L2d1
            if (r4 != 0) goto L2d1
            boolean r3 = r0.f4688o
            if (r3 == 0) goto L2d1
            int r3 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r3 == 0) goto L2d1
            r8 = r24
            r0.f4690q = r8
        L2d1:
            r1.N(r5)
            return r2
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r11, long r13) {
            r10 = this;
            int r11 = r10.f4675a
            r12 = 2
            r0 = 1
            r1 = 0
            if (r11 == r12) goto L9
            r11 = r0
            goto La
        L9:
            r11 = r1
        La:
            F3.m.y(r11)
            java.util.List<C3.U> r11 = r10.f4677c
            int r12 = r11.size()
            r2 = r1
        L14:
            r3 = 0
            if (r2 >= r12) goto L4e
            java.lang.Object r5 = r11.get(r2)
            C3.U r5 = (C3.U) r5
            monitor-enter(r5)
            long r6 = r5.f1695b     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r5)
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L2d
            r6 = r0
            goto L2e
        L2d:
            r6 = r1
        L2e:
            if (r6 != 0) goto L43
            long r6 = r5.d()
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 == 0) goto L42
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L42
            int r3 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r3 == 0) goto L42
            r6 = r0
            goto L43
        L42:
            r6 = r1
        L43:
            if (r6 == 0) goto L48
            r5.f(r13)
        L48:
            int r2 = r2 + 1
            goto L14
        L4b:
            r10 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4b
            throw r10
        L4e:
            int r11 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r11 == 0) goto L59
            G4.G r11 = r10.l
            if (r11 == 0) goto L59
            r11.c(r13)
        L59:
            C3.K r11 = r10.f4678d
            r11.K(r1)
            android.util.SparseIntArray r11 = r10.f4679e
            r11.clear()
            r11 = r1
        L64:
            android.util.SparseArray<G4.K> r12 = r10.f4682h
            int r13 = r12.size()
            if (r11 >= r13) goto L78
            java.lang.Object r12 = r12.valueAt(r11)
            G4.K r12 = (G4.K) r12
            r12.seek()
            int r11 = r11 + 1
            goto L64
        L78:
            r10.f4692s = r1
            return
    }
}
