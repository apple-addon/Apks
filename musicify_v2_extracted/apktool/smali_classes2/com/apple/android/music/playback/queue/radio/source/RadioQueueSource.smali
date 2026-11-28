.class public interface abstract Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;,
        Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;,
        Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008f\u0018\u00002\u00020\u0001:\u0003\r\u000e\u000fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0008\u0010\u0007\u001a\u00020\u0003H&J\u0008\u0010\u0008\u001a\u00020\tH&J\u0008\u0010\n\u001a\u00020\u000bH&J\u0008\u0010\u000c\u001a\u00020\u0003H&\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;",
        "",
        "addListener",
        "",
        "listener",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;",
        "removeListener",
        "fetchItemsIfNeeded",
        "getDuplicatesAllowed",
        "",
        "getSourceType",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;",
        "release",
        "SourceType",
        "ConfigInformationProvider",
        "Listener",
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
.method public abstract addListener(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;)V
.end method

.method public abstract fetchItemsIfNeeded()V
.end method

.method public abstract getDuplicatesAllowed()Z
.end method

.method public abstract getSourceType()Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;
.end method

.method public abstract release()V
.end method

.method public abstract removeListener(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;)V
.end method
