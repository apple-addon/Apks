.class public final Lׅ/aw1;
.super Lׅ/of;
.source "_"


# instance fields
.field public H:Lׅ/od0;

.field public K:Z

.field public final P:Lׅ/q6;

.field public Р:Z


# direct methods
.method public constructor <init>(Lׅ/ju;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/of;-><init>(Lׅ/ju;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/q6;

    .line 5
    .line 6
    invoke-direct {v0, p1, p0}, Lׅ/q6;-><init>(Lׅ/ju;Lׅ/aw1;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/aw1;->P:Lׅ/q6;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final A(JZI)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/of;->B:Lׅ/ju;

    .line 2
    .line 3
    iget-object p2, p1, Lׅ/ju;->C:Lׅ/h11;

    .line 4
    .line 5
    iget-object p3, p1, Lׅ/ju;->А:Landroid/content/Context;

    .line 6
    .line 7
    const/16 p4, 0x78

    .line 8
    .line 9
    iput p4, p1, Lׅ/ju;->р:I

    .line 10
    .line 11
    iget-boolean p1, p0, Lׅ/aw1;->K:Z

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    new-instance p1, Landroid/content/IntentFilter;

    .line 16
    .line 17
    invoke-direct {p1}, Landroid/content/IntentFilter;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string p4, "com.sony.walkman.intent.action.MASTER_VOLUME_CHANGED"

    .line 21
    .line 22
    invoke-virtual {p1, p4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object p4, p0, Lׅ/aw1;->P:Lׅ/q6;

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    invoke-static {p3, p4, p1, p2, v0}, Lׅ/t8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    iput-boolean p1, p0, Lׅ/aw1;->K:Z

    .line 33
    .line 34
    new-instance p1, Lׅ/od0;

    .line 35
    .line 36
    invoke-virtual {p3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    invoke-direct {p1, p3, p2}, Lׅ/od0;-><init>(Landroid/content/Context;Lׅ/h11;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lׅ/aw1;->H:Lׅ/od0;

    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    iput-boolean p2, p0, Lׅ/aw1;->Р:Z

    .line 47
    .line 48
    new-instance p2, Lׅ/yb0;

    .line 49
    .line 50
    const/16 p3, 0xa

    .line 51
    .line 52
    invoke-direct {p2, p0, p3, p1}, Lׅ/yb0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lׅ/od0;->B(Lkotlin/jvm/functions/Function0;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    return-void
.end method

.method public final B()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final X()V
    .locals 3

    .line 1
    invoke-super {p0}, Lׅ/of;->X()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lׅ/aw1;->K:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/ju;->А:Landroid/content/Context;

    .line 11
    .line 12
    iget-object v1, p0, Lׅ/aw1;->P:Lׅ/q6;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    new-instance v0, Ljava/lang/Exception;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v1, "SonyDAPVolumeControllerHelper"

    .line 24
    .line 25
    const-string v2, ""

    .line 26
    .line 27
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v0, p0, Lׅ/aw1;->H:Lׅ/od0;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Lׅ/od0;->А()V

    .line 35
    .line 36
    .line 37
    :cond_0
    const/4 v0, 0x0

    .line 38
    iput-object v0, p0, Lׅ/aw1;->H:Lׅ/od0;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    iput-boolean v0, p0, Lׅ/aw1;->Р:Z

    .line 42
    .line 43
    iput-boolean v0, p0, Lׅ/aw1;->K:Z

    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public final x(II)V
    .locals 2

    .line 1
    :try_start_0
    iget-object p2, p0, Lׅ/aw1;->H:Lׅ/od0;

    .line 2
    .line 3
    iget-boolean v0, p0, Lׅ/aw1;->Р:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p2, Lׅ/od0;->A:Z

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p2, Lׅ/od0;->А:Landroid/os/IBinder;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p2, p1}, Lׅ/od0;->х(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    return-void

    .line 30
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 p2, 0x0

    .line 35
    const-string v0, "SonyDAPVolumeControllerHelper"

    .line 36
    .line 37
    invoke-static {v0, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final Х()I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lׅ/aw1;->H:Lׅ/od0;

    .line 3
    .line 4
    iget-boolean v2, p0, Lׅ/aw1;->Р:Z

    .line 5
    .line 6
    if-eqz v2, :cond_1

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-boolean v2, v1, Lׅ/od0;->A:Z

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    iget-object v2, v1, Lׅ/od0;->А:Landroid/os/IBinder;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    :goto_0
    if-ne v2, v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1}, Lׅ/od0;->A()I

    .line 25
    .line 26
    .line 27
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    return v0

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    return v0

    .line 32
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const/4 v2, 0x0

    .line 37
    const-string v3, "SonyDAPVolumeControllerHelper"

    .line 38
    .line 39
    invoke-static {v3, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 40
    .line 41
    .line 42
    return v0
.end method

.method public final у(I)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ju;->О:Lׅ/m31;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 6
    .line 7
    iget v1, v1, Lׅ/pz0;->B:I

    .line 8
    .line 9
    iget v2, v0, Lׅ/ju;->Р:I

    .line 10
    .line 11
    if-lez v2, :cond_0

    .line 12
    .line 13
    iget v3, v0, Lׅ/ju;->P:I

    .line 14
    .line 15
    if-ne v3, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v2, v0, Lׅ/ju;->В:Landroid/media/AudioManager;

    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    invoke-virtual {v2, v3}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    iput v2, v0, Lׅ/ju;->Р:I

    .line 26
    .line 27
    iput v1, v0, Lׅ/ju;->P:I

    .line 28
    .line 29
    :goto_0
    const/4 v0, 0x0

    .line 30
    const/16 v1, 0x78

    .line 31
    .line 32
    invoke-static {p1, v0, v1}, Lkotlin/text/CharsKt;->А(III)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    int-to-float p1, p1

    .line 37
    const/high16 v0, 0x42f00000    # 120.0f

    .line 38
    .line 39
    div-float/2addr p1, v0

    .line 40
    int-to-float v0, v2

    .line 41
    mul-float p1, p1, v0

    .line 42
    .line 43
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    return p1
.end method
