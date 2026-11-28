.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCompletedListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "PrepareAudioPlayCompletedListener"
.end annotation


# static fields
.field public static final LOGIN_FAILED:I = 0x1


# virtual methods
.method public abstract onPrepareCompleted()V
.end method

.method public abstract onPrepareFailed(I)V
.end method
