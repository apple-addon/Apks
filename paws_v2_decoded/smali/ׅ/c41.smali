.class public abstract Lׅ/c41;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Landroid/content/Context;

.field public B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public final А:Lׅ/u0;

.field public В:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/u0;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, v1, p0}, Lׅ/u0;-><init>(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/c41;->А:Lׅ/u0;

    .line 11
    .line 12
    iput-object p1, p0, Lׅ/c41;->A:Landroid/content/Context;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/c41;->A:Landroid/content/Context;

    .line 2
    .line 3
    iget v1, p0, Lׅ/c41;->В:I

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/c41;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    :try_start_0
    iget-object v1, p0, Lׅ/c41;->А:Lׅ/u0;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    const-string v1, "PlayerConnection"

    .line 19
    .line 20
    const-string v2, ""

    .line 21
    .line 22
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 23
    .line 24
    .line 25
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, Lׅ/c41;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput v0, p0, Lׅ/c41;->В:I

    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final finalize()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/c41;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Lׅ/c41;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    const-string v1, "PlayerConnection"

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public abstract А()V
.end method

.method public final В(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/c41;->A:Landroid/content/Context;

    .line 2
    .line 3
    iget v1, p0, Lׅ/c41;->В:I

    .line 4
    .line 5
    if-nez v1, :cond_2

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput v1, p0, Lׅ/c41;->В:I

    .line 9
    .line 10
    sget-object v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->J:Lׅ/ta0;

    .line 11
    .line 12
    monitor-enter v2

    .line 13
    :try_start_0
    sget-object v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->L:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    monitor-exit v2

    .line 16
    iput-object v3, p0, Lׅ/c41;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 17
    .line 18
    new-instance v2, Landroid/content/Intent;

    .line 19
    .line 20
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 21
    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    const-string p1, "start_for_ui_or_inner_apis"

    .line 26
    .line 27
    invoke-virtual {v2, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-static {v0}, Lׅ/s21;->b(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v2, p1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lׅ/c41;->А:Lׅ/u0;

    .line 38
    .line 39
    const/16 v4, 0x41

    .line 40
    .line 41
    invoke-virtual {v0, v2, p1, v4}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 42
    .line 43
    .line 44
    :try_start_1
    invoke-virtual {v0, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    const-string v0, "PlayerConnection"

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-nez p1, :cond_1

    .line 56
    .line 57
    const-string p1, ""

    .line 58
    .line 59
    :cond_1
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    :goto_0
    if-eqz v3, :cond_2

    .line 63
    .line 64
    iget p1, p0, Lׅ/c41;->В:I

    .line 65
    .line 66
    if-ne p1, v1, :cond_2

    .line 67
    .line 68
    const/4 p1, 0x2

    .line 69
    iput p1, p0, Lׅ/c41;->В:I

    .line 70
    .line 71
    invoke-virtual {p0}, Lׅ/c41;->А()V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catchall_1
    move-exception p1

    .line 76
    monitor-exit v2

    .line 77
    throw p1

    .line 78
    :cond_2
    :goto_1
    return-void
.end method
