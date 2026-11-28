.class public LJ3/f;
.super LJ3/b;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final j:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final k:LJ3/f;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [Ljava/lang/Class;

    .line 3
    .line 4
    const-class v1, Ljava/lang/Throwable;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sput-object v0, LJ3/f;->j:[Ljava/lang/Class;

    .line 10
    .line 11
    new-instance v0, LJ3/f;

    .line 12
    .line 13
    new-instance v1, LI3/f;

    .line 14
    .line 15
    invoke-direct {v1}, LI3/f;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1}, LJ3/f;-><init>(LI3/f;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, LJ3/f;->k:LJ3/f;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LI3/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJ3/b;-><init>(LI3/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A0(LG3/g;LG3/c;)LJ3/e;
    .locals 1

    .line 1
    new-instance v0, LJ3/e;

    .line 2
    .line 3
    invoke-direct {v0, p2, p1}, LJ3/e;-><init>(LG3/c;LG3/g;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public C0(LG3/g;LG3/c;LO3/s;LG3/j;)LJ3/v;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, LO3/s;->A()LO3/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    new-array v1, v1, [Ljava/lang/Object;

    .line 9
    .line 10
    const-string v2, "No non-constructor mutator available"

    .line 11
    .line 12
    invoke-virtual {p1, p2, p3, v2, v1}, LG3/g;->P0(LG3/c;LO3/s;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0, p1, v0, p4}, LJ3/b;->k0(LG3/g;LO3/h;LG3/j;)LG3/j;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    invoke-virtual {p4}, LG3/j;->S()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    move-object v6, v1

    .line 24
    check-cast v6, LS3/e;

    .line 25
    .line 26
    instance-of v1, v0, LO3/i;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    new-instance v1, LK3/o;

    .line 31
    .line 32
    invoke-virtual {p2}, LG3/c;->y()La4/b;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    move-object v8, v0

    .line 37
    check-cast v8, LO3/i;

    .line 38
    .line 39
    move-object v3, v1

    .line 40
    move-object v4, p3

    .line 41
    move-object v5, p4

    .line 42
    invoke-direct/range {v3 .. v8}, LK3/o;-><init>(LO3/s;LG3/j;LS3/e;La4/b;LO3/i;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance v1, LK3/i;

    .line 47
    .line 48
    invoke-virtual {p2}, LG3/c;->y()La4/b;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    move-object v8, v0

    .line 53
    check-cast v8, LO3/f;

    .line 54
    .line 55
    move-object v3, v1

    .line 56
    move-object v4, p3

    .line 57
    move-object v5, p4

    .line 58
    invoke-direct/range {v3 .. v8}, LK3/i;-><init>(LO3/s;LG3/j;LS3/e;La4/b;LO3/f;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    invoke-virtual {p0, p1, v0}, LJ3/b;->d0(LG3/g;LO3/a;)LG3/k;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    if-nez p2, :cond_2

    .line 66
    .line 67
    invoke-virtual {p4}, LG3/j;->T()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, LG3/k;

    .line 72
    .line 73
    :cond_2
    if-eqz p2, :cond_3

    .line 74
    .line 75
    invoke-virtual {p1, p2, v1, p4}, LG3/g;->g0(LG3/k;LG3/d;LG3/j;)LG3/k;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {v1, p1}, LJ3/v;->S(LG3/k;)LJ3/v;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    :cond_3
    invoke-virtual {p3}, LO3/s;->p()LG3/b$a;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    invoke-virtual {p1}, LG3/b$a;->e()Z

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    if-eqz p2, :cond_4

    .line 94
    .line 95
    invoke-virtual {p1}, LG3/b$a;->b()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {v1, p1}, LJ3/v;->L(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_4
    invoke-virtual {p3}, LO3/s;->n()LO3/z;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-eqz p1, :cond_5

    .line 107
    .line 108
    invoke-virtual {v1, p1}, LJ3/v;->M(LO3/z;)V

    .line 109
    .line 110
    .line 111
    :cond_5
    return-object v1
.end method

.method public D0(LG3/g;LG3/c;LO3/s;)LJ3/v;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, LO3/s;->x()LO3/i;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    invoke-virtual {v6}, LO3/i;->h()LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, p1, v6, v0}, LJ3/b;->k0(LG3/g;LO3/h;LG3/j;)LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object v7

    .line 13
    invoke-virtual {v7}, LG3/j;->S()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    move-object v3, v0

    .line 18
    check-cast v3, LS3/e;

    .line 19
    .line 20
    new-instance v8, LK3/A;

    .line 21
    .line 22
    invoke-virtual {p2}, LG3/c;->y()La4/b;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    move-object v0, v8

    .line 27
    move-object v1, p3

    .line 28
    move-object v2, v7

    .line 29
    move-object v5, v6

    .line 30
    invoke-direct/range {v0 .. v5}, LK3/A;-><init>(LO3/s;LG3/j;LS3/e;La4/b;LO3/i;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1, v6}, LJ3/b;->d0(LG3/g;LO3/a;)LG3/k;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    if-nez p2, :cond_0

    .line 38
    .line 39
    invoke-virtual {v7}, LG3/j;->T()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, LG3/k;

    .line 44
    .line 45
    :cond_0
    if-eqz p2, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1, p2, v8, v7}, LG3/g;->g0(LG3/k;LG3/d;LG3/j;)LG3/k;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v8, p1}, LJ3/v;->S(LG3/k;)LJ3/v;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    :cond_1
    return-object v8
.end method

.method public E0(LG3/g;LG3/c;LJ3/e;Ljava/util/List;Ljava/util/Set;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/c;",
            "LJ3/e;",
            "Ljava/util/List<",
            "LO3/s;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "LO3/s;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    new-instance p2, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x4

    .line 8
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-direct {p2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-interface {p4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p4

    .line 24
    :goto_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, LO3/s;

    .line 35
    .line 36
    invoke-virtual {v1}, LO3/s;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {p5, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {v1}, LO3/s;->F()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_1

    .line 52
    .line 53
    invoke-virtual {v1}, LO3/s;->D()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {p0, v4, v1, v3, v0}, LJ3/f;->G0(LG3/f;LO3/s;Ljava/lang/Class;Ljava/util/Map;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    invoke-virtual {p3, v2}, LJ3/e;->g(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    return-object p2
.end method

.method public F0(LG3/g;LG3/j;LG3/c;)LG3/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/j;",
            "LG3/c;",
            ")",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LJ3/b;->c0(LG3/g;LG3/j;LG3/c;)LG3/k;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LJ3/b;->b:LI3/f;

    .line 8
    .line 9
    invoke-virtual {v0}, LI3/f;->e()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LJ3/b;->b:LI3/f;

    .line 16
    .line 17
    invoke-virtual {v0}, LI3/f;->b()Ljava/lang/Iterable;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, LJ3/g;

    .line 36
    .line 37
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2, p3, p2}, LJ3/g;->d(LG3/f;LG3/c;LG3/k;)LG3/k;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object p2
.end method

.method public G0(LG3/f;LO3/s;Ljava/lang/Class;Ljava/util/Map;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/f;",
            "LO3/s;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p4, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Ljava/lang/Boolean;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const-class p2, Ljava/lang/String;

    .line 15
    .line 16
    if-eq p3, p2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Class;->isPrimitive()Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {p1, p3}, LI3/j;->p(Ljava/lang/Class;)LI3/c;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, LI3/c;->f()Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    if-nez p2, :cond_3

    .line 34
    .line 35
    invoke-virtual {p1, p3}, LI3/i;->P(Ljava/lang/Class;)LG3/c;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p2}, LG3/c;->z()LO3/b;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p1, p2}, LG3/b;->H0(LO3/b;)Ljava/lang/Boolean;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    if-nez p2, :cond_3

    .line 52
    .line 53
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    :goto_0
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 57
    .line 58
    :cond_3
    :goto_1
    invoke-interface {p4, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    return p1
.end method

.method public H0(Ljava/lang/Class;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, La4/h;->e(Ljava/lang/Class;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, ") as a Bean"

    .line 6
    .line 7
    const-string v2, " (of type "

    .line 8
    .line 9
    const-string v3, "Cannot deserialize Class "

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    invoke-static {p1}, La4/h;->b0(Ljava/lang/Class;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-static {p1, v0}, La4/h;->Y(Ljava/lang/Class;Z)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    return v0

    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    new-instance v5, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0

    .line 61
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 62
    .line 63
    new-instance v1, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v2, "Cannot deserialize Proxy class "

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p1, " as a Bean"

    .line 81
    .line 82
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v0

    .line 93
    :cond_2
    new-instance v4, Ljava/lang/IllegalArgumentException;

    .line 94
    .line 95
    new-instance v5, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-direct {v4, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw v4
.end method

.method public I0(LG3/g;LG3/j;LG3/c;)LG3/j;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object p2, p0, LJ3/b;->b:LI3/f;

    .line 2
    .line 3
    invoke-virtual {p2}, LI3/f;->a()Ljava/lang/Iterable;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, LG3/a;

    .line 22
    .line 23
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1, p3}, LG3/a;->b(LG3/f;LG3/c;)LG3/j;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    return-object p1
.end method

.method public b(LG3/g;LG3/j;LG3/c;)LG3/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/j;",
            "LG3/c;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2, v0, p3}, LJ3/b;->E(LG3/j;LG3/f;LG3/c;)LG3/k;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, LJ3/b;->b:LI3/f;

    .line 12
    .line 13
    invoke-virtual {p2}, LI3/f;->e()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    iget-object p2, p0, LJ3/b;->b:LI3/f;

    .line 20
    .line 21
    invoke-virtual {p2}, LI3/f;->b()Ljava/lang/Iterable;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, LJ3/g;

    .line 40
    .line 41
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0, v2, p3, v1}, LJ3/g;->d(LG3/f;LG3/c;LG3/k;)LG3/k;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-object v1

    .line 51
    :cond_1
    invoke-virtual {p2}, LG3/j;->x()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0, p1, p2, p3}, LJ3/f;->y0(LG3/g;LG3/j;LG3/c;)LG3/k;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_2
    invoke-virtual {p2}, LG3/j;->l()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    invoke-virtual {p2}, LG3/j;->v()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p2}, LG3/j;->r()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_3

    .line 79
    .line 80
    invoke-virtual {p0, p1, p2, p3}, LJ3/f;->I0(LG3/g;LG3/j;LG3/c;)LG3/j;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    invoke-virtual {v0, v1}, LG3/f;->T0(LG3/j;)LG3/c;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p0, p1, v1, p2}, LJ3/f;->w0(LG3/g;LG3/j;LG3/c;)LG3/k;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1

    .line 95
    :cond_3
    invoke-virtual {p0, p1, p2, p3}, LJ3/f;->F0(LG3/g;LG3/j;LG3/c;)LG3/k;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_4

    .line 100
    .line 101
    return-object v0

    .line 102
    :cond_4
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {p0, v0}, LJ3/f;->H0(Ljava/lang/Class;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_5

    .line 111
    .line 112
    const/4 p1, 0x0

    .line 113
    return-object p1

    .line 114
    :cond_5
    invoke-virtual {p0, p1, p2, p3}, LJ3/f;->o0(LG3/g;LG3/j;LG3/c;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, p1, p2, p3}, LJ3/f;->w0(LG3/g;LG3/j;LG3/c;)LG3/k;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    return-object p1
.end method

.method public c(LG3/g;LG3/j;LG3/c;Ljava/lang/Class;)LG3/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/j;",
            "LG3/c;",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p4}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    invoke-virtual {p4, p3}, LG3/f;->U0(LG3/j;)LG3/c;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p0, p1, p2, p3}, LJ3/f;->x0(LG3/g;LG3/j;LG3/c;)LG3/k;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public m0(LI3/f;)LJ3/p;
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/b;->b:LI3/f;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-class v0, LJ3/f;

    .line 7
    .line 8
    const-string v1, "withConfig"

    .line 9
    .line 10
    invoke-static {v0, p0, v1}, La4/h;->t0(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, LJ3/f;

    .line 14
    .line 15
    invoke-direct {v0, p1}, LJ3/f;-><init>(LI3/f;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final n0(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/util/Collection;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const-class v0, Ljava/util/Map;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method

.method public o0(LG3/g;LG3/j;LG3/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-static {}, LT3/o;->a()LT3/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, LT3/o;->b(LG3/g;LG3/j;LG3/c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public q0(LG3/g;LG3/c;LJ3/e;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/c;->g()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, LO3/s;

    .line 22
    .line 23
    invoke-virtual {v1}, LO3/s;->o()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1}, LO3/s;->C()LG3/j;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {p0, p1, p2, v1, v3}, LJ3/f;->C0(LG3/g;LG3/c;LO3/s;LG3/j;)LJ3/v;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p3, v2, v1}, LJ3/e;->e(Ljava/lang/String;LJ3/v;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void
.end method

.method public r0(LG3/g;LG3/c;LJ3/e;)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v8, p2

    .line 6
    .line 7
    move-object/from16 v9, p3

    .line 8
    .line 9
    const/4 v10, 0x0

    .line 10
    const/4 v11, 0x1

    .line 11
    invoke-virtual/range {p2 .. p2}, LG3/c;->E()LG3/j;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, LG3/j;->l()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    xor-int/2addr v0, v11

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual/range {p3 .. p3}, LJ3/e;->v()LJ3/y;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual/range {p1 .. p1}, LG3/g;->U()LG3/f;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, LJ3/y;->A(LG3/f;)[LJ3/v;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    move-object v13, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v13, 0x0

    .line 37
    :goto_0
    if-eqz v13, :cond_1

    .line 38
    .line 39
    const/4 v14, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 v14, 0x0

    .line 42
    :goto_1
    invoke-virtual/range {p1 .. p1}, LG3/g;->U()LG3/f;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual/range {p2 .. p2}, LG3/c;->x()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual/range {p2 .. p2}, LG3/c;->z()LO3/b;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v1, v2}, LI3/j;->x(Ljava/lang/Class;LO3/b;)Lv3/s$a;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {v0}, Lv3/s$a;->p()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    invoke-virtual {v9, v1}, LJ3/e;->A(Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Lv3/s$a;->h()Ljava/util/Set;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_2

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v9, v2}, LJ3/e;->g(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    :goto_3
    move-object v5, v0

    .line 92
    goto :goto_4

    .line 93
    :cond_3
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    goto :goto_3

    .line 98
    :goto_4
    invoke-virtual/range {p2 .. p2}, LG3/c;->d()LO3/h;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    invoke-virtual {v6, v7, v8, v0}, LJ3/f;->z0(LG3/g;LG3/c;LO3/h;)LJ3/u;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v9, v0}, LJ3/e;->z(LJ3/u;)V

    .line 109
    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_4
    invoke-virtual/range {p2 .. p2}, LG3/c;->C()Ljava/util/Set;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-eqz v0, :cond_5

    .line 117
    .line 118
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_5

    .line 127
    .line 128
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    check-cast v1, Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v9, v1}, LJ3/e;->g(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_5
    :goto_6
    sget-object v0, LG3/q;->d:LG3/q;

    .line 139
    .line 140
    invoke-virtual {v7, v0}, LG3/g;->w(LG3/q;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-eqz v0, :cond_6

    .line 145
    .line 146
    sget-object v0, LG3/q;->h:LG3/q;

    .line 147
    .line 148
    invoke-virtual {v7, v0}, LG3/g;->w(LG3/q;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_6

    .line 153
    .line 154
    const/4 v15, 0x1

    .line 155
    goto :goto_7

    .line 156
    :cond_6
    const/4 v15, 0x0

    .line 157
    :goto_7
    invoke-virtual/range {p2 .. p2}, LG3/c;->t()Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    move-object/from16 v0, p0

    .line 162
    .line 163
    move-object/from16 v1, p1

    .line 164
    .line 165
    move-object/from16 v2, p2

    .line 166
    .line 167
    move-object/from16 v3, p3

    .line 168
    .line 169
    invoke-virtual/range {v0 .. v5}, LJ3/f;->E0(LG3/g;LG3/c;LJ3/e;Ljava/util/List;Ljava/util/Set;)Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    iget-object v1, v6, LJ3/b;->b:LI3/f;

    .line 174
    .line 175
    invoke-virtual {v1}, LI3/f;->e()Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_7

    .line 180
    .line 181
    iget-object v1, v6, LJ3/b;->b:LI3/f;

    .line 182
    .line 183
    invoke-virtual {v1}, LI3/f;->b()Ljava/lang/Iterable;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-eqz v2, :cond_7

    .line 196
    .line 197
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    check-cast v2, LJ3/g;

    .line 202
    .line 203
    invoke-virtual/range {p1 .. p1}, LG3/g;->U()LG3/f;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    invoke-virtual {v2, v3, v8, v0}, LJ3/g;->k(LG3/f;LG3/c;Ljava/util/List;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    goto :goto_8

    .line 212
    :cond_7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    :cond_8
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    if-eqz v1, :cond_16

    .line 221
    .line 222
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    check-cast v1, LO3/s;

    .line 227
    .line 228
    invoke-virtual {v1}, LO3/s;->J()Z

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    if-eqz v2, :cond_9

    .line 233
    .line 234
    invoke-virtual {v1}, LO3/s;->E()LO3/i;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {v2, v10}, LO3/i;->E(I)LG3/j;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v6, v7, v8, v1, v2}, LJ3/f;->C0(LG3/g;LG3/c;LO3/s;LG3/j;)LJ3/v;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    goto :goto_b

    .line 247
    :cond_9
    invoke-virtual {v1}, LO3/s;->G()Z

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    if-eqz v2, :cond_a

    .line 252
    .line 253
    invoke-virtual {v1}, LO3/s;->w()LO3/f;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-virtual {v2}, LO3/f;->h()LG3/j;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    invoke-virtual {v6, v7, v8, v1, v2}, LJ3/f;->C0(LG3/g;LG3/c;LO3/s;LG3/j;)LJ3/v;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    goto :goto_b

    .line 266
    :cond_a
    invoke-virtual {v1}, LO3/s;->x()LO3/i;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    if-eqz v2, :cond_d

    .line 271
    .line 272
    if-eqz v15, :cond_c

    .line 273
    .line 274
    invoke-virtual {v2}, LO3/i;->g()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    invoke-virtual {v6, v2}, LJ3/f;->n0(Ljava/lang/Class;)Z

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    if-eqz v2, :cond_c

    .line 283
    .line 284
    invoke-virtual {v1}, LO3/s;->getName()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    invoke-virtual {v9, v2}, LJ3/e;->w(Ljava/lang/String;)Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_b

    .line 293
    .line 294
    goto :goto_a

    .line 295
    :cond_b
    invoke-virtual {v6, v7, v8, v1}, LJ3/f;->D0(LG3/g;LG3/c;LO3/s;)LJ3/v;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    goto :goto_b

    .line 300
    :cond_c
    invoke-virtual {v1}, LO3/s;->F()Z

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    if-nez v2, :cond_d

    .line 305
    .line 306
    invoke-virtual {v1}, LO3/s;->getMetadata()LG3/x;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    invoke-virtual {v2}, LG3/x;->g()LG3/x$a;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    if-eqz v2, :cond_d

    .line 315
    .line 316
    invoke-virtual {v6, v7, v8, v1}, LJ3/f;->D0(LG3/g;LG3/c;LO3/s;)LJ3/v;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    goto :goto_b

    .line 321
    :cond_d
    :goto_a
    const/4 v2, 0x0

    .line 322
    :goto_b
    if-eqz v14, :cond_14

    .line 323
    .line 324
    invoke-virtual {v1}, LO3/s;->F()Z

    .line 325
    .line 326
    .line 327
    move-result v3

    .line 328
    if-eqz v3, :cond_14

    .line 329
    .line 330
    invoke-virtual {v1}, LO3/s;->getName()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    if-eqz v13, :cond_f

    .line 335
    .line 336
    array-length v4, v13

    .line 337
    const/4 v5, 0x0

    .line 338
    :goto_c
    if-ge v5, v4, :cond_f

    .line 339
    .line 340
    aget-object v12, v13, v5

    .line 341
    .line 342
    invoke-virtual {v12}, LJ3/v;->getName()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v10

    .line 346
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v10

    .line 350
    if-eqz v10, :cond_e

    .line 351
    .line 352
    instance-of v10, v12, LJ3/k;

    .line 353
    .line 354
    if-eqz v10, :cond_e

    .line 355
    .line 356
    check-cast v12, LJ3/k;

    .line 357
    .line 358
    goto :goto_d

    .line 359
    :cond_e
    add-int/2addr v5, v11

    .line 360
    const/4 v10, 0x0

    .line 361
    goto :goto_c

    .line 362
    :cond_f
    const/4 v12, 0x0

    .line 363
    :goto_d
    if-nez v12, :cond_11

    .line 364
    .line 365
    new-instance v2, Ljava/util/ArrayList;

    .line 366
    .line 367
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 368
    .line 369
    .line 370
    array-length v4, v13

    .line 371
    const/4 v5, 0x0

    .line 372
    :goto_e
    if-ge v5, v4, :cond_10

    .line 373
    .line 374
    aget-object v10, v13, v5

    .line 375
    .line 376
    invoke-virtual {v10}, LJ3/v;->getName()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v10

    .line 380
    invoke-interface {v2, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    add-int/2addr v5, v11

    .line 384
    goto :goto_e

    .line 385
    :cond_10
    const-string v4, "Could not find creator property with name \'%s\' (known Creator properties: %s)"

    .line 386
    .line 387
    const/4 v5, 0x2

    .line 388
    new-array v5, v5, [Ljava/lang/Object;

    .line 389
    .line 390
    const/4 v10, 0x0

    .line 391
    aput-object v3, v5, v10

    .line 392
    .line 393
    aput-object v2, v5, v11

    .line 394
    .line 395
    invoke-virtual {v7, v8, v1, v4, v5}, LG3/g;->P0(LG3/c;LO3/s;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    goto/16 :goto_9

    .line 399
    .line 400
    :cond_11
    const/4 v10, 0x0

    .line 401
    if-eqz v2, :cond_12

    .line 402
    .line 403
    invoke-virtual {v12, v2}, LJ3/k;->X(LJ3/v;)V

    .line 404
    .line 405
    .line 406
    :cond_12
    invoke-virtual {v1}, LO3/s;->q()[Ljava/lang/Class;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    if-nez v1, :cond_13

    .line 411
    .line 412
    invoke-virtual/range {p2 .. p2}, LG3/c;->j()[Ljava/lang/Class;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    :cond_13
    invoke-virtual {v12, v1}, LJ3/v;->N([Ljava/lang/Class;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v9, v12}, LJ3/e;->f(LJ3/v;)V

    .line 420
    .line 421
    .line 422
    goto/16 :goto_9

    .line 423
    .line 424
    :cond_14
    if-eqz v2, :cond_8

    .line 425
    .line 426
    invoke-virtual {v1}, LO3/s;->q()[Ljava/lang/Class;

    .line 427
    .line 428
    .line 429
    move-result-object v1

    .line 430
    if-nez v1, :cond_15

    .line 431
    .line 432
    invoke-virtual/range {p2 .. p2}, LG3/c;->j()[Ljava/lang/Class;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    :cond_15
    invoke-virtual {v2, v1}, LJ3/v;->N([Ljava/lang/Class;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v9, v2}, LJ3/e;->j(LJ3/v;)V

    .line 440
    .line 441
    .line 442
    goto/16 :goto_9

    .line 443
    .line 444
    :cond_16
    return-void
.end method

.method public s0(LG3/g;LG3/c;LJ3/e;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/c;->n()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/util/Map$Entry;

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    move-object v6, v1

    .line 32
    check-cast v6, LO3/h;

    .line 33
    .line 34
    invoke-virtual {v6}, LO3/a;->getName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, LG3/y;->a(Ljava/lang/String;)LG3/y;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v6}, LO3/a;->h()LG3/j;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {p2}, LG3/c;->y()La4/b;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    move-object v2, p3

    .line 55
    invoke-virtual/range {v2 .. v7}, LJ3/e;->h(LG3/y;LG3/j;La4/b;LO3/h;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-void
.end method

.method public u0(LG3/g;LG3/c;LJ3/e;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/c;->D()LO3/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, LO3/z;->c()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p2}, LG3/c;->z()LO3/b;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p1, v2, v0}, LG3/e;->y(LO3/a;LO3/z;)Lv3/N;

    .line 17
    .line 18
    .line 19
    move-result-object v8

    .line 20
    const-class v2, Lv3/M$d;

    .line 21
    .line 22
    if-ne v1, v2, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, LO3/z;->d()LG3/y;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p3, v1}, LJ3/e;->o(LG3/y;)LJ3/v;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    invoke-virtual {v2}, LJ3/v;->getType()LG3/j;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    new-instance v1, LK3/w;

    .line 39
    .line 40
    invoke-virtual {v0}, LO3/z;->f()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-direct {v1, v3}, LK3/w;-><init>(Ljava/lang/Class;)V

    .line 45
    .line 46
    .line 47
    move-object v3, p2

    .line 48
    move-object v5, v1

    .line 49
    :goto_0
    move-object v7, v2

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 52
    .line 53
    new-instance p3, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v0, "Invalid Object Id definition for "

    .line 59
    .line 60
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, LG3/c;->x()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string p2, ": cannot find property with name \'"

    .line 75
    .line 76
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string p2, "\'"

    .line 83
    .line 84
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw p1

    .line 95
    :cond_2
    invoke-virtual {p1, v1}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p1}, LG3/g;->u()LZ3/n;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    const-class v3, Lv3/L;

    .line 104
    .line 105
    invoke-virtual {v2, v1, v3}, LZ3/n;->f0(LG3/j;Ljava/lang/Class;)[LG3/j;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const/4 v2, 0x0

    .line 110
    aget-object v1, v1, v2

    .line 111
    .line 112
    invoke-virtual {p2}, LG3/c;->z()LO3/b;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {p1, p2, v0}, LG3/e;->x(LO3/a;LO3/z;)Lv3/L;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    const/4 v2, 0x0

    .line 121
    move-object v5, p2

    .line 122
    move-object v3, v1

    .line 123
    goto :goto_0

    .line 124
    :goto_1
    invoke-virtual {p1, v3}, LG3/g;->R(LG3/j;)LG3/k;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-virtual {v0}, LO3/z;->d()LG3/y;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-static/range {v3 .. v8}, LK3/s;->a(LG3/j;LG3/y;Lv3/L;LG3/k;LJ3/v;Lv3/N;)LK3/s;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p3, p1}, LJ3/e;->B(LK3/s;)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method public v0(LG3/g;LG3/c;LJ3/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LJ3/f;->q0(LG3/g;LG3/c;LJ3/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public w0(LG3/g;LG3/j;LG3/c;)LG3/k;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/j;",
            "LG3/c;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p3}, LJ3/b;->m(LG3/g;LG3/c;)LJ3/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    invoke-virtual {p0, p1, p3}, LJ3/f;->A0(LG3/g;LG3/c;)LJ3/e;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, v0}, LJ3/e;->D(LJ3/y;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, v1}, LJ3/f;->r0(LG3/g;LG3/c;LJ3/e;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, p3, v1}, LJ3/f;->u0(LG3/g;LG3/c;LJ3/e;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1, p3, v1}, LJ3/f;->q0(LG3/g;LG3/c;LJ3/e;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1, p3, v1}, LJ3/f;->s0(LG3/g;LG3/c;LJ3/e;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v2, p0, LJ3/b;->b:LI3/f;

    .line 29
    .line 30
    invoke-virtual {v2}, LI3/f;->e()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    iget-object v2, p0, LJ3/b;->b:LI3/f;

    .line 37
    .line 38
    invoke-virtual {v2}, LI3/f;->b()Ljava/lang/Iterable;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_0

    .line 51
    .line 52
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, LJ3/g;

    .line 57
    .line 58
    invoke-virtual {v3, p1, p3, v1}, LJ3/g;->j(LG3/f;LG3/c;LJ3/e;)LJ3/e;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {p2}, LG3/j;->l()Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_1

    .line 68
    .line 69
    invoke-virtual {v0}, LJ3/y;->k()Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-nez p2, :cond_1

    .line 74
    .line 75
    invoke-virtual {v1}, LJ3/e;->l()LJ3/a;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    goto :goto_1

    .line 80
    :cond_1
    invoke-virtual {v1}, LJ3/e;->k()LG3/k;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    :goto_1
    iget-object v0, p0, LJ3/b;->b:LI3/f;

    .line 85
    .line 86
    invoke-virtual {v0}, LI3/f;->e()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_2

    .line 91
    .line 92
    iget-object v0, p0, LJ3/b;->b:LI3/f;

    .line 93
    .line 94
    invoke-virtual {v0}, LI3/f;->b()Ljava/lang/Iterable;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_2

    .line 107
    .line 108
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    check-cast v1, LJ3/g;

    .line 113
    .line 114
    invoke-virtual {v1, p1, p3, p2}, LJ3/g;->d(LG3/f;LG3/c;LG3/k;)LG3/k;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    goto :goto_2

    .line 119
    :cond_2
    return-object p2

    .line 120
    :catch_0
    move-exception p2

    .line 121
    invoke-virtual {p1}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-static {p2}, La4/h;->o(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    const/4 v0, 0x0

    .line 130
    invoke-static {p1, p2, p3, v0}, LM3/b;->B(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/c;LO3/s;)LM3/b;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    throw p1

    .line 135
    :catch_1
    move-exception p1

    .line 136
    new-instance p2, LK3/f;

    .line 137
    .line 138
    invoke-direct {p2, p1}, LK3/f;-><init>(Ljava/lang/NoClassDefFoundError;)V

    .line 139
    .line 140
    .line 141
    return-object p2
.end method

.method public x0(LG3/g;LG3/j;LG3/c;)LG3/k;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/j;",
            "LG3/c;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1, p3}, LJ3/b;->m(LG3/g;LG3/c;)LJ3/y;

    .line 3
    .line 4
    .line 5
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {p0, p1, p3}, LJ3/f;->A0(LG3/g;LG3/c;)LJ3/e;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v3, v1}, LJ3/e;->D(LJ3/y;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1, p3, v3}, LJ3/f;->r0(LG3/g;LG3/c;LJ3/e;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1, p3, v3}, LJ3/f;->u0(LG3/g;LG3/c;LJ3/e;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1, p3, v3}, LJ3/f;->q0(LG3/g;LG3/c;LJ3/e;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, p3, v3}, LJ3/f;->s0(LG3/g;LG3/c;LJ3/e;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3}, LG3/c;->s()LH3/e$a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    const-string v1, "build"

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v1, p1, LH3/e$a;->a:Ljava/lang/String;

    .line 39
    .line 40
    :goto_0
    invoke-virtual {p3, v1, v0}, LG3/c;->q(Ljava/lang/String;[Ljava/lang/Class;)LO3/i;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {v2}, LI3/i;->b()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0}, LO3/i;->M()Ljava/lang/reflect/Method;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    sget-object v5, LG3/q;->p:LG3/q;

    .line 57
    .line 58
    invoke-virtual {v2, v5}, LI3/i;->T(LG3/q;)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    invoke-static {v4, v5}, La4/h;->g(Ljava/lang/reflect/Member;Z)V

    .line 63
    .line 64
    .line 65
    :cond_1
    invoke-virtual {v3, v0, p1}, LJ3/e;->C(LO3/i;LH3/e$a;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, LJ3/b;->b:LI3/f;

    .line 69
    .line 70
    invoke-virtual {p1}, LI3/f;->e()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_2

    .line 75
    .line 76
    iget-object p1, p0, LJ3/b;->b:LI3/f;

    .line 77
    .line 78
    invoke-virtual {p1}, LI3/f;->b()Ljava/lang/Iterable;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_2

    .line 91
    .line 92
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, LJ3/g;

    .line 97
    .line 98
    invoke-virtual {v0, v2, p3, v3}, LJ3/g;->j(LG3/f;LG3/c;LJ3/e;)LJ3/e;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    goto :goto_1

    .line 103
    :cond_2
    invoke-virtual {v3, p2, v1}, LJ3/e;->m(LG3/j;Ljava/lang/String;)LG3/k;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object p2, p0, LJ3/b;->b:LI3/f;

    .line 108
    .line 109
    invoke-virtual {p2}, LI3/f;->e()Z

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    if-eqz p2, :cond_3

    .line 114
    .line 115
    iget-object p2, p0, LJ3/b;->b:LI3/f;

    .line 116
    .line 117
    invoke-virtual {p2}, LI3/f;->b()Ljava/lang/Iterable;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_3

    .line 130
    .line 131
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, LJ3/g;

    .line 136
    .line 137
    invoke-virtual {v0, v2, p3, p1}, LJ3/g;->d(LG3/f;LG3/c;LG3/k;)LG3/k;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    goto :goto_2

    .line 142
    :cond_3
    return-object p1

    .line 143
    :catch_0
    move-exception p2

    .line 144
    invoke-virtual {p1}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-static {p2}, La4/h;->o(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-static {p1, p2, p3, v0}, LM3/b;->B(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/c;LO3/s;)LM3/b;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    throw p1

    .line 157
    :catch_1
    move-exception p1

    .line 158
    new-instance p2, LK3/f;

    .line 159
    .line 160
    invoke-direct {p2, p1}, LK3/f;-><init>(Ljava/lang/NoClassDefFoundError;)V

    .line 161
    .line 162
    .line 163
    return-object p2
.end method

.method public y0(LG3/g;LG3/j;LG3/c;)LG3/k;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/j;",
            "LG3/c;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p1, p3}, LJ3/f;->A0(LG3/g;LG3/c;)LJ3/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, p1, p3}, LJ3/b;->m(LG3/g;LG3/c;)LJ3/y;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, LJ3/e;->D(LJ3/y;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1, p3, v0}, LJ3/f;->r0(LG3/g;LG3/c;LJ3/e;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "initCause"

    .line 20
    .line 21
    sget-object v2, LJ3/f;->j:[Ljava/lang/Class;

    .line 22
    .line 23
    invoke-virtual {p3, v1, v2}, LG3/c;->q(Ljava/lang/String;[Ljava/lang/Class;)LO3/i;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    new-instance v3, LG3/y;

    .line 34
    .line 35
    const-string v4, "cause"

    .line 36
    .line 37
    invoke-direct {v3, v4}, LG3/y;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v2, v1, v3}, La4/y;->Q(LI3/i;LO3/h;LG3/y;)La4/y;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-virtual {v1, v3}, LO3/i;->E(I)LG3/j;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p0, p1, p3, v2, v1}, LJ3/f;->C0(LG3/g;LG3/c;LO3/s;LG3/j;)LJ3/v;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_0

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    invoke-virtual {v0, p1, v1}, LJ3/e;->i(LJ3/v;Z)V

    .line 57
    .line 58
    .line 59
    :cond_0
    const-string p1, "localizedMessage"

    .line 60
    .line 61
    invoke-virtual {v0, p1}, LJ3/e;->g(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string p1, "suppressed"

    .line 65
    .line 66
    invoke-virtual {v0, p1}, LJ3/e;->g(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, LJ3/b;->b:LI3/f;

    .line 70
    .line 71
    invoke-virtual {p1}, LI3/f;->e()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    iget-object p1, p0, LJ3/b;->b:LI3/f;

    .line 78
    .line 79
    invoke-virtual {p1}, LI3/f;->b()Ljava/lang/Iterable;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_1

    .line 92
    .line 93
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, LJ3/g;

    .line 98
    .line 99
    invoke-virtual {v1, p2, p3, v0}, LJ3/g;->j(LG3/f;LG3/c;LJ3/e;)LJ3/e;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    goto :goto_0

    .line 104
    :cond_1
    invoke-virtual {v0}, LJ3/e;->k()LG3/k;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    instance-of v0, p1, LJ3/c;

    .line 109
    .line 110
    if-eqz v0, :cond_2

    .line 111
    .line 112
    new-instance v0, LL3/J;

    .line 113
    .line 114
    check-cast p1, LJ3/c;

    .line 115
    .line 116
    invoke-direct {v0, p1}, LL3/J;-><init>(LJ3/c;)V

    .line 117
    .line 118
    .line 119
    move-object p1, v0

    .line 120
    :cond_2
    iget-object v0, p0, LJ3/b;->b:LI3/f;

    .line 121
    .line 122
    invoke-virtual {v0}, LI3/f;->e()Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    iget-object v0, p0, LJ3/b;->b:LI3/f;

    .line 129
    .line 130
    invoke-virtual {v0}, LI3/f;->b()Ljava/lang/Iterable;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_3

    .line 143
    .line 144
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, LJ3/g;

    .line 149
    .line 150
    invoke-virtual {v1, p2, p3, p1}, LJ3/g;->d(LG3/f;LG3/c;LG3/k;)LG3/k;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    goto :goto_1

    .line 155
    :cond_3
    return-object p1
.end method

.method public z0(LG3/g;LG3/c;LO3/h;)LJ3/u;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const/4 v1, 0x1

    .line 2
    const/4 v2, 0x0

    .line 3
    instance-of v3, p3, LO3/i;

    .line 4
    .line 5
    if-eqz v3, :cond_0

    .line 6
    .line 7
    move-object v3, p3

    .line 8
    check-cast v3, LO3/i;

    .line 9
    .line 10
    invoke-virtual {v3, v2}, LO3/i;->E(I)LG3/j;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    invoke-virtual {v3, v1}, LO3/i;->E(I)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, p1, p3, v1}, LJ3/b;->k0(LG3/g;LO3/h;LG3/j;)LG3/j;

    .line 19
    .line 20
    .line 21
    move-result-object v8

    .line 22
    new-instance v9, LG3/d$b;

    .line 23
    .line 24
    invoke-virtual {p3}, LO3/a;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, LG3/y;->a(Ljava/lang/String;)LG3/y;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v4, 0x0

    .line 33
    sget-object v6, LG3/x;->i:LG3/x;

    .line 34
    .line 35
    move-object v1, v9

    .line 36
    move-object v3, v8

    .line 37
    move-object v5, p3

    .line 38
    invoke-direct/range {v1 .. v6}, LG3/d$b;-><init>(LG3/y;LG3/j;LG3/y;LO3/h;LG3/x;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    instance-of v3, p3, LO3/f;

    .line 43
    .line 44
    if-eqz v3, :cond_6

    .line 45
    .line 46
    move-object v1, p3

    .line 47
    check-cast v1, LO3/f;

    .line 48
    .line 49
    invoke-virtual {v1}, LO3/f;->h()LG3/j;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p0, p1, p3, v1}, LJ3/b;->k0(LG3/g;LO3/h;LG3/j;)LG3/j;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3}, LG3/j;->P()LG3/j;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-virtual {v3}, LG3/j;->G()LG3/j;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    new-instance v9, LG3/d$b;

    .line 66
    .line 67
    invoke-virtual {p3}, LO3/a;->getName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-static {v1}, LG3/y;->a(Ljava/lang/String;)LG3/y;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const/4 v4, 0x0

    .line 76
    sget-object v6, LG3/x;->i:LG3/x;

    .line 77
    .line 78
    move-object v1, v9

    .line 79
    move-object v5, p3

    .line 80
    invoke-direct/range {v1 .. v6}, LG3/d$b;-><init>(LG3/y;LG3/j;LG3/y;LO3/h;LG3/x;)V

    .line 81
    .line 82
    .line 83
    move-object v3, v8

    .line 84
    :goto_0
    invoke-virtual {p0, p1, p3}, LJ3/b;->e0(LG3/g;LO3/a;)LG3/p;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-nez v2, :cond_1

    .line 89
    .line 90
    invoke-virtual {v7}, LG3/j;->T()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    check-cast v2, LG3/p;

    .line 95
    .line 96
    :cond_1
    if-nez v2, :cond_3

    .line 97
    .line 98
    invoke-virtual {p1, v7, v1}, LG3/g;->O(LG3/j;LG3/d;)LG3/p;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    :cond_2
    :goto_1
    move-object v4, v2

    .line 103
    goto :goto_2

    .line 104
    :cond_3
    instance-of v4, v2, LJ3/j;

    .line 105
    .line 106
    if-eqz v4, :cond_2

    .line 107
    .line 108
    check-cast v2, LJ3/j;

    .line 109
    .line 110
    invoke-interface {v2, p1, v1}, LJ3/j;->a(LG3/g;LG3/d;)LG3/p;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    goto :goto_1

    .line 115
    :goto_2
    invoke-virtual {p0, p1, p3}, LJ3/b;->b0(LG3/g;LO3/a;)LG3/k;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    if-nez v2, :cond_4

    .line 120
    .line 121
    invoke-virtual {v3}, LG3/j;->T()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    check-cast v2, LG3/k;

    .line 126
    .line 127
    :cond_4
    if-eqz v2, :cond_5

    .line 128
    .line 129
    invoke-virtual {p1, v2, v1, v3}, LG3/g;->g0(LG3/k;LG3/d;LG3/j;)LG3/k;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    move-object v5, v0

    .line 134
    goto :goto_3

    .line 135
    :cond_5
    move-object v5, v2

    .line 136
    :goto_3
    invoke-virtual {v3}, LG3/j;->S()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    move-object v6, v0

    .line 141
    check-cast v6, LS3/e;

    .line 142
    .line 143
    new-instance v7, LJ3/u;

    .line 144
    .line 145
    move-object v0, v7

    .line 146
    move-object v2, p3

    .line 147
    invoke-direct/range {v0 .. v6}, LJ3/u;-><init>(LG3/d;LO3/h;LG3/j;LG3/p;LG3/k;LS3/e;)V

    .line 148
    .line 149
    .line 150
    return-object v7

    .line 151
    :cond_6
    invoke-virtual {p2}, LG3/c;->E()LG3/j;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    new-array v1, v1, [Ljava/lang/Object;

    .line 160
    .line 161
    aput-object v4, v1, v2

    .line 162
    .line 163
    const-string v2, "Unrecognized mutator type for any setter: %s"

    .line 164
    .line 165
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-virtual {p1, v3, v1}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, LJ3/u;

    .line 174
    .line 175
    return-object v0
.end method
