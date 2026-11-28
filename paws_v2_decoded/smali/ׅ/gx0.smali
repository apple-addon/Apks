.class public abstract Lׅ/gx0;
.super Landroid/os/Handler;
.source "_"

# interfaces
.implements Lׅ/ex0;
.implements Lׅ/t;


# static fields
.field public static final e:Ljava/lang/Object;

.field public static final f:Z

.field public static final g:J

.field public static h:Z

.field public static i:Landroid/app/Notification;


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public C:Z

.field public final H:Ljava/lang/StringBuilder;

.field public final K:Landroid/app/NotificationManager;

.field public O:Landroid/graphics/RectF;

.field public final P:Lׅ/e;

.field public final X:I

.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public c:Landroid/app/Notification;

.field public final d:Ljava/lang/String;

.field public o:Landroid/graphics/Canvas;

.field public p:Landroid/graphics/Paint;

.field public final x:I

.field public y:I

.field public О:Landroid/graphics/RectF;

.field public final Р:Lׅ/j;

.field public С:J

.field public о:Landroid/graphics/Matrix;

.field public р:Z

.field public с:Landroid/app/PendingIntent;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 7
    .line 8
    sget-boolean v0, Lׅ/e71;->В:Z

    .line 9
    .line 10
    sput-boolean v0, Lׅ/gx0;->f:Z

    .line 11
    .line 12
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v1, 0x22

    .line 15
    .line 16
    if-lt v0, v1, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x96

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/16 v0, 0x4b

    .line 22
    .line 23
    :goto_0
    int-to-long v0, v0

    .line 24
    sput-wide v0, Lׅ/gx0;->g:J

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/i;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/gx0;->H:Ljava/lang/StringBuilder;

    .line 12
    .line 13
    iget-object p1, p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 14
    .line 15
    const-string p2, "notification"

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string v0, "null cannot be cast to non-null type android.app.NotificationManager"

    .line 22
    .line 23
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast p2, Landroid/app/NotificationManager;

    .line 27
    .line 28
    iput-object p2, p0, Lׅ/gx0;->K:Landroid/app/NotificationManager;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iput-object p2, p0, Lׅ/gx0;->A:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const p2, 0x7f080a51

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    iput-object p2, p0, Lׅ/gx0;->d:Ljava/lang/String;

    .line 48
    .line 49
    const p2, 0x7f080a53

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    iput-object p2, p0, Lׅ/gx0;->a:Ljava/lang/String;

    .line 57
    .line 58
    const p2, 0x7f080a52

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    iput-object p2, p0, Lׅ/gx0;->b:Ljava/lang/String;

    .line 66
    .line 67
    const p2, 0x1050006

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput p1, p0, Lׅ/gx0;->X:I

    .line 75
    .line 76
    mul-int/lit8 p1, p1, 0x2

    .line 77
    .line 78
    iput p1, p0, Lׅ/gx0;->x:I

    .line 79
    .line 80
    new-instance p1, Lׅ/j;

    .line 81
    .line 82
    invoke-direct {p1, p3}, Lׅ/j;-><init>(Lׅ/i;)V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, Lׅ/gx0;->Р:Lׅ/j;

    .line 86
    .line 87
    new-instance p1, Lׅ/e;

    .line 88
    .line 89
    const/4 p2, 0x4

    .line 90
    invoke-direct {p1, p0, p3, p0, p2}, Lׅ/e;-><init>(Lׅ/t;Lׅ/i;Landroid/os/Handler;I)V

    .line 91
    .line 92
    .line 93
    iput-object p1, p0, Lׅ/gx0;->P:Lׅ/e;

    .line 94
    .line 95
    return-void
.end method


