.class public Lantlr/collections/impl/BitSet;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field protected static final BITS:I = 0x40

.field protected static final LOG_BITS:I = 0x6

.field protected static final MOD_MASK:I = 0x3f

.field protected static final NIBBLE:I = 0x4


# instance fields
.field protected bits:[J


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x40

    .line 1
    invoke-direct {p0, v0}, Lantlr/collections/impl/BitSet;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    add-int/lit8 p1, p1, -0x1

    shr-int/lit8 p1, p1, 0x6

    add-int/lit8 p1, p1, 0x1

    .line 5
    new-array p1, p1, [J

    iput-object p1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    return-void
.end method

.method public constructor <init>([J)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    return-void
.end method

.method private static final bitMask(I)J
    .locals 2

    and-int/lit8 p0, p0, 0x3f

    const-wide/16 v0, 0x1

    shl-long/2addr v0, p0

    return-wide v0
.end method

.method public static getRanges([I)Lantlr/collections/impl/Vector;
    .locals 9

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object v1

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    aget v2, p0, v0

    .line 8
    .line 9
    array-length v2, p0

    .line 10
    add-int/lit8 v2, v2, -0x1

    .line 11
    .line 12
    aget v2, p0, v2

    .line 13
    .line 14
    array-length v2, p0

    .line 15
    const/4 v3, 0x2

    .line 16
    if-gt v2, v3, :cond_1

    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_1
    new-instance v1, Lantlr/collections/impl/Vector;

    .line 20
    .line 21
    const/4 v2, 0x5

    .line 22
    invoke-direct {v1, v2}, Lantlr/collections/impl/Vector;-><init>(I)V

    .line 23
    .line 24
    .line 25
    :goto_0
    array-length v2, p0

    .line 26
    sub-int/2addr v2, v3

    .line 27
    if-lt v0, v2, :cond_2

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_2
    array-length v2, p0

    .line 31
    add-int/lit8 v2, v2, -0x1

    .line 32
    .line 33
    add-int/lit8 v4, v0, 0x1

    .line 34
    .line 35
    move v5, v4

    .line 36
    :goto_1
    array-length v6, p0

    .line 37
    if-lt v5, v6, :cond_3

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    aget v6, p0, v5

    .line 41
    .line 42
    add-int/lit8 v7, v5, -0x1

    .line 43
    .line 44
    aget v8, p0, v7

    .line 45
    .line 46
    add-int/lit8 v8, v8, 0x1

    .line 47
    .line 48
    if-eq v6, v8, :cond_5

    .line 49
    .line 50
    move v2, v7

    .line 51
    :goto_2
    sub-int v5, v2, v0

    .line 52
    .line 53
    if-le v5, v3, :cond_4

    .line 54
    .line 55
    new-instance v5, Lantlr/collections/impl/IntRange;

    .line 56
    .line 57
    aget v0, p0, v0

    .line 58
    .line 59
    aget v2, p0, v2

    .line 60
    .line 61
    invoke-direct {v5, v0, v2}, Lantlr/collections/impl/IntRange;-><init>(II)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v5}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    move v0, v4

    .line 68
    goto :goto_0

    .line 69
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 70
    .line 71
    goto :goto_1
.end method

.method private final numWordsToHold(I)I
    .locals 0

    shr-int/lit8 p1, p1, 0x6

    add-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public static of(I)Lantlr/collections/impl/BitSet;
    .locals 2

    .line 1
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    add-int/lit8 v1, p0, 0x1

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lantlr/collections/impl/BitSet;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lantlr/collections/impl/BitSet;->add(I)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method private setSize(I)V
    .locals 3

    .line 1
    new-array v0, p1, [J

    .line 2
    .line 3
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 4
    .line 5
    array-length v1, v1

    .line 6
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {v1, v2, v0, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 17
    .line 18
    return-void
.end method

.method private static final wordNumber(I)I
    .locals 0

    shr-int/lit8 p0, p0, 0x6

    return p0
.end method


# virtual methods
.method public add(I)V
    .locals 6

    .line 1
    invoke-static {p1}, Lantlr/collections/impl/BitSet;->wordNumber(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 6
    .line 7
    array-length v1, v1

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lantlr/collections/impl/BitSet;->growToInclude(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 14
    .line 15
    aget-wide v2, v1, v0

    .line 16
    .line 17
    invoke-static {p1}, Lantlr/collections/impl/BitSet;->bitMask(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    or-long/2addr v2, v4

    .line 22
    aput-wide v2, v1, v0

    .line 23
    .line 24
    return-void
.end method

.method public and(Lantlr/collections/impl/BitSet;)Lantlr/collections/impl/BitSet;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/collections/impl/BitSet;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lantlr/collections/impl/BitSet;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lantlr/collections/impl/BitSet;->andInPlace(Lantlr/collections/impl/BitSet;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public andInPlace(Lantlr/collections/impl/BitSet;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    iget-object v1, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 5
    .line 6
    array-length v1, v1

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v1, v0, -0x1

    .line 12
    .line 13
    :goto_0
    if-gez v1, :cond_1

    .line 14
    .line 15
    :goto_1
    iget-object p1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 16
    .line 17
    array-length v1, p1

    .line 18
    if-lt v0, v1, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const-wide/16 v1, 0x0

    .line 22
    .line 23
    aput-wide v1, p1, v0

    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 29
    .line 30
    aget-wide v3, v2, v1

    .line 31
    .line 32
    iget-object v5, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 33
    .line 34
    aget-wide v6, v5, v1

    .line 35
    .line 36
    and-long/2addr v3, v6

    .line 37
    aput-wide v3, v2, v1

    .line 38
    .line 39
    add-int/lit8 v1, v1, -0x1

    .line 40
    .line 41
    goto :goto_0
.end method

.method public clear()V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    array-length v0, v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-gez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    const-wide/16 v2, 0x0

    aput-wide v2, v1, v0

    add-int/lit8 v0, v0, -0x1

    goto :goto_0
.end method

.method public clear(I)V
    .locals 6

    .line 3
    invoke-static {p1}, Lantlr/collections/impl/BitSet;->wordNumber(I)I

    move-result v0

    .line 4
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    array-length v1, v1

    if-lt v0, v1, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Lantlr/collections/impl/BitSet;->growToInclude(I)V

    .line 6
    :cond_0
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    aget-wide v2, v1, v0

    invoke-static {p1}, Lantlr/collections/impl/BitSet;->bitMask(I)J

    move-result-wide v4

    not-long v4, v4

    and-long/2addr v2, v4

    aput-wide v2, v1, v0

    return-void
.end method

.method public clone()Ljava/lang/Object;
    .locals 5

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lantlr/collections/impl/BitSet;

    .line 6
    .line 7
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 8
    .line 9
    array-length v1, v1

    .line 10
    new-array v1, v1, [J

    .line 11
    .line 12
    iput-object v1, v0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 13
    .line 14
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 15
    .line 16
    array-length v3, v2

    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-static {v2, v4, v1, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :catch_0
    new-instance v0, Ljava/lang/InternalError;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/InternalError;-><init>()V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public degree()I
    .locals 10

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    add-int/lit8 v0, v0, -0x1

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-gez v0, :cond_0

    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 11
    .line 12
    aget-wide v3, v2, v0

    .line 13
    .line 14
    const-wide/16 v5, 0x0

    .line 15
    .line 16
    cmp-long v2, v3, v5

    .line 17
    .line 18
    if-eqz v2, :cond_3

    .line 19
    .line 20
    const/16 v2, 0x3f

    .line 21
    .line 22
    :goto_1
    if-gez v2, :cond_1

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    const-wide/16 v7, 0x1

    .line 26
    .line 27
    shl-long/2addr v7, v2

    .line 28
    and-long/2addr v7, v3

    .line 29
    cmp-long v9, v7, v5

    .line 30
    .line 31
    if-eqz v9, :cond_2

    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    :cond_2
    add-int/lit8 v2, v2, -0x1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_3
    :goto_2
    add-int/lit8 v0, v0, -0x1

    .line 39
    .line 40
    goto :goto_0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_8

    .line 3
    .line 4
    instance-of v1, p1, Lantlr/collections/impl/BitSet;

    .line 5
    .line 6
    if-eqz v1, :cond_8

    .line 7
    .line 8
    check-cast p1, Lantlr/collections/impl/BitSet;

    .line 9
    .line 10
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 11
    .line 12
    array-length v1, v1

    .line 13
    iget-object v2, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 14
    .line 15
    array-length v2, v2

    .line 16
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    move v2, v1

    .line 21
    :goto_0
    add-int/lit8 v3, v2, -0x1

    .line 22
    .line 23
    if-gtz v2, :cond_6

    .line 24
    .line 25
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 26
    .line 27
    array-length v3, v2

    .line 28
    const-wide/16 v4, 0x0

    .line 29
    .line 30
    if-le v3, v1, :cond_2

    .line 31
    .line 32
    array-length p1, v2

    .line 33
    :goto_1
    add-int/lit8 v2, p1, -0x1

    .line 34
    .line 35
    if-gt p1, v1, :cond_0

    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_0
    iget-object p1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 39
    .line 40
    aget-wide v6, p1, v2

    .line 41
    .line 42
    cmp-long p1, v6, v4

    .line 43
    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    return v0

    .line 47
    :cond_1
    move p1, v2

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    iget-object v2, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 50
    .line 51
    array-length v3, v2

    .line 52
    if-le v3, v1, :cond_5

    .line 53
    .line 54
    array-length v2, v2

    .line 55
    :goto_2
    add-int/lit8 v3, v2, -0x1

    .line 56
    .line 57
    if-gt v2, v1, :cond_3

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    iget-object v2, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 61
    .line 62
    aget-wide v6, v2, v3

    .line 63
    .line 64
    cmp-long v2, v6, v4

    .line 65
    .line 66
    if-eqz v2, :cond_4

    .line 67
    .line 68
    return v0

    .line 69
    :cond_4
    move v2, v3

    .line 70
    goto :goto_2

    .line 71
    :cond_5
    :goto_3
    const/4 p1, 0x1

    .line 72
    return p1

    .line 73
    :cond_6
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 74
    .line 75
    aget-wide v4, v2, v3

    .line 76
    .line 77
    iget-object v2, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 78
    .line 79
    aget-wide v6, v2, v3

    .line 80
    .line 81
    cmp-long v2, v4, v6

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    return v0

    .line 86
    :cond_7
    move v2, v3

    .line 87
    goto :goto_0

    .line 88
    :cond_8
    return v0
.end method

.method public growToInclude(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    shl-int/lit8 v0, v0, 0x1

    .line 5
    .line 6
    invoke-direct {p0, p1}, Lantlr/collections/impl/BitSet;->numWordsToHold(I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    new-array p1, p1, [J

    .line 15
    .line 16
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    array-length v2, v0

    .line 20
    invoke-static {v0, v1, p1, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 24
    .line 25
    return-void
.end method

.method public lengthInLongWords()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public member(I)Z
    .locals 6

    .line 1
    invoke-static {p1}, Lantlr/collections/impl/BitSet;->wordNumber(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-lt v0, v2, :cond_0

    .line 10
    .line 11
    return v3

    .line 12
    :cond_0
    aget-wide v0, v1, v0

    .line 13
    .line 14
    invoke-static {p1}, Lantlr/collections/impl/BitSet;->bitMask(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v4

    .line 18
    and-long/2addr v0, v4

    .line 19
    const-wide/16 v4, 0x0

    .line 20
    .line 21
    cmp-long p1, v0, v4

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_1
    return v3
.end method

.method public nil()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x1

    .line 5
    sub-int/2addr v0, v1

    .line 6
    :goto_0
    if-gez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 10
    .line 11
    aget-wide v3, v2, v0

    .line 12
    .line 13
    const-wide/16 v5, 0x0

    .line 14
    .line 15
    cmp-long v2, v3, v5

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    return v0

    .line 21
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 22
    .line 23
    goto :goto_0
.end method

.method public not()Lantlr/collections/impl/BitSet;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/collections/impl/BitSet;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lantlr/collections/impl/BitSet;

    .line 6
    .line 7
    invoke-virtual {v0}, Lantlr/collections/impl/BitSet;->notInPlace()V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public notInPlace()V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    array-length v0, v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-gez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    aget-wide v2, v1, v0

    not-long v2, v2

    aput-wide v2, v1, v0

    add-int/lit8 v0, v0, -0x1

    goto :goto_0
.end method

.method public notInPlace(I)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, v0, p1}, Lantlr/collections/impl/BitSet;->notInPlace(II)V

    return-void
.end method

.method public notInPlace(II)V
    .locals 6

    .line 4
    invoke-virtual {p0, p2}, Lantlr/collections/impl/BitSet;->growToInclude(I)V

    :goto_0
    if-le p1, p2, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-static {p1}, Lantlr/collections/impl/BitSet;->wordNumber(I)I

    move-result v0

    .line 6
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    aget-wide v2, v1, v0

    invoke-static {p1}, Lantlr/collections/impl/BitSet;->bitMask(I)J

    move-result-wide v4

    xor-long/2addr v2, v4

    aput-wide v2, v1, v0

    add-int/lit8 p1, p1, 0x1

    goto :goto_0
.end method

.method public or(Lantlr/collections/impl/BitSet;)Lantlr/collections/impl/BitSet;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/collections/impl/BitSet;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lantlr/collections/impl/BitSet;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lantlr/collections/impl/BitSet;->orInPlace(Lantlr/collections/impl/BitSet;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public orInPlace(Lantlr/collections/impl/BitSet;)V
    .locals 7

    .line 1
    iget-object v0, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 5
    .line 6
    array-length v2, v2

    .line 7
    if-le v1, v2, :cond_0

    .line 8
    .line 9
    array-length v0, v0

    .line 10
    invoke-direct {p0, v0}, Lantlr/collections/impl/BitSet;->setSize(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 14
    .line 15
    array-length v0, v0

    .line 16
    iget-object v1, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 17
    .line 18
    array-length v1, v1

    .line 19
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 24
    .line 25
    :goto_0
    if-gez v0, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 29
    .line 30
    aget-wide v2, v1, v0

    .line 31
    .line 32
    iget-object v4, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 33
    .line 34
    aget-wide v5, v4, v0

    .line 35
    .line 36
    or-long/2addr v2, v5

    .line 37
    aput-wide v2, v1, v0

    .line 38
    .line 39
    add-int/lit8 v0, v0, -0x1

    .line 40
    .line 41
    goto :goto_0
.end method

.method public remove(I)V
    .locals 6

    .line 1
    invoke-static {p1}, Lantlr/collections/impl/BitSet;->wordNumber(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 6
    .line 7
    array-length v1, v1

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lantlr/collections/impl/BitSet;->growToInclude(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 14
    .line 15
    aget-wide v2, v1, v0

    .line 16
    .line 17
    invoke-static {p1}, Lantlr/collections/impl/BitSet;->bitMask(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    not-long v4, v4

    .line 22
    and-long/2addr v2, v4

    .line 23
    aput-wide v2, v1, v0

    .line 24
    .line 25
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    shl-int/lit8 v0, v0, 0x6

    .line 5
    .line 6
    return v0
.end method

.method public subset(Lantlr/collections/impl/BitSet;)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lantlr/collections/impl/BitSet;->and(Lantlr/collections/impl/BitSet;)Lantlr/collections/impl/BitSet;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p0}, Lantlr/collections/impl/BitSet;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public subtractInPlace(Lantlr/collections/impl/BitSet;)V
    .locals 7

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    if-ge v0, v2, :cond_2

    .line 9
    .line 10
    iget-object v2, p1, Lantlr/collections/impl/BitSet;->bits:[J

    .line 11
    .line 12
    array-length v3, v2

    .line 13
    if-lt v0, v3, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    aget-wide v3, v1, v0

    .line 17
    .line 18
    aget-wide v5, v2, v0

    .line 19
    .line 20
    not-long v5, v5

    .line 21
    and-long v2, v3, v5

    .line 22
    .line 23
    aput-wide v2, v1, v0

    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    :goto_1
    return-void
.end method

.method public toArray()[I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lantlr/collections/impl/BitSet;->degree()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    iget-object v3, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 10
    .line 11
    array-length v3, v3

    .line 12
    shl-int/lit8 v3, v3, 0x6

    .line 13
    .line 14
    if-lt v1, v3, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    add-int/lit8 v3, v2, 0x1

    .line 24
    .line 25
    aput v1, v0, v2

    .line 26
    .line 27
    move v2, v3

    .line 28
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0
.end method

.method public toPackedArray()[J
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ","

    invoke-virtual {p0, v0}, Lantlr/collections/impl/BitSet;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public toString(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 2
    const-string v0, ""

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    array-length v2, v2

    shl-int/lit8 v2, v2, 0x6

    if-lt v1, v2, :cond_0

    return-object v0

    .line 3
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/collections/impl/BitSet;->member(I)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 4
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    .line 5
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 6
    :cond_1
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method public toString(Ljava/lang/String;Lantlr/CharFormatter;)Ljava/lang/String;
    .locals 3

    .line 7
    const-string v0, ""

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    array-length v2, v2

    shl-int/lit8 v2, v2, 0x6

    if-lt v1, v2, :cond_0

    return-object v0

    .line 8
    :cond_0
    invoke-virtual {p0, v1}, Lantlr/collections/impl/BitSet;->member(I)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    .line 10
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 11
    :cond_1
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-interface {p2, v1}, Lantlr/CharFormatter;->literalChar(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method public toString(Ljava/lang/String;Lantlr/collections/impl/Vector;)Ljava/lang/String;
    .locals 4

    if-nez p2, :cond_0

    .line 12
    invoke-virtual {p0, p1}, Lantlr/collections/impl/BitSet;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 13
    :cond_0
    const-string v0, ""

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    array-length v2, v2

    shl-int/lit8 v2, v2, 0x6

    if-lt v1, v2, :cond_1

    return-object v0

    .line 14
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/collections/impl/BitSet;->member(I)Z

    move-result v2

    if-eqz v2, :cond_5

    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_2

    .line 16
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 17
    :cond_2
    invoke-virtual {p2}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    const-string v3, ">"

    if-lt v1, v2, :cond_3

    .line 18
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, "<bad element "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 19
    :cond_3
    invoke-virtual {p2, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_4

    .line 20
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, "<"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 21
    :cond_4
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_5
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method public toStringOfHalfWords()Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/String;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 8
    .line 9
    array-length v2, v2

    .line 10
    if-lt v1, v2, :cond_0

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    const-string v2, ", "

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    new-instance v3, Ljava/lang/StringBuffer;

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v3, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_1
    iget-object v3, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 34
    .line 35
    aget-wide v4, v3, v1

    .line 36
    .line 37
    const-wide v6, 0xffffffffL

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    and-long v3, v4, v6

    .line 43
    .line 44
    new-instance v5, Ljava/lang/StringBuffer;

    .line 45
    .line 46
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-direct {v5, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 54
    .line 55
    .line 56
    const-string v0, "UL"

    .line 57
    .line 58
    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    new-instance v4, Ljava/lang/StringBuffer;

    .line 66
    .line 67
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-direct {v4, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    iget-object v3, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 82
    .line 83
    aget-wide v4, v3, v1

    .line 84
    .line 85
    const/16 v3, 0x20

    .line 86
    .line 87
    ushr-long v3, v4, v3

    .line 88
    .line 89
    and-long/2addr v3, v6

    .line 90
    new-instance v5, Ljava/lang/StringBuffer;

    .line 91
    .line 92
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    add-int/lit8 v1, v1, 0x1

    .line 110
    .line 111
    goto :goto_0
.end method

.method public toStringOfWords()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/String;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 8
    .line 9
    array-length v2, v2

    .line 10
    if-lt v1, v2, :cond_0

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    if-eqz v1, :cond_1

    .line 14
    .line 15
    new-instance v2, Ljava/lang/StringBuffer;

    .line 16
    .line 17
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v0, ", "

    .line 25
    .line 26
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_1
    new-instance v2, Ljava/lang/StringBuffer;

    .line 34
    .line 35
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lantlr/collections/impl/BitSet;->bits:[J

    .line 43
    .line 44
    aget-wide v3, v0, v1

    .line 45
    .line 46
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 47
    .line 48
    .line 49
    const-string v0, "L"

    .line 50
    .line 51
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    add-int/lit8 v1, v1, 0x1

    .line 59
    .line 60
    goto :goto_0
.end method

.method public toStringWithRanges(Ljava/lang/String;Lantlr/CharFormatter;)Ljava/lang/String;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lantlr/collections/impl/BitSet;->toArray()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const-string v2, ""

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    return-object v2

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    array-length v4, v0

    .line 14
    if-lt v3, v4, :cond_1

    .line 15
    .line 16
    return-object v2

    .line 17
    :cond_1
    add-int/lit8 v4, v3, 0x1

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    :goto_1
    array-length v6, v0

    .line 21
    if-lt v4, v6, :cond_2

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_2
    aget v6, v0, v4

    .line 25
    .line 26
    add-int/lit8 v7, v4, -0x1

    .line 27
    .line 28
    aget v7, v0, v7

    .line 29
    .line 30
    add-int/lit8 v7, v7, 0x1

    .line 31
    .line 32
    if-eq v6, v7, :cond_5

    .line 33
    .line 34
    :goto_2
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-lez v4, :cond_3

    .line 39
    .line 40
    new-instance v4, Ljava/lang/StringBuffer;

    .line 41
    .line 42
    invoke-direct {v4, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    :cond_3
    sub-int v4, v5, v3

    .line 53
    .line 54
    const/4 v6, 0x2

    .line 55
    if-lt v4, v6, :cond_4

    .line 56
    .line 57
    new-instance v4, Ljava/lang/StringBuffer;

    .line 58
    .line 59
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-direct {v4, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    aget v2, v0, v3

    .line 67
    .line 68
    invoke-interface {p2, v2}, Lantlr/CharFormatter;->literalChar(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    new-instance v3, Ljava/lang/StringBuffer;

    .line 80
    .line 81
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-string v2, ".."

    .line 89
    .line 90
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    new-instance v3, Ljava/lang/StringBuffer;

    .line 98
    .line 99
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    aget v2, v0, v5

    .line 107
    .line 108
    invoke-interface {p2, v2}, Lantlr/CharFormatter;->literalChar(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    move v3, v5

    .line 120
    goto :goto_3

    .line 121
    :cond_4
    new-instance v4, Ljava/lang/StringBuffer;

    .line 122
    .line 123
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-direct {v4, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    aget v2, v0, v3

    .line 131
    .line 132
    invoke-interface {p2, v2}, Lantlr/CharFormatter;->literalChar(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 144
    .line 145
    goto/16 :goto_0

    .line 146
    .line 147
    :cond_5
    add-int/lit8 v5, v4, 0x1

    .line 148
    .line 149
    move v8, v5

    .line 150
    move v5, v4

    .line 151
    move v4, v8

    .line 152
    goto/16 :goto_1
.end method
