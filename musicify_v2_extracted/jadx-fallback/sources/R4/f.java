package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16871e;

    public /* synthetic */ f(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f16867a = r5
            r0.f16868b = r1
            r0.f16869c = r2
            r0.f16870d = r3
            r0.f16871e = r4
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f16867a
            switch(r0) {
                case 0: goto L6c;
                case 1: goto L55;
                default: goto L5;
            }
        L5:
            z0.S r5 = (p506z0.S) r5
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r5 = r4.f16871e
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            java.lang.Object r0 = r5.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L25
            int r0 = r0.length()
            if (r0 != 0) goto L1f
            goto L25
        L1f:
            y7.N r4 = new y7.N
            r4.<init>()
            goto L54
        L25:
            r0 = 0
            java.lang.Object r1 = r4.f16868b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.model.CollectionItemView r0 = r1.toCollectionItemView(r0)
            if (r0 == 0) goto L4f
            java.lang.String r1 = r0.getArtworkBGColor()
            if (r1 != 0) goto L3a
            java.lang.Object r1 = r4.f16869c
            java.lang.String r1 = (java.lang.String) r1
        L3a:
            b0.R1 r2 = new b0.R1
            r3 = 4
            r2.<init>(r5, r3)
            java.lang.Object r4 = r4.f16870d
            androidx.lifecycle.C r4 = (androidx.lifecycle.C) r4
            F7.z r4 = p493y7.O.b(r0, r1, r4, r2)
            y7.L r5 = new y7.L
            r5.<init>(r4)
            r4 = r5
            goto L54
        L4f:
            y7.M r4 = new y7.M
            r4.<init>()
        L54:
            return r4
        L55:
            java.lang.Object r0 = r4.f16871e
            oi.a r0 = (p308oi.a) r0
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r1 = r4.f16868b
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r1
            java.lang.Object r2 = r4.f16869c
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS) r2
            java.lang.Object r4 = r4.f16870d
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory) r4
            kotlin.Unit r4 = com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt.b(r1, r2, r4, r0, r5)
            return r4
        L6c:
            O4.s r5 = (O4.C1808s) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 1
            java.lang.Object r1 = r4.f16868b
            kotlin.jvm.internal.B r1 = (kotlin.jvm.internal.B) r1
            r1.f62965a = r0
            bi.x r0 = p042bi.x.f36258a
            java.lang.Object r1 = r4.f16869c
            R4.m r1 = (R4.m) r1
            java.lang.Object r2 = r4.f16870d
            O4.G r2 = (O4.G) r2
            java.lang.Object r4 = r4.f16871e
            android.os.Bundle r4 = (android.os.Bundle) r4
            r1.a(r2, r4, r5, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
