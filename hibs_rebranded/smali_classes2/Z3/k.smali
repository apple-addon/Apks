.class public LZ3/k;
.super LZ3/l;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>(LZ3/l;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1}, LZ3/l;-><init>(LZ3/l;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 5
    invoke-static {}, LZ3/m;->h()LZ3/m;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1, v1}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-direct/range {v0 .. v7}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;ILjava/lang/Object;Ljava/lang/Object;Z)V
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
            "I",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Z)V"
        }
    .end annotation

    .line 7
    invoke-direct/range {p0 .. p8}, LZ3/l;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;ILjava/lang/Object;Ljava/lang/Object;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Z)V"
        }
    .end annotation

    .line 3
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v6, p5

    move-object v7, p6

    move/from16 v8, p7

    .line 4
    invoke-direct/range {v0 .. v8}, LZ3/l;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;ILjava/lang/Object;Ljava/lang/Object;Z)V

    return-void
.end method

.method public static n0(Ljava/lang/Class;LZ3/m;)LG3/j;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const-class v0, Ljava/lang/Object;

    .line 6
    .line 7
    if-ne p0, v0, :cond_1

    .line 8
    .line 9
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0, p1}, LZ3/k;->n0(Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    new-instance v0, LZ3/k;

    .line 23
    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    move-object v1, v0

    .line 29
    move-object v2, p0

    .line 30
    move-object v3, p1

    .line 31
    invoke-direct/range {v1 .. v8}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public static o0(Ljava/lang/Class;)LZ3/k;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/k;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-class v0, Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, ")"

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    const-class v0, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-static {}, LZ3/m;->h()LZ3/m;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    new-instance v0, LZ3/k;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1, v4}, LZ3/k;->n0(Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v9, 0x0

    .line 41
    const/4 v6, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    move-object v2, v0

    .line 44
    move-object v3, p0

    .line 45
    invoke-direct/range {v2 .. v9}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 46
    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    new-instance v2, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v3, "Cannot construct SimpleType for an array (class: "

    .line 57
    .line 58
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 80
    .line 81
    new-instance v2, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v3, "Cannot construct SimpleType for a Collection (class: "

    .line 87
    .line 88
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw v0

    .line 109
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 110
    .line 111
    new-instance v2, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v3, "Cannot construct SimpleType for a Map (class: "

    .line 117
    .line 118
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw v0
.end method

.method public static q0(Ljava/lang/Class;)LZ3/k;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/k;"
        }
    .end annotation

    .line 1
    new-instance v8, LZ3/k;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v7, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v0, v8

    .line 10
    move-object v1, p0

    .line 11
    invoke-direct/range {v0 .. v7}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 12
    .line 13
    .line 14
    return-object v8
.end method


# virtual methods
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
    .locals 3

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
    iget-object v0, p0, LZ3/l;->h:LZ3/m;

    .line 8
    .line 9
    invoke-virtual {v0}, LZ3/m;->o()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_1

    .line 14
    .line 15
    const/16 v2, 0x3c

    .line 16
    .line 17
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    :goto_0
    if-ge v1, v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v1}, LZ3/l;->A(I)LG3/j;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2, p1}, LG3/j;->N(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/16 v0, 0x3e

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    :cond_1
    const/16 v0, 0x3b

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    return-object p1
.end method

.method public U()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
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

.method public d0(LG3/j;)LG3/j;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    const-string v0, "Simple types have no content types; cannot call withContentType()"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public e0(Ljava/lang/Object;)LG3/j;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    const-string v0, "Simple types have no content types; cannot call withContenTypeHandler()"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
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
    check-cast p1, LZ3/k;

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
    iget-object v0, p0, LZ3/l;->h:LZ3/m;

    .line 30
    .line 31
    iget-object p1, p1, LZ3/l;->h:LZ3/m;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, LZ3/m;->equals(Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1}, LZ3/k;->r0(Ljava/lang/Object;)LZ3/k;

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
    invoke-virtual {p0}, LZ3/k;->s0()LZ3/k;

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
    invoke-virtual {p0, p1}, LZ3/k;->u0(Ljava/lang/Object;)LZ3/k;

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
    invoke-virtual {p0, p1}, LZ3/k;->v0(Ljava/lang/Object;)LZ3/k;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m0()Ljava/lang/String;
    .locals 5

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
    iget-object v1, p0, LZ3/l;->h:LZ3/m;

    .line 16
    .line 17
    invoke-virtual {v1}, LZ3/m;->o()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-lez v1, :cond_2

    .line 22
    .line 23
    const/16 v2, 0x3c

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    :goto_0
    if-ge v2, v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, v2}, LZ3/l;->A(I)LG3/j;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    if-lez v2, :cond_0

    .line 36
    .line 37
    const/16 v4, 0x2c

    .line 38
    .line 39
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {v3}, LE3/a;->y()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/16 v1, 0x3e

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    return-object v0
.end method

