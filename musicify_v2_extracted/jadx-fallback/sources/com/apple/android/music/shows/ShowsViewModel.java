package com.apple.android.music.shows;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ShowsViewModel extends com.apple.android.music.common.StoreResponseViewModel<com.apple.android.music.shows.c> {
    private static final java.lang.String[] PREFERRED_TRAILER_FLAVORS = null;
    private static final java.lang.String TAG = "ShowsViewModel";
    private java.util.Map<java.lang.String, U9.b> bookkeeperData;
    private android.text.style.TextAppearanceSpan castCrewSubtitleTextAppearanceSpan;
    private android.text.style.TextAppearanceSpan castCrewValuesTextAppearanceSpan;
    private int extrasBackgroundColor;
    private boolean hasSeasons;
    private boolean isEpisode;
    private int mainContentType;
    private java.lang.String recommendationId;
    private com.apple.android.music.model.ShowsGroupingPageResponse showsGroupingPageResponse;
    private androidx.lifecycle.MutableLiveData<java.lang.String> titleLiveData;
    private java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<com.apple.android.music.shows.ShowsViewModel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.shows.ShowsViewModel f50013a;

        public a(com.apple.android.music.shows.ShowsViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f50013a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.shows.ShowsViewModel r1) throws java.lang.Throwable {
                r0 = this;
                com.apple.android.music.shows.ShowsViewModel r1 = (com.apple.android.music.shows.ShowsViewModel) r1
                com.apple.android.music.shows.ShowsViewModel r0 = r0.f50013a
                com.apple.android.music.shows.ShowsViewModel.e(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.g<com.apple.android.music.model.ShowsGroupingPageResponse, p522zh.q<com.apple.android.music.shows.ShowsViewModel>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.shows.ShowsViewModel f50014a;

        public b(com.apple.android.music.shows.ShowsViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f50014a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final p522zh.q<com.apple.android.music.shows.ShowsViewModel> mo3apply(com.apple.android.music.model.ShowsGroupingPageResponse r5) throws java.lang.Throwable {
                r4 = this;
                com.apple.android.music.model.ShowsGroupingPageResponse r5 = (com.apple.android.music.model.ShowsGroupingPageResponse) r5
                com.apple.android.music.model.GroupingPageData r0 = r5.getPageData()
                if (r0 == 0) goto L1d
                java.lang.String r1 = r0.getId()
                if (r1 == 0) goto L1d
                java.util.Map r1 = r5.getStorePlatformData()
                java.lang.String r0 = r0.getId()
                java.lang.Object r0 = r1.get(r0)
                com.apple.android.music.model.BaseShow r0 = (com.apple.android.music.model.BaseShow) r0
                goto L1e
            L1d:
                r0 = 0
            L1e:
                if (r0 == 0) goto L72
                com.apple.android.music.shows.ShowsViewModel r4 = r4.f50014a
                java.lang.String r1 = com.apple.android.music.shows.ShowsViewModel.c(r4)
                boolean r1 = android.text.TextUtils.isEmpty(r1)
                if (r1 != 0) goto L3d
                java.lang.String r1 = r0.getRecommendationId()
                boolean r1 = android.text.TextUtils.isEmpty(r1)
                if (r1 == 0) goto L3d
                java.lang.String r1 = com.apple.android.music.shows.ShowsViewModel.c(r4)
                r0.setRecommendationId(r1)
            L3d:
                U9.d r1 = new U9.d
                android.content.Context r2 = com.apple.android.music.shows.ShowsViewModel.access$000()
                r1.<init>(r2)
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.lang.String r3 = r0.getId()
                r2.add(r3)
                boolean r3 = r0 instanceof com.apple.android.music.model.Show
                if (r3 == 0) goto L63
                com.apple.android.music.model.Show r0 = (com.apple.android.music.model.Show) r0
                java.util.Map r3 = r5.getStorePlatformData()
                java.util.ArrayList r0 = com.apple.android.music.shows.ShowsViewModel.d(r4, r0, r3)
                r2.addAll(r0)
            L63:
                F.a r0 = r1.a(r2)
                com.apple.android.music.shows.ShowsViewModel.g(r4, r5)
                com.apple.android.music.shows.ShowsViewModel.f(r4, r0)
                Mh.k r4 = p522zh.m.g(r4)
                return r4
            L72:
                java.lang.Throwable r4 = new java.lang.Throwable
                java.lang.String r5 = "loadDataFromServer error Null collectionItem "
                r4.<init>(r5)
                Mh.h r4 = p522zh.m.e(r4)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.util.Comparator<com.apple.android.music.model.TvEpisode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f50015a;

        public c(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f50015a = r1
                return
        }

        @Override // java.util.Comparator
        public final int compare(com.apple.android.music.model.TvEpisode r1, com.apple.android.music.model.TvEpisode r2) {
                r0 = this;
                com.apple.android.music.model.TvEpisode r1 = (com.apple.android.music.model.TvEpisode) r1
                com.apple.android.music.model.TvEpisode r2 = (com.apple.android.music.model.TvEpisode) r2
                boolean r0 = r0.f50015a
                if (r0 != 0) goto L12
                int r0 = r1.getEpisodeNumber()
                int r1 = r2.getEpisodeNumber()
            L10:
                int r0 = r0 - r1
                return r0
            L12:
                int r0 = r2.getEpisodeNumber()
                int r1 = r1.getEpisodeNumber()
                goto L10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50016a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f50017b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f50018c = null;

        static {
                com.apple.android.music.model.Show$BrandType[] r0 = com.apple.android.music.model.Show.BrandType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.shows.ShowsViewModel.d.f50018c = r0
                r1 = 1
                com.apple.android.music.model.Show$BrandType r2 = com.apple.android.music.model.Show.BrandType.NONLINEAR     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = com.apple.android.music.shows.ShowsViewModel.d.f50018c     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.model.Show$BrandType r3 = com.apple.android.music.model.Show.BrandType.LINEAR     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                com.apple.android.music.model.TvEpisode$VideoSubType[] r2 = com.apple.android.music.model.TvEpisode.VideoSubType.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                com.apple.android.music.shows.ShowsViewModel.d.f50017b = r2
                com.apple.android.music.model.TvEpisode$VideoSubType r3 = com.apple.android.music.model.TvEpisode.VideoSubType.TRAILER     // Catch: java.lang.NoSuchFieldError -> L2e
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2e
                r2[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2e
            L2e:
                int[] r2 = com.apple.android.music.shows.ShowsViewModel.d.f50017b     // Catch: java.lang.NoSuchFieldError -> L38
                com.apple.android.music.model.TvEpisode$VideoSubType r3 = com.apple.android.music.model.TvEpisode.VideoSubType.EPISODE     // Catch: java.lang.NoSuchFieldError -> L38
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                r2 = 3
                int[] r3 = com.apple.android.music.shows.ShowsViewModel.d.f50017b     // Catch: java.lang.NoSuchFieldError -> L43
                com.apple.android.music.model.TvEpisode$VideoSubType r4 = com.apple.android.music.model.TvEpisode.VideoSubType.SEASONBONUS     // Catch: java.lang.NoSuchFieldError -> L43
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                r3 = 4
                int[] r4 = com.apple.android.music.shows.ShowsViewModel.d.f50017b     // Catch: java.lang.NoSuchFieldError -> L4e
                com.apple.android.music.model.TvEpisode$VideoSubType r5 = com.apple.android.music.model.TvEpisode.VideoSubType.EPISODEBONUS     // Catch: java.lang.NoSuchFieldError -> L4e
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r4[r5] = r3     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                com.apple.android.music.shows.ShowsFragment$b[] r4 = com.apple.android.music.shows.ShowsFragment.b.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                com.apple.android.music.shows.ShowsViewModel.d.f50016a = r4
                com.apple.android.music.shows.ShowsFragment$b r5 = com.apple.android.music.shows.ShowsFragment.b.CAST     // Catch: java.lang.NoSuchFieldError -> L5f
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5f
                r4[r5] = r1     // Catch: java.lang.NoSuchFieldError -> L5f
            L5f:
                int[] r1 = com.apple.android.music.shows.ShowsViewModel.d.f50016a     // Catch: java.lang.NoSuchFieldError -> L69
                com.apple.android.music.shows.ShowsFragment$b r4 = com.apple.android.music.shows.ShowsFragment.b.PRODUCERS     // Catch: java.lang.NoSuchFieldError -> L69
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L69
                r1[r4] = r0     // Catch: java.lang.NoSuchFieldError -> L69
            L69:
                int[] r0 = com.apple.android.music.shows.ShowsViewModel.d.f50016a     // Catch: java.lang.NoSuchFieldError -> L73
                com.apple.android.music.shows.ShowsFragment$b r1 = com.apple.android.music.shows.ShowsFragment.b.DIRECTOR     // Catch: java.lang.NoSuchFieldError -> L73
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L73
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L73
            L73:
                int[] r0 = com.apple.android.music.shows.ShowsViewModel.d.f50016a     // Catch: java.lang.NoSuchFieldError -> L7d
                com.apple.android.music.shows.ShowsFragment$b r1 = com.apple.android.music.shows.ShowsFragment.b.SCREENWRITERS     // Catch: java.lang.NoSuchFieldError -> L7d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7d
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L7d
            L7d:
                return
        }
    }

    static {
            java.lang.String r0 = "hdMusicVideo"
            java.lang.String r1 = "sdVideo"
            java.lang.String r2 = "720pHdVideo"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            com.apple.android.music.shows.ShowsViewModel.PREFERRED_TRAILER_FLAVORS = r0
            return
    }

    public ShowsViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.isEpisode = r1
            r0.hasSeasons = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.titleLiveData = r1
            return
    }

    public static /* synthetic */ android.content.Context access$000() {
            android.content.Context r0 = com.apple.android.music.common.StoreResponseViewModel.getContext()
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.shows.ShowsViewModel r0, java.lang.Throwable r1) {
            r0.lambda$loadDataFromServer$0(r1)
            return
    }

    private com.apple.android.music.model.PageModule buildSection(java.util.Collection<? extends com.apple.android.music.model.CollectionItemView> r1, java.lang.String r2, int r3) {
            r0 = this;
            if (r1 == 0) goto L32
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L32
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            r0.setTitle(r2)
            r0.setKind(r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L1c:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L2e
            java.lang.Object r3 = r1.next()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            if (r3 == 0) goto L1c
            r2.add(r3)
            goto L1c
        L2e:
            r0.setContentItems(r2)
            return r0
        L32:
            r0 = 0
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.String c(com.apple.android.music.shows.ShowsViewModel r0) {
            java.lang.String r0 = r0.recommendationId
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.ArrayList d(com.apple.android.music.shows.ShowsViewModel r0, com.apple.android.music.model.Show r1, java.util.Map r2) {
            java.util.ArrayList r0 = r0.extractEpisodeIds(r1, r2)
            return r0
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.shows.ShowsViewModel r0, com.apple.android.music.shows.ShowsViewModel r1) {
            r0.processResponse(r1)
            return
    }

    private java.util.ArrayList<java.lang.String> extractEpisodeIds(com.apple.android.music.model.Show r4, java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r5) {
            r3 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Map r4 = r4.getSeasons()
            if (r4 == 0) goto L6e
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L13:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.model.TvSeason r0 = (com.apple.android.music.model.TvSeason) r0
            if (r0 == 0) goto L13
            java.util.List r1 = r0.getChildrenIds()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L40
            java.lang.String r1 = r0.getId()
            java.lang.Object r1 = r5.get(r1)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r1 == 0) goto L40
            r0 = r1
            com.apple.android.music.model.TvSeason r0 = (com.apple.android.music.model.TvSeason) r0
        L40:
            java.util.Map r0 = r0.getEpisodeMap()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L4c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L13
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.model.TvEpisode r1 = (com.apple.android.music.model.TvEpisode) r1
            if (r1 == 0) goto L4c
            boolean r2 = r1.shouldBookmarkPlayPosition()
            if (r2 == 0) goto L4c
            java.lang.String r1 = r1.getId()
            r3.add(r1)
            goto L4c
        L6e:
            return r3
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.shows.ShowsViewModel r0, F.C1093a r1) {
            r0.setBookkeeperData(r1)
            return
    }

    private void fetchShowId(java.lang.String r1) {
            r0 = this;
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.shows.ShowsViewModel r0, com.apple.android.music.model.ShowsGroupingPageResponse r1) {
            r0.setResponse(r1)
            return
    }

    private java.util.Map<java.lang.String, U9.b> getBookkeeperData() {
            r0 = this;
            java.util.Map<java.lang.String, U9.b> r0 = r0.bookkeeperData
            return r0
    }

    private java.util.List<com.apple.android.music.model.CollectionItemView> getCollectionItemFromStorePlatform(java.util.List<java.lang.String> r2, java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r3) {
            r1 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L9
            java.lang.Object r0 = r3.get(r0)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            if (r0 == 0) goto L9
            r1.add(r0)
            goto L9
        L23:
            return r1
    }

    private java.lang.String getSecondarySubtitleTvEpisodes(com.apple.android.music.model.TvEpisode r4, boolean r5) {
            r3 = this;
            com.apple.android.music.model.Show$BrandType r0 = r4.getBrandType()
            if (r0 != 0) goto L8
            com.apple.android.music.model.Show$BrandType r0 = com.apple.android.music.model.Show.BrandType.LINEAR
        L8:
            int[] r1 = com.apple.android.music.shows.ShowsViewModel.d.f50017b
            com.apple.android.music.model.TvEpisode$VideoSubType r2 = r4.getVideoSubType()
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L87
            r2 = 2
            if (r1 == r2) goto L2a
            r4 = 3
            if (r1 == r4) goto L22
            r4 = 4
            if (r1 == r4) goto L22
            r3 = 0
            return r3
        L22:
            r4 = 2132019724(0x7f140a0c, float:1.967779E38)
            java.lang.String r3 = r3.getString(r4)
            return r3
        L2a:
            com.apple.android.music.model.Show$BrandType r1 = com.apple.android.music.model.Show.BrandType.NONLINEAR
            if (r0 != r1) goto L39
            java.lang.String r0 = r4.getComputedReleaseDate()
            if (r0 == 0) goto L39
            java.lang.String r3 = r4.getComputedReleaseDate()
            return r3
        L39:
            r0 = 2132018347(0x7f1404ab, float:1.9674998E38)
            if (r5 == 0) goto L4f
            int r4 = r4.getTrackNumber()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r3 = r3.getString(r0, r4)
            return r3
        L4f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r1 = r4.getSeasonNumber()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2132019453(0x7f1408fd, float:1.9677241E38)
            java.lang.String r1 = r3.getString(r2, r1)
            r5.append(r1)
            java.lang.String r1 = " - "
            r5.append(r1)
            int r4 = r4.getTrackNumber()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r3 = r3.getString(r0, r4)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            return r3
        L87:
            r4 = 2132019725(0x7f140a0d, float:1.9677793E38)
            java.lang.String r3 = r3.getString(r4)
            return r3
    }

    private java.util.List<com.apple.android.music.model.TextBlockDItem> getShowInformationViews(com.apple.android.music.model.BaseShow r5) {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = r5.getStudioName()
            if (r1 == 0) goto L20
            com.apple.android.music.model.TextBlockDItem r2 = new com.apple.android.music.model.TextBlockDItem
            r2.<init>()
            r3 = 2132019702(0x7f1409f6, float:1.9677746E38)
            java.lang.String r3 = r4.getString(r3)
            r2.setTitle(r3)
            r2.setSubTitle(r1)
            r0.add(r2)
        L20:
            java.lang.String r1 = r5.getComputedGenreName()
            if (r1 == 0) goto L3b
            com.apple.android.music.model.TextBlockDItem r2 = new com.apple.android.music.model.TextBlockDItem
            r2.<init>()
            r3 = 2132019696(0x7f1409f0, float:1.9677734E38)
            java.lang.String r3 = r4.getString(r3)
            r2.setTitle(r3)
            r2.setSubTitle(r1)
            r0.add(r2)
        L3b:
            java.lang.String r1 = r5.getComputedReleaseDate()
            if (r1 == 0) goto L56
            com.apple.android.music.model.TextBlockDItem r2 = new com.apple.android.music.model.TextBlockDItem
            r2.<init>()
            r3 = 2132019695(0x7f1409ef, float:1.9677732E38)
            java.lang.String r3 = r4.getString(r3)
            r2.setTitle(r3)
            r2.setSubTitle(r1)
            r0.add(r2)
        L56:
            com.apple.android.music.model.ContentRating r1 = r5.getContentRating()
            if (r1 == 0) goto L61
            java.lang.String r1 = r1.getName()
            goto L62
        L61:
            r1 = 0
        L62:
            if (r1 == 0) goto L79
            com.apple.android.music.model.TextBlockDItem r2 = new com.apple.android.music.model.TextBlockDItem
            r2.<init>()
            r3 = 2132019700(0x7f1409f4, float:1.9677742E38)
            java.lang.String r4 = r4.getString(r3)
            r2.setTitle(r4)
            r2.setSubTitle(r1)
            r0.add(r2)
        L79:
            r5.getComputedReleaseDate()
            java.lang.String r4 = r5.getCopyright()
            if (r4 == 0) goto La0
            com.apple.android.music.model.TextBlockDItem r5 = new com.apple.android.music.model.TextBlockDItem
            r5.<init>()
            java.lang.String r1 = ""
            r5.setTitle(r1)
            r5.setSubTitle(r1)
            r0.add(r5)
            com.apple.android.music.model.TextBlockDItem r5 = new com.apple.android.music.model.TextBlockDItem
            r5.<init>()
            r5.setTitle(r1)
            r5.setSubTitle(r4)
            r0.add(r5)
        La0:
            return r0
    }

    private /* synthetic */ void lambda$loadDataFromServer$0(java.lang.Throwable r4) throws java.lang.Throwable {
            r3 = this;
            androidx.lifecycle.MutableLiveData r3 = r3.getPageResponse()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r2 = 0
            r0.<init>(r1, r2, r4)
            r3.postValue(r0)
            r4.getMessage()
            return
    }

    private void postTitle(java.lang.String r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.titleLiveData
            r0.postValue(r1)
            return
    }

    private void processResponse(com.apple.android.music.shows.ShowsViewModel r22) {
            r21 = this;
            r0 = r21
            com.apple.android.music.model.ShowsGroupingPageResponse r6 = r0.showsGroupingPageResponse
            java.util.Map<java.lang.String, U9.b> r5 = r0.bookkeeperData
            com.apple.android.music.model.PageModule r7 = r6.getRootPageModule()
            com.apple.android.music.model.GroupingPageData r8 = r6.getPageData()
            com.apple.android.music.model.ShowsPageModule r9 = new com.apple.android.music.model.ShowsPageModule
            r9.<init>()
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r9.setContentItems(r1)
            java.util.Map r10 = r6.getStorePlatformData()
            r11 = 0
            r0.isEpisode = r11
            if (r8 == 0) goto L5de
            java.lang.String r1 = r8.getId()
            if (r1 == 0) goto L5de
            java.lang.String r1 = r8.getId()
            java.lang.Object r1 = r10.get(r1)
            r13 = r1
            com.apple.android.music.model.CollectionItemView r13 = (com.apple.android.music.model.CollectionItemView) r13
            java.lang.String r1 = r0.getTitle()
            if (r1 != 0) goto L44
            if (r13 == 0) goto L44
            java.lang.String r1 = r13.getTitle()
            r0.postTitle(r1)
        L44:
            boolean r14 = r13 instanceof com.apple.android.music.model.BaseShow
            if (r14 == 0) goto L4b
            r9.addCollection(r13)
        L4b:
            boolean r1 = r13 instanceof com.apple.android.music.model.Show
            r15 = 1
            r2 = 326(0x146, float:4.57E-43)
            if (r1 == 0) goto L14f
            r1 = r2
            r2 = r13
            com.apple.android.music.model.Show r2 = (com.apple.android.music.model.Show) r2
            java.util.Map r3 = r2.getSeasons()
            if (r3 == 0) goto L148
            java.util.Map r3 = r2.getSeasons()
            int r4 = r3.size()
            if (r4 <= r15) goto L68
            r0.hasSeasons = r15
        L68:
            java.util.Map r3 = r2.getSeasons()
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Set r3 = r3.keySet()
            r1.<init>(r3)
            java.util.List r1 = r0.getCollectionItemFromStorePlatform(r1, r10)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.Iterator r17 = r1.iterator()
        L8c:
            boolean r1 = r17.hasNext()
            if (r1 == 0) goto L128
            java.lang.Object r1 = r17.next()
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            com.apple.android.music.model.TvSeason r1 = (com.apple.android.music.model.TvSeason) r1
            java.util.Map r18 = r1.getEpisodeMap()
            int r18 = r18.size()
            if (r18 <= 0) goto L11b
            java.util.Map r18 = r1.getEpisodeMap()
            java.util.Collection r18 = r18.values()
            r20 = r3
            r3 = r1
            r1 = r18
            r18 = r6
            r6 = r20
            java.util.HashMap r1 = r0.sortEpisodes(r1, r2, r3, r4, r5)
            com.apple.android.music.model.TvEpisode$VideoSubType r11 = com.apple.android.music.model.TvEpisode.VideoSubType.TRAILER
            java.lang.Object r11 = r1.get(r11)
            java.util.Collection r11 = (java.util.Collection) r11
            r19 = r7
            r7 = 0
            r6.addAll(r7, r11)
            com.apple.android.music.model.TvEpisode$VideoSubType r11 = com.apple.android.music.model.TvEpisode.VideoSubType.SEASONBONUS
            java.lang.Object r11 = r1.get(r11)
            java.util.Collection r11 = (java.util.Collection) r11
            r12.addAll(r7, r11)
            com.apple.android.music.model.TvEpisode$VideoSubType r7 = com.apple.android.music.model.TvEpisode.VideoSubType.EPISODE
            java.lang.Object r1 = r1.get(r7)
            java.util.List r1 = (java.util.List) r1
            r3.setEpisodes(r1)
            r7 = 1
            if (r4 <= r7) goto Lfd
            int r7 = r3.getSeasonNumber()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r11 = 2132019453(0x7f1408fd, float:1.9677241E38)
            java.lang.String r7 = r0.getString(r11, r7)
            r11 = 399(0x18f, float:5.59E-43)
            com.apple.android.music.model.PageModule r1 = r0.buildSection(r1, r7, r11)
            r9.addCollection(r1)
            goto L117
        Lfd:
            com.apple.android.music.model.PageModule r7 = new com.apple.android.music.model.PageModule
            r7.<init>()
            r11 = 2132018348(0x7f1404ac, float:1.9675E38)
            java.lang.String r11 = r0.getString(r11)
            r7.setTitle(r11)
            r11 = 398(0x18e, float:5.58E-43)
            r7.setKind(r11)
            r9.addCollection(r7)
            r9.addCollections(r1)
        L117:
            r15.add(r3)
            goto L120
        L11b:
            r18 = r6
            r19 = r7
            r6 = r3
        L120:
            r3 = r6
            r6 = r18
            r7 = r19
            r11 = 0
            goto L8c
        L128:
            r18 = r6
            r19 = r7
            r6 = r3
            r6.addAll(r12)
            r1 = 2132020053(0x7f140b55, float:1.9678458E38)
            java.lang.String r1 = r0.getString(r1)
            r3 = 326(0x146, float:4.57E-43)
            com.apple.android.music.model.PageModule r1 = r0.buildSection(r6, r1, r3)
            r9.addCollection(r1)
            r2.setTvSeasonList(r15)
            r0.setBookMarkDataForShow(r2, r5)
            goto L240
        L148:
            r3 = r1
            r18 = r6
            r19 = r7
            goto L240
        L14f:
            r3 = r2
            r18 = r6
            r19 = r7
            boolean r1 = r13 instanceof com.apple.android.music.model.Movie
            if (r1 == 0) goto L1e4
            r1 = r13
            com.apple.android.music.model.Movie r1 = (com.apple.android.music.model.Movie) r1
            java.util.List r1 = r1.getMovieClips()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L168:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L1c1
            java.lang.Object r4 = r1.next()
            java.util.List r4 = (java.util.List) r4
            r7 = 0
        L175:
            int r6 = r4.size()
            if (r7 >= r6) goto L1ba
            java.lang.Object r6 = r4.get(r7)
            com.apple.android.music.model.Trailer r6 = (com.apple.android.music.model.Trailer) r6
            java.lang.String[] r11 = com.apple.android.music.shows.ShowsViewModel.PREFERRED_TRAILER_FLAVORS
            int r12 = r11.length
            r15 = 0
        L185:
            if (r15 >= r12) goto L1a0
            r3 = r11[r15]
            r17 = r1
            java.lang.String r1 = r6.getFlavor()
            boolean r1 = r3.equalsIgnoreCase(r1)
            if (r1 == 0) goto L199
            r2.add(r6)
            goto L1bc
        L199:
            int r15 = r15 + 1
            r1 = r17
            r3 = 326(0x146, float:4.57E-43)
            goto L185
        L1a0:
            r17 = r1
            int r1 = r4.size()
            r16 = 1
            int r1 = r1 + (-1)
            if (r7 != r1) goto L1b3
            r6.getFlavor()
            r2.add(r6)
            goto L1bc
        L1b3:
            int r7 = r7 + 1
            r1 = r17
            r3 = 326(0x146, float:4.57E-43)
            goto L175
        L1ba:
            r17 = r1
        L1bc:
            r1 = r17
            r3 = 326(0x146, float:4.57E-43)
            goto L168
        L1c1:
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L240
            int r1 = r2.size()
            r7 = 1
            if (r1 != r7) goto L1d8
            r1 = 2132019725(0x7f140a0d, float:1.9677793E38)
        L1d1:
            java.lang.String r1 = r0.getString(r1)
            r3 = 326(0x146, float:4.57E-43)
            goto L1dc
        L1d8:
            r1 = 2132020052(0x7f140b54, float:1.9678456E38)
            goto L1d1
        L1dc:
            com.apple.android.music.model.PageModule r1 = r0.buildSection(r2, r1, r3)
            r9.addCollection(r1)
            goto L240
        L1e4:
            boolean r1 = r13 instanceof com.apple.android.music.model.TvEpisode
            if (r1 == 0) goto L240
            r7 = 1
            r0.isEpisode = r7
            r1 = r13
            com.apple.android.music.model.TvEpisode r1 = (com.apple.android.music.model.TvEpisode) r1
            java.lang.String r2 = r0.getSecondarySubtitleTvEpisodes(r1, r7)
            r1.setExtraInfo(r2)
            java.util.List r1 = r8.getOtherEpisodes()
            if (r1 == 0) goto L240
            int r2 = r1.size()
            if (r2 <= 0) goto L240
            java.util.List r1 = r0.getCollectionItemFromStorePlatform(r1, r10)
            int r2 = r1.size()
            if (r2 <= 0) goto L240
            java.util.Iterator r2 = r1.iterator()
        L20f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L22e
            java.lang.Object r3 = r2.next()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            int r4 = r3.getContentType()
            r6 = 27
            if (r4 != r6) goto L20f
            com.apple.android.music.model.TvEpisode r3 = (com.apple.android.music.model.TvEpisode) r3
            r7 = 1
            java.lang.String r4 = r0.getSecondarySubtitleTvEpisodes(r3, r7)
            r3.setSecondarySubTitle(r4)
            goto L20f
        L22e:
            r2 = 2132018937(0x7f1406f9, float:1.9676195E38)
            java.lang.String r2 = r0.getString(r2)
            r3 = 326(0x146, float:4.57E-43)
            com.apple.android.music.model.PageModule r1 = r0.buildSection(r1, r2, r3)
            if (r1 == 0) goto L240
            r9.addCollection(r1)
        L240:
            if (r14 == 0) goto L5dc
            com.apple.android.music.model.BaseShow r13 = (com.apple.android.music.model.BaseShow) r13
            java.lang.String r1 = r13.getId()
            java.lang.Object r1 = r5.get(r1)
            U9.b r1 = (U9.b) r1
            r0.setBookKeeperTime(r13, r1)
            long r1 = r13.getPlaybackDuration()
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2a4
            r3 = 60
            long r1 = r1 / r3
            int r1 = (int) r1
            int r2 = r1 / 60
            int r1 = r1 % 60
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            if (r2 <= 0) goto L285
            android.content.res.Resources r4 = r0.getResources()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r5 = 2132019687(0x7f1409e7, float:1.9677716E38)
            java.lang.String r2 = r4.getString(r5, r2)
            r3.append(r2)
            java.lang.String r2 = " "
            r3.append(r2)
        L285:
            if (r1 <= 0) goto L29d
            android.content.res.Resources r2 = r0.getResources()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r4 = 2132019688(0x7f1409e8, float:1.9677718E38)
            java.lang.String r1 = r2.getString(r4, r1)
            r3.append(r1)
        L29d:
            java.lang.String r1 = r3.toString()
            r13.setDurationInMins(r1)
        L2a4:
            java.util.List r1 = r13.getPlaylistIds()
            if (r1 == 0) goto L317
            java.util.List r1 = r0.getCollectionItemFromStorePlatform(r1, r10)
            java.util.Iterator r1 = r1.iterator()
        L2b2:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L317
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            com.apple.android.music.model.PlaylistCollectionItem r2 = (com.apple.android.music.model.PlaylistCollectionItem) r2
            if (r2 == 0) goto L2b2
            java.util.Map r3 = r2.getChildren()
            if (r3 == 0) goto L2b2
            java.util.Map r3 = r2.getChildren()
            int r3 = r3.size()
            if (r3 <= 0) goto L2b2
            r3 = 2132019893(0x7f140ab5, float:1.9678134E38)
            java.lang.String r3 = r0.getString(r3)
            boolean r4 = r13 instanceof com.apple.android.music.model.Movie
            if (r4 == 0) goto L2e4
            r3 = 2132019719(0x7f140a07, float:1.967778E38)
            java.lang.String r3 = r0.getString(r3)
        L2e4:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List r5 = r2.getChildrenIds()
            java.util.Iterator r5 = r5.iterator()
        L2f1:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L30d
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            java.util.Map r7 = r2.getChildren()
            java.lang.Object r6 = r7.get(r6)
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r6 == 0) goto L2f1
            r4.add(r6)
            goto L2f1
        L30d:
            r2 = 327(0x147, float:4.58E-43)
            com.apple.android.music.model.PageModule r2 = r0.buildSection(r4, r3, r2)
            r9.addCollection(r2)
            goto L2b2
        L317:
            boolean r1 = r13 instanceof com.apple.android.music.model.Movie
            if (r1 == 0) goto L343
            java.util.List r2 = r8.getXmerchAdamIds()
            if (r2 == 0) goto L343
            int r3 = r2.size()
            if (r3 <= 0) goto L343
            java.util.List r2 = r0.getCollectionItemFromStorePlatform(r2, r10)
            int r3 = r2.size()
            if (r3 <= 0) goto L343
            r3 = 2132019689(0x7f1409e9, float:1.967772E38)
            java.lang.String r3 = r0.getString(r3)
            r4 = 326(0x146, float:4.57E-43)
            com.apple.android.music.model.PageModule r2 = r0.buildSection(r2, r3, r4)
            if (r2 == 0) goto L343
            r9.addCollection(r2)
        L343:
            if (r19 == 0) goto L386
            java.util.List r2 = r19.getChildren()
            if (r2 == 0) goto L386
            java.util.List r2 = r19.getChildren()
            int r2 = r2.size()
            if (r2 <= 0) goto L386
            java.util.List r2 = r19.getChildren()
            java.util.Iterator r2 = r2.iterator()
        L35d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L386
            java.lang.Object r3 = r2.next()
            com.apple.android.music.model.PageModule r3 = (com.apple.android.music.model.PageModule) r3
            if (r3 == 0) goto L35d
            r9.addCollection(r3)
            java.util.List r3 = r3.getChildren()
            java.util.Iterator r3 = r3.iterator()
        L376:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L35d
            java.lang.Object r4 = r3.next()
            com.apple.android.music.model.PageModule r4 = (com.apple.android.music.model.PageModule) r4
            r9.addCollection(r4)
            goto L376
        L386:
            java.util.Map r2 = r13.getCredits()
            if (r2 == 0) goto L40a
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L40a
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.Set r4 = r2.keySet()
            java.util.Iterator r4 = r4.iterator()
        L39f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L3f1
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            com.apple.android.music.shows.ShowsFragment$b r6 = com.apple.android.music.shows.ShowsFragment.b.a(r5)
            if (r6 != 0) goto L3b2
            goto L3c6
        L3b2:
            int[] r7 = com.apple.android.music.shows.ShowsViewModel.d.f50016a
            int r6 = r6.ordinal()
            r6 = r7[r6]
            r7 = 1
            if (r6 == r7) goto L3e0
            r7 = 2
            if (r6 == r7) goto L3d8
            r7 = 3
            if (r6 == r7) goto L3d0
            r7 = 4
            if (r6 == r7) goto L3c8
        L3c6:
            r6 = r5
            goto L3e7
        L3c8:
            r6 = 2132019680(0x7f1409e0, float:1.9677702E38)
            java.lang.String r6 = r0.getString(r6)
            goto L3e7
        L3d0:
            r6 = 2132019678(0x7f1409de, float:1.9677698E38)
            java.lang.String r6 = r0.getString(r6)
            goto L3e7
        L3d8:
            r6 = 2132019679(0x7f1409df, float:1.96777E38)
            java.lang.String r6 = r0.getString(r6)
            goto L3e7
        L3e0:
            r6 = 2132019677(0x7f1409dd, float:1.9677696E38)
            java.lang.String r6 = r0.getString(r6)
        L3e7:
            java.lang.Object r5 = r2.get(r5)
            java.util.List r5 = (java.util.List) r5
            r3.put(r6, r5)
            goto L39f
        L3f1:
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L40a
            com.apple.android.music.model.Credits r2 = new com.apple.android.music.model.Credits
            r4 = 2132017838(0x7f1402ae, float:1.9673966E38)
            java.lang.String r4 = r0.getString(r4)
            android.text.style.TextAppearanceSpan r5 = r0.castCrewSubtitleTextAppearanceSpan
            android.text.style.TextAppearanceSpan r6 = r0.castCrewValuesTextAppearanceSpan
            r2.<init>(r3, r4, r5, r6)
            r9.addCollection(r2)
        L40a:
            java.util.List r2 = r8.getMusicArtists()
            if (r2 == 0) goto L434
            java.util.List r2 = r0.getCollectionItemFromStorePlatform(r2, r10)
            r3 = 2132017678(0x7f14020e, float:1.9673641E38)
            java.lang.String r3 = r0.getString(r3)
            if (r1 == 0) goto L424
            r1 = 2132019676(0x7f1409dc, float:1.9677694E38)
            java.lang.String r3 = r0.getString(r1)
        L424:
            r1 = 326(0x146, float:4.57E-43)
            com.apple.android.music.model.PageModule r1 = r0.buildSection(r2, r3, r1)
            if (r1 == 0) goto L434
            int r2 = r0.extrasBackgroundColor
            r1.setBackgroundColor(r2)
            r9.addCollection(r1)
        L434:
            java.util.List r1 = r0.getShowInformationViews(r13)
            boolean r2 = r1.isEmpty()
            r3 = 397(0x18d, float:5.56E-43)
            if (r2 != 0) goto L455
            r2 = 2132019698(0x7f1409f2, float:1.9677738E38)
            java.lang.String r2 = r0.getString(r2)
            com.apple.android.music.model.PageModule r1 = r0.buildSection(r1, r2, r3)
            if (r1 == 0) goto L455
            int r2 = r0.extrasBackgroundColor
            r1.setBackgroundColor(r2)
            r9.addCollection(r1)
        L455:
            com.apple.android.music.model.GroupingPageData r1 = r18.getPageData()
            com.apple.android.music.model.ShowsAndMoviesLanguages r1 = r1.getLanguages()
            if (r1 == 0) goto L462
            r13.setLanguages(r1)
        L462:
            com.apple.android.music.model.ShowsAndMoviesLanguages r1 = r13.getLanguages()
            Ad.c r2 = new Ad.c
            android.content.Context r4 = com.apple.android.music.common.StoreResponseViewModel.getContext()
            r5 = 2
            r2.<init>(r5)
            java.util.List r5 = java.util.Collections.EMPTY_LIST
            r2.f427b = r5
            r2.f429d = r4
            com.apple.android.music.model.Language r5 = r1.getPrimary()
            r2.f428c = r5
            java.util.List r1 = r1.getAdditional()
            r2.f427b = r1
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r5 == 0) goto L4ac
            com.apple.android.music.model.TextBlockDItem r7 = new com.apple.android.music.model.TextBlockDItem
            r7.<init>()
            r8 = 2132019708(0x7f1409fc, float:1.9677759E38)
            java.lang.String r8 = r4.getString(r8)
            r7.setTitle(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r5 = r2.a(r5)
            r8.append(r5)
            java.lang.String r5 = r8.toString()
            r7.setSubTitle(r5)
            goto L4ad
        L4ac:
            r7 = 0
        L4ad:
            if (r7 == 0) goto L4b2
            r6.add(r7)
        L4b2:
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto L502
            com.apple.android.music.model.TextBlockDItem r5 = new com.apple.android.music.model.TextBlockDItem
            r5.<init>()
            r7 = 2132019671(0x7f1409d7, float:1.9677683E38)
            java.lang.String r4 = r4.getString(r7)
            r5.setTitle(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            boolean r7 = r1.isEmpty()
            if (r7 != 0) goto L4fa
            java.util.Iterator r1 = r1.iterator()
        L4d6:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L4ef
            java.lang.Object r7 = r1.next()
            com.apple.android.music.model.Language r7 = (com.apple.android.music.model.Language) r7
            java.lang.String r7 = r2.a(r7)
            r4.append(r7)
            java.lang.String r7 = "\n"
            r4.append(r7)
            goto L4d6
        L4ef:
            int r1 = r4.length()
            r16 = 1
            int r1 = r1 + (-1)
            r4.setLength(r1)
        L4fa:
            java.lang.String r1 = r4.toString()
            r5.setSubTitle(r1)
            goto L503
        L502:
            r5 = 0
        L503:
            if (r5 == 0) goto L508
            r6.add(r5)
        L508:
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L523
            r1 = 2132018635(0x7f1405cb, float:1.9675582E38)
            java.lang.String r1 = r0.getString(r1)
            com.apple.android.music.model.PageModule r1 = r0.buildSection(r6, r1, r3)
            if (r1 == 0) goto L523
            int r4 = r0.extrasBackgroundColor
            r1.setBackgroundColor(r4)
            r9.addCollection(r1)
        L523:
            java.lang.Object r1 = r2.f428c
            com.apple.android.music.model.Language r1 = (com.apple.android.music.model.Language) r1
            if (r1 == 0) goto L52e
            boolean r7 = r1.hasClosedCaptioning()
            goto L52f
        L52e:
            r7 = 0
        L52f:
            r13.setHasCC(r7)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.Object r4 = r2.f428c
            com.apple.android.music.model.Language r4 = (com.apple.android.music.model.Language) r4
            if (r4 == 0) goto L542
            boolean r7 = r4.hasAudioDescription()
            goto L543
        L542:
            r7 = 0
        L543:
            java.lang.Object r5 = r2.f429d
            android.content.Context r5 = (android.content.Context) r5
            if (r7 == 0) goto L569
            com.apple.android.music.model.TextBlockDItem r6 = new com.apple.android.music.model.TextBlockDItem
            r6.<init>()
            r7 = 2132019690(0x7f1409ea, float:1.9677722E38)
            java.lang.String r7 = r5.getString(r7)
            r6.setTitle(r7)
            r7 = 1
            r6.setAccessibilityItem(r7)
            r7 = 2132019667(0x7f1409d3, float:1.9677675E38)
            java.lang.String r7 = r5.getString(r7)
            r6.setSubTitle(r7)
            r1.add(r6)
        L569:
            if (r4 == 0) goto L570
            boolean r7 = r4.hasSDH()
            goto L571
        L570:
            r7 = 0
        L571:
            if (r7 == 0) goto L593
            com.apple.android.music.model.TextBlockDItem r4 = new com.apple.android.music.model.TextBlockDItem
            r4.<init>()
            r6 = 2132019692(0x7f1409ec, float:1.9677726E38)
            java.lang.String r6 = r5.getString(r6)
            r4.setTitle(r6)
            r7 = 1
            r4.setAccessibilityItem(r7)
            r6 = 2132019669(0x7f1409d5, float:1.967768E38)
            java.lang.String r6 = r5.getString(r6)
            r4.setSubTitle(r6)
            r1.add(r4)
        L593:
            java.lang.Object r2 = r2.f428c
            com.apple.android.music.model.Language r2 = (com.apple.android.music.model.Language) r2
            if (r2 == 0) goto L59e
            boolean r7 = r2.hasClosedCaptioning()
            goto L59f
        L59e:
            r7 = 0
        L59f:
            if (r7 == 0) goto L5c1
            com.apple.android.music.model.TextBlockDItem r2 = new com.apple.android.music.model.TextBlockDItem
            r2.<init>()
            r4 = 2132019681(0x7f1409e1, float:1.9677704E38)
            java.lang.String r4 = r5.getString(r4)
            r2.setTitle(r4)
            r7 = 1
            r2.setAccessibilityItem(r7)
            r4 = 2132019668(0x7f1409d4, float:1.9677677E38)
            java.lang.String r4 = r5.getString(r4)
            r2.setSubTitle(r4)
            r1.add(r2)
        L5c1:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L5dc
            r2 = 2132019666(0x7f1409d2, float:1.9677673E38)
            java.lang.String r2 = r0.getString(r2)
            com.apple.android.music.model.PageModule r1 = r0.buildSection(r1, r2, r3)
            if (r1 == 0) goto L5dc
            int r2 = r0.extrasBackgroundColor
            r1.setBackgroundColor(r2)
            r9.addCollection(r1)
        L5dc:
            r7 = 0
            goto L5df
        L5de:
            r7 = r11
        L5df:
            com.apple.android.music.model.CollectionItemView r1 = r9.getItemAtIndex(r7)
            int r1 = r1.getContentType()
            r0.mainContentType = r1
            com.apple.android.music.shows.c r1 = new com.apple.android.music.shows.c
            r1.<init>(r9)
            androidx.lifecycle.MutableLiveData r0 = r0.getPageResponse()
            com.apple.android.music.common.T0 r2 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.SUCCESS
            r4 = 0
            r2.<init>(r3, r1, r4)
            r0.postValue(r2)
            return
    }

    private void setBookKeeperTime(com.apple.android.music.model.BaseShow r5, U9.b r6) {
            r4 = this;
            if (r6 == 0) goto L2d
            if (r5 == 0) goto L2d
            boolean r4 = r5.shouldBookmarkPlayPosition()
            if (r4 == 0) goto L2d
            long r0 = r5.getPlaybackDuration()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L2d
            long r0 = r6.f22228b
            r2 = 100
            long r0 = r0 * r2
            long r2 = r5.getPlaybackDuration()
            long r0 = r0 / r2
            int r4 = (int) r0
            r5.setBookMarkPercentage(r4)
            boolean r4 = r5 instanceof com.apple.android.music.model.TvEpisode
            if (r4 == 0) goto L2d
            com.apple.android.music.model.TvEpisode r5 = (com.apple.android.music.model.TvEpisode) r5
            boolean r4 = r6.f22229c
            r5.setHasBeenPlayed(r4)
        L2d:
            return
    }

    private void setBookMarkDataForShow(com.apple.android.music.model.Show r10, java.util.Map<java.lang.String, U9.b> r11) {
            r9 = this;
            int[] r11 = com.apple.android.music.shows.ShowsViewModel.d.f50018c
            com.apple.android.music.model.Show$BrandType r0 = r10.getBrandType()
            int r0 = r0.ordinal()
            r11 = r11[r0]
            r0 = 2132019709(0x7f1409fd, float:1.967776E38)
            r1 = 0
            r2 = 1
            r3 = 0
            if (r11 == r2) goto Lcd
            r4 = 2
            if (r11 == r4) goto L19
            goto L171
        L19:
            java.util.List r11 = r10.getAllSeasons()
            if (r11 == 0) goto L35
            int r4 = r11.size()
            if (r4 <= 0) goto L35
            java.util.Iterator r1 = r11.iterator()
            java.lang.Object r1 = r1.next()
            com.apple.android.music.model.TvSeason r1 = (com.apple.android.music.model.TvSeason) r1
            com.apple.android.music.model.CollectionItemView r1 = r1.getFirstEpisode()
            com.apple.android.music.model.TvEpisode r1 = (com.apple.android.music.model.TvEpisode) r1
        L35:
            if (r11 == 0) goto L7f
            java.util.Iterator r11 = r11.iterator()
            r4 = r3
        L3c:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto L7d
            java.lang.Object r5 = r11.next()
            com.apple.android.music.model.TvSeason r5 = (com.apple.android.music.model.TvSeason) r5
            java.util.List r5 = r5.getAllEpisodes()
            if (r5 == 0) goto L3c
            java.util.Iterator r5 = r5.iterator()
        L52:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L3c
            java.lang.Object r4 = r5.next()
            com.apple.android.music.model.TvEpisode r4 = (com.apple.android.music.model.TvEpisode) r4
            boolean r6 = r4.hasBeenPlayed()
            if (r6 != 0) goto L70
            if (r1 == 0) goto L6d
            int r11 = r1.getBookMarkPercentage()
            if (r11 <= 0) goto L6d
            goto L80
        L6d:
            r2 = r3
            r1 = r4
            goto L80
        L70:
            int r1 = r4.getBookMarkPercentage()
            if (r1 <= 0) goto L78
            r1 = r2
            goto L79
        L78:
            r1 = r3
        L79:
            r8 = r4
            r4 = r1
            r1 = r8
            goto L52
        L7d:
            r2 = r4
            goto L80
        L7f:
            r2 = r3
        L80:
            if (r1 == 0) goto L171
            if (r2 == 0) goto L8c
            java.lang.String r9 = r9.getString(r0)
            r10.setTitleEpisodeBookmark(r9)
            goto Lc9
        L8c:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            int r0 = r1.getSeasonNumber()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r2 = 2132019453(0x7f1408fd, float:1.9677241E38)
            java.lang.String r0 = r9.getString(r2, r0)
            r11.append(r0)
            java.lang.String r0 = ", "
            r11.append(r0)
            int r0 = r1.getTrackNumber()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r2 = 2132018347(0x7f1404ab, float:1.9674998E38)
            java.lang.String r9 = r9.getString(r2, r0)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r10.setTitleEpisodeBookmark(r9)
        Lc9:
            r10.setBookmarkEpisodeToPlay(r1)
            return
        Lcd:
            java.util.List r11 = r10.getAllSeasons()
            if (r11 == 0) goto Le9
            int r4 = r11.size()
            if (r4 <= 0) goto Le9
            java.util.Iterator r1 = r11.iterator()
            java.lang.Object r1 = r1.next()
            com.apple.android.music.model.TvSeason r1 = (com.apple.android.music.model.TvSeason) r1
            com.apple.android.music.model.CollectionItemView r1 = r1.getFirstEpisode()
            com.apple.android.music.model.TvEpisode r1 = (com.apple.android.music.model.TvEpisode) r1
        Le9:
            if (r11 == 0) goto L14a
            java.util.Iterator r11 = r11.iterator()
            r4 = r3
        Lf0:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto L148
            java.lang.Object r5 = r11.next()
            com.apple.android.music.model.TvSeason r5 = (com.apple.android.music.model.TvSeason) r5
            java.util.List r5 = r5.getAllEpisodes()
            if (r5 == 0) goto Lf0
            java.util.Iterator r6 = r5.iterator()
        L106:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lf0
            java.lang.Object r4 = r6.next()
            com.apple.android.music.model.TvEpisode r4 = (com.apple.android.music.model.TvEpisode) r4
            boolean r7 = r4.hasBeenPlayed()
            if (r7 != 0) goto L138
            if (r1 == 0) goto L121
            int r11 = r1.getBookMarkPercentage()
            if (r11 <= 0) goto L121
            goto L14b
        L121:
            int r11 = r4.getEpisodeNumber()
            java.lang.Object r1 = r5.get(r3)
            com.apple.android.music.model.TvEpisode r1 = (com.apple.android.music.model.TvEpisode) r1
            int r1 = r1.getEpisodeNumber()
            if (r11 != r1) goto L136
            r1 = r3
            r3 = r2
        L133:
            r2 = r1
        L134:
            r1 = r4
            goto L14b
        L136:
            r2 = r3
            goto L134
        L138:
            int r1 = r4.getBookMarkPercentage()
            if (r1 <= 0) goto L140
            r1 = r2
            goto L141
        L140:
            r1 = r3
        L141:
            if (r1 == 0) goto L144
            goto L133
        L144:
            r8 = r4
            r4 = r1
            r1 = r8
            goto L106
        L148:
            r2 = r4
            goto L14b
        L14a:
            r2 = r3
        L14b:
            if (r1 == 0) goto L171
            if (r2 == 0) goto L157
            java.lang.String r9 = r9.getString(r0)
            r10.setTitleEpisodeBookmark(r9)
            goto L16e
        L157:
            if (r3 == 0) goto L164
            r11 = 2132019706(0x7f1409fa, float:1.9677754E38)
            java.lang.String r9 = r9.getString(r11)
            r10.setTitleEpisodeBookmark(r9)
            goto L16e
        L164:
            r11 = 2132019707(0x7f1409fb, float:1.9677756E38)
            java.lang.String r9 = r9.getString(r11)
            r10.setTitleEpisodeBookmark(r9)
        L16e:
            r10.setBookmarkEpisodeToPlay(r1)
        L171:
            return
    }

    private void setBookkeeperData(java.util.Map<java.lang.String, U9.b> r1) {
            r0 = this;
            r0.bookkeeperData = r1
            return
    }

    private void setResponse(com.apple.android.music.model.ShowsGroupingPageResponse r1) {
            r0 = this;
            r0.showsGroupingPageResponse = r1
            return
    }

    private void setTitle(java.lang.String r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.titleLiveData
            r0.setValue(r1)
            return
    }

    private void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    private java.util.HashMap<com.apple.android.music.model.TvEpisode.VideoSubType, java.util.List<com.apple.android.music.model.TvEpisode>> sortEpisodes(java.util.Collection<com.apple.android.music.model.TvEpisode> r9, com.apple.android.music.model.Show r10, com.apple.android.music.model.TvSeason r11, int r12, java.util.Map<java.lang.String, U9.b> r13) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
        L13:
            boolean r3 = r9.hasNext()
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L5f
            java.lang.Object r3 = r9.next()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            com.apple.android.music.model.TvEpisode r3 = (com.apple.android.music.model.TvEpisode) r3
            com.apple.android.music.model.Show$BrandType r6 = r10.getBrandType()
            r3.setEditorBrandType(r6)
            com.apple.android.music.model.TvEpisode$VideoSubType r6 = r3.getVideoSubType()
            int r7 = r11.getSeasonNumber()
            r3.setSeasonNumber(r7)
            java.lang.String r7 = r8.getSecondarySubtitleTvEpisodes(r3, r4)
            r3.setSecondarySubTitle(r7)
            int[] r7 = com.apple.android.music.shows.ShowsViewModel.d.f50017b
            int r6 = r6.ordinal()
            r6 = r7[r6]
            if (r6 == r5) goto L5b
            r7 = 2
            if (r6 == r7) goto L51
            r4 = 3
            if (r6 == r4) goto L4d
            goto L13
        L4d:
            r2.add(r3)
            goto L13
        L51:
            if (r12 <= r5) goto L54
            r4 = r5
        L54:
            r3.setMultipleSeasons(r4)
            r1.add(r3)
            goto L13
        L5b:
            r0.add(r3)
            goto L13
        L5f:
            int[] r9 = com.apple.android.music.shows.ShowsViewModel.d.f50018c
            com.apple.android.music.model.Show$BrandType r10 = r10.getBrandType()
            int r10 = r10.ordinal()
            r9 = r9[r10]
            if (r9 == r5) goto L6f
            r9 = r4
            goto L70
        L6f:
            r9 = r5
        L70:
            r8.sortSeason(r0, r5)
            r8.sortSeason(r1, r9)
            r8.sortSeason(r2, r4)
            java.util.Iterator r9 = r1.iterator()
        L7d:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L97
            java.lang.Object r10 = r9.next()
            com.apple.android.music.model.TvEpisode r10 = (com.apple.android.music.model.TvEpisode) r10
            java.lang.String r11 = r10.getId()
            java.lang.Object r11 = r13.get(r11)
            U9.b r11 = (U9.b) r11
            r8.setBookKeeperTime(r10, r11)
            goto L7d
        L97:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            com.apple.android.music.model.TvEpisode$VideoSubType r9 = com.apple.android.music.model.TvEpisode.VideoSubType.TRAILER
            r8.put(r9, r0)
            com.apple.android.music.model.TvEpisode$VideoSubType r9 = com.apple.android.music.model.TvEpisode.VideoSubType.EPISODE
            r8.put(r9, r1)
            com.apple.android.music.model.TvEpisode$VideoSubType r9 = com.apple.android.music.model.TvEpisode.VideoSubType.SEASONBONUS
            r8.put(r9, r2)
            return r8
    }

    private void sortSeason(java.util.List r1, boolean r2) {
            r0 = this;
            com.apple.android.music.shows.ShowsViewModel$c r0 = new com.apple.android.music.shows.ShowsViewModel$c
            r0.<init>(r2)
            java.util.Collections.sort(r1, r0)
            return
    }

    public int getMainContentType() {
            r0 = this;
            int r0 = r0.mainContentType
            return r0
    }

    public com.apple.android.music.model.ShowsGroupingPageResponse getResponse() {
            r0 = this;
            com.apple.android.music.model.ShowsGroupingPageResponse r0 = r0.showsGroupingPageResponse
            return r0
    }

    public java.lang.String getTitle() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.titleLiveData
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.String> getTitleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.titleLiveData
            return r0
    }

    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public boolean hasSeasons() {
            r0 = this;
            boolean r0 = r0.hasSeasons
            return r0
    }

    public void init(android.os.Bundle r4) {
            r3 = this;
            java.lang.String r0 = "titleOfPage"
            if (r4 == 0) goto L1b
            java.lang.String r1 = "url"
            java.lang.String r2 = r4.getString(r1)
            if (r2 == 0) goto L1b
            java.lang.String r1 = r4.getString(r1)
            r3.setUrl(r1)
            java.lang.String r4 = r4.getString(r0)
            r3.setTitle(r4)
            return
        L1b:
            if (r4 == 0) goto L33
            java.lang.String r1 = "adamId"
            java.lang.String r2 = r4.getString(r1)
            if (r2 == 0) goto L33
            java.lang.String r1 = r4.getString(r1)
            r3.fetchShowId(r1)
            java.lang.String r4 = r4.getString(r0)
            r3.setTitle(r4)
        L33:
            return
    }

    public boolean isEpisode() {
            r0 = this;
            boolean r0 = r0.isEpisode
            return r0
    }

    public void loadDataFromServer() {
            r6 = this;
            com.apple.android.music.model.ShowsGroupingPageResponse r0 = r6.getResponse()
            if (r0 == 0) goto L10
            java.util.Map r0 = r6.getBookkeeperData()
            if (r0 == 0) goto L10
            r6.processResponse(r6)
            return
        L10:
            Ah.a r0 = r6.getCompositeDisposable()
            java.lang.String r1 = r6.url
            java.lang.Class<com.apple.android.music.model.ShowsGroupingPageResponse> r2 = com.apple.android.music.model.ShowsGroupingPageResponse.class
            r3 = 0
            Mh.m r1 = p224kb.C5252f.a(r1, r3, r3, r2)
            com.apple.android.music.shows.ShowsViewModel$b r2 = new com.apple.android.music.shows.ShowsViewModel$b
            r2.<init>(r6)
            Mh.i r1 = r1.f(r2)
            com.apple.android.music.shows.ShowsViewModel$a r2 = new com.apple.android.music.shows.ShowsViewModel$a
            r2.<init>(r6)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            J4.G0 r4 = new J4.G0
            r5 = 6
            r4.<init>(r6, r5)
            r3.f40435a = r4
            com.apple.android.music.common.D0$a r6 = r3.a()
            Hh.f r6 = r1.j(r2, r6)
            r0.c(r6)
            return
    }

    public void setCastCrewTextAppearanceSpans(android.text.style.TextAppearanceSpan r1, android.text.style.TextAppearanceSpan r2) {
            r0 = this;
            r0.castCrewSubtitleTextAppearanceSpan = r1
            r0.castCrewValuesTextAppearanceSpan = r2
            return
    }

    public void setExtrasBackgroundColor(int r1) {
            r0 = this;
            r0.extrasBackgroundColor = r1
            return
    }

    public void setRecommendationId(java.lang.String r1) {
            r0 = this;
            r0.recommendationId = r1
            return
    }
}
