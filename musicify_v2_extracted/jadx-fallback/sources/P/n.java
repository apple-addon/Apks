package P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f15243a = 0.0f;

    static {
            r0 = 400(0x190, float:5.6E-43)
            float r0 = (float) r0
            P.n.f15243a = r0
            return
    }

    public static final java.lang.Object a(O.i1.a r5, float r6, I.C1253n r7, I.InterfaceC1274y r8, K.C1522a r9, p150gi.c r10) {
            boolean r0 = r10 instanceof P.l
            if (r0 == 0) goto L13
            r0 = r10
            P.l r0 = (P.l) r0
            int r1 = r0.f15236e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15236e = r1
            goto L18
        L13:
            P.l r0 = new P.l
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f15235d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15236e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            float r6 = r0.f15232a
            kotlin.jvm.internal.C r5 = r0.f15234c
            I.n r7 = r0.f15233b
            p020ai.r.b(r10)
            goto L65
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p020ai.r.b(r10)
            kotlin.jvm.internal.C r10 = new kotlin.jvm.internal.C
            r10.<init>()
            java.lang.Object r2 = r7.d()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L4e
            r2 = r3
            goto L4f
        L4e:
            r2 = 0
        L4f:
            r2 = r2 ^ r3
            P.j r4 = new P.j
            r4.<init>(r6, r10, r5, r9)
            r0.f15233b = r7
            r0.f15234c = r10
            r0.f15232a = r6
            r0.f15236e = r3
            java.lang.Object r5 = I.C1269v0.d(r7, r8, r2, r4, r0)
            if (r5 != r1) goto L64
            return r1
        L64:
            r5 = r10
        L65:
            P.a r8 = new P.a
            float r5 = r5.f62966a
            float r6 = r6 - r5
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r6)
            r8.<init>(r5, r7)
            return r8
    }

    public static final java.lang.Object b(O.i1.a r9, float r10, float r11, I.C1253n r12, I.C1250l0 r13, p308oi.l r14, p150gi.c r15) {
            boolean r0 = r15 instanceof P.m
            if (r0 == 0) goto L14
            r0 = r15
            P.m r0 = (P.m) r0
            int r1 = r0.f15242f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f15242f = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            P.m r0 = new P.m
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.f15241e
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f15242f
            r7 = 0
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            float r9 = r6.f15238b
            float r10 = r6.f15237a
            kotlin.jvm.internal.C r11 = r6.f15240d
            I.n r12 = r6.f15239c
            p020ai.r.b(r15)
            goto L80
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            p020ai.r.b(r15)
            kotlin.jvm.internal.C r15 = new kotlin.jvm.internal.C
            r15.<init>()
            java.lang.Object r1 = r12.d()
            java.lang.Number r1 = (java.lang.Number) r1
            float r8 = r1.floatValue()
            r1 = r2
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r10)
            java.lang.Object r3 = r12.d()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 != 0) goto L62
            r3 = r1
            goto L63
        L62:
            r3 = 0
        L63:
            r4 = r3 ^ 1
            P.k r5 = new P.k
            r5.<init>(r11, r15, r9, r14)
            r6.f15239c = r12
            r6.f15240d = r15
            r6.f15237a = r10
            r6.f15238b = r8
            r6.f15242f = r1
            r1 = r12
            r3 = r13
            java.lang.Object r9 = I.C1269v0.e(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L7d
            return r0
        L7d:
            r11 = r15
            r12 = r1
            r9 = r8
        L80:
            java.lang.Object r13 = r12.d()
            java.lang.Number r13 = (java.lang.Number) r13
            float r13 = r13.floatValue()
            float r9 = d(r13, r9)
            P.a r13 = new P.a
            float r11 = r11.f62966a
            float r10 = r10 - r11
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r10)
            r10 = 29
            I.n r9 = Gj.p.e(r12, r7, r9, r10)
            r13.<init>(r11, r9)
            return r13
    }

    public static final void c(I.C1247k r1, O.i1.a r2, K.C1522a r3, float r4) {
            float r2 = r2.c(r4)     // Catch: java.util.concurrent.CancellationException -> L5
            goto L9
        L5:
            r1.a()
            r2 = 0
        L9:
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            r3.invoke(r0)
            float r4 = r4 - r2
            float r2 = java.lang.Math.abs(r4)
            r3 = 1056964608(0x3f000000, float:0.5)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L1e
            r1.a()
        L1e:
            return
    }

    public static final float d(float r2, float r3) {
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 != 0) goto L6
            return r0
        L6:
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lf
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 <= 0) goto L14
            goto L13
        Lf:
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 >= 0) goto L14
        L13:
            return r3
        L14:
            return r2
    }
}
