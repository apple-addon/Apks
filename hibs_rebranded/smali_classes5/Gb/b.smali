.class public LGb/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/t;


# static fields
.field public static final f:I = 0x1f

.field public static final g:I = 0x21


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:I

.field public d:I

.field public e:Ldb/i;


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LGb/b;->e:Ldb/i;

    return-void
.end method

.method public constructor <init>(Ldb/i;Ldb/t;)V
    .locals 0

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p1, p0, LGb/b;->e:Ldb/i;

    .line 13
    invoke-interface {p2}, Ldb/t;->getName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LGb/b;->a:Ljava/lang/String;

    .line 14
    invoke-interface {p2}, Ldb/t;->b()I

    move-result p1

    iput p1, p0, LGb/b;->c:I

    .line 15
    invoke-interface {p2}, Ldb/t;->getScope()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LGb/b;->b:Ljava/lang/String;

    .line 16
    instance-of p1, p2, LGb/b;

    if-eqz p1, :cond_0

    .line 17
    check-cast p2, LGb/b;

    iget p1, p2, LGb/b;->d:I

    iput p1, p0, LGb/b;->d:I

    :cond_0
    return-void
.end method

.method public constructor <init>(Ldb/i;Ljava/lang/String;ILjava/lang/String;)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LGb/b;->e:Ldb/i;

    .line 5
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    const/16 v2, 0xf

    if-le v0, v2, :cond_0

    .line 6
    invoke-virtual {p2, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    .line 7
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, LGb/b;->a:Ljava/lang/String;

    .line 8
    iput p3, p0, LGb/b;->c:I

    if-eqz p4, :cond_1

    .line 9
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p2

    if-lez p2, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {p1}, Ldb/i;->N()Ljava/lang/String;

    move-result-object p4

    :goto_0
    iput-object p4, p0, LGb/b;->b:Ljava/lang/String;

    .line 10
    iput v1, p0, LGb/b;->d:I

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 2

    .line 1
    const-string v0, "0.0.0.0"

    .line 2
    .line 3
    iget-object v1, p0, LGb/b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget v0, p0, LGb/b;->c:I

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LGb/b;->b:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, LGb/b;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public c([BI)I
    .locals 4

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    aget-byte v1, p1, p2

    .line 4
    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, LGb/b;->b:Ljava/lang/String;

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_0
    new-instance v2, Ljava/lang/StringBuffer;

    .line 15
    .line 16
    iget-object v3, p0, LGb/b;->e:Ldb/i;

    .line 17
    .line 18
    invoke-static {p1, v0, v1, v3}, LNb/f;->c([BIILdb/i;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    add-int/2addr v0, v1

    .line 26
    :goto_0
    add-int/lit8 v1, v0, 0x1

    .line 27
    .line 28
    aget-byte v0, p1, v0

    .line 29
    .line 30
    and-int/lit16 v0, v0, 0xff

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const/16 v3, 0x2e

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, LGb/b;->e:Ldb/i;

    .line 40
    .line 41
    invoke-static {p1, v1, v0, v3}, LNb/f;->c([BIILdb/i;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    add-int/2addr v0, v1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, LGb/b;->b:Ljava/lang/String;

    .line 55
    .line 56
    sub-int/2addr v1, p2

    .line 57
    return v1
.end method

.method public d([BI)I
    .locals 8

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    const/16 v2, 0xf

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    const/16 v5, 0xf

    .line 10
    .line 11
    :goto_0
    if-ge v4, v2, :cond_1

    .line 12
    .line 13
    mul-int/lit8 v6, v4, 0x2

    .line 14
    .line 15
    add-int/lit8 v7, v6, 0x1

    .line 16
    .line 17
    add-int/2addr v7, p2

    .line 18
    aget-byte v7, p1, v7

    .line 19
    .line 20
    and-int/lit16 v7, v7, 0xff

    .line 21
    .line 22
    add-int/lit8 v7, v7, -0x41

    .line 23
    .line 24
    shl-int/lit8 v7, v7, 0x4

    .line 25
    .line 26
    int-to-byte v7, v7

    .line 27
    aput-byte v7, v1, v4

    .line 28
    .line 29
    add-int/lit8 v6, v6, 0x2

    .line 30
    .line 31
    add-int/2addr v6, p2

    .line 32
    aget-byte v6, p1, v6

    .line 33
    .line 34
    and-int/lit16 v6, v6, 0xff

    .line 35
    .line 36
    add-int/lit8 v6, v6, -0x41

    .line 37
    .line 38
    and-int/2addr v6, v2

    .line 39
    int-to-byte v6, v6

    .line 40
    or-int/2addr v6, v7

    .line 41
    int-to-byte v6, v6

    .line 42
    aput-byte v6, v1, v4

    .line 43
    .line 44
    const/16 v7, 0x20

    .line 45
    .line 46
    if-eq v6, v7, :cond_0

    .line 47
    .line 48
    add-int/lit8 v5, v4, 0x1

    .line 49
    .line 50
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    iget-object v4, p0, LGb/b;->e:Ldb/i;

    .line 54
    .line 55
    invoke-static {v1, v3, v5, v4}, LNb/f;->c([BIILdb/i;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p0, LGb/b;->a:Ljava/lang/String;

    .line 60
    .line 61
    add-int/lit8 v1, p2, 0x1f

    .line 62
    .line 63
    aget-byte v1, p1, v1

    .line 64
    .line 65
    and-int/lit16 v1, v1, 0xff

    .line 66
    .line 67
    add-int/lit8 v1, v1, -0x41

    .line 68
    .line 69
    shl-int/lit8 v1, v1, 0x4

    .line 70
    .line 71
    add-int/lit8 v3, p2, 0x20

    .line 72
    .line 73
    aget-byte v3, p1, v3

    .line 74
    .line 75
    and-int/lit16 v3, v3, 0xff

    .line 76
    .line 77
    add-int/lit8 v3, v3, -0x41

    .line 78
    .line 79
    and-int/2addr v2, v3

    .line 80
    or-int/2addr v1, v2

    .line 81
    iput v1, p0, LGb/b;->c:I

    .line 82
    .line 83
    add-int/2addr p2, v0

    .line 84
    invoke-virtual {p0, p1, p2}, LGb/b;->c([BI)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    add-int/2addr p1, v0

    .line 89
    return p1
.end method

.method public e([BI)I
    .locals 5

    .line 1
    iget-object v0, p0, LGb/b;->b:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    aput-byte v1, p1, p2

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1

    .line 10
    :cond_0
    add-int/lit8 v2, p2, 0x1

    .line 11
    .line 12
    const/16 v3, 0x2e

    .line 13
    .line 14
    aput-byte v3, p1, p2

    .line 15
    .line 16
    iget-object p2, p0, LGb/b;->e:Ldb/i;

    .line 17
    .line 18
    invoke-static {v0, p2}, LNb/f;->g(Ljava/lang/String;Ldb/i;)[B

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-object v0, p0, LGb/b;->b:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-static {p2, v1, p1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, LGb/b;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    add-int/2addr v2, p2

    .line 38
    aput-byte v1, p1, v2

    .line 39
    .line 40
    add-int/lit8 v2, v2, -0x1

    .line 41
    .line 42
    iget-object p2, p0, LGb/b;->b:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    sub-int p2, v2, p2

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    :goto_0
    aget-byte v4, p1, v2

    .line 52
    .line 53
    if-ne v4, v3, :cond_1

    .line 54
    .line 55
    int-to-byte v0, v0

    .line 56
    aput-byte v0, p1, v2

    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 61
    .line 62
    :goto_1
    add-int/lit8 v4, v2, -0x1

    .line 63
    .line 64
    if-gt v2, p2, :cond_2

    .line 65
    .line 66
    iget-object p1, p0, LGb/b;->b:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    add-int/lit8 p1, p1, 0x2

    .line 73
    .line 74
    return p1

    .line 75
    :cond_2
    move v2, v4

    .line 76
    goto :goto_0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    instance-of v0, p1, LGb/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, LGb/b;

    .line 8
    .line 9
    iget-object v0, p0, LGb/b;->b:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p1, LGb/b;->b:Ljava/lang/String;

    .line 15
    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, LGb/b;->a:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v3, p1, LGb/b;->a:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget v0, p0, LGb/b;->c:I

    .line 29
    .line 30
    iget p1, p1, LGb/b;->c:I

    .line 31
    .line 32
    if-ne v0, p1, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    :cond_1
    return v1

    .line 36
    :cond_2
    iget-object v0, p0, LGb/b;->a:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v3, p1, LGb/b;->a:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    iget v0, p0, LGb/b;->c:I

    .line 47
    .line 48
    iget v3, p1, LGb/b;->c:I

    .line 49
    .line 50
    if-ne v0, v3, :cond_3

    .line 51
    .line 52
    iget-object v0, p0, LGb/b;->b:Ljava/lang/String;

    .line 53
    .line 54
    iget-object p1, p1, LGb/b;->b:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    :cond_3
    return v1
.end method

.method public f([BI)I
    .locals 7

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    aput-byte v0, p1, p2

    .line 4
    .line 5
    iget-object v0, p0, LGb/b;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, LGb/b;->e:Ldb/i;

    .line 8
    .line 9
    invoke-static {v0, v1}, LNb/f;->g(Ljava/lang/String;Ldb/i;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    array-length v2, v0

    .line 15
    const/16 v3, 0xf

    .line 16
    .line 17
    const/16 v4, 0x41

    .line 18
    .line 19
    if-ge v1, v2, :cond_0

    .line 20
    .line 21
    mul-int/lit8 v2, v1, 0x2

    .line 22
    .line 23
    add-int/lit8 v5, v2, 0x1

    .line 24
    .line 25
    add-int/2addr v5, p2

    .line 26
    aget-byte v6, v0, v1

    .line 27
    .line 28
    and-int/lit16 v6, v6, 0xf0

    .line 29
    .line 30
    shr-int/lit8 v6, v6, 0x4

    .line 31
    .line 32
    add-int/2addr v6, v4

    .line 33
    int-to-byte v6, v6

    .line 34
    aput-byte v6, p1, v5

    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x2

    .line 37
    .line 38
    add-int/2addr v2, p2

    .line 39
    aget-byte v5, v0, v1

    .line 40
    .line 41
    and-int/2addr v3, v5

    .line 42
    add-int/2addr v3, v4

    .line 43
    int-to-byte v3, v3

    .line 44
    aput-byte v3, p1, v2

    .line 45
    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    :goto_1
    if-ge v1, v3, :cond_1

    .line 50
    .line 51
    mul-int/lit8 v0, v1, 0x2

    .line 52
    .line 53
    add-int/lit8 v2, v0, 0x1

    .line 54
    .line 55
    add-int/2addr v2, p2

    .line 56
    const/16 v5, 0x43

    .line 57
    .line 58
    aput-byte v5, p1, v2

    .line 59
    .line 60
    add-int/lit8 v0, v0, 0x2

    .line 61
    .line 62
    add-int/2addr v0, p2

    .line 63
    aput-byte v4, p1, v0

    .line 64
    .line 65
    add-int/lit8 v1, v1, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    add-int/lit8 v0, p2, 0x1f

    .line 69
    .line 70
    iget v1, p0, LGb/b;->c:I

    .line 71
    .line 72
    and-int/lit16 v2, v1, 0xf0

    .line 73
    .line 74
    shr-int/lit8 v2, v2, 0x4

    .line 75
    .line 76
    add-int/2addr v2, v4

    .line 77
    int-to-byte v2, v2

    .line 78
    aput-byte v2, p1, v0

    .line 79
    .line 80
    add-int/lit8 v0, p2, 0x20

    .line 81
    .line 82
    and-int/2addr v1, v3

    .line 83
    add-int/2addr v1, v4

    .line 84
    int-to-byte v1, v1

    .line 85
    aput-byte v1, p1, v0

    .line 86
    .line 87
    add-int/lit8 p2, p2, 0x21

    .line 88
    .line 89
    invoke-virtual {p0, p1, p2}, LGb/b;->e([BI)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    add-int/lit8 p1, p1, 0x21

    .line 94
    .line 95
    return p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getScope()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, LGb/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LGb/b;->c:I

    .line 8
    .line 9
    const v2, 0x1003f

    .line 10
    .line 11
    .line 12
    mul-int v1, v1, v2

    .line 13
    .line 14
    add-int/2addr v0, v1

    .line 15
    iget v1, p0, LGb/b;->d:I

    .line 16
    .line 17
    mul-int v1, v1, v2

    .line 18
    .line 19
    add-int/2addr v0, v1

    .line 20
    iget-object v1, p0, LGb/b;->b:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    iget-object v1, p0, LGb/b;->b:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    add-int/2addr v0, v1

    .line 37
    :cond_0
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LGb/b;->a:Ljava/lang/String;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    const-string v1, "null"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x1

    .line 19
    if-ne v3, v4, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->toCharArray()[C

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/16 v3, 0x2e

    .line 26
    .line 27
    aput-char v3, v1, v2

    .line 28
    .line 29
    aput-char v3, v1, v4

    .line 30
    .line 31
    const/16 v2, 0xe

    .line 32
    .line 33
    aput-char v3, v1, v2

    .line 34
    .line 35
    new-instance v2, Ljava/lang/String;

    .line 36
    .line 37
    invoke-direct {v2, v1}, Ljava/lang/String;-><init>([C)V

    .line 38
    .line 39
    .line 40
    move-object v1, v2

    .line 41
    :cond_1
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 42
    .line 43
    .line 44
    const-string v1, "<"

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 47
    .line 48
    .line 49
    iget v1, p0, LGb/b;->c:I

    .line 50
    .line 51
    const/4 v2, 0x2

    .line 52
    invoke-static {v1, v2}, LNb/e;->c(II)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    const-string v1, ">"

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, LGb/b;->b:Ljava/lang/String;

    .line 65
    .line 66
    if-eqz v1, :cond_2

    .line 67
    .line 68
    const-string v1, "."

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, LGb/b;->b:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    return-object v0
.end method
