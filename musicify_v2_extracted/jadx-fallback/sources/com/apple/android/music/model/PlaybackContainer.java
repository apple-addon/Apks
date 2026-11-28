package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlaybackContainer {
    java.lang.String getArtistId();

    java.lang.String getCloudId();

    int getContentType();

    java.lang.String getHashId();

    java.lang.String getId();

    int getPlayActivityContainerType();

    java.lang.String getPlayActivityFeatureName();

    java.lang.String getRecommendationId();

    com.apple.android.music.model.CollectionItemView getSourceItem();

    int playbackContainerSize();

    void setPlayActivityFeatureName(java.lang.String r1);
}
