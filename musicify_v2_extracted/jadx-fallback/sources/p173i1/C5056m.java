package p173i1;

/* JADX INFO: renamed from: i1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5056m extends p173i1.C5057n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O0.i.c f59508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p193j1.c f59509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.C1112u<p173i1.x> f59510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p291o1.AbstractC5558d0 f59511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p173i1.C5058o f59512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f59513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f59514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f59515j;

    public C5056m(O0.i.c r3) {
            r2 = this;
            r2.<init>()
            r2.f59508c = r3
            j1.c r3 = new j1.c
            r3.<init>()
            r0 = 2
            long[] r1 = new long[r0]
            r3.f59986b = r1
            r2.f59509d = r3
            F.u r3 = new F.u
            r3.<init>(r0)
            r2.f59510e = r3
            r3 = 1
            r2.f59514i = r3
            r2.f59515j = r3
            return
    }

    @Override // p173i1.C5057n
    public final boolean a(F.C1112u<p173i1.x> r52, p252m1.A r53, p173i1.C5053j r54, boolean r55) {
            r51 = this;
            r0 = r51
            r1 = r52
            r2 = r53
            r3 = r54
            boolean r4 = super.a(r52, r53, r54, r55)
            O0.i$c r5 = r0.f59508c
            boolean r6 = r5.f14366H
            r7 = 1
            if (r6 != 0) goto L14
            goto L64
        L14:
            r8 = 0
        L15:
            r9 = 0
            if (r5 == 0) goto L60
            boolean r10 = r5 instanceof p291o1.D0
            r11 = 16
            if (r10 == 0) goto L27
            o1.D0 r5 = (p291o1.D0) r5
            o1.d0 r5 = p291o1.C5571k.e(r5, r11)
            r0.f59511f = r5
            goto L5b
        L27:
            int r10 = r5.f14369c
            r10 = r10 & r11
            if (r10 == 0) goto L5b
            boolean r10 = r5 instanceof p291o1.AbstractC5575m
            if (r10 == 0) goto L5b
            r10 = r5
            o1.m r10 = (p291o1.AbstractC5575m) r10
            O0.i$c r10 = r10.f66782M
            r12 = r9
        L36:
            if (r10 == 0) goto L58
            int r13 = r10.f14369c
            r13 = r13 & r11
            if (r13 == 0) goto L55
            int r12 = r12 + 1
            if (r12 != r7) goto L43
            r5 = r10
            goto L55
        L43:
            if (r8 != 0) goto L4c
            B0.c r8 = new B0.c
            O0.i$c[] r13 = new O0.i.c[r11]
            r8.<init>(r9, r13)
        L4c:
            if (r5 == 0) goto L52
            r8.e(r5)
            r5 = 0
        L52:
            r8.e(r10)
        L55:
            O0.i$c r10 = r10.f14372f
            goto L36
        L58:
            if (r12 != r7) goto L5b
            goto L15
        L5b:
            O0.i$c r5 = p291o1.C5571k.b(r8)
            goto L15
        L60:
            o1.d0 r5 = r0.f59511f
            if (r5 != 0) goto L65
        L64:
            return r7
        L65:
            int r5 = r1.k()
            r8 = r9
        L6a:
            F.u<i1.x> r10 = r0.f59510e
            j1.c r11 = r0.f59509d
            if (r8 >= r5) goto L185
            long r12 = r1.h(r8)
            java.lang.Object r14 = r1.l(r8)
            i1.x r14 = (p173i1.x) r14
            boolean r11 = r11.b(r12)
            if (r11 == 0) goto L172
            r15 = r7
            long r6 = r14.f59537g
            r16 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r18 = r6 & r16
            r20 = 36028792732385279(0x7fffff007fffff, double:2.848093183464406E-306)
            long r18 = r18 + r20
            r22 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r18 = r18 & r22
            r24 = 0
            int r11 = (r18 > r24 ? 1 : (r18 == r24 ? 0 : -1))
            if (r11 != 0) goto L16b
            r19 = r10
            long r9 = r14.f59533c
            long r26 = r9 & r16
            long r26 = r26 + r20
            long r26 = r26 & r22
            int r11 = (r26 > r24 ? 1 : (r26 == r24 ? 0 : -1))
            if (r11 != 0) goto L16b
            java.util.ArrayList r11 = new java.util.ArrayList
            r46 = r15
            java.util.ArrayList r15 = r14.f59541k
            bi.x r26 = p042bi.x.f36258a
            if (r15 != 0) goto Lb8
            r15 = r26
        Lb8:
            int r15 = r15.size()
            r11.<init>(r15)
            java.util.ArrayList r15 = r14.f59541k
            if (r15 != 0) goto Lc5
            r15 = r26
        Lc5:
            r26 = r15
            java.util.Collection r26 = (java.util.Collection) r26
            r47 = r4
            int r4 = r26.size()
            r48 = r5
            r5 = 0
        Ld2:
            if (r5 >= r4) goto L113
            java.lang.Object r26 = r15.get(r5)
            r27 = r4
            r4 = r26
            i1.e r4 = (p173i1.C5048e) r4
            r49 = r12
            long r12 = r4.f59480b
            long r28 = r12 & r16
            long r28 = r28 + r20
            long r28 = r28 & r22
            int r26 = (r28 > r24 ? 1 : (r28 == r24 ? 0 : -1))
            if (r26 != 0) goto L10a
            i1.e r28 = new i1.e
            r26 = r5
            o1.d0 r5 = r0.f59511f
            kotlin.jvm.internal.l.d(r5)
            long r31 = r5.H(r2, r12)
            long r12 = r4.f59479a
            long r4 = r4.f59481c
            r33 = r4
            r29 = r12
            r28.<init>(r29, r31, r33)
            r4 = r28
            r11.add(r4)
            goto L10c
        L10a:
            r26 = r5
        L10c:
            int r5 = r26 + 1
            r4 = r27
            r12 = r49
            goto Ld2
        L113:
            r49 = r12
            o1.d0 r4 = r0.f59511f
            kotlin.jvm.internal.l.d(r4)
            long r37 = r4.H(r2, r6)
            o1.d0 r4 = r0.f59511f
            kotlin.jvm.internal.l.d(r4)
            long r31 = r4.H(r2, r9)
            i1.x r26 = new i1.x
            long r4 = r14.f59540j
            long r6 = r14.l
            long r9 = r14.f59531a
            long r12 = r14.f59532b
            boolean r15 = r14.f59534d
            float r2 = r14.f59535e
            r42 = r4
            long r4 = r14.f59536f
            r34 = r2
            boolean r2 = r14.f59538h
            r39 = r2
            int r2 = r14.f59539i
            r40 = r2
            r35 = r4
            r44 = r6
            r27 = r9
            r41 = r11
            r29 = r12
            r33 = r15
            r26.<init>(r27, r29, r31, r33, r34, r35, r37, r39, r40, r41, r42, r44)
            r2 = r26
            i1.x r4 = r14.f59544o
            if (r4 != 0) goto L159
            r4 = r14
        L159:
            r2.f59544o = r4
            i1.x r4 = r14.f59544o
            if (r4 != 0) goto L160
            goto L161
        L160:
            r14 = r4
        L161:
            r2.f59544o = r14
            r4 = r19
            r5 = r49
            r4.i(r5, r2)
            goto L178
        L16b:
            r47 = r4
            r48 = r5
            r46 = r15
            goto L178
        L172:
            r47 = r4
            r48 = r5
            r46 = r7
        L178:
            int r8 = r8 + 1
            r2 = r53
            r7 = r46
            r4 = r47
            r5 = r48
            r9 = 0
            goto L6a
        L185:
            r47 = r4
            r46 = r7
            r4 = r10
            boolean r2 = r4.f()
            if (r2 == 0) goto L199
            r2 = 0
            r11.f59985a = r2
            B0.c<i1.m> r0 = r0.f59516a
            r0.o()
            return r46
        L199:
            int r2 = r11.f59985a
            int r2 = r2 + (-1)
        L19d:
            r5 = -1
            if (r5 >= r2) goto L1c6
            long[] r6 = r11.f59986b
            r6 = r6[r2]
            int r6 = r1.c(r6)
            if (r6 < 0) goto L1ab
            goto L1c3
        L1ab:
            int r6 = r11.f59985a
            if (r2 >= r6) goto L1c3
            int r6 = r6 + (-1)
            r7 = r2
        L1b2:
            if (r7 >= r6) goto L1be
            long[] r8 = r11.f59986b
            int r9 = r7 + 1
            r12 = r8[r9]
            r8[r7] = r12
            r7 = r9
            goto L1b2
        L1be:
            int r6 = r11.f59985a
            int r6 = r6 + r5
            r11.f59985a = r6
        L1c3:
            int r2 = r2 + (-1)
            goto L19d
        L1c6:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r4.k()
            r1.<init>(r2)
            int r2 = r4.k()
            r5 = 0
        L1d4:
            if (r5 >= r2) goto L1e0
            java.lang.Object r6 = r4.l(r5)
            r1.add(r6)
            int r5 = r5 + 1
            goto L1d4
        L1e0:
            i1.o r2 = new i1.o
            r2.<init>(r1, r3)
            int r4 = r1.size()
            r5 = 0
        L1ea:
            if (r5 >= r4) goto L1ff
            java.lang.Object r6 = r1.get(r5)
            r7 = r6
            i1.x r7 = (p173i1.x) r7
            long r7 = r7.f59531a
            boolean r7 = r3.a(r7)
            if (r7 == 0) goto L1fc
            goto L200
        L1fc:
            int r5 = r5 + 1
            goto L1ea
        L1ff:
            r6 = 0
        L200:
            i1.x r6 = (p173i1.x) r6
            r1 = 3
            if (r6 == 0) goto L292
            boolean r3 = r6.f59534d
            if (r55 != 0) goto L20d
            r4 = 0
            r0.f59514i = r4
            goto L264
        L20d:
            r4 = 0
            boolean r5 = r0.f59514i
            if (r5 != 0) goto L264
            if (r3 != 0) goto L218
            boolean r5 = r6.f59538h
            if (r5 == 0) goto L264
        L218:
            o1.d0 r5 = r0.f59511f
            kotlin.jvm.internal.l.d(r5)
            long r7 = r5.f65021c
            long r5 = r6.f59533c
            r9 = 32
            long r10 = r5 >> r9
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r11
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            long r13 = r7 >> r9
            int r6 = (int) r13
            long r7 = r7 & r11
            int r7 = (int) r7
            r8 = 0
            int r9 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r9 >= 0) goto L242
            r9 = r46
            goto L243
        L242:
            r9 = r4
        L243:
            float r6 = (float) r6
            int r6 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r6 <= 0) goto L24b
            r6 = r46
            goto L24c
        L24b:
            r6 = r4
        L24c:
            r6 = r6 | r9
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 >= 0) goto L254
            r8 = r46
            goto L255
        L254:
            r8 = r4
        L255:
            r6 = r6 | r8
            float r7 = (float) r7
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L25e
            r5 = r46
            goto L25f
        L25e:
            r5 = r4
        L25f:
            r5 = r5 | r6
            r5 = r5 ^ 1
            r0.f59514i = r5
        L264:
            boolean r5 = r0.f59514i
            boolean r6 = r0.f59513h
            r7 = 5
            r8 = 4
            if (r5 == r6) goto L27c
            int r9 = r2.f59523f
            if (r9 != r1) goto L271
            goto L276
        L271:
            if (r9 != r8) goto L274
            goto L276
        L274:
            if (r9 != r7) goto L27c
        L276:
            if (r5 == 0) goto L279
            r7 = r8
        L279:
            r2.f59523f = r7
            goto L293
        L27c:
            int r9 = r2.f59523f
            if (r9 != r8) goto L289
            if (r6 == 0) goto L289
            boolean r6 = r0.f59515j
            if (r6 != 0) goto L289
            r2.f59523f = r1
            goto L293
        L289:
            if (r9 != r7) goto L293
            if (r5 == 0) goto L293
            if (r3 == 0) goto L293
            r2.f59523f = r1
            goto L293
        L292:
            r4 = 0
        L293:
            if (r47 != 0) goto L2cf
            int r3 = r2.f59523f
            if (r3 != r1) goto L2cf
            i1.o r1 = r0.f59512g
            if (r1 == 0) goto L2cf
            java.lang.Object r1 = r1.f59518a
            int r3 = r1.size()
            java.lang.Object r5 = r2.f59518a
            int r6 = r5.size()
            if (r3 == r6) goto L2ac
            goto L2cf
        L2ac:
            int r3 = r5.size()
            r6 = r4
        L2b1:
            if (r6 >= r3) goto L2cd
            java.lang.Object r7 = r1.get(r6)
            i1.x r7 = (p173i1.x) r7
            java.lang.Object r8 = r5.get(r6)
            i1.x r8 = (p173i1.x) r8
            long r9 = r7.f59533c
            long r7 = r8.f59533c
            boolean r7 = U0.c.b(r9, r7)
            if (r7 != 0) goto L2ca
            goto L2cf
        L2ca:
            int r6 = r6 + 1
            goto L2b1
        L2cd:
            r7 = r4
            goto L2d1
        L2cf:
            r7 = r46
        L2d1:
            r0.f59512g = r2
            return r7
    }

    @Override // p173i1.C5057n
    public final void b(p173i1.C5053j r11) {
            r10 = this;
            super.b(r11)
            i1.o r0 = r10.f59512g
            if (r0 != 0) goto L8
            return
        L8:
            boolean r1 = r10.f59514i
            r10.f59513h = r1
            java.lang.Object r1 = r0.f59518a
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            r4 = r3
        L17:
            if (r4 >= r2) goto L39
            java.lang.Object r5 = r1.get(r4)
            i1.x r5 = (p173i1.x) r5
            boolean r6 = r5.f59534d
            long r7 = r5.f59531a
            boolean r5 = r11.a(r7)
            boolean r9 = r10.f59514i
            if (r6 != 0) goto L2d
            if (r5 == 0) goto L31
        L2d:
            if (r6 != 0) goto L36
            if (r9 != 0) goto L36
        L31:
            j1.c r5 = r10.f59509d
            r5.c(r7)
        L36:
            int r4 = r4 + 1
            goto L17
        L39:
            r10.f59514i = r3
            int r11 = r0.f59523f
            r0 = 5
            if (r11 != r0) goto L41
            r3 = 1
        L41:
            r10.f59515j = r3
            return
    }

    public final void c() {
            r8 = this;
            B0.c<i1.m> r0 = r8.f59516a
            T[] r1 = r0.f755a
            int r0 = r0.f757c
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r0) goto L14
            r4 = r1[r3]
            i1.m r4 = (p173i1.C5056m) r4
            r4.c()
            int r3 = r3 + 1
            goto L8
        L14:
            r0 = 0
            O0.i$c r8 = r8.f59508c
            r1 = r0
        L18:
            if (r8 == 0) goto L60
            boolean r3 = r8 instanceof p291o1.D0
            if (r3 == 0) goto L24
            o1.D0 r8 = (p291o1.D0) r8
            r8.m1()
            goto L5b
        L24:
            int r3 = r8.f14369c
            r4 = 16
            r3 = r3 & r4
            if (r3 == 0) goto L5b
            boolean r3 = r8 instanceof p291o1.AbstractC5575m
            if (r3 == 0) goto L5b
            r3 = r8
            o1.m r3 = (p291o1.AbstractC5575m) r3
            O0.i$c r3 = r3.f66782M
            r5 = r2
        L35:
            r6 = 1
            if (r3 == 0) goto L58
            int r7 = r3.f14369c
            r7 = r7 & r4
            if (r7 == 0) goto L55
            int r5 = r5 + 1
            if (r5 != r6) goto L43
            r8 = r3
            goto L55
        L43:
            if (r1 != 0) goto L4c
            B0.c r1 = new B0.c
            O0.i$c[] r6 = new O0.i.c[r4]
            r1.<init>(r2, r6)
        L4c:
            if (r8 == 0) goto L52
            r1.e(r8)
            r8 = r0
        L52:
            r1.e(r3)
        L55:
            O0.i$c r3 = r3.f14372f
            goto L35
        L58:
            if (r5 != r6) goto L5b
            goto L18
        L5b:
            O0.i$c r8 = p291o1.C5571k.b(r1)
            goto L18
        L60:
            return
    }

    public final boolean d(p173i1.C5053j r15) {
            r14 = this;
            F.u<i1.x> r0 = r14.f59510e
            boolean r1 = r0.f()
            r2 = 0
            r3 = 0
            if (r1 == 0) goto Lc
            goto L83
        Lc:
            O0.i$c r1 = r14.f59508c
            boolean r4 = r1.f14366H
            if (r4 != 0) goto L14
            goto L83
        L14:
            i1.o r4 = r14.f59512g
            kotlin.jvm.internal.l.d(r4)
            o1.d0 r5 = r14.f59511f
            kotlin.jvm.internal.l.d(r5)
            long r5 = r5.f65021c
            r7 = r1
            r8 = r2
        L22:
            r9 = 1
            if (r7 == 0) goto L6c
            boolean r10 = r7 instanceof p291o1.D0
            if (r10 == 0) goto L31
            o1.D0 r7 = (p291o1.D0) r7
            i1.p r9 = p173i1.EnumC5059p.Final
            r7.p0(r4, r9, r5)
            goto L67
        L31:
            int r10 = r7.f14369c
            r11 = 16
            r10 = r10 & r11
            if (r10 == 0) goto L67
            boolean r10 = r7 instanceof p291o1.AbstractC5575m
            if (r10 == 0) goto L67
            r10 = r7
            o1.m r10 = (p291o1.AbstractC5575m) r10
            O0.i$c r10 = r10.f66782M
            r12 = r3
        L42:
            if (r10 == 0) goto L64
            int r13 = r10.f14369c
            r13 = r13 & r11
            if (r13 == 0) goto L61
            int r12 = r12 + 1
            if (r12 != r9) goto L4f
            r7 = r10
            goto L61
        L4f:
            if (r8 != 0) goto L58
            B0.c r8 = new B0.c
            O0.i$c[] r13 = new O0.i.c[r11]
            r8.<init>(r3, r13)
        L58:
            if (r7 == 0) goto L5e
            r8.e(r7)
            r7 = r2
        L5e:
            r8.e(r10)
        L61:
            O0.i$c r10 = r10.f14372f
            goto L42
        L64:
            if (r12 != r9) goto L67
            goto L22
        L67:
            O0.i$c r7 = p291o1.C5571k.b(r8)
            goto L22
        L6c:
            boolean r1 = r1.f14366H
            if (r1 == 0) goto L82
            B0.c<i1.m> r1 = r14.f59516a
            T[] r4 = r1.f755a
            int r1 = r1.f757c
        L76:
            if (r3 >= r1) goto L82
            r5 = r4[r3]
            i1.m r5 = (p173i1.C5056m) r5
            r5.d(r15)
            int r3 = r3 + 1
            goto L76
        L82:
            r3 = r9
        L83:
            r14.b(r15)
            r0.a()
            r14.f59511f = r2
            return r3
    }

    public final boolean e(p173i1.C5053j r14, boolean r15) {
            r13 = this;
            F.u<i1.x> r0 = r13.f59510e
            boolean r0 = r0.f()
            r1 = 0
            if (r0 == 0) goto La
            goto L10
        La:
            O0.i$c r0 = r13.f59508c
            boolean r2 = r0.f14366H
            if (r2 != 0) goto L11
        L10:
            return r1
        L11:
            i1.o r2 = r13.f59512g
            kotlin.jvm.internal.l.d(r2)
            o1.d0 r3 = r13.f59511f
            kotlin.jvm.internal.l.d(r3)
            long r3 = r3.f65021c
            r5 = 0
            r6 = r0
            r7 = r5
        L20:
            r8 = 1
            r9 = 16
            if (r6 == 0) goto L6a
            boolean r10 = r6 instanceof p291o1.D0
            if (r10 == 0) goto L31
            o1.D0 r6 = (p291o1.D0) r6
            i1.p r8 = p173i1.EnumC5059p.Initial
            r6.p0(r2, r8, r3)
            goto L65
        L31:
            int r10 = r6.f14369c
            r10 = r10 & r9
            if (r10 == 0) goto L65
            boolean r10 = r6 instanceof p291o1.AbstractC5575m
            if (r10 == 0) goto L65
            r10 = r6
            o1.m r10 = (p291o1.AbstractC5575m) r10
            O0.i$c r10 = r10.f66782M
            r11 = r1
        L40:
            if (r10 == 0) goto L62
            int r12 = r10.f14369c
            r12 = r12 & r9
            if (r12 == 0) goto L5f
            int r11 = r11 + 1
            if (r11 != r8) goto L4d
            r6 = r10
            goto L5f
        L4d:
            if (r7 != 0) goto L56
            B0.c r7 = new B0.c
            O0.i$c[] r12 = new O0.i.c[r9]
            r7.<init>(r1, r12)
        L56:
            if (r6 == 0) goto L5c
            r7.e(r6)
            r6 = r5
        L5c:
            r7.e(r10)
        L5f:
            O0.i$c r10 = r10.f14372f
            goto L40
        L62:
            if (r11 != r8) goto L65
            goto L20
        L65:
            O0.i$c r6 = p291o1.C5571k.b(r7)
            goto L20
        L6a:
            boolean r6 = r0.f14366H
            if (r6 == 0) goto L86
            B0.c<i1.m> r6 = r13.f59516a
            T[] r7 = r6.f755a
            int r6 = r6.f757c
            r10 = r1
        L75:
            if (r10 >= r6) goto L86
            r11 = r7[r10]
            i1.m r11 = (p173i1.C5056m) r11
            o1.d0 r12 = r13.f59511f
            kotlin.jvm.internal.l.d(r12)
            r11.e(r14, r15)
            int r10 = r10 + 1
            goto L75
        L86:
            boolean r13 = r0.f14366H
            if (r13 == 0) goto Ld2
            r13 = r5
        L8b:
            if (r0 == 0) goto Ld2
            boolean r14 = r0 instanceof p291o1.D0
            if (r14 == 0) goto L99
            o1.D0 r0 = (p291o1.D0) r0
            i1.p r14 = p173i1.EnumC5059p.Main
            r0.p0(r2, r14, r3)
            goto Lcd
        L99:
            int r14 = r0.f14369c
            r14 = r14 & r9
            if (r14 == 0) goto Lcd
            boolean r14 = r0 instanceof p291o1.AbstractC5575m
            if (r14 == 0) goto Lcd
            r14 = r0
            o1.m r14 = (p291o1.AbstractC5575m) r14
            O0.i$c r14 = r14.f66782M
            r15 = r1
        La8:
            if (r14 == 0) goto Lca
            int r6 = r14.f14369c
            r6 = r6 & r9
            if (r6 == 0) goto Lc7
            int r15 = r15 + 1
            if (r15 != r8) goto Lb5
            r0 = r14
            goto Lc7
        Lb5:
            if (r13 != 0) goto Lbe
            B0.c r13 = new B0.c
            O0.i$c[] r6 = new O0.i.c[r9]
            r13.<init>(r1, r6)
        Lbe:
            if (r0 == 0) goto Lc4
            r13.e(r0)
            r0 = r5
        Lc4:
            r13.e(r14)
        Lc7:
            O0.i$c r14 = r14.f14372f
            goto La8
        Lca:
            if (r15 != r8) goto Lcd
            goto L8b
        Lcd:
            O0.i$c r0 = p291o1.C5571k.b(r13)
            goto L8b
        Ld2:
            return r8
    }

    public final void f(long r4, F.H<p173i1.C5056m> r6) {
            r3 = this;
            j1.c r0 = r3.f59509d
            boolean r1 = r0.b(r4)
            if (r1 == 0) goto L17
            int r1 = r6.c(r3)
            if (r1 < 0) goto Lf
            goto L17
        Lf:
            r0.c(r4)
            F.u<i1.x> r0 = r3.f59510e
            r0.j(r4)
        L17:
            B0.c<i1.m> r3 = r3.f59516a
            T[] r0 = r3.f755a
            int r3 = r3.f757c
            r1 = 0
        L1e:
            if (r1 >= r3) goto L2a
            r2 = r0[r1]
            i1.m r2 = (p173i1.C5056m) r2
            r2.f(r4, r6)
            int r1 = r1 + 1
            goto L1e
        L2a:
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Node(modifierNode="
            r0.<init>(r1)
            O0.i$c r1 = r2.f59508c
            r0.append(r1)
            java.lang.String r1 = ", children="
            r0.append(r1)
            B0.c<i1.m> r1 = r2.f59516a
            r0.append(r1)
            java.lang.String r1 = ", pointerIds="
            r0.append(r1)
            j1.c r2 = r2.f59509d
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
