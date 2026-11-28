.class public final Lcom/maxmpz/milk/MilkRenderer;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static G:Ljava/lang/String;

.field public static I:Ljava/lang/Boolean;


# instance fields
.field public final A:Landroid/os/HandlerThread;

.field public final B:Lׅ/eu0;

.field public final C:I

.field public D:I

.field public final E:Lׅ/p5;

.field public final F:I

.field public H:I

.field public final K:Landroid/content/Context;

.field public O:I

.field public final P:Ljava/util/concurrent/atomic/AtomicReference;

.field public X:J

.field public a:Z

.field public final b:Ljava/lang/Object;

.field public c:I

.field public final d:Ljava/lang/Object;

.field public final e:I

.field public final f:I

.field public g:Z

.field public h:I

.field public i:Z

.field public j:I

.field public k:F

.field public l:Z

.field public m:I

.field public n:Z

.field public final o:F

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:I

.field public u:Lcom/maxmpz/milk/MilkPresetRef;

.field public v:Lcom/maxmpz/milk/В;

.field public w:Z

.field public x:Landroid/view/Choreographer;

.field public y:Z

.field public z:I

.field public final А:Landroid/os/HandlerThread;

.field public final В:Lcom/maxmpz/milk/B;

.field public К:Z

.field public Н:I

.field public final О:Landroid/view/View;

.field public final Р:Ljava/util/concurrent/atomic/AtomicLong;

.field public С:I

.field public Х:Landroid/view/Surface;

.field public о:I

.field public final р:Ljava/util/concurrent/atomic/AtomicReference;

.field public с:I

.field public у:Z

