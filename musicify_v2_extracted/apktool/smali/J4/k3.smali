.class public abstract LJ4/k3;
.super Landroidx/lifecycle/F;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/k3$b;,
        LJ4/k3$a;
    }
.end annotation


# static fields
.field public static final synthetic k:I


# instance fields
.field public final b:Ljava/lang/Object;

.field public final c:Landroid/os/Handler;

.field public d:LJ4/k3$b;

.field public e:LJ4/o2;

.field public f:LJ4/n;

.field public final g:LF/a;

.field public h:Lcom/apple/android/music/player/MediaPlaybackService$a;

.field public j:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/F;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ4/k3;->b:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance v0, Landroid/os/Handler;

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LJ4/k3;->c:Landroid/os/Handler;

    .line 21
    .line 22
    new-instance v0, LF/a;

    .line 23
    .line 24
    invoke-direct {v0}, LF/a;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LJ4/k3;->g:LF/a;

    .line 28
    .line 29
    return-void
.end method

.method public static b(Landroid/content/Intent;)LJ4/q2$e;
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v0, "androidx.media3.session.MediaSessionService"

    .line 13
    .line 14
    :goto_0
    const-string v1, "androidx.media3.session.hint.controller_info_type"

    .line 15
    .line 16
    const-string v2, "android.intent.action.MEDIA_BUTTON"

    .line 17
    .line 18
    invoke-static {v1, v2}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object v9

    .line 22
    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    const-string v2, "androidx.media3.session.hint.intent_extras"

    .line 29
    .line 30
    invoke-virtual {v9, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {p0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_4

    .line 38
    .line 39
    sget-object v1, LJ4/G2;->E:LJ4/v4;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const-string v3, "androidx"

    .line 50
    .line 51
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-string v2, "media3.session"

    .line 62
    .line 63
    invoke-static {p0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_3

    .line 68
    .line 69
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_2

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    const/4 p0, 0x0

    .line 77
    invoke-interface {v1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    check-cast p0, Ljava/lang/String;

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    :goto_1
    const-string p0, ""

    .line 85
    .line 86
    :goto_2
    const-string v1, "androidx.media3.session.hint.session_id"

    .line 87
    .line 88
    invoke-virtual {v9, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_4
    new-instance v3, LJ4/q2$e;

    .line 92
    .line 93
    new-instance v4, LK4/B$b;

    .line 94
    .line 95
    const/4 p0, -0x1

    .line 96
    invoke-direct {v4, v0, p0, p0}, LK4/B$b;-><init>(Ljava/lang/String;II)V

    .line 97
    .line 98
    .line 99
    const/4 v7, 0x0

    .line 100
    const/4 v8, 0x0

    .line 101
    const v5, 0x3c336594

    .line 102
    .line 103
    .line 104
    const/16 v6, 0x9

    .line 105
    .line 106
    invoke-direct/range {v3 .. v9}, LJ4/q2$e;-><init>(LK4/B$b;IIZLJ4/q2$d;Landroid/os/Bundle;)V

    .line 107
    .line 108
    .line 109
    return-object v3
.end method


# virtual methods
.method public final a(LJ4/q2;)V
    .locals 4

    .line 1
    iget-object v0, p1, LJ4/q2;->a:LJ4/G2;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ4/G2;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    xor-int/2addr v0, v1

    .line 9
    const-string v2, "session is already released"

    .line 10
    .line 11
    invoke-static {v2, v0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LJ4/k3;->b:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter v0

    .line 17
    :try_start_0
    iget-object v2, p0, LJ4/k3;->g:LF/a;

    .line 18
    .line 19
    iget-object v3, p1, LJ4/q2;->a:LJ4/G2;

    .line 20
    .line 21
    iget-object v3, v3, LJ4/G2;->i:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, LJ4/q2;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    if-ne v2, p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v1, 0x0

    .line 35
    :cond_1
    :goto_0
    const-string v3, "Session ID should be unique"

    .line 36
    .line 37
    invoke-static {v3, v1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, LJ4/k3;->g:LF/a;

    .line 41
    .line 42
    iget-object v3, p1, LJ4/q2;->a:LJ4/G2;

    .line 43
    .line 44
    iget-object v3, v3, LJ4/G2;->i:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v1, v3, p1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    if-nez v2, :cond_2

    .line 51
    .line 52
    iget-object v0, p0, LJ4/k3;->c:Landroid/os/Handler;

    .line 53
    .line 54
    new-instance v1, LJ4/t2;

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-direct {v1, p0, v2, p1}, LJ4/t2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void

    .line 64
    :catchall_0
    move-exception p0

    .line 65
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    throw p0
.end method

.method public final c()LJ4/o2;
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/k3;->e:LJ4/o2;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "Accessing service context before onCreate()"

    .line 10
    .line 11
    invoke-static {v0, v1}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, LJ4/p$a;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-direct {v0, v1}, LJ4/p$a;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    iget-boolean v1, v0, LJ4/p$a;->d:Z

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    xor-int/2addr v1, v2

    .line 27
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 28
    .line 29
    .line 30
    new-instance v1, LJ4/p;

    .line 31
    .line 32
    invoke-direct {v1, v0}, LJ4/p;-><init>(LJ4/p$a;)V

    .line 33
    .line 34
    .line 35
    iput-boolean v2, v0, LJ4/p$a;->d:Z

    .line 36
    .line 37
    new-instance v0, LJ4/o2;

    .line 38
    .line 39
    iget-object v2, p0, LJ4/k3;->f:LJ4/n;

    .line 40
    .line 41
    if-nez v2, :cond_0

    .line 42
    .line 43
    new-instance v2, LJ4/n;

    .line 44
    .line 45
    invoke-direct {v2, p0}, LJ4/n;-><init>(LJ4/k3;)V

    .line 46
    .line 47
    .line 48
    iput-object v2, p0, LJ4/k3;->f:LJ4/n;

    .line 49
    .line 50
    :cond_0
    iget-object v2, p0, LJ4/k3;->f:LJ4/n;

    .line 51
    .line 52
    invoke-direct {v0, p0, v1, v2}, LJ4/o2;-><init>(LJ4/k3;LJ4/c2$a;LJ4/n;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, LJ4/k3;->e:LJ4/o2;

    .line 56
    .line 57
    :cond_1
    iget-object p0, p0, LJ4/k3;->e:LJ4/o2;

    .line 58
    .line 59
    return-object p0
.end method

.method public final d()Ljava/util/ArrayList;
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/k3;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    .line 6
    iget-object p0, p0, LJ4/k3;->g:LF/a;

    .line 7
    .line 8
    invoke-virtual {p0}, LF/a;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v1, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-object v1

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p0
.end method

.method public final e(LJ4/q2;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/k3;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LJ4/k3;->g:LF/a;

    .line 5
    .line 6
    iget-object p1, p1, LJ4/q2;->a:LJ4/G2;

    .line 7
    .line 8
    iget-object p1, p1, LJ4/G2;->i:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    monitor-exit v0

    .line 15
    return p0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw p0
.end method

.method public abstract f(LJ4/q2$e;)LJ4/A1$b;
.end method

.method public final g(LJ4/q2;Z)LZf/a$a;
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/k3;->c()LJ4/o2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, LJ4/o2;->d(Z)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0}, LJ4/k3;->c()LJ4/o2;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance v1, LJ4/g2;

    .line 17
    .line 18
    invoke-direct {v1, v0, p1, p2}, LJ4/g2;-><init>(LJ4/o2;LJ4/q2;Z)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1}, LT1/c;->a(LT1/c$c;)LT1/c$d;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance p2, LJ3/c;

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    invoke-direct {p2, v0}, LJ3/c;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/content/Context;->getMainExecutor()Ljava/util/concurrent/Executor;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1, p2, v0}, LZf/m;->k1(LZf/q;LTf/e;Ljava/util/concurrent/Executor;)LZf/f$a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, LC2/d;

    .line 40
    .line 41
    invoke-direct {p2, p0}, LC2/d;-><init>(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getMainExecutor()Ljava/util/concurrent/Executor;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p1, p2, p0}, LZf/m;->h1(LZf/f$a;LTf/e;Ljava/util/concurrent/Executor;)LZf/a$a;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public final h(LJ4/q2;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/k3;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LJ4/k3;->g:LF/a;

    .line 5
    .line 6
    iget-object v2, p1, LJ4/q2;->a:LJ4/G2;

    .line 7
    .line 8
    iget-object v2, v2, LJ4/G2;->i:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const-string v2, "session not found"

    .line 15
    .line 16
    invoke-static {v2, v1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LJ4/k3;->g:LF/a;

    .line 20
    .line 21
    iget-object v2, p1, LJ4/q2;->a:LJ4/G2;

    .line 22
    .line 23
    iget-object v2, v2, LJ4/G2;->i:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    iget-object v0, p0, LJ4/k3;->c:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance v1, LJ4/w;

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    invoke-direct {v1, p0, v2, p1}, LJ4/w;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw p0
.end method

.method public final i()V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    :try_start_0
    invoke-virtual {p0}, LJ4/k3;->c()LJ4/o2;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1, p0}, LJ4/o2;->a(LJ4/k3;)Landroid/util/Pair;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Ljava/lang/Integer;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Landroid/app/Notification;

    .line 21
    .line 22
    sget v3, LC3/d0;->a:I
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    :try_start_1
    invoke-virtual {p0, v2, v1, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;I)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    :try_start_2
    invoke-virtual {p0}, LJ4/k3;->c()LJ4/o2;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, LJ4/o2;->b()V

    .line 32
    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-virtual {p0, v1}, Landroid/app/Service;->stopForeground(I)V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception v1

    .line 45
    goto :goto_0

    .line 46
    :catch_1
    move-exception v1

    .line 47
    :try_start_3
    const-string v2, "The service must be declared with a foregroundServiceType that includes mediaPlayback"

    .line 48
    .line 49
    invoke-static {v2}, LC3/x;->d(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v1
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 53
    :goto_0
    :try_start_4
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 54
    .line 55
    const/16 v3, 0x1f

    .line 56
    .line 57
    if-lt v2, v3, :cond_0

    .line 58
    .line 59
    invoke-static {v1}, LJ4/d2;->a(Ljava/lang/IllegalStateException;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_0

    .line 64
    .line 65
    iget-object v1, p0, LJ4/k3;->c:Landroid/os/Handler;

    .line 66
    .line 67
    new-instance v2, LGf/A;

    .line 68
    .line 69
    invoke-direct {v2, p0, v0}, LGf/A;-><init>(Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_0
    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 80
    :goto_1
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 81
    .line 82
    .line 83
    throw v0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 7

    .line 1
    sget v0, LC3/d0;->a:I

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroidx/lifecycle/F;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v0, "androidx.media3.session.MediaSessionService"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_4

    .line 20
    .line 21
    const-string v0, "android.media.browse.MediaBrowserService"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-instance v1, LK4/B$b;

    .line 31
    .line 32
    const-string p1, "android.media.session.MediaController"

    .line 33
    .line 34
    const/4 v0, -0x1

    .line 35
    invoke-direct {v1, p1, v0, v0}, LK4/B$b;-><init>(Ljava/lang/String;II)V

    .line 36
    .line 37
    .line 38
    new-instance v0, LJ4/q2$e;

    .line 39
    .line 40
    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    invoke-direct/range {v0 .. v6}, LJ4/q2$e;-><init>(LK4/B$b;IIZLJ4/q2$d;Landroid/os/Bundle;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, LJ4/k3;->f(LJ4/q2$e;)LJ4/A1$b;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    :goto_0
    const/4 p0, 0x0

    .line 56
    return-object p0

    .line 57
    :cond_2
    invoke-virtual {p0, p1}, LJ4/k3;->a(LJ4/q2;)V

    .line 58
    .line 59
    .line 60
    iget-object p0, p1, LJ4/q2;->a:LJ4/G2;

    .line 61
    .line 62
    iget-object p1, p0, LJ4/G2;->a:Ljava/lang/Object;

    .line 63
    .line 64
    monitor-enter p1

    .line 65
    :try_start_0
    iget-object v0, p0, LJ4/G2;->x:LJ4/n3;

    .line 66
    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    iget-object v0, p0, LJ4/G2;->h:LJ4/a3;

    .line 70
    .line 71
    iget-object v0, v0, LJ4/a3;->l:LK4/A;

    .line 72
    .line 73
    iget-object v0, v0, LK4/A;->a:LK4/A$f;

    .line 74
    .line 75
    iget-object v0, v0, LK4/A$d;->c:LK4/A$h;

    .line 76
    .line 77
    invoke-virtual {p0, v0}, LJ4/G2;->c(LK4/A$h;)LJ4/n3;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, LJ4/G2;->x:LJ4/n3;

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :catchall_0
    move-exception v0

    .line 85
    move-object p0, v0

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    :goto_1
    iget-object p0, p0, LJ4/G2;->x:LJ4/n3;

    .line 88
    .line 89
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    new-instance p1, Landroid/content/Intent;

    .line 91
    .line 92
    const-string v0, "android.media.browse.MediaBrowserService"

    .line 93
    .line 94
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, p1}, LK4/g;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :goto_2
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 103
    throw p0

    .line 104
    :cond_4
    iget-object p0, p0, LJ4/k3;->d:LJ4/k3$b;

    .line 105
    .line 106
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    return-object p0
.end method

.method public onCreate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/F;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LJ4/k3$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LJ4/k3$b;-><init>(LJ4/k3;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ4/k3;->d:LJ4/k3$b;

    .line 10
    .line 11
    return-void
.end method

.method public onDestroy()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/F;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LJ4/k3;->e:LJ4/o2;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LJ4/o2;->b()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LJ4/k3;->d:LJ4/k3$b;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object v1, v0, LJ4/k3$b;->f:Ljava/lang/ref/WeakReference;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->clear()V

    .line 18
    .line 19
    .line 20
    iget-object v1, v0, LJ4/k3$b;->g:Landroid/os/Handler;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, v0, LJ4/k3$b;->h:Ljava/util/Set;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, LJ4/q;

    .line 43
    .line 44
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 49
    .line 50
    .line 51
    iput-object v2, p0, LJ4/k3;->d:LJ4/k3$b;

    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/app/Service;->onStartCommand(Landroid/content/Intent;II)I

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_8

    .line 8
    .line 9
    :cond_0
    iget-object p3, p0, LJ4/k3;->f:LJ4/n;

    .line 10
    .line 11
    if-nez p3, :cond_1

    .line 12
    .line 13
    new-instance p3, LJ4/n;

    .line 14
    .line 15
    invoke-direct {p3, p0}, LJ4/n;-><init>(LJ4/k3;)V

    .line 16
    .line 17
    .line 18
    iput-object p3, p0, LJ4/k3;->f:LJ4/n;

    .line 19
    .line 20
    :cond_1
    iget-object p3, p0, LJ4/k3;->f:LJ4/n;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const-string p3, "android.intent.action.MEDIA_BUTTON"

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    if-nez p3, :cond_2

    .line 40
    .line 41
    const-string p3, "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION"

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p3

    .line 51
    if-eqz p3, :cond_f

    .line 52
    .line 53
    :cond_2
    const/4 p3, 0x0

    .line 54
    if-eqz v0, :cond_5

    .line 55
    .line 56
    iget-object v1, p0, LJ4/k3;->b:Ljava/lang/Object;

    .line 57
    .line 58
    monitor-enter v1

    .line 59
    :try_start_0
    iget-object v2, p0, LJ4/k3;->g:LF/a;

    .line 60
    .line 61
    invoke-virtual {v2}, LF/a;->values()Ljava/util/Collection;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, LF/a$e;

    .line 66
    .line 67
    invoke-virtual {v2}, LF/a$e;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    :cond_3
    move-object v3, v2

    .line 72
    check-cast v3, LF/e;

    .line 73
    .line 74
    invoke-virtual {v3}, LF/e;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_4

    .line 79
    .line 80
    invoke-virtual {v3}, LF/e;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    check-cast v3, LJ4/q2;

    .line 85
    .line 86
    invoke-virtual {v3}, LJ4/q2;->b()LJ4/G2;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    iget-object v4, v4, LJ4/G2;->b:Landroid/net/Uri;

    .line 91
    .line 92
    invoke-static {v4, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_3

    .line 97
    .line 98
    monitor-exit v1

    .line 99
    goto :goto_2

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    move-object p0, v0

    .line 102
    goto :goto_0

    .line 103
    :cond_4
    monitor-exit v1

    .line 104
    goto :goto_1

    .line 105
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    throw p0

    .line 107
    :cond_5
    :goto_1
    move-object v3, p3

    .line 108
    :goto_2
    if-nez v3, :cond_7

    .line 109
    .line 110
    invoke-static {p1}, LJ4/k3;->b(Landroid/content/Intent;)LJ4/q2$e;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {p0, v0}, LJ4/k3;->f(LJ4/q2$e;)LJ4/A1$b;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    if-nez v3, :cond_6

    .line 119
    .line 120
    iget-boolean p1, p0, LJ4/k3;->j:Z

    .line 121
    .line 122
    if-nez p1, :cond_10

    .line 123
    .line 124
    invoke-virtual {p0}, LJ4/k3;->i()V

    .line 125
    .line 126
    .line 127
    return p2

    .line 128
    :cond_6
    invoke-virtual {p0, v3}, LJ4/k3;->a(LJ4/q2;)V

    .line 129
    .line 130
    .line 131
    :cond_7
    move-object v2, v3

    .line 132
    const-string v0, "android.intent.action.MEDIA_BUTTON"

    .line 133
    .line 134
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_8

    .line 143
    .line 144
    invoke-virtual {v2}, LJ4/q2;->b()LJ4/G2;

    .line 145
    .line 146
    .line 147
    move-result-object p3

    .line 148
    iget-object v0, p3, LJ4/G2;->l:Landroid/os/Handler;

    .line 149
    .line 150
    new-instance v1, LJ4/j3;

    .line 151
    .line 152
    invoke-direct {v1, p3, p1}, LJ4/j3;-><init>(LJ4/G2;Landroid/content/Intent;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 156
    .line 157
    .line 158
    goto :goto_7

    .line 159
    :cond_8
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    if-eqz v0, :cond_9

    .line 164
    .line 165
    const-string v1, "androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION"

    .line 166
    .line 167
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    goto :goto_3

    .line 172
    :cond_9
    move-object v0, p3

    .line 173
    :goto_3
    instance-of v1, v0, Ljava/lang/String;

    .line 174
    .line 175
    if-eqz v1, :cond_a

    .line 176
    .line 177
    check-cast v0, Ljava/lang/String;

    .line 178
    .line 179
    move-object v3, v0

    .line 180
    goto :goto_4

    .line 181
    :cond_a
    move-object v3, p3

    .line 182
    :goto_4
    if-nez v3, :cond_b

    .line 183
    .line 184
    iget-boolean p1, p0, LJ4/k3;->j:Z

    .line 185
    .line 186
    if-nez p1, :cond_10

    .line 187
    .line 188
    invoke-virtual {p0}, LJ4/k3;->i()V

    .line 189
    .line 190
    .line 191
    return p2

    .line 192
    :cond_b
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    if-eqz v0, :cond_c

    .line 197
    .line 198
    const-string p3, "androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS"

    .line 199
    .line 200
    invoke-virtual {v0, p3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p3

    .line 204
    :cond_c
    instance-of v0, p3, Landroid/os/Bundle;

    .line 205
    .line 206
    if-eqz v0, :cond_d

    .line 207
    .line 208
    check-cast p3, Landroid/os/Bundle;

    .line 209
    .line 210
    :goto_5
    move-object v4, p3

    .line 211
    goto :goto_6

    .line 212
    :cond_d
    sget-object p3, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 213
    .line 214
    goto :goto_5

    .line 215
    :goto_6
    invoke-virtual {p0}, LJ4/k3;->c()LJ4/o2;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-virtual {v1, v2}, LJ4/o2;->c(LJ4/q2;)LJ4/B;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    if-nez v5, :cond_e

    .line 224
    .line 225
    goto :goto_7

    .line 226
    :cond_e
    new-instance p3, Landroid/os/Handler;

    .line 227
    .line 228
    invoke-virtual {v2}, LJ4/q2;->c()Lz3/F;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-interface {v0}, Lz3/F;->getApplicationLooper()Landroid/os/Looper;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-direct {p3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 237
    .line 238
    .line 239
    new-instance v0, LJ4/f2;

    .line 240
    .line 241
    invoke-direct/range {v0 .. v5}, LJ4/f2;-><init>(LJ4/o2;LJ4/q2;Ljava/lang/String;Landroid/os/Bundle;LJ4/B;)V

    .line 242
    .line 243
    .line 244
    invoke-static {p3, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 245
    .line 246
    .line 247
    :cond_f
    :goto_7
    iget-boolean p3, p0, LJ4/k3;->j:Z

    .line 248
    .line 249
    if-nez p3, :cond_10

    .line 250
    .line 251
    const-string p3, "androidx.media3.session.intent.uid"

    .line 252
    .line 253
    invoke-virtual {p1, p3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 254
    .line 255
    .line 256
    move-result p3

    .line 257
    if-eqz p3, :cond_10

    .line 258
    .line 259
    const-string p3, "androidx.media3.session.intent.uid"

    .line 260
    .line 261
    invoke-virtual {p1, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    invoke-virtual {p0}, LJ4/k3;->c()LJ4/o2;

    .line 266
    .line 267
    .line 268
    move-result-object p3

    .line 269
    iget-object p3, p3, LJ4/o2;->g:Ljava/lang/String;

    .line 270
    .line 271
    invoke-static {p3, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result p1

    .line 275
    iput-boolean p1, p0, LJ4/k3;->j:Z

    .line 276
    .line 277
    if-nez p1, :cond_10

    .line 278
    .line 279
    const-string p1, "Terminating service that was started by a stale start intent"

    .line 280
    .line 281
    invoke-static {p1}, LC3/x;->g(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {p0}, LJ4/k3;->i()V

    .line 285
    .line 286
    .line 287
    :cond_10
    :goto_8
    return p2
.end method

.method public onTaskRemoved(Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LJ4/k3;->c()LJ4/o2;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-boolean p1, p1, LJ4/o2;->x:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, LJ4/k3;->d()Ljava/util/ArrayList;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    move v1, v0

    .line 15
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-ge v1, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, LJ4/q2;

    .line 26
    .line 27
    invoke-virtual {v2}, LJ4/q2;->c()Lz3/F;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v2}, Lz3/F;->isPlaying()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p0}, LJ4/k3;->c()LJ4/o2;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, LJ4/o2;->b()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, LJ4/k3;->d()Ljava/util/ArrayList;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    move v1, v0

    .line 53
    :goto_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-ge v1, v2, :cond_2

    .line 58
    .line 59
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, LJ4/q2;

    .line 64
    .line 65
    invoke-virtual {v2}, LJ4/q2;->c()Lz3/F;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-interface {v2, v0}, Lz3/F;->setPlayWhenReady(Z)V

    .line 70
    .line 71
    .line 72
    add-int/lit8 v1, v1, 0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 76
    .line 77
    .line 78
    return-void
.end method
