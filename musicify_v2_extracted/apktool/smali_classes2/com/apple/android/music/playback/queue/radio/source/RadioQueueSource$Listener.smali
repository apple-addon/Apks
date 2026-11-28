.class public interface abstract Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008f\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u0006\u001a\u00020\u00032\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00080\u0008H&J\u0012\u0010\n\u001a\u00020\u00032\u0008\u0010\u000b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\u000c\u001a\u00020\u00032\u0008\u0010\r\u001a\u0004\u0018\u00010\tH&J\u0016\u0010\u000e\u001a\u00020\u00032\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0014\u0010\u0012\u001a\u00020\u00032\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H&J\u0012\u0010\u0016\u001a\u00020\u00032\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;",
        "",
        "onRadioStreamItemChanged",
        "",
        "streamItem",
        "Lcom/apple/android/music/playback/model/RadioMediaItem;",
        "onStationTrackInfoChanged",
        "trackInfo",
        "",
        "",
        "onStationIdChanged",
        "stationId",
        "onStationHashChanged",
        "stationHash",
        "onItemsFetched",
        "items",
        "",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "onSourceError",
        "e",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "notifyMusickitError",
        "musicKitError",
        "Lcom/apple/android/music/playback/model/MusicKitError;",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract notifyMusickitError(Lcom/apple/android/music/playback/model/MusicKitError;)V
.end method

.method public abstract onItemsFetched(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onRadioStreamItemChanged(Lcom/apple/android/music/playback/model/RadioMediaItem;)V
.end method

.method public abstract onSourceError(Ljava/lang/Exception;)V
.end method

.method public abstract onStationHashChanged(Ljava/lang/String;)V
.end method

.method public abstract onStationIdChanged(Ljava/lang/String;)V
.end method

.method public abstract onStationTrackInfoChanged(Ljava/util/Map;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Map<",
            "**>;>;)V"
        }
    .end annotation
.end method
