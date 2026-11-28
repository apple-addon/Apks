package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3267b implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39087b;

    public /* synthetic */ C3267b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39086a = r2
            r0.f39087b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f39087b
            int r1 = r1.f39086a
            switch(r1) {
                case 0: goto L24;
                case 1: goto L1c;
                case 2: goto L12;
                default: goto L7;
            }
        L7:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            com.apple.android.music.player.i1 r0 = (com.apple.android.music.player.i1) r0
            r0.f46960f = r1
            return
        L12:
            java.lang.String r2 = (java.lang.String) r2
            int r1 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
            com.apple.android.music.common.views.CustomTextButton r0 = (com.apple.android.music.common.views.CustomTextButton) r0
            r0.setText(r2)
            return
        L1c:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.r1(r0, r2)
            return
        L24:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment) r0
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.r1(r0, r1)
            return
    }
}
