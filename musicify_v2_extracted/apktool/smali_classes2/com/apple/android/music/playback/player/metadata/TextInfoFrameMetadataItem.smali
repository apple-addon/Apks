.class final Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/metadata/MetadataItem;


# instance fields
.field private final source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;


# direct methods
.method public constructor <init>(Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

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
    instance-of v0, p1, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;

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
    check-cast p1, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;->equals(Ljava/lang/Object;)Z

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
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;->description:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;->hashCode()I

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
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/exoplayer2/metadata/id3/Id3Frame;->id:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;->description:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;->value:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, ": {description = "

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", value = "

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string p0, "}"

    .line 34
    .line 35
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public valueAsNumber()Ljava/lang/Number;
    .locals 0

    .line 1
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;->value:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p0

    .line 10
    :catch_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public valueAsString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/metadata/TextInfoFrameMetadataItem;->source:Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/metadata/id3/TextInformationFrame;->value:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method
