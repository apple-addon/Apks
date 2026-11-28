.class public final Lׅ/fb0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/m41;
.implements Lׅ/n0;
.implements Lׅ/r20;
.implements Lׅ/np;
.implements Lׅ/zl;
.implements Lׅ/z22;
.implements Lׅ/wv2;


# static fields
.field public static final A:Lׅ/fb0;

.field public static final B:Lׅ/fb0;

.field public static final H:Lׅ/fb0;

.field public static final K:Lׅ/fb0;

.field public static final X:Lׅ/fb0;

.field public static final x:Lׅ/fb0;

.field public static final y:Lׅ/fb0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/fb0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/fb0;->B:Lׅ/fb0;

    .line 7
    .line 8
    new-instance v0, Lׅ/fb0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/fb0;->A:Lׅ/fb0;

    .line 14
    .line 15
    new-instance v0, Lׅ/fb0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/fb0;->X:Lׅ/fb0;

    .line 21
    .line 22
    new-instance v0, Lׅ/fb0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/fb0;->x:Lׅ/fb0;

    .line 28
    .line 29
    new-instance v0, Lׅ/fb0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/fb0;->y:Lׅ/fb0;

    .line 35
    .line 36
    new-instance v0, Lׅ/fb0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/fb0;->K:Lׅ/fb0;

    .line 42
    .line 43
    new-instance v0, Lׅ/fb0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/fb0;->H:Lׅ/fb0;

    .line 49
    .line 50
    return-void
.end method

.method public static x()I
    .locals 4

    .line 1
    sget-object v0, Lׅ/p20;->H0:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    sget v1, Lׅ/p31;->P:I

    .line 11
    .line 12
    const/16 v2, 0xa

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    sget-boolean v1, Lׅ/p31;->Х:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    sget v1, Lׅ/p31;->р:I

    .line 21
    .line 22
    const v2, 0x60005c79

    .line 23
    .line 24
    .line 25
    if-ge v1, v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return v0

    .line 29
    :cond_1
    sget-boolean v0, Lׅ/p31;->А:Z

    .line 30
    .line 31
    const/16 v2, 0x1a

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    .line 37
    if-ne v0, v2, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    sget-boolean v0, Lׅ/p31;->х:Z

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    if-lt v0, v2, :cond_4

    .line 47
    .line 48
    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 49
    .line 50
    const/16 v3, 0x17

    .line 51
    .line 52
    if-gt v0, v3, :cond_5

    .line 53
    .line 54
    :cond_4
    const/4 v0, 0x3

    .line 55
    return v0

    .line 56
    :cond_5
    sget-boolean v3, Lׅ/p31;->Х:Z

    .line 57
    .line 58
    if-eqz v3, :cond_6

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_6
    if-lt v0, v2, :cond_7

    .line 62
    .line 63
    :goto_0
    const/4 v0, 0x1

    .line 64
    return v0

    .line 65
    :cond_7
    :goto_1
    return v1
.end method

