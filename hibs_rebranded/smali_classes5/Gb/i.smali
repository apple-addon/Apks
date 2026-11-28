.class public LGb/i;
.super LGb/f;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ldb/i;LGb/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LGb/f;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LGb/f;->q:LGb/b;

    .line 5
    .line 6
    const/16 p1, 0x21

    .line 7
    .line 8
    iput p1, p0, LGb/f;->s:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, LGb/f;->n:Z

    .line 12
    .line 13
    iput-boolean p1, p0, LGb/f;->p:Z

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public g([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public j([BI)I
    .locals 3

    .line 1
    iget-object v0, p0, LGb/f;->q:LGb/b;

    .line 2
    .line 3
    iget v1, v0, LGb/b;->c:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iput v2, v0, LGb/b;->c:I

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, LGb/f;->n([BI)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object p2, p0, LGb/f;->q:LGb/b;

    .line 13
    .line 14
    iput v1, p2, LGb/b;->c:I

    .line 15
    .line 16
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
    const-string v2, "NodeStatusRequest["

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
