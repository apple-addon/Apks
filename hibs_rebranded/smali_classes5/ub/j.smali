.class public Lub/j;
.super Lsb/a;
.source "SourceFile"


# instance fields
.field public final Ab:I

.field public final Bb:Lob/g;


# direct methods
.method public constructor <init>(Ldb/i;IIJJJ)V
    .locals 11

    .line 8
    new-instance v10, Lob/b;

    move v0, p3

    or-int/lit16 v9, v0, 0x80

    const-wide/16 v7, 0x0

    move-object v0, v10

    move-wide v1, p4

    move-wide/from16 v3, p8

    move-wide/from16 v5, p6

    invoke-direct/range {v0 .. v9}, Lob/b;-><init>(JJJJI)V

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    invoke-direct {p0, p1, p2, v10}, Lub/j;-><init>(Ldb/i;ILob/g;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;ILob/g;)V
    .locals 2

    .line 1
    const/16 v0, 0x32

    const/16 v1, 0x8

    .line 2
    invoke-direct {p0, p1, v0, v1}, Lsb/a;-><init>(Ldb/i;BB)V

    .line 3
    iput p2, p0, Lub/j;->Ab:I

    .line 4
    iput-object p3, p0, Lub/j;->Bb:Lob/g;

    const/4 p1, 0x6

    .line 5
    iput p1, p0, Lsb/a;->Xa:I

    const/4 p1, 0x0

    .line 6
    iput p1, p0, Lsb/a;->Ya:I

    .line 7
    iput-byte p1, p0, Lsb/a;->Za:B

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
    .locals 3

    .line 1
    iget-object v0, p0, Lub/j;->Bb:Lob/g;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ldb/p;->k([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    invoke-static {v1, v2, p1, v0}, LFb/a;->h(J[BI)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v0, v0, 0x6

    .line 14
    .line 15
    sub-int/2addr v0, p2

    .line 16
    return v0
.end method

.method public m1([BI)I
    .locals 3

    .line 1
    iget v0, p0, Lub/j;->Ab:I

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
    iget-object v1, p0, Lub/j;->Bb:Lob/g;

    .line 10
    .line 11
    invoke-interface {v1}, Lob/g;->e()B

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v1}, Lub/h;->o1(I)J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v0, p2, 0x4

    .line 23
    .line 24
    const-wide/16 v1, 0x0

    .line 25
    .line 26
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 p1, p2, 0x6

    .line 30
    .line 31
    sub-int/2addr p1, p2

    .line 32
    return p1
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
    const-string v2, "Trans2SetFileInformation["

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
    const-string v2, ",fid="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, Lub/j;->Ab:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, "]"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method
