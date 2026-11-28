.class interface abstract Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/StreamTypeDetector;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "DetectorInterface"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008b\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0008\u0010\u0007\u001a\u00020\u0008H&\u00a8\u0006\t\u00c0\u0006\u0003"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;",
        "",
        "canUnderstandStream",
        "",
        "body",
        "",
        "contentType",
        "getType",
        "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;",
        "app_fuseRelease"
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
.method public abstract canUnderstandStream(Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method public abstract getType()Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;
.end method
