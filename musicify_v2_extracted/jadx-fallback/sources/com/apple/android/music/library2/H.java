package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H extends A5.b {
    public java.util.List<? extends com.apple.android.music.library.model.LibrarySections> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44059m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44060n;

    public H(com.apple.android.music.library2.LibraryTabbedContentFragment r5, java.util.List r6) {
            r4 = this;
            r4.<init>(r5)
            r4.l = r6
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r0 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r0 = r6.b(r0)
            com.apple.android.music.common.actionsheet.lyrics.i r1 = new com.apple.android.music.common.actionsheet.lyrics.i
            r2 = 1
            r1.<init>(r5, r2)
            com.apple.android.music.common.actionsheet.lyrics.j r2 = new com.apple.android.music.common.actionsheet.lyrics.j
            r3 = 1
            r2.<init>(r5, r3)
            com.apple.android.music.library2.E r3 = new com.apple.android.music.library2.E
            r3.<init>(r5)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r1, r2, r3)
            r4.f44059m = r0
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r0 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r6 = r6.b(r0)
            com.apple.android.music.library2.F r0 = new com.apple.android.music.library2.F
            r0.<init>(r5)
            com.apple.android.music.common.o0 r1 = new com.apple.android.music.common.o0
            r2 = 1
            r1.<init>(r5, r2)
            com.apple.android.music.library2.G r2 = new com.apple.android.music.library2.G
            r2.<init>(r5)
            androidx.lifecycle.d0 r5 = androidx.fragment.app.a0.a(r5, r6, r0, r1, r2)
            r4.f44060n = r5
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r0 = r0.l
            int r0 = r0.size()
            return r0
    }

    @Override // A5.b, androidx.recyclerview.widget.RecyclerView.f
    public final long e(int r1) {
            r0 = this;
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r0 = r0.l
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.library.model.LibrarySections r0 = (com.apple.android.music.library.model.LibrarySections) r0
            java.lang.String r0 = r0.name()
            int r0 = r0.hashCode()
            long r0 = (long) r0
            return r0
    }

    @Override // A5.b
    public final boolean x(long r3) {
            r2 = this;
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r2 = r2.l
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L12
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            goto L31
        L12:
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r2.next()
            com.apple.android.music.library.model.LibrarySections r0 = (com.apple.android.music.library.model.LibrarySections) r0
            java.lang.String r0 = r0.name()
            int r0 = r0.hashCode()
            long r0 = (long) r0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L16
            r2 = 1
            return r2
        L31:
            r2 = 0
            return r2
    }

    @Override // A5.b
    public final androidx.fragment.app.ComponentCallbacksC2867o y(int r7) {
            r6 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            androidx.lifecycle.d0 r1 = r6.f44059m
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.library2.LibraryViewModel r1 = (com.apple.android.music.library2.LibraryViewModel) r1
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            java.lang.String r3 = "intent_key_library_add_music"
            r4 = 1
            if (r1 == r2) goto L1c
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r1 != r2) goto L1f
        L1c:
            r0.putBoolean(r3, r4)
        L1f:
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            java.lang.String r5 = "intent_key_library_downloaded_music"
            if (r1 == r2) goto L2f
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r1 != r2) goto L2a
            goto L2f
        L2a:
            r1 = 0
            r0.putBoolean(r5, r1)
            goto L32
        L2f:
            r0.putBoolean(r5, r4)
        L32:
            androidx.lifecycle.d0 r1 = r6.f44060n
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.ActivityViewModel r1 = (com.apple.android.music.common.ActivityViewModel) r1
            r2 = 32
            java.lang.Class<J9.a> r5 = J9.a.class
            java.lang.Object r1 = r1.getAttributeValue(r2, r5)
            J9.a r1 = (J9.a) r1
            if (r1 == 0) goto L52
            r0.putBoolean(r3, r4)
            int r1 = r1.numOfItems()
            java.lang.String r2 = "intent_key_playlist_track_count"
            r0.putInt(r2, r1)
        L52:
            java.lang.String r1 = "num"
            r0.putInt(r1, r7)
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r1 = r6.l
            java.lang.Object r7 = r1.get(r7)
            com.apple.android.music.library.model.LibrarySections r7 = (com.apple.android.music.library.model.LibrarySections) r7
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r6 = r6.l
            java.util.Objects.toString(r7)
            java.util.Objects.toString(r6)
            com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.RECENTLY_ADDED
            if (r7 != r6) goto L74
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment r6 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment
            r6.<init>()
            r6.setArguments(r0)
            return r6
        L74:
            com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.PINS
            if (r7 != r6) goto L81
            com.apple.android.music.library.fragments.LibraryPinsFragment r6 = new com.apple.android.music.library.fragments.LibraryPinsFragment
            r6.<init>()
            r6.setArguments(r0)
            return r6
        L81:
            int r6 = r7.getPosition()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            int r7 = r7.getTitleResourceId()
            java.lang.String r7 = r1.getString(r7)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r7, r1)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toUpperCase(r1)
            java.lang.String r1 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r7, r1)
            java.lang.String r1 = "intent_key_library_detail_title"
            r0.putString(r1, r7)
            java.lang.String r7 = "intent_key_library_detail_pagetype_position"
            r0.putInt(r7, r6)
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.SHOWS
            int r7 = r7.getPosition()
            if (r6 != r7) goto Lbe
            com.apple.android.music.library.fragments.Y r6 = new com.apple.android.music.library.fragments.Y
            r6.<init>()
            r6.setArguments(r0)
            return r6
        Lbe:
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r6 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment
            r6.<init>()
            r6.setArguments(r0)
            return r6
    }
}
