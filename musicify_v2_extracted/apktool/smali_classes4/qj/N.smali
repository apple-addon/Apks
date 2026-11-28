.class public final Lqj/N;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lqj/n;

.field public final b:Lqj/N;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Ltj/h;

.field public final f:Ltj/h;

.field public final g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lqj/n;Lqj/N;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqj/n;",
            "Lqj/N;",
            "Ljava/util/List<",
            "LYi/r;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterProtos"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "debugName"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lqj/N;->a:Lqj/n;

    .line 20
    .line 21
    iput-object p2, p0, Lqj/N;->b:Lqj/N;

    .line 22
    .line 23
    iput-object p4, p0, Lqj/N;->c:Ljava/lang/String;

    .line 24
    .line 25
    iput-object p5, p0, Lqj/N;->d:Ljava/lang/String;

    .line 26
    .line 27
    iget-object p1, p1, Lqj/n;->a:Lqj/l;

    .line 28
    .line 29
    iget-object p2, p1, Lqj/l;->a:Ltj/c;

    .line 30
    .line 31
    new-instance p4, LEi/F;

    .line 32
    .line 33
    const/4 p5, 0x2

    .line 34
    invoke-direct {p4, p0, p5}, LEi/F;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p4}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    iput-object p2, p0, Lqj/N;->e:Ltj/h;

    .line 42
    .line 43
    iget-object p1, p1, Lqj/l;->a:Ltj/c;

    .line 44
    .line 45
    new-instance p2, LEi/G;

    .line 46
    .line 47
    const/4 p4, 0x3

    .line 48
    invoke-direct {p2, p0, p4}, LEi/G;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lqj/N;->f:Ltj/h;

    .line 56
    .line 57
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_0

    .line 62
    .line 63
    sget-object p1, Lbi/y;->a:Lbi/y;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_0
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 69
    .line 70
    .line 71
    check-cast p3, Ljava/lang/Iterable;

    .line 72
    .line 73
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    const/4 p3, 0x0

    .line 78
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result p4

    .line 82
    if-eqz p4, :cond_1

    .line 83
    .line 84
    add-int/lit8 p4, p3, 0x1

    .line 85
    .line 86
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p5

    .line 90
    check-cast p5, LYi/r;

    .line 91
    .line 92
    iget v0, p5, LYi/r;->d:I

    .line 93
    .line 94
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    new-instance v1, Lsj/x;

    .line 99
    .line 100
    iget-object v2, p0, Lqj/N;->a:Lqj/n;

    .line 101
    .line 102
    invoke-direct {v1, v2, p5, p3}, Lsj/x;-><init>(Lqj/n;LYi/r;I)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move p3, p4

    .line 109
    goto :goto_0

    .line 110
    :cond_1
    :goto_1
    iput-object p1, p0, Lqj/N;->g:Ljava/lang/Object;

    .line 111
    .line 112
    return-void
.end method

