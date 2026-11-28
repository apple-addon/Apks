package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3642z extends h9.c {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ int f44044d0;

    public C3642z(android.content.Context r1, p120f9.b r2, J9.a r3, com.apple.android.music.library.fragments.LibraryDetailsPageFragment r4, int r5) {
            r0 = this;
            r0.f44044d0 = r5
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public final void C0(com.apple.android.music.model.CollectionItemView r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "intent_destination_id"
            r1 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            r5.putInt(r0, r1)
            java.lang.String r0 = r4.getTitle()
            java.lang.String r1 = "intent_key_library_detail_title"
            r5.putString(r1, r0)
            java.lang.String r0 = "intent_key_show_albums"
            r1 = 1
            r5.putBoolean(r0, r1)
            java.lang.String r0 = "intent_key_show_albums_for_type"
            int r1 = r3.f44044d0
            r5.putInt(r0, r1)
            boolean r0 = r4 instanceof com.apple.android.music.model.TvSeason
            if (r0 == 0) goto L2e
            r0 = r4
            com.apple.android.music.model.TvSeason r0 = (com.apple.android.music.model.TvSeason) r0
            java.lang.String r0 = r0.getArtistName()
            java.lang.String r1 = "intent_key_library_see_more_title"
            r5.putString(r1, r0)
        L2e:
            boolean r0 = r4 instanceof com.apple.android.music.model.Composer
            if (r0 == 0) goto L3b
            java.lang.String r0 = "intent_key_filter_by_composer"
            long r1 = r4.getPersistentId()
            r5.putLong(r0, r1)
        L3b:
            J9.a r0 = r3.f41695b
            if (r0 == 0) goto L42
            r3.C(r5)
        L42:
            int r3 = r4.getContentType()
            r0 = 33
            java.lang.String r1 = "intent_key_library_detail_pagetype_position"
            if (r3 == r0) goto L5f
            int r3 = r4.getContentType()
            r4 = 26
            if (r3 != r4) goto L55
            goto L5f
        L55:
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            int r3 = r3.getPosition()
            r5.putInt(r1, r3)
            return
        L5f:
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.SHOWS
            int r3 = r3.getPosition()
            r5.putInt(r1, r3)
            return
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a D(int r7, android.view.View r8, com.apple.android.music.common.activity.BaseActivity r9, com.apple.android.music.model.CollectionItemView r10) {
            r6 = this;
            r4 = 0
            r0 = r6
            r2 = r7
            r5 = r8
            r1 = r9
            r3 = r10
            M9.s$a r6 = r0.G(r1, r2, r3, r4, r5)
            M9.s$a r7 = new M9.s$a
            android.os.Bundle r6 = r6.f12367a
            r0.C0(r3, r6)
            r7.<init>(r6)
            return r7
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a F(int r7, android.view.View r8, com.apple.android.music.common.activity.BaseActivity r9, com.apple.android.music.model.CollectionItemView r10) {
            r6 = this;
            r4 = 0
            r0 = r6
            r2 = r7
            r5 = r8
            r1 = r9
            r3 = r10
            M9.s$a r6 = r0.G(r1, r2, r3, r4, r5)
            M9.s$a r7 = new M9.s$a
            android.os.Bundle r6 = r6.f12367a
            r0.C0(r3, r6)
            r7.<init>(r6)
            return r7
    }
}
