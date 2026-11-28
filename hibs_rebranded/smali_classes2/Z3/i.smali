.class public LZ3/i;
.super LZ3/k;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final l:LG3/j;

.field public final m:LG3/j;


# direct methods
.method public constructor <init>(LZ3/l;LG3/j;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, LZ3/k;-><init>(LZ3/l;)V

    .line 6
    iput-object p2, p0, LZ3/i;->l:LG3/j;

    .line 7
    iput-object p0, p0, LZ3/i;->m:LG3/j;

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

    move-result v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move/from16 v8, p9

    invoke-direct/range {v0 .. v8}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;ILjava/lang/Object;Ljava/lang/Object;Z)V

    move-object v0, p5

    .line 3
    iput-object v0, v9, LZ3/i;->l:LG3/j;

    if-nez p6, :cond_0

    move-object v0, v9

    goto :goto_0

    :cond_0
    move-object/from16 v0, p6

    .line 4
    :goto_0
    iput-object v0, v9, LZ3/i;->m:LG3/j;

    return-void
.end method

.method public static A0(LG3/j;LG3/j;)LZ3/i;
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    instance-of v0, p0, LZ3/l;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LZ3/i;

    .line 8
    .line 9
    check-cast p0, LZ3/l;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, LZ3/i;-><init>(LZ3/l;LG3/j;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "Cannot upgrade from an instance of "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    const-string p1, "Missing referencedType"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0
.end method

.method public static w0(Ljava/lang/Class;LG3/j;)LZ3/i;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/j;",
            ")",
            "LZ3/i;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v10, LZ3/i;

    .line 2
    .line 3
    invoke-static {}, LZ3/m;->h()LZ3/m;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    const/4 v8, 0x0

    .line 8
    const/4 v9, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    move-object v0, v10

    .line 14
    move-object v1, p0

    .line 15
    move-object v6, p1

    .line 16
    invoke-direct/range {v0 .. v9}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 17
    .line 18
    .line 19
    return-object v10
.end method

.method public static x0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;)LZ3/i;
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
            ")",
            "LZ3/i;"
        }
    .end annotation

    .line 1
    new-instance v10, LZ3/i;

    .line 2
    .line 3
    const/4 v8, 0x0

    .line 4
    const/4 v9, 0x0

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    move-object v0, v10

    .line 8
    move-object v1, p0

    .line 9
    move-object v2, p1

    .line 10
    move-object v3, p2

    .line 11
    move-object v4, p3

    .line 12
    move-object v5, p4

    .line 13
    invoke-direct/range {v0 .. v9}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 14
    .line 15
    .line 16
    return-object v10
.end method