# virtual methods
.method public final A(Lׅ/m22;ZZ)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, v0, p2, p3, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final B(Z)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x5

    .line 4
    invoke-virtual {p0, v2, p1, v0, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final C(Lׅ/m22;ZZ)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/gx0;->р:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lׅ/gx0;->р:Z

    .line 7
    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v2, 0x1a

    .line 11
    .line 12
    if-lt v0, v2, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/gx0;->K:Landroid/app/NotificationManager;

    .line 19
    .line 20
    invoke-static {v0, v2}, Lׅ/fb0;->y(Landroid/content/Context;Landroid/app/NotificationManager;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p0, p1, p2, v0}, Lׅ/gx0;->К(Lׅ/m22;ZZ)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p2}, Lׅ/gx0;->р(Z)V

    .line 28
    .line 29
    .line 30
    if-eqz p3, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lׅ/gx0;->o(Lׅ/m22;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lׅ/gx0;->H(Lׅ/m22;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-virtual {p0}, Lׅ/gx0;->x()Landroid/app/Notification;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lׅ/gx0;->c:Landroid/app/Notification;

    .line 43
    .line 44
    iget-object p2, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 45
    .line 46
    const-string p3, "android.mediaSession"

    .line 47
    .line 48
    iget-object v0, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 49
    .line 50
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 51
    .line 52
    iget-object v0, v0, Lׅ/m01;->Н:Landroid/media/session/MediaSession$Token;

    .line 53
    .line 54
    invoke-virtual {p2, p3, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 55
    .line 56
    .line 57
    :try_start_0
    sget-object p2, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 58
    .line 59
    monitor-enter p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    :try_start_1
    iget-object p3, p0, Lׅ/gx0;->K:Landroid/app/NotificationManager;

    .line 61
    .line 62
    invoke-virtual {p3, v1, p1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 63
    .line 64
    .line 65
    :try_start_2
    monitor-exit p2

    .line 66
    return-void

    .line 67
    :catchall_0
    move-exception p1

    .line 68
    goto :goto_0

    .line 69
    :catchall_1
    move-exception p1

    .line 70
    monitor-exit p2

    .line 71
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    :goto_0
    const-string p2, "NotificationHelperBase"

    .line 73
    .line 74
    const-string p3, ""

    .line 75
    .line 76
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public abstract H(Lׅ/m22;)V
.end method

.method public K(Lׅ/m22;ZZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    :try_start_0
    sget-object v1, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    :try_start_1
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {v0, v2}, Landroid/app/Service;->stopForeground(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 12
    .line 13
    .line 14
    :try_start_2
    monitor-exit v1

    .line 15
    goto :goto_1

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_0

    .line 18
    :catchall_1
    move-exception v0

    .line 19
    monitor-exit v1

    .line 20
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 21
    :goto_0
    const-string v1, "NotificationHelperBase"

    .line 22
    .line 23
    const-string v2, ""

    .line 24
    .line 25
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 26
    .line 27
    .line 28
    :cond_0
    :goto_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 29
    .line 30
    const/16 v1, 0x1a

    .line 31
    .line 32
    if-lt v0, v1, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 37
    .line 38
    iget-object v1, p0, Lׅ/gx0;->K:Landroid/app/NotificationManager;

    .line 39
    .line 40
    invoke-static {v0, v1}, Lׅ/fb0;->y(Landroid/content/Context;Landroid/app/NotificationManager;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    if-eqz p3, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0, p1, p2}, Lׅ/gx0;->p(Lׅ/m22;Z)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/4 p3, 0x0

    .line 50
    invoke-virtual {p0, p1, p2, p3}, Lׅ/gx0;->C(Lׅ/m22;ZZ)V

    .line 51
    .line 52
    .line 53
    :goto_2
    return-void
.end method

.method public O()V
    .locals 0

    .line 1
    return-void
.end method

.method public final P(Lׅ/m22;Lׅ/ah;Z)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/gx0;->р:Z

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    iput-boolean v2, p0, Lׅ/gx0;->р:Z

    .line 9
    .line 10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v3, 0x1a

    .line 13
    .line 14
    if-lt v1, v3, :cond_0

    .line 15
    .line 16
    iget-object v1, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 17
    .line 18
    iget-object v3, p0, Lׅ/gx0;->K:Landroid/app/NotificationManager;

    .line 19
    .line 20
    invoke-static {v1, v3}, Lׅ/fb0;->y(Landroid/content/Context;Landroid/app/NotificationManager;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x0

    .line 28
    if-eq v0, v2, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    :goto_0
    invoke-virtual {p0, p1, v0, v2}, Lׅ/gx0;->К(Lׅ/m22;ZZ)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lׅ/gx0;->o(Lׅ/m22;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p2, p3}, Lׅ/gx0;->о(Lׅ/ah;Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/gx0;->x()Landroid/app/Notification;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lׅ/gx0;->c:Landroid/app/Notification;

    .line 47
    .line 48
    iget-object p2, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 49
    .line 50
    const-string p3, "android.mediaSession"

    .line 51
    .line 52
    iget-object v0, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 53
    .line 54
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 55
    .line 56
    iget-object v0, v0, Lׅ/m01;->Н:Landroid/media/session/MediaSession$Token;

    .line 57
    .line 58
    invoke-virtual {p2, p3, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 59
    .line 60
    .line 61
    :try_start_0
    sget-object p2, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 62
    .line 63
    monitor-enter p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    :try_start_1
    iget-object p3, p0, Lׅ/gx0;->K:Landroid/app/NotificationManager;

    .line 65
    .line 66
    invoke-virtual {p3, v2, p1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 67
    .line 68
    .line 69
    :try_start_2
    monitor-exit p2

    .line 70
    return v1

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    goto :goto_1

    .line 73
    :catchall_1
    move-exception p1

    .line 74
    monitor-exit p2

    .line 75
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 76
    :goto_1
    const-string p2, "NotificationHelperBase"

    .line 77
    .line 78
    const-string p3, ""

    .line 79
    .line 80
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 81
    .line 82
    .line 83
    return v1
.end method

.method public final X(ZJIILׅ/ah;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    iput-boolean p2, p0, Lׅ/gx0;->C:Z

    .line 3
    .line 4
    iget-object p3, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    iget-object p3, p3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 7
    .line 8
    iget-object p3, p3, Lׅ/o11;->К:Lׅ/m22;

    .line 9
    .line 10
    if-eqz p3, :cond_3

    .line 11
    .line 12
    iget p4, p3, Lׅ/m22;->l:I

    .line 13
    .line 14
    if-eq p4, p5, :cond_0

    .line 15
    .line 16
    goto :goto_4

    .line 17
    :cond_0
    invoke-virtual {p6}, Lׅ/ah;->Х()Z

    .line 18
    .line 19
    .line 20
    move-result p4

    .line 21
    if-nez p4, :cond_1

    .line 22
    .line 23
    const/16 p4, 0x20

    .line 24
    .line 25
    invoke-virtual {p3, p2, p4}, Lׅ/m22;->o(II)I

    .line 26
    .line 27
    .line 28
    move-result p5

    .line 29
    and-int/2addr p4, p5

    .line 30
    if-eqz p4, :cond_1

    .line 31
    .line 32
    const/4 p4, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p4, 0x0

    .line 35
    :goto_0
    if-eqz p1, :cond_2

    .line 36
    .line 37
    :try_start_0
    invoke-virtual {p0, p6, p4}, Lׅ/gx0;->о(Lׅ/ah;Z)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_3

    .line 43
    :catch_0
    move-exception p1

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    invoke-virtual {p0, p3, p6, p4}, Lׅ/gx0;->P(Lׅ/m22;Lׅ/ah;Z)Z
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    :goto_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 49
    .line 50
    .line 51
    move-result-wide p3

    .line 52
    iput-wide p3, p0, Lׅ/gx0;->С:J

    .line 53
    .line 54
    return p2

    .line 55
    :goto_2
    :try_start_1
    const-string p3, "NotificationHelperBase"

    .line 56
    .line 57
    const-string p4, ""

    .line 58
    .line 59
    invoke-static {p3, p4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :goto_3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 64
    .line 65
    .line 66
    move-result-wide p2

    .line 67
    iput-wide p2, p0, Lׅ/gx0;->С:J

    .line 68
    .line 69
    throw p1

    .line 70
    :cond_3
    :goto_4
    return p2
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 4

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_3

    .line 9
    :pswitch_0
    :try_start_0
    sget-object p1, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    :try_start_1
    iget-object v0, p0, Lׅ/gx0;->K:Landroid/app/NotificationManager;

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Landroid/app/NotificationManager;->cancel(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    .line 16
    .line 17
    :try_start_2
    monitor-exit p1

    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    monitor-exit p1

    .line 23
    throw v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 24
    :goto_0
    const-string v0, "NotificationHelperBase"

    .line 25
    .line 26
    const-string v1, ""

    .line 27
    .line 28
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_1
    invoke-virtual {p0}, Lׅ/gx0;->O()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_2
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 37
    .line 38
    if-ne p1, v2, :cond_0

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    :cond_0
    invoke-virtual {p0, v1}, Lׅ/gx0;->О(Z)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_3
    iget-object v0, p0, Lׅ/gx0;->P:Lׅ/e;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lׅ/e;->В(Landroid/os/Message;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_4
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 52
    .line 53
    if-eqz v0, :cond_5

    .line 54
    .line 55
    check-cast v0, Lׅ/m22;

    .line 56
    .line 57
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 58
    .line 59
    if-ne v3, v2, :cond_1

    .line 60
    .line 61
    const/4 v3, 0x1

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    const/4 v3, 0x0

    .line 64
    :goto_1
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 65
    .line 66
    if-ne p1, v2, :cond_2

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    :cond_2
    invoke-virtual {p0, v0, v3, v1}, Lׅ/gx0;->K(Lׅ/m22;ZZ)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :pswitch_5
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 74
    .line 75
    instance-of v3, v0, Lׅ/m22;

    .line 76
    .line 77
    if-eqz v3, :cond_5

    .line 78
    .line 79
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 80
    .line 81
    and-int/lit8 v3, p1, 0x4

    .line 82
    .line 83
    if-eqz v3, :cond_3

    .line 84
    .line 85
    const/4 v3, 0x1

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    const/4 v3, 0x0

    .line 88
    :goto_2
    and-int/2addr p1, v2

    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    const/4 v1, 0x1

    .line 92
    :cond_4
    check-cast v0, Lׅ/m22;

    .line 93
    .line 94
    invoke-virtual {p0, v0, v3, v1}, Lׅ/gx0;->C(Lׅ/m22;ZZ)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :pswitch_6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 99
    .line 100
    if-eqz p1, :cond_5

    .line 101
    .line 102
    check-cast p1, Lׅ/m22;

    .line 103
    .line 104
    invoke-virtual {p0, p1, v1}, Lׅ/gx0;->p(Lׅ/m22;Z)V

    .line 105
    .line 106
    .line 107
    :cond_5
    :goto_3
    return-void

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public abstract o(Lׅ/m22;)V
.end method

.method public final p(Lׅ/m22;Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/gx0;->р:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iput-boolean v1, p0, Lׅ/gx0;->р:Z

    .line 9
    .line 10
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v3, 0x1a

    .line 13
    .line 14
    if-lt v0, v3, :cond_0

    .line 15
    .line 16
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 17
    .line 18
    iget-object v3, p0, Lׅ/gx0;->K:Landroid/app/NotificationManager;

    .line 19
    .line 20
    invoke-static {v0, v3}, Lׅ/fb0;->y(Landroid/content/Context;Landroid/app/NotificationManager;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p0, p1, p2, v0}, Lׅ/gx0;->К(Lׅ/m22;ZZ)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p2}, Lׅ/gx0;->р(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lׅ/gx0;->o(Lׅ/m22;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/gx0;->x()Landroid/app/Notification;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lׅ/gx0;->c:Landroid/app/Notification;

    .line 38
    .line 39
    iget-object p2, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 40
    .line 41
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 42
    .line 43
    iget-object v0, v0, Lׅ/m01;->Н:Landroid/media/session/MediaSession$Token;

    .line 44
    .line 45
    const-string v3, "android.mediaSession"

    .line 46
    .line 47
    invoke-virtual {p2, v3, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v2, v1, p1}, Lׅ/fb0;->Х(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;ILandroid/app/Notification;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public abstract x()Landroid/app/Notification;
.end method

.method public final y()Landroid/app/PendingIntent;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/gx0;->с:Landroid/app/PendingIntent;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    iget-object v1, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 8
    .line 9
    new-instance v2, Landroid/content/Intent;

    .line 10
    .line 11
    const-string v3, "com.maxmpz.audioplayer.ACTION_NOTIFICATION_DELETED"

    .line 12
    .line 13
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v3, Landroid/content/ComponentName;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v4, "com.maxmpz.audioplayer.player.PowerampAPIReceiver"

    .line 25
    .line 26
    invoke-direct {v3, v0, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v2, "application/x.action+notification_deleted"

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v2, "fromNotification"

    .line 40
    .line 41
    const/4 v3, 0x1

    .line 42
    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v2, "src"

    .line 47
    .line 48
    const-string v3, "NotificationHelperBase"

    .line 49
    .line 50
    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 55
    .line 56
    const/16 v3, 0x1f

    .line 57
    .line 58
    const/4 v4, 0x0

    .line 59
    if-lt v2, v3, :cond_0

    .line 60
    .line 61
    const/high16 v2, 0x2000000

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const/4 v2, 0x0

    .line 65
    :goto_0
    invoke-static {v1, v4, v0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, Lׅ/gx0;->с:Landroid/app/PendingIntent;

    .line 70
    .line 71
    :cond_1
    return-object v0
.end method

.method public final А(Lׅ/m22;ZZ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    const/4 p2, 0x4

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p2, 0x0

    .line 7
    :goto_0
    or-int/lit8 p2, p2, 0x1

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-virtual {p0, v1, p2, v0, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    sget-wide p2, Lׅ/gx0;->g:J

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    const-wide/16 p2, 0x0

    .line 20
    .line 21
    :goto_1
    invoke-virtual {p0, p1, p2, p3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-wide/16 v1, 0x64

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public abstract К(Lׅ/m22;ZZ)V
.end method

.method public final Н(Lׅ/m22;Z)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/gx0;->Р:Lׅ/j;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/j;->B:Lׅ/i;

    .line 4
    .line 5
    iget v0, v0, Lׅ/i;->О:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    const/16 p2, 0x120

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p2, 0x0

    .line 14
    :goto_0
    or-int/lit8 p2, p2, 0x48

    .line 15
    .line 16
    iget v2, p0, Lׅ/gx0;->x:I

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    if-le v2, v0, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    :cond_1
    or-int v5, p2, v1

    .line 23
    .line 24
    iput-boolean v3, p0, Lׅ/gx0;->C:Z

    .line 25
    .line 26
    invoke-virtual {p1}, Lׅ/m22;->p()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v8, 0x2

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const/4 v8, 0x1

    .line 36
    :goto_1
    iget-wide v6, p1, Lׅ/m22;->В:J

    .line 37
    .line 38
    iget v9, p1, Lׅ/m22;->l:I

    .line 39
    .line 40
    iget-object v10, p0, Lׅ/gx0;->P:Lׅ/e;

    .line 41
    .line 42
    iget-object v4, p0, Lׅ/gx0;->Р:Lׅ/j;

    .line 43
    .line 44
    invoke-virtual/range {v4 .. v10}, Lׅ/j;->B(IJIILׅ/t;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final О(Z)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v2, 0x18

    .line 7
    .line 8
    if-lt v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 11
    .line 12
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 13
    .line 14
    invoke-static {v1, p1}, Lׅ/kg;->p(Lcom/maxmpz/audioplayer/player/PlayerService;Z)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget-object v1, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 21
    .line 22
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-virtual {v1, v2}, Landroid/app/Service;->stopForeground(Z)V

    .line 26
    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lׅ/gx0;->у()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    :try_start_2
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :goto_1
    monitor-exit v0

    .line 38
    throw p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 39
    :goto_2
    const-string v0, "NotificationHelperBase"

    .line 40
    .line 41
    const-string v1, ""

    .line 42
    .line 43
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final Р(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;
    .locals 13

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    int-to-float v0, v0

    .line 10
    int-to-float v1, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    :try_start_0
    iget-object v3, p0, Lׅ/gx0;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 13
    .line 14
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    .line 25
    .line 26
    const/high16 v4, 0x41400000    # 12.0f

    .line 27
    .line 28
    mul-float v3, v3, v4

    .line 29
    .line 30
    iget-object v4, p0, Lׅ/gx0;->p:Landroid/graphics/Paint;

    .line 31
    .line 32
    iget-object v5, p0, Lׅ/gx0;->o:Landroid/graphics/Canvas;

    .line 33
    .line 34
    iget-object v6, p0, Lׅ/gx0;->О:Landroid/graphics/RectF;

    .line 35
    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    if-eqz v5, :cond_0

    .line 39
    .line 40
    if-nez v6, :cond_1

    .line 41
    .line 42
    :cond_0
    new-instance v4, Landroid/graphics/Paint;

    .line 43
    .line 44
    const/4 v5, 0x3

    .line 45
    invoke-direct {v4, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 46
    .line 47
    .line 48
    iput-object v4, p0, Lׅ/gx0;->p:Landroid/graphics/Paint;

    .line 49
    .line 50
    sget-object v5, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 51
    .line 52
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 53
    .line 54
    .line 55
    new-instance v6, Landroid/graphics/RectF;

    .line 56
    .line 57
    invoke-direct {v6}, Landroid/graphics/RectF;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object v6, p0, Lׅ/gx0;->О:Landroid/graphics/RectF;

    .line 61
    .line 62
    new-instance v5, Landroid/graphics/RectF;

    .line 63
    .line 64
    invoke-direct {v5}, Landroid/graphics/RectF;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v5, p0, Lׅ/gx0;->O:Landroid/graphics/RectF;

    .line 68
    .line 69
    new-instance v5, Landroid/graphics/Matrix;

    .line 70
    .line 71
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object v5, p0, Lׅ/gx0;->о:Landroid/graphics/Matrix;

    .line 75
    .line 76
    new-instance v5, Landroid/graphics/Canvas;

    .line 77
    .line 78
    invoke-direct {v5}, Landroid/graphics/Canvas;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object v5, p0, Lׅ/gx0;->o:Landroid/graphics/Canvas;

    .line 82
    .line 83
    :cond_1
    iget-object v7, p0, Lׅ/gx0;->O:Landroid/graphics/RectF;

    .line 84
    .line 85
    if-eqz v7, :cond_2

    .line 86
    .line 87
    const/4 v8, 0x0

    .line 88
    invoke-virtual {v7, v8, v8, v0, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :catch_0
    move-exception v0

    .line 93
    move-object p1, v0

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    :goto_0
    iget-object v7, p0, Lׅ/gx0;->O:Landroid/graphics/RectF;

    .line 96
    .line 97
    iget-object v8, p0, Lׅ/gx0;->о:Landroid/graphics/Matrix;

    .line 98
    .line 99
    int-to-float v9, p2

    .line 100
    sget-object v0, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 103
    .line 104
    .line 105
    move-result v11

    .line 106
    const/4 v12, 0x0

    .line 107
    move v10, v9

    .line 108
    invoke-static/range {v6 .. v12}, Lcom/maxmpz/widget/player/list/AAImageView;->H(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix;FFIZ)V

    .line 109
    .line 110
    .line 111
    new-instance v0, Landroid/graphics/BitmapShader;

    .line 112
    .line 113
    sget-object v1, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 114
    .line 115
    invoke-direct {v0, p1, v1, v1}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, Lׅ/gx0;->о:Landroid/graphics/Matrix;

    .line 119
    .line 120
    invoke-virtual {v0, p1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 124
    .line 125
    .line 126
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 127
    .line 128
    invoke-static {p2, p2, p1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {v5, p1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v5, v6, v3, v3, v4}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v5, v2}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 139
    .line 140
    .line 141
    if-eqz p1, :cond_4

    .line 142
    .line 143
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 144
    .line 145
    .line 146
    move-result p2

    .line 147
    const/16 v0, 0x10

    .line 148
    .line 149
    if-lt p2, v0, :cond_3

    .line 150
    .line 151
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 152
    .line 153
    .line 154
    move-result p2
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 155
    if-ge p2, v0, :cond_4

    .line 156
    .line 157
    :cond_3
    return-object v2

    .line 158
    :cond_4
    return-object p1

    .line 159
    :goto_1
    const-string p2, "NotificationHelperBase"

    .line 160
    .line 161
    const-string v0, ""

    .line 162
    .line 163
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 164
    .line 165
    .line 166
    return-object v2
.end method

.method public final Х()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x7

    .line 4
    invoke-virtual {p0, v2, v0, v0, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public abstract о(Lׅ/ah;Z)V
.end method

.method public abstract р(Z)V
.end method

.method public final у()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/gx0;->c:Landroid/app/Notification;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lׅ/gx0;->р:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    :try_start_0
    sget-object v0, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    :try_start_1
    iget-object v1, p0, Lׅ/gx0;->K:Landroid/app/NotificationManager;

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/gx0;->c:Landroid/app/Notification;

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-virtual {v1, v3, v2}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    .line 20
    .line 21
    :try_start_2
    monitor-exit v0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_0

    .line 25
    :catchall_1
    move-exception v1

    .line 26
    monitor-exit v0

    .line 27
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    :goto_0
    const-string v1, "NotificationHelperBase"

    .line 29
    .line 30
    const-string v2, ""

    .line 31
    .line 32
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_1
    return-void
.end method

.method public final х(Lׅ/m22;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-boolean v0, p0, Lׅ/gx0;->р:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-wide v0, Lׅ/gx0;->g:J

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method
