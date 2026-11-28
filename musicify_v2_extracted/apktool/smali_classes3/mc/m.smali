.class public abstract Lmc/m;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LUj/d;

.field public b:LNj/J0;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v1, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lmc/m$a;

    .line 17
    .line 18
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 19
    .line 20
    invoke-direct {v1, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lmc/m;->a:LUj/d;

    .line 32
    .line 33
    return-void
.end method

.method public static g(Lmc/m;Landroid/content/Context;[II)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/lit8 v1, p3, 0x1

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object p1, v2

    .line 8
    :cond_0
    and-int/lit8 v1, p3, 0x2

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    move-object p2, v2

    .line 13
    :cond_1
    and-int/lit8 p3, p3, 0x4

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz p3, :cond_2

    .line 17
    .line 18
    move v0, v1

    .line 19
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    if-nez p1, :cond_3

    .line 23
    .line 24
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :cond_3
    if-eqz p2, :cond_4

    .line 31
    .line 32
    array-length p3, p2

    .line 33
    if-nez p3, :cond_5

    .line 34
    .line 35
    :cond_4
    sget-object p2, Lmc/O;->a:Lmc/O;

    .line 36
    .line 37
    invoke-virtual {p0}, Lmc/m;->b()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {p1, p3}, Lmc/O;->d(Landroid/content/Context;Ljava/lang/Class;)[I

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    if-nez p2, :cond_5

    .line 49
    .line 50
    new-array p2, v1, [I

    .line 51
    .line 52
    :cond_5
    array-length p1, p2

    .line 53
    if-nez p1, :cond_6

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_6
    invoke-virtual {p0}, Lmc/m;->c()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_7

    .line 61
    .line 62
    sget-object p1, Lmc/O;->a:Lmc/O;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    sget-object p1, LQb/a;->a:LQb/a;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {}, LQb/a;->h()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_7

    .line 77
    .line 78
    :goto_0
    return-void

    .line 79
    :cond_7
    iget-object p1, p0, Lmc/m;->b:LNj/J0;

    .line 80
    .line 81
    if-eqz p1, :cond_8

    .line 82
    .line 83
    invoke-virtual {p1, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 84
    .line 85
    .line 86
    :cond_8
    new-instance p1, Lmc/i;

    .line 87
    .line 88
    invoke-direct {p1, p0, v0, p2, v2}, Lmc/i;-><init>(Lmc/m;Z[ILkotlin/coroutines/Continuation;)V

    .line 89
    .line 90
    .line 91
    const/4 p2, 0x3

    .line 92
    iget-object p3, p0, Lmc/m;->a:LUj/d;

    .line 93
    .line 94
    invoke-static {p3, v2, v2, p1, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iput-object p1, p0, Lmc/m;->b:LNj/J0;

    .line 99
    .line 100
    return-void
.end method


# virtual methods
.method public abstract a()LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract b()Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end method

.method public c()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public abstract d()Ljava/lang/String;
.end method

.method public abstract e()LZ2/f0;
.end method

.method public abstract f(ZLmc/i;)Ljava/lang/Object;
.end method

.method public final h(ILgi/c;Ljava/util/List;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, Lmc/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lmc/j;

    .line 7
    .line 8
    iget v1, v0, Lmc/j;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lmc/j;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lmc/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lmc/j;-><init>(Lmc/m;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lmc/j;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lmc/j;->g:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lmc/j;->a:Lmc/m;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_4

    .line 46
    :catch_0
    move-exception p1

    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget p1, v0, Lmc/j;->d:I

    .line 57
    .line 58
    iget-object p0, v0, Lmc/j;->c:LZ2/i;

    .line 59
    .line 60
    iget-object p3, v0, Lmc/j;->b:Landroid/content/Context;

    .line 61
    .line 62
    iget-object v2, v0, Lmc/j;->a:Lmc/m;

    .line 63
    .line 64
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 65
    .line 66
    .line 67
    move-object v7, v2

    .line 68
    move-object v2, p0

    .line 69
    move-object p0, v7

    .line 70
    goto :goto_1

    .line 71
    :catch_1
    move-exception p1

    .line 72
    move-object p0, v2

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :try_start_2
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 78
    .line 79
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    new-instance v2, LZ2/j0;

    .line 84
    .line 85
    invoke-direct {v2, p2}, LZ2/j0;-><init>(Landroid/content/Context;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, p1}, LZ2/j0;->c(I)LZ2/i;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    new-instance v6, Lmc/k;

    .line 93
    .line 94
    invoke-direct {v6, p0, p3, v5}, Lmc/k;-><init>(Lmc/m;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 95
    .line 96
    .line 97
    iput-object p0, v0, Lmc/j;->a:Lmc/m;

    .line 98
    .line 99
    iput-object p2, v0, Lmc/j;->b:Landroid/content/Context;

    .line 100
    .line 101
    iput-object v2, v0, Lmc/j;->c:LZ2/i;

    .line 102
    .line 103
    iput p1, v0, Lmc/j;->d:I

    .line 104
    .line 105
    iput v4, v0, Lmc/j;->g:I

    .line 106
    .line 107
    invoke-static {p2, v2, v6, v0}, Lni/a;->l(Landroid/content/Context;LX2/r;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    if-ne p3, v1, :cond_4

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_4
    move-object p3, p2

    .line 115
    :goto_1
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 116
    .line 117
    new-instance v4, Lmc/l;

    .line 118
    .line 119
    invoke-direct {v4, p0, p3, v2, v5}, Lmc/l;-><init>(Lmc/m;Landroid/content/Context;LX2/r;Lkotlin/coroutines/Continuation;)V

    .line 120
    .line 121
    .line 122
    iput-object p0, v0, Lmc/j;->a:Lmc/m;

    .line 123
    .line 124
    iput-object v5, v0, Lmc/j;->b:Landroid/content/Context;

    .line 125
    .line 126
    iput-object v5, v0, Lmc/j;->c:LZ2/i;

    .line 127
    .line 128
    iput p1, v0, Lmc/j;->d:I

    .line 129
    .line 130
    iput v3, v0, Lmc/j;->g:I

    .line 131
    .line 132
    invoke-static {p2, v4, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 136
    if-ne p0, v1, :cond_5

    .line 137
    .line 138
    :goto_2
    return-object v1

    .line 139
    :goto_3
    instance-of p2, p1, Ljava/util/concurrent/CancellationException;

    .line 140
    .line 141
    if-nez p2, :cond_6

    .line 142
    .line 143
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    :cond_5
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0

    .line 149
    :cond_6
    throw p1
.end method
