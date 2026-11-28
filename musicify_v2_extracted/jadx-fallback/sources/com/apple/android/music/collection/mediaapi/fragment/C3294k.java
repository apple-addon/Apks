package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3294k implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f39204b;

    public /* synthetic */ C3294k(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f39203a = r2
            r0.f39204b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r3) {
            r2 = this;
            com.apple.android.music.common.BaseActivityFragment r0 = r2.f39204b
            r1 = 0
            int r2 = r2.f39203a
            switch(r2) {
                case 0: goto L41;
                case 1: goto L1b;
                default: goto L8;
            }
        L8:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            int r3 = com.apple.android.music.profiles.GenericProfileFragment.f47608y
            if (r2 == 0) goto L1a
            com.apple.android.music.profiles.GenericProfileFragment r0 = (com.apple.android.music.profiles.GenericProfileFragment) r0
            r0.showLoader(r1)
            r0.invalidateOptionsMenu()
        L1a:
            return
        L1b:
            kotlin.Unit r3 = (kotlin.Unit) r3
            int r2 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            r3 = 2132018911(0x7f1406df, float:1.9676142E38)
            java.lang.String r2 = r2.getString(r3)
            com.apple.android.music.library3.B r3 = new com.apple.android.music.library3.B
            r3.<init>(r2)
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = (com.apple.android.music.library3.LibraryComposeContentFragment) r0
            com.apple.android.music.common.t0 r2 = r0.f44384M
            if (r2 == 0) goto L40
            r0 = 0
            r2.s(r1, r0, r3)
        L40:
            return
        L41:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r3.getClass()
            int r2 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r0
            android.view.View r2 = r0.getView()
            if (r2 == 0) goto L5a
            com.apple.android.music.collection.mediaapi.fragment.f r3 = new com.apple.android.music.collection.mediaapi.fragment.f
            r3.<init>(r0, r1)
            r0 = 700(0x2bc, double:3.46E-321)
            r2.postDelayed(r3, r0)
        L5a:
            return
    }
}
