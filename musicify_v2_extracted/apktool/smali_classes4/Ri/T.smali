.class public final LRi/T;
.super LRi/U;
.source "MusicApp"


# static fields
.field public static final synthetic p:I


# instance fields
.field public final n:LUi/g;

.field public final o:LRi/n;


# direct methods
.method public constructor <init>(LQi/i;LUi/g;LRi/n;)V
    .locals 1

    .line 1
    const-string v0, "jClass"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, LRi/L;-><init>(LQi/i;LRi/v;)V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, LRi/T;->n:LUi/g;

    .line 11
    .line 12
    iput-object p3, p0, LRi/T;->o:LRi/n;

    .line 13
    .line 14
    return-void
.end method

.method public static v(LEi/U;)LEi/U;
    .locals 2

    .line 1
    invoke-interface {p0}, LEi/b;->getKind()LEi/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v1, LEi/b$a;->FAKE_OVERRIDE:LEi/b$a;

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, LEi/b;->k()Ljava/util/Collection;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "getOverriddenDescriptors(...)"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast p0, Ljava/lang/Iterable;

    .line 23
    .line 24
    new-instance v0, Ljava/util/ArrayList;

    .line 25
    .line 26
    const/16 v1, 0xa

    .line 27
    .line 28
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, LEi/U;

    .line 50
    .line 51
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v1}, LRi/T;->v(LEi/U;)LEi/U;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-static {v0}, Lbi/v;->U(Ljava/lang/Iterable;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-static {p0}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, LEi/U;

    .line 71
    .line 72
    return-object p0
.end method


# virtual methods
.method public final g(Ldj/f;LMi/a;)LEi/h;
    .locals 0

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "location"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
.end method

.method public final h(Lnj/d;Lnj/k;)Ljava/util/Set;
    .locals 0

    .line 1
    const-string p0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 7
    .line 8
    return-object p0
.end method

.method public final i(Lnj/d;Lnj/k;)Ljava/util/Set;
    .locals 2

    .line 1
    const-string p2, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LRi/L;->e:Ltj/i;

    .line 7
    .line 8
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, LRi/c;

    .line 13
    .line 14
    invoke-interface {p1}, LRi/c;->a()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/Iterable;

    .line 19
    .line 20
    invoke-static {p1}, Lbi/v;->Q0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, LRi/T;->o:LRi/n;

    .line 25
    .line 26
    invoke-static {p2}, Lcom/google/android/gms/internal/measurement/h0;->g(LEi/e;)LRi/T;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0}, LRi/L;->a()Ljava/util/Set;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v0, 0x0

    .line 38
    :goto_0
    if-nez v0, :cond_1

    .line 39
    .line 40
    sget-object v0, Lbi/z;->a:Lbi/z;

    .line 41
    .line 42
    :cond_1
    check-cast v0, Ljava/util/Collection;

    .line 43
    .line 44
    invoke-interface {p1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LRi/T;->n:LUi/g;

    .line 48
    .line 49
    invoke-interface {v0}, LUi/g;->o()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    sget-object v0, LBi/s;->c:Ldj/f;

    .line 56
    .line 57
    sget-object v1, LBi/s;->a:Ldj/f;

    .line 58
    .line 59
    filled-new-array {v0, v1}, [Ldj/f;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Ljava/util/Collection;

    .line 68
    .line 69
    invoke-interface {p1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 70
    .line 71
    .line 72
    :cond_2
    iget-object p0, p0, LRi/L;->b:LQi/i;

    .line 73
    .line 74
    iget-object v0, p0, LQi/i;->a:LQi/c;

    .line 75
    .line 76
    iget-object v0, v0, LQi/c;->x:Llj/d;

    .line 77
    .line 78
    invoke-interface {v0, p2, p0}, Llj/d;->a(LRi/n;LQi/i;)Ljava/util/ArrayList;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-interface {p1, p0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 83
    .line 84
    .line 85
    return-object p1
.end method

.method public final j(Ldj/f;Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRi/L;->b:LQi/i;

    .line 7
    .line 8
    iget-object v1, v0, LQi/i;->a:LQi/c;

    .line 9
    .line 10
    iget-object p0, p0, LRi/T;->o:LRi/n;

    .line 11
    .line 12
    iget-object v1, v1, LQi/c;->x:Llj/d;

    .line 13
    .line 14
    invoke-interface {v1, p0, p1, p2, v0}, Llj/d;->f(LRi/n;Ldj/f;Ljava/util/ArrayList;LQi/i;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final k()LRi/c;
    .locals 2

    .line 1
    new-instance v0, LRi/b;

    .line 2
    .line 3
    sget-object v1, LRi/M;->a:LRi/M;

    .line 4
    .line 5
    iget-object p0, p0, LRi/T;->n:LUi/g;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1}, LRi/b;-><init>(LUi/g;Loi/l;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final m(Ljava/util/LinkedHashSet;Ldj/f;)V
    .locals 8

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRi/T;->o:LRi/n;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->g(LEi/e;)LRi/T;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    sget-object v1, Lbi/z;->a:Lbi/z;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v2, LMi/c;->WHEN_GET_SUPER_MEMBERS:LMi/c;

    .line 18
    .line 19
    invoke-virtual {v1, p2, v2}, LRi/L;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/lang/Iterable;

    .line 24
    .line 25
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :goto_0
    move-object v3, v1

    .line 30
    check-cast v3, Ljava/util/Collection;

    .line 31
    .line 32
    iget-object v1, p0, LRi/L;->b:LQi/i;

    .line 33
    .line 34
    iget-object v1, v1, LQi/i;->a:LQi/c;

    .line 35
    .line 36
    iget-object v2, v1, LQi/c;->u:Lvj/o;

    .line 37
    .line 38
    iget-object v7, v2, Lvj/o;->e:Lgj/l;

    .line 39
    .line 40
    iget-object v5, p0, LRi/T;->o:LRi/n;

    .line 41
    .line 42
    iget-object v6, v1, LQi/c;->f:LJi/i;

    .line 43
    .line 44
    move-object v4, p1

    .line 45
    move-object v2, p2

    .line 46
    invoke-static/range {v2 .. v7}, LL0/a;->u(Ldj/f;Ljava/util/Collection;Ljava/util/AbstractCollection;LRi/n;LJi/i;Lgj/l;)Ljava/util/LinkedHashSet;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {v4, p1}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, LRi/T;->n:LUi/g;

    .line 54
    .line 55
    invoke-interface {p0}, LUi/g;->o()Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_2

    .line 60
    .line 61
    sget-object p0, LBi/s;->c:Ldj/f;

    .line 62
    .line 63
    invoke-virtual {v2, p0}, Ldj/f;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_1

    .line 68
    .line 69
    invoke-static {v0}, Lgj/g;->f(LHi/d;)LHi/X;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-interface {v4, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_1
    sget-object p0, LBi/s;->a:Ldj/f;

    .line 78
    .line 79
    invoke-virtual {v2, p0}, Ldj/f;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_2

    .line 84
    .line 85
    invoke-static {v0}, Lgj/g;->g(LHi/d;)LHi/X;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-interface {v4, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    :cond_2
    return-void
.end method

.method public final n(Ldj/f;Ljava/util/ArrayList;)V
    .locals 11

    .line 1
    const-string v2, "name"

    .line 2
    .line 3
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 7
    .line 8
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v3, LRi/O;

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-direct {v3, p1, v4}, LRi/O;-><init>(Ljava/lang/Comparable;I)V

    .line 15
    .line 16
    .line 17
    iget-object v7, p0, LRi/T;->o:LRi/n;

    .line 18
    .line 19
    invoke-static {v7}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Ljava/util/Collection;

    .line 24
    .line 25
    sget-object v5, LRi/P;->a:LRi/P;

    .line 26
    .line 27
    new-instance v6, LRi/S;

    .line 28
    .line 29
    invoke-direct {v6, v7, v2, v3}, LRi/S;-><init>(LRi/n;Ljava/util/Set;Loi/l;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v4, v5, v6}, LDj/a;->b(Ljava/util/Collection;LDj/a$c;LDj/a$b;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    iget-object v8, p0, LRi/L;->b:LQi/i;

    .line 40
    .line 41
    if-nez v3, :cond_0

    .line 42
    .line 43
    iget-object v3, v8, LQi/i;->a:LQi/c;

    .line 44
    .line 45
    iget-object v4, v3, LQi/c;->u:Lvj/o;

    .line 46
    .line 47
    iget-object v6, v4, Lvj/o;->e:Lgj/l;

    .line 48
    .line 49
    iget-object v4, p0, LRi/T;->o:LRi/n;

    .line 50
    .line 51
    iget-object v5, v3, LQi/c;->f:LJi/i;

    .line 52
    .line 53
    move-object v1, p1

    .line 54
    move-object v3, p2

    .line 55
    invoke-static/range {v1 .. v6}, LL0/a;->u(Ldj/f;Ljava/util/Collection;Ljava/util/AbstractCollection;LRi/n;LJi/i;Lgj/l;)Ljava/util/LinkedHashSet;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 64
    .line 65
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_2

    .line 77
    .line 78
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    move-object v5, v4

    .line 83
    check-cast v5, LEi/U;

    .line 84
    .line 85
    invoke-static {v5}, LRi/T;->v(LEi/U;)LEi/U;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-virtual {v1, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    if-nez v6, :cond_1

    .line 94
    .line 95
    new-instance v6, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-interface {v1, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    :cond_1
    check-cast v6, Ljava/util/List;

    .line 104
    .line 105
    invoke-interface {v6, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    new-instance v9, Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 119
    .line 120
    .line 121
    move-result-object v10

    .line 122
    :goto_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_3

    .line 127
    .line 128
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    check-cast v1, Ljava/util/Map$Entry;

    .line 133
    .line 134
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    move-object v2, v1

    .line 139
    check-cast v2, Ljava/util/Collection;

    .line 140
    .line 141
    iget-object v1, v8, LQi/i;->a:LQi/c;

    .line 142
    .line 143
    iget-object v4, v1, LQi/c;->u:Lvj/o;

    .line 144
    .line 145
    iget-object v6, v4, Lvj/o;->e:Lgj/l;

    .line 146
    .line 147
    iget-object v4, p0, LRi/T;->o:LRi/n;

    .line 148
    .line 149
    iget-object v5, v1, LQi/c;->f:LJi/i;

    .line 150
    .line 151
    move-object v1, p1

    .line 152
    move-object v3, p2

    .line 153
    invoke-static/range {v1 .. v6}, LL0/a;->u(Ldj/f;Ljava/util/Collection;Ljava/util/AbstractCollection;LRi/n;LJi/i;Lgj/l;)Ljava/util/LinkedHashSet;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-static {v2, v9}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_3
    invoke-virtual {p2, v9}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 162
    .line 163
    .line 164
    :goto_2
    iget-object v0, p0, LRi/T;->n:LUi/g;

    .line 165
    .line 166
    invoke-interface {v0}, LUi/g;->o()Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_4

    .line 171
    .line 172
    sget-object v0, LBi/s;->b:Ldj/f;

    .line 173
    .line 174
    invoke-virtual {p1, v0}, Ldj/f;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_4

    .line 179
    .line 180
    invoke-static {v7}, Lgj/g;->e(LHi/d;)LHi/T;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-static {p2, v0}, LB3/h;->e(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_4
    return-void
.end method

.method public final o(Lnj/d;)Ljava/util/Set;
    .locals 5

    .line 1
    const-string v0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LRi/L;->e:Ltj/i;

    .line 7
    .line 8
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, LRi/c;

    .line 13
    .line 14
    invoke-interface {p1}, LRi/c;->c()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/Iterable;

    .line 19
    .line 20
    invoke-static {p1}, Lbi/v;->Q0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    sget-object v0, LRi/N;->a:LRi/N;

    .line 25
    .line 26
    iget-object v1, p0, LRi/T;->o:LRi/n;

    .line 27
    .line 28
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/util/Collection;

    .line 33
    .line 34
    sget-object v3, LRi/P;->a:LRi/P;

    .line 35
    .line 36
    new-instance v4, LRi/S;

    .line 37
    .line 38
    invoke-direct {v4, v1, p1, v0}, LRi/S;-><init>(LRi/n;Ljava/util/Set;Loi/l;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v2, v3, v4}, LDj/a;->b(Ljava/util/Collection;LDj/a$c;LDj/a$b;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, LRi/T;->n:LUi/g;

    .line 45
    .line 46
    invoke-interface {p0}, LUi/g;->o()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_0

    .line 51
    .line 52
    sget-object p0, LBi/s;->b:Ldj/f;

    .line 53
    .line 54
    invoke-interface {p1, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    :cond_0
    return-object p1
.end method

.method public final q()LEi/k;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/T;->o:LRi/n;

    .line 2
    .line 3
    return-object p0
.end method
