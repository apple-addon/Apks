.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCompletedListener;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;
    }
.end annotation


# static fields
.field public static final COOK_MODE_ASYNC_CB:I = 0x2

.field public static final COOK_MODE_ASYNC_HANDLE:I = 0x4

.field public static final COOK_MODE_SYNC:I = 0x1


# virtual methods
.method public abstract cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.end method

.method public abstract cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/os/Handler;)V
.end method

.method public abstract cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
.end method

.method public abstract cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
.end method

.method public abstract cookMode(I)I
.end method

.method public abstract supportCookMode()I
.end method

.method public abstract supportType()[I
.end method
