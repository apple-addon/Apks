.class public interface abstract Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;,
        Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;
    }
.end annotation


# virtual methods
.method public abstract onProviderError(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/io/IOException;)V
.end method

.method public abstract onProviderItemMetadataChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
.end method

.method public abstract onProviderItemsChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;)V
.end method

.method public abstract onProviderPrepared(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
.end method
