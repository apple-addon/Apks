package p291o1;

/* JADX INFO: renamed from: o1.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5554b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p291o1.E f66675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p291o1.C5554b0.b f66676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p291o1.C5586v f66677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p291o1.AbstractC5558d0 f66678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p291o1.I0 f66679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public O0.i.c f66680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public B0.c<O0.i.b> f66681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public B0.c<O0.i.b> f66682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B0.c<O0.i> f66683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p291o1.C5554b0.a f66684j;

    /* JADX INFO: renamed from: o1.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O0.i.c f66685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f66686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public B0.c<O0.i.b> f66687c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public B0.c<O0.i.b> f66688d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f66689e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p291o1.C5554b0 f66690f;

        public a(p291o1.C5554b0 r1, O0.i.c r2, int r3, B0.c<O0.i.b> r4, B0.c<O0.i.b> r5, boolean r6) {
                r0 = this;
                r0.<init>()
                r0.f66690f = r1
                r0.f66685a = r2
                r0.f66686b = r3
                r0.f66687c = r4
                r0.f66688d = r5
                r0.f66689e = r6
                return
        }

        public final boolean a(int r3, int r4) {
                r2 = this;
                B0.c<O0.i$b> r0 = r2.f66687c
                int r1 = r2.f66686b
                int r3 = r3 + r1
                T[] r0 = r0.f755a
                r3 = r0[r3]
                O0.i$b r3 = (O0.i.b) r3
                B0.c<O0.i$b> r2 = r2.f66688d
                int r1 = r1 + r4
                T[] r2 = r2.f755a
                r2 = r2[r1]
                O0.i$b r2 = (O0.i.b) r2
                boolean r4 = kotlin.jvm.internal.l.c(r3, r2)
                if (r4 == 0) goto L1b
                goto L25
            L1b:
                java.lang.Class r3 = r3.getClass()
                java.lang.Class r2 = r2.getClass()
                if (r3 != r2) goto L27
            L25:
                r2 = 1
                return r2
            L27:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: renamed from: o1.b0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends O0.i.c {
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "<Head>"
                return r0
        }
    }

    public C5554b0(p291o1.E r3) {
            r2 = this;
            r2.<init>()
            r2.f66675a = r3
            o1.b0$b r0 = new o1.b0$b
            r0.<init>()
            r1 = -1
            r0.f14370d = r1
            r2.f66676b = r0
            o1.v r0 = new o1.v
            r0.<init>(r3)
            r2.f66677c = r0
            r2.f66678d = r0
            o1.I0 r3 = r0.f66811z0
            r2.f66679e = r3
            r2.f66680f = r3
            B0.c r3 = new B0.c
            r0 = 16
            O0.i[] r0 = new O0.i[r0]
            r1 = 0
            r3.<init>(r1, r0)
            r2.f66683i = r3
            return
    }

    public static final void a(p291o1.C5554b0 r1, O0.i.c r2, p291o1.AbstractC5558d0 r3) {
            r1.getClass()
            O0.i$c r2 = r2.f14371e
        L5:
            if (r2 == 0) goto L2b
            o1.b0$b r0 = r1.f66676b
            if (r2 != r0) goto L1e
            o1.E r2 = r1.f66675a
            o1.E r2 = r2.H()
            if (r2 == 0) goto L18
            o1.b0 r2 = r2.f66494i0
            o1.v r2 = r2.f66677c
            goto L19
        L18:
            r2 = 0
        L19:
            r3.f66712V = r2
            r1.f66678d = r3
            return
        L1e:
            int r0 = r2.f14369c
            r0 = r0 & 2
            if (r0 == 0) goto L25
            goto L2b
        L25:
            r2.q2(r3)
            O0.i$c r2 = r2.f14371e
            goto L5
        L2b:
            return
    }

    public static O0.i.c b(O0.i.b r3, O0.i.c r4) {
            boolean r0 = r3 instanceof p291o1.Y
            r1 = 1
            if (r0 == 0) goto L12
            o1.Y r3 = (p291o1.Y) r3
            O0.i$c r3 = r3.a()
            int r0 = p291o1.C5566h0.f(r3)
            r3.f14369c = r0
            goto L29
        L12:
            o1.c r0 = new o1.c
            r0.<init>()
            int r2 = p291o1.C5566h0.d(r3)
            r0.f14369c = r2
            r0.f66691L = r3
            r0.f66692M = r1
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            r0.f66694T = r3
            r3 = r0
        L29:
            boolean r0 = r3.f14366H
            if (r0 == 0) goto L32
            java.lang.String r0 = "A ModifierNodeElement cannot return an already attached node from create() "
            p234l1.a.b(r0)
        L32:
            r3.f14375j = r1
            O0.i$c r0 = r4.f14372f
            if (r0 == 0) goto L3c
            r0.f14371e = r3
            r3.f14372f = r0
        L3c:
            r4.f14372f = r3
            r3.f14371e = r4
            return r3
    }

    public static O0.i.c c(O0.i.c r3) {
            boolean r0 = r3.f14366H
            if (r0 == 0) goto L18
            F.G<java.lang.Object> r1 = p291o1.C5566h0.f66780a
            if (r0 != 0) goto Ld
            java.lang.String r0 = "autoInvalidateRemovedNode called on unattached node"
            p234l1.a.b(r0)
        Ld:
            r0 = -1
            r1 = 2
            p291o1.C5566h0.a(r3, r0, r1)
            r3.o2()
            r3.i2()
        L18:
            O0.i$c r0 = r3.f14372f
            O0.i$c r1 = r3.f14371e
            r2 = 0
            if (r0 == 0) goto L23
            r0.f14371e = r1
            r3.f14372f = r2
        L23:
            if (r1 == 0) goto L29
            r1.f14372f = r0
            r3.f14371e = r2
        L29:
            kotlin.jvm.internal.l.d(r1)
            return r1
    }

    public static void h(O0.i.b r2, O0.i.b r3, O0.i.c r4) {
            boolean r2 = r2 instanceof p291o1.Y
            r0 = 1
            if (r2 == 0) goto L1e
            boolean r2 = r3 instanceof p291o1.Y
            if (r2 == 0) goto L1e
            o1.Y r3 = (p291o1.Y) r3
            java.lang.String r2 = "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe"
            kotlin.jvm.internal.l.e(r4, r2)
            r3.c(r4)
            boolean r2 = r4.f14366H
            if (r2 == 0) goto L1b
            p291o1.C5566h0.c(r4)
            return
        L1b:
            r4.f14376k = r0
            return
        L1e:
            boolean r2 = r4 instanceof p291o1.C5555c
            if (r2 == 0) goto L47
            r2 = r4
            o1.c r2 = (p291o1.C5555c) r2
            boolean r1 = r2.f14366H
            if (r1 == 0) goto L2c
            r2.s2()
        L2c:
            r2.f66691L = r3
            int r3 = p291o1.C5566h0.d(r3)
            r2.f14369c = r3
            boolean r3 = r2.f14366H
            if (r3 == 0) goto L3c
            r3 = 0
            r2.r2(r3)
        L3c:
            boolean r2 = r4.f14366H
            if (r2 == 0) goto L44
            p291o1.C5566h0.c(r4)
            return
        L44:
            r4.f14376k = r0
            return
        L47:
            java.lang.String r2 = "Unknown Modifier.Node type"
            p234l1.a.b(r2)
            return
    }

    public final boolean d(int r1) {
            r0 = this;
            O0.i$c r0 = r0.f66680f
            int r0 = r0.f14370d
            r0 = r0 & r1
            if (r0 == 0) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final void e() {
            r2 = this;
            O0.i$c r2 = r2.f66680f
        L2:
            if (r2 == 0) goto L2a
            r2.n2()
            boolean r0 = r2.f14375j
            if (r0 == 0) goto L1b
            F.G<java.lang.Object> r0 = p291o1.C5566h0.f66780a
            boolean r0 = r2.f14366H
            if (r0 != 0) goto L16
            java.lang.String r0 = "autoInvalidateInsertedNode called on unattached node"
            p234l1.a.b(r0)
        L16:
            r0 = -1
            r1 = 1
            p291o1.C5566h0.a(r2, r0, r1)
        L1b:
            boolean r0 = r2.f14376k
            if (r0 == 0) goto L22
            p291o1.C5566h0.c(r2)
        L22:
            r0 = 0
            r2.f14375j = r0
            r2.f14376k = r0
            O0.i$c r2 = r2.f14372f
            goto L2
        L2a:
            return
    }

    public final void f(int r32, B0.c<O0.i.b> r33, B0.c<O0.i.b> r34, O0.i.c r35, boolean r36) {
            r31 = this;
            r1 = r31
            r7 = 4
            r8 = 3
            r9 = 2
            r11 = 1
            o1.b0$a r0 = r1.f66684j
            if (r0 != 0) goto L1c
            o1.b0$a r0 = new o1.b0$a
            r3 = r32
            r4 = r33
            r5 = r34
            r2 = r35
            r6 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1.f66684j = r0
            goto L30
        L1c:
            r3 = r32
            r4 = r33
            r5 = r34
            r2 = r35
            r0.f66685a = r2
            r0.f66686b = r3
            r0.f66687c = r4
            r0.f66688d = r5
            r6 = r36
            r0.f66689e = r6
        L30:
            int r2 = r4.f757c
            int r2 = r2 - r3
            int r4 = r5.f757c
            int r4 = r4 - r3
            int r3 = r2 + r4
            int r3 = r3 + r11
            int r3 = r3 / r9
            o1.w r5 = new o1.w
            int r6 = r3 * 3
            r5.<init>(r6)
            o1.w r6 = new o1.w
            int r12 = r3 * 4
            r6.<init>(r12)
            r12 = 0
            r6.b(r12, r2, r12, r4)
            int r3 = r3 * r9
            int r3 = r3 + r11
            int[] r13 = new int[r3]
            int[] r14 = new int[r3]
            r15 = 5
            int[] r15 = new int[r15]
            r16 = r7
        L57:
            int r7 = r6.f66814b
            if (r7 == 0) goto L286
            r17 = r9
            int[] r9 = r6.f66813a
            r18 = -1
            int r10 = r7 + (-1)
            r6.f66814b = r10
            r10 = r9[r10]
            r32 = r12
            int r12 = r7 + (-2)
            r6.f66814b = r12
            r12 = r9[r12]
            r19 = r8
            int r8 = r7 + (-3)
            r6.f66814b = r8
            r8 = r9[r8]
            int r7 = r7 + (-4)
            r6.f66814b = r7
            r7 = r9[r7]
            int r9 = r8 - r7
            r33 = r3
            int r3 = r10 - r12
            if (r9 < r11) goto L281
            if (r3 >= r11) goto L89
            goto L281
        L89:
            int r20 = r9 + r3
            int r20 = r20 + 1
            r21 = r11
            int r11 = r20 / 2
            int r20 = r33 / 2
            int r22 = r20 + 1
            r13[r22] = r7
            r14[r22] = r8
            r34 = r3
            r3 = r32
        L9d:
            if (r3 >= r11) goto L281
            int r22 = r9 - r34
            int r23 = java.lang.Math.abs(r22)
            r35 = r9
            r9 = r23 & 1
            r36 = r11
            r11 = r21
            if (r9 != r11) goto Lb3
            r9 = r11
            r21 = r9
            goto Lb7
        Lb3:
            r9 = r32
            r21 = r11
        Lb7:
            int r11 = -r3
            r23 = r9
            r9 = r11
        Lbb:
            if (r9 > r3) goto L151
            if (r9 == r11) goto Le1
            if (r9 == r3) goto Ld4
            int r24 = r9 + 1
            int r24 = r24 + r20
            r25 = r9
            r9 = r13[r24]
            int r24 = r25 + (-1)
            int r24 = r24 + r20
            r26 = r13
            r13 = r26[r24]
            if (r9 <= r13) goto Ld8
            goto Le5
        Ld4:
            r25 = r9
            r26 = r13
        Ld8:
            int r9 = r25 + (-1)
            int r9 = r9 + r20
            r9 = r26[r9]
            int r13 = r9 + 1
            goto Lec
        Le1:
            r25 = r9
            r26 = r13
        Le5:
            int r9 = r25 + 1
            int r9 = r9 + r20
            r9 = r26[r9]
            r13 = r9
        Lec:
            int r24 = r13 - r7
            int r24 = r24 + r12
            int r24 = r24 - r25
            if (r3 == 0) goto Lf7
            r27 = 1
            goto Lf9
        Lf7:
            r27 = r32
        Lf9:
            if (r13 != r9) goto Lfe
            r28 = 1
            goto L100
        Lfe:
            r28 = r32
        L100:
            r27 = r27 & r28
            int r27 = r24 - r27
            r30 = r24
            r24 = r9
            r9 = r30
        L10a:
            if (r13 >= r8) goto L11b
            if (r9 >= r10) goto L11b
            boolean r28 = r0.a(r13, r9)
            if (r28 == 0) goto L11b
            r21 = 1
            int r13 = r13 + 1
            int r9 = r9 + 1
            goto L10a
        L11b:
            r21 = 1
            int r28 = r20 + r25
            r26[r28] = r13
            if (r23 == 0) goto L145
            r28 = r9
            int r9 = r22 - r25
            r29 = r14
            int r14 = r11 + 1
            if (r9 < r14) goto L147
            int r14 = r3 + (-1)
            if (r9 > r14) goto L147
            int r9 = r20 + r9
            r9 = r29[r9]
            if (r9 > r13) goto L147
            r15[r32] = r24
            r15[r21] = r27
            r15[r17] = r13
            r15[r19] = r28
            r15[r16] = r32
            r21 = 1
            goto L1e5
        L145:
            r29 = r14
        L147:
            int r9 = r25 + 2
            r13 = r26
            r14 = r29
            r21 = 1
            goto Lbb
        L151:
            r26 = r13
            r29 = r14
            r9 = r22 & 1
            if (r9 != 0) goto L15c
            r9 = r21
            goto L15e
        L15c:
            r9 = r32
        L15e:
            r13 = r11
        L15f:
            if (r13 > r3) goto L273
            if (r13 == r11) goto L181
            if (r13 == r3) goto L176
            int r14 = r13 + 1
            int r14 = r14 + r20
            r14 = r29[r14]
            int r23 = r13 + (-1)
            int r23 = r23 + r20
            r24 = r9
            r9 = r29[r23]
            if (r14 >= r9) goto L178
            goto L183
        L176:
            r24 = r9
        L178:
            int r9 = r13 + (-1)
            int r9 = r9 + r20
            r9 = r29[r9]
            int r14 = r9 + (-1)
            goto L18a
        L181:
            r24 = r9
        L183:
            int r9 = r13 + 1
            int r9 = r9 + r20
            r9 = r29[r9]
            r14 = r9
        L18a:
            int r23 = r8 - r14
            int r23 = r23 - r13
            int r23 = r10 - r23
            if (r3 == 0) goto L195
            r25 = 1
            goto L197
        L195:
            r25 = r32
        L197:
            if (r14 != r9) goto L19c
            r27 = 1
            goto L19e
        L19c:
            r27 = r32
        L19e:
            r25 = r25 & r27
            int r25 = r23 + r25
            r30 = r23
            r23 = r9
            r9 = r30
        L1a8:
            if (r14 <= r7) goto L1c3
            if (r9 <= r12) goto L1c3
            r27 = r9
            r21 = 1
            int r9 = r14 + (-1)
            r28 = r13
            int r13 = r27 + (-1)
            boolean r9 = r0.a(r9, r13)
            if (r9 == 0) goto L1c7
            int r14 = r14 + (-1)
            int r9 = r27 + (-1)
            r13 = r28
            goto L1a8
        L1c3:
            r27 = r9
            r28 = r13
        L1c7:
            int r13 = r20 + r28
            r29[r13] = r14
            if (r24 == 0) goto L26b
            int r9 = r22 - r28
            if (r9 < r11) goto L26b
            if (r9 > r3) goto L26b
            int r9 = r20 + r9
            r9 = r26[r9]
            if (r9 < r14) goto L26b
            r15[r32] = r14
            r21 = 1
            r15[r21] = r27
            r15[r17] = r23
            r15[r19] = r25
            r15[r16] = r21
        L1e5:
            r3 = r15[r17]
            r9 = r15[r32]
            int r3 = r3 - r9
            r9 = r15[r19]
            r11 = r15[r21]
            int r9 = r9 - r11
            int r3 = java.lang.Math.min(r3, r9)
            if (r3 <= 0) goto L24e
            r3 = r15[r32]
            r9 = r15[r21]
            r11 = r15[r19]
            int r11 = r11 - r9
            r13 = r15[r17]
            int r13 = r13 - r3
            if (r11 == r13) goto L245
            int r13 = java.lang.Math.min(r13, r11)
            r11 = r15[r16]
            if (r11 == 0) goto L20b
            r14 = 1
            goto L20d
        L20b:
            r14 = r32
        L20d:
            r20 = r15[r19]
            r21 = 1
            r22 = r15[r21]
            r34 = r3
            int r3 = r20 - r22
            r23 = r15[r17]
            r24 = r15[r32]
            r35 = r9
            int r9 = r23 - r24
            if (r3 <= r9) goto L224
            r3 = r21
            goto L226
        L224:
            r3 = r32
        L226:
            r3 = r3 | r14
            r3 = r3 ^ 1
            int r3 = r34 + r3
            if (r11 == 0) goto L230
            r9 = r21
            goto L232
        L230:
            r9 = r32
        L232:
            int r11 = r20 - r22
            int r14 = r23 - r24
            if (r11 <= r14) goto L23b
            r11 = r21
            goto L23d
        L23b:
            r11 = r32
        L23d:
            r11 = r11 ^ 1
            r9 = r9 | r11
            r9 = r9 ^ 1
            int r9 = r35 + r9
            goto L24b
        L245:
            r34 = r3
            r35 = r9
            r21 = 1
        L24b:
            r5.a(r3, r9, r13)
        L24e:
            r3 = r15[r32]
            r9 = r15[r21]
            r6.b(r7, r3, r12, r9)
            r3 = r15[r17]
            r7 = r15[r19]
            r6.b(r3, r8, r7, r10)
        L25c:
            r12 = r32
            r3 = r33
            r9 = r17
            r8 = r19
            r13 = r26
            r14 = r29
            r11 = 1
            goto L57
        L26b:
            int r13 = r28 + 2
            r9 = r24
            r21 = 1
            goto L15f
        L273:
            int r3 = r3 + 1
            r9 = r35
            r11 = r36
            r13 = r26
            r14 = r29
            r21 = 1
            goto L9d
        L281:
            r26 = r13
            r29 = r14
            goto L25c
        L286:
            r19 = r8
            r17 = r9
            r32 = r12
            r18 = -1
            int r3 = r5.f66814b
            int r6 = r3 % 3
            if (r6 != 0) goto L297
        L294:
            r6 = r19
            goto L29d
        L297:
            java.lang.String r6 = "Array size not a multiple of 3"
            p234l1.a.b(r6)
            goto L294
        L29d:
            if (r3 <= r6) goto L2a6
            int r3 = r3 - r6
            r6 = r32
            r5.c(r6, r3)
            goto L2a8
        L2a6:
            r6 = r32
        L2a8:
            r5.a(r2, r4, r6)
            r2 = r6
            r3 = r2
            r4 = r3
        L2ae:
            int r7 = r5.f66814b
            if (r2 >= r7) goto L3b5
            int[] r7 = r5.f66813a
            r8 = r7[r2]
            int r9 = r2 + 2
            r9 = r7[r9]
            int r8 = r8 - r9
            r21 = 1
            int r11 = r2 + 1
            r7 = r7[r11]
            int r7 = r7 - r9
            r19 = 3
            int r2 = r2 + 3
        L2c6:
            o1.b0 r10 = r0.f66690f
            if (r3 >= r8) goto L2fc
            O0.i$c r11 = r0.f66685a
            O0.i$c r11 = r11.f14372f
            kotlin.jvm.internal.l.d(r11)
            r10.getClass()
            int r12 = r11.f14369c
            r12 = r12 & 2
            if (r12 == 0) goto L2f1
            o1.d0 r12 = r11.f14374h
            kotlin.jvm.internal.l.d(r12)
            o1.d0 r13 = r12.f66712V
            o1.d0 r12 = r12.f66711U
            kotlin.jvm.internal.l.d(r12)
            if (r13 == 0) goto L2ea
            r13.f66711U = r12
        L2ea:
            r12.f66712V = r13
            O0.i$c r13 = r0.f66685a
            a(r10, r13, r12)
        L2f1:
            O0.i$c r10 = c(r11)
            r0.f66685a = r10
            r21 = 1
            int r3 = r3 + 1
            goto L2c6
        L2fc:
            if (r4 >= r7) goto L370
            int r8 = r0.f66686b
            int r8 = r8 + r4
            O0.i$c r11 = r0.f66685a
            B0.c<O0.i$b> r12 = r0.f66688d
            T[] r12 = r12.f755a
            r8 = r12[r8]
            O0.i$b r8 = (O0.i.b) r8
            r10.getClass()
            O0.i$c r8 = b(r8, r11)
            r0.f66685a = r8
            boolean r11 = r0.f66689e
            if (r11 == 0) goto L367
            O0.i$c r8 = r8.f14372f
            kotlin.jvm.internal.l.d(r8)
            o1.d0 r8 = r8.f14374h
            kotlin.jvm.internal.l.d(r8)
            O0.i$c r11 = r0.f66685a
            o1.B r11 = p291o1.C5571k.c(r11)
            if (r11 == 0) goto L344
            o1.C r12 = new o1.C
            o1.E r13 = r10.f66675a
            r12.<init>(r13, r11)
            O0.i$c r11 = r0.f66685a
            r11.q2(r12)
            O0.i$c r11 = r0.f66685a
            a(r10, r11, r12)
            o1.d0 r11 = r8.f66712V
            r12.f66712V = r11
            r12.f66711U = r8
            r8.f66712V = r12
            goto L349
        L344:
            O0.i$c r11 = r0.f66685a
            r11.q2(r8)
        L349:
            O0.i$c r8 = r0.f66685a
            r8.h2()
            O0.i$c r8 = r0.f66685a
            r8.n2()
            O0.i$c r8 = r0.f66685a
            F.G<java.lang.Object> r11 = p291o1.C5566h0.f66780a
            boolean r11 = r8.f14366H
            if (r11 != 0) goto L360
            java.lang.String r11 = "autoInvalidateInsertedNode called on unattached node"
            p234l1.a.b(r11)
        L360:
            r12 = r18
            r11 = 1
            p291o1.C5566h0.a(r8, r12, r11)
            goto L36c
        L367:
            r12 = r18
            r11 = 1
            r8.f14375j = r11
        L36c:
            int r4 = r4 + r11
            r18 = r12
            goto L2fc
        L370:
            r12 = r18
        L372:
            int r7 = r9 + (-1)
            if (r9 <= 0) goto L3af
            O0.i$c r8 = r0.f66685a
            O0.i$c r8 = r8.f14372f
            kotlin.jvm.internal.l.d(r8)
            r0.f66685a = r8
            B0.c<O0.i$b> r8 = r0.f66687c
            int r9 = r0.f66686b
            int r11 = r9 + r3
            T[] r8 = r8.f755a
            r8 = r8[r11]
            O0.i$b r8 = (O0.i.b) r8
            B0.c<O0.i$b> r11 = r0.f66688d
            int r9 = r9 + r4
            T[] r11 = r11.f755a
            r9 = r11[r9]
            O0.i$b r9 = (O0.i.b) r9
            boolean r11 = kotlin.jvm.internal.l.c(r8, r9)
            if (r11 != 0) goto L3a5
            O0.i$c r11 = r0.f66685a
            r10.getClass()
            h(r8, r9, r11)
        L3a2:
            r21 = 1
            goto L3a9
        L3a5:
            r10.getClass()
            goto L3a2
        L3a9:
            int r3 = r3 + 1
            int r4 = r4 + 1
            r9 = r7
            goto L372
        L3af:
            r21 = 1
            r18 = r12
            goto L2ae
        L3b5:
            o1.I0 r0 = r1.f66679e
            O0.i$c r0 = r0.f14371e
            r12 = r6
        L3ba:
            if (r0 == 0) goto L3c8
            o1.b0$b r2 = r1.f66676b
            if (r0 == r2) goto L3c8
            int r2 = r0.f14369c
            r12 = r12 | r2
            r0.f14370d = r12
            O0.i$c r0 = r0.f14371e
            goto L3ba
        L3c8:
            return
    }

    public final void g() {
            r5 = this;
            o1.I0 r0 = r5.f66679e
            O0.i$c r0 = r0.f14371e
            o1.v r1 = r5.f66677c
        L6:
            o1.E r2 = r5.f66675a
            if (r0 == 0) goto L39
            o1.B r3 = p291o1.C5571k.c(r0)
            if (r3 == 0) goto L33
            o1.d0 r4 = r0.f14374h
            if (r4 == 0) goto L25
            o1.C r4 = (p291o1.C) r4
            o1.B r2 = r4.f66456z0
            r4.k2(r3)
            if (r2 == r0) goto L2d
            o1.p0 r2 = r4.f66733q0
            if (r2 == 0) goto L2d
            r2.invalidate()
            goto L2d
        L25:
            o1.C r4 = new o1.C
            r4.<init>(r2, r3)
            r0.q2(r4)
        L2d:
            r1.f66712V = r4
            r4.f66711U = r1
            r1 = r4
            goto L36
        L33:
            r0.q2(r1)
        L36:
            O0.i$c r0 = r0.f14371e
            goto L6
        L39:
            o1.E r0 = r2.H()
            if (r0 == 0) goto L44
            o1.b0 r0 = r0.f66494i0
            o1.v r0 = r0.f66677c
            goto L45
        L44:
            r0 = 0
        L45:
            r1.f66712V = r0
            r5.f66678d = r1
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            O0.i$c r1 = r4.f66680f
            o1.I0 r4 = r4.f66679e
            java.lang.String r2 = "]"
            if (r1 != r4) goto L13
            r0.append(r2)
            goto L2e
        L13:
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L2e
            java.lang.String r3 = java.lang.String.valueOf(r1)
            r0.append(r3)
            O0.i$c r3 = r1.f14372f
            if (r3 != r4) goto L26
            r0.append(r2)
            goto L2e
        L26:
            java.lang.String r3 = ","
            r0.append(r3)
            O0.i$c r1 = r1.f14372f
            goto L13
        L2e:
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }
}
