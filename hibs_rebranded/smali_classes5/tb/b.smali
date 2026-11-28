.class public Ltb/b;
.super Ltb/g;
.source "SourceFile"


# instance fields
.field public Fb:I

.field public Gb:I

.field public Hb:Z


# direct methods
.method public constructor <init>(Ldb/i;IIZ)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, p1, v0}, Ltb/g;-><init>(Ldb/i;I)V

    .line 3
    .line 4
    .line 5
    iput p2, p0, Ltb/b;->Fb:I

    .line 6
    .line 7
    iput p3, p0, Ltb/b;->Gb:I

    .line 8
    .line 9
    iput-boolean p4, p0, Ltb/b;->Hb:Z

    .line 10
    .line 11
    iput v0, p0, Lsb/a;->bb:I

    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    iput p2, p0, Lsb/a;->Wa:I

    .line 15
    .line 16
    iput p2, p0, Lsb/a;->Ya:I

    .line 17
    .line 18
    invoke-interface {p1}, Ldb/i;->m()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lsb/a;->Xa:I

    .line 23
    .line 24
    iput-byte p2, p0, Lsb/a;->Za:B

    .line 25
    .line 26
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

.method public l1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public m1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public n1([BI)I
    .locals 3

    .line 1
    iget v0, p0, Ltb/b;->Gb:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LFb/a;->g(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x4

    .line 8
    .line 9
    iget v1, p0, Ltb/b;->Fb:I

    .line 10
    .line 11
    int-to-long v1, v1

    .line 12
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x6

    .line 16
    .line 17
    add-int/lit8 v1, p2, 0x7

    .line 18
    .line 19
    iget-boolean v2, p0, Ltb/b;->Hb:Z

    .line 20
    .line 21
    aput-byte v2, p1, v0

    .line 22
    .line 23
    add-int/lit8 v0, p2, 0x8

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    aput-byte v2, p1, v1

    .line 27
    .line 28
    sub-int/2addr v0, p2

    .line 29
    return v0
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
    const-string v2, "NtTransNotifyChange["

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
    const-string v2, ",fid=0x"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, Ltb/b;->Fb:I

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ",filter=0x"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v2, p0, Ltb/b;->Gb:I

    .line 41
    .line 42
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v2, ",watchTree="

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-boolean v2, p0, Ltb/b;->Hb:Z

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v2, "]"

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-object v0
.end method