.method public static a(Luj/H;Luj/z;)Luj/H;
    .locals 7

    .line 1
    invoke-static {p0}, LD1/c;->m(Luj/z;)LBi/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Luj/z;->getAnnotations()LFi/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {p0}, LBi/i;->f(Luj/z;)Luj/z;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {p0}, LBi/i;->d(Luj/z;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {p0}, LBi/i;->g(Luj/z;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-static {v4}, Lbi/v;->W(Ljava/util/List;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Ljava/lang/Iterable;

    .line 26
    .line 27
    move-object v5, v4

    .line 28
    new-instance v4, Ljava/util/ArrayList;

    .line 29
    .line 30
    const/16 v6, 0xa

    .line 31
    .line 32
    invoke-static {v5, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-eqz v6, :cond_0

    .line 48
    .line 49
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    check-cast v6, Luj/d0;

    .line 54
    .line 55
    invoke-interface {v6}, Luj/d0;->getType()Luj/z;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    const/4 v6, 0x1

    .line 64
    move-object v5, p1

    .line 65
    invoke-static/range {v0 .. v6}, LBi/i;->b(LBi/m;LFi/g;Luj/z;Ljava/util/List;Ljava/util/ArrayList;Luj/z;Z)Luj/H;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p0}, Luj/z;->I0()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    invoke-virtual {p1, p0}, Luj/H;->O0(Z)Luj/H;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

.method public static final e(LYi/p;Lqj/N;)Ljava/util/ArrayList;
    .locals 2

    .line 1
    iget-object v0, p0, LYi/p;->d:Ljava/util/List;

    .line 2
    .line 3
    const-string v1, "getArgumentList(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Ljava/util/Collection;

    .line 9
    .line 10
    iget-object v1, p1, Lqj/N;->a:Lqj/n;

    .line 11
    .line 12
    iget-object v1, v1, Lqj/n;->d:Laj/g;

    .line 13
    .line 14
    invoke-static {p0, v1}, Laj/f;->a(LYi/p;Laj/g;)LYi/p;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {p0, p1}, Lqj/N;->e(LYi/p;Lqj/N;)Ljava/util/ArrayList;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    :goto_0
    if-nez p0, :cond_1

    .line 27
    .line 28
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 29
    .line 30
    :cond_1
    check-cast p0, Ljava/lang/Iterable;

    .line 31
    .line 32
    invoke-static {p0, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static f(Ljava/util/List;LFi/g;Luj/Y;LEi/k;)Luj/W;
    .locals 0

    .line 1
    check-cast p0, Ljava/lang/Iterable;

    .line 2
    .line 3
    new-instance p2, Ljava/util/ArrayList;

    .line 4
    .line 5
    const/16 p3, 0xa

    .line 6
    .line 7
    invoke-static {p0, p3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    if-eqz p3, :cond_0

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Luj/V;

    .line 29
    .line 30
    invoke-interface {p3, p1}, Luj/V;->a(LFi/g;)Luj/W;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance p0, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_1

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    check-cast p2, Ljava/lang/Iterable;

    .line 58
    .line 59
    invoke-static {p2, p0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    sget-object p1, Luj/W;->b:Luj/W$a;

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {p0}, Luj/W$a;->j(Ljava/util/List;)Luj/W;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public static final h(Lqj/N;LYi/p;I)LEi/e;
    .locals 3

    .line 1
    iget-object v0, p0, Lqj/N;->a:Lqj/n;

    .line 2
    .line 3
    iget-object v0, v0, Lqj/n;->b:Laj/c;

    .line 4
    .line 5
    invoke-static {v0, p2}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    new-instance v0, LEi/L;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, p0, v1}, LEi/L;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, p1}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lqj/M;->a:Lqj/M;

    .line 20
    .line 21
    invoke-static {p1, v0}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, LFj/x;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :goto_0
    move-object v1, p1

    .line 35
    check-cast v1, LFj/x$a;

    .line 36
    .line 37
    invoke-virtual {v1}, LFj/x$a;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {v1}, LFj/x$a;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    sget-object p1, Lqj/N$a;->a:Lqj/N$a;

    .line 52
    .line 53
    invoke-static {p1, p2}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {p1}, LFj/t;->z(LFj/i;)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-ge v1, p1, :cond_1

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    iget-object p0, p0, Lqj/N;->a:Lqj/n;

    .line 77
    .line 78
    iget-object p0, p0, Lqj/n;->a:Lqj/l;

    .line 79
    .line 80
    iget-object p0, p0, Lqj/l;->l:LEi/H;

    .line 81
    .line 82
    invoke-virtual {p0, p2, v0}, LEi/H;->a(Ldj/b;Ljava/util/List;)LEi/e;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0
.end method


# virtual methods
.method public final b()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lqj/N;->g:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Iterable;

    .line 8
    .line 9
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final c(I)LEi/g0;
    .locals 2

    .line 1
    iget-object v0, p0, Lqj/N;->g:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LEi/g0;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lqj/N;->b:Lqj/N;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lqj/N;->c(I)LEi/g0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0

    .line 26
    :cond_1
    return-object v0
.end method

.method public final d(LYi/p;Z)Luj/H;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/16 v5, 0x40

    .line 6
    .line 7
    const/16 v6, 0x20

    .line 8
    .line 9
    const/4 v8, 0x1

    .line 10
    const/16 v9, 0x10

    .line 11
    .line 12
    const-string v10, "proto"

    .line 13
    .line 14
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget v10, v1, LYi/p;->c:I

    .line 18
    .line 19
    and-int/lit8 v11, v10, 0x10

    .line 20
    .line 21
    const/4 v12, 0x0

    .line 22
    if-ne v11, v9, :cond_0

    .line 23
    .line 24
    move v11, v8

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v11, v12

    .line 27
    :goto_0
    const/16 v13, 0x80

    .line 28
    .line 29
    iget-object v14, v0, Lqj/N;->a:Lqj/n;

    .line 30
    .line 31
    if-eqz v11, :cond_1

    .line 32
    .line 33
    iget v10, v1, LYi/p;->j:I

    .line 34
    .line 35
    iget-object v11, v14, Lqj/n;->b:Laj/c;

    .line 36
    .line 37
    invoke-static {v11, v10}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    iget-boolean v10, v10, Ldj/b;->c:Z

    .line 42
    .line 43
    if-eqz v10, :cond_2

    .line 44
    .line 45
    iget-object v10, v14, Lqj/n;->a:Lqj/l;

    .line 46
    .line 47
    iget-object v10, v10, Lqj/l;->g:Lqj/v;

    .line 48
    .line 49
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    and-int/2addr v10, v13

    .line 54
    if-ne v10, v13, :cond_2

    .line 55
    .line 56
    iget v10, v1, LYi/p;->x:I

    .line 57
    .line 58
    iget-object v11, v14, Lqj/n;->b:Laj/c;

    .line 59
    .line 60
    invoke-static {v11, v10}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    iget-boolean v10, v10, Ldj/b;->c:Z

    .line 65
    .line 66
    if-eqz v10, :cond_2

    .line 67
    .line 68
    iget-object v10, v14, Lqj/n;->a:Lqj/l;

    .line 69
    .line 70
    iget-object v10, v10, Lqj/l;->g:Lqj/v;

    .line 71
    .line 72
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_1
    iget v10, v1, LYi/p;->c:I

    .line 76
    .line 77
    and-int/lit8 v11, v10, 0x10

    .line 78
    .line 79
    if-ne v11, v9, :cond_3

    .line 80
    .line 81
    move v9, v8

    .line 82
    goto :goto_2

    .line 83
    :cond_3
    move v9, v12

    .line 84
    :goto_2
    const-string v11, "getTypeConstructor(...)"

    .line 85
    .line 86
    if-eqz v9, :cond_4

    .line 87
    .line 88
    iget v5, v1, LYi/p;->j:I

    .line 89
    .line 90
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    iget-object v6, v0, Lqj/N;->e:Ltj/h;

    .line 95
    .line 96
    invoke-interface {v6, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, LEi/h;

    .line 101
    .line 102
    if-nez v5, :cond_a

    .line 103
    .line 104
    iget v5, v1, LYi/p;->j:I

    .line 105
    .line 106
    invoke-static {v0, v1, v5}, Lqj/N;->h(Lqj/N;LYi/p;I)LEi/e;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    goto/16 :goto_4

    .line 111
    .line 112
    :cond_4
    and-int/lit8 v9, v10, 0x20

    .line 113
    .line 114
    if-ne v9, v6, :cond_5

    .line 115
    .line 116
    iget v5, v1, LYi/p;->k:I

    .line 117
    .line 118
    invoke-virtual {v0, v5}, Lqj/N;->c(I)LEi/g0;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    if-nez v5, :cond_a

    .line 123
    .line 124
    sget-object v5, Lwj/l;->a:Lwj/l;

    .line 125
    .line 126
    sget-object v5, Lwj/k;->CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER:Lwj/k;

    .line 127
    .line 128
    iget v6, v1, LYi/p;->k:I

    .line 129
    .line 130
    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    iget-object v9, v0, Lqj/N;->d:Ljava/lang/String;

    .line 135
    .line 136
    filled-new-array {v6, v9}, [Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-static {v5, v6}, Lwj/l;->d(Lwj/k;[Ljava/lang/String;)Lwj/j;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    goto/16 :goto_5

    .line 145
    .line 146
    :cond_5
    and-int/lit8 v6, v10, 0x40

    .line 147
    .line 148
    if-ne v6, v5, :cond_9

    .line 149
    .line 150
    iget-object v5, v14, Lqj/n;->b:Laj/c;

    .line 151
    .line 152
    iget v6, v1, LYi/p;->l:I

    .line 153
    .line 154
    invoke-interface {v5, v6}, Laj/c;->c(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-virtual {v0}, Lqj/N;->b()Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    check-cast v6, Ljava/lang/Iterable;

    .line 163
    .line 164
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    :cond_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 169
    .line 170
    .line 171
    move-result v9

    .line 172
    if-eqz v9, :cond_7

    .line 173
    .line 174
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v9

    .line 178
    move-object v10, v9

    .line 179
    check-cast v10, LEi/g0;

    .line 180
    .line 181
    invoke-interface {v10}, LEi/k;->getName()Ldj/f;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    invoke-virtual {v10}, Ldj/f;->e()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    invoke-static {v10, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    if-eqz v10, :cond_6

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_7
    const/4 v9, 0x0

    .line 197
    :goto_3
    move-object v6, v9

    .line 198
    check-cast v6, LEi/g0;

    .line 199
    .line 200
    if-nez v6, :cond_8

    .line 201
    .line 202
    sget-object v6, Lwj/l;->a:Lwj/l;

    .line 203
    .line 204
    sget-object v6, Lwj/k;->CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME:Lwj/k;

    .line 205
    .line 206
    iget-object v9, v14, Lqj/n;->c:LEi/k;

    .line 207
    .line 208
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    filled-new-array {v5, v9}, [Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-static {v6, v5}, Lwj/l;->d(Lwj/k;[Ljava/lang/String;)Lwj/j;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    goto :goto_5

    .line 221
    :cond_8
    move-object v5, v6

    .line 222
    goto :goto_4

    .line 223
    :cond_9
    and-int/lit16 v5, v10, 0x80

    .line 224
    .line 225
    if-ne v5, v13, :cond_b

    .line 226
    .line 227
    iget v5, v1, LYi/p;->x:I

    .line 228
    .line 229
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    iget-object v6, v0, Lqj/N;->f:Ltj/h;

    .line 234
    .line 235
    invoke-interface {v6, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    check-cast v5, LEi/h;

    .line 240
    .line 241
    if-nez v5, :cond_a

    .line 242
    .line 243
    iget v5, v1, LYi/p;->x:I

    .line 244
    .line 245
    invoke-static {v0, v1, v5}, Lqj/N;->h(Lqj/N;LYi/p;I)LEi/e;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    :cond_a
    :goto_4
    invoke-interface {v5}, LEi/h;->i()Luj/Y;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_b
    sget-object v5, Lwj/l;->a:Lwj/l;

    .line 258
    .line 259
    sget-object v5, Lwj/k;->UNKNOWN_TYPE:Lwj/k;

    .line 260
    .line 261
    new-array v6, v12, [Ljava/lang/String;

    .line 262
    .line 263
    invoke-static {v5, v6}, Lwj/l;->d(Lwj/k;[Ljava/lang/String;)Lwj/j;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    :goto_5
    invoke-interface {v5}, Luj/Y;->d()LEi/h;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    invoke-static {v6}, Lwj/l;->f(LEi/k;)Z

    .line 272
    .line 273
    .line 274
    move-result v6

    .line 275
    if-eqz v6, :cond_c

    .line 276
    .line 277
    sget-object v0, Lwj/l;->a:Lwj/l;

    .line 278
    .line 279
    sget-object v0, Lwj/k;->TYPE_FOR_ERROR_TYPE_CONSTRUCTOR:Lwj/k;

    .line 280
    .line 281
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    filled-new-array {v1}, [Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    const-string v2, "kind"

    .line 290
    .line 291
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 295
    .line 296
    invoke-static {v1, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    check-cast v1, [Ljava/lang/String;

    .line 301
    .line 302
    invoke-static {v0, v2, v5, v1}, Lwj/l;->e(Lwj/k;Ljava/util/List;Luj/Y;[Ljava/lang/String;)Lwj/i;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    return-object v0

    .line 307
    :cond_c
    new-instance v6, Lsj/a;

    .line 308
    .line 309
    iget-object v9, v14, Lqj/n;->a:Lqj/l;

    .line 310
    .line 311
    iget-object v9, v9, Lqj/l;->a:Ltj/c;

    .line 312
    .line 313
    new-instance v10, Lqj/L;

    .line 314
    .line 315
    invoke-direct {v10, v1, v0}, Lqj/L;-><init>(LYi/p;Lqj/N;)V

    .line 316
    .line 317
    .line 318
    invoke-direct {v6, v9, v10}, Lsj/a;-><init>(Ltj/c;Loi/a;)V

    .line 319
    .line 320
    .line 321
    iget-object v9, v14, Lqj/n;->a:Lqj/l;

    .line 322
    .line 323
    iget-object v10, v9, Lqj/l;->r:Ljava/util/List;

    .line 324
    .line 325
    iget-object v13, v14, Lqj/n;->c:LEi/k;

    .line 326
    .line 327
    invoke-static {v10, v6, v5, v13}, Lqj/N;->f(Ljava/util/List;LFi/g;Luj/Y;LEi/k;)Luj/W;

    .line 328
    .line 329
    .line 330
    move-result-object v10

    .line 331
    invoke-static {v1, v0}, Lqj/N;->e(LYi/p;Lqj/N;)Ljava/util/ArrayList;

    .line 332
    .line 333
    .line 334
    move-result-object v15

    .line 335
    new-instance v2, Ljava/util/ArrayList;

    .line 336
    .line 337
    const/16 v12, 0xa

    .line 338
    .line 339
    invoke-static {v15, v12}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 340
    .line 341
    .line 342
    move-result v12

    .line 343
    invoke-direct {v2, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 347
    .line 348
    .line 349
    move-result-object v12

    .line 350
    const/4 v15, 0x0

    .line 351
    :goto_6
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 352
    .line 353
    .line 354
    move-result v16

    .line 355
    const/16 v17, 0x0

    .line 356
    .line 357
    iget-object v7, v14, Lqj/n;->d:Laj/g;

    .line 358
    .line 359
    if-eqz v16, :cond_17

    .line 360
    .line 361
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v16

    .line 365
    add-int/lit8 v18, v15, 0x1

    .line 366
    .line 367
    if-ltz v15, :cond_16

    .line 368
    .line 369
    move-object/from16 v4, v16

    .line 370
    .line 371
    check-cast v4, LYi/p$b;

    .line 372
    .line 373
    invoke-interface {v5}, Luj/Y;->getParameters()Ljava/util/List;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    const-string v8, "getParameters(...)"

    .line 378
    .line 379
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-static {v15, v3}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    check-cast v3, LEi/g0;

    .line 387
    .line 388
    iget-object v8, v4, LYi/p$b;->c:LYi/p$b$c;

    .line 389
    .line 390
    sget-object v15, LYi/p$b$c;->STAR:LYi/p$b$c;

    .line 391
    .line 392
    if-ne v8, v15, :cond_e

    .line 393
    .line 394
    if-nez v3, :cond_d

    .line 395
    .line 396
    new-instance v3, Luj/M;

    .line 397
    .line 398
    iget-object v4, v9, Lqj/l;->b:LEi/D;

    .line 399
    .line 400
    invoke-interface {v4}, LEi/D;->j()LBi/m;

    .line 401
    .line 402
    .line 403
    move-result-object v4

    .line 404
    invoke-direct {v3, v4}, Luj/M;-><init>(LBi/m;)V

    .line 405
    .line 406
    .line 407
    :goto_7
    const/4 v8, 0x4

    .line 408
    goto/16 :goto_a

    .line 409
    .line 410
    :cond_d
    new-instance v4, Luj/O;

    .line 411
    .line 412
    invoke-direct {v4, v3}, Luj/O;-><init>(LEi/g0;)V

    .line 413
    .line 414
    .line 415
    move-object v3, v4

    .line 416
    goto :goto_7

    .line 417
    :cond_e
    const-string v3, "getProjection(...)"

    .line 418
    .line 419
    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    sget-object v3, Lqj/I$a;->d:[I

    .line 423
    .line 424
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 425
    .line 426
    .line 427
    move-result v15

    .line 428
    aget v3, v3, v15

    .line 429
    .line 430
    const/4 v15, 0x1

    .line 431
    if-eq v3, v15, :cond_12

    .line 432
    .line 433
    const/4 v15, 0x2

    .line 434
    if-eq v3, v15, :cond_11

    .line 435
    .line 436
    const/4 v15, 0x3

    .line 437
    if-eq v3, v15, :cond_10

    .line 438
    .line 439
    const/4 v15, 0x4

    .line 440
    if-eq v3, v15, :cond_f

    .line 441
    .line 442
    new-instance v0, Lai/n;

    .line 443
    .line 444
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 445
    .line 446
    .line 447
    throw v0

    .line 448
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 449
    .line 450
    new-instance v1, Ljava/lang/StringBuilder;

    .line 451
    .line 452
    const-string v2, "Only IN, OUT and INV are supported. Actual argument: "

    .line 453
    .line 454
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 458
    .line 459
    .line 460
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    throw v0

    .line 468
    :cond_10
    sget-object v3, Luj/p0;->INVARIANT:Luj/p0;

    .line 469
    .line 470
    goto :goto_8

    .line 471
    :cond_11
    sget-object v3, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 472
    .line 473
    goto :goto_8

    .line 474
    :cond_12
    sget-object v3, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 475
    .line 476
    :goto_8
    iget v8, v4, LYi/p$b;->b:I

    .line 477
    .line 478
    move/from16 v16, v8

    .line 479
    .line 480
    const/4 v15, 0x2

    .line 481
    and-int/lit8 v8, v16, 0x2

    .line 482
    .line 483
    if-ne v8, v15, :cond_13

    .line 484
    .line 485
    iget-object v7, v4, LYi/p$b;->d:LYi/p;

    .line 486
    .line 487
    const/4 v8, 0x4

    .line 488
    goto :goto_9

    .line 489
    :cond_13
    const/4 v8, 0x4

    .line 490
    and-int/lit8 v15, v16, 0x4

    .line 491
    .line 492
    if-ne v15, v8, :cond_14

    .line 493
    .line 494
    iget v15, v4, LYi/p$b;->e:I

    .line 495
    .line 496
    invoke-virtual {v7, v15}, Laj/g;->a(I)LYi/p;

    .line 497
    .line 498
    .line 499
    move-result-object v7

    .line 500
    goto :goto_9

    .line 501
    :cond_14
    move-object/from16 v7, v17

    .line 502
    .line 503
    :goto_9
    if-nez v7, :cond_15

    .line 504
    .line 505
    new-instance v3, Luj/f0;

    .line 506
    .line 507
    sget-object v7, Lwj/k;->NO_RECORDED_TYPE:Lwj/k;

    .line 508
    .line 509
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v4

    .line 513
    filled-new-array {v4}, [Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    invoke-static {v7, v4}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 518
    .line 519
    .line 520
    move-result-object v4

    .line 521
    invoke-direct {v3, v4}, Luj/f0;-><init>(Luj/z;)V

    .line 522
    .line 523
    .line 524
    goto :goto_a

    .line 525
    :cond_15
    new-instance v4, Luj/f0;

    .line 526
    .line 527
    invoke-virtual {v0, v7}, Lqj/N;->g(LYi/p;)Luj/z;

    .line 528
    .line 529
    .line 530
    move-result-object v7

    .line 531
    invoke-direct {v4, v7, v3}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 532
    .line 533
    .line 534
    move-object v3, v4

    .line 535
    :goto_a
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 536
    .line 537
    .line 538
    move/from16 v15, v18

    .line 539
    .line 540
    const/4 v8, 0x1

    .line 541
    goto/16 :goto_6

    .line 542
    .line 543
    :cond_16
    invoke-static {}, Lbi/o;->z()V

    .line 544
    .line 545
    .line 546
    throw v17

    .line 547
    :cond_17
    invoke-static {v2}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    invoke-interface {v5}, Luj/Y;->d()LEi/h;

    .line 552
    .line 553
    .line 554
    move-result-object v3

    .line 555
    if-eqz p2, :cond_1b

    .line 556
    .line 557
    instance-of v4, v3, LEi/f0;

    .line 558
    .line 559
    if-eqz v4, :cond_1b

    .line 560
    .line 561
    check-cast v3, LEi/f0;

    .line 562
    .line 563
    const-string v4, "<this>"

    .line 564
    .line 565
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    const-string v4, "arguments"

    .line 569
    .line 570
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 571
    .line 572
    .line 573
    new-instance v19, Luj/S;

    .line 574
    .line 575
    invoke-direct/range {v19 .. v19}, Ljava/lang/Object;-><init>()V

    .line 576
    .line 577
    .line 578
    move-object/from16 v4, v17

    .line 579
    .line 580
    invoke-static {v4, v3, v2}, Luj/T$a;->a(Luj/T;LEi/f0;Ljava/util/List;)Luj/T;

    .line 581
    .line 582
    .line 583
    move-result-object v20

    .line 584
    sget-object v2, Luj/W;->b:Luj/W$a;

    .line 585
    .line 586
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 587
    .line 588
    .line 589
    sget-object v2, Luj/W;->c:Luj/W;

    .line 590
    .line 591
    const-string v3, "attributes"

    .line 592
    .line 593
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    const/16 v22, 0x0

    .line 597
    .line 598
    const/16 v23, 0x0

    .line 599
    .line 600
    const/16 v24, 0x1

    .line 601
    .line 602
    move-object/from16 v21, v2

    .line 603
    .line 604
    invoke-virtual/range {v19 .. v24}, Luj/S;->c(Luj/T;Luj/W;ZIZ)Luj/H;

    .line 605
    .line 606
    .line 607
    move-result-object v2

    .line 608
    iget-object v3, v9, Lqj/l;->r:Ljava/util/List;

    .line 609
    .line 610
    invoke-virtual {v2}, Luj/z;->getAnnotations()LFi/g;

    .line 611
    .line 612
    .line 613
    move-result-object v4

    .line 614
    invoke-static {v6, v4}, Lbi/v;->s0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 615
    .line 616
    .line 617
    move-result-object v4

    .line 618
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 619
    .line 620
    .line 621
    move-result v6

    .line 622
    if-eqz v6, :cond_18

    .line 623
    .line 624
    sget-object v4, LFi/g$a;->a:LFi/g$a$a;

    .line 625
    .line 626
    goto :goto_b

    .line 627
    :cond_18
    new-instance v6, LFi/h;

    .line 628
    .line 629
    invoke-direct {v6, v4}, LFi/h;-><init>(Ljava/util/List;)V

    .line 630
    .line 631
    .line 632
    move-object v4, v6

    .line 633
    :goto_b
    invoke-static {v3, v4, v5, v13}, Lqj/N;->f(Ljava/util/List;LFi/g;Luj/Y;LEi/k;)Luj/W;

    .line 634
    .line 635
    .line 636
    move-result-object v3

    .line 637
    invoke-static {v2}, Luj/m0;->e(Luj/z;)Z

    .line 638
    .line 639
    .line 640
    move-result v4

    .line 641
    if-nez v4, :cond_1a

    .line 642
    .line 643
    iget-boolean v4, v1, LYi/p;->e:Z

    .line 644
    .line 645
    if-eqz v4, :cond_19

    .line 646
    .line 647
    goto :goto_c

    .line 648
    :cond_19
    const/4 v8, 0x0

    .line 649
    goto :goto_d

    .line 650
    :cond_1a
    :goto_c
    const/4 v8, 0x1

    .line 651
    :goto_d
    invoke-virtual {v2, v8}, Luj/H;->O0(Z)Luj/H;

    .line 652
    .line 653
    .line 654
    move-result-object v2

    .line 655
    invoke-virtual {v2, v3}, Luj/H;->P0(Luj/W;)Luj/H;

    .line 656
    .line 657
    .line 658
    move-result-object v2

    .line 659
    :goto_e
    const/4 v4, 0x0

    .line 660
    goto/16 :goto_15

    .line 661
    .line 662
    :cond_1b
    sget-object v3, Laj/b;->a:Laj/b$a;

    .line 663
    .line 664
    iget v4, v1, LYi/p;->Q:I

    .line 665
    .line 666
    invoke-virtual {v3, v4}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 667
    .line 668
    .line 669
    move-result-object v3

    .line 670
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 671
    .line 672
    .line 673
    move-result v3

    .line 674
    if-eqz v3, :cond_2a

    .line 675
    .line 676
    iget-boolean v3, v1, LYi/p;->e:Z

    .line 677
    .line 678
    invoke-interface {v5}, Luj/Y;->getParameters()Ljava/util/List;

    .line 679
    .line 680
    .line 681
    move-result-object v4

    .line 682
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 683
    .line 684
    .line 685
    move-result v4

    .line 686
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 687
    .line 688
    .line 689
    move-result v6

    .line 690
    sub-int/2addr v4, v6

    .line 691
    if-eqz v4, :cond_1f

    .line 692
    .line 693
    const/4 v15, 0x1

    .line 694
    if-eq v4, v15, :cond_1d

    .line 695
    .line 696
    :cond_1c
    :goto_f
    const/4 v4, 0x0

    .line 697
    goto/16 :goto_14

    .line 698
    .line 699
    :cond_1d
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 700
    .line 701
    .line 702
    move-result v4

    .line 703
    sub-int/2addr v4, v15

    .line 704
    if-ltz v4, :cond_1e

    .line 705
    .line 706
    invoke-interface {v5}, Luj/Y;->j()LBi/m;

    .line 707
    .line 708
    .line 709
    move-result-object v6

    .line 710
    invoke-virtual {v6, v4}, LBi/m;->w(I)LEi/e;

    .line 711
    .line 712
    .line 713
    move-result-object v4

    .line 714
    invoke-interface {v4}, LEi/h;->i()Luj/Y;

    .line 715
    .line 716
    .line 717
    move-result-object v4

    .line 718
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 719
    .line 720
    .line 721
    const/4 v6, 0x0

    .line 722
    invoke-static {v10, v4, v2, v3, v6}, Luj/C;->c(Luj/W;Luj/Y;Ljava/util/List;ZLvj/g;)Luj/H;

    .line 723
    .line 724
    .line 725
    move-result-object v17

    .line 726
    move-object/from16 v4, v17

    .line 727
    .line 728
    goto/16 :goto_14

    .line 729
    .line 730
    :cond_1e
    const/4 v6, 0x0

    .line 731
    move-object v4, v6

    .line 732
    goto/16 :goto_14

    .line 733
    .line 734
    :cond_1f
    const/4 v6, 0x0

    .line 735
    invoke-static {v10, v5, v2, v3, v6}, Luj/C;->c(Luj/W;Luj/Y;Ljava/util/List;ZLvj/g;)Luj/H;

    .line 736
    .line 737
    .line 738
    move-result-object v4

    .line 739
    invoke-virtual {v4}, Luj/z;->n0()Luj/Y;

    .line 740
    .line 741
    .line 742
    move-result-object v3

    .line 743
    invoke-interface {v3}, Luj/Y;->d()LEi/h;

    .line 744
    .line 745
    .line 746
    move-result-object v3

    .line 747
    if-eqz v3, :cond_20

    .line 748
    .line 749
    invoke-static {v3}, LBi/i;->e(LEi/h;)LCi/f;

    .line 750
    .line 751
    .line 752
    move-result-object v3

    .line 753
    goto :goto_10

    .line 754
    :cond_20
    const/4 v3, 0x0

    .line 755
    :goto_10
    sget-object v6, LCi/f$a;->c:LCi/f$a;

    .line 756
    .line 757
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 758
    .line 759
    .line 760
    move-result v3

    .line 761
    if-nez v3, :cond_21

    .line 762
    .line 763
    goto :goto_f

    .line 764
    :cond_21
    invoke-static {v4}, LBi/i;->g(Luj/z;)Ljava/util/List;

    .line 765
    .line 766
    .line 767
    move-result-object v3

    .line 768
    invoke-static {v3}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 769
    .line 770
    .line 771
    move-result-object v3

    .line 772
    check-cast v3, Luj/d0;

    .line 773
    .line 774
    if-eqz v3, :cond_1c

    .line 775
    .line 776
    invoke-interface {v3}, Luj/d0;->getType()Luj/z;

    .line 777
    .line 778
    .line 779
    move-result-object v3

    .line 780
    if-nez v3, :cond_22

    .line 781
    .line 782
    goto :goto_f

    .line 783
    :cond_22
    invoke-virtual {v3}, Luj/z;->n0()Luj/Y;

    .line 784
    .line 785
    .line 786
    move-result-object v6

    .line 787
    invoke-interface {v6}, Luj/Y;->d()LEi/h;

    .line 788
    .line 789
    .line 790
    move-result-object v6

    .line 791
    if-eqz v6, :cond_23

    .line 792
    .line 793
    invoke-static {v6}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 794
    .line 795
    .line 796
    move-result-object v6

    .line 797
    goto :goto_11

    .line 798
    :cond_23
    const/4 v6, 0x0

    .line 799
    :goto_11
    invoke-virtual {v3}, Luj/z;->y()Ljava/util/List;

    .line 800
    .line 801
    .line 802
    move-result-object v8

    .line 803
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 804
    .line 805
    .line 806
    move-result v8

    .line 807
    const/4 v15, 0x1

    .line 808
    if-ne v8, v15, :cond_28

    .line 809
    .line 810
    sget-object v8, LBi/s;->g:Ldj/c;

    .line 811
    .line 812
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    move-result v8

    .line 816
    if-nez v8, :cond_24

    .line 817
    .line 818
    sget-object v8, Lqj/O;->a:Ldj/c;

    .line 819
    .line 820
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 821
    .line 822
    .line 823
    move-result v6

    .line 824
    if-nez v6, :cond_24

    .line 825
    .line 826
    goto :goto_14

    .line 827
    :cond_24
    invoke-virtual {v3}, Luj/z;->y()Ljava/util/List;

    .line 828
    .line 829
    .line 830
    move-result-object v3

    .line 831
    invoke-static {v3}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v3

    .line 835
    check-cast v3, Luj/d0;

    .line 836
    .line 837
    invoke-interface {v3}, Luj/d0;->getType()Luj/z;

    .line 838
    .line 839
    .line 840
    move-result-object v3

    .line 841
    const-string v6, "getType(...)"

    .line 842
    .line 843
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    instance-of v6, v13, LEi/a;

    .line 847
    .line 848
    if-eqz v6, :cond_25

    .line 849
    .line 850
    move-object v6, v13

    .line 851
    check-cast v6, LEi/a;

    .line 852
    .line 853
    goto :goto_12

    .line 854
    :cond_25
    const/4 v6, 0x0

    .line 855
    :goto_12
    if-eqz v6, :cond_26

    .line 856
    .line 857
    invoke-static {v6}, Lkj/d;->c(LEi/l;)Ldj/c;

    .line 858
    .line 859
    .line 860
    move-result-object v6

    .line 861
    goto :goto_13

    .line 862
    :cond_26
    const/4 v6, 0x0

    .line 863
    :goto_13
    sget-object v8, Lqj/K;->a:Ldj/c;

    .line 864
    .line 865
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 866
    .line 867
    .line 868
    move-result v6

    .line 869
    if-eqz v6, :cond_27

    .line 870
    .line 871
    invoke-static {v4, v3}, Lqj/N;->a(Luj/H;Luj/z;)Luj/H;

    .line 872
    .line 873
    .line 874
    move-result-object v4

    .line 875
    goto :goto_14

    .line 876
    :cond_27
    invoke-static {v4, v3}, Lqj/N;->a(Luj/H;Luj/z;)Luj/H;

    .line 877
    .line 878
    .line 879
    move-result-object v4

    .line 880
    :cond_28
    :goto_14
    if-nez v4, :cond_29

    .line 881
    .line 882
    sget-object v3, Lwj/l;->a:Lwj/l;

    .line 883
    .line 884
    sget-object v3, Lwj/k;->INCONSISTENT_SUSPEND_FUNCTION:Lwj/k;

    .line 885
    .line 886
    const/4 v4, 0x0

    .line 887
    new-array v6, v4, [Ljava/lang/String;

    .line 888
    .line 889
    invoke-static {v3, v2, v5, v6}, Lwj/l;->e(Lwj/k;Ljava/util/List;Luj/Y;[Ljava/lang/String;)Lwj/i;

    .line 890
    .line 891
    .line 892
    move-result-object v2

    .line 893
    goto/16 :goto_e

    .line 894
    .line 895
    :cond_29
    move-object v2, v4

    .line 896
    goto/16 :goto_e

    .line 897
    .line 898
    :cond_2a
    iget-boolean v3, v1, LYi/p;->e:Z

    .line 899
    .line 900
    const/4 v4, 0x0

    .line 901
    invoke-static {v10, v5, v2, v3, v4}, Luj/C;->c(Luj/W;Luj/Y;Ljava/util/List;ZLvj/g;)Luj/H;

    .line 902
    .line 903
    .line 904
    move-result-object v2

    .line 905
    sget-object v3, Laj/b;->b:Laj/b$a;

    .line 906
    .line 907
    iget v5, v1, LYi/p;->Q:I

    .line 908
    .line 909
    invoke-virtual {v3, v5}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 910
    .line 911
    .line 912
    move-result-object v3

    .line 913
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 914
    .line 915
    .line 916
    move-result v3

    .line 917
    if-eqz v3, :cond_2c

    .line 918
    .line 919
    const/4 v15, 0x1

    .line 920
    invoke-static {v2, v15}, Luj/n$a;->a(Luj/o0;Z)Luj/n;

    .line 921
    .line 922
    .line 923
    move-result-object v3

    .line 924
    if-eqz v3, :cond_2b

    .line 925
    .line 926
    move-object v2, v3

    .line 927
    goto :goto_15

    .line 928
    :cond_2b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 929
    .line 930
    new-instance v1, Ljava/lang/StringBuilder;

    .line 931
    .line 932
    const-string v3, "null DefinitelyNotNullType for \'"

    .line 933
    .line 934
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 935
    .line 936
    .line 937
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 938
    .line 939
    .line 940
    const/16 v2, 0x27

    .line 941
    .line 942
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 943
    .line 944
    .line 945
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 946
    .line 947
    .line 948
    move-result-object v1

    .line 949
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 950
    .line 951
    .line 952
    move-result-object v1

    .line 953
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 954
    .line 955
    .line 956
    throw v0

    .line 957
    :cond_2c
    :goto_15
    iget v3, v1, LYi/p;->c:I

    .line 958
    .line 959
    const/16 v5, 0x400

    .line 960
    .line 961
    and-int/lit16 v6, v3, 0x400

    .line 962
    .line 963
    if-ne v6, v5, :cond_2d

    .line 964
    .line 965
    iget-object v7, v1, LYi/p;->L:LYi/p;

    .line 966
    .line 967
    goto :goto_16

    .line 968
    :cond_2d
    const/16 v5, 0x800

    .line 969
    .line 970
    and-int/2addr v3, v5

    .line 971
    if-ne v3, v5, :cond_2e

    .line 972
    .line 973
    iget v1, v1, LYi/p;->M:I

    .line 974
    .line 975
    invoke-virtual {v7, v1}, Laj/g;->a(I)LYi/p;

    .line 976
    .line 977
    .line 978
    move-result-object v7

    .line 979
    goto :goto_16

    .line 980
    :cond_2e
    move-object v7, v4

    .line 981
    :goto_16
    if-eqz v7, :cond_2f

    .line 982
    .line 983
    const/4 v4, 0x0

    .line 984
    invoke-virtual {v0, v7, v4}, Lqj/N;->d(LYi/p;Z)Luj/H;

    .line 985
    .line 986
    .line 987
    move-result-object v0

    .line 988
    invoke-static {v2, v0}, Luj/L;->c(Luj/H;Luj/H;)Luj/H;

    .line 989
    .line 990
    .line 991
    move-result-object v0

    .line 992
    return-object v0

    .line 993
    :cond_2f
    return-object v2
.end method

.method public final g(LYi/p;)Luj/z;
    .locals 8

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p1, LYi/p;->c:I

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    and-int/2addr v0, v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    move v0, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lqj/N;->a:Lqj/n;

    .line 19
    .line 20
    iget-object v1, v0, Lqj/n;->b:Laj/c;

    .line 21
    .line 22
    iget v3, p1, LYi/p;->f:I

    .line 23
    .line 24
    invoke-interface {v1, v3}, Laj/c;->c(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p0, p1, v2}, Lqj/N;->d(LYi/p;Z)Luj/H;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    iget-object v4, v0, Lqj/n;->d:Laj/g;

    .line 33
    .line 34
    iget v5, p1, LYi/p;->c:I

    .line 35
    .line 36
    and-int/lit8 v6, v5, 0x4

    .line 37
    .line 38
    const/4 v7, 0x4

    .line 39
    if-ne v6, v7, :cond_1

    .line 40
    .line 41
    iget-object v4, p1, LYi/p;->g:LYi/p;

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v6, 0x8

    .line 45
    .line 46
    and-int/2addr v5, v6

    .line 47
    if-ne v5, v6, :cond_2

    .line 48
    .line 49
    iget v5, p1, LYi/p;->h:I

    .line 50
    .line 51
    invoke-virtual {v4, v5}, Laj/g;->a(I)LYi/p;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    const/4 v4, 0x0

    .line 57
    :goto_1
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v4, v2}, Lqj/N;->d(LYi/p;Z)Luj/H;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 65
    .line 66
    iget-object v0, v0, Lqj/l;->j:Lqj/s;

    .line 67
    .line 68
    invoke-interface {v0, p1, v1, v3, p0}, Lqj/s;->a(LYi/p;Ljava/lang/String;Luj/H;Luj/H;)Luj/z;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0

    .line 73
    :cond_3
    invoke-virtual {p0, p1, v2}, Lqj/N;->d(LYi/p;Z)Luj/H;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lqj/N;->c:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lqj/N;->b:Lqj/N;

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const-string p0, ""

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v2, ". Child of "

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lqj/N;->c:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method
