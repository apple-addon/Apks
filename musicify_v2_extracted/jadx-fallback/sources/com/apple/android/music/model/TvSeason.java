package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TvSeason extends com.apple.android.music.model.BaseShow {
    private static final float IMAGE_ASPECT_RATIO = 1.0f;

    @com.google.gson.annotations.SerializedName("childrenIds")
    private java.util.List<java.lang.String> childrenIds;

    @com.google.gson.annotations.SerializedName("children")
    private java.util.Map<java.lang.String, com.apple.android.music.model.TvEpisode> episodeMap;
    private java.util.List<com.apple.android.music.model.TvEpisode> episodes;

    @com.google.gson.annotations.SerializedName("seasonNumber")
    private int seasonNumber;

    @com.google.gson.annotations.SerializedName("showBrandId")
    private java.lang.String showBrandId;

    public TvSeason() {
            r1 = this;
            r0 = 26
            r1.<init>(r0)
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.childrenIds = r0
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.episodeMap = r0
            return
    }

    public java.util.List<com.apple.android.music.model.TvEpisode> getAllEpisodes() {
            r0 = this;
            java.util.List<com.apple.android.music.model.TvEpisode> r0 = r0.episodes
            return r0
    }

    public java.util.List<java.lang.String> getChildrenIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.childrenIds
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 26
            return r0
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.TvEpisode> getEpisodeMap() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.TvEpisode> r0 = r0.episodeMap
            return r0
    }

    public com.apple.android.music.model.CollectionItemView getFirstEpisode() {
            r1 = this;
            java.util.List<com.apple.android.music.model.TvEpisode> r0 = r1.episodes
            if (r0 == 0) goto L14
            int r0 = r0.size()
            if (r0 <= 0) goto L14
            java.util.List<com.apple.android.music.model.TvEpisode> r1 = r1.episodes
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public int getFirstEpisodeNumber() {
            r2 = this;
            java.util.List<com.apple.android.music.model.TvEpisode> r0 = r2.episodes
            r1 = 0
            if (r0 == 0) goto L18
            int r0 = r0.size()
            if (r0 <= 0) goto L18
            java.util.List<com.apple.android.music.model.TvEpisode> r2 = r2.episodes
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.model.TvEpisode r2 = (com.apple.android.music.model.TvEpisode) r2
            int r2 = r2.getEpisodeNumber()
            return r2
        L18:
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
    }

    public com.apple.android.music.model.CollectionItemView getLatestEpisode() {
            r1 = this;
            java.util.List<com.apple.android.music.model.TvEpisode> r0 = r1.episodes
            if (r0 == 0) goto L14
            int r0 = r0.size()
            if (r0 <= 0) goto L14
            java.util.List<com.apple.android.music.model.TvEpisode> r1 = r1.episodes
            r0 = 1
            java.lang.Object r1 = J3.C1366x.b(r0, r1)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public int getLatestEpisodeNumber() {
            r1 = this;
            java.util.List<com.apple.android.music.model.TvEpisode> r0 = r1.episodes
            if (r0 == 0) goto L18
            int r0 = r0.size()
            if (r0 <= 0) goto L18
            java.util.List<com.apple.android.music.model.TvEpisode> r1 = r1.episodes
            r0 = 1
            java.lang.Object r1 = J3.C1366x.b(r0, r1)
            com.apple.android.music.model.TvEpisode r1 = (com.apple.android.music.model.TvEpisode) r1
            int r1 = r1.getEpisodeNumber()
            return r1
        L18:
            r1 = 0
            return r1
    }

    public int getSeasonNumber() {
            r0 = this;
            int r0 = r0.seasonNumber
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getShowBrandId() {
            r0 = this;
            java.lang.String r0 = r0.showBrandId
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void setEpisodes(java.util.List<com.apple.android.music.model.TvEpisode> r1) {
            r0 = this;
            r0.episodes = r1
            return
    }

    public void setReleaseDate(java.util.Date r1) {
            r0 = this;
            r0.releaseDate = r1
            r1 = 370(0x172, float:5.18E-43)
            r0.notifyPropertyChanged(r1)
            return
    }
}
