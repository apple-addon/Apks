package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24414d;

    public /* synthetic */ I(int r2, W.L r3, java.lang.Object r4) {
            r1 = this;
            r0 = 0
            r1.f24411a = r0
            r1.<init>()
            r1.f24413c = r3
            r1.f24412b = r2
            r1.f24414d = r4
            return
    }

    public /* synthetic */ I(com.apple.mediaservices.amsuikit.pageview.PageViewState r2, p308oi.a r3, int r4) {
            r1 = this;
            r0 = 1
            r1.f24411a = r0
            r1.<init>()
            r1.f24413c = r2
            r1.f24414d = r3
            r1.f24412b = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.f24411a
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            switch(r0) {
                case 0: goto L1c;
                default: goto Ld;
            }
        Ld:
            java.lang.Object r0 = r4.f24414d
            oi.a r0 = (p308oi.a) r0
            int r1 = r4.f24412b
            java.lang.Object r4 = r4.f24413c
            com.apple.mediaservices.amsuikit.pageview.PageViewState r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r4
            kotlin.Unit r4 = com.apple.mediaservices.amsuikit.pageview.PageViewKt.d(r4, r0, r1, r5, r6)
            return r4
        L1c:
            r0 = r6 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L25
            r0 = r3
            goto L26
        L25:
            r0 = r2
        L26:
            r6 = r6 & r3
            boolean r6 = r5.s(r6, r0)
            if (r6 == 0) goto L39
            java.lang.Object r6 = r4.f24413c
            W.L r6 = (W.L) r6
            int r0 = r4.f24412b
            java.lang.Object r4 = r4.f24414d
            r6.h(r0, r4, r5, r2)
            goto L3c
        L39:
            r5.I()
        L3c:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
