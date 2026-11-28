.class public Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;
.super Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.source "MusicApp"


# static fields
.field protected static final RAW:Lorg/bytedeco/javacpp/indexer/Raw;


# instance fields
.field protected array:[B

.field protected buffer:Ljava/nio/ByteBuffer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/Raw;->getInstance()Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>([B)V
    .locals 2

    .line 1
    array-length v0, p1

    int-to-long v0, v0

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/indexer/Index;->create(J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>([BLorg/bytedeco/javacpp/indexer/Index;)V
    .locals 0

    .line 4
    invoke-direct {p0, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    .line 5
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    return-void
.end method

.method public varargs constructor <init>([B[J)V
    .locals 0

    .line 2
    invoke-static {p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>([B[J[J)V
    .locals 0

    .line 3
    invoke-static {p2, p3}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic array()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array()[B

    move-result-object p0

    return-object p0
.end method

.method public array()[B
    .locals 0

    .line 2
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    return-object p0
.end method

.method public get(J)B
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p0

    long-to-int p0, p0

    aget-byte p0, v0, p0

    return p0
.end method

.method public get(JJ)B
    .locals 1

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p0

    long-to-int p0, p0

    aget-byte p0, v0, p0

    return p0
.end method

.method public get(JJJ)B
    .locals 1

    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p0

    long-to-int p0, p0

    aget-byte p0, v0, p0

    return p0
.end method

.method public varargs get([J)B
    .locals 1

    .line 6
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide p0

    long-to-int p0, p0

    aget-byte p0, v0, p0

    return p0
.end method

.method public get(JJ[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    add-int v1, p6, v0

    .line 4
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    aget-byte v2, v2, v3

    aput-byte v2, p5, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get(J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    add-int v1, p4, v0

    .line 2
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    aget-byte v2, v2, v3

    aput-byte v2, p3, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public get([J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 5

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    add-int v1, p3, v0

    .line 7
    iget-object v2, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v3

    long-to-int v3, v3

    add-int/2addr v3, v0

    aget-byte v2, v2, v3

    aput-byte v2, p2, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public getBuffer()Ljava/nio/ByteBuffer;
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->buffer:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->buffer:Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->buffer:Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    return-object p0
.end method

.method public getByte(J)B
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 2
    .line 3
    long-to-int p1, p1

    .line 4
    aget-byte p0, p0, p1

    .line 5
    .line 6
    return p0
.end method

.method public getChar(J)C
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v1, p0

    .line 8
    add-int/lit8 v1, v1, -0x1

    .line 9
    .line 10
    int-to-long v1, v1

    .line 11
    invoke-static {p1, p2, v1, v2}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Raw;->getChar([BJ)C

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->getChar(I)C

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0
.end method

.method public getDouble(J)D
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v1, p0

    .line 8
    add-int/lit8 v1, v1, -0x7

    .line 9
    .line 10
    int-to-long v1, v1

    .line 11
    invoke-static {p1, p2, v1, v2}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Raw;->getDouble([BJ)D

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    return-wide p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->getDouble(I)D

    .line 26
    .line 27
    .line 28
    move-result-wide p0

    .line 29
    return-wide p0
.end method

.method public getFloat(J)F
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v1, p0

    .line 8
    add-int/lit8 v1, v1, -0x3

    .line 9
    .line 10
    int-to-long v1, v1

    .line 11
    invoke-static {p1, p2, v1, v2}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Raw;->getFloat([BJ)F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->getFloat(I)F

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0
.end method

.method public getInt(J)I
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v1, p0

    .line 8
    add-int/lit8 v1, v1, -0x3

    .line 9
    .line 10
    int-to-long v1, v1

    .line 11
    invoke-static {p1, p2, v1, v2}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Raw;->getInt([BJ)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0
.end method

.method public getLong(J)J
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v1, p0

    .line 8
    add-int/lit8 v1, v1, -0x7

    .line 9
    .line 10
    int-to-long v1, v1

    .line 11
    invoke-static {p1, p2, v1, v2}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Raw;->getLong([BJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    return-wide p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->getLong(I)J

    .line 26
    .line 27
    .line 28
    move-result-wide p0

    .line 29
    return-wide p0
.end method

.method public getShort(J)S
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v1, p0

    .line 8
    add-int/lit8 v1, v1, -0x1

    .line 9
    .line 10
    int-to-long v1, v1

    .line 11
    invoke-static {p1, p2, v1, v2}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Raw;->getShort([BJ)S

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0
.end method

.method public put(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide p1

    long-to-int p1, p1

    aput-byte p3, v0, p1

    return-object p0
.end method

.method public put(JJB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide p1

    long-to-int p1, p1

    aput-byte p5, v0, p1

    return-object p0
.end method

.method public put(JJJB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJJ)J

    move-result-wide p1

    long-to-int p1, p1

    aput-byte p7, v0, p1

    return-object p0
.end method

.method public put(JJ[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p7, :cond_0

    .line 4
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(JJ)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p6, v0

    aget-byte v3, p5, v3

    aput-byte v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put(J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p5, :cond_0

    .line 2
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;->index(J)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p4, v0

    aget-byte v3, p3, v3

    aput-byte v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public put([JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 3

    .line 6
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v1

    long-to-int p1, v1

    aput-byte p2, v0, p1

    return-object p0
.end method

.method public put([J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 4

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_0

    .line 7
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;->index([J)J

    move-result-wide v2

    long-to-int v2, v2

    add-int/2addr v2, v0

    add-int v3, p3, v0

    aget-byte v3, p2, v3

    aput-byte v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public putByte(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 2
    .line 3
    long-to-int p1, p1

    .line 4
    aput-byte p3, v0, p1

    .line 5
    .line 6
    return-object p0
.end method

.method public putChar(JC)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 4

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    add-int/lit8 v2, v2, -0x1

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    invoke-static {p1, p2, v2, v3}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, v1, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putChar([BJC)V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    long-to-int p1, p1

    .line 24
    invoke-virtual {v0, p1, p3}, Ljava/nio/ByteBuffer;->putChar(IC)Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public putDouble(JD)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 6

    .line 2
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    array-length v2, v1

    add-int/lit8 v2, v2, -0x7

    int-to-long v2, v2

    invoke-static {p1, p2, v2, v3}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    move-result-wide v2

    move-wide v4, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/Raw;->putDouble([BJD)V

    return-object p0

    :cond_0
    move-wide v4, p3

    .line 4
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    move-result-object p3

    long-to-int p1, p1

    invoke-virtual {p3, p1, v4, v5}, Ljava/nio/ByteBuffer;->putDouble(ID)Ljava/nio/ByteBuffer;

    return-object p0
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public putFloat(JF)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 4

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    add-int/lit8 v2, v2, -0x3

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    invoke-static {p1, p2, v2, v3}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, v1, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putFloat([BJF)V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    long-to-int p1, p1

    .line 24
    invoke-virtual {v0, p1, p3}, Ljava/nio/ByteBuffer;->putFloat(IF)Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public putInt(JI)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 4

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    add-int/lit8 v2, v2, -0x3

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    invoke-static {p1, p2, v2, v3}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, v1, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putInt([BJI)V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    long-to-int p1, p1

    .line 24
    invoke-virtual {v0, p1, p3}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public putLong(JJ)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 6

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    add-int/lit8 v2, v2, -0x7

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    invoke-static {p1, p2, v2, v3}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    move-wide v4, p3

    .line 16
    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/Raw;->putLong([BJJ)V

    .line 17
    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    move-wide v4, p3

    .line 21
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    long-to-int p1, p1

    .line 26
    invoke-virtual {p3, p1, v4, v5}, Ljava/nio/ByteBuffer;->putLong(IJ)Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public putShort(JS)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 4

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->RAW:Lorg/bytedeco/javacpp/indexer/Raw;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    add-int/lit8 v2, v2, -0x1

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    invoke-static {p1, p2, v2, v3}, Lorg/bytedeco/javacpp/indexer/Indexer;->checkIndex(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, v1, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Raw;->putShort([BJS)V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->getBuffer()Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    long-to-int p1, p1

    .line 24
    invoke-virtual {v0, p1, p3}, Ljava/nio/ByteBuffer;->putShort(IS)Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;

    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public bridge synthetic reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;->array:[B

    .line 3
    .line 4
    return-void
.end method
