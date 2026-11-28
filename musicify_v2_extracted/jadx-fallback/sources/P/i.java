package P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements O.v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P.c f15220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.InterfaceC1274y<java.lang.Float> f15221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.C1250l0 f15222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O.R0.a f15223d;

    public i(P.c r1, I.InterfaceC1274y r2, I.C1250l0 r3) {
            r0 = this;
            r0.<init>()
            r0.f15220a = r1
            r0.f15221b = r2
            r0.f15222c = r3
            O.R0$a r1 = O.R0.f13848c
            r0.f15223d = r1
            return
    }

    public static final java.lang.Object c(P.i r4, O.i1.a r5, float r6, float r7, K.C1522a r8, p150gi.c r9) {
            r4.getClass()
            boolean r0 = r9 instanceof P.h
            if (r0 == 0) goto L17
            r0 = r9
            P.h r0 = (P.h) r0
            int r1 = r0.f15219c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L17
            int r1 = r1 - r2
            r0.f15219c = r1
        L15:
            r9 = r0
            goto L1d
        L17:
            P.h r0 = new P.h
            r0.<init>(r4, r9)
            goto L15
        L1d:
            java.lang.Object r0 = r9.f15217a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r9.f15219c
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            p020ai.r.b(r0)
            goto L87
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            p020ai.r.b(r0)
            float r0 = java.lang.Math.abs(r6)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L41
            goto L49
        L41:
            float r0 = java.lang.Math.abs(r7)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L50
        L49:
            r4 = 28
            I.n r4 = Gj.p.b(r6, r7, r4)
            return r4
        L50:
            r9.f15219c = r3
            I.y<java.lang.Float> r0 = r4.f15221b
            float r2 = R6.b.e(r0, r2, r7)
            float r2 = java.lang.Math.abs(r2)
            float r3 = java.lang.Math.abs(r6)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 < 0) goto L6a
            Ji.d r4 = new Ji.d
            r4.<init>(r0)
            goto L72
        L6a:
            O6.a r0 = new O6.a
            I.l0 r4 = r4.f15222c
            r0.<init>(r4)
            r4 = r0
        L72:
            float r0 = P.n.f15243a
            r0 = r6
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r0)
            r0 = r7
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r0)
            java.lang.Object r0 = r4.a(r5, r6, r7, r8, r9)
            if (r0 != r1) goto L87
            return r1
        L87:
            P.a r0 = (P.a) r0
            I.n<T, V extends I.s> r4 = r0.f15197b
            return r4
    }

    @Override // O.v1
    public final java.lang.Object b(O.i1.a r5, float r6, p308oi.l r7, p150gi.c r8) {
            r4 = this;
            boolean r0 = r8 instanceof P.g
            if (r0 == 0) goto L13
            r0 = r8
            P.g r0 = (P.g) r0
            int r1 = r0.f15216c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15216c = r1
            goto L18
        L13:
            P.g r0 = new P.g
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f15214a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15216c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r8)
            goto L3b
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r8)
            r0.f15216c = r3
            java.lang.Object r8 = r4.d(r5, r6, r7, r0)
            if (r8 != r1) goto L3b
            return r1
        L3b:
            P.a r8 = (P.a) r8
            java.lang.Float r4 = r8.f15196a
            float r4 = r4.floatValue()
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L49
            goto L55
        L49:
            I.n<T, V extends I.s> r4 = r8.f15197b
            java.lang.Object r4 = r4.d()
            java.lang.Number r4 = (java.lang.Number) r4
            float r5 = r4.floatValue()
        L55:
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r5)
            return r4
    }

    public final java.lang.Object d(O.i1.a r11, float r12, p308oi.l r13, p150gi.c r14) {
            r10 = this;
            boolean r0 = r14 instanceof P.d
            if (r0 == 0) goto L13
            r0 = r14
            P.d r0 = (P.d) r0
            int r1 = r0.f15204d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15204d = r1
            goto L18
        L13:
            P.d r0 = new P.d
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.f15202b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15204d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            oi.l r13 = r0.f15201a
            p020ai.r.b(r14)
            goto L4c
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            p020ai.r.b(r14)
            O.R0$a r14 = r10.f15223d
            P.f r4 = new P.f
            r9 = 0
            r5 = r10
            r8 = r11
            r6 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f15201a = r7
            r0.f15204d = r3
            java.lang.Object r14 = Nj.C1699g.f(r14, r4, r0)
            if (r14 != r1) goto L4b
            return r1
        L4b:
            r13 = r7
        L4c:
            P.a r14 = (P.a) r14
            java.lang.Float r10 = new java.lang.Float
            r11 = 0
            r10.<init>(r11)
            r13.invoke(r10)
            return r14
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof P.i
            if (r0 == 0) goto L26
            P.i r3 = (P.i) r3
            I.l0 r0 = r3.f15222c
            I.l0 r1 = r2.f15222c
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L26
            I.y<java.lang.Float> r0 = r3.f15221b
            I.y<java.lang.Float> r1 = r2.f15221b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L26
            P.c r3 = r3.f15220a
            P.c r2 = r2.f15220a
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L26
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            I.l0 r0 = r2.f15222c
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            I.y<java.lang.Float> r1 = r2.f15221b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            P.c r2 = r2.f15220a
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }
}
