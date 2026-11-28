package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52148b;

    public /* synthetic */ U(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f52147a = r2
            r0.f52148b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f52147a
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f52148b
            com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$IconUrl r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl) r1
            w1.L r2 = (p447w1.L) r2
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl.a(r1, r2)
            return r1
        L10:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.Object r1 = r1.f52148b
            com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo) r1
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1.d(r1, r2)
            return r1
    }
}
