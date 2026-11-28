.class public final LRi/v;
.super LRi/L;
.source "MusicApp"


# static fields
.field public static final synthetic v:I


# instance fields
.field public final n:LEi/e;

.field public final o:LUi/g;

.field public final p:Z

.field public final q:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/List<",
            "LEi/d;",
            ">;>;"
        }
    .end annotation
.end field

.field public final r:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;>;"
        }
    .end annotation
.end field

.field public final s:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;>;"
        }
    .end annotation
.end field

.field public final t:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/Map<",
            "Ldj/f;",
            "LUi/n;",
            ">;>;"
        }
    .end annotation
.end field

.field public final u:Ltj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/h<",
            "Ldj/f;",
            "LEi/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQi/i;LEi/e;LUi/g;ZLRi/v;)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ownerDescriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "jClass"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p5}, LRi/L;-><init>(LQi/i;LRi/v;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, LRi/v;->n:LEi/e;

    .line 20
    .line 21
    iput-object p3, p0, LRi/v;->o:LUi/g;

    .line 22
    .line 23
    iput-boolean p4, p0, LRi/v;->p:Z

    .line 24
    .line 25
    iget-object p2, p1, LQi/i;->a:LQi/c;

    .line 26
    .line 27
    iget-object p2, p2, LQi/c;->a:Ltj/c;

    .line 28
    .line 29
    new-instance p3, LQi/b;

    .line 30
    .line 31
    invoke-direct {p3, p1, p0}, LQi/b;-><init>(LQi/i;LRi/v;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    new-instance p4, Ltj/c$h;

    .line 38
    .line 39
    invoke-direct {p4, p2, p3}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 40
    .line 41
    .line 42
    iput-object p4, p0, LRi/v;->q:Ltj/i;

    .line 43
    .line 44
    new-instance p3, LBi/j;

    .line 45
    .line 46
    const/4 p4, 0x1

    .line 47
    invoke-direct {p3, p0, p4}, LBi/j;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    new-instance p4, Ltj/c$h;

    .line 54
    .line 55
    invoke-direct {p4, p2, p3}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 56
    .line 57
    .line 58
    iput-object p4, p0, LRi/v;->r:Ltj/i;

    .line 59
    .line 60
    new-instance p3, LRi/o;

    .line 61
    .line 62
    const/4 p4, 0x0

    .line 63
    invoke-direct {p3, p1, p0, p4}, LRi/o;-><init>(Ljava/lang/Object;Lnj/m;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    new-instance p4, Ltj/c$h;

    .line 70
    .line 71
    invoke-direct {p4, p2, p3}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 72
    .line 73
    .line 74
    iput-object p4, p0, LRi/v;->s:Ltj/i;

    .line 75
    .line 76
    new-instance p3, LBi/n;

    .line 77
    .line 78
    const/4 p4, 0x1

    .line 79
    invoke-direct {p3, p0, p4}, LBi/n;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    new-instance p4, Ltj/c$h;

    .line 86
    .line 87
    invoke-direct {p4, p2, p3}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 88
    .line 89
    .line 90
    iput-object p4, p0, LRi/v;->t:Ltj/i;

    .line 91
    .line 92
    new-instance p3, LRi/p;

    .line 93
    .line 94
    invoke-direct {p3, p1, p0}, LRi/p;-><init>(LQi/i;LRi/v;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, p3}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iput-object p1, p0, LRi/v;->u:Ltj/h;

    .line 102
    .line 103
    return-void
.end method

.method public static A(LEi/a0;LEi/v;Ljava/util/AbstractCollection;)LEi/a0;
    .locals 2

    .line 1
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, LEi/a0;

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    invoke-interface {v0}, LEi/v;->q0()LEi/v;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    invoke-static {v0, p1}, LRi/v;->D(LEi/v;LEi/v;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-interface {p0}, LEi/v;->F0()LEi/v$a;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-interface {p0}, LEi/v$a;->f()LEi/v$a;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p0}, LEi/v$a;->build()LEi/v;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    check-cast p0, LEi/a0;

    .line 58
    .line 59
    :cond_2
    :goto_0
    return-object p0
.end method

.method public static B(LEi/a0;)LEi/a0;
    .locals 5

    .line 1
    invoke-interface {p0}, LEi/a;->g()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getValueParameters(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LEi/n0;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v0, :cond_5

    .line 18
    .line 19
    invoke-interface {v0}, LEi/m0;->getType()Luj/z;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3}, Luj/z;->n0()Luj/Y;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v3}, Luj/Y;->d()LEi/h;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    invoke-static {v3}, Lkj/d;->h(LEi/k;)Ldj/d;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Ldj/d;->d()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-object v3, v2

    .line 45
    :goto_0
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-virtual {v3}, Ldj/d;->g()Ldj/c;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object v3, v2

    .line 53
    :goto_1
    sget-object v4, LBi/s;->g:Ldj/c;

    .line 54
    .line 55
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    move-object v0, v2

    .line 63
    :goto_2
    if-nez v0, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    invoke-interface {p0}, LEi/v;->F0()LEi/v$a;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-interface {p0}, LEi/a;->g()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p0}, Lbi/v;->W(Ljava/util/List;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-interface {v2, p0}, LEi/v$a;->a(Ljava/util/List;)LEi/v$a;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-interface {v0}, LEi/m0;->getType()Luj/z;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Luj/z;->y()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const/4 v1, 0x0

    .line 94
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Luj/d0;

    .line 99
    .line 100
    invoke-interface {v0}, Luj/d0;->getType()Luj/z;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {p0, v0}, LEi/v$a;->n(Luj/z;)LEi/v$a;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-interface {p0}, LEi/v$a;->build()LEi/v;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    check-cast p0, LEi/a0;

    .line 113
    .line 114
    move-object v0, p0

    .line 115
    check-cast v0, LHi/X;

    .line 116
    .line 117
    if-eqz v0, :cond_4

    .line 118
    .line 119
    const/4 v1, 0x1

    .line 120
    iput-boolean v1, v0, LHi/D;->X:Z

    .line 121
    .line 122
    :cond_4
    return-object p0

    .line 123
    :cond_5
    :goto_3
    return-object v2
.end method

.method public static D(LEi/v;LEi/v;)Z
    .locals 3

    .line 1
    sget-object v0, Lgj/l;->e:Lgj/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, p0, v1}, Lgj/l;->n(LEi/a;LEi/a;Z)Lgj/l$c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lgj/l$c;->b()Lgj/l$c$a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v2, "getResult(...)"

    .line 13
    .line 14
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object v2, Lgj/l$c$a;->OVERRIDABLE:Lgj/l$c$a;

    .line 18
    .line 19
    if-ne v0, v2, :cond_0

    .line 20
    .line 21
    invoke-static {p1, p0}, LNi/t$a;->a(LEi/a;LEi/a;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-nez p0, :cond_0

    .line 26
    .line 27
    return v1

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public static E(LEi/a0;LEi/a0;)Z
    .locals 2

    .line 1
    sget v0, LNi/d;->l:I

    .line 2
    .line 3
    const-string v0, "<this>"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ldj/f;->e()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "removeAt"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {p0}, LWi/y;->b(LEi/a;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, LNi/K;->g:LNi/K$a$a;

    .line 29
    .line 30
    iget-object v1, v1, LNi/K$a$a;->e:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    invoke-interface {p1}, LEi/v;->a()LEi/v;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :cond_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1, p0}, LRi/v;->D(LEi/v;LEi/v;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0
.end method

.method public static F(LEi/U;Ljava/lang/String;Loi/l;)LEi/a0;
    .locals 4

    .line 1
    invoke-static {p1}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Iterable;

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    const/4 v0, 0x0

    .line 20
    if-eqz p2, :cond_4

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    check-cast p2, LEi/a0;

    .line 27
    .line 28
    invoke-interface {p2}, LEi/a;->g()Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    sget-object v1, Lvj/d;->a:Lvj/o;

    .line 40
    .line 41
    invoke-interface {p2}, LEi/a;->getReturnType()Luj/z;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-interface {p0}, LEi/m0;->getType()Luj/z;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v1, v2, v3}, Lvj/o;->d(Luj/z;Luj/z;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    :goto_0
    if-eqz v1, :cond_3

    .line 58
    .line 59
    move-object v0, p2

    .line 60
    :cond_3
    :goto_1
    if-eqz v0, :cond_0

    .line 61
    .line 62
    :cond_4
    return-object v0
.end method

.method public static H(LEi/U;Loi/l;)LEi/a0;
    .locals 5

    .line 1
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ldj/f;->e()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "asString(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LNi/A;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/lang/Iterable;

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/4 v1, 0x0

    .line 37
    if-eqz v0, :cond_5

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, LEi/a0;

    .line 44
    .line 45
    invoke-interface {v0}, LEi/a;->g()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const/4 v3, 0x1

    .line 54
    if-eq v2, v3, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-interface {v0}, LEi/a;->getReturnType()Luj/z;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    if-nez v2, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    sget-object v3, LBi/m;->e:Ldj/f;

    .line 65
    .line 66
    sget-object v3, LBi/s$a;->d:Ldj/d;

    .line 67
    .line 68
    invoke-static {v2, v3}, LBi/m;->E(Luj/z;Ldj/d;)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-nez v2, :cond_3

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    sget-object v2, Lvj/d;->a:Lvj/o;

    .line 76
    .line 77
    invoke-interface {v0}, LEi/a;->g()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    const-string v4, "getValueParameters(...)"

    .line 82
    .line 83
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v3}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    check-cast v3, LEi/n0;

    .line 91
    .line 92
    invoke-interface {v3}, LEi/m0;->getType()Luj/z;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-interface {p0}, LEi/m0;->getType()Luj/z;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v2, v3, v4}, Lvj/o;->c(Luj/z;Luj/z;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_4

    .line 105
    .line 106
    move-object v1, v0

    .line 107
    :cond_4
    :goto_0
    if-eqz v1, :cond_0

    .line 108
    .line 109
    :cond_5
    return-object v1
.end method

.method public static K(LEi/a0;LEi/v;)Z
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p0, v0}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-interface {p1}, LEi/v;->a()LEi/v;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "getOriginal(...)"

    .line 11
    .line 12
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v2, v0}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-static {p0, p1}, LRi/v;->D(LEi/v;LEi/v;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_0

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return p0
.end method


# virtual methods
.method public final C(LEi/U;Loi/l;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LEi/U;",
            "Loi/l<",
            "-",
            "Ldj/f;",
            "+",
            "Ljava/util/Collection<",
            "+",
            "LEi/a0;",
            ">;>;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LN5/b0;->g(LEi/U;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, LRi/v;->G(LEi/U;Loi/l;)LEi/a0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p1, p2}, LRi/v;->H(LEi/U;Loi/l;)LEi/a0;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-interface {p1}, LEi/o0;->N()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    if-eqz p2, :cond_3

    .line 27
    .line 28
    invoke-interface {p2}, LEi/A;->p()LEi/B;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p0}, LEi/A;->p()LEi/B;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-ne p1, p0, :cond_3

    .line 37
    .line 38
    :goto_0
    const/4 p0, 0x1

    .line 39
    return p0

    .line 40
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public final G(LEi/U;Loi/l;)LEi/a0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LEi/U;",
            "Loi/l<",
            "-",
            "Ldj/f;",
            "+",
            "Ljava/util/Collection<",
            "+",
            "LEi/a0;",
            ">;>;)",
            "LEi/a0;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, LEi/U;->getGetter()LHi/U;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, LNi/J;->b(LEi/b;)LEi/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LEi/V;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v1

    .line 16
    :goto_0
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-static {v0}, LBi/m;->A(LEi/k;)Z

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lkj/d;->k(LEi/b;)LEi/b;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    sget-object v3, LNi/i;->a:LNi/i;

    .line 26
    .line 27
    invoke-static {v2, v3}, Lkj/d;->b(LEi/b;Loi/l;)LEi/b;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    sget-object v3, LNi/h;->a:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-static {v2}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ldj/f;

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v2}, Ldj/f;->e()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :cond_2
    :goto_1
    if-eqz v1, :cond_3

    .line 53
    .line 54
    iget-object p0, p0, LRi/v;->n:LEi/e;

    .line 55
    .line 56
    invoke-static {p0, v0}, LNi/J;->d(LEi/e;LEi/b;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-nez p0, :cond_3

    .line 61
    .line 62
    invoke-static {p1, v1, p2}, LRi/v;->F(LEi/U;Ljava/lang/String;Loi/l;)LEi/a0;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_3
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p0}, Ldj/f;->e()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string v0, "asString(...)"

    .line 76
    .line 77
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-static {p0}, LNi/A;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {p1, p0, p2}, LRi/v;->F(LEi/U;Ljava/lang/String;Loi/l;)LEi/a0;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0
.end method

