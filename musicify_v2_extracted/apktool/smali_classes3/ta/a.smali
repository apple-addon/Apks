.class public final Lta/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/renderer/SVAudioCodec;


# instance fields
.field public a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

.field public b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/renderer/javanative/SVBuffer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;-><init>(I)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lta/a;->b:Ljava/util/ArrayList;

    .line 17
    .line 18
    return-void
.end method

.method public static a(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 7
    .line 8
    int-to-long v1, v1

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;->format(J)V

    .line 10
    .line 11
    .line 12
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 13
    .line 14
    int-to-long v1, v1

    .line 15
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;->sampleRate(J)V

    .line 16
    .line 17
    .line 18
    const-wide/16 v1, 0x1000

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;->framesPerPacket(J)V

    .line 21
    .line 22
    .line 23
    iget p0, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 24
    .line 25
    int-to-long v1, p0

    .line 26
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;->numberOfChannels(J)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method


# virtual methods
.method public final bitsPerChannel()I
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->bitsPerChannel()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final bufferConsumed(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->bufferConsumed(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final bufferToBeRendered()Lcom/apple/android/music/renderer/javanative/SVBuffer;
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->bufferToBeRendered()Lcom/apple/android/music/renderer/javanative/SVBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final clearOutputBuffers()V
    .locals 1

    .line 1
    iget-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->clearOutputBuffers()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lta/a;->b:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final destroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final discardData()Lcom/apple/android/music/renderer/javanative/SVError;
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->discardData()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final enqueueAudioConfigurationChange(Lcom/google/android/exoplayer2/Format;ILjava/nio/ByteBuffer;)I
    .locals 7

    .line 1
    iget-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lta/a;->a(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    invoke-static {p2, p3}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderConfig$SVAudioDecoderConfigSRef;->create(ILjava/nio/ByteBuffer;)Lcom/apple/android/music/renderer/javanative/SVAudioDecoderConfig$SVAudioDecoderConfigSRef;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    iget-object v1, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 14
    .line 15
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v4, 0x0

    .line 18
    .line 19
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->enqueueAudioConfigChange(Ljava/lang/String;Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;JLcom/apple/android/music/renderer/javanative/SVAudioDecoderConfig$SVAudioDecoderConfigSRef;)I

    .line 20
    .line 21
    .line 22
    invoke-virtual {v6}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 23
    .line 24
    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final enqueueDecryptData(I[B[BZI)V
    .locals 8

    .line 1
    iget-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    array-length v1, p2

    .line 9
    move v3, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v3, p0

    .line 12
    :goto_0
    if-eqz p3, :cond_1

    .line 13
    .line 14
    array-length p0, p3

    .line 15
    :cond_1
    move v5, p0

    .line 16
    move v1, p1

    .line 17
    move-object v2, p2

    .line 18
    move-object v4, p3

    .line 19
    move v6, p4

    .line 20
    move v7, p5

    .line 21
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->enqueueDecryptionData(I[BI[BIZI)V

    .line 22
    .line 23
    .line 24
    :cond_2
    return-void
.end method

.method public final enqueueDecryptDataReplacement(I[B[B[B[BZI)V
    .locals 12

    .line 1
    move-object/from16 v6, p4

    .line 2
    .line 3
    move-object/from16 v8, p5

    .line 4
    .line 5
    iget-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    array-length v1, p2

    .line 14
    move v3, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v3, p0

    .line 17
    :goto_0
    if-eqz p3, :cond_2

    .line 18
    .line 19
    array-length v1, p3

    .line 20
    move v5, v1

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move v5, p0

    .line 23
    :goto_1
    if-eqz v6, :cond_3

    .line 24
    .line 25
    array-length v1, v6

    .line 26
    move v7, v1

    .line 27
    goto :goto_2

    .line 28
    :cond_3
    move v7, p0

    .line 29
    :goto_2
    if-eqz v8, :cond_4

    .line 30
    .line 31
    array-length p0, v8

    .line 32
    :cond_4
    move v9, p0

    .line 33
    move v1, p1

    .line 34
    move-object v2, p2

    .line 35
    move-object v4, p3

    .line 36
    move/from16 v10, p6

    .line 37
    .line 38
    move/from16 v11, p7

    .line 39
    .line 40
    invoke-virtual/range {v0 .. v11}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->enqueueDecryptionDataReplacement(I[BI[BI[BI[BIZI)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final enqueueSample(IJJLjava/nio/ByteBuffer;Z)I
    .locals 9

    .line 1
    iget-object v1, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz v1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p6}, Ljava/nio/Buffer;->position()I

    .line 6
    .line 7
    .line 8
    move-result v7

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p6, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 14
    .line 15
    move v1, p1

    .line 16
    move-wide v2, p2

    .line 17
    move-wide v4, p4

    .line 18
    move-object v6, p6

    .line 19
    move/from16 v8, p7

    .line 20
    .line 21
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->enqueueSample(IJJLjava/nio/ByteBuffer;IZ)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p6, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 26
    .line 27
    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, -0x1

    .line 30
    return v0
.end method

.method public final framesPerPacket()I
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->framesPerPacket()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final hasPendingData()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->hasPendingData()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final init(Lcom/google/android/exoplayer2/Format;Ljava/nio/ByteBuffer;)Lcom/apple/android/music/renderer/javanative/SVError;
    .locals 2

    .line 1
    iget-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lta/a;->a(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p2, v1, v1}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderConfig$SVAudioDecoderConfigSRef;->create(Ljava/nio/ByteBuffer;II)Lcom/apple/android/music/renderer/javanative/SVAudioDecoderConfig$SVAudioDecoderConfigSRef;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 15
    .line 16
    iget-object p1, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0, p2}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->init(Ljava/lang/String;Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI$AudioFormatDescription;Lcom/apple/android/music/renderer/javanative/SVAudioDecoderConfig$SVAudioDecoderConfigSRef;)Lcom/apple/android/music/renderer/javanative/SVError;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 23
    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method public final name()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string p0, "null"

    .line 11
    .line 12
    return-object p0
.end method

.method public final numberOfChannels()I
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->numberOfChannels()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final outputFormat()I
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->outputFormat()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final pause()Lcom/apple/android/music/renderer/javanative/SVError;
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->pause()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final varargs registerOutputBuffers([Ljava/nio/ByteBuffer;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    array-length v0, p1

    .line 9
    if-lez v0, :cond_3

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    move v2, v1

    .line 17
    :goto_0
    array-length v3, p1

    .line 18
    if-ge v1, v3, :cond_1

    .line 19
    .line 20
    new-instance v2, Lcom/apple/android/music/renderer/javanative/SVBuffer;

    .line 21
    .line 22
    aget-object v3, p1, v1

    .line 23
    .line 24
    invoke-direct {v2, v1, v3}, Lcom/apple/android/music/renderer/javanative/SVBuffer;-><init>(ILjava/nio/ByteBuffer;)V

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 28
    .line 29
    invoke-virtual {v3, v2}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->registerOutputBuffer(Lcom/apple/android/music/renderer/javanative/SVBuffer;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 36
    .line 37
    .line 38
    move v2, v3

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    move v2, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    :goto_1
    iget-object p1, p0, Lta/a;->b:Ljava/util/ArrayList;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 52
    .line 53
    .line 54
    :cond_2
    iput-object v0, p0, Lta/a;->b:Ljava/util/ArrayList;

    .line 55
    .line 56
    return v2

    .line 57
    :cond_3
    return v1
.end method

.method public final requiresOutputBuffers()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->requiresOutputBuffers()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final reset()Lcom/apple/android/music/renderer/javanative/SVError;
    .locals 1

    .line 1
    iget-object v0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->reset()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object p0, p0, Lta/a;->b:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final samplingRate()I
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->samplingRate()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final setObserver(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->getObserverJNIPtr()Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->setObserver(Lcom/apple/android/music/renderer/javanative/SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final start()Lcom/apple/android/music/renderer/javanative/SVError;
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->start()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final state()I
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->state()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final stop()Lcom/apple/android/music/renderer/javanative/SVError;
    .locals 0

    .line 1
    iget-object p0, p0, Lta/a;->a:Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/renderer/javanative/SVAudioDecoderJNI;->stop()Lcom/apple/android/music/renderer/javanative/SVError;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method