.method public q()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public r0(Ljava/lang/Object;)LZ3/k;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    const-string v0, "Simple types have no content types; cannot call withContenValueHandler()"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public s0()LZ3/k;
    .locals 9

    .line 1
    iget-boolean v0, p0, LG3/j;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LZ3/k;

    .line 8
    .line 9
    iget-object v2, p0, LG3/j;->a:Ljava/lang/Class;

    .line 10
    .line 11
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 12
    .line 13
    iget-object v4, p0, LZ3/l;->f:LG3/j;

    .line 14
    .line 15
    iget-object v5, p0, LZ3/l;->g:[LG3/j;

    .line 16
    .line 17
    iget-object v6, p0, LG3/j;->c:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v7, p0, LG3/j;->d:Ljava/lang/Object;

    .line 20
    .line 21
    const/4 v8, 0x1

    .line 22
    move-object v1, v0

    .line 23
    invoke-direct/range {v1 .. v8}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 24
    .line 25
    .line 26
    :goto_0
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
    const-string v1, "[simple type, class "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LZ3/k;->m0()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const/16 v1, 0x5d

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public u0(Ljava/lang/Object;)LZ3/k;
    .locals 9

    .line 1
    iget-object v0, p0, LG3/j;->d:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LZ3/k;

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
    iget-object v6, p0, LG3/j;->c:Ljava/lang/Object;

    .line 17
    .line 18
    iget-boolean v8, p0, LG3/j;->e:Z

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    move-object v7, p1

    .line 22
    invoke-direct/range {v1 .. v8}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public v0(Ljava/lang/Object;)LZ3/k;
    .locals 9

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
    new-instance v0, LZ3/k;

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
    iget-object v7, p0, LG3/j;->d:Ljava/lang/Object;

    .line 17
    .line 18
    iget-boolean v8, p0, LG3/j;->e:Z

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    move-object v6, p1

    .line 22
    invoke-direct/range {v1 .. v8}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public z(Ljava/lang/Class;)LG3/j;
    .locals 10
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
    const/4 v0, 0x1

    .line 2
    const/4 v2, 0x0

    .line 3
    iget-object v3, p0, LG3/j;->a:Ljava/lang/Class;

    .line 4
    .line 5
    if-ne v3, p1, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {v3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-nez v3, :cond_1

    .line 13
    .line 14
    new-instance v8, LZ3/k;

    .line 15
    .line 16
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 17
    .line 18
    iget-object v4, p0, LZ3/l;->g:[LG3/j;

    .line 19
    .line 20
    iget-object v5, p0, LG3/j;->c:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v6, p0, LG3/j;->d:Ljava/lang/Object;

    .line 23
    .line 24
    iget-boolean v7, p0, LG3/j;->e:Z

    .line 25
    .line 26
    move-object v0, v8

    .line 27
    move-object v1, p1

    .line 28
    move-object v3, p0

    .line 29
    invoke-direct/range {v0 .. v7}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 30
    .line 31
    .line 32
    return-object v8

    .line 33
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    iget-object v4, p0, LG3/j;->a:Ljava/lang/Class;

    .line 38
    .line 39
    if-ne v3, v4, :cond_2

    .line 40
    .line 41
    new-instance v8, LZ3/k;

    .line 42
    .line 43
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 44
    .line 45
    iget-object v4, p0, LZ3/l;->g:[LG3/j;

    .line 46
    .line 47
    iget-object v5, p0, LG3/j;->c:Ljava/lang/Object;

    .line 48
    .line 49
    iget-object v6, p0, LG3/j;->d:Ljava/lang/Object;

    .line 50
    .line 51
    iget-boolean v7, p0, LG3/j;->e:Z

    .line 52
    .line 53
    move-object v0, v8

    .line 54
    move-object v1, p1

    .line 55
    move-object v3, p0

    .line 56
    invoke-direct/range {v0 .. v7}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 57
    .line 58
    .line 59
    return-object v8

    .line 60
    :cond_2
    if-eqz v3, :cond_3

    .line 61
    .line 62
    invoke-virtual {v4, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_3

    .line 67
    .line 68
    invoke-virtual {p0, v3}, LZ3/k;->z(Ljava/lang/Class;)LG3/j;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    new-instance v8, LZ3/k;

    .line 73
    .line 74
    iget-object v2, p0, LZ3/l;->h:LZ3/m;

    .line 75
    .line 76
    iget-object v5, p0, LG3/j;->c:Ljava/lang/Object;

    .line 77
    .line 78
    iget-object v6, p0, LG3/j;->d:Ljava/lang/Object;

    .line 79
    .line 80
    iget-boolean v7, p0, LG3/j;->e:Z

    .line 81
    .line 82
    const/4 v4, 0x0

    .line 83
    move-object v0, v8

    .line 84
    move-object v1, p1

    .line 85
    invoke-direct/range {v0 .. v7}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 86
    .line 87
    .line 88
    return-object v8

    .line 89
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Class;->getInterfaces()[Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    array-length v4, v3

    .line 94
    const/4 v5, 0x0

    .line 95
    :goto_0
    if-ge v5, v4, :cond_6

    .line 96
    .line 97
    aget-object v6, v3, v5

    .line 98
    .line 99
    iget-object v7, p0, LG3/j;->a:Ljava/lang/Class;

    .line 100
    .line 101
    if-ne v6, v7, :cond_4

    .line 102
    .line 103
    new-instance v8, LZ3/k;

    .line 104
    .line 105
    iget-object v3, p0, LZ3/l;->h:LZ3/m;

    .line 106
    .line 107
    new-array v4, v0, [LG3/j;

    .line 108
    .line 109
    aput-object p0, v4, v2

    .line 110
    .line 111
    iget-object v5, p0, LG3/j;->c:Ljava/lang/Object;

    .line 112
    .line 113
    iget-object v6, p0, LG3/j;->d:Ljava/lang/Object;

    .line 114
    .line 115
    iget-boolean v7, p0, LG3/j;->e:Z

    .line 116
    .line 117
    const/4 v9, 0x0

    .line 118
    move-object v0, v8

    .line 119
    move-object v1, p1

    .line 120
    move-object v2, v3

    .line 121
    move-object v3, v9

    .line 122
    invoke-direct/range {v0 .. v7}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 123
    .line 124
    .line 125
    return-object v8

    .line 126
    :cond_4
    invoke-virtual {v7, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    if-eqz v7, :cond_5

    .line 131
    .line 132
    invoke-virtual {p0, v6}, LZ3/k;->z(Ljava/lang/Class;)LG3/j;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    new-instance v8, LZ3/k;

    .line 137
    .line 138
    iget-object v4, p0, LZ3/l;->h:LZ3/m;

    .line 139
    .line 140
    new-array v5, v0, [LG3/j;

    .line 141
    .line 142
    aput-object v3, v5, v2

    .line 143
    .line 144
    iget-object v6, p0, LG3/j;->c:Ljava/lang/Object;

    .line 145
    .line 146
    iget-object v7, p0, LG3/j;->d:Ljava/lang/Object;

    .line 147
    .line 148
    iget-boolean v9, p0, LG3/j;->e:Z

    .line 149
    .line 150
    const/4 v3, 0x0

    .line 151
    move-object v0, v8

    .line 152
    move-object v1, p1

    .line 153
    move-object v2, v4

    .line 154
    move-object v4, v5

    .line 155
    move-object v5, v6

    .line 156
    move-object v6, v7

    .line 157
    move v7, v9

    .line 158
    invoke-direct/range {v0 .. v7}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;Ljava/lang/Object;Ljava/lang/Object;Z)V

    .line 159
    .line 160
    .line 161
    return-object v8

    .line 162
    :cond_5
    add-int/2addr v5, v0

    .line 163
    goto :goto_0

    .line 164
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 165
    .line 166
    new-instance v2, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    const-string v3, "Internal error: Cannot resolve sub-type for Class "

    .line 172
    .line 173
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v1, " to "

    .line 184
    .line 185
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    iget-object v1, p0, LG3/j;->a:Ljava/lang/Class;

    .line 189
    .line 190
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw v0
.end method
