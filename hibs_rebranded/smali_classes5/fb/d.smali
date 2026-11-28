.class public Lfb/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/d;


# instance fields
.field public final a:Ldb/d;

.field public b:LLb/m;


# direct methods
.method public constructor <init>(Ldb/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfb/d;->a:Ldb/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ldb/d;)Ldb/d;
    .locals 0

    .line 1
    return-object p1
.end method

.method public b()Ldb/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->c()Ldb/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lfb/d;->a(Ldb/d;)Ldb/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public close()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->close()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d(Ldb/j;)Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ldb/d;->d(Ldb/j;)Ldb/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lfb/d;->a(Ldb/d;)Ldb/d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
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
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->g()Ldb/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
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

.method public getCredentials()Ldb/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->getCredentials()Ldb/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h(Ljava/lang/String;Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ldb/d;->h(Ljava/lang/String;Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public i()Ldb/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->i()Ldb/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j()Ldb/J;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->j()Ldb/J;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->k()Ldb/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lfb/d;->a(Ldb/d;)Ldb/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public l()Ldb/z;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->l()Ldb/z;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m()Ljava/net/URLStreamHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->b:LLb/m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LLb/m;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LLb/m;-><init>(Ldb/d;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lfb/d;->b:LLb/m;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lfb/d;->b:LLb/m;

    .line 13
    .line 14
    return-object v0
.end method

.method public n()Ldb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->n()Ldb/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/d;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->o()Ldb/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lfb/d;->a(Ldb/d;)Ldb/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
