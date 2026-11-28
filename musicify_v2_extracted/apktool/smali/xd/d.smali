.class public final Lxd/d;
.super Lzd/d;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1dL


# virtual methods
.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/d;->j:Lyd/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, p1, p2, p3, v0}, Lzd/d;->p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->l0(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1, p2, p3}, Lzd/d;->t(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->m()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-virtual {p0, p3}, Lzd/d;->u(Lod/w;)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    throw p0
.end method

.method public final h(LBd/n;)Lod/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LBd/n;",
            ")",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lyd/s;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lyd/s;-><init>(Lzd/d;LBd/n;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final r()Lzd/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lzd/d;->j:Lyd/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lzd/d;->f:Lxd/a;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lyd/b;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lyd/b;-><init>(Lxd/d;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "BeanSerializer for "

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final v(Ljava/lang/Object;)Lzd/d;
    .locals 2

    .line 1
    new-instance v0, Lxd/d;

    .line 2
    .line 3
    iget-object v1, p0, Lzd/d;->j:Lyd/j;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, Lzd/d;-><init>(Lzd/d;Lyd/j;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final w(Ljava/util/Set;)Lzd/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Lzd/d;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxd/d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lzd/d;-><init>(Lzd/d;Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final x(Lyd/j;)Lzd/d;
    .locals 2

    .line 1
    new-instance v0, Lxd/d;

    .line 2
    .line 3
    iget-object v1, p0, Lzd/d;->g:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Lzd/d;-><init>(Lzd/d;Lyd/j;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
