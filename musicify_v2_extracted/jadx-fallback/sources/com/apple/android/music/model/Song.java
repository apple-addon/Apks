package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Song extends com.apple.android.music.model.BasePlaybackItem {
    private static final java.text.Format RELEASE_YEAR_FORMAT = null;

    @com.google.gson.annotations.SerializedName("attribution")
    public java.lang.String attribution;
    private com.apple.android.music.model.Link composer;
    private java.lang.String composerName;
    private java.util.Map<java.lang.String, java.lang.Object> editorialVideos;
    public boolean hasCredits;

    @com.google.gson.annotations.SerializedName("isContinuousPlayback")
    public boolean isContinuousPlayback;

    @com.google.gson.annotations.SerializedName("isCompilation")
    public java.lang.Boolean isParentCompilation;

    @com.google.gson.annotations.SerializedName("isVocalAttenuationAllowed")
    public boolean isVocalAttenuationAllowed;
    private int movementCount;

    @com.google.gson.annotations.SerializedName("movementName")
    public java.lang.String movementName;
    private int movementNumber;
    private java.lang.String pieceId;

    @com.google.gson.annotations.SerializedName("showComposer")
    private boolean showComposer;
    private int showWorkAsDisplayName;
    private java.lang.String subTitle;
    private java.lang.String workArtistName;

    @com.google.gson.annotations.SerializedName("workName")
    public java.lang.String workName;

    static {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy"
            r0.<init>(r1)
            com.apple.android.music.model.Song.RELEASE_YEAR_FORMAT = r0
            return
    }

    public Song() {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            return
    }

    public Song(int r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = -1
            r0.showWorkAsDisplayName = r1
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.editorialVideos = r1
            return
    }

    public java.lang.String getAttribution() {
            r0 = this;
            java.lang.String r0 = r0.attribution
            return r0
    }

    public java.lang.String getComposerName() {
            r1 = this;
            java.lang.String r0 = r1.composerName
            if (r0 == 0) goto L5
            return r0
        L5:
            com.apple.android.music.model.Link r1 = r1.composer
            if (r1 == 0) goto Le
            java.lang.String r1 = r1.getTitle()
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r3 = this;
            java.lang.String r0 = r3.pieceId
            r1 = 36
            if (r0 == 0) goto Lf
            java.lang.String r2 = "0"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto Lf
            return r1
        Lf:
            java.lang.String r0 = r3.workName
            if (r0 == 0) goto L22
            int r0 = r3.showWorkAsDisplayName
            if (r0 != 0) goto L18
            goto L22
        L18:
            java.lang.String r0 = r3.movementName
            if (r0 == 0) goto L1d
            return r1
        L1d:
            int r3 = super.getContentType()
            return r3
        L22:
            int r3 = super.getContentType()
            return r3
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r1 = this;
            boolean r0 = r1.showComposer
            if (r0 == 0) goto Ld
            com.apple.android.music.model.Link r0 = r1.composer
            if (r0 == 0) goto Ld
            java.lang.String r1 = r0.getTitle()
            return r1
        Ld:
            java.lang.String r1 = r1.composerName
            return r1
    }

    public java.util.Map<java.lang.String, java.lang.Object> getEditorialVideos() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.editorialVideos
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
    }

    public int getMovementCount() {
            r0 = this;
            int r0 = r0.movementCount
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getMovementName() {
            r0 = this;
            java.lang.String r0 = r0.movementName
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getMovementNumber() {
            r0 = this;
            int r0 = r0.movementNumber
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getPieceId() {
            r0 = this;
            java.lang.String r0 = r0.pieceId
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPosition() {
            r2 = this;
            int r0 = r2.contentType
            r1 = 1
            if (r0 != r1) goto La
            int r2 = super.getPosition()
            return r2
        La:
            r1 = 35
            if (r0 != r1) goto L19
            java.lang.String r0 = r2.movementName
            if (r0 != 0) goto L17
            int r2 = super.getPosition()
            return r2
        L17:
            r2 = 0
            return r2
        L19:
            int r2 = super.getPosition()
            return r2
    }

    public java.lang.String getReleaseYear() {
            r1 = this;
            java.util.Date r1 = r1.releaseDate
            if (r1 == 0) goto Lb
            java.text.Format r0 = com.apple.android.music.model.Song.RELEASE_YEAR_FORMAT
            java.lang.String r1 = r0.format(r1)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r2 = this;
            java.lang.String r0 = super.getSecondarySubTitle()
            if (r0 != 0) goto L39
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.collectionName
            if (r1 == 0) goto L1a
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L1a
            java.lang.String r1 = r2.collectionName
            r0.append(r1)
        L1a:
            java.util.Date r1 = r2.releaseDate
            if (r1 == 0) goto L34
            int r1 = r0.length()
            if (r1 <= 0) goto L29
            java.lang.String r1 = " • "
            r0.append(r1)
        L29:
            java.text.Format r1 = com.apple.android.music.model.Song.RELEASE_YEAR_FORMAT
            java.util.Date r2 = r2.releaseDate
            java.lang.String r2 = r1.format(r2)
            r0.append(r2)
        L34:
            java.lang.String r2 = r0.toString()
            return r2
        L39:
            java.lang.String r2 = super.getSecondarySubTitle()
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getShowWorkAsDisplayName() {
            r0 = this;
            int r0 = r0.showWorkAsDisplayName
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r1 = this;
            java.lang.String r0 = r1.subTitle
            if (r0 != 0) goto L7
            java.lang.String r1 = r1.artistName
            return r1
        L7:
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getWorkArtistName() {
            r0 = this;
            java.lang.String r0 = r0.workArtistName
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getWorkName() {
            r0 = this;
            java.lang.String r0 = r0.workName
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isClassical() {
            r0 = this;
            java.lang.String r0 = r0.workName
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean isContinuousPlayback() {
            r0 = this;
            boolean r0 = r0.isContinuousPlayback
            return r0
    }

    public boolean isShowComposer() {
            r0 = this;
            boolean r0 = r0.showComposer
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean isVocalAttenuationAllowed() {
            r0 = this;
            boolean r0 = r0.isVocalAttenuationAllowed
            return r0
    }

    public void setAttribution(java.lang.String r1) {
            r0 = this;
            r0.attribution = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDescription(java.lang.String r1) {
            r0 = this;
            r0.composerName = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean r2) {
            r1 = this;
            boolean r0 = r1.isDownloaded()
            if (r0 == r2) goto Ld
            super.setDownloaded(r2)
            r2 = 0
            r1.notifyPropertyChanged(r2)
        Ld:
            return
    }

    public void setEditorialVideos(java.util.Map<java.lang.String, java.lang.Object> r1) {
            r0 = this;
            r0.editorialVideos = r1
            return
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public void setIsContinuousPlayback(boolean r1) {
            r0 = this;
            r0.isContinuousPlayback = r1
            return
    }

    public void setIsParentCompilation(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.isParentCompilation = r1
            return
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public void setIsVocalAttenuationAllowed(boolean r1) {
            r0 = this;
            r0.isVocalAttenuationAllowed = r1
            return
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseContentItem
    public void setLikeState(int r1) {
            r0 = this;
            super.setLikeState(r1)
            return
    }

    public void setMovementCount(int r1) {
            r0 = this;
            r0.movementCount = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setMovementName(java.lang.String r1) {
            r0 = this;
            r0.movementName = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setMovementNumber(int r1) {
            r0 = this;
            r0.movementNumber = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPieceId(java.lang.String r1) {
            r0 = this;
            r0.pieceId = r1
            return
    }

    public void setShowComposer(boolean r1) {
            r0 = this;
            r0.showComposer = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setShowWorkAsDisplayName(int r1) {
            r0 = this;
            r0.showWorkAsDisplayName = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subTitle = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setWorkArtist(java.lang.String r1) {
            r0 = this;
            r0.workArtistName = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setWorkName(java.lang.String r1) {
            r0 = this;
            r0.workName = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = "Song... {movementName='"
            r0.append(r1)
            java.lang.String r1 = r2.movementName
            r0.append(r1)
            java.lang.String r1 = "', workName='"
            r0.append(r1)
            java.lang.String r1 = r2.workName
            r0.append(r1)
            java.lang.String r1 = "', movementCount="
            r0.append(r1)
            int r1 = r2.movementCount
            r0.append(r1)
            java.lang.String r1 = ", pieceId="
            r0.append(r1)
            java.lang.String r1 = r2.pieceId
            r0.append(r1)
            java.lang.String r1 = ", showComposer="
            r0.append(r1)
            boolean r1 = r2.showComposer
            r0.append(r1)
            java.lang.String r1 = ", movementNumber="
            r0.append(r1)
            int r1 = r2.movementNumber
            r0.append(r1)
            java.lang.String r1 = ", showWorkAsDisplayName="
            r0.append(r1)
            int r1 = r2.showWorkAsDisplayName
            r0.append(r1)
            java.lang.String r1 = ", artwork="
            r0.append(r1)
            com.apple.android.music.model.Artwork r2 = r2.artwork
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
