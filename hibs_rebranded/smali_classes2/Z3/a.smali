.class public final LZ3/a;
.super LZ3/l;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final l:LG3/j;

.field public final m:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V
    .locals 9

    .line 1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-virtual {p1}, LG3/j;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v5

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-object v2, p2

    .line 13
    move-object v6, p4

    .line 14
    move-object v7, p5

    .line 15
    move v8, p6

    .line 16
    invoke-direct/range {v0 .. v8}, LZ3/l;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LZ3/a;->l:LG3/j;

    .line 20
    .line 21
    iput-object p3, p0, LZ3/a;->m:Ljava/lang/Object;

    .line 22
    .line 23
    return-void
.end method

.method public static o0(LG3/j;LZ3/m;)LZ3/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0, v0}, LZ3/a;->q0(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;)LZ3/a;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static q0(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;)LZ3/a;
    .locals 9

    .line 1
    invoke-virtual {p0}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    new-instance v0, LZ3/a;

    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    move-object v2, v0

    .line 14
    move-object v3, p0

    .line 15
    move-object v4, p1

    .line 16
    move-object v6, p2

    .line 17
    move-object v7, p3

    .line 18
    invoke-direct/range {v2 .. v8}, LZ3/a;-><init>(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method


# virtual methods
.method public G()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public H()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/j;->S()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public I()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/j;->T()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public L(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 1

    .line 1
    const/16 v0, 0x5b

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LG3/j;->L(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public N(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 1

    .line 1
    const/16 v0, 0x5b

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LG3/j;->N(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public V()Z
    .locals 1

    .line 1
    invoke-super {p0}, LG3/j;->V()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 8
    .line 9
    invoke-virtual {v0}, LG3/j;->V()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    :goto_1
    return v0
.end method

.method public b0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public bridge synthetic d()LE3/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/a;->G()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d0(LG3/j;)LG3/j;
    .locals 9

    .line 1
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    new-instance v0, LZ3/a;

    .line 11
    .line 12
    iget-object v4, p0, LZ3/l;->h:LZ3/m;

    .line 13
    .line 14
    iget-object v6, p0, LG3/j;->c:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v7, p0, LG3/j;->d:Ljava/lang/Object;

    .line 17
    .line 18
    iget-boolean v8, p0, LG3/j;->e:Z

    .line 19
    .line 20
    move-object v2, v0

    .line 21
    move-object v3, p1

    .line 22
    invoke-direct/range {v2 .. v8}, LZ3/a;-><init>(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public bridge synthetic e0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/a;->r0(Ljava/lang/Object;)LZ3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v0

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-class v2, LZ3/a;

    .line 14
    .line 15
    if-eq v1, v2, :cond_2

    .line 16
    .line 17
    return v0

    .line 18
    :cond_2
    check-cast p1, LZ3/a;

    .line 19
    .line 20
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 21
    .line 22
    iget-object p1, p1, LZ3/a;->l:LG3/j;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, LG3/j;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public bridge synthetic f0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/a;->s0(Ljava/lang/Object;)LZ3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic h0()LG3/j;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/a;->u0()LZ3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public i()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/j;->i()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic i0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/a;->v0(Ljava/lang/Object;)LZ3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic j0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/a;->w0(Ljava/lang/Object;)LZ3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public m()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final n0()LG3/j;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Cannot narrow or widen array types"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public p()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public q()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public r0(Ljava/lang/Object;)LZ3/a;
    .locals 8

    .line 1
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/j;->S()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, LZ3/a;

    .line 11
    .line 12
    iget-object v1, p0, LZ3/a;->l:LG3/j;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, LG3/j;->i0(Ljava/lang/Object;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 19
    .line 20
    iget-object v4, p0, LZ3/a;->m:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v5, p0, LG3/j;->c:Ljava/lang/Object;

    .line 23
    .line 24
    iget-object v6, p0, LG3/j;->d:Ljava/lang/Object;

    .line 25
    .line 26
    iget-boolean v7, p0, LG3/j;->e:Z

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    invoke-direct/range {v1 .. v7}, LZ3/a;-><init>(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public s0(Ljava/lang/Object;)LZ3/a;
    .locals 8

    .line 1
    iget-object v0, p0, LZ3/a;->l:LG3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/j;->T()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, LZ3/a;

    .line 11
    .line 12
    iget-object v1, p0, LZ3/a;->l:LG3/j;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, LG3/j;->j0(Ljava/lang/Object;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 19
    .line 20
    iget-object v4, p0, LZ3/a;->m:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v5, p0, LG3/j;->c:Ljava/lang/Object;

    .line 23
    .line 24
    iget-object v6, p0, LG3/j;->d:Ljava/lang/Object;

    .line 25
    .line 26
    iget-boolean v7, p0, LG3/j;->e:Z

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    invoke-direct/range {v1 .. v7}, LZ3/a;-><init>(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[array type, component type: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LZ3/a;->l:LG3/j;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "]"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public u0()LZ3/a;
    .locals 8

    .line 1
    iget-boolean v0, p0, LG3/j;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LZ3/a;

    .line 7
    .line 8
    iget-object v1, p0, LZ3/a;->l:LG3/j;

    .line 9
    .line 10
    invoke-virtual {v1}, LG3/j;->h0()LG3/j;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 15
    .line 16
    iget-object v4, p0, LZ3/a;->m:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v5, p0, LG3/j;->c:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v6, p0, LG3/j;->d:Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v7, 0x1

    .line 23
    move-object v1, v0

    .line 24
    invoke-direct/range {v1 .. v7}, LZ3/a;-><init>(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public v0(Ljava/lang/Object;)LZ3/a;
    .locals 8

    .line 1
    iget-object v0, p0, LG3/j;->d:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LZ3/a;

    .line 7
    .line 8
    iget-object v2, p0, LZ3/a;->l:LG3/j;

    .line 9
    .line 10
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 11
    .line 12
    iget-object v4, p0, LZ3/a;->m:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v5, p0, LG3/j;->c:Ljava/lang/Object;

    .line 15
    .line 16
    iget-boolean v7, p0, LG3/j;->e:Z

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    move-object v6, p1

    .line 20
    invoke-direct/range {v1 .. v7}, LZ3/a;-><init>(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public w0(Ljava/lang/Object;)LZ3/a;
    .locals 8

    .line 1
    iget-object v0, p0, LG3/j;->c:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LZ3/a;

    .line 7
    .line 8
    iget-object v2, p0, LZ3/a;->l:LG3/j;

    .line 9
    .line 10
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 11
    .line 12
    iget-object v4, p0, LZ3/a;->m:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v6, p0, LG3/j;->d:Ljava/lang/Object;

    .line 15
    .line 16
    iget-boolean v7, p0, LG3/j;->e:Z

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    move-object v5, p1

    .line 20
    invoke-direct/range {v1 .. v7}, LZ3/a;-><init>(LG3/j;LZ3/m;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public z(Ljava/lang/Class;)LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LZ3/a;->n0()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
