.class public final Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final STATE_COMPLETE:I = 0x4

.field private static final STATE_READ_ATOM:I = 0x2

.field private static final STATE_READ_HEADER:I = 0x1


# instance fields
.field private final assetFile:Ljava/io/File;

.field private atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

.field private atomSize:J

.field private atomType:I

.field private currentState:I

.field private dpInfos:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;"
        }
    .end annotation
.end field

.field private headerBytesRead:I

.field private input:Ljava/io/RandomAccessFile;

.field private moovEndPos:J

.field private mvhdAtom:Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

.field private pinfs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;"
        }
    .end annotation
.end field

.field private trackId:I

.field private trakAtoms:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/io/File;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->assetFile:Ljava/io/File;

    .line 8
    .line 9
    return-void
.end method

.method private varargs addAtomToCurrentTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom;[I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ParserException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->trakAtoms:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_4

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->trakAtoms:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-static {v0, p0}, LJ3/x;->b(ILjava/util/List;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 17
    .line 18
    array-length v0, p2

    .line 19
    const/4 v1, 0x0

    .line 20
    :goto_0
    if-ge v1, v0, :cond_1

    .line 21
    .line 22
    aget v2, p2, v1

    .line 23
    .line 24
    invoke-virtual {p0, v2}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getContainerAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p0, Lcom/google/android/exoplayer2/ParserException;

    .line 34
    .line 35
    const-string p1, "Invalid atom structure"

    .line 36
    .line 37
    invoke-direct {p0, p1}, Lcom/google/android/exoplayer2/ParserException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_1
    instance-of p2, p1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 42
    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    check-cast p1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->add(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    instance-of p2, p1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 52
    .line 53
    if-eqz p2, :cond_3

    .line 54
    .line 55
    check-cast p1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->add(Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    return-void

    .line 61
    :cond_4
    new-instance p0, Lcom/google/android/exoplayer2/ParserException;

    .line 62
    .line 63
    const-string p1, "No valid trak atoms"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Lcom/google/android/exoplayer2/ParserException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0
.end method

.method private static convertDrmAtom(I)I
    .locals 1

    .line 1
    const v0, 0x64726d73

    .line 2
    .line 3
    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const p0, 0x6d703461

    .line 7
    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    const v0, 0x64726d69

    .line 11
    .line 12
    .line 13
    if-ne p0, v0, :cond_1

    .line 14
    .line 15
    const p0, 0x61766331

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :cond_1
    const v0, 0x64726d74

    .line 20
    .line 21
    .line 22
    if-ne p0, v0, :cond_2

    .line 23
    .line 24
    const p0, 0x74783367

    .line 25
    .line 26
    .line 27
    return p0

    .line 28
    :cond_2
    const v0, 0x70363038

    .line 29
    .line 30
    .line 31
    if-ne p0, v0, :cond_3

    .line 32
    .line 33
    const p0, 0x63363038

    .line 34
    .line 35
    .line 36
    :cond_3
    return p0
.end method

.method private static convertTrackType(I)I
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x3

    .line 5
    if-eq p0, v1, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    return v0

    .line 10
    :cond_1
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method private static isSampleTableAtom(I)Z
    .locals 1

    .line 1
    const v0, 0x73747364

    .line 2
    .line 3
    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const v0, 0x73747473

    .line 7
    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const v0, 0x73747363

    .line 12
    .line 13
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    const v0, 0x7374737a

    .line 17
    .line 18
    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const v0, 0x7374636f

    .line 22
    .line 23
    .line 24
    if-eq p0, v0, :cond_1

    .line 25
    .line 26
    const v0, 0x73747a32

    .line 27
    .line 28
    .line 29
    if-eq p0, v0, :cond_1

    .line 30
    .line 31
    const v0, 0x636f3634

    .line 32
    .line 33
    .line 34
    if-eq p0, v0, :cond_1

    .line 35
    .line 36
    const v0, 0x73747373

    .line 37
    .line 38
    .line 39
    if-eq p0, v0, :cond_1

    .line 40
    .line 41
    const v0, 0x63747473

    .line 42
    .line 43
    .line 44
    if-ne p0, v0, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 p0, 0x0

    .line 48
    return p0

    .line 49
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 50
    return p0
.end method

.method private static parseTkHdAtom(Lcom/google/android/exoplayer2/util/ParsableByteArray;)I
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-static {v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->parseFullAtomVersion(I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 v0, 0x10

    .line 18
    .line 19
    :goto_0
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method private processDrmAtom(IIJI)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 8
    .line 9
    .line 10
    move/from16 v3, p2

    .line 11
    .line 12
    int-to-long v3, v3

    .line 13
    add-long v3, p3, v3

    .line 14
    .line 15
    move/from16 v5, p5

    .line 16
    .line 17
    int-to-long v5, v5

    .line 18
    add-long v5, p3, v5

    .line 19
    .line 20
    const-wide/16 v7, -0x1

    .line 21
    .line 22
    const/4 v9, 0x0

    .line 23
    move v10, v9

    .line 24
    move v11, v10

    .line 25
    :goto_0
    cmp-long v12, v5, v3

    .line 26
    .line 27
    if-gez v12, :cond_2

    .line 28
    .line 29
    iget-object v12, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 30
    .line 31
    invoke-virtual {v12, v5, v6}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v9}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 35
    .line 36
    .line 37
    iget-object v12, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 38
    .line 39
    iget-object v13, v1, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 40
    .line 41
    invoke-virtual {v12, v13, v9, v2}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 45
    .line 46
    .line 47
    move-result v12

    .line 48
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 49
    .line 50
    .line 51
    move-result v13

    .line 52
    const v14, 0x73696e66

    .line 53
    .line 54
    .line 55
    if-ne v13, v14, :cond_0

    .line 56
    .line 57
    move-wide v7, v5

    .line 58
    move v10, v12

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    sget v15, Lcom/apple/android/music/playback/util/Mp4Util;->ATOM_TYPE_FREE:I

    .line 61
    .line 62
    if-ne v13, v15, :cond_1

    .line 63
    .line 64
    if-ne v11, v14, :cond_1

    .line 65
    .line 66
    add-int/2addr v10, v12

    .line 67
    :cond_1
    :goto_1
    int-to-long v11, v12

    .line 68
    add-long/2addr v5, v11

    .line 69
    move v11, v13

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    cmp-long v1, v7, p3

    .line 72
    .line 73
    if-gtz v1, :cond_3

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    iget-object v1, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->pinfs:Ljava/util/Map;

    .line 77
    .line 78
    iget v2, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->trackId:I

    .line 79
    .line 80
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, [B

    .line 89
    .line 90
    if-nez v1, :cond_4

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    array-length v2, v1

    .line 94
    if-le v2, v10, :cond_5

    .line 95
    .line 96
    :goto_2
    return-void

    .line 97
    :cond_5
    iget-object v2, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 98
    .line 99
    invoke-virtual {v2, v7, v8}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 100
    .line 101
    .line 102
    iget-object v2, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 103
    .line 104
    invoke-virtual {v2, v1}, Ljava/io/RandomAccessFile;->write([B)V

    .line 105
    .line 106
    .line 107
    array-length v2, v1

    .line 108
    if-ge v2, v10, :cond_6

    .line 109
    .line 110
    iget-object v2, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 111
    .line 112
    array-length v1, v1

    .line 113
    sub-int/2addr v10, v1

    .line 114
    invoke-virtual {v2, v10}, Ljava/io/RandomAccessFile;->writeInt(I)V

    .line 115
    .line 116
    .line 117
    iget-object v1, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 118
    .line 119
    sget v2, Lcom/apple/android/music/playback/util/Mp4Util;->ATOM_TYPE_FREE:I

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Ljava/io/RandomAccessFile;->writeInt(I)V

    .line 122
    .line 123
    .line 124
    :cond_6
    iget-object v1, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 125
    .line 126
    const-wide/16 v2, 0x4

    .line 127
    .line 128
    add-long v2, p3, v2

    .line 129
    .line 130
    invoke-virtual {v1, v2, v3}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 131
    .line 132
    .line 133
    iget-object v0, v0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 134
    .line 135
    invoke-static/range {p1 .. p1}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->convertDrmAtom(I)I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    invoke-virtual {v0, v1}, Ljava/io/RandomAccessFile;->writeInt(I)V

    .line 140
    .line 141
    .line 142
    return-void
.end method

.method private processStSdAtom()V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->pinfs:Ljava/util/Map;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->trackId:I

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :cond_0
    new-instance v0, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 18
    .line 19
    const/16 v1, 0x8

    .line 20
    .line 21
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 25
    .line 26
    iget-object v3, v0, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual {v2, v3, v4, v1}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x4

    .line 33
    invoke-virtual {v0, v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    move v3, v4

    .line 41
    :goto_0
    if-ge v3, v2, :cond_6

    .line 42
    .line 43
    invoke-virtual {v0, v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 44
    .line 45
    .line 46
    iget-object v5, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 47
    .line 48
    iget-object v6, v0, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 49
    .line 50
    invoke-virtual {v5, v6, v4, v1}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    iget-object v5, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 64
    .line 65
    .line 66
    move-result-wide v5

    .line 67
    const-wide/16 v10, 0x8

    .line 68
    .line 69
    sub-long v10, v5, v10

    .line 70
    .line 71
    invoke-static {v8}, Lcom/apple/android/music/playback/util/Mp4Util;->isDrmAtom(I)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-eqz v5, :cond_4

    .line 76
    .line 77
    const v5, 0x64726d73

    .line 78
    .line 79
    .line 80
    if-ne v8, v5, :cond_1

    .line 81
    .line 82
    const/16 v12, 0x24

    .line 83
    .line 84
    move-object v7, p0

    .line 85
    invoke-direct/range {v7 .. v12}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->processDrmAtom(IIJI)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    move-object v7, p0

    .line 90
    const p0, 0x64726d69

    .line 91
    .line 92
    .line 93
    if-ne v8, p0, :cond_2

    .line 94
    .line 95
    const/16 v12, 0x56

    .line 96
    .line 97
    invoke-direct/range {v7 .. v12}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->processDrmAtom(IIJI)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    const p0, 0x64726d74

    .line 102
    .line 103
    .line 104
    if-ne v8, p0, :cond_3

    .line 105
    .line 106
    const/16 v12, 0x2e

    .line 107
    .line 108
    invoke-direct/range {v7 .. v12}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->processDrmAtom(IIJI)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_3
    const p0, 0x70363038

    .line 113
    .line 114
    .line 115
    if-ne v8, p0, :cond_5

    .line 116
    .line 117
    const/16 v12, 0x10

    .line 118
    .line 119
    invoke-direct/range {v7 .. v12}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->processDrmAtom(IIJI)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    move-object v7, p0

    .line 124
    :cond_5
    :goto_1
    iget-object p0, v7, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 125
    .line 126
    int-to-long v5, v9

    .line 127
    add-long/2addr v10, v5

    .line 128
    invoke-virtual {p0, v10, v11}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 129
    .line 130
    .line 131
    add-int/lit8 v3, v3, 0x1

    .line 132
    .line 133
    move-object p0, v7

    .line 134
    goto :goto_0

    .line 135
    :cond_6
    :goto_2
    return-void
.end method

.method private processTracks()V
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->trakAtoms:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_5

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    move-object v3, v2

    .line 24
    check-cast v3, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->mvhdAtom:Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 27
    .line 28
    const/4 v8, 0x1

    .line 29
    const/4 v9, 0x1

    .line 30
    const-wide/16 v5, 0x0

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-static/range {v3 .. v9}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;JLcom/google/android/exoplayer2/drm/DrmInitData;ZZ)Lcom/google/android/exoplayer2/extractor/mp4/Track;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    iget-object v4, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->dpInfos:Ljava/util/Map;

    .line 40
    .line 41
    iget v5, v2, Lcom/google/android/exoplayer2/extractor/mp4/Track;->id:I

    .line 42
    .line 43
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    move-object v6, v4

    .line 52
    check-cast v6, [B

    .line 53
    .line 54
    if-nez v6, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget v4, v2, Lcom/google/android/exoplayer2/extractor/mp4/Track;->type:I

    .line 58
    .line 59
    invoke-static {v4}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->convertTrackType(I)I

    .line 60
    .line 61
    .line 62
    move-result v10

    .line 63
    array-length v7, v6

    .line 64
    new-instance v4, Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;

    .line 65
    .line 66
    invoke-direct {v4}, Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4}, Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;->contextIdentitifer()I

    .line 70
    .line 71
    .line 72
    move-result v13

    .line 73
    const/4 v5, 0x2

    .line 74
    const/4 v8, 0x0

    .line 75
    const/4 v9, 0x0

    .line 76
    const/4 v11, 0x0

    .line 77
    const/4 v12, 0x0

    .line 78
    invoke-static/range {v5 .. v13}, Lcom/apple/android/music/renderer/javanative/SVDecryptorFactory;->create(I[BI[BIIZZI)Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    new-instance v5, Lorg/bytedeco/javacpp/IntPointer;

    .line 83
    .line 84
    const-wide/16 v6, 0x1

    .line 85
    .line 86
    invoke-direct {v5, v6, v7}, Lorg/bytedeco/javacpp/IntPointer;-><init>(J)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5, v9}, Lorg/bytedeco/javacpp/IntPointer;->put(I)Lorg/bytedeco/javacpp/IntPointer;

    .line 90
    .line 91
    .line 92
    const v6, 0x6d646961

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3, v6}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getContainerAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    const v6, 0x6d696e66

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v6}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getContainerAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    const v6, 0x7374626c

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v6}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getContainerAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    const/4 v6, 0x0

    .line 114
    invoke-static {v2, v3, v6}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;->parseStbl(Lcom/google/android/exoplayer2/extractor/mp4/Track;Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;Lcom/google/android/exoplayer2/extractor/GaplessInfoHolder;)Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    iget v3, v2, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;->maximumSize:I

    .line 119
    .line 120
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    const/4 v6, 0x0

    .line 125
    move v7, v6

    .line 126
    :goto_1
    iget v8, v2, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;->sampleCount:I

    .line 127
    .line 128
    if-ge v7, v8, :cond_4

    .line 129
    .line 130
    iget-object v8, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 131
    .line 132
    iget-object v9, v2, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;->offsets:[J

    .line 133
    .line 134
    aget-wide v9, v9, v7

    .line 135
    .line 136
    invoke-virtual {v8, v9, v10}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    iget-object v9, v2, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;->sizes:[I

    .line 144
    .line 145
    aget v9, v9, v7

    .line 146
    .line 147
    invoke-virtual {v8, v9}, Ljava/nio/Buffer;->limit(I)Ljava/nio/Buffer;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v3}, Ljava/nio/channels/FileChannel;->read(Ljava/nio/ByteBuffer;)I

    .line 151
    .line 152
    .line 153
    if-eqz v4, :cond_3

    .line 154
    .line 155
    invoke-virtual {v3}, Ljava/nio/Buffer;->position()I

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    if-lez v8, :cond_3

    .line 160
    .line 161
    invoke-virtual {v3}, Ljava/nio/Buffer;->position()I

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v4}, Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorPtr;->get()Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorNative;

    .line 169
    .line 170
    .line 171
    move-result-object v9

    .line 172
    invoke-virtual {v9, v3, v8, v5}, Lcom/apple/android/music/renderer/javanative/SVDecryptor$SVDecryptorNative;->decryptSample(Ljava/nio/ByteBuffer;ILorg/bytedeco/javacpp/IntPointer;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 176
    .line 177
    .line 178
    move-result v9

    .line 179
    if-gt v9, v8, :cond_2

    .line 180
    .line 181
    if-lez v9, :cond_2

    .line 182
    .line 183
    invoke-virtual {v3, v9}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 184
    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_2
    invoke-virtual {v3, v8}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 188
    .line 189
    .line 190
    :goto_2
    invoke-virtual {v5, v6}, Lorg/bytedeco/javacpp/IntPointer;->put(I)Lorg/bytedeco/javacpp/IntPointer;

    .line 191
    .line 192
    .line 193
    :cond_3
    iget-object v8, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 194
    .line 195
    iget-object v9, v2, Lcom/google/android/exoplayer2/extractor/mp4/TrackSampleTable;->offsets:[J

    .line 196
    .line 197
    aget-wide v9, v9, v7

    .line 198
    .line 199
    invoke-virtual {v8, v9, v10}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3, v6}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v3}, Ljava/nio/channels/FileChannel;->write(Ljava/nio/ByteBuffer;)I

    .line 206
    .line 207
    .line 208
    add-int/lit8 v7, v7, 0x1

    .line 209
    .line 210
    goto :goto_1

    .line 211
    :cond_4
    if-eqz v4, :cond_0

    .line 212
    .line 213
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 214
    .line 215
    .line 216
    goto/16 :goto_0

    .line 217
    .line 218
    :cond_5
    return-void
.end method

.method private readAtom()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 2
    .line 3
    iget v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 4
    .line 5
    int-to-long v2, v2

    .line 6
    sub-long/2addr v0, v2

    .line 7
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    add-long/2addr v2, v0

    .line 14
    iget v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomType:I

    .line 15
    .line 16
    const v1, 0x6d6f6f76

    .line 17
    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    iput-wide v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->moovEndPos:J

    .line 23
    .line 24
    goto/16 :goto_1

    .line 25
    .line 26
    :cond_0
    const v1, 0x6d766864

    .line 27
    .line 28
    .line 29
    if-ne v0, v1, :cond_1

    .line 30
    .line 31
    new-instance v1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->readAtomData()Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-direct {v1, v0, v2}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;-><init>(ILcom/google/android/exoplayer2/util/ParsableByteArray;)V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->mvhdAtom:Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 41
    .line 42
    goto/16 :goto_1

    .line 43
    .line 44
    :cond_1
    const v1, 0x7472616b

    .line 45
    .line 46
    .line 47
    if-ne v0, v1, :cond_2

    .line 48
    .line 49
    iget-object v1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->trakAtoms:Ljava/util/List;

    .line 50
    .line 51
    new-instance v5, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 52
    .line 53
    invoke-direct {v5, v0, v2, v3}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;-><init>(IJ)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :cond_2
    const v1, 0x746b6864

    .line 62
    .line 63
    .line 64
    if-ne v0, v1, :cond_3

    .line 65
    .line 66
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->readAtomData()Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->parseTkHdAtom(Lcom/google/android/exoplayer2/util/ParsableByteArray;)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    iput v1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->trackId:I

    .line 75
    .line 76
    new-instance v1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 77
    .line 78
    iget v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomType:I

    .line 79
    .line 80
    invoke-direct {v1, v2, v0}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;-><init>(ILcom/google/android/exoplayer2/util/ParsableByteArray;)V

    .line 81
    .line 82
    .line 83
    new-array v0, v4, [I

    .line 84
    .line 85
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->addAtomToCurrentTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom;[I)V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_1

    .line 89
    .line 90
    :cond_3
    const v1, 0x6d646961

    .line 91
    .line 92
    .line 93
    if-ne v0, v1, :cond_4

    .line 94
    .line 95
    new-instance v1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 96
    .line 97
    invoke-direct {v1, v0, v2, v3}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;-><init>(IJ)V

    .line 98
    .line 99
    .line 100
    new-array v0, v4, [I

    .line 101
    .line 102
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->addAtomToCurrentTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom;[I)V

    .line 103
    .line 104
    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :cond_4
    const v5, 0x6d646864

    .line 108
    .line 109
    .line 110
    if-eq v0, v5, :cond_a

    .line 111
    .line 112
    const v5, 0x68646c72    # 4.3148E24f

    .line 113
    .line 114
    .line 115
    if-ne v0, v5, :cond_5

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_5
    const v5, 0x6d696e66

    .line 119
    .line 120
    .line 121
    if-ne v0, v5, :cond_6

    .line 122
    .line 123
    new-instance v5, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 124
    .line 125
    invoke-direct {v5, v0, v2, v3}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;-><init>(IJ)V

    .line 126
    .line 127
    .line 128
    filled-new-array {v1}, [I

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-direct {p0, v5, v0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->addAtomToCurrentTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom;[I)V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_6
    const v6, 0x7374626c

    .line 137
    .line 138
    .line 139
    if-ne v0, v6, :cond_7

    .line 140
    .line 141
    new-instance v6, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 142
    .line 143
    invoke-direct {v6, v0, v2, v3}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;-><init>(IJ)V

    .line 144
    .line 145
    .line 146
    filled-new-array {v1, v5}, [I

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-direct {p0, v6, v0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->addAtomToCurrentTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom;[I)V

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_7
    const v7, 0x73747364

    .line 155
    .line 156
    .line 157
    if-ne v0, v7, :cond_8

    .line 158
    .line 159
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 160
    .line 161
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 162
    .line 163
    .line 164
    move-result-wide v2

    .line 165
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->processStSdAtom()V

    .line 166
    .line 167
    .line 168
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 169
    .line 170
    invoke-virtual {v0, v2, v3}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 171
    .line 172
    .line 173
    new-instance v0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 174
    .line 175
    iget v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomType:I

    .line 176
    .line 177
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->readAtomData()Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-direct {v0, v2, v3}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;-><init>(ILcom/google/android/exoplayer2/util/ParsableByteArray;)V

    .line 182
    .line 183
    .line 184
    filled-new-array {v1, v5, v6}, [I

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->addAtomToCurrentTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom;[I)V

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_8
    invoke-static {v0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->isSampleTableAtom(I)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_9

    .line 197
    .line 198
    new-instance v0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 199
    .line 200
    iget v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomType:I

    .line 201
    .line 202
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->readAtomData()Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    invoke-direct {v0, v2, v3}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;-><init>(ILcom/google/android/exoplayer2/util/ParsableByteArray;)V

    .line 207
    .line 208
    .line 209
    filled-new-array {v1, v5, v6}, [I

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->addAtomToCurrentTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom;[I)V

    .line 214
    .line 215
    .line 216
    goto :goto_1

    .line 217
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 218
    .line 219
    invoke-virtual {v0, v2, v3}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 220
    .line 221
    .line 222
    goto :goto_1

    .line 223
    :cond_a
    :goto_0
    new-instance v2, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 224
    .line 225
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->readAtomData()Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    invoke-direct {v2, v0, v3}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;-><init>(ILcom/google/android/exoplayer2/util/ParsableByteArray;)V

    .line 230
    .line 231
    .line 232
    filled-new-array {v1}, [I

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-direct {p0, v2, v0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->addAtomToCurrentTrak(Lcom/google/android/exoplayer2/extractor/mp4/Atom;[I)V

    .line 237
    .line 238
    .line 239
    :goto_1
    iput v4, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 240
    .line 241
    const/4 v0, 0x1

    .line 242
    iput v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->currentState:I

    .line 243
    .line 244
    return-void
.end method

.method private readAtomData()Lcom/google/android/exoplayer2/util/ParsableByteArray;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 4
    .line 5
    long-to-int v1, v1

    .line 6
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 10
    .line 11
    iget-object v1, v1, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 12
    .line 13
    iget-object v2, v0, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/16 v4, 0x8

    .line 17
    .line 18
    invoke-static {v1, v3, v2, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 22
    .line 23
    iget-object v2, v0, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 24
    .line 25
    iget-wide v5, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 26
    .line 27
    long-to-int p0, v5

    .line 28
    sub-int/2addr p0, v4

    .line 29
    invoke-virtual {v1, v2, v4, p0}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method private readAtomHeader()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->moovEndPos:J

    .line 8
    .line 9
    const-wide/16 v4, 0x0

    .line 10
    .line 11
    cmp-long v6, v2, v4

    .line 12
    .line 13
    if-lez v6, :cond_0

    .line 14
    .line 15
    cmp-long v2, v0, v2

    .line 16
    .line 17
    if-ltz v2, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    iput v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->currentState:I

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 24
    .line 25
    iget-object v3, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 26
    .line 27
    iget-object v3, v3, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/16 v7, 0x8

    .line 31
    .line 32
    invoke-virtual {v2, v3, v6, v7}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 33
    .line 34
    .line 35
    iget v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 36
    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    iput v7, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 42
    .line 43
    invoke-virtual {v2, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 44
    .line 45
    .line 46
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedInt()J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    iput-wide v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iput v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomType:I

    .line 61
    .line 62
    :cond_1
    iget-wide v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 63
    .line 64
    const-wide/16 v8, 0x1

    .line 65
    .line 66
    cmp-long v8, v2, v8

    .line 67
    .line 68
    if-nez v8, :cond_2

    .line 69
    .line 70
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 71
    .line 72
    iget-object v3, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 73
    .line 74
    iget-object v3, v3, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 75
    .line 76
    invoke-virtual {v2, v3, v7, v7}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 77
    .line 78
    .line 79
    iget v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 80
    .line 81
    add-int/2addr v2, v7

    .line 82
    iput v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 83
    .line 84
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedLongToLong()J

    .line 87
    .line 88
    .line 89
    move-result-wide v2

    .line 90
    iput-wide v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    cmp-long v2, v2, v4

    .line 94
    .line 95
    if-nez v2, :cond_3

    .line 96
    .line 97
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->length()J

    .line 100
    .line 101
    .line 102
    move-result-wide v2

    .line 103
    iget-object v4, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 104
    .line 105
    invoke-virtual {v4}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 106
    .line 107
    .line 108
    move-result-wide v4

    .line 109
    sub-long/2addr v2, v4

    .line 110
    iget v4, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 111
    .line 112
    int-to-long v4, v4

    .line 113
    add-long/2addr v2, v4

    .line 114
    iput-wide v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 115
    .line 116
    :cond_3
    :goto_0
    iget-wide v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 117
    .line 118
    iget v4, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 119
    .line 120
    int-to-long v4, v4

    .line 121
    cmp-long v2, v2, v4

    .line 122
    .line 123
    if-ltz v2, :cond_5

    .line 124
    .line 125
    iget v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomType:I

    .line 126
    .line 127
    invoke-static {v2}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->shouldProcessAtom(I)Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-eqz v2, :cond_4

    .line 132
    .line 133
    const/4 v0, 0x2

    .line 134
    iput v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->currentState:I

    .line 135
    .line 136
    return-void

    .line 137
    :cond_4
    iget-object v2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 138
    .line 139
    iget-wide v3, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 140
    .line 141
    add-long/2addr v0, v3

    .line 142
    invoke-virtual {v2, v0, v1}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 143
    .line 144
    .line 145
    iput v6, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->headerBytesRead:I

    .line 146
    .line 147
    const/4 v0, 0x1

    .line 148
    iput v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->currentState:I

    .line 149
    .line 150
    return-void

    .line 151
    :cond_5
    new-instance p0, Lcom/google/android/exoplayer2/ParserException;

    .line 152
    .line 153
    const-string v0, "Invalid atom size"

    .line 154
    .line 155
    invoke-direct {p0, v0}, Lcom/google/android/exoplayer2/ParserException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw p0
.end method

.method private static shouldProcessAtom(I)Z
    .locals 1

    .line 1
    const v0, 0x6d6f6f76

    .line 2
    .line 3
    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const v0, 0x6d766864

    .line 7
    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const v0, 0x7472616b

    .line 12
    .line 13
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    const v0, 0x746b6864

    .line 17
    .line 18
    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const v0, 0x6d646961

    .line 22
    .line 23
    .line 24
    if-eq p0, v0, :cond_1

    .line 25
    .line 26
    const v0, 0x6d646864

    .line 27
    .line 28
    .line 29
    if-eq p0, v0, :cond_1

    .line 30
    .line 31
    const v0, 0x68646c72    # 4.3148E24f

    .line 32
    .line 33
    .line 34
    if-eq p0, v0, :cond_1

    .line 35
    .line 36
    const v0, 0x6d696e66

    .line 37
    .line 38
    .line 39
    if-eq p0, v0, :cond_1

    .line 40
    .line 41
    const v0, 0x7374626c

    .line 42
    .line 43
    .line 44
    if-eq p0, v0, :cond_1

    .line 45
    .line 46
    const v0, 0x73747364

    .line 47
    .line 48
    .line 49
    if-eq p0, v0, :cond_1

    .line 50
    .line 51
    const v0, 0x73747473

    .line 52
    .line 53
    .line 54
    if-eq p0, v0, :cond_1

    .line 55
    .line 56
    const v0, 0x73747363

    .line 57
    .line 58
    .line 59
    if-eq p0, v0, :cond_1

    .line 60
    .line 61
    const v0, 0x7374737a

    .line 62
    .line 63
    .line 64
    if-eq p0, v0, :cond_1

    .line 65
    .line 66
    const v0, 0x73747a32

    .line 67
    .line 68
    .line 69
    if-eq p0, v0, :cond_1

    .line 70
    .line 71
    const v0, 0x7374636f

    .line 72
    .line 73
    .line 74
    if-eq p0, v0, :cond_1

    .line 75
    .line 76
    const v0, 0x636f3634

    .line 77
    .line 78
    .line 79
    if-eq p0, v0, :cond_1

    .line 80
    .line 81
    const v0, 0x73747373

    .line 82
    .line 83
    .line 84
    if-eq p0, v0, :cond_1

    .line 85
    .line 86
    const v0, 0x63747473

    .line 87
    .line 88
    .line 89
    if-ne p0, v0, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const/4 p0, 0x0

    .line 93
    return p0

    .line 94
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 95
    return p0
.end method


# virtual methods
.method public processAsset(Ljava/util/Map;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->assetFile:Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_6

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->assetFile:Ljava/io/File;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_6

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->assetFile:Ljava/io/File;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/apple/android/music/playback/util/Mp4Util;->isMp4(Ljava/io/File;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    if-eqz p1, :cond_6

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    iput-object p1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->dpInfos:Ljava/util/Map;

    .line 36
    .line 37
    iput-object p2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->pinfs:Ljava/util/Map;

    .line 38
    .line 39
    new-instance p1, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 40
    .line 41
    const/16 p2, 0x10

    .line 42
    .line 43
    invoke-direct {p1, p2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    iput-object p1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->mvhdAtom:Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 50
    .line 51
    new-instance p1, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->trakAtoms:Ljava/util/List;

    .line 57
    .line 58
    const-wide/16 p1, 0x0

    .line 59
    .line 60
    iput-wide p1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->moovEndPos:J

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    iput v0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomType:I

    .line 64
    .line 65
    iput-wide p1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->atomSize:J

    .line 66
    .line 67
    :try_start_0
    new-instance p1, Ljava/io/RandomAccessFile;

    .line 68
    .line 69
    iget-object p2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->assetFile:Ljava/io/File;

    .line 70
    .line 71
    const-string v0, "rw"

    .line 72
    .line 73
    invoke-direct {p1, p2, v0}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iput-object p1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 77
    .line 78
    const/4 p1, 0x1

    .line 79
    iput p1, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->currentState:I

    .line 80
    .line 81
    :goto_0
    iget p2, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->currentState:I

    .line 82
    .line 83
    const/4 v0, 0x4

    .line 84
    if-eq p2, v0, :cond_4

    .line 85
    .line 86
    if-eq p2, p1, :cond_3

    .line 87
    .line 88
    const/4 v0, 0x2

    .line 89
    if-eq p2, v0, :cond_2

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->readAtom()V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :catchall_0
    move-exception p1

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->readAtomHeader()V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->processTracks()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    .line 104
    .line 105
    iget-object p0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 106
    .line 107
    if-eqz p0, :cond_6

    .line 108
    .line 109
    :try_start_1
    invoke-virtual {p0}, Ljava/io/RandomAccessFile;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/playback/util/PurchaseAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 114
    .line 115
    if-eqz p0, :cond_5

    .line 116
    .line 117
    :try_start_2
    invoke-virtual {p0}, Ljava/io/RandomAccessFile;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 118
    .line 119
    .line 120
    :catch_0
    :cond_5
    throw p1

    .line 121
    :catch_1
    :cond_6
    :goto_2
    return-void
.end method