.field public final х:Lcom/maxmpz/milk/MilkLoader;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/View;IIIIIFFFF)V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->Р:Ljava/util/concurrent/atomic/AtomicLong;

    .line 12
    .line 13
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->P:Ljava/util/concurrent/atomic/AtomicReference;

    .line 19
    .line 20
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->р:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/Object;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->b:Ljava/lang/Object;

    .line 33
    .line 34
    new-instance v0, Ljava/lang/Object;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->d:Ljava/lang/Object;

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    iput v0, p0, Lcom/maxmpz/milk/MilkRenderer;->h:I

    .line 43
    .line 44
    const/4 v1, -0x1

    .line 45
    iput v1, p0, Lcom/maxmpz/milk/MilkRenderer;->j:I

    .line 46
    .line 47
    new-instance v2, Lׅ/p5;

    .line 48
    .line 49
    const/4 v3, 0x2

    .line 50
    invoke-direct {v2, v3, p0}, Lׅ/p5;-><init>(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iput-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->E:Lׅ/p5;

    .line 54
    .line 55
    iput-object p2, p0, Lcom/maxmpz/milk/MilkRenderer;->О:Landroid/view/View;

    .line 56
    .line 57
    iput-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->K:Landroid/content/Context;

    .line 58
    .line 59
    iput p3, p0, Lcom/maxmpz/milk/MilkRenderer;->F:I

    .line 60
    .line 61
    move v2, p4

    .line 62
    iput v2, p0, Lcom/maxmpz/milk/MilkRenderer;->C:I

    .line 63
    .line 64
    move v2, p5

    .line 65
    iput v2, p0, Lcom/maxmpz/milk/MilkRenderer;->e:I

    .line 66
    .line 67
    move/from16 v4, p6

    .line 68
    .line 69
    iput v4, p0, Lcom/maxmpz/milk/MilkRenderer;->f:I

    .line 70
    .line 71
    move/from16 v2, p11

    .line 72
    .line 73
    iput v2, p0, Lcom/maxmpz/milk/MilkRenderer;->o:F

    .line 74
    .line 75
    new-instance v9, Landroid/os/HandlerThread;

    .line 76
    .line 77
    const-string v2, "milk renderer"

    .line 78
    .line 79
    const/4 v5, -0x8

    .line 80
    invoke-direct {v9, v2, v5}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 81
    .line 82
    .line 83
    iput-object v9, p0, Lcom/maxmpz/milk/MilkRenderer;->А:Landroid/os/HandlerThread;

    .line 84
    .line 85
    invoke-virtual {v9}, Ljava/lang/Thread;->start()V

    .line 86
    .line 87
    .line 88
    new-instance v2, Lcom/maxmpz/milk/MilkLoader;

    .line 89
    .line 90
    move-object v3, p1

    .line 91
    move/from16 v5, p7

    .line 92
    .line 93
    move/from16 v6, p8

    .line 94
    .line 95
    move/from16 v7, p9

    .line 96
    .line 97
    move/from16 v8, p10

    .line 98
    .line 99
    invoke-direct/range {v2 .. v8}, Lcom/maxmpz/milk/MilkLoader;-><init>(Landroid/content/Context;IIFFF)V

    .line 100
    .line 101
    .line 102
    iput-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    .line 103
    .line 104
    invoke-static {p3}, Lׅ/hw1;->A(I)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    and-int/lit16 v2, v2, 0x1000

    .line 109
    .line 110
    const/4 v3, 0x0

    .line 111
    if-eqz v2, :cond_0

    .line 112
    .line 113
    new-instance v2, Landroid/os/HandlerThread;

    .line 114
    .line 115
    const-string v4, "milk loader"

    .line 116
    .line 117
    invoke-direct {v2, v4, v3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    iput-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->A:Landroid/os/HandlerThread;

    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 123
    .line 124
    .line 125
    new-instance v3, Lׅ/eu0;

    .line 126
    .line 127
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-direct {v3, v2, p0, v0}, Lׅ/eu0;-><init>(Landroid/os/Looper;Lcom/maxmpz/milk/MilkRenderer;Z)V

    .line 132
    .line 133
    .line 134
    iput-object v3, p0, Lcom/maxmpz/milk/MilkRenderer;->B:Lׅ/eu0;

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_0
    iput-object v9, p0, Lcom/maxmpz/milk/MilkRenderer;->A:Landroid/os/HandlerThread;

    .line 138
    .line 139
    new-instance v0, Lׅ/eu0;

    .line 140
    .line 141
    invoke-virtual {v9}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-direct {v0, v2, p0, v3}, Lׅ/eu0;-><init>(Landroid/os/Looper;Lcom/maxmpz/milk/MilkRenderer;Z)V

    .line 146
    .line 147
    .line 148
    iput-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->B:Lׅ/eu0;

    .line 149
    .line 150
    :goto_0
    new-instance v0, Lcom/maxmpz/milk/B;

    .line 151
    .line 152
    invoke-virtual {v9}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 157
    .line 158
    .line 159
    iput-object p0, v0, Lcom/maxmpz/milk/B;->В:Lcom/maxmpz/milk/MilkRenderer;

    .line 160
    .line 161
    iput-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 162
    .line 163
    const/16 v2, 0x10

    .line 164
    .line 165
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 166
    .line 167
    .line 168
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->B:Lׅ/eu0;

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 171
    .line 172
    .line 173
    return-void
.end method

.method public static X(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/milk/MilkRenderer;->I:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    :try_start_0
    const-string v0, "activity"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/app/ActivityManager;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/ActivityManager;->getDeviceConfigurationInfo()Landroid/content/pm/ConfigurationInfo;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    iget p0, p0, Landroid/content/pm/ConfigurationInfo;->reqGlEsVersion:I

    .line 20
    .line 21
    const/high16 v0, 0x30000

    .line 22
    .line 23
    if-lt p0, v0, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lcom/maxmpz/milk/MilkRenderer;->I:Ljava/lang/Boolean;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    const-string v0, "MilkRenderer"

    .line 37
    .line 38
    const-string v1, ""

    .line 39
    .line 40
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 41
    .line 42
    .line 43
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 44
    .line 45
    :cond_1
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0
.end method

.method private static native native_attach_surface(JLandroid/view/Surface;)Z
.end method

.method private static native native_commit_aa(JII)V
.end method

.method private static native native_create(Landroid/content/res/AssetManager;JLandroid/view/Surface;Ljava/lang/String;Ljava/lang/String;IIIIIIFI)J
.end method

.method private static native native_detach_surface(J)V
.end method

.method private static native native_fade(JZI)V
.end method

.method private static native native_get_and_reset_cache_save_failed()Z
.end method

.method private static native native_get_egl_context(J)J
.end method

.method private static native native_on_pause(J)V
.end method

.method private static native native_on_resume(J)V
.end method

.method private static native native_release(J)V
.end method

.method public static native native_render_frame(JJ)Z
.end method

.method private static native native_set_aa(JJZII)V
.end method

.method private static native native_set_aa_ratio(JF)V
.end method

.method private static native native_set_audio_source_fd_and_serial(JJ)V
.end method

.method private static native native_set_bars_rect(JIIII)V
.end method

.method private static native native_set_milk_mode(JZI)Z
.end method

.method private static native native_set_preset(JJ)V
.end method

.method private static native native_size_changed(JII)V
.end method


# virtual methods
.method public final A()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->y:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/milk/MilkRenderer;->В()V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->К:Z

    .line 22
    .line 23
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 24
    .line 25
    invoke-static {v0, v1}, Lcom/maxmpz/milk/MilkRenderer;->native_on_pause(J)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final B(ZZZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    or-int/lit8 p2, p2, 0x2

    .line 8
    .line 9
    :cond_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    iget p1, p0, Lcom/maxmpz/milk/MilkRenderer;->h:I

    .line 12
    .line 13
    add-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    iput p1, p0, Lcom/maxmpz/milk/MilkRenderer;->h:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    :goto_0
    iget-object p3, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 20
    .line 21
    const/16 v0, 0x12

    .line 22
    .line 23
    invoke-virtual {p3, v0, p1, p2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public final C(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->B:Lׅ/eu0;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lׅ/fu0;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, v1, Lׅ/fu0;->В:Ljava/lang/String;

    .line 23
    .line 24
    iput-object p2, v1, Lׅ/fu0;->B:Ljava/lang/String;

    .line 25
    .line 26
    iput-boolean p3, v1, Lׅ/fu0;->А:Z

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    iput-object v1, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw p1

    .line 39
    :cond_0
    return-void
.end method

.method public final H(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->y:Z

    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/maxmpz/milk/MilkRenderer;->х(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final K(Lcom/maxmpz/milk/MilkPresetRef;)V
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 5
    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-eqz v4, :cond_1

    .line 15
    .line 16
    iget-wide v4, p1, Lcom/maxmpz/milk/TempNativeRef;->В:J

    .line 17
    .line 18
    iput-wide v2, p1, Lcom/maxmpz/milk/TempNativeRef;->В:J

    .line 19
    .line 20
    invoke-static {v0, v1, v4, v5}, Lcom/maxmpz/milk/MilkRenderer;->native_set_preset(JJ)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1}, Lcom/maxmpz/milk/MilkRenderer;->H(Z)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->u:Lcom/maxmpz/milk/MilkPresetRef;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/maxmpz/milk/TempNativeRef;->В()V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->u:Lcom/maxmpz/milk/MilkPresetRef;

    .line 37
    .line 38
    :cond_2
    iput-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->u:Lcom/maxmpz/milk/MilkPresetRef;

    .line 39
    .line 40
    return-void

    .line 41
    :cond_3
    invoke-virtual {p1}, Lcom/maxmpz/milk/TempNativeRef;->В()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final O(IIZ)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-wide v1, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    cmp-long v0, v1, v3

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->К:Z

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v7, p2

    .line 25
    :goto_0
    const-wide/16 v3, 0x0

    .line 26
    .line 27
    move v6, p1

    .line 28
    move v5, p3

    .line 29
    invoke-static/range {v1 .. v7}, Lcom/maxmpz/milk/MilkRenderer;->native_set_aa(JJZII)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    invoke-virtual {p0, p1}, Lcom/maxmpz/milk/MilkRenderer;->H(Z)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    move v6, p1

    .line 38
    move v5, p3

    .line 39
    iget-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->v:Lcom/maxmpz/milk/В;

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/maxmpz/milk/TempNativeRef;->В()V

    .line 44
    .line 45
    .line 46
    :cond_2
    const/4 p1, 0x0

    .line 47
    iput-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->v:Lcom/maxmpz/milk/В;

    .line 48
    .line 49
    new-instance p1, Lcom/maxmpz/milk/В;

    .line 50
    .line 51
    invoke-direct {p1, v3, v4}, Lcom/maxmpz/milk/В;-><init>(J)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->v:Lcom/maxmpz/milk/В;

    .line 55
    .line 56
    iput-boolean v5, p0, Lcom/maxmpz/milk/MilkRenderer;->w:Z

    .line 57
    .line 58
    iput v6, p0, Lcom/maxmpz/milk/MilkRenderer;->z:I

    .line 59
    .line 60
    iput p2, p0, Lcom/maxmpz/milk/MilkRenderer;->D:I

    .line 61
    .line 62
    :cond_3
    return-void
.end method

.method public final P(F)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    invoke-static {v0, v1, p1}, Lcom/maxmpz/milk/MilkRenderer;->native_set_aa_ratio(JF)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p0, p1}, Lcom/maxmpz/milk/MilkRenderer;->H(Z)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->n:Z

    .line 23
    .line 24
    iput p1, p0, Lcom/maxmpz/milk/MilkRenderer;->k:F

    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final a(J)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->Р:Ljava/util/concurrent/atomic/AtomicLong;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    cmp-long v3, v1, p1

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 19
    .line 20
    const/16 p2, 0x9

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final b(IIII)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v0, -0x7fff

    .line 6
    .line 7
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/16 v1, 0x7fff

    .line 12
    .line 13
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-static {v1, p2}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    invoke-static {v0, p3}, Ljava/lang/Math;->max(II)I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    invoke-static {v1, p3}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    invoke-static {v0, p4}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    .line 36
    move-result p4

    .line 37
    invoke-static {v1, p4}, Ljava/lang/Math;->min(II)I

    .line 38
    .line 39
    .line 40
    move-result p4

    .line 41
    const v0, 0xffff

    .line 42
    .line 43
    .line 44
    and-int/2addr p1, v0

    .line 45
    and-int/2addr p2, v0

    .line 46
    shl-int/lit8 p2, p2, 0x10

    .line 47
    .line 48
    or-int/2addr p1, p2

    .line 49
    and-int p2, p3, v0

    .line 50
    .line 51
    and-int p3, p4, v0

    .line 52
    .line 53
    shl-int/lit8 p3, p3, 0x10

    .line 54
    .line 55
    or-int/2addr p2, p3

    .line 56
    iget-object p3, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 57
    .line 58
    const/16 p4, 0x13

    .line 59
    .line 60
    invoke-virtual {p3, p4}, Landroid/os/Handler;->removeMessages(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p3, p4, p1, p2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method

.method public final c(Lׅ/bm;ZLׅ/rt0;I)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x5

    .line 10
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->B:Lׅ/eu0;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    if-nez p1, :cond_2

    .line 16
    .line 17
    sget-object v2, Lׅ/rt0;->y:Lׅ/rt0;

    .line 18
    .line 19
    if-ne p3, v2, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    goto :goto_2

    .line 24
    :cond_2
    :goto_1
    new-instance v2, Lׅ/du0;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, v2, Lׅ/du0;->В:Lׅ/bm;

    .line 30
    .line 31
    iput-object p3, v2, Lׅ/du0;->B:Lׅ/rt0;

    .line 32
    .line 33
    move-object p1, v2

    .line 34
    :goto_2
    invoke-virtual {p0, p2, p1}, Lcom/maxmpz/milk/MilkRenderer;->d(ZLׅ/du0;)V

    .line 35
    .line 36
    .line 37
    iget p2, p0, Lcom/maxmpz/milk/MilkRenderer;->h:I

    .line 38
    .line 39
    invoke-virtual {v1, v0, p2, p4, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_3
    if-eqz p1, :cond_4

    .line 48
    .line 49
    invoke-interface {p1}, Lׅ/bm;->В()V

    .line 50
    .line 51
    .line 52
    :cond_4
    return-void
.end method

.method public final d(ZLׅ/du0;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->P:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->р:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    :goto_0
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lׅ/du0;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p1, Lׅ/du0;->В:Lׅ/bm;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-interface {p1}, Lׅ/bm;->В()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0xa

    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 10
    .line 11
    .line 12
    const/16 v0, 0xb

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v1, v0, v2, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final finalize()V
    .locals 5

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 5
    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-nez v4, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 14
    .line 15
    const-string v1, "Leaked native_context"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public final declared-synchronized o(Landroid/view/Surface;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->b:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    :try_start_1
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 10
    .line 11
    const/16 v2, 0x10

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 17
    .line 18
    const/4 v2, -0x1

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-virtual {v1, v2, v3, v3, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->b:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 32
    .line 33
    .line 34
    monitor-exit v0

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    monitor-exit p0

    .line 42
    return-void

    .line 43
    :goto_1
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 44
    throw p1
.end method

.method public final p(IIII)V
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    move v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    move v5, p4

    .line 13
    invoke-static/range {v0 .. v5}, Lcom/maxmpz/milk/MilkRenderer;->native_set_bars_rect(JIIII)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final x(II)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    cmp-long v5, v0, v2

    .line 11
    .line 12
    if-eqz v5, :cond_0

    .line 13
    .line 14
    invoke-static {v0, v1, p1, p2}, Lcom/maxmpz/milk/MilkRenderer;->native_commit_aa(JII)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v4}, Lcom/maxmpz/milk/MilkRenderer;->H(Z)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->q:Z

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    :cond_1
    iput-boolean v4, p0, Lcom/maxmpz/milk/MilkRenderer;->l:Z

    .line 28
    .line 29
    iput p2, p0, Lcom/maxmpz/milk/MilkRenderer;->m:I

    .line 30
    .line 31
    :cond_2
    return-void
.end method

.method public final y()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->y:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/milk/MilkRenderer;->A()V

    .line 5
    .line 6
    .line 7
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 8
    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long v4, v0, v2

    .line 12
    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    iget-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->Х:Landroid/view/Surface;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/maxmpz/milk/MilkRenderer;->native_detach_surface(J)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->Х:Landroid/view/Surface;

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->d:Ljava/lang/Object;

    .line 26
    .line 27
    monitor-enter v0

    .line 28
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->d:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 31
    .line 32
    .line 33
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-virtual {p0}, Lcom/maxmpz/milk/MilkRenderer;->А()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v1

    .line 39
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw v1
.end method

.method public final А()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 5
    .line 6
    const/16 v2, 0x10

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 9
    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/maxmpz/milk/MilkRenderer;->g:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    :try_start_1
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->b:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    :try_start_2
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :catch_0
    move-exception v1

    .line 27
    const-string v2, "MilkRenderer"

    .line 28
    .line 29
    const-string v3, ""

    .line 30
    .line 31
    invoke-static {v2, v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    throw v1
.end method

.method public final В()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->x:Landroid/view/Choreographer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->E:Lׅ/p5;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 11
    .line 12
    const/4 v1, -0x2

    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final К(Landroid/view/Surface;)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    iget-wide v2, v1, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v6, 0x2

    .line 9
    const/4 v7, 0x1

    .line 10
    const/4 v8, 0x0

    .line 11
    const-wide/16 v16, 0x0

    .line 12
    .line 13
    cmp-long v0, v2, v16

    .line 14
    .line 15
    if-nez v0, :cond_d

    .line 16
    .line 17
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v2, 0x1c

    .line 20
    .line 21
    const/16 v3, 0x3c

    .line 22
    .line 23
    const/16 v9, 0x1e

    .line 24
    .line 25
    if-lt v0, v2, :cond_3

    .line 26
    .line 27
    :try_start_0
    iget-object v0, v1, Lcom/maxmpz/milk/MilkRenderer;->K:Landroid/content/Context;

    .line 28
    .line 29
    const-string v2, "window"

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/view/WindowManager;

    .line 36
    .line 37
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroid/view/Display;->getSupportedRefreshRates()[F

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    array-length v2, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 46
    const/4 v10, 0x0

    .line 47
    const/16 v11, 0x3c

    .line 48
    .line 49
    :goto_0
    if-ge v10, v2, :cond_1

    .line 50
    .line 51
    :try_start_1
    aget v12, v0, v10

    .line 52
    .line 53
    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    .line 54
    .line 55
    .line 56
    move-result v12

    .line 57
    if-le v12, v11, :cond_0

    .line 58
    .line 59
    move v11, v12

    .line 60
    :cond_0
    add-int/lit8 v10, v10, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    move v3, v11

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    const/16 v0, 0x78

    .line 67
    .line 68
    invoke-static {v11, v3, v0}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 69
    .line 70
    .line 71
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    move v3, v0

    .line 73
    goto :goto_2

    .line 74
    :catchall_1
    move-exception v0

    .line 75
    :goto_1
    const-string v2, "MilkRenderer"

    .line 76
    .line 77
    const-string v10, ""

    .line 78
    .line 79
    invoke-static {v2, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 80
    .line 81
    .line 82
    :goto_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 83
    .line 84
    const/16 v2, 0x1f

    .line 85
    .line 86
    if-lt v0, v2, :cond_2

    .line 87
    .line 88
    int-to-float v0, v3

    .line 89
    invoke-virtual {v5, v0, v8, v8}, Landroid/view/Surface;->setFrameRate(FII)V

    .line 90
    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_2
    if-lt v0, v9, :cond_3

    .line 94
    .line 95
    int-to-float v0, v3

    .line 96
    invoke-virtual {v5, v0, v8}, Landroid/view/Surface;->setFrameRate(FI)V

    .line 97
    .line 98
    .line 99
    :cond_3
    :goto_3
    iget v0, v1, Lcom/maxmpz/milk/MilkRenderer;->C:I

    .line 100
    .line 101
    and-int/2addr v0, v6

    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iput-object v0, v1, Lcom/maxmpz/milk/MilkRenderer;->x:Landroid/view/Choreographer;

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_4
    iput-object v4, v1, Lcom/maxmpz/milk/MilkRenderer;->x:Landroid/view/Choreographer;

    .line 112
    .line 113
    :goto_4
    iget-object v0, v1, Lcom/maxmpz/milk/MilkRenderer;->K:Landroid/content/Context;

    .line 114
    .line 115
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    .line 120
    .line 121
    iget-object v2, v1, Lcom/maxmpz/milk/MilkRenderer;->Р:Ljava/util/concurrent/atomic/AtomicLong;

    .line 122
    .line 123
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 124
    .line 125
    .line 126
    move-result-wide v10

    .line 127
    cmp-long v2, v10, v16

    .line 128
    .line 129
    if-nez v2, :cond_5

    .line 130
    .line 131
    const-class v2, Lcom/maxmpz/milk/MilkRenderer;

    .line 132
    .line 133
    monitor-enter v2

    .line 134
    :try_start_2
    monitor-exit v2

    .line 135
    goto :goto_5

    .line 136
    :catchall_2
    move-exception v0

    .line 137
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 138
    throw v0

    .line 139
    :cond_5
    :goto_5
    iget-object v2, v1, Lcom/maxmpz/milk/MilkRenderer;->K:Landroid/content/Context;

    .line 140
    .line 141
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    iget v12, v1, Lcom/maxmpz/milk/MilkRenderer;->F:I

    .line 146
    .line 147
    invoke-static {v12}, Lׅ/hw1;->A(I)I

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    const v13, 0x8000

    .line 152
    .line 153
    .line 154
    and-int/2addr v13, v12

    .line 155
    if-eqz v13, :cond_9

    .line 156
    .line 157
    invoke-static {}, Lׅ/tt0;->O()I

    .line 158
    .line 159
    .line 160
    move-result v13

    .line 161
    or-int/2addr v12, v13

    .line 162
    iget-object v13, v1, Lcom/maxmpz/milk/MilkRenderer;->K:Landroid/content/Context;

    .line 163
    .line 164
    invoke-static {v13}, Lcom/maxmpz/milk/MilkRenderer;->X(Landroid/content/Context;)Z

    .line 165
    .line 166
    .line 167
    move-result v13

    .line 168
    if-eqz v13, :cond_6

    .line 169
    .line 170
    or-int/lit8 v12, v12, 0x20

    .line 171
    .line 172
    :cond_6
    and-int/lit8 v13, v12, 0x10

    .line 173
    .line 174
    if-eqz v13, :cond_9

    .line 175
    .line 176
    and-int/lit8 v13, v12, 0x2

    .line 177
    .line 178
    if-eqz v13, :cond_7

    .line 179
    .line 180
    const/16 v13, 0x400

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_7
    const/16 v13, 0x200

    .line 184
    .line 185
    :goto_6
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 186
    .line 187
    .line 188
    move-result-object v14

    .line 189
    iget v15, v14, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 190
    .line 191
    if-lt v15, v13, :cond_8

    .line 192
    .line 193
    iget v14, v14, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 194
    .line 195
    if-ge v14, v13, :cond_9

    .line 196
    .line 197
    :cond_8
    const-string v13, "MilkRenderer"

    .line 198
    .line 199
    const-string v14, "Disabling PREF_HARDWARE_SCALER_X"

    .line 200
    .line 201
    invoke-static {v13, v14}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 202
    .line 203
    .line 204
    and-int/lit8 v12, v12, -0x11

    .line 205
    .line 206
    :cond_9
    and-int/lit8 v13, v12, 0x40

    .line 207
    .line 208
    if-eqz v13, :cond_a

    .line 209
    .line 210
    div-int/lit8 v3, v3, 0x1e

    .line 211
    .line 212
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    iput v3, v1, Lcom/maxmpz/milk/MilkRenderer;->с:I

    .line 217
    .line 218
    const/16 v15, 0x1e

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_a
    move v15, v3

    .line 222
    :goto_7
    iput v12, v1, Lcom/maxmpz/milk/MilkRenderer;->С:I

    .line 223
    .line 224
    invoke-virtual {v2}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    const/4 v3, 0x1

    .line 229
    invoke-virtual {v1}, Lcom/maxmpz/milk/MilkRenderer;->Х()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    const/4 v9, 0x0

    .line 234
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 235
    .line 236
    iget v13, v1, Lcom/maxmpz/milk/MilkRenderer;->F:I

    .line 237
    .line 238
    move-wide/from16 v21, v10

    .line 239
    .line 240
    move-object v11, v4

    .line 241
    move-wide/from16 v3, v21

    .line 242
    .line 243
    const/4 v14, 0x1

    .line 244
    invoke-static {v13}, Lׅ/hw1;->х(I)I

    .line 245
    .line 246
    .line 247
    move-result v10

    .line 248
    invoke-static {v13}, Lׅ/hw1;->Х(I)I

    .line 249
    .line 250
    .line 251
    move-result v13

    .line 252
    move v9, v12

    .line 253
    const/16 v18, 0x0

    .line 254
    .line 255
    iget v12, v1, Lcom/maxmpz/milk/MilkRenderer;->e:I

    .line 256
    .line 257
    move-object/from16 v19, v11

    .line 258
    .line 259
    move v11, v13

    .line 260
    iget v13, v1, Lcom/maxmpz/milk/MilkRenderer;->f:I

    .line 261
    .line 262
    const/16 v20, 0x1

    .line 263
    .line 264
    iget v14, v1, Lcom/maxmpz/milk/MilkRenderer;->o:F

    .line 265
    .line 266
    move-object v6, v0

    .line 267
    invoke-static/range {v2 .. v15}, Lcom/maxmpz/milk/MilkRenderer;->native_create(Landroid/content/res/AssetManager;JLandroid/view/Surface;Ljava/lang/String;Ljava/lang/String;IIIIIIFI)J

    .line 268
    .line 269
    .line 270
    move-result-wide v2

    .line 271
    iput-wide v2, v1, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 272
    .line 273
    cmp-long v0, v2, v16

    .line 274
    .line 275
    if-nez v0, :cond_b

    .line 276
    .line 277
    const-string v0, "MilkRenderer"

    .line 278
    .line 279
    const-string v2, "failed native_create"

    .line 280
    .line 281
    invoke-static {v0, v2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    return-void

    .line 285
    :cond_b
    invoke-static {v2, v3}, Lcom/maxmpz/milk/MilkRenderer;->native_get_egl_context(J)J

    .line 286
    .line 287
    .line 288
    move-result-wide v2

    .line 289
    iget-object v0, v1, Lcom/maxmpz/milk/MilkRenderer;->A:Landroid/os/HandlerThread;

    .line 290
    .line 291
    iget-object v4, v1, Lcom/maxmpz/milk/MilkRenderer;->А:Landroid/os/HandlerThread;

    .line 292
    .line 293
    if-ne v0, v4, :cond_c

    .line 294
    .line 295
    iget-object v0, v1, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    .line 296
    .line 297
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/milk/MilkLoader;->x(J)V

    .line 298
    .line 299
    .line 300
    const/4 v4, 0x2

    .line 301
    const/4 v9, 0x0

    .line 302
    goto :goto_8

    .line 303
    :cond_c
    iget-object v0, v1, Lcom/maxmpz/milk/MilkRenderer;->B:Lׅ/eu0;

    .line 304
    .line 305
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    const/4 v4, 0x2

    .line 310
    const/4 v9, 0x0

    .line 311
    invoke-virtual {v0, v4, v9, v9, v2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 316
    .line 317
    .line 318
    goto :goto_8

    .line 319
    :cond_d
    const/4 v4, 0x2

    .line 320
    const/4 v9, 0x0

    .line 321
    const/16 v20, 0x1

    .line 322
    .line 323
    invoke-static {v2, v3, v5}, Lcom/maxmpz/milk/MilkRenderer;->native_attach_surface(JLandroid/view/Surface;)Z

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    if-nez v0, :cond_e

    .line 328
    .line 329
    const-string v0, "MilkRenderer"

    .line 330
    .line 331
    const-string v2, "handleInit failed native_attach_surface"

    .line 332
    .line 333
    invoke-static {v0, v2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    return-void

    .line 337
    :cond_e
    :goto_8
    iput-object v5, v1, Lcom/maxmpz/milk/MilkRenderer;->Х:Landroid/view/Surface;

    .line 338
    .line 339
    iget v0, v1, Lcom/maxmpz/milk/MilkRenderer;->j:I

    .line 340
    .line 341
    const/4 v2, -0x1

    .line 342
    if-eq v0, v2, :cond_f

    .line 343
    .line 344
    iget-boolean v3, v1, Lcom/maxmpz/milk/MilkRenderer;->i:Z

    .line 345
    .line 346
    invoke-virtual {v1, v0, v3}, Lcom/maxmpz/milk/MilkRenderer;->у(IZ)V

    .line 347
    .line 348
    .line 349
    iput v2, v1, Lcom/maxmpz/milk/MilkRenderer;->j:I

    .line 350
    .line 351
    goto :goto_9

    .line 352
    :cond_f
    invoke-virtual {v1, v9}, Lcom/maxmpz/milk/MilkRenderer;->H(Z)V

    .line 353
    .line 354
    .line 355
    :goto_9
    iget-object v0, v1, Lcom/maxmpz/milk/MilkRenderer;->v:Lcom/maxmpz/milk/В;

    .line 356
    .line 357
    if-eqz v0, :cond_10

    .line 358
    .line 359
    iget-boolean v2, v1, Lcom/maxmpz/milk/MilkRenderer;->w:Z

    .line 360
    .line 361
    iget v3, v1, Lcom/maxmpz/milk/MilkRenderer;->z:I

    .line 362
    .line 363
    iget v5, v1, Lcom/maxmpz/milk/MilkRenderer;->D:I

    .line 364
    .line 365
    invoke-virtual {v1, v0, v2, v3, v5}, Lcom/maxmpz/milk/MilkRenderer;->Р(Lcom/maxmpz/milk/В;ZII)V

    .line 366
    .line 367
    .line 368
    const/4 v11, 0x0

    .line 369
    iput-object v11, v1, Lcom/maxmpz/milk/MilkRenderer;->v:Lcom/maxmpz/milk/В;

    .line 370
    .line 371
    goto :goto_a

    .line 372
    :cond_10
    const/4 v11, 0x0

    .line 373
    :goto_a
    iget-object v0, v1, Lcom/maxmpz/milk/MilkRenderer;->u:Lcom/maxmpz/milk/MilkPresetRef;

    .line 374
    .line 375
    if-eqz v0, :cond_11

    .line 376
    .line 377
    invoke-virtual {v1, v0}, Lcom/maxmpz/milk/MilkRenderer;->K(Lcom/maxmpz/milk/MilkPresetRef;)V

    .line 378
    .line 379
    .line 380
    iput-object v11, v1, Lcom/maxmpz/milk/MilkRenderer;->u:Lcom/maxmpz/milk/MilkPresetRef;

    .line 381
    .line 382
    :cond_11
    iget-boolean v0, v1, Lcom/maxmpz/milk/MilkRenderer;->r:Z

    .line 383
    .line 384
    if-eqz v0, :cond_12

    .line 385
    .line 386
    iget-boolean v0, v1, Lcom/maxmpz/milk/MilkRenderer;->s:Z

    .line 387
    .line 388
    iget v2, v1, Lcom/maxmpz/milk/MilkRenderer;->t:I

    .line 389
    .line 390
    invoke-virtual {v1, v2, v0}, Lcom/maxmpz/milk/MilkRenderer;->О(IZ)V

    .line 391
    .line 392
    .line 393
    iput-boolean v9, v1, Lcom/maxmpz/milk/MilkRenderer;->r:Z

    .line 394
    .line 395
    :cond_12
    iget-boolean v0, v1, Lcom/maxmpz/milk/MilkRenderer;->n:Z

    .line 396
    .line 397
    if-eqz v0, :cond_13

    .line 398
    .line 399
    iget v0, v1, Lcom/maxmpz/milk/MilkRenderer;->k:F

    .line 400
    .line 401
    invoke-virtual {v1, v0}, Lcom/maxmpz/milk/MilkRenderer;->с(F)V

    .line 402
    .line 403
    .line 404
    iput-boolean v9, v1, Lcom/maxmpz/milk/MilkRenderer;->n:Z

    .line 405
    .line 406
    :cond_13
    iget-boolean v0, v1, Lcom/maxmpz/milk/MilkRenderer;->q:Z

    .line 407
    .line 408
    if-eqz v0, :cond_16

    .line 409
    .line 410
    iget-boolean v0, v1, Lcom/maxmpz/milk/MilkRenderer;->l:Z

    .line 411
    .line 412
    iget v2, v1, Lcom/maxmpz/milk/MilkRenderer;->m:I

    .line 413
    .line 414
    and-int/lit8 v3, v2, 0x1

    .line 415
    .line 416
    if-eqz v3, :cond_14

    .line 417
    .line 418
    const/4 v7, 0x1

    .line 419
    goto :goto_b

    .line 420
    :cond_14
    const/4 v7, 0x0

    .line 421
    :goto_b
    and-int/2addr v2, v4

    .line 422
    if-eqz v2, :cond_15

    .line 423
    .line 424
    const/4 v2, 0x1

    .line 425
    goto :goto_c

    .line 426
    :cond_15
    const/4 v2, 0x0

    .line 427
    :goto_c
    invoke-virtual {v1, v0, v7, v2}, Lcom/maxmpz/milk/MilkRenderer;->B(ZZZ)V

    .line 428
    .line 429
    .line 430
    iput-boolean v9, v1, Lcom/maxmpz/milk/MilkRenderer;->q:Z

    .line 431
    .line 432
    :cond_16
    return-void
.end method

.method public final Н()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/milk/MilkRenderer;->A()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->y:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->К:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/milk/MilkRenderer;->В()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->x:Landroid/view/Choreographer;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->E:Lׅ/p5;

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->x:Landroid/view/Choreographer;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->E:Lׅ/p5;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->x:Landroid/view/Choreographer;

    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->d:Ljava/lang/Object;

    .line 34
    .line 35
    monitor-enter v0

    .line 36
    :try_start_0
    iget-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->d:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    .line 39
    .line 40
    .line 41
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->v:Lcom/maxmpz/milk/В;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/maxmpz/milk/TempNativeRef;->В()V

    .line 47
    .line 48
    .line 49
    :cond_1
    iput-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->v:Lcom/maxmpz/milk/В;

    .line 50
    .line 51
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->u:Lcom/maxmpz/milk/MilkPresetRef;

    .line 52
    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/maxmpz/milk/TempNativeRef;->В()V

    .line 56
    .line 57
    .line 58
    iput-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->u:Lcom/maxmpz/milk/MilkPresetRef;

    .line 59
    .line 60
    :cond_2
    iget-wide v2, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 61
    .line 62
    const-wide/16 v4, 0x0

    .line 63
    .line 64
    cmp-long v0, v2, v4

    .line 65
    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-static {v2, v3}, Lcom/maxmpz/milk/MilkRenderer;->native_release(J)V

    .line 69
    .line 70
    .line 71
    iput-wide v4, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 72
    .line 73
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->Х:Landroid/view/Surface;

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    iput-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->Х:Landroid/view/Surface;

    .line 78
    .line 79
    :cond_4
    return-void

    .line 80
    :catchall_0
    move-exception v1

    .line 81
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    throw v1
.end method

.method public final О(IZ)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    invoke-static {v0, v1, p2, p1}, Lcom/maxmpz/milk/MilkRenderer;->native_set_milk_mode(JZI)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-virtual {p0, p1}, Lcom/maxmpz/milk/MilkRenderer;->H(Z)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->r:Z

    .line 26
    .line 27
    iput-boolean p2, p0, Lcom/maxmpz/milk/MilkRenderer;->s:Z

    .line 28
    .line 29
    iput p1, p0, Lcom/maxmpz/milk/MilkRenderer;->t:I

    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final Р(Lcom/maxmpz/milk/В;ZII)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-wide v1, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    cmp-long v0, v1, v3

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->К:Z

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const/4 p4, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    :goto_0
    move-wide v5, v3

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    move v7, p4

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-wide v3, p1, Lcom/maxmpz/milk/TempNativeRef;->В:J

    .line 28
    .line 29
    iput-wide v5, p1, Lcom/maxmpz/milk/TempNativeRef;->В:J

    .line 30
    .line 31
    move v5, p2

    .line 32
    move v6, p3

    .line 33
    invoke-static/range {v1 .. v7}, Lcom/maxmpz/milk/MilkRenderer;->native_set_aa(JJZII)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    invoke-virtual {p0, p1}, Lcom/maxmpz/milk/MilkRenderer;->H(Z)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    move v5, p2

    .line 42
    move v6, p3

    .line 43
    iget-object p2, p0, Lcom/maxmpz/milk/MilkRenderer;->v:Lcom/maxmpz/milk/В;

    .line 44
    .line 45
    if-eqz p2, :cond_2

    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/maxmpz/milk/TempNativeRef;->В()V

    .line 48
    .line 49
    .line 50
    :cond_2
    iput-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->v:Lcom/maxmpz/milk/В;

    .line 51
    .line 52
    iput-boolean v5, p0, Lcom/maxmpz/milk/MilkRenderer;->w:Z

    .line 53
    .line 54
    iput v6, p0, Lcom/maxmpz/milk/MilkRenderer;->z:I

    .line 55
    .line 56
    iput p4, p0, Lcom/maxmpz/milk/MilkRenderer;->D:I

    .line 57
    .line 58
    return-void

    .line 59
    :cond_3
    invoke-virtual {p1}, Lcom/maxmpz/milk/TempNativeRef;->В()V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final declared-synchronized С()V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->b:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    const/4 v1, 0x1

    .line 12
    :try_start_2
    iput-boolean v1, p0, Lcom/maxmpz/milk/MilkRenderer;->g:Z

    .line 13
    .line 14
    iget-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->b:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->B:Lׅ/eu0;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v1, v3}, Lcom/maxmpz/milk/MilkRenderer;->d(ZLׅ/du0;)V

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {p0, v2, v3}, Lcom/maxmpz/milk/MilkRenderer;->d(ZLׅ/du0;)V

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->B:Lׅ/eu0;

    .line 33
    .line 34
    const/4 v3, 0x3

    .line 35
    invoke-virtual {v2, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 36
    .line 37
    .line 38
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 39
    :try_start_3
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 40
    .line 41
    invoke-virtual {v0, v3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 46
    .line 47
    .line 48
    const-wide/16 v2, 0x1388

    .line 49
    .line 50
    :try_start_4
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->А:Landroid/os/HandlerThread;

    .line 51
    .line 52
    invoke-virtual {v0, v2, v3}, Ljava/lang/Thread;->join(J)V
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    goto :goto_2

    .line 58
    :catch_0
    move-exception v0

    .line 59
    :try_start_5
    const-string v4, "MilkRenderer"

    .line 60
    .line 61
    const-string v5, ""

    .line 62
    .line 63
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 64
    .line 65
    .line 66
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->A:Landroid/os/HandlerThread;

    .line 67
    .line 68
    if-eqz v0, :cond_1

    .line 69
    .line 70
    iget-object v4, p0, Lcom/maxmpz/milk/MilkRenderer;->А:Landroid/os/HandlerThread;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 71
    .line 72
    if-eq v0, v4, :cond_1

    .line 73
    .line 74
    :try_start_6
    invoke-virtual {v0, v2, v3}, Ljava/lang/Thread;->join(J)V
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catch_1
    move-exception v0

    .line 79
    :try_start_7
    const-string v2, "MilkRenderer"

    .line 80
    .line 81
    const-string v3, ""

    .line 82
    .line 83
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 84
    .line 85
    .line 86
    :cond_1
    :goto_1
    iput-boolean v1, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 87
    .line 88
    monitor-exit p0

    .line 89
    return-void

    .line 90
    :catchall_1
    move-exception v1

    .line 91
    :try_start_8
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 92
    :try_start_9
    throw v1

    .line 93
    :goto_2
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 94
    throw v0
.end method

.method public final Х()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/milk/MilkRenderer;->G:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/maxmpz/milk/MilkRenderer;->native_get_and_reset_cache_save_failed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/milk/MilkRenderer;->K:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const-string v1, "milk_shaders"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lׅ/ww0;->X(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lcom/maxmpz/milk/MilkRenderer;->G:Ljava/lang/String;

    .line 33
    .line 34
    :cond_1
    sget-object v0, Lcom/maxmpz/milk/MilkRenderer;->G:Ljava/lang/String;

    .line 35
    .line 36
    return-object v0
.end method

.method public final о(II)V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p2}, Lcom/maxmpz/milk/MilkRenderer;->native_size_changed(JII)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/maxmpz/milk/MilkRenderer;->Н:I

    .line 13
    .line 14
    iget v1, p0, Lcom/maxmpz/milk/MilkRenderer;->H:I

    .line 15
    .line 16
    if-ne v0, p1, :cond_1

    .line 17
    .line 18
    if-eq v1, p2, :cond_2

    .line 19
    .line 20
    :cond_1
    iput p1, p0, Lcom/maxmpz/milk/MilkRenderer;->Н:I

    .line 21
    .line 22
    iput p2, p0, Lcom/maxmpz/milk/MilkRenderer;->H:I

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget-boolean p1, p0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    iput p1, p0, Lcom/maxmpz/milk/MilkRenderer;->о:I

    .line 34
    .line 35
    iget-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->E:Lׅ/p5;

    .line 36
    .line 37
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    invoke-virtual {p1, v0, v1}, Lׅ/p5;->doFrame(J)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void
.end method

.method public final р()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    iget-object v2, p0, Lcom/maxmpz/milk/MilkRenderer;->Р:Ljava/util/concurrent/atomic/AtomicLong;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    invoke-static {v0, v1, v2, v3}, Lcom/maxmpz/milk/MilkRenderer;->native_set_audio_source_fd_and_serial(JJ)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final с(F)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x0

    .line 10
    iget-object v1, p0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 11
    .line 12
    const/16 v2, 0x11

    .line 13
    .line 14
    invoke-virtual {v1, v2, p1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final у(IZ)V
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    cmp-long v5, v0, v2

    .line 7
    .line 8
    if-eqz v5, :cond_1

    .line 9
    .line 10
    invoke-static {v0, v1, p2, p1}, Lcom/maxmpz/milk/MilkRenderer;->native_fade(JZI)V

    .line 11
    .line 12
    .line 13
    iget-boolean p1, p0, Lcom/maxmpz/milk/MilkRenderer;->К:Z

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v4}, Lcom/maxmpz/milk/MilkRenderer;->H(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    if-gez p1, :cond_2

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    :cond_2
    iput-boolean p2, p0, Lcom/maxmpz/milk/MilkRenderer;->i:Z

    .line 25
    .line 26
    iput p1, p0, Lcom/maxmpz/milk/MilkRenderer;->j:I

    .line 27
    .line 28
    return-void
.end method

.method public final х(Z)V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->К:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->y:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/maxmpz/milk/MilkRenderer;->у:Z

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/milk/MilkRenderer;->В()V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lcom/maxmpz/milk/MilkRenderer;->К:Z

    .line 28
    .line 29
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkRenderer;->X:J

    .line 30
    .line 31
    invoke-static {v0, v1}, Lcom/maxmpz/milk/MilkRenderer;->native_on_resume(J)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/maxmpz/milk/MilkRenderer;->E:Lׅ/p5;

    .line 35
    .line 36
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-virtual {p1, v0, v1}, Lׅ/p5;->doFrame(J)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method
