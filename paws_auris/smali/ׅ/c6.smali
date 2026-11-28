.class public final Lׅ/c6;
.super Lׅ/i;
.source "_"

# interfaces
.implements Lׅ/n;
.implements Lcom/auris/widget/MsgBusSubscriber;


# instance fields
.field public l:Lׅ/s;

.field public m:Lׅ/zi;

.field public n:Lׅ/g;

.field public final q:Lׅ/wg;

.field public final r:Lׅ/wg;

.field public final s:I

.field public final t:Ljava/lang/Object;

.field public u:I

.field public final v:Lcom/auris/widget/MsgBus;

.field public final w:Lcom/auris/widget/MsgBus;

.field public final z:Lׅ/mg1;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/Application;Landroid/content/res/Resources$Theme;Lׅ/mg1;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/rx1;->А:Landroid/util/TypedValue;

    .line 2
    .line 3
    const v1, 0x7f01046f

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-virtual {p2, v1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 8
    .line 9
    .line 10
    iget v1, v0, Landroid/util/TypedValue;->resourceId:I

    .line 11
    .line 12
    const v3, 0x7f010470

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, v3, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 16
    .line 17
    .line 18
    iget p2, v0, Landroid/util/TypedValue;->resourceId:I

    .line 19
    .line 20
    invoke-direct {p0, p1, v1, p2}, Lׅ/i;-><init>(Lcom/auris/audioplayer/Application;II)V

    .line 21
    .line 22
    .line 23
    new-instance p2, Ljava/lang/Object;

    .line 24
    .line 25
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Lׅ/c6;->t:Ljava/lang/Object;

    .line 29
    .line 30
    iput v2, p0, Lׅ/c6;->u:I

    .line 31
    .line 32
    iput-object p3, p0, Lׅ/c6;->z:Lׅ/mg1;

    .line 33
    .line 34
    new-instance p2, Lׅ/wg;

    .line 35
    .line 36
    iget-object p3, p0, Lׅ/i;->K:Lׅ/wg;

    .line 37
    .line 38
    invoke-direct {p2, p3}, Lׅ/wg;-><init>(Lׅ/wg;)V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Lׅ/c6;->q:Lׅ/wg;

    .line 42
    .line 43
    iget-object p3, p0, Lׅ/i;->K:Lׅ/wg;

    .line 44
    .line 45
    iget p3, p3, Lׅ/wg;->A:I

    .line 46
    .line 47
    iput p3, p0, Lׅ/c6;->s:I

    .line 48
    .line 49
    new-instance p3, Lׅ/wg;

    .line 50
    .line 51
    invoke-direct {p3}, Lׅ/wg;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p3, p0, Lׅ/c6;->r:Lׅ/wg;

    .line 55
    .line 56
    iget-object v0, p3, Lׅ/wg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 57
    .line 58
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 59
    .line 60
    iput-object v1, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    iput v0, p3, Lׅ/wg;->A:I

    .line 64
    .line 65
    iget v0, p0, Lׅ/i;->р:I

    .line 66
    .line 67
    iput v0, p2, Lׅ/wg;->А:I

    .line 68
    .line 69
    iput v0, p3, Lׅ/wg;->B:I

    .line 70
    .line 71
    const p2, 0x7f0d015b

    .line 72
    .line 73
    .line 74
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    iput-object p2, p0, Lׅ/c6;->v:Lcom/auris/widget/MsgBus;

    .line 79
    .line 80
    const p3, 0x7f0d015c

    .line 81
    .line 82
    .line 83
    invoke-static {p1, p3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lׅ/c6;->w:Lcom/auris/widget/MsgBus;

    .line 88
    .line 89
    invoke-interface {p2, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 90
    .line 91
    .line 92
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 93
    .line 94
    .line 95
    sget-object p1, Lׅ/b40;->v:Lׅ/xu1;

    .line 96
    .line 97
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 98
    .line 99
    iput-boolean p1, p0, Lׅ/i;->h:Z

    .line 100
    .line 101
    return-void
.end method


# virtual methods
.method public final C()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/c6;->t:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/c6;->n:Lׅ/g;

    .line 5
    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw v1
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 5

    .line 1
    const p1, 0x7f0d003c

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const v1, 0x7f0d0044

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lׅ/c6;->v:Lcom/auris/widget/MsgBus;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-ne p2, p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lׅ/b40;->v:Lׅ/xu1;

    .line 14
    .line 15
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 16
    .line 17
    iput-boolean p1, p0, Lׅ/i;->h:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Lׅ/c6;->C()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/i;->Х()I

    .line 23
    .line 24
    .line 25
    invoke-interface {v2, v1, v3, v3, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const p1, 0x7f0d003d

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    if-ne p2, p1, :cond_4

    .line 34
    .line 35
    if-eqz p3, :cond_3

    .line 36
    .line 37
    instance-of p1, p5, Lׅ/qy;

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    check-cast p5, Lׅ/qy;

    .line 42
    .line 43
    iget-object p1, p5, Lׅ/qy;->B:[J

    .line 44
    .line 45
    iget p2, p5, Lׅ/qy;->A:I

    .line 46
    .line 47
    invoke-virtual {p0, p1, p2, p3}, Lׅ/i;->X([JII)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    instance-of p1, p5, [J

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    check-cast p5, [J

    .line 57
    .line 58
    array-length p1, p5

    .line 59
    invoke-virtual {p0, p5, p1, p3}, Lׅ/i;->X([JII)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    instance-of p1, p5, Ljava/lang/Long;

    .line 65
    .line 66
    if-eqz p1, :cond_3

    .line 67
    .line 68
    check-cast p5, Ljava/lang/Long;

    .line 69
    .line 70
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide p1

    .line 74
    new-array p5, v4, [J

    .line 75
    .line 76
    aput-wide p1, p5, v3

    .line 77
    .line 78
    invoke-virtual {p0, p5, v4, p3}, Lׅ/i;->X([JII)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    goto :goto_0

    .line 83
    :cond_3
    const/4 p1, 0x0

    .line 84
    :goto_0
    if-eqz p1, :cond_7

    .line 85
    .line 86
    if-ne p4, v4, :cond_7

    .line 87
    .line 88
    invoke-interface {v2, v1, v3, v3, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_4
    const p1, 0x7f0d0048

    .line 93
    .line 94
    .line 95
    if-ne p2, p1, :cond_6

    .line 96
    .line 97
    if-ne p3, v4, :cond_5

    .line 98
    .line 99
    const/4 v3, 0x1

    .line 100
    :cond_5
    if-eqz v3, :cond_7

    .line 101
    .line 102
    invoke-virtual {p0}, Lׅ/i;->Х()I

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_6
    const p1, 0x7f0d0049

    .line 107
    .line 108
    .line 109
    if-ne p2, p1, :cond_7

    .line 110
    .line 111
    instance-of p1, p5, Lׅ/si1;

    .line 112
    .line 113
    if-eqz p1, :cond_7

    .line 114
    .line 115
    const/16 p1, 0x9

    .line 116
    .line 117
    invoke-virtual {p0, p1, v4}, Lׅ/i;->x(IZ)V

    .line 118
    .line 119
    .line 120
    :cond_7
    return-void
.end method

.method public final y()I
    .locals 6

    .line 1
    invoke-virtual {p0}, Lׅ/c6;->C()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    iget-object v2, p0, Lׅ/i;->с:[Lׅ/xn0;

    .line 7
    .line 8
    array-length v3, v2

    .line 9
    if-ge v1, v3, :cond_1

    .line 10
    .line 11
    aget-object v2, v2, v1

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Lׅ/xn0;->clear()V

    .line 16
    .line 17
    .line 18
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iput v0, p0, Lׅ/i;->C:I

    .line 22
    .line 23
    iget-object v1, p0, Lׅ/i;->c:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lׅ/i;->a:Lׅ/a4;

    .line 33
    .line 34
    iput v0, v1, Lׅ/a4;->A:I

    .line 35
    .line 36
    iget-object v1, v1, Lׅ/a4;->X:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lׅ/bh;

    .line 39
    .line 40
    iget-object v3, v1, Lׅ/bh;->Х:Lׅ/bh;

    .line 41
    .line 42
    :goto_1
    const/4 v4, 0x0

    .line 43
    if-eq v3, v1, :cond_2

    .line 44
    .line 45
    iget-object v5, v3, Lׅ/bh;->Х:Lׅ/bh;

    .line 46
    .line 47
    iput-object v4, v3, Lׅ/bh;->Х:Lׅ/bh;

    .line 48
    .line 49
    iput-object v4, v3, Lׅ/bh;->х:Lׅ/bh;

    .line 50
    .line 51
    move-object v3, v5

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iput-object v1, v1, Lׅ/bh;->Х:Lׅ/bh;

    .line 54
    .line 55
    iput-object v1, v1, Lׅ/bh;->х:Lׅ/bh;

    .line 56
    .line 57
    iget-object v1, p0, Lׅ/i;->b:Lׅ/a4;

    .line 58
    .line 59
    iput v0, v1, Lׅ/a4;->A:I

    .line 60
    .line 61
    iget-object v0, v1, Lׅ/a4;->X:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lׅ/bh;

    .line 64
    .line 65
    iget-object v1, v0, Lׅ/bh;->Х:Lׅ/bh;

    .line 66
    .line 67
    :goto_2
    if-eq v1, v0, :cond_3

    .line 68
    .line 69
    iget-object v3, v1, Lׅ/bh;->Х:Lׅ/bh;

    .line 70
    .line 71
    iput-object v4, v1, Lׅ/bh;->Х:Lׅ/bh;

    .line 72
    .line 73
    iput-object v4, v1, Lׅ/bh;->х:Lׅ/bh;

    .line 74
    .line 75
    move-object v1, v3

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    iput-object v0, v0, Lׅ/bh;->Х:Lׅ/bh;

    .line 78
    .line 79
    iput-object v0, v0, Lׅ/bh;->х:Lׅ/bh;

    .line 80
    .line 81
    return v2
.end method

.method public final А()V
    .locals 4

    .line 1
    new-instance v0, Landroid/os/HandlerThread;

    .line 2
    .line 3
    const-string v1, "img load handler"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lׅ/g;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-direct {v1, p0, v0, v2}, Lׅ/g;-><init>(Lׅ/c6;Landroid/os/Looper;I)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lׅ/i;->X:Lׅ/g;

    .line 23
    .line 24
    const/4 v0, -0x1

    .line 25
    invoke-virtual {v1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 30
    .line 31
    .line 32
    new-instance v0, Landroid/os/HandlerThread;

    .line 33
    .line 34
    const-string v1, "album art downloader"

    .line 35
    .line 36
    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lׅ/c6;->t:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter v1

    .line 45
    :try_start_0
    new-instance v2, Lׅ/g;

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v3, 0x2

    .line 52
    invoke-direct {v2, p0, v0, v3}, Lׅ/g;-><init>(Lׅ/c6;Landroid/os/Looper;I)V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, Lׅ/c6;->n:Lׅ/g;

    .line 56
    .line 57
    monitor-exit v1

    .line 58
    return-void

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw v0
.end method

.method public final В(Lׅ/q;Ljava/lang/String;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/i;->y:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/i;->c:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Lׅ/qv0;

    .line 11
    .line 12
    if-eqz p2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Lׅ/q;->В()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {p2, v1, v2}, Lׅ/qv0;->B(ZZ)Lׅ/bh;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    instance-of v3, v1, Lׅ/ah;

    .line 26
    .line 27
    if-nez v3, :cond_1

    .line 28
    .line 29
    iget-object v3, p1, Lׅ/q;->x:Lׅ/qv0;

    .line 30
    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    iget v3, p1, Lׅ/q;->А:I

    .line 34
    .line 35
    iget-wide v4, p1, Lׅ/q;->B:J

    .line 36
    .line 37
    invoke-virtual {p0, p2, v3, v4, v5}, Lׅ/i;->P(Lׅ/qv0;IJ)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    :goto_0
    invoke-virtual {p0, v1, p1}, Lׅ/i;->Н(Lׅ/bh;Lׅ/q;)V

    .line 44
    .line 45
    .line 46
    monitor-exit v0

    .line 47
    return v2

    .line 48
    :cond_1
    const/4 p1, 0x0

    .line 49
    monitor-exit v0

    .line 50
    return p1

    .line 51
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw p1
.end method

.method public final К()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/c6;->t:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/c6;->n:Lׅ/g;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/c6;->C()V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-virtual {v1, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iput-object v2, p0, Lׅ/c6;->n:Lׅ/g;

    .line 23
    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-super {p0}, Lׅ/i;->К()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    throw v1
.end method

.method public final С(Lׅ/q;I)V
    .locals 12

    .line 1
    iget-object v5, p0, Lׅ/i;->K:Lׅ/wg;

    .line 2
    .line 3
    invoke-virtual {p1}, Lׅ/q;->В()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v5, v0}, Lׅ/i;->H(Lׅ/wg;Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lׅ/c6;->l:Lׅ/s;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lׅ/s;

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/i;->o:Landroid/content/Context;

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/c6;->z:Lׅ/mg1;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2, p0}, Lׅ/s;-><init>(Landroid/content/Context;Lׅ/mg1;Lׅ/n;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lׅ/c6;->l:Lׅ/s;

    .line 24
    .line 25
    :cond_0
    iget v1, p1, Lׅ/q;->А:I

    .line 26
    .line 27
    iget-wide v2, p1, Lׅ/q;->B:J

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    invoke-virtual/range {v0 .. v5}, Lׅ/s;->f(IJLׅ/q;Lׅ/wg;)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    move-object v10, v4

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    if-eq p1, p2, :cond_1

    .line 39
    .line 40
    const/4 p2, 0x2

    .line 41
    if-eq p1, p2, :cond_1

    .line 42
    .line 43
    const/4 p2, 0x3

    .line 44
    move-object v6, p0

    .line 45
    if-eq p1, p2, :cond_6

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_1
    iget-object v7, v10, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    iput-object p1, v10, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 52
    .line 53
    iget v8, v5, Lׅ/wg;->X:I

    .line 54
    .line 55
    iget v9, v5, Lׅ/wg;->x:I

    .line 56
    .line 57
    iget-object v11, v10, Lׅ/q;->о:Ljava/lang/String;

    .line 58
    .line 59
    move-object v6, p0

    .line 60
    invoke-virtual/range {v6 .. v11}, Lׅ/i;->Р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    move-object v6, p0

    .line 65
    iget p1, v10, Lׅ/q;->В:I

    .line 66
    .line 67
    and-int/lit8 p1, p1, 0x4

    .line 68
    .line 69
    if-nez p1, :cond_5

    .line 70
    .line 71
    iget-object p1, v10, Lׅ/q;->H:Lׅ/qg1;

    .line 72
    .line 73
    instance-of v0, p1, Lׅ/xg1;

    .line 74
    .line 75
    if-eqz v0, :cond_5

    .line 76
    .line 77
    check-cast p1, Lׅ/xg1;

    .line 78
    .line 79
    invoke-interface {p1}, Lׅ/xg1;->u0()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_5

    .line 84
    .line 85
    iget-object p1, v6, Lׅ/i;->o:Landroid/content/Context;

    .line 86
    .line 87
    invoke-static {p1}, Lׅ/l2;->C(Landroid/content/Context;)Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_5

    .line 92
    .line 93
    sget-boolean p1, Lׅ/l2;->B:Z

    .line 94
    .line 95
    if-nez p1, :cond_3

    .line 96
    .line 97
    sget-object p1, Lׅ/b40;->D:Lׅ/xu1;

    .line 98
    .line 99
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 100
    .line 101
    if-eqz p1, :cond_3

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_3
    iget-object p1, v6, Lׅ/c6;->t:Ljava/lang/Object;

    .line 105
    .line 106
    monitor-enter p1

    .line 107
    :try_start_0
    iget-object v0, v6, Lׅ/c6;->n:Lׅ/g;

    .line 108
    .line 109
    iget v1, v10, Lׅ/q;->X:I

    .line 110
    .line 111
    if-eqz v1, :cond_4

    .line 112
    .line 113
    iget v1, v6, Lׅ/c6;->u:I

    .line 114
    .line 115
    add-int/lit8 v2, v1, 0x1

    .line 116
    .line 117
    iput v2, v6, Lׅ/c6;->u:I

    .line 118
    .line 119
    iput v1, v10, Lׅ/q;->O:I

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :catchall_0
    move-exception v0

    .line 123
    move-object p2, v0

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    invoke-virtual {v0, p2, v10}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p0, v10}, Lׅ/i;->o(Lׅ/q;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    goto :goto_3

    .line 140
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 141
    throw p2

    .line 142
    :cond_5
    :goto_2
    const/4 p1, 0x0

    .line 143
    :goto_3
    if-eqz p1, :cond_6

    .line 144
    .line 145
    :goto_4
    return-void

    .line 146
    :cond_6
    const/4 v9, 0x0

    .line 147
    const-string v11, "__://AA_NOT_FOUND"

    .line 148
    .line 149
    const/4 v7, 0x0

    .line 150
    const/4 v8, 0x0

    .line 151
    invoke-virtual/range {v6 .. v11}, Lׅ/i;->Р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final х(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/i;->X:Lׅ/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/c6;->t:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget-object v1, p0, Lׅ/c6;->n:Lׅ/g;

    .line 12
    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method
