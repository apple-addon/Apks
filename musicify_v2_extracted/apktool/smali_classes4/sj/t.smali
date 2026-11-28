.class public final Lsj/t;
.super Lsj/q;
.source "MusicApp"


# instance fields
.field public final g:LEi/I;

.field public final h:Ljava/lang/String;

.field public final i:Ldj/c;


# direct methods
.method public constructor <init>(LEi/I;LYi/k;Laj/c;Laj/a;LWi/p;Lqj/l;Ljava/lang/String;Loi/a;)V
    .locals 8

    .line 1
    move-object v7, p7

    .line 2
    const-string v0, "packageDescriptor"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "proto"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "nameResolver"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "metadataVersion"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "components"

    .line 23
    .line 24
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "debugName"

    .line 28
    .line 29
    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v3, Laj/g;

    .line 33
    .line 34
    iget-object v0, p2, LYi/k;->g:LYi/s;

    .line 35
    .line 36
    const-string v4, "getTypeTable(...)"

    .line 37
    .line 38
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v3, v0}, Laj/g;-><init>(LYi/s;)V

    .line 42
    .line 43
    .line 44
    sget-object v0, Laj/h;->b:Laj/h;

    .line 45
    .line 46
    iget-object v0, p2, LYi/k;->h:LYi/v;

    .line 47
    .line 48
    const-string v4, "getVersionRequirementTable(...)"

    .line 49
    .line 50
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, Laj/h$a;->a(LYi/v;)Laj/h;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    move-object v1, p1

    .line 58
    move-object v2, p3

    .line 59
    move-object v5, p4

    .line 60
    move-object v6, p5

    .line 61
    move-object v0, p6

    .line 62
    invoke-virtual/range {v0 .. v6}, Lqj/l;->a(LEi/I;Laj/c;Laj/g;Laj/h;Laj/a;LWi/p;)Lqj/n;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object v2, p2, LYi/k;->d:Ljava/util/List;

    .line 67
    .line 68
    const-string v1, "getFunctionList(...)"

    .line 69
    .line 70
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object v3, p2, LYi/k;->e:Ljava/util/List;

    .line 74
    .line 75
    const-string v1, "getPropertyList(...)"

    .line 76
    .line 77
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v4, p2, LYi/k;->f:Ljava/util/List;

    .line 81
    .line 82
    const-string v1, "getTypeAliasList(...)"

    .line 83
    .line 84
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    move-object/from16 v5, p8

    .line 88
    .line 89
    move-object v1, v0

    .line 90
    move-object v0, p0

    .line 91
    invoke-direct/range {v0 .. v5}, Lsj/q;-><init>(Lqj/n;Ljava/util/List;Ljava/util/List;Ljava/util/List;Loi/a;)V

    .line 92
    .line 93
    .line 94
    iput-object p1, p0, Lsj/t;->g:LEi/I;

    .line 95
    .line 96
    iput-object v7, p0, Lsj/t;->h:Ljava/lang/String;

    .line 97
    .line 98
    invoke-interface {p1}, LEi/I;->c()Ldj/c;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iput-object v1, p0, Lsj/t;->i:Ldj/c;

    .line 103
    .line 104
    return-void
.end method


# virtual methods
.method public final d(Lnj/d;Loi/l;)Ljava/util/Collection;
    .locals 3

    .line 1
    const-string v0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LMi/c;->WHEN_GET_ALL_DESCRIPTORS:LMi/c;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v0}, Lsj/q;->i(Lnj/d;Loi/l;LMi/c;)Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Lsj/q;->b:Lqj/n;

    .line 13
    .line 14
    iget-object p2, p2, Lqj/n;->a:Lqj/l;

    .line 15
    .line 16
    iget-object p2, p2, Lqj/l;->k:Ljava/lang/Iterable;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, LGi/b;

    .line 38
    .line 39
    iget-object v2, p0, Lsj/t;->i:Ldj/c;

    .line 40
    .line 41
    invoke-interface {v1, v2}, LGi/b;->b(Ldj/c;)Ljava/util/Collection;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/lang/Iterable;

    .line 46
    .line 47
    invoke-static {v1, v0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-static {v0, p1}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public final g(Ldj/f;LMi/a;)LEi/h;
    .locals 2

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
    iget-object v0, p0, Lsj/q;->b:Lqj/n;

    .line 12
    .line 13
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 14
    .line 15
    iget-object v0, v0, Lqj/l;->i:LMi/b;

    .line 16
    .line 17
    iget-object v1, p0, Lsj/t;->g:LEi/I;

    .line 18
    .line 19
    invoke-static {v0, p2, v1, p1}, LE1/s;->f(LMi/b;LMi/a;LEi/I;Ldj/f;)V

    .line 20
    .line 21
    .line 22
    invoke-super {p0, p1, p2}, Lsj/q;->g(Ldj/f;LMi/a;)LEi/h;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final h(Ljava/util/ArrayList;Loi/l;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final l(Ldj/f;)Ldj/b;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ldj/b;

    .line 7
    .line 8
    iget-object p0, p0, Lsj/t;->i:Ldj/c;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final n()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q(Ldj/f;)Z
    .locals 3

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lsj/q;->q(Ldj/f;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, Lsj/q;->b:Lqj/n;

    .line 13
    .line 14
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 15
    .line 16
    iget-object v0, v0, Lqj/l;->k:Ljava/lang/Iterable;

    .line 17
    .line 18
    instance-of v1, v0, Ljava/util/Collection;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    move-object v1, v0

    .line 23
    check-cast v1, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, LGi/b;

    .line 47
    .line 48
    iget-object v2, p0, Lsj/t;->i:Ldj/c;

    .line 49
    .line 50
    invoke-interface {v1, v2, p1}, LGi/b;->a(Ldj/c;Ldj/f;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 58
    return p0

    .line 59
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 60
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/t;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
