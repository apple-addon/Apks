package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PageModuleResponse {
    java.util.Map<java.lang.String, java.lang.String[]> getAdditionalBadgingMap();

    java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getContentItems();

    java.lang.String getFeaturedContentItemId();

    int getFeaturedContentType();

    java.util.Collection<java.lang.String> getItemIds();

    java.lang.String getPageContentItemId();

    int getPageContentType();

    com.apple.android.music.model.PageModule getRootPageModule();

    boolean queryForEpisodeInfo();

    boolean queryForLibraryAlbumInfo();

    boolean queryForLibraryPlaylistInfo();

    boolean queryForLibrarySongInfo();

    boolean queryForLibraryVideoInfo();

    boolean queryForMatchedAlbumInfo();

    boolean queryForMoviesInfo();
}
