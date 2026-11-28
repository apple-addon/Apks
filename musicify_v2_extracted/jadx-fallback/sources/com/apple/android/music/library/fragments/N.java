package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f43950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f43951c;

    public /* synthetic */ N(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f43949a = r2
            r0.f43950b = r1
            r0.f43951c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            java.lang.Object r0 = r2.f43951c
            java.lang.Object r1 = r2.f43950b
            int r2 = r2.f43949a
            switch(r2) {
                case 0: goto L1f;
                case 1: goto L16;
                default: goto L9;
            }
        L9:
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L16:
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.c(r1, r0)
            return r2
        L1f:
            int r2 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            com.apple.android.music.library.fragments.LibraryPinsFragment r1 = (com.apple.android.music.library.fragments.LibraryPinsFragment) r1
            com.apple.android.music.library.LibraryPinsViewModel r2 = r1.z1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            r2.removePinItemFromCache(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
