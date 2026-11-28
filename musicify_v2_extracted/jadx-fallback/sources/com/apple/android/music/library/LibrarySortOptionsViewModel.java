package com.apple.android.music.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibrarySortOptionsViewModel extends com.apple.android.music.common.BaseViewModel {
    private static final java.lang.String TAG = "LibrarySortOptionsViewModel";
    protected com.apple.android.music.library.model.LibrarySections detailTypeSection;
    protected J6.f editSession;
    protected boolean isShowAlbumsListForContentType;
    protected com.apple.android.music.library.model.LibrarySections librarySectionToShowAlbumSubSection;
    private java.lang.String metricPageId;
    protected int sectionToDetail;
    protected long subsessionId;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43742a = null;

        static {
                com.apple.android.music.library.model.LibrarySections[] r0 = com.apple.android.music.library.model.LibrarySections.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a = r0
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ALBUMS     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SONGS     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a     // Catch: java.lang.NoSuchFieldError -> L49
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a     // Catch: java.lang.NoSuchFieldError -> L54
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a     // Catch: java.lang.NoSuchFieldError -> L60
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.GENRES     // Catch: java.lang.NoSuchFieldError -> L60
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L60
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L60
            L60:
                int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a     // Catch: java.lang.NoSuchFieldError -> L6c
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPOSERS     // Catch: java.lang.NoSuchFieldError -> L6c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6c
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6c
            L6c:
                int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a     // Catch: java.lang.NoSuchFieldError -> L78
                com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SHOWS     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                return
        }
    }

    public LibrarySortOptionsViewModel() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.subsessionId = r0
            r0 = 0
            r2.librarySectionToShowAlbumSubSection = r0
            return
    }

    public LibrarySortOptionsViewModel(com.apple.android.music.viewmodel.a r1, com.apple.android.music.viewmodel.a r2, com.apple.android.music.library2.LibraryViewModel r3, com.apple.android.music.viewmodel.c r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            r1 = -1
            r0.subsessionId = r1
            r1 = 0
            r0.librarySectionToShowAlbumSubSection = r1
            return
    }

    public int getAllItemsMenuItemIcon() {
            r2 = this;
            int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a
            com.apple.android.music.library.model.LibrarySections r1 = r2.getDetailTypeSection()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L30;
                case 2: goto L2c;
                case 3: goto L28;
                case 4: goto L24;
                case 5: goto L20;
                case 6: goto L1c;
                case 7: goto L18;
                default: goto Lf;
            }
        Lf:
            com.apple.android.music.library.model.LibrarySections r2 = r2.getDetailTypeSection()
            java.util.Objects.toString(r2)
            r2 = 0
            return r2
        L18:
            r2 = 2131232375(0x7f080677, float:1.8080857E38)
            return r2
        L1c:
            r2 = 2131232377(0x7f080679, float:1.8080862E38)
            return r2
        L20:
            r2 = 2131232376(0x7f080678, float:1.808086E38)
            return r2
        L24:
            r2 = 2131232379(0x7f08067b, float:1.8080866E38)
            return r2
        L28:
            r2 = 2131232373(0x7f080675, float:1.8080853E38)
            return r2
        L2c:
            r2 = 2131232374(0x7f080676, float:1.8080855E38)
            return r2
        L30:
            r2 = 2131232378(0x7f08067a, float:1.8080864E38)
            return r2
    }

    public java.lang.Integer getAllItemsMenuItemTitle() {
            r3 = this;
            boolean r0 = r3.isTopLibrarySection()
            r1 = 2132018667(0x7f1405eb, float:1.9675647E38)
            if (r0 != 0) goto Le
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            return r3
        Le:
            int[] r0 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a
            com.apple.android.music.library.model.LibrarySections r2 = r3.getDetailTypeSection()
            int r2 = r2.ordinal()
            r0 = r0[r2]
            switch(r0) {
                case 1: goto L3a;
                case 2: goto L36;
                case 3: goto L3d;
                case 4: goto L32;
                case 5: goto L2e;
                case 6: goto L2a;
                case 7: goto L26;
                default: goto L1d;
            }
        L1d:
            com.apple.android.music.library.model.LibrarySections r3 = r3.getDetailTypeSection()
            java.util.Objects.toString(r3)
            r1 = 0
            goto L3d
        L26:
            r1 = 2132018669(0x7f1405ed, float:1.9675651E38)
            goto L3d
        L2a:
            r1 = 2132018671(0x7f1405ef, float:1.9675655E38)
            goto L3d
        L2e:
            r1 = 2132018670(0x7f1405ee, float:1.9675653E38)
            goto L3d
        L32:
            r1 = 2132018672(0x7f1405f0, float:1.9675657E38)
            goto L3d
        L36:
            r1 = 2132018668(0x7f1405ec, float:1.967565E38)
            goto L3d
        L3a:
            r1 = 2132017551(0x7f14018f, float:1.9673384E38)
        L3d:
            if (r1 != 0) goto L41
            r3 = 0
            return r3
        L41:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            return r3
    }

    public java.util.List<Oa.d> getAvailableSortOptions() {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r2.isShowAlbumsListForContentType()
            if (r1 == 0) goto L52
            int[] r1 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a
            com.apple.android.music.library.model.LibrarySections r2 = r2.getLibrarySectionToShowAlbumSubSection()
            int r2 = r2.ordinal()
            r2 = r1[r2]
            r1 = 2
            if (r2 == r1) goto L3d
            r1 = 8
            if (r2 == r1) goto L23
            r1 = 9
            if (r2 == r1) goto L3d
            goto L74
        L23:
            Oa.d r2 = Oa.d.BY_TITLE
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_ARTIST
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_NEWEST_FIRST
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_OLDEST_FIRST
            r0.add(r2)
            return r0
        L3d:
            Oa.d r2 = Oa.d.BY_TITLE
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_NEWEST_FIRST
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_OLDEST_FIRST
            r0.add(r2)
            return r0
        L52:
            int[] r1 = com.apple.android.music.library.LibrarySortOptionsViewModel.a.f43742a
            com.apple.android.music.library.model.LibrarySections r2 = r2.getDetailTypeSection()
            int r2 = r2.ordinal()
            r2 = r1[r2]
            r1 = 1
            if (r2 == r1) goto Lb4
            r1 = 10
            if (r2 == r1) goto L9f
            r1 = 3
            if (r2 == r1) goto L85
            r1 = 4
            if (r2 == r1) goto L75
            r1 = 5
            if (r2 == r1) goto Lb4
            r1 = 6
            if (r2 == r1) goto L75
            r1 = 7
            if (r2 == r1) goto L85
        L74:
            return r0
        L75:
            Oa.d r2 = Oa.d.BY_TITLE
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_ARTIST
            r0.add(r2)
            return r0
        L85:
            Oa.d r2 = Oa.d.BY_TITLE
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_ARTIST
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_NEWEST_FIRST
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_OLDEST_FIRST
            r0.add(r2)
            return r0
        L9f:
            Oa.d r2 = Oa.d.BY_TITLE
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_NEWEST_FIRST
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_OLDEST_FIRST
            r0.add(r2)
            return r0
        Lb4:
            Oa.d r2 = Oa.d.BY_TITLE
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_RECENTLY_ADDED
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_RECENTLY_PLAYED
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_RECENTLY_UPDATED
            r0.add(r2)
            Oa.d r2 = Oa.d.BY_PLAYLIST_TYPE
            r0.add(r2)
            return r0
    }

    public com.apple.android.music.library.model.LibrarySections getDetailTypeSection() {
            r0 = this;
            com.apple.android.music.library.model.LibrarySections r0 = r0.detailTypeSection
            return r0
    }

    public J6.f getEditSession() {
            r0 = this;
            J6.f r0 = r0.editSession
            return r0
    }

    public com.apple.android.music.library.model.LibrarySections getLibrarySectionToShowAlbumSubSection() {
            r0 = this;
            com.apple.android.music.library.model.LibrarySections r0 = r0.librarySectionToShowAlbumSubSection
            return r0
    }

    public java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = r0.metricPageId
            return r0
    }

    public int getSectionToDetail() {
            r0 = this;
            int r0 = r0.sectionToDetail
            return r0
    }

    public int getSortOrderPosition() {
            r3 = this;
            com.apple.android.music.library.model.LibrarySections r0 = r3.getDetailTypeSection()
            boolean r1 = r3.isShowAlbumsListForContentType()
            r2 = -1
            if (r1 != 0) goto L18
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            if (r0 == r1) goto L17
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.GENRES
            if (r0 == r1) goto L17
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            if (r0 != r1) goto L18
        L17:
            return r2
        L18:
            boolean r1 = r3.isShowAlbumsListForContentType()
            if (r1 == 0) goto L27
            com.apple.android.music.library.model.LibrarySections r3 = r3.getLibrarySectionToShowAlbumSubSection()
            int r3 = p202ja.Y.h(r3)
            goto L2e
        L27:
            if (r0 != 0) goto L2a
            return r2
        L2a:
            int r3 = p202ja.Y.h(r0)
        L2e:
            if (r3 != r2) goto L34
            int r3 = com.apple.android.music.library.model.LibraryQueryHelper.getDefaultSortPreferenceForSection(r0)
        L34:
            return r3
    }

    public long getSubsessionId() {
            r2 = this;
            long r0 = r2.subsessionId
            return r0
    }

    public boolean isArtistDetailPage() {
            r1 = this;
            boolean r0 = r1.isTopLibrarySection()
            if (r0 != 0) goto L10
            com.apple.android.music.library.model.LibrarySections r1 = r1.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            if (r1 != r0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public boolean isComposerDetailPage() {
            r1 = this;
            boolean r0 = r1.isTopLibrarySection()
            if (r0 != 0) goto L10
            com.apple.android.music.library.model.LibrarySections r1 = r1.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            if (r1 != r0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public boolean isOnlyFavoriteFilterActive() {
            r3 = this;
            boolean r0 = r3.shouldShowFavoriteMenuItemFiltersForLibrarySection()
            if (r0 != 0) goto L8
            r3 = 0
            return r3
        L8:
            boolean r0 = r3.isTopLibrarySection()
            if (r0 == 0) goto L17
            com.apple.android.music.library.model.LibrarySections r3 = r3.getDetailTypeSection()
            boolean r3 = p202ja.Y.e(r3)
            return r3
        L17:
            com.apple.android.music.library.model.LibrarySections r3 = r3.getLibrarySectionToShowAlbumSubSection()
            ja.Y r0 = p202ja.Y.f60604a
            java.lang.String r0 = "section"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.library.model.LibrarySections, java.lang.Boolean> r0 = p202ja.Y.f60600L
            K.F r1 = new K.F
            r2 = 7
            r1.<init>(r3, r2)
            ja.V r2 = new ja.V
            r2.<init>(r1)
            java.lang.Object r3 = r0.computeIfAbsent(r3, r2)
            java.lang.String r0 = "computeIfAbsent(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    public boolean isShowAlbumsListForContentType() {
            r0 = this;
            boolean r0 = r0.isShowAlbumsListForContentType
            return r0
    }

    public boolean isTopLibrarySection() {
            r0 = this;
            boolean r0 = r0.isShowAlbumsListForContentType()
            r0 = r0 ^ 1
            return r0
    }

    public int resourceForFavoriteFilterStatus() {
            r0 = this;
            boolean r0 = r0.isOnlyFavoriteFilterActive()
            if (r0 == 0) goto La
            r0 = 2131232371(0x7f080673, float:1.808085E38)
            return r0
        La:
            r0 = 2131232370(0x7f080672, float:1.8080847E38)
            return r0
    }

    public void setDetailTypeSection(com.apple.android.music.library.model.LibrarySections r1) {
            r0 = this;
            r0.detailTypeSection = r1
            return
    }

    public void setEditSession(J6.f r1) {
            r0 = this;
            r0.editSession = r1
            return
    }

    public void setIsShowAlbumsListForContentType(boolean r1) {
            r0 = this;
            r0.isShowAlbumsListForContentType = r1
            return
    }

    public void setLibrarySectionToShowAlbumSubSection(com.apple.android.music.library.model.LibrarySections r1) {
            r0 = this;
            r0.librarySectionToShowAlbumSubSection = r1
            return
    }

    public void setMetricPageId(java.lang.String r1) {
            r0 = this;
            r0.metricPageId = r1
            return
    }

    public void setSectionToDetail(int r1) {
            r0 = this;
            r0.sectionToDetail = r1
            return
    }

    public void setShowAlbumsListForContentType(boolean r1) {
            r0 = this;
            r0.isShowAlbumsListForContentType = r1
            return
    }

    public void setSubsessionId(long r1) {
            r0 = this;
            r0.subsessionId = r1
            return
    }

    public boolean shouldShowFavoriteMenuItemFiltersForLibrarySection() {
            r4 = this;
            com.apple.android.music.library.model.LibrarySections r0 = r4.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.GENRES
            r2 = 0
            if (r0 == r1) goto L19
            com.apple.android.music.library.model.LibrarySections r0 = r4.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            if (r0 == r3) goto L19
            com.apple.android.music.library.model.LibrarySections r0 = r4.getLibrarySectionToShowAlbumSubSection()
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            if (r0 != r3) goto L20
        L19:
            boolean r0 = r4.isShowAlbumsListForContentType()
            if (r0 == 0) goto L20
            return r2
        L20:
            com.apple.android.music.library.model.LibrarySections r0 = r4.getDetailTypeSection()
            if (r0 == r1) goto L38
            com.apple.android.music.library.model.LibrarySections r0 = r4.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            if (r0 == r1) goto L38
            com.apple.android.music.library.model.LibrarySections r4 = r4.getDetailTypeSection()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.SHOWS
            if (r4 == r0) goto L38
            r4 = 1
            return r4
        L38:
            return r2
    }
}
