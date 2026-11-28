.class public LGb/d;
.super LGb/f;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LGb/f;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LGb/b;

    .line 5
    .line 6
    invoke-direct {v0, p1}, LGb/b;-><init>(Ldb/i;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LGb/f;->r:LGb/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a([BI)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LGb/f;->h([BI)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public g([BI)I
    .locals 5

    .line 1
    iget v0, p0, LGb/f;->e:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_3

    .line 5
    .line 6
    iget v0, p0, LGb/f;->d:I

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    aget-byte v0, p1, p2

    .line 12
    .line 13
    and-int/lit16 v2, v0, 0x80

    .line 14
    .line 15
    const/16 v3, 0x80

    .line 16
    .line 17
    if-ne v2, v3, :cond_1

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    :cond_1
    and-int/lit8 v0, v0, 0x60

    .line 21
    .line 22
    shr-int/lit8 v0, v0, 0x5

    .line 23
    .line 24
    add-int/lit8 p2, p2, 0x2

    .line 25
    .line 26
    invoke-static {p1, p2}, LGb/f;->d([BI)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    iget-object p2, p0, LGb/f;->b:[LGb/g;

    .line 33
    .line 34
    iget v2, p0, LGb/f;->a:I

    .line 35
    .line 36
    new-instance v3, LGb/g;

    .line 37
    .line 38
    iget-object v4, p0, LGb/f;->r:LGb/b;

    .line 39
    .line 40
    invoke-direct {v3, v4, p1, v1, v0}, LGb/g;-><init>(LGb/b;IZI)V

    .line 41
    .line 42
    .line 43
    aput-object v3, p2, v2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iget-object p1, p0, LGb/f;->b:[LGb/g;

    .line 47
    .line 48
    iget p2, p0, LGb/f;->a:I

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    aput-object v0, p1, p2

    .line 52
    .line 53
    :goto_0
    const/4 p1, 0x6

    .line 54
    return p1

    .line 55
    :cond_3
    :goto_1
    return v1
.end method

.method public j([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public o([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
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
    const-string v2, "NameQueryResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, LGb/f;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",addrEntry="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, LGb/f;->b:[LGb/g;

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-static {v2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-string v2, ""

    .line 35
    .line 36
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v2, "]"

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-object v0
.end method