# virtual methods
.method public C0(Ljava/lang/Object;)LZ3/i;
    .locals 11

    .line 1
    iget-object v0, p0, LZ3/i;->l:LG3/j;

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
    new-instance v0, LZ3/i;

    .line 11
    .line 12
    iget-object v2, p0, LG3/j;->a:Ljava/lang/Class;

    .line 13
    .line 14
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 15
    .line 16
    iget-object v4, p0, LZ3/l;->f:LG3/j;

    .line 17
    .line 18
    iget-object v5, p0, LZ3/l;->g:[LG3/j;

    .line 19
    .line 20
    iget-object v1, p0, LZ3/i;->l:LG3/j;

    .line 21
    .line 22
    invoke-virtual {v1, p1}, LG3/j;->i0(Ljava/lang/Object;)LG3/j;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    iget-object v7, p0, LZ3/i;->m:LG3/j;

    .line 27
    .line 28
    iget-object v8, p0, LG3/j;->c:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v9, p0, LG3/j;->d:Ljava/lang/Object;

    .line 31
    .line 32
    iget-boolean v10, p0, LG3/j;->e:Z

    .line 33
    .line 34
    move-object v1, v0

    .line 35
    invoke-direct/range {v1 .. v10}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public D0(Ljava/lang/Object;)LZ3/i;
    .locals 11

    .line 1
    iget-object v0, p0, LZ3/i;->l:LG3/j;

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
    iget-object v0, p0, LZ3/i;->l:LG3/j;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LG3/j;->j0(Ljava/lang/Object;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    new-instance p1, LZ3/i;

    .line 17
    .line 18
    iget-object v2, p0, LG3/j;->a:Ljava/lang/Class;

    .line 19
    .line 20
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 21
    .line 22
    iget-object v4, p0, LZ3/l;->f:LG3/j;

    .line 23
    .line 24
    iget-object v5, p0, LZ3/l;->g:[LG3/j;

    .line 25
    .line 26
    iget-object v7, p0, LZ3/i;->m:LG3/j;

    .line 27
    .line 28
    iget-object v8, p0, LG3/j;->c:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v9, p0, LG3/j;->d:Ljava/lang/Object;

    .line 31
    .line 32
    iget-boolean v10, p0, LG3/j;->e:Z

    .line 33
    .line 34
    move-object v1, p1

    .line 35
    invoke-direct/range {v1 .. v10}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 36
    .line 37
    .line 38
    return-object p1
.end method

.method public E0()LZ3/i;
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
    new-instance v0, LZ3/i;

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
    iget-object v1, p0, LZ3/i;->l:LG3/j;

    .line 17
    .line 18
    invoke-virtual {v1}, LG3/j;->h0()LG3/j;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    iget-object v7, p0, LZ3/i;->m:LG3/j;

    .line 23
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
    invoke-direct/range {v1 .. v10}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public F0(Ljava/lang/Object;)LZ3/i;
    .locals 11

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
    new-instance v0, LZ3/i;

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
    iget-object v6, p0, LZ3/i;->l:LG3/j;

    .line 17
    .line 18
    iget-object v7, p0, LZ3/i;->m:LG3/j;

    .line 19
    .line 20
    iget-object v8, p0, LG3/j;->c:Ljava/lang/Object;

    .line 21
    .line 22
    iget-boolean v10, p0, LG3/j;->e:Z

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v9, p1

    .line 26
    invoke-direct/range {v1 .. v10}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public G()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/i;->l:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public G0(Ljava/lang/Object;)LZ3/i;
    .locals 11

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
    new-instance v0, LZ3/i;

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
    iget-object v6, p0, LZ3/i;->l:LG3/j;

    .line 17
    .line 18
    iget-object v7, p0, LZ3/i;->m:LG3/j;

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
    move-object v8, p1

    .line 26
    invoke-direct/range {v1 .. v10}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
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
    iget-object v0, p0, LZ3/i;->l:LG3/j;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LG3/j;->N(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, ">;"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    return-object p1
.end method

.method public Q()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/i;->l:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public U()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public b0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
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
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    new-instance p2, LZ3/i;

    .line 2
    .line 3
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 4
    .line 5
    iget-object v5, p0, LZ3/i;->l:LG3/j;

    .line 6
    .line 7
    iget-object v6, p0, LZ3/i;->m:LG3/j;

    .line 8
    .line 9
    iget-object v7, p0, LG3/j;->c:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v8, p0, LG3/j;->d:Ljava/lang/Object;

    .line 12
    .line 13
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 14
    .line 15
    move-object v0, p2

    .line 16
    move-object v1, p1

    .line 17
    move-object v3, p3

    .line 18
    move-object v4, p4

    .line 19
    invoke-direct/range {v0 .. v9}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 20
    .line 21
    .line 22
    return-object p2
.end method

.method public bridge synthetic d()LE3/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/i;->G()LG3/j;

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
    iget-object v0, p0, LZ3/i;->l:LG3/j;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LZ3/i;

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
    iget-object v7, p0, LZ3/i;->m:LG3/j;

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
    invoke-direct/range {v1 .. v10}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public bridge synthetic e0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/i;->C0(Ljava/lang/Object;)LZ3/i;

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
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eq v1, v2, :cond_2

    .line 18
    .line 19
    return v0

    .line 20
    :cond_2
    check-cast p1, LZ3/i;

    .line 21
    .line 22
    iget-object v1, p1, LG3/j;->a:Ljava/lang/Class;

    .line 23
    .line 24
    iget-object v2, p0, LG3/j;->a:Ljava/lang/Class;

    .line 25
    .line 26
    if-eq v1, v2, :cond_3

    .line 27
    .line 28
    return v0

    .line 29
    :cond_3
    iget-object v0, p0, LZ3/i;->l:LG3/j;

    .line 30
    .line 31
    iget-object p1, p1, LZ3/i;->l:LG3/j;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, LG3/j;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1
.end method

.method public bridge synthetic f0(Ljava/lang/Object;)LG3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/i;->D0(Ljava/lang/Object;)LZ3/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic h()LE3/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/i;->Q()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic h0()LG3/j;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/i;->E0()LZ3/i;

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
    invoke-virtual {p0, p1}, LZ3/i;->F0(Ljava/lang/Object;)LZ3/i;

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
    invoke-virtual {p0, p1}, LZ3/i;->G0(Ljava/lang/Object;)LZ3/i;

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
    const/16 v1, 0x3c

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LZ3/i;->l:LG3/j;

    .line 21
    .line 22
    invoke-virtual {v1}, LE3/a;->y()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const/16 v1, 0x3e

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0
.end method

.method public bridge synthetic r0(Ljava/lang/Object;)LZ3/k;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/i;->D0(Ljava/lang/Object;)LZ3/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic s0()LZ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ3/i;->E0()LZ3/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x28

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const-string v1, "[reference type, class "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LZ3/i;->m0()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const/16 v1, 0x3c

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LZ3/i;->l:LG3/j;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/16 v1, 0x3e

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const/16 v1, 0x5d

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method

.method public bridge synthetic u0(Ljava/lang/Object;)LZ3/k;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/i;->F0(Ljava/lang/Object;)LZ3/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic v0(Ljava/lang/Object;)LZ3/k;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ3/i;->G0(Ljava/lang/Object;)LZ3/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public w()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public y0()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/i;->m:LG3/j;

    .line 2
    .line 3
    return-object v0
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
    new-instance v10, LZ3/i;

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
    iget-object v5, p0, LZ3/i;->l:LG3/j;

    .line 10
    .line 11
    iget-object v6, p0, LZ3/i;->m:LG3/j;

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
    invoke-direct/range {v0 .. v9}, LZ3/i;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    return-object v10
.end method

.method public z0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/i;->m:LG3/j;

    .line 2
    .line 3
    if-ne v0, p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method
