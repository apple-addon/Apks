.class public Lub/g;
.super Lsb/b;
.source "SourceFile"


# instance fields
.field public fb:I

.field public gb:Lob/k;


# direct methods
.method public constructor <init>(Ldb/i;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lsb/b;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lub/g;->fb:I

    .line 5
    .line 6
    const/16 p1, 0x32

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lpb/c;->h0(I)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-virtual {p0, p1}, Lsb/b;->n1(B)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public e1([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lub/g;->r1()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lsb/b;->Y0()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-interface {p3, p1, p2, v0}, Ldb/k;->g([BII)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    add-int/2addr p1, p2

    .line 16
    iput-object p3, p0, Lub/g;->gb:Lob/k;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move p1, p2

    .line 20
    :goto_0
    sub-int/2addr p1, p2

    .line 21
    return p1
.end method

.method public f1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public g1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public o1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public p1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public q1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final r1()Llb/a;
    .locals 2

    .line 1
    iget v0, p0, Lub/g;->fb:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x7

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Lob/e;

    .line 15
    .line 16
    invoke-direct {v0}, Lob/e;-><init>()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    new-instance v0, Lob/f;

    .line 21
    .line 22
    invoke-direct {v0}, Lob/f;-><init>()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    new-instance v0, Lob/m;

    .line 27
    .line 28
    invoke-direct {v0}, Lob/m;-><init>()V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-object v0
.end method

.method public s1()Lob/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lub/g;->gb:Lob/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public t1(Ljava/lang/Class;)Lob/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lob/k;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lub/g;->gb:Lob/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lub/g;->s1()Lob/k;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance p1, Ldb/e;

    .line 19
    .line 20
    const-string v0, "Incompatible file information class"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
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
    const-string v2, "Trans2QueryFSInformationResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lsb/b;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, "]"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public u1()I
    .locals 1

    .line 1
    iget v0, p0, Lub/g;->fb:I

    .line 2
    .line 3
    return v0
.end method
