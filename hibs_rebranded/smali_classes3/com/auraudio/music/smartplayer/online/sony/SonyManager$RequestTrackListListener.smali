.class public interface abstract Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "RequestTrackListListener"
.end annotation


# virtual methods
.method public abstract onFail(Ljava/lang/Throwable;)V
.end method

.method public abstract onLoad()V
.end method

.method public abstract onSuccess(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)V
.end method
