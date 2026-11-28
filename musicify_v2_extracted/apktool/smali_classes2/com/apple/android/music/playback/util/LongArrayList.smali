.class public final Lcom/apple/android/music/playback/util/LongArrayList;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final DEFAULT_CAPACITY:I = 0xa

.field private static final EMPTY_ELEMENTS:[J

.field private static final MAX_CAPACITY:I = 0x7ffffff7


# instance fields
.field private elements:[J

.field private size:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    sput-object v0, Lcom/apple/android/music/playback/util/LongArrayList;->EMPTY_ELEMENTS:[J

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/apple/android/music/playback/util/LongArrayList;->EMPTY_ELEMENTS:[J

    iput-object v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-array p1, p1, [J

    iput-object p1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    const/4 p1, 0x0

    .line 6
    iput p1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    return-void
.end method


# virtual methods
.method public add(IJ)V
    .locals 3

    if-ltz p1, :cond_0

    .line 3
    iget v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    if-gt p1, v0, :cond_0

    add-int/lit8 v0, v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->ensureCapacity(I)V

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    add-int/lit8 v1, p1, 0x1

    iget v2, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    sub-int/2addr v2, p1

    invoke-static {v0, p1, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    aput-wide p2, v0, p1

    .line 7
    iget p1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    return-void

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p0
.end method

.method public add(J)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/util/LongArrayList;->ensureCapacity(I)V

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    iget v1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    aput-wide p1, v0, v1

    return-void
.end method

.method public clear()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 3
    .line 4
    return-void
.end method

.method public clone()Lcom/apple/android/music/playback/util/LongArrayList;
    .locals 2

    .line 2
    new-instance v0, Lcom/apple/android/music/playback/util/LongArrayList;

    iget-object v1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    array-length v1, v1

    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/util/LongArrayList;-><init>(I)V

    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    invoke-virtual {v1}, [J->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [J

    iput-object v1, v0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 4
    iget p0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    iput p0, v0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/util/LongArrayList;->clone()Lcom/apple/android/music/playback/util/LongArrayList;

    move-result-object p0

    return-object p0
.end method

.method public ensureCapacity(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/util/LongArrayList;->EMPTY_ELEMENTS:[J

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v1, 0xa

    .line 8
    .line 9
    if-ge p1, v1, :cond_0

    .line 10
    .line 11
    move p1, v1

    .line 12
    :cond_0
    array-length v1, v0

    .line 13
    sub-int v1, p1, v1

    .line 14
    .line 15
    if-lez v1, :cond_3

    .line 16
    .line 17
    array-length v1, v0

    .line 18
    shr-int/lit8 v2, v1, 0x1

    .line 19
    .line 20
    add-int/2addr v1, v2

    .line 21
    sub-int v2, v1, p1

    .line 22
    .line 23
    if-gez v2, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move p1, v1

    .line 27
    :goto_0
    const v1, 0x7ffffff7

    .line 28
    .line 29
    .line 30
    sub-int v2, p1, v1

    .line 31
    .line 32
    if-lez v2, :cond_2

    .line 33
    .line 34
    move p1, v1

    .line 35
    :cond_2
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 40
    .line 41
    :cond_3
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/util/LongArrayList;

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 14
    .line 15
    iget v3, p1, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object p1, p1, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 21
    .line 22
    move v1, v2

    .line 23
    :goto_0
    iget v3, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 24
    .line 25
    if-ge v1, v3, :cond_4

    .line 26
    .line 27
    iget-object v3, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 28
    .line 29
    aget-wide v3, v3, v1

    .line 30
    .line 31
    aget-wide v5, p1, v1

    .line 32
    .line 33
    cmp-long v3, v3, v5

    .line 34
    .line 35
    if-eqz v3, :cond_3

    .line 36
    .line 37
    return v2

    .line 38
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_4
    return v0
.end method

.method public get(I)J
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 8
    .line 9
    aget-wide p0, p0, p1

    .line 10
    .line 11
    return-wide p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public hashCode()I
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget v2, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 4
    .line 5
    if-ge v1, v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 8
    .line 9
    aget-wide v2, v2, v1

    .line 10
    .line 11
    mul-int/lit8 v0, v0, 0x1f

    .line 12
    .line 13
    const/16 v4, 0x20

    .line 14
    .line 15
    ushr-long v4, v2, v4

    .line 16
    .line 17
    xor-long/2addr v2, v4

    .line 18
    long-to-int v2, v2

    .line 19
    add-int/2addr v0, v2

    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return v0
.end method

.method public indexOf(J)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 7
    .line 8
    aget-wide v1, v1, v0

    .line 9
    .line 10
    cmp-long v1, v1, p1

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p0, -0x1

    .line 19
    return p0
.end method

.method public remove(I)J
    .locals 5

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 8
    .line 9
    aget-wide v2, v1, p1

    .line 10
    .line 11
    sub-int/2addr v0, p1

    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    add-int/lit8 v4, p1, 0x1

    .line 17
    .line 18
    invoke-static {v1, v4, v1, p1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget p1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 22
    .line 23
    add-int/lit8 p1, p1, -0x1

    .line 24
    .line 25
    iput p1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 26
    .line 27
    return-wide v2

    .line 28
    :cond_1
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 29
    .line 30
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p0
.end method

.method public set(IJ)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 8
    .line 9
    aput-wide p2, p0, p1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public size()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 2
    .line 3
    return p0
.end method

.method public trimToSize()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->size:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    if-ge v0, v2, :cond_0

    .line 7
    .line 8
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/playback/util/LongArrayList;->elements:[J

    .line 13
    .line 14
    :cond_0
    return-void
.end method
