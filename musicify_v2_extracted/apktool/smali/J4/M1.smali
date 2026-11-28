.class public final synthetic LJ4/M1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/R1;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:LK4/i;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LJ4/R1;LJ4/q2$e;LK4/i;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/M1;->a:LJ4/R1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/M1;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/M1;->c:LK4/i;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/M1;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LJ4/M1;->e:Landroid/os/Bundle;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, LJ4/M1;->a:LJ4/R1;

    .line 2
    .line 3
    iget-object v2, p0, LJ4/M1;->b:LJ4/q2$e;

    .line 4
    .line 5
    iget-object v6, p0, LJ4/M1;->c:LK4/i;

    .line 6
    .line 7
    iget-object v4, p0, LJ4/M1;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, p0, LJ4/M1;->e:Landroid/os/Bundle;

    .line 10
    .line 11
    iget-object p0, v0, LJ4/n3;->l:LJ4/k;

    .line 12
    .line 13
    const v1, 0xc355

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v2, v1}, LJ4/k;->m(LJ4/q2$e;I)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    invoke-virtual {v6, p0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object p0, v2, LJ4/q2$e;->d:LJ4/q2$d;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    check-cast p0, LJ4/R1$a;

    .line 33
    .line 34
    iget-object v7, p0, LJ4/R1$a;->a:Ljava/lang/Object;

    .line 35
    .line 36
    monitor-enter v7

    .line 37
    :try_start_0
    iget-object p0, p0, LJ4/R1$a;->c:Ljava/util/ArrayList;

    .line 38
    .line 39
    new-instance v1, LJ4/R1$b;

    .line 40
    .line 41
    iget-object v3, v2, LJ4/q2$e;->a:LK4/B$b;

    .line 42
    .line 43
    invoke-direct/range {v1 .. v6}, LJ4/R1$b;-><init>(LJ4/q2$e;LK4/B$b;Ljava/lang/String;Landroid/os/Bundle;LK4/i;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    monitor-exit v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    iget-object p0, v0, LJ4/R1;->x:LJ4/b2;

    .line 51
    .line 52
    iget-object p0, p0, LJ4/G2;->f:Landroid/content/Context;

    .line 53
    .line 54
    invoke-static {p0, v5}, LJ4/t;->h(Landroid/content/Context;Landroid/os/Bundle;)LJ4/A1$a;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    iget-object v0, v0, LJ4/R1;->x:LJ4/b2;

    .line 59
    .line 60
    invoke-virtual {v0, v2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iget-object v3, v0, LJ4/b2;->H:LJ4/A1$b$b;

    .line 65
    .line 66
    iget-object v5, v0, LJ4/b2;->G:LJ4/A1$b;

    .line 67
    .line 68
    invoke-interface {v3, p0, v5, v1, v4}, LJ4/A1$b$b;->r(LJ4/A1$a;LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/q;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    new-instance v1, LJ4/Y1;

    .line 73
    .line 74
    invoke-direct {v1, v0, p0, v2}, LJ4/Y1;-><init>(LJ4/b2;LZf/q;LJ4/q2$e;)V

    .line 75
    .line 76
    .line 77
    new-instance v2, LJ4/U1;

    .line 78
    .line 79
    invoke-direct {v2, v0}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p0, v1, v2}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :catchall_0
    move-exception v0

    .line 87
    move-object p0, v0

    .line 88
    :try_start_1
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    throw p0
.end method
