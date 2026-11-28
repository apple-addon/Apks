package com.apple.android.music.library3.librarypin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44723c;

    public /* synthetic */ n(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f44721a = r2
            r0.f44723c = r3
            r0.f44722b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f44721a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            switch(r0) {
                case 0: goto L18;
                default: goto L9;
            }
        L9:
            int r3 = r3.intValue()
            java.lang.Object r0 = r1.f44723c
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton) r0
            int r1 = r1.f44722b
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton.k(r0, r1, r2, r3)
            return r1
        L18:
            r3.intValue()
            int r3 = r1.f44722b
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f44723c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.library3.librarypin.LibraryPinKt.a(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
