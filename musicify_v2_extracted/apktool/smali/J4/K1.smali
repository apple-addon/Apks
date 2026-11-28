.class public final synthetic LJ4/K1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/R1;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:LK4/g$g;

.field public final synthetic d:Landroid/os/Bundle;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LJ4/R1;LJ4/q2$e;LK4/g$g;Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/K1;->a:LJ4/R1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/K1;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/K1;->c:LK4/g$g;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/K1;->d:Landroid/os/Bundle;

    .line 11
    .line 12
    iput-object p5, p0, LJ4/K1;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, LJ4/K1;->a:LJ4/R1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/n3;->l:LJ4/k;

    .line 4
    .line 5
    iget-object v3, p0, LJ4/K1;->b:LJ4/q2$e;

    .line 6
    .line 7
    const v2, 0xc353

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v3, v2}, LJ4/k;->m(LJ4/q2$e;I)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-object v8, p0, LJ4/K1;->c:LK4/g$g;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v8, v2}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v1, p0, LJ4/K1;->d:Landroid/os/Bundle;

    .line 24
    .line 25
    iget-object v4, p0, LJ4/K1;->e:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iget-object p0, v0, LJ4/R1;->x:LJ4/b2;

    .line 30
    .line 31
    iget-object v5, p0, LJ4/G2;->f:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v5}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {v1, v5}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 38
    .line 39
    .line 40
    :try_start_0
    const-string v5, "android.media.browse.extra.PAGE"

    .line 41
    .line 42
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    const-string v6, "android.media.browse.extra.PAGE_SIZE"

    .line 47
    .line 48
    invoke-virtual {v1, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    iget-object p0, p0, LJ4/G2;->f:Landroid/content/Context;

    .line 53
    .line 54
    invoke-static {p0, v1}, LJ4/t;->h(Landroid/content/Context;Landroid/os/Bundle;)LJ4/A1$a;

    .line 55
    .line 56
    .line 57
    move-result-object v7
    :try_end_0
    .catch Landroid/os/BadParcelableException; {:try_start_0 .. :try_end_0} :catch_1

    .line 58
    if-ltz v5, :cond_2

    .line 59
    .line 60
    if-lez v6, :cond_2

    .line 61
    .line 62
    :try_start_1
    iget-object v2, v0, LJ4/R1;->x:LJ4/b2;

    .line 63
    .line 64
    invoke-virtual/range {v2 .. v7}, LJ4/b2;->F(LJ4/q2$e;Ljava/lang/String;IILJ4/A1$a;)LZf/q;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    new-instance v1, LI3/v;

    .line 69
    .line 70
    const/4 v2, 0x2

    .line 71
    invoke-direct {v1, v0, v2}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    invoke-static {p0, v1}, LC3/d0;->d0(LZf/q;LZf/g;)LZf/v;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    new-instance v1, LJ4/P1;

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-direct {v1, p0, v2, v8}, LJ4/P1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    sget-object v2, LZf/h;->INSTANCE:LZf/h;

    .line 85
    .line 86
    invoke-virtual {p0, v1, v2}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_1
    .catch Landroid/os/BadParcelableException; {:try_start_1 .. :try_end_1} :catch_0

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :catch_0
    move-object v2, v7

    .line 91
    :catch_1
    :cond_1
    move-object v7, v2

    .line 92
    :cond_2
    const/4 v5, 0x0

    .line 93
    const v6, 0x7fffffff

    .line 94
    .line 95
    .line 96
    iget-object v2, v0, LJ4/R1;->x:LJ4/b2;

    .line 97
    .line 98
    invoke-virtual/range {v2 .. v7}, LJ4/b2;->F(LJ4/q2$e;Ljava/lang/String;IILJ4/A1$a;)LZf/q;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    new-instance v1, LI3/v;

    .line 103
    .line 104
    const/4 v2, 0x2

    .line 105
    invoke-direct {v1, v0, v2}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 106
    .line 107
    .line 108
    invoke-static {p0, v1}, LC3/d0;->d0(LZf/q;LZf/g;)LZf/v;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    new-instance v0, LJ4/P1;

    .line 113
    .line 114
    const/4 v1, 0x0

    .line 115
    invoke-direct {v0, p0, v1, v8}, LJ4/P1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    sget-object v1, LZf/h;->INSTANCE:LZf/h;

    .line 119
    .line 120
    invoke-virtual {p0, v0, v1}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method
