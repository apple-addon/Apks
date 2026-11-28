.class public Lqb/s;
.super Lpb/a;
.source "SourceFile"


# instance fields
.field public R4:J

.field public R8:I

.field public Sa:I

.field public ba:I

.field public h5:I

.field public h6:I


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    const/16 v0, 0x2e

    .line 2
    invoke-direct {p0, p1, v0}, Lpb/a;-><init>(Ldb/i;B)V

    const/4 p1, -0x1

    .line 3
    iput p1, p0, Lqb/s;->h6:I

    return-void
.end method

.method public constructor <init>(Ldb/i;IJILpb/c;)V
    .locals 1

    .line 4
    const/16 v0, 0x2e

    .line 5
    invoke-direct {p0, p1, v0, p6}, Lpb/a;-><init>(Ldb/i;BLpb/c;)V

    .line 6
    iput p2, p0, Lqb/s;->h5:I

    .line 7
    iput-wide p3, p0, Lqb/s;->R4:J

    .line 8
    iput p5, p0, Lqb/s;->ba:I

    iput p5, p0, Lqb/s;->R8:I

    const/4 p1, -0x1

    .line 9
    iput p1, p0, Lqb/s;->h6:I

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
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public V0([BI)I
    .locals 4

    .line 1
    iget v0, p0, Lqb/s;->h5:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    iget-wide v1, p0, Lqb/s;->R4:J

    .line 10
    .line 11
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v0, p2, 0x6

    .line 15
    .line 16
    iget v1, p0, Lqb/s;->R8:I

    .line 17
    .line 18
    int-to-long v1, v1

    .line 19
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v0, p2, 0x8

    .line 23
    .line 24
    iget v1, p0, Lqb/s;->ba:I

    .line 25
    .line 26
    int-to-long v1, v1

    .line 27
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v0, p2, 0xa

    .line 31
    .line 32
    iget v1, p0, Lqb/s;->h6:I

    .line 33
    .line 34
    int-to-long v1, v1

    .line 35
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, p2, 0xe

    .line 39
    .line 40
    iget v1, p0, Lqb/s;->Sa:I

    .line 41
    .line 42
    int-to-long v1, v1

    .line 43
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v0, p2, 0x10

    .line 47
    .line 48
    iget-wide v1, p0, Lqb/s;->R4:J

    .line 49
    .line 50
    const/16 v3, 0x20

    .line 51
    .line 52
    shr-long/2addr v1, v3

    .line 53
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 p1, p2, 0x14

    .line 57
    .line 58
    sub-int/2addr p1, p2

    .line 59
    return p1
.end method

.method public Z0(Ldb/i;B)I
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p2, v0, :cond_0

    .line 3
    .line 4
    const-string p2, "ReadAndX.Close"

    .line 5
    .line 6
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method public final d1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/s;->R8:I

    .line 2
    .line 3
    return v0
.end method

.method public final e1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/s;->ba:I

    .line 2
    .line 3
    return v0
.end method

.method public final f1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/s;->Sa:I

    .line 2
    .line 3
    return v0
.end method

.method public final g1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lqb/s;->R8:I

    .line 2
    .line 3
    return-void
.end method

.method public final h1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lqb/s;->ba:I

    .line 2
    .line 3
    return-void
.end method

.method public final i1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lqb/s;->h6:I

    .line 2
    .line 3
    return-void
.end method

.method public j1(IJI)V
    .locals 0

    .line 1
    iput p1, p0, Lqb/s;->h5:I

    .line 2
    .line 3
    iput-wide p2, p0, Lqb/s;->R4:J

    .line 4
    .line 5
    iput p4, p0, Lqb/s;->ba:I

    .line 6
    .line 7
    iput p4, p0, Lqb/s;->R8:I

    .line 8
    .line 9
    return-void
.end method

.method public final k1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lqb/s;->Sa:I

    .line 2
    .line 3
    return-void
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
    const-string v2, "SmbComReadAndX["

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
    iget v2, p0, Lqb/s;->h5:I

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
    iget-wide v3, p0, Lqb/s;->R4:J

    .line 36
    .line 37
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v3, ",maxCount="

    .line 41
    .line 42
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget v3, p0, Lqb/s;->R8:I

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v3, ",minCount="

    .line 51
    .line 52
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget v3, p0, Lqb/s;->ba:I

    .line 56
    .line 57
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v3, ",openTimeout="

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget v3, p0, Lqb/s;->h6:I

    .line 66
    .line 67
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v3, ",remaining="

    .line 71
    .line 72
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget v3, p0, Lqb/s;->Sa:I

    .line 76
    .line 77
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget-wide v2, p0, Lqb/s;->R4:J

    .line 84
    .line 85
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v2, "]"

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method