.method public final I(Ldj/f;)Ljava/util/LinkedHashSet;
    .locals 3

    .line 1
    invoke-virtual {p0}, LRi/v;->z()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Iterable;

    .line 6
    .line 7
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Luj/z;

    .line 27
    .line 28
    invoke-virtual {v1}, Luj/z;->l()Lnj/l;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, LMi/c;->WHEN_GET_SUPER_MEMBERS:LMi/c;

    .line 33
    .line 34
    invoke-interface {v1, p1, v2}, Lnj/l;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/Iterable;

    .line 39
    .line 40
    invoke-static {v1, v0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    return-object v0
.end method

.method public final J(Ldj/f;)Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            ")",
            "Ljava/util/Set<",
            "LEi/U;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LRi/v;->z()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Iterable;

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Luj/z;

    .line 27
    .line 28
    invoke-virtual {v1}, Luj/z;->l()Lnj/l;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, LMi/c;->WHEN_GET_SUPER_MEMBERS:LMi/c;

    .line 33
    .line 34
    invoke-interface {v1, p1, v2}, Lnj/l;->b(Ldj/f;LMi/c;)Ljava/util/Collection;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/Iterable;

    .line 39
    .line 40
    new-instance v2, Ljava/util/ArrayList;

    .line 41
    .line 42
    const/16 v3, 0xa

    .line 43
    .line 44
    invoke-static {v1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, LEi/U;

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_0
    invoke-static {v2, v0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-static {v0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method

.method public final L(LEi/a0;)Z
    .locals 10

    .line 1
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getName(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ldj/f;->e()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "asString(...)"

    .line 15
    .line 16
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object v4, LNi/A;->a:Ldj/c;

    .line 20
    .line 21
    const-string v4, "get"

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-static {v2, v4, v5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    const/4 v7, 0x0

    .line 29
    const-string v8, "is"

    .line 30
    .line 31
    const-string v9, "set"

    .line 32
    .line 33
    if-nez v6, :cond_2

    .line 34
    .line 35
    invoke-static {v2, v8, v5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-static {v2, v9, v5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    const/4 v2, 0x4

    .line 49
    invoke-static {v0, v9, v7, v2}, LB3/h;->q(Ldj/f;Ljava/lang/String;Ljava/lang/String;I)Ldj/f;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-static {v0, v9, v8, v2}, LB3/h;->q(Ldj/f;Ljava/lang/String;Ljava/lang/String;I)Ldj/f;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    filled-new-array {v4, v0}, [Ldj/f;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v0}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    sget-object v2, LNi/h;->b:Ljava/util/LinkedHashMap;

    .line 67
    .line 68
    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Ljava/util/List;

    .line 73
    .line 74
    if-nez v0, :cond_4

    .line 75
    .line 76
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    :goto_0
    const/16 v2, 0xc

    .line 80
    .line 81
    invoke-static {v0, v4, v7, v2}, LB3/h;->q(Ldj/f;Ljava/lang/String;Ljava/lang/String;I)Ldj/f;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    if-nez v2, :cond_3

    .line 86
    .line 87
    const/16 v2, 0x8

    .line 88
    .line 89
    invoke-static {v0, v8, v7, v2}, LB3/h;->q(Ldj/f;Ljava/lang/String;Ljava/lang/String;I)Ldj/f;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    :cond_3
    invoke-static {v2}, Lbi/o;->u(Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    :cond_4
    :goto_1
    check-cast v0, Ljava/lang/Iterable;

    .line 98
    .line 99
    instance-of v2, v0, Ljava/util/Collection;

    .line 100
    .line 101
    if-eqz v2, :cond_5

    .line 102
    .line 103
    move-object v2, v0

    .line 104
    check-cast v2, Ljava/util/Collection;

    .line 105
    .line 106
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_5

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    :cond_6
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_9

    .line 122
    .line 123
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    check-cast v2, Ldj/f;

    .line 128
    .line 129
    invoke-virtual {p0, v2}, LRi/v;->J(Ldj/f;)Ljava/util/Set;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Ljava/lang/Iterable;

    .line 134
    .line 135
    instance-of v4, v2, Ljava/util/Collection;

    .line 136
    .line 137
    if-eqz v4, :cond_7

    .line 138
    .line 139
    move-object v4, v2

    .line 140
    check-cast v4, Ljava/util/Collection;

    .line 141
    .line 142
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    if-eqz v4, :cond_7

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_7
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    :cond_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    if-eqz v4, :cond_6

    .line 158
    .line 159
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    check-cast v4, LEi/U;

    .line 164
    .line 165
    new-instance v6, LRi/r;

    .line 166
    .line 167
    invoke-direct {v6, p1, p0}, LRi/r;-><init>(LEi/a0;LRi/v;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v4, v6}, LRi/v;->C(LEi/U;Loi/l;)Z

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    if-eqz v6, :cond_8

    .line 175
    .line 176
    invoke-interface {v4}, LEi/o0;->N()Z

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    if-nez v4, :cond_1a

    .line 181
    .line 182
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v4}, Ldj/f;->e()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v4, v9, v5}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 194
    .line 195
    .line 196
    move-result v4

    .line 197
    if-nez v4, :cond_8

    .line 198
    .line 199
    goto/16 :goto_8

    .line 200
    .line 201
    :cond_9
    :goto_3
    sget-object v0, LNi/K;->a:Ljava/util/ArrayList;

    .line 202
    .line 203
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    sget-object v2, LNi/K;->k:Ljava/util/LinkedHashMap;

    .line 211
    .line 212
    invoke-virtual {v2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Ldj/f;

    .line 217
    .line 218
    if-nez v0, :cond_a

    .line 219
    .line 220
    goto :goto_5

    .line 221
    :cond_a
    invoke-virtual {p0, v0}, LRi/v;->I(Ldj/f;)Ljava/util/LinkedHashSet;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    new-instance v3, Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    :cond_b
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 235
    .line 236
    .line 237
    move-result v4

    .line 238
    if-eqz v4, :cond_c

    .line 239
    .line 240
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    move-object v6, v4

    .line 245
    check-cast v6, LEi/a0;

    .line 246
    .line 247
    const-string v7, "<this>"

    .line 248
    .line 249
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-static {v6}, LNi/J;->b(LEi/b;)LEi/b;

    .line 253
    .line 254
    .line 255
    move-result-object v6

    .line 256
    if-eqz v6, :cond_b

    .line 257
    .line 258
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_c
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    if-eqz v2, :cond_d

    .line 267
    .line 268
    goto :goto_5

    .line 269
    :cond_d
    invoke-interface {p1}, LEi/v;->F0()LEi/v$a;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    invoke-interface {v2, v0}, LEi/v$a;->o(Ldj/f;)LEi/v$a;

    .line 274
    .line 275
    .line 276
    invoke-interface {v2}, LEi/v$a;->r()LEi/v$a;

    .line 277
    .line 278
    .line 279
    invoke-interface {v2}, LEi/v$a;->j()LEi/v$a;

    .line 280
    .line 281
    .line 282
    invoke-interface {v2}, LEi/v$a;->build()LEi/v;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    check-cast v0, LEi/a0;

    .line 290
    .line 291
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 292
    .line 293
    .line 294
    move-result v2

    .line 295
    if-eqz v2, :cond_e

    .line 296
    .line 297
    goto :goto_5

    .line 298
    :cond_e
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    :cond_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    if-eqz v3, :cond_10

    .line 307
    .line 308
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    check-cast v3, LEi/a0;

    .line 313
    .line 314
    invoke-static {v3, v0}, LRi/v;->E(LEi/a0;LEi/a0;)Z

    .line 315
    .line 316
    .line 317
    move-result v3

    .line 318
    if-eqz v3, :cond_f

    .line 319
    .line 320
    goto/16 :goto_8

    .line 321
    .line 322
    :cond_10
    :goto_5
    sget v0, LNi/g;->l:I

    .line 323
    .line 324
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-static {v0}, LNi/g;->b(Ldj/f;)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-nez v0, :cond_11

    .line 336
    .line 337
    goto :goto_7

    .line 338
    :cond_11
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {p0, v0}, LRi/v;->I(Ldj/f;)Ljava/util/LinkedHashSet;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    new-instance v2, Ljava/util/ArrayList;

    .line 350
    .line 351
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 352
    .line 353
    .line 354
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    :cond_12
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    if-eqz v3, :cond_13

    .line 363
    .line 364
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    check-cast v3, LEi/a0;

    .line 369
    .line 370
    invoke-static {v3}, LNi/g;->a(LEi/v;)LEi/v;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    if-eqz v3, :cond_12

    .line 375
    .line 376
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    goto :goto_6

    .line 380
    :cond_13
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    if-eqz v0, :cond_14

    .line 385
    .line 386
    goto :goto_7

    .line 387
    :cond_14
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    :cond_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 392
    .line 393
    .line 394
    move-result v2

    .line 395
    if-eqz v2, :cond_16

    .line 396
    .line 397
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    check-cast v2, LEi/v;

    .line 402
    .line 403
    invoke-static {p1, v2}, LRi/v;->K(LEi/a0;LEi/v;)Z

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    if-eqz v2, :cond_15

    .line 408
    .line 409
    goto :goto_8

    .line 410
    :cond_16
    :goto_7
    invoke-static {p1}, LRi/v;->B(LEi/a0;)LEi/a0;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    if-nez v0, :cond_17

    .line 415
    .line 416
    goto :goto_9

    .line 417
    :cond_17
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 418
    .line 419
    .line 420
    move-result-object p1

    .line 421
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {p0, p1}, LRi/v;->I(Ldj/f;)Ljava/util/LinkedHashSet;

    .line 425
    .line 426
    .line 427
    move-result-object p0

    .line 428
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 429
    .line 430
    .line 431
    move-result p1

    .line 432
    if-eqz p1, :cond_18

    .line 433
    .line 434
    goto :goto_9

    .line 435
    :cond_18
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 436
    .line 437
    .line 438
    move-result-object p0

    .line 439
    :cond_19
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 440
    .line 441
    .line 442
    move-result p1

    .line 443
    if-eqz p1, :cond_1b

    .line 444
    .line 445
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object p1

    .line 449
    check-cast p1, LEi/a0;

    .line 450
    .line 451
    invoke-interface {p1}, LEi/v;->isSuspend()Z

    .line 452
    .line 453
    .line 454
    move-result v1

    .line 455
    if-eqz v1, :cond_19

    .line 456
    .line 457
    invoke-static {v0, p1}, LRi/v;->D(LEi/v;LEi/v;)Z

    .line 458
    .line 459
    .line 460
    move-result p1

    .line 461
    if-eqz p1, :cond_19

    .line 462
    .line 463
    :cond_1a
    :goto_8
    return v5

    .line 464
    :cond_1b
    :goto_9
    const/4 p0, 0x1

    .line 465
    return p0
.end method

.method public final M(Ldj/f;LMi/a;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LRi/L;->b:LQi/i;

    .line 12
    .line 13
    iget-object v0, v0, LQi/i;->a:LQi/c;

    .line 14
    .line 15
    iget-object p0, p0, LRi/v;->n:LEi/e;

    .line 16
    .line 17
    iget-object v0, v0, LQi/c;->n:LMi/b;

    .line 18
    .line 19
    invoke-static {v0, p2, p0, p1}, LE1/s;->e(LMi/b;LMi/a;LEi/e;Ldj/f;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final N(Ldj/f;)Ljava/util/ArrayList;
    .locals 2

    .line 1
    iget-object v0, p0, LRi/L;->e:Ltj/i;

    .line 2
    .line 3
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LRi/c;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LRi/c;->e(Ldj/f;)Ljava/util/Collection;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/Iterable;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    const/16 v1, 0xa

    .line 18
    .line 19
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, LUi/q;

    .line 41
    .line 42
    invoke-virtual {p0, v1}, LRi/L;->t(LUi/q;)LPi/e;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-object v0
.end method

.method public final O(Ldj/f;)Ljava/util/ArrayList;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, LRi/v;->I(Ldj/f;)Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    move-object v1, v0

    .line 25
    check-cast v1, LEi/a0;

    .line 26
    .line 27
    const-string v2, "<this>"

    .line 28
    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v1}, LNi/J;->b(LEi/b;)LEi/b;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-static {v1}, LNi/g;->a(LEi/v;)LEi/v;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-object p1
.end method

.method public final b(Ldj/f;LMi/c;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, LRi/v;->M(Ldj/f;LMi/a;)V

    .line 12
    .line 13
    .line 14
    invoke-super {p0, p1, p2}, LRi/L;->b(Ldj/f;LMi/c;)Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final f(Ldj/f;LMi/a;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            "LMi/a;",
            ")",
            "Ljava/util/Collection<",
            "LEi/a0;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, LRi/v;->M(Ldj/f;LMi/a;)V

    .line 12
    .line 13
    .line 14
    invoke-super {p0, p1, p2}, LRi/L;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final g(Ldj/f;LMi/a;)LEi/h;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, LRi/v;->M(Ldj/f;LMi/a;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, LRi/L;->c:LRi/v;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    iget-object p2, p2, LRi/v;->u:Ltj/h;

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    check-cast p2, LEi/e;

    .line 27
    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    return-object p2

    .line 31
    :cond_0
    iget-object p0, p0, LRi/v;->u:Ltj/h;

    .line 32
    .line 33
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, LEi/h;

    .line 38
    .line 39
    return-object p0
.end method

.method public final h(Lnj/d;Lnj/k;)Ljava/util/Set;
    .locals 0

    .line 1
    const-string p2, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LRi/v;->r:Ltj/i;

    .line 7
    .line 8
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/util/Set;

    .line 13
    .line 14
    iget-object p0, p0, LRi/v;->t:Ltj/i;

    .line 15
    .line 16
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Ljava/lang/Iterable;

    .line 27
    .line 28
    invoke-static {p1, p0}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public final i(Lnj/d;Lnj/k;)Ljava/util/Set;
    .locals 4

    .line 1
    const-string v0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRi/v;->n:LEi/e;

    .line 7
    .line 8
    invoke-interface {v0}, LEi/h;->i()Luj/Y;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Luj/Y;->b()Ljava/util/Collection;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "getSupertypes(...)"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    check-cast v1, Ljava/lang/Iterable;

    .line 22
    .line 23
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Luj/z;

    .line 43
    .line 44
    invoke-virtual {v3}, Luj/z;->l()Lnj/l;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v3}, Lnj/l;->a()Ljava/util/Set;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Ljava/lang/Iterable;

    .line 53
    .line 54
    invoke-static {v3, v2}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget-object v1, p0, LRi/L;->e:Ltj/i;

    .line 59
    .line 60
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, LRi/c;

    .line 65
    .line 66
    invoke-interface {v3}, LRi/c;->a()Ljava/util/Set;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    check-cast v3, Ljava/util/Collection;

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 73
    .line 74
    .line 75
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, LRi/c;

    .line 80
    .line 81
    invoke-interface {v1}, LRi/c;->b()Ljava/util/Set;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Ljava/util/Collection;

    .line 86
    .line 87
    invoke-virtual {v2, v1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p1, p2}, LRi/v;->h(Lnj/d;Lnj/k;)Ljava/util/Set;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {v2, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, LRi/L;->b:LQi/i;

    .line 98
    .line 99
    iget-object p1, p0, LQi/i;->a:LQi/c;

    .line 100
    .line 101
    iget-object p1, p1, LQi/c;->x:Llj/d;

    .line 102
    .line 103
    invoke-interface {p1, v0, p0}, Llj/d;->h(LEi/e;LQi/i;)Ljava/util/ArrayList;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {v2, p0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 108
    .line 109
    .line 110
    return-object v2
.end method

.method public final j(Ldj/f;Ljava/util/ArrayList;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "name"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v3, v0, LRi/v;->o:LUi/g;

    .line 13
    .line 14
    invoke-interface {v3}, LUi/g;->l()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    iget-object v4, v0, LRi/v;->n:LEi/e;

    .line 19
    .line 20
    iget-object v5, v0, LRi/L;->b:LQi/i;

    .line 21
    .line 22
    if-eqz v3, :cond_3

    .line 23
    .line 24
    iget-object v3, v0, LRi/L;->e:Ltj/i;

    .line 25
    .line 26
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    check-cast v6, LRi/c;

    .line 31
    .line 32
    invoke-interface {v6, v1}, LRi/c;->f(Ldj/f;)LUi/v;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    if-eqz v6, :cond_3

    .line 37
    .line 38
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-eqz v6, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    :cond_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_2

    .line 54
    .line 55
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    check-cast v7, LEi/a0;

    .line 60
    .line 61
    invoke-interface {v7}, LEi/a;->g()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    if-eqz v7, :cond_1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    :goto_0
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, LRi/c;

    .line 77
    .line 78
    invoke-interface {v3, v1}, LRi/c;->f(Ldj/f;)LUi/v;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v5, v3}, LD1/v;->i(LQi/i;LUi/d;)LQi/f;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-interface {v3}, LUi/s;->getName()Ldj/f;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    iget-object v8, v5, LQi/i;->a:LQi/c;

    .line 94
    .line 95
    iget-object v9, v8, LQi/c;->j:LJi/k;

    .line 96
    .line 97
    invoke-virtual {v9, v3}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    const/4 v10, 0x1

    .line 102
    invoke-static {v4, v6, v7, v9, v10}, LPi/e;->b1(LEi/k;LQi/f;Ldj/f;LTi/a;Z)LPi/e;

    .line 103
    .line 104
    .line 105
    move-result-object v11

    .line 106
    sget-object v6, Luj/l0;->COMMON:Luj/l0;

    .line 107
    .line 108
    const/4 v7, 0x0

    .line 109
    const/4 v9, 0x6

    .line 110
    const/4 v10, 0x0

    .line 111
    invoke-static {v6, v10, v7, v9}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    invoke-interface {v3}, LUi/v;->getType()LUi/w;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    iget-object v7, v5, LQi/i;->d:LSi/d;

    .line 120
    .line 121
    invoke-virtual {v7, v3, v6}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 122
    .line 123
    .line 124
    move-result-object v17

    .line 125
    invoke-virtual {v0}, LRi/v;->p()LEi/X;

    .line 126
    .line 127
    .line 128
    move-result-object v13

    .line 129
    sget-object v14, Lbi/x;->a:Lbi/x;

    .line 130
    .line 131
    sget-object v0, LEi/B;->Companion:LEi/B$a;

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    sget-object v18, LEi/B;->OPEN:LEi/B;

    .line 137
    .line 138
    sget-object v19, LEi/q;->e:LEi/q$h;

    .line 139
    .line 140
    const/16 v20, 0x0

    .line 141
    .line 142
    const/4 v12, 0x0

    .line 143
    move-object v15, v14

    .line 144
    move-object/from16 v16, v14

    .line 145
    .line 146
    invoke-virtual/range {v11 .. v20}, LPi/e;->a1(LHi/W;LEi/X;Ljava/util/List;Ljava/util/List;Ljava/util/List;Luj/z;LEi/B;LEi/r;Ljava/util/Map;)LHi/X;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v11, v10, v10}, LPi/e;->c1(ZZ)V

    .line 150
    .line 151
    .line 152
    iget-object v0, v8, LQi/c;->g:LOi/j$a;

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    :cond_3
    :goto_1
    iget-object v0, v5, LQi/i;->a:LQi/c;

    .line 161
    .line 162
    iget-object v0, v0, LQi/c;->x:Llj/d;

    .line 163
    .line 164
    invoke-interface {v0, v4, v1, v2, v5}, Llj/d;->e(LEi/e;Ldj/f;Ljava/util/ArrayList;LQi/i;)V

    .line 165
    .line 166
    .line 167
    return-void
.end method

.method public final k()LRi/c;
    .locals 2

    .line 1
    new-instance v0, LRi/b;

    .line 2
    .line 3
    sget-object v1, LRi/q;->a:LRi/q;

    .line 4
    .line 5
    iget-object p0, p0, LRi/v;->o:LUi/g;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1}, LRi/b;-><init>(LUi/g;Loi/l;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final m(Ljava/util/LinkedHashSet;Ldj/f;)V
    .locals 11

    .line 1
    const-string v2, "name"

    .line 2
    .line 3
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, LRi/v;->I(Ldj/f;)Ljava/util/LinkedHashSet;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    sget-object v3, LNi/K;->a:Ljava/util/ArrayList;

    .line 11
    .line 12
    sget-object v3, LNi/K;->j:Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-virtual {v3, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-nez v3, :cond_5

    .line 19
    .line 20
    invoke-static {p2}, LNi/g;->b(Ldj/f;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_5

    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, LEi/v;

    .line 48
    .line 49
    invoke-interface {v4}, LEi/v;->isSuspend()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_1

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    :goto_0
    new-instance v3, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_4

    .line 70
    .line 71
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    move-object v5, v4

    .line 76
    check-cast v5, LEi/a0;

    .line 77
    .line 78
    invoke-virtual {p0, v5}, LRi/v;->L(LEi/a0;)Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v5, :cond_3

    .line 83
    .line 84
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    const/4 v2, 0x0

    .line 89
    invoke-virtual {p0, p1, p2, v3, v2}, LRi/v;->w(Ljava/util/LinkedHashSet;Ldj/f;Ljava/util/ArrayList;Z)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_5
    :goto_2
    new-instance v8, LDj/e;

    .line 94
    .line 95
    invoke-direct {v8}, LDj/e;-><init>()V

    .line 96
    .line 97
    .line 98
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 99
    .line 100
    sget-object v5, Lqj/r;->a:Lqj/r$a;

    .line 101
    .line 102
    iget-object v4, p0, LRi/L;->b:LQi/i;

    .line 103
    .line 104
    iget-object v4, v4, LQi/i;->a:LQi/c;

    .line 105
    .line 106
    iget-object v4, v4, LQi/c;->u:Lvj/o;

    .line 107
    .line 108
    iget-object v6, v4, Lvj/o;->e:Lgj/l;

    .line 109
    .line 110
    iget-object v4, p0, LRi/v;->n:LEi/e;

    .line 111
    .line 112
    move-object v1, p2

    .line 113
    invoke-static/range {v1 .. v6}, LL0/a;->t(Ldj/f;Ljava/util/AbstractCollection;Ljava/util/Collection;LEi/e;Lqj/r;Lgj/l;)Ljava/util/LinkedHashSet;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    move-object v10, v2

    .line 118
    new-instance v5, LRi/t;

    .line 119
    .line 120
    move-object v0, v5

    .line 121
    const-string v5, "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;"

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v1, 0x1

    .line 125
    const-class v3, LRi/v;

    .line 126
    .line 127
    const-string v4, "searchMethodsByNameWithoutBuiltinMagic"

    .line 128
    .line 129
    move-object v2, p0

    .line 130
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 131
    .line 132
    .line 133
    move-object v4, p1

    .line 134
    move-object v2, p1

    .line 135
    move-object v1, p2

    .line 136
    move-object v5, v0

    .line 137
    move-object v3, v9

    .line 138
    move-object v0, p0

    .line 139
    invoke-virtual/range {v0 .. v5}, LRi/v;->x(Ldj/f;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;Ljava/util/AbstractSet;Loi/l;)V

    .line 140
    .line 141
    .line 142
    move-object v7, v3

    .line 143
    new-instance v0, LRi/u;

    .line 144
    .line 145
    const-string v5, "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;"

    .line 146
    .line 147
    const/4 v6, 0x0

    .line 148
    const/4 v1, 0x1

    .line 149
    const-class v3, LRi/v;

    .line 150
    .line 151
    const-string v4, "searchMethodsInSupertypesWithoutBuiltinMagic"

    .line 152
    .line 153
    move-object v2, p0

    .line 154
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 155
    .line 156
    .line 157
    move-object v2, p1

    .line 158
    move-object v1, p2

    .line 159
    move-object v5, v0

    .line 160
    move-object v3, v7

    .line 161
    move-object v4, v8

    .line 162
    move-object v0, p0

    .line 163
    invoke-virtual/range {v0 .. v5}, LRi/v;->x(Ldj/f;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;Ljava/util/AbstractSet;Loi/l;)V

    .line 164
    .line 165
    .line 166
    new-instance v3, Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    :cond_6
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v6

    .line 179
    if-eqz v6, :cond_7

    .line 180
    .line 181
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    move-object v7, v6

    .line 186
    check-cast v7, LEi/a0;

    .line 187
    .line 188
    invoke-virtual {p0, v7}, LRi/v;->L(LEi/a0;)Z

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    if-eqz v7, :cond_6

    .line 193
    .line 194
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_7
    invoke-static {v4, v3}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    const/4 v4, 0x1

    .line 203
    invoke-virtual {p0, p1, p2, v3, v4}, LRi/v;->w(Ljava/util/LinkedHashSet;Ldj/f;Ljava/util/ArrayList;Z)V

    .line 204
    .line 205
    .line 206
    return-void
.end method

.method public final n(Ldj/f;Ljava/util/ArrayList;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "name"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v3, v0, LRi/v;->o:LUi/g;

    .line 13
    .line 14
    invoke-interface {v3}, LUi/g;->j()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    iget-object v5, v0, LRi/L;->b:LQi/i;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    iget-object v3, v0, LRi/L;->e:Ltj/i;

    .line 24
    .line 25
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, LRi/c;

    .line 30
    .line 31
    invoke-interface {v3, v1}, LRi/c;->e(Ldj/f;)Ljava/util/Collection;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Ljava/lang/Iterable;

    .line 36
    .line 37
    invoke-static {v3}, Lbi/v;->A0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, LUi/q;

    .line 42
    .line 43
    if-nez v3, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    sget-object v8, LEi/B;->FINAL:LEi/B;

    .line 47
    .line 48
    invoke-static {v5, v3}, LD1/v;->i(LQi/i;LUi/d;)LQi/f;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    invoke-interface {v3}, LUi/r;->getVisibility()LEi/q0;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-static {v6}, LNi/L;->a(LEi/q0;)LEi/r;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    invoke-interface {v3}, LUi/s;->getName()Ldj/f;

    .line 61
    .line 62
    .line 63
    move-result-object v11

    .line 64
    iget-object v6, v5, LQi/i;->a:LQi/c;

    .line 65
    .line 66
    iget-object v6, v6, LQi/c;->j:LJi/k;

    .line 67
    .line 68
    invoke-virtual {v6, v3}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 69
    .line 70
    .line 71
    move-result-object v12

    .line 72
    iget-object v6, v0, LRi/v;->n:LEi/e;

    .line 73
    .line 74
    const/4 v10, 0x0

    .line 75
    const/4 v13, 0x0

    .line 76
    invoke-static/range {v6 .. v13}, LPi/f;->T0(LEi/k;LQi/f;LEi/B;LEi/r;ZLdj/f;LTi/a;Z)LPi/f;

    .line 77
    .line 78
    .line 79
    move-result-object v14

    .line 80
    sget-object v6, LFi/g$a;->a:LFi/g$a$a;

    .line 81
    .line 82
    invoke-static {v14, v6}, Lgj/g;->c(LEi/U;LFi/g;)LHi/U;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {v14, v6, v4, v4, v4}, LHi/T;->Q0(LHi/U;LHi/V;LHi/A;LHi/A;)V

    .line 87
    .line 88
    .line 89
    const-string v7, "<this>"

    .line 90
    .line 91
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v7, v5, LQi/i;->c:Ljava/lang/Object;

    .line 95
    .line 96
    iget-object v8, v5, LQi/i;->a:LQi/c;

    .line 97
    .line 98
    new-instance v9, LQi/j;

    .line 99
    .line 100
    const/4 v10, 0x0

    .line 101
    invoke-direct {v9, v5, v14, v3, v10}, LQi/j;-><init>(LQi/i;LEi/l;LUi/y;I)V

    .line 102
    .line 103
    .line 104
    new-instance v10, LQi/i;

    .line 105
    .line 106
    invoke-direct {v10, v8, v9, v7}, LQi/i;-><init>(LQi/c;LQi/k;Lai/k;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v3, v10}, LRi/L;->l(LUi/q;LQi/i;)Luj/z;

    .line 110
    .line 111
    .line 112
    move-result-object v15

    .line 113
    sget-object v16, Lbi/x;->a:Lbi/x;

    .line 114
    .line 115
    invoke-virtual {v0}, LRi/v;->p()LEi/X;

    .line 116
    .line 117
    .line 118
    move-result-object v17

    .line 119
    const/16 v18, 0x0

    .line 120
    .line 121
    move-object/from16 v19, v16

    .line 122
    .line 123
    invoke-virtual/range {v14 .. v19}, LHi/T;->S0(Luj/z;Ljava/util/List;LEi/X;LHi/W;Ljava/util/List;)V

    .line 124
    .line 125
    .line 126
    iput-object v15, v6, LHi/U;->y:Luj/z;

    .line 127
    .line 128
    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_1
    :goto_0
    invoke-virtual/range {p0 .. p1}, LRi/v;->J(Ldj/f;)Ljava/util/Set;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-interface {v3}, Ljava/util/Set;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-eqz v6, :cond_2

    .line 140
    .line 141
    return-void

    .line 142
    :cond_2
    new-instance v6, LDj/e;

    .line 143
    .line 144
    invoke-direct {v6}, LDj/e;-><init>()V

    .line 145
    .line 146
    .line 147
    new-instance v7, LDj/e;

    .line 148
    .line 149
    invoke-direct {v7}, LDj/e;-><init>()V

    .line 150
    .line 151
    .line 152
    new-instance v8, LHi/a;

    .line 153
    .line 154
    const/4 v9, 0x2

    .line 155
    invoke-direct {v8, v0, v9}, LHi/a;-><init>(Ljava/lang/Object;I)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v3, v2, v6, v8}, LRi/v;->y(Ljava/util/Set;Ljava/util/AbstractCollection;LDj/e;Loi/l;)V

    .line 159
    .line 160
    .line 161
    invoke-static {v3, v6}, Lbi/L;->s(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    new-instance v8, LRi/s;

    .line 166
    .line 167
    const/4 v9, 0x0

    .line 168
    invoke-direct {v8, v0, v9}, LRi/s;-><init>(Ljava/lang/Object;I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v6, v7, v4, v8}, LRi/v;->y(Ljava/util/Set;Ljava/util/AbstractCollection;LDj/e;Loi/l;)V

    .line 172
    .line 173
    .line 174
    invoke-static {v3, v7}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    iget-object v4, v5, LQi/i;->a:LQi/c;

    .line 179
    .line 180
    iget-object v5, v4, LQi/c;->u:Lvj/o;

    .line 181
    .line 182
    iget-object v5, v5, Lvj/o;->e:Lgj/l;

    .line 183
    .line 184
    iget-object v0, v0, LRi/v;->n:LEi/e;

    .line 185
    .line 186
    iget-object v4, v4, LQi/c;->f:LJi/i;

    .line 187
    .line 188
    move-object/from16 v20, v3

    .line 189
    .line 190
    move-object v3, v0

    .line 191
    move-object v0, v1

    .line 192
    move-object/from16 v1, v20

    .line 193
    .line 194
    invoke-static/range {v0 .. v5}, LL0/a;->t(Ldj/f;Ljava/util/AbstractCollection;Ljava/util/Collection;LEi/e;Lqj/r;Lgj/l;)Ljava/util/LinkedHashSet;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 199
    .line 200
    .line 201
    return-void
.end method

.method public final o(Lnj/d;)Ljava/util/Set;
    .locals 1

    .line 1
    const-string v0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LRi/v;->o:LUi/g;

    .line 7
    .line 8
    invoke-interface {p1}, LUi/g;->j()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LRi/L;->a()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 20
    .line 21
    iget-object v0, p0, LRi/L;->e:Ltj/i;

    .line 22
    .line 23
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, LRi/c;

    .line 28
    .line 29
    invoke-interface {v0}, LRi/c;->c()Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/util/Collection;

    .line 34
    .line 35
    invoke-direct {p1, v0}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, LRi/v;->n:LEi/e;

    .line 39
    .line 40
    invoke-interface {p0}, LEi/h;->i()Luj/Y;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-interface {p0}, Luj/Y;->b()Ljava/util/Collection;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    const-string v0, "getSupertypes(...)"

    .line 49
    .line 50
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    check-cast p0, Ljava/lang/Iterable;

    .line 54
    .line 55
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Luj/z;

    .line 70
    .line 71
    invoke-virtual {v0}, Luj/z;->l()Lnj/l;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {v0}, Lnj/l;->c()Ljava/util/Set;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Ljava/lang/Iterable;

    .line 80
    .line 81
    invoke-static {v0, p1}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    return-object p1
.end method

.method public final p()LEi/X;
    .locals 1

    .line 1
    iget-object p0, p0, LRi/v;->n:LEi/e;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget v0, Lgj/h;->a:I

    .line 6
    .line 7
    invoke-interface {p0}, LEi/e;->H0()LEi/X;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    invoke-static {p0}, Lgj/h;->a(I)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    throw p0
.end method

.method public final q()LEi/k;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/v;->n:LEi/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final r(LPi/e;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LRi/v;->o:LUi/g;

    .line 2
    .line 3
    invoke-interface {v0}, LUi/g;->j()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, LRi/v;->L(LEi/a0;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final s(LUi/q;Ljava/util/ArrayList;Luj/z;Ljava/util/List;)LRi/L$a;
    .locals 1

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LRi/L;->b:LQi/i;

    .line 7
    .line 8
    iget-object p1, p1, LQi/i;->a:LQi/c;

    .line 9
    .line 10
    iget-object p1, p1, LQi/c;->e:LOi/n$a;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LRi/v;->n:LEi/e;

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    new-instance p1, LRi/L$a;

    .line 25
    .line 26
    invoke-direct {p1, p3, p4, p2, p0}, LRi/L$a;-><init>(Luj/z;Ljava/util/List;Ljava/util/ArrayList;Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    const/4 p0, 0x3

    .line 31
    new-array p0, p0, [Ljava/lang/Object;

    .line 32
    .line 33
    const-string p2, "signatureErrors"

    .line 34
    .line 35
    const/4 p3, 0x0

    .line 36
    aput-object p2, p0, p3

    .line 37
    .line 38
    const-string p2, "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature"

    .line 39
    .line 40
    aput-object p2, p0, p1

    .line 41
    .line 42
    const-string p1, "<init>"

    .line 43
    .line 44
    const/4 p2, 0x2

    .line 45
    aput-object p1, p0, p2

    .line 46
    .line 47
    const-string p1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 48
    .line 49
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_1
    const/4 p0, 0x3

    .line 60
    new-array p0, p0, [Ljava/lang/Object;

    .line 61
    .line 62
    const/4 p2, 0x0

    .line 63
    packed-switch p1, :pswitch_data_0

    .line 64
    .line 65
    .line 66
    const-string p1, "method"

    .line 67
    .line 68
    aput-object p1, p0, p2

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :pswitch_0
    const-string p1, "signatureErrors"

    .line 72
    .line 73
    aput-object p1, p0, p2

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_1
    const-string p1, "descriptor"

    .line 77
    .line 78
    aput-object p1, p0, p2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :pswitch_2
    const-string p1, "typeParameters"

    .line 82
    .line 83
    aput-object p1, p0, p2

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :pswitch_3
    const-string p1, "valueParameters"

    .line 87
    .line 88
    aput-object p1, p0, p2

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :pswitch_4
    const-string p1, "returnType"

    .line 92
    .line 93
    aput-object p1, p0, p2

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :pswitch_5
    const-string p1, "owner"

    .line 97
    .line 98
    aput-object p1, p0, p2

    .line 99
    .line 100
    :goto_0
    const/4 p1, 0x1

    .line 101
    const-string p2, "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1"

    .line 102
    .line 103
    aput-object p2, p0, p1

    .line 104
    .line 105
    const/4 p1, 0x2

    .line 106
    const-string p2, "resolvePropagatedSignature"

    .line 107
    .line 108
    aput-object p2, p0, p1

    .line 109
    .line 110
    const-string p1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 111
    .line 112
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 117
    .line 118
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p1

    .line 122
    nop

    .line 123
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Lazy Java member scope for "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LRi/v;->o:LUi/g;

    .line 9
    .line 10
    invoke-interface {p0}, LUi/g;->c()Ldj/c;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final v(Ljava/util/ArrayList;LPi/b;ILUi/q;Luj/z;Luj/z;)V
    .locals 12

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    move-object/from16 v1, p6

    .line 4
    .line 5
    sget-object v4, LFi/g$a;->a:LFi/g$a$a;

    .line 6
    .line 7
    invoke-interface/range {p4 .. p4}, LUi/s;->getName()Ldj/f;

    .line 8
    .line 9
    .line 10
    move-result-object v5

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {v0, v3}, Luj/m0;->g(Luj/z;Z)Luj/o0;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    invoke-interface/range {p4 .. p4}, LUi/q;->F()Z

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-static {v1, v3}, Luj/m0;->g(Luj/z;Z)Luj/o0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :cond_0
    move-object v10, v2

    .line 30
    iget-object p0, p0, LRi/L;->b:LQi/i;

    .line 31
    .line 32
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 33
    .line 34
    iget-object p0, p0, LQi/c;->j:LJi/k;

    .line 35
    .line 36
    move-object/from16 v0, p4

    .line 37
    .line 38
    invoke-virtual {p0, v0}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 39
    .line 40
    .line 41
    move-result-object v11

    .line 42
    new-instance v0, LHi/e0;

    .line 43
    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x0

    .line 46
    const/4 v2, 0x0

    .line 47
    move-object v1, p2

    .line 48
    move v3, p3

    .line 49
    invoke-direct/range {v0 .. v11}, LHi/e0;-><init>(LEi/a;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    const/4 p0, 0x2

    .line 57
    invoke-static {p0}, Luj/m0;->a(I)V

    .line 58
    .line 59
    .line 60
    throw v2
.end method

.method public final w(Ljava/util/LinkedHashSet;Ldj/f;Ljava/util/ArrayList;Z)V
    .locals 8

    .line 1
    iget-object v0, p0, LRi/L;->b:LQi/i;

    .line 2
    .line 3
    iget-object v0, v0, LQi/i;->a:LQi/c;

    .line 4
    .line 5
    iget-object v1, v0, LQi/c;->u:Lvj/o;

    .line 6
    .line 7
    iget-object v7, v1, Lvj/o;->e:Lgj/l;

    .line 8
    .line 9
    iget-object v5, p0, LRi/v;->n:LEi/e;

    .line 10
    .line 11
    iget-object v6, v0, LQi/c;->f:LJi/i;

    .line 12
    .line 13
    move-object v4, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    invoke-static/range {v2 .. v7}, LL0/a;->t(Ldj/f;Ljava/util/AbstractCollection;Ljava/util/Collection;LEi/e;Lqj/r;Lgj/l;)Ljava/util/LinkedHashSet;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-nez p4, :cond_0

    .line 21
    .line 22
    invoke-interface {v4, p0}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-static {p0, v4}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance p2, Ljava/util/ArrayList;

    .line 31
    .line 32
    const/16 p3, 0xa

    .line 33
    .line 34
    invoke-static {p0, p3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 35
    .line 36
    .line 37
    move-result p3

    .line 38
    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    if-eqz p3, :cond_2

    .line 50
    .line 51
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    check-cast p3, LEi/a0;

    .line 56
    .line 57
    invoke-static {p3}, LNi/J;->c(LEi/b;)LEi/b;

    .line 58
    .line 59
    .line 60
    move-result-object p4

    .line 61
    check-cast p4, LEi/a0;

    .line 62
    .line 63
    if-nez p4, :cond_1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    invoke-static {p3, p4, p1}, LRi/v;->A(LEi/a0;LEi/v;Ljava/util/AbstractCollection;)LEi/a0;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    :goto_1
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-interface {v4, p2}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final x(Ldj/f;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;Ljava/util/AbstractSet;Loi/l;)V
    .locals 10

    .line 1
    invoke-interface {p3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_e

    .line 10
    .line 11
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LEi/a0;

    .line 16
    .line 17
    invoke-static {v0}, LNi/J;->b(LEi/b;)LEi/b;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, LEi/a0;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    :cond_0
    move-object v1, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-static {v1}, LNi/J;->a(LEi/v;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v3}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-interface {p5, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/util/Collection;

    .line 44
    .line 45
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_0

    .line 54
    .line 55
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    check-cast v4, LEi/a0;

    .line 60
    .line 61
    invoke-interface {v4}, LEi/v;->F0()LEi/v$a;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-interface {v4, p1}, LEi/v$a;->o(Ldj/f;)LEi/v$a;

    .line 66
    .line 67
    .line 68
    invoke-interface {v4}, LEi/v$a;->r()LEi/v$a;

    .line 69
    .line 70
    .line 71
    invoke-interface {v4}, LEi/v$a;->j()LEi/v$a;

    .line 72
    .line 73
    .line 74
    invoke-interface {v4}, LEi/v$a;->build()LEi/v;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    check-cast v4, LEi/a0;

    .line 82
    .line 83
    invoke-static {v1, v4}, LRi/v;->E(LEi/a0;LEi/a0;)Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_2

    .line 88
    .line 89
    invoke-static {v4, v1, p2}, LRi/v;->A(LEi/a0;LEi/v;Ljava/util/AbstractCollection;)LEi/a0;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    :goto_1
    invoke-static {p4, v1}, LB3/h;->e(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-static {v0}, LNi/g;->a(LEi/v;)LEi/v;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    const-string v3, "getName(...)"

    .line 101
    .line 102
    if-nez v1, :cond_4

    .line 103
    .line 104
    :cond_3
    move-object v1, v2

    .line 105
    goto/16 :goto_6

    .line 106
    .line 107
    :cond_4
    invoke-interface {v1}, LEi/k;->getName()Ldj/f;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {p5, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    check-cast v4, Ljava/lang/Iterable;

    .line 119
    .line 120
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    if-eqz v5, :cond_6

    .line 129
    .line 130
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    move-object v6, v5

    .line 135
    check-cast v6, LEi/a0;

    .line 136
    .line 137
    invoke-static {v6, v1}, LRi/v;->K(LEi/a0;LEi/v;)Z

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_5

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_6
    move-object v5, v2

    .line 145
    :goto_2
    check-cast v5, LEi/a0;

    .line 146
    .line 147
    if-eqz v5, :cond_8

    .line 148
    .line 149
    invoke-interface {v5}, LEi/v;->F0()LEi/v$a;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-interface {v1}, LEi/a;->g()Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    const-string v7, "getValueParameters(...)"

    .line 158
    .line 159
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    check-cast v6, Ljava/lang/Iterable;

    .line 163
    .line 164
    new-instance v8, Ljava/util/ArrayList;

    .line 165
    .line 166
    const/16 v9, 0xa

    .line 167
    .line 168
    invoke-static {v6, v9}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 169
    .line 170
    .line 171
    move-result v9

    .line 172
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    .line 181
    .line 182
    move-result v9

    .line 183
    if-eqz v9, :cond_7

    .line 184
    .line 185
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    check-cast v9, LEi/n0;

    .line 190
    .line 191
    invoke-interface {v9}, LEi/m0;->getType()Luj/z;

    .line 192
    .line 193
    .line 194
    move-result-object v9

    .line 195
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_7
    invoke-interface {v5}, LEi/a;->g()Ljava/util/List;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    check-cast v5, Ljava/util/Collection;

    .line 207
    .line 208
    invoke-static {v8, v5, v1}, Lcom/google/android/gms/internal/measurement/h0;->d(Ljava/util/List;Ljava/util/Collection;LEi/v;)Ljava/util/ArrayList;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    invoke-interface {v4, v5}, LEi/v$a;->a(Ljava/util/List;)LEi/v$a;

    .line 213
    .line 214
    .line 215
    invoke-interface {v4}, LEi/v$a;->r()LEi/v$a;

    .line 216
    .line 217
    .line 218
    invoke-interface {v4}, LEi/v$a;->j()LEi/v$a;

    .line 219
    .line 220
    .line 221
    invoke-interface {v4}, LEi/v$a;->l()LEi/v$a;

    .line 222
    .line 223
    .line 224
    invoke-interface {v4}, LEi/v$a;->build()LEi/v;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    check-cast v4, LEi/a0;

    .line 229
    .line 230
    goto :goto_4

    .line 231
    :cond_8
    move-object v4, v2

    .line 232
    :goto_4
    if-eqz v4, :cond_3

    .line 233
    .line 234
    invoke-virtual {p0, v4}, LRi/v;->L(LEi/a0;)Z

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    if-eqz v5, :cond_9

    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_9
    move-object v4, v2

    .line 242
    :goto_5
    if-eqz v4, :cond_3

    .line 243
    .line 244
    invoke-static {v4, v1, p2}, LRi/v;->A(LEi/a0;LEi/v;Ljava/util/AbstractCollection;)LEi/a0;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    :goto_6
    invoke-static {p4, v1}, LB3/h;->e(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v0}, LEi/v;->isSuspend()Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-nez v1, :cond_a

    .line 256
    .line 257
    goto :goto_8

    .line 258
    :cond_a
    invoke-interface {v0}, LEi/k;->getName()Ldj/f;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-interface {p5, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    check-cast v1, Ljava/lang/Iterable;

    .line 270
    .line 271
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    :cond_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    if-eqz v3, :cond_d

    .line 280
    .line 281
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    check-cast v3, LEi/a0;

    .line 286
    .line 287
    invoke-static {v3}, LRi/v;->B(LEi/a0;)LEi/a0;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    if-eqz v3, :cond_c

    .line 292
    .line 293
    invoke-static {v3, v0}, LRi/v;->D(LEi/v;LEi/v;)Z

    .line 294
    .line 295
    .line 296
    move-result v4

    .line 297
    if-eqz v4, :cond_c

    .line 298
    .line 299
    goto :goto_7

    .line 300
    :cond_c
    move-object v3, v2

    .line 301
    :goto_7
    if-eqz v3, :cond_b

    .line 302
    .line 303
    move-object v2, v3

    .line 304
    :cond_d
    :goto_8
    invoke-static {p4, v2}, LB3/h;->e(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    goto/16 :goto_0

    .line 308
    .line 309
    :cond_e
    return-void
.end method

.method public final y(Ljava/util/Set;Ljava/util/AbstractCollection;LDj/e;Loi/l;)V
    .locals 11

    .line 1
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_6

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LEi/U;

    .line 16
    .line 17
    invoke-virtual {p0, v0, p4}, LRi/v;->C(LEi/U;Loi/l;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    invoke-virtual {p0, v0, p4}, LRi/v;->G(LEi/U;Loi/l;)LEi/a0;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, LEi/o0;->N()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-static {v0, p4}, LRi/v;->H(LEi/U;Loi/l;)LEi/a0;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move-object v3, v2

    .line 48
    :goto_0
    if-eqz v3, :cond_3

    .line 49
    .line 50
    invoke-interface {v3}, LEi/A;->p()LEi/B;

    .line 51
    .line 52
    .line 53
    invoke-interface {v1}, LEi/A;->p()LEi/B;

    .line 54
    .line 55
    .line 56
    :cond_3
    new-instance v4, LPi/d;

    .line 57
    .line 58
    iget-object v5, p0, LRi/v;->n:LEi/e;

    .line 59
    .line 60
    invoke-direct {v4, v5, v1, v3, v0}, LPi/d;-><init>(LEi/e;LEi/a0;LEi/a0;LEi/U;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v1}, LEi/a;->getReturnType()Luj/z;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 71
    .line 72
    invoke-virtual {p0}, LRi/v;->p()LEi/X;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    const/4 v8, 0x0

    .line 77
    move-object v9, v6

    .line 78
    invoke-virtual/range {v4 .. v9}, LHi/T;->S0(Luj/z;Ljava/util/List;LEi/X;LHi/W;Ljava/util/List;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v1}, LFi/a;->getAnnotations()LFi/g;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-interface {v1}, LEi/n;->h()LEi/b0;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    const/4 v7, 0x0

    .line 90
    invoke-static {v4, v5, v7, v6}, Lgj/g;->i(LEi/U;LFi/g;ZLEi/b0;)LHi/U;

    .line 91
    .line 92
    .line 93
    move-result-object v10

    .line 94
    iput-object v1, v10, LHi/S;->x:LEi/v;

    .line 95
    .line 96
    invoke-virtual {v4}, LHi/f0;->getType()Luj/z;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v10, v1}, LHi/U;->P0(Luj/z;)V

    .line 101
    .line 102
    .line 103
    if-eqz v3, :cond_5

    .line 104
    .line 105
    invoke-interface {v3}, LEi/a;->g()Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const-string v5, "getValueParameters(...)"

    .line 110
    .line 111
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-static {v1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    check-cast v1, LEi/n0;

    .line 119
    .line 120
    if-eqz v1, :cond_4

    .line 121
    .line 122
    invoke-interface {v3}, LFi/a;->getAnnotations()LFi/g;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-interface {v1}, LFi/a;->getAnnotations()LFi/g;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    invoke-interface {v3}, LEi/A;->getVisibility()LEi/r;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    invoke-interface {v3}, LEi/n;->h()LEi/b0;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    const/4 v7, 0x0

    .line 139
    invoke-static/range {v4 .. v9}, Lgj/g;->j(LEi/U;LFi/g;LFi/g;ZLEi/r;LEi/b0;)LHi/V;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    iput-object v3, v1, LHi/S;->x:LEi/v;

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_4
    new-instance p0, Ljava/lang/AssertionError;

    .line 147
    .line 148
    new-instance p1, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    const-string p2, "No parameter found for "

    .line 151
    .line 152
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    throw p0

    .line 166
    :cond_5
    move-object v1, v2

    .line 167
    :goto_1
    invoke-virtual {v4, v10, v1, v2, v2}, LHi/T;->Q0(LHi/U;LHi/V;LHi/A;LHi/A;)V

    .line 168
    .line 169
    .line 170
    move-object v2, v4

    .line 171
    :goto_2
    if-eqz v2, :cond_0

    .line 172
    .line 173
    invoke-interface {p2, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    if-eqz p3, :cond_6

    .line 177
    .line 178
    invoke-virtual {p3, v0}, LDj/e;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    :cond_6
    return-void
.end method

.method public final z()Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LRi/v;->p:Z

    .line 2
    .line 3
    iget-object v1, p0, LRi/v;->n:LEi/e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v1}, LEi/h;->i()Luj/Y;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Luj/Y;->b()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "getSupertypes(...)"

    .line 16
    .line 17
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    iget-object p0, p0, LRi/L;->b:LQi/i;

    .line 22
    .line 23
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 24
    .line 25
    iget-object p0, p0, LQi/c;->u:Lvj/o;

    .line 26
    .line 27
    iget-object p0, p0, Lvj/o;->c:Lvj/g$a;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lvj/g$a;->g(LEi/e;)Ljava/util/Collection;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method
