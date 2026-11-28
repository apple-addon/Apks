.class public Lub/c;
.super Lsb/a;
.source "SourceFile"


# instance fields
.field public Ab:I

.field public Bb:I

.field public Cb:I

.field public Db:I

.field public Eb:Ljava/lang/String;

.field public Fb:J


# direct methods
.method public constructor <init>(Ldb/i;IILjava/lang/String;II)V
    .locals 2

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {p0, p1, v0, v1}, Lsb/a;-><init>(Ldb/i;BB)V

    .line 5
    .line 6
    .line 7
    iput p2, p0, Lub/c;->Ab:I

    .line 8
    .line 9
    iput p3, p0, Lub/c;->Cb:I

    .line 10
    .line 11
    iput-object p4, p0, Lub/c;->Eb:Ljava/lang/String;

    .line 12
    .line 13
    const/16 p1, 0x104

    .line 14
    .line 15
    iput p1, p0, Lub/c;->Bb:I

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput p1, p0, Lub/c;->Db:I

    .line 19
    .line 20
    const/16 p2, 0x8

    .line 21
    .line 22
    iput p2, p0, Lsb/a;->Xa:I

    .line 23
    .line 24
    int-to-long p2, p5

    .line 25
    iput-wide p2, p0, Lub/c;->Fb:J

    .line 26
    .line 27
    iput p6, p0, Lsb/a;->Ya:I

    .line 28
    .line 29
    iput-byte p1, p0, Lsb/a;->Za:B

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public c1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public d1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public e1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public g1(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0}, Lsb/a;->reset()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lub/c;->Cb:I

    .line 5
    .line 6
    iput-object p2, p0, Lub/c;->Eb:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lpb/c;->g:I

    .line 10
    .line 11
    return-void
.end method

.method public l1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public m1([BI)I
    .locals 3

    .line 1
    iget v0, p0, Lub/c;->Ab:I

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
    iget-wide v1, p0, Lub/c;->Fb:J

    .line 10
    .line 11
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v0, p2, 0x4

    .line 15
    .line 16
    iget v1, p0, Lub/c;->Bb:I

    .line 17
    .line 18
    int-to-long v1, v1

    .line 19
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v0, p2, 0x6

    .line 23
    .line 24
    iget v1, p0, Lub/c;->Cb:I

    .line 25
    .line 26
    int-to-long v1, v1

    .line 27
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v0, p2, 0xa

    .line 31
    .line 32
    iget v1, p0, Lub/c;->Db:I

    .line 33
    .line 34
    int-to-long v1, v1

    .line 35
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, p2, 0xc

    .line 39
    .line 40
    iget-object v1, p0, Lub/c;->Eb:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0, v1, p1, v0}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    add-int/2addr v0, p1

    .line 47
    sub-int/2addr v0, p2

    .line 48
    return v0
.end method

.method public n1([BI)I
    .locals 2

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    invoke-virtual {p0}, Lsb/a;->Z0()B

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aput-byte v1, p1, p2

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    aput-byte p2, p1, v0

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    return p1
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
    const-string v2, "Trans2FindNext2["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lsb/a;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",sid="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, Lub/c;->Ab:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",searchCount="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Ldb/i;->u0()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v2, ",informationLevel=0x"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget v2, p0, Lub/c;->Bb:I

    .line 52
    .line 53
    const/4 v3, 0x3

    .line 54
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v2, ",resumeKey=0x"

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget v2, p0, Lub/c;->Cb:I

    .line 67
    .line 68
    const/4 v3, 0x4

    .line 69
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v2, ",flags=0x"

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    iget v2, p0, Lub/c;->Db:I

    .line 82
    .line 83
    const/4 v3, 0x2

    .line 84
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v2, ",filename="

    .line 92
    .line 93
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    iget-object v2, p0, Lub/c;->Eb:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v2, "]"

    .line 102
    .line 103
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    return-object v0
.end method
