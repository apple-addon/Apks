package p009a7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28841c;

    public /* synthetic */ j(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f28839a = r2
            r0.f28840b = r1
            r0.f28841c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f28841c
            java.lang.Object r1 = r2.f28840b
            int r2 = r2.f28839a
            switch(r2) {
                case 0: goto L18;
                default: goto L9;
            }
        L9:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter) r1
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r0
            kotlin.Unit r2 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.c(r1, r0, r2)
            return r2
        L18:
            com.apple.android.music.storeapi.model.BagConfig r3 = (com.apple.android.music.storeapi.model.BagConfig) r3
            int r2 = com.apple.android.music.amplify.AmplifyRedeemCodeFragment.f38311k
            java.lang.String r2 = "storeConfig"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment r1 = (com.apple.android.music.amplify.AmplifyRedeemCodeFragment) r1
            com.apple.android.music.amplify.AmplifyLoadingViewModel r2 = r1.r1()
            java.lang.String r0 = (java.lang.String) r0
            r2.redeemCode(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
