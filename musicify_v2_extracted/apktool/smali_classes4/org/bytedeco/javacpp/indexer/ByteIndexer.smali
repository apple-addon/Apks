.class public abstract Lorg/bytedeco/javacpp/indexer/ByteIndexer;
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

.method public static create(Ljava/nio/ByteBuffer;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;)V

    return-object v0
.end method

.method public static create(Ljava/nio/ByteBuffer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 5
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create(Ljava/nio/ByteBuffer;[J)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 8
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;[J)V

    return-object v0
.end method

.method public static create(Ljava/nio/ByteBuffer;[J[J)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 11
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 6
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 6

    if-eqz p2, :cond_1

    .line 14
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/Raw;->getInstance()Lorg/bytedeco/javacpp/indexer/Raw;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance p2, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object p2

    .line 15
    :cond_0
    new-instance p2, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->asBuffer()Ljava/nio/ByteBuffer;

    move-result-object p0

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteBufferIndexer;-><init>(Ljava/nio/ByteBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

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
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteIndexer$1;

    move-object v3, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/ByteIndexer$1;-><init>([BLorg/bytedeco/javacpp/indexer/Index;Lorg/bytedeco/javacpp/BytePointer;J)V

    return-object v0
.end method

.method public static varargs create(Lorg/bytedeco/javacpp/BytePointer;[J)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 9
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;[J[J)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 12
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteRawIndexer;-><init>(Lorg/bytedeco/javacpp/BytePointer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/BytePointer;[J[JZ)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 13
    invoke-static {p1, p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p1

    invoke-static {p0, p1, p3}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->create(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public static create([B)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;-><init>([B)V

    return-object v0
.end method

.method public static create([BLorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;-><init>([BLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create([B[J)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 7
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;-><init>([B[J)V

    return-object v0
.end method

.method public static create([B[J[J)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 1

    .line 10
    new-instance v0, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteArrayIndexer;-><init>([B[J[J)V

    return-object v0
.end method


# virtual methods
.method public abstract get(J)B
.end method

.method public abstract get(JJ)B
.end method

.method public abstract get(JJJ)B
.end method

.method public varargs abstract get([J)B
.end method

.method public get(JJ[B)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->get(JJ[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(JJ[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public get(J[B)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->get(J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public get([J[B)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->get([J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get([J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public getBfloat16(J)F
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->getShort(J)S

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->toFloat(I)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getBoolean(J)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->get(J)B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public abstract getByte(J)B
.end method

.method public abstract getChar(J)C
.end method

.method public abstract getDouble(J)D
.end method

.method public varargs getDouble([J)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->get([J)B

    move-result p0

    int-to-double p0, p0

    return-wide p0
.end method

.method public abstract getFloat(J)F
.end method

.method public getHalf(J)F
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->getShort(J)S

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->toFloat(I)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public abstract getInt(J)I
.end method

.method public abstract getLong(J)J
.end method

.method public abstract getShort(J)S
.end method

.method public getUByte(J)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->getByte(J)B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    and-int/lit16 p0, p0, 0xff

    .line 6
    .line 7
    return p0
.end method

.method public getUInt(J)J
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->getInt(J)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    int-to-long p0, p0

    .line 6
    const-wide v0, 0xffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr p0, v0

    .line 12
    return-wide p0
.end method

.method public getULong(J)Ljava/math/BigInteger;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->getLong(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->toBigInteger(J)Ljava/math/BigInteger;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getUShort(J)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->getShort(J)S

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const p1, 0xffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p0, p1

    .line 9
    return p0
.end method

.method public abstract put(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public abstract put(JJB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public abstract put(JJJB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public varargs put(JJ[B)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->put(JJ[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(JJ[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public varargs put(J[B)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->put(J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public abstract put([JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public varargs put([J[B)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->put([J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put([J[BII)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public putBfloat16(JF)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 1
    invoke-static {p3}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->fromFloat(F)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    int-to-short p3, p3

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->putShort(JS)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public putBoolean(JZ)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->put(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public abstract putByte(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public abstract putChar(JC)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public abstract putDouble(JD)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public putDouble([JD)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    double-to-int p2, p2

    int-to-byte p2, p2

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->put([JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract putFloat(JF)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public putHalf(JF)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 1
    invoke-static {p3}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->fromFloat(F)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    int-to-short p3, p3

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->putShort(JS)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public abstract putInt(JI)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public abstract putLong(JJ)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public abstract putShort(JS)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
.end method

.method public putUByte(JI)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 1
    int-to-byte p3, p3

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->putByte(JB)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public putUInt(JJ)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 1
    long-to-int p3, p3

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->putInt(JI)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public putULong(JLjava/math/BigInteger;)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 2

    .line 1
    invoke-static {p3}, Lorg/bytedeco/javacpp/indexer/ULongIndexer;->fromBigInteger(Ljava/math/BigInteger;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, p1, p2, v0, v1}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->putLong(JJ)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public putUShort(JI)Lorg/bytedeco/javacpp/indexer/ByteIndexer;
    .locals 0

    .line 1
    int-to-short p3, p3

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/ByteIndexer;->putShort(JS)Lorg/bytedeco/javacpp/indexer/ByteIndexer;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method
