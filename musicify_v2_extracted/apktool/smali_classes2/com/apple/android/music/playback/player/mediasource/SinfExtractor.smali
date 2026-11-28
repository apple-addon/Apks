.class public final Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final ATOM_TYPE_UUID:I

.field private static final OFFSET_DRMI:I = 0x56

.field private static final OFFSET_DRMS:I = 0x24

.field private static final OFFSET_DRMT:I = 0x2e

.field private static final OFFSET_P608:I = 0x10

.field private static final SCHEME_TYPE_ITUNES:I

.field private static final STATE_COMPLETE:I = 0x3

.field private static final STATE_READ_ATOM:I = 0x2

.field private static final STATE_READ_HEADER:I = 0x1

.field private static final TAG:Ljava/lang/String; = "SinfExtractor"


# instance fields
.field private final assetFile:Ljava/io/File;

.field private atomData:Lcom/google/android/exoplayer2/util/ParsableByteArray;

.field private atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

.field private atomSize:J

.field private atomType:I

.field private containers:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;",
            ">;"
        }
    .end annotation
.end field

.field private currentState:I

.field private headerBytesRead:I

.field private sinf1:[B

.field private sinf2:[B

.field private sinfs1:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "[B>;"
        }
    .end annotation
.end field

.field private sinfs2:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "[B>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "UUID"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/exoplayer2/util/Util;->getIntegerCodeForString(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sput v0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->ATOM_TYPE_UUID:I

    .line 8
    .line 9
    const-string v0, "itun"

    .line 10
    .line 11
    invoke-static {v0}, Lcom/google/android/exoplayer2/util/Util;->getIntegerCodeForString(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sput v0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->SCHEME_TYPE_ITUNES:I

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Ljava/io/File;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->assetFile:Ljava/io/File;

    .line 8
    .line 9
    return-void
.end method

.method private static canHandleStream(Lcom/google/android/exoplayer2/extractor/Extractor;Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p0, p1}, Lcom/google/android/exoplayer2/extractor/Extractor;->sniff(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z

    .line 2
    .line 3
    .line 4
    move-result p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return p0

    .line 6
    :catch_0
    new-instance p0, Ljava/io/InterruptedIOException;

    .line 7
    .line 8
    const-string p1, "InterruptedException canHandleStream"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0

    .line 14
    :catch_1
    new-instance p0, Ljava/io/IOException;

    .line 15
    .line 16
    const-string p1, "IOException canHandleStream"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method private static hasExtractor(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;->setMp3ExtractorFlags(I)Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;->createExtractors()[Lcom/google/android/exoplayer2/extractor/Extractor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    array-length v2, v0

    .line 16
    const/4 v3, 0x0

    .line 17
    move v4, v3

    .line 18
    :goto_0
    if-ge v4, v2, :cond_1

    .line 19
    .line 20
    aget-object v5, v0, v4

    .line 21
    .line 22
    invoke-interface {p0}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->resetPeekPosition()V

    .line 23
    .line 24
    .line 25
    invoke-static {v5, p0}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->canHandleStream(Lcom/google/android/exoplayer2/extractor/Extractor;Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_0

    .line 30
    .line 31
    return v1

    .line 32
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v3
.end method

.method private static isDrmAtom(I)Z
    .locals 1

    .line 1
    const v0, 0x64726d73

    .line 2
    .line 3
    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const v0, 0x64726d69

    .line 7
    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const v0, 0x64726d74

    .line 12
    .line 13
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    const v0, 0x70363038

    .line 17
    .line 18
    .line 19
    if-ne p0, v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method private static isMp4(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Lcom/google/android/exoplayer2/extractor/mp4/Mp4Extractor;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/exoplayer2/extractor/mp4/Mp4Extractor;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/google/android/exoplayer2/extractor/mp4/Mp4Extractor;->sniff(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z

    .line 7
    .line 8
    .line 9
    move-result p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return p0

    .line 11
    :catch_0
    new-instance p0, Ljava/io/InterruptedIOException;

    .line 12
    .line 13
    const-string v0, "InterruptedException isMp4"

    .line 14
    .line 15
    invoke-direct {p0, v0}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0

    .line 19
    :catch_1
    new-instance p0, Ljava/io/IOException;

    .line 20
    .line 21
    const-string v0, "IOException isMp4"

    .line 22
    .line 23
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method private static isValidSinf(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)Z
    .locals 5

    .line 1
    add-int/lit8 v0, p1, 0x8

    .line 2
    .line 3
    :goto_0
    sub-int v1, v0, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v1, p2, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const v4, 0x7363686d

    .line 20
    .line 21
    .line 22
    if-ne v3, v4, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x4

    .line 25
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    sget p1, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->SCHEME_TYPE_ITUNES:I

    .line 33
    .line 34
    if-ne p0, p1, :cond_0

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_0
    return v2

    .line 39
    :cond_1
    add-int/2addr v0, v1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    return v2
.end method

.method private onAtomRead(J)V
    .locals 5

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x3

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v0, :cond_5

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 18
    .line 19
    iget-wide v3, v0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->endPosition:J

    .line 20
    .line 21
    cmp-long v0, v3, p1

    .line 22
    .line 23
    if-nez v0, :cond_5

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 32
    .line 33
    iget v3, v0, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->type:I

    .line 34
    .line 35
    const v4, 0x6d6f6f76

    .line 36
    .line 37
    .line 38
    if-ne v3, v4, :cond_1

    .line 39
    .line 40
    iput v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->currentState:I

    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->clear()V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_2

    .line 55
    .line 56
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 63
    .line 64
    invoke-virtual {v1, v0}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->add(Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    :goto_1
    iget v1, v0, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->type:I

    .line 68
    .line 69
    const v3, 0x7374626c

    .line 70
    .line 71
    .line 72
    if-ne v1, v3, :cond_3

    .line 73
    .line 74
    const v1, 0x73747364

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->parseStsdAtom(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    const v3, 0x7472616b

    .line 86
    .line 87
    .line 88
    if-ne v1, v3, :cond_0

    .line 89
    .line 90
    const v1, 0x746b6864

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v1}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->getLeafAtomOfType(I)Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->parseTkHdAtom(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf1:[B

    .line 102
    .line 103
    array-length v3, v1

    .line 104
    if-lez v3, :cond_4

    .line 105
    .line 106
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinfs1:Landroid/util/SparseArray;

    .line 107
    .line 108
    invoke-virtual {v3, v0, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinfs2:Landroid/util/SparseArray;

    .line 112
    .line 113
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf2:[B

    .line 114
    .line 115
    invoke-virtual {v1, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    new-array v0, v2, [B

    .line 119
    .line 120
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf1:[B

    .line 121
    .line 122
    new-array v0, v2, [B

    .line 123
    .line 124
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf2:[B

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_5
    iget p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->currentState:I

    .line 128
    .line 129
    if-eq p1, v1, :cond_6

    .line 130
    .line 131
    const/4 p1, 0x1

    .line 132
    iput p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->currentState:I

    .line 133
    .line 134
    iput v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 135
    .line 136
    :cond_6
    return-void
.end method

.method private static parseContainerAtom(I)Z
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
    const v0, 0x6d646961

    .line 12
    .line 13
    .line 14
    if-eq p0, v0, :cond_1

    .line 15
    .line 16
    const v0, 0x6d696e66

    .line 17
    .line 18
    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const v0, 0x7374626c

    .line 22
    .line 23
    .line 24
    if-ne p0, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0

    .line 29
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 30
    return p0
.end method

.method private parseDrmAtom(Lcom/google/android/exoplayer2/util/ParsableByteArray;III)V
    .locals 4

    .line 1
    add-int/2addr p4, p2

    .line 2
    :goto_0
    sub-int v0, p4, p2

    .line 3
    .line 4
    if-ge v0, p3, :cond_2

    .line 5
    .line 6
    invoke-virtual {p1, p4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->toReadableAtomName(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    const v2, 0x73696e66

    .line 21
    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-ne v1, v2, :cond_0

    .line 25
    .line 26
    invoke-static {p1, p4, v0}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->isValidSinf(Lcom/google/android/exoplayer2/util/ParsableByteArray;II)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    new-array v1, v0, [B

    .line 33
    .line 34
    iput-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf1:[B

    .line 35
    .line 36
    invoke-virtual {p1, p4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf1:[B

    .line 40
    .line 41
    array-length v2, v1

    .line 42
    invoke-virtual {p1, v1, v3, v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readBytes([BII)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    sget v2, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->ATOM_TYPE_UUID:I

    .line 47
    .line 48
    if-ne v1, v2, :cond_1

    .line 49
    .line 50
    new-array v1, v0, [B

    .line 51
    .line 52
    iput-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf2:[B

    .line 53
    .line 54
    invoke-virtual {p1, p4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf2:[B

    .line 58
    .line 59
    array-length v2, v1

    .line 60
    invoke-virtual {p1, v1, v3, v2}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readBytes([BII)V

    .line 61
    .line 62
    .line 63
    :cond_1
    :goto_1
    add-int/2addr p4, v0

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    return-void
.end method

.method private static parseLeafAtom(I)Z
    .locals 1

    .line 1
    const v0, 0x746b6864

    .line 2
    .line 3
    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const v0, 0x73747364

    .line 7
    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method private parseStsdAtom(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)V
    .locals 6

    .line 1
    iget-object p1, p1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 2
    .line 3
    const/16 v0, 0xc

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_4

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->getPosition()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->toReadableAtomName(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-static {v4}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->isDrmAtom(I)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_3

    .line 35
    .line 36
    const v5, 0x64726d73

    .line 37
    .line 38
    .line 39
    if-ne v4, v5, :cond_0

    .line 40
    .line 41
    const/16 v4, 0x24

    .line 42
    .line 43
    invoke-direct {p0, p1, v2, v3, v4}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->parseDrmAtom(Lcom/google/android/exoplayer2/util/ParsableByteArray;III)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    const v5, 0x64726d69

    .line 48
    .line 49
    .line 50
    if-ne v4, v5, :cond_1

    .line 51
    .line 52
    const/16 v4, 0x56

    .line 53
    .line 54
    invoke-direct {p0, p1, v2, v3, v4}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->parseDrmAtom(Lcom/google/android/exoplayer2/util/ParsableByteArray;III)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const v5, 0x64726d74

    .line 59
    .line 60
    .line 61
    if-ne v4, v5, :cond_2

    .line 62
    .line 63
    const/16 v4, 0x2e

    .line 64
    .line 65
    invoke-direct {p0, p1, v2, v3, v4}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->parseDrmAtom(Lcom/google/android/exoplayer2/util/ParsableByteArray;III)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    const v5, 0x70363038

    .line 70
    .line 71
    .line 72
    if-ne v4, v5, :cond_3

    .line 73
    .line 74
    const/16 v4, 0x10

    .line 75
    .line 76
    invoke-direct {p0, p1, v2, v3, v4}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->parseDrmAtom(Lcom/google/android/exoplayer2/util/ParsableByteArray;III)V

    .line 77
    .line 78
    .line 79
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    return-void
.end method

.method private parseTkHdAtom(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)I
    .locals 1

    .line 1
    iget-object p0, p1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;->data:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 2
    .line 3
    const/16 p1, 0x8

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {v0}, Lcom/google/android/exoplayer2/extractor/mp4/Atom;->parseFullAtomVersion(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/16 p1, 0x10

    .line 20
    .line 21
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->skipBytes(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method private readAtom(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    const-string v0, " headerBytesRead: "

    .line 2
    .line 3
    const-string v1, " size: "

    .line 4
    .line 5
    :try_start_0
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 6
    .line 7
    iget v4, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 8
    .line 9
    int-to-long v4, v4

    .line 10
    sub-long/2addr v2, v4

    .line 11
    invoke-interface {p1}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->getPosition()J

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    add-long/2addr v4, v2

    .line 16
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomData:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 17
    .line 18
    if-eqz v6, :cond_0

    .line 19
    .line 20
    iget-object v6, v6, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 21
    .line 22
    iget v7, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 23
    .line 24
    long-to-int v2, v2

    .line 25
    invoke-interface {p1, v6, v7, v2}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->readFully([BII)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 43
    .line 44
    new-instance v2, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;

    .line 45
    .line 46
    iget v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 47
    .line 48
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomData:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 49
    .line 50
    invoke-direct {v2, v3, v6}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;-><init>(ILcom/google/android/exoplayer2/util/ParsableByteArray;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v2}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;->add(Lcom/google/android/exoplayer2/extractor/mp4/Atom$LeafAtom;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catch_0
    move-exception p1

    .line 58
    goto :goto_1

    .line 59
    :catch_1
    move-exception p1

    .line 60
    goto :goto_2

    .line 61
    :cond_0
    long-to-int v2, v2

    .line 62
    invoke-interface {p1, v2}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->skipFully(I)V

    .line 63
    .line 64
    .line 65
    :cond_1
    :goto_0
    invoke-direct {p0, v4, v5}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->onAtomRead(J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    const-string v2, "InterruptedException readAtom atomType: "

    .line 84
    .line 85
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 89
    .line 90
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->toReadableAtomName(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 101
    .line 102
    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget p0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 109
    .line 110
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    :cond_3
    new-instance p0, Ljava/lang/InterruptedException;

    .line 118
    .line 119
    invoke-direct {p0, p1}, Ljava/lang/InterruptedException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p0

    .line 123
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    if-eqz p1, :cond_4

    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_5

    .line 134
    .line 135
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    const-string v2, "IOException readAtom atomType: "

    .line 138
    .line 139
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    iget v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 143
    .line 144
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->toReadableAtomName(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 155
    .line 156
    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    iget p0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 163
    .line 164
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    :cond_5
    new-instance p0, Ljava/io/IOException;

    .line 172
    .line 173
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p0
.end method

.method private readAtomHeader(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    const-string v0, " headerBytesRead: "

    .line 2
    .line 3
    const-string v1, " size: "

    .line 4
    .line 5
    const-string v2, "Invalid atom size type: "

    .line 6
    .line 7
    :try_start_0
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 8
    .line 9
    iget-object v3, v3, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/16 v5, 0x8

    .line 13
    .line 14
    invoke-interface {p1, v3, v4, v5}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->read([BII)I

    .line 15
    .line 16
    .line 17
    iget v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 18
    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    iput v5, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 22
    .line 23
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 24
    .line 25
    invoke-virtual {v3, v4}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->setPosition(I)V

    .line 26
    .line 27
    .line 28
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 29
    .line 30
    invoke-virtual {v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedInt()J

    .line 31
    .line 32
    .line 33
    move-result-wide v6

    .line 34
    iput-wide v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 37
    .line 38
    invoke-virtual {v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readInt()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iput v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    move-exception p1

    .line 46
    goto/16 :goto_2

    .line 47
    .line 48
    :catch_1
    move-exception p1

    .line 49
    goto/16 :goto_3

    .line 50
    .line 51
    :cond_0
    :goto_0
    iget v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 52
    .line 53
    invoke-direct {p0, v3}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->toReadableAtomName(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    iget-wide v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 57
    .line 58
    const-wide/16 v8, 0x1

    .line 59
    .line 60
    cmp-long v3, v6, v8

    .line 61
    .line 62
    if-nez v3, :cond_1

    .line 63
    .line 64
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 65
    .line 66
    iget-object v3, v3, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 67
    .line 68
    invoke-interface {p1, v3, v5, v5}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->readFully([BII)V

    .line 69
    .line 70
    .line 71
    iget v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 72
    .line 73
    add-int/2addr v3, v5

    .line 74
    iput v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 75
    .line 76
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 77
    .line 78
    invoke-virtual {v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;->readUnsignedLongToLong()J

    .line 79
    .line 80
    .line 81
    move-result-wide v6

    .line 82
    iput-wide v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_1
    const-wide/16 v8, 0x0

    .line 86
    .line 87
    cmp-long v3, v6, v8

    .line 88
    .line 89
    if-nez v3, :cond_2

    .line 90
    .line 91
    invoke-interface {p1}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->getLength()J

    .line 92
    .line 93
    .line 94
    move-result-wide v6

    .line 95
    invoke-interface {p1}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->getPosition()J

    .line 96
    .line 97
    .line 98
    move-result-wide v8

    .line 99
    sub-long/2addr v6, v8

    .line 100
    iget v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 101
    .line 102
    int-to-long v8, v3

    .line 103
    add-long/2addr v6, v8

    .line 104
    iput-wide v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 105
    .line 106
    :cond_2
    :goto_1
    iget-wide v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 107
    .line 108
    iget v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 109
    .line 110
    int-to-long v8, v3

    .line 111
    cmp-long v3, v6, v8

    .line 112
    .line 113
    if-ltz v3, :cond_6

    .line 114
    .line 115
    iget v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 116
    .line 117
    invoke-static {v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->parseContainerAtom(I)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_4

    .line 122
    .line 123
    invoke-interface {p1}, Lcom/google/android/exoplayer2/extractor/ExtractorInput;->getPosition()J

    .line 124
    .line 125
    .line 126
    move-result-wide v2

    .line 127
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 128
    .line 129
    add-long/2addr v2, v5

    .line 130
    iget p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 131
    .line 132
    int-to-long v5, p1

    .line 133
    sub-long/2addr v2, v5

    .line 134
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 135
    .line 136
    new-instance v5, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;

    .line 137
    .line 138
    iget v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 139
    .line 140
    invoke-direct {v5, v6, v2, v3}, Lcom/google/android/exoplayer2/extractor/mp4/Atom$ContainerAtom;-><init>(IJ)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v5}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 147
    .line 148
    iget p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 149
    .line 150
    int-to-long v7, p1

    .line 151
    cmp-long p1, v5, v7

    .line 152
    .line 153
    if-nez p1, :cond_3

    .line 154
    .line 155
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->onAtomRead(J)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_3
    const/4 p1, 0x1

    .line 160
    iput p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->currentState:I

    .line 161
    .line 162
    iput v4, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 163
    .line 164
    return-void

    .line 165
    :cond_4
    iget p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 166
    .line 167
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->parseLeafAtom(I)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    const/4 v2, 0x2

    .line 172
    if-eqz p1, :cond_5

    .line 173
    .line 174
    new-instance p1, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 175
    .line 176
    iget-wide v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 177
    .line 178
    long-to-int v3, v6

    .line 179
    invoke-direct {p1, v3}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 180
    .line 181
    .line 182
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomData:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 183
    .line 184
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 185
    .line 186
    iget-object v3, v3, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 187
    .line 188
    iget-object p1, p1, Lcom/google/android/exoplayer2/util/ParsableByteArray;->data:[B

    .line 189
    .line 190
    invoke-static {v3, v4, p1, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 191
    .line 192
    .line 193
    iput v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->currentState:I

    .line 194
    .line 195
    return-void

    .line 196
    :cond_5
    const/4 p1, 0x0

    .line 197
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomData:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 198
    .line 199
    iput v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->currentState:I

    .line 200
    .line 201
    return-void

    .line 202
    :cond_6
    new-instance p1, Lcom/google/android/exoplayer2/ParserException;

    .line 203
    .line 204
    new-instance v3, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    iget v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 210
    .line 211
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->toReadableAtomName(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 222
    .line 223
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    iget v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 230
    .line 231
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-direct {p1, v2}, Lcom/google/android/exoplayer2/ParserException;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 242
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    if-eqz p1, :cond_7

    .line 247
    .line 248
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    if-eqz v2, :cond_8

    .line 253
    .line 254
    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    const-string v2, "InterruptedException readAtomHeader atomType: "

    .line 257
    .line 258
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    iget v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 262
    .line 263
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->toReadableAtomName(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 274
    .line 275
    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    iget p0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 282
    .line 283
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    :cond_8
    new-instance p0, Ljava/io/IOException;

    .line 291
    .line 292
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    throw p0

    .line 296
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    if-eqz p1, :cond_9

    .line 301
    .line 302
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 303
    .line 304
    .line 305
    move-result v2

    .line 306
    if-eqz v2, :cond_a

    .line 307
    .line 308
    :cond_9
    new-instance p1, Ljava/lang/StringBuilder;

    .line 309
    .line 310
    const-string v2, "IOException readAtomHeader atomType: "

    .line 311
    .line 312
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    iget v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomType:I

    .line 316
    .line 317
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->toReadableAtomName(I)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomSize:J

    .line 328
    .line 329
    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    iget p0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->headerBytesRead:I

    .line 336
    .line 337
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    :cond_a
    new-instance p0, Ljava/io/IOException;

    .line 345
    .line 346
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw p0
.end method

.method private toReadableAtomName(I)Ljava/lang/String;
    .locals 4

    .line 1
    shr-int/lit8 p0, p1, 0x18

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 4
    .line 5
    int-to-char p0, p0

    .line 6
    shr-int/lit8 v0, p1, 0x10

    .line 7
    .line 8
    and-int/lit16 v0, v0, 0xff

    .line 9
    .line 10
    int-to-char v0, v0

    .line 11
    shr-int/lit8 v1, p1, 0x8

    .line 12
    .line 13
    and-int/lit16 v1, v1, 0xff

    .line 14
    .line 15
    int-to-char v1, v1

    .line 16
    and-int/lit16 p1, p1, 0xff

    .line 17
    .line 18
    int-to-char p1, p1

    .line 19
    const/4 v2, 0x4

    .line 20
    new-array v2, v2, [C

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-char p0, v2, v3

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    aput-char v0, v2, p0

    .line 27
    .line 28
    const/4 p0, 0x2

    .line 29
    aput-char v1, v2, p0

    .line 30
    .line 31
    const/4 p0, 0x3

    .line 32
    aput-char p1, v2, p0

    .line 33
    .line 34
    invoke-static {v2}, Ljava/lang/String;->valueOf([C)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method


# virtual methods
.method public extractSinfs(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/upstream/DataSpec;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->assetFile:Ljava/io/File;

    .line 4
    .line 5
    invoke-static {v1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/upstream/DataSpec;-><init>(Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    new-instance v3, Lcom/google/android/exoplayer2/upstream/FileDataSource;

    .line 13
    .line 14
    invoke-direct {v3}, Lcom/google/android/exoplayer2/upstream/FileDataSource;-><init>()V

    .line 15
    .line 16
    .line 17
    :try_start_0
    invoke-interface {v3, v0}, Lcom/google/android/exoplayer2/upstream/DataSource;->open(Lcom/google/android/exoplayer2/upstream/DataSpec;)J

    .line 18
    .line 19
    .line 20
    new-instance v0, Ljava/util/Stack;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/Stack;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->containers:Ljava/util/Stack;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    new-array v1, v0, [B

    .line 29
    .line 30
    iput-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf1:[B

    .line 31
    .line 32
    new-array v1, v0, [B

    .line 33
    .line 34
    iput-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinf2:[B

    .line 35
    .line 36
    new-instance v1, Landroid/util/SparseArray;

    .line 37
    .line 38
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinfs1:Landroid/util/SparseArray;

    .line 42
    .line 43
    new-instance v1, Landroid/util/SparseArray;

    .line 44
    .line 45
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinfs2:Landroid/util/SparseArray;

    .line 49
    .line 50
    new-instance v2, Lcom/google/android/exoplayer2/extractor/DefaultExtractorInput;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->assetFile:Ljava/io/File;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 55
    .line 56
    .line 57
    move-result-wide v6

    .line 58
    const-wide/16 v4, 0x0

    .line 59
    .line 60
    invoke-direct/range {v2 .. v7}, Lcom/google/android/exoplayer2/extractor/DefaultExtractorInput;-><init>(Lcom/google/android/exoplayer2/upstream/DataSource;JJ)V

    .line 61
    .line 62
    .line 63
    invoke-static {v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->isMp4(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    const/4 v1, 0x1

    .line 70
    iput v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->currentState:I

    .line 71
    .line 72
    new-instance v4, Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 73
    .line 74
    const/16 v5, 0x10

    .line 75
    .line 76
    invoke-direct {v4, v5}, Lcom/google/android/exoplayer2/util/ParsableByteArray;-><init>(I)V

    .line 77
    .line 78
    .line 79
    iput-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->atomHeader:Lcom/google/android/exoplayer2/util/ParsableByteArray;

    .line 80
    .line 81
    :goto_0
    iget v4, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->currentState:I

    .line 82
    .line 83
    const/4 v5, 0x3

    .line 84
    if-eq v4, v5, :cond_2

    .line 85
    .line 86
    if-eq v4, v1, :cond_1

    .line 87
    .line 88
    const/4 v5, 0x2

    .line 89
    if-eq v4, v5, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->readAtom(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    move-object p0, v0

    .line 98
    goto/16 :goto_5

    .line 99
    .line 100
    :catch_0
    move-exception v0

    .line 101
    move-object p0, v0

    .line 102
    goto :goto_3

    .line 103
    :catch_1
    move-exception v0

    .line 104
    move-object p0, v0

    .line 105
    goto/16 :goto_4

    .line 106
    .line 107
    :cond_1
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->readAtomHeader(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinfs1:Landroid/util/SparseArray;

    .line 112
    .line 113
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    :goto_1
    if-ge v0, v1, :cond_6

    .line 118
    .line 119
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinfs1:Landroid/util/SparseArray;

    .line 120
    .line 121
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinfs1:Landroid/util/SparseArray;

    .line 126
    .line 127
    invoke-virtual {v4, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    check-cast v4, [B

    .line 132
    .line 133
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->sinfs2:Landroid/util/SparseArray;

    .line 134
    .line 135
    invoke-virtual {v6, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    check-cast v6, [B

    .line 140
    .line 141
    invoke-virtual {p1, v2, v4, v6}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->addSinf(I[B[B)V

    .line 142
    .line 143
    .line 144
    if-eqz v4, :cond_3

    .line 145
    .line 146
    array-length v2, v4

    .line 147
    if-lez v2, :cond_3

    .line 148
    .line 149
    if-eqz v6, :cond_3

    .line 150
    .line 151
    array-length v2, v6

    .line 152
    if-lez v2, :cond_3

    .line 153
    .line 154
    invoke-virtual {p1, v5}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setProtectionType(I)V

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_3
    if-eqz v4, :cond_4

    .line 159
    .line 160
    array-length v2, v4

    .line 161
    if-lez v2, :cond_4

    .line 162
    .line 163
    const/4 v2, 0x6

    .line 164
    invoke-virtual {p1, v2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setProtectionType(I)V

    .line 165
    .line 166
    .line 167
    :cond_4
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_5
    invoke-static {v2}, Lcom/apple/android/music/playback/player/mediasource/SinfExtractor;->hasExtractor(Lcom/google/android/exoplayer2/extractor/ExtractorInput;)Z

    .line 171
    .line 172
    .line 173
    move-result p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 174
    if-eqz p0, :cond_7

    .line 175
    .line 176
    :cond_6
    invoke-interface {v3}, Lcom/google/android/exoplayer2/upstream/DataSource;->close()V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_7
    :try_start_1
    new-instance p0, Ljava/io/IOException;

    .line 181
    .line 182
    const-string v0, "Invalid FileFormat"

    .line 183
    .line 184
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw p0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 188
    :goto_3
    :try_start_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    if-eqz p0, :cond_8

    .line 193
    .line 194
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-eqz v0, :cond_9

    .line 199
    .line 200
    :cond_8
    new-instance p0, Ljava/lang/StringBuilder;

    .line 201
    .line 202
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 203
    .line 204
    .line 205
    const-string v0, "InterruptedException extractSinfs storeId: "

    .line 206
    .line 207
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 211
    .line 212
    .line 213
    move-result-wide v0

    .line 214
    invoke-virtual {p0, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    :cond_9
    new-instance p1, Ljava/lang/InterruptedException;

    .line 222
    .line 223
    invoke-direct {p1, p0}, Ljava/lang/InterruptedException;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw p1

    .line 227
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    if-eqz p0, :cond_a

    .line 232
    .line 233
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_b

    .line 238
    .line 239
    :cond_a
    new-instance p0, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 242
    .line 243
    .line 244
    const-string v0, "IOException extractSinfs storeId: "

    .line 245
    .line 246
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 250
    .line 251
    .line 252
    move-result-wide v0

    .line 253
    invoke-virtual {p0, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    :cond_b
    new-instance p1, Ljava/io/IOException;

    .line 261
    .line 262
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 266
    :goto_5
    invoke-interface {v3}, Lcom/google/android/exoplayer2/upstream/DataSource;->close()V

    .line 267
    .line 268
    .line 269
    throw p0
.end method
