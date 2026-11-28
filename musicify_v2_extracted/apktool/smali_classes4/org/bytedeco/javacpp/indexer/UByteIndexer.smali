.class public abstract Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.super Lorg/bytedeco/javacpp/indexer/Indexer;
.source "MusicApp"


# static fields
.field public static final VALUE_BYTES:I = 0x1


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/indexer/Index;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public constructor <init>([J[J)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Indexer;-><init>([J[J)V

    return-void
.end method

.method public static create(Ljava/nio/ByteBuffer;)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;)V

    return-object v0
.end method

.method public static create(Ljava/nio/ByteBuffer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 5
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create(Ljava/nio/ByteBuffer;[J)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 8
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;[J)V

    return-object v0
.end method

.method public static create(Ljava/nio/ByteBuffer;[J[J)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 11
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 6
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 6

    if-eqz p2, :cond_1

    .line 14
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/Raw;->getInstance()Lorg/bytedeco/javacpp/indexer/Raw;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance p2, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object p2

    .line 15
    :cond_0
    new-instance p2, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->asBuffer()Ljava/nio/ByteBuffer;

    move-result-object p0

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object p2

    .line 16
    :cond_1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->position()J

    move-result-wide v4

    .line 17
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    move-result-wide v0

    sub-long/2addr v0, v4

    const-wide/32 v2, 0x7fffffff

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    long-to-int p2, v0

    new-array v1, p2, [B

    .line 18
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/BytePointer;->get([B)Lorg/bytedeco/javacpp/BytePointer;

    .line 19
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteIndexer$1;

    move-object v3, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/UByteIndexer$1;-><init>([BLorg/bytedeco/javacpp/indexer/Index;Lorg/bytedeco/javacpp/BytePointer;J)V

    return-object v0
.end method

.method public static varargs create(Lorg/bytedeco/javacpp/BytePointer;[J)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 9
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;[J[J)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 12
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;[J[JZ)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 0

    .line 13
    invoke-static {p1, p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p1

    invoke-static {p0, p1, p3}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->create(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public static create([B)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;-><init>([B)V

    return-object v0
.end method

.method public static create([BLorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create([B[J)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 7
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;-><init>([B[J)V

    return-object v0
.end method

.method public static create([B[J[J)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 1

    .line 10
    new-instance v0, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UByteArrayIndexer;-><init>([B[J[J)V

    return-object v0
.end method


# virtual methods
.method public abstract get(J)I
.end method

.method public abstract get(JJ)I
.end method

.method public abstract get(JJJ)I
.end method

.method public varargs abstract get([J)I
.end method

.method public get(JJ[I)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->get(JJ[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(JJ[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public get(J[I)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->get(J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public get([J[I)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->get([J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get([J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public varargs getDouble([J)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->get([J)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    int-to-double p0, p0

    .line 6
    return-wide p0
.end method

.method public abstract put(JI)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public abstract put(JJI)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public abstract put(JJJI)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public varargs put(JJ[I)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->put(JJ[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(JJ[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public varargs put(J[I)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->put(J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public abstract put([JI)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public varargs put([J[I)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->put([J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put([J[III)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public putDouble([JD)Lorg/bytedeco/javacpp/indexer/UByteIndexer;
    .locals 0

    double-to-int p2, p2

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/UByteIndexer;->put([JI)Lorg/bytedeco/javacpp/indexer/UByteIndexer;

    move-result-object p0

    return-object p0
.end method
