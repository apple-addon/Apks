.class public final Lׅ/t11;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/StateBus;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lcom/maxmpz/widget/MsgBus;

.field public final B:Landroid/content/Context;

.field public C:I

.field public final H:Lׅ/ju;

.field public K:Lcom/maxmpz/widget/MsgBus;

.field public O:I

.field public final P:Lׅ/hq;

.field public final X:I

.field public final a:Lׅ/go;

.field public b:Z

.field public final c:I

.field public d:Z

.field public e:Ljava/util/Locale;

.field public final f:I

.field public final g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

.field public h:Lׅ/m31;

.field public final i:I

.field public final j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

.field public final k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

.field public final l:Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;

.field public final m:Lcom/maxmpz/widget/StateBus;

.field public n:Z

.field public o:I

.field public p:Z

.field public final q:Z

.field public final x:Ljava/lang/Object;

.field public y:Lcom/maxmpz/widget/MsgBus;

.field public О:Z

.field public final Р:Lׅ/s;

.field public С:I

.field public о:I

.field public р:Z

.field public final с:Lׅ/v8;


# direct methods
.method public constructor <init>(Landroid/content/Context;ILcom/maxmpz/audioplayer/processing/Pipeline2;Lׅ/ju;Landroid/os/Looper;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Lcom/maxmpz/widget/StateBus;)V
    .locals 0

    .line 50
    invoke-direct {p0, p1, p4, p5}, Lׅ/t11;-><init>(Landroid/content/Context;Lׅ/ju;Landroid/os/Looper;)V

    .line 51
    sget-object p1, Lׅ/m31;->О:Lׅ/m31;

    iput-object p1, p0, Lׅ/t11;->h:Lׅ/m31;

    const/4 p1, 0x1

    .line 52
    iput-boolean p1, p0, Lׅ/t11;->n:Z

    .line 53
    iput-boolean p1, p0, Lׅ/t11;->q:Z

    .line 54
    iget-object p4, p0, Lׅ/t11;->x:Ljava/lang/Object;

    monitor-enter p4

    .line 55
    :try_start_0
    iput-object p7, p0, Lׅ/t11;->m:Lcom/maxmpz/widget/StateBus;

    .line 56
    const-string p5, "com.maxmpz.audioplayer/plugin.reverb"

    invoke-virtual {p6, p5}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    move-result-object p5

    invoke-static {p5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast p5, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    iput-object p5, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 57
    const-string p5, "com.maxmpz.audioplayer/plugin.tempo"

    invoke-virtual {p6, p5}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    move-result-object p5

    invoke-static {p5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast p5, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    iput-object p5, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 58
    const-string p5, "com.maxmpz.audioplayer/plugin.resampler3"

    invoke-virtual {p6, p5}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    move-result-object p5

    invoke-static {p5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast p5, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;

    iput-object p5, p0, Lׅ/t11;->l:Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;

    .line 59
    iput-object p3, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 60
    iput p2, p0, Lׅ/t11;->i:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    monitor-exit p4

    .line 62
    iget-object p2, p0, Lׅ/t11;->с:Lׅ/v8;

    const-wide/16 p3, 0x1

    invoke-virtual {p2, p1, p3, p4}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    return-void

    :catchall_0
    move-exception p1

    .line 63
    monitor-exit p4

    throw p1
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/ju;Landroid/os/Looper;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/t11;->B:Landroid/content/Context;

    const v0, 0x7f0d0035

    .line 2
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v1

    iput-object v1, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 3
    iput v0, p0, Lׅ/t11;->X:I

    .line 4
    new-instance v5, Ljava/lang/Object;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v5, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 5
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object v0, p0, Lׅ/t11;->y:Lcom/maxmpz/widget/MsgBus;

    .line 6
    iput-object v0, p0, Lׅ/t11;->K:Lcom/maxmpz/widget/MsgBus;

    const/16 v0, 0xff

    .line 7
    iput v0, p0, Lׅ/t11;->С:I

    .line 8
    instance-of v0, p1, Landroid/app/Application;

    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p1

    .line 10
    :goto_0
    const-string v1, "RestLibrary"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lׅ/bf1;

    if-eqz v0, :cond_2

    const/4 v0, 0x6

    .line 11
    iput v0, p0, Lׅ/t11;->f:I

    .line 12
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    iput-object v0, p0, Lׅ/t11;->e:Ljava/util/Locale;

    .line 13
    invoke-virtual {p3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 14
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 15
    new-instance v2, Lׅ/s;

    new-instance v7, Lׅ/О;

    const/4 v0, 0x4

    invoke-direct {v7, v0, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    move-object v4, p0

    move-object v3, p1

    move-object v6, p3

    invoke-direct/range {v2 .. v7}, Lׅ/s;-><init>(Landroid/content/Context;Lׅ/t11;Ljava/lang/Object;Landroid/os/Looper;Lׅ/О;)V

    iput-object v2, v4, Lׅ/t11;->Р:Lׅ/s;

    .line 16
    new-instance p1, Lׅ/v8;

    invoke-direct {p1, p0, v6}, Lׅ/v8;-><init>(Lׅ/t11;Landroid/os/Looper;)V

    iput-object p1, v4, Lׅ/t11;->с:Lׅ/v8;

    .line 17
    new-instance p1, Lׅ/go;

    invoke-direct {p1, v3}, Lׅ/go;-><init>(Landroid/content/Context;)V

    iput-object p1, v4, Lׅ/t11;->a:Lׅ/go;

    .line 18
    monitor-enter v5

    .line 19
    :try_start_0
    iget p1, v4, Lׅ/t11;->O:I

    const/4 p3, 0x1

    add-int/2addr p1, p3

    iput p1, v4, Lׅ/t11;->O:I

    const p1, 0x1830000e

    .line 20
    iput p1, v4, Lׅ/t11;->c:I

    .line 21
    iput-object p2, v4, Lׅ/t11;->H:Lׅ/ju;

    .line 22
    sget-object p1, Lׅ/p20;->D1:Lׅ/mt1;

    .line 23
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    const/4 p2, 0x0

    if-eqz p1, :cond_1

    .line 24
    sget-object p1, Lׅ/p20;->F1:Lׅ/pt1;

    .line 25
    iget p1, p1, Lׅ/zf0;->А:I

    .line 26
    sget-object v0, Lׅ/p20;->G1:Lׅ/pt1;

    .line 27
    iget v0, v0, Lׅ/zf0;->А:I

    .line 28
    sget-object v1, Lׅ/p20;->E1:Lׅ/pt1;

    .line 29
    iget v1, v1, Lׅ/zf0;->А:I

    goto :goto_1

    .line 30
    :cond_1
    sget-object p1, Lׅ/p20;->C1:Lׅ/pt1;

    .line 31
    iget v1, p1, Lׅ/zf0;->А:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    .line 32
    :goto_1
    new-instance v3, Lׅ/hq;

    invoke-direct {v3, v1, p1, v0}, Lׅ/hq;-><init>(III)V

    .line 33
    iput-object v3, v4, Lׅ/t11;->P:Lׅ/hq;

    .line 34
    iput-boolean p3, v4, Lׅ/t11;->p:Z

    .line 35
    iput-boolean p3, v4, Lׅ/t11;->О:Z

    .line 36
    iget-object p1, v2, Lׅ/s;->К:Ljava/lang/Object;

    check-cast p1, Lׅ/oq;

    const/4 p3, 0x0

    .line 37
    iput-object p3, p1, Lׅ/oq;->Х:Ljava/lang/Object;

    .line 38
    iget-object v0, v2, Lׅ/s;->y:Ljava/lang/Object;

    check-cast v0, Lׅ/mq;

    .line 39
    iput p2, v0, Lׅ/mq;->х:I

    .line 40
    iput-object p3, v0, Lׅ/mq;->B:Ljava/lang/String;

    const/4 p3, -0x1

    .line 41
    iput p3, v0, Lׅ/mq;->А:I

    const-wide/16 v1, 0x0

    .line 42
    iput-wide v1, v0, Lׅ/mq;->В:J

    .line 43
    iput p3, v0, Lׅ/mq;->A:I

    .line 44
    sget-object p3, Lׅ/nq;->B:Lׅ/nq;

    .line 45
    iput-object p3, v0, Lׅ/mq;->Х:Lׅ/nq;

    .line 46
    iput-boolean p2, p1, Lׅ/oq;->В:Z

    .line 47
    iput-object v3, v4, Lׅ/t11;->P:Lׅ/hq;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    monitor-exit v5

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    monitor-exit v5

    throw p1

    :cond_2
    move-object v4, p0

    .line 49
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public static q(Ljava/nio/ByteBuffer;Lcom/maxmpz/dsp/data/Band;I)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/maxmpz/dsp/data/Band;->А()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    iget-boolean v0, p1, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 23
    .line 24
    int-to-byte v0, v0

    .line 25
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/maxmpz/dsp/data/Band;->В()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    int-to-byte p1, p1

    .line 33
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final A()F
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/hq;->у:[Lׅ/xw;

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    aget-object v1, v1, v2

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget v1, v1, Lׅ/xw;->x:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    monitor-exit v0

    .line 20
    return v1

    .line 21
    :goto_1
    monitor-exit v0

    .line 22
    throw v1
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lׅ/t11;->u()V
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
    move-exception v1

    .line 10
    monitor-exit v0

    .line 11
    throw v1
.end method

.method public final C([I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Lׅ/hq;->р([I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/high16 p1, 0x100000

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lׅ/t11;->m(I)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Lׅ/s;->e(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    monitor-exit v0

    .line 27
    iget-object p1, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    const v0, 0x7f0d00f3

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-interface {p1, v0, v1, v2, p0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :goto_1
    monitor-exit v0

    .line 38
    throw p1
.end method

.method public final D()V
    .locals 8

    .line 1
    iget-object v1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/s;->P()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/16 v2, 0x14

    .line 11
    .line 12
    if-eq v0, v2, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/s;->P()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/16 v2, 0xa

    .line 21
    .line 22
    if-ne v0, v2, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    goto :goto_2

    .line 27
    :cond_0
    :goto_0
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 28
    .line 29
    invoke-virtual {v0}, Lׅ/s;->H()J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    const-wide/16 v4, 0x0

    .line 34
    .line 35
    cmp-long v0, v2, v4

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p0, v0}, Lׅ/t11;->V(Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lׅ/t11;->i0(Z)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lׅ/t11;->Y(Z)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 50
    .line 51
    invoke-virtual {v0}, Lׅ/s;->j()V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    invoke-virtual {p0}, Lׅ/t11;->v()V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    const/4 v6, 0x0

    .line 62
    const v4, 0x7f0d00f3

    .line 63
    .line 64
    .line 65
    move-object v7, p0

    .line 66
    move-object v3, p0

    .line 67
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    .line 70
    :goto_1
    monitor-exit v1

    .line 71
    return-void

    .line 72
    :goto_2
    monitor-exit v1

    .line 73
    throw v0
.end method

.method public final E()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s;->К:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/oq;

    .line 6
    .line 7
    iget-boolean v1, v1, Lׅ/oq;->В:Z

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, v0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lׅ/t11;

    .line 15
    .line 16
    iget-object v2, v1, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v1, v1, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 23
    .line 24
    invoke-virtual {v1, v3}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/s;->k()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lׅ/s;->l()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final F(ZZ)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/t11;->b:Z

    .line 2
    .line 3
    or-int/2addr p1, v0

    .line 4
    iput-boolean p1, p0, Lׅ/t11;->b:Z

    .line 5
    .line 6
    iget-boolean p1, p0, Lׅ/t11;->d:Z

    .line 7
    .line 8
    or-int/2addr p1, p2

    .line 9
    iput-boolean p1, p0, Lׅ/t11;->d:Z

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/t11;->с:Lׅ/v8;

    .line 12
    .line 13
    const/4 p2, 0x2

    .line 14
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, p2, v0, v0, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final G(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 5
    .line 6
    iget-object v2, v1, Lׅ/s;->у:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v2, Lׅ/lq;

    .line 9
    .line 10
    iget-boolean v3, v2, Lׅ/lq;->А:Z

    .line 11
    .line 12
    if-eq p1, v3, :cond_0

    .line 13
    .line 14
    iput-boolean p1, v2, Lׅ/lq;->А:Z

    .line 15
    .line 16
    invoke-virtual {v1}, Lׅ/s;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    :cond_0
    monitor-exit v0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit v0

    .line 23
    throw p1
.end method

.method public final H()F
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/hq;->у:[Lׅ/xw;

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    aget-object v1, v1, v2

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget v1, v1, Lׅ/xw;->x:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    monitor-exit v0

    .line 20
    return v1

    .line 21
    :goto_1
    monitor-exit v0

    .line 22
    throw v1
.end method

.method public final I(F)Z
    .locals 5

    .line 1
    const-string v0, "wrong balance value="

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    const/high16 v2, -0x40800000    # -1.0f

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    cmpg-float v2, p1, v2

    .line 10
    .line 11
    if-ltz v2, :cond_3

    .line 12
    .line 13
    const/high16 v2, 0x3f800000    # 1.0f

    .line 14
    .line 15
    cmpl-float v2, p1, v2

    .line 16
    .line 17
    if-lez v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    :try_start_0
    iget-object v0, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/hq;->у:[Lׅ/xw;

    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    aget-object v0, v0, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    monitor-exit v1

    .line 30
    return v3

    .line 31
    :cond_1
    :try_start_1
    iget v2, v0, Lׅ/xw;->x:F
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    cmpg-float v2, v2, p1

    .line 34
    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    monitor-exit v1

    .line 38
    return v3

    .line 39
    :cond_2
    :try_start_2
    iput p1, v0, Lׅ/xw;->x:F

    .line 40
    .line 41
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 42
    .line 43
    invoke-virtual {p1}, Lׅ/s;->f()V

    .line 44
    .line 45
    .line 46
    const/16 p1, 0x8

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lׅ/t11;->s(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    .line 50
    .line 51
    monitor-exit v1

    .line 52
    const/4 p1, 0x1

    .line 53
    return p1

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    :goto_0
    :try_start_3
    const-string v2, "BaseDSPIController"

    .line 57
    .line 58
    new-instance v4, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 71
    .line 72
    .line 73
    monitor-exit v1

    .line 74
    return v3

    .line 75
    :goto_1
    monitor-exit v1

    .line 76
    throw p1
.end method

.method public final J(II)Z
    .locals 2

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 7
    .line 8
    invoke-virtual {v1}, Lׅ/iq;->К()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Lׅ/iq;->х(I)Lcom/maxmpz/dsp/data/Band;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->х(I)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    invoke-virtual {p0, p1}, Lׅ/t11;->В(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    monitor-exit v0

    .line 33
    return p1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    monitor-exit v0

    .line 37
    const/4 p1, 0x0

    .line 38
    return p1

    .line 39
    :goto_0
    monitor-exit v0

    .line 40
    throw p1
.end method

.method public final K()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    iget-object v3, v0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 11
    .line 12
    array-length v4, v3

    .line 13
    if-ge v2, v4, :cond_0

    .line 14
    .line 15
    add-int/lit8 v4, v2, 0x1

    .line 16
    .line 17
    aget v2, v3, v2

    .line 18
    .line 19
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const/16 v3, 0x3d

    .line 23
    .line 24
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/16 v2, 0x3b

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    move v2, v4

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    monitor-exit v0

    .line 44
    return-object v1

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw v1
.end method

.method public final L(II)Z
    .locals 4

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 7
    .line 8
    invoke-virtual {v1}, Lׅ/iq;->К()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Lׅ/iq;->х(I)Lcom/maxmpz/dsp/data/Band;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget v1, p1, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    if-eq v1, p2, :cond_0

    .line 27
    .line 28
    iput p2, p1, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    :goto_0
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Lׅ/t11;->В(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    monitor-exit v0

    .line 39
    return v3

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    monitor-exit v0

    .line 43
    return v2

    .line 44
    :goto_1
    monitor-exit v0

    .line 45
    throw p1
.end method

.method public final M(IF)Z
    .locals 2

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    float-to-int p2, p2

    .line 4
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Lׅ/iq;->х(I)Lcom/maxmpz/dsp/data/Band;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->x(I)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-virtual {p0, p1}, Lׅ/t11;->В(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    monitor-exit v0

    .line 26
    return p1

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    monitor-exit v0

    .line 30
    const/4 p1, 0x0

    .line 31
    return p1

    .line 32
    :goto_0
    monitor-exit v0

    .line 33
    throw p1
.end method

.method public final N(IF)Z
    .locals 4

    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-static {p2, v0, v1}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x2

    .line 10
    add-int/2addr p1, v0

    .line 11
    iget-object v1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v1

    .line 14
    :try_start_0
    iget-object v2, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    if-lt p1, v0, :cond_0

    .line 18
    .line 19
    iget-object v0, v2, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 20
    .line 21
    array-length v0, v0

    .line 22
    if-ge p1, v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_0
    if-nez v0, :cond_2

    .line 31
    .line 32
    monitor-exit v1

    .line 33
    return v3

    .line 34
    :cond_2
    :try_start_1
    invoke-virtual {p0, p1, p2}, Lׅ/t11;->Q(IF)Z

    .line 35
    .line 36
    .line 37
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    monitor-exit v1

    .line 39
    return p1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    monitor-exit v1

    .line 42
    throw p1
.end method

.method public final O([J)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/t11;->x:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v2

    .line 8
    :try_start_0
    iget-object v3, v1, Lׅ/t11;->P:Lׅ/hq;

    .line 9
    .line 10
    invoke-virtual {v3}, Lׅ/iq;->К()Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x1

    .line 16
    if-nez v4, :cond_1

    .line 17
    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_4

    .line 20
    :cond_1
    iget-object v4, v3, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 21
    .line 22
    new-instance v7, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    array-length v8, v4

    .line 28
    const/4 v9, 0x0

    .line 29
    :goto_0
    if-ge v9, v8, :cond_6

    .line 30
    .line 31
    aget-object v10, v4, v9

    .line 32
    .line 33
    iget-boolean v11, v10, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 34
    .line 35
    if-eqz v11, :cond_5

    .line 36
    .line 37
    iget v11, v10, Lcom/maxmpz/dsp/data/Band;->Х:I

    .line 38
    .line 39
    int-to-long v11, v11

    .line 40
    array-length v13, v0

    .line 41
    const/4 v14, 0x0

    .line 42
    :goto_1
    if-ge v14, v13, :cond_3

    .line 43
    .line 44
    aget-wide v15, v0, v14

    .line 45
    .line 46
    cmp-long v17, v11, v15

    .line 47
    .line 48
    if-nez v17, :cond_2

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    add-int/lit8 v14, v14, 0x1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    const/4 v14, -0x1

    .line 55
    :goto_2
    if-ltz v14, :cond_4

    .line 56
    .line 57
    const/4 v11, 0x1

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    const/4 v11, 0x0

    .line 60
    :goto_3
    if-nez v11, :cond_5

    .line 61
    .line 62
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_6
    new-array v0, v5, [Lcom/maxmpz/dsp/data/Band;

    .line 69
    .line 70
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, [Lcom/maxmpz/dsp/data/Band;

    .line 75
    .line 76
    invoke-virtual {v3, v5, v0}, Lׅ/iq;->Н(Z[Lcom/maxmpz/dsp/data/Band;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_0

    .line 81
    .line 82
    const/4 v0, 0x1

    .line 83
    :goto_4
    if-eqz v0, :cond_7

    .line 84
    .line 85
    invoke-virtual {v1}, Lׅ/t11;->k0()V

    .line 86
    .line 87
    .line 88
    const/high16 v0, 0x100000

    .line 89
    .line 90
    invoke-virtual {v1, v0}, Lׅ/t11;->m(I)V

    .line 91
    .line 92
    .line 93
    iget-object v0, v1, Lׅ/t11;->Р:Lׅ/s;

    .line 94
    .line 95
    invoke-virtual {v0, v6}, Lׅ/s;->e(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    .line 98
    goto :goto_5

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    goto :goto_6

    .line 101
    :cond_7
    :goto_5
    monitor-exit v2

    .line 102
    iget-object v0, v1, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 103
    .line 104
    const v2, 0x7f0d00f3

    .line 105
    .line 106
    .line 107
    invoke-interface {v0, v2, v6, v5, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :goto_6
    monitor-exit v2

    .line 112
    throw v0
.end method

.method public final P()F
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 7
    .line 8
    iget v1, v1, Lcom/maxmpz/dsp/data/Band;->X:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public final Q(IF)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/iq;->х(I)Lcom/maxmpz/dsp/data/Band;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 16
    .line 17
    invoke-virtual {p1}, Lׅ/s;->f()V

    .line 18
    .line 19
    .line 20
    const/high16 p2, 0x200000

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lׅ/t11;->s(I)V

    .line 23
    .line 24
    .line 25
    const/4 p2, 0x1

    .line 26
    invoke-virtual {p1, p2}, Lׅ/s;->e(Z)V

    .line 27
    .line 28
    .line 29
    return p2

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1
.end method

.method public final R(IZ)Z
    .locals 3

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 7
    .line 8
    invoke-virtual {v1}, Lׅ/iq;->К()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Lׅ/iq;->х(I)Lcom/maxmpz/dsp/data/Band;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->К(Z)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, v2}, Lׅ/t11;->В(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    monitor-exit v0

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    monitor-exit v0

    .line 38
    return v2

    .line 39
    :goto_0
    monitor-exit v0

    .line 40
    throw p1
.end method

.method public final S(IF)Z
    .locals 2

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 7
    .line 8
    invoke-virtual {v1, p1}, Lׅ/iq;->х(I)Lcom/maxmpz/dsp/data/Band;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->Н(F)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    invoke-virtual {p0, p1}, Lׅ/t11;->В(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return p1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    monitor-exit v0

    .line 29
    const/4 p1, 0x0

    .line 30
    return p1

    .line 31
    :goto_0
    monitor-exit v0

    .line 32
    throw p1
.end method

.method public final T(II)Z
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    add-int/2addr p1, v0

    .line 3
    iget v1, p0, Lׅ/t11;->f:I

    .line 4
    .line 5
    if-le p2, v1, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x2

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 12
    .line 13
    invoke-virtual {v1}, Lׅ/iq;->К()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 20
    .line 21
    invoke-virtual {v1, p1}, Lׅ/iq;->х(I)Lcom/maxmpz/dsp/data/Band;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Lcom/maxmpz/dsp/data/Band;->Р(I)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    invoke-virtual {p0, p1}, Lׅ/t11;->В(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit v0

    .line 38
    return p1

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    monitor-exit v0

    .line 42
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :goto_0
    monitor-exit v0

    .line 45
    throw p1
.end method

.method public final U(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, Lׅ/t11;->V(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lׅ/t11;->i0(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit v0

    .line 14
    throw p1
.end method

.method public final V(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    :try_start_0
    iput-boolean v1, p0, Lׅ/t11;->р:Z

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_2

    .line 12
    :cond_0
    :goto_0
    iget-boolean v2, p0, Lׅ/t11;->О:Z

    .line 13
    .line 14
    if-eq v2, p1, :cond_3

    .line 15
    .line 16
    iput-boolean p1, p0, Lׅ/t11;->О:Z

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 19
    .line 20
    invoke-virtual {v2}, Lׅ/s;->f()V

    .line 21
    .line 22
    .line 23
    iget-object v2, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 24
    .line 25
    iget-object v2, v2, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 26
    .line 27
    array-length v3, v2

    .line 28
    :goto_1
    if-ge v1, v3, :cond_2

    .line 29
    .line 30
    aget-object v4, v2, v1

    .line 31
    .line 32
    iget-boolean v5, v4, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    iget-boolean v5, v4, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 37
    .line 38
    if-eq v5, p1, :cond_1

    .line 39
    .line 40
    iput-boolean p1, v4, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 41
    .line 42
    invoke-virtual {v4}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 43
    .line 44
    .line 45
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/high16 p1, 0x100000

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Lׅ/t11;->m(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    :cond_3
    monitor-exit v0

    .line 54
    return-void

    .line 55
    :goto_2
    monitor-exit v0

    .line 56
    throw p1
.end method

.method public final W(Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    invoke-virtual {v1}, Lׅ/iq;->у()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eq p1, v1, :cond_2

    .line 11
    .line 12
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 13
    .line 14
    iget-object v1, v1, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 15
    .line 16
    array-length v2, v1

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_0
    if-ge v4, v2, :cond_1

    .line 20
    .line 21
    aget-object v5, v1, v4

    .line 22
    .line 23
    iget-boolean v6, v5, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 24
    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    invoke-virtual {v5, p1}, Lcom/maxmpz/dsp/data/Band;->К(Z)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 34
    .line 35
    invoke-virtual {p1, v3}, Lׅ/s;->e(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    :goto_1
    monitor-exit v0

    .line 42
    return-void

    .line 43
    :goto_2
    monitor-exit v0

    .line 44
    throw p1
.end method

.method public final X()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-object v0, v0, Lׅ/s;->у:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/lq;

    .line 9
    .line 10
    iget v0, v0, Lׅ/lq;->х:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v1

    .line 13
    return v0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    monitor-exit v1

    .line 16
    throw v0
.end method

.method public final Y(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/hq;->у:[Lׅ/xw;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    aget-object v1, v1, v2

    .line 10
    .line 11
    iput p1, v1, Lׅ/xw;->X:I

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 14
    .line 15
    invoke-virtual {p1}, Lׅ/s;->f()V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x2

    .line 19
    invoke-virtual {p0, p1}, Lׅ/t11;->s(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    monitor-exit v0

    .line 26
    throw p1
.end method

.method public final Z(IIZZIZZZ)V
    .locals 10

    .line 1
    if-ltz p1, :cond_7

    .line 2
    .line 3
    if-le p1, p2, :cond_0

    .line 4
    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_0
    iget-object v9, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v9

    .line 10
    :try_start_0
    iget-object v0, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 11
    .line 12
    iget v2, v0, Lׅ/hq;->Н:I

    .line 13
    .line 14
    if-ne v2, p1, :cond_2

    .line 15
    .line 16
    iget v2, p0, Lׅ/t11;->С:I

    .line 17
    .line 18
    if-eq v2, p5, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    if-nez p7, :cond_6

    .line 22
    .line 23
    iget v2, v0, Lׅ/hq;->H:F

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move v3, p1

    .line 27
    move v4, p2

    .line 28
    move v5, p3

    .line 29
    move v6, p4

    .line 30
    move v8, p5

    .line 31
    move/from16 v7, p8

    .line 32
    .line 33
    invoke-virtual/range {v1 .. v8}, Lׅ/t11;->r(FIIZZZI)V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto :goto_3

    .line 39
    :cond_2
    :goto_0
    iput p5, p0, Lׅ/t11;->С:I

    .line 40
    .line 41
    iput p1, v0, Lׅ/hq;->Н:I

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    if-ne p5, v2, :cond_3

    .line 45
    .line 46
    const/4 v2, 0x2

    .line 47
    :cond_3
    invoke-static {v2, p1, p2}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_android_index_to_millib(III)F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    iput v2, v0, Lׅ/hq;->H:F

    .line 52
    .line 53
    if-nez p7, :cond_4

    .line 54
    .line 55
    iget-object v0, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 56
    .line 57
    iget v2, v0, Lׅ/hq;->H:F

    .line 58
    .line 59
    move-object v1, p0

    .line 60
    move v3, p1

    .line 61
    move v4, p2

    .line 62
    move v5, p3

    .line 63
    move v6, p4

    .line 64
    move v8, p5

    .line 65
    move/from16 v7, p8

    .line 66
    .line 67
    invoke-virtual/range {v1 .. v8}, Lׅ/t11;->r(FIIZZZI)V

    .line 68
    .line 69
    .line 70
    :cond_4
    if-eqz p3, :cond_5

    .line 71
    .line 72
    const/high16 v0, 0x8020000

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_5
    const/high16 v0, 0x8000000

    .line 76
    .line 77
    :goto_1
    invoke-virtual {p0, v0}, Lׅ/t11;->s(I)V

    .line 78
    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    invoke-virtual {p0, v0}, Lׅ/t11;->m(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    :cond_6
    :goto_2
    monitor-exit v9

    .line 85
    if-eqz p6, :cond_7

    .line 86
    .line 87
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 88
    .line 89
    iget-object v2, p0, Lׅ/t11;->H:Lׅ/ju;

    .line 90
    .line 91
    invoke-virtual {v2}, Lׅ/ju;->A()F

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    const v3, 0x7f0d00f6

    .line 100
    .line 101
    .line 102
    const v4, 0x7f0d0117

    .line 103
    .line 104
    .line 105
    move-object v5, p0

    .line 106
    const p3, 0x7f0d00f6

    .line 107
    .line 108
    .line 109
    const p4, 0x7f0d0117

    .line 110
    .line 111
    .line 112
    move-object p2, p0

    .line 113
    move-object p1, v0

    .line 114
    move p5, v2

    .line 115
    move-object/from16 p6, v5

    .line 116
    .line 117
    invoke-interface/range {p1 .. p6}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :goto_3
    monitor-exit v9

    .line 122
    throw v0

    .line 123
    :cond_7
    :goto_4
    return-void
.end method

.method public final a()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-boolean v1, v1, Lׅ/hq;->Р:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return v1

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    monitor-exit v0

    .line 12
    throw v1
.end method

.method public final a0(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/hq;->у:[Lׅ/xw;

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    aget-object v1, v1, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :cond_0
    :try_start_1
    iget v2, v1, Lׅ/xw;->X:I

    .line 16
    .line 17
    if-eq v2, p1, :cond_1

    .line 18
    .line 19
    iput p1, v1, Lׅ/xw;->X:I

    .line 20
    .line 21
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 22
    .line 23
    invoke-virtual {p1}, Lׅ/s;->f()V

    .line 24
    .line 25
    .line 26
    const/16 p1, 0x8

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lׅ/t11;->s(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit v0

    .line 37
    throw p1
.end method

.method public final b()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lׅ/t11;->n:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-boolean v1, p0, Lׅ/t11;->О:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    monitor-exit v0

    .line 18
    return v1

    .line 19
    :goto_1
    monitor-exit v0

    .line 20
    throw v1
.end method

.method public final b0(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/t11;->B:Landroid/content/Context;

    .line 2
    .line 3
    sget v1, Lׅ/xx;->В:I

    .line 4
    .line 5
    const-class v1, Lׅ/xx;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    sget-object v2, Lׅ/xx;->B:[Lׅ/ud;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    aget-object v2, v2, v3

    .line 12
    .line 13
    invoke-virtual {v2, v0, p1}, Lׅ/ud;->В(Landroid/content/Context;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    monitor-exit v1

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    throw p1
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/t11;->O:I

    .line 5
    .line 6
    add-int/lit8 v1, v1, 0x1

    .line 7
    .line 8
    iput v1, p0, Lׅ/t11;->O:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public final c0(F)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Lׅ/iq;->Р(F)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lׅ/t11;->m(I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {p1, v1}, Lׅ/s;->e(Z)V

    .line 20
    .line 21
    .line 22
    const/high16 p1, 0x10000000

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lׅ/t11;->s(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    monitor-exit v0

    .line 28
    return v1

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    monitor-exit v0

    .line 32
    return v1

    .line 33
    :goto_0
    monitor-exit v0

    .line 34
    throw p1
.end method

.method public final d()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    invoke-virtual {v1}, Lׅ/iq;->К()Z

    .line 7
    .line 8
    .line 9
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    .line 11
    return v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public final d0(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->р(Lׅ/d51;Z)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter p1

    .line 14
    :try_start_0
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/s;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    monitor-exit p1

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    monitor-exit p1

    .line 23
    throw v0

    .line 24
    :cond_0
    return-void
.end method

.method public final e()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    invoke-virtual {v1}, Lׅ/iq;->у()Z

    .line 7
    .line 8
    .line 9
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    .line 11
    return v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public final e0(IF)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lׅ/t11;->К()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object v1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 13
    .line 14
    invoke-virtual {v1, v2, p1, p2}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->p(Lׅ/d51;IF)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    return-void

    .line 24
    :cond_2
    :goto_1
    iget-object p1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter p1

    .line 27
    :try_start_0
    iget-object p2, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 28
    .line 29
    invoke-virtual {p2}, Lׅ/s;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    monitor-exit p1

    .line 33
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    const v2, 0x7f0d00f5

    .line 38
    .line 39
    .line 40
    move-object v5, p0

    .line 41
    move-object v1, p0

    .line 42
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object p2, v0

    .line 48
    monitor-exit p1

    .line 49
    throw p2
.end method

.method public final f()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-object v0, v0, Lׅ/s;->y:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/mq;

    .line 9
    .line 10
    iget v0, v0, Lׅ/mq;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    monitor-exit v1

    .line 18
    return v0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    monitor-exit v1

    .line 21
    throw v0
.end method

.method public final f0(F)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/hq;->у:[Lׅ/xw;

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    aget-object v1, v1, v2

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v2, v1, Lׅ/xw;->x:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    cmpg-float v2, v2, p1

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    :goto_0
    monitor-exit v0

    .line 21
    const/4 p1, 0x0

    .line 22
    return p1

    .line 23
    :cond_1
    :try_start_1
    iput p1, v1, Lׅ/xw;->x:F

    .line 24
    .line 25
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 26
    .line 27
    invoke-virtual {p1}, Lׅ/s;->f()V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x4

    .line 31
    invoke-virtual {p0, p1}, Lׅ/t11;->s(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    .line 34
    monitor-exit v0

    .line 35
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    monitor-exit v0

    .line 39
    throw p1
.end method

.method public final g()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lׅ/t11;->n:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 9
    .line 10
    iget-object v1, v1, Lׅ/hq;->у:[Lׅ/xw;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aget-object v1, v1, v2

    .line 14
    .line 15
    iget v1, v1, Lׅ/xw;->X:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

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
    const/4 v2, 0x0

    .line 23
    :goto_0
    monitor-exit v0

    .line 24
    return v2

    .line 25
    :goto_1
    monitor-exit v0

    .line 26
    throw v1
.end method

.method public final g0(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v0, v1, v2, p1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->p(Lׅ/d51;IF)Z

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter p1

    .line 12
    :try_start_0
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/s;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    monitor-exit p1

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    monitor-exit p1

    .line 21
    throw v0
.end method

.method public final getBooleanState(I)Z
    .locals 3

    .line 1
    const v0, 0x7f0d05af

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, Lׅ/t11;->n:Z

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    const v0, 0x7f0d05b3

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-ne p1, v0, :cond_2

    .line 15
    .line 16
    invoke-virtual {p0}, Lׅ/t11;->р()Lׅ/w82;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, Lׅ/w82;->o:Lׅ/w82;

    .line 21
    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    return v2

    .line 25
    :cond_1
    return v1

    .line 26
    :cond_2
    const v0, 0x7f0d0108

    .line 27
    .line 28
    .line 29
    if-ne p1, v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {p0}, Lׅ/t11;->b()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :cond_3
    const v0, 0x7f0d010a

    .line 37
    .line 38
    .line 39
    if-ne p1, v0, :cond_4

    .line 40
    .line 41
    invoke-virtual {p0}, Lׅ/t11;->g()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1

    .line 46
    :cond_4
    const v0, 0x7f0d058c

    .line 47
    .line 48
    .line 49
    if-ne p1, v0, :cond_5

    .line 50
    .line 51
    invoke-virtual {p0}, Lׅ/t11;->с()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    return p1

    .line 56
    :cond_5
    const v0, 0x7f0d0109

    .line 57
    .line 58
    .line 59
    if-ne p1, v0, :cond_6

    .line 60
    .line 61
    invoke-virtual {p0}, Lׅ/t11;->j()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    return p1

    .line 66
    :cond_6
    const v0, 0x7f0d010b

    .line 67
    .line 68
    .line 69
    if-ne p1, v0, :cond_8

    .line 70
    .line 71
    iget-boolean p1, p0, Lׅ/t11;->n:Z

    .line 72
    .line 73
    if-eqz p1, :cond_7

    .line 74
    .line 75
    iget-object p1, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 76
    .line 77
    iget-boolean p1, p1, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 78
    .line 79
    if-eqz p1, :cond_7

    .line 80
    .line 81
    return v2

    .line 82
    :cond_7
    return v1

    .line 83
    :cond_8
    const v0, 0x7f0d03f6

    .line 84
    .line 85
    .line 86
    if-ne p1, v0, :cond_9

    .line 87
    .line 88
    iget-boolean p1, p0, Lׅ/t11;->n:Z

    .line 89
    .line 90
    if-eqz p1, :cond_19

    .line 91
    .line 92
    iget-object p1, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 93
    .line 94
    invoke-virtual {p1, v2}, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->О(Z)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_19

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_9
    const v0, 0x7f0d03f7

    .line 102
    .line 103
    .line 104
    if-ne p1, v0, :cond_a

    .line 105
    .line 106
    iget-boolean p1, p0, Lׅ/t11;->n:Z

    .line 107
    .line 108
    if-eqz p1, :cond_19

    .line 109
    .line 110
    iget-object p1, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 111
    .line 112
    invoke-virtual {p1, v1}, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->О(Z)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_19

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_a
    const v0, 0x7f0d010c

    .line 120
    .line 121
    .line 122
    if-ne p1, v0, :cond_b

    .line 123
    .line 124
    invoke-virtual {p0}, Lׅ/t11;->h()Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    return p1

    .line 129
    :cond_b
    const v0, 0x7f0d0110

    .line 130
    .line 131
    .line 132
    if-ne p1, v0, :cond_c

    .line 133
    .line 134
    invoke-static {}, Lׅ/xx;->B()I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-ne p1, v2, :cond_19

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_c
    const v0, 0x7f0d0111

    .line 142
    .line 143
    .line 144
    if-ne p1, v0, :cond_e

    .line 145
    .line 146
    sget-object p1, Lׅ/p20;->q:Lׅ/mt1;

    .line 147
    .line 148
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 149
    .line 150
    if-eqz p1, :cond_d

    .line 151
    .line 152
    invoke-static {}, Lׅ/xx;->B()I

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    if-eqz p1, :cond_d

    .line 157
    .line 158
    return v2

    .line 159
    :cond_d
    return v1

    .line 160
    :cond_e
    const v0, 0x7f0d010d

    .line 161
    .line 162
    .line 163
    if-ne p1, v0, :cond_10

    .line 164
    .line 165
    iget-boolean p1, p0, Lׅ/t11;->n:Z

    .line 166
    .line 167
    if-eqz p1, :cond_f

    .line 168
    .line 169
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 170
    .line 171
    iget-boolean p1, p1, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 172
    .line 173
    if-eqz p1, :cond_f

    .line 174
    .line 175
    return v2

    .line 176
    :cond_f
    return v1

    .line 177
    :cond_10
    const v0, 0x7f0d0114

    .line 178
    .line 179
    .line 180
    if-ne p1, v0, :cond_11

    .line 181
    .line 182
    :goto_0
    return v2

    .line 183
    :cond_11
    const v0, 0x7f0d0115

    .line 184
    .line 185
    .line 186
    if-ne p1, v0, :cond_12

    .line 187
    .line 188
    invoke-virtual {p0}, Lׅ/t11;->i()Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    return p1

    .line 193
    :cond_12
    const v0, 0x7f0d0431

    .line 194
    .line 195
    .line 196
    if-ne p1, v0, :cond_13

    .line 197
    .line 198
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 199
    .line 200
    iget-object v0, p1, Lׅ/s;->X:Ljava/lang/Object;

    .line 201
    .line 202
    monitor-enter v0

    .line 203
    :try_start_0
    iget-object p1, p1, Lׅ/s;->у:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast p1, Lׅ/lq;

    .line 206
    .line 207
    iget-boolean p1, p1, Lׅ/lq;->А:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 208
    .line 209
    monitor-exit v0

    .line 210
    return p1

    .line 211
    :catchall_0
    move-exception p1

    .line 212
    monitor-exit v0

    .line 213
    throw p1

    .line 214
    :cond_13
    const v0, 0x7f0d0556

    .line 215
    .line 216
    .line 217
    if-ne p1, v0, :cond_14

    .line 218
    .line 219
    invoke-virtual {p0}, Lׅ/t11;->e()Z

    .line 220
    .line 221
    .line 222
    move-result p1

    .line 223
    return p1

    .line 224
    :cond_14
    const v0, 0x7f0d047b

    .line 225
    .line 226
    .line 227
    if-ne p1, v0, :cond_15

    .line 228
    .line 229
    invoke-virtual {p0}, Lׅ/t11;->d()Z

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    return p1

    .line 234
    :cond_15
    const v0, 0x7f0d0555

    .line 235
    .line 236
    .line 237
    if-ne p1, v0, :cond_16

    .line 238
    .line 239
    invoke-virtual {p0}, Lׅ/t11;->a()Z

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    return p1

    .line 244
    :cond_16
    const v0, 0x7f0d058e

    .line 245
    .line 246
    .line 247
    if-ne p1, v0, :cond_17

    .line 248
    .line 249
    iget-object p1, p0, Lׅ/t11;->H:Lׅ/ju;

    .line 250
    .line 251
    iget-object p1, p1, Lׅ/ju;->С:Lׅ/u82;

    .line 252
    .line 253
    instance-of p1, p1, Lׅ/iv;

    .line 254
    .line 255
    return p1

    .line 256
    :cond_17
    const v0, 0x7f0d05a4

    .line 257
    .line 258
    .line 259
    if-ne p1, v0, :cond_18

    .line 260
    .line 261
    invoke-virtual {p0}, Lׅ/t11;->f()Z

    .line 262
    .line 263
    .line 264
    move-result p1

    .line 265
    return p1

    .line 266
    :cond_18
    const v0, 0x7f0d058b

    .line 267
    .line 268
    .line 269
    if-ne p1, v0, :cond_19

    .line 270
    .line 271
    sget-object p1, Lׅ/p20;->H:Lׅ/mt1;

    .line 272
    .line 273
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 274
    .line 275
    return p1

    .line 276
    :cond_19
    return v1
.end method

.method public final getFloatState(I)F
    .locals 2

    .line 1
    const v0, 0x7f0d0105

    .line 2
    .line 3
    .line 4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter p1

    .line 11
    :try_start_0
    iget-object v0, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 12
    .line 13
    iget v0, v0, Lׅ/iq;->A:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    sub-float/2addr v0, v1

    .line 16
    monitor-exit p1

    .line 17
    return v0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    monitor-exit p1

    .line 20
    throw v0

    .line 21
    :cond_0
    const v0, 0x7f0d0426

    .line 22
    .line 23
    .line 24
    if-ne p1, v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lׅ/t11;->у()F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_1
    const v0, 0x7f0d0106

    .line 32
    .line 33
    .line 34
    if-ne p1, v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Lׅ/t11;->х()F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1

    .line 41
    :cond_2
    const v0, 0x7f0d0107

    .line 42
    .line 43
    .line 44
    if-ne p1, v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, Lׅ/t11;->P()F

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    return p1

    .line 51
    :cond_3
    const v0, 0x7f0d0114

    .line 52
    .line 53
    .line 54
    if-ne p1, v0, :cond_4

    .line 55
    .line 56
    invoke-virtual {p0}, Lׅ/t11;->A()F

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    add-float/2addr p1, v1

    .line 61
    const/high16 v0, 0x40000000    # 2.0f

    .line 62
    .line 63
    div-float/2addr p1, v0

    .line 64
    return p1

    .line 65
    :cond_4
    const v0, 0x7f0d0116

    .line 66
    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    if-ne p1, v0, :cond_5

    .line 70
    .line 71
    iget-object p1, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 72
    .line 73
    invoke-virtual {p1, v1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    return p1

    .line 78
    :cond_5
    const v0, 0x7f0d057b

    .line 79
    .line 80
    .line 81
    if-ne p1, v0, :cond_6

    .line 82
    .line 83
    iget-object p1, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->O()F

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    return p1

    .line 90
    :cond_6
    const v0, 0x7f0d0115

    .line 91
    .line 92
    .line 93
    if-ne p1, v0, :cond_7

    .line 94
    .line 95
    invoke-virtual {p0}, Lׅ/t11;->H()F

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    return p1

    .line 100
    :cond_7
    const v0, 0x7f0d0117

    .line 101
    .line 102
    .line 103
    if-ne p1, v0, :cond_8

    .line 104
    .line 105
    iget-object p1, p0, Lׅ/t11;->H:Lׅ/ju;

    .line 106
    .line 107
    invoke-virtual {p1}, Lׅ/ju;->A()F

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    return p1

    .line 112
    :cond_8
    const v0, 0x7f0d042c

    .line 113
    .line 114
    .line 115
    if-ne p1, v0, :cond_9

    .line 116
    .line 117
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 118
    .line 119
    const/4 v0, 0x0

    .line 120
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    return p1

    .line 125
    :cond_9
    const v0, 0x7f0d011e

    .line 126
    .line 127
    .line 128
    if-ne p1, v0, :cond_a

    .line 129
    .line 130
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 131
    .line 132
    invoke-virtual {p1, v1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    return p1

    .line 137
    :cond_a
    const v0, 0x7f0d011f

    .line 138
    .line 139
    .line 140
    if-ne p1, v0, :cond_b

    .line 141
    .line 142
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 143
    .line 144
    const/4 v0, 0x2

    .line 145
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    return p1

    .line 150
    :cond_b
    const v0, 0x7f0d0120

    .line 151
    .line 152
    .line 153
    if-ne p1, v0, :cond_c

    .line 154
    .line 155
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 156
    .line 157
    const/4 v0, 0x3

    .line 158
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    return p1

    .line 163
    :cond_c
    const v0, 0x7f0d0121

    .line 164
    .line 165
    .line 166
    if-ne p1, v0, :cond_d

    .line 167
    .line 168
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 169
    .line 170
    const/4 v0, 0x4

    .line 171
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    return p1

    .line 176
    :cond_d
    const v0, 0x7f0d0122

    .line 177
    .line 178
    .line 179
    if-ne p1, v0, :cond_e

    .line 180
    .line 181
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 182
    .line 183
    const/4 v0, 0x5

    .line 184
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    return p1

    .line 189
    :cond_e
    const v0, 0x7f0d0123

    .line 190
    .line 191
    .line 192
    if-ne p1, v0, :cond_f

    .line 193
    .line 194
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 195
    .line 196
    const/4 v0, 0x6

    .line 197
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    return p1

    .line 202
    :cond_f
    const v0, 0x7f0d0124

    .line 203
    .line 204
    .line 205
    if-ne p1, v0, :cond_10

    .line 206
    .line 207
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 208
    .line 209
    const/4 v0, 0x7

    .line 210
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    return p1

    .line 215
    :cond_10
    const v0, 0x7f0d042d

    .line 216
    .line 217
    .line 218
    if-ne p1, v0, :cond_11

    .line 219
    .line 220
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 221
    .line 222
    const/16 v0, 0x8

    .line 223
    .line 224
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 225
    .line 226
    .line 227
    move-result p1

    .line 228
    return p1

    .line 229
    :cond_11
    const v0, 0x7f0d042f

    .line 230
    .line 231
    .line 232
    if-ne p1, v0, :cond_12

    .line 233
    .line 234
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 235
    .line 236
    const/16 v0, 0x9

    .line 237
    .line 238
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    return p1

    .line 243
    :cond_12
    const v0, 0x7f0d0430

    .line 244
    .line 245
    .line 246
    if-ne p1, v0, :cond_13

    .line 247
    .line 248
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 249
    .line 250
    const/16 v0, 0xa

    .line 251
    .line 252
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 253
    .line 254
    .line 255
    move-result p1

    .line 256
    return p1

    .line 257
    :cond_13
    const/4 p1, 0x0

    .line 258
    return p1
.end method

.method public final getIntState(I)I
    .locals 3

    .line 1
    const v0, 0x7f0d05af

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    iget-boolean p1, p0, Lׅ/t11;->n:Z

    .line 9
    .line 10
    if-eqz p1, :cond_14

    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :cond_0
    const v0, 0x7f0d05b3

    .line 15
    .line 16
    .line 17
    if-ne p1, v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0}, Lׅ/t11;->р()Lׅ/w82;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Lׅ/w82;->o:Lׅ/w82;

    .line 24
    .line 25
    if-eq p1, v0, :cond_1

    .line 26
    .line 27
    return v2

    .line 28
    :cond_1
    return v1

    .line 29
    :cond_2
    const v0, 0x7f0d0108

    .line 30
    .line 31
    .line 32
    if-ne p1, v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lׅ/t11;->b()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_14

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    const v0, 0x7f0d0109

    .line 42
    .line 43
    .line 44
    if-ne p1, v0, :cond_4

    .line 45
    .line 46
    invoke-virtual {p0}, Lׅ/t11;->j()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_14

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    const v0, 0x7f0d010d

    .line 54
    .line 55
    .line 56
    if-ne p1, v0, :cond_6

    .line 57
    .line 58
    iget-boolean p1, p0, Lׅ/t11;->n:Z

    .line 59
    .line 60
    if-eqz p1, :cond_5

    .line 61
    .line 62
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 63
    .line 64
    iget-boolean p1, p1, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 65
    .line 66
    if-eqz p1, :cond_5

    .line 67
    .line 68
    return v2

    .line 69
    :cond_5
    return v1

    .line 70
    :cond_6
    const v0, 0x7f0d010b

    .line 71
    .line 72
    .line 73
    if-ne p1, v0, :cond_8

    .line 74
    .line 75
    iget-boolean p1, p0, Lׅ/t11;->n:Z

    .line 76
    .line 77
    if-eqz p1, :cond_7

    .line 78
    .line 79
    iget-object p1, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 80
    .line 81
    iget-boolean p1, p1, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 82
    .line 83
    if-eqz p1, :cond_7

    .line 84
    .line 85
    return v2

    .line 86
    :cond_7
    return v1

    .line 87
    :cond_8
    const v0, 0x7f0d0111

    .line 88
    .line 89
    .line 90
    if-ne p1, v0, :cond_9

    .line 91
    .line 92
    sget-object p1, Lׅ/p20;->q:Lׅ/mt1;

    .line 93
    .line 94
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 95
    .line 96
    if-eqz p1, :cond_14

    .line 97
    .line 98
    invoke-static {}, Lׅ/xx;->B()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_14

    .line 103
    .line 104
    return v2

    .line 105
    :cond_9
    const v0, 0x7f0d058c

    .line 106
    .line 107
    .line 108
    if-ne p1, v0, :cond_a

    .line 109
    .line 110
    invoke-virtual {p0}, Lׅ/t11;->с()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_14

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_a
    const v0, 0x7f0d0114

    .line 118
    .line 119
    .line 120
    if-ne p1, v0, :cond_b

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_b
    const v0, 0x7f0d058b

    .line 124
    .line 125
    .line 126
    if-ne p1, v0, :cond_c

    .line 127
    .line 128
    sget-object p1, Lׅ/p20;->H:Lׅ/mt1;

    .line 129
    .line 130
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 131
    .line 132
    if-eqz p1, :cond_14

    .line 133
    .line 134
    :goto_0
    return v2

    .line 135
    :cond_c
    const v0, 0x7f0d0125

    .line 136
    .line 137
    .line 138
    if-ne p1, v0, :cond_d

    .line 139
    .line 140
    iget-object p1, p0, Lׅ/t11;->l:Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;

    .line 141
    .line 142
    iget p1, p1, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->x:I

    .line 143
    .line 144
    return p1

    .line 145
    :cond_d
    const v0, 0x7f0d0126

    .line 146
    .line 147
    .line 148
    if-ne p1, v0, :cond_e

    .line 149
    .line 150
    iget-object p1, p0, Lׅ/t11;->l:Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;

    .line 151
    .line 152
    iget p1, p1, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->K:I

    .line 153
    .line 154
    return p1

    .line 155
    :cond_e
    const v0, 0x7f0d0127

    .line 156
    .line 157
    .line 158
    if-ne p1, v0, :cond_10

    .line 159
    .line 160
    iget-object p1, p0, Lׅ/t11;->h:Lׅ/m31;

    .line 161
    .line 162
    iget p1, p1, Lׅ/m31;->y:I

    .line 163
    .line 164
    if-eq p1, v2, :cond_f

    .line 165
    .line 166
    const/4 v0, 0x6

    .line 167
    if-ne p1, v0, :cond_14

    .line 168
    .line 169
    :cond_f
    iget-object p1, p0, Lׅ/t11;->l:Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;

    .line 170
    .line 171
    iget p1, p1, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->y:I

    .line 172
    .line 173
    return p1

    .line 174
    :cond_10
    const v0, 0x7f0d012a

    .line 175
    .line 176
    .line 177
    if-ne p1, v0, :cond_11

    .line 178
    .line 179
    sget-object p1, Lׅ/p20;->f:Lׅ/pt1;

    .line 180
    .line 181
    iget p1, p1, Lׅ/zf0;->А:I

    .line 182
    .line 183
    return p1

    .line 184
    :cond_11
    const v0, 0x7f0d0428

    .line 185
    .line 186
    .line 187
    if-ne p1, v0, :cond_12

    .line 188
    .line 189
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 190
    .line 191
    iget-object v0, p1, Lׅ/s;->X:Ljava/lang/Object;

    .line 192
    .line 193
    monitor-enter v0

    .line 194
    :try_start_0
    iget-object p1, p1, Lׅ/s;->y:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast p1, Lׅ/mq;

    .line 197
    .line 198
    iget p1, p1, Lׅ/mq;->х:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 199
    .line 200
    monitor-exit v0

    .line 201
    return p1

    .line 202
    :catchall_0
    move-exception p1

    .line 203
    monitor-exit v0

    .line 204
    throw p1

    .line 205
    :cond_12
    const v0, 0x7f0d0429

    .line 206
    .line 207
    .line 208
    if-ne p1, v0, :cond_13

    .line 209
    .line 210
    invoke-virtual {p0}, Lׅ/t11;->X()I

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    return p1

    .line 215
    :cond_13
    const v0, 0x7f0d0557

    .line 216
    .line 217
    .line 218
    if-ne p1, v0, :cond_14

    .line 219
    .line 220
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 221
    .line 222
    invoke-virtual {p1}, Lׅ/s;->P()I

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    return p1

    .line 227
    :cond_14
    return v1
.end method

.method public final getLongState(I)J
    .locals 2

    .line 1
    const v0, 0x7f0d0119

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/s;->H()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0

    .line 13
    :cond_0
    const v0, 0x7f0d011c

    .line 14
    .line 15
    .line 16
    if-ne p1, v0, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 19
    .line 20
    monitor-enter p1

    .line 21
    :try_start_0
    iget-object v0, p1, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/yi1;

    .line 22
    .line 23
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-wide v0, v0, Lׅ/yi1;->B:J

    .line 27
    .line 28
    return-wide v0

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw v0

    .line 32
    :cond_1
    const-wide/16 v0, 0x0

    .line 33
    .line 34
    return-wide v0
.end method

.method public final getObjectState(I)Ljava/lang/Object;
    .locals 5

    .line 1
    const v0, 0x7f0d046b

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    sget-object p1, Lcom/maxmpz/dsp/data/Band;->H:Lׅ/gq;

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    const v0, 0x7f0d046c

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    sget-object p1, Lcom/maxmpz/dsp/data/Band;->Н:Lׅ/sq;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_1
    const v0, 0x7f0d0117

    .line 18
    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    iget-object p1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/hq;->К:Lׅ/v82;

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_2
    const v0, 0x7f0d047a

    .line 28
    .line 29
    .line 30
    if-ne p1, v0, :cond_4

    .line 31
    .line 32
    iget-object p1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 33
    .line 34
    monitor-enter p1

    .line 35
    :try_start_0
    iget-object v0, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 36
    .line 37
    iget-object v0, v0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 38
    .line 39
    array-length v1, v0

    .line 40
    add-int/lit8 v1, v1, -0x2

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    new-array v3, v1, [Lcom/maxmpz/dsp/data/Band;

    .line 48
    .line 49
    :goto_0
    if-ge v2, v1, :cond_3

    .line 50
    .line 51
    add-int/lit8 v4, v2, 0x2

    .line 52
    .line 53
    aget-object v4, v0, v4

    .line 54
    .line 55
    aput-object v4, v3, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    add-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    monitor-exit p1

    .line 61
    goto :goto_1

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    monitor-exit p1

    .line 64
    throw v0

    .line 65
    :cond_4
    const v0, 0x7f0d0484

    .line 66
    .line 67
    .line 68
    if-ne p1, v0, :cond_5

    .line 69
    .line 70
    invoke-virtual {p0}, Lׅ/t11;->Р()[Lcom/maxmpz/dsp/data/Band;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    goto :goto_1

    .line 75
    :cond_5
    const v0, 0x7f0d011a

    .line 76
    .line 77
    .line 78
    if-ne p1, v0, :cond_6

    .line 79
    .line 80
    invoke-virtual {p0}, Lׅ/t11;->Х()Lׅ/r71;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    goto :goto_1

    .line 85
    :cond_6
    const v0, 0x7f0d05b4

    .line 86
    .line 87
    .line 88
    if-ne p1, v0, :cond_7

    .line 89
    .line 90
    invoke-virtual {p0}, Lׅ/t11;->р()Lׅ/w82;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    goto :goto_1

    .line 95
    :cond_7
    const/4 v3, 0x0

    .line 96
    :goto_1
    return-object v3
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/t11;->X:I

    .line 2
    .line 3
    return v0
.end method

.method public final getStateMsgBus()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 4

    .line 1
    const v0, 0x7f0d0118

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/t11;->x()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :cond_0
    const v0, 0x7f0d042a

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 17
    .line 18
    iget-object v0, p1, Lׅ/s;->X:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter v0

    .line 21
    :try_start_0
    iget-object p1, p1, Lׅ/s;->у:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p1, Lׅ/lq;

    .line 24
    .line 25
    iget-object p1, p1, Lׅ/lq;->A:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    monitor-exit v0

    .line 28
    return-object p1

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    monitor-exit v0

    .line 31
    throw p1

    .line 32
    :cond_1
    const v0, 0x7f0d011b

    .line 33
    .line 34
    .line 35
    if-ne p1, v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lׅ/t11;->К()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_2
    const v0, 0x7f0d011d

    .line 43
    .line 44
    .line 45
    if-ne p1, v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0}, Lׅ/t11;->K()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_3
    const v0, 0x7f0d0128

    .line 53
    .line 54
    .line 55
    if-ne p1, v0, :cond_4

    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    invoke-virtual {p0, p1}, Lׅ/t11;->Н(Z)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :cond_4
    const/4 v0, 0x1

    .line 64
    const v1, 0x7f0d0129

    .line 65
    .line 66
    .line 67
    if-ne p1, v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lׅ/t11;->Н(Z)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :cond_5
    const v2, 0x7f0d012b

    .line 75
    .line 76
    .line 77
    const v3, 0x7f0d00bf

    .line 78
    .line 79
    .line 80
    if-ne p1, v2, :cond_7

    .line 81
    .line 82
    iget-object p1, p0, Lׅ/t11;->m:Lcom/maxmpz/widget/StateBus;

    .line 83
    .line 84
    invoke-interface {p1, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-nez p1, :cond_6

    .line 89
    .line 90
    const-string p1, ""

    .line 91
    .line 92
    :cond_6
    return-object p1

    .line 93
    :cond_7
    const v2, 0x7f0d012c

    .line 94
    .line 95
    .line 96
    if-ne p1, v2, :cond_b

    .line 97
    .line 98
    sget-object p1, Lׅ/q20;->c:Lׅ/ci0;

    .line 99
    .line 100
    iget p1, p1, Lׅ/zf0;->А:I

    .line 101
    .line 102
    if-ne p1, v1, :cond_8

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lׅ/t11;->Н(Z)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    return-object p1

    .line 109
    :cond_8
    if-ne p1, v3, :cond_a

    .line 110
    .line 111
    iget-object p1, p0, Lׅ/t11;->m:Lcom/maxmpz/widget/StateBus;

    .line 112
    .line 113
    invoke-interface {p1, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-nez p1, :cond_9

    .line 118
    .line 119
    const-string p1, ""

    .line 120
    .line 121
    :cond_9
    return-object p1

    .line 122
    :cond_a
    invoke-virtual {p0, v0}, Lׅ/t11;->Н(Z)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    return-object p1

    .line 127
    :cond_b
    const/4 p1, 0x0

    .line 128
    return-object p1
.end method

.method public final h()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/hq;->у:[Lׅ/xw;

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    aget-object v1, v1, v2

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget v1, v1, Lׅ/xw;->X:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    monitor-exit v0

    .line 24
    return v2

    .line 25
    :goto_1
    monitor-exit v0

    .line 26
    throw v1
.end method

.method public final h0(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->р(Lׅ/d51;Z)Z

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter p1

    .line 11
    :try_start_0
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/s;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    monitor-exit p1

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    monitor-exit p1

    .line 20
    throw v0
.end method

.method public final i()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/hq;->у:[Lׅ/xw;

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    aget-object v1, v1, v2

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget v1, v1, Lׅ/xw;->x:F

    .line 14
    .line 15
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    const/4 v2, 0x0

    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Float;F)Z

    .line 25
    .line 26
    .line 27
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    xor-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    monitor-exit v0

    .line 31
    return v1

    .line 32
    :goto_1
    monitor-exit v0

    .line 33
    throw v1
.end method

.method public final i0(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :try_start_0
    iput-boolean v1, p0, Lׅ/t11;->р:Z

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    iget-boolean v1, p0, Lׅ/t11;->p:Z

    .line 13
    .line 14
    if-eq v1, p1, :cond_3

    .line 15
    .line 16
    iput-boolean p1, p0, Lׅ/t11;->p:Z

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 19
    .line 20
    invoke-virtual {v1}, Lׅ/s;->f()V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 24
    .line 25
    iget-object v1, v1, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 26
    .line 27
    iget-boolean v2, v1, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 28
    .line 29
    if-eq v2, p1, :cond_1

    .line 30
    .line 31
    iput-boolean p1, v1, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 37
    .line 38
    iget-object v1, v1, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 39
    .line 40
    iget-boolean v2, v1, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 41
    .line 42
    if-eq v2, p1, :cond_2

    .line 43
    .line 44
    iput-boolean p1, v1, Lcom/maxmpz/dsp/data/Band;->y:Z

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/maxmpz/dsp/data/Band;->Х()V

    .line 47
    .line 48
    .line 49
    :cond_2
    const/high16 p1, 0x100000

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lׅ/t11;->m(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    :cond_3
    monitor-exit v0

    .line 55
    return-void

    .line 56
    :goto_1
    monitor-exit v0

    .line 57
    throw p1
.end method

.method public final j()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lׅ/t11;->n:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-boolean v1, p0, Lׅ/t11;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    monitor-exit v0

    .line 18
    return v1

    .line 19
    :goto_1
    monitor-exit v0

    .line 20
    throw v1
.end method

.method public final j0(F)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    invoke-virtual {p0, v1, p1}, Lׅ/t11;->Q(IF)Z

    .line 6
    .line 7
    .line 8
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    monitor-exit v0

    .line 10
    return p1

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit v0

    .line 13
    throw p1
.end method

.method public final k(Lׅ/m22;ILjava/lang/String;Z)V
    .locals 13

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/m22;->P()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    iget-wide v2, p1, Lׅ/m22;->В:J

    .line 12
    .line 13
    if-eqz p4, :cond_0

    .line 14
    .line 15
    :goto_0
    move-wide v6, v0

    .line 16
    move-wide v10, v2

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-wide v0, p1, Lׅ/m22;->h:J

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const-wide/16 v2, -0x3

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_1
    iget-object v4, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 25
    .line 26
    const/4 v12, 0x0

    .line 27
    move v8, p2

    .line 28
    move-object/from16 v9, p3

    .line 29
    .line 30
    move/from16 v5, p4

    .line 31
    .line 32
    invoke-static/range {v4 .. v12}, Lׅ/s;->C(Lׅ/s;ZJILjava/lang/String;JZ)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final k0()V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x1

    .line 8
    if-lt v1, v2, :cond_0

    .line 9
    .line 10
    array-length v1, v0

    .line 11
    sub-int/2addr v1, v3

    .line 12
    aget-object v0, v0, v1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-eqz v0, :cond_6

    .line 17
    .line 18
    iget v0, v0, Lcom/maxmpz/dsp/data/Band;->у:I

    .line 19
    .line 20
    iget-object v1, p0, Lׅ/t11;->a:Lׅ/go;

    .line 21
    .line 22
    invoke-virtual {v1}, Lׅ/go;->Х()[I

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_6

    .line 27
    .line 28
    array-length v4, v2

    .line 29
    if-lez v4, :cond_6

    .line 30
    .line 31
    array-length v4, v2

    .line 32
    const/4 v5, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    :goto_1
    if-ge v6, v4, :cond_6

    .line 35
    .line 36
    aget v7, v2, v6

    .line 37
    .line 38
    if-nez v7, :cond_1

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_1
    if-ne v7, v3, :cond_2

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/high16 v8, -0x1000000

    .line 46
    .line 47
    and-int v9, v7, v8

    .line 48
    .line 49
    if-nez v9, :cond_3

    .line 50
    .line 51
    or-int/2addr v7, v8

    .line 52
    :cond_3
    :goto_2
    if-ne v7, v0, :cond_5

    .line 53
    .line 54
    add-int/2addr v6, v3

    .line 55
    array-length v0, v2

    .line 56
    if-ne v6, v0, :cond_4

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    :cond_4
    iput v6, v1, Lׅ/go;->А:I

    .line 60
    .line 61
    iput v5, v1, Lׅ/go;->A:I

    .line 62
    .line 63
    invoke-virtual {v1}, Lׅ/go;->X()I

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    :goto_3
    add-int/lit8 v6, v6, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_6
    return-void
.end method

.method public final l(J)V
    .locals 12

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/s;->H()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    cmp-long v2, v0, p1

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-wide/16 v9, 0x0

    .line 19
    .line 20
    const/4 v11, 0x0

    .line 21
    iget-object v3, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/16 v7, 0xff

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    move-wide v5, p1

    .line 28
    invoke-static/range {v3 .. v11}, Lׅ/s;->C(Lׅ/s;ZJILjava/lang/String;JZ)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public final l0(Lׅ/m31;)V
    .locals 8

    .line 1
    iget-object v1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iput-object p1, p0, Lׅ/t11;->h:Lׅ/m31;

    .line 5
    .line 6
    iget-wide v2, p1, Lׅ/m31;->В:J

    .line 7
    .line 8
    const-wide/32 v4, 0x8000000

    .line 9
    .line 10
    .line 11
    and-long/2addr v2, v4

    .line 12
    const-wide/16 v4, 0x0

    .line 13
    .line 14
    cmp-long p1, v2, v4

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, p0, Lׅ/t11;->n:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lׅ/t11;->О()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    monitor-exit v1

    .line 27
    iget-object v3, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 28
    .line 29
    iget-boolean v0, v3, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->p:Z

    .line 30
    .line 31
    if-eq v0, p1, :cond_1

    .line 32
    .line 33
    iput-boolean p1, v3, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->p:Z

    .line 34
    .line 35
    iget-boolean p1, v3, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-object v2, v3, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->р:Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    const v4, 0x7f0d0313

    .line 44
    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object p1, v0

    .line 53
    monitor-exit v1

    .line 54
    throw p1
.end method

.method public final m(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/iq;->K()V

    .line 4
    .line 5
    .line 6
    const/high16 v0, 0x200000

    .line 7
    .line 8
    or-int/2addr p1, v0

    .line 9
    invoke-virtual {p0, p1}, Lׅ/t11;->s(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final n()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/t11;->B:Landroid/content/Context;

    .line 2
    .line 3
    sget v1, Lׅ/xx;->В:I

    .line 4
    .line 5
    const-class v1, Lׅ/xx;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    sget-object v2, Lׅ/xx;->B:[Lׅ/ud;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    aget-object v2, v2, v3

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, v0}, Lׅ/ud;->B(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    monitor-exit v1

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method

.method public final o(Z[J)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/t11;->x:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v2

    .line 8
    :try_start_0
    iget-object v3, v1, Lׅ/t11;->P:Lׅ/hq;

    .line 9
    .line 10
    invoke-virtual {v3}, Lׅ/iq;->К()Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x0

    .line 15
    if-nez v4, :cond_1

    .line 16
    .line 17
    :cond_0
    const/4 v8, 0x0

    .line 18
    goto :goto_5

    .line 19
    :cond_1
    iget-object v3, v3, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 20
    .line 21
    array-length v4, v3

    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    :goto_0
    const/4 v8, 0x1

    .line 25
    if-ge v6, v4, :cond_7

    .line 26
    .line 27
    aget-object v9, v3, v6

    .line 28
    .line 29
    iget-boolean v10, v9, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 30
    .line 31
    if-eqz v10, :cond_5

    .line 32
    .line 33
    iget v10, v9, Lcom/maxmpz/dsp/data/Band;->Х:I

    .line 34
    .line 35
    int-to-long v10, v10

    .line 36
    array-length v12, v0

    .line 37
    const/4 v13, 0x0

    .line 38
    :goto_1
    if-ge v13, v12, :cond_3

    .line 39
    .line 40
    aget-wide v14, v0, v13

    .line 41
    .line 42
    cmp-long v16, v10, v14

    .line 43
    .line 44
    if-nez v16, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    add-int/lit8 v13, v13, 0x1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const/4 v13, -0x1

    .line 51
    :goto_2
    if-ltz v13, :cond_4

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/4 v8, 0x0

    .line 55
    :goto_3
    if-eqz v8, :cond_5

    .line 56
    .line 57
    move/from16 v8, p1

    .line 58
    .line 59
    invoke-virtual {v9, v8}, Lcom/maxmpz/dsp/data/Band;->К(Z)Z

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    if-eqz v9, :cond_6

    .line 64
    .line 65
    add-int/lit8 v7, v7, 0x1

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_5
    move/from16 v8, p1

    .line 69
    .line 70
    :cond_6
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_7
    if-lez v7, :cond_0

    .line 74
    .line 75
    :goto_5
    if-eqz v8, :cond_8

    .line 76
    .line 77
    iget-object v0, v1, Lׅ/t11;->Р:Lׅ/s;

    .line 78
    .line 79
    invoke-virtual {v0, v5}, Lׅ/s;->e(Z)V

    .line 80
    .line 81
    .line 82
    iget-object v0, v1, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 83
    .line 84
    const v3, 0x7f0d00f3

    .line 85
    .line 86
    .line 87
    invoke-interface {v0, v3, v5, v5, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    .line 90
    goto :goto_6

    .line 91
    :catchall_0
    move-exception v0

    .line 92
    goto :goto_7

    .line 93
    :cond_8
    :goto_6
    monitor-exit v2

    .line 94
    return-void

    .line 95
    :goto_7
    monitor-exit v2

    .line 96
    throw v0
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 15

    .line 1
    move/from16 v0, p2

    .line 2
    .line 3
    move/from16 v3, p3

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    const v4, 0x7f0d00fa

    .line 8
    .line 9
    .line 10
    const/4 v5, 0x6

    .line 11
    const/4 v6, 0x4

    .line 12
    const/4 v7, 0x5

    .line 13
    const/4 v8, 0x3

    .line 14
    const/4 v9, 0x0

    .line 15
    const/high16 v10, 0x3f000000    # 0.5f

    .line 16
    .line 17
    const/high16 v11, 0x3f800000    # 1.0f

    .line 18
    .line 19
    const/4 v12, 0x0

    .line 20
    const/4 v13, 0x1

    .line 21
    if-ne v0, v4, :cond_2e

    .line 22
    .line 23
    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result v14

    .line 27
    const v0, 0x7f0d0105

    .line 28
    .line 29
    .line 30
    if-ne v3, v0, :cond_0

    .line 31
    .line 32
    add-float/2addr v14, v11

    .line 33
    invoke-virtual {p0, v14}, Lׅ/t11;->c0(F)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_52

    .line 38
    .line 39
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    const v2, 0x7f0d00f6

    .line 42
    .line 43
    .line 44
    move-object v5, p0

    .line 45
    move-object v1, p0

    .line 46
    move/from16 v4, p4

    .line 47
    .line 48
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    const v0, 0x7f0d0106

    .line 53
    .line 54
    .line 55
    if-ne v3, v0, :cond_1

    .line 56
    .line 57
    iget-object v2, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 58
    .line 59
    monitor-enter v2

    .line 60
    :try_start_0
    invoke-virtual {p0, v12, v14}, Lׅ/t11;->Q(IF)Z

    .line 61
    .line 62
    .line 63
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    monitor-exit v2

    .line 65
    if-eqz v0, :cond_52

    .line 66
    .line 67
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 68
    .line 69
    const v2, 0x7f0d00f6

    .line 70
    .line 71
    .line 72
    move-object v5, p0

    .line 73
    move-object v1, p0

    .line 74
    move/from16 v4, p4

    .line 75
    .line 76
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    monitor-exit v2

    .line 82
    throw v0

    .line 83
    :cond_1
    const v0, 0x7f0d0107

    .line 84
    .line 85
    .line 86
    if-ne v3, v0, :cond_2

    .line 87
    .line 88
    invoke-virtual {p0, v14}, Lׅ/t11;->j0(F)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_52

    .line 93
    .line 94
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 95
    .line 96
    const v2, 0x7f0d00f6

    .line 97
    .line 98
    .line 99
    move-object v5, p0

    .line 100
    move-object v1, p0

    .line 101
    move/from16 v4, p4

    .line 102
    .line 103
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_2
    const v0, 0x7f0d0114

    .line 108
    .line 109
    .line 110
    if-ne v3, v0, :cond_4

    .line 111
    .line 112
    invoke-virtual {p0}, Lׅ/t11;->A()F

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    add-float/2addr v0, v11

    .line 117
    const/high16 v2, 0x40000000    # 2.0f

    .line 118
    .line 119
    div-float v6, v0, v2

    .line 120
    .line 121
    mul-float v2, v2, v14

    .line 122
    .line 123
    sub-float/2addr v2, v11

    .line 124
    invoke-virtual {p0, v2}, Lׅ/t11;->I(F)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_52

    .line 129
    .line 130
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 131
    .line 132
    const v2, 0x7f0d00f6

    .line 133
    .line 134
    .line 135
    move-object v5, p0

    .line 136
    move-object v1, p0

    .line 137
    move/from16 v4, p4

    .line 138
    .line 139
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    cmpg-float v0, v14, v10

    .line 143
    .line 144
    if-nez v0, :cond_3

    .line 145
    .line 146
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 147
    .line 148
    const v3, 0x7f0d010e

    .line 149
    .line 150
    .line 151
    const/4 v4, 0x0

    .line 152
    const v2, 0x7f0d00f7

    .line 153
    .line 154
    .line 155
    move-object v5, p0

    .line 156
    move-object v1, p0

    .line 157
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_3
    cmpg-float v0, v6, v10

    .line 162
    .line 163
    if-nez v0, :cond_52

    .line 164
    .line 165
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 166
    .line 167
    const v3, 0x7f0d010e

    .line 168
    .line 169
    .line 170
    const/4 v4, 0x1

    .line 171
    const v2, 0x7f0d00f7

    .line 172
    .line 173
    .line 174
    move-object v5, p0

    .line 175
    move-object v1, p0

    .line 176
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_4
    const v0, 0x7f0d0115

    .line 181
    .line 182
    .line 183
    const/4 v10, 0x0

    .line 184
    if-ne v3, v0, :cond_6

    .line 185
    .line 186
    invoke-virtual {p0}, Lׅ/t11;->H()F

    .line 187
    .line 188
    .line 189
    move-result v6

    .line 190
    invoke-virtual {p0, v14}, Lׅ/t11;->f0(F)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_52

    .line 195
    .line 196
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 197
    .line 198
    const v2, 0x7f0d00f6

    .line 199
    .line 200
    .line 201
    move-object v5, p0

    .line 202
    move-object v1, p0

    .line 203
    move/from16 v4, p4

    .line 204
    .line 205
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    cmpg-float v0, v14, v10

    .line 209
    .line 210
    if-nez v0, :cond_5

    .line 211
    .line 212
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 213
    .line 214
    const v3, 0x7f0d010f

    .line 215
    .line 216
    .line 217
    const/4 v4, 0x0

    .line 218
    const v2, 0x7f0d00f7

    .line 219
    .line 220
    .line 221
    move-object v5, p0

    .line 222
    move-object v1, p0

    .line 223
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    return-void

    .line 227
    :cond_5
    cmpg-float v0, v6, v10

    .line 228
    .line 229
    if-nez v0, :cond_52

    .line 230
    .line 231
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 232
    .line 233
    const v3, 0x7f0d010f

    .line 234
    .line 235
    .line 236
    const/4 v4, 0x1

    .line 237
    const v2, 0x7f0d00f7

    .line 238
    .line 239
    .line 240
    move-object v5, p0

    .line 241
    move-object v1, p0

    .line 242
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :cond_6
    const v0, 0x7f0d0116

    .line 247
    .line 248
    .line 249
    if-ne v3, v0, :cond_b

    .line 250
    .line 251
    iget-object v0, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 252
    .line 253
    invoke-virtual {v0, v13}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 254
    .line 255
    .line 256
    move-result v6

    .line 257
    invoke-virtual {p0, v14}, Lׅ/t11;->g0(F)V

    .line 258
    .line 259
    .line 260
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 261
    .line 262
    const v2, 0x7f0d00f6

    .line 263
    .line 264
    .line 265
    move-object v5, p0

    .line 266
    move-object v1, p0

    .line 267
    move/from16 v4, p4

    .line 268
    .line 269
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    cmpl-float v0, v6, v10

    .line 273
    .line 274
    if-lez v0, :cond_7

    .line 275
    .line 276
    cmpg-float v0, v14, v10

    .line 277
    .line 278
    if-lez v0, :cond_a

    .line 279
    .line 280
    :cond_7
    cmpg-float v0, v6, v11

    .line 281
    .line 282
    if-gez v0, :cond_8

    .line 283
    .line 284
    cmpl-float v2, v14, v11

    .line 285
    .line 286
    if-gez v2, :cond_a

    .line 287
    .line 288
    :cond_8
    cmpg-float v2, v6, v10

    .line 289
    .line 290
    if-nez v2, :cond_9

    .line 291
    .line 292
    cmpl-float v2, v14, v10

    .line 293
    .line 294
    if-gtz v2, :cond_a

    .line 295
    .line 296
    :cond_9
    if-nez v0, :cond_52

    .line 297
    .line 298
    cmpg-float v0, v14, v11

    .line 299
    .line 300
    if-gez v0, :cond_52

    .line 301
    .line 302
    :cond_a
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 303
    .line 304
    const/4 v4, 0x0

    .line 305
    const/4 v5, 0x0

    .line 306
    const v2, 0x7f0d03f4

    .line 307
    .line 308
    .line 309
    const/4 v3, 0x0

    .line 310
    move-object v1, p0

    .line 311
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :cond_b
    const v0, 0x7f0d0117

    .line 316
    .line 317
    .line 318
    if-ne v3, v0, :cond_c

    .line 319
    .line 320
    iget-object v0, p0, Lׅ/t11;->H:Lׅ/ju;

    .line 321
    .line 322
    iget-object v2, v0, Lׅ/ju;->C:Lׅ/h11;

    .line 323
    .line 324
    new-instance v4, Lׅ/fu;

    .line 325
    .line 326
    const/16 v5, 0x40

    .line 327
    .line 328
    invoke-direct {v4, v0, v14, v5, v9}, Lׅ/fu;-><init>(Lׅ/ju;FILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v2, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 332
    .line 333
    .line 334
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 335
    .line 336
    const v2, 0x7f0d00f6

    .line 337
    .line 338
    .line 339
    move-object v5, p0

    .line 340
    move-object v1, p0

    .line 341
    move/from16 v4, p4

    .line 342
    .line 343
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    return-void

    .line 347
    :cond_c
    move/from16 v4, p4

    .line 348
    .line 349
    const v0, 0x7f0d0108

    .line 350
    .line 351
    .line 352
    if-ne v3, v0, :cond_e

    .line 353
    .line 354
    if-ne v4, v13, :cond_d

    .line 355
    .line 356
    const/4 v4, 0x1

    .line 357
    goto :goto_0

    .line 358
    :cond_d
    const/4 v4, 0x0

    .line 359
    :goto_0
    invoke-virtual {p0, v4}, Lׅ/t11;->V(Z)V

    .line 360
    .line 361
    .line 362
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 363
    .line 364
    const v2, 0x7f0d00f7

    .line 365
    .line 366
    .line 367
    const v3, 0x7f0d0108

    .line 368
    .line 369
    .line 370
    move-object v5, p0

    .line 371
    move-object v1, p0

    .line 372
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    return-void

    .line 376
    :cond_e
    const v0, 0x7f0d0109

    .line 377
    .line 378
    .line 379
    if-ne v3, v0, :cond_10

    .line 380
    .line 381
    if-ne v4, v13, :cond_f

    .line 382
    .line 383
    const/4 v12, 0x1

    .line 384
    :cond_f
    invoke-virtual {p0, v12}, Lׅ/t11;->i0(Z)V

    .line 385
    .line 386
    .line 387
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 388
    .line 389
    const v2, 0x7f0d00f7

    .line 390
    .line 391
    .line 392
    move-object v5, p0

    .line 393
    move-object v1, p0

    .line 394
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    return-void

    .line 398
    :cond_10
    move v9, v3

    .line 399
    const v0, 0x7f0d058c

    .line 400
    .line 401
    .line 402
    if-ne v9, v0, :cond_12

    .line 403
    .line 404
    if-ne v4, v13, :cond_11

    .line 405
    .line 406
    const/4 v12, 0x1

    .line 407
    :cond_11
    invoke-virtual {p0, v12}, Lׅ/t11;->U(Z)V

    .line 408
    .line 409
    .line 410
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 411
    .line 412
    const v2, 0x7f0d00f7

    .line 413
    .line 414
    .line 415
    const v3, 0x7f0d0108

    .line 416
    .line 417
    .line 418
    move-object v5, p0

    .line 419
    move-object v1, p0

    .line 420
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 421
    .line 422
    .line 423
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 424
    .line 425
    const v3, 0x7f0d0109

    .line 426
    .line 427
    .line 428
    move/from16 v4, p4

    .line 429
    .line 430
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 431
    .line 432
    .line 433
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 434
    .line 435
    move v3, v9

    .line 436
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 437
    .line 438
    .line 439
    return-void

    .line 440
    :cond_12
    move v3, v9

    .line 441
    const v0, 0x7f0d010a

    .line 442
    .line 443
    .line 444
    if-ne v3, v0, :cond_14

    .line 445
    .line 446
    if-ne v4, v13, :cond_13

    .line 447
    .line 448
    const/4 v12, 0x1

    .line 449
    :cond_13
    invoke-virtual {p0, v12}, Lׅ/t11;->Y(Z)V

    .line 450
    .line 451
    .line 452
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 453
    .line 454
    const v2, 0x7f0d00f7

    .line 455
    .line 456
    .line 457
    move-object v5, p0

    .line 458
    move-object v1, p0

    .line 459
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    return-void

    .line 463
    :cond_14
    const v0, 0x7f0d010b

    .line 464
    .line 465
    .line 466
    if-ne v3, v0, :cond_16

    .line 467
    .line 468
    if-ne v4, v13, :cond_15

    .line 469
    .line 470
    const/4 v12, 0x1

    .line 471
    :cond_15
    invoke-virtual {p0, v12}, Lׅ/t11;->h0(Z)V

    .line 472
    .line 473
    .line 474
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 475
    .line 476
    const v2, 0x7f0d00f7

    .line 477
    .line 478
    .line 479
    move-object v5, p0

    .line 480
    move-object v1, p0

    .line 481
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 485
    .line 486
    const/4 v4, 0x0

    .line 487
    const/4 v5, 0x0

    .line 488
    const v2, 0x7f0d03f4

    .line 489
    .line 490
    .line 491
    const/4 v3, 0x0

    .line 492
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 493
    .line 494
    .line 495
    return-void

    .line 496
    :cond_16
    const v0, 0x7f0d010c

    .line 497
    .line 498
    .line 499
    if-ne v3, v0, :cond_18

    .line 500
    .line 501
    if-ne v4, v13, :cond_17

    .line 502
    .line 503
    const/4 v12, 0x1

    .line 504
    :cond_17
    invoke-virtual {p0, v12}, Lׅ/t11;->a0(Z)V

    .line 505
    .line 506
    .line 507
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 508
    .line 509
    const v2, 0x7f0d00f7

    .line 510
    .line 511
    .line 512
    move-object v5, p0

    .line 513
    move-object v1, p0

    .line 514
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 515
    .line 516
    .line 517
    return-void

    .line 518
    :cond_18
    const v0, 0x7f0d0110

    .line 519
    .line 520
    .line 521
    if-ne v3, v0, :cond_1a

    .line 522
    .line 523
    if-ne v4, v13, :cond_19

    .line 524
    .line 525
    const/4 v12, 0x1

    .line 526
    :cond_19
    invoke-virtual {p0, v12}, Lׅ/t11;->b0(Z)V

    .line 527
    .line 528
    .line 529
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 530
    .line 531
    const v2, 0x7f0d00f7

    .line 532
    .line 533
    .line 534
    move-object v5, p0

    .line 535
    move-object v1, p0

    .line 536
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 537
    .line 538
    .line 539
    return-void

    .line 540
    :cond_1a
    const v0, 0x7f0d010d

    .line 541
    .line 542
    .line 543
    if-ne v3, v0, :cond_1c

    .line 544
    .line 545
    if-ne v4, v13, :cond_1b

    .line 546
    .line 547
    const/4 v12, 0x1

    .line 548
    :cond_1b
    invoke-virtual {p0, v12}, Lׅ/t11;->d0(Z)V

    .line 549
    .line 550
    .line 551
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 552
    .line 553
    const v2, 0x7f0d00f7

    .line 554
    .line 555
    .line 556
    move-object v5, p0

    .line 557
    move-object v1, p0

    .line 558
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 559
    .line 560
    .line 561
    return-void

    .line 562
    :cond_1c
    const v0, 0x7f0d042c

    .line 563
    .line 564
    .line 565
    if-ne v3, v0, :cond_1d

    .line 566
    .line 567
    invoke-virtual {p0, v12, v14}, Lׅ/t11;->e0(IF)V

    .line 568
    .line 569
    .line 570
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 571
    .line 572
    const v2, 0x7f0d00f6

    .line 573
    .line 574
    .line 575
    move-object v5, p0

    .line 576
    move-object v1, p0

    .line 577
    move/from16 v4, p4

    .line 578
    .line 579
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 580
    .line 581
    .line 582
    return-void

    .line 583
    :cond_1d
    const v0, 0x7f0d011e

    .line 584
    .line 585
    .line 586
    if-ne v3, v0, :cond_1e

    .line 587
    .line 588
    invoke-virtual {p0, v13, v14}, Lׅ/t11;->e0(IF)V

    .line 589
    .line 590
    .line 591
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 592
    .line 593
    const v2, 0x7f0d00f6

    .line 594
    .line 595
    .line 596
    move-object v5, p0

    .line 597
    move-object v1, p0

    .line 598
    move/from16 v4, p4

    .line 599
    .line 600
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 601
    .line 602
    .line 603
    return-void

    .line 604
    :cond_1e
    const v0, 0x7f0d011f

    .line 605
    .line 606
    .line 607
    if-ne v3, v0, :cond_1f

    .line 608
    .line 609
    const/4 v0, 0x2

    .line 610
    invoke-virtual {p0, v0, v14}, Lׅ/t11;->e0(IF)V

    .line 611
    .line 612
    .line 613
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 614
    .line 615
    const v2, 0x7f0d00f6

    .line 616
    .line 617
    .line 618
    move-object v5, p0

    .line 619
    move-object v1, p0

    .line 620
    move/from16 v4, p4

    .line 621
    .line 622
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 623
    .line 624
    .line 625
    return-void

    .line 626
    :cond_1f
    const v0, 0x7f0d0120

    .line 627
    .line 628
    .line 629
    if-ne v3, v0, :cond_20

    .line 630
    .line 631
    invoke-virtual {p0, v8, v14}, Lׅ/t11;->e0(IF)V

    .line 632
    .line 633
    .line 634
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 635
    .line 636
    const v2, 0x7f0d00f6

    .line 637
    .line 638
    .line 639
    move-object v5, p0

    .line 640
    move-object v1, p0

    .line 641
    move/from16 v4, p4

    .line 642
    .line 643
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 644
    .line 645
    .line 646
    return-void

    .line 647
    :cond_20
    const v0, 0x7f0d0121

    .line 648
    .line 649
    .line 650
    if-ne v3, v0, :cond_21

    .line 651
    .line 652
    invoke-virtual {p0, v6, v14}, Lׅ/t11;->e0(IF)V

    .line 653
    .line 654
    .line 655
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 656
    .line 657
    const v2, 0x7f0d00f6

    .line 658
    .line 659
    .line 660
    move-object v5, p0

    .line 661
    move-object v1, p0

    .line 662
    move/from16 v4, p4

    .line 663
    .line 664
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 665
    .line 666
    .line 667
    return-void

    .line 668
    :cond_21
    const v0, 0x7f0d0122

    .line 669
    .line 670
    .line 671
    if-ne v3, v0, :cond_22

    .line 672
    .line 673
    invoke-virtual {p0, v7, v14}, Lׅ/t11;->e0(IF)V

    .line 674
    .line 675
    .line 676
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 677
    .line 678
    const v2, 0x7f0d00f6

    .line 679
    .line 680
    .line 681
    move-object v5, p0

    .line 682
    move-object v1, p0

    .line 683
    move/from16 v4, p4

    .line 684
    .line 685
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 686
    .line 687
    .line 688
    return-void

    .line 689
    :cond_22
    const v0, 0x7f0d0123

    .line 690
    .line 691
    .line 692
    if-ne v3, v0, :cond_23

    .line 693
    .line 694
    invoke-virtual {p0, v5, v14}, Lׅ/t11;->e0(IF)V

    .line 695
    .line 696
    .line 697
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 698
    .line 699
    const v2, 0x7f0d00f6

    .line 700
    .line 701
    .line 702
    move-object v5, p0

    .line 703
    move-object v1, p0

    .line 704
    move/from16 v4, p4

    .line 705
    .line 706
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 707
    .line 708
    .line 709
    return-void

    .line 710
    :cond_23
    const v0, 0x7f0d0124

    .line 711
    .line 712
    .line 713
    if-ne v3, v0, :cond_24

    .line 714
    .line 715
    const/4 v0, 0x7

    .line 716
    invoke-virtual {p0, v0, v14}, Lׅ/t11;->e0(IF)V

    .line 717
    .line 718
    .line 719
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 720
    .line 721
    const v2, 0x7f0d00f6

    .line 722
    .line 723
    .line 724
    move-object v5, p0

    .line 725
    move-object v1, p0

    .line 726
    move/from16 v4, p4

    .line 727
    .line 728
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 729
    .line 730
    .line 731
    return-void

    .line 732
    :cond_24
    const v0, 0x7f0d042d

    .line 733
    .line 734
    .line 735
    if-ne v3, v0, :cond_25

    .line 736
    .line 737
    const/16 v0, 0x8

    .line 738
    .line 739
    invoke-virtual {p0, v0, v14}, Lׅ/t11;->e0(IF)V

    .line 740
    .line 741
    .line 742
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 743
    .line 744
    const v2, 0x7f0d00f6

    .line 745
    .line 746
    .line 747
    move-object v5, p0

    .line 748
    move-object v1, p0

    .line 749
    move/from16 v4, p4

    .line 750
    .line 751
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 752
    .line 753
    .line 754
    return-void

    .line 755
    :cond_25
    const v0, 0x7f0d042f

    .line 756
    .line 757
    .line 758
    if-ne v3, v0, :cond_26

    .line 759
    .line 760
    const/16 v0, 0x9

    .line 761
    .line 762
    invoke-virtual {p0, v0, v14}, Lׅ/t11;->e0(IF)V

    .line 763
    .line 764
    .line 765
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 766
    .line 767
    const v2, 0x7f0d00f6

    .line 768
    .line 769
    .line 770
    move-object v5, p0

    .line 771
    move-object v1, p0

    .line 772
    move/from16 v4, p4

    .line 773
    .line 774
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 775
    .line 776
    .line 777
    return-void

    .line 778
    :cond_26
    const v0, 0x7f0d0430

    .line 779
    .line 780
    .line 781
    if-ne v3, v0, :cond_27

    .line 782
    .line 783
    const/16 v0, 0xa

    .line 784
    .line 785
    invoke-virtual {p0, v0, v14}, Lׅ/t11;->e0(IF)V

    .line 786
    .line 787
    .line 788
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 789
    .line 790
    const v2, 0x7f0d00f6

    .line 791
    .line 792
    .line 793
    move-object v5, p0

    .line 794
    move-object v1, p0

    .line 795
    move/from16 v4, p4

    .line 796
    .line 797
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 798
    .line 799
    .line 800
    return-void

    .line 801
    :cond_27
    move/from16 v4, p4

    .line 802
    .line 803
    const v0, 0x7f0d0431

    .line 804
    .line 805
    .line 806
    if-ne v3, v0, :cond_29

    .line 807
    .line 808
    if-ne v4, v13, :cond_28

    .line 809
    .line 810
    const/4 v12, 0x1

    .line 811
    :cond_28
    invoke-virtual {p0, v12}, Lׅ/t11;->G(Z)V

    .line 812
    .line 813
    .line 814
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 815
    .line 816
    const v2, 0x7f0d00f6

    .line 817
    .line 818
    .line 819
    move-object v5, p0

    .line 820
    move-object v1, p0

    .line 821
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 822
    .line 823
    .line 824
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 825
    .line 826
    const/4 v3, 0x0

    .line 827
    const/4 v4, 0x0

    .line 828
    const v2, 0x7f0d00f3

    .line 829
    .line 830
    .line 831
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 832
    .line 833
    .line 834
    return-void

    .line 835
    :cond_29
    const v0, 0x7f0d0556

    .line 836
    .line 837
    .line 838
    if-ne v3, v0, :cond_2b

    .line 839
    .line 840
    if-ne v4, v13, :cond_2a

    .line 841
    .line 842
    const/4 v12, 0x1

    .line 843
    :cond_2a
    invoke-virtual {p0, v12}, Lׅ/t11;->W(Z)V

    .line 844
    .line 845
    .line 846
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 847
    .line 848
    const v2, 0x7f0d00f6

    .line 849
    .line 850
    .line 851
    move-object v5, p0

    .line 852
    move-object v1, p0

    .line 853
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 854
    .line 855
    .line 856
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 857
    .line 858
    const/4 v3, 0x0

    .line 859
    const/4 v4, 0x0

    .line 860
    const v2, 0x7f0d00f3

    .line 861
    .line 862
    .line 863
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 864
    .line 865
    .line 866
    return-void

    .line 867
    :cond_2b
    const v0, 0x7f0d058b

    .line 868
    .line 869
    .line 870
    if-ne v3, v0, :cond_2d

    .line 871
    .line 872
    if-ne v4, v13, :cond_2c

    .line 873
    .line 874
    goto :goto_1

    .line 875
    :cond_2c
    const/4 v13, 0x0

    .line 876
    :goto_1
    sget-object v0, Lׅ/p20;->H:Lׅ/mt1;

    .line 877
    .line 878
    invoke-virtual {v0, v13}, Lׅ/hh;->у(Z)V

    .line 879
    .line 880
    .line 881
    iget-object v0, p0, Lׅ/t11;->B:Landroid/content/Context;

    .line 882
    .line 883
    const v2, 0x7f0d0034

    .line 884
    .line 885
    .line 886
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    const/16 v2, 0x3001

    .line 891
    .line 892
    const-string v3, "dsp_dvc_enabled"

    .line 893
    .line 894
    const v4, 0x7f0d00d2

    .line 895
    .line 896
    .line 897
    invoke-interface {v0, v4, v2, v12, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 898
    .line 899
    .line 900
    return-void

    .line 901
    :cond_2d
    const-string v0, "DSPState"

    .line 902
    .line 903
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 904
    .line 905
    .line 906
    move-result-object v2

    .line 907
    invoke-static {v3, v2}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v2

    .line 911
    const-string v3, "cmd_dsp_set_param FAIL param=0x"

    .line 912
    .line 913
    invoke-static {v3, v2, v0}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 914
    .line 915
    .line 916
    return-void

    .line 917
    :cond_2e
    move/from16 v4, p4

    .line 918
    .line 919
    const v14, 0x7f0d00fb

    .line 920
    .line 921
    .line 922
    if-ne v0, v14, :cond_2f

    .line 923
    .line 924
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 925
    .line 926
    .line 927
    move-result v0

    .line 928
    invoke-virtual {p0, v3, v0}, Lׅ/t11;->N(IF)Z

    .line 929
    .line 930
    .line 931
    move-result v0

    .line 932
    if-eqz v0, :cond_52

    .line 933
    .line 934
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 935
    .line 936
    const v2, 0x7f0d00f8

    .line 937
    .line 938
    .line 939
    const/4 v5, 0x0

    .line 940
    move-object v1, p0

    .line 941
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 942
    .line 943
    .line 944
    return-void

    .line 945
    :cond_2f
    const v4, 0x7f0d0470

    .line 946
    .line 947
    .line 948
    if-ne v0, v4, :cond_30

    .line 949
    .line 950
    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 951
    .line 952
    .line 953
    move-result v0

    .line 954
    invoke-virtual {p0, v3, v0}, Lׅ/t11;->M(IF)Z

    .line 955
    .line 956
    .line 957
    move-result v0

    .line 958
    if-eqz v0, :cond_52

    .line 959
    .line 960
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 961
    .line 962
    const v2, 0x7f0d046b

    .line 963
    .line 964
    .line 965
    const/4 v5, 0x0

    .line 966
    move-object v1, p0

    .line 967
    move/from16 v4, p4

    .line 968
    .line 969
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 970
    .line 971
    .line 972
    return-void

    .line 973
    :cond_30
    const v4, 0x7f0d0471

    .line 974
    .line 975
    .line 976
    if-ne v0, v4, :cond_31

    .line 977
    .line 978
    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 979
    .line 980
    .line 981
    move-result v0

    .line 982
    invoke-virtual {p0, v3, v0}, Lׅ/t11;->S(IF)Z

    .line 983
    .line 984
    .line 985
    move-result v0

    .line 986
    if-eqz v0, :cond_52

    .line 987
    .line 988
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 989
    .line 990
    const v2, 0x7f0d046c

    .line 991
    .line 992
    .line 993
    const/4 v5, 0x0

    .line 994
    move-object v1, p0

    .line 995
    move/from16 v4, p4

    .line 996
    .line 997
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 998
    .line 999
    .line 1000
    return-void

    .line 1001
    :cond_31
    move/from16 v4, p4

    .line 1002
    .line 1003
    const v14, 0x7f0d0472

    .line 1004
    .line 1005
    .line 1006
    if-ne v0, v14, :cond_32

    .line 1007
    .line 1008
    invoke-virtual {p0, v3, v4}, Lׅ/t11;->L(II)Z

    .line 1009
    .line 1010
    .line 1011
    move-result v0

    .line 1012
    if-eqz v0, :cond_52

    .line 1013
    .line 1014
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 1015
    .line 1016
    const v2, 0x7f0d046d

    .line 1017
    .line 1018
    .line 1019
    const/4 v5, 0x0

    .line 1020
    move-object v1, p0

    .line 1021
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1022
    .line 1023
    .line 1024
    return-void

    .line 1025
    :cond_32
    const v14, 0x7f0d051d

    .line 1026
    .line 1027
    .line 1028
    if-ne v0, v14, :cond_34

    .line 1029
    .line 1030
    if-ne v4, v13, :cond_33

    .line 1031
    .line 1032
    const/4 v12, 0x1

    .line 1033
    :cond_33
    invoke-virtual {p0, v3, v12}, Lׅ/t11;->R(IZ)Z

    .line 1034
    .line 1035
    .line 1036
    move-result v0

    .line 1037
    if-eqz v0, :cond_52

    .line 1038
    .line 1039
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 1040
    .line 1041
    const v2, 0x7f0d063e

    .line 1042
    .line 1043
    .line 1044
    const/4 v5, 0x0

    .line 1045
    move-object v1, p0

    .line 1046
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1047
    .line 1048
    .line 1049
    return-void

    .line 1050
    :cond_34
    const v14, 0x7f0d0473

    .line 1051
    .line 1052
    .line 1053
    if-ne v0, v14, :cond_35

    .line 1054
    .line 1055
    invoke-virtual {p0, v3, v4}, Lׅ/t11;->T(II)Z

    .line 1056
    .line 1057
    .line 1058
    move-result v0

    .line 1059
    if-eqz v0, :cond_52

    .line 1060
    .line 1061
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 1062
    .line 1063
    const v2, 0x7f0d046e

    .line 1064
    .line 1065
    .line 1066
    const/4 v5, 0x0

    .line 1067
    move-object v1, p0

    .line 1068
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1069
    .line 1070
    .line 1071
    return-void

    .line 1072
    :cond_35
    const v14, 0x7f0d0474

    .line 1073
    .line 1074
    .line 1075
    if-ne v0, v14, :cond_36

    .line 1076
    .line 1077
    invoke-virtual {p0, v3, v4}, Lׅ/t11;->J(II)Z

    .line 1078
    .line 1079
    .line 1080
    move-result v0

    .line 1081
    if-eqz v0, :cond_52

    .line 1082
    .line 1083
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 1084
    .line 1085
    const v2, 0x7f0d046f

    .line 1086
    .line 1087
    .line 1088
    const/4 v5, 0x0

    .line 1089
    move-object v1, p0

    .line 1090
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1091
    .line 1092
    .line 1093
    return-void

    .line 1094
    :cond_36
    const v14, 0x7f0d0476

    .line 1095
    .line 1096
    .line 1097
    if-ne v0, v14, :cond_37

    .line 1098
    .line 1099
    iget-object v0, p0, Lׅ/t11;->с:Lׅ/v8;

    .line 1100
    .line 1101
    invoke-virtual {v0, v6, v12, v12, v9}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 1106
    .line 1107
    .line 1108
    return-void

    .line 1109
    :cond_37
    const v6, 0x7f0d0477

    .line 1110
    .line 1111
    .line 1112
    if-ne v0, v6, :cond_38

    .line 1113
    .line 1114
    instance-of v0, v2, [J

    .line 1115
    .line 1116
    if-eqz v0, :cond_52

    .line 1117
    .line 1118
    move-object v0, v2

    .line 1119
    check-cast v0, [J

    .line 1120
    .line 1121
    array-length v2, v0

    .line 1122
    if-lez v2, :cond_52

    .line 1123
    .line 1124
    iget-object v2, p0, Lׅ/t11;->с:Lׅ/v8;

    .line 1125
    .line 1126
    invoke-virtual {v2, v7, v12, v12, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v0

    .line 1130
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 1131
    .line 1132
    .line 1133
    return-void

    .line 1134
    :cond_38
    const v6, 0x7f0d051c

    .line 1135
    .line 1136
    .line 1137
    if-ne v0, v6, :cond_3a

    .line 1138
    .line 1139
    instance-of v0, v2, [J

    .line 1140
    .line 1141
    if-eqz v0, :cond_52

    .line 1142
    .line 1143
    if-ne v3, v13, :cond_39

    .line 1144
    .line 1145
    goto :goto_2

    .line 1146
    :cond_39
    const/4 v13, 0x0

    .line 1147
    :goto_2
    move-object v0, v2

    .line 1148
    check-cast v0, [J

    .line 1149
    .line 1150
    array-length v2, v0

    .line 1151
    if-lez v2, :cond_52

    .line 1152
    .line 1153
    iget-object v2, p0, Lׅ/t11;->с:Lׅ/v8;

    .line 1154
    .line 1155
    invoke-virtual {v2, v5, v13, v12, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v0

    .line 1159
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 1160
    .line 1161
    .line 1162
    return-void

    .line 1163
    :cond_3a
    const v5, 0x7f0d00fc

    .line 1164
    .line 1165
    .line 1166
    if-ne v0, v5, :cond_3b

    .line 1167
    .line 1168
    invoke-virtual {p0}, Lׅ/t11;->v()V

    .line 1169
    .line 1170
    .line 1171
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 1172
    .line 1173
    const/4 v3, 0x0

    .line 1174
    const/4 v4, 0x0

    .line 1175
    const v2, 0x7f0d00f3

    .line 1176
    .line 1177
    .line 1178
    move-object v5, p0

    .line 1179
    move-object v1, p0

    .line 1180
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1181
    .line 1182
    .line 1183
    return-void

    .line 1184
    :cond_3b
    const v5, 0x7f0d051b

    .line 1185
    .line 1186
    .line 1187
    if-ne v0, v5, :cond_3c

    .line 1188
    .line 1189
    invoke-virtual {p0}, Lׅ/t11;->D()V

    .line 1190
    .line 1191
    .line 1192
    return-void

    .line 1193
    :cond_3c
    const v5, 0x7f0d00fe

    .line 1194
    .line 1195
    .line 1196
    if-ne v0, v5, :cond_3d

    .line 1197
    .line 1198
    invoke-virtual {p0}, Lׅ/t11;->w()V

    .line 1199
    .line 1200
    .line 1201
    return-void

    .line 1202
    :cond_3d
    const v5, 0x7f0d00fd

    .line 1203
    .line 1204
    .line 1205
    if-ne v0, v5, :cond_3e

    .line 1206
    .line 1207
    invoke-virtual {p0}, Lׅ/t11;->z()V

    .line 1208
    .line 1209
    .line 1210
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 1211
    .line 1212
    const/4 v3, 0x0

    .line 1213
    const/4 v4, 0x0

    .line 1214
    const v2, 0x7f0d00f5

    .line 1215
    .line 1216
    .line 1217
    move-object v5, p0

    .line 1218
    move-object v1, p0

    .line 1219
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1220
    .line 1221
    .line 1222
    return-void

    .line 1223
    :cond_3e
    const v5, 0x7f0d0101

    .line 1224
    .line 1225
    .line 1226
    if-ne v0, v5, :cond_40

    .line 1227
    .line 1228
    if-ne v3, v13, :cond_3f

    .line 1229
    .line 1230
    goto :goto_3

    .line 1231
    :cond_3f
    const/4 v13, 0x0

    .line 1232
    :goto_3
    iget-object v0, p0, Lׅ/t11;->H:Lׅ/ju;

    .line 1233
    .line 1234
    invoke-virtual {v0, v13, v12, v12}, Lׅ/ju;->у(ZZZ)V

    .line 1235
    .line 1236
    .line 1237
    return-void

    .line 1238
    :cond_40
    const v5, 0x7f0d0102

    .line 1239
    .line 1240
    .line 1241
    if-ne v0, v5, :cond_43

    .line 1242
    .line 1243
    sget-object v0, Lׅ/q20;->c:Lׅ/ci0;

    .line 1244
    .line 1245
    iget v2, v0, Lׅ/zf0;->А:I

    .line 1246
    .line 1247
    const v3, 0x7f0d00bf

    .line 1248
    .line 1249
    .line 1250
    const v4, 0x7f0d0129

    .line 1251
    .line 1252
    .line 1253
    if-ne v2, v4, :cond_41

    .line 1254
    .line 1255
    goto :goto_4

    .line 1256
    :cond_41
    if-ne v2, v3, :cond_42

    .line 1257
    .line 1258
    const v3, 0x7f0d0129

    .line 1259
    .line 1260
    .line 1261
    :cond_42
    :goto_4
    invoke-virtual {v0, v3}, Lׅ/zf0;->у(I)V

    .line 1262
    .line 1263
    .line 1264
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 1265
    .line 1266
    const/4 v4, 0x0

    .line 1267
    const/4 v5, 0x0

    .line 1268
    const v2, 0x7f0d00f9

    .line 1269
    .line 1270
    .line 1271
    const/4 v3, 0x0

    .line 1272
    move-object v1, p0

    .line 1273
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1274
    .line 1275
    .line 1276
    return-void

    .line 1277
    :cond_43
    const v5, 0x7f0d0103

    .line 1278
    .line 1279
    .line 1280
    if-ne v0, v5, :cond_44

    .line 1281
    .line 1282
    invoke-virtual {p0}, Lׅ/t11;->n()V

    .line 1283
    .line 1284
    .line 1285
    return-void

    .line 1286
    :cond_44
    const v5, 0x7f0d00ff

    .line 1287
    .line 1288
    .line 1289
    if-ne v0, v5, :cond_48

    .line 1290
    .line 1291
    instance-of v0, v2, Lׅ/yz;

    .line 1292
    .line 1293
    if-eqz v0, :cond_52

    .line 1294
    .line 1295
    move-object v0, v2

    .line 1296
    check-cast v0, Lׅ/yz;

    .line 1297
    .line 1298
    sget-object v2, Lׅ/xz;->A:Lׅ/za0;

    .line 1299
    .line 1300
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1301
    .line 1302
    .line 1303
    sget-object v2, Lׅ/xz;->x:Lׅ/xz;

    .line 1304
    .line 1305
    if-ne v4, v13, :cond_45

    .line 1306
    .line 1307
    goto :goto_5

    .line 1308
    :cond_45
    sget-object v2, Lׅ/xz;->y:Lׅ/xz;

    .line 1309
    .line 1310
    const/4 v3, -0x1

    .line 1311
    if-ne v4, v3, :cond_46

    .line 1312
    .line 1313
    goto :goto_5

    .line 1314
    :cond_46
    sget-object v2, Lׅ/xz;->X:Lׅ/xz;

    .line 1315
    .line 1316
    :goto_5
    iget-object v3, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 1317
    .line 1318
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1319
    .line 1320
    .line 1321
    iget-wide v4, v0, Lׅ/rv0;->В:J

    .line 1322
    .line 1323
    const-wide/16 v6, 0x0

    .line 1324
    .line 1325
    cmp-long v9, v4, v6

    .line 1326
    .line 1327
    if-eqz v9, :cond_47

    .line 1328
    .line 1329
    iget-object v3, v3, Lׅ/s;->K:Ljava/lang/Object;

    .line 1330
    .line 1331
    check-cast v3, Lׅ/v8;

    .line 1332
    .line 1333
    iget v2, v2, Lׅ/xz;->B:I

    .line 1334
    .line 1335
    invoke-virtual {v3, v8, v2, v12, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1336
    .line 1337
    .line 1338
    move-result-object v0

    .line 1339
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 1340
    .line 1341
    .line 1342
    return-void

    .line 1343
    :cond_47
    const-string v2, "DSPIPresetState"

    .line 1344
    .line 1345
    const-string v3, "!id"

    .line 1346
    .line 1347
    new-instance v4, Ljava/lang/Exception;

    .line 1348
    .line 1349
    invoke-virtual {v0}, Lׅ/yz;->toString()Ljava/lang/String;

    .line 1350
    .line 1351
    .line 1352
    move-result-object v0

    .line 1353
    invoke-direct {v4, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 1354
    .line 1355
    .line 1356
    invoke-static {v2, v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1357
    .line 1358
    .line 1359
    return-void

    .line 1360
    :cond_48
    const v4, 0x7f0d053a

    .line 1361
    .line 1362
    .line 1363
    if-ne v0, v4, :cond_49

    .line 1364
    .line 1365
    instance-of v0, v2, Ljava/lang/Long;

    .line 1366
    .line 1367
    if-eqz v0, :cond_52

    .line 1368
    .line 1369
    move-object v0, v2

    .line 1370
    check-cast v0, Ljava/lang/Number;

    .line 1371
    .line 1372
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 1373
    .line 1374
    .line 1375
    move-result-wide v2

    .line 1376
    invoke-virtual {p0, v2, v3}, Lׅ/t11;->l(J)V

    .line 1377
    .line 1378
    .line 1379
    return-void

    .line 1380
    :cond_49
    const v4, 0x7f0d0100

    .line 1381
    .line 1382
    .line 1383
    if-ne v0, v4, :cond_4c

    .line 1384
    .line 1385
    instance-of v0, v2, Lׅ/zi1;

    .line 1386
    .line 1387
    if-eqz v0, :cond_52

    .line 1388
    .line 1389
    move-object v0, v2

    .line 1390
    check-cast v0, Lׅ/zi1;

    .line 1391
    .line 1392
    iget-object v2, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 1393
    .line 1394
    iget-object v3, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 1395
    .line 1396
    iget-object v4, v0, Lׅ/zi1;->B:Ljava/lang/String;

    .line 1397
    .line 1398
    if-nez v4, :cond_4a

    .line 1399
    .line 1400
    const-string v4, ""

    .line 1401
    .line 1402
    :cond_4a
    iget-wide v5, v0, Lׅ/rv0;->В:J

    .line 1403
    .line 1404
    iget-object v0, v0, Lׅ/zi1;->А:Ljava/lang/Object;

    .line 1405
    .line 1406
    instance-of v7, v0, Ljava/lang/String;

    .line 1407
    .line 1408
    if-eqz v7, :cond_4b

    .line 1409
    .line 1410
    move-object v9, v0

    .line 1411
    check-cast v9, Ljava/lang/String;

    .line 1412
    .line 1413
    :cond_4b
    move-object v7, v9

    .line 1414
    const/4 v8, 0x1

    .line 1415
    invoke-virtual/range {v2 .. v8}, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->O(Lׅ/d51;Ljava/lang/String;JLjava/lang/String;Z)V

    .line 1416
    .line 1417
    .line 1418
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 1419
    .line 1420
    const/4 v3, 0x0

    .line 1421
    const/4 v4, 0x0

    .line 1422
    const v2, 0x7f0d00f5

    .line 1423
    .line 1424
    .line 1425
    move-object v5, p0

    .line 1426
    move-object v1, p0

    .line 1427
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1428
    .line 1429
    .line 1430
    return-void

    .line 1431
    :cond_4c
    const v4, 0x7f0d03f5

    .line 1432
    .line 1433
    .line 1434
    if-ne v0, v4, :cond_50

    .line 1435
    .line 1436
    iget-object v0, p0, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 1437
    .line 1438
    invoke-virtual {v0, v13}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->у(I)F

    .line 1439
    .line 1440
    .line 1441
    move-result v0

    .line 1442
    const/high16 v2, 0x40800000    # 4.0f

    .line 1443
    .line 1444
    cmpl-float v4, v0, v10

    .line 1445
    .line 1446
    if-ltz v4, :cond_4d

    .line 1447
    .line 1448
    invoke-static {v0, v10, v2, v11}, Lׅ/hw1;->X(FFFF)F

    .line 1449
    .line 1450
    .line 1451
    move-result v0

    .line 1452
    goto :goto_6

    .line 1453
    :cond_4d
    add-float/2addr v0, v10

    .line 1454
    :goto_6
    const/high16 v4, 0x42c80000    # 100.0f

    .line 1455
    .line 1456
    mul-float v0, v0, v4

    .line 1457
    .line 1458
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 1459
    .line 1460
    .line 1461
    move-result v0

    .line 1462
    int-to-float v0, v0

    .line 1463
    div-float/2addr v0, v4

    .line 1464
    if-ltz v3, :cond_4e

    .line 1465
    .line 1466
    const v3, 0x3c23d70a    # 0.01f

    .line 1467
    .line 1468
    .line 1469
    goto :goto_7

    .line 1470
    :cond_4e
    const v3, -0x43dc28f6    # -0.01f

    .line 1471
    .line 1472
    .line 1473
    :goto_7
    add-float/2addr v0, v3

    .line 1474
    cmpl-float v3, v0, v11

    .line 1475
    .line 1476
    if-ltz v3, :cond_4f

    .line 1477
    .line 1478
    sub-float/2addr v0, v11

    .line 1479
    div-float/2addr v0, v2

    .line 1480
    add-float/2addr v0, v10

    .line 1481
    goto :goto_8

    .line 1482
    :cond_4f
    sub-float/2addr v0, v10

    .line 1483
    :goto_8
    invoke-virtual {p0, v0}, Lׅ/t11;->g0(F)V

    .line 1484
    .line 1485
    .line 1486
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 1487
    .line 1488
    const/4 v4, 0x0

    .line 1489
    const/4 v5, 0x0

    .line 1490
    const v2, 0x7f0d03f4

    .line 1491
    .line 1492
    .line 1493
    const/4 v3, 0x0

    .line 1494
    move-object v1, p0

    .line 1495
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 1496
    .line 1497
    .line 1498
    return-void

    .line 1499
    :cond_50
    const v3, 0x7f0d0425

    .line 1500
    .line 1501
    .line 1502
    if-ne v0, v3, :cond_51

    .line 1503
    .line 1504
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 1505
    .line 1506
    iget-object v0, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 1507
    .line 1508
    check-cast v0, Lׅ/v8;

    .line 1509
    .line 1510
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 1511
    .line 1512
    .line 1513
    invoke-virtual {v0, v7, v12, v12, v9}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v0

    .line 1517
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 1518
    .line 1519
    .line 1520
    return-void

    .line 1521
    :cond_51
    const v3, 0x7f0d0475

    .line 1522
    .line 1523
    .line 1524
    if-ne v0, v3, :cond_52

    .line 1525
    .line 1526
    instance-of v0, v2, [I

    .line 1527
    .line 1528
    if-eqz v0, :cond_52

    .line 1529
    .line 1530
    move-object v0, v2

    .line 1531
    check-cast v0, [I

    .line 1532
    .line 1533
    iget-object v2, p0, Lׅ/t11;->с:Lׅ/v8;

    .line 1534
    .line 1535
    invoke-virtual {v2, v8}, Landroid/os/Handler;->removeMessages(I)V

    .line 1536
    .line 1537
    .line 1538
    invoke-virtual {v2, v8, v12, v12, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v0

    .line 1542
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 1543
    .line 1544
    .line 1545
    :cond_52
    return-void
.end method

.method public final p()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/t11;->a:Lׅ/go;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/go;->X()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    iget-object v2, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 11
    .line 12
    invoke-virtual {v2, v0}, Lׅ/hq;->P(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/high16 v0, 0x100000

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lׅ/t11;->m(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-virtual {v0, v2}, Lׅ/s;->e(Z)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    const v3, 0x7f0d00f3

    .line 32
    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-interface {v0, v3, v2, v4, p0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    monitor-exit v1

    .line 42
    return-void

    .line 43
    :goto_1
    monitor-exit v1

    .line 44
    throw v0
.end method

.method public final r(FIIZZZI)V
    .locals 8

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    or-int/lit8 p4, p4, 0x2

    .line 4
    .line 5
    :cond_0
    if-eqz p6, :cond_1

    .line 6
    .line 7
    or-int/lit8 p4, p4, 0x4

    .line 8
    .line 9
    :cond_1
    move v7, p4

    .line 10
    const p4, 0xffff

    .line 11
    .line 12
    .line 13
    and-int/2addr p2, p4

    .line 14
    shl-int/lit8 p3, p3, 0x10

    .line 15
    .line 16
    const/high16 p4, -0x10000

    .line 17
    .line 18
    and-int/2addr p3, p4

    .line 19
    or-int v5, p2, p3

    .line 20
    .line 21
    const/16 v3, 0x4001

    .line 22
    .line 23
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    iget-object v0, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 28
    .line 29
    const/4 v1, -0x1

    .line 30
    const/4 v2, 0x1

    .line 31
    move v6, p7

    .line 32
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->В(IIIIIII)Z

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final s(I)V
    .locals 14

    .line 1
    iget v0, p0, Lׅ/t11;->O:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lׅ/t11;->о:I

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lׅ/t11;->о:I

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget v0, p0, Lׅ/t11;->о:I

    .line 12
    .line 13
    or-int/2addr p1, v0

    .line 14
    const/4 v0, 0x0

    .line 15
    iput v0, p0, Lׅ/t11;->о:I

    .line 16
    .line 17
    const/high16 v1, 0x100000

    .line 18
    .line 19
    and-int/2addr v1, p1

    .line 20
    const/16 v2, 0x8

    .line 21
    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 25
    .line 26
    iget-object v3, v1, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 27
    .line 28
    array-length v4, v3

    .line 29
    sget-object v5, Lׅ/p20;->l:Lׅ/mt1;

    .line 30
    .line 31
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 32
    .line 33
    invoke-virtual {v1}, Lׅ/iq;->К()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    or-int/lit8 v5, v5, 0x2

    .line 40
    .line 41
    :cond_1
    mul-int/lit8 v1, v4, 0x14

    .line 42
    .line 43
    add-int/2addr v1, v2

    .line 44
    iget v6, p0, Lׅ/t11;->i:I

    .line 45
    .line 46
    const/16 v7, 0x14

    .line 47
    .line 48
    invoke-static {v6, v7, v0, v1}, Lׅ/ww0;->A(IIII)Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 56
    .line 57
    .line 58
    const/4 v5, 0x0

    .line 59
    :goto_0
    if-ge v5, v4, :cond_2

    .line 60
    .line 61
    aget-object v6, v3, v5

    .line 62
    .line 63
    invoke-static {v1, v6, v5}, Lׅ/t11;->q(Ljava/nio/ByteBuffer;Lcom/maxmpz/dsp/data/Band;I)V

    .line 64
    .line 65
    .line 66
    add-int/lit8 v5, v5, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    iget-object v3, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 70
    .line 71
    invoke-virtual {v3, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->B(Ljava/nio/ByteBuffer;)Z

    .line 72
    .line 73
    .line 74
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 75
    .line 76
    invoke-virtual {v1}, Lׅ/iq;->B()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    iput v1, p0, Lׅ/t11;->C:I

    .line 81
    .line 82
    :cond_3
    const/high16 v1, 0x400000

    .line 83
    .line 84
    and-int/2addr v1, p1

    .line 85
    const/4 v3, 0x4

    .line 86
    if-eqz v1, :cond_9

    .line 87
    .line 88
    iget v1, p0, Lׅ/t11;->C:I

    .line 89
    .line 90
    iget-object v4, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 91
    .line 92
    invoke-virtual {v4}, Lׅ/iq;->B()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    iput v4, p0, Lׅ/t11;->C:I

    .line 97
    .line 98
    if-ne v4, v1, :cond_4

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_4
    iget-object v4, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 102
    .line 103
    iget-object v4, v4, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 104
    .line 105
    array-length v5, v4

    .line 106
    mul-int/lit8 v6, v5, 0x14

    .line 107
    .line 108
    add-int/2addr v6, v3

    .line 109
    mul-int/lit8 v7, v5, 0x8

    .line 110
    .line 111
    add-int/2addr v7, v6

    .line 112
    iget v6, p0, Lׅ/t11;->i:I

    .line 113
    .line 114
    const/16 v8, 0x16

    .line 115
    .line 116
    invoke-static {v6, v8, v0, v7}, Lׅ/ww0;->A(IIII)Ljava/nio/ByteBuffer;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    invoke-virtual {v6, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 121
    .line 122
    .line 123
    const/4 v7, 0x0

    .line 124
    const/4 v8, 0x0

    .line 125
    :goto_1
    if-ge v7, v5, :cond_6

    .line 126
    .line 127
    aget-object v9, v4, v7

    .line 128
    .line 129
    iget v10, v9, Lcom/maxmpz/dsp/data/Band;->K:I

    .line 130
    .line 131
    if-le v10, v1, :cond_5

    .line 132
    .line 133
    invoke-static {v6, v9, v7}, Lׅ/t11;->q(Ljava/nio/ByteBuffer;Lcom/maxmpz/dsp/data/Band;I)V

    .line 134
    .line 135
    .line 136
    add-int/lit8 v8, v8, 0x1

    .line 137
    .line 138
    :cond_5
    add-int/lit8 v7, v7, 0x1

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_6
    if-lez v8, :cond_9

    .line 142
    .line 143
    const/16 v7, 0x20

    .line 144
    .line 145
    invoke-virtual {v6, v7, v8}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 146
    .line 147
    .line 148
    const/4 v7, 0x0

    .line 149
    :goto_2
    if-ge v7, v5, :cond_8

    .line 150
    .line 151
    aget-object v8, v4, v7

    .line 152
    .line 153
    iget v9, v8, Lcom/maxmpz/dsp/data/Band;->K:I

    .line 154
    .line 155
    if-le v9, v1, :cond_7

    .line 156
    .line 157
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 158
    .line 159
    .line 160
    iget v8, v8, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 161
    .line 162
    invoke-virtual {v6, v8}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 163
    .line 164
    .line 165
    :cond_7
    add-int/lit8 v7, v7, 0x1

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_8
    iget-object v1, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 169
    .line 170
    invoke-virtual {v1, v6}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->B(Ljava/nio/ByteBuffer;)Z

    .line 171
    .line 172
    .line 173
    :cond_9
    :goto_3
    const/high16 v1, 0x18000000

    .line 174
    .line 175
    and-int/2addr v1, p1

    .line 176
    const/16 v4, 0x9

    .line 177
    .line 178
    if-eqz v1, :cond_b

    .line 179
    .line 180
    const/high16 v1, 0x20000

    .line 181
    .line 182
    and-int/2addr v1, p1

    .line 183
    const/high16 v5, 0x8000000

    .line 184
    .line 185
    and-int/2addr v5, p1

    .line 186
    const/4 v6, 0x2

    .line 187
    iget-object v7, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 188
    .line 189
    iget v8, p0, Lׅ/t11;->i:I

    .line 190
    .line 191
    if-eqz v5, :cond_a

    .line 192
    .line 193
    const/16 v5, 0x1b

    .line 194
    .line 195
    invoke-static {v8, v5, v0, v6}, Lׅ/ww0;->Х(IIII)[I

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    aput v1, v5, v2

    .line 200
    .line 201
    iget-object v9, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 202
    .line 203
    iget v9, v9, Lׅ/hq;->H:F

    .line 204
    .line 205
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 206
    .line 207
    .line 208
    move-result v9

    .line 209
    aput v9, v5, v4

    .line 210
    .line 211
    invoke-virtual {v7, v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c([I)Z

    .line 212
    .line 213
    .line 214
    :cond_a
    const/high16 v5, 0x10000000

    .line 215
    .line 216
    and-int/2addr v5, p1

    .line 217
    if-eqz v5, :cond_b

    .line 218
    .line 219
    const/16 v5, 0x1c

    .line 220
    .line 221
    invoke-static {v8, v5, v0, v6}, Lׅ/ww0;->Х(IIII)[I

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    aput v1, v5, v2

    .line 226
    .line 227
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 228
    .line 229
    iget v1, v1, Lׅ/iq;->х:F

    .line 230
    .line 231
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    aput v1, v5, v4

    .line 236
    .line 237
    invoke-virtual {v7, v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c([I)Z

    .line 238
    .line 239
    .line 240
    :cond_b
    const/high16 v1, 0x200000

    .line 241
    .line 242
    and-int/2addr v1, p1

    .line 243
    const/4 v5, 0x1

    .line 244
    if-eqz v1, :cond_f

    .line 245
    .line 246
    iget v1, p0, Lׅ/t11;->o:I

    .line 247
    .line 248
    iget-object v6, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 249
    .line 250
    invoke-virtual {v6}, Lׅ/iq;->B()I

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    iput v6, p0, Lׅ/t11;->o:I

    .line 255
    .line 256
    if-ne v6, v1, :cond_c

    .line 257
    .line 258
    goto :goto_5

    .line 259
    :cond_c
    iget-object v6, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 260
    .line 261
    iget-object v6, v6, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 262
    .line 263
    array-length v7, v6

    .line 264
    mul-int/lit8 v8, v7, 0x2

    .line 265
    .line 266
    add-int/2addr v8, v5

    .line 267
    iget v9, p0, Lׅ/t11;->i:I

    .line 268
    .line 269
    const/16 v10, 0x15

    .line 270
    .line 271
    invoke-static {v9, v10, v0, v8}, Lׅ/ww0;->Х(IIII)[I

    .line 272
    .line 273
    .line 274
    move-result-object v8

    .line 275
    const/4 v9, 0x0

    .line 276
    const/4 v10, 0x0

    .line 277
    const/16 v11, 0x9

    .line 278
    .line 279
    :goto_4
    if-ge v9, v7, :cond_e

    .line 280
    .line 281
    aget-object v12, v6, v9

    .line 282
    .line 283
    iget v13, v12, Lcom/maxmpz/dsp/data/Band;->K:I

    .line 284
    .line 285
    if-le v13, v1, :cond_d

    .line 286
    .line 287
    add-int/lit8 v13, v11, 0x1

    .line 288
    .line 289
    aput v9, v8, v11

    .line 290
    .line 291
    add-int/lit8 v11, v11, 0x2

    .line 292
    .line 293
    iget v12, v12, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 294
    .line 295
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 296
    .line 297
    .line 298
    move-result v12

    .line 299
    aput v12, v8, v13

    .line 300
    .line 301
    add-int/lit8 v10, v10, 0x1

    .line 302
    .line 303
    :cond_d
    add-int/lit8 v9, v9, 0x1

    .line 304
    .line 305
    goto :goto_4

    .line 306
    :cond_e
    if-lez v10, :cond_f

    .line 307
    .line 308
    aput v10, v8, v2

    .line 309
    .line 310
    iget-object v1, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 311
    .line 312
    invoke-virtual {v1, v8}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c([I)Z

    .line 313
    .line 314
    .line 315
    :cond_f
    :goto_5
    const v1, -0x18200001

    .line 316
    .line 317
    .line 318
    and-int/2addr v1, p1

    .line 319
    if-eqz v1, :cond_12

    .line 320
    .line 321
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 322
    .line 323
    iget-object v1, v1, Lׅ/hq;->у:[Lׅ/xw;

    .line 324
    .line 325
    array-length v6, v1

    .line 326
    const/4 v7, 0x0

    .line 327
    :goto_6
    if-ge v7, v6, :cond_12

    .line 328
    .line 329
    shl-int v8, v5, v7

    .line 330
    .line 331
    and-int/2addr v8, p1

    .line 332
    if-eqz v8, :cond_11

    .line 333
    .line 334
    aget-object v8, v1, v7

    .line 335
    .line 336
    if-eqz v8, :cond_10

    .line 337
    .line 338
    iget v9, p0, Lׅ/t11;->i:I

    .line 339
    .line 340
    iget v10, v8, Lׅ/xw;->A:I

    .line 341
    .line 342
    invoke-static {v9, v10, v0, v3}, Lׅ/ww0;->Х(IIII)[I

    .line 343
    .line 344
    .line 345
    move-result-object v9

    .line 346
    iget v10, v8, Lׅ/xw;->X:I

    .line 347
    .line 348
    aput v10, v9, v2

    .line 349
    .line 350
    aput v0, v9, v4

    .line 351
    .line 352
    iget v8, v8, Lׅ/xw;->x:F

    .line 353
    .line 354
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 355
    .line 356
    .line 357
    move-result v8

    .line 358
    const/16 v10, 0xa

    .line 359
    .line 360
    aput v8, v9, v10

    .line 361
    .line 362
    const/4 v8, 0x0

    .line 363
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 364
    .line 365
    .line 366
    move-result v8

    .line 367
    const/16 v10, 0xb

    .line 368
    .line 369
    aput v8, v9, v10

    .line 370
    .line 371
    iget-object v8, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 372
    .line 373
    invoke-virtual {v8, v9}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c([I)Z

    .line 374
    .line 375
    .line 376
    goto :goto_7

    .line 377
    :cond_10
    if-eqz v7, :cond_11

    .line 378
    .line 379
    new-instance v8, Ljava/lang/StringBuilder;

    .line 380
    .line 381
    const-string v9, "null dspparam="

    .line 382
    .line 383
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v8

    .line 393
    const-string v9, "PaDSPIController"

    .line 394
    .line 395
    invoke-static {v9, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 396
    .line 397
    .line 398
    :cond_11
    :goto_7
    add-int/lit8 v7, v7, 0x1

    .line 399
    .line 400
    goto :goto_6

    .line 401
    :cond_12
    return-void
.end method

.method public final t()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/s;->Х()V

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, Lׅ/s;->K:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/v8;

    .line 9
    .line 10
    const/4 v1, 0x6

    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter v0

    .line 17
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    const v2, 0x7f0d00f2

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-interface {v1, v2, v3, v3, p0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lׅ/t11;->y:Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 29
    .line 30
    .line 31
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 32
    .line 33
    iput-object v1, p0, Lׅ/t11;->y:Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    iget-object v2, p0, Lׅ/t11;->K:Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    invoke-interface {v2, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lׅ/t11;->K:Lcom/maxmpz/widget/MsgBus;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    monitor-exit v0

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception v1

    .line 45
    monitor-exit v0

    .line 46
    throw v1
.end method

.method public final u()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/t11;->O:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Lׅ/t11;->O:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lׅ/t11;->о:I

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lׅ/t11;->s(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final v()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 7
    .line 8
    array-length v2, v1

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v2, :cond_0

    .line 11
    .line 12
    aget-object v4, v1, v3

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    invoke-virtual {v4, v5}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 16
    .line 17
    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/high16 v1, 0x200000

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Lׅ/t11;->s(I)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-virtual {p0, v1}, Lׅ/t11;->V(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lׅ/t11;->i0(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lׅ/t11;->Y(Z)V

    .line 34
    .line 35
    .line 36
    const/high16 v2, 0x3f800000    # 1.0f

    .line 37
    .line 38
    invoke-virtual {p0, v2}, Lׅ/t11;->c0(F)Z

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Lׅ/s;->e(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    monitor-exit v0

    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception v1

    .line 49
    monitor-exit v0

    .line 50
    throw v1
.end method

.method public final w()V
    .locals 14

    .line 1
    iget-object v1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-virtual {p0, v0}, Lׅ/t11;->I(F)Z

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {p0, v2}, Lׅ/t11;->a0(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lׅ/t11;->f0(F)Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lׅ/t11;->h0(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2}, Lׅ/t11;->b0(Z)V

    .line 19
    .line 20
    .line 21
    const/high16 v0, 0x3f000000    # 0.5f

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lׅ/t11;->g0(F)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    monitor-exit v1

    .line 27
    iget-object v2, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const v4, 0x7f0d00f4

    .line 32
    .line 33
    .line 34
    move-object v7, p0

    .line 35
    move-object v3, p0

    .line 36
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v8, v3, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    const/4 v12, 0x0

    .line 42
    const/4 v13, 0x0

    .line 43
    const v10, 0x7f0d03f4

    .line 44
    .line 45
    .line 46
    const/4 v11, 0x0

    .line 47
    move-object v9, v3

    .line 48
    invoke-interface/range {v8 .. v13}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    monitor-exit v1

    .line 54
    throw v0
.end method

.method public final x()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-object v0, v0, Lׅ/s;->y:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/mq;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/mq;->B:Ljava/lang/String;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const-string v0, ""
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit v1

    .line 20
    return-object v0

    .line 21
    :goto_1
    monitor-exit v1

    .line 22
    throw v0
.end method

.method public final y()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 5
    .line 6
    invoke-virtual {v1}, Lׅ/s;->Р()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    .line 11
    return-object v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public final z()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    const/16 v3, 0x8

    .line 9
    .line 10
    if-ge v2, v3, :cond_0

    .line 11
    .line 12
    iget-object v3, p0, Lׅ/t11;->g:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 13
    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-virtual {v0, v3, v2, v4}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->p(Lׅ/d51;IF)Z

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0, v1}, Lׅ/t11;->d0(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v5, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    const v7, 0x7f0d00f5

    .line 29
    .line 30
    .line 31
    move-object v10, p0

    .line 32
    move-object v6, p0

    .line 33
    invoke-interface/range {v5 .. v10}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, v6, Lׅ/t11;->x:Ljava/lang/Object;

    .line 37
    .line 38
    monitor-enter v1

    .line 39
    :try_start_0
    iget-object v0, v6, Lׅ/t11;->Р:Lׅ/s;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/s;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    monitor-exit v1

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    monitor-exit v1

    .line 48
    throw v0
.end method

.method public final А(Ljava/lang/StringBuilder;Z)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "\n"

    .line 6
    .line 7
    iget-object v3, v1, Lׅ/t11;->h:Lׅ/m31;

    .line 8
    .line 9
    iget-wide v3, v3, Lׅ/m31;->В:J

    .line 10
    .line 11
    const-wide/32 v5, 0x8000000

    .line 12
    .line 13
    .line 14
    and-long/2addr v5, v3

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x1

    .line 17
    const-wide/16 v9, 0x0

    .line 18
    .line 19
    cmp-long v11, v5, v9

    .line 20
    .line 21
    if-eqz v11, :cond_0

    .line 22
    .line 23
    const/4 v5, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v5, 0x0

    .line 26
    :goto_0
    iget-object v6, v1, Lׅ/t11;->P:Lׅ/hq;

    .line 27
    .line 28
    const/4 v11, 0x2

    .line 29
    const/4 v12, 0x0

    .line 30
    iget-object v13, v1, Lׅ/t11;->B:Landroid/content/Context;

    .line 31
    .line 32
    if-eqz p2, :cond_14

    .line 33
    .line 34
    const-wide/32 v14, 0x800000

    .line 35
    .line 36
    .line 37
    and-long/2addr v14, v3

    .line 38
    cmp-long v2, v14, v9

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    const-string v2, "FSR "

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    :cond_1
    const-wide/32 v14, 0x2000000

    .line 48
    .line 49
    .line 50
    and-long/2addr v14, v3

    .line 51
    cmp-long v2, v14, v9

    .line 52
    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    const-string v2, "P64 "

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    :cond_2
    if-eqz v5, :cond_3

    .line 61
    .line 62
    const-string v2, "PBP "

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    :cond_3
    const-wide/32 v14, 0x4000000

    .line 68
    .line 69
    .line 70
    and-long/2addr v3, v14

    .line 71
    cmp-long v2, v3, v9

    .line 72
    .line 73
    if-eqz v2, :cond_4

    .line 74
    .line 75
    const-string v2, "DSDR "

    .line 76
    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    :cond_4
    iget-object v2, v1, Lׅ/t11;->h:Lׅ/m31;

    .line 81
    .line 82
    iget-object v2, v2, Lׅ/m31;->Р:Lׅ/w82;

    .line 83
    .line 84
    iget-object v2, v2, Lׅ/w82;->A:Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v2, " "

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    :cond_5
    if-nez v5, :cond_1e

    .line 97
    .line 98
    iget-object v2, v1, Lׅ/t11;->h:Lׅ/m31;

    .line 99
    .line 100
    iget-wide v3, v2, Lׅ/m31;->В:J

    .line 101
    .line 102
    const-wide/16 v14, 0x90

    .line 103
    .line 104
    and-long/2addr v3, v14

    .line 105
    const/16 v5, 0x20

    .line 106
    .line 107
    cmp-long v14, v3, v9

    .line 108
    .line 109
    if-eqz v14, :cond_6

    .line 110
    .line 111
    const-string v2, "DVC "

    .line 112
    .line 113
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_6
    iget-wide v3, v2, Lׅ/m31;->р:J

    .line 118
    .line 119
    const-wide/16 v14, 0x10

    .line 120
    .line 121
    and-long/2addr v3, v14

    .line 122
    cmp-long v14, v3, v9

    .line 123
    .line 124
    if-eqz v14, :cond_8

    .line 125
    .line 126
    iget-object v2, v2, Lׅ/m31;->Н:Lׅ/pz0;

    .line 127
    .line 128
    iget v2, v2, Lׅ/pz0;->y:I

    .line 129
    .line 130
    and-int/2addr v2, v8

    .line 131
    if-nez v2, :cond_7

    .line 132
    .line 133
    sget-object v2, Lׅ/p20;->H:Lׅ/mt1;

    .line 134
    .line 135
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 136
    .line 137
    if-eqz v2, :cond_8

    .line 138
    .line 139
    :cond_7
    const v2, 0x7f080665

    .line 140
    .line 141
    .line 142
    invoke-virtual {v13, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    :cond_8
    :goto_1
    iget-boolean v2, v1, Lׅ/t11;->О:Z

    .line 153
    .line 154
    if-eqz v2, :cond_a

    .line 155
    .line 156
    const-string v2, "EQ "

    .line 157
    .line 158
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v6}, Lׅ/iq;->К()Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_9

    .line 166
    .line 167
    const-string v2, "PARAM"

    .line 168
    .line 169
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    :cond_9
    iget-object v2, v6, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 176
    .line 177
    array-length v2, v2

    .line 178
    sub-int/2addr v2, v11

    .line 179
    invoke-static {v7, v2}, Ljava/lang/Math;->max(II)I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    :cond_a
    iget-boolean v2, v1, Lׅ/t11;->p:Z

    .line 190
    .line 191
    if-eqz v2, :cond_b

    .line 192
    .line 193
    const-string v2, "TON "

    .line 194
    .line 195
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    :cond_b
    iget-object v2, v6, Lׅ/hq;->у:[Lׅ/xw;

    .line 199
    .line 200
    aget-object v2, v2, v8

    .line 201
    .line 202
    if-eqz v2, :cond_c

    .line 203
    .line 204
    iget v2, v2, Lׅ/xw;->X:I

    .line 205
    .line 206
    if-ne v2, v8, :cond_c

    .line 207
    .line 208
    const-string v2, "LMT "

    .line 209
    .line 210
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    :cond_c
    iget-object v2, v6, Lׅ/hq;->у:[Lׅ/xw;

    .line 214
    .line 215
    aget-object v2, v2, v11

    .line 216
    .line 217
    if-eqz v2, :cond_d

    .line 218
    .line 219
    iget v2, v2, Lׅ/xw;->x:F

    .line 220
    .line 221
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    goto :goto_2

    .line 226
    :cond_d
    move-object v2, v12

    .line 227
    :goto_2
    const/4 v3, 0x0

    .line 228
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Float;F)Z

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    if-nez v2, :cond_e

    .line 233
    .line 234
    const-string v2, "STX "

    .line 235
    .line 236
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    :cond_e
    iget-object v2, v6, Lׅ/hq;->у:[Lׅ/xw;

    .line 240
    .line 241
    const/4 v4, 0x3

    .line 242
    aget-object v2, v2, v4

    .line 243
    .line 244
    if-eqz v2, :cond_f

    .line 245
    .line 246
    iget v2, v2, Lׅ/xw;->x:F

    .line 247
    .line 248
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 249
    .line 250
    .line 251
    move-result-object v12

    .line 252
    :cond_f
    invoke-static {v12, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Float;F)Z

    .line 253
    .line 254
    .line 255
    move-result v2

    .line 256
    if-nez v2, :cond_10

    .line 257
    .line 258
    const-string v2, "BAL "

    .line 259
    .line 260
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    :cond_10
    iget-boolean v2, v1, Lׅ/t11;->n:Z

    .line 264
    .line 265
    if-eqz v2, :cond_11

    .line 266
    .line 267
    iget-object v2, v1, Lׅ/t11;->k:Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;

    .line 268
    .line 269
    iget-boolean v2, v2, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 270
    .line 271
    if-eqz v2, :cond_11

    .line 272
    .line 273
    const-string v2, "TMP "

    .line 274
    .line 275
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    :cond_11
    iget-object v2, v6, Lׅ/hq;->у:[Lׅ/xw;

    .line 279
    .line 280
    aget-object v2, v2, v4

    .line 281
    .line 282
    if-eqz v2, :cond_12

    .line 283
    .line 284
    iget v2, v2, Lׅ/xw;->X:I

    .line 285
    .line 286
    if-ne v2, v8, :cond_12

    .line 287
    .line 288
    const-string v2, "MON "

    .line 289
    .line 290
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    :cond_12
    iget-boolean v2, v1, Lׅ/t11;->n:Z

    .line 294
    .line 295
    if-eqz v2, :cond_13

    .line 296
    .line 297
    iget-object v2, v1, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 298
    .line 299
    iget-boolean v2, v2, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 300
    .line 301
    if-eqz v2, :cond_13

    .line 302
    .line 303
    const-string v2, "REV "

    .line 304
    .line 305
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    :cond_13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    if-lez v2, :cond_1e

    .line 313
    .line 314
    sub-int/2addr v2, v8

    .line 315
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->charAt(I)C

    .line 316
    .line 317
    .line 318
    move-result v3

    .line 319
    if-ne v3, v5, :cond_1e

    .line 320
    .line 321
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 322
    .line 323
    .line 324
    goto/16 :goto_7

    .line 325
    .line 326
    :cond_14
    if-nez v5, :cond_1e

    .line 327
    .line 328
    new-instance v3, Ljava/util/Formatter;

    .line 329
    .line 330
    new-instance v4, Ljava/lang/StringBuilder;

    .line 331
    .line 332
    const/16 v5, 0x80

    .line 333
    .line 334
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 335
    .line 336
    .line 337
    invoke-direct {v3, v4}, Ljava/util/Formatter;-><init>(Ljava/lang/Appendable;)V

    .line 338
    .line 339
    .line 340
    :try_start_0
    invoke-virtual {v3}, Ljava/util/Formatter;->out()Ljava/lang/Appendable;

    .line 341
    .line 342
    .line 343
    move-result-object v4

    .line 344
    const-string v5, "null cannot be cast to non-null type java.lang.StringBuilder"

    .line 345
    .line 346
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    check-cast v4, Ljava/lang/StringBuilder;

    .line 350
    .line 351
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v6}, Lׅ/iq;->К()Z

    .line 355
    .line 356
    .line 357
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 358
    const-string v5, " ("

    .line 359
    .line 360
    const-string v9, ")"

    .line 361
    .line 362
    if-eqz v4, :cond_15

    .line 363
    .line 364
    :try_start_1
    const-string v4, "("

    .line 365
    .line 366
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    iget-object v4, v6, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 370
    .line 371
    array-length v4, v4

    .line 372
    sub-int/2addr v4, v11

    .line 373
    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    .line 374
    .line 375
    .line 376
    move-result v4

    .line 377
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 378
    .line 379
    .line 380
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    goto :goto_4

    .line 384
    :catchall_0
    move-exception v0

    .line 385
    move-object v2, v0

    .line 386
    goto/16 :goto_6

    .line 387
    .line 388
    :cond_15
    iget-object v4, v6, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 389
    .line 390
    array-length v4, v4

    .line 391
    sub-int/2addr v4, v11

    .line 392
    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    .line 393
    .line 394
    .line 395
    move-result v4

    .line 396
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    iget-object v4, v6, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 400
    .line 401
    array-length v6, v4

    .line 402
    if-lt v6, v11, :cond_16

    .line 403
    .line 404
    aget-object v6, v4, v11

    .line 405
    .line 406
    goto :goto_3

    .line 407
    :cond_16
    move-object v6, v12

    .line 408
    :goto_3
    array-length v10, v4

    .line 409
    if-lt v10, v11, :cond_17

    .line 410
    .line 411
    array-length v10, v4

    .line 412
    sub-int/2addr v10, v8

    .line 413
    aget-object v12, v4, v10

    .line 414
    .line 415
    :cond_17
    if-eqz v6, :cond_18

    .line 416
    .line 417
    if-eqz v12, :cond_18

    .line 418
    .line 419
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 420
    .line 421
    .line 422
    iget-object v4, v6, Lcom/maxmpz/dsp/data/Band;->x:Ljava/lang/String;

    .line 423
    .line 424
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    const-string v4, " - "

    .line 428
    .line 429
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    iget-object v4, v12, Lcom/maxmpz/dsp/data/Band;->x:Ljava/lang/String;

    .line 433
    .line 434
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    const-string v4, ", Q: "

    .line 438
    .line 439
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    const-string v4, "%.2f"

    .line 443
    .line 444
    invoke-virtual {v6}, Lcom/maxmpz/dsp/data/Band;->А()F

    .line 445
    .line 446
    .line 447
    move-result v6

    .line 448
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 449
    .line 450
    .line 451
    move-result-object v6

    .line 452
    new-array v10, v8, [Ljava/lang/Object;

    .line 453
    .line 454
    aput-object v6, v10, v7

    .line 455
    .line 456
    invoke-virtual {v3, v4, v10}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 461
    .line 462
    .line 463
    const/16 v4, 0x29

    .line 464
    .line 465
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 466
    .line 467
    .line 468
    :cond_18
    :goto_4
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 469
    .line 470
    .line 471
    invoke-virtual {v3}, Ljava/util/Formatter;->close()V

    .line 472
    .line 473
    .line 474
    iget-boolean v3, v1, Lׅ/t11;->О:Z

    .line 475
    .line 476
    if-nez v3, :cond_19

    .line 477
    .line 478
    const v3, 0x7f080251

    .line 479
    .line 480
    .line 481
    invoke-virtual {v13, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v3

    .line 485
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 489
    .line 490
    .line 491
    :cond_19
    invoke-virtual {v1}, Lׅ/t11;->g()Z

    .line 492
    .line 493
    .line 494
    move-result v2

    .line 495
    if-eqz v2, :cond_1a

    .line 496
    .line 497
    const v2, 0x7f080385

    .line 498
    .line 499
    .line 500
    invoke-virtual {v13, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v2

    .line 504
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 505
    .line 506
    .line 507
    const/4 v7, 0x1

    .line 508
    :cond_1a
    invoke-virtual {v1}, Lׅ/t11;->i()Z

    .line 509
    .line 510
    .line 511
    move-result v2

    .line 512
    const-string v3, "%"

    .line 513
    .line 514
    const-string v4, ", "

    .line 515
    .line 516
    if-eqz v2, :cond_1c

    .line 517
    .line 518
    if-eqz v7, :cond_1b

    .line 519
    .line 520
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    :cond_1b
    const v2, 0x7f0809e2

    .line 524
    .line 525
    .line 526
    invoke-virtual {v13, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 531
    .line 532
    .line 533
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 534
    .line 535
    .line 536
    invoke-virtual {v1}, Lׅ/t11;->H()F

    .line 537
    .line 538
    .line 539
    move-result v2

    .line 540
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->А(F)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    goto :goto_5

    .line 554
    :cond_1c
    move v8, v7

    .line 555
    :goto_5
    if-eqz v8, :cond_1d

    .line 556
    .line 557
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    :cond_1d
    const v2, 0x7f080106

    .line 561
    .line 562
    .line 563
    invoke-virtual {v13, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v2

    .line 567
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 568
    .line 569
    .line 570
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 571
    .line 572
    .line 573
    invoke-virtual {v1}, Lׅ/t11;->A()F

    .line 574
    .line 575
    .line 576
    move-result v2

    .line 577
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->А(F)Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v2

    .line 581
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 582
    .line 583
    .line 584
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v1}, Lׅ/t11;->h()Z

    .line 591
    .line 592
    .line 593
    move-result v2

    .line 594
    if-eqz v2, :cond_1e

    .line 595
    .line 596
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 597
    .line 598
    .line 599
    const v2, 0x7f080414

    .line 600
    .line 601
    .line 602
    invoke-virtual {v13, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    goto :goto_7

    .line 610
    :goto_6
    :try_start_2
    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 611
    :catchall_1
    move-exception v0

    .line 612
    invoke-static {v3, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 613
    .line 614
    .line 615
    throw v0

    .line 616
    :cond_1e
    :goto_7
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 617
    .line 618
    .line 619
    move-result v2

    .line 620
    if-nez v2, :cond_1f

    .line 621
    .line 622
    const-string v2, "-:-"

    .line 623
    .line 624
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 625
    .line 626
    .line 627
    :cond_1f
    return-void
.end method

.method public final В(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/high16 p1, 0x400000

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lׅ/t11;->s(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p1, v0}, Lׅ/s;->e(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final К()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->j:Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, v0, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/yi1;

    .line 5
    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v1, Lׅ/yi1;->В:Ljava/lang/String;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0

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

.method public final Н(Z)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    invoke-virtual {p0, v0, p1}, Lׅ/t11;->А(Ljava/lang/StringBuilder;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit v1

    .line 13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    monitor-exit v1

    .line 20
    throw p1
.end method

.method public final О()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/t11;->h:Lׅ/m31;

    .line 2
    .line 3
    iget-wide v0, v0, Lׅ/m31;->В:J

    .line 4
    .line 5
    const-wide/16 v2, 0x40

    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    cmp-long v5, v0, v2

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v4}, Lׅ/t11;->V(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v4}, Lׅ/t11;->i0(Z)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lׅ/t11;->р:Z

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-boolean v0, p0, Lׅ/t11;->р:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iput-boolean v4, p0, Lׅ/t11;->р:Z

    .line 30
    .line 31
    sget-object v0, Lׅ/kq;->H:Lׅ/zh0;

    .line 32
    .line 33
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lׅ/t11;->V(Z)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lׅ/kq;->Р:Lׅ/zh0;

    .line 39
    .line 40
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lׅ/t11;->i0(Z)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/t11;->h:Lׅ/m31;

    .line 46
    .line 47
    iget-object v0, v0, Lׅ/m31;->Р:Lׅ/w82;

    .line 48
    .line 49
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 50
    .line 51
    iget-object v2, v1, Lׅ/hq;->K:Lׅ/w82;

    .line 52
    .line 53
    if-eq v2, v0, :cond_2

    .line 54
    .line 55
    iput-object v0, v1, Lׅ/hq;->K:Lׅ/w82;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    packed-switch v0, :pswitch_data_0

    .line 62
    .line 63
    .line 64
    new-instance v0, Lׅ/zm;

    .line 65
    .line 66
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :pswitch_0
    sget-object v0, Lׅ/hq;->О:Lׅ/v82;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :pswitch_1
    sget-object v0, Lׅ/hq;->р:Lׅ/v82;

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :pswitch_2
    sget-object v0, Lׅ/hq;->p:Lׅ/v82;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :pswitch_3
    sget-object v0, Lׅ/hq;->P:Lׅ/v82;

    .line 80
    .line 81
    :goto_1
    iput-object v0, v1, Lׅ/hq;->К:Lׅ/v82;

    .line 82
    .line 83
    :cond_2
    return-void

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_3
    .end packed-switch
.end method

.method public final Р()[Lcom/maxmpz/dsp/data/Band;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v2, v1, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 7
    .line 8
    iget-object v1, v1, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 9
    .line 10
    const/4 v3, 0x2

    .line 11
    new-array v3, v3, [Lcom/maxmpz/dsp/data/Band;

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    aput-object v2, v3, v4

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    aput-object v1, v3, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    monitor-exit v0

    .line 20
    return-object v3

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    monitor-exit v0

    .line 23
    throw v1
.end method

.method public final С()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->B:Landroid/content/Context;

    .line 5
    .line 6
    const v2, 0x7f0d0036

    .line 7
    .line 8
    .line 9
    invoke-static {v1, v2, p0}, Lcom/maxmpz/widget/MsgBusHelper;->B(Landroid/content/Context;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lׅ/t11;->y:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/t11;->B:Landroid/content/Context;

    .line 16
    .line 17
    const v2, 0x7f0d015b

    .line 18
    .line 19
    .line 20
    invoke-static {v1, v2, p0}, Lcom/maxmpz/widget/MsgBusHelper;->B(Landroid/content/Context;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, Lׅ/t11;->K:Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    invoke-virtual {p0}, Lׅ/t11;->о()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lׅ/t11;->u()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    monitor-exit v0

    .line 33
    iget-object v0, p0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    const v1, 0x7f0d00f1

    .line 36
    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-interface {v0, v1, v2, v2, p0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    monitor-exit v0

    .line 45
    throw v1
.end method

.method public final Х()Lׅ/r71;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s;->X:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-object v2, v0, Lׅ/s;->Р:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v2, Lׅ/jq;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lׅ/t11;

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Lׅ/jq;->Х(Lׅ/iq;)Lׅ/r71;

    .line 17
    .line 18
    .line 19
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    monitor-exit v1

    .line 21
    return-object v0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    monitor-exit v1

    .line 24
    throw v0
.end method

.method public final о()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/t11;->Р:Lׅ/s;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s;->Х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/t11;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/s;->К:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lׅ/oq;

    .line 10
    .line 11
    iget-boolean v3, v2, Lׅ/oq;->В:Z

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget v3, v1, Lׅ/t11;->O:I

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    add-int/2addr v3, v4

    .line 20
    iput v3, v1, Lׅ/t11;->O:I

    .line 21
    .line 22
    :try_start_0
    invoke-virtual {v0}, Lׅ/s;->В()V

    .line 23
    .line 24
    .line 25
    iget v3, v1, Lׅ/t11;->c:I

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Lׅ/t11;->s(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lׅ/t11;->u()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lׅ/s;->Х()V

    .line 34
    .line 35
    .line 36
    iget-object v0, v0, Lׅ/s;->у:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lׅ/lq;

    .line 39
    .line 40
    iget v0, v0, Lׅ/lq;->В:I

    .line 41
    .line 42
    iput v0, v2, Lׅ/oq;->y:I

    .line 43
    .line 44
    iput-boolean v4, v2, Lׅ/oq;->В:Z

    .line 45
    .line 46
    return-void

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    invoke-virtual {v1}, Lׅ/t11;->u()V

    .line 49
    .line 50
    .line 51
    throw v0
.end method

.method public final р()Lׅ/w82;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/hq;->K:Lׅ/w82;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-object v1

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    monitor-exit v0

    .line 12
    throw v1
.end method

.method public final с()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lׅ/t11;->n:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-boolean v1, p0, Lׅ/t11;->О:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-boolean v1, p0, Lׅ/t11;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    :goto_0
    monitor-exit v0

    .line 22
    return v1

    .line 23
    :goto_1
    monitor-exit v0

    .line 24
    throw v1
.end method

.method public final у()F
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget v1, v1, Lׅ/iq;->х:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    const/high16 v2, 0x42c80000    # 100.0f

    .line 9
    .line 10
    div-float/2addr v1, v2

    .line 11
    monitor-exit v0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0

    .line 15
    throw v1
.end method

.method public final х()F
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/t11;->P:Lׅ/hq;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 7
    .line 8
    iget v1, v1, Lcom/maxmpz/dsp/data/Band;->X:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method
