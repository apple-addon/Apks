package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O.e1 f14090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K.X0 f14091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O.InterfaceC1749f0 f14092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public O.D0 f14093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p154h1.b f14095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O.C1738a1 f14096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F7.l f14097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public O.O0 f14100k;
    public final O.j1 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final O.g1 f14101m;

    public m1(O.e1 r1, K.X0 r2, O.InterfaceC1749f0 r3, O.D0 r4, boolean r5, p154h1.b r6, O.C1738a1 r7, F7.l r8) {
            r0 = this;
            r0.<init>()
            r0.f14090a = r1
            r0.f14091b = r2
            r0.f14092c = r3
            r0.f14093d = r4
            r0.f14094e = r5
            r0.f14095f = r6
            r0.f14096g = r7
            r0.f14097h = r8
            r1 = 1
            r0.f14099j = r1
            O.R0$b r1 = O.R0.f13847b
            r0.f14100k = r1
            O.j1 r1 = new O.j1
            r1.<init>(r0)
            r0.l = r1
            O.g1 r1 = new O.g1
            r2 = 0
            r1.<init>(r0, r2)
            r0.f14101m = r1
            return
    }

    public final java.lang.Object a(long r12, p150gi.c r14) {
            r11 = this;
            boolean r0 = r14 instanceof O.h1
            if (r0 == 0) goto L13
            r0 = r14
            O.h1 r0 = (O.h1) r0
            int r1 = r0.f14015d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14015d = r1
            goto L18
        L13:
            O.h1 r0 = new O.h1
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f14013b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f14015d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            kotlin.jvm.internal.E r12 = r0.f14012a
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L2b
            r6 = r11
            goto L59
        L2b:
            r0 = move-exception
            r12 = r0
            r6 = r11
            goto L69
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            p020ai.r.b(r14)
            kotlin.jvm.internal.E r7 = new kotlin.jvm.internal.E
            r7.<init>()
            r7.f62968a = r12
            r11.f14098i = r4
            K.O0 r14 = K.O0.Default     // Catch: java.lang.Throwable -> L66
            O.i1 r5 = new O.i1     // Catch: java.lang.Throwable -> L66
            r10 = 0
            r6 = r11
            r8 = r12
            r5.<init>(r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L63
            r0.f14012a = r7     // Catch: java.lang.Throwable -> L63
            r0.f14015d = r4     // Catch: java.lang.Throwable -> L63
            java.lang.Object r11 = r6.f(r14, r5, r0)     // Catch: java.lang.Throwable -> L63
            if (r11 != r1) goto L58
            return r1
        L58:
            r12 = r7
        L59:
            r6.f14098i = r3
            long r11 = r12.f62968a
            O1.s r13 = new O1.s
            r13.<init>(r11)
            return r13
        L63:
            r0 = move-exception
        L64:
            r12 = r0
            goto L69
        L66:
            r0 = move-exception
            r6 = r11
            goto L64
        L69:
            r6.f14098i = r3
            throw r12
    }

    public final java.lang.Object b(long r3, boolean r5, p150gi.i r6) {
            r2 = this;
            if (r5 == 0) goto Ld
            O.f0 r5 = r2.f14092c
            Cc.a r0 = O.R0.f13846a
            boolean r5 = r5 instanceof O.C
            if (r5 == 0) goto Ld
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Ld:
            O.D0 r5 = r2.f14093d
            O.D0 r0 = O.D0.Horizontal
            r1 = 0
            if (r5 != r0) goto L1a
            r5 = 1
        L15:
            long r3 = O1.s.a(r1, r1, r5, r3)
            goto L1c
        L1a:
            r5 = 2
            goto L15
        L1c:
            O.k1 r5 = new O.k1
            r0 = 0
            r5.<init>(r2, r0)
            K.X0 r0 = r2.f14091b
            if (r0 == 0) goto L42
            O.e1 r1 = r2.f14090a
            boolean r1 = r1.d()
            if (r1 != 0) goto L36
            O.e1 r2 = r2.f14090a
            boolean r2 = r2.c()
            if (r2 == 0) goto L42
        L36:
            java.lang.Object r2 = r0.j(r3, r5, r6)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L3f
            return r2
        L3f:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L42:
            O.k1 r2 = new O.k1
            O.m1 r5 = r5.f14075d
            r2.<init>(r5, r6)
            r2.f14074c = r3
            kotlin.Unit r3 = kotlin.Unit.f62964a
            java.lang.Object r2 = r2.invokeSuspend(r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L56
            return r2
        L56:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final long c(O.O0 r24, long r25, int r27) {
            r23 = this;
            r0 = r23
            r1 = r25
            h1.b r3 = r0.f14095f
            h1.g r3 = r3.f59007a
            r4 = 16
            java.lang.Class<h1.g> r5 = p154h1.g.class
            r6 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r7 = "visitAncestors called on an unattached node"
            r9 = 0
            r10 = 1
            if (r3 == 0) goto Lbe
            boolean r11 = r3.f14366H
            if (r11 == 0) goto Lbe
            O0.i$c r11 = r3.f14367a
            boolean r11 = r11.f14366H
            if (r11 != 0) goto L21
            p234l1.a.b(r7)
        L21:
            O0.i$c r11 = r3.f14367a
            O0.i$c r11 = r11.f14371e
            o1.E r12 = p291o1.C5571k.g(r3)
        L29:
            if (r12 == 0) goto Lb8
            o1.b0 r13 = r12.f66494i0
            O0.i$c r13 = r13.f66680f
            int r13 = r13.f14370d
            r13 = r13 & r6
            if (r13 == 0) goto La3
        L34:
            if (r11 == 0) goto La3
            int r13 = r11.f14369c
            r13 = r13 & r6
            if (r13 == 0) goto L9c
            r13 = r11
            r14 = 0
        L3d:
            if (r13 == 0) goto L9c
            boolean r15 = r13 instanceof p291o1.L0
            if (r15 == 0) goto L5d
            o1.L0 r13 = (p291o1.L0) r13
            java.lang.Object r15 = r3.x()
            r16 = r6
            java.lang.Object r6 = r13.x()
            boolean r6 = kotlin.jvm.internal.l.c(r15, r6)
            if (r6 == 0) goto L97
            java.lang.Class r6 = r13.getClass()
            if (r5 != r6) goto L97
            goto Lbb
        L5d:
            r16 = r6
            int r6 = r13.f14369c
            r6 = r6 & r16
            if (r6 == 0) goto L97
            boolean r6 = r13 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L97
            r6 = r13
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r15 = r9
        L6f:
            if (r6 == 0) goto L92
            int r8 = r6.f14369c
            r8 = r8 & r16
            if (r8 == 0) goto L8f
            int r15 = r15 + 1
            if (r15 != r10) goto L7d
            r13 = r6
            goto L8f
        L7d:
            if (r14 != 0) goto L86
            B0.c r14 = new B0.c
            O0.i$c[] r8 = new O0.i.c[r4]
            r14.<init>(r9, r8)
        L86:
            if (r13 == 0) goto L8c
            r14.e(r13)
            r13 = 0
        L8c:
            r14.e(r6)
        L8f:
            O0.i$c r6 = r6.f14372f
            goto L6f
        L92:
            if (r15 != r10) goto L97
        L94:
            r6 = r16
            goto L3d
        L97:
            O0.i$c r13 = p291o1.C5571k.b(r14)
            goto L94
        L9c:
            r16 = r6
            O0.i$c r11 = r11.f14371e
            r6 = r16
            goto L34
        La3:
            r16 = r6
            o1.E r12 = r12.H()
            if (r12 == 0) goto Lb3
            o1.b0 r6 = r12.f66494i0
            if (r6 == 0) goto Lb3
            o1.I0 r6 = r6.f66679e
            r11 = r6
            goto Lb4
        Lb3:
            r11 = 0
        Lb4:
            r6 = r16
            goto L29
        Lb8:
            r16 = r6
            r13 = 0
        Lbb:
            h1.g r13 = (p154h1.g) r13
            goto Lc1
        Lbe:
            r16 = r6
            r13 = 0
        Lc1:
            r3 = r27
            if (r13 == 0) goto Lca
            long r13 = r13.V(r3, r1)
            goto Lcc
        Lca:
            r13 = 0
        Lcc:
            long r1 = U0.c.e(r1, r13)
            O.D0 r6 = r0.f14093d
            O.D0 r8 = O.D0.Horizontal
            r15 = 0
            if (r6 != r8) goto Lde
            long r17 = U0.c.a(r1, r15, r10)
        Ldb:
            r11 = r17
            goto Le4
        Lde:
            r6 = 2
            long r17 = U0.c.a(r1, r15, r6)
            goto Ldb
        Le4:
            long r11 = r0.e(r11)
            float r6 = r0.g(r11)
            r8 = r24
            float r6 = r8.c(r6)
            long r11 = r0.h(r6)
            long r11 = r0.e(r11)
            O.a1 r6 = r0.f14096g
            boolean r8 = r6.f14366H
            if (r8 != 0) goto L101
            goto L129
        L101:
            o1.q0 r6 = p291o1.C5571k.h(r6)
            androidx.compose.ui.platform.a r6 = (androidx.compose.ui.platform.a) r6
            android.view.ViewTreeObserver r6 = r6.getViewTreeObserver()
            java.lang.reflect.Method r8 = androidx.compose.ui.platform.a.f30000p1     // Catch: java.lang.Exception -> L129
            if (r8 != 0) goto L120
            java.lang.Class r8 = r6.getClass()     // Catch: java.lang.Exception -> L129
            java.lang.String r15 = "dispatchOnScrollChanged"
            java.lang.Class[] r4 = new java.lang.Class[r9]     // Catch: java.lang.Exception -> L129
            java.lang.reflect.Method r4 = r8.getDeclaredMethod(r15, r4)     // Catch: java.lang.Exception -> L129
            r4.setAccessible(r10)     // Catch: java.lang.Exception -> L129
            androidx.compose.ui.platform.a.f30000p1 = r4     // Catch: java.lang.Exception -> L129
        L120:
            java.lang.reflect.Method r4 = androidx.compose.ui.platform.a.f30000p1     // Catch: java.lang.Exception -> L129
            if (r4 == 0) goto L129
            java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch: java.lang.Exception -> L129
            r4.invoke(r6, r8)     // Catch: java.lang.Exception -> L129
        L129:
            long r21 = U0.c.e(r1, r11)
            h1.b r0 = r0.f14095f
            h1.g r0 = r0.f59007a
            if (r0 == 0) goto L1e9
            boolean r1 = r0.f14366H
            if (r1 == 0) goto L1e9
            O0.i$c r1 = r0.f14367a
            boolean r1 = r1.f14366H
            if (r1 != 0) goto L140
            p234l1.a.b(r7)
        L140:
            O0.i$c r1 = r0.f14367a
            O0.i$c r1 = r1.f14371e
            o1.E r2 = p291o1.C5571k.g(r0)
        L148:
            if (r2 == 0) goto L1e3
            o1.b0 r4 = r2.f66494i0
            O0.i$c r4 = r4.f66680f
            int r4 = r4.f14370d
            r4 = r4 & r16
            if (r4 == 0) goto L1cf
        L154:
            if (r1 == 0) goto L1cf
            int r4 = r1.f14369c
            r4 = r4 & r16
            if (r4 == 0) goto L1c8
            r4 = r1
            r6 = 0
        L15e:
            if (r4 == 0) goto L1c8
            boolean r7 = r4 instanceof p291o1.L0
            if (r7 == 0) goto L181
            o1.L0 r4 = (p291o1.L0) r4
            java.lang.Object r7 = r0.x()
            java.lang.Object r8 = r4.x()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L17d
            java.lang.Class r7 = r4.getClass()
            if (r5 != r7) goto L17d
            r8 = r4
            goto L1e4
        L17d:
            r7 = r10
            r15 = 16
            goto L1c3
        L181:
            int r7 = r4.f14369c
            r7 = r7 & r16
            if (r7 == 0) goto L17d
            boolean r7 = r4 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto L17d
            r7 = r4
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r8 = r9
        L191:
            if (r7 == 0) goto L1bc
            int r15 = r7.f14369c
            r15 = r15 & r16
            if (r15 == 0) goto L19e
            int r8 = r8 + 1
            if (r8 != r10) goto L1a1
            r4 = r7
        L19e:
            r15 = 16
            goto L1b8
        L1a1:
            if (r6 != 0) goto L1ad
            B0.c r6 = new B0.c
            r15 = 16
            O0.i$c[] r10 = new O0.i.c[r15]
            r6.<init>(r9, r10)
            goto L1af
        L1ad:
            r15 = 16
        L1af:
            if (r4 == 0) goto L1b5
            r6.e(r4)
            r4 = 0
        L1b5:
            r6.e(r7)
        L1b8:
            O0.i$c r7 = r7.f14372f
            r10 = 1
            goto L191
        L1bc:
            r7 = r10
            r15 = 16
            if (r8 != r7) goto L1c3
        L1c1:
            r10 = r7
            goto L15e
        L1c3:
            O0.i$c r4 = p291o1.C5571k.b(r6)
            goto L1c1
        L1c8:
            r7 = r10
            r15 = 16
            O0.i$c r1 = r1.f14371e
            r10 = r7
            goto L154
        L1cf:
            r7 = r10
            r15 = 16
            o1.E r2 = r2.H()
            if (r2 == 0) goto L1df
            o1.b0 r1 = r2.f66494i0
            if (r1 == 0) goto L1df
            o1.I0 r1 = r1.f66679e
            goto L1e0
        L1df:
            r1 = 0
        L1e0:
            r10 = r7
            goto L148
        L1e3:
            r8 = 0
        L1e4:
            h1.g r8 = (p154h1.g) r8
            r17 = r8
            goto L1eb
        L1e9:
            r17 = 0
        L1eb:
            if (r17 == 0) goto L1f8
            r18 = r3
            r19 = r11
            long r11 = r17.w0(r18, r19, r21)
            r0 = r19
            goto L1fb
        L1f8:
            r0 = r11
            r11 = 0
        L1fb:
            long r0 = U0.c.f(r13, r0)
            long r0 = U0.c.f(r0, r11)
            return r0
    }

    public final float d(float r1) {
            r0 = this;
            boolean r0 = r0.f14094e
            if (r0 == 0) goto L7
            r0 = -1
            float r0 = (float) r0
            float r1 = r1 * r0
        L7:
            return r1
    }

    public final long e(long r1) {
            r0 = this;
            boolean r0 = r0.f14094e
            if (r0 == 0) goto Lb
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            long r0 = U0.c.g(r1, r0)
            return r0
        Lb:
            return r1
    }

    public final java.lang.Object f(K.O0 r4, p308oi.p r5, p150gi.c r6) {
            r3 = this;
            O.e1 r0 = r3.f14090a
            O.l1 r1 = new O.l1
            r2 = 0
            r1.<init>(r3, r5, r2)
            java.lang.Object r3 = r0.a(r4, r1, r6)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L11
            return r3
        L11:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public final float g(long r3) {
            r2 = this;
            O.D0 r2 = r2.f14093d
            O.D0 r0 = O.D0.Horizontal
            if (r2 != r0) goto L10
            r2 = 32
            long r2 = r3 >> r2
        La:
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
        L10:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r3 & r0
            goto La
    }

    public final long h(float r6) {
            r5 = this;
            r0 = 0
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 != 0) goto L8
            r5 = 0
            return r5
        L8:
            O.D0 r5 = r5.f14093d
            O.D0 r1 = O.D0.Horizontal
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r4 = 32
            if (r5 != r1) goto L23
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            long r5 = r5 << r4
            long r0 = r0 & r2
            long r5 = r5 | r0
            return r5
        L23:
            int r5 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            long r0 = r0 << r4
            long r5 = r5 & r2
            long r5 = r5 | r0
            return r5
    }

    public final float i(long r6) {
            r5 = this;
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r6
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            float r1 = java.lang.Math.abs(r1)
            r2 = 32
            long r6 = r6 >> r2
            int r6 = (int) r6
            float r7 = java.lang.Float.intBitsToFloat(r6)
            float r7 = java.lang.Math.abs(r7)
            double r1 = (double) r1
            double r3 = (double) r7
            double r1 = java.lang.Math.atan2(r1, r3)
            float r7 = (float) r1
            double r1 = (double) r7
            r3 = 4605249457297304856(0x3fe921fb54442d18, double:0.7853981633974483)
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r1 = 0
            if (r7 < 0) goto L39
            O.D0 r5 = r5.f14093d
            O.D0 r6 = O.D0.Vertical
            if (r5 != r6) goto L38
            float r5 = java.lang.Float.intBitsToFloat(r0)
            return r5
        L38:
            return r1
        L39:
            O.D0 r5 = r5.f14093d
            O.D0 r7 = O.D0.Horizontal
            if (r5 != r7) goto L44
            float r5 = java.lang.Float.intBitsToFloat(r6)
            return r5
        L44:
            return r1
    }
}
