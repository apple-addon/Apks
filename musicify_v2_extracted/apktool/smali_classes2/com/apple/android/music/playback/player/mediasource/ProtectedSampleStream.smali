.class public final Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/SampleStream;


# static fields
.field private static final TRACK_ID_UNKNOWN:I = -0x1


# instance fields
.field private final assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

.field private format:Lcom/google/android/exoplayer2/Format;

.field private final source:Lcom/google/android/exoplayer2/source/SampleStream;

.field private final track:I


# direct methods
.method public constructor <init>(Lcom/google/android/exoplayer2/source/SampleStream;Lcom/apple/android/music/playback/model/MediaAssetInfo;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->source:Lcom/google/android/exoplayer2/source/SampleStream;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->track:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getAssetInfo()Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrack()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->track:I

    .line 2
    .line 3
    return p0
.end method

.method public isReady()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->source:Lcom/google/android/exoplayer2/source/SampleStream;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/SampleStream;->isReady()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public maybeThrowError()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->source:Lcom/google/android/exoplayer2/source/SampleStream;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/SampleStream;->maybeThrowError()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public readData(Lcom/google/android/exoplayer2/FormatHolder;Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;Z)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->source:Lcom/google/android/exoplayer2/source/SampleStream;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lcom/google/android/exoplayer2/source/SampleStream;->readData(Lcom/google/android/exoplayer2/FormatHolder;Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;Z)I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    iget-object p1, p1, Lcom/google/android/exoplayer2/FormatHolder;->format:Lcom/google/android/exoplayer2/Format;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->format:Lcom/google/android/exoplayer2/Format;

    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->format:Lcom/google/android/exoplayer2/Format;

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getProtectionType()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    const/4 v0, 0x1

    .line 25
    if-eq p1, v0, :cond_5

    .line 26
    .line 27
    iget-object v0, p2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 28
    .line 29
    iput p1, v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->protectionType:I

    .line 30
    .line 31
    const/4 v0, 0x3

    .line 32
    if-ne p1, v0, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->format:Lcom/google/android/exoplayer2/Format;

    .line 35
    .line 36
    iget-object p1, p1, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iget-object v0, p2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 49
    .line 50
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getSinf1(I)[B

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iput-object v1, v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 55
    .line 56
    iget-object p2, p2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getSinf2(I)[B

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    iput-object p0, p2, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 65
    .line 66
    return p3

    .line 67
    :cond_2
    const/4 v0, 0x2

    .line 68
    const/4 v1, 0x0

    .line 69
    if-ne p1, v0, :cond_3

    .line 70
    .line 71
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->format:Lcom/google/android/exoplayer2/Format;

    .line 72
    .line 73
    iget-object p1, p1, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iget-object v0, p2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDpInfo(I)[B

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    iput-object p0, v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 92
    .line 93
    iget-object p0, p2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 94
    .line 95
    new-array p1, v1, [B

    .line 96
    .line 97
    iput-object p1, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 98
    .line 99
    return p3

    .line 100
    :cond_3
    const/4 v0, 0x6

    .line 101
    if-ne p1, v0, :cond_4

    .line 102
    .line 103
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->format:Lcom/google/android/exoplayer2/Format;

    .line 104
    .line 105
    iget-object p1, p1, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 106
    .line 107
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    iget-object v0, p2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 116
    .line 117
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->assetInfo:Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getSinf1(I)[B

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    iput-object p0, v0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data1:[B

    .line 124
    .line 125
    iget-object p0, p2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 126
    .line 127
    new-array p1, v1, [B

    .line 128
    .line 129
    iput-object p1, p0, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->data2:[B

    .line 130
    .line 131
    :cond_4
    :goto_0
    return p3

    .line 132
    :cond_5
    iget-object p0, p2, Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;->appCryptoInfo:Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;

    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/appleextersion/AppCryptoInfo;->reset()V

    .line 135
    .line 136
    .line 137
    return p3
.end method

.method public skipData(J)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/ProtectedSampleStream;->source:Lcom/google/android/exoplayer2/source/SampleStream;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/google/android/exoplayer2/source/SampleStream;->skipData(J)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
