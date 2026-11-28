.class public Lorg/bytedeco/javacpp/indexer/OneIndex;
.super Lorg/bytedeco/javacpp/indexer/Index;
.source "MusicApp"


# direct methods
.method public constructor <init>(J)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput-wide p1, v0, v1

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/indexer/Index;-><init>([J)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public index(J)J
    .locals 0

    .line 1
    return-wide p1
.end method

.method public index(JJ)J
    .locals 0

    .line 2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p0
.end method

.method public index(JJJ)J
    .locals 0

    .line 3
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p0
.end method

.method public varargs index([J)J
    .locals 1

    .line 4
    array-length p0, p1

    const/4 v0, 0x1

    if-ne p0, v0, :cond_0

    const/4 p0, 0x0

    .line 5
    aget-wide p0, p1, p0

    return-wide p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p0
.end method
