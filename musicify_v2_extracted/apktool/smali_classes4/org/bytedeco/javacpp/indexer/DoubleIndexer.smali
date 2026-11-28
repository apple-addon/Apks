.class public abstract Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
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

.method public static create(Ljava/nio/DoubleBuffer;)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;-><init>(Ljava/nio/DoubleBuffer;)V

    return-object v0
.end method

.method public static create(Ljava/nio/DoubleBuffer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 5
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;-><init>(Ljava/nio/DoubleBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create(Ljava/nio/DoubleBuffer;[J)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 8
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;-><init>(Ljava/nio/DoubleBuffer;[J)V

    return-object v0
.end method

.method public static create(Ljava/nio/DoubleBuffer;[J[J)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 11
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;-><init>(Ljava/nio/DoubleBuffer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/DoublePointer;)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;-><init>(Lorg/bytedeco/javacpp/DoublePointer;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 6
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;-><init>(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 6

    if-eqz p2, :cond_1

    .line 14
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/Raw;->getInstance()Lorg/bytedeco/javacpp/indexer/Raw;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance p2, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;-><init>(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object p2

    .line 15
    :cond_0
    new-instance p2, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/DoublePointer;->asBuffer()Ljava/nio/DoubleBuffer;

    move-result-object p0

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleBufferIndexer;-><init>(Ljava/nio/DoubleBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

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

    new-array v1, p2, [D

    .line 18
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/DoublePointer;->get([D)Lorg/bytedeco/javacpp/DoublePointer;

    .line 19
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleIndexer$1;

    move-object v3, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer$1;-><init>([DLorg/bytedeco/javacpp/indexer/Index;Lorg/bytedeco/javacpp/DoublePointer;J)V

    return-object v0
.end method

.method public static varargs create(Lorg/bytedeco/javacpp/DoublePointer;[J)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 9
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;-><init>(Lorg/bytedeco/javacpp/DoublePointer;[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/DoublePointer;[J[J)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 12
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/DoubleRawIndexer;-><init>(Lorg/bytedeco/javacpp/DoublePointer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/DoublePointer;[J[JZ)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 0

    .line 13
    invoke-static {p1, p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p1

    invoke-static {p0, p1, p3}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->create(Lorg/bytedeco/javacpp/DoublePointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public static create([D)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleArrayIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/DoubleArrayIndexer;-><init>([D)V

    return-object v0
.end method

.method public static create([DLorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleArrayIndexer;-><init>([DLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create([D[J)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 7
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleArrayIndexer;-><init>([D[J)V

    return-object v0
.end method

.method public static create([D[J[J)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 1

    .line 10
    new-instance v0, Lorg/bytedeco/javacpp/indexer/DoubleArrayIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/DoubleArrayIndexer;-><init>([D[J[J)V

    return-object v0
.end method


# virtual methods
.method public abstract get(J)D
.end method

.method public abstract get(JJ)D
.end method

.method public abstract get(JJJ)D
.end method

.method public varargs abstract get([J)D
.end method

.method public get(JJ[D)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->get(JJ[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(JJ[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public get(J[D)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->get(J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public get([J[D)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->get([J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get([J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public varargs getDouble([J)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->get([J)D

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public abstract put(JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public abstract put(JJD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public abstract put(JJJD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public varargs put(JJ[D)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->put(JJ[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(JJ[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public varargs put(J[D)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->put(J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public abstract put([JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public varargs put([J[D)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->put([J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put([J[DII)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
.end method

.method public putDouble([JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->put([JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/DoubleIndexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/DoubleIndexer;

    move-result-object p0

    return-object p0
.end method
