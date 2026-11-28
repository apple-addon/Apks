.class public final LRi/V;
.super LHi/e;
.source "MusicApp"


# instance fields
.field public final l:LQi/i;

.field public final x:LUi/x;


# direct methods
.method public constructor <init>(LQi/i;LUi/x;ILEi/l;)V
    .locals 10

    .line 1
    const-string v0, "javaTypeParameter"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LQi/i;->a:LQi/c;

    .line 7
    .line 8
    iget-object v2, v0, LQi/c;->a:Ltj/c;

    .line 9
    .line 10
    new-instance v4, LQi/f;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v4, p1, p2, v1}, LQi/f;-><init>(LQi/i;LUi/d;Z)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2}, LUi/s;->getName()Ldj/f;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    sget-object v6, Luj/p0;->INVARIANT:Luj/p0;

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    iget-object v9, v0, LQi/c;->m:LEi/e0$a;

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move v8, p3

    .line 27
    move-object v3, p4

    .line 28
    invoke-direct/range {v1 .. v9}, LHi/e;-><init>(Ltj/c;LEi/k;LFi/g;Ldj/f;Luj/p0;ZILEi/e0$a;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, v1, LRi/V;->l:LQi/i;

    .line 32
    .line 33
    iput-object p2, v1, LRi/V;->x:LUi/x;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final M0(Ljava/util/List;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Luj/z;",
            ">;)",
            "Ljava/util/List<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v3, p0, LRi/V;->l:LQi/i;

    .line 2
    .line 3
    iget-object v0, v3, LQi/i;->a:LQi/c;

    .line 4
    .line 5
    iget-object v6, v0, LQi/c;->r:LVi/Y;

    .line 6
    .line 7
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Iterable;

    .line 11
    .line 12
    new-instance v10, Ljava/util/ArrayList;

    .line 13
    .line 14
    const/16 v0, 0xa

    .line 15
    .line 16
    invoke-static {p1, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object v7, v0

    .line 38
    check-cast v7, Luj/z;

    .line 39
    .line 40
    sget-object v0, LVi/W;->a:LVi/W;

    .line 41
    .line 42
    const-string v1, "<this>"

    .line 43
    .line 44
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-static {v7, v0, v1}, Luj/m0;->c(Luj/z;Loi/l;LDj/e;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    move-object v1, p0

    .line 55
    move-object v4, v6

    .line 56
    move-object v6, v7

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    new-instance v0, LVi/a0;

    .line 59
    .line 60
    sget-object v4, LNi/b;->TYPE_PARAMETER_BOUNDS:LNi/b;

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    const/4 v2, 0x0

    .line 64
    move-object v1, p0

    .line 65
    invoke-direct/range {v0 .. v5}, LVi/a0;-><init>(LEi/l;ZLQi/i;LNi/b;Z)V

    .line 66
    .line 67
    .line 68
    move-object v4, v6

    .line 69
    move-object v6, v7

    .line 70
    sget-object v7, Lbi/x;->a:Lbi/x;

    .line 71
    .line 72
    const/4 v9, 0x0

    .line 73
    const/4 v8, 0x0

    .line 74
    move-object v5, v0

    .line 75
    invoke-virtual/range {v4 .. v9}, LVi/Y;->b(LVi/a0;Luj/z;Ljava/util/List;LVi/c0;Z)Luj/z;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    if-nez v7, :cond_1

    .line 80
    .line 81
    :goto_1
    move-object v7, v6

    .line 82
    :cond_1
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-object p0, v1

    .line 86
    move-object v6, v4

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    return-object v10
.end method

.method public final N0(Luj/z;)V
    .locals 0

    .line 1
    const-string p0, "type"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final O0()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRi/V;->x:LUi/x;

    .line 2
    .line 3
    invoke-interface {v0}, LUi/x;->getUpperBounds()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, LRi/V;->l:LQi/i;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object p0, v2, LQi/i;->a:LQi/c;

    .line 16
    .line 17
    iget-object p0, p0, LQi/c;->o:LHi/N;

    .line 18
    .line 19
    iget-object p0, p0, LHi/N;->d:LBi/m;

    .line 20
    .line 21
    invoke-virtual {p0}, LBi/m;->e()Luj/H;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-object v0, v2, LQi/i;->a:LQi/c;

    .line 26
    .line 27
    iget-object v0, v0, LQi/c;->o:LHi/N;

    .line 28
    .line 29
    iget-object v0, v0, LHi/N;->d:LBi/m;

    .line 30
    .line 31
    invoke-virtual {v0}, LBi/m;->p()Luj/H;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p0, v0}, Luj/C;->a(Luj/H;Luj/H;)Luj/o0;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_0
    check-cast v0, Ljava/lang/Iterable;

    .line 45
    .line 46
    new-instance v1, Ljava/util/ArrayList;

    .line 47
    .line 48
    const/16 v3, 0xa

    .line 49
    .line 50
    invoke-static {v0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_1

    .line 66
    .line 67
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    check-cast v3, LUi/j;

    .line 72
    .line 73
    iget-object v4, v2, LQi/i;->d:LSi/d;

    .line 74
    .line 75
    sget-object v5, Luj/l0;->COMMON:Luj/l0;

    .line 76
    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v7, 0x3

    .line 79
    invoke-static {v5, v6, p0, v7}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {v4, v3, v5}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    return-object v1
.end method
