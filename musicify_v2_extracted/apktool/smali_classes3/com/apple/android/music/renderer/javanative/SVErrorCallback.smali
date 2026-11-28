.class public Lcom/apple/android/music/renderer/javanative/SVErrorCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "SVAudioDecoderObserverJNI.h",
        "SVBuffer.h",
        "SVAudioSample.h"
    }
    link = {
        "androidappmusic"
    }
.end annotation


# instance fields
.field private observer:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/renderer/javanative/SVErrorCallback;->observer:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/renderer/javanative/SVErrorCallback;->allocate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(ILcom/apple/android/music/renderer/javanative/SVError;)V
    .locals 1
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "int32_t"
            }
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/music/renderer/javanative/SVError;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/renderer/javanative/SVErrorCallback;->observer:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 3
    .line 4
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->handleErrorNotification(ILcom/apple/android/music/renderer/javanative/SVError;)V

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw p1
.end method
