package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Show extends com.apple.android.music.model.BaseShow {

    @com.google.gson.annotations.SerializedName("iTunesBrandType")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ShowBrandTypeAdapter.class)
    private com.apple.android.music.model.Show.BrandType brandType;
    private java.lang.String computedGenreName;
    private java.lang.String computedReleaseDate;

    @com.google.gson.annotations.SerializedName("episodeCount")
    private int episodeCount;

    @com.google.gson.annotations.SerializedName("hasHD")
    private boolean hasHD;

    @com.google.gson.annotations.SerializedName("languageAttributes")
    private java.util.List<com.apple.android.music.model.Language> languageAttributes;

    @com.google.gson.annotations.SerializedName("children")
    private java.util.Map<java.lang.String, com.apple.android.music.model.TvSeason> seasonMap;
    private java.lang.String subTitle;
    private java.util.List<com.apple.android.music.model.TvSeason> tvSeasonList;


    /* JADX INFO: compiled from: MusicApp */
    public static final enum BrandType extends java.lang.Enum<com.apple.android.music.model.Show.BrandType> {
        private static final /* synthetic */ com.apple.android.music.model.Show.BrandType[] $VALUES = null;
        public static final com.apple.android.music.model.Show.BrandType LINEAR = null;
        public static final com.apple.android.music.model.Show.BrandType NONE = null;
        public static final com.apple.android.music.model.Show.BrandType NONLINEAR = null;
        private java.lang.String showBrandType;

        private static /* synthetic */ com.apple.android.music.model.Show.BrandType[] $values() {
                com.apple.android.music.model.Show$BrandType r0 = com.apple.android.music.model.Show.BrandType.NONLINEAR
                com.apple.android.music.model.Show$BrandType r1 = com.apple.android.music.model.Show.BrandType.LINEAR
                com.apple.android.music.model.Show$BrandType r2 = com.apple.android.music.model.Show.BrandType.NONE
                com.apple.android.music.model.Show$BrandType[] r0 = new com.apple.android.music.model.Show.BrandType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.model.Show$BrandType r0 = new com.apple.android.music.model.Show$BrandType
                r1 = 0
                java.lang.String r2 = "Non-Linear"
                java.lang.String r3 = "NONLINEAR"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.Show.BrandType.NONLINEAR = r0
                com.apple.android.music.model.Show$BrandType r0 = new com.apple.android.music.model.Show$BrandType
                r1 = 1
                java.lang.String r2 = "Linear"
                java.lang.String r3 = "LINEAR"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.Show.BrandType.LINEAR = r0
                com.apple.android.music.model.Show$BrandType r0 = new com.apple.android.music.model.Show$BrandType
                r1 = 2
                java.lang.String r2 = "None"
                java.lang.String r3 = "NONE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.Show.BrandType.NONE = r0
                com.apple.android.music.model.Show$BrandType[] r0 = $values()
                com.apple.android.music.model.Show.BrandType.$VALUES = r0
                return
        }

        private BrandType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.showBrandType = r3
                return
        }

        public static com.apple.android.music.model.Show.BrandType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.Show$BrandType> r0 = com.apple.android.music.model.Show.BrandType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.Show$BrandType r1 = (com.apple.android.music.model.Show.BrandType) r1
                return r1
        }

        public static com.apple.android.music.model.Show.BrandType[] values() {
                com.apple.android.music.model.Show$BrandType[] r0 = com.apple.android.music.model.Show.BrandType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.Show$BrandType[] r0 = (com.apple.android.music.model.Show.BrandType[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.showBrandType
                return r0
        }
    }

    public Show() {
            r1 = this;
            r0 = 33
            r1.<init>(r0)
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.seasonMap = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.languageAttributes = r0
            r1.tvSeasonList = r0
            return
    }

    private void computeMetaData() {
            r2 = this;
            java.util.List<com.apple.android.music.model.TvSeason> r0 = r2.tvSeasonList
            int r0 = r0.size()
            if (r0 <= 0) goto L19
            com.apple.android.music.model.TvSeason r0 = r2.getFirstSeason()
            java.lang.String r1 = r0.getReleaseDate()
            r2.computedReleaseDate = r1
            java.lang.String r0 = r0.getCopyright()
            r2.setCopyright(r0)
        L19:
            com.apple.android.music.model.TvSeason r0 = r2.getLatestSeason()
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.getGenreName()
            r2.computedGenreName = r0
        L25:
            return
    }

    private com.apple.android.music.model.TvSeason getFirstSeason() {
            r1 = this;
            java.util.List<com.apple.android.music.model.TvSeason> r0 = r1.tvSeasonList
            int r0 = r0.size()
            if (r0 <= 0) goto L12
            java.util.List<com.apple.android.music.model.TvSeason> r1 = r1.tvSeasonList
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.model.TvSeason r1 = (com.apple.android.music.model.TvSeason) r1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public java.util.List<com.apple.android.music.model.TvSeason> getAllSeasons() {
            r0 = this;
            java.util.List<com.apple.android.music.model.TvSeason> r0 = r0.tvSeasonList
            return r0
    }

    public com.apple.android.music.model.Show.BrandType getBrandType() {
            r0 = this;
            com.apple.android.music.model.Show$BrandType r0 = r0.brandType
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow
    public java.lang.String getComputedGenreName() {
            r0 = this;
            java.lang.String r0 = r0.computedGenreName
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow
    public java.lang.String getComputedReleaseDate() {
            r0 = this;
            java.lang.String r0 = r0.computedReleaseDate
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 33
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public java.lang.String getCopyright() {
            r2 = this;
            java.lang.String r0 = super.getCopyright()
            if (r0 != 0) goto L15
            com.apple.android.music.model.TvSeason r1 = r2.getFirstSeason()
            if (r1 == 0) goto L15
            com.apple.android.music.model.TvSeason r2 = r2.getFirstSeason()
            java.lang.String r2 = r2.getCopyright()
            return r2
        L15:
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getStandardNotes()
            return r1
        L9:
            java.lang.String r1 = super.getDescription()
            return r1
    }

    public int getEpisodeCount() {
            r1 = this;
            int r0 = r1.episodeCount
            if (r0 <= 0) goto L5
            return r0
        L5:
            int r1 = r1.getItemCount()
            return r1
    }

    @Override // com.apple.android.music.model.BaseShow
    public com.apple.android.music.model.ShowsAndMoviesLanguages getLanguages() {
            r1 = this;
            com.apple.android.music.model.ShowsAndMoviesLanguages r0 = new com.apple.android.music.model.ShowsAndMoviesLanguages
            r0.<init>()
            java.util.List<com.apple.android.music.model.Language> r1 = r1.languageAttributes
            r0.setLanguageFromShows(r1)
            return r0
    }

    public com.apple.android.music.model.TvSeason getLatestSeason() {
            r1 = this;
            java.util.List<com.apple.android.music.model.TvSeason> r0 = r1.tvSeasonList
            int r0 = r0.size()
            if (r0 <= 0) goto L12
            java.util.List<com.apple.android.music.model.TvSeason> r1 = r1.tvSeasonList
            r0 = 1
            java.lang.Object r1 = J3.C1366x.b(r0, r1)
            com.apple.android.music.model.TvSeason r1 = (com.apple.android.music.model.TvSeason) r1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.TvSeason> getSeasons() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.TvSeason> r0 = r0.seasonMap
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.getComputedGenreName()
            if (r1 == 0) goto L1c
            java.lang.String r1 = r2.getComputedGenreName()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L1c
            java.lang.String r1 = r2.getComputedGenreName()
            r0.append(r1)
        L1c:
            java.lang.String r1 = r2.getComputedReleaseDate()
            if (r1 == 0) goto L34
            int r1 = r0.length()
            if (r1 <= 0) goto L2d
            java.lang.String r1 = " • "
            r0.append(r1)
        L2d:
            java.lang.String r2 = r2.getComputedReleaseDate()
            r0.append(r2)
        L34:
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r1 = this;
            java.lang.String r0 = r1.subTitle
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r1 = r1.getTagline()
            return r1
    }

    public java.lang.String getTagline() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getTagline()
            return r1
        L9:
            java.lang.String r1 = super.getShortDescription()
            return r1
    }

    @Override // com.apple.android.music.model.BaseShow
    public boolean hasHD() {
            r0 = this;
            boolean r0 = r0.hasHD
            return r0
    }

    public boolean isClosedCaptioned() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setArtistName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subTitle = r1
            return
    }

    public void setTvSeasonList(java.util.List<com.apple.android.music.model.TvSeason> r2) {
            r1 = this;
            r1.tvSeasonList = r2
            int r0 = r2.size()
            if (r0 <= 0) goto L13
            com.apple.android.music.model.Show$1 r0 = new com.apple.android.music.model.Show$1
            r0.<init>(r1)
            java.util.Collections.sort(r2, r0)
            r1.computeMetaData()
        L13:
            return
    }
}
