.class final Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/metadata/MetadataItem;


# instance fields
.field private final source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;


# direct methods
.method public constructor <init>(Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/Id3Frame;->id:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public getInfo()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;->owner:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public rawValue()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;->privateData:[B

    .line 4
    .line 5
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/exoplayer2/metadata/id3/Id3Frame;->id:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;->owner:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;->privateData:[B

    .line 8
    .line 9
    invoke-static {p0}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, ": {owner = "

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, ", data = "

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string p0, "}"

    .line 38
    .line 39
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method

.method public valueAsNumber()Ljava/lang/Number;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;->privateData:[B

    .line 4
    .line 5
    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getLong()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public valueAsString()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/PrivateFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/PrivFrame;->privateData:[B

    .line 6
    .line 7
    invoke-direct {v0, p0}, Ljava/lang/String;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
