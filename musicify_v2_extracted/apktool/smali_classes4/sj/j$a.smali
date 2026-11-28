.class public final Lsj/j$a;
.super Lsj/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsj/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final g:Lvj/g;

.field public final h:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/Collection<",
            "LEi/k;",
            ">;>;"
        }
    .end annotation
.end field

.field public final i:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/Collection<",
            "Luj/z;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic j:Lsj/j;


# direct methods
.method public constructor <init>(Lsj/j;Lvj/g;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvj/g;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lsj/j$a;->j:Lsj/j;

    .line 7
    .line 8
    iget-object v2, p1, Lsj/j;->x:Lqj/n;

    .line 9
    .line 10
    iget-object v0, p1, Lsj/j;->e:LYi/b;

    .line 11
    .line 12
    iget-object v3, v0, LYi/b;->Q:Ljava/util/List;

    .line 13
    .line 14
    const-string v1, "getFunctionList(...)"

    .line 15
    .line 16
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v4, v0, LYi/b;->T:Ljava/util/List;

    .line 20
    .line 21
    const-string v1, "getPropertyList(...)"

    .line 22
    .line 23
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v5, v0, LYi/b;->U:Ljava/util/List;

    .line 27
    .line 28
    const-string v1, "getTypeAliasList(...)"

    .line 29
    .line 30
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, v0, LYi/b;->l:Ljava/util/List;

    .line 34
    .line 35
    const-string v1, "getNestedClassNameList(...)"

    .line 36
    .line 37
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast v0, Ljava/lang/Iterable;

    .line 41
    .line 42
    iget-object p1, p1, Lsj/j;->x:Lqj/n;

    .line 43
    .line 44
    iget-object p1, p1, Lqj/n;->b:Laj/c;

    .line 45
    .line 46
    new-instance v1, Ljava/util/ArrayList;

    .line 47
    .line 48
    const/16 v6, 0xa

    .line 49
    .line 50
    invoke-static {v0, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    invoke-direct {v1, v6}, Ljava/util/ArrayList;-><init>(I)V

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
    move-result v6

    .line 65
    if-eqz v6, :cond_0

    .line 66
    .line 67
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    check-cast v6, Ljava/lang/Number;

    .line 72
    .line 73
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    invoke-static {p1, v6}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    new-instance v6, Lsj/g;

    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    invoke-direct {v6, v1, p1}, Lsj/g;-><init>(Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    move-object v1, p0

    .line 92
    invoke-direct/range {v1 .. v6}, Lsj/q;-><init>(Lqj/n;Ljava/util/List;Ljava/util/List;Ljava/util/List;Loi/a;)V

    .line 93
    .line 94
    .line 95
    iput-object p2, v1, Lsj/j$a;->g:Lvj/g;

    .line 96
    .line 97
    iget-object p0, v1, Lsj/q;->b:Lqj/n;

    .line 98
    .line 99
    iget-object p0, p0, Lqj/n;->a:Lqj/l;

    .line 100
    .line 101
    iget-object p0, p0, Lqj/l;->a:Ltj/c;

    .line 102
    .line 103
    new-instance p1, Lsj/h;

    .line 104
    .line 105
    invoke-direct {p1, v1}, Lsj/h;-><init>(Lsj/j$a;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    new-instance p2, Ltj/c$h;

    .line 112
    .line 113
    invoke-direct {p2, p0, p1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 114
    .line 115
    .line 116
    iput-object p2, v1, Lsj/j$a;->h:Ltj/i;

    .line 117
    .line 118
    iget-object p0, v1, Lsj/q;->b:Lqj/n;

    .line 119
    .line 120
    iget-object p0, p0, Lqj/n;->a:Lqj/l;

    .line 121
    .line 122
    iget-object p0, p0, Lqj/l;->a:Ltj/c;

    .line 123
    .line 124
    new-instance p1, Lcom/apple/android/music/library3/b0;

    .line 125
    .line 126
    const/4 p2, 0x1

    .line 127
    invoke-direct {p1, v1, p2}, Lcom/apple/android/music/library3/b0;-><init>(Ljava/lang/Object;I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    new-instance p2, Ltj/c$h;

    .line 134
    .line 135
    invoke-direct {p2, p0, p1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 136
    .line 137
    .line 138
    iput-object p2, v1, Lsj/j$a;->i:Ltj/i;

    .line 139
    .line 140
    return-void
.end method


# virtual methods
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
    invoke-virtual {p0, p1, p2}, Lsj/j$a;->s(Ldj/f;LMi/a;)V

    .line 12
    .line 13
    .line 14
    invoke-super {p0, p1, p2}, Lsj/q;->b(Ldj/f;LMi/c;)Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final d(Lnj/d;Loi/l;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnj/d;",
            "Loi/l<",
            "-",
            "Ldj/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Collection<",
            "LEi/k;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p2, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lsj/j$a;->h:Ltj/i;

    .line 7
    .line 8
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/Collection;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Lsj/j$a;->s(Ldj/f;LMi/a;)V

    .line 12
    .line 13
    .line 14
    invoke-super {p0, p1, p2}, Lsj/q;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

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
    invoke-virtual {p0, p1, p2}, Lsj/j$a;->s(Ldj/f;LMi/a;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lsj/j$a;->j:Lsj/j;

    .line 15
    .line 16
    iget-object v0, v0, Lsj/j;->M:Lsj/j$c;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, v0, Lsj/j$c;->b:Ltj/h;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, LEi/e;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_0
    invoke-super {p0, p1, p2}, Lsj/q;->g(Ldj/f;LMi/a;)LEi/h;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public final h(Ljava/util/ArrayList;Loi/l;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lsj/j$a;->j:Lsj/j;

    .line 2
    .line 3
    iget-object p0, p0, Lsj/j;->M:Lsj/j$c;

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget-object p2, p0, Lsj/j$c;->a:Ljava/util/LinkedHashMap;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Ljava/lang/Iterable;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ldj/f;

    .line 35
    .line 36
    const-string v2, "name"

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, Lsj/j$c;->b:Ltj/h;

    .line 42
    .line 43
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, LEi/e;

    .line 48
    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    :cond_2
    if-nez v0, :cond_3

    .line 57
    .line 58
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 59
    .line 60
    :cond_3
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final j(Ldj/f;Ljava/util/ArrayList;)V
    .locals 7

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lsj/j$a;->i:Ltj/i;

    .line 12
    .line 13
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/util/Collection;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Luj/z;

    .line 34
    .line 35
    invoke-virtual {v1}, Luj/z;->l()Lnj/l;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v2, LMi/c;->FOR_ALREADY_TRACKED:LMi/c;

    .line 40
    .line 41
    invoke-interface {v1, p1, v2}, Lnj/l;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v0, p0, Lsj/q;->b:Lqj/n;

    .line 50
    .line 51
    iget-object v1, v0, Lqj/n;->a:Lqj/l;

    .line 52
    .line 53
    iget-object v1, v1, Lqj/l;->n:LGi/a;

    .line 54
    .line 55
    iget-object v2, p0, Lsj/j$a;->j:Lsj/j;

    .line 56
    .line 57
    invoke-interface {v1, p1, v2}, LGi/a;->d(Ldj/f;LEi/e;)Ljava/util/Collection;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 62
    .line 63
    .line 64
    new-instance v4, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {v4, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 70
    .line 71
    iget-object v0, v0, Lqj/l;->q:Lvj/n;

    .line 72
    .line 73
    invoke-interface {v0}, Lvj/n;->a()Lgj/l;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    new-instance v6, Lsj/i;

    .line 78
    .line 79
    invoke-direct {v6, p2}, Lsj/i;-><init>(Ljava/util/ArrayList;)V

    .line 80
    .line 81
    .line 82
    iget-object v5, p0, Lsj/j$a;->j:Lsj/j;

    .line 83
    .line 84
    move-object v2, p1

    .line 85
    invoke-virtual/range {v1 .. v6}, Lgj/l;->h(Ldj/f;Ljava/util/Collection;Ljava/util/Collection;LEi/e;Lde/f;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final k(Ldj/f;Ljava/util/ArrayList;)V
    .locals 7

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lsj/j$a;->i:Ltj/i;

    .line 12
    .line 13
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/util/Collection;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Luj/z;

    .line 34
    .line 35
    invoke-virtual {v1}, Luj/z;->l()Lnj/l;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v2, LMi/c;->FOR_ALREADY_TRACKED:LMi/c;

    .line 40
    .line 41
    invoke-interface {v1, p1, v2}, Lnj/l;->b(Ldj/f;LMi/c;)Ljava/util/Collection;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance v4, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v4, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lsj/q;->b:Lqj/n;

    .line 55
    .line 56
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 57
    .line 58
    iget-object v0, v0, Lqj/l;->q:Lvj/n;

    .line 59
    .line 60
    invoke-interface {v0}, Lvj/n;->a()Lgj/l;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v6, Lsj/i;

    .line 65
    .line 66
    invoke-direct {v6, p2}, Lsj/i;-><init>(Ljava/util/ArrayList;)V

    .line 67
    .line 68
    .line 69
    iget-object v5, p0, Lsj/j$a;->j:Lsj/j;

    .line 70
    .line 71
    move-object v2, p1

    .line 72
    invoke-virtual/range {v1 .. v6}, Lgj/l;->h(Ldj/f;Ljava/util/Collection;Ljava/util/Collection;LEi/e;Lde/f;)V

    .line 73
    .line 74
    .line 75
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
    iget-object p0, p0, Lsj/j$a;->j:Lsj/j;

    .line 7
    .line 8
    iget-object p0, p0, Lsj/j;->h:Ldj/b;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Ldj/b;->d(Ldj/f;)Ldj/b;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final n()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lsj/j$a;->j:Lsj/j;

    .line 2
    .line 3
    iget-object p0, p0, Lsj/j;->H:Lsj/j$b;

    .line 4
    .line 5
    invoke-virtual {p0}, Luj/f;->l()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Iterable;

    .line 10
    .line 11
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Luj/z;

    .line 31
    .line 32
    invoke-virtual {v1}, Luj/z;->l()Lnj/l;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v1}, Lnj/l;->e()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Iterable;

    .line 41
    .line 42
    if-nez v1, :cond_0

    .line 43
    .line 44
    const/4 p0, 0x0

    .line 45
    return-object p0

    .line 46
    :cond_0
    invoke-static {v1, v0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-object v0
.end method

.method public final o()Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lsj/j$a;->j:Lsj/j;

    .line 2
    .line 3
    iget-object v1, v0, Lsj/j;->H:Lsj/j$b;

    .line 4
    .line 5
    invoke-virtual {v1}, Luj/f;->l()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Iterable;

    .line 10
    .line 11
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Luj/z;

    .line 31
    .line 32
    invoke-virtual {v3}, Luj/z;->l()Lnj/l;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-interface {v3}, Lnj/l;->a()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Ljava/lang/Iterable;

    .line 41
    .line 42
    invoke-static {v3, v2}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object p0, p0, Lsj/q;->b:Lqj/n;

    .line 47
    .line 48
    iget-object p0, p0, Lqj/n;->a:Lqj/l;

    .line 49
    .line 50
    iget-object p0, p0, Lqj/l;->n:LGi/a;

    .line 51
    .line 52
    invoke-interface {p0, v0}, LGi/a;->c(LEi/e;)Ljava/util/Collection;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {v2, p0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 57
    .line 58
    .line 59
    return-object v2
.end method

.method public final p()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lsj/j$a;->j:Lsj/j;

    .line 2
    .line 3
    iget-object p0, p0, Lsj/j;->H:Lsj/j$b;

    .line 4
    .line 5
    invoke-virtual {p0}, Luj/f;->l()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Iterable;

    .line 10
    .line 11
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Luj/z;

    .line 31
    .line 32
    invoke-virtual {v1}, Luj/z;->l()Lnj/l;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v1}, Lnj/l;->c()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Iterable;

    .line 41
    .line 42
    invoke-static {v1, v0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0
.end method

.method public final r(Lsj/v;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lsj/q;->b:Lqj/n;

    .line 2
    .line 3
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 4
    .line 5
    iget-object v0, v0, Lqj/l;->o:LGi/c;

    .line 6
    .line 7
    iget-object p0, p0, Lsj/j$a;->j:Lsj/j;

    .line 8
    .line 9
    invoke-interface {v0, p0, p1}, LGi/c;->a(LEi/e;Lsj/v;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final s(Ldj/f;LMi/a;)V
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
    iget-object v0, p0, Lsj/q;->b:Lqj/n;

    .line 12
    .line 13
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 14
    .line 15
    iget-object v0, v0, Lqj/l;->i:LMi/b;

    .line 16
    .line 17
    iget-object p0, p0, Lsj/j$a;->j:Lsj/j;

    .line 18
    .line 19
    invoke-static {v0, p2, p0, p1}, LE1/s;->e(LMi/b;LMi/a;LEi/e;Ldj/f;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
