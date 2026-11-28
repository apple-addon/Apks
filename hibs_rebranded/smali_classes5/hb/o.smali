.class public Lhb/o;
.super Lhb/w$d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lhb/o$a;
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "\\\\"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    new-instance v5, Lhb/w$j;

    .line 19
    .line 20
    invoke-direct {v5}, Lhb/w$j;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v8, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    const/4 v6, -0x1

    .line 27
    move-object v2, p0

    .line 28
    invoke-direct/range {v2 .. v8}, Lhb/w$d;-><init>(Ljava/lang/String;ILib/e;III)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    iput p1, p0, Lgb/g;->a:I

    .line 33
    .line 34
    const/4 p1, 0x3

    .line 35
    iput p1, p0, Lgb/g;->b:I

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public d0()[LLb/k;
    .locals 5

    .line 1
    iget-object v0, p0, Lhb/w$d;->j:Lib/e;

    .line 2
    .line 3
    check-cast v0, Lhb/w$j;

    .line 4
    .line 5
    iget v1, v0, Lhb/w$j;->a:I

    .line 6
    .line 7
    new-array v1, v1, [Lhb/o$a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    iget v3, v0, Lhb/w$j;->a:I

    .line 11
    .line 12
    if-ge v2, v3, :cond_0

    .line 13
    .line 14
    new-instance v3, Lhb/o$a;

    .line 15
    .line 16
    iget-object v4, v0, Lhb/w$j;->b:[Lhb/w$g;

    .line 17
    .line 18
    aget-object v4, v4, v2

    .line 19
    .line 20
    invoke-direct {v3, p0, v4}, Lhb/o$a;-><init>(Lhb/o;Lhb/w$g;)V

    .line 21
    .line 22
    .line 23
    aput-object v3, v1, v2

    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-object v1
.end method
