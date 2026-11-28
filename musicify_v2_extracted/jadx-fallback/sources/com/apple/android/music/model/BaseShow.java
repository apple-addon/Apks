package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseShow extends com.apple.android.music.model.BasePlaybackItem {
    protected static final java.text.Format AIRDATE_DATE_FORMAT = null;
    protected static final java.text.Format RELEASE_YEAR_FORMAT = null;
    public int bookMarkPercentage;
    private com.apple.android.music.model.CollectionItemView bookmarkEpisodeToPlay;

    @com.google.gson.annotations.SerializedName("credits")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.CreditsTypeAdapter.class)
    private java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> credits;
    private java.lang.String durationInMins;
    private java.lang.String extraInfo;

    @com.google.gson.annotations.SerializedName("genreNames")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenreNamesTypeAdapter.class)
    private java.lang.String genreName;
    private boolean hasCC;
    private com.apple.android.music.model.ShowsAndMoviesLanguages languages;

    @com.google.gson.annotations.SerializedName("playlistIds")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContentIdAdapter.class)
    private java.util.List<java.lang.String> playlistIds;

    @com.google.gson.annotations.SerializedName("description")
    @com.google.gson.annotations.Expose
    protected com.apple.android.music.model.Notes storeDescription;

    @com.google.gson.annotations.SerializedName("studioName")
    protected java.lang.String studioName;
    private java.lang.String subtitle;
    private java.lang.String titleEpisodeBookmark;

    static {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy"
            r0.<init>(r1)
            com.apple.android.music.model.BaseShow.RELEASE_YEAR_FORMAT = r0
            r0 = 1
            java.text.DateFormat r0 = java.text.DateFormat.getDateInstance(r0)
            com.apple.android.music.model.BaseShow.AIRDATE_DATE_FORMAT = r0
            return
    }

    public BaseShow(int r1) {
            r0 = this;
            r0.<init>(r1)
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.playlistIds = r1
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.credits = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem
    public java.lang.String getAssetRootDir() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public java.lang.String getAssetUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getBookMarkPercentage() {
            r0 = this;
            int r0 = r0.bookMarkPercentage
            return r0
    }

    public com.apple.android.music.model.CollectionItemView getBookmarkEpisodeToPlay() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.bookmarkEpisodeToPlay
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public long getCloudId() {
            r2 = this;
            long r0 = r2.cloudId
            return r0
    }

    public java.lang.String getComputedGenreName() {
            r0 = this;
            java.lang.String r0 = r0.getGenreName()
            return r0
    }

    public java.lang.String getComputedReleaseDate() {
            r1 = this;
            java.util.Date r1 = r1.releaseDate
            if (r1 == 0) goto Lb
            java.text.Format r0 = com.apple.android.music.model.BaseShow.AIRDATE_DATE_FORMAT
            java.lang.String r1 = r0.format(r1)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BasePlaybackItem
    public com.apple.android.music.model.ContentRating getContentRating() {
            r0 = this;
            com.apple.android.music.model.ContentRating r0 = r0.contentRating
            return r0
    }

    public java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> getCredits() {
            r0 = this;
            java.util.Map<java.lang.String, java.util.List<com.apple.android.music.model.Link>> r0 = r0.credits
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.storeDescription
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.getStandardNotes()
            if (r0 == 0) goto L11
            com.apple.android.music.model.Notes r1 = r1.storeDescription
            java.lang.String r1 = r1.getStandardNotes()
            return r1
        L11:
            com.apple.android.music.model.Notes r1 = r1.storeDescription
            java.lang.String r1 = r1.getShortNotes()
            return r1
        L18:
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.getShortNotes()
            if (r0 == 0) goto L29
            com.apple.android.music.model.Notes r1 = r1.notes
            java.lang.String r1 = r1.getShortNotes()
            return r1
        L29:
            java.lang.String r1 = ""
            return r1
    }

    public java.lang.String getDurationInMins() {
            r0 = this;
            java.lang.String r0 = r0.durationInMins
            return r0
    }

    public java.lang.String getExtraInfo() {
            r0 = this;
            java.lang.String r0 = r0.extraInfo
            return r0
    }

    public java.lang.String getGenreName() {
            r0 = this;
            java.lang.String r0 = r0.genreName
            return r0
    }

    public java.lang.String getGenreYearDescription() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.genreName
            if (r1 == 0) goto L14
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L14
            java.lang.String r1 = r2.genreName
            r0.append(r1)
        L14:
            java.util.Date r1 = r2.releaseDate
            if (r1 == 0) goto L2a
            int r1 = r0.length()
            if (r1 <= 0) goto L23
            java.lang.String r1 = " • "
            r0.append(r1)
        L23:
            java.lang.String r2 = r2.getReleaseDate()
            r0.append(r2)
        L2a:
            java.lang.String r2 = r0.toString()
            return r2
    }

    public com.apple.android.music.model.ShowsAndMoviesLanguages getLanguages() {
            r0 = this;
            com.apple.android.music.model.ShowsAndMoviesLanguages r0 = r0.languages
            return r0
    }

    public java.util.List<java.lang.String> getPlaylistIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.playlistIds
            return r0
    }

    public java.lang.String getRatingName() {
            r0 = this;
            com.apple.android.music.model.ContentRating r0 = r0.contentRating
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getName()
            return r0
        L9:
            java.lang.String r0 = "NR"
            return r0
    }

    public java.lang.String getReleaseDate() {
            r1 = this;
            java.util.Date r1 = r1.releaseDate
            if (r1 == 0) goto Lb
            java.text.Format r0 = com.apple.android.music.model.BaseShow.RELEASE_YEAR_FORMAT
            java.lang.String r1 = r0.format(r1)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r0 = this;
            java.lang.String r0 = r0.getGenreYearDescription()
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getStudioName() {
            r0 = this;
            java.lang.String r0 = r0.studioName
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r1 = this;
            java.lang.String r0 = r1.subtitle
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r1 = r1.artistName
            return r1
    }

    public java.lang.String getTitleEpisodeBookmark() {
            r0 = this;
            java.lang.String r0 = r0.titleEpisodeBookmark
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public int getTrackNumber() {
            r0 = this;
            int r0 = r0.trackNumber
            return r0
    }

    public boolean hasCC() {
            r0 = this;
            boolean r0 = r0.hasCC
            return r0
    }

    public boolean hasHD() {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            boolean r0 = r0.hasHD
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void setBookMarkPercentage(int r1) {
            r0 = this;
            r0.bookMarkPercentage = r1
            r1 = 46
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setBookmarkEpisodeToPlay(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0.bookmarkEpisodeToPlay = r1
            return
    }

    public void setDurationInMins(java.lang.String r1) {
            r0 = this;
            r0.durationInMins = r1
            return
    }

    public void setExtraInfo(java.lang.String r1) {
            r0 = this;
            r0.extraInfo = r1
            return
    }

    public void setHasCC(boolean r1) {
            r0 = this;
            r0.hasCC = r1
            return
    }

    public void setLanguages(com.apple.android.music.model.ShowsAndMoviesLanguages r1) {
            r0 = this;
            r0.languages = r1
            return
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public void setPlaybackDuration(long r1) {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            r0.duration = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subtitle = r1
            return
    }

    public void setTitleEpisodeBookmark(java.lang.String r1) {
            r0 = this;
            r0.titleEpisodeBookmark = r1
            return
    }
}
