.class public Lfb/b;
.super Lfb/a;
.source "SourceFile"


# instance fields
.field public final c:Ldb/i;

.field public final d:Ldb/m;

.field public final e:Ldb/z;

.field public final f:LLb/m;

.field public final g:Ldb/r;

.field public final h:Ldb/c;

.field public final i:Ldb/J;

.field public final j:LLb/b;


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lfb/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfb/b;->c:Ldb/i;

    .line 5
    .line 6
    new-instance v0, LLb/c;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LLb/c;-><init>(Ldb/d;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lfb/b;->d:Ldb/m;

    .line 12
    .line 13
    new-instance v0, LLb/D;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LLb/D;-><init>(Ldb/d;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lfb/b;->e:Ldb/z;

    .line 19
    .line 20
    new-instance v0, LLb/m;

    .line 21
    .line 22
    invoke-direct {v0, p0}, LLb/m;-><init>(Ldb/d;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lfb/b;->f:LLb/m;

    .line 26
    .line 27
    new-instance v0, LGb/e;

    .line 28
    .line 29
    invoke-direct {v0, p0}, LGb/e;-><init>(Ldb/d;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lfb/b;->g:Ldb/r;

    .line 33
    .line 34
    new-instance v0, LLb/a;

    .line 35
    .line 36
    invoke-direct {v0, p1}, LLb/a;-><init>(Ldb/i;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lfb/b;->h:Ldb/c;

    .line 40
    .line 41
    new-instance p1, LLb/j0;

    .line 42
    .line 43
    invoke-direct {p1}, LLb/j0;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lfb/b;->i:Ldb/J;

    .line 47
    .line 48
    new-instance p1, LLb/z;

    .line 49
    .line 50
    invoke-direct {p1}, LLb/z;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lfb/b;->j:LLb/b;

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public a()Ldb/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/b;->j:LLb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ldb/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/b;->c:Ldb/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public close()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lfb/a;->close()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lfb/b;->i:Ldb/J;

    .line 6
    .line 7
    invoke-interface {v1}, Ldb/J;->close()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    or-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public f(Ljava/lang/String;I)Ldb/D;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, LLb/W;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, LLb/W;-><init>(Ljava/lang/String;ILdb/d;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-object v0

    .line 7
    :catch_0
    move-exception p2

    .line 8
    new-instance v0, Ldb/e;

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "Invalid URL "

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v0, p1, p2}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public g()Ldb/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/b;->g:Ldb/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public get(Ljava/lang/String;)Ldb/F;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, LLb/P;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-object v0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    new-instance v1, Ldb/e;

    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v3, "Invalid URL "

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v1, p1, v0}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw v1
.end method

.method public i()Ldb/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/b;->d:Ldb/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Ldb/J;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/b;->i:Ldb/J;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ldb/z;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/b;->e:Ldb/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/net/URLStreamHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/b;->f:LLb/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ldb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/b;->h:Ldb/c;

    .line 2
    .line 3
    return-object v0
.end method
