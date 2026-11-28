.class public Landroidx/paging/g;
.super Landroidx/paging/T;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/T<",
        "TV;>;"
    }
.end annotation


# static fields
.field public static final synthetic Y:I


# instance fields
.field public H:I

.field public L:I

.field public M:Z

.field public Q:Z

.field public T:I

.field public U:I

.field public V:Z

.field public final W:Z

.field public final X:Landroidx/paging/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/r<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final l:Landroidx/paging/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/b0<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final x:Landroidx/paging/T$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/T$a<",
            "TV;>;"
        }
    .end annotation
.end field

.field public final y:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TK;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LNj/C;LNj/C;LNj/G;Landroidx/paging/T$a;Landroidx/paging/T$d;Landroidx/paging/b0$b$b;Landroidx/paging/b0;Ljava/lang/Object;)V
    .locals 10

    .line 1
    move-object/from16 v8, p6

    .line 2
    .line 3
    move-object/from16 v1, p7

    .line 4
    .line 5
    const-string v0, "pagingSource"

    .line 6
    .line 7
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "coroutineScope"

    .line 11
    .line 12
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "notifyDispatcher"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "backgroundDispatcher"

    .line 21
    .line 22
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "config"

    .line 26
    .line 27
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "initialPage"

    .line 31
    .line 32
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v4, Landroidx/paging/V;

    .line 36
    .line 37
    invoke-direct {v4}, Landroidx/paging/V;-><init>()V

    .line 38
    .line 39
    .line 40
    move-object v0, p0

    .line 41
    move-object v3, p1

    .line 42
    move-object v2, p3

    .line 43
    move-object v5, p5

    .line 44
    invoke-direct/range {v0 .. v5}, Landroidx/paging/T;-><init>(Landroidx/paging/b0;LNj/G;LNj/C;Landroidx/paging/V;Landroidx/paging/T$d;)V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Landroidx/paging/g;->l:Landroidx/paging/b0;

    .line 48
    .line 49
    iput-object p4, p0, Landroidx/paging/g;->x:Landroidx/paging/T$a;

    .line 50
    .line 51
    move-object/from16 p4, p8

    .line 52
    .line 53
    iput-object p4, p0, Landroidx/paging/g;->y:Ljava/lang/Object;

    .line 54
    .line 55
    const p4, 0x7fffffff

    .line 56
    .line 57
    .line 58
    iput p4, p0, Landroidx/paging/g;->T:I

    .line 59
    .line 60
    const/high16 p4, -0x80000000

    .line 61
    .line 62
    iput p4, p0, Landroidx/paging/g;->U:I

    .line 63
    .line 64
    const/4 v9, 0x0

    .line 65
    iput-boolean v9, p0, Landroidx/paging/g;->W:Z

    .line 66
    .line 67
    new-instance v0, Landroidx/paging/r;

    .line 68
    .line 69
    iget-object v7, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 70
    .line 71
    const-string v2, "null cannot be cast to non-null type androidx.paging.LegacyPageFetcher.KeyProvider<K of androidx.paging.ContiguousPagedList>"

    .line 72
    .line 73
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    move-object v6, p0

    .line 77
    move-object v4, p1

    .line 78
    move-object v5, p2

    .line 79
    move-object v2, p5

    .line 80
    move-object v3, v1

    .line 81
    move-object v1, p3

    .line 82
    invoke-direct/range {v0 .. v7}, Landroidx/paging/r;-><init>(LNj/G;Landroidx/paging/T$d;Landroidx/paging/b0;LNj/C;LNj/C;Landroidx/paging/g;Landroidx/paging/r$a;)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, Landroidx/paging/g;->X:Landroidx/paging/r;

    .line 86
    .line 87
    iget-boolean p1, p5, Landroidx/paging/T$d;->c:Z

    .line 88
    .line 89
    iget p2, v8, Landroidx/paging/b0$b$b;->d:I

    .line 90
    .line 91
    if-eqz p1, :cond_3

    .line 92
    .line 93
    iget-object v0, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 94
    .line 95
    if-eq p2, p4, :cond_0

    .line 96
    .line 97
    move v1, p2

    .line 98
    goto :goto_0

    .line 99
    :cond_0
    move v1, v9

    .line 100
    :goto_0
    iget p1, v8, Landroidx/paging/b0$b$b;->e:I

    .line 101
    .line 102
    if-eq p1, p4, :cond_1

    .line 103
    .line 104
    move v3, p1

    .line 105
    goto :goto_1

    .line 106
    :cond_1
    move v3, v9

    .line 107
    :goto_1
    if-eq p2, p4, :cond_2

    .line 108
    .line 109
    if-eq p1, p4, :cond_2

    .line 110
    .line 111
    const/4 v9, 0x1

    .line 112
    :cond_2
    move v6, v9

    .line 113
    const/4 v4, 0x0

    .line 114
    move-object v5, p0

    .line 115
    move-object v2, v8

    .line 116
    invoke-virtual/range {v0 .. v6}, Landroidx/paging/V;->q(ILandroidx/paging/b0$b$b;IILandroidx/paging/g;Z)V

    .line 117
    .line 118
    .line 119
    move-object/from16 v2, p6

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_3
    iget-object v0, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 123
    .line 124
    if-eq p2, p4, :cond_4

    .line 125
    .line 126
    move v4, p2

    .line 127
    goto :goto_2

    .line 128
    :cond_4
    move v4, v9

    .line 129
    :goto_2
    const/4 v1, 0x0

    .line 130
    const/4 v3, 0x0

    .line 131
    const/4 v6, 0x0

    .line 132
    move-object v5, p0

    .line 133
    move-object/from16 v2, p6

    .line 134
    .line 135
    invoke-virtual/range {v0 .. v6}, Landroidx/paging/V;->q(ILandroidx/paging/b0$b$b;IILandroidx/paging/g;Z)V

    .line 136
    .line 137
    .line 138
    :goto_3
    sget-object p1, LT4/D;->REFRESH:LT4/D;

    .line 139
    .line 140
    iget-object p2, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 141
    .line 142
    invoke-virtual {p0, p1, p2}, Landroidx/paging/g;->H(LT4/D;Ljava/util/List;)V

    .line 143
    .line 144
    .line 145
    return-void
