.class public final Lׅ/s01;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final Н:[J


# instance fields
.field public A:Z

.field public final B:Ljava/lang/Object;

.field public K:Z

.field public X:Lׅ/oz0;

.field public x:Lׅ/r01;

.field public final y:Ljava/util/ArrayList;

.field public final А:Lׅ/yx;

.field public final В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public К:I

.field public Х:Ljava/lang/Thread;

.field public у:Lׅ/m31;

.field public х:Lcom/maxmpz/audioplayer/processing/Pipeline2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/s01;->Н:[J

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 8
        0xc8
        0x1f4
        0x3e8
    .end array-data
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Ljava/lang/Object;Lׅ/uz0;Landroid/media/AudioManager;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/s01;->B:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Lׅ/yx;

    .line 9
    .line 10
    iget-object v1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 11
    .line 12
    invoke-virtual {p3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object v5, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    new-instance v6, Lׅ/О;

    .line 19
    .line 20
    const/16 p1, 0x12

    .line 21
    .line 22
    invoke-direct {v6, p1, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    move-object v3, p0

    .line 26
    move-object v4, p4

    .line 27
    invoke-direct/range {v0 .. v6}, Lׅ/yx;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;Landroid/os/Looper;Lׅ/s01;Landroid/media/AudioManager;Lcom/maxmpz/widget/MsgBus;Lׅ/О;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, v3, Lׅ/s01;->А:Lׅ/yx;

    .line 31
    .line 32
    sget-object p1, Lׅ/oz0;->А:Lׅ/oz0;

    .line 33
    .line 34
    iput-object p1, v3, Lׅ/s01;->X:Lׅ/oz0;

    .line 35
    .line 36
    new-instance p1, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, v3, Lׅ/s01;->y:Ljava/util/ArrayList;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/n11;->А()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/n11;->В()V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, v0, Lׅ/n11;->К:Z

    .line 13
    .line 14
    iput-boolean v1, v0, Lׅ/n11;->K:Z

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 19
    .line 20
    const/16 v2, 0x1d

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 28
    .line 29
    invoke-virtual {v0}, Lׅ/ju;->B()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    iget-object v2, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 37
    .line 38
    iget-object v2, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d:Lׅ/t01;

    .line 39
    .line 40
    invoke-virtual {v2, v0}, Lׅ/t01;->B(Lcom/maxmpz/audioplayer/processing/Pipeline2;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    if-eqz v0, :cond_4

    .line 44
    .line 45
    iget-boolean v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->K:Z

    .line 46
    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->b(I)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :try_start_0
    iget-object v2, p0, Lׅ/s01;->Х:Ljava/lang/Thread;

    .line 53
    .line 54
    if-eqz v2, :cond_3

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    const/16 p1, 0x1388

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const/16 p1, 0xbb8

    .line 62
    .line 63
    :goto_0
    int-to-long v3, p1

    .line 64
    invoke-virtual {v2, v3, v4}, Ljava/lang/Thread;->join(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catch_0
    move-exception p1

    .line 69
    const-string v2, "PSPipelineManager"

    .line 70
    .line 71
    const-string v3, ""

    .line 72
    .line 73
    invoke-static {v2, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 74
    .line 75
    .line 76
    :cond_3
    :goto_1
    iget-object p1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->x:Lׅ/t11;

    .line 77
    .line 78
    iget-object p1, p1, Lׅ/t11;->Р:Lׅ/s;

    .line 79
    .line 80
    invoke-virtual {p1}, Lׅ/s;->d()V

    .line 81
    .line 82
    .line 83
    :cond_4
    iget-object p1, p0, Lׅ/s01;->B:Ljava/lang/Object;

    .line 84
    .line 85
    monitor-enter p1

    .line 86
    :try_start_1
    iput-boolean v1, p0, Lׅ/s01;->A:Z

    .line 87
    .line 88
    const/4 v2, 0x0

    .line 89
    iput-object v2, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 90
    .line 91
    monitor-exit p1

    .line 92
    iput-boolean v1, p0, Lׅ/s01;->K:Z

    .line 93
    .line 94
    iput-object v2, p0, Lׅ/s01;->у:Lׅ/m31;

    .line 95
    .line 96
    iput v1, p0, Lׅ/s01;->К:I

    .line 97
    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    iget-object p1, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 101
    .line 102
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 103
    .line 104
    const v0, 0x7f0d0093

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, v0, v1, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_5
    return-void

    .line 111
    :catchall_0
    move-exception v0

    .line 112
    monitor-exit p1

    .line 113
    throw v0
.end method

.method public final B()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/s01;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lׅ/s01;->K:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lׅ/s01;->K:Z

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 16
    .line 17
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d:Lׅ/t01;

    .line 18
    .line 19
    iget-object v2, v1, Lׅ/t01;->X:Ljava/lang/Object;

    .line 20
    .line 21
    monitor-enter v2

    .line 22
    :try_start_0
    iget v3, v1, Lׅ/t01;->y:I

    .line 23
    .line 24
    add-int/2addr v3, v0

    .line 25
    iput v3, v1, Lׅ/t01;->y:I

    .line 26
    .line 27
    iget v0, v1, Lׅ/t01;->y:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    monitor-exit v2

    .line 30
    new-instance v2, Ljava/lang/Thread;

    .line 31
    .line 32
    new-instance v3, Lׅ/s0;

    .line 33
    .line 34
    const/4 v4, 0x6

    .line 35
    invoke-direct {v3, v0, v4, v1}, Lׅ/s0;-><init>(IILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "pipeline"

    .line 39
    .line 40
    invoke-direct {v2, v3, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 44
    .line 45
    .line 46
    iput-object v2, p0, Lׅ/s01;->Х:Ljava/lang/Thread;

    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    monitor-exit v2

    .line 51
    throw v0

    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method public final H(Lcom/maxmpz/audioplayer/processing/Pipeline2;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/s01;->y:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    instance-of v4, v3, [I

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    check-cast v3, [I

    .line 21
    .line 22
    invoke-virtual {p1, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c([I)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    instance-of v4, v3, Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    check-cast v3, Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    invoke-virtual {p1, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->B(Ljava/nio/ByteBuffer;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance v4, Ljava/lang/RuntimeException;

    .line 37
    .line 38
    new-instance v5, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v6, "Bad pending msg="

    .line 41
    .line 42
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-direct {v4, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v3, "PSPipelineManager"

    .line 56
    .line 57
    const-string v5, ""

    .line 58
    .line 59
    invoke-static {v3, v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final K(Lׅ/m31;)Lׅ/n31;
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    return-object v3

    .line 11
    :cond_0
    iget-object v4, v1, Lׅ/s01;->у:Lׅ/m31;

    .line 12
    .line 13
    iput-object v0, v1, Lׅ/s01;->у:Lׅ/m31;

    .line 14
    .line 15
    iget v5, v1, Lׅ/s01;->К:I

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->K()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    iput v6, v1, Lׅ/s01;->К:I

    .line 22
    .line 23
    iget-wide v7, v0, Lׅ/m31;->В:J

    .line 24
    .line 25
    iget-boolean v9, v0, Lׅ/m31;->H:Z

    .line 26
    .line 27
    const/4 v11, 0x3

    .line 28
    const-wide/16 v16, 0x0

    .line 29
    .line 30
    if-eqz v9, :cond_b

    .line 31
    .line 32
    if-eqz v4, :cond_4

    .line 33
    .line 34
    iget-object v9, v4, Lׅ/m31;->Н:Lׅ/pz0;

    .line 35
    .line 36
    iget v14, v9, Lׅ/pz0;->B:I

    .line 37
    .line 38
    iget-object v3, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 39
    .line 40
    iget v15, v3, Lׅ/pz0;->B:I

    .line 41
    .line 42
    if-ne v14, v15, :cond_4

    .line 43
    .line 44
    iget-object v9, v9, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 45
    .line 46
    iget-object v3, v3, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 47
    .line 48
    invoke-static {v9, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_4

    .line 53
    .line 54
    iget-object v3, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 55
    .line 56
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 57
    .line 58
    iget-object v9, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 59
    .line 60
    iget-object v9, v9, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 61
    .line 62
    iget-boolean v14, v3, Lׅ/z01;->P:Z

    .line 63
    .line 64
    if-nez v14, :cond_1

    .line 65
    .line 66
    goto/16 :goto_1

    .line 67
    .line 68
    :cond_1
    iget-object v14, v3, Lׅ/z01;->H:Lׅ/d11;

    .line 69
    .line 70
    iget-object v15, v9, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 71
    .line 72
    iget v12, v3, Lׅ/z01;->р:I

    .line 73
    .line 74
    iget-object v10, v3, Lׅ/z01;->О:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v13, v14, Lׅ/d11;->А:Lׅ/v8;

    .line 77
    .line 78
    move-wide/from16 v20, v7

    .line 79
    .line 80
    iget-boolean v7, v14, Lׅ/d11;->х:Z

    .line 81
    .line 82
    if-eqz v7, :cond_3

    .line 83
    .line 84
    if-ne v12, v11, :cond_3

    .line 85
    .line 86
    const-string v7, "com.maxmpz.audioplayer/output.usbx"

    .line 87
    .line 88
    invoke-static {v15, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-nez v7, :cond_3

    .line 93
    .line 94
    iget-object v7, v14, Lׅ/d11;->A:Ljava/lang/String;

    .line 95
    .line 96
    if-nez v7, :cond_3

    .line 97
    .line 98
    iget-object v7, v14, Lׅ/d11;->B:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 99
    .line 100
    invoke-static {v7, v10}, Lׅ/iz1;->А(Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-eqz v7, :cond_2

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_2
    const-string v7, "PSRouterUsbExclusiveLock"

    .line 108
    .line 109
    new-instance v8, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string v10, "onOutputPluginChanged USB no longer exclusive uniqName="

    .line 112
    .line 113
    invoke-direct {v8, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v8, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v10, " - re-evaluating route"

    .line 120
    .line 121
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    invoke-static {v7, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    const/4 v7, 0x1

    .line 132
    invoke-virtual {v13, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v13, v7}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 136
    .line 137
    .line 138
    :cond_3
    :goto_0
    iget v7, v9, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 139
    .line 140
    const/high16 v8, 0x10000000

    .line 141
    .line 142
    and-int/2addr v7, v8

    .line 143
    if-nez v7, :cond_5

    .line 144
    .line 145
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 146
    .line 147
    const/16 v8, 0x17

    .line 148
    .line 149
    if-lt v7, v8, :cond_5

    .line 150
    .line 151
    iget v7, v3, Lׅ/z01;->р:I

    .line 152
    .line 153
    if-ne v7, v11, :cond_5

    .line 154
    .line 155
    iget-object v3, v3, Lׅ/z01;->Р:Lׅ/ka1;

    .line 156
    .line 157
    iget-object v7, v3, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v7, Lׅ/mz0;

    .line 160
    .line 161
    if-eqz v7, :cond_5

    .line 162
    .line 163
    iget-object v7, v3, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v7, Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 166
    .line 167
    const v8, 0x7f0d0034

    .line 168
    .line 169
    .line 170
    invoke-static {v7, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 171
    .line 172
    .line 173
    move-result-object v22

    .line 174
    iget-object v7, v3, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 175
    .line 176
    move-object/from16 v27, v7

    .line 177
    .line 178
    check-cast v27, Lׅ/mz0;

    .line 179
    .line 180
    const v24, 0x7f0d03d8

    .line 181
    .line 182
    .line 183
    const/16 v25, 0x3

    .line 184
    .line 185
    const/16 v26, 0x0

    .line 186
    .line 187
    move-object/from16 v23, v3

    .line 188
    .line 189
    invoke-interface/range {v22 .. v27}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_4
    :goto_1
    move-wide/from16 v20, v7

    .line 194
    .line 195
    :cond_5
    :goto_2
    iget-object v3, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 196
    .line 197
    iget v7, v3, Lׅ/pz0;->B:I

    .line 198
    .line 199
    const/4 v8, 0x2

    .line 200
    if-ne v7, v8, :cond_7

    .line 201
    .line 202
    iget-wide v7, v3, Lׅ/pz0;->K:J

    .line 203
    .line 204
    const-wide/16 v9, 0x90

    .line 205
    .line 206
    and-long/2addr v7, v9

    .line 207
    cmp-long v9, v7, v16

    .line 208
    .line 209
    if-nez v9, :cond_6

    .line 210
    .line 211
    iget v7, v3, Lׅ/pz0;->y:I

    .line 212
    .line 213
    const/16 v19, 0x1

    .line 214
    .line 215
    and-int/lit8 v7, v7, 0x1

    .line 216
    .line 217
    if-eqz v7, :cond_7

    .line 218
    .line 219
    :cond_6
    const/4 v7, 0x1

    .line 220
    goto :goto_3

    .line 221
    :cond_7
    const/4 v7, 0x0

    .line 222
    :goto_3
    iget-object v8, v1, Lׅ/s01;->А:Lׅ/yx;

    .line 223
    .line 224
    iget-object v9, v8, Lׅ/yx;->A:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast v9, Lׅ/j11;

    .line 227
    .line 228
    iput-boolean v7, v8, Lׅ/yx;->В:Z

    .line 229
    .line 230
    if-eqz v7, :cond_9

    .line 231
    .line 232
    iget v10, v9, Lׅ/j11;->Х:I

    .line 233
    .line 234
    if-nez v10, :cond_8

    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_8
    sget-object v10, Lׅ/p20;->Р:Lׅ/mt1;

    .line 238
    .line 239
    iget-boolean v10, v10, Lׅ/hh;->А:Z

    .line 240
    .line 241
    if-eqz v10, :cond_9

    .line 242
    .line 243
    sget-object v10, Lׅ/p20;->H:Lׅ/mt1;

    .line 244
    .line 245
    iget-boolean v10, v10, Lׅ/hh;->А:Z

    .line 246
    .line 247
    if-eqz v10, :cond_9

    .line 248
    .line 249
    const/4 v10, 0x1

    .line 250
    goto :goto_5

    .line 251
    :cond_9
    :goto_4
    const/4 v10, 0x0

    .line 252
    :goto_5
    iget-object v8, v8, Lׅ/yx;->А:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v8, Lׅ/wz0;

    .line 255
    .line 256
    invoke-virtual {v8, v10}, Lׅ/wz0;->A(Z)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    invoke-static {}, Lׅ/mr;->m()Z

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    if-eqz v8, :cond_a

    .line 267
    .line 268
    if-eqz v7, :cond_a

    .line 269
    .line 270
    iget-object v7, v9, Lׅ/j11;->B:Lׅ/gb0;

    .line 271
    .line 272
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    .line 275
    invoke-static {v3}, Lׅ/gb0;->X(Lׅ/pz0;)Z

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    if-eqz v7, :cond_a

    .line 280
    .line 281
    const/4 v7, 0x1

    .line 282
    :goto_6
    const/4 v8, 0x1

    .line 283
    goto :goto_7

    .line 284
    :cond_a
    const/4 v7, 0x0

    .line 285
    goto :goto_6

    .line 286
    :goto_7
    invoke-virtual {v9, v8}, Landroid/os/Handler;->removeMessages(I)V

    .line 287
    .line 288
    .line 289
    invoke-static {v3}, Lׅ/mr;->G(Lׅ/pz0;)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    const/4 v10, 0x0

    .line 294
    invoke-virtual {v9, v8, v7, v10, v3}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    invoke-virtual {v9, v3}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 299
    .line 300
    .line 301
    goto :goto_8

    .line 302
    :cond_b
    move-wide/from16 v20, v7

    .line 303
    .line 304
    :goto_8
    if-ne v5, v6, :cond_12

    .line 305
    .line 306
    invoke-virtual {v0}, Lׅ/m31;->В()Z

    .line 307
    .line 308
    .line 309
    move-result v3

    .line 310
    if-eqz v3, :cond_d

    .line 311
    .line 312
    if-eqz v4, :cond_12

    .line 313
    .line 314
    iget-wide v7, v4, Lׅ/m31;->В:J

    .line 315
    .line 316
    cmp-long v3, v20, v7

    .line 317
    .line 318
    if-nez v3, :cond_12

    .line 319
    .line 320
    iget-object v3, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 321
    .line 322
    iget-object v3, v3, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 323
    .line 324
    iget-object v7, v4, Lׅ/m31;->Н:Lׅ/pz0;

    .line 325
    .line 326
    iget-object v7, v7, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 327
    .line 328
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v3

    .line 332
    if-eqz v3, :cond_12

    .line 333
    .line 334
    iget-object v3, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 335
    .line 336
    iget v7, v3, Lׅ/pz0;->B:I

    .line 337
    .line 338
    iget-object v8, v4, Lׅ/m31;->Н:Lׅ/pz0;

    .line 339
    .line 340
    iget v9, v8, Lׅ/pz0;->B:I

    .line 341
    .line 342
    if-ne v7, v9, :cond_12

    .line 343
    .line 344
    iget-object v3, v3, Lׅ/pz0;->А:Ljava/lang/String;

    .line 345
    .line 346
    iget-object v7, v8, Lׅ/pz0;->А:Ljava/lang/String;

    .line 347
    .line 348
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result v3

    .line 352
    if-eqz v3, :cond_12

    .line 353
    .line 354
    iget-object v3, v0, Lׅ/m31;->Р:Lׅ/w82;

    .line 355
    .line 356
    iget-object v7, v4, Lׅ/m31;->Р:Lׅ/w82;

    .line 357
    .line 358
    if-ne v3, v7, :cond_12

    .line 359
    .line 360
    iget-boolean v3, v3, Lׅ/w82;->y:Z

    .line 361
    .line 362
    if-eqz v3, :cond_c

    .line 363
    .line 364
    iget v3, v0, Lׅ/m31;->P:I

    .line 365
    .line 366
    iget v7, v4, Lׅ/m31;->P:I

    .line 367
    .line 368
    if-ne v3, v7, :cond_12

    .line 369
    .line 370
    :cond_c
    iget-boolean v3, v0, Lׅ/m31;->H:Z

    .line 371
    .line 372
    if-eqz v3, :cond_d

    .line 373
    .line 374
    iget-object v3, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 375
    .line 376
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 377
    .line 378
    invoke-virtual {v3, v0}, Lׅ/ju;->y(Lׅ/m31;)Z

    .line 379
    .line 380
    .line 381
    move-result v7

    .line 382
    iget-object v3, v3, Lׅ/ju;->С:Lׅ/u82;

    .line 383
    .line 384
    instance-of v3, v3, Lׅ/iv;

    .line 385
    .line 386
    if-eq v7, v3, :cond_d

    .line 387
    .line 388
    goto :goto_b

    .line 389
    :cond_d
    iget-boolean v3, v0, Lׅ/m31;->H:Z

    .line 390
    .line 391
    if-eqz v3, :cond_26

    .line 392
    .line 393
    iget-object v3, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 394
    .line 395
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 396
    .line 397
    iget-object v5, v3, Lׅ/ju;->х:Ljava/lang/Object;

    .line 398
    .line 399
    monitor-enter v5

    .line 400
    :try_start_0
    iget-object v6, v3, Lׅ/ju;->О:Lׅ/m31;

    .line 401
    .line 402
    invoke-virtual {v0}, Lׅ/m31;->В()Z

    .line 403
    .line 404
    .line 405
    move-result v7

    .line 406
    if-eqz v7, :cond_10

    .line 407
    .line 408
    sget-object v7, Lׅ/m31;->О:Lׅ/m31;

    .line 409
    .line 410
    if-eq v6, v7, :cond_10

    .line 411
    .line 412
    iget-object v7, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 413
    .line 414
    iget-object v7, v7, Lׅ/pz0;->X:Ljava/lang/String;

    .line 415
    .line 416
    iget-object v8, v6, Lׅ/m31;->Н:Lׅ/pz0;

    .line 417
    .line 418
    iget-object v8, v8, Lׅ/pz0;->X:Ljava/lang/String;

    .line 419
    .line 420
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    move-result v7

    .line 424
    if-eqz v7, :cond_e

    .line 425
    .line 426
    iget-object v7, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 427
    .line 428
    iget-object v7, v7, Lׅ/pz0;->x:Ljava/lang/String;

    .line 429
    .line 430
    iget-object v6, v6, Lׅ/m31;->Н:Lׅ/pz0;

    .line 431
    .line 432
    iget-object v6, v6, Lׅ/pz0;->x:Ljava/lang/String;

    .line 433
    .line 434
    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v6

    .line 438
    if-nez v6, :cond_f

    .line 439
    .line 440
    goto :goto_9

    .line 441
    :catchall_0
    move-exception v0

    .line 442
    goto :goto_a

    .line 443
    :cond_e
    :goto_9
    const/high16 v6, -0x40800000    # -1.0f

    .line 444
    .line 445
    iput v6, v3, Lׅ/ju;->K:F

    .line 446
    .line 447
    iget-object v6, v3, Lׅ/ju;->C:Lׅ/h11;

    .line 448
    .line 449
    iget-object v7, v3, Lׅ/ju;->H:Lׅ/gu;

    .line 450
    .line 451
    invoke-virtual {v6, v7}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 452
    .line 453
    .line 454
    :cond_f
    iput-object v0, v3, Lׅ/ju;->О:Lׅ/m31;

    .line 455
    .line 456
    :cond_10
    iget-object v6, v3, Lׅ/ju;->С:Lׅ/u82;

    .line 457
    .line 458
    invoke-interface {v6}, Lׅ/u82;->B()Z

    .line 459
    .line 460
    .line 461
    move-result v6

    .line 462
    if-eqz v6, :cond_11

    .line 463
    .line 464
    invoke-virtual {v3}, Lׅ/ju;->Р()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 465
    .line 466
    .line 467
    :cond_11
    monitor-exit v5

    .line 468
    goto/16 :goto_18

    .line 469
    .line 470
    :goto_a
    monitor-exit v5

    .line 471
    throw v0

    .line 472
    :cond_12
    :goto_b
    const-wide/16 v7, 0x4000

    .line 473
    .line 474
    and-long v7, v20, v7

    .line 475
    .line 476
    cmp-long v3, v7, v16

    .line 477
    .line 478
    if-eqz v3, :cond_13

    .line 479
    .line 480
    const/4 v3, 0x1

    .line 481
    goto :goto_c

    .line 482
    :cond_13
    const/4 v3, 0x0

    .line 483
    :goto_c
    iget-object v7, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 484
    .line 485
    iget-object v7, v7, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 486
    .line 487
    invoke-virtual {v7, v6, v3}, Lׅ/m01;->А(IZ)V

    .line 488
    .line 489
    .line 490
    const-wide/16 v7, 0x800

    .line 491
    .line 492
    and-long v7, v20, v7

    .line 493
    .line 494
    cmp-long v3, v7, v16

    .line 495
    .line 496
    if-eqz v3, :cond_14

    .line 497
    .line 498
    const/4 v3, 0x1

    .line 499
    goto :goto_d

    .line 500
    :cond_14
    const/4 v3, 0x0

    .line 501
    :goto_d
    sget-object v7, Lׅ/p20;->f:Lׅ/pt1;

    .line 502
    .line 503
    iget v7, v7, Lׅ/zf0;->А:I

    .line 504
    .line 505
    if-eqz v7, :cond_15

    .line 506
    .line 507
    const/4 v7, 0x1

    .line 508
    goto :goto_e

    .line 509
    :cond_15
    const/4 v7, 0x0

    .line 510
    :goto_e
    iget-wide v8, v0, Lׅ/m31;->р:J

    .line 511
    .line 512
    const-wide/high16 v12, 0x2000000000000000L

    .line 513
    .line 514
    and-long/2addr v8, v12

    .line 515
    cmp-long v10, v8, v16

    .line 516
    .line 517
    if-eqz v10, :cond_17

    .line 518
    .line 519
    const-wide/16 v8, 0x8

    .line 520
    .line 521
    and-long v8, v20, v8

    .line 522
    .line 523
    cmp-long v10, v8, v16

    .line 524
    .line 525
    if-eqz v10, :cond_16

    .line 526
    .line 527
    goto :goto_f

    .line 528
    :cond_16
    const/4 v8, 0x0

    .line 529
    goto :goto_10

    .line 530
    :cond_17
    :goto_f
    const/4 v8, 0x1

    .line 531
    :goto_10
    iget-object v9, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 532
    .line 533
    iget-object v9, v9, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 534
    .line 535
    iget-boolean v10, v9, Lׅ/c01;->К:Z

    .line 536
    .line 537
    if-eq v10, v8, :cond_18

    .line 538
    .line 539
    iput-boolean v8, v9, Lׅ/c01;->К:Z

    .line 540
    .line 541
    iget-object v8, v9, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 542
    .line 543
    invoke-virtual {v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 544
    .line 545
    .line 546
    move-result v8

    .line 547
    const/4 v10, 0x1

    .line 548
    if-ne v8, v10, :cond_18

    .line 549
    .line 550
    invoke-virtual {v9}, Lׅ/c01;->X()V

    .line 551
    .line 552
    .line 553
    :cond_18
    iget-object v8, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 554
    .line 555
    iget-object v8, v8, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->j:Lׅ/zz0;

    .line 556
    .line 557
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 558
    .line 559
    .line 560
    const-wide/32 v9, 0x100000

    .line 561
    .line 562
    .line 563
    and-long v9, v20, v9

    .line 564
    .line 565
    cmp-long v12, v9, v16

    .line 566
    .line 567
    if-eqz v12, :cond_19

    .line 568
    .line 569
    const/4 v9, 0x1

    .line 570
    goto :goto_11

    .line 571
    :cond_19
    const/4 v9, 0x0

    .line 572
    :goto_11
    iput-boolean v9, v8, Lׅ/zz0;->х:Z

    .line 573
    .line 574
    const-wide/16 v9, 0x2000

    .line 575
    .line 576
    and-long v9, v20, v9

    .line 577
    .line 578
    cmp-long v12, v9, v16

    .line 579
    .line 580
    if-eqz v12, :cond_1a

    .line 581
    .line 582
    const/4 v9, 0x1

    .line 583
    goto :goto_12

    .line 584
    :cond_1a
    const/4 v9, 0x0

    .line 585
    :goto_12
    iput-boolean v9, v8, Lׅ/zz0;->Х:Z

    .line 586
    .line 587
    if-nez v3, :cond_1c

    .line 588
    .line 589
    iget-object v3, v0, Lׅ/m31;->Р:Lׅ/w82;

    .line 590
    .line 591
    iget-boolean v3, v3, Lׅ/w82;->Р:Z

    .line 592
    .line 593
    if-nez v3, :cond_1c

    .line 594
    .line 595
    if-eqz v7, :cond_1b

    .line 596
    .line 597
    goto :goto_13

    .line 598
    :cond_1b
    const/4 v3, 0x0

    .line 599
    goto :goto_14

    .line 600
    :cond_1c
    :goto_13
    const/4 v3, 0x1

    .line 601
    :goto_14
    iget-object v7, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 602
    .line 603
    iget-object v7, v7, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 604
    .line 605
    iget-object v8, v2, Lcom/maxmpz/audioplayer/processing/Pipeline2;->x:Lׅ/t11;

    .line 606
    .line 607
    invoke-virtual {v7, v8, v0, v3, v6}, Lׅ/ju;->В(Lׅ/t11;Lׅ/m31;ZI)V

    .line 608
    .line 609
    .line 610
    iget-object v7, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 611
    .line 612
    iget-object v7, v7, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->h:Lׅ/m01;

    .line 613
    .line 614
    iget-object v8, v0, Lׅ/m31;->Р:Lׅ/w82;

    .line 615
    .line 616
    sget-object v9, Lׅ/w82;->o:Lׅ/w82;

    .line 617
    .line 618
    if-ne v8, v9, :cond_1d

    .line 619
    .line 620
    const/4 v8, 0x1

    .line 621
    goto :goto_15

    .line 622
    :cond_1d
    const/4 v8, 0x0

    .line 623
    :goto_15
    iget-object v9, v7, Lׅ/m01;->X:Lׅ/ls0;

    .line 624
    .line 625
    if-nez v9, :cond_1e

    .line 626
    .line 627
    goto :goto_17

    .line 628
    :cond_1e
    iget-object v10, v9, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 629
    .line 630
    check-cast v10, Lׅ/fs0;

    .line 631
    .line 632
    iget-object v12, v10, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 633
    .line 634
    iget-object v13, v7, Lׅ/m01;->y:Lׅ/o01;

    .line 635
    .line 636
    if-eqz v3, :cond_21

    .line 637
    .line 638
    if-eqz v13, :cond_1f

    .line 639
    .line 640
    const/4 v3, 0x0

    .line 641
    iput-object v3, v13, Lׅ/o01;->B:Ljava/lang/Object;

    .line 642
    .line 643
    if-eqz v12, :cond_1f

    .line 644
    .line 645
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 646
    .line 647
    .line 648
    new-instance v3, Landroid/media/AudioAttributes$Builder;

    .line 649
    .line 650
    invoke-direct {v3}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v3, v11}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    .line 654
    .line 655
    .line 656
    iget-object v10, v10, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 657
    .line 658
    invoke-virtual {v3}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 659
    .line 660
    .line 661
    move-result-object v3

    .line 662
    invoke-virtual {v10, v3}, Landroid/media/session/MediaSession;->setPlaybackToLocal(Landroid/media/AudioAttributes;)V

    .line 663
    .line 664
    .line 665
    const/4 v10, 0x0

    .line 666
    invoke-virtual {v9, v10}, Lׅ/ls0;->N(Z)V

    .line 667
    .line 668
    .line 669
    const/4 v10, 0x1

    .line 670
    invoke-virtual {v9, v10}, Lׅ/ls0;->N(Z)V

    .line 671
    .line 672
    .line 673
    :cond_1f
    iget-object v3, v7, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 674
    .line 675
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->С:Lׅ/ju;

    .line 676
    .line 677
    invoke-virtual {v3}, Lׅ/ju;->х()I

    .line 678
    .line 679
    .line 680
    move-result v9

    .line 681
    invoke-virtual {v3}, Lׅ/ju;->A()F

    .line 682
    .line 683
    .line 684
    move-result v10

    .line 685
    int-to-float v11, v9

    .line 686
    mul-float v10, v10, v11

    .line 687
    .line 688
    const/high16 v11, 0x3f000000    # 0.5f

    .line 689
    .line 690
    add-float/2addr v10, v11

    .line 691
    float-to-int v10, v10

    .line 692
    new-instance v11, Lׅ/o01;

    .line 693
    .line 694
    if-eqz v8, :cond_20

    .line 695
    .line 696
    const/4 v8, 0x0

    .line 697
    goto :goto_16

    .line 698
    :cond_20
    const/4 v8, 0x2

    .line 699
    :goto_16
    invoke-direct {v11, v8, v9, v10}, Lׅ/o01;-><init>(III)V

    .line 700
    .line 701
    .line 702
    iput-object v3, v11, Lׅ/o01;->B:Ljava/lang/Object;

    .line 703
    .line 704
    iput-object v11, v7, Lׅ/m01;->y:Lׅ/o01;

    .line 705
    .line 706
    if-eqz v12, :cond_24

    .line 707
    .line 708
    invoke-virtual {v12, v11}, Landroid/media/session/MediaSession;->setPlaybackToRemote(Landroid/media/VolumeProvider;)V

    .line 709
    .line 710
    .line 711
    goto :goto_17

    .line 712
    :cond_21
    if-eqz v12, :cond_22

    .line 713
    .line 714
    new-instance v3, Landroid/media/AudioAttributes$Builder;

    .line 715
    .line 716
    invoke-direct {v3}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 717
    .line 718
    .line 719
    invoke-virtual {v3, v11}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    .line 720
    .line 721
    .line 722
    move-result-object v3

    .line 723
    invoke-virtual {v3}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 724
    .line 725
    .line 726
    move-result-object v3

    .line 727
    invoke-virtual {v12, v3}, Landroid/media/session/MediaSession;->setPlaybackToLocal(Landroid/media/AudioAttributes;)V

    .line 728
    .line 729
    .line 730
    :cond_22
    iget-object v3, v7, Lׅ/m01;->y:Lׅ/o01;

    .line 731
    .line 732
    const/4 v8, 0x0

    .line 733
    if-eqz v3, :cond_23

    .line 734
    .line 735
    iput-object v8, v3, Lׅ/o01;->B:Ljava/lang/Object;

    .line 736
    .line 737
    :cond_23
    iput-object v8, v7, Lׅ/m01;->y:Lׅ/o01;

    .line 738
    .line 739
    :cond_24
    :goto_17
    if-eq v5, v6, :cond_25

    .line 740
    .line 741
    iget-object v3, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 742
    .line 743
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 744
    .line 745
    invoke-static {v3}, Lׅ/xx;->А(Landroid/content/Context;)V

    .line 746
    .line 747
    .line 748
    if-lez v6, :cond_25

    .line 749
    .line 750
    iget-object v3, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 751
    .line 752
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 753
    .line 754
    invoke-static {v3, v6}, Lׅ/xx;->В(Landroid/content/Context;I)V

    .line 755
    .line 756
    .line 757
    :cond_25
    const/4 v10, 0x1

    .line 758
    invoke-virtual {v1, v10}, Lׅ/s01;->В(Z)V

    .line 759
    .line 760
    .line 761
    sget-object v3, Lׅ/p20;->с:Lׅ/pt1;

    .line 762
    .line 763
    iget v3, v3, Lׅ/zf0;->А:I

    .line 764
    .line 765
    iget-object v5, v1, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 766
    .line 767
    if-eqz v5, :cond_26

    .line 768
    .line 769
    const/16 v6, 0x9

    .line 770
    .line 771
    invoke-virtual {v5, v6, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->z(II)V

    .line 772
    .line 773
    .line 774
    :cond_26
    :goto_18
    iget-object v3, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 775
    .line 776
    iget-object v5, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->g:Lׅ/n11;

    .line 777
    .line 778
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 779
    .line 780
    .line 781
    move-result v3

    .line 782
    const/4 v10, 0x1

    .line 783
    if-ne v3, v10, :cond_27

    .line 784
    .line 785
    const/4 v3, 0x1

    .line 786
    goto :goto_19

    .line 787
    :cond_27
    const/4 v3, 0x0

    .line 788
    :goto_19
    iget-boolean v6, v5, Lׅ/n11;->Н:Z

    .line 789
    .line 790
    if-nez v6, :cond_35

    .line 791
    .line 792
    iget v6, v0, Lׅ/m31;->B:I

    .line 793
    .line 794
    const/16 v18, 0x2

    .line 795
    .line 796
    and-int/lit8 v6, v6, 0x2

    .line 797
    .line 798
    if-eqz v6, :cond_28

    .line 799
    .line 800
    goto/16 :goto_1c

    .line 801
    .line 802
    :cond_28
    iget-wide v6, v0, Lׅ/m31;->р:J

    .line 803
    .line 804
    const-wide/high16 v8, 0x200000000000000L

    .line 805
    .line 806
    and-long/2addr v6, v8

    .line 807
    cmp-long v8, v6, v16

    .line 808
    .line 809
    if-eqz v8, :cond_34

    .line 810
    .line 811
    iget-object v6, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 812
    .line 813
    invoke-virtual {v6}, Lׅ/pz0;->В()Ljava/lang/String;

    .line 814
    .line 815
    .line 816
    move-result-object v7

    .line 817
    iget-object v8, v6, Lׅ/pz0;->x:Ljava/lang/String;

    .line 818
    .line 819
    iget-object v9, v6, Lׅ/pz0;->X:Ljava/lang/String;

    .line 820
    .line 821
    iget-object v10, v6, Lׅ/pz0;->А:Ljava/lang/String;

    .line 822
    .line 823
    iget v11, v6, Lׅ/pz0;->B:I

    .line 824
    .line 825
    iget-object v12, v6, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 826
    .line 827
    invoke-static {v7}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 828
    .line 829
    .line 830
    move-result-object v7

    .line 831
    iget-object v7, v7, Lׅ/x10;->m:Lׅ/zh0;

    .line 832
    .line 833
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 834
    .line 835
    if-nez v7, :cond_29

    .line 836
    .line 837
    iget-boolean v3, v5, Lׅ/n11;->A:Z

    .line 838
    .line 839
    if-eqz v3, :cond_35

    .line 840
    .line 841
    invoke-virtual {v5}, Lׅ/n11;->А()V

    .line 842
    .line 843
    .line 844
    invoke-virtual {v5}, Lׅ/n11;->В()V

    .line 845
    .line 846
    .line 847
    const/4 v10, 0x0

    .line 848
    iput-boolean v10, v5, Lׅ/n11;->К:Z

    .line 849
    .line 850
    iput-boolean v10, v5, Lׅ/n11;->K:Z

    .line 851
    .line 852
    goto/16 :goto_1c

    .line 853
    .line 854
    :cond_29
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 855
    .line 856
    const/16 v13, 0x17

    .line 857
    .line 858
    if-lt v7, v13, :cond_2a

    .line 859
    .line 860
    invoke-virtual {v0}, Lׅ/m31;->В()Z

    .line 861
    .line 862
    .line 863
    move-result v13

    .line 864
    if-eqz v13, :cond_2a

    .line 865
    .line 866
    iget-boolean v13, v6, Lׅ/pz0;->х:Z

    .line 867
    .line 868
    if-nez v13, :cond_2a

    .line 869
    .line 870
    const/4 v13, 0x1

    .line 871
    goto :goto_1a

    .line 872
    :cond_2a
    const/4 v13, 0x0

    .line 873
    :goto_1a
    iget-boolean v14, v5, Lׅ/n11;->A:Z

    .line 874
    .line 875
    if-eqz v14, :cond_2b

    .line 876
    .line 877
    iget-object v14, v5, Lׅ/n11;->х:Ljava/lang/String;

    .line 878
    .line 879
    iget-object v15, v12, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 880
    .line 881
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 882
    .line 883
    .line 884
    move-result v14

    .line 885
    if-eqz v14, :cond_2b

    .line 886
    .line 887
    iget v14, v5, Lׅ/n11;->Х:I

    .line 888
    .line 889
    if-ne v14, v11, :cond_2b

    .line 890
    .line 891
    iget-object v14, v5, Lׅ/n11;->X:Ljava/lang/String;

    .line 892
    .line 893
    invoke-static {v14, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 894
    .line 895
    .line 896
    move-result v14

    .line 897
    if-eqz v14, :cond_2b

    .line 898
    .line 899
    iget-object v14, v5, Lׅ/n11;->x:Ljava/lang/String;

    .line 900
    .line 901
    invoke-static {v14, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 902
    .line 903
    .line 904
    move-result v14

    .line 905
    if-eqz v14, :cond_2b

    .line 906
    .line 907
    iget-object v14, v5, Lׅ/n11;->y:Ljava/lang/String;

    .line 908
    .line 909
    invoke-static {v14, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 910
    .line 911
    .line 912
    move-result v14

    .line 913
    if-eqz v14, :cond_2b

    .line 914
    .line 915
    iget-boolean v14, v5, Lׅ/n11;->у:Z

    .line 916
    .line 917
    if-eq v14, v13, :cond_2c

    .line 918
    .line 919
    :cond_2b
    invoke-virtual {v5}, Lׅ/n11;->А()V

    .line 920
    .line 921
    .line 922
    const/4 v14, 0x1

    .line 923
    iput-boolean v14, v5, Lׅ/n11;->A:Z

    .line 924
    .line 925
    iget-object v12, v12, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 926
    .line 927
    iput-object v12, v5, Lׅ/n11;->х:Ljava/lang/String;

    .line 928
    .line 929
    iput v11, v5, Lׅ/n11;->Х:I

    .line 930
    .line 931
    iput-object v10, v5, Lׅ/n11;->X:Ljava/lang/String;

    .line 932
    .line 933
    iput-object v9, v5, Lׅ/n11;->x:Ljava/lang/String;

    .line 934
    .line 935
    iput-object v8, v5, Lׅ/n11;->y:Ljava/lang/String;

    .line 936
    .line 937
    const/4 v10, 0x0

    .line 938
    iput-boolean v10, v5, Lׅ/n11;->K:Z

    .line 939
    .line 940
    :cond_2c
    iget-wide v8, v6, Lׅ/pz0;->K:J

    .line 941
    .line 942
    const-wide v10, 0x100000000L

    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    and-long/2addr v8, v10

    .line 948
    cmp-long v6, v8, v16

    .line 949
    .line 950
    if-eqz v6, :cond_2d

    .line 951
    .line 952
    const/4 v6, 0x1

    .line 953
    goto :goto_1b

    .line 954
    :cond_2d
    const/4 v6, 0x0

    .line 955
    :goto_1b
    iput-boolean v6, v5, Lׅ/n11;->К:Z

    .line 956
    .line 957
    iput-boolean v13, v5, Lׅ/n11;->у:Z

    .line 958
    .line 959
    if-nez v13, :cond_2e

    .line 960
    .line 961
    invoke-virtual {v5}, Lׅ/n11;->А()V

    .line 962
    .line 963
    .line 964
    goto :goto_1c

    .line 965
    :cond_2e
    iget-boolean v6, v5, Lׅ/n11;->K:Z

    .line 966
    .line 967
    if-eqz v6, :cond_2f

    .line 968
    .line 969
    goto :goto_1c

    .line 970
    :cond_2f
    const/16 v8, 0x17

    .line 971
    .line 972
    if-ge v7, v8, :cond_30

    .line 973
    .line 974
    goto :goto_1c

    .line 975
    :cond_30
    invoke-virtual {v5}, Lׅ/n11;->B()Lׅ/m11;

    .line 976
    .line 977
    .line 978
    move-result-object v5

    .line 979
    if-nez v5, :cond_31

    .line 980
    .line 981
    goto :goto_1c

    .line 982
    :cond_31
    if-eqz v3, :cond_33

    .line 983
    .line 984
    iget-boolean v3, v5, Lׅ/m11;->х:Z

    .line 985
    .line 986
    if-eqz v3, :cond_32

    .line 987
    .line 988
    goto :goto_1c

    .line 989
    :cond_32
    const/4 v10, 0x1

    .line 990
    iput-boolean v10, v5, Lׅ/m11;->х:Z

    .line 991
    .line 992
    invoke-virtual {v5}, Lׅ/m11;->B()V

    .line 993
    .line 994
    .line 995
    goto :goto_1c

    .line 996
    :cond_33
    invoke-virtual {v5}, Lׅ/m11;->Х()V

    .line 997
    .line 998
    .line 999
    goto :goto_1c

    .line 1000
    :cond_34
    iget-boolean v3, v5, Lׅ/n11;->A:Z

    .line 1001
    .line 1002
    if-eqz v3, :cond_35

    .line 1003
    .line 1004
    invoke-virtual {v5}, Lׅ/n11;->А()V

    .line 1005
    .line 1006
    .line 1007
    invoke-virtual {v5}, Lׅ/n11;->В()V

    .line 1008
    .line 1009
    .line 1010
    const/4 v10, 0x0

    .line 1011
    iput-boolean v10, v5, Lׅ/n11;->К:Z

    .line 1012
    .line 1013
    iput-boolean v10, v5, Lׅ/n11;->K:Z

    .line 1014
    .line 1015
    :cond_35
    :goto_1c
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1016
    .line 1017
    const/16 v5, 0x1c

    .line 1018
    .line 1019
    if-lt v3, v5, :cond_36

    .line 1020
    .line 1021
    invoke-virtual {v0}, Lׅ/m31;->В()Z

    .line 1022
    .line 1023
    .line 1024
    move-result v6

    .line 1025
    if-eqz v6, :cond_36

    .line 1026
    .line 1027
    iget-object v6, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 1028
    .line 1029
    iget v6, v6, Lׅ/pz0;->B:I

    .line 1030
    .line 1031
    const/4 v8, 0x2

    .line 1032
    if-ne v6, v8, :cond_36

    .line 1033
    .line 1034
    iget-wide v6, v0, Lׅ/m31;->В:J

    .line 1035
    .line 1036
    const-wide/32 v9, 0x1000000

    .line 1037
    .line 1038
    .line 1039
    and-long/2addr v6, v9

    .line 1040
    cmp-long v11, v6, v16

    .line 1041
    .line 1042
    if-eqz v11, :cond_36

    .line 1043
    .line 1044
    iget v6, v0, Lׅ/m31;->B:I

    .line 1045
    .line 1046
    and-int/2addr v6, v8

    .line 1047
    if-eqz v6, :cond_37

    .line 1048
    .line 1049
    :cond_36
    :goto_1d
    const/4 v10, 0x0

    .line 1050
    goto/16 :goto_22

    .line 1051
    .line 1052
    :cond_37
    if-eqz v4, :cond_39

    .line 1053
    .line 1054
    invoke-virtual {v0, v4}, Lׅ/m31;->B(Lׅ/m31;)Z

    .line 1055
    .line 1056
    .line 1057
    move-result v6

    .line 1058
    if-nez v6, :cond_39

    .line 1059
    .line 1060
    iget v6, v4, Lׅ/m31;->B:I

    .line 1061
    .line 1062
    and-int/2addr v6, v8

    .line 1063
    if-eqz v6, :cond_38

    .line 1064
    .line 1065
    goto :goto_1e

    .line 1066
    :cond_38
    iget v6, v4, Lׅ/m31;->x:I

    .line 1067
    .line 1068
    iget v7, v0, Lׅ/m31;->x:I

    .line 1069
    .line 1070
    if-ne v6, v7, :cond_39

    .line 1071
    .line 1072
    iget v6, v4, Lׅ/m31;->y:I

    .line 1073
    .line 1074
    iget v7, v0, Lׅ/m31;->y:I

    .line 1075
    .line 1076
    if-ne v6, v7, :cond_39

    .line 1077
    .line 1078
    iget-object v6, v4, Lׅ/m31;->Н:Lׅ/pz0;

    .line 1079
    .line 1080
    iget-object v6, v6, Lׅ/pz0;->А:Ljava/lang/String;

    .line 1081
    .line 1082
    iget-object v7, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 1083
    .line 1084
    iget-object v7, v7, Lׅ/pz0;->А:Ljava/lang/String;

    .line 1085
    .line 1086
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1087
    .line 1088
    .line 1089
    move-result v6

    .line 1090
    if-eqz v6, :cond_39

    .line 1091
    .line 1092
    iget-wide v6, v4, Lׅ/m31;->В:J

    .line 1093
    .line 1094
    and-long/2addr v6, v9

    .line 1095
    cmp-long v8, v6, v16

    .line 1096
    .line 1097
    if-eqz v8, :cond_39

    .line 1098
    .line 1099
    goto :goto_1d

    .line 1100
    :cond_39
    :goto_1e
    sget-object v4, Lׅ/vb;->В:Lkotlin/Lazy;

    .line 1101
    .line 1102
    iget-object v4, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1103
    .line 1104
    iget-object v4, v4, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 1105
    .line 1106
    const-string v6, "BTCodecParameters"

    .line 1107
    .line 1108
    if-ge v3, v5, :cond_3a

    .line 1109
    .line 1110
    goto :goto_21

    .line 1111
    :cond_3a
    iget-object v3, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 1112
    .line 1113
    invoke-virtual {v3}, Lׅ/pz0;->В()Ljava/lang/String;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v3

    .line 1117
    invoke-static {v3}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v3

    .line 1121
    iget-object v5, v3, Lׅ/x10;->z:Lׅ/zh0;

    .line 1122
    .line 1123
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 1124
    .line 1125
    if-nez v5, :cond_3b

    .line 1126
    .line 1127
    goto :goto_21

    .line 1128
    :cond_3b
    iget v5, v0, Lׅ/m31;->x:I

    .line 1129
    .line 1130
    if-gtz v5, :cond_3c

    .line 1131
    .line 1132
    goto :goto_21

    .line 1133
    :cond_3c
    const/4 v15, 0x0

    .line 1134
    :goto_1f
    const/4 v7, 0x6

    .line 1135
    if-ge v15, v7, :cond_3e

    .line 1136
    .line 1137
    invoke-static {v15}, Lׅ/yn1;->Н(I)I

    .line 1138
    .line 1139
    .line 1140
    move-result v7

    .line 1141
    if-ne v7, v5, :cond_3d

    .line 1142
    .line 1143
    goto :goto_20

    .line 1144
    :cond_3d
    add-int/lit8 v15, v15, 0x1

    .line 1145
    .line 1146
    goto :goto_1f

    .line 1147
    :cond_3e
    const/4 v15, -0x1

    .line 1148
    :goto_20
    if-ltz v15, :cond_3f

    .line 1149
    .line 1150
    sget-object v5, Lׅ/yn1;->А:[I

    .line 1151
    .line 1152
    const/16 v18, 0x2

    .line 1153
    .line 1154
    mul-int/lit8 v15, v15, 0x2

    .line 1155
    .line 1156
    const/16 v19, 0x1

    .line 1157
    .line 1158
    add-int/lit8 v15, v15, 0x1

    .line 1159
    .line 1160
    aget v5, v5, v15

    .line 1161
    .line 1162
    :cond_3f
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v5

    .line 1166
    if-nez v5, :cond_40

    .line 1167
    .line 1168
    goto :goto_21

    .line 1169
    :cond_40
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v4

    .line 1173
    new-instance v7, Lׅ/ub;

    .line 1174
    .line 1175
    invoke-direct {v7, v4, v0, v3, v5}, Lׅ/ub;-><init>(Landroid/content/Context;Lׅ/m31;Lׅ/x10;Landroid/bluetooth/BluetoothAdapter;)V

    .line 1176
    .line 1177
    .line 1178
    const/4 v8, 0x2

    .line 1179
    :try_start_1
    invoke-virtual {v5, v4, v7, v8}, Landroid/bluetooth/BluetoothAdapter;->getProfileProxy(Landroid/content/Context;Landroid/bluetooth/BluetoothProfile$ServiceListener;I)Z
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 1180
    .line 1181
    .line 1182
    goto :goto_21

    .line 1183
    :catchall_1
    move-exception v0

    .line 1184
    const-string v3, "Failed to request A2DP profile proxy"

    .line 1185
    .line 1186
    invoke-static {v6, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1187
    .line 1188
    .line 1189
    goto :goto_21

    .line 1190
    :catch_0
    move-exception v0

    .line 1191
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v0

    .line 1195
    if-nez v0, :cond_41

    .line 1196
    .line 1197
    const-string v0, "A2DP profile proxy denied"

    .line 1198
    .line 1199
    :cond_41
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1200
    .line 1201
    .line 1202
    :goto_21
    const/16 v0, 0x3e8

    .line 1203
    .line 1204
    invoke-virtual {v1, v2, v0}, Lׅ/s01;->у(Lcom/maxmpz/audioplayer/processing/Pipeline2;I)Z

    .line 1205
    .line 1206
    .line 1207
    goto :goto_23

    .line 1208
    :goto_22
    invoke-virtual {v1, v2, v10}, Lׅ/s01;->у(Lcom/maxmpz/audioplayer/processing/Pipeline2;I)Z

    .line 1209
    .line 1210
    .line 1211
    move-result v3

    .line 1212
    if-nez v3, :cond_42

    .line 1213
    .line 1214
    iget-object v0, v1, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 1215
    .line 1216
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 1217
    .line 1218
    invoke-static {v2, v0}, Lcom/maxmpz/audioplayer/player/В;->В(Lcom/maxmpz/audioplayer/processing/Pipeline2;Lׅ/z01;)Lׅ/oz0;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v0

    .line 1222
    iput-object v0, v1, Lׅ/s01;->X:Lׅ/oz0;

    .line 1223
    .line 1224
    goto :goto_23

    .line 1225
    :cond_42
    iget-object v3, v1, Lׅ/s01;->X:Lׅ/oz0;

    .line 1226
    .line 1227
    sget-object v5, Lׅ/oz0;->А:Lׅ/oz0;

    .line 1228
    .line 1229
    if-eq v3, v5, :cond_43

    .line 1230
    .line 1231
    if-eqz v4, :cond_43

    .line 1232
    .line 1233
    invoke-virtual {v0, v4}, Lׅ/m31;->B(Lׅ/m31;)Z

    .line 1234
    .line 1235
    .line 1236
    move-result v3

    .line 1237
    if-nez v3, :cond_43

    .line 1238
    .line 1239
    iget-object v3, v4, Lׅ/m31;->Н:Lׅ/pz0;

    .line 1240
    .line 1241
    iget-object v3, v3, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 1242
    .line 1243
    iget-object v5, v0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 1244
    .line 1245
    iget-object v5, v5, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 1246
    .line 1247
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1248
    .line 1249
    .line 1250
    move-result v3

    .line 1251
    if-eqz v3, :cond_43

    .line 1252
    .line 1253
    iget v3, v4, Lׅ/m31;->x:I

    .line 1254
    .line 1255
    iget v5, v0, Lׅ/m31;->x:I

    .line 1256
    .line 1257
    if-ne v3, v5, :cond_43

    .line 1258
    .line 1259
    iget v3, v4, Lׅ/m31;->y:I

    .line 1260
    .line 1261
    iget v4, v0, Lׅ/m31;->y:I

    .line 1262
    .line 1263
    if-eq v3, v4, :cond_44

    .line 1264
    .line 1265
    :cond_43
    new-instance v3, Lׅ/rz0;

    .line 1266
    .line 1267
    iget v4, v0, Lׅ/m31;->x:I

    .line 1268
    .line 1269
    iget v0, v0, Lׅ/m31;->y:I

    .line 1270
    .line 1271
    const/4 v10, 0x0

    .line 1272
    invoke-direct {v3, v4, v0, v10, v10}, Lׅ/rz0;-><init>(IIZZ)V

    .line 1273
    .line 1274
    .line 1275
    new-instance v4, Lׅ/oz0;

    .line 1276
    .line 1277
    invoke-static {v0}, Lׅ/yn1;->К(I)I

    .line 1278
    .line 1279
    .line 1280
    move-result v0

    .line 1281
    invoke-direct {v4, v3, v0}, Lׅ/oz0;-><init>(Lׅ/rz0;I)V

    .line 1282
    .line 1283
    .line 1284
    iput-object v4, v1, Lׅ/s01;->X:Lׅ/oz0;

    .line 1285
    .line 1286
    :cond_44
    :goto_23
    new-instance v0, Lׅ/n31;

    .line 1287
    .line 1288
    iget-object v3, v2, Lcom/maxmpz/audioplayer/processing/Pipeline2;->e:Ljava/nio/ByteBuffer;

    .line 1289
    .line 1290
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v2

    .line 1294
    iget-object v4, v1, Lׅ/s01;->X:Lׅ/oz0;

    .line 1295
    .line 1296
    invoke-direct {v0, v3, v2, v4}, Lׅ/n31;-><init>(Ljava/nio/ByteBuffer;Lׅ/m31;Lׅ/oz0;)V

    .line 1297
    .line 1298
    .line 1299
    return-object v0
.end method

.method public final P(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->g(IZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final X()Lcom/maxmpz/audioplayer/processing/Pipeline2;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s01;->B:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0

    .line 10
    throw v1
.end method

.method public final x(II)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v1, v1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 12
    .line 13
    iget v1, v1, Lׅ/pz0;->B:I

    .line 14
    .line 15
    if-eq p1, v1, :cond_1

    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :cond_1
    iget-object p1, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 20
    .line 21
    iget-object v1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 22
    .line 23
    invoke-static {v0, v1}, Lcom/maxmpz/audioplayer/player/В;->В(Lcom/maxmpz/audioplayer/processing/Pipeline2;Lׅ/z01;)Lׅ/oz0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object v2, v1, Lׅ/oz0;->В:Lׅ/rz0;

    .line 28
    .line 29
    iget-boolean v3, v2, Lׅ/rz0;->B:Z

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x1

    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    iget v3, v2, Lׅ/rz0;->В:I

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    iget v6, v6, Lׅ/m31;->x:I

    .line 42
    .line 43
    if-ne v3, v6, :cond_2

    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 v3, 0x0

    .line 48
    :goto_0
    if-ne p2, v5, :cond_3

    .line 49
    .line 50
    const/4 v6, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    const/4 v6, 0x0

    .line 53
    :goto_1
    if-nez v6, :cond_4

    .line 54
    .line 55
    const/4 v7, 0x2

    .line 56
    if-ne p2, v7, :cond_5

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-eq p2, v5, :cond_5

    .line 63
    .line 64
    :cond_4
    if-nez v3, :cond_5

    .line 65
    .line 66
    iget-object p2, p0, Lׅ/s01;->X:Lׅ/oz0;

    .line 67
    .line 68
    iget-object p2, p2, Lׅ/oz0;->В:Lׅ/rz0;

    .line 69
    .line 70
    iget-boolean p2, p2, Lׅ/rz0;->B:Z

    .line 71
    .line 72
    if-nez p2, :cond_5

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_5
    iget-object p2, p0, Lׅ/s01;->X:Lׅ/oz0;

    .line 76
    .line 77
    invoke-virtual {v1, p2}, Lׅ/oz0;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-nez p2, :cond_7

    .line 82
    .line 83
    iput-object v1, p0, Lׅ/s01;->X:Lׅ/oz0;

    .line 84
    .line 85
    iget-object p2, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    iget-object v5, v5, Lׅ/m31;->Н:Lׅ/pz0;

    .line 92
    .line 93
    iget v5, v5, Lׅ/pz0;->B:I

    .line 94
    .line 95
    const v7, 0x7f0d04f1

    .line 96
    .line 97
    .line 98
    invoke-interface {p2, v7, v5, v4, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lׅ/s01;->Х()Lׅ/t11;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    if-eqz p2, :cond_6

    .line 106
    .line 107
    sget-object v1, Lׅ/q20;->c:Lׅ/ci0;

    .line 108
    .line 109
    iget v1, v1, Lׅ/zf0;->А:I

    .line 110
    .line 111
    const v5, 0x7f0d00bf

    .line 112
    .line 113
    .line 114
    if-ne v1, v5, :cond_6

    .line 115
    .line 116
    iget-object p2, p2, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 117
    .line 118
    const v1, 0x7f0d00f9

    .line 119
    .line 120
    .line 121
    const/4 v5, 0x0

    .line 122
    invoke-interface {p2, v1, v4, v4, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_6
    if-eqz v6, :cond_7

    .line 126
    .line 127
    if-eqz v3, :cond_7

    .line 128
    .line 129
    iget-boolean p2, v2, Lׅ/rz0;->A:Z

    .line 130
    .line 131
    if-eqz p2, :cond_7

    .line 132
    .line 133
    iget p2, v2, Lׅ/rz0;->А:I

    .line 134
    .line 135
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iget v0, v0, Lׅ/m31;->y:I

    .line 140
    .line 141
    if-ne p2, v0, :cond_7

    .line 142
    .line 143
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 144
    .line 145
    const/16 p2, 0x1d

    .line 146
    .line 147
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 148
    .line 149
    .line 150
    :cond_7
    :goto_2
    return-void
.end method

.method public final y()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final А()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d:Lׅ/t01;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/t01;->X:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    const/4 v3, 0x1

    .line 11
    :try_start_0
    iput-boolean v3, v0, Lׅ/t01;->x:Z

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/t01;->у:Lcom/maxmpz/audioplayer/processing/Pipeline2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit v2

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    new-instance v1, Ljava/lang/Thread;

    .line 21
    .line 22
    new-instance v2, Lׅ/f50;

    .line 23
    .line 24
    const/16 v3, 0x16

    .line 25
    .line 26
    invoke-direct {v2, v3, v0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "pipeline-exit-kick"

    .line 30
    .line 31
    invoke-direct {v1, v2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object v0, p0, Lׅ/s01;->y:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lׅ/s01;->А:Lׅ/yx;

    .line 43
    .line 44
    iget-object v1, v0, Lׅ/yx;->А:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Lׅ/wz0;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object v3, v1, Lׅ/wz0;->B:Lׅ/ch;

    .line 53
    .line 54
    invoke-interface {v3}, Lׅ/ch;->destroy()V

    .line 55
    .line 56
    .line 57
    iget-object v1, v1, Lׅ/wz0;->Х:Lׅ/g7;

    .line 58
    .line 59
    invoke-virtual {v1}, Lׅ/g7;->В()V

    .line 60
    .line 61
    .line 62
    iget-object v0, v0, Lׅ/yx;->A:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Lׅ/j11;

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Lׅ/j11;->А()V

    .line 70
    .line 71
    .line 72
    iput-object v2, v0, Lׅ/j11;->X:Ljava/lang/String;

    .line 73
    .line 74
    iget-object v1, v0, Lׅ/j11;->р:Lׅ/i11;

    .line 75
    .line 76
    if-nez v1, :cond_1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-virtual {v0}, Lׅ/j11;->Н()V

    .line 80
    .line 81
    .line 82
    invoke-static {v1}, Lׅ/cu1;->y(Lׅ/au1;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v1}, Lׅ/cu1;->x(Lׅ/i11;)V

    .line 86
    .line 87
    .line 88
    :goto_0
    invoke-virtual {p0}, Lׅ/s01;->y()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    iget-object v0, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 95
    .line 96
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 97
    .line 98
    invoke-static {v0}, Lׅ/xx;->А(Landroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    const/4 v0, 0x0

    .line 102
    invoke-virtual {p0, v0}, Lׅ/s01;->A(Z)V

    .line 103
    .line 104
    .line 105
    :cond_2
    return-void

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    monitor-exit v2

    .line 108
    throw v0
.end method

.method public final В(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Lׅ/p20;->P:Lׅ/pt1;

    .line 8
    .line 9
    iget p1, p1, Lׅ/zf0;->А:I

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->m(I)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lׅ/p20;->a:Lׅ/pt1;

    .line 15
    .line 16
    iget p1, p1, Lׅ/zf0;->А:I

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->u(I)V

    .line 19
    .line 20
    .line 21
    sget-object p1, Lׅ/p20;->c:Lׅ/pt1;

    .line 22
    .line 23
    iget p1, p1, Lׅ/zf0;->А:I

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->w(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    sget-object p1, Lׅ/p20;->p:Lׅ/pt1;

    .line 29
    .line 30
    iget p1, p1, Lׅ/zf0;->А:I

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->s(I)V

    .line 33
    .line 34
    .line 35
    sget-object p1, Lׅ/p20;->О:Lׅ/pt1;

    .line 36
    .line 37
    iget v1, p1, Lׅ/zf0;->А:I

    .line 38
    .line 39
    sget-object p1, Lׅ/p20;->O:Lׅ/pt1;

    .line 40
    .line 41
    iget v2, p1, Lׅ/zf0;->А:I

    .line 42
    .line 43
    sget-object p1, Lׅ/p20;->о:Lׅ/pt1;

    .line 44
    .line 45
    iget v3, p1, Lׅ/zf0;->А:I

    .line 46
    .line 47
    sget-object p1, Lׅ/p20;->р:Lׅ/pt1;

    .line 48
    .line 49
    iget v4, p1, Lׅ/zf0;->А:I

    .line 50
    .line 51
    sget-object p1, Lׅ/p20;->o:Lׅ/pt1;

    .line 52
    .line 53
    iget v5, p1, Lׅ/zf0;->А:I

    .line 54
    .line 55
    invoke-virtual/range {v0 .. v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->r(IIIII)V

    .line 56
    .line 57
    .line 58
    sget-object p1, Lׅ/p20;->C:Lׅ/mt1;

    .line 59
    .line 60
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 61
    .line 62
    sget-object v1, Lׅ/p20;->С:Lׅ/mt1;

    .line 63
    .line 64
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 65
    .line 66
    invoke-virtual {v0, p1, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->t(ZZ)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method public final К(IZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_3

    .line 6
    .line 7
    :cond_0
    iget-boolean v1, p0, Lׅ/s01;->A:Z

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_1
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-wide v1, v1, Lׅ/m31;->В:J

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p()Lׅ/pz0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x2

    .line 25
    if-eqz p2, :cond_3

    .line 26
    .line 27
    iget p2, v0, Lׅ/pz0;->B:I

    .line 28
    .line 29
    if-eq p2, v4, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    iget-object v5, v0, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 33
    .line 34
    iget-object v5, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p2}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    iget-object v6, v0, Lׅ/pz0;->А:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v5, p2, v6}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    iget-object v5, p2, Lׅ/x10;->b:Lׅ/ci0;

    .line 47
    .line 48
    iget v6, v5, Lׅ/zf0;->А:I

    .line 49
    .line 50
    if-eq p1, v6, :cond_3

    .line 51
    .line 52
    invoke-virtual {v5, p1}, Lׅ/zf0;->у(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, v3}, Lׅ/m30;->c(Z)V

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_0
    iget-object p2, p0, Lׅ/s01;->А:Lׅ/yx;

    .line 59
    .line 60
    iget-object p2, p2, Lׅ/yx;->A:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p2, Lׅ/j11;

    .line 63
    .line 64
    iget-object v5, p2, Lׅ/j11;->B:Lׅ/gb0;

    .line 65
    .line 66
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    invoke-static {v0}, Lׅ/gb0;->X(Lׅ/pz0;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    invoke-static {v0}, Lׅ/mr;->G(Lׅ/pz0;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-virtual {p2, v6, p1, v5}, Lׅ/j11;->A(Ljava/lang/String;IZ)I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    iget-object p2, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 82
    .line 83
    iget-object p2, p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 84
    .line 85
    iget p2, p2, Lׅ/z01;->р:I

    .line 86
    .line 87
    if-eq p2, v4, :cond_4

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_4
    sget-object p2, Lׅ/p20;->H:Lׅ/mt1;

    .line 91
    .line 92
    iget-boolean p2, p2, Lׅ/hh;->А:Z

    .line 93
    .line 94
    if-nez p2, :cond_5

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_5
    sget-object p2, Lׅ/p20;->Р:Lׅ/mt1;

    .line 98
    .line 99
    iget-boolean p2, p2, Lׅ/hh;->А:Z

    .line 100
    .line 101
    if-nez p2, :cond_6

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_6
    const-wide/16 v4, 0x90

    .line 105
    .line 106
    and-long/2addr v1, v4

    .line 107
    const-wide/16 v4, 0x0

    .line 108
    .line 109
    const/4 p2, 0x1

    .line 110
    cmp-long v6, v1, v4

    .line 111
    .line 112
    if-eqz v6, :cond_7

    .line 113
    .line 114
    const/4 v1, 0x1

    .line 115
    goto :goto_1

    .line 116
    :cond_7
    const/4 v1, 0x0

    .line 117
    :goto_1
    if-nez v1, :cond_8

    .line 118
    .line 119
    iget v0, v0, Lׅ/pz0;->y:I

    .line 120
    .line 121
    and-int/2addr v0, p2

    .line 122
    if-eqz v0, :cond_8

    .line 123
    .line 124
    const/4 v3, 0x1

    .line 125
    :cond_8
    if-eq p1, p2, :cond_9

    .line 126
    .line 127
    const/4 p2, -0x3

    .line 128
    if-ne p1, p2, :cond_a

    .line 129
    .line 130
    :cond_9
    if-eqz v1, :cond_a

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_a
    if-nez p1, :cond_b

    .line 134
    .line 135
    if-eqz v3, :cond_b

    .line 136
    .line 137
    :goto_2
    const/4 v6, 0x0

    .line 138
    const-string v5, "handleAbsVolChanged"

    .line 139
    .line 140
    const/4 v7, 0x1

    .line 141
    const/4 v8, 0x1

    .line 142
    const/4 v9, 0x1

    .line 143
    move-object v4, p0

    .line 144
    invoke-virtual/range {v4 .. v9}, Lׅ/s01;->Р(Ljava/lang/String;Lׅ/lz0;ZZZ)V

    .line 145
    .line 146
    .line 147
    :cond_b
    :goto_3
    return-void
.end method

.method public final Н(Lׅ/m31;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string p1, "PSPipelineManager"

    .line 6
    .line 7
    const-string v0, "onReconfigureDone !pipeline"

    .line 8
    .line 9
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/s01;->у:Lׅ/m31;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lׅ/m31;->B(Lׅ/m31;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0, p1}, Lׅ/s01;->K(Lׅ/m31;)Lׅ/n31;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object v0, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 27
    .line 28
    iget-object v3, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 29
    .line 30
    invoke-virtual {v3}, Lׅ/o11;->Х()Lׅ/m22;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-object v4, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 35
    .line 36
    invoke-virtual {v4}, Lׅ/s01;->y()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    invoke-virtual {v4}, Lׅ/s01;->Х()Lׅ/t11;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    if-nez v4, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C:Lׅ/z01;

    .line 52
    .line 53
    iget v5, v0, Lׅ/z01;->р:I

    .line 54
    .line 55
    iget-object v0, v0, Lׅ/z01;->О:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v4, v3, v5, v0, v2}, Lׅ/t11;->k(Lׅ/m22;ILjava/lang/String;Z)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    iget-object v0, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 61
    .line 62
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->P:Lcom/maxmpz/widget/MsgBus;

    .line 63
    .line 64
    const v3, 0x7f0d0092

    .line 65
    .line 66
    .line 67
    const/4 v4, 0x1

    .line 68
    invoke-interface {v0, v3, v4, v2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lׅ/s01;->Х()Lׅ/t11;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_a

    .line 76
    .line 77
    iget-boolean p1, p1, Lׅ/m31;->H:Z

    .line 78
    .line 79
    if-eqz p1, :cond_9

    .line 80
    .line 81
    iget-object p1, v0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 82
    .line 83
    const v1, 0x7f0d00f1

    .line 84
    .line 85
    .line 86
    invoke-interface {p1, v1, v2, v2, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    sget-object p1, Lׅ/p20;->D1:Lׅ/mt1;

    .line 90
    .line 91
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 92
    .line 93
    if-eqz p1, :cond_3

    .line 94
    .line 95
    sget-object p1, Lׅ/p20;->F1:Lׅ/pt1;

    .line 96
    .line 97
    iget p1, p1, Lׅ/zf0;->А:I

    .line 98
    .line 99
    sget-object v1, Lׅ/p20;->G1:Lׅ/pt1;

    .line 100
    .line 101
    iget v1, v1, Lׅ/zf0;->А:I

    .line 102
    .line 103
    sget-object v3, Lׅ/p20;->E1:Lׅ/pt1;

    .line 104
    .line 105
    iget v3, v3, Lׅ/zf0;->А:I

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_3
    sget-object p1, Lׅ/p20;->C1:Lׅ/pt1;

    .line 109
    .line 110
    iget v3, p1, Lׅ/zf0;->А:I

    .line 111
    .line 112
    const/4 p1, 0x0

    .line 113
    const/4 v1, 0x0

    .line 114
    :goto_1
    iget-object v5, v0, Lׅ/t11;->x:Ljava/lang/Object;

    .line 115
    .line 116
    monitor-enter v5

    .line 117
    :try_start_0
    iget-object v6, v0, Lׅ/t11;->P:Lׅ/hq;

    .line 118
    .line 119
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    const/16 v7, 0x20

    .line 123
    .line 124
    const/4 v8, 0x5

    .line 125
    invoke-static {v3, v8, v7}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    if-lez p1, :cond_4

    .line 130
    .line 131
    const/16 v9, 0x190

    .line 132
    .line 133
    invoke-static {p1, v8, v9}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    goto :goto_2

    .line 138
    :cond_4
    const/4 v8, 0x0

    .line 139
    :goto_2
    if-lez v1, :cond_5

    .line 140
    .line 141
    const/16 v9, 0x2710

    .line 142
    .line 143
    const/16 v10, 0x5dc0

    .line 144
    .line 145
    invoke-static {v1, v9, v10}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 146
    .line 147
    .line 148
    move-result v9

    .line 149
    goto :goto_3

    .line 150
    :cond_5
    const/4 v9, 0x0

    .line 151
    :goto_3
    iget v10, v6, Lׅ/iq;->В:I

    .line 152
    .line 153
    if-ne v7, v10, :cond_7

    .line 154
    .line 155
    iget v7, v6, Lׅ/iq;->B:I

    .line 156
    .line 157
    if-ne v8, v7, :cond_7

    .line 158
    .line 159
    iget v6, v6, Lׅ/iq;->А:I

    .line 160
    .line 161
    if-eq v9, v6, :cond_6

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_6
    const/4 v4, 0x0

    .line 165
    :cond_7
    :goto_4
    if-eqz v4, :cond_8

    .line 166
    .line 167
    iget-object v0, v0, Lׅ/t11;->с:Lׅ/v8;

    .line 168
    .line 169
    new-instance v4, Lׅ/zc;

    .line 170
    .line 171
    invoke-direct {v4, v3, p1, v1}, Lׅ/zc;-><init>(III)V

    .line 172
    .line 173
    .line 174
    const/4 p1, 0x7

    .line 175
    invoke-virtual {v0, p1, v2, v2, v4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 180
    .line 181
    .line 182
    goto :goto_5

    .line 183
    :catchall_0
    move-exception p1

    .line 184
    goto :goto_6

    .line 185
    :cond_8
    :goto_5
    monitor-exit v5

    .line 186
    return-void

    .line 187
    :goto_6
    monitor-exit v5

    .line 188
    throw p1

    .line 189
    :cond_9
    iget-object p1, v0, Lׅ/t11;->A:Lcom/maxmpz/widget/MsgBus;

    .line 190
    .line 191
    const v0, 0x7f0d00f9

    .line 192
    .line 193
    .line 194
    const/4 v1, 0x0

    .line 195
    invoke-interface {p1, v0, v2, v2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_a
    return-void
.end method

.method public final Р(Ljava/lang/String;Lׅ/lz0;ZZZ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    iget-object v4, v4, Lׅ/m31;->Н:Lׅ/pz0;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v4, v2

    .line 20
    :goto_0
    const/4 v6, 0x1

    .line 21
    if-eqz v3, :cond_10

    .line 22
    .line 23
    iget-object v7, v3, Lׅ/lz0;->B:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v7, :cond_3

    .line 26
    .line 27
    iget-object v8, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 28
    .line 29
    iget-object v8, v8, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->y:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 30
    .line 31
    invoke-virtual {v8, v7}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    if-nez v7, :cond_1

    .line 36
    .line 37
    goto/16 :goto_d

    .line 38
    .line 39
    :cond_1
    if-eqz v4, :cond_2

    .line 40
    .line 41
    iget-object v8, v4, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 42
    .line 43
    if-eqz v8, :cond_2

    .line 44
    .line 45
    iget v8, v8, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/high16 v8, -0x80000000

    .line 49
    .line 50
    :goto_1
    if-ltz v8, :cond_3

    .line 51
    .line 52
    iget v7, v7, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 53
    .line 54
    if-eq v8, v7, :cond_3

    .line 55
    .line 56
    goto/16 :goto_d

    .line 57
    .line 58
    :cond_3
    iget v7, v3, Lׅ/lz0;->А:I

    .line 59
    .line 60
    const/16 v8, 0xff

    .line 61
    .line 62
    if-eq v7, v8, :cond_4

    .line 63
    .line 64
    if-eqz v4, :cond_1e

    .line 65
    .line 66
    iget v8, v4, Lׅ/pz0;->B:I

    .line 67
    .line 68
    if-ne v7, v8, :cond_1e

    .line 69
    .line 70
    :cond_4
    iget-boolean v7, v3, Lׅ/lz0;->х:Z

    .line 71
    .line 72
    if-eqz v7, :cond_6

    .line 73
    .line 74
    if-eqz v4, :cond_5

    .line 75
    .line 76
    iget-object v4, v4, Lׅ/pz0;->А:Ljava/lang/String;

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_5
    move-object v4, v2

    .line 80
    :goto_2
    iget-object v7, v3, Lׅ/lz0;->A:Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-nez v4, :cond_6

    .line 87
    .line 88
    goto/16 :goto_d

    .line 89
    .line 90
    :cond_6
    if-eqz v1, :cond_7

    .line 91
    .line 92
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    if-eqz v4, :cond_7

    .line 97
    .line 98
    iget-object v4, v4, Lׅ/m31;->Н:Lׅ/pz0;

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_7
    move-object v4, v2

    .line 102
    :goto_3
    if-eqz v4, :cond_f

    .line 103
    .line 104
    iget v7, v3, Lׅ/lz0;->Х:I

    .line 105
    .line 106
    if-nez v7, :cond_8

    .line 107
    .line 108
    iget v8, v3, Lׅ/lz0;->X:I

    .line 109
    .line 110
    if-eqz v8, :cond_f

    .line 111
    .line 112
    :cond_8
    const/4 v8, -0x3

    .line 113
    if-eqz v7, :cond_9

    .line 114
    .line 115
    iget v7, v4, Lׅ/pz0;->у:I

    .line 116
    .line 117
    if-eq v7, v8, :cond_9

    .line 118
    .line 119
    goto/16 :goto_d

    .line 120
    .line 121
    :cond_9
    iget v7, v3, Lׅ/lz0;->X:I

    .line 122
    .line 123
    if-eqz v7, :cond_a

    .line 124
    .line 125
    iget v4, v4, Lׅ/pz0;->К:I

    .line 126
    .line 127
    if-eq v4, v8, :cond_a

    .line 128
    .line 129
    goto/16 :goto_d

    .line 130
    .line 131
    :cond_a
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    iget v7, v3, Lׅ/lz0;->Х:I

    .line 136
    .line 137
    if-eqz v7, :cond_c

    .line 138
    .line 139
    iget v8, v4, Lׅ/m31;->Х:I

    .line 140
    .line 141
    if-ne v7, v8, :cond_b

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_b
    const/4 v7, 0x0

    .line 145
    goto :goto_5

    .line 146
    :cond_c
    :goto_4
    const/4 v7, 0x1

    .line 147
    :goto_5
    iget v8, v3, Lׅ/lz0;->X:I

    .line 148
    .line 149
    if-eqz v8, :cond_e

    .line 150
    .line 151
    iget v4, v4, Lׅ/m31;->y:I

    .line 152
    .line 153
    invoke-static {v4}, Lׅ/yn1;->K(I)I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    if-ne v8, v4, :cond_d

    .line 158
    .line 159
    goto :goto_6

    .line 160
    :cond_d
    const/4 v4, 0x0

    .line 161
    goto :goto_7

    .line 162
    :cond_e
    :goto_6
    const/4 v4, 0x1

    .line 163
    :goto_7
    if-eqz v7, :cond_f

    .line 164
    .line 165
    if-eqz v4, :cond_f

    .line 166
    .line 167
    goto/16 :goto_d

    .line 168
    .line 169
    :cond_f
    iget-object v4, v3, Lׅ/lz0;->В:Ljava/lang/String;

    .line 170
    .line 171
    const-string v7, " "

    .line 172
    .line 173
    move-object/from16 v8, p1

    .line 174
    .line 175
    invoke-static {v8, v7, v4}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    goto :goto_8

    .line 180
    :cond_10
    move-object/from16 v8, p1

    .line 181
    .line 182
    move-object v4, v8

    .line 183
    :goto_8
    const-string v7, "PSPipelineManager"

    .line 184
    .line 185
    if-nez v1, :cond_11

    .line 186
    .line 187
    iget-boolean v8, v0, Lׅ/s01;->K:Z

    .line 188
    .line 189
    if-nez v8, :cond_12

    .line 190
    .line 191
    :cond_11
    if-eqz v1, :cond_15

    .line 192
    .line 193
    iget-boolean v8, v0, Lׅ/s01;->A:Z

    .line 194
    .line 195
    if-nez v8, :cond_15

    .line 196
    .line 197
    :cond_12
    if-nez v1, :cond_13

    .line 198
    .line 199
    const-string v1, "reloadPipeline !pipeline, requeue"

    .line 200
    .line 201
    invoke-static {v7, v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 202
    .line 203
    .line 204
    goto :goto_9

    .line 205
    :cond_13
    iget-boolean v1, v0, Lׅ/s01;->A:Z

    .line 206
    .line 207
    if-nez v1, :cond_14

    .line 208
    .line 209
    const-string v1, "reloadPipeline !_pipelineReadyForResume, requeue"

    .line 210
    .line 211
    invoke-static {v7, v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 212
    .line 213
    .line 214
    :cond_14
    :goto_9
    new-instance v1, Lׅ/r01;

    .line 215
    .line 216
    move/from16 v5, p4

    .line 217
    .line 218
    move/from16 v6, p5

    .line 219
    .line 220
    move-object v2, v4

    .line 221
    move/from16 v4, p3

    .line 222
    .line 223
    invoke-direct/range {v1 .. v6}, Lׅ/r01;-><init>(Ljava/lang/String;Lׅ/lz0;ZZZ)V

    .line 224
    .line 225
    .line 226
    iput-object v1, v0, Lׅ/s01;->x:Lׅ/r01;

    .line 227
    .line 228
    return-void

    .line 229
    :cond_15
    move/from16 v8, p5

    .line 230
    .line 231
    move-object v9, v4

    .line 232
    move/from16 v4, p3

    .line 233
    .line 234
    if-nez v1, :cond_16

    .line 235
    .line 236
    const-string v10, "reloadPipeline !pipeline !creatingPipeline => force reload"

    .line 237
    .line 238
    invoke-static {v7, v10, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 239
    .line 240
    .line 241
    const/4 v2, 0x0

    .line 242
    goto :goto_a

    .line 243
    :cond_16
    move/from16 v2, p4

    .line 244
    .line 245
    :goto_a
    iget-object v10, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 246
    .line 247
    iget-object v10, v10, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->o:Lׅ/uz0;

    .line 248
    .line 249
    const v11, 0x7f0d00d2

    .line 250
    .line 251
    .line 252
    invoke-virtual {v10, v11}, Landroid/os/Handler;->removeMessages(I)V

    .line 253
    .line 254
    .line 255
    iget-object v10, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 256
    .line 257
    invoke-virtual {v10}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->K()I

    .line 258
    .line 259
    .line 260
    move-result v10

    .line 261
    iget-object v11, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 262
    .line 263
    iget v11, v11, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->t:I

    .line 264
    .line 265
    if-eqz v4, :cond_17

    .line 266
    .line 267
    goto :goto_b

    .line 268
    :cond_17
    if-nez v11, :cond_18

    .line 269
    .line 270
    const/4 v11, 0x0

    .line 271
    goto :goto_b

    .line 272
    :cond_18
    const/4 v11, 0x2

    .line 273
    :goto_b
    if-eqz v3, :cond_19

    .line 274
    .line 275
    iget-object v12, v3, Lׅ/lz0;->В:Ljava/lang/String;

    .line 276
    .line 277
    if-nez v12, :cond_1a

    .line 278
    .line 279
    :cond_19
    const-string v12, ""

    .line 280
    .line 281
    :cond_1a
    new-instance v13, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    const-string v12, " reconfigure="

    .line 290
    .line 291
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    const-string v14, " keepSafe="

    .line 298
    .line 299
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    const-string v15, " allowPlaying="

    .line 306
    .line 307
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    const-string v5, " desiredPlayState="

    .line 314
    .line 315
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    const-string v5, " cause="

    .line 322
    .line 323
    invoke-static {v13, v5, v9}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v5

    .line 327
    const-string v13, "reloadPipeline"

    .line 328
    .line 329
    invoke-static {v6, v7, v13, v5}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    new-instance v5, Ljava/lang/StringBuilder;

    .line 333
    .line 334
    const-string v13, "reloadPipeline cause="

    .line 335
    .line 336
    invoke-direct {v5, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    const-string v9, " desiredPlayState=>"

    .line 355
    .line 356
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    const-string v9, " state="

    .line 363
    .line 364
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    const-string v9, " outputDeviceMappingOpt="

    .line 377
    .line 378
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    invoke-static {v7, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 389
    .line 390
    .line 391
    iget-object v3, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 392
    .line 393
    iput v11, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->t:I

    .line 394
    .line 395
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 396
    .line 397
    iget-object v5, v3, Lׅ/o11;->у:Lׅ/q11;

    .line 398
    .line 399
    if-eqz v5, :cond_1b

    .line 400
    .line 401
    iget-object v3, v3, Lׅ/o11;->B:Lׅ/s01;

    .line 402
    .line 403
    iget-object v7, v5, Lׅ/q11;->В:Lׅ/m22;

    .line 404
    .line 405
    invoke-virtual {v3, v7}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 406
    .line 407
    .line 408
    move-result v3

    .line 409
    iput v3, v5, Lׅ/q11;->А:I

    .line 410
    .line 411
    :cond_1b
    if-nez v8, :cond_1c

    .line 412
    .line 413
    iget-object v3, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 414
    .line 415
    iget-object v3, v3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d:Lׅ/t01;

    .line 416
    .line 417
    const/4 v5, 0x0

    .line 418
    iput v5, v3, Lׅ/t01;->х:I

    .line 419
    .line 420
    goto :goto_c

    .line 421
    :cond_1c
    const/4 v5, 0x0

    .line 422
    :goto_c
    if-eqz v2, :cond_1f

    .line 423
    .line 424
    if-eqz v1, :cond_1f

    .line 425
    .line 426
    iget-boolean v2, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->K:Z

    .line 427
    .line 428
    if-nez v2, :cond_1f

    .line 429
    .line 430
    if-nez v4, :cond_1d

    .line 431
    .line 432
    iget-object v2, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 433
    .line 434
    const-string v3, "reloadPipeline !allowPlaying"

    .line 435
    .line 436
    invoke-virtual {v2, v3, v5}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->C(Ljava/lang/String;Z)V

    .line 437
    .line 438
    .line 439
    :cond_1d
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->f()Z

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    if-eqz v1, :cond_1f

    .line 444
    .line 445
    :cond_1e
    :goto_d
    return-void

    .line 446
    :cond_1f
    iget-object v1, v0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 447
    .line 448
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 449
    .line 450
    const/4 v2, 0x1

    .line 451
    :goto_e
    const/16 v3, 0x9

    .line 452
    .line 453
    if-ge v2, v3, :cond_20

    .line 454
    .line 455
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 456
    .line 457
    .line 458
    add-int/lit8 v2, v2, 0x1

    .line 459
    .line 460
    goto :goto_e

    .line 461
    :cond_20
    invoke-virtual {v0, v6}, Lׅ/s01;->A(Z)V

    .line 462
    .line 463
    .line 464
    :goto_f
    if-ge v6, v3, :cond_21

    .line 465
    .line 466
    invoke-virtual {v1, v6}, Landroid/os/Handler;->removeMessages(I)V

    .line 467
    .line 468
    .line 469
    add-int/lit8 v6, v6, 0x1

    .line 470
    .line 471
    goto :goto_f

    .line 472
    :cond_21
    invoke-virtual {v0}, Lׅ/s01;->B()V

    .line 473
    .line 474
    .line 475
    return-void
.end method

.method public final Х()Lׅ/t11;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->x:Lׅ/t11;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public final у(Lcom/maxmpz/audioplayer/processing/Pipeline2;I)Z
    .locals 11

    .line 1
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v0, v0, Lׅ/m31;->В:J

    .line 6
    .line 7
    const-wide/32 v2, 0x400000

    .line 8
    .line 9
    .line 10
    and-long/2addr v0, v2

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x1

    .line 15
    cmp-long v6, v0, v2

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-nez p2, :cond_2

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    return v4

    .line 28
    :cond_2
    :goto_1
    iget-object v0, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 29
    .line 30
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О()Lׅ/m31;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object p1, p1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 37
    .line 38
    iget p1, p1, Lׅ/pz0;->B:I

    .line 39
    .line 40
    const/16 v1, 0x1d

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 43
    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    if-eqz p2, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0, v1, p1, v4, v2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    int-to-long v1, p2

    .line 53
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 54
    .line 55
    .line 56
    return v5

    .line 57
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 58
    .line 59
    .line 60
    move-result-wide v6

    .line 61
    :goto_2
    const/4 p2, 0x2

    .line 62
    if-ge v4, p2, :cond_4

    .line 63
    .line 64
    const/4 v3, 0x1

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/4 v3, 0x2

    .line 67
    :goto_3
    invoke-virtual {v0, v1, p1, v3, v2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sget-object v8, Lׅ/s01;->Н:[J

    .line 72
    .line 73
    aget-wide v9, v8, v4

    .line 74
    .line 75
    add-long/2addr v9, v6

    .line 76
    invoke-virtual {v0, v3, v9, v10}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 77
    .line 78
    .line 79
    if-eq v4, p2, :cond_5

    .line 80
    .line 81
    add-int/lit8 v4, v4, 0x1

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_5
    return v5
.end method

.method public final х(Lׅ/m22;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s01;->х:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget p1, p1, Lׅ/m22;->d0:I

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, -0x1

    .line 12
    :goto_0
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Н(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    const/4 p1, -0x1

    .line 18
    :goto_1
    if-ne p1, v1, :cond_3

    .line 19
    .line 20
    iget-object p1, p0, Lׅ/s01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/o11;->у:Lׅ/q11;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    iget p1, p1, Lׅ/q11;->А:I

    .line 29
    .line 30
    return p1

    .line 31
    :cond_2
    return v1

    .line 32
    :cond_3
    return p1
.end method
