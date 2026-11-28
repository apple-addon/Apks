package com.apple.android.music.library.fragments;

import com.apple.android.music.library.LibrarySortOptionsViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g0<T extends com.apple.android.music.library.LibrarySortOptionsViewModel> extends com.apple.android.music.medialibrary.BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ int f44007H = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p010a8.a f44008x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.apple.android.music.library.LibrarySortOptionsViewModel f44009y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44010a = null;

        static {
                com.apple.android.music.library.model.LibrarySections[] r0 = com.apple.android.music.library.model.LibrarySections.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.library.fragments.g0.a.f44010a = r0
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.GENRES     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.library.fragments.g0.a.f44010a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPOSERS     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.library.fragments.g0.a.f44010a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.library.fragments.g0.a.f44010a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = com.apple.android.music.library.fragments.g0.a.f44010a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = com.apple.android.music.library.fragments.g0.a.f44010a     // Catch: java.lang.NoSuchFieldError -> L49
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ALBUMS     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = com.apple.android.music.library.fragments.g0.a.f44010a     // Catch: java.lang.NoSuchFieldError -> L54
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SONGS     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                int[] r0 = com.apple.android.music.library.fragments.g0.a.f44010a     // Catch: java.lang.NoSuchFieldError -> L60
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS     // Catch: java.lang.NoSuchFieldError -> L60
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L60
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L60
            L60:
                int[] r0 = com.apple.android.music.library.fragments.g0.a.f44010a     // Catch: java.lang.NoSuchFieldError -> L6c
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS     // Catch: java.lang.NoSuchFieldError -> L6c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6c
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6c
            L6c:
                int[] r0 = com.apple.android.music.library.fragments.g0.a.f44010a     // Catch: java.lang.NoSuchFieldError -> L78
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SHOWS     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                return
        }
    }

    public g0() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean A1() {
            r4 = this;
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r4.f44009y
            com.apple.android.music.library.model.LibrarySections r0 = r0.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.GENRES
            r2 = 1
            if (r0 == r1) goto L1f
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r4.f44009y
            com.apple.android.music.library.model.LibrarySections r0 = r0.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            if (r0 == r3) goto L1f
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r4.f44009y
            com.apple.android.music.library.model.LibrarySections r0 = r0.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            if (r0 != r3) goto L28
        L1f:
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r4.f44009y
            boolean r0 = r0.isShowAlbumsListForContentType()
            if (r0 == 0) goto L28
            return r2
        L28:
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r4.f44009y
            com.apple.android.music.library.model.LibrarySections r0 = r0.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            if (r0 == r3) goto L4f
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r4.f44009y
            com.apple.android.music.library.model.LibrarySections r0 = r0.getDetailTypeSection()
            if (r0 == r1) goto L4f
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r4.f44009y
            com.apple.android.music.library.model.LibrarySections r0 = r0.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            if (r0 == r1) goto L4f
            com.apple.android.music.library.LibrarySortOptionsViewModel r4 = r4.f44009y
            com.apple.android.music.library.model.LibrarySections r4 = r4.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.SHOWS
            if (r4 == r0) goto L4f
            return r2
        L4f:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r12 = this;
            android.os.Bundle r0 = r12.getArguments()
            r1 = 0
            if (r0 == 0) goto L12
            android.os.Bundle r0 = r12.getArguments()
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 == 0) goto L12
            return r1
        L12:
            boolean r0 = r12.A1()
            if (r0 != 0) goto L1c
            r12 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r12
        L1c:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int[] r2 = com.apple.android.music.library.fragments.g0.a.f44010a
            com.apple.android.music.library.LibrarySortOptionsViewModel r3 = r12.f44009y
            com.apple.android.music.library.model.LibrarySections r3 = r3.getDetailTypeSection()
            int r3 = r3.ordinal()
            r3 = r2[r3]
            r4 = 2132019909(0x7f140ac5, float:1.9678166E38)
            r5 = 2132019905(0x7f140ac1, float:1.9678158E38)
            r6 = 2132019908(0x7f140ac4, float:1.9678164E38)
            r7 = 2132019902(0x7f140abe, float:1.9678152E38)
            r8 = 2132019904(0x7f140ac0, float:1.9678156E38)
            r9 = 2132019903(0x7f140abf, float:1.9678154E38)
            r10 = 2132019906(0x7f140ac2, float:1.967816E38)
            r11 = 2132019910(0x7f140ac6, float:1.9678168E38)
            switch(r3) {
                case 4: goto L16e;
                case 5: goto L127;
                case 6: goto L86;
                case 7: goto Lfb;
                case 8: goto Lfb;
                case 9: goto Lfb;
                case 10: goto L4c;
                default: goto L4a;
            }
        L4a:
            goto L1b4
        L4c:
            a8.a r2 = new a8.a
            Oa.d r3 = Oa.d.BY_TITLE
            int r3 = r3.getPosition()
            r2.<init>(r3, r11, r1)
            r0.add(r2)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            int r2 = r2.getPosition()
            r1.<init>(r2, r10)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_NEWEST_FIRST
            int r2 = r2.getPosition()
            r1.<init>(r2, r9)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_OLDEST_FIRST
            int r2 = r2.getPosition()
            r1.<init>(r2, r8)
            r0.add(r1)
            goto L1b4
        L86:
            com.apple.android.music.library.LibrarySortOptionsViewModel r3 = r12.f44009y
            boolean r3 = r3.isShowAlbumsListForContentType()
            if (r3 == 0) goto Lfb
            com.apple.android.music.library.LibrarySortOptionsViewModel r3 = r12.f44009y
            com.apple.android.music.library.model.LibrarySections r3 = r3.getLibrarySectionToShowAlbumSubSection()
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto Lc1
            r3 = 2
            if (r2 == r3) goto Lc1
            r3 = 3
            if (r2 == r3) goto Lc1
            a8.a r2 = new a8.a
            Oa.d r3 = Oa.d.BY_TITLE
            int r3 = r3.getPosition()
            r2.<init>(r3, r11, r1)
            r0.add(r2)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_ARTIST
            int r2 = r2.getPosition()
            r1.<init>(r2, r7)
            r0.add(r1)
            goto L1b4
        Lc1:
            a8.a r2 = new a8.a
            Oa.d r3 = Oa.d.BY_TITLE
            int r3 = r3.getPosition()
            r2.<init>(r3, r11, r1)
            r0.add(r2)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            int r2 = r2.getPosition()
            r1.<init>(r2, r10)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_NEWEST_FIRST
            int r2 = r2.getPosition()
            r1.<init>(r2, r9)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_OLDEST_FIRST
            int r2 = r2.getPosition()
            r1.<init>(r2, r8)
            r0.add(r1)
            goto L1b4
        Lfb:
            a8.a r2 = new a8.a
            Oa.d r3 = Oa.d.BY_ARTIST
            int r3 = r3.getPosition()
            r2.<init>(r3, r7, r1)
            r0.add(r2)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_TITLE
            int r2 = r2.getPosition()
            r1.<init>(r2, r11)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            int r2 = r2.getPosition()
            r1.<init>(r2, r10)
            r0.add(r1)
            goto L1b4
        L127:
            a8.a r2 = new a8.a
            Oa.d r3 = Oa.d.BY_TITLE
            int r3 = r3.getPosition()
            r2.<init>(r3, r11, r1)
            r0.add(r2)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            int r2 = r2.getPosition()
            r1.<init>(r2, r10)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_RECENTLY_PLAYED
            int r2 = r2.getPosition()
            r1.<init>(r2, r6)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_PLAYLIST_TYPE
            int r2 = r2.getPosition()
            r1.<init>(r2, r5)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_RECENTLY_UPDATED
            int r2 = r2.getPosition()
            r1.<init>(r2, r4)
            r0.add(r1)
            goto L1b4
        L16e:
            a8.a r2 = new a8.a
            Oa.d r3 = Oa.d.BY_TITLE
            int r3 = r3.getPosition()
            r2.<init>(r3, r11, r1)
            r0.add(r2)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            int r2 = r2.getPosition()
            r1.<init>(r2, r10)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_RECENTLY_PLAYED
            int r2 = r2.getPosition()
            r1.<init>(r2, r6)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_RECENTLY_UPDATED
            int r2 = r2.getPosition()
            r1.<init>(r2, r4)
            r0.add(r1)
            a8.a r1 = new a8.a
            Oa.d r2 = Oa.d.BY_PLAYLIST_TYPE
            int r2 = r2.getPosition()
            r1.<init>(r2, r5)
            r0.add(r1)
        L1b4:
            a8.a r1 = new a8.a
            r2 = -10
            r3 = 2132019901(0x7f140abd, float:1.967815E38)
            r1.<init>(r2, r3)
            r12.f44008x = r1
            r1.f28850c = r0
            r12 = 2131689492(0x7f0f0014, float:1.9008E38)
            return r12
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void invalidateOptionsMenu() {
            r1 = this;
            com.apple.android.music.common.ActivityViewModel r1 = r1.f45372a
            r0 = 22
            r1.notifyEvent(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            ic.a r4 = new ic.a
            androidx.fragment.app.t r0 = r3.getActivity()
            r4.<init>(r0)
            androidx.lifecycle.f0 r0 = r3.getViewModelStore()
            s3.a r1 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r1, r2)
            u3.d r2 = new u3.d
            r2.<init>(r0, r4, r1)
            java.lang.Class r4 = r3.w1()
            vi.d r4 = p287ni.a.k(r4)
            java.lang.String r0 = r4.h()
            if (r0 == 0) goto L40
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.b0 r4 = r2.a(r0, r4)
            com.apple.android.music.library.LibrarySortOptionsViewModel r4 = (com.apple.android.music.library.LibrarySortOptionsViewModel) r4
            r3.f44009y = r4
            return
        L40:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroy() {
            r1 = this;
            r0 = 0
            r1.f44009y = r0
            r1.f44008x = r0
            super.onDestroy()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public boolean onOptionsItemSelected(android.view.MenuItem r8) {
            r7 = this;
            int r0 = r8.getItemId()
            r1 = 1
            r2 = 0
            switch(r0) {
                case 22: goto L162;
                case 16908332: goto L12b;
                case 2131361921: goto L22;
                case 2131363532: goto L1d;
                case 2131363698: goto L13;
                default: goto L9;
            }
        L9:
            int r0 = r8.getItemId()
            boolean r2 = r7.y1(r0)
            goto L162
        L13:
            android.content.Context r8 = r7.getContext()
            int r0 = r7.numOfFragmentsToPop
            r7.popFragmentsInAddToPlaylist(r8, r0)
            return r1
        L1d:
            r7.setIsShowLibrarySectionEditMode(r1)
            goto L162
        L22:
            androidx.fragment.app.t r0 = r7.getActivity()
            r3 = 2131361921(0x7f0a0081, float:1.8343608E38)
            android.view.View r0 = r0.findViewById(r3)
            if (r0 != 0) goto L33
            android.view.View r0 = r8.getActionView()
        L33:
            com.apple.android.music.library.LibrarySortOptionsViewModel r8 = r7.f44009y
            int r8 = r8.getSortOrderPosition()
            r3 = -1
            if (r8 == r3) goto L61
            a8.a r3 = r7.f44008x
            if (r3 == 0) goto L61
            java.util.ArrayList r3 = r3.f28850c
            r4 = r2
        L43:
            int r5 = r3.size()
            if (r4 >= r5) goto L61
            java.lang.Object r5 = r3.get(r4)
            a8.a r5 = (p010a8.a) r5
            int r5 = r5.f28852e
            if (r5 != r8) goto L55
            r5 = r1
            goto L56
        L55:
            r5 = r2
        L56:
            java.lang.Object r6 = r3.get(r4)
            a8.a r6 = (p010a8.a) r6
            r6.f28848a = r5
            int r4 = r4 + 1
            goto L43
        L61:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            a8.a r3 = new a8.a
            r4 = 2132019512(0x7f140938, float:1.967736E38)
            java.lang.String r4 = r7.getString(r4)
            r5 = 3
            r3.<init>(r5, r4)
            r8.add(r3)
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r3 = r3.a()
            boolean r3 = r3.isLoggedIn()
            if (r3 == 0) goto La8
            boolean r3 = r7.isDownloadedMusicMode()
            if (r3 != 0) goto La8
            com.apple.android.music.library.LibrarySortOptionsViewModel r3 = r7.f44009y
            int r3 = r3.getSectionToDetail()
            if (r3 != 0) goto La8
            boolean r3 = r7.isTablet()
            if (r3 == 0) goto La8
            a8.a r3 = new a8.a
            r4 = 2132018590(0x7f14059e, float:1.967549E38)
            java.lang.String r4 = r7.getString(r4)
            r5 = 5
            r3.<init>(r5, r4)
            r8.add(r3)
        La8:
            boolean r3 = A.b.g()
            if (r3 == 0) goto L102
            com.apple.android.music.library.LibrarySortOptionsViewModel r3 = r7.f44009y
            boolean r3 = r3.shouldShowFavoriteMenuItemFiltersForLibrarySection()
            if (r3 == 0) goto L102
            com.apple.android.music.library.LibrarySortOptionsViewModel r3 = r7.f44009y
            boolean r3 = r3.isOnlyFavoriteFilterActive()
            com.apple.android.music.library.LibrarySortOptionsViewModel r4 = r7.f44009y
            java.lang.Integer r4 = r4.getAllItemsMenuItemTitle()
            a8.a r5 = new a8.a
            if (r4 == 0) goto Lcf
            int r4 = r4.intValue()
            java.lang.String r4 = r7.getString(r4)
            goto Ld0
        Lcf:
            r4 = 0
        Ld0:
            r6 = 100
            r5.<init>(r6, r4)
            r5.f28854g = r1
            r5.f28853f = r1
            r4 = r3 ^ 1
            r5.f28848a = r4
            com.apple.android.music.library.LibrarySortOptionsViewModel r4 = r7.f44009y
            int r4 = r4.getAllItemsMenuItemIcon()
            r5.f28851d = r4
            r8.add(r5)
            a8.a r4 = new a8.a
            r5 = 2132018674(0x7f1405f2, float:1.9675661E38)
            java.lang.String r5 = r7.getString(r5)
            r6 = 101(0x65, float:1.42E-43)
            r4.<init>(r6, r5)
            r4.f28853f = r1
            r4.f28848a = r3
            r3 = 2131232372(0x7f080674, float:1.8080851E38)
            r4.f28851d = r3
            r8.add(r4)
        L102:
            a8.a r3 = r7.f44008x
            if (r3 == 0) goto L11e
            java.util.ArrayList r3 = r3.f28850c
            java.util.Iterator r3 = r3.iterator()
        L10c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L11e
            java.lang.Object r4 = r3.next()
            a8.a r4 = (p010a8.a) r4
            r4.f28853f = r1
            r8.add(r4)
            goto L10c
        L11e:
            android.content.Context r1 = r7.getContext()
            com.apple.android.music.library.fragments.f0 r3 = new com.apple.android.music.library.fragments.f0
            r3.<init>(r7)
            p010a8.b.a(r1, r0, r8, r3)
            return r2
        L12b:
            androidx.fragment.app.o r0 = r7.getParentFragment()
            boolean r3 = r0 instanceof com.apple.android.music.library.fragments.LibraryFragment
            if (r3 == 0) goto L159
            com.apple.android.music.library.fragments.LibraryFragment r0 = (com.apple.android.music.library.fragments.LibraryFragment) r0
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = r0.f43863j0
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 != r3) goto L154
            androidx.fragment.app.t r7 = r7.getActivity()
            if (r7 == 0) goto L153
            androidx.fragment.app.H r8 = r7.M()
            boolean r8 = r8.Q()
            if (r8 == 0) goto L150
            return r2
        L150:
            r7.onBackPressed()
        L153:
            return r1
        L154:
            boolean r7 = super.onOptionsItemSelected(r8)
            return r7
        L159:
            boolean r0 = r0 instanceof com.apple.android.music.library.fragments.LibraryDetailsFragment
            if (r0 == 0) goto L162
            boolean r7 = super.onOptionsItemSelected(r8)
            return r7
        L162:
            if (r2 == 0) goto L174
            androidx.fragment.app.t r0 = r7.getActivity()
            if (r0 == 0) goto L171
            androidx.fragment.app.t r0 = r7.getActivity()
            r0.invalidateOptionsMenu()
        L171:
            r7.x1()
        L174:
            boolean r7 = super.onOptionsItemSelected(r8)
            return r7
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onPrepareOptionsMenu(android.view.Menu r9) {
            r8 = this;
            r0 = 2131363899(0x7f0a083b, float:1.834762E38)
            android.view.MenuItem r1 = r9.findItem(r0)
            com.apple.android.music.library.LibrarySortOptionsViewModel r2 = r8.f44009y
            com.apple.android.music.library.model.LibrarySections r2 = r2.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            r4 = 1
            r5 = 0
            if (r2 != r3) goto L34
            if (r1 == 0) goto L34
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            Qb.a r3 = Qb.a.f15781a
            r3.getClass()
            boolean r3 = Qb.a.h()
            if (r3 == 0) goto L30
            if (r2 == 0) goto L30
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.isReady()
            if (r2 == 0) goto L30
            r2 = r4
            goto L31
        L30:
            r2 = r5
        L31:
            r1.setVisible(r2)
        L34:
            com.apple.android.music.library.LibrarySortOptionsViewModel r1 = r8.f44009y
            int r1 = r1.getSortOrderPosition()
            r2 = -1
            if (r1 == r2) goto L66
            r2 = 22
            android.view.MenuItem r3 = r9.findItem(r2)
            if (r3 == 0) goto L66
            android.view.MenuItem r2 = r9.findItem(r2)
            android.view.SubMenu r2 = r2.getSubMenu()
            if (r2 == 0) goto L66
            r3 = r5
        L50:
            int r6 = r2.size()
            if (r3 >= r6) goto L66
            android.view.MenuItem r6 = r2.getItem(r3)
            int r7 = r6.getItemId()
            if (r7 != r1) goto L63
            r6.setChecked(r4)
        L63:
            int r3 = r3 + 1
            goto L50
        L66:
            r1 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            android.view.MenuItem r1 = r9.findItem(r1)
            boolean r2 = A.b.g()
            if (r2 == 0) goto L8d
            boolean r2 = r8.isDownloadedMusicMode()
            if (r2 != 0) goto L8d
            com.apple.android.music.library.LibrarySortOptionsViewModel r2 = r8.f44009y
            int r2 = r2.getSectionToDetail()
            if (r2 != 0) goto L8d
            boolean r2 = r8.isTablet()
            if (r2 == 0) goto L8d
            if (r1 == 0) goto L92
            r1.setVisible(r4)
            goto L92
        L8d:
            if (r1 == 0) goto L92
            r1.setVisible(r5)
        L92:
            com.apple.android.music.library.LibrarySortOptionsViewModel r1 = r8.f44009y
            com.apple.android.music.library.model.LibrarySections r1 = r1.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            r3 = 2131099777(0x7f060081, float:1.7811917E38)
            if (r1 != r2) goto Lbb
            android.view.MenuItem r0 = r9.findItem(r0)
            if (r0 == 0) goto Lbb
            android.graphics.drawable.Drawable r0 = r0.getIcon()
            if (r0 == 0) goto Lbb
            r0.mutate()
            android.content.Context r1 = r8.requireContext()
            int r1 = r1.getColor(r3)
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r0.setColorFilter(r1, r2)
        Lbb:
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r8.f44009y
            boolean r0 = r0.shouldShowFavoriteMenuItemFiltersForLibrarySection()
            if (r0 == 0) goto Lfd
            r0 = 2131361921(0x7f0a0081, float:1.8343608E38)
            android.view.MenuItem r9 = r9.findItem(r0)
            if (r9 == 0) goto Lfd
            android.content.Context r0 = r8.requireContext()
            com.apple.android.music.library.LibrarySortOptionsViewModel r1 = r8.f44009y
            int r1 = r1.resourceForFavoriteFilterStatus()
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            r0.mutate()
            android.content.Context r8 = r8.requireContext()
            int r8 = r8.getColor(r3)
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r0.setColorFilter(r8, r1)
            android.view.View r8 = r9.getActionView()
            if (r8 == 0) goto Lfa
            boolean r9 = r8 instanceof android.widget.ImageView
            if (r9 == 0) goto Lfd
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r8.setImageDrawable(r0)
            return
        Lfa:
            r9.setIcon(r0)
        Lfd:
            return
    }

    public abstract java.lang.Class<T> w1();

    public void x1() {
            r0 = this;
            return
    }

    public final boolean y1(int r3) {
            r2 = this;
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r2.f44009y
            int r0 = r0.getSortOrderPosition()
            r1 = -1
            if (r0 != r1) goto La
            goto L69
        La:
            if (r3 == r0) goto L69
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r2.f44009y
            boolean r0 = r0.isShowAlbumsListForContentType()
            java.lang.String r1 = "section"
            if (r0 == 0) goto L3f
            com.apple.android.music.library.LibrarySortOptionsViewModel r2 = r2.f44009y
            com.apple.android.music.library.model.LibrarySections r2 = r2.getLibrarySectionToShowAlbumSubSection()
            ja.Y r0 = p202ja.Y.f60604a
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.library.model.LibrarySections, java.lang.Integer> r1 = p202ja.Y.f60598J
            r1.put(r2, r0)
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            O2.e$a r2 = p202ja.Y.z(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.h(r2, r3)
            goto L67
        L3f:
            com.apple.android.music.library.LibrarySortOptionsViewModel r2 = r2.f44009y
            com.apple.android.music.library.model.LibrarySections r2 = r2.getDetailTypeSection()
            ja.Y r0 = p202ja.Y.f60604a
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.library.model.LibrarySections, java.lang.Integer> r1 = p202ja.Y.f60598J
            r1.put(r2, r0)
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            O2.e$a r2 = p202ja.Y.z(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.h(r2, r3)
        L67:
            r2 = 1
            return r2
        L69:
            r2 = 0
            return r2
    }

    public void z1(int r4) {
            r3 = this;
            r0 = 101(0x65, float:1.42E-43)
            if (r4 != r0) goto L6
            r4 = 1
            goto L7
        L6:
            r4 = 0
        L7:
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r3.f44009y
            boolean r0 = r0.isTopLibrarySection()
            java.lang.String r1 = "section"
            if (r0 == 0) goto L3a
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r3.f44009y
            com.apple.android.music.library.model.LibrarySections r0 = r0.getDetailTypeSection()
            ja.Y r2 = p202ja.Y.f60604a
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.library.model.LibrarySections, java.lang.Boolean> r2 = p202ja.Y.f60599K
            r2.put(r0, r1)
            ja.Y r1 = p202ja.Y.f60604a
            r1.getClass()
            ja.E0 r1 = p202ja.Y.j()
            O2.e$a r0 = p202ja.Y.b(r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r1.h(r0, r4)
            goto L62
        L3a:
            com.apple.android.music.library.LibrarySortOptionsViewModel r0 = r3.f44009y
            com.apple.android.music.library.model.LibrarySections r0 = r0.getLibrarySectionToShowAlbumSubSection()
            ja.Y r2 = p202ja.Y.f60604a
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.library.model.LibrarySections, java.lang.Boolean> r2 = p202ja.Y.f60600L
            r2.put(r0, r1)
            ja.Y r1 = p202ja.Y.f60604a
            r1.getClass()
            ja.E0 r1 = p202ja.Y.j()
            O2.e$a r0 = p202ja.Y.c(r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r1.h(r0, r4)
        L62:
            androidx.fragment.app.t r4 = r3.getActivity()
            if (r4 == 0) goto L6f
            androidx.fragment.app.t r4 = r3.getActivity()
            r4.invalidateOptionsMenu()
        L6f:
            r3.x1()
            return
    }
}
