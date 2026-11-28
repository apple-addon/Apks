.class public final LN4/m;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN4/m$g;,
        LN4/m$a;,
        LN4/m$b;,
        LN4/m$e;,
        LN4/m$c;,
        LN4/m$f;,
        LN4/m$d;
    }
.end annotation


# static fields
.field public static c:LN4/a;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LN4/m$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "AxMediaRouter"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LN4/m;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p1, p0, LN4/m;->a:Landroid/content/Context;

    .line 12
    .line 13
    return-void
.end method

.method public static b()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v1, "The media router service must only be accessed on the application\'s main thread."

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static c()LN4/a;
    .locals 2

    .line 1
    sget-object v0, LN4/m;->c:LN4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "getGlobalRouter cannot be called when sGlobal is null"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public static d(Landroid/content/Context;)LN4/m;
    .locals 4

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    invoke-static {}, LN4/m;->b()V

    .line 4
    .line 5
    .line 6
    sget-object v0, LN4/m;->c:LN4/a;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, LN4/a;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, LN4/a;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LN4/m;->c:LN4/a;

    .line 20
    .line 21
    :cond_0
    sget-object v0, LN4/m;->c:LN4/a;

    .line 22
    .line 23
    iget-object v0, v0, LN4/a;->i:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    :cond_1
    :goto_0
    add-int/lit8 v1, v1, -0x1

    .line 30
    .line 31
    if-ltz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, LN4/m;

    .line 44
    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object v3, v2, LN4/m;->a:Landroid/content/Context;

    .line 52
    .line 53
    if-ne v3, p0, :cond_1

    .line 54
    .line 55
    return-object v2

    .line 56
    :cond_3
    new-instance v1, LN4/m;

    .line 57
    .line 58
    invoke-direct {v1, p0}, LN4/m;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    new-instance p0, Ljava/lang/ref/WeakReference;

    .line 62
    .line 63
    invoke-direct {p0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 71
    .line 72
    const-string v0, "context must not be null"

    .line 73
    .line 74
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0
.end method

.method public static e()Landroid/support/v4/media/session/MediaSessionCompat$Token;
    .locals 2

    .line 1
    sget-object v0, LN4/m;->c:LN4/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, v0, LN4/a;->D:LN4/a$c;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-object v0, v1, LN4/a$c;->a:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-object v0, v0, Landroid/support/v4/media/session/MediaSessionCompat;->a:Landroid/support/v4/media/session/MediaSessionCompat$f;

    .line 15
    .line 16
    iget-object v0, v0, Landroid/support/v4/media/session/MediaSessionCompat$c;->b:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object v0, v0, LN4/a;->E:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object v0, v0, Landroid/support/v4/media/session/MediaSessionCompat;->a:Landroid/support/v4/media/session/MediaSessionCompat$f;

    .line 24
    .line 25
    iget-object v0, v0, Landroid/support/v4/media/session/MediaSessionCompat$c;->b:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 29
    return-object v0
.end method

.method public static f()Ljava/util/ArrayList;
    .locals 1

    .line 1
    invoke-static {}, LN4/m;->b()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, LN4/a;->j:Ljava/util/ArrayList;

    .line 9
    .line 10
    return-object v0
.end method

.method public static g()LN4/m$g;
    .locals 1

    .line 1
    invoke-static {}, LN4/m;->b()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LN4/a;->h()LN4/m$g;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static h()Z
    .locals 4

    .line 1
    sget-object v0, LN4/m;->c:LN4/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, LN4/a;->v:LN4/q;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object v0, v0, LN4/q;->f:Landroid/os/Bundle;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    const-string v3, "androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX"

    .line 21
    .line 22
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return v1

    .line 30
    :cond_2
    :goto_0
    return v2
.end method

.method public static i(LN4/l;I)Z
    .locals 10

    .line 1
    if-eqz p0, :cond_7

    .line 2
    .line 3
    invoke-static {}, LN4/m;->b()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LN4/l;->d()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    goto :goto_4

    .line 21
    :cond_0
    and-int/lit8 v1, p1, 0x2

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    iget-boolean v1, v0, LN4/a;->q:Z

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    iget-object v1, v0, LN4/a;->v:LN4/q;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    iget-boolean v1, v1, LN4/q;->c:Z

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, LN4/a;->i()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    move v1, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move v1, v2

    .line 48
    :goto_0
    iget-object v4, v0, LN4/a;->j:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    move v6, v2

    .line 55
    :goto_1
    if-ge v6, v5, :cond_6

    .line 56
    .line 57
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    check-cast v7, LN4/m$g;

    .line 62
    .line 63
    and-int/lit8 v8, p1, 0x1

    .line 64
    .line 65
    if-eqz v8, :cond_3

    .line 66
    .line 67
    invoke-virtual {v7}, LN4/m$g;->d()Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-eqz v8, :cond_3

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    if-eqz v1, :cond_4

    .line 75
    .line 76
    invoke-virtual {v7}, LN4/m$g;->d()Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-nez v8, :cond_4

    .line 81
    .line 82
    invoke-virtual {v7}, LN4/m$g;->c()LN4/i;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    iget-object v9, v0, LN4/a;->s:LN4/e;

    .line 87
    .line 88
    if-eq v8, v9, :cond_4

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_4
    invoke-virtual {v7, p0}, LN4/m$g;->h(LN4/l;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-eqz v7, :cond_5

    .line 96
    .line 97
    :goto_2
    return v3

    .line 98
    :cond_5
    :goto_3
    add-int/lit8 v6, v6, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_6
    :goto_4
    return v2

    .line 102
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 103
    .line 104
    const-string p1, "selector must not be null"

    .line 105
    .line 106
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p0
.end method

.method public static k(LN4/y;)V
    .locals 3

    .line 1
    invoke-static {}, LN4/m;->b()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, LN4/a;->s:LN4/e;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v2, 0x22

    .line 15
    .line 16
    if-lt v1, v2, :cond_1

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {p0}, LN4/y$a;->a(LN4/y;)Landroid/media/RouteListingPreference;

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
    iget-object v0, v0, LN4/e;->j:Landroid/media/MediaRouter2;

    .line 27
    .line 28
    invoke-static {v0, p0}, LN4/e$a;->a(Landroid/media/MediaRouter2;Landroid/media/RouteListingPreference;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public static l(LN4/q;)V
    .locals 7

    .line 1
    invoke-static {}, LN4/m;->b()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, v0, LN4/a;->v:LN4/q;

    .line 9
    .line 10
    iput-object p0, v0, LN4/a;->v:LN4/q;

    .line 11
    .line 12
    invoke-virtual {v0}, LN4/a;->i()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget-object v3, v0, LN4/a;->a:LN4/a$b;

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    iget-object v2, v0, LN4/a;->s:LN4/e;

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    new-instance v2, LN4/e;

    .line 26
    .line 27
    new-instance v5, LN4/a$d;

    .line 28
    .line 29
    invoke-direct {v5, v0}, LN4/a$d;-><init>(LN4/a;)V

    .line 30
    .line 31
    .line 32
    iget-object v6, v0, LN4/a;->h:Landroid/content/Context;

    .line 33
    .line 34
    invoke-direct {v2, v6, v5}, LN4/e;-><init>(Landroid/content/Context;LN4/a$d;)V

    .line 35
    .line 36
    .line 37
    iput-object v2, v0, LN4/a;->s:LN4/e;

    .line 38
    .line 39
    invoke-virtual {v0, v2, v4}, LN4/a;->a(LN4/i;Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, LN4/a;->n()V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object v2, v0, LN4/a;->s:LN4/e;

    .line 46
    .line 47
    iget-boolean v5, p0, LN4/q;->e:Z

    .line 48
    .line 49
    iput-boolean v5, v2, LN4/e;->M:Z

    .line 50
    .line 51
    invoke-virtual {v2}, LN4/e;->i()V

    .line 52
    .line 53
    .line 54
    iget-object v2, v0, LN4/a;->c:LN4/w;

    .line 55
    .line 56
    iput-boolean v5, v2, LN4/w;->f:Z

    .line 57
    .line 58
    iget-object v5, v2, LN4/w;->c:Landroid/os/Handler;

    .line 59
    .line 60
    iget-object v2, v2, LN4/w;->i:LN4/w$b;

    .line 61
    .line 62
    invoke-virtual {v5, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 63
    .line 64
    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    iget-boolean v1, v1, LN4/q;->d:Z

    .line 68
    .line 69
    if-eqz v1, :cond_1

    .line 70
    .line 71
    move v1, v4

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    const/4 v1, 0x0

    .line 74
    :goto_0
    iget-boolean v2, p0, LN4/q;->d:Z

    .line 75
    .line 76
    if-eq v1, v2, :cond_4

    .line 77
    .line 78
    iget-object v1, v0, LN4/a;->s:LN4/e;

    .line 79
    .line 80
    iget-object v0, v0, LN4/a;->B:LN4/h;

    .line 81
    .line 82
    iput-object v0, v1, LN4/i;->e:LN4/h;

    .line 83
    .line 84
    iget-boolean v0, v1, LN4/i;->f:Z

    .line 85
    .line 86
    if-nez v0, :cond_4

    .line 87
    .line 88
    iput-boolean v4, v1, LN4/i;->f:Z

    .line 89
    .line 90
    iget-object v0, v1, LN4/i;->c:LN4/i$c;

    .line 91
    .line 92
    const/4 v1, 0x2

    .line 93
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    iget-object v1, v0, LN4/a;->s:LN4/e;

    .line 98
    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    invoke-virtual {v0, v1}, LN4/a;->d(LN4/i;)LN4/m$f;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    const/4 v4, 0x0

    .line 106
    if-eqz v2, :cond_3

    .line 107
    .line 108
    invoke-static {}, LN4/m;->b()V

    .line 109
    .line 110
    .line 111
    iput-object v4, v1, LN4/i;->d:LN4/i$a;

    .line 112
    .line 113
    invoke-virtual {v1, v4}, LN4/i;->g(LN4/h;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v2, v4}, LN4/a;->p(LN4/m$f;LN4/k;)V

    .line 117
    .line 118
    .line 119
    const/16 v1, 0x202

    .line 120
    .line 121
    invoke-virtual {v3, v1, v2}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-object v1, v0, LN4/a;->m:Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    :cond_3
    iput-object v4, v0, LN4/a;->s:LN4/e;

    .line 130
    .line 131
    iget-object v0, v0, LN4/a;->c:LN4/w;

    .line 132
    .line 133
    iget-object v1, v0, LN4/w;->c:Landroid/os/Handler;

    .line 134
    .line 135
    iget-object v0, v0, LN4/w;->i:LN4/w$b;

    .line 136
    .line 137
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 138
    .line 139
    .line 140
    :cond_4
    :goto_1
    const/16 v0, 0x301

    .line 141
    .line 142
    invoke-virtual {v3, v0, p0}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method public static m(I)V
    .locals 3

    .line 1
    if-ltz p0, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-gt p0, v0, :cond_1

    .line 5
    .line 6
    invoke-static {}, LN4/m;->b()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LN4/a;->c()LN4/m$g;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, LN4/a;->h()LN4/m$g;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eq v2, v1, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v0, v1, p0, v2}, LN4/a;->l(LN4/m$g;IZ)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 29
    .line 30
    const-string v0, "Unsupported reason to unselect route"

    .line 31
    .line 32
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0
.end method


# virtual methods
.method public final a(LN4/l;LN4/m$a;I)V
    .locals 6

    .line 1
    const-string v0, "selector must not be null"

    .line 2
    .line 3
    if-eqz p1, :cond_f

    .line 4
    .line 5
    if-eqz p2, :cond_e

    .line 6
    .line 7
    invoke-static {}, LN4/m;->b()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LN4/m;->b:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    move v4, v3

    .line 18
    :goto_0
    if-ge v4, v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, LN4/m$b;

    .line 25
    .line 26
    iget-object v5, v5, LN4/m$b;->b:LN4/m$a;

    .line 27
    .line 28
    if-ne v5, p2, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v4, -0x1

    .line 35
    :goto_1
    if-gez v4, :cond_2

    .line 36
    .line 37
    new-instance v2, LN4/m$b;

    .line 38
    .line 39
    invoke-direct {v2, p0, p2}, LN4/m$b;-><init>(LN4/m;LN4/m$a;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    move-object v2, p0

    .line 51
    check-cast v2, LN4/m$b;

    .line 52
    .line 53
    :goto_2
    iget p0, v2, LN4/m$b;->d:I

    .line 54
    .line 55
    const/4 p2, 0x1

    .line 56
    if-eq p3, p0, :cond_3

    .line 57
    .line 58
    iput p3, v2, LN4/m$b;->d:I

    .line 59
    .line 60
    move v3, p2

    .line 61
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 62
    .line 63
    .line 64
    move-result-wide v4

    .line 65
    and-int/lit8 p0, p3, 0x1

    .line 66
    .line 67
    if-eqz p0, :cond_4

    .line 68
    .line 69
    move v3, p2

    .line 70
    :cond_4
    iput-wide v4, v2, LN4/m$b;->e:J

    .line 71
    .line 72
    iget-object p0, v2, LN4/m$b;->c:LN4/l;

    .line 73
    .line 74
    invoke-virtual {p0}, LN4/l;->a()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, LN4/l;->a()V

    .line 78
    .line 79
    .line 80
    iget-object p0, p0, LN4/l;->b:Ljava/util/List;

    .line 81
    .line 82
    iget-object p3, p1, LN4/l;->b:Ljava/util/List;

    .line 83
    .line 84
    invoke-interface {p0, p3}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    if-nez p0, :cond_c

    .line 89
    .line 90
    iget-object p0, v2, LN4/m$b;->c:LN4/l;

    .line 91
    .line 92
    if-eqz p0, :cond_b

    .line 93
    .line 94
    invoke-virtual {p0}, LN4/l;->a()V

    .line 95
    .line 96
    .line 97
    iget-object p3, p0, LN4/l;->b:Ljava/util/List;

    .line 98
    .line 99
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result p3

    .line 103
    if-nez p3, :cond_5

    .line 104
    .line 105
    new-instance p3, Ljava/util/ArrayList;

    .line 106
    .line 107
    iget-object p0, p0, LN4/l;->b:Ljava/util/List;

    .line 108
    .line 109
    invoke-direct {p3, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_5
    const/4 p3, 0x0

    .line 114
    :goto_3
    invoke-virtual {p1}, LN4/l;->c()Ljava/util/ArrayList;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-nez p1, :cond_9

    .line 123
    .line 124
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    :cond_6
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-eqz p1, :cond_9

    .line 133
    .line 134
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    check-cast p1, Ljava/lang/String;

    .line 139
    .line 140
    if-eqz p1, :cond_8

    .line 141
    .line 142
    if-nez p3, :cond_7

    .line 143
    .line 144
    new-instance p3, Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 147
    .line 148
    .line 149
    :cond_7
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-nez v0, :cond_6

    .line 154
    .line 155
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 160
    .line 161
    const-string p1, "category must not be null"

    .line 162
    .line 163
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw p0

    .line 167
    :cond_9
    if-nez p3, :cond_a

    .line 168
    .line 169
    sget-object p0, LN4/l;->c:LN4/l;

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_a
    new-instance p0, Landroid/os/Bundle;

    .line 173
    .line 174
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 175
    .line 176
    .line 177
    const-string p1, "controlCategories"

    .line 178
    .line 179
    invoke-virtual {p0, p1, p3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 180
    .line 181
    .line 182
    new-instance p1, LN4/l;

    .line 183
    .line 184
    invoke-direct {p1, p0, p3}, LN4/l;-><init>(Landroid/os/Bundle;Ljava/util/ArrayList;)V

    .line 185
    .line 186
    .line 187
    move-object p0, p1

    .line 188
    :goto_5
    iput-object p0, v2, LN4/m$b;->c:LN4/l;

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 192
    .line 193
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    throw p0

    .line 197
    :cond_c
    move p2, v3

    .line 198
    :goto_6
    if-eqz p2, :cond_d

    .line 199
    .line 200
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    invoke-virtual {p0}, LN4/a;->n()V

    .line 205
    .line 206
    .line 207
    :cond_d
    return-void

    .line 208
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 209
    .line 210
    const-string p1, "callback must not be null"

    .line 211
    .line 212
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p0

    .line 216
    :cond_f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 217
    .line 218
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw p0
.end method

.method public final j(LN4/m$a;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-static {}, LN4/m;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LN4/m;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, LN4/m$b;

    .line 20
    .line 21
    iget-object v2, v2, LN4/m$b;->b:LN4/m$a;

    .line 22
    .line 23
    if-ne v2, p1, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, -0x1

    .line 30
    :goto_1
    if-ltz v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, LN4/a;->n()V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void

    .line 43
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    const-string p1, "callback must not be null"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0
.end method
