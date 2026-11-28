.class public Lcom/apple/android/music/playback/renderer/SVAudioBuffer;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private buffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

.field private waitingToBeProcessed:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->waitingToBeProcessed:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->ensureSpaceForWrite(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public buffer()Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 2
    .line 3
    return-object p0
.end method

.method public isWaitingToBeProcessed()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->waitingToBeProcessed:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public reset()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->waitingToBeProcessed:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->reset()V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->buffer:Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->clear()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setWaitingToBeProcessed(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/renderer/SVAudioBuffer;->waitingToBeProcessed:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
