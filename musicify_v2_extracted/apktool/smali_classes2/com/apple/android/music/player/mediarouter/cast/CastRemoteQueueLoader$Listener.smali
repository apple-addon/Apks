.class public interface abstract Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\u0008f\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0006\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H&\u00a2\u0006\u0002\u0010\u0008J\u001f\u0010\t\u001a\u00020\u00032\u0010\u0010\u0006\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H&\u00a2\u0006\u0002\u0010\nJ\u0008\u0010\u000b\u001a\u00020\u0003H&J\u0008\u0010\u000c\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0008\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&\u00a8\u0006\u0014\u00c0\u0006\u0003"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;",
        "",
        "onRemoteQueueLoadComplete",
        "",
        "container",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "queueItems",
        "",
        "(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V",
        "onRemoteQueueItemsInserted",
        "([Lcom/apple/android/music/model/CollectionItemView;)V",
        "onRemoteQueueWasCleared",
        "onRemoteQueueLoadFailed",
        "onRemoteQueueDeviceSessionId",
        "deviceSessionId",
        "",
        "onAutoplayItemsInserted",
        "onContinuousPlaybackChanged",
        "enabled",
        "",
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
.method public abstract onAutoplayItemsInserted()V
.end method

.method public abstract onContinuousPlaybackChanged(Z)V
.end method

.method public abstract onRemoteQueueDeviceSessionId(Ljava/lang/String;)V
.end method

.method public abstract onRemoteQueueItemsInserted([Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract onRemoteQueueLoadComplete(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract onRemoteQueueLoadFailed()V
.end method

.method public abstract onRemoteQueueWasCleared()V
.end method
