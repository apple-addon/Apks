.class public interface abstract Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IMetaDataProvider"
.end annotation


# virtual methods
.method public abstract getArtwork(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaArtworkData;
.end method

.method public abstract getCueAudioFileMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
.end method

.method public abstract getCueAudioList(Ljava/lang/String;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getCueAudioList(Lvd/c;Ljava/io/File;Z)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvd/c;",
            "Ljava/io/File;",
            "Z)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
.end method

.method public abstract getMetaInfoIgnoreMmq(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
.end method

.method public abstract getMetaInfoIgnoreMmqSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
.end method

.method public abstract getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
.end method
