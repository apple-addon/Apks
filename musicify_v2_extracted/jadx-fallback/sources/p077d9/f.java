package p077d9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends androidx.fragment.app.P {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.apple.android.music.common.w0 f56679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.common.fragment.C3464a f56680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.library.model.LibraryState f56681k;
    public J9.a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f56682m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public android.util.SparseArray<androidx.fragment.app.ComponentCallbacksC2867o> f56683n;

    @Override // p491y5.a
    public final void a(int r5, java.lang.Object r6) {
            r4 = this;
            android.util.SparseArray<androidx.fragment.app.o> r0 = r4.f56683n
            r0.remove(r5)
            androidx.fragment.app.o r6 = (androidx.fragment.app.ComponentCallbacksC2867o) r6
            androidx.fragment.app.a r0 = r4.f30970d
            androidx.fragment.app.G r1 = r4.f30969c
            if (r0 != 0) goto L17
            r1.getClass()
            androidx.fragment.app.a r0 = new androidx.fragment.app.a
            r0.<init>(r1)
            r4.f30970d = r0
        L17:
            java.util.ArrayList<androidx.fragment.app.o$n> r0 = r4.f30971e
            int r2 = r0.size()
            r3 = 0
            if (r2 > r5) goto L24
            r0.add(r3)
            goto L17
        L24:
            boolean r2 = r6.isAdded()
            if (r2 == 0) goto L2f
            androidx.fragment.app.o$n r1 = r1.d0(r6)
            goto L30
        L2f:
            r1 = r3
        L30:
            r0.set(r5, r1)
            java.util.ArrayList<androidx.fragment.app.o> r0 = r4.f30972f
            r0.set(r5, r3)
            androidx.fragment.app.a r5 = r4.f30970d
            r5.m(r6)
            androidx.fragment.app.o r5 = r4.f30973g
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L47
            r4.f30973g = r3
        L47:
            return
    }

    @Override // p491y5.a
    public final int c() {
            r1 = this;
            com.apple.android.music.common.w0 r0 = r1.f56679i
            if (r0 == 0) goto L11
            int r0 = r0.getItemCount()
            if (r0 <= 0) goto L11
            com.apple.android.music.common.w0 r1 = r1.f56679i
            int r1 = r1.getItemCount()
            return r1
        L11:
            r1 = 0
            return r1
    }

    @Override // p491y5.a
    public final int d(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.library.fragments.LibraryDetailsPageFragment
            r1 = -1
            if (r0 == 0) goto L14
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r7 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r7
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r7.f43810e0
            java.lang.String r0 = r0.getPageTitle()
            com.apple.android.music.library.LibraryDetailsViewModel r7 = r7.f43810e0
            int r7 = r7.getAdapterPosition()
            goto L27
        L14:
            boolean r0 = r7 instanceof com.apple.android.music.library.fragments.Y
            if (r0 == 0) goto L1f
            com.apple.android.music.library.fragments.Y r7 = (com.apple.android.music.library.fragments.Y) r7
            java.lang.String r0 = r7.f43976x
            int r7 = r7.f43977y
            goto L27
        L1f:
            boolean r7 = r7 instanceof com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment
            if (r7 == 0) goto L24
            return r1
        L24:
            java.lang.String r0 = ""
            r7 = r1
        L27:
            com.apple.android.music.common.w0 r2 = r6.f56679i
            int r2 = r2.getItemCount()
            r3 = 0
        L2e:
            if (r3 >= r2) goto L4a
            com.apple.android.music.common.w0 r4 = r6.f56679i
            com.apple.android.music.model.CollectionItemView r4 = r4.getItemAtIndex(r3)
            boolean r5 = r4 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r5 == 0) goto L47
            java.lang.String r4 = r4.getTitle()
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L47
            if (r3 != r7) goto L47
            return r1
        L47:
            int r3 = r3 + 1
            goto L2e
        L4a:
            r6 = -2
            return r6
    }

    @Override // p491y5.a
    public final java.lang.String e(int r1) {
            r0 = this;
            com.apple.android.music.common.w0 r0 = r0.f56679i
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            java.lang.String r0 = r0.getTitle()
            return r0
    }

    @Override // p491y5.a
    public final androidx.fragment.app.ComponentCallbacksC2867o f(androidx.viewpager.widget.ViewPager r9, int r10) {
            r8 = this;
            java.util.ArrayList<androidx.fragment.app.o> r0 = r8.f30972f
            int r1 = r0.size()
            r2 = 0
            r3 = 1
            java.lang.String r4 = "intent_key_library_downloaded_music"
            if (r1 <= r10) goto L16
            java.lang.Object r1 = r0.get(r10)
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            if (r1 == 0) goto L16
            goto Lcd
        L16:
            androidx.fragment.app.a r1 = r8.f30970d
            if (r1 != 0) goto L26
            androidx.fragment.app.G r1 = r8.f30969c
            r1.getClass()
            androidx.fragment.app.a r5 = new androidx.fragment.app.a
            r5.<init>(r1)
            r8.f30970d = r5
        L26:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            com.apple.android.music.library.model.LibraryState r5 = r8.f56681k
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            java.lang.String r7 = "intent_key_library_add_music"
            if (r5 == r6) goto L37
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r5 != r6) goto L3a
        L37:
            r1.putBoolean(r7, r3)
        L3a:
            com.apple.android.music.library.model.LibraryState r5 = r8.f56681k
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r5 == r6) goto L49
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r5 != r6) goto L45
            goto L49
        L45:
            r1.putBoolean(r4, r2)
            goto L4c
        L49:
            r1.putBoolean(r4, r3)
        L4c:
            J9.a r5 = r8.l
            if (r5 == 0) goto L5a
            r1.putBoolean(r7, r3)
            java.lang.String r5 = "intent_key_playlist_track_count"
            int r6 = r8.f56682m
            r1.putInt(r5, r6)
        L5a:
            java.lang.String r5 = "num"
            r1.putInt(r5, r10)
            if (r10 != 0) goto L6b
            com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment r5 = new com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment
            r5.<init>()
            r5.setArguments(r1)
        L69:
            r1 = r5
            goto L9d
        L6b:
            com.apple.android.music.common.w0 r5 = r8.f56679i
            com.apple.android.music.model.CollectionItemView r5 = r5.getItemAtIndex(r10)
            int r6 = r5.getPosition()
            java.lang.String r7 = "intent_key_library_detail_title"
            java.lang.String r5 = r5.getTitle()
            r1.putString(r7, r5)
            java.lang.String r5 = "intent_key_library_detail_pagetype_position"
            r1.putInt(r5, r6)
            com.apple.android.music.library.model.LibrarySections r5 = com.apple.android.music.library.model.LibrarySections.SHOWS
            int r5 = r5.getPosition()
            if (r6 != r5) goto L94
            com.apple.android.music.library.fragments.Y r5 = new com.apple.android.music.library.fragments.Y
            r5.<init>()
            r5.setArguments(r1)
            goto L69
        L94:
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r5 = new com.apple.android.music.library.fragments.LibraryDetailsPageFragment
            r5.<init>()
            r5.setArguments(r1)
            goto L69
        L9d:
            java.util.ArrayList<androidx.fragment.app.o$n> r5 = r8.f30971e
            int r6 = r5.size()
            if (r6 <= r10) goto Lb0
            java.lang.Object r5 = r5.get(r10)
            androidx.fragment.app.o$n r5 = (androidx.fragment.app.ComponentCallbacksC2867o.n) r5
            if (r5 == 0) goto Lb0
            r1.setInitialSavedState(r5)
        Lb0:
            int r5 = r0.size()
            r6 = 0
            if (r5 > r10) goto Lbb
            r0.add(r6)
            goto Lb0
        Lbb:
            r1.setMenuVisibility(r2)
            r1.setUserVisibleHint(r2)
            r0.set(r10, r1)
            androidx.fragment.app.a r0 = r8.f30970d
            int r9 = r9.getId()
            r0.d(r9, r1, r6, r3)
        Lcd:
            android.util.SparseArray<androidx.fragment.app.o> r9 = r8.f56683n
            r9.put(r10, r1)
            android.os.Bundle r9 = r1.getArguments()
            com.apple.android.music.library.model.LibraryState r8 = r8.f56681k
            com.apple.android.music.library.model.LibraryState r10 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r8 == r10) goto Le5
            com.apple.android.music.library.model.LibraryState r10 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r8 != r10) goto Le1
            goto Le5
        Le1:
            r9.putBoolean(r4, r2)
            return r1
        Le5:
            r9.putBoolean(r4, r3)
            return r1
    }

    @Override // p491y5.a
    public final void j(java.lang.Object r4) {
            r3 = this;
            r0 = r4
            androidx.fragment.app.o r0 = (androidx.fragment.app.ComponentCallbacksC2867o) r0
            androidx.fragment.app.o r1 = r3.f30973g
            if (r0 == r1) goto L1b
            if (r1 == 0) goto L12
            r2 = 0
            r1.setMenuVisibility(r2)
            androidx.fragment.app.o r1 = r3.f30973g
            r1.setUserVisibleHint(r2)
        L12:
            r1 = 1
            r0.setMenuVisibility(r1)
            r0.setUserVisibleHint(r1)
            r3.f30973g = r0
        L1b:
            boolean r0 = r4 instanceof com.apple.android.music.common.fragment.C3464a
            if (r0 == 0) goto L24
            com.apple.android.music.common.fragment.a r4 = (com.apple.android.music.common.fragment.C3464a) r4
            r3.f56680j = r4
            return
        L24:
            r4 = 0
            r3.f56680j = r4
            return
    }

    public final void l(com.apple.android.music.library.model.LibraryState r6) {
            r5 = this;
            r5.f56681k = r6
            r6 = 0
            r0 = r6
        L4:
            int r1 = r5.c()
            if (r0 >= r1) goto L31
            android.util.SparseArray<androidx.fragment.app.o> r1 = r5.f56683n
            java.lang.Object r1 = r1.get(r0)
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            if (r1 == 0) goto L2e
            android.os.Bundle r2 = r1.getArguments()
            com.apple.android.music.library.model.LibraryState r3 = r5.f56681k
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r3 == r4) goto L25
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r3 != r4) goto L23
            goto L25
        L23:
            r3 = r6
            goto L26
        L25:
            r3 = 1
        L26:
            java.lang.String r4 = "intent_key_library_downloaded_music"
            r2.putBoolean(r4, r3)
            r1.setArguments(r2)
        L2e:
            int r0 = r0 + 1
            goto L4
        L31:
            return
    }
}
