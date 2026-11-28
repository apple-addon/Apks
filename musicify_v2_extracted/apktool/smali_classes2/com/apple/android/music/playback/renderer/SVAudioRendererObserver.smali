.class public Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private audioRenderers:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;",
            ">;"
        }
    .end annotation
.end field

.field private bufferToBeFilledCallback:Lcom/apple/android/music/renderer/javanative/SVBufferToBeFilledCallback;

.field private endOfStreamCallback:Lcom/apple/android/music/renderer/javanative/SVEndOfStreamCallback;

.field private errorCallback:Lcom/apple/android/music/renderer/javanative/SVErrorCallback;

.field private observerJNIPtr:Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/renderer/javanative/SVBufferToBeFilledCallback;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/music/renderer/javanative/SVBufferToBeFilledCallback;-><init>(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->bufferToBeFilledCallback:Lcom/apple/android/music/renderer/javanative/SVBufferToBeFilledCallback;

    .line 17
    .line 18
    new-instance v0, Lcom/apple/android/music/renderer/javanative/SVErrorCallback;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/apple/android/music/renderer/javanative/SVErrorCallback;-><init>(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->errorCallback:Lcom/apple/android/music/renderer/javanative/SVErrorCallback;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/renderer/javanative/SVEndOfStreamCallback;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lcom/apple/android/music/renderer/javanative/SVEndOfStreamCallback;-><init>(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->endOfStreamCallback:Lcom/apple/android/music/renderer/javanative/SVEndOfStreamCallback;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->bufferToBeFilledCallback:Lcom/apple/android/music/renderer/javanative/SVBufferToBeFilledCallback;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->errorCallback:Lcom/apple/android/music/renderer/javanative/SVErrorCallback;

    .line 35
    .line 36
    invoke-static {v1, v0, v2}, Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserver;->create(Lcom/apple/android/music/renderer/javanative/SVBufferToBeFilledCallback;Lcom/apple/android/music/renderer/javanative/SVEndOfStreamCallback;Lcom/apple/android/music/renderer/javanative/SVErrorCallback;)Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->observerJNIPtr:Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public bufferToBeFilled(II)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->bufferToBeFilled(I)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    :goto_0
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1
.end method

.method public endOfStream(I)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->endOfStream()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    :goto_0
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1
.end method

.method public finalize()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->bufferToBeFilledCallback:Lcom/apple/android/music/renderer/javanative/SVBufferToBeFilledCallback;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->bufferToBeFilledCallback:Lcom/apple/android/music/renderer/javanative/SVBufferToBeFilledCallback;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->errorCallback:Lcom/apple/android/music/renderer/javanative/SVErrorCallback;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->errorCallback:Lcom/apple/android/music/renderer/javanative/SVErrorCallback;

    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->endOfStreamCallback:Lcom/apple/android/music/renderer/javanative/SVEndOfStreamCallback;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->endOfStreamCallback:Lcom/apple/android/music/renderer/javanative/SVEndOfStreamCallback;

    .line 28
    .line 29
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->observerJNIPtr:Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->observerJNIPtr:Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr;

    .line 37
    .line 38
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 39
    .line 40
    invoke-interface {p0}, Ljava/util/Map;->clear()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public getObserverJNIPtr()Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->observerJNIPtr:Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr;

    .line 2
    .line 3
    return-object p0
.end method

.method public handleErrorNotification(ILcom/apple/android/music/renderer/javanative/SVError;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/apple/android/music/renderer/javanative/SVError;->errorCode()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {p2}, Lcom/apple/android/music/renderer/javanative/SVError;->errorDescription()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p2}, Lcom/apple/android/music/renderer/javanative/SVError;->componentErrorCode()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    invoke-virtual {p1, v0, v1, p2}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->handleErrorNotification(ILjava/lang/String;I)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p1
.end method

.method public register(Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getAudioRendererId()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p1
.end method

.method public unregister(Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getAudioRendererId()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->audioRenderers:Ljava/util/Map;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getAudioRendererId()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p1
.end method