.method public static y(Landroid/content/Context;Landroid/app/NotificationManager;)V
    .locals 1

    .line 1
    const-string v0, "main-1"

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0, p1}, Lׅ/qf0;->B(Landroid/content/Context;Landroid/app/NotificationManager;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    monitor-exit v0

    .line 11
    throw p0
.end method

.method public static final Х(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;ILandroid/app/Notification;)V
    .locals 3

    .line 1
    sget-object v0, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    :try_start_0
    sget-object v0, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    :try_start_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v2, 0x22

    .line 9
    .line 10
    if-lt v1, v2, :cond_2

    .line 11
    .line 12
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 13
    .line 14
    invoke-virtual {v1}, Lׅ/s01;->X()Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v1, v1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    iget-object v1, v1, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    iget-object v1, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    goto :goto_3

    .line 39
    :cond_0
    const/4 v1, 0x0

    .line 40
    :goto_0
    const-string v2, "com.maxmpz.audioplayer/output.usbx"

    .line 41
    .line 42
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    const/16 v1, 0x12

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const/4 v1, 0x2

    .line 52
    :goto_1
    iget-object p0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 53
    .line 54
    invoke-static {p0, p1, p2, v1}, Lׅ/t8;->р(Lcom/maxmpz/audioplayer/player/PlayerService;ILandroid/app/Notification;I)V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    iget-object p0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 59
    .line 60
    invoke-virtual {p0, p1, p2}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    .line 63
    :goto_2
    :try_start_2
    monitor-exit v0

    .line 64
    return-void

    .line 65
    :goto_3
    monitor-exit v0

    .line 66
    throw p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 67
    :catch_0
    move-exception p0

    .line 68
    const-string p1, "NotificationHelperBase"

    .line 69
    .line 70
    const-string p2, ""

    .line 71
    .line 72
    invoke-static {p1, p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public static у(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 8
    .line 9
    const-string v1, "notification"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "null cannot be cast to non-null type android.app.NotificationManager"

    .line 16
    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v1, Landroid/app/NotificationManager;

    .line 21
    .line 22
    sget-object v2, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lׅ/fb0;->y(Landroid/content/Context;Landroid/app/NotificationManager;)V

    .line 25
    .line 26
    .line 27
    const-class v1, Lׅ/gx0;

    .line 28
    .line 29
    monitor-enter v1

    .line 30
    :try_start_0
    sget-object v2, Lׅ/gx0;->i:Landroid/app/Notification;

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    new-instance v2, Landroid/app/Notification$Builder;

    .line 36
    .line 37
    invoke-static {v0}, Lׅ/fx0;->В(Landroid/content/Context;)Landroid/app/Notification$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, v3}, Landroid/app/Notification$Builder;->setLocalOnly(Z)Landroid/app/Notification$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v2, -0x1

    .line 46
    invoke-virtual {v0, v2}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const v2, 0x7f020166

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v2}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    sput-object v2, Lׅ/gx0;->i:Landroid/app/Notification;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p0

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    :goto_0
    monitor-exit v1

    .line 67
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 v0, 0x2

    .line 71
    invoke-static {p0, v0, v2}, Lׅ/fb0;->Х(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;ILandroid/app/Notification;)V

    .line 72
    .line 73
    .line 74
    :try_start_1
    sget-object v0, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 75
    .line 76
    monitor-enter v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 77
    :try_start_2
    iget-object p0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 78
    .line 79
    invoke-virtual {p0, v3}, Landroid/app/Service;->stopForeground(Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 80
    .line 81
    .line 82
    :try_start_3
    monitor-exit v0

    .line 83
    return-void

    .line 84
    :catchall_1
    move-exception p0

    .line 85
    monitor-exit v0

    .line 86
    throw p0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 87
    :catch_0
    move-exception p0

    .line 88
    const-string v0, "NotificationHelperBase"

    .line 89
    .line 90
    const-string v1, ""

    .line 91
    .line 92
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :goto_1
    monitor-exit v1

    .line 97
    throw p0

    .line 98
    :cond_1
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Class;)Lׅ/dw2;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "This should never be called."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public B()J
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public X(Ljava/lang/Class;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const-class v0, Lׅ/vq2;

    .line 2
    .line 3
    check-cast p1, Lׅ/vq2;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p1}, Lׅ/jv2;->y()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    new-array v2, v1, [B

    .line 13
    .line 14
    new-instance v3, Lׅ/cv2;

    .line 15
    .line 16
    invoke-direct {v3, v2, v1}, Lׅ/cv2;-><init>([BI)V

    .line 17
    .line 18
    .line 19
    sget-object v4, Lׅ/bw2;->А:Lׅ/bw2;

    .line 20
    .line 21
    invoke-virtual {v4, v0}, Lׅ/bw2;->В(Ljava/lang/Class;)Lׅ/ew2;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    iget-object v5, v3, Lׅ/cv2;->В:Lׅ/xz1;

    .line 26
    .line 27
    if-eqz v5, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v5, Lׅ/xz1;

    .line 31
    .line 32
    invoke-direct {v5, v3}, Lׅ/xz1;-><init>(Lׅ/cv2;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-interface {v4, p1, v5}, Lׅ/ew2;->x(Ljava/lang/Object;Lׅ/xz1;)V

    .line 36
    .line 37
    .line 38
    iget p1, v3, Lׅ/cv2;->A:I

    .line 39
    .line 40
    sub-int/2addr v1, p1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    return-object v2

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string v1, "Did not write as much data as expected."

    .line 47
    .line 48
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    :catch_0
    move-exception p1

    .line 53
    new-instance v1, Ljava/lang/RuntimeException;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v2, "Serializing "

    .line 60
    .line 61
    const-string v3, " to a byte array threw an IOException (should never happen)."

    .line 62
    .line 63
    invoke-static {v2, v0, v3}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-direct {v1, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    throw v1
.end method

.method public get()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lׅ/uk1;

    .line 2
    .line 3
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lׅ/uk1;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public А()V
    .locals 0

    .line 1
    return-void
.end method

.method public В()V
    .locals 0

    .line 1
    return-void
.end method

.method public х()I
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method
