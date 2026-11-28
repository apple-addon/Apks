.class public final Lׅ/c01;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static volatile H:Z


# instance fields
.field public final A:Lׅ/m01;

.field public final B:Ljava/lang/Object;

.field public K:I

.field public X:Lׅ/i;

.field public x:Lׅ/ex0;

.field public y:Landroid/os/PowerManager$WakeLock;

.field public final А:Lׅ/o11;

.field public final В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public К:Z

.field public volatile Н:Z

.field public Х:Landroid/os/Looper;

.field public у:Landroid/os/PowerManager$WakeLock;

.field public final х:Lcom/maxmpz/widget/StateBus;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;Lׅ/o11;Lׅ/m01;Lcom/maxmpz/widget/StateBus;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/c01;->B:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/c01;->А:Lׅ/o11;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/c01;->A:Lׅ/m01;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/c01;->х:Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    sget-object p1, Lׅ/dx0;->В:Lׅ/eb0;

    .line 15
    .line 16
    iput-object p1, p0, Lׅ/c01;->x:Lׅ/ex0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/c01;->K:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    sget-object v0, Lׅ/p20;->N:Lׅ/mt1;

    .line 9
    .line 10
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_1
    :goto_0
    return v1
.end method

.method public final B(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/c01;->Н:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/c01;->A()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/c01;->х()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Lׅ/c01;->x:Lׅ/ex0;

    .line 20
    .line 21
    xor-int/lit8 v2, v0, 0x1

    .line 22
    .line 23
    invoke-interface {p1, v2}, Lׅ/ex0;->B(Z)V

    .line 24
    .line 25
    .line 26
    iput-boolean v1, p0, Lׅ/c01;->Н:Z

    .line 27
    .line 28
    sput-boolean v0, Lׅ/c01;->H:Z

    .line 29
    .line 30
    iget-object p1, p0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->х()V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object p1, p0, Lׅ/c01;->A:Lׅ/m01;

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-virtual {p1, v0, v2, v1, v1}, Lׅ/m01;->Х(ILׅ/m22;ZZ)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object p1, p0, Lׅ/c01;->y:Landroid/os/PowerManager$WakeLock;

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    :try_start_0
    invoke-virtual {p1}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    const-string v0, "PSForegroundHelper"

    .line 58
    .line 59
    const-string v1, ""

    .line 60
    .line 61
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void
.end method

.method public final X()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/c01;->y:Landroid/os/PowerManager$WakeLock;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    :try_start_0
    iget-boolean v1, p0, Lׅ/c01;->К:Z

    .line 7
    .line 8
    if-nez v1, :cond_2

    .line 9
    .line 10
    sget-object v1, Lׅ/p20;->c1:Lׅ/mt1;

    .line 11
    .line 12
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_3

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    :goto_0
    iget-boolean v1, p0, Lׅ/c01;->Н:Z

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->acquire()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    :cond_3
    :goto_1
    return-void

    .line 43
    :goto_2
    const-string v1, "PSForegroundHelper"

    .line 44
    .line 45
    const-string v2, ""

    .line 46
    .line 47
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final А(ILׅ/m22;)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/c01;->х:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    const v2, 0x7f0d022c

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    and-int/lit8 p1, p1, -0x8

    .line 18
    .line 19
    or-int/2addr p1, v1

    .line 20
    :cond_1
    :goto_0
    iget v0, p0, Lׅ/c01;->K:I

    .line 21
    .line 22
    if-le p1, v0, :cond_2

    .line 23
    .line 24
    iput p1, p0, Lׅ/c01;->K:I

    .line 25
    .line 26
    :cond_2
    invoke-virtual {p0}, Lׅ/c01;->A()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_3

    .line 31
    .line 32
    if-eqz p2, :cond_3

    .line 33
    .line 34
    iget-object p1, p0, Lׅ/c01;->x:Lׅ/ex0;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-interface {p1, p2, v1, v0}, Lׅ/ex0;->А(Lׅ/m22;ZZ)V

    .line 38
    .line 39
    .line 40
    :cond_3
    iget-object p1, p0, Lׅ/c01;->y:Landroid/os/PowerManager$WakeLock;

    .line 41
    .line 42
    if-eqz p1, :cond_4

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-ne p1, v1, :cond_4

    .line 49
    .line 50
    :try_start_0
    iget-object p1, p0, Lׅ/c01;->y:Landroid/os/PowerManager$WakeLock;

    .line 51
    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    const-string p2, "PSForegroundHelper"

    .line 60
    .line 61
    const-string v0, ""

    .line 62
    .line 63
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 64
    .line 65
    .line 66
    :cond_4
    return-void
.end method

.method public final В()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/c01;->X:Lׅ/i;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/c01;->Х:Landroid/os/Looper;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/c01;->B:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    sget-object v1, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/c01;->Х:Landroid/os/Looper;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_6

    .line 19
    .line 20
    iget-object v3, p0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 21
    .line 22
    iget-object v4, p0, Lׅ/c01;->X:Lׅ/i;

    .line 23
    .line 24
    if-eqz v4, :cond_5

    .line 25
    .line 26
    invoke-static {}, Lׅ/fb0;->x()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v5, 0x1

    .line 31
    if-eq v2, v5, :cond_4

    .line 32
    .line 33
    const/4 v5, 0x2

    .line 34
    if-eq v2, v5, :cond_2

    .line 35
    .line 36
    const/4 v5, 0x3

    .line 37
    if-eq v2, v5, :cond_1

    .line 38
    .line 39
    new-instance v2, Lׅ/hx0;

    .line 40
    .line 41
    invoke-direct {v2, v1, v3, v4}, Lׅ/hx0;-><init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/i;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance v2, Lׅ/hx0;

    .line 46
    .line 47
    invoke-direct {v2, v1, v3, v4}, Lׅ/hx0;-><init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/i;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 52
    .line 53
    const/16 v5, 0x18

    .line 54
    .line 55
    if-lt v2, v5, :cond_3

    .line 56
    .line 57
    new-instance v2, Lׅ/kx0;

    .line 58
    .line 59
    invoke-direct {v2, v1, v3, v4}, Lׅ/gx0;-><init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/i;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    new-instance v2, Lׅ/jx0;

    .line 64
    .line 65
    invoke-direct {v2, v1, v3, v4}, Lׅ/gx0;-><init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/i;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    new-instance v2, Lׅ/jx0;

    .line 70
    .line 71
    invoke-direct {v2, v1, v3, v4}, Lׅ/gx0;-><init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/i;)V

    .line 72
    .line 73
    .line 74
    :goto_0
    iput-object v2, p0, Lׅ/c01;->x:Lׅ/ex0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    monitor-exit v0

    .line 77
    return-void

    .line 78
    :catchall_0
    move-exception v1

    .line 79
    goto :goto_1

    .line 80
    :cond_5
    :try_start_1
    const-string v1, "aaProvider"

    .line 81
    .line 82
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v2

    .line 86
    :cond_6
    const-string v1, "externalApiLooper"

    .line 87
    .line 88
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    :goto_1
    monitor-exit v0

    .line 93
    throw v1

    .line 94
    :cond_7
    :goto_2
    return-void
