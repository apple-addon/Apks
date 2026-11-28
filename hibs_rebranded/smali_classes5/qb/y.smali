.class public Lqb/y;
.super Lpb/a;
.source "SourceFile"


# instance fields
.field public R4:Ljava/lang/String;

.field public R8:Z

.field public ba:[B

.field public h5:Ljava/lang/String;

.field public h6:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ldb/i;Lpb/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lpb/a;-><init>(Ldb/i;Lpb/c;)V

    .line 2
    .line 3
    .line 4
    const-string p1, ""

    .line 5
    .line 6
    iput-object p1, p0, Lqb/y;->R4:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lqb/y;->h5:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p1, p0, Lqb/y;->h6:Ljava/lang/String;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Lqb/y;->ba:[B

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public D0([BI)I
    .locals 8

    .line 1
    invoke-virtual {p0}, Lpb/c;->z0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lqb/y;->ba:[B

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    array-length v2, v0

    .line 11
    invoke-static {p1, p2, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lqb/y;->ba:[B

    .line 15
    .line 16
    array-length v0, v0

    .line 17
    add-int/2addr v0, p2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, p2

    .line 20
    :goto_0
    invoke-virtual {p0, p1, v0}, Lpb/c;->G0([BI)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, Lqb/y;->R4:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p0, v1, v0}, Lpb/c;->S0(Ljava/lang/String;I)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    add-int/2addr v0, v1

    .line 31
    iget v1, p0, Lpb/c;->l:I

    .line 32
    .line 33
    add-int v5, p2, v1

    .line 34
    .line 35
    const/16 v6, 0xff

    .line 36
    .line 37
    invoke-virtual {p0}, Lpb/c;->C0()Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    move-object v2, p0

    .line 42
    move-object v3, p1

    .line 43
    move v4, v0

    .line 44
    invoke-virtual/range {v2 .. v7}, Lpb/c;->H0([BIIIZ)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, p0, Lqb/y;->h5:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p0, v1, v0}, Lpb/c;->S0(Ljava/lang/String;I)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    add-int/2addr v0, v1

    .line 55
    invoke-virtual {p0}, Lpb/c;->z0()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_1

    .line 60
    .line 61
    iget v1, p0, Lpb/c;->l:I

    .line 62
    .line 63
    add-int v5, p2, v1

    .line 64
    .line 65
    const/16 v6, 0xff

    .line 66
    .line 67
    invoke-virtual {p0}, Lpb/c;->C0()Z

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    move-object v2, p0

    .line 72
    move-object v3, p1

    .line 73
    move v4, v0

    .line 74
    invoke-virtual/range {v2 .. v7}, Lpb/c;->H0([BIIIZ)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lqb/y;->h6:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p0, p1, v0}, Lpb/c;->S0(Ljava/lang/String;I)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    add-int/2addr v0, p1

    .line 85
    :cond_1
    sub-int/2addr v0, p2

    .line 86
    return v0
.end method

.method public F0([BI)I
    .locals 2

    .line 1
    aget-byte v0, p1, p2

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    iput-boolean v1, p0, Lqb/y;->R8:Z

    .line 10
    .line 11
    add-int/lit8 v0, p2, 0x2

    .line 12
    .line 13
    invoke-virtual {p0}, Lpb/c;->z0()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    add-int/lit8 v0, p2, 0x4

    .line 24
    .line 25
    new-array p1, p1, [B

    .line 26
    .line 27
    iput-object p1, p0, Lqb/y;->ba:[B

    .line 28
    .line 29
    :cond_1
    sub-int/2addr v0, p2

    .line 30
    return v0
.end method

.method public T0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public V0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final d1()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lqb/y;->ba:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public final e1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lqb/y;->h5:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lqb/y;->R4:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lqb/y;->h6:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lqb/y;->R8:Z

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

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
    const-string v2, "SmbComSessionSetupAndXResponse["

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
    const-string v2, ",isLoggedInAsGuest="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-boolean v2, p0, Lqb/y;->R8:Z

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",nativeOs="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lqb/y;->R4:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",nativeLanMan="

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lqb/y;->h5:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, ",primaryDomain="

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, Lqb/y;->h6:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, "]"

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-object v0
.end method
