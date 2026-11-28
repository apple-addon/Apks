.class public abstract Lorg/bytedeco/javacpp/indexer/LongIndexer;
.super Lorg/bytedeco/javacpp/indexer/Indexer;
.source "MusicApp"


# static fields
.field public static final VALUE_BYTES:I = 0x8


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

.method public static create(Ljava/nio/LongBuffer;)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;-><init>(Ljava/nio/LongBuffer;)V

    return-object v0
.end method

.method public static create(Ljava/nio/LongBuffer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 5
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;-><init>(Ljava/nio/LongBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create(Ljava/nio/LongBuffer;[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 8
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;-><init>(Ljava/nio/LongBuffer;[J)V

    return-object v0
.end method

.method public static create(Ljava/nio/LongBuffer;[J[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 11
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;-><init>(Ljava/nio/LongBuffer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/LongPointer;)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;-><init>(Lorg/bytedeco/javacpp/LongPointer;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 6
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;-><init>(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 6

    if-eqz p2, :cond_1

    .line 14
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/Raw;->getInstance()Lorg/bytedeco/javacpp/indexer/Raw;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance p2, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;-><init>(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object p2

    .line 15
    :cond_0
    new-instance p2, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/LongPointer;->asBuffer()Ljava/nio/LongBuffer;

    move-result-object p0

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/LongBufferIndexer;-><init>(Ljava/nio/LongBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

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

    new-array v1, p2, [J

    .line 18
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/LongPointer;->get([J)Lorg/bytedeco/javacpp/LongPointer;

    .line 19
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongIndexer$1;

    move-object v3, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/LongIndexer$1;-><init>([JLorg/bytedeco/javacpp/indexer/Index;Lorg/bytedeco/javacpp/LongPointer;J)V

    return-object v0
.end method

.method public static varargs create(Lorg/bytedeco/javacpp/LongPointer;[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 9
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;-><init>(Lorg/bytedeco/javacpp/LongPointer;[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/LongPointer;[J[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 12
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/LongRawIndexer;-><init>(Lorg/bytedeco/javacpp/LongPointer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/LongPointer;[J[JZ)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 0

    .line 13
    invoke-static {p1, p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p1

    invoke-static {p0, p1, p3}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->create(Lorg/bytedeco/javacpp/LongPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/LongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public static create([J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongArrayIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/LongArrayIndexer;-><init>([J)V

    return-object v0
.end method

.method public static create([JLorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/LongArrayIndexer;-><init>([JLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create([J[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 7
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/LongArrayIndexer;-><init>([J[J)V

    return-object v0
.end method

.method public static create([J[J[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 1

    .line 10
    new-instance v0, Lorg/bytedeco/javacpp/indexer/LongArrayIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/LongArrayIndexer;-><init>([J[J[J)V

    return-object v0
.end method


# virtual methods
.method public abstract get(J)J
.end method

.method public abstract get(JJ)J
.end method

.method public abstract get(JJJ)J
.end method

.method public varargs abstract get([J)J
.end method

.method public get(JJ[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->get(JJ[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(JJ[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public get(J[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->get(J[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(J[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public get([J[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->get([J[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get([J[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public varargs getDouble([J)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->get([J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    long-to-double p0, p0

    .line 6
    return-wide p0
.end method

.method public abstract put(JJ)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public abstract put(JJJ)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public abstract put(JJJJ)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public varargs put(JJ[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->put(JJ[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(JJ[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public varargs put(J[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->put(J[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(J[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public abstract put([JJ)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public varargs put([J[J)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->put([J[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put([J[JII)Lorg/bytedeco/javacpp/indexer/LongIndexer;
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/LongIndexer;

    move-result-object p0

    return-object p0
.end method

.method public putDouble([JD)Lorg/bytedeco/javacpp/indexer/LongIndexer;
    .locals 0

    double-to-long p2, p2

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/LongIndexer;->put([JJ)Lorg/bytedeco/javacpp/indexer/LongIndexer;

    move-result-object p0

    return-object p0
.end method
