.class public interface abstract Lcom/apple/android/music/model/PageModuleResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract getAdditionalBadgingMap()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getContentItems()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getFeaturedContentItemId()Ljava/lang/String;
.end method

.method public abstract getFeaturedContentType()I
.end method

.method public abstract getItemIds()Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getPageContentItemId()Ljava/lang/String;
.end method

.method public abstract getPageContentType()I
.end method

.method public abstract getRootPageModule()Lcom/apple/android/music/model/PageModule;
.end method

.method public abstract queryForEpisodeInfo()Z
.end method

.method public abstract queryForLibraryAlbumInfo()Z
.end method

.method public abstract queryForLibraryPlaylistInfo()Z
.end method

.method public abstract queryForLibrarySongInfo()Z
.end method

.method public abstract queryForLibraryVideoInfo()Z
.end method

.method public abstract queryForMatchedAlbumInfo()Z
.end method

.method public abstract queryForMoviesInfo()Z
.end method
