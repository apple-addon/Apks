.class public final LZ3/g;
.super LZ3/f;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>(LZ3/l;LG3/j;LG3/j;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, LZ3/f;-><init>(LZ3/l;LG3/j;LG3/j;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V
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
            "LG3/j;",
            "LG3/j;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct/range {p0 .. p9}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    return-void
.end method

.method public static A0(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/g;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/j;",
            "LG3/j;",
            ")",
            "LZ3/g;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Class;->getTypeParameters()[Ljava/lang/reflect/TypeVariable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    array-length v0, v0

    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-static {p0, p1, p2}, LZ3/m;->c(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/m;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    move-object v3, v0

    .line 17
    goto :goto_2

    .line 18
    :cond_1
    :goto_1
    invoke-static {}, LZ3/m;->h()LZ3/m;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :goto_2
    new-instance v0, LZ3/g;

    .line 24
    .line 25
    invoke-static {p0}, LZ3/l;->k0(Ljava/lang/Class;)LG3/j;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const/4 v9, 0x0

    .line 30
    const/4 v10, 0x0

    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    move-object v1, v0

    .line 34
    move-object v2, p0

    .line 35
    move-object v6, p1

    .line 36
    move-object v7, p2

    .line 37
    invoke-direct/range {v1 .. v10}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public static C0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;)LZ3/g;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            "LG3/j;",
            "LG3/j;",
            ")",
            "LZ3/g;"
        }
    .end annotation

    .line 1
    new-instance v10, LZ3/g;

    .line 2
    .line 3
    const/4 v8, 0x0

    .line 4
    const/4 v9, 0x0

    .line 5
    const/4 v7, 0x0

    .line 6
    move-object v0, v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 13
    .line 14
    invoke-direct/range {v0 .. v9}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 15
    .line 16
    .line 17
    return-object v10
.end method


# virtual methods
.method public D0(Ljava/lang/Object;)LZ3/g;
    .locals 11

    .line 1
    new-instance v10, LZ3/g;

    .line 2
    .line 3
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 4
    .line 5
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 6
    .line 7
    iget-object v3, p0, LZ3/l;->f:LG3/j;

    .line 8
    .line 9
    iget-object v4, p0, LZ3/l;->g:[LG3/j;

    .line 10
    .line 11
    iget-object v5, p0, LZ3/f;->l:LG3/j;

    .line 12
    .line 13
    iget-object v0, p0, LZ3/f;->m:LG3/j;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, LG3/j;->i0(Ljava/lang/Object;)LG3/j;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    iget-object v7, p0, LG3/j;->c:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v8, p0, LG3/j;->d:Ljava/lang/Object;

    .line 22
    .line 23
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 24
    .line 25
    move-object v0, v10

    .line 26
    invoke-direct/range {v0 .. v9}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v10
.end method

.method public E0(Ljava/lang/Object;)LZ3/g;
    .locals 11

    .line 1
    new-instance v10, LZ3/g;

    .line 2
    .line 3
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 4
    .line 5
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 6
    .line 7
    iget-object v3, p0, LZ3/l;->f:LG3/j;

    .line 8
    .line 9
    iget-object v4, p0, LZ3/l;->g:[LG3/j;

    .line 10
    .line 11
    iget-object v5, p0, LZ3/f;->l:LG3/j;

    .line 12
    .line 13
    iget-object v0, p0, LZ3/f;->m:LG3/j;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, LG3/j;->j0(Ljava/lang/Object;)LG3/j;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    iget-object v7, p0, LG3/j;->c:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v8, p0, LG3/j;->d:Ljava/lang/Object;

    .line 22
    .line 23
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 24
    .line 25
    move-object v0, v10

    .line 26
    invoke-direct/range {v0 .. v9}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v10
.end method

.method public F0(LG3/j;)LZ3/g;
    .locals 11

    .line 1
    iget-object v0, p0, LZ3/f;->l:LG3/j;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LZ3/g;

    .line 7
    .line 8
    iget-object v2, p0, LG3/j;->a:Ljava/lang/Class;

    .line 9
    .line 10
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 11
    .line 12
    iget-object v4, p0, LZ3/l;->f:LG3/j;

    .line 13
    .line 14
    iget-object v5, p0, LZ3/l;->g:[LG3/j;

    .line 15
    .line 16
    iget-object v7, p0, LZ3/f;->m:LG3/j;

    .line 17
    .line 18
    iget-object v8, p0, LG3/j;->c:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v9, p0, LG3/j;->d:Ljava/lang/Object;

    .line 21
    .line 22
    iget-boolean v10, p0, LG3/j;->e:Z

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v6, p1

    .line 26
    invoke-direct/range {v1 .. v10}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public G0(Ljava/lang/Object;)LZ3/g;
    .locals 11

    .line 1
    new-instance v10, LZ3/g;

    .line 2
    .line 3
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 4
    .line 5
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 6
    .line 7
    iget-object v3, p0, LZ3/l;->f:LG3/j;

    .line 8
    .line 9
    iget-object v4, p0, LZ3/l;->g:[LG3/j;

    .line 10
    .line 11
    iget-object v0, p0, LZ3/f;->l:LG3/j;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LG3/j;->i0(Ljava/lang/Object;)LG3/j;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    iget-object v6, p0, LZ3/f;->m:LG3/j;

    .line 18
    .line 19
    iget-object v7, p0, LG3/j;->c:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v8, p0, LG3/j;->d:Ljava/lang/Object;

    .line 22
    .line 23
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 24
    .line 25
    move-object v0, v10

    .line 26
    invoke-direct/range {v0 .. v9}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v10
.end method

.method public H0(Ljava/lang/Object;)LZ3/g;
    .locals 11

    .line 1
    new-instance v10, LZ3/g;

    .line 2
    .line 3
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 4
    .line 5
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 6
    .line 7
    iget-object v3, p0, LZ3/l;->f:LG3/j;

    .line 8
    .line 9
    iget-object v4, p0, LZ3/l;->g:[LG3/j;

    .line 10
    .line 11
    iget-object v0, p0, LZ3/f;->l:LG3/j;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LG3/j;->j0(Ljava/lang/Object;)LG3/j;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    iget-object v6, p0, LZ3/f;->m:LG3/j;

    .line 18
    .line 19
    iget-object v7, p0, LG3/j;->c:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v8, p0, LG3/j;->d:Ljava/lang/Object;

    .line 22
    .line 23
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 24
    .line 25
    move-object v0, v10

    .line 26
    invoke-direct/range {v0 .. v9}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v10
.end method

.method public I0()LZ3/g;
    .locals 11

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
    new-instance v0, LZ3/g;

    .line 7
    .line 8
    iget-object v2, p0, LG3/j;->a:Ljava/lang/Class;

    .line 9
    .line 10
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 11
    .line 12
    iget-object v4, p0, LZ3/l;->f:LG3/j;

    .line 13
    .line 14
    iget-object v5, p0, LZ3/l;->g:[LG3/j;

    .line 15
    .line 16
    iget-object v1, p0, LZ3/f;->l:LG3/j;

    .line 17
    .line 18
    invoke-virtual {v1}, LG3/j;->h0()LG3/j;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    iget-object v1, p0, LZ3/f;->m:LG3/j;

    .line 23
    .line 24
    invoke-virtual {v1}, LG3/j;->h0()LG3/j;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    iget-object v8, p0, LG3/j;->c:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v9, p0, LG3/j;->d:Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v10, 0x1

    .line 33
    move-object v1, v0

    .line 34
    invoke-direct/range {v1 .. v10}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public J0(Ljava/lang/Object;)LZ3/g;
    .locals 11

    .line 1
    new-instance v10, LZ3/g;

    .line 2
    .line 3
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 4
    .line 5
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 6
    .line 7
    iget-object v3, p0, LZ3/l;->f:LG3/j;

    .line 8
    .line 9
    iget-object v4, p0, LZ3/l;->g:[LG3/j;

    .line 10
    .line 11
    iget-object v5, p0, LZ3/f;->l:LG3/j;

    .line 12
    .line 13
    iget-object v6, p0, LZ3/f;->m:LG3/j;

    .line 14
    .line 15
    iget-object v7, p0, LG3/j;->c:Ljava/lang/Object;

    .line 16
    .line 17
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 18
    .line 19
    move-object v0, v10

    .line 20
    move-object v8, p1

    .line 21
    invoke-direct/range {v0 .. v9}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    return-object v10
.end method

.method public K0(Ljava/lang/Object;)LZ3/g;
    .locals 11

    .line 1
    new-instance v10, LZ3/g;

    .line 2
    .line 3
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 4
    .line 5
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 6
    .line 7
    iget-object v3, p0, LZ3/l;->f:LG3/j;

    .line 8
    .line 9
    iget-object v4, p0, LZ3/l;->g:[LG3/j;

    .line 10
    .line 11
    iget-object v5, p0, LZ3/f;->l:LG3/j;

    .line 12
    .line 13
    iget-object v6, p0, LZ3/f;->m:LG3/j;

    .line 14
    .line 15
    iget-object v8, p0, LG3/j;->d:Ljava/lang/Object;

    .line 16
    .line 17
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 18
    .line 19
    move-object v0, v10

    .line 20
    move-object v7, p1

    .line 21
    invoke-direct/range {v0 .. v9}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    return-object v10
.end method

.method public b0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
    .locals 11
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
    new-instance v10, LZ3/g;

    .line 2
    .line 3
    iget-object v5, p0, LZ3/f;->l:LG3/j;

    .line 4
    .line 5
    iget-object v6, p0, LZ3/f;->m:LG3/j;

    .line 6
    .line 7
    iget-object v7, p0, LG3/j;->c:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v8, p0, LG3/j;->d:Ljava/lang/Object;

    .line 10
    .line 11
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 12
    .line 13
    move-object v0, v10

    .line 14
    move-object v1, p1

    .line 15
    move-object v2, p2

    .line 16
    move-object v3, p3

    .line 17
    move-object v4, p4

    .line 18
    invoke-direct/range {v0 .. v9}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 19
    .line 20
    .line 21
    return-object v10
.end method

.method public d0(LG3/j;)LG3/j;
    .locals 11

    .line 1
    iget-object v0, p0, LZ3/f;->m:LG3/j;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LZ3/g;

    .line 7
    .line 8
    iget-object v2, p0, LG3/j;->a:Ljava/lang/Class;

    .line 9
    .line 10
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 11
    .line 12
    iget-object v4, p0, LZ3/l;->f:LG3/j;

    .line 13
    .line 14
    iget-object v5, p0, LZ3/l;->g:[LG3/j;

    .line 15
    .line 16
    iget-object v6, p0, LZ3/f;->l:LG3/j;

    .line 17
    .line 18
    iget-object v8, p0, LG3/j;->c:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v9, p0, LG3/j;->d:Ljava/lang/Object;

    .line 21
    .line 22
    iget-boolean v10, p0, LG3/j;->e:Z

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v7, p1

    .line 26
    invoke-direct/range {v1 .. v10}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public bridge synthetic e0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->D0(Ljava/lang/Object;)LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic f0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->E0(Ljava/lang/Object;)LZ3/g;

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
    invoke-virtual {p0}, LZ3/g;->I0()LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic i0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->J0(Ljava/lang/Object;)LZ3/g;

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
    invoke-virtual {p0, p1}, LZ3/g;->K0(Ljava/lang/Object;)LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic r0(Ljava/lang/Object;)LZ3/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->D0(Ljava/lang/Object;)LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic s0(Ljava/lang/Object;)LZ3/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->E0(Ljava/lang/Object;)LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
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
    const-string v1, "[map type; class "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, ", "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LZ3/f;->l:LG3/j;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, " -> "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LZ3/f;->m:LG3/j;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, "]"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method

.method public bridge synthetic u0(LG3/j;)LZ3/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->F0(LG3/j;)LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic v0(Ljava/lang/Object;)LZ3/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->G0(Ljava/lang/Object;)LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic w0(Ljava/lang/Object;)LZ3/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->H0(Ljava/lang/Object;)LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic x0()LZ3/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/g;->I0()LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic y0(Ljava/lang/Object;)LZ3/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->J0(Ljava/lang/Object;)LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z(Ljava/lang/Class;)LG3/j;
    .locals 11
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
    new-instance v10, LZ3/g;

    .line 2
    .line 3
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 4
    .line 5
    iget-object v3, p0, LZ3/l;->f:LG3/j;

    .line 6
    .line 7
    iget-object v4, p0, LZ3/l;->g:[LG3/j;

    .line 8
    .line 9
    iget-object v5, p0, LZ3/f;->l:LG3/j;

    .line 10
    .line 11
    iget-object v6, p0, LZ3/f;->m:LG3/j;

    .line 12
    .line 13
    iget-object v7, p0, LG3/j;->c:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v8, p0, LG3/j;->d:Ljava/lang/Object;

    .line 16
    .line 17
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 18
    .line 19
    move-object v0, v10

    .line 20
    move-object v1, p1

    .line 21
    invoke-direct/range {v0 .. v9}, LZ3/g;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    return-object v10
.end method

.method public bridge synthetic z0(Ljava/lang/Object;)LZ3/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/g;->K0(Ljava/lang/Object;)LZ3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
