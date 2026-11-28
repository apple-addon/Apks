.class public Lqb/B;
.super Lpb/a;
.source "SourceFile"


# instance fields
.field public R4:Z

.field public R8:I

.field public Sa:Lqb/b;

.field public ba:Ldb/d;

.field public h5:Ljava/lang/String;

.field public h6:[B


# direct methods
.method public constructor <init>(Ldb/d;Lqb/b;Ljava/lang/String;Ljava/lang/String;Lpb/c;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x75

    .line 6
    .line 7
    invoke-direct {p0, v0, v1, p5}, Lpb/a;-><init>(Ldb/i;BLpb/c;)V

    .line 8
    .line 9
    .line 10
    const/4 p5, 0x0

    .line 11
    iput-boolean p5, p0, Lqb/B;->R4:Z

    .line 12
    .line 13
    iput-object p1, p0, Lqb/B;->ba:Ldb/d;

    .line 14
    .line 15
    iput-object p2, p0, Lqb/B;->Sa:Lqb/b;

    .line 16
    .line 17
    iput-object p3, p0, Lpb/c;->t:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p4, p0, Lqb/B;->h5:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public static d1(LLb/z;)Z
    .locals 1

    .line 1
    instance-of v0, p0, LLb/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LLb/y;

    .line 7
    .line 8
    invoke-virtual {v0}, LLb/y;->u()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LLb/z;->i()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    :goto_0
    return p0
.end method


# virtual methods
.method public D0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public T0([BI)I
    .locals 4

    .line 1
    iget-object v0, p0, Lqb/B;->Sa:Lqb/b;

    .line 2
    .line 3
    iget v0, v0, Lqb/b;->i:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lqb/B;->ba:Ldb/d;

    .line 9
    .line 10
    invoke-interface {v0}, Ldb/d;->getCredentials()Ldb/j;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v0, v0, LLb/z;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lqb/B;->ba:Ldb/d;

    .line 19
    .line 20
    invoke-interface {v0}, Ldb/d;->getCredentials()Ldb/j;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, LLb/z;

    .line 25
    .line 26
    invoke-static {v0}, Lqb/B;->d1(LLb/z;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    add-int/lit8 v0, p2, 0x1

    .line 33
    .line 34
    aput-byte v1, p1, p2

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lqb/B;->h6:[B

    .line 38
    .line 39
    iget v2, p0, Lqb/B;->R8:I

    .line 40
    .line 41
    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 42
    .line 43
    .line 44
    iget v0, p0, Lqb/B;->R8:I

    .line 45
    .line 46
    add-int/2addr v0, p2

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    add-int/lit8 v0, p2, 0x1

    .line 49
    .line 50
    aput-byte v1, p1, p2

    .line 51
    .line 52
    :goto_0
    iget-object v2, p0, Lpb/c;->t:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p0, v2, p1, v0}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    add-int/2addr v0, v2

    .line 59
    :try_start_0
    iget-object v2, p0, Lqb/B;->h5:Ljava/lang/String;

    .line 60
    .line 61
    const-string v3, "ASCII"

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget-object v3, p0, Lqb/B;->h5:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-static {v2, v1, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, Lqb/B;->h5:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    add-int/2addr v0, v2

    .line 83
    add-int/lit8 v2, v0, 0x1

    .line 84
    .line 85
    aput-byte v1, p1, v0

    .line 86
    .line 87
    sub-int/2addr v2, p2

    .line 88
    return v2

    .line 89
    :catch_0
    return v1
.end method

.method public V0([BI)I
    .locals 5

    .line 1
    iget-object v0, p0, Lqb/B;->Sa:Lqb/b;

    .line 2
    .line 3
    iget v0, v0, Lqb/b;->i:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, Lqb/B;->ba:Ldb/d;

    .line 10
    .line 11
    invoke-interface {v0}, Ldb/d;->getCredentials()Ldb/j;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v0, v0, LLb/z;

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lqb/B;->ba:Ldb/d;

    .line 20
    .line 21
    invoke-interface {v0}, Ldb/d;->getCredentials()Ldb/j;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LLb/z;

    .line 26
    .line 27
    invoke-static {v0}, Lqb/B;->d1(LLb/z;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    iput v2, p0, Lqb/B;->R8:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v3, p0, Lqb/B;->Sa:Lqb/b;

    .line 37
    .line 38
    iget-boolean v4, v3, Lqb/b;->j:Z

    .line 39
    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    :try_start_0
    iget-object v2, p0, Lqb/B;->ba:Ldb/d;

    .line 43
    .line 44
    iget-object v3, v3, Lqb/b;->r:[B

    .line 45
    .line 46
    invoke-virtual {v0, v2, v3}, LLb/z;->g(Ldb/d;[B)[B

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lqb/B;->h6:[B
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    array-length v0, v0

    .line 53
    iput v0, p0, Lqb/B;->R8:I

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catch_0
    move-exception p1

    .line 57
    new-instance p2, Ldb/x;

    .line 58
    .line 59
    const-string v0, "Failed to encrypt password"

    .line 60
    .line 61
    invoke-direct {p2, v0, p1}, Ldb/x;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    throw p2

    .line 65
    :cond_1
    iget-object v3, p0, Lqb/B;->ba:Ldb/d;

    .line 66
    .line 67
    invoke-interface {v3}, Ldb/d;->b()Ldb/i;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-interface {v3}, Ldb/i;->i()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_2

    .line 76
    .line 77
    invoke-virtual {v0}, LLb/z;->i()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    add-int/2addr v3, v2

    .line 86
    mul-int/lit8 v3, v3, 0x2

    .line 87
    .line 88
    new-array v2, v3, [B

    .line 89
    .line 90
    iput-object v2, p0, Lqb/B;->h6:[B

    .line 91
    .line 92
    invoke-virtual {v0}, LLb/z;->i()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget-object v2, p0, Lqb/B;->h6:[B

    .line 97
    .line 98
    invoke-virtual {p0, v0, v2, v1}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    iput v0, p0, Lqb/B;->R8:I

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_2
    new-instance p1, Ldb/x;

    .line 106
    .line 107
    const-string p2, "Plain text passwords are disabled"

    .line 108
    .line 109
    invoke-direct {p1, p2}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p1

    .line 113
    :cond_3
    iput v2, p0, Lqb/B;->R8:I

    .line 114
    .line 115
    :goto_0
    add-int/lit8 v0, p2, 0x1

    .line 116
    .line 117
    iget-boolean v2, p0, Lqb/B;->R4:Z

    .line 118
    .line 119
    aput-byte v2, p1, p2

    .line 120
    .line 121
    add-int/lit8 p2, p2, 0x2

    .line 122
    .line 123
    aput-byte v1, p1, v0

    .line 124
    .line 125
    iget v0, p0, Lqb/B;->R8:I

    .line 126
    .line 127
    int-to-long v0, v0

    .line 128
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 129
    .line 130
    .line 131
    const/4 p1, 0x4

    .line 132
    return p1
.end method

.method public Z0(Ldb/i;B)I
    .locals 1

    .line 1
    and-int/lit16 p2, p2, 0xff

    .line 2
    .line 3
    if-eqz p2, :cond_7

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_6

    .line 7
    .line 8
    const/4 v0, 0x6

    .line 9
    if-eq p2, v0, :cond_5

    .line 10
    .line 11
    const/4 v0, 0x7

    .line 12
    if-eq p2, v0, :cond_4

    .line 13
    .line 14
    const/16 v0, 0x8

    .line 15
    .line 16
    if-eq p2, v0, :cond_3

    .line 17
    .line 18
    const/16 v0, 0x10

    .line 19
    .line 20
    if-eq p2, v0, :cond_2

    .line 21
    .line 22
    const/16 v0, 0x25

    .line 23
    .line 24
    if-eq p2, v0, :cond_1

    .line 25
    .line 26
    const/16 v0, 0x2d

    .line 27
    .line 28
    if-eq p2, v0, :cond_0

    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    return p1

    .line 32
    :cond_0
    const-string p2, "TreeConnectAndX.OpenAndX"

    .line 33
    .line 34
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :cond_1
    const-string p2, "TreeConnectAndX.Transaction"

    .line 40
    .line 41
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1

    .line 46
    :cond_2
    const-string p2, "TreeConnectAndX.CheckDirectory"

    .line 47
    .line 48
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    return p1

    .line 53
    :cond_3
    const-string p2, "TreeConnectAndX.QueryInformation"

    .line 54
    .line 55
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :cond_4
    const-string p2, "TreeConnectAndX.Rename"

    .line 61
    .line 62
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    return p1

    .line 67
    :cond_5
    const-string p2, "TreeConnectAndX.Delete"

    .line 68
    .line 69
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    return p1

    .line 74
    :cond_6
    const-string p2, "TreeConnectAndX.DeleteDirectory"

    .line 75
    .line 76
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    return p1

    .line 81
    :cond_7
    const-string p2, "TreeConnectAndX.CreateDirectory"

    .line 82
    .line 83
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "SmbComTreeConnectAndX["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lpb/a;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",disconnectTid="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-boolean v2, p0, Lqb/B;->R4:Z

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",passwordLength="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, Lqb/B;->R8:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",password="

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lqb/B;->h6:[B

    .line 46
    .line 47
    iget v3, p0, Lqb/B;->R8:I

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-static {v2, v3, v4}, LNb/e;->f([BII)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, ",path="

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lpb/c;->t:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v2, ",service="

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Lqb/B;->h5:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v2, "]"

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return-object v0
.end method
