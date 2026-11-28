.class public Lqb/F;
.super Lpb/a;
.source "SourceFile"


# instance fields
.field public R4:I

.field public R8:I

.field public Sa:[B

.field public Ta:J

.field public Ua:I

.field public Va:I

.field public ba:I

.field public h5:I

.field public h6:I


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 2

    .line 1
    const/16 v0, 0x2f

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, p1, v0, v1}, Lpb/a;-><init>(Ldb/i;BLpb/c;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;IJI[BIILpb/c;)V
    .locals 1

    .line 3
    const/16 v0, 0x2f

    .line 4
    invoke-direct {p0, p1, v0, p9}, Lpb/a;-><init>(Ldb/i;BLpb/c;)V

    .line 5
    iput p2, p0, Lqb/F;->R4:I

    .line 6
    iput-wide p3, p0, Lqb/F;->Ta:J

    .line 7
    iput p5, p0, Lqb/F;->h5:I

    .line 8
    iput-object p6, p0, Lqb/F;->Sa:[B

    .line 9
    iput p7, p0, Lqb/F;->ba:I

    .line 10
    iput p8, p0, Lqb/F;->h6:I

    return-void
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
    move v0, p2

    .line 2
    :goto_0
    iget v1, p0, Lqb/F;->Ua:I

    .line 3
    .line 4
    add-int/lit8 v2, v1, -0x1

    .line 5
    .line 6
    iput v2, p0, Lqb/F;->Ua:I

    .line 7
    .line 8
    if-lez v1, :cond_0

    .line 9
    .line 10
    add-int/lit8 v1, v0, 0x1

    .line 11
    .line 12
    const/16 v2, -0x12

    .line 13
    .line 14
    aput-byte v2, p1, v0

    .line 15
    .line 16
    move v0, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Lqb/F;->Sa:[B

    .line 19
    .line 20
    iget v2, p0, Lqb/F;->ba:I

    .line 21
    .line 22
    iget v3, p0, Lqb/F;->h6:I

    .line 23
    .line 24
    invoke-static {v1, v2, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 25
    .line 26
    .line 27
    iget p1, p0, Lqb/F;->h6:I

    .line 28
    .line 29
    add-int/2addr v0, p1

    .line 30
    sub-int/2addr v0, p2

    .line 31
    return v0
.end method

.method public V0([BI)I
    .locals 6

    .line 1
    iget v0, p0, Lpb/c;->c:I

    .line 2
    .line 3
    sub-int v1, p2, v0

    .line 4
    .line 5
    add-int/lit8 v1, v1, 0x1a

    .line 6
    .line 7
    iput v1, p0, Lqb/F;->R8:I

    .line 8
    .line 9
    sub-int v0, v1, v0

    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    rem-int/2addr v0, v2

    .line 13
    iput v0, p0, Lqb/F;->Ua:I

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    rsub-int/lit8 v0, v0, 0x4

    .line 21
    .line 22
    :goto_0
    iput v0, p0, Lqb/F;->Ua:I

    .line 23
    .line 24
    add-int/2addr v1, v0

    .line 25
    iput v1, p0, Lqb/F;->R8:I

    .line 26
    .line 27
    iget v0, p0, Lqb/F;->R4:I

    .line 28
    .line 29
    int-to-long v0, v0

    .line 30
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v0, p2, 0x2

    .line 34
    .line 35
    iget-wide v4, p0, Lqb/F;->Ta:J

    .line 36
    .line 37
    invoke-static {v4, v5, p1, v0}, LFb/a;->g(J[BI)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v0, p2, 0x6

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    :goto_1
    if-ge v1, v2, :cond_1

    .line 44
    .line 45
    add-int/lit8 v4, v0, 0x1

    .line 46
    .line 47
    const/4 v5, -0x1

    .line 48
    aput-byte v5, p1, v0

    .line 49
    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    move v0, v4

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    iget v1, p0, Lqb/F;->Va:I

    .line 55
    .line 56
    int-to-long v1, v1

    .line 57
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v1, v0, 0x2

    .line 61
    .line 62
    iget v2, p0, Lqb/F;->h5:I

    .line 63
    .line 64
    int-to-long v4, v2

    .line 65
    invoke-static {v4, v5, p1, v1}, LFb/a;->f(J[BI)V

    .line 66
    .line 67
    .line 68
    add-int/lit8 v1, v0, 0x4

    .line 69
    .line 70
    add-int/lit8 v2, v0, 0x5

    .line 71
    .line 72
    aput-byte v3, p1, v1

    .line 73
    .line 74
    add-int/lit8 v1, v0, 0x6

    .line 75
    .line 76
    aput-byte v3, p1, v2

    .line 77
    .line 78
    iget v2, p0, Lqb/F;->h6:I

    .line 79
    .line 80
    int-to-long v2, v2

    .line 81
    invoke-static {v2, v3, p1, v1}, LFb/a;->f(J[BI)V

    .line 82
    .line 83
    .line 84
    add-int/lit8 v1, v0, 0x8

    .line 85
    .line 86
    iget v2, p0, Lqb/F;->R8:I

    .line 87
    .line 88
    int-to-long v2, v2

    .line 89
    invoke-static {v2, v3, p1, v1}, LFb/a;->f(J[BI)V

    .line 90
    .line 91
    .line 92
    add-int/lit8 v1, v0, 0xa

    .line 93
    .line 94
    iget-wide v2, p0, Lqb/F;->Ta:J

    .line 95
    .line 96
    const/16 v4, 0x20

    .line 97
    .line 98
    shr-long/2addr v2, v4

    .line 99
    invoke-static {v2, v3, p1, v1}, LFb/a;->g(J[BI)V

    .line 100
    .line 101
    .line 102
    add-int/lit8 v0, v0, 0xe

    .line 103
    .line 104
    sub-int/2addr v0, p2

    .line 105
    return v0
.end method

.method public Z0(Ldb/i;B)I
    .locals 1

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    const-string p2, "WriteAndX.ReadAndX"

    .line 6
    .line 7
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 v0, 0x4

    .line 13
    if-ne p2, v0, :cond_1

    .line 14
    .line 15
    const-string p2, "WriteAndX.Close"

    .line 16
    .line 17
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public final d1(IJI[BII)V
    .locals 0

    .line 1
    iput p1, p0, Lqb/F;->R4:I

    .line 2
    .line 3
    iput-wide p2, p0, Lqb/F;->Ta:J

    .line 4
    .line 5
    iput p4, p0, Lqb/F;->h5:I

    .line 6
    .line 7
    iput-object p5, p0, Lqb/F;->Sa:[B

    .line 8
    .line 9
    iput p6, p0, Lqb/F;->ba:I

    .line 10
    .line 11
    iput p7, p0, Lqb/F;->h6:I

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Lpb/c;->u:Lpb/b;

    .line 15
    .line 16
    return-void
.end method

.method public final e1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lqb/F;->Va:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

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
    const-string v2, "SmbComWriteAndX["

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
    const-string v2, ",fid="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, Lqb/F;->R4:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",offset="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-wide v2, p0, Lqb/F;->Ta:J

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",writeMode="

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget v2, p0, Lqb/F;->Va:I

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, ",remaining="

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget v2, p0, Lqb/F;->h5:I

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, ",dataLength="

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget v2, p0, Lqb/F;->h6:I

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, ",dataOffset="

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget v2, p0, Lqb/F;->R8:I

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, "]"

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-object v0
.end method
