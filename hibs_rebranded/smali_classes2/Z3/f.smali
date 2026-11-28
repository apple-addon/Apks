.class public LZ3/f;
.super LZ3/l;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final l:LG3/j;

.field public final m:LG3/j;


# direct methods
.method public constructor <init>(LZ3/l;LG3/j;LG3/j;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1}, LZ3/l;-><init>(LZ3/l;)V

    .line 8
    iput-object p2, p0, LZ3/f;->l:LG3/j;

    .line 9
    iput-object p3, p0, LZ3/f;->m:LG3/j;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V
    .locals 10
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
    move-object v9, p0

    .line 2
    invoke-virtual {p5}, LG3/j;->hashCode()I

    move-result v0

    .line 3
    invoke-virtual/range {p6 .. p6}, LG3/j;->hashCode()I

    move-result v1

    xor-int v5, v0, v1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move/from16 v8, p9

    .line 4
    invoke-direct/range {v0 .. v8}, LZ3/l;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;ILjava/lang/Object;Ljava/lang/Object;Z)V

    move-object v0, p5

    .line 5
    iput-object v0, v9, LZ3/f;->l:LG3/j;

    move-object/from16 v0, p6

    .line 6
    iput-object v0, v9, LZ3/f;->m:LG3/j;

    return-void
.end method

