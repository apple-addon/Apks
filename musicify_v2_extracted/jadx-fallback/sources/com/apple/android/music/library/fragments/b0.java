package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends h9.c {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f43988d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.Y f43989e0;

    public b0(com.apple.android.music.library.fragments.Y r1, android.content.Context r2, p120f9.b r3, java.lang.String r4) {
            r0 = this;
            r0.f43989e0 = r1
            r0.f43988d0 = r4
            r1 = 0
            r0.<init>(r2, r3, r1, r1)
            return
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a F(int r7, android.view.View r8, com.apple.android.music.common.activity.BaseActivity r9, com.apple.android.music.model.CollectionItemView r10) {
            r6 = this;
            r4 = 0
            r2 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            r0 = r6
            r5 = r8
            r1 = r9
            r3 = r10
            M9.s$a r6 = r0.G(r1, r2, r3, r4, r5)
            android.os.Bundle r7 = r6.f12367a
            java.lang.String r8 = "intent_key_library_detail_title"
            java.lang.String r9 = r0.f43988d0
            r7.putString(r8, r9)
            java.lang.String r8 = "intent_key_show_albums"
            r9 = 1
            r7.putBoolean(r8, r9)
            java.lang.String r8 = "intent_key_library_see_more_title"
            java.lang.String r9 = r3.getTitle()
            r7.putString(r8, r9)
            com.apple.android.music.library.fragments.Y r8 = r0.f43989e0
            boolean r8 = r8.isDownloadedMusicMode()
            java.lang.String r9 = "intent_key_library_downloaded_music"
            r7.putBoolean(r9, r8)
            com.apple.android.music.library.model.LibrarySections r8 = com.apple.android.music.library.model.LibrarySections.SHOWS
            int r8 = r8.getPosition()
            java.lang.String r9 = "intent_key_library_detail_pagetype_position"
            r7.putInt(r9, r8)
            return r6
    }
}
