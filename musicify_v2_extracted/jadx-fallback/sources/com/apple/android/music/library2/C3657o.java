package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3657o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.I f44284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List f44285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List f44286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.C3643a f44287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44288f;

    public /* synthetic */ C3657o(com.apple.android.music.library2.LibraryRecyclerContentFragment r1, com.apple.android.music.library2.I r2, java.util.List r3, java.util.List r4, com.apple.android.music.library2.C3643a r5, Q7.e r6) {
            r0 = this;
            r0.<init>()
            r0.f44283a = r1
            r0.f44284b = r2
            r0.f44285c = r3
            r0.f44286d = r4
            r0.f44287e = r5
            r0.f44288f = r6
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            int r0 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r9.f44283a
            r0.removeErrorPage()
            r0.z1()
            com.apple.android.music.library2.I r2 = r9.f44284b
            if (r2 == 0) goto L15
            r1 = 0
            java.lang.String r1 = r0.T(r1, r1)
            r2.f44061a = r1
        L15:
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = r0.f44122y
            if (r1 == 0) goto L24
            com.apple.android.music.library2.a r5 = r9.f44287e
            Q7.e r6 = r9.f44288f
            java.util.List r3 = r9.f44285c
            java.util.List r4 = r9.f44286d
            r1.setData(r2, r3, r4, r5, r6)
        L24:
            android.os.Bundle r9 = r0.getArguments()
            if (r9 == 0) goto L82
            com.apple.android.music.library2.J$a r1 = com.apple.android.music.library2.J.f44065t
            r1.getClass()
            java.lang.String r1 = com.apple.android.music.library2.J.a.f44067b
            boolean r9 = r9.getBoolean(r1)
            r2 = 1
            if (r9 != r2) goto L82
            android.os.Bundle r9 = r0.getArguments()
            if (r9 == 0) goto L41
            r9.remove(r1)
        L41:
            boolean r9 = r0.isDownloadedMusicMode()
            if (r9 == 0) goto L82
            boolean r9 = r0 instanceof com.apple.android.music.library2.C3644b
            if (r9 != 0) goto L82
            r0.isDownloadedMusicMode()
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r9 = "intent_key_library_downloaded_music"
            r5.putBoolean(r9, r2)
            android.content.Context r9 = r0.requireContext()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            int r2 = r1.getTitleResourceId()
            java.lang.String r9 = r9.getString(r2)
            java.lang.String r2 = "intent_key_library_detail_title"
            r5.putString(r2, r9)
            java.lang.String r9 = "intent_key_library_detail_pagetype_position"
            int r1 = r1.getPosition()
            r5.putInt(r9, r1)
            O4.w r3 = E1.M.g(r0)
            r4 = 2131361905(0x7f0a0071, float:1.8343576E38)
            r8 = 12
            r6 = 0
            r7 = 0
            M9.p.p(r3, r4, r5, r6, r7, r8)
        L82:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
