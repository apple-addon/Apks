package H;

/* JADX INFO: renamed from: H.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1196x extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5903c;

    public /* synthetic */ C1196x(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f5901a = r2
            r0.f5902b = r1
            r0.f5903c = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            int r0 = r10.f5901a
            switch(r0) {
                case 0: goto L51;
                default: goto L5;
            }
        L5:
            T4.n r11 = (T4.C2364n) r11
            if (r11 == 0) goto Ld
            androidx.paging.y r0 = r11.f21026d
            if (r0 != 0) goto Lf
        Ld:
            androidx.paging.y r0 = androidx.paging.C2951y.f32878d
        Lf:
            if (r11 == 0) goto L14
            androidx.paging.y r1 = r11.f21027e
            goto L15
        L14:
            r1 = 0
        L15:
            java.lang.Object r2 = r10.f5902b
            T4.D r2 = (T4.D) r2
            r0.getClass()
            java.lang.String r3 = "loadType"
            kotlin.jvm.internal.l.g(r2, r3)
            int[] r3 = androidx.paging.C2951y.a.f32882a
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            r4 = 3
            if (r2 == r3) goto L44
            r3 = 2
            if (r2 == r3) goto L3e
            if (r2 != r4) goto L38
            r2 = 6
            androidx.paging.y r0 = androidx.paging.C2951y.a(r0, r2)
            goto L48
        L38:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
        L3e:
            r2 = 5
            androidx.paging.y r0 = androidx.paging.C2951y.a(r0, r2)
            goto L48
        L44:
            androidx.paging.y r0 = androidx.paging.C2951y.a(r0, r4)
        L48:
            java.lang.Object r10 = r10.f5903c
            androidx.paging.A r10 = (androidx.paging.A) r10
            T4.n r10 = androidx.paging.A.a(r10, r11, r0, r1)
            return r10
        L51:
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            java.lang.Object r0 = r10.f5902b
            H.r r0 = (H.r) r0
            F.K<S, z0.D1<O1.l>> r1 = r0.f5858e
            I.C0<S> r2 = r0.f5854a
            z0.C0 r2 = r2.f6561d
            java.lang.Object r2 = r2.getValue()
            java.lang.Object r1 = r1.d(r2)
            z0.D1 r1 = (p506z0.D1) r1
            if (r1 == 0) goto L77
            java.lang.Object r1 = r1.getValue()
            O1.l r1 = (O1.l) r1
            long r1 = r1.f14406a
        L75:
            r6 = r1
            goto L7a
        L77:
            r1 = 0
            goto L75
        L7a:
            long r1 = (long) r11
            r11 = 32
            long r3 = r1 << r11
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r8
            long r4 = r3 | r1
            O0.c r3 = r0.f5855b
            O1.n r8 = O1.n.Ltr
            long r0 = r3.a(r4, r6, r8)
            long r0 = r0 >> r11
            int r0 = (int) r0
            int r0 = -r0
            long r1 = r6 >> r11
            int r11 = (int) r1
            int r0 = r0 + r11
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.lang.Object r10 = r10.f5903c
            oi.l r10 = (p308oi.l) r10
            java.lang.Object r10 = r10.invoke(r11)
            java.lang.Integer r10 = (java.lang.Integer) r10
            return r10
    }
}
