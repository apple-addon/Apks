.class public LO9/d;
.super LO9/a;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LO9/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)[B
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LO9/d;->e([C)[C

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    array-length v1, p1

    .line 11
    if-ge v0, v1, :cond_2

    .line 12
    .line 13
    aget-char v1, p1, v0

    .line 14
    .line 15
    const/16 v2, 0x2d

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x2b

    .line 20
    .line 21
    aput-char v1, p1, v0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const/16 v2, 0x5f

    .line 25
    .line 26
    if-ne v1, v2, :cond_1

    .line 27
    .line 28
    const/16 v1, 0x2f

    .line 29
    .line 30
    aput-char v1, p1, v0

    .line 31
    .line 32
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    new-instance v0, Ljava/lang/String;

    .line 36
    .line 37
    invoke-direct {v0, p1}, Ljava/lang/String;-><init>([C)V

    .line 38
    .line 39
    .line 40
    sget-object p1, LO9/p;->a:LO9/p;

    .line 41
    .line 42
    invoke-interface {p1, v0}, LO9/p;->a(Ljava/lang/String;)[B

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method public d([B)Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, LO9/p;->a:LO9/p;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LO9/p;->d([B)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, LO9/a;->d:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, LO9/d;->f([B)[B

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    array-length v1, p1

    .line 19
    if-ge v0, v1, :cond_2

    .line 20
    .line 21
    aget-byte v1, p1, v0

    .line 22
    .line 23
    const/16 v2, 0x2b

    .line 24
    .line 25
    if-ne v1, v2, :cond_0

    .line 26
    .line 27
    const/16 v1, 0x2d

    .line 28
    .line 29
    aput-byte v1, p1, v0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const/16 v2, 0x2f

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    const/16 v1, 0x5f

    .line 37
    .line 38
    aput-byte v1, p1, v0

    .line 39
    .line 40
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    new-instance v0, Ljava/lang/String;

    .line 44
    .line 45
    sget-object v1, LO9/a;->d:Ljava/nio/charset/Charset;

    .line 46
    .line 47
    invoke-direct {v0, p1, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method public e([C)[C
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    rem-int/lit8 v0, v0, 0x4

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    rsub-int/lit8 v0, v0, 0x4

    .line 15
    .line 16
    :goto_1
    if-lez v0, :cond_3

    .line 17
    .line 18
    array-length v1, p1

    .line 19
    add-int/2addr v1, v0

    .line 20
    new-array v1, v1, [C

    .line 21
    .line 22
    array-length v3, p1

    .line 23
    invoke-static {p1, v2, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 24
    .line 25
    .line 26
    :goto_2
    if-ge v2, v0, :cond_2

    .line 27
    .line 28
    array-length v3, p1

    .line 29
    add-int/2addr v3, v2

    .line 30
    const/16 v4, 0x3d

    .line 31
    .line 32
    aput-char v4, v1, v3

    .line 33
    .line 34
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move-object p1, v1

    .line 38
    :cond_3
    return-object p1
.end method

.method public f([B)[B
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    add-int/lit8 v0, v0, -0x1

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    if-lez v0, :cond_0

    .line 7
    .line 8
    aget-byte v3, p1, v0

    .line 9
    .line 10
    const/16 v4, 0x3d

    .line 11
    .line 12
    if-ne v3, v4, :cond_0

    .line 13
    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    add-int/lit8 v0, v0, -0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    if-lez v2, :cond_1

    .line 20
    .line 21
    array-length v0, p1

    .line 22
    sub-int/2addr v0, v2

    .line 23
    new-array v0, v0, [B

    .line 24
    .line 25
    array-length v3, p1

    .line 26
    sub-int/2addr v3, v2

    .line 27
    invoke-static {p1, v1, v0, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 28
    .line 29
    .line 30
    move-object p1, v0

    .line 31
    :cond_1
    return-object p1
.end method
