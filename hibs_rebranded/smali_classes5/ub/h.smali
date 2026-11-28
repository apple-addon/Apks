.class public Lub/h;
.super Lsb/a;
.source "SourceFile"


# instance fields
.field public final Ab:I


# direct methods
.method public constructor <init>(Ldb/i;Ljava/lang/String;I)V
    .locals 2

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {p0, p1, v0, v1}, Lsb/a;-><init>(Ldb/i;BB)V

    .line 5
    .line 6
    .line 7
    iput-object p2, p0, Lpb/c;->t:Ljava/lang/String;

    .line 8
    .line 9
    iput p3, p0, Lub/h;->Ab:I

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput p1, p0, Lsb/a;->Wa:I

    .line 13
    .line 14
    const/4 p2, 0x2

    .line 15
    iput p2, p0, Lsb/a;->Xa:I

    .line 16
    .line 17
    const/16 p2, 0x28

    .line 18
    .line 19
    iput p2, p0, Lsb/a;->Ya:I

    .line 20
    .line 21
    iput-byte p1, p0, Lsb/a;->Za:B

    .line 22
    .line 23
    return-void
.end method

.method public static o1(I)J
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eq p0, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x14

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    const-wide/16 v0, 0x104

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v2, "Unsupported information level "

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0

    .line 37
    :cond_1
    const-wide/16 v0, 0x102

    .line 38
    .line 39
    return-wide v0

    .line 40
    :cond_2
    const-wide/16 v0, 0x101

    .line 41
    .line 42
    return-wide v0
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
    .locals 3

    .line 1
    iget v0, p0, Lub/h;->Ab:I

    .line 2
    .line 3
    invoke-static {v0}, Lub/h;->o1(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 8
    .line 9
    .line 10
    add-int/lit8 v0, p2, 0x2

    .line 11
    .line 12
    add-int/lit8 v1, p2, 0x3

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-byte v2, p1, v0

    .line 16
    .line 17
    add-int/lit8 v0, p2, 0x4

    .line 18
    .line 19
    aput-byte v2, p1, v1

    .line 20
    .line 21
    add-int/lit8 v1, p2, 0x5

    .line 22
    .line 23
    aput-byte v2, p1, v0

    .line 24
    .line 25
    add-int/lit8 v0, p2, 0x6

    .line 26
    .line 27
    aput-byte v2, p1, v1

    .line 28
    .line 29
    iget-object v1, p0, Lpb/c;->t:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p0, v1, p1, v0}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    add-int/2addr v0, p1

    .line 36
    sub-int/2addr v0, p2

    .line 37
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
    const-string v2, "Trans2QueryPathInformation["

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
    const-string v2, ",informationLevel=0x"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, Lub/h;->Ab:I

    .line 26
    .line 27
    const/4 v3, 0x3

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
    const-string v2, ",filename="

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Lpb/c;->t:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, "]"

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object v0
.end method