.end method


# virtual methods
.method public final D(LT4/D;Landroidx/paging/x$b;)V
    .locals 1

    .line 1
    const-string v0, "loadType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "loadState"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Landroidx/paging/g;->X:Landroidx/paging/r;

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2}, Landroidx/paging/T$e;->b(LT4/D;Landroidx/paging/x;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final E(ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/paging/g;->x:Landroidx/paging/T$a;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, v0, Landroidx/paging/V;->a:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroidx/paging/b0$b$b;

    .line 17
    .line 18
    iget-object p1, p1, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 19
    .line 20
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Landroidx/paging/T$a;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    if-eqz p2, :cond_1

    .line 28
    .line 29
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, v0, Landroidx/paging/V;->a:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-static {p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Landroidx/paging/b0$b$b;

    .line 39
    .line 40
    iget-object p1, p1, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 41
    .line 42
    invoke-static {p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, Landroidx/paging/T$a;->a(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
.end method

.method public final F(II)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object p0, p0, Landroidx/paging/T;->h:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-static {p0}, Lbi/v;->x0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Iterable;

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroidx/paging/T$b;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0, p1, p2}, Landroidx/paging/T$b;->c(II)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    :goto_1
    return-void
.end method

.method public final H(LT4/D;Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/D;",
            "Ljava/util/List<",
            "+TV;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/paging/g;->x:Landroidx/paging/T$a;

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/paging/V;->getSize()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    move v5, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v5, v3

    .line 18
    :goto_0
    if-nez v5, :cond_1

    .line 19
    .line 20
    sget-object v1, LT4/D;->PREPEND:LT4/D;

    .line 21
    .line 22
    if-ne p1, v1, :cond_1

    .line 23
    .line 24
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    move v7, v2

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v7, v3

    .line 33
    :goto_1
    if-nez v5, :cond_2

    .line 34
    .line 35
    sget-object v1, LT4/D;->APPEND:LT4/D;

    .line 36
    .line 37
    if-ne p1, v1, :cond_2

    .line 38
    .line 39
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    move v8, v2

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move v8, v3

    .line 48
    :goto_2
    iget p1, p0, Landroidx/paging/g;->T:I

    .line 49
    .line 50
    const p2, 0x7fffffff

    .line 51
    .line 52
    .line 53
    if-ne p1, p2, :cond_3

    .line 54
    .line 55
    invoke-virtual {v0}, Landroidx/paging/V;->getSize()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iput p1, p0, Landroidx/paging/g;->T:I

    .line 60
    .line 61
    :cond_3
    iget p1, p0, Landroidx/paging/g;->U:I

    .line 62
    .line 63
    const/high16 p2, -0x80000000

    .line 64
    .line 65
    if-ne p1, p2, :cond_4

    .line 66
    .line 67
    iput v3, p0, Landroidx/paging/g;->U:I

    .line 68
    .line 69
    :cond_4
    if-nez v5, :cond_5

    .line 70
    .line 71
    if-nez v7, :cond_5

    .line 72
    .line 73
    if-eqz v8, :cond_6

    .line 74
    .line 75
    :cond_5
    new-instance v4, Landroidx/paging/f;

    .line 76
    .line 77
    const/4 v9, 0x0

    .line 78
    move-object v6, p0

    .line 79
    invoke-direct/range {v4 .. v9}, Landroidx/paging/f;-><init>(ZLandroidx/paging/g;ZZLkotlin/coroutines/Continuation;)V

    .line 80
    .line 81
    .line 82
    iget-object p0, v6, Landroidx/paging/T;->b:LNj/G;

    .line 83
    .line 84
    const/4 p1, 0x2

    .line 85
    iget-object p2, v6, Landroidx/paging/T;->c:LNj/C;

    .line 86
    .line 87
    const/4 v0, 0x0

    .line 88
    invoke-static {p0, p2, v0, v4, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 89
    .line 90
    .line 91
    :cond_6
    return-void
.end method

.method public final I(Z)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Landroidx/paging/g;->M:Z

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/paging/T;->e:Landroidx/paging/T$d;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Landroidx/paging/g;->T:I

    .line 10
    .line 11
    iget v4, v1, Landroidx/paging/T$d;->b:I

    .line 12
    .line 13
    if-gt v0, v4, :cond_0

    .line 14
    .line 15
    move v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v3

    .line 18
    :goto_0
    iget-boolean v4, p0, Landroidx/paging/g;->Q:Z

    .line 19
    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    iget v4, p0, Landroidx/paging/g;->U:I

    .line 23
    .line 24
    iget-object v5, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 25
    .line 26
    invoke-virtual {v5}, Landroidx/paging/V;->getSize()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    sub-int/2addr v5, v2

    .line 31
    iget v1, v1, Landroidx/paging/T$d;->b:I

    .line 32
    .line 33
    sub-int/2addr v5, v1

    .line 34
    if-lt v4, v5, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v2, v3

    .line 38
    :goto_1
    if-nez v0, :cond_2

    .line 39
    .line 40
    if-nez v2, :cond_2

    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    if-eqz v0, :cond_3

    .line 44
    .line 45
    iput-boolean v3, p0, Landroidx/paging/g;->M:Z

    .line 46
    .line 47
    :cond_3
    if-eqz v2, :cond_4

    .line 48
    .line 49
    iput-boolean v3, p0, Landroidx/paging/g;->Q:Z

    .line 50
    .line 51
    :cond_4
    if-eqz p1, :cond_5

    .line 52
    .line 53
    new-instance p1, Landroidx/paging/g$a;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-direct {p1, p0, v0, v2, v1}, Landroidx/paging/g$a;-><init>(Landroidx/paging/g;ZZLkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Landroidx/paging/T;->b:LNj/G;

    .line 60
    .line 61
    iget-object p0, p0, Landroidx/paging/T;->c:LNj/C;

    .line 62
    .line 63
    const/4 v2, 0x2

    .line 64
    invoke-static {v0, p0, v1, p1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_5
    invoke-virtual {p0, v0, v2}, Landroidx/paging/g;->E(ZZ)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final e(Landroidx/paging/b;)V
    .locals 2

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Landroidx/paging/g;->X:Landroidx/paging/r;

    .line 7
    .line 8
    iget-object p0, p0, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object v0, LT4/D;->REFRESH:LT4/D;

    .line 14
    .line 15
    iget-object v1, p0, Landroidx/paging/T$e;->a:Landroidx/paging/x;

    .line 16
    .line 17
    invoke-virtual {p1, v0, v1}, Landroidx/paging/b;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object v0, LT4/D;->PREPEND:LT4/D;

    .line 21
    .line 22
    iget-object v1, p0, Landroidx/paging/T$e;->b:Landroidx/paging/x;

    .line 23
    .line 24
    invoke-virtual {p1, v0, v1}, Landroidx/paging/b;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    sget-object v0, LT4/D;->APPEND:LT4/D;

    .line 28
    .line 29
    iget-object p0, p0, Landroidx/paging/T$e;->c:Landroidx/paging/x;

    .line 30
    .line 31
    invoke-virtual {p1, v0, p0}, Landroidx/paging/b;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final g()Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TK;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/paging/T;->e:Landroidx/paging/T$d;

    .line 7
    .line 8
    const-string v2, "config"

    .line 9
    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v2, v0, Landroidx/paging/V;->a:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v3, Landroidx/paging/d0;

    .line 24
    .line 25
    invoke-static {v2}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget v4, v0, Landroidx/paging/V;->b:I

    .line 30
    .line 31
    iget v5, v0, Landroidx/paging/V;->g:I

    .line 32
    .line 33
    add-int/2addr v4, v5

    .line 34
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    new-instance v5, LT4/b0;

    .line 39
    .line 40
    iget v9, v1, Landroidx/paging/T$d;->d:I

    .line 41
    .line 42
    const/16 v10, 0x20

    .line 43
    .line 44
    iget v7, v1, Landroidx/paging/T$d;->a:I

    .line 45
    .line 46
    iget v8, v1, Landroidx/paging/T$d;->b:I

    .line 47
    .line 48
    iget-boolean v6, v1, Landroidx/paging/T$d;->c:Z

    .line 49
    .line 50
    invoke-direct/range {v5 .. v10}, LT4/b0;-><init>(ZIIII)V

    .line 51
    .line 52
    .line 53
    iget v0, v0, Landroidx/paging/V;->b:I

    .line 54
    .line 55
    invoke-direct {v3, v2, v4, v5, v0}, Landroidx/paging/d0;-><init>(Ljava/util/List;Ljava/lang/Integer;LT4/b0;I)V

    .line 56
    .line 57
    .line 58
    move-object v0, v3

    .line 59
    :goto_0
    if-eqz v0, :cond_1

    .line 60
    .line 61
    iget-object v1, p0, Landroidx/paging/g;->l:Landroidx/paging/b0;

    .line 62
    .line 63
    invoke-virtual {v1, v0}, Landroidx/paging/b0;->b(Landroidx/paging/d0;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_1
    iget-object p0, p0, Landroidx/paging/g;->y:Ljava/lang/Object;

    .line 71
    .line 72
    return-object p0
.end method

.method public final n()Landroidx/paging/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/b0<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/paging/g;->l:Landroidx/paging/b0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q()Z
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/paging/g;->X:Landroidx/paging/r;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/paging/r;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final u(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/paging/T;->e:Landroidx/paging/T$d;

    .line 2
    .line 3
    iget v0, v0, Landroidx/paging/T$d;->b:I

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 6
    .line 7
    iget v2, v1, Landroidx/paging/V;->b:I

    .line 8
    .line 9
    sub-int v3, p1, v2

    .line 10
    .line 11
    sub-int v3, v0, v3

    .line 12
    .line 13
    iget v1, v1, Landroidx/paging/V;->f:I

    .line 14
    .line 15
    add-int/2addr v2, v1

    .line 16
    add-int/2addr v0, p1

    .line 17
    const/4 v1, 0x1

    .line 18
    add-int/2addr v0, v1

    .line 19
    sub-int/2addr v0, v2

    .line 20
    iget v2, p0, Landroidx/paging/g;->H:I

    .line 21
    .line 22
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iput v2, p0, Landroidx/paging/g;->H:I

    .line 27
    .line 28
    iget-object v3, p0, Landroidx/paging/g;->X:Landroidx/paging/r;

    .line 29
    .line 30
    if-lez v2, :cond_0

    .line 31
    .line 32
    iget-object v2, v3, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 33
    .line 34
    iget-object v2, v2, Landroidx/paging/T$e;->b:Landroidx/paging/x;

    .line 35
    .line 36
    instance-of v4, v2, Landroidx/paging/x$c;

    .line 37
    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    iget-boolean v2, v2, Landroidx/paging/x;->a:Z

    .line 41
    .line 42
    if-nez v2, :cond_0

    .line 43
    .line 44
    invoke-virtual {v3}, Landroidx/paging/r;->c()V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget v2, p0, Landroidx/paging/g;->L:I

    .line 48
    .line 49
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, p0, Landroidx/paging/g;->L:I

    .line 54
    .line 55
    if-lez v0, :cond_1

    .line 56
    .line 57
    iget-object v0, v3, Landroidx/paging/r;->i:Landroidx/paging/s;

    .line 58
    .line 59
    iget-object v0, v0, Landroidx/paging/T$e;->c:Landroidx/paging/x;

    .line 60
    .line 61
    instance-of v2, v0, Landroidx/paging/x$c;

    .line 62
    .line 63
    if-eqz v2, :cond_1

    .line 64
    .line 65
    iget-boolean v0, v0, Landroidx/paging/x;->a:Z

    .line 66
    .line 67
    if-nez v0, :cond_1

    .line 68
    .line 69
    invoke-virtual {v3}, Landroidx/paging/r;->b()V

    .line 70
    .line 71
    .line 72
    :cond_1
    iget v0, p0, Landroidx/paging/g;->T:I

    .line 73
    .line 74
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput v0, p0, Landroidx/paging/g;->T:I

    .line 79
    .line 80
    iget v0, p0, Landroidx/paging/g;->U:I

    .line 81
    .line 82
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    iput p1, p0, Landroidx/paging/g;->U:I

    .line 87
    .line 88
    invoke-virtual {p0, v1}, Landroidx/paging/g;->I(Z)V

    .line 89
    .line 90
    .line 91
    return-void
.end method
