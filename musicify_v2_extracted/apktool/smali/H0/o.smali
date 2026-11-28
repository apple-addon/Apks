.class public final LH0/o;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lz0/c1;",
            ">;"
        }
    .end annotation
.end field

.field public b:LN0/h;

.field public final c:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lz0/d1;",
            ">;"
        }
    .end annotation
.end field

.field public d:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "Lz0/d1;",
            ">;"
        }
    .end annotation
.end field

.field public e:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lz0/d1;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final g:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public h:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "Lz0/j;",
            ">;"
        }
    .end annotation
.end field

.field public i:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Lz0/S0;",
            "LH0/k;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LB0/c<",
            "Lz0/d1;",
            ">;>;"
        }
    .end annotation
.end field

.field public k:LF/L;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LB0/c;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    new-array v2, v1, [Lz0/d1;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, v3, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LH0/o;->c:LB0/c;

    .line 15
    .line 16
    invoke-static {}, LF/Y;->a()LF/L;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iput-object v2, p0, LH0/o;->d:LF/L;

    .line 21
    .line 22
    iput-object v0, p0, LH0/o;->e:LB0/c;

    .line 23
    .line 24
    new-instance v0, LB0/c;

    .line 25
    .line 26
    new-array v2, v1, [Ljava/lang/Object;

    .line 27
    .line 28
    invoke-direct {v0, v3, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LH0/o;->f:LB0/c;

    .line 32
    .line 33
    new-instance v0, LB0/c;

    .line 34
    .line 35
    new-array v1, v1, [Loi/a;

    .line 36
    .line 37
    invoke-direct {v0, v3, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, LH0/o;->g:LB0/c;

    .line 41
    .line 42
    return-void
.end method

.method public static final f(Lz0/d1;LB0/c;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/d1;",
            "LB0/c<",
            "Lz0/d1;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p1, LB0/c;->a:[Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p1, LB0/c;->c:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, p1, :cond_2

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    check-cast v3, Lz0/d1;

    .line 12
    .line 13
    iget-object v3, v3, Lz0/d1;->a:Lz0/c1;

    .line 14
    .line 15
    instance-of v4, v3, LH0/k;

    .line 16
    .line 17
    if-eqz v4, :cond_1

    .line 18
    .line 19
    check-cast v3, LH0/k;

    .line 20
    .line 21
    iget-object v3, v3, LH0/k;->b:LB0/c;

    .line 22
    .line 23
    invoke-virtual {v3, p0}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-static {p0, v3}, LH0/o;->f(Lz0/d1;LB0/c;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    :goto_1
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    return v1
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LH0/o;->a:Ljava/util/Set;

    .line 3
    .line 4
    iput-object v0, p0, LH0/o;->b:LN0/h;

    .line 5
    .line 6
    iget-object v1, p0, LH0/o;->c:LB0/c;

    .line 7
    .line 8
    invoke-virtual {v1}, LB0/c;->o()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, LH0/o;->d:LF/L;

    .line 12
    .line 13
    invoke-virtual {v2}, LF/L;->e()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, LH0/o;->e:LB0/c;

    .line 17
    .line 18
    iget-object v1, p0, LH0/o;->f:LB0/c;

    .line 19
    .line 20
    invoke-virtual {v1}, LB0/c;->o()V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LH0/o;->g:LB0/c;

    .line 24
    .line 25
    invoke-virtual {v1}, LB0/c;->o()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LH0/o;->h:LF/L;

    .line 29
    .line 30
    iput-object v0, p0, LH0/o;->i:LF/K;

    .line 31
    .line 32
    iput-object v0, p0, LH0/o;->j:Ljava/util/ArrayList;

    .line 33
    .line 34
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object p0, p0, LH0/o;->a:Ljava/util/Set;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    check-cast v0, Ljava/util/Collection;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    const-string v0, "Compose:abandons"

    .line 16
    .line 17
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :try_start_0
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lz0/c1;

    .line 35
    .line 36
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 37
    .line 38
    .line 39
    invoke-interface {v0}, Lz0/c1;->e()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    :goto_1
    return-void
.end method

.method public final c()V
    .locals 7

    .line 1
    const/4 v0, -0x1

    .line 2
    iget-object v1, p0, LH0/o;->a:Ljava/util/Set;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    goto/16 :goto_7

    .line 7
    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    iput-object v2, p0, LH0/o;->k:LF/L;

    .line 10
    .line 11
    iget-object v2, p0, LH0/o;->f:LB0/c;

    .line 12
    .line 13
    iget v3, v2, LB0/c;->c:I

    .line 14
    .line 15
    if-eqz v3, :cond_6

    .line 16
    .line 17
    const-string v3, "Compose:onForgotten"

    .line 18
    .line 19
    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :try_start_0
    iget-object v3, p0, LH0/o;->h:LF/L;

    .line 23
    .line 24
    iget v4, v2, LB0/c;->c:I

    .line 25
    .line 26
    add-int/lit8 v4, v4, -0x1

    .line 27
    .line 28
    :goto_0
    if-ge v0, v4, :cond_5

    .line 29
    .line 30
    iget-object v5, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 31
    .line 32
    aget-object v5, v5, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 33
    .line 34
    :try_start_1
    instance-of v6, v5, Lz0/d1;

    .line 35
    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    move-object v6, v5

    .line 39
    check-cast v6, Lz0/d1;

    .line 40
    .line 41
    iget-object v6, v6, Lz0/d1;->a:Lz0/c1;

    .line 42
    .line 43
    invoke-interface {v1, v6}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    invoke-interface {v6}, Lz0/c1;->f()V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    goto :goto_3

    .line 52
    :cond_1
    :goto_1
    instance-of v6, v5, Lz0/j;

    .line 53
    .line 54
    if-eqz v6, :cond_3

    .line 55
    .line 56
    if-eqz v3, :cond_2

    .line 57
    .line 58
    invoke-virtual {v3, v5}, LF/X;->a(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_2

    .line 63
    .line 64
    move-object v6, v5

    .line 65
    check-cast v6, Lz0/j;

    .line 66
    .line 67
    invoke-interface {v6}, Lz0/j;->a()V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    move-object v6, v5

    .line 72
    check-cast v6, Lz0/j;

    .line 73
    .line 74
    invoke-interface {v6}, Lz0/j;->e()V

    .line 75
    .line 76
    .line 77
    :cond_3
    :goto_2
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    .line 79
    add-int/2addr v4, v0

    .line 80
    goto :goto_0

    .line 81
    :goto_3
    :try_start_2
    iget-object p0, p0, LH0/o;->b:LN0/h;

    .line 82
    .line 83
    if-eqz p0, :cond_4

    .line 84
    .line 85
    invoke-virtual {p0, v5, v0}, LN0/h;->e(Ljava/lang/Object;Ljava/lang/Throwable;)Z

    .line 86
    .line 87
    .line 88
    :cond_4
    throw v0

    .line 89
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 90
    .line 91
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 92
    .line 93
    .line 94
    goto :goto_4

    .line 95
    :catchall_1
    move-exception p0

    .line 96
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 97
    .line 98
    .line 99
    throw p0

    .line 100
    :cond_6
    :goto_4
    iget-object v0, p0, LH0/o;->c:LB0/c;

    .line 101
    .line 102
    iget v1, v0, LB0/c;->c:I

    .line 103
    .line 104
    if-eqz v1, :cond_a

    .line 105
    .line 106
    const-string v1, "Compose:onRemembered"

    .line 107
    .line 108
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :try_start_3
    iget-object v1, p0, LH0/o;->a:Ljava/util/Set;

    .line 112
    .line 113
    if-nez v1, :cond_7

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_7
    iget-object v2, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 117
    .line 118
    iget v0, v0, LB0/c;->c:I

    .line 119
    .line 120
    const/4 v3, 0x0

    .line 121
    :goto_5
    if-ge v3, v0, :cond_9

    .line 122
    .line 123
    aget-object v4, v2, v3

    .line 124
    .line 125
    check-cast v4, Lz0/d1;

    .line 126
    .line 127
    iget-object v5, v4, Lz0/d1;->a:Lz0/c1;

    .line 128
    .line 129
    invoke-interface {v1, v5}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 130
    .line 131
    .line 132
    :try_start_4
    invoke-interface {v5}, Lz0/c1;->d()V

    .line 133
    .line 134
    .line 135
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 136
    .line 137
    add-int/lit8 v3, v3, 0x1

    .line 138
    .line 139
    goto :goto_5

    .line 140
    :catchall_2
    move-exception v0

    .line 141
    :try_start_5
    iget-object p0, p0, LH0/o;->b:LN0/h;

    .line 142
    .line 143
    if-eqz p0, :cond_8

    .line 144
    .line 145
    invoke-virtual {p0, v4, v0}, LN0/h;->e(Ljava/lang/Object;Ljava/lang/Throwable;)Z

    .line 146
    .line 147
    .line 148
    :cond_8
    throw v0

    .line 149
    :cond_9
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 150
    .line 151
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :catchall_3
    move-exception p0

    .line 156
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_a
    :goto_7
    return-void
.end method

.method public final d()V
    .locals 4

    .line 1
    iget-object p0, p0, LH0/o;->g:LB0/c;

    .line 2
    .line 3
    iget v0, p0, LB0/c;->c:I

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const-string v0, "Compose:sideeffects"

    .line 8
    .line 9
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 13
    .line 14
    iget v1, p0, LB0/c;->c:I

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    if-ge v2, v1, :cond_0

    .line 18
    .line 19
    aget-object v3, v0, v2

    .line 20
    .line 21
    check-cast v3, Loi/a;

    .line 22
    .line 23
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p0}, LB0/c;->o()V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_1
    return-void
.end method

.method public final e(Lz0/d1;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH0/o;->d:LF/L;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LF/X;->a(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, LH0/o;->d:LF/L;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LF/L;->l(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LH0/o;->e:LB0/c;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, LH0/o;->c:LB0/c;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {p1, v0}, LH0/o;->f(Lz0/d1;LB0/c;)Z

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    iget-object p0, p0, LH0/o;->a:Ljava/util/Set;

    .line 35
    .line 36
    if-nez p0, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object p1, p1, Lz0/d1;->a:Lz0/c1;

    .line 40
    .line 41
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    iget-object v0, p0, LH0/o;->k:LF/L;

    .line 46
    .line 47
    if-eqz v0, :cond_5

    .line 48
    .line 49
    invoke-virtual {v0, p1}, LF/X;->a(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_4

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    :goto_1
    return-void

    .line 57
    :cond_5
    :goto_2
    iget-object p0, p0, LH0/o;->f:LB0/c;

    .line 58
    .line 59
    invoke-virtual {p0, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final g(Ljava/util/Set;LN0/h;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LH0/o;->a()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH0/o;->a:Ljava/util/Set;

    .line 5
    .line 6
    iput-object p2, p0, LH0/o;->b:LN0/h;

    .line 7
    .line 8
    return-void
.end method

.method public final h(Lz0/d1;)V
    .locals 1

    .line 1
    iget-object v0, p0, LH0/o;->e:LB0/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LH0/o;->d:LF/L;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LF/L;->d(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
