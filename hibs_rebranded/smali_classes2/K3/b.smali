.class public LK3/b;
.super LJ3/d;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final y:LJ3/d;

.field public final z:[LJ3/v;


# direct methods
.method public constructor <init>(LJ3/d;[LJ3/v;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJ3/d;-><init>(LJ3/d;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/b;->y:LJ3/d;

    .line 5
    .line 6
    iput-object p2, p0, LK3/b;->z:[LJ3/v;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public A0()LJ3/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public I0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LK3/b;->j1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->y3()Z

    move-result v2

    if-nez v2, :cond_0

    .line 3
    invoke-virtual {p0, p1, p2}, LK3/b;->j1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    iget-boolean v2, p0, LJ3/d;->l:Z

    if-nez v2, :cond_1

    .line 5
    invoke-virtual {p0, p1, p2}, LK3/b;->k1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 6
    :cond_1
    iget-object v2, p0, LJ3/d;->g:LJ3/y;

    invoke-virtual {v2, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    move-result-object v2

    .line 7
    invoke-virtual {p1, v2}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 8
    iget-object v3, p0, LK3/b;->z:[LJ3/v;

    .line 9
    array-length v4, v3

    const/4 v5, 0x0

    .line 10
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    move-result-object v6

    sget-object v7, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    if-ne v6, v7, :cond_2

    return-object v2

    :cond_2
    if-ne v5, v4, :cond_4

    .line 11
    iget-boolean v3, p0, LJ3/d;->q:Z

    if-nez v3, :cond_3

    sget-object v3, LG3/h;->g:LG3/h;

    invoke-virtual {p2, v3}, LG3/g;->z0(LG3/h;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 12
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v3, v0, v1

    .line 13
    const-string v1, "Unexpected JSON values; expected at most %d properties (in JSON Array)"

    invoke-virtual {p2, p0, v7, v1, v0}, LG3/g;->e1(LG3/k;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 14
    :cond_3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 15
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    move-result-object p2

    sget-object v0, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    if-ne p2, v0, :cond_3

    return-object v2

    .line 16
    :cond_4
    aget-object v6, v3, v5

    if-eqz v6, :cond_5

    .line 17
    :try_start_0
    invoke-virtual {v6, p1, p2, v2}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v7

    .line 18
    invoke-virtual {v6}, LJ3/v;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v7, v2, v6, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    goto :goto_1

    .line 19
    :cond_5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    :goto_1
    add-int/2addr v5, v0

    goto :goto_0
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 20
    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 21
    invoke-virtual {p1, p3}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->y3()Z

    move-result v2

    if-nez v2, :cond_0

    .line 23
    invoke-virtual {p0, p1, p2}, LK3/b;->j1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 24
    :cond_0
    iget-object v2, p0, LJ3/d;->n:[LK3/D;

    if-eqz v2, :cond_1

    .line 25
    invoke-virtual {p0, p2, p3}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 26
    :cond_1
    iget-object v2, p0, LK3/b;->z:[LJ3/v;

    .line 27
    array-length v3, v2

    const/4 v4, 0x0

    .line 28
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    move-result-object v5

    sget-object v6, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    if-ne v5, v6, :cond_2

    return-object p3

    :cond_2
    if-ne v4, v3, :cond_4

    .line 29
    iget-boolean v2, p0, LJ3/d;->q:Z

    if-nez v2, :cond_3

    sget-object v2, LG3/h;->g:LG3/h;

    invoke-virtual {p2, v2}, LG3/g;->z0(LG3/h;)Z

    move-result v2

    if-eqz v2, :cond_3

    .line 30
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v2, v0, v1

    .line 31
    const-string v1, "Unexpected JSON values; expected at most %d properties (in JSON Array)"

    invoke-virtual {p2, p0, v6, v1, v0}, LG3/g;->e1(LG3/k;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 32
    :cond_3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 33
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    move-result-object p2

    sget-object v0, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    if-ne p2, v0, :cond_3

    return-object p3

    .line 34
    :cond_4
    aget-object v5, v2, v4

    if-eqz v5, :cond_5

    .line 35
    :try_start_0
    invoke-virtual {v5, p1, p2, p3}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v6

    .line 36
    invoke-virtual {v5}, LJ3/v;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v6, p3, v5, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    goto :goto_1

    .line 37
    :cond_5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    :goto_1
    add-int/2addr v4, v0

    goto :goto_0
.end method

.method public e1(LK3/c;)LJ3/d;
    .locals 2

    .line 1
    new-instance v0, LK3/b;

    .line 2
    .line 3
    iget-object v1, p0, LK3/b;->y:LJ3/d;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LJ3/d;->e1(LK3/c;)LJ3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v1, p0, LK3/b;->z:[LJ3/v;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, LK3/b;-><init>(LJ3/d;[LJ3/v;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public f1(Ljava/util/Set;)LJ3/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LJ3/d;"
        }
    .end annotation

    .line 1
    new-instance v0, LK3/b;

    .line 2
    .line 3
    iget-object v1, p0, LK3/b;->y:LJ3/d;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LJ3/d;->f1(Ljava/util/Set;)LJ3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v1, p0, LK3/b;->z:[LJ3/v;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, LK3/b;-><init>(LJ3/d;[LJ3/v;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public g1(LK3/s;)LJ3/d;
    .locals 2

    .line 1
    new-instance v0, LK3/b;

    .line 2
    .line 3
    iget-object v1, p0, LK3/b;->y:LJ3/d;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LJ3/d;->g1(LK3/s;)LJ3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v1, p0, LK3/b;->z:[LJ3/v;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, LK3/b;-><init>(LJ3/d;[LJ3/v;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public j1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LL3/A;->g0(LG3/g;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v0, p0, LJ3/d;->e:LG3/j;

    .line 10
    .line 11
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v4, 0x2

    .line 24
    new-array v5, v4, [Ljava/lang/Object;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    aput-object v0, v5, v4

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    aput-object v3, v5, v0

    .line 31
    .line 32
    const-string v4, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array"

    .line 33
    .line 34
    move-object v0, p2

    .line 35
    move-object v3, p1

    .line 36
    invoke-virtual/range {v0 .. v5}, LG3/g;->j0(LG3/j;Lcom/fasterxml/jackson/core/p;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public k1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-boolean v2, p0, LJ3/d;->k:Z

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LJ3/d;->K0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object v2, p0, LJ3/d;->g:LJ3/y;

    .line 13
    .line 14
    invoke-virtual {v2, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p1, v2}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v3, p0, LJ3/d;->n:[LK3/D;

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, p2, v2}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-boolean v3, p0, LJ3/d;->r:Z

    .line 29
    .line 30
    if-eqz v3, :cond_2

    .line 31
    .line 32
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const/4 v3, 0x0

    .line 38
    :goto_0
    iget-object v4, p0, LK3/b;->z:[LJ3/v;

    .line 39
    .line 40
    array-length v5, v4

    .line 41
    const/4 v6, 0x0

    .line 42
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    sget-object v8, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 47
    .line 48
    if-ne v7, v8, :cond_3

    .line 49
    .line 50
    return-object v2

    .line 51
    :cond_3
    if-ne v6, v5, :cond_5

    .line 52
    .line 53
    iget-boolean v3, p0, LJ3/d;->q:Z

    .line 54
    .line 55
    if-nez v3, :cond_4

    .line 56
    .line 57
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    new-array v0, v0, [Ljava/lang/Object;

    .line 62
    .line 63
    aput-object v3, v0, v1

    .line 64
    .line 65
    const-string v1, "Unexpected JSON values; expected at most %d properties (in JSON Array)"

    .line 66
    .line 67
    invoke-virtual {p2, p0, v8, v1, v0}, LG3/g;->e1(LG3/k;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    sget-object v0, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 78
    .line 79
    if-ne p2, v0, :cond_4

    .line 80
    .line 81
    return-object v2

    .line 82
    :cond_5
    aget-object v7, v4, v6

    .line 83
    .line 84
    add-int/2addr v6, v0

    .line 85
    if-eqz v7, :cond_7

    .line 86
    .line 87
    if-eqz v3, :cond_6

    .line 88
    .line 89
    invoke-virtual {v7, v3}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-eqz v8, :cond_7

    .line 94
    .line 95
    :cond_6
    :try_start_0
    invoke-virtual {v7, p1, p2, v2}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :catch_0
    move-exception v8

    .line 100
    invoke-virtual {v7}, LJ3/v;->getName()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-virtual {p0, v8, v2, v7, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 109
    .line 110
    .line 111
    goto :goto_1
.end method

.method public final o0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    iget-object v6, v1, LJ3/d;->j:LK3/v;

    .line 10
    .line 11
    iget-object v0, v1, LJ3/d;->w:LK3/s;

    .line 12
    .line 13
    invoke-virtual {v6, v2, v3, v0}, LK3/v;->h(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/s;)LK3/y;

    .line 14
    .line 15
    .line 16
    move-result-object v7

    .line 17
    iget-object v8, v1, LK3/b;->z:[LJ3/v;

    .line 18
    .line 19
    array-length v9, v8

    .line 20
    iget-boolean v0, v1, LJ3/d;->r:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual/range {p2 .. p2}, LG3/g;->n()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v11, v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v11, 0x0

    .line 31
    :goto_0
    const/4 v12, 0x0

    .line 32
    const/4 v13, 0x0

    .line 33
    :goto_1
    invoke-virtual/range {p1 .. p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v14, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 38
    .line 39
    if-eq v0, v14, :cond_8

    .line 40
    .line 41
    if-ge v13, v9, :cond_1

    .line 42
    .line 43
    aget-object v0, v8, v13

    .line 44
    .line 45
    move-object v14, v0

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    const/4 v14, 0x0

    .line 48
    :goto_2
    if-nez v14, :cond_2

    .line 49
    .line 50
    invoke-virtual/range {p1 .. p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 51
    .line 52
    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_2
    if-eqz v11, :cond_3

    .line 56
    .line 57
    invoke-virtual {v14, v11}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    invoke-virtual/range {p1 .. p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 64
    .line 65
    .line 66
    goto/16 :goto_3

    .line 67
    .line 68
    :cond_3
    if-eqz v12, :cond_4

    .line 69
    .line 70
    :try_start_0
    invoke-virtual {v14, v2, v3, v12}, LJ3/v;->q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    goto/16 :goto_3

    .line 74
    .line 75
    :catch_0
    move-exception v0

    .line 76
    move-object v15, v0

    .line 77
    invoke-virtual {v14}, LJ3/v;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v1, v15, v12, v0, v3}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 82
    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_4
    invoke-virtual {v14}, LJ3/v;->getName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v15

    .line 89
    invoke-virtual {v6, v15}, LK3/v;->f(Ljava/lang/String;)LJ3/v;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-eqz v0, :cond_5

    .line 94
    .line 95
    invoke-virtual {v0, v2, v3}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v14

    .line 99
    invoke-virtual {v7, v0, v14}, LK3/y;->b(LJ3/v;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_7

    .line 104
    .line 105
    :try_start_1
    invoke-virtual {v6, v3, v7}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v12
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 109
    invoke-virtual {v2, v12}, Lcom/fasterxml/jackson/core/l;->X3(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    iget-object v14, v1, LJ3/d;->e:LG3/j;

    .line 117
    .line 118
    invoke-virtual {v14}, LG3/j;->g()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    move-result-object v14

    .line 122
    if-eq v0, v14, :cond_7

    .line 123
    .line 124
    iget-object v0, v1, LJ3/d;->e:LG3/j;

    .line 125
    .line 126
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    move-result-object v14

    .line 130
    invoke-virtual {v14}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v14

    .line 134
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    move-result-object v15

    .line 138
    invoke-virtual {v15}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v15

    .line 142
    const/4 v10, 0x2

    .line 143
    new-array v10, v10, [Ljava/lang/Object;

    .line 144
    .line 145
    aput-object v14, v10, v5

    .line 146
    .line 147
    aput-object v15, v10, v4

    .line 148
    .line 149
    const-string v14, "Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s"

    .line 150
    .line 151
    invoke-static {v14, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v10

    .line 155
    invoke-virtual {v3, v0, v10}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    goto :goto_3

    .line 159
    :catch_1
    move-exception v0

    .line 160
    move-object v10, v0

    .line 161
    iget-object v0, v1, LJ3/d;->e:LG3/j;

    .line 162
    .line 163
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v1, v10, v0, v15, v3}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 168
    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_5
    invoke-virtual {v7, v15}, LK3/y;->l(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_6

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_6
    invoke-virtual {v14, v2, v3}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v7, v14, v0}, LK3/y;->e(LJ3/v;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :cond_7
    :goto_3
    add-int/2addr v13, v4

    .line 186
    goto/16 :goto_1

    .line 187
    .line 188
    :cond_8
    if-nez v12, :cond_9

    .line 189
    .line 190
    :try_start_2
    invoke-virtual {v6, v3, v7}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v12
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 194
    goto :goto_4

    .line 195
    :catch_2
    move-exception v0

    .line 196
    move-object v2, v0

    .line 197
    invoke-virtual {v1, v2, v3}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    return-object v0

    .line 202
    :cond_9
    :goto_4
    return-object v12
.end method

.method public unwrappingDeserializer(La4/s;)LG3/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/s;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/b;->y:LJ3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ3/d;->unwrappingDeserializer(La4/s;)LG3/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
