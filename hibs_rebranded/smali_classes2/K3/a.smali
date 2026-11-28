.class public LK3/a;
.super LJ3/d;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final C:LO3/i;

.field public final D:LG3/j;

.field public final y:LJ3/d;

.field public final z:[LJ3/v;


# direct methods
.method public constructor <init>(LJ3/d;LG3/j;[LJ3/v;LO3/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJ3/d;-><init>(LJ3/d;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/a;->y:LJ3/d;

    .line 5
    .line 6
    iput-object p2, p0, LK3/a;->D:LG3/j;

    .line 7
    .line 8
    iput-object p3, p0, LK3/a;->z:[LJ3/v;

    .line 9
    .line 10
    iput-object p4, p0, LK3/a;->C:LO3/i;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LK3/a;->j1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LK3/a;->j1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LK3/a;->l1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    iget-boolean v2, p0, LJ3/d;->l:Z

    if-nez v2, :cond_1

    .line 5
    invoke-virtual {p0, p1, p2}, LK3/a;->k1(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, LK3/a;->l1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 6
    :cond_1
    iget-object v2, p0, LJ3/d;->g:LJ3/y;

    invoke-virtual {v2, p2}, LJ3/y;->t(LG3/g;)Ljava/lang/Object;

    move-result-object v2

    .line 7
    iget-object v3, p0, LK3/a;->z:[LJ3/v;

    .line 8
    array-length v4, v3

    const/4 v5, 0x0

    .line 9
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    move-result-object v6

    sget-object v7, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    if-ne v6, v7, :cond_2

    .line 10
    invoke-virtual {p0, p2, v2}, LK3/a;->l1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_2
    if-ne v5, v4, :cond_5

    .line 11
    iget-boolean v3, p0, LJ3/d;->q:Z

    if-nez v3, :cond_3

    sget-object v3, LG3/h;->g:LG3/h;

    invoke-virtual {p2, v3}, LG3/g;->z0(LG3/h;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 12
    invoke-virtual {p0}, LJ3/d;->handledType()Ljava/lang/Class;

    move-result-object v3

    .line 13
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v4, v0, v1

    .line 14
    const-string v1, "Unexpected JSON values; expected at most %d properties (in JSON Array)"

    invoke-virtual {p2, v3, v1, v0}, LG3/g;->U0(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    :cond_3
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    move-result-object v0

    sget-object v1, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    if-eq v0, v1, :cond_4

    .line 16
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    goto :goto_1

    .line 17
    :cond_4
    invoke-virtual {p0, p2, v2}, LK3/a;->l1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 18
    :cond_5
    aget-object v6, v3, v5

    if-eqz v6, :cond_6

    .line 19
    :try_start_0
    invoke-virtual {v6, p1, p2, v2}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v7

    .line 20
    invoke-virtual {v6}, LJ3/v;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v7, v2, v6, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    goto :goto_2

    .line 21
    :cond_6
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    :goto_2
    add-int/2addr v5, v0

    goto :goto_0
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 22
    iget-object v0, p0, LK3/a;->y:LJ3/d;

    invoke-virtual {v0, p1, p2, p3}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public e1(LK3/c;)LJ3/d;
    .locals 4

    .line 1
    new-instance v0, LK3/a;

    .line 2
    .line 3
    iget-object v1, p0, LK3/a;->y:LJ3/d;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LJ3/d;->e1(LK3/c;)LJ3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v1, p0, LK3/a;->D:LG3/j;

    .line 10
    .line 11
    iget-object v2, p0, LK3/a;->z:[LJ3/v;

    .line 12
    .line 13
    iget-object v3, p0, LK3/a;->C:LO3/i;

    .line 14
    .line 15
    invoke-direct {v0, p1, v1, v2, v3}, LK3/a;-><init>(LJ3/d;LG3/j;[LJ3/v;LO3/i;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public f1(Ljava/util/Set;)LJ3/d;
    .locals 4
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
    new-instance v0, LK3/a;

    .line 2
    .line 3
    iget-object v1, p0, LK3/a;->y:LJ3/d;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LJ3/d;->f1(Ljava/util/Set;)LJ3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v1, p0, LK3/a;->D:LG3/j;

    .line 10
    .line 11
    iget-object v2, p0, LK3/a;->z:[LJ3/v;

    .line 12
    .line 13
    iget-object v3, p0, LK3/a;->C:LO3/i;

    .line 14
    .line 15
    invoke-direct {v0, p1, v1, v2, v3}, LK3/a;-><init>(LJ3/d;LG3/j;[LJ3/v;LO3/i;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public g1(LK3/s;)LJ3/d;
    .locals 4

    .line 1
    new-instance v0, LK3/a;

    .line 2
    .line 3
    iget-object v1, p0, LK3/a;->y:LJ3/d;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LJ3/d;->g1(LK3/s;)LJ3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v1, p0, LK3/a;->D:LG3/j;

    .line 10
    .line 11
    iget-object v2, p0, LK3/a;->z:[LJ3/v;

    .line 12
    .line 13
    iget-object v3, p0, LK3/a;->C:LO3/i;

    .line 14
    .line 15
    invoke-direct {v0, p1, v1, v2, v3}, LK3/a;-><init>(LJ3/d;LG3/j;[LJ3/v;LO3/i;)V

    .line 16
    .line 17
    .line 18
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
    iget-object v3, p0, LJ3/d;->n:[LK3/D;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, p2, v2}, LJ3/d;->a1(LG3/g;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-boolean v3, p0, LJ3/d;->r:Z

    .line 26
    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 v3, 0x0

    .line 35
    :goto_0
    iget-object v4, p0, LK3/a;->z:[LJ3/v;

    .line 36
    .line 37
    array-length v5, v4

    .line 38
    const/4 v6, 0x0

    .line 39
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    sget-object v8, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 44
    .line 45
    if-ne v7, v8, :cond_3

    .line 46
    .line 47
    return-object v2

    .line 48
    :cond_3
    if-ne v6, v5, :cond_6

    .line 49
    .line 50
    iget-boolean v3, p0, LJ3/d;->q:Z

    .line 51
    .line 52
    if-nez v3, :cond_4

    .line 53
    .line 54
    sget-object v3, LG3/h;->g:LG3/h;

    .line 55
    .line 56
    invoke-virtual {p2, v3}, LG3/g;->z0(LG3/h;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    new-array v0, v0, [Ljava/lang/Object;

    .line 67
    .line 68
    aput-object v3, v0, v1

    .line 69
    .line 70
    const-string v1, "Unexpected JSON value(s); expected at most %d properties (in JSON Array)"

    .line 71
    .line 72
    invoke-virtual {p2, p0, v8, v1, v0}, LG3/g;->e1(LG3/k;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_4
    :goto_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    sget-object v0, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 80
    .line 81
    if-eq p2, v0, :cond_5

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_5
    return-object v2

    .line 88
    :cond_6
    aget-object v7, v4, v6

    .line 89
    .line 90
    add-int/2addr v6, v0

    .line 91
    if-eqz v7, :cond_8

    .line 92
    .line 93
    if-eqz v3, :cond_7

    .line 94
    .line 95
    invoke-virtual {v7, v3}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    if-eqz v8, :cond_8

    .line 100
    .line 101
    :cond_7
    :try_start_0
    invoke-virtual {v7, p1, p2, v2}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :catch_0
    move-exception v8

    .line 106
    invoke-virtual {v7}, LJ3/v;->getName()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    invoke-virtual {p0, v8, v2, v7, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_8
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 115
    .line 116
    .line 117
    goto :goto_1
.end method

.method public final l1(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LK3/a;->C:LO3/i;

    .line 2
    .line 3
    invoke-virtual {v0}, LO3/i;->M()Ljava/lang/reflect/Method;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, p2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object p1

    .line 13
    :catch_0
    move-exception p2

    .line 14
    invoke-virtual {p0, p2, p1}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final o0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 13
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
    iget-object v2, p0, LJ3/d;->j:LK3/v;

    .line 4
    .line 5
    iget-object v3, p0, LJ3/d;->w:LK3/s;

    .line 6
    .line 7
    invoke-virtual {v2, p1, p2, v3}, LK3/v;->h(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/s;)LK3/y;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object v4, p0, LK3/a;->z:[LJ3/v;

    .line 12
    .line 13
    array-length v5, v4

    .line 14
    iget-boolean v6, p0, LJ3/d;->r:Z

    .line 15
    .line 16
    const/4 v7, 0x0

    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    invoke-virtual {p2}, LG3/g;->n()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v6, v7

    .line 25
    :goto_0
    move-object v8, v7

    .line 26
    const/4 v9, 0x0

    .line 27
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    sget-object v11, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    if-eq v10, v11, :cond_8

    .line 34
    .line 35
    if-ge v9, v5, :cond_1

    .line 36
    .line 37
    aget-object v10, v4, v9

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    move-object v10, v7

    .line 41
    :goto_2
    if-nez v10, :cond_2

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 44
    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_2
    if-eqz v6, :cond_3

    .line 49
    .line 50
    invoke-virtual {v10, v6}, LJ3/v;->O(Ljava/lang/Class;)Z

    .line 51
    .line 52
    .line 53
    move-result v11

    .line 54
    if-nez v11, :cond_3

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 57
    .line 58
    .line 59
    goto/16 :goto_3

    .line 60
    .line 61
    :cond_3
    if-eqz v8, :cond_4

    .line 62
    .line 63
    :try_start_0
    invoke-virtual {v10, p1, p2, v8}, LJ3/v;->r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    goto :goto_3

    .line 68
    :catch_0
    move-exception v11

    .line 69
    invoke-virtual {v10}, LJ3/v;->getName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v10

    .line 73
    invoke-virtual {p0, v11, v8, v10, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_4
    invoke-virtual {v10}, LJ3/v;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v11

    .line 81
    invoke-virtual {v2, v11}, LK3/v;->f(Ljava/lang/String;)LJ3/v;

    .line 82
    .line 83
    .line 84
    move-result-object v12

    .line 85
    if-eqz v12, :cond_5

    .line 86
    .line 87
    invoke-virtual {v12, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    invoke-virtual {v3, v12, v10}, LK3/y;->b(LJ3/v;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    if-eqz v10, :cond_7

    .line 96
    .line 97
    :try_start_1
    invoke-virtual {v2, p2, v3}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v8
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 101
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    iget-object v11, p0, LJ3/d;->e:LG3/j;

    .line 106
    .line 107
    invoke-virtual {v11}, LG3/j;->g()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    if-eq v10, v11, :cond_7

    .line 112
    .line 113
    iget-object p1, p0, LJ3/d;->e:LG3/j;

    .line 114
    .line 115
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    const/4 v4, 0x2

    .line 132
    new-array v4, v4, [Ljava/lang/Object;

    .line 133
    .line 134
    aput-object v2, v4, v1

    .line 135
    .line 136
    aput-object v3, v4, v0

    .line 137
    .line 138
    const-string v0, "Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s"

    .line 139
    .line 140
    invoke-static {v0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {p2, p1, v0}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    return-object p1

    .line 149
    :catch_1
    move-exception v10

    .line 150
    iget-object v12, p0, LJ3/d;->e:LG3/j;

    .line 151
    .line 152
    invoke-virtual {v12}, LG3/j;->g()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    move-result-object v12

    .line 156
    invoke-virtual {p0, v10, v12, v11, p2}, LJ3/d;->h1(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;LG3/g;)V

    .line 157
    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_5
    invoke-virtual {v3, v11}, LK3/y;->l(Ljava/lang/String;)Z

    .line 161
    .line 162
    .line 163
    move-result v11

    .line 164
    if-eqz v11, :cond_6

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_6
    invoke-virtual {v10, p1, p2}, LJ3/v;->p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v11

    .line 171
    invoke-virtual {v3, v10, v11}, LK3/y;->e(LJ3/v;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :cond_7
    :goto_3
    add-int/2addr v9, v0

    .line 175
    goto/16 :goto_1

    .line 176
    .line 177
    :cond_8
    if-nez v8, :cond_9

    .line 178
    .line 179
    :try_start_2
    invoke-virtual {v2, p2, v3}, LK3/v;->a(LG3/g;LK3/y;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v8
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 183
    goto :goto_4

    .line 184
    :catch_2
    move-exception p1

    .line 185
    invoke-virtual {p0, p1, p2}, LJ3/d;->i1(Ljava/lang/Throwable;LG3/g;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    return-object p1

    .line 190
    :cond_9
    :goto_4
    return-object v8
.end method

.method public supportsUpdate(LG3/f;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p1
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
    iget-object v0, p0, LK3/a;->y:LJ3/d;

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
