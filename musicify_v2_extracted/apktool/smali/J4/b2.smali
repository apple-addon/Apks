.class public final LJ4/b2;
.super LJ4/G2;
.source "MusicApp"


# instance fields
.field public final G:LJ4/A1$b;

.field public final H:LJ4/A1$b$b;

.field public final I:LUf/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/A<",
            "Ljava/lang/String;",
            "LJ4/q2$e;",
            ">;"
        }
    .end annotation
.end field

.field public final J:LUf/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/A<",
            "LJ4/q2$d;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final K:I


# direct methods
.method public constructor <init>(LJ4/A1$b;Landroid/content/Context;Ljava/lang/String;Lz3/F;Landroid/app/PendingIntent;LUf/l0;LUf/l0;LUf/l0;LJ4/A1$b$b;Landroid/os/Bundle;Landroid/os/Bundle;LC3/g;ZZ)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p14}, LJ4/G2;-><init>(LJ4/q2;Landroid/content/Context;Ljava/lang/String;Lz3/F;Landroid/app/PendingIntent;LUf/l0;LUf/l0;LUf/l0;LJ4/q2$b;Landroid/os/Bundle;Landroid/os/Bundle;LC3/g;ZZ)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/b2;->G:LJ4/A1$b;

    .line 5
    .line 6
    iput-object p9, p0, LJ4/b2;->H:LJ4/A1$b$b;

    .line 7
    .line 8
    const/4 p1, 0x2

    .line 9
    iput p1, p0, LJ4/b2;->K:I

    .line 10
    .line 11
    new-instance p1, LUf/A;

    .line 12
    .line 13
    invoke-direct {p1}, LUf/A;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LJ4/b2;->I:LUf/A;

    .line 17
    .line 18
    new-instance p1, LUf/A;

    .line 19
    .line 20
    invoke-direct {p1}, LUf/A;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LJ4/b2;->J:LUf/A;

    .line 24
    .line 25
    return-void
.end method

