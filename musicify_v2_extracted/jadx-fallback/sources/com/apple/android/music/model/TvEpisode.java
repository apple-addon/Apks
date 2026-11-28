package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TvEpisode extends com.apple.android.music.model.BaseShow {
    private static final float IMAGE_ASPECT_RATIO = 1.7777778f;
    private com.apple.android.music.model.Show.BrandType brandType;
    private java.lang.String episodeSecondarySubTitle;
    private java.lang.String episodeTypeDisplayName;
    private boolean hasBeenPlayed;
    private boolean multipleSeasons;

    @com.google.gson.annotations.SerializedName("screenshots")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter.class)
    protected java.lang.String screenshots;
    private int seasonNumber;
    private java.lang.String subTitle;

    @com.google.gson.annotations.SerializedName("videoSubType")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.TvEpisodeSubTypeAdapter.class)
    private com.apple.android.music.model.TvEpisode.VideoSubType videoSubType;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum VideoSubType extends java.lang.Enum<com.apple.android.music.model.TvEpisode.VideoSubType> {
        private static final /* synthetic */ com.apple.android.music.model.TvEpisode.VideoSubType[] $VALUES = null;
        public static final com.apple.android.music.model.TvEpisode.VideoSubType EPISODE = null;
        public static final com.apple.android.music.model.TvEpisode.VideoSubType EPISODEBONUS = null;
        public static final com.apple.android.music.model.TvEpisode.VideoSubType NONE = null;
        public static final com.apple.android.music.model.TvEpisode.VideoSubType SEASONBONUS = null;
        public static final com.apple.android.music.model.TvEpisode.VideoSubType TRAILER = null;
        private java.lang.String videoSubtype;

        private static /* synthetic */ com.apple.android.music.model.TvEpisode.VideoSubType[] $values() {
                com.apple.android.music.model.TvEpisode$VideoSubType r0 = com.apple.android.music.model.TvEpisode.VideoSubType.TRAILER
                com.apple.android.music.model.TvEpisode$VideoSubType r1 = com.apple.android.music.model.TvEpisode.VideoSubType.EPISODE
                com.apple.android.music.model.TvEpisode$VideoSubType r2 = com.apple.android.music.model.TvEpisode.VideoSubType.EPISODEBONUS
                com.apple.android.music.model.TvEpisode$VideoSubType r3 = com.apple.android.music.model.TvEpisode.VideoSubType.SEASONBONUS
                com.apple.android.music.model.TvEpisode$VideoSubType r4 = com.apple.android.music.model.TvEpisode.VideoSubType.NONE
                com.apple.android.music.model.TvEpisode$VideoSubType[] r0 = new com.apple.android.music.model.TvEpisode.VideoSubType[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.model.TvEpisode$VideoSubType r0 = new com.apple.android.music.model.TvEpisode$VideoSubType
                r1 = 0
                java.lang.String r2 = "tvtrailer"
                java.lang.String r3 = "TRAILER"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.TvEpisode.VideoSubType.TRAILER = r0
                com.apple.android.music.model.TvEpisode$VideoSubType r0 = new com.apple.android.music.model.TvEpisode$VideoSubType
                r1 = 1
                java.lang.String r2 = "episode"
                java.lang.String r3 = "EPISODE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.TvEpisode.VideoSubType.EPISODE = r0
                com.apple.android.music.model.TvEpisode$VideoSubType r0 = new com.apple.android.music.model.TvEpisode$VideoSubType
                r1 = 2
                java.lang.String r2 = "episodebonus"
                java.lang.String r3 = "EPISODEBONUS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.TvEpisode.VideoSubType.EPISODEBONUS = r0
                com.apple.android.music.model.TvEpisode$VideoSubType r0 = new com.apple.android.music.model.TvEpisode$VideoSubType
                r1 = 3
                java.lang.String r2 = "seasonbonus"
                java.lang.String r3 = "SEASONBONUS"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.TvEpisode.VideoSubType.SEASONBONUS = r0
                com.apple.android.music.model.TvEpisode$VideoSubType r0 = new com.apple.android.music.model.TvEpisode$VideoSubType
                r1 = 4
                java.lang.String r2 = "none"
                java.lang.String r3 = "NONE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.TvEpisode.VideoSubType.NONE = r0
                com.apple.android.music.model.TvEpisode$VideoSubType[] r0 = $values()
                com.apple.android.music.model.TvEpisode.VideoSubType.$VALUES = r0
                return
        }

        private VideoSubType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.videoSubtype = r3
                return
        }

        public static com.apple.android.music.model.TvEpisode.VideoSubType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.TvEpisode$VideoSubType> r0 = com.apple.android.music.model.TvEpisode.VideoSubType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.TvEpisode$VideoSubType r1 = (com.apple.android.music.model.TvEpisode.VideoSubType) r1
                return r1
        }

        public static com.apple.android.music.model.TvEpisode.VideoSubType[] values() {
                com.apple.android.music.model.TvEpisode$VideoSubType[] r0 = com.apple.android.music.model.TvEpisode.VideoSubType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.TvEpisode$VideoSubType[] r0 = (com.apple.android.music.model.TvEpisode.VideoSubType[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.videoSubtype
                return r0
        }
    }

    public TvEpisode() {
            r1 = this;
            r0 = 27
            r1.<init>(r0)
            com.apple.android.music.model.TvEpisode$VideoSubType r0 = com.apple.android.music.model.TvEpisode.VideoSubType.EPISODE
            r1.videoSubType = r0
            return
    }

    public com.apple.android.music.model.Show.BrandType getBrandType() {
            r0 = this;
            com.apple.android.music.model.Show$BrandType r0 = r0.brandType
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 27
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.storeDescription
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getStandardNotes()
            return r1
        L9:
            java.lang.String r1 = super.getDescription()
            return r1
    }

    public int getEpisodeNumber() {
            r0 = this;
            int r0 = r0.trackNumber
            return r0
    }

    public java.lang.String getEpisodeTypeDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.episodeTypeDisplayName
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            r0 = 1071877689(0x3fe38e39, float:1.7777778)
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r1 = this;
            java.lang.String r0 = r1.screenshots
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r1 = super.getImageUrl()
            return r1
    }

    public int getSeasonNumber() {
            r0 = this;
            int r0 = r0.seasonNumber
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondaryImageUrl() {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.artwork
            if (r0 == 0) goto L7
            java.lang.String r0 = r0.url
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r0 = this;
            java.lang.String r0 = r0.episodeSecondarySubTitle
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public com.apple.android.music.model.TvEpisode.VideoSubType getVideoSubType() {
            r0 = this;
            com.apple.android.music.model.TvEpisode$VideoSubType r0 = r0.videoSubType
            return r0
    }

    public boolean hasBeenPlayed() {
            r0 = this;
            boolean r0 = r0.hasBeenPlayed
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean isMultipleSeasons() {
            r0 = this;
            boolean r0 = r0.multipleSeasons
            return r0
    }

    public void setEditorBrandType(com.apple.android.music.model.Show.BrandType r1) {
            r0 = this;
            r0.brandType = r1
            return
    }

    public void setEpisodeTypeDisplayName(java.lang.String r1) {
            r0 = this;
            r0.episodeTypeDisplayName = r1
            return
    }

    public void setHasBeenPlayed(boolean r1) {
            r0 = this;
            r0.hasBeenPlayed = r1
            return
    }

    public void setMultipleSeasons(boolean r1) {
            r0 = this;
            r0.multipleSeasons = r1
            return
    }

    public void setSeasonNumber(int r1) {
            r0 = this;
            r0.seasonNumber = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setSecondarySubTitle(java.lang.String r1) {
            r0 = this;
            r0.episodeSecondarySubTitle = r1
            return
    }
}
