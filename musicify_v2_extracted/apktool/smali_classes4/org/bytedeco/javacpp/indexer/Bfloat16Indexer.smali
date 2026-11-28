.class public abstract Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.super Lorg/bytedeco/javacpp/indexer/Indexer;
.source "MusicApp"


# static fields
.field public static final VALUE_BYTES:I = 0x2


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

.method public static create(Ljava/nio/ShortBuffer;)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;-><init>(Ljava/nio/ShortBuffer;)V

    return-object v0
.end method

.method public static create(Ljava/nio/ShortBuffer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 5
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;-><init>(Ljava/nio/ShortBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create(Ljava/nio/ShortBuffer;[J)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 8
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;-><init>(Ljava/nio/ShortBuffer;[J)V

    return-object v0
.end method

.method public static create(Ljava/nio/ShortBuffer;[J[J)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 11
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;-><init>(Ljava/nio/ShortBuffer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 6
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 6

    if-eqz p2, :cond_1

    .line 14
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/Raw;->getInstance()Lorg/bytedeco/javacpp/indexer/Raw;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance p2, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object p2

    .line 15
    :cond_0
    new-instance p2, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/ShortPointer;->asBuffer()Ljava/nio/ShortBuffer;

    move-result-object p0

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/Bfloat16BufferIndexer;-><init>(Ljava/nio/ShortBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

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

    new-array v1, p2, [S

    .line 18
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/ShortPointer;->get([S)Lorg/bytedeco/javacpp/ShortPointer;

    .line 19
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer$1;

    move-object v3, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer$1;-><init>([SLorg/bytedeco/javacpp/indexer/Index;Lorg/bytedeco/javacpp/ShortPointer;J)V

    return-object v0
.end method

.method public static varargs create(Lorg/bytedeco/javacpp/ShortPointer;[J)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 9
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;[J[J)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 12
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Bfloat16RawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;[J[JZ)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 0

    .line 13
    invoke-static {p1, p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p1

    invoke-static {p0, p1, p3}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->create(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;

    move-result-object p0

    return-object p0
.end method

.method public static create([S)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16ArrayIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/Bfloat16ArrayIndexer;-><init>([S)V

    return-object v0
.end method

.method public static create([SLorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16ArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Bfloat16ArrayIndexer;-><init>([SLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create([S[J)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 7
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16ArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/Bfloat16ArrayIndexer;-><init>([S[J)V

    return-object v0
.end method

.method public static create([S[J[J)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 1

    .line 10
    new-instance v0, Lorg/bytedeco/javacpp/indexer/Bfloat16ArrayIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Bfloat16ArrayIndexer;-><init>([S[J[J)V

    return-object v0
.end method

.method public static fromFloat(F)I
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    ushr-int/lit8 p0, p0, 0x10

    .line 6
    .line 7
    return p0
.end method

.method public static toFloat(I)F
    .locals 0

    .line 1
    shl-int/lit8 p0, p0, 0x10

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method


# virtual methods
.method public abstract get(J)F
.end method

.method public abstract get(JJ)F
.end method

.method public abstract get(JJJ)F
.end method

.method public varargs abstract get([J)F
.end method

.method public get(JJ[F)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->get(JJ[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(JJ[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public get(J[F)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->get(J[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(J[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public get([J[F)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->get([J[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get([J[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public varargs getDouble([J)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->get([J)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    float-to-double p0, p0

    .line 6
    return-wide p0
.end method

.method public abstract put(JF)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public abstract put(JJF)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public abstract put(JJJF)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public varargs put(JJ[F)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->put(JJ[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(JJ[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public varargs put(J[F)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->put(J[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(J[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public abstract put([JF)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public varargs put([J[F)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->put([J[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put([J[FII)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
.end method

.method public putDouble([JD)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;
    .locals 0

    double-to-float p2, p2

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->put([JF)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/Bfloat16Indexer;

    move-result-object p0

    return-object p0
.end method