.method public static C(LJ4/A1$a;LJ4/q2$f;)LJ4/u;
    .locals 9

    .line 1
    iget-object v0, p1, LJ4/q2$f;->a:LUf/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v1, LJ4/u;

    .line 10
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v3

    .line 15
    new-instance v6, LJ4/t4;

    .line 16
    .line 17
    const-string p1, "no error message provided"

    .line 18
    .line 19
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 20
    .line 21
    const/4 v2, -0x2

    .line 22
    invoke-direct {v6, p1, v2, v0}, LJ4/t4;-><init>(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v8, 0x4

    .line 27
    move-object v5, p0

    .line 28
    invoke-direct/range {v1 .. v8}, LJ4/u;-><init>(IJLJ4/A1$a;LJ4/t4;Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    return-object v1

    .line 32
    :cond_0
    move-object v5, p0

    .line 33
    iget-object p0, p1, LJ4/q2$f;->a:LUf/E;

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/lit8 v0, v0, -0x1

    .line 40
    .line 41
    iget p1, p1, LJ4/q2$f;->b:I

    .line 42
    .line 43
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Lz3/w;

    .line 57
    .line 58
    invoke-static {p0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0, v5}, LJ4/u;->d(Ljava/util/List;LJ4/A1$a;)LJ4/u;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method

.method public static D(LJ4/b2;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p0, p1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static J(Ljava/util/concurrent/Future;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object p0

    .line 13
    :catch_0
    move-exception p0

    .line 14
    const-string v0, "Library operation failed"

    .line 15
    .line 16
    invoke-static {v0, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public static K(ILJ4/u;)V
    .locals 3

    .line 1
    iget v0, p1, LJ4/u;->a:I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p1, p1, LJ4/u;->c:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, LUf/E;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-gt v0, p0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v2, "Invalid size="

    .line 24
    .line 25
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, ", pageSize="

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v0

    .line 51
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final E(LJ4/q2$e;LJ4/u;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/q2$e;",
            "LJ4/u<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, LJ4/b2;->K:I

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    iget p1, p1, LJ4/q2$e;->b:I

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    goto :goto_4

    .line 10
    :cond_0
    iget p1, p2, LJ4/u;->a:I

    .line 11
    .line 12
    const/16 v1, -0x66

    .line 13
    .line 14
    iget-object p0, p0, LJ4/G2;->h:LJ4/a3;

    .line 15
    .line 16
    if-eq p1, v1, :cond_1

    .line 17
    .line 18
    const/16 v1, -0x69

    .line 19
    .line 20
    if-ne p1, v1, :cond_7

    .line 21
    .line 22
    :cond_1
    const/4 v1, 0x1

    .line 23
    if-ne v0, v1, :cond_2

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    const/4 v1, 0x0

    .line 27
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, LJ4/t;->g(I)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v2, p0, LJ4/a3;->t:LJ4/a3$e;

    .line 35
    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    iget v2, v2, LJ4/a3$e;->b:I

    .line 39
    .line 40
    if-ne v2, v0, :cond_3

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    iget-object v2, p2, LJ4/u;->f:LJ4/t4;

    .line 44
    .line 45
    if-eqz v2, :cond_4

    .line 46
    .line 47
    iget-object v3, v2, LJ4/t4;->b:Ljava/lang/String;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_4
    const-string v3, "no error message provided"

    .line 51
    .line 52
    :goto_1
    sget-object v4, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 53
    .line 54
    iget-object p2, p2, LJ4/u;->e:LJ4/A1$a;

    .line 55
    .line 56
    if-eqz p2, :cond_5

    .line 57
    .line 58
    iget-object p2, p2, LJ4/A1$a;->a:Landroid/os/Bundle;

    .line 59
    .line 60
    const-string v5, "android.media.extras.ERROR_RESOLUTION_ACTION_INTENT"

    .line 61
    .line 62
    invoke-virtual {p2, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_5

    .line 67
    .line 68
    move-object v4, p2

    .line 69
    goto :goto_2

    .line 70
    :cond_5
    if-eqz v2, :cond_6

    .line 71
    .line 72
    iget-object v4, v2, LJ4/t4;->c:Landroid/os/Bundle;

    .line 73
    .line 74
    :cond_6
    :goto_2
    new-instance p2, LJ4/a3$e;

    .line 75
    .line 76
    invoke-direct {p2, v1, v0, v3, v4}, LJ4/a3$e;-><init>(ZILjava/lang/String;Landroid/os/Bundle;)V

    .line 77
    .line 78
    .line 79
    iput-object p2, p0, LJ4/a3;->t:LJ4/a3$e;

    .line 80
    .line 81
    iget-object p2, p0, LJ4/a3;->f:LJ4/G2;

    .line 82
    .line 83
    iget-object p2, p2, LJ4/G2;->t:LJ4/n4;

    .line 84
    .line 85
    invoke-virtual {p0, p2}, LJ4/a3;->N(LJ4/n4;)V

    .line 86
    .line 87
    .line 88
    :cond_7
    :goto_3
    if-nez p1, :cond_8

    .line 89
    .line 90
    iget-object p1, p0, LJ4/a3;->t:LJ4/a3$e;

    .line 91
    .line 92
    if-eqz p1, :cond_8

    .line 93
    .line 94
    const/4 p1, 0x0

    .line 95
    iput-object p1, p0, LJ4/a3;->t:LJ4/a3$e;

    .line 96
    .line 97
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 98
    .line 99
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 100
    .line 101
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V

    .line 102
    .line 103
    .line 104
    :cond_8
    :goto_4
    return-void
.end method

.method public final F(LJ4/q2$e;Ljava/lang/String;IILJ4/A1$a;)LZf/q;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/q2$e;",
            "Ljava/lang/String;",
            "II",
            "LJ4/A1$a;",
            ")",
            "LZf/q<",
            "LJ4/u<",
            "LUf/E<",
            "Lz3/w;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "androidx.media3.session.recent.root"

    .line 3
    .line 4
    invoke-static {p2, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    iget-object p2, p0, LJ4/G2;->h:LJ4/a3;

    .line 11
    .line 12
    iget-object p2, p2, LJ4/a3;->n:Landroid/content/ComponentName;

    .line 13
    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    iget-object p2, p0, LJ4/G2;->t:LJ4/n4;

    .line 17
    .line 18
    invoke-virtual {p2}, LJ4/n4;->getPlaybackState()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-ne p2, v0, :cond_1

    .line 23
    .line 24
    iget-boolean p2, p0, LJ4/G2;->A:Z

    .line 25
    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, LJ4/G2;->i()LJ4/q2$e;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    move-object p1, p2

    .line 35
    :cond_0
    iget-object p2, p0, LJ4/b2;->G:LJ4/A1$b;

    .line 36
    .line 37
    iget-object p0, p0, LJ4/b2;->H:LJ4/A1$b$b;

    .line 38
    .line 39
    invoke-interface {p0, p2, p1}, LJ4/q2$b;->b(LJ4/q2;LJ4/q2$e;)LZf/q;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    new-instance p1, LI3/F;

    .line 44
    .line 45
    invoke-direct {p1, p5, v0}, LI3/F;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    sget-object p2, LZf/h;->INSTANCE:LZf/h;

    .line 49
    .line 50
    invoke-static {p0, p1, p2}, LZf/m;->k1(LZf/q;LTf/e;Ljava/util/concurrent/Executor;)LZf/f$a;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    new-instance p1, LA6/g;

    .line 55
    .line 56
    const/4 p3, 0x4

    .line 57
    invoke-direct {p1, p5, p3}, LA6/g;-><init>(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    invoke-static {p0, p1, p2}, LZf/m;->h1(LZf/f$a;LTf/e;Ljava/util/concurrent/Executor;)LZf/a$a;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :cond_1
    new-instance p0, Lz3/w$c$a;

    .line 66
    .line 67
    invoke-direct {p0}, Lz3/w$c$a;-><init>()V

    .line 68
    .line 69
    .line 70
    sget-object p1, LUf/m0;->g:LUf/m0;

    .line 71
    .line 72
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 73
    .line 74
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 75
    .line 76
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 77
    .line 78
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 79
    .line 80
    new-instance p1, Lz3/w$f$a;

    .line 81
    .line 82
    invoke-direct {p1}, Lz3/w$f$a;-><init>()V

    .line 83
    .line 84
    .line 85
    sget-object v6, Lz3/w$h;->d:Lz3/w$h;

    .line 86
    .line 87
    new-instance p2, Lz3/y$a;

    .line 88
    .line 89
    invoke-direct {p2}, Lz3/y$a;-><init>()V

    .line 90
    .line 91
    .line 92
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 93
    .line 94
    iput-object p3, p2, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 95
    .line 96
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 97
    .line 98
    iput-object p3, p2, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 99
    .line 100
    new-instance v5, Lz3/y;

    .line 101
    .line 102
    invoke-direct {v5, p2}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 103
    .line 104
    .line 105
    new-instance v0, Lz3/w;

    .line 106
    .line 107
    new-instance v2, Lz3/w$d;

    .line 108
    .line 109
    invoke-direct {v2, p0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 110
    .line 111
    .line 112
    new-instance v4, Lz3/w$f;

    .line 113
    .line 114
    invoke-direct {v4, p1}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 115
    .line 116
    .line 117
    const-string v1, "androidx.media3.session.recent.item"

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    invoke-direct/range {v0 .. v6}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {p0, p5}, LJ4/u;->d(Ljava/util/List;LJ4/A1$a;)LJ4/u;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    return-object p0

    .line 136
    :cond_2
    const/4 p0, -0x6

    .line 137
    invoke-static {p0}, LJ4/u;->b(I)LJ4/u;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    return-object p0

    .line 146
    :cond_3
    invoke-virtual {p0, p1}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    iget-object v0, p0, LJ4/b2;->H:LJ4/A1$b$b;

    .line 151
    .line 152
    iget-object v1, p0, LJ4/b2;->G:LJ4/A1$b;

    .line 153
    .line 154
    move-object v3, p2

    .line 155
    move v4, p3

    .line 156
    move v5, p4

    .line 157
    move-object v6, p5

    .line 158
    invoke-interface/range {v0 .. v6}, LJ4/A1$b$b;->n(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;IILJ4/A1$a;)LZf/q;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    new-instance p3, LJ4/S1;

    .line 163
    .line 164
    invoke-direct {p3, p0, p2, p1, v5}, LJ4/S1;-><init>(LJ4/b2;LZf/q;LJ4/q2$e;I)V

    .line 165
    .line 166
    .line 167
    new-instance p1, LJ4/U1;

    .line 168
    .line 169
    invoke-direct {p1, p0}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 170
    .line 171
    .line 172
    invoke-interface {p2, p3, p1}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 173
    .line 174
    .line 175
    return-object p2
.end method

.method public final G(LJ4/q2$e;LJ4/A1$a;)LZf/q;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/q2$e;",
            "LJ4/A1$a;",
            ")",
            "LZf/q<",
            "LJ4/u<",
            "Lz3/w;",
            ">;>;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    iget-boolean v0, p2, LJ4/A1$a;->b:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object p0, p0, LJ4/G2;->h:LJ4/a3;

    .line 14
    .line 15
    iget-object p0, p0, LJ4/a3;->n:Landroid/content/ComponentName;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    new-instance p0, Lz3/w$c$a;

    .line 20
    .line 21
    invoke-direct {p0}, Lz3/w$c$a;-><init>()V

    .line 22
    .line 23
    .line 24
    sget-object p1, LUf/m0;->g:LUf/m0;

    .line 25
    .line 26
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 27
    .line 28
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 29
    .line 30
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 31
    .line 32
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 33
    .line 34
    new-instance p1, Lz3/w$f$a;

    .line 35
    .line 36
    invoke-direct {p1}, Lz3/w$f$a;-><init>()V

    .line 37
    .line 38
    .line 39
    sget-object v6, Lz3/w$h;->d:Lz3/w$h;

    .line 40
    .line 41
    new-instance v0, Lz3/y$a;

    .line 42
    .line 43
    invoke-direct {v0}, Lz3/y$a;-><init>()V

    .line 44
    .line 45
    .line 46
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 47
    .line 48
    iput-object v1, v0, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 49
    .line 50
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 51
    .line 52
    iput-object v1, v0, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 53
    .line 54
    new-instance v5, Lz3/y;

    .line 55
    .line 56
    invoke-direct {v5, v0}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Lz3/w;

    .line 60
    .line 61
    new-instance v2, Lz3/w$d;

    .line 62
    .line 63
    invoke-direct {v2, p0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 64
    .line 65
    .line 66
    new-instance v4, Lz3/w$f;

    .line 67
    .line 68
    invoke-direct {v4, p1}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 69
    .line 70
    .line 71
    const-string v1, "androidx.media3.session.recent.root"

    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    invoke-direct/range {v0 .. v6}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0, p2}, LJ4/u;->c(Lz3/w;LJ4/A1$a;)LJ4/u;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :cond_0
    const/4 p0, -0x6

    .line 87
    invoke-static {p0}, LJ4/u;->b(I)LJ4/u;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_1
    invoke-virtual {p0, p1}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    iget-object v0, p0, LJ4/b2;->H:LJ4/A1$b$b;

    .line 101
    .line 102
    iget-object p0, p0, LJ4/b2;->G:LJ4/A1$b;

    .line 103
    .line 104
    invoke-interface {v0, p0, p1, p2}, LJ4/A1$b$b;->m(LJ4/A1$b;LJ4/q2$e;LJ4/A1$a;)LZf/o;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method

.method public final H(LJ4/q2$e;Ljava/lang/String;LJ4/A1$a;)LZf/q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/q2$e;",
            "Ljava/lang/String;",
            "LJ4/A1$a;",
            ")",
            "LZf/q<",
            "LJ4/u<",
            "Ljava/lang/Void;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, LJ4/q2$e;->d:LJ4/q2$d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v1, p0, LJ4/b2;->J:LUf/A;

    .line 8
    .line 9
    invoke-virtual {v1, v0, p2}, LUf/e;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LJ4/b2;->I:LUf/A;

    .line 13
    .line 14
    invoke-virtual {v0, p2, p1}, LUf/e;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    iget-object v0, p0, LJ4/b2;->H:LJ4/A1$b$b;

    .line 19
    .line 20
    iget-object v1, p0, LJ4/b2;->G:LJ4/A1$b;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-interface {v0, p3, v1, v2, p2}, LJ4/A1$b$b;->g(LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/v;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    new-instance v0, LJ4/V1;

    .line 31
    .line 32
    invoke-direct {v0, p0, p3, p1, p2}, LJ4/V1;-><init>(LJ4/b2;LZf/q;LJ4/q2$e;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance p1, LJ4/U1;

    .line 36
    .line 37
    invoke-direct {p1, p0}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p3, v0, p1}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 41
    .line 42
    .line 43
    return-object p3

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw p1
.end method

.method public final declared-synchronized I(LJ4/q2$e;Ljava/lang/String;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p1, LJ4/q2$e;->d:LJ4/q2$d;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LJ4/b2;->I:LUf/A;

    .line 8
    .line 9
    invoke-virtual {v1, p2, p1}, LUf/j;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LJ4/b2;->J:LUf/A;

    .line 13
    .line 14
    invoke-virtual {p1, v0, p2}, LUf/j;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw p1
.end method

.method public final c(LK4/A$h;)LJ4/n3;
    .locals 1

    .line 1
    new-instance v0, LJ4/R1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LJ4/R1;-><init>(LJ4/b2;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LJ4/n3;->l(LK4/A$h;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final h()LUf/l0;
    .locals 3

    .line 1
    invoke-super {p0}, LJ4/G2;->h()LUf/l0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LJ4/G2;->a:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object p0, p0, LJ4/G2;->x:LJ4/n3;

    .line 9
    .line 10
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    check-cast p0, LJ4/R1;

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object p0, p0, LJ4/n3;->l:LJ4/k;

    .line 17
    .line 18
    invoke-virtual {p0}, LJ4/k;->f()LUf/E;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    iget v1, v0, LUf/l0;->d:I

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    add-int/2addr v2, v1

    .line 29
    invoke-static {v2}, LUf/E;->u(I)LUf/E$a;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1, v0}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p0}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, LUf/E$a;->g()LUf/l0;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw p0
.end method

.method public final n(LJ4/q2$e;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1}, LJ4/G2;->n(LJ4/q2$e;)Z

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
    iget-object v0, p0, LJ4/G2;->a:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget-object p0, p0, LJ4/G2;->x:LJ4/n3;

    .line 12
    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    check-cast p0, LJ4/R1;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    iget-object p0, p0, LJ4/n3;->l:LJ4/k;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LJ4/k;->k(LJ4/q2$e;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    :goto_0
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p0
.end method

.method public final u(LJ4/q2$e;)V
    .locals 5

    .line 1
    iget-object v0, p1, LJ4/q2$e;->d:LJ4/q2$d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v1, p0, LJ4/b2;->J:LUf/A;

    .line 8
    .line 9
    iget-object v2, v1, LUf/e;->e:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v2, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/Collection;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget v2, v1, LUf/A;->g:I

    .line 23
    .line 24
    invoke-static {v2}, LUf/t;->d(I)LUf/t;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2, v0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 29
    .line 30
    .line 31
    iget v3, v1, LUf/e;->f:I

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    sub-int/2addr v3, v4

    .line 38
    iput v3, v1, LUf/e;->f:I

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Collection;->clear()V

    .line 41
    .line 42
    .line 43
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :goto_0
    check-cast v0, Ljava/util/Set;

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Ljava/lang/String;

    .line 64
    .line 65
    iget-object v2, p0, LJ4/b2;->I:LUf/A;

    .line 66
    .line 67
    invoke-virtual {v2, v1, p1}, LUf/j;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    goto :goto_2

    .line 73
    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    invoke-super {p0, p1}, LJ4/G2;->u(LJ4/q2$e;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    throw p1
.end method