.method public static n0(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/f;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/j;",
            "LG3/j;",
            ")",
            "LZ3/f;"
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
    new-instance v0, LZ3/f;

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
    invoke-direct/range {v1 .. v10}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public static q0(LG3/j;LG3/j;LG3/j;)LZ3/f;
    .locals 1

    .line 1
    instance-of v0, p0, LZ3/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LZ3/f;

    .line 6
    .line 7
    check-cast p0, LZ3/l;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p2}, LZ3/f;-><init>(LZ3/l;LG3/j;LG3/j;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    new-instance p2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v0, "Cannot upgrade from an instance of "

    .line 21
    .line 22
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1
.end method


# virtual methods
.method public G()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/f;->m:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public H()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/f;->m:LG3/j;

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
    iget-object v0, p0, LZ3/f;->m:LG3/j;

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
    .locals 2

    .line 1
    iget-object v0, p0, LG3/j;->a:Ljava/lang/Class;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, p1, v1}, LZ3/l;->l0(Ljava/lang/Class;Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public N(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/j;->a:Ljava/lang/Class;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p1, v1}, LZ3/l;->l0(Ljava/lang/Class;Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    .line 7
    const/16 v0, 0x3c

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LZ3/f;->l:LG3/j;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LG3/j;->N(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LZ3/f;->m:LG3/j;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, LG3/j;->N(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v0, ">;"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method public P()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/f;->l:LG3/j;

    .line 2
    .line 3
    return-object v0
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
    iget-object v0, p0, LZ3/f;->m:LG3/j;

    .line 8
    .line 9
    invoke-virtual {v0}, LG3/j;->V()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, LZ3/f;->l:LG3/j;

    .line 16
    .line 17
    invoke-virtual {v0}, LG3/j;->V()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 27
    :goto_1
    return v0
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
    new-instance v10, LZ3/f;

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
    invoke-direct/range {v0 .. v9}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 19
    .line 20
    .line 21
    return-object v10
.end method

.method public bridge synthetic d()LE3/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/f;->G()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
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
    new-instance v0, LZ3/f;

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
    invoke-direct/range {v1 .. v10}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public bridge synthetic e()LE3/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/f;->P()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic e0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/f;->r0(Ljava/lang/Object;)LZ3/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-eq v2, v3, :cond_2

    .line 18
    .line 19
    return v1

    .line 20
    :cond_2
    check-cast p1, LZ3/f;

    .line 21
    .line 22
    iget-object v2, p0, LG3/j;->a:Ljava/lang/Class;

    .line 23
    .line 24
    iget-object v3, p1, LG3/j;->a:Ljava/lang/Class;

    .line 25
    .line 26
    if-ne v2, v3, :cond_3

    .line 27
    .line 28
    iget-object v2, p0, LZ3/f;->l:LG3/j;

    .line 29
    .line 30
    iget-object v3, p1, LZ3/f;->l:LG3/j;

    .line 31
    .line 32
    invoke-virtual {v2, v3}, LG3/j;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    iget-object v2, p0, LZ3/f;->m:LG3/j;

    .line 39
    .line 40
    iget-object p1, p1, LZ3/f;->m:LG3/j;

    .line 41
    .line 42
    invoke-virtual {v2, p1}, LG3/j;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    const/4 v0, 0x0

    .line 50
    :goto_0
    return v0
.end method

.method public bridge synthetic f0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/f;->s0(Ljava/lang/Object;)LZ3/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public g0(LG3/j;)LG3/j;
    .locals 3

    .line 1
    invoke-super {p0, p1}, LG3/j;->g0(LG3/j;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LG3/j;->P()LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    instance-of v2, v0, LZ3/f;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v2, p0, LZ3/f;->l:LG3/j;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, LG3/j;->g0(LG3/j;)LG3/j;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, LZ3/f;->l:LG3/j;

    .line 22
    .line 23
    if-eq v1, v2, :cond_0

    .line 24
    .line 25
    check-cast v0, LZ3/f;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, LZ3/f;->u0(LG3/j;)LZ3/f;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_0
    invoke-virtual {p1}, LG3/j;->G()LG3/j;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    iget-object v1, p0, LZ3/f;->m:LG3/j;

    .line 38
    .line 39
    invoke-virtual {v1, p1}, LG3/j;->g0(LG3/j;)LG3/j;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget-object v1, p0, LZ3/f;->m:LG3/j;

    .line 44
    .line 45
    if-eq p1, v1, :cond_1

    .line 46
    .line 47
    invoke-virtual {v0, p1}, LG3/j;->d0(LG3/j;)LG3/j;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :cond_1
    return-object v0
.end method

.method public bridge synthetic h0()LG3/j;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/f;->x0()LZ3/f;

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
    invoke-virtual {p0, p1}, LZ3/f;->y0(Ljava/lang/Object;)LZ3/f;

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
    invoke-virtual {p0, p1}, LZ3/f;->z0(Ljava/lang/Object;)LZ3/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m0()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LZ3/f;->l:LG3/j;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x3c

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LZ3/f;->l:LG3/j;

    .line 25
    .line 26
    invoke-virtual {v1}, LE3/a;->y()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const/16 v1, 0x2c

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, LZ3/f;->m:LG3/j;

    .line 39
    .line 40
    invoke-virtual {v1}, LE3/a;->y()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const/16 v1, 0x3e

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method

.method public o0()Z
    .locals 2

    .line 1
    const-class v0, Ljava/util/Map;

    .line 2
    .line 3
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public q()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public r0(Ljava/lang/Object;)LZ3/f;
    .locals 11

    .line 1
    new-instance v10, LZ3/f;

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
    invoke-direct/range {v0 .. v9}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v10
.end method

.method public s0(Ljava/lang/Object;)LZ3/f;
    .locals 11

    .line 1
    new-instance v10, LZ3/f;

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
    invoke-direct/range {v0 .. v9}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v10
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, LG3/j;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LZ3/f;->l:LG3/j;

    .line 8
    .line 9
    iget-object v2, p0, LZ3/f;->m:LG3/j;

    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    new-array v3, v3, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    aput-object v0, v3, v4

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    aput-object v1, v3, v0

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    aput-object v2, v3, v0

    .line 22
    .line 23
    const-string v0, "[map-like type; class %s, %s -> %s]"

    .line 24
    .line 25
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public u()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public u0(LG3/j;)LZ3/f;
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
    new-instance v0, LZ3/f;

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
    invoke-direct/range {v1 .. v10}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public v0(Ljava/lang/Object;)LZ3/f;
    .locals 11

    .line 1
    new-instance v10, LZ3/f;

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
    invoke-direct/range {v0 .. v9}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v10
.end method

.method public w0(Ljava/lang/Object;)LZ3/f;
    .locals 11

    .line 1
    new-instance v10, LZ3/f;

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
    invoke-direct/range {v0 .. v9}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v10
.end method

.method public x0()LZ3/f;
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
    new-instance v0, LZ3/f;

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
    iget-object v1, p0, LZ3/f;->m:LG3/j;

    .line 19
    .line 20
    invoke-virtual {v1}, LG3/j;->h0()LG3/j;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    iget-object v8, p0, LG3/j;->c:Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v9, p0, LG3/j;->d:Ljava/lang/Object;

    .line 27
    .line 28
    const/4 v10, 0x1

    .line 29
    move-object v1, v0

    .line 30
    invoke-direct/range {v1 .. v10}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public y0(Ljava/lang/Object;)LZ3/f;
    .locals 11

    .line 1
    new-instance v10, LZ3/f;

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
    invoke-direct/range {v0 .. v9}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    return-object v10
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
    new-instance v10, LZ3/f;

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
    invoke-direct/range {v0 .. v9}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    return-object v10
.end method

.method public z0(Ljava/lang/Object;)LZ3/f;
    .locals 11

    .line 1
    new-instance v10, LZ3/f;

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
    invoke-direct/range {v0 .. v9}, LZ3/f;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    return-object v10
.end method
