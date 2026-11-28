.class public interface abstract Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract delete(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;"
        }
    .end annotation
.end method

.method public abstract displayName()Ljava/lang/String;
.end method

.method public abstract feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;
.end method

.method public abstract features()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/Feature;",
            ">;"
        }
    .end annotation
.end method

.method public abstract hasFeature(Ljava/lang/String;)Z
.end method

.method public abstract query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;"
        }
    .end annotation
.end method
