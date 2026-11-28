package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlaybackContainer {
    String getArtistId();

    String getCloudId();

    int getContentType();

    String getHashId();

    String getId();

    int getPlayActivityContainerType();

    String getPlayActivityFeatureName();

    String getRecommendationId();

    CollectionItemView getSourceItem();

    int playbackContainerSize();

    void setPlayActivityFeatureName(String str);
}
