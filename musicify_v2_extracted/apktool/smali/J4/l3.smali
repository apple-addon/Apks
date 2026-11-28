.class public final synthetic LJ4/l3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/k3$b;

.field public final synthetic b:LJ4/q;

.field public final synthetic c:LK4/B$b;

.field public final synthetic d:LJ4/l;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(LJ4/k3$b;LJ4/q;LK4/B$b;LJ4/l;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/l3;->a:LJ4/k3$b;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/l3;->b:LJ4/q;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/l3;->c:LK4/B$b;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/l3;->d:LJ4/l;

    .line 11
    .line 12
    iput-boolean p5, p0, LJ4/l3;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v1, p0, LJ4/l3;->c:LK4/B$b;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/l3;->d:LJ4/l;

    .line 4
    .line 5
    iget-boolean v4, p0, LJ4/l3;->e:Z

    .line 6
    .line 7
    iget-object v2, p0, LJ4/l3;->a:LJ4/k3$b;

    .line 8
    .line 9
    iget-object v3, v2, LJ4/k3$b;->h:Ljava/util/Set;

    .line 10
    .line 11
    iget-object p0, p0, LJ4/l3;->b:LJ4/q;

    .line 12
    .line 13
    invoke-interface {v3, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v2, v2, LJ4/k3$b;->f:Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    move-object v7, v2

    .line 23
    check-cast v7, LJ4/k3;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    if-nez v7, :cond_0

    .line 26
    .line 27
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    move-object v2, v0

    .line 32
    :try_start_1
    new-instance v0, LJ4/q2$e;

    .line 33
    .line 34
    move-object v3, v2

    .line 35
    iget v2, v3, LJ4/l;->a:I

    .line 36
    .line 37
    move-object v5, v3

    .line 38
    iget v3, v5, LJ4/l;->b:I

    .line 39
    .line 40
    move-object v6, v5

    .line 41
    new-instance v5, LJ4/i4$a;

    .line 42
    .line 43
    invoke-direct {v5, p0, v3}, LJ4/i4$a;-><init>(LJ4/q;I)V

    .line 44
    .line 45
    .line 46
    iget-object v6, v6, LJ4/l;->e:Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-direct/range {v0 .. v6}, LJ4/q2$e;-><init>(LK4/B$b;IIZLJ4/q2$d;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v7, v0}, LJ4/k3;->f(LJ4/q2$e;)LJ4/A1$b;

    .line 52
    .line 53
    .line 54
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    if-nez v1, :cond_1

    .line 56
    .line 57
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    :try_start_2
    invoke-virtual {v7, v1}, LJ4/k3;->a(LJ4/q2;)V

    .line 62
    .line 63
    .line 64
    iget-object v1, v1, LJ4/q2;->a:LJ4/G2;

    .line 65
    .line 66
    iget-object v1, v1, LJ4/G2;->g:LJ4/i4;

    .line 67
    .line 68
    invoke-virtual {v1, p0, v0}, LJ4/i4;->s(LJ4/q;LJ4/q2$e;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    goto :goto_0

    .line 74
    :catch_0
    move-exception v0

    .line 75
    :try_start_3
    const-string v1, "Failed to add a session to session service"

    .line 76
    .line 77
    invoke-static {v1, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 78
    .line 79
    .line 80
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 85
    .line 86
    .line 87
    throw v0
.end method
