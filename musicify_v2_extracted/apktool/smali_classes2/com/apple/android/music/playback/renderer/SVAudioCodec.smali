.class public interface abstract Lcom/apple/android/music/playback/renderer/SVAudioCodec;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/renderer/SVAudioCodec$SVAudioCodecObserver;
    }
.end annotation


# virtual methods
.method public abstract bitsPerChannel()I
.end method

.method public abstract bufferConsumed(I)V
.end method

.method public abstract bufferToBeRendered()Lcom/apple/android/music/renderer/javanative/SVBuffer;
.end method

.method public abstract clearOutputBuffers()V
.end method

.method public abstract destroy()V
.end method

.method public abstract discardData()Lcom/apple/android/music/renderer/javanative/SVError;
.end method

.method public abstract enqueueAudioConfigurationChange(Lcom/google/android/exoplayer2/Format;ILjava/nio/ByteBuffer;)I
.end method

.method public abstract enqueueDecryptData(I[B[BZI)V
.end method

.method public abstract enqueueDecryptDataReplacement(I[B[B[B[BZI)V
.end method

.method public abstract enqueueSample(IJJLjava/nio/ByteBuffer;Z)I
.end method

.method public abstract framesPerPacket()I
.end method

.method public abstract hasPendingData()Z
.end method

.method public abstract init(Lcom/google/android/exoplayer2/Format;Ljava/nio/ByteBuffer;)Lcom/apple/android/music/renderer/javanative/SVError;
.end method

.method public abstract name()Ljava/lang/String;
.end method

.method public abstract numberOfChannels()I
.end method

.method public abstract outputFormat()I
.end method

.method public abstract pause()Lcom/apple/android/music/renderer/javanative/SVError;
.end method

.method public varargs abstract registerOutputBuffers([Ljava/nio/ByteBuffer;)Z
.end method

.method public abstract requiresOutputBuffers()Z
.end method

.method public abstract reset()Lcom/apple/android/music/renderer/javanative/SVError;
.end method

.method public abstract samplingRate()I
.end method

.method public abstract setObserver(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V
.end method

.method public abstract start()Lcom/apple/android/music/renderer/javanative/SVError;
.end method

.method public abstract state()I
.end method

.method public abstract stop()Lcom/apple/android/music/renderer/javanative/SVError;
.end method
