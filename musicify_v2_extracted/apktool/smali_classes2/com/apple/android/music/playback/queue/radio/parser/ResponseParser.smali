.class public interface abstract Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001J!\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u0012\"\u0004\u0008\u0000\u0010\u00142\u0006\u0010\u0015\u001a\u0002H\u0014H&\u00a2\u0006\u0002\u0010\u0016R&\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00050\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0008\u001a\u0004\u0018\u00010\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\nR\u0014\u0010\r\u001a\u0004\u0018\u00010\u000eX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;",
        "",
        "trackInfoById",
        "",
        "",
        "",
        "getTrackInfoById",
        "()Ljava/util/Map;",
        "stationId",
        "getStationId",
        "()Ljava/lang/String;",
        "stationHash",
        "getStationHash",
        "streamItem",
        "Lcom/apple/android/music/playback/model/RadioMediaItem;",
        "getStreamItem",
        "()Lcom/apple/android/music/playback/model/RadioMediaItem;",
        "parseTracksResponse",
        "",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "T",
        "response",
        "(Ljava/lang/Object;)Ljava/util/List;",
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
.method public abstract getStationHash()Ljava/lang/String;
.end method

.method public abstract getStationId()Ljava/lang/String;
.end method

.method public abstract getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;
.end method

.method public abstract getTrackInfoById()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "**>;>;"
        }
    .end annotation
.end method

.method public abstract parseTracksResponse(Ljava/lang/Object;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation
.end method
