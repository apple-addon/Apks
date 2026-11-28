package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4331w implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52235b;

    public /* synthetic */ C4331w(int r1, int r2) {
            r0 = this;
            r0.f52234a = r2
            r0.f52235b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f52234a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r1 = r1.f52235b
            switch(r0) {
                case 0: goto L14;
                default: goto Lf;
            }
        Lf:
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.l(r1, r2, r3)
            return r1
        L14:
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabelPreviewKt.a(r1, r2, r3)
            return r1
    }
}
