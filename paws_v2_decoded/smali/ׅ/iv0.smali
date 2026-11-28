.class public Lׅ/iv0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:I

.field public final А:Z

.field public В:[B


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x10

    .line 1
    invoke-direct {p0, v0}, Lׅ/iv0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lׅ/iv0;->А:Z

    .line 4
    new-array p1, p1, [B

    iput-object p1, p0, Lׅ/iv0;->В:[B

    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 2
    .line 3
    iget v1, p0, Lׅ/iv0;->B:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, 0x4

    .line 6
    .line 7
    array-length v2, v0

    .line 8
    if-le v1, v2, :cond_0

    .line 9
    .line 10
    array-length v0, v0

    .line 11
    add-int/lit8 v0, v0, 0x4

    .line 12
    .line 13
    mul-int/lit8 v0, v0, 0x2

    .line 14
    .line 15
    const/16 v1, 0x10

    .line 16
    .line 17
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, v0}, Lׅ/iv0;->X(I)[B

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_0
    iget v1, p0, Lׅ/iv0;->B:I

    .line 26
    .line 27
    add-int/lit8 v2, v1, 0x1

    .line 28
    .line 29
    iput v2, p0, Lׅ/iv0;->B:I

    .line 30
    .line 31
    int-to-byte v3, p1

    .line 32
    aput-byte v3, v0, v1

    .line 33
    .line 34
    add-int/lit8 v3, v1, 0x2

    .line 35
    .line 36
    iput v3, p0, Lׅ/iv0;->B:I

    .line 37
    .line 38
    shr-int/lit8 v4, p1, 0x8

    .line 39
    .line 40
    int-to-byte v4, v4

    .line 41
    aput-byte v4, v0, v2

    .line 42
    .line 43
    add-int/lit8 v2, v1, 0x3

    .line 44
    .line 45
    iput v2, p0, Lׅ/iv0;->B:I

    .line 46
    .line 47
    shr-int/lit8 v4, p1, 0x10

    .line 48
    .line 49
    int-to-byte v4, v4

    .line 50
    aput-byte v4, v0, v3

    .line 51
    .line 52
    add-int/lit8 v1, v1, 0x4

    .line 53
    .line 54
    iput v1, p0, Lׅ/iv0;->B:I

    .line 55
    .line 56
    shr-int/lit8 p1, p1, 0x18

    .line 57
    .line 58
    int-to-byte p1, p1

    .line 59
    aput-byte p1, v0, v2

    .line 60
    .line 61
    return-void
.end method

.method public final B([B)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/iv0;->B:I

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iget-object v1, p0, Lׅ/iv0;->В:[B

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    if-le v0, v2, :cond_0

    .line 9
    .line 10
    array-length v0, v1

    .line 11
    array-length v1, p1

    .line 12
    add-int/2addr v0, v1

    .line 13
    mul-int/lit8 v0, v0, 0x2

    .line 14
    .line 15
    const/16 v1, 0x10

    .line 16
    .line 17
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, v0}, Lׅ/iv0;->X(I)[B

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lׅ/iv0;->В:[B

    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 28
    .line 29
    iget v1, p0, Lׅ/iv0;->B:I

    .line 30
    .line 31
    array-length v2, p1

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-static {p1, v3, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 34
    .line 35
    .line 36
    iget v0, p0, Lׅ/iv0;->B:I

    .line 37
    .line 38
    array-length p1, p1

    .line 39
    add-int/2addr v0, p1

    .line 40
    iput v0, p0, Lׅ/iv0;->B:I

    .line 41
    .line 42
    return-void
.end method

.method public final X(I)[B
    .locals 4

    .line 1
    new-array v0, p1, [B

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/iv0;->В:[B

    .line 4
    .line 5
    iget v2, p0, Lׅ/iv0;->B:I

    .line 6
    .line 7
    array-length v3, v1

    .line 8
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v1, v2, v0, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lׅ/iv0;->В:[B

    .line 21
    .line 22
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto :goto_2

    .line 4
    :cond_0
    iget-boolean v0, p0, Lׅ/iv0;->А:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_1
    instance-of v0, p1, Lׅ/iv0;

    .line 11
    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_2
    check-cast p1, Lׅ/iv0;

    .line 16
    .line 17
    iget-boolean v0, p1, Lׅ/iv0;->А:Z

    .line 18
    .line 19
    if-nez v0, :cond_3

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_3
    iget v0, p0, Lׅ/iv0;->B:I

    .line 23
    .line 24
    iget v2, p1, Lׅ/iv0;->B:I

    .line 25
    .line 26
    if-eq v0, v2, :cond_4

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_4
    iget-object v2, p0, Lׅ/iv0;->В:[B

    .line 30
    .line 31
    iget-object p1, p1, Lׅ/iv0;->В:[B

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    :goto_0
    if-ge v3, v0, :cond_6

    .line 35
    .line 36
    aget-byte v4, v2, v3

    .line 37
    .line 38
    aget-byte v5, p1, v3

    .line 39
    .line 40
    if-eq v4, v5, :cond_5

    .line 41
    .line 42
    :goto_1
    return v1

    .line 43
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_6
    :goto_2
    const/4 p1, 0x1

    .line 47
    return p1
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/iv0;->А:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 11
    .line 12
    iget v1, p0, Lׅ/iv0;->B:I

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v1, :cond_1

    .line 17
    .line 18
    mul-int/lit8 v2, v2, 0x1f

    .line 19
    .line 20
    aget-byte v4, v0, v3

    .line 21
    .line 22
    add-int/2addr v2, v4

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return v2
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/iv0;->B:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "[]"

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const/16 v2, 0x20

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x5b

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    aget-byte v2, v0, v2

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    :goto_0
    iget v3, p0, Lׅ/iv0;->B:I

    .line 30
    .line 31
    if-ge v2, v3, :cond_1

    .line 32
    .line 33
    const-string v3, ", "

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    aget-byte v3, v0, v2

    .line 39
    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/16 v0, 0x5d

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method

.method public final x(II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 2
    .line 3
    add-int/lit8 v1, p1, 0x1

    .line 4
    .line 5
    int-to-byte v2, p2

    .line 6
    aput-byte v2, v0, p1

    .line 7
    .line 8
    add-int/lit8 v2, p1, 0x2

    .line 9
    .line 10
    shr-int/lit8 v3, p2, 0x8

    .line 11
    .line 12
    int-to-byte v3, v3

    .line 13
    aput-byte v3, v0, v1

    .line 14
    .line 15
    add-int/lit8 p1, p1, 0x3

    .line 16
    .line 17
    shr-int/lit8 v1, p2, 0x10

    .line 18
    .line 19
    int-to-byte v1, v1

    .line 20
    aput-byte v1, v0, v2

    .line 21
    .line 22
    shr-int/lit8 p2, p2, 0x18

    .line 23
    .line 24
    int-to-byte p2, p2

    .line 25
    aput-byte p2, v0, p1

    .line 26
    .line 27
    return-void
.end method

.method public final y()[B
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    iget v1, p0, Lׅ/iv0;->B:I

    .line 5
    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lׅ/iv0;->X(I)[B

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 12
    .line 13
    return-object v0
.end method

.method public final А([BI)V
    .locals 3

    .line 1
    if-ltz p2, :cond_2

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    if-gt p2, v0, :cond_1

    .line 5
    .line 6
    iget v0, p0, Lׅ/iv0;->B:I

    .line 7
    .line 8
    add-int/2addr v0, p2

    .line 9
    iget-object v1, p0, Lׅ/iv0;->В:[B

    .line 10
    .line 11
    array-length v2, v1

    .line 12
    if-le v0, v2, :cond_0

    .line 13
    .line 14
    array-length v0, v1

    .line 15
    add-int/2addr v0, p2

    .line 16
    mul-int/lit8 v0, v0, 0x2

    .line 17
    .line 18
    const/16 v1, 0x10

    .line 19
    .line 20
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p0, v0}, Lׅ/iv0;->X(I)[B

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lׅ/iv0;->В:[B

    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 31
    .line 32
    iget v1, p0, Lׅ/iv0;->B:I

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-static {p1, v2, v0, v1, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 36
    .line 37
    .line 38
    iget p2, p0, Lׅ/iv0;->B:I

    .line 39
    .line 40
    array-length p1, p1

    .line 41
    add-int/2addr p2, p1

    .line 42
    iput p2, p0, Lׅ/iv0;->B:I

    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 46
    .line 47
    const-string v0, "0 "

    .line 48
    .line 49
    invoke-static {p2, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 58
    .line 59
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    throw p1
.end method

.method public final В(B)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 2
    .line 3
    iget v1, p0, Lׅ/iv0;->B:I

    .line 4
    .line 5
    array-length v2, v0

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    mul-int/lit8 v0, v0, 0x2

    .line 12
    .line 13
    const/16 v1, 0x10

    .line 14
    .line 15
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0, v0}, Lׅ/iv0;->X(I)[B

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :cond_0
    iget v1, p0, Lׅ/iv0;->B:I

    .line 24
    .line 25
    add-int/lit8 v2, v1, 0x1

    .line 26
    .line 27
    iput v2, p0, Lׅ/iv0;->B:I

    .line 28
    .line 29
    aput-byte p1, v0, v1

    .line 30
    .line 31
    return-void
.end method

.method public final Х(I)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 2
    .line 3
    add-int/lit8 v1, p1, 0x1

    .line 4
    .line 5
    aget-byte v2, v0, p1

    .line 6
    .line 7
    and-int/lit16 v2, v2, 0xff

    .line 8
    .line 9
    add-int/lit8 v3, p1, 0x2

    .line 10
    .line 11
    aget-byte v1, v0, v1

    .line 12
    .line 13
    and-int/lit16 v1, v1, 0xff

    .line 14
    .line 15
    shl-int/lit8 v1, v1, 0x8

    .line 16
    .line 17
    or-int/2addr v1, v2

    .line 18
    add-int/lit8 p1, p1, 0x3

    .line 19
    .line 20
    aget-byte v2, v0, v3

    .line 21
    .line 22
    and-int/lit16 v2, v2, 0xff

    .line 23
    .line 24
    shl-int/lit8 v2, v2, 0x10

    .line 25
    .line 26
    or-int/2addr v1, v2

    .line 27
    aget-byte p1, v0, p1

    .line 28
    .line 29
    and-int/lit16 p1, p1, 0xff

    .line 30
    .line 31
    shl-int/lit8 p1, p1, 0x18

    .line 32
    .line 33
    or-int/2addr p1, v1

    .line 34
    return p1
.end method

.method public final х(J)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/iv0;->В:[B

    .line 2
    .line 3
    iget v1, p0, Lׅ/iv0;->B:I

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    add-int/2addr v1, v2

    .line 8
    array-length v3, v0

    .line 9
    const/16 v4, 0x10

    .line 10
    .line 11
    if-le v1, v3, :cond_0

    .line 12
    .line 13
    array-length v0, v0

    .line 14
    add-int/2addr v0, v2

    .line 15
    mul-int/lit8 v0, v0, 0x2

    .line 16
    .line 17
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, v0}, Lׅ/iv0;->X(I)[B

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_0
    iget v1, p0, Lׅ/iv0;->B:I

    .line 26
    .line 27
    add-int/lit8 v3, v1, 0x1

    .line 28
    .line 29
    iput v3, p0, Lׅ/iv0;->B:I

    .line 30
    .line 31
    long-to-int v5, p1

    .line 32
    int-to-byte v5, v5

    .line 33
    aput-byte v5, v0, v1

    .line 34
    .line 35
    add-int/lit8 v5, v1, 0x2

    .line 36
    .line 37
    iput v5, p0, Lׅ/iv0;->B:I

    .line 38
    .line 39
    shr-long v6, p1, v2

    .line 40
    .line 41
    long-to-int v7, v6

    .line 42
    int-to-byte v6, v7

    .line 43
    aput-byte v6, v0, v3

    .line 44
    .line 45
    add-int/lit8 v3, v1, 0x3

    .line 46
    .line 47
    iput v3, p0, Lׅ/iv0;->B:I

    .line 48
    .line 49
    shr-long v6, p1, v4

    .line 50
    .line 51
    long-to-int v4, v6

    .line 52
    int-to-byte v4, v4

    .line 53
    aput-byte v4, v0, v5

    .line 54
    .line 55
    add-int/lit8 v4, v1, 0x4

    .line 56
    .line 57
    iput v4, p0, Lׅ/iv0;->B:I

    .line 58
    .line 59
    const/16 v5, 0x18

    .line 60
    .line 61
    shr-long v5, p1, v5

    .line 62
    .line 63
    long-to-int v6, v5

    .line 64
    int-to-byte v5, v6

    .line 65
    aput-byte v5, v0, v3

    .line 66
    .line 67
    add-int/lit8 v3, v1, 0x5

    .line 68
    .line 69
    iput v3, p0, Lׅ/iv0;->B:I

    .line 70
    .line 71
    const/16 v5, 0x20

    .line 72
    .line 73
    shr-long v5, p1, v5

    .line 74
    .line 75
    long-to-int v6, v5

    .line 76
    int-to-byte v5, v6

    .line 77
    aput-byte v5, v0, v4

    .line 78
    .line 79
    add-int/lit8 v4, v1, 0x6

    .line 80
    .line 81
    iput v4, p0, Lׅ/iv0;->B:I

    .line 82
    .line 83
    const/16 v5, 0x28

    .line 84
    .line 85
    shr-long v5, p1, v5

    .line 86
    .line 87
    long-to-int v6, v5

    .line 88
    int-to-byte v5, v6

    .line 89
    aput-byte v5, v0, v3

    .line 90
    .line 91
    add-int/lit8 v3, v1, 0x7

    .line 92
    .line 93
    iput v3, p0, Lׅ/iv0;->B:I

    .line 94
    .line 95
    const/16 v5, 0x30

    .line 96
    .line 97
    shr-long v5, p1, v5

    .line 98
    .line 99
    long-to-int v6, v5

    .line 100
    int-to-byte v5, v6

    .line 101
    aput-byte v5, v0, v4

    .line 102
    .line 103
    add-int/2addr v1, v2

    .line 104
    iput v1, p0, Lׅ/iv0;->B:I

    .line 105
    .line 106
    const/16 v1, 0x38

    .line 107
    .line 108
    shr-long/2addr p1, v1

    .line 109
    long-to-int p2, p1

    .line 110
    int-to-byte p1, p2

    .line 111
    aput-byte p1, v0, v3

    .line 112
    .line 113
    return-void
.end method
