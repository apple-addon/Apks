package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39043c;

    public /* synthetic */ V0(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f39041a = r2
            r0.f39043c = r3
            r0.f39042b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f39042b
            java.lang.Object r1 = r2.f39043c
            int r2 = r2.f39041a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            switch(r2) {
                case 0: goto L23;
                case 1: goto L18;
                default: goto Ld;
            }
        Ld:
            int r2 = r4.intValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView) r1
            kotlin.Unit r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.k(r1, r0, r3, r2)
            return r2
        L18:
            int r2 = r4.intValue()
            oi.a r1 = (p308oi.a) r1
            kotlin.Unit r2 = com.apple.applemediaservices.onboardingkit.PrivacyBottomSheetTopBarKt.b(r1, r0, r3, r2)
            return r2
        L23:
            r4.intValue()
            java.util.HashMap<java.lang.String, java.lang.String> r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r2 = r0 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            r1.u1(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
