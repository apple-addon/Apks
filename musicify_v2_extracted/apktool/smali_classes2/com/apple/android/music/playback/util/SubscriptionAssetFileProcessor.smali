.class public final Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final STATE_COMPLETE:I = 0x3

.field private static final STATE_READ_ATOM:I = 0x2

.field private static final STATE_READ_HEADER:I = 0x1


# instance fields
.field private final assetFile:Ljava/io/File;

.field private atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

.field private atomSize:J

.field private atomType:I

.field private currentState:I

.field private headerBytesRead:I

.field private input:Ljava/io/RandomAccessFile;

.field private moovEndPos:J

.field private sinfs1:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;"
        }
    .end annotation
.end field

.field private sinfs2:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "[B>;"
        }
    .end annotation
.end field

.field private trackId:I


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
    iput v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->assetFile:Ljava/io/File;

    .line 8
    .line 9
    return-void
.end method

.method private static parseTkHdAtom(Ljava/io/RandomAccessFile;I)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {p0, v1, v2, p1}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    invoke-static {p0}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->parseFullAtomVersion(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    const/16 p0, 0x8

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 p0, 0x10

    .line 26
    .line 27
    :goto_0
    invoke-virtual {v0, p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
.end method

.method private processDrmAtom(IJI)V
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
    move/from16 v3, p1

    .line 11
    .line 12
    int-to-long v3, v3

    .line 13
    add-long v3, p2, v3

    .line 14
    .line 15
    move/from16 v5, p4

    .line 16
    .line 17
    int-to-long v5, v5

    .line 18
    add-long v5, p2, v5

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
    iget-object v12, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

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
    iget-object v12, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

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
    move v11, v12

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
    if-ne v10, v14, :cond_1

    .line 65
    .line 66
    add-int/2addr v11, v12

    .line 67
    :cond_1
    :goto_1
    int-to-long v14, v12

    .line 68
    add-long/2addr v5, v14

    .line 69
    move v10, v13

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    cmp-long v1, v7, p2

    .line 72
    .line 73
    if-gtz v1, :cond_3

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_3
    iget-object v1, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->sinfs1:Ljava/util/Map;

    .line 77
    .line 78
    iget v2, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->trackId:I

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
    iget-object v2, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->sinfs2:Ljava/util/Map;

    .line 91
    .line 92
    if-eqz v2, :cond_4

    .line 93
    .line 94
    iget v3, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->trackId:I

    .line 95
    .line 96
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    check-cast v2, [B

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    const/4 v2, 0x0

    .line 108
    :goto_2
    if-nez v1, :cond_5

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_5
    array-length v3, v1

    .line 112
    if-eqz v2, :cond_6

    .line 113
    .line 114
    array-length v9, v2

    .line 115
    :cond_6
    add-int/2addr v3, v9

    .line 116
    if-le v3, v11, :cond_7

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_7
    iget-object v4, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 120
    .line 121
    invoke-virtual {v4, v7, v8}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 122
    .line 123
    .line 124
    iget-object v4, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 125
    .line 126
    invoke-virtual {v4, v1}, Ljava/io/RandomAccessFile;->write([B)V

    .line 127
    .line 128
    .line 129
    if-eqz v2, :cond_8

    .line 130
    .line 131
    iget-object v1, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Ljava/io/RandomAccessFile;->write([B)V

    .line 134
    .line 135
    .line 136
    :cond_8
    if-ge v3, v11, :cond_9

    .line 137
    .line 138
    iget-object v1, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 139
    .line 140
    sub-int/2addr v11, v3

    .line 141
    invoke-virtual {v1, v11}, Ljava/io/RandomAccessFile;->writeInt(I)V

    .line 142
    .line 143
    .line 144
    iget-object v0, v0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 145
    .line 146
    sget v1, Lcom/apple/android/music/playback/util/Mp4Util;->ATOM_TYPE_FREE:I

    .line 147
    .line 148
    invoke-virtual {v0, v1}, Ljava/io/RandomAccessFile;->writeInt(I)V

    .line 149
    .line 150
    .line 151
    :cond_9
    :goto_3
    return-void
.end method

.method private processStsdAtom(I)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->sinfs1:Ljava/util/Map;

    .line 8
    .line 9
    iget v3, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->trackId:I

    .line 10
    .line 11
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-interface {v2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 22
    .line 23
    int-to-long v2, p1

    .line 24
    add-long/2addr v0, v2

    .line 25
    invoke-virtual {p0, v0, v1}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-instance v2, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 30
    .line 31
    const/16 v3, 0x8

    .line 32
    .line 33
    invoke-direct {v2, v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iget-object v4, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 37
    .line 38
    iget-object v5, v2, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-virtual {v4, v5, v6, v3}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 42
    .line 43
    .line 44
    const/4 v4, 0x4

    .line 45
    invoke-virtual {v2, v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    move v5, v6

    .line 53
    :goto_0
    if-ge v5, v4, :cond_5

    .line 54
    .line 55
    invoke-virtual {v2, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 56
    .line 57
    .line 58
    iget-object v7, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 59
    .line 60
    iget-object v8, v2, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 61
    .line 62
    invoke-virtual {v7, v8, v6, v3}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    iget-object v9, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 74
    .line 75
    invoke-virtual {v9}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 76
    .line 77
    .line 78
    move-result-wide v9

    .line 79
    const-wide/16 v11, 0x8

    .line 80
    .line 81
    sub-long/2addr v9, v11

    .line 82
    invoke-static {v8}, Lcom/apple/android/music/playback/util/Mp4Util;->isDrmAtom(I)Z

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    if-eqz v11, :cond_4

    .line 87
    .line 88
    const v11, 0x64726d73

    .line 89
    .line 90
    .line 91
    if-ne v8, v11, :cond_1

    .line 92
    .line 93
    const/16 v8, 0x24

    .line 94
    .line 95
    invoke-direct {p0, v7, v9, v10, v8}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->processDrmAtom(IJI)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    const v11, 0x64726d69

    .line 100
    .line 101
    .line 102
    if-ne v8, v11, :cond_2

    .line 103
    .line 104
    const/16 v8, 0x56

    .line 105
    .line 106
    invoke-direct {p0, v7, v9, v10, v8}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->processDrmAtom(IJI)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_2
    const v11, 0x64726d74

    .line 111
    .line 112
    .line 113
    if-ne v8, v11, :cond_3

    .line 114
    .line 115
    const/16 v8, 0x2e

    .line 116
    .line 117
    invoke-direct {p0, v7, v9, v10, v8}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->processDrmAtom(IJI)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    const v11, 0x70363038

    .line 122
    .line 123
    .line 124
    if-ne v8, v11, :cond_4

    .line 125
    .line 126
    const/16 v8, 0x10

    .line 127
    .line 128
    invoke-direct {p0, v7, v9, v10, v8}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->processDrmAtom(IJI)V

    .line 129
    .line 130
    .line 131
    :cond_4
    :goto_1
    iget-object v8, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 132
    .line 133
    int-to-long v11, v7

    .line 134
    add-long/2addr v9, v11

    .line 135
    invoke-virtual {v8, v9, v10}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 136
    .line 137
    .line 138
    add-int/lit8 v5, v5, 0x1

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 142
    .line 143
    int-to-long v2, p1

    .line 144
    add-long/2addr v0, v2

    .line 145
    invoke-virtual {p0, v0, v1}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method private readAtom()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomSize:J

    .line 2
    .line 3
    iget v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

    .line 4
    .line 5
    int-to-long v2, v2

    .line 6
    sub-long/2addr v0, v2

    .line 7
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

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
    iget v4, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomType:I

    .line 15
    .line 16
    const v5, 0x6d6f6f76

    .line 17
    .line 18
    .line 19
    if-ne v4, v5, :cond_0

    .line 20
    .line 21
    iput-wide v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->moovEndPos:J

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const v2, 0x7472616b

    .line 25
    .line 26
    .line 27
    if-ne v4, v2, :cond_1

    .line 28
    .line 29
    const/4 v0, -0x1

    .line 30
    iput v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->trackId:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const v2, 0x746b6864

    .line 34
    .line 35
    .line 36
    if-ne v4, v2, :cond_2

    .line 37
    .line 38
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 39
    .line 40
    long-to-int v0, v0

    .line 41
    invoke-static {v2, v0}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->parseTkHdAtom(Ljava/io/RandomAccessFile;I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iput v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->trackId:I

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const v2, 0x73747364

    .line 49
    .line 50
    .line 51
    if-ne v4, v2, :cond_3

    .line 52
    .line 53
    long-to-int v0, v0

    .line 54
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->processStsdAtom(I)V

    .line 55
    .line 56
    .line 57
    :cond_3
    :goto_0
    const/4 v0, 0x0

    .line 58
    iput v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

    .line 59
    .line 60
    const/4 v0, 0x1

    .line 61
    iput v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->currentState:I

    .line 62
    .line 63
    return-void
.end method

.method private readAtomHeader()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->moovEndPos:J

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
    const/4 v0, 0x3

    .line 20
    iput v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->currentState:I

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 24
    .line 25
    iget-object v3, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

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
    iget v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

    .line 36
    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    iput v7, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 42
    .line 43
    invoke-virtual {v2, v6}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 44
    .line 45
    .line 46
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedInt()J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    iput-wide v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomSize:J

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iput v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomType:I

    .line 61
    .line 62
    :cond_1
    iget-wide v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomSize:J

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
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 71
    .line 72
    iget-object v3, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 73
    .line 74
    iget-object v3, v3, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 75
    .line 76
    invoke-virtual {v2, v3, v7, v7}, Ljava/io/RandomAccessFile;->readFully([BII)V

    .line 77
    .line 78
    .line 79
    iget v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

    .line 80
    .line 81
    add-int/2addr v2, v7

    .line 82
    iput v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

    .line 83
    .line 84
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedLongToLong()J

    .line 87
    .line 88
    .line 89
    move-result-wide v2

    .line 90
    iput-wide v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomSize:J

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
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/io/RandomAccessFile;->length()J

    .line 100
    .line 101
    .line 102
    move-result-wide v2

    .line 103
    iget-object v4, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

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
    iget v4, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

    .line 111
    .line 112
    int-to-long v4, v4

    .line 113
    add-long/2addr v2, v4

    .line 114
    iput-wide v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomSize:J

    .line 115
    .line 116
    :cond_3
    :goto_0
    iget-wide v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomSize:J

    .line 117
    .line 118
    iget v4, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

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
    iget v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomType:I

    .line 126
    .line 127
    invoke-static {v2}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->shouldProcessAtom(I)Z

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
    iput v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->currentState:I

    .line 135
    .line 136
    return-void

    .line 137
    :cond_4
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 138
    .line 139
    iget-wide v3, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomSize:J

    .line 140
    .line 141
    add-long/2addr v0, v3

    .line 142
    invoke-virtual {v2, v0, v1}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 143
    .line 144
    .line 145
    iput v6, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->headerBytesRead:I

    .line 146
    .line 147
    const/4 v0, 0x1

    .line 148
    iput v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->currentState:I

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
    const v0, 0x7472616b

    .line 7
    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const v0, 0x746b6864

    .line 12
    .line 13
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    const v0, 0x6d646961

    .line 17
    .line 18
    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const v0, 0x6d696e66

    .line 22
    .line 23
    .line 24
    if-eq p0, v0, :cond_1

    .line 25
    .line 26
    const v0, 0x7374626c

    .line 27
    .line 28
    .line 29
    if-eq p0, v0, :cond_1

    .line 30
    .line 31
    const v0, 0x73747364

    .line 32
    .line 33
    .line 34
    if-ne p0, v0, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    return p0

    .line 39
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 40
    return p0
.end method


# virtual methods
.method public processAsset(Ljava/util/Map;Ljava/util/Map;)V
    .locals 4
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
    iget-object v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->assetFile:Ljava/io/File;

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
    iget-object v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->assetFile:Ljava/io/File;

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
    iget-object v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->assetFile:Ljava/io/File;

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
    const/4 v0, 0x0

    .line 36
    :try_start_0
    new-instance v1, Ljava/io/RandomAccessFile;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->assetFile:Ljava/io/File;

    .line 39
    .line 40
    const-string v3, "rw"

    .line 41
    .line 42
    invoke-direct {v1, v2, v3}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->sinfs1:Ljava/util/Map;

    .line 48
    .line 49
    iput-object p2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->sinfs2:Ljava/util/Map;

    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    iput p1, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->currentState:I

    .line 53
    .line 54
    new-instance p2, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 55
    .line 56
    const/16 v1, 0x10

    .line 57
    .line 58
    invoke-direct {p2, v1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 59
    .line 60
    .line 61
    iput-object p2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 62
    .line 63
    :goto_0
    iget p2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->currentState:I

    .line 64
    .line 65
    const/4 v1, 0x3

    .line 66
    if-eq p2, v1, :cond_4

    .line 67
    .line 68
    if-eq p2, p1, :cond_3

    .line 69
    .line 70
    const/4 v1, 0x2

    .line 71
    if-eq p2, v1, :cond_2

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->readAtom()V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception p1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->readAtomHeader()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 85
    .line 86
    if-eqz p1, :cond_6

    .line 87
    .line 88
    :try_start_1
    invoke-virtual {p1}, Ljava/io/RandomAccessFile;->close()V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 92
    .line 93
    return-void

    .line 94
    :goto_1
    iget-object p2, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;

    .line 95
    .line 96
    if-eqz p2, :cond_5

    .line 97
    .line 98
    :try_start_2
    invoke-virtual {p2}, Ljava/io/RandomAccessFile;->close()V

    .line 99
    .line 100
    .line 101
    iput-object v0, p0, Lcom/apple/android/music/playback/util/SubscriptionAssetFileProcessor;->input:Ljava/io/RandomAccessFile;
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 102
    .line 103
    :catch_0
    :cond_5
    throw p1

    .line 104
    :catch_1
    :cond_6
    :goto_2
    return-void
.end method
