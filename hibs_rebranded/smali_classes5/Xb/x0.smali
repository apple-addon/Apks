.class public LXb/x0;
.super LXb/Y;
.source "SourceFile"


# instance fields
.field public rb:I

.field public sb:I

.field public tb:I

.field public ub:I

.field public vb:Ljava/lang/String;


# direct methods
.method public constructor <init>(IILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LXb/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LXb/x0;->rb:I

    .line 5
    .line 6
    iput p2, p0, LXb/x0;->tb:I

    .line 7
    .line 8
    iput-object p3, p0, LXb/x0;->vb:Ljava/lang/String;

    .line 9
    .line 10
    const/16 p1, 0x32

    .line 11
    .line 12
    iput-byte p1, p0, LXb/y;->c:B

    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    iput-byte p1, p0, LXb/Y;->Ta:B

    .line 16
    .line 17
    const/16 p1, 0x104

    .line 18
    .line 19
    iput p1, p0, LXb/x0;->sb:I

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput p1, p0, LXb/x0;->ub:I

    .line 23
    .line 24
    const/16 p2, 0x8

    .line 25
    .line 26
    iput p2, p0, LXb/Y;->h5:I

    .line 27
    .line 28
    sget p2, LXb/v0;->Kb:I

    .line 29
    .line 30
    iput p2, p0, LXb/Y;->h6:I

    .line 31
    .line 32
    iput-byte p1, p0, LXb/Y;->R8:B

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public D([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public E([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public G(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0}, LXb/Y;->r()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LXb/x0;->tb:I

    .line 5
    .line 6
    iput-object p2, p0, LXb/x0;->vb:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, LXb/y;->i:I

    .line 10
    .line 11
    return-void
.end method

.method public H([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public I([BI)I
    .locals 3

    .line 1
    iget v0, p0, LXb/x0;->rb:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LXb/y;->v(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    sget v1, LXb/v0;->Lb:I

    .line 10
    .line 11
    int-to-long v1, v1

    .line 12
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x4

    .line 16
    .line 17
    iget v1, p0, LXb/x0;->sb:I

    .line 18
    .line 19
    int-to-long v1, v1

    .line 20
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, p2, 0x6

    .line 24
    .line 25
    iget v1, p0, LXb/x0;->tb:I

    .line 26
    .line 27
    int-to-long v1, v1

    .line 28
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, p2, 0xa

    .line 32
    .line 33
    iget v1, p0, LXb/x0;->ub:I

    .line 34
    .line 35
    int-to-long v1, v1

    .line 36
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v0, p2, 0xc

    .line 40
    .line 41
    iget-object v1, p0, LXb/x0;->vb:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p0, v1, p1, v0}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    add-int/2addr v0, p1

    .line 48
    sub-int/2addr v0, p2

    .line 49
    return v0
.end method

.method public J([BI)I
    .locals 2

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    iget-byte v1, p0, LXb/Y;->Ta:B

    .line 4
    .line 5
    aput-byte v1, p1, p2

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    aput-byte p2, p1, v0

    .line 9
    .line 10
    const/4 p1, 0x2

    .line 11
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
    invoke-super {p0}, LXb/Y;->toString()Ljava/lang/String;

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
    iget v2, p0, LXb/x0;->rb:I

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
    sget v2, LXb/v0;->Kb:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",informationLevel=0x"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget v2, p0, LXb/x0;->sb:I

    .line 46
    .line 47
    const/4 v3, 0x3

    .line 48
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, ",resumeKey=0x"

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget v2, p0, LXb/x0;->tb:I

    .line 61
    .line 62
    const/4 v3, 0x4

    .line 63
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, ",flags=0x"

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget v2, p0, LXb/x0;->ub:I

    .line 76
    .line 77
    const/4 v3, 0x2

    .line 78
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v2, ",filename="

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    iget-object v2, p0, LXb/x0;->vb:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v2, "]"

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return-object v0
.end method
