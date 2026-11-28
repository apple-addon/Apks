.class public abstract Lorg/bytedeco/javacpp/indexer/HalfIndexer;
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

.method public static create(Ljava/nio/ShortBuffer;)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;-><init>(Ljava/nio/ShortBuffer;)V

    return-object v0
.end method

.method public static create(Ljava/nio/ShortBuffer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 5
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;-><init>(Ljava/nio/ShortBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create(Ljava/nio/ShortBuffer;[J)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 8
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;-><init>(Ljava/nio/ShortBuffer;[J)V

    return-object v0
.end method

.method public static create(Ljava/nio/ShortBuffer;[J[J)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 11
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;-><init>(Ljava/nio/ShortBuffer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 6
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 6

    if-eqz p2, :cond_1

    .line 14
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/Raw;->getInstance()Lorg/bytedeco/javacpp/indexer/Raw;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance p2, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object p2

    .line 15
    :cond_0
    new-instance p2, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/ShortPointer;->asBuffer()Ljava/nio/ShortBuffer;

    move-result-object p0

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/HalfBufferIndexer;-><init>(Ljava/nio/ShortBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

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
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfIndexer$1;

    move-object v3, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/HalfIndexer$1;-><init>([SLorg/bytedeco/javacpp/indexer/Index;Lorg/bytedeco/javacpp/ShortPointer;J)V

    return-object v0
.end method

.method public static varargs create(Lorg/bytedeco/javacpp/ShortPointer;[J)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 9
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;[J[J)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 12
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/HalfRawIndexer;-><init>(Lorg/bytedeco/javacpp/ShortPointer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/ShortPointer;[J[JZ)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 0

    .line 13
    invoke-static {p1, p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p1

    invoke-static {p0, p1, p3}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->create(Lorg/bytedeco/javacpp/ShortPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/HalfIndexer;

    move-result-object p0

    return-object p0
.end method

.method public static create([S)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfArrayIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/HalfArrayIndexer;-><init>([S)V

    return-object v0
.end method

.method public static create([SLorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/HalfArrayIndexer;-><init>([SLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create([S[J)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 7
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/HalfArrayIndexer;-><init>([S[J)V

    return-object v0
.end method

.method public static create([S[J[J)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 1

    .line 10
    new-instance v0, Lorg/bytedeco/javacpp/indexer/HalfArrayIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/HalfArrayIndexer;-><init>([S[J[J)V

    return-object v0
.end method

.method public static fromFloat(F)I
    .locals 5

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    ushr-int/lit8 v0, p0, 0x10

    .line 6
    .line 7
    const v1, 0x8000

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    const v1, 0x7fffffff

    .line 12
    .line 13
    .line 14
    and-int/2addr v1, p0

    .line 15
    add-int/lit16 v2, v1, 0x1000

    .line 16
    .line 17
    const v3, 0x7fffff

    .line 18
    .line 19
    .line 20
    const/high16 v4, 0x47800000    # 65536.0f

    .line 21
    .line 22
    if-lt v2, v4, :cond_2

    .line 23
    .line 24
    if-lt v1, v4, :cond_1

    .line 25
    .line 26
    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 27
    .line 28
    if-ge v2, v1, :cond_0

    .line 29
    .line 30
    or-int/lit16 p0, v0, 0x7c00

    .line 31
    .line 32
    return p0

    .line 33
    :cond_0
    or-int/lit16 v0, v0, 0x7c00

    .line 34
    .line 35
    and-int/2addr p0, v3

    .line 36
    ushr-int/lit8 p0, p0, 0xd

    .line 37
    .line 38
    or-int/2addr p0, v0

    .line 39
    return p0

    .line 40
    :cond_1
    or-int/lit16 p0, v0, 0x7bff

    .line 41
    .line 42
    return p0

    .line 43
    :cond_2
    const/high16 v4, 0x38800000

    .line 44
    .line 45
    if-lt v2, v4, :cond_3

    .line 46
    .line 47
    const p0, -0x37fff000

    .line 48
    .line 49
    .line 50
    add-int/2addr v1, p0

    .line 51
    ushr-int/lit8 p0, v1, 0xd

    .line 52
    .line 53
    or-int/2addr p0, v0

    .line 54
    return p0

    .line 55
    :cond_3
    const/high16 v4, 0x33000000

    .line 56
    .line 57
    if-ge v2, v4, :cond_4

    .line 58
    .line 59
    return v0

    .line 60
    :cond_4
    ushr-int/lit8 v1, v1, 0x17

    .line 61
    .line 62
    and-int/2addr p0, v3

    .line 63
    const/high16 v2, 0x800000

    .line 64
    .line 65
    or-int/2addr p0, v2

    .line 66
    add-int/lit8 v3, v1, -0x66

    .line 67
    .line 68
    ushr-int/2addr v2, v3

    .line 69
    add-int/2addr p0, v2

    .line 70
    rsub-int/lit8 v1, v1, 0x7e

    .line 71
    .line 72
    ushr-int/2addr p0, v1

    .line 73
    or-int/2addr p0, v0

    .line 74
    return p0
.end method

.method public static toFloat(I)F
    .locals 3

    .line 1
    and-int/lit16 v0, p0, 0x3ff

    .line 2
    .line 3
    and-int/lit16 v1, p0, 0x7c00

    .line 4
    .line 5
    const/16 v2, 0x7c00

    .line 6
    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    const v1, 0x3fc00

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-eqz v1, :cond_1

    .line 14
    .line 15
    const v2, 0x1c000

    .line 16
    .line 17
    .line 18
    add-int/2addr v1, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    if-eqz v0, :cond_3

    .line 21
    .line 22
    const v1, 0x1c400

    .line 23
    .line 24
    .line 25
    :cond_2
    shl-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    add-int/lit16 v1, v1, -0x400

    .line 28
    .line 29
    and-int/lit16 v2, v0, 0x400

    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    and-int/lit16 v0, v0, 0x3ff

    .line 34
    .line 35
    :cond_3
    :goto_0
    const v2, 0x8000

    .line 36
    .line 37
    .line 38
    and-int/2addr p0, v2

    .line 39
    shl-int/lit8 p0, p0, 0x10

    .line 40
    .line 41
    or-int/2addr v0, v1

    .line 42
    shl-int/lit8 v0, v0, 0xd

    .line 43
    .line 44
    or-int/2addr p0, v0

    .line 45
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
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

.method public get(JJ[F)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->get(JJ[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(JJ[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public get(J[F)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->get(J[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(J[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public get([J[F)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->get([J[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get([J[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public varargs getDouble([J)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->get([J)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    float-to-double p0, p0

    .line 6
    return-wide p0
.end method

.method public abstract put(JF)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public abstract put(JJF)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public abstract put(JJJF)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public varargs put(JJ[F)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->put(JJ[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(JJ[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public varargs put(J[F)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->put(J[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(J[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public abstract put([JF)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public varargs put([J[F)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->put([J[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put([J[FII)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
.end method

.method public putDouble([JD)Lorg/bytedeco/javacpp/indexer/HalfIndexer;
    .locals 0

    double-to-float p2, p2

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->put([JF)Lorg/bytedeco/javacpp/indexer/HalfIndexer;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/HalfIndexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/HalfIndexer;

    move-result-object p0

    return-object p0
.end method
