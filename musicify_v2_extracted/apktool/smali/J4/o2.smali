.class public final LJ4/o2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/o2$b;,
        LJ4/o2$a;
    }
.end annotation


# instance fields
.field public H:Z

.field public final L:J

.field public final M:I

.field public final a:LJ4/k3;

.field public final b:LJ4/n;

.field public final c:Landroid/app/NotificationManager;

.field public final d:Landroid/os/Handler;

.field public final e:LJ4/e2;

.field public final f:Landroid/content/Intent;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/util/HashMap;

.field public final j:LJ4/c2$a;

.field public k:I

.field public l:LJ4/c2;

.field public x:Z

.field public y:Z


# direct methods
.method public constructor <init>(LJ4/k3;LJ4/c2$a;LJ4/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/o2;->a:LJ4/k3;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/o2;->j:LJ4/c2$a;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/o2;->b:LJ4/n;

    .line 9
    .line 10
    const-string p2, "notification"

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroid/app/NotificationManager;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, LJ4/o2;->c:Landroid/app/NotificationManager;

    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    sget p3, LC3/d0;->a:I

    .line 28
    .line 29
    new-instance p3, Landroid/os/Handler;

    .line 30
    .line 31
    invoke-direct {p3, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 32
    .line 33
    .line 34
    iput-object p3, p0, LJ4/o2;->d:Landroid/os/Handler;

    .line 35
    .line 36
    new-instance p2, LJ4/e2;

    .line 37
    .line 38
    invoke-direct {p2, p0}, LJ4/e2;-><init>(LJ4/o2;)V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, LJ4/o2;->e:LJ4/e2;

    .line 42
    .line 43
    new-instance p2, Landroid/content/Intent;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-direct {p2, p1, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 50
    .line 51
    .line 52
    iput-object p2, p0, LJ4/o2;->f:Landroid/content/Intent;

    .line 53
    .line 54
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, LJ4/o2;->g:Ljava/lang/String;

    .line 63
    .line 64
    const-string p3, "androidx.media3.session.intent.uid"

    .line 65
    .line 66
    invoke-virtual {p2, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 67
    .line 68
    .line 69
    new-instance p1, Ljava/util/HashMap;

    .line 70
    .line 71
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, LJ4/o2;->h:Ljava/util/HashMap;

    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    iput-boolean p1, p0, LJ4/o2;->x:Z

    .line 78
    .line 79
    const/4 p1, 0x1

    .line 80
    iput-boolean p1, p0, LJ4/o2;->H:Z

    .line 81
    .line 82
    const-wide/32 p1, 0x927c0

    .line 83
    .line 84
    .line 85
    iput-wide p1, p0, LJ4/o2;->L:J

    .line 86
    .line 87
    const/4 p1, 0x3

    .line 88
    iput p1, p0, LJ4/o2;->M:I

    .line 89
    .line 90
    return-void
.end method


# virtual methods
.method public final a(LJ4/k3;)Landroid/util/Pair;
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/o2;->j:LJ4/c2$a;

    .line 2
    .line 3
    check-cast v0, LJ4/p;

    .line 4
    .line 5
    iget-object v1, v0, LJ4/p;->a:Landroid/content/Context;

    .line 6
    .line 7
    iget v0, v0, LJ4/p;->b:I

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget v1, LC3/d0;->a:I

    .line 14
    .line 15
    iget-object p0, p0, LJ4/o2;->c:Landroid/app/NotificationManager;

    .line 16
    .line 17
    const-string v1, "default_channel_id"

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const/4 v3, 0x2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v2, Landroid/app/NotificationChannel;

    .line 28
    .line 29
    invoke-direct {v2, v1, v0, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v2}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    new-instance p0, Lk2/m;

    .line 36
    .line 37
    invoke-direct {p0, p1, v1}, Lk2/m;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 41
    .line 42
    const/16 v0, 0x1f

    .line 43
    .line 44
    if-lt p1, v0, :cond_1

    .line 45
    .line 46
    iput v3, p0, Lk2/m;->u:I

    .line 47
    .line 48
    :cond_1
    const/16 p1, 0x8

    .line 49
    .line 50
    const/4 v0, 0x1

    .line 51
    invoke-virtual {p0, p1, v0}, Lk2/m;->d(IZ)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lk2/m;->w:Landroid/app/Notification;

    .line 55
    .line 56
    const v0, 0x7f0806e5

    .line 57
    .line 58
    .line 59
    iput v0, p1, Landroid/app/Notification;->icon:I

    .line 60
    .line 61
    const/4 p1, -0x1

    .line 62
    iput p1, p0, Lk2/m;->s:I

    .line 63
    .line 64
    const/4 p1, 0x0

    .line 65
    invoke-virtual {p0, v3, p1}, Lk2/m;->d(IZ)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lk2/m;->a()Landroid/app/Notification;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    new-instance p1, Landroid/util/Pair;

    .line 73
    .line 74
    const/16 v0, 0x51ca

    .line 75
    .line 76
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-direct {p1, v0, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-object p1
.end method

.method public final b()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LJ4/o2;->H:Z

    .line 3
    .line 4
    iget-object v1, p0, LJ4/o2;->d:Landroid/os/Handler;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-virtual {v1, v2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LJ4/o2;->a:LJ4/k3;

    .line 17
    .line 18
    invoke-virtual {p0}, LJ4/k3;->d()Ljava/util/ArrayList;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    move v2, v0

    .line 23
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-ge v2, v3, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, LJ4/q2;

    .line 34
    .line 35
    invoke-virtual {p0, v3, v0}, LJ4/k3;->g(LJ4/q2;Z)LZf/a$a;

    .line 36
    .line 37
    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public final c(LJ4/q2;)LJ4/B;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o2;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LJ4/o2$a;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, LJ4/o2$a;->a:LJ4/D;

    .line 12
    .line 13
    invoke-virtual {p0}, LZf/b;->isDone()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    :try_start_0
    invoke-static {p0}, LZf/m;->i1(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, LJ4/B;
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    return-object p0

    .line 27
    :catch_0
    move-exception p0

    .line 28
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 35
    return-object p0
.end method

.method public final d(Z)Z
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/o2;->a:LJ4/k3;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ4/k3;->d()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/4 v4, 0x1

    .line 14
    if-ge v2, v3, :cond_3

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, LJ4/q2;

    .line 21
    .line 22
    invoke-virtual {p0, v3}, LJ4/o2;->c(LJ4/q2;)LJ4/B;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    invoke-virtual {v3}, LJ4/B;->getPlayWhenReady()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-nez v5, :cond_0

    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    :cond_0
    invoke-virtual {v3}, LJ4/B;->getPlaybackState()I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    const/4 v6, 0x3

    .line 41
    if-eq v5, v6, :cond_1

    .line 42
    .line 43
    invoke-virtual {v3}, LJ4/B;->getPlaybackState()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    const/4 v5, 0x2

    .line 48
    if-ne v3, v5, :cond_2

    .line 49
    .line 50
    :cond_1
    move p1, v4

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    move p1, v1

    .line 56
    :goto_1
    iget-boolean v0, p0, LJ4/o2;->H:Z

    .line 57
    .line 58
    iget-wide v2, p0, LJ4/o2;->L:J

    .line 59
    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    const-wide/16 v5, 0x0

    .line 63
    .line 64
    cmp-long v0, v2, v5

    .line 65
    .line 66
    if-lez v0, :cond_4

    .line 67
    .line 68
    move v0, v4

    .line 69
    goto :goto_2

    .line 70
    :cond_4
    move v0, v1

    .line 71
    :goto_2
    iget-boolean v5, p0, LJ4/o2;->y:Z

    .line 72
    .line 73
    iget-object v6, p0, LJ4/o2;->d:Landroid/os/Handler;

    .line 74
    .line 75
    if-eqz v5, :cond_5

    .line 76
    .line 77
    if-nez p1, :cond_5

    .line 78
    .line 79
    if-eqz v0, :cond_5

    .line 80
    .line 81
    invoke-virtual {v6, v4, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 82
    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    if-eqz p1, :cond_6

    .line 86
    .line 87
    invoke-virtual {v6, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 88
    .line 89
    .line 90
    :cond_6
    :goto_3
    iput-boolean p1, p0, LJ4/o2;->y:Z

    .line 91
    .line 92
    invoke-virtual {v6, v4}, Landroid/os/Handler;->hasMessages(I)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-nez p1, :cond_8

    .line 97
    .line 98
    if-eqz p0, :cond_7

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_7
    return v1

    .line 102
    :cond_8
    :goto_4
    return v4
.end method

.method public final e(LJ4/q2;)Z
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, LJ4/o2;->c(LJ4/q2;)LJ4/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    invoke-virtual {v0}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Lz3/M;->p()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v2, p0, LJ4/o2;->h:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, LJ4/o2$a;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LJ4/B;->getPlaybackState()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v2, 0x1

    .line 35
    if-eq v0, v2, :cond_1

    .line 36
    .line 37
    iput-boolean v1, p1, LJ4/o2$a;->b:Z

    .line 38
    .line 39
    iput-boolean v2, p1, LJ4/o2$a;->c:Z

    .line 40
    .line 41
    return v2

    .line 42
    :cond_1
    iget p0, p0, LJ4/o2;->M:I

    .line 43
    .line 44
    if-eq p0, v2, :cond_3

    .line 45
    .line 46
    const/4 v0, 0x2

    .line 47
    if-eq p0, v0, :cond_4

    .line 48
    .line 49
    const/4 v0, 0x3

    .line 50
    if-ne p0, v0, :cond_2

    .line 51
    .line 52
    iget-boolean p0, p1, LJ4/o2$a;->b:Z

    .line 53
    .line 54
    if-nez p0, :cond_4

    .line 55
    .line 56
    iget-boolean p0, p1, LJ4/o2$a;->c:Z

    .line 57
    .line 58
    if-eqz p0, :cond_4

    .line 59
    .line 60
    return v2

    .line 61
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_3
    iget-boolean p0, p1, LJ4/o2$a;->b:Z

    .line 68
    .line 69
    xor-int/2addr p0, v2

    .line 70
    return p0

    .line 71
    :cond_4
    :goto_0
    return v1
.end method

.method public final f(LJ4/q2;LJ4/c2;Z)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    iget-object p1, p1, LJ4/q2;->a:LJ4/G2;

    .line 2
    .line 3
    invoke-virtual {p1}, LJ4/G2;->j()Landroid/media/session/MediaSession$Token;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p2, LJ4/c2;->a:Landroid/app/Notification;

    .line 8
    .line 9
    iget-object v1, v0, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 10
    .line 11
    const-string v2, "android.mediaSession"

    .line 12
    .line 13
    invoke-virtual {v1, v2, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, LJ4/o2;->l:LJ4/c2;

    .line 17
    .line 18
    const/4 p1, 0x2

    .line 19
    iget-object p2, p0, LJ4/o2;->a:LJ4/k3;

    .line 20
    .line 21
    const/16 v1, 0x3e9

    .line 22
    .line 23
    if-eqz p3, :cond_0

    .line 24
    .line 25
    iget-object p3, p0, LJ4/o2;->f:Landroid/content/Intent;

    .line 26
    .line 27
    invoke-virtual {p2, p3}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 28
    .line 29
    .line 30
    sget p3, LC3/d0;->a:I

    .line 31
    .line 32
    :try_start_0
    invoke-virtual {p2, v1, v0, p1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;I)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, LJ4/o2;->x:Z

    .line 37
    .line 38
    return-void

    .line 39
    :catch_0
    move-exception p0

    .line 40
    const-string p1, "The service must be declared with a foregroundServiceType that includes mediaPlayback"

    .line 41
    .line 42
    invoke-static {p1}, LC3/x;->d(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :cond_0
    iget-object p0, p0, LJ4/o2;->c:Landroid/app/NotificationManager;

    .line 47
    .line 48
    invoke-virtual {p0, v1, v0}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 49
    .line 50
    .line 51
    sget p0, LC3/d0;->a:I

    .line 52
    .line 53
    invoke-virtual {p2, p1}, Landroid/app/Service;->stopForeground(I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 4

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    if-ne p1, v1, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, LJ4/o2;->a:LJ4/k3;

    .line 8
    .line 9
    invoke-virtual {p0}, LJ4/k3;->d()Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    move v2, v0

    .line 14
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v2, v3, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, LJ4/q2;

    .line 25
    .line 26
    invoke-virtual {p0, v3, v0}, LJ4/k3;->g(LJ4/q2;Z)LZf/a$a;

    .line 27
    .line 28
    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return v1

    .line 33
    :cond_1
    return v0
.end method
