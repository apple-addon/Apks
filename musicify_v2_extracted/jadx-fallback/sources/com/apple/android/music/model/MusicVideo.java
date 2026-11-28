package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MusicVideo extends com.apple.android.music.model.BasePlaybackItem {
    public static final float IMAGE_ASPECT_RATIO = 1.7777778f;
    private static final java.text.Format RELEASE_YEAR_FORMAT = null;

    @com.google.gson.annotations.SerializedName("artistUrl")
    private java.lang.String artistUrl;

    @com.google.gson.annotations.SerializedName("genreNames")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenreNamesTypeAdapter.class)
    private java.lang.String genreName;

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter.class)
    protected java.lang.String screenshots;
    protected java.lang.String subTitle;

    static {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy"
            r0.<init>(r1)
            com.apple.android.music.model.MusicVideo.RELEASE_YEAR_FORMAT = r0
            return
    }

    public MusicVideo() {
            r1 = this;
            r0 = 2
            r1.<init>(r0)
            return
    }

    public MusicVideo(int r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public java.lang.String getArtistUrl() {
            r0 = this;
            java.lang.String r0 = r0.artistUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            r0 = 1071877689(0x3fe38e39, float:1.7777778)
            return r0
    }

    public java.util.Date getReleaseDate() {
            r0 = this;
            java.util.Date r0 = r0.releaseDate
            return r0
    }

    public java.lang.String getReleaseYear() {
            r1 = this;
            java.util.Date r1 = r1.releaseDate
            if (r1 == 0) goto Lb
            java.text.Format r0 = com.apple.android.music.model.MusicVideo.RELEASE_YEAR_FORMAT
            java.lang.String r1 = r0.format(r1)
            return r1
        Lb:
            java.lang.String r1 = ""
            return r1
    }

    public java.lang.String getScreenshots() {
            r0 = this;
            java.lang.String r0 = r0.screenshots
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r2 = this;
            java.lang.String r0 = super.getSecondarySubTitle()
            if (r0 == 0) goto Lb
            java.lang.String r2 = super.getSecondarySubTitle()
            return r2
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.genreName
            if (r1 == 0) goto L20
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L20
            java.lang.String r1 = r2.genreName
            r0.append(r1)
            goto L2f
        L20:
            java.lang.String r1 = r2.collectionName
            if (r1 == 0) goto L2f
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2f
            java.lang.String r1 = r2.collectionName
            r0.append(r1)
        L2f:
            java.util.Date r1 = r2.releaseDate
            if (r1 == 0) goto L49
            int r1 = r0.length()
            if (r1 <= 0) goto L3e
            java.lang.String r1 = " • "
            r0.append(r1)
        L3e:
            java.text.Format r1 = com.apple.android.music.model.MusicVideo.RELEASE_YEAR_FORMAT
            java.util.Date r2 = r2.releaseDate
            java.lang.String r2 = r1.format(r2)
            r0.append(r2)
        L49:
            java.lang.String r2 = r0.toString()
            return r2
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

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
            r0 = this;
            r0 = 1
            return r0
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

    public void setReleaseYear(java.lang.String r3) {
            r2 = this;
            if (r3 == 0) goto L21
            boolean r0 = android.text.TextUtils.isDigitsOnly(r3)
            if (r0 == 0) goto L21
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r0.clear()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            r1 = 1
            r0.set(r1, r3)
            java.util.Date r3 = r0.getTime()
            r2.releaseDate = r3
        L21:
            return
    }

    public void setScreenshots(java.lang.String r1) {
            r0 = this;
            r0.screenshots = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subTitle = r1
            return
    }
}