.end method

.method public final Х()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    const-string v5, "stopAndUnloadService"

    .line 14
    .line 15
    const/4 v3, 0x2

    .line 16
    const/4 v4, 0x2

    .line 17
    const/4 v6, 0x1

    .line 18
    invoke-virtual/range {v2 .. v7}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С(IILjava/lang/String;ZZ)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget v0, p0, Lׅ/c01;->K:I

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    if-le v2, v0, :cond_1

    .line 26
    .line 27
    iput v2, p0, Lׅ/c01;->K:I

    .line 28
    .line 29
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 30
    sput-boolean v0, Lׅ/c01;->H:Z

    .line 31
    .line 32
    iget-boolean v2, p0, Lׅ/c01;->Н:Z

    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    iput-boolean v0, p0, Lׅ/c01;->Н:Z

    .line 37
    .line 38
    iget-object v0, p0, Lׅ/c01;->x:Lׅ/ex0;

    .line 39
    .line 40
    invoke-interface {v0, v1}, Lׅ/ex0;->B(Z)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    iget-object v0, p0, Lׅ/c01;->x:Lׅ/ex0;

    .line 45
    .line 46
    invoke-interface {v0}, Lׅ/ex0;->Х()V

    .line 47
    .line 48
    .line 49
    :goto_1
    iget-object v0, p0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->х()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final х()Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/c01;->K:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    sget-object v0, Lׅ/p20;->M:Lׅ/mt1;

    .line 7
    .line 8
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    sget-object v0, Lׅ/p20;->Q:Lׅ/mt1;

    .line 13
    .line 14
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    sget-boolean v0, Lׅ/c01;->H:Z

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/c01;->A()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0

    .line 31
    :cond_1
    :goto_0
    return v1
.end method
