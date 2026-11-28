.class public final Lsj/x;
.super LHi/e;
.source "MusicApp"


# instance fields
.field public final l:Lqj/n;

.field public final x:LYi/r;

.field public final y:Lsj/a;


# direct methods
.method public constructor <init>(Lqj/n;LYi/r;I)V
    .locals 10

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lqj/n;->a:Lqj/l;

    .line 7
    .line 8
    iget-object v2, v0, Lqj/l;->a:Ltj/c;

    .line 9
    .line 10
    sget-object v4, LFi/g$a;->a:LFi/g$a$a;

    .line 11
    .line 12
    iget v1, p2, LYi/r;->e:I

    .line 13
    .line 14
    iget-object v3, p1, Lqj/n;->b:Laj/c;

    .line 15
    .line 16
    invoke-static {v3, v1}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    iget-object v1, p2, LYi/r;->g:LYi/r$c;

    .line 21
    .line 22
    const-string v3, "getVariance(...)"

    .line 23
    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object v3, Lqj/I$a;->c:[I

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    aget v1, v3, v1

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    if-eq v1, v3, :cond_2

    .line 37
    .line 38
    const/4 v3, 0x2

    .line 39
    if-eq v1, v3, :cond_1

    .line 40
    .line 41
    const/4 v3, 0x3

    .line 42
    if-ne v1, v3, :cond_0

    .line 43
    .line 44
    sget-object v1, Luj/p0;->INVARIANT:Luj/p0;

    .line 45
    .line 46
    :goto_0
    move-object v6, v1

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    new-instance p0, Lai/n;

    .line 49
    .line 50
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_1
    sget-object v1, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    sget-object v1, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :goto_1
    iget-boolean v7, p2, LYi/r;->f:Z

    .line 61
    .line 62
    sget-object v9, LEi/e0$a;->a:LEi/e0$a;

    .line 63
    .line 64
    iget-object v3, p1, Lqj/n;->c:LEi/k;

    .line 65
    .line 66
    move-object v1, p0

    .line 67
    move v8, p3

    .line 68
    invoke-direct/range {v1 .. v9}, LHi/e;-><init>(Ltj/c;LEi/k;LFi/g;Ldj/f;Luj/p0;ZILEi/e0$a;)V

    .line 69
    .line 70
    .line 71
    iput-object p1, v1, Lsj/x;->l:Lqj/n;

    .line 72
    .line 73
    iput-object p2, v1, Lsj/x;->x:LYi/r;

    .line 74
    .line 75
    new-instance p0, Lsj/a;

    .line 76
    .line 77
    iget-object p1, v0, Lqj/l;->a:Ltj/c;

    .line 78
    .line 79
    new-instance p2, LBi/q;

    .line 80
    .line 81
    const/4 p3, 0x1

    .line 82
    invoke-direct {p2, v1, p3}, LBi/q;-><init>(Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    invoke-direct {p0, p1, p2}, Lsj/a;-><init>(Ltj/c;Loi/a;)V

    .line 86
    .line 87
    .line 88
    iput-object p0, v1, Lsj/x;->y:Lsj/a;

    .line 89
    .line 90
    return-void
.end method


# virtual methods
.method public final N0(Luj/z;)V
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v1, "There should be no cycles for deserialized type parameters, but found for: "

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final O0()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lsj/x;->l:Lqj/n;

    .line 2
    .line 3
    iget-object v1, v0, Lqj/n;->d:Laj/g;

    .line 4
    .line 5
    iget-object v2, p0, Lsj/x;->x:LYi/r;

    .line 6
    .line 7
    const-string v3, "<this>"

    .line 8
    .line 9
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v3, v2, LYi/r;->h:Ljava/util/List;

    .line 13
    .line 14
    move-object v4, v3

    .line 15
    check-cast v4, Ljava/util/Collection;

    .line 16
    .line 17
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-nez v4, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v3, 0x0

    .line 25
    :goto_0
    const/16 v4, 0xa

    .line 26
    .line 27
    if-nez v3, :cond_1

    .line 28
    .line 29
    iget-object v2, v2, LYi/r;->j:Ljava/util/List;

    .line 30
    .line 31
    const-string v3, "getUpperBoundIdList(...)"

    .line 32
    .line 33
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    check-cast v2, Ljava/lang/Iterable;

    .line 37
    .line 38
    new-instance v3, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-static {v2, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_1

    .line 56
    .line 57
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    invoke-virtual {v1, v5}, Laj/g;->a(I)LYi/p;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    invoke-static {p0}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-virtual {p0}, LBi/m;->n()Luj/H;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_2
    check-cast v3, Ljava/lang/Iterable;

    .line 98
    .line 99
    new-instance p0, Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-static {v3, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_3

    .line 117
    .line 118
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    check-cast v2, LYi/p;

    .line 123
    .line 124
    iget-object v3, v0, Lqj/n;->h:Lqj/N;

    .line 125
    .line 126
    invoke-virtual {v3, v2}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_3
    return-object p0
.end method

.method public final getAnnotations()LFi/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lsj/x;->y:Lsj/a;

    .line 2
    .line 3
    return-object p0
.end method
