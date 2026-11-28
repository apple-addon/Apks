.class public abstract Lorg/bytedeco/javacpp/indexer/CharIndexer;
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

.method public static create(Ljava/nio/CharBuffer;)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 2
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;-><init>(Ljava/nio/CharBuffer;)V

    return-object v0
.end method

.method public static create(Ljava/nio/CharBuffer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 5
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;-><init>(Ljava/nio/CharBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create(Ljava/nio/CharBuffer;[J)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 8
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;-><init>(Ljava/nio/CharBuffer;[J)V

    return-object v0
.end method

.method public static create(Ljava/nio/CharBuffer;[J[J)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 11
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;-><init>(Ljava/nio/CharBuffer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/CharPointer;)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;-><init>(Lorg/bytedeco/javacpp/CharPointer;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/CharPointer;Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 6
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;-><init>(Lorg/bytedeco/javacpp/CharPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/CharPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 6

    if-eqz p2, :cond_1

    .line 14
    invoke-static {}, Lorg/bytedeco/javacpp/indexer/Raw;->getInstance()Lorg/bytedeco/javacpp/indexer/Raw;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance p2, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;-><init>(Lorg/bytedeco/javacpp/CharPointer;Lorg/bytedeco/javacpp/indexer/Index;)V

    return-object p2

    .line 15
    :cond_0
    new-instance p2, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/CharPointer;->asBuffer()Ljava/nio/CharBuffer;

    move-result-object p0

    invoke-direct {p2, p0, p1}, Lorg/bytedeco/javacpp/indexer/CharBufferIndexer;-><init>(Ljava/nio/CharBuffer;Lorg/bytedeco/javacpp/indexer/Index;)V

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

    new-array v1, p2, [C

    .line 18
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/CharPointer;->get([C)Lorg/bytedeco/javacpp/CharPointer;

    .line 19
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharIndexer$1;

    move-object v3, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/CharIndexer$1;-><init>([CLorg/bytedeco/javacpp/indexer/Index;Lorg/bytedeco/javacpp/CharPointer;J)V

    return-object v0
.end method

.method public static varargs create(Lorg/bytedeco/javacpp/CharPointer;[J)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 9
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;-><init>(Lorg/bytedeco/javacpp/CharPointer;[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/CharPointer;[J[J)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 12
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/CharRawIndexer;-><init>(Lorg/bytedeco/javacpp/CharPointer;[J[J)V

    return-object v0
.end method

.method public static create(Lorg/bytedeco/javacpp/CharPointer;[J[JZ)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 0

    .line 13
    invoke-static {p1, p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p1

    invoke-static {p0, p1, p3}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->create(Lorg/bytedeco/javacpp/CharPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method

.method public static create([C)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;

    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;-><init>([C)V

    return-object v0
.end method

.method public static create([CLorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;-><init>([CLorg/bytedeco/javacpp/indexer/Index;)V

    return-object v0
.end method

.method public static varargs create([C[J)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 7
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;-><init>([C[J)V

    return-object v0
.end method

.method public static create([C[J[J)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 1

    .line 10
    new-instance v0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;

    invoke-direct {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;-><init>([C[J[J)V

    return-object v0
.end method


# virtual methods
.method public abstract get(J)C
.end method

.method public abstract get(JJ)C
.end method

.method public abstract get(JJJ)C
.end method

.method public varargs abstract get([J)C
.end method

.method public get(JJ[C)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->get(JJ[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(JJ[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public get(J[C)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->get(J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get(J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public get([J[C)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->get([J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract get([J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public varargs getDouble([J)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->get([J)C

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    int-to-double p0, p0

    .line 6
    return-wide p0
.end method

.method public abstract put(JC)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public abstract put(JJC)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public abstract put(JJJC)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public varargs put(JJ[C)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 8

    .line 2
    array-length v7, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->put(JJ[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(JJ[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public varargs put(J[C)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 6

    .line 1
    array-length v5, p3

    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->put(J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put(J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public abstract put([JC)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public varargs put([J[C)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 2

    .line 3
    array-length v0, p2

    const/4 v1, 0x0

    invoke-virtual {p0, p1, p2, v1, v0}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->put([J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method

.method public abstract put([J[CII)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end method

.method public putDouble([JD)Lorg/bytedeco/javacpp/indexer/CharIndexer;
    .locals 0

    double-to-int p2, p2

    int-to-char p2, p2

    .line 2
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->put([JC)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lorg/bytedeco/javacpp/indexer/CharIndexer;->putDouble([JD)Lorg/bytedeco/javacpp/indexer/CharIndexer;

    move-result-object p0

    return-object p0
.end method
