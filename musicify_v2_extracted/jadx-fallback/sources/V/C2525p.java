package V;

/* JADX INFO: renamed from: V.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2525p implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23150c;

    public /* synthetic */ C2525p(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f23148a = r2
            r0.f23150c = r3
            r0.f23149b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f23148a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            switch(r0) {
                case 0: goto L18;
                default: goto Ld;
            }
        Ld:
            java.lang.Object r0 = r3.f23150c
            oi.a r0 = (p308oi.a) r0
            int r3 = r3.f23149b
            kotlin.Unit r3 = com.apple.applemediaservices.onboardingkit.PrivacyBottomSheetTopBarKt.c(r0, r3, r4, r5)
            return r3
        L18:
            r0 = r5 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L20
            r0 = r2
            goto L21
        L20:
            r0 = 0
        L21:
            r5 = r5 & r2
            boolean r5 = r4.s(r5, r0)
            if (r5 == 0) goto L4e
            java.lang.Object r5 = r3.f23150c
            V.r r5 = (V.r) r5
            V.m r5 = r5.f23156b
            W.y0<V.i> r5 = r5.f23146b
            int r3 = r3.f23149b
            W.g r5 = r5.b(r3)
            int r0 = r5.f24503a
            int r3 = r3 - r0
            W.r$a r5 = r5.f24505c
            V.i r5 = (V.C2518i) r5
            H0.h r5 = r5.f23140d
            V.w r0 = V.C2531w.f23163a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1 = 6
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.invoke(r0, r3, r4, r1)
            goto L51
        L4e:
            r4.I()
        L51:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
