package xk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.n implements p308oi.p<java.lang.Integer, java.lang.Long, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wk.C f84170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Long> f84171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Long> f84172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Long> f84173d;

    public k(wk.C r1, kotlin.jvm.internal.F r2, kotlin.jvm.internal.F r3, kotlin.jvm.internal.F r4) {
            r0 = this;
            r0.f84170a = r1
            r0.f84171b = r2
            r0.f84172c = r3
            r0.f84173d = r4
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(java.lang.Integer r12, java.lang.Long r13) {
            r11 = this;
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            java.lang.Number r13 = (java.lang.Number) r13
            long r0 = r13.longValue()
            r13 = 21589(0x5455, float:3.0253E-41)
            if (r12 != r13) goto L84
            r12 = 1
            int r2 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            java.lang.String r3 = "bad zip: extended timestamp extra too short"
            if (r2 < 0) goto L7e
            wk.C r2 = r11.f84170a
            byte r4 = r2.c()
            r5 = r4 & 1
            r6 = 1
            r7 = 0
            if (r5 != r6) goto L26
            r5 = r6
            goto L27
        L26:
            r5 = r7
        L27:
            r8 = r4 & 2
            r9 = 2
            if (r8 != r9) goto L2e
            r8 = r6
            goto L2f
        L2e:
            r8 = r7
        L2f:
            r9 = 4
            r4 = r4 & r9
            if (r4 != r9) goto L34
            goto L35
        L34:
            r6 = r7
        L35:
            if (r5 == 0) goto L39
            r12 = 5
        L39:
            r9 = 4
            if (r8 == 0) goto L3e
            long r12 = r12 + r9
        L3e:
            if (r6 == 0) goto L41
            long r12 = r12 + r9
        L41:
            int r12 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r12 < 0) goto L78
            r12 = 1000(0x3e8, double:4.94E-321)
            if (r5 == 0) goto L57
            int r0 = r2.j()
            long r0 = (long) r0
            long r0 = r0 * r12
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            kotlin.jvm.internal.F<java.lang.Long> r1 = r11.f84171b
            r1.f62969a = r0
        L57:
            if (r8 == 0) goto L67
            int r0 = r2.j()
            long r0 = (long) r0
            long r0 = r0 * r12
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            kotlin.jvm.internal.F<java.lang.Long> r1 = r11.f84172c
            r1.f62969a = r0
        L67:
            if (r6 == 0) goto L84
            int r0 = r2.j()
            long r0 = (long) r0
            long r0 = r0 * r12
            java.lang.Long r12 = java.lang.Long.valueOf(r0)
            kotlin.jvm.internal.F<java.lang.Long> r11 = r11.f84173d
            r11.f62969a = r12
            goto L84
        L78:
            java.io.IOException r11 = new java.io.IOException
            r11.<init>(r3)
            throw r11
        L7e:
            java.io.IOException r11 = new java.io.IOException
            r11.<init>(r3)
            throw r11
        L84:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
