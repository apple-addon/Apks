.class public LJ4/n3;
.super LK4/g;
.source "MusicApp"


# instance fields
.field public final j:LK4/B;

.field public final k:LJ4/G2;

.field public final l:LJ4/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ4/k<",
            "LK4/B$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJ4/G2;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LK4/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LJ4/G2;->f:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v0}, LK4/B;->a(Landroid/content/Context;)LK4/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LJ4/n3;->j:LK4/B;

    .line 11
    .line 12
    iput-object p1, p0, LJ4/n3;->k:LJ4/G2;

    .line 13
    .line 14
    new-instance v0, LJ4/k;

    .line 15
    .line 16
    invoke-direct {v0, p1}, LJ4/k;-><init>(LJ4/G2;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LJ4/n3;->l:LJ4/k;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/String;ILandroid/os/Bundle;)LK4/g$b;
    .locals 3

    .line 1
    iget-object p1, p0, LK4/g;->a:LK4/g$f;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p2, p1, LK4/g$f;->f:LK4/g;

    .line 7
    .line 8
    iget-object v0, p2, LK4/g;->f:LK4/g$c;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object p2, p2, LK4/g;->c:LK4/g$c;

    .line 13
    .line 14
    if-ne v0, p2, :cond_0

    .line 15
    .line 16
    new-instance p2, LK4/B$b;

    .line 17
    .line 18
    iget-object p1, p1, LK4/g$d;->b:LK4/g$d$a;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/service/media/MediaBrowserService;->getCurrentBrowserInfo()Landroid/media/session/MediaSessionManager$RemoteUserInfo;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {p2, p1}, LK4/B$b;-><init>(Landroid/media/session/MediaSessionManager$RemoteUserInfo;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p2, v0, LK4/g$c;->d:LK4/B$b;

    .line 32
    .line 33
    :goto_0
    if-eqz p3, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    sget-object p3, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 37
    .line 38
    :goto_1
    invoke-virtual {p0, p2, p3}, LJ4/n3;->k(LK4/B$b;Landroid/os/Bundle;)LJ4/q2$e;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance p3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 43
    .line 44
    invoke-direct {p3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v0, LC3/n;

    .line 48
    .line 49
    invoke-direct {v0}, LC3/n;-><init>()V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, LJ4/n3;->k:LJ4/G2;

    .line 53
    .line 54
    iget-object v1, v1, LJ4/G2;->l:Landroid/os/Handler;

    .line 55
    .line 56
    new-instance v2, LJ4/m3;

    .line 57
    .line 58
    invoke-direct {v2, p0, p3, p1, v0}, LJ4/m3;-><init>(LJ4/n3;Ljava/util/concurrent/atomic/AtomicReference;LJ4/q2$e;LC3/n;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v1, v2}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    :try_start_0
    invoke-virtual {v0}, LC3/n;->a()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    check-cast p3, LJ4/q2$c;

    .line 72
    .line 73
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    iget-object v0, p3, LJ4/q2$c;->b:Lz3/F$a;

    .line 77
    .line 78
    iget-object p0, p0, LJ4/n3;->l:LJ4/k;

    .line 79
    .line 80
    iget-object p3, p3, LJ4/q2$c;->a:LJ4/s4;

    .line 81
    .line 82
    invoke-virtual {p0, p2, p1, p3, v0}, LJ4/k;->a(Ljava/lang/Object;LJ4/q2$e;LJ4/s4;Lz3/F$a;)V

    .line 83
    .line 84
    .line 85
    sget-object p0, LJ4/k4;->a:LK4/g$b;

    .line 86
    .line 87
    return-object p0

    .line 88
    :catch_0
    move-exception p0

    .line 89
    const-string p1, "Couldn\'t get a result from onConnect"

    .line 90
    .line 91
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    const/4 p0, 0x0

    .line 95
    return-object p0

    .line 96
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 97
    .line 98
    const-string p1, "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods"

    .line 99
    .line 100
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p0
.end method

.method public d(Ljava/lang/String;LK4/g$g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LK4/g$g<",
            "Ljava/util/List<",
            "LK4/d$h;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p2, p0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public k(LK4/B$b;Landroid/os/Bundle;)LJ4/q2$e;
    .locals 7

    .line 1
    new-instance v0, LJ4/q2$e;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/n3;->j:LK4/B;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LK4/B;->b(LK4/B$b;)Z

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    sget-object p0, LJ4/t;->a:LUf/L;

    .line 10
    .line 11
    const-string p0, "androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT"

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p2, p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    .line 19
    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    move-object v1, p1

    .line 25
    move-object v6, p2

    .line 26
    invoke-direct/range {v0 .. v6}, LJ4/q2$e;-><init>(LK4/B$b;IIZLJ4/q2$d;Landroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public final l(LK4/A$h;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/n3;->k:LJ4/G2;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/G2;->f:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/content/ContextWrapper;->attachBaseContext(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LK4/g;->onCreate()V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, LK4/g;->h:LK4/A$h;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iput-object p1, p0, LK4/g;->h:LK4/A$h;

    .line 18
    .line 19
    iget-object p0, p0, LK4/g;->a:LK4/g$f;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LK4/g$d;->d:LK4/g;

    .line 25
    .line 26
    new-instance v1, LK4/k;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1}, LK4/k;-><init>(LK4/g$d;LK4/A$h;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, v0, LK4/g;->g:LK4/g$k;

    .line 32
    .line 33
    invoke-virtual {p0, v1}, LK4/g$k;->a(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string p1, "The session token has already been set"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    const-string p1, "Session token may not be null"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0
.end method
