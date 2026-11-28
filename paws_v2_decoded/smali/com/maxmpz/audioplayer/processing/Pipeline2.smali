.class public final Lcom/maxmpz/audioplayer/processing/Pipeline2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/d51;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/audioplayer/processing/Pipeline2$Companion;
    }
.end annotation


# static fields
.field public static final k:Lcom/maxmpz/audioplayer/processing/Pipeline2$Companion;


# instance fields
.field public final A:Lׅ/g7;

.field public final B:Landroid/content/Context;

.field public C:I

.field public H:J

.field public volatile K:Z

.field public O:I

.field public P:Lׅ/r11;

.field public final X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

.field public a:Z

.field public b:I

.field public c:I

.field public d:Z

.field public final e:Ljava/nio/ByteBuffer;

.field public final f:Ljava/nio/ByteBuffer;

.field public final g:Lׅ/wu0;

.field public h:Lׅ/pz0;

.field public i:Lׅ/m31;

.field private final innerLock:Ljava/lang/Object;

.field public j:Z

.field public o:I

.field public p:Lׅ/r11;

.field public final x:Lׅ/t11;

.field public volatile y:I

.field public О:I

.field public Р:I

.field public С:I

.field public о:I

.field public р:Lׅ/r11;

.field public с:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/processing/Pipeline2$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->k:Lcom/maxmpz/audioplayer/processing/Pipeline2$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/g7;Lׅ/ju;Landroid/os/Looper;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Lcom/maxmpz/widget/StateBus;I)V
    .locals 13

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    const-string v7, "native_build failed res="

    .line 4
    .line 5
    const-string v8, "native_build output failed res="

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->B:Landroid/content/Context;

    .line 11
    .line 12
    move-object v2, p2

    .line 13
    iput-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 16
    .line 17
    new-instance v9, Ljava/lang/Object;

    .line 18
    .line 19
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v9, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    iput v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Р:I

    .line 26
    .line 27
    const/4 v3, -0x1

    .line 28
    iput v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->о:I

    .line 29
    .line 30
    const/16 v3, 0x1388

    .line 31
    .line 32
    iput v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->o:I

    .line 33
    .line 34
    iput v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c:I

    .line 35
    .line 36
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->с:Z

    .line 37
    .line 38
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->a:Z

    .line 39
    .line 40
    sget-object v3, Lׅ/pz0;->Н:Lׅ/pz0;

    .line 41
    .line 42
    iput-object v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h:Lׅ/pz0;

    .line 43
    .line 44
    sget-object v3, Lׅ/m31;->О:Lׅ/m31;

    .line 45
    .line 46
    iput-object v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i:Lׅ/m31;

    .line 47
    .line 48
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->j:Z

    .line 49
    .line 50
    sget-object v2, Lׅ/ty1;->В:Ljava/lang/Class;

    .line 51
    .line 52
    sget v2, Lׅ/ty1;->A:I

    .line 53
    .line 54
    const/4 v3, 0x2

    .line 55
    if-eq v2, v3, :cond_1

    .line 56
    .line 57
    const/4 v3, 0x3

    .line 58
    if-ne v2, v3, :cond_0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :cond_1
    :goto_0
    monitor-enter v9

    .line 68
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 69
    .line 70
    .line 71
    invoke-static {p1}, Lcom/maxmpz/widget/MsgBusHostHelper;->fromContextOrThrow(Landroid/content/Context;)Lׅ/wu0;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    iput-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->g:Lׅ/wu0;

    .line 76
    .line 77
    const/16 v10, 0x10

    .line 78
    .line 79
    invoke-static {v10}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v4, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 88
    .line 89
    .line 90
    iput-object v4, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->e:Ljava/nio/ByteBuffer;

    .line 91
    .line 92
    const/16 v2, 0x44

    .line 93
    .line 94
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v5, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 103
    .line 104
    .line 105
    iput-object v5, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->f:Ljava/nio/ByteBuffer;

    .line 106
    .line 107
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_create()J

    .line 108
    .line 109
    .line 110
    move-result-wide v2

    .line 111
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 112
    .line 113
    const-wide/16 v11, 0x0

    .line 114
    .line 115
    cmp-long v6, v2, v11

    .line 116
    .line 117
    if-eqz v6, :cond_5

    .line 118
    .line 119
    move-object v1, p0

    .line 120
    move/from16 v6, p7

    .line 121
    .line 122
    invoke-direct/range {v1 .. v6}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_build(JLjava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    const/4 v1, -0x2

    .line 127
    if-eq v2, v1, :cond_4

    .line 128
    .line 129
    if-nez v2, :cond_3

    .line 130
    .line 131
    const-string v1, "com.maxmpz.audioplayer/plugin.dspi"

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    if-eqz v1, :cond_2

    .line 138
    .line 139
    new-instance v0, Lׅ/t11;

    .line 140
    .line 141
    iget v2, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 142
    .line 143
    move-object v3, p0

    .line 144
    move-object v1, p1

    .line 145
    move-object/from16 v4, p3

    .line 146
    .line 147
    move-object/from16 v5, p4

    .line 148
    .line 149
    move-object/from16 v6, p5

    .line 150
    .line 151
    move-object/from16 v7, p6

    .line 152
    .line 153
    invoke-direct/range {v0 .. v7}, Lׅ/t11;-><init>(Landroid/content/Context;ILcom/maxmpz/audioplayer/processing/Pipeline2;Lׅ/ju;Landroid/os/Looper;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Lcom/maxmpz/widget/StateBus;)V

    .line 154
    .line 155
    .line 156
    move-object v2, v0

    .line 157
    move-object v0, v6

    .line 158
    iput-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->x:Lׅ/t11;

    .line 159
    .line 160
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A()Lׅ/m31;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    iput-object v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i:Lׅ/m31;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    .line 166
    monitor-exit v9

    .line 167
    invoke-virtual {v2, v3}, Lׅ/t11;->l0(Lׅ/m31;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v10, p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у(ILׅ/d51;)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :catchall_0
    move-exception v0

    .line 175
    goto :goto_1

    .line 176
    :cond_2
    :try_start_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 177
    .line 178
    const-string v2, "Failed to find DSPI=com.maxmpz.audioplayer/plugin.dspi"

    .line 179
    .line 180
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw v0

    .line 184
    :cond_3
    new-instance v0, Ljava/lang/RuntimeException;

    .line 185
    .line 186
    new-instance v3, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    throw v0

    .line 202
    :cond_4
    new-instance v0, Lׅ/nz0;

    .line 203
    .line 204
    new-instance v3, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw v0

    .line 220
    :cond_5
    new-instance v0, Ljava/lang/RuntimeException;

    .line 221
    .line 222
    const-string v2, "native_create() failed"

    .line 223
    .line 224
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 228
    :goto_1
    monitor-exit v9

    .line 229
    throw v0
.end method

.method private final native native_build(JLjava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)I
.end method

.method private final native native_create()J
.end method

.method private final native native_get_int_param(JIII)I
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method

.method private final native native_get_long_param(JIIJ)J
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method

.method private final native native_get_position_ms(JI)I
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method

.method private final native native_get_state(J)I
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method

.method private final native native_pause(JZ)I
.end method

.method private final native native_pause_hard(J)I
.end method

.method private final native native_post_cmd(JII)V
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method

.method private final native native_release(J)I
.end method

.method private final native native_request_open(JLjava/lang/String;I[BIII)I
.end method

.method private final native native_request_reconfigure(J)I
.end method

.method private final native native_resume(JZ)I
.end method

.method private final native native_route_msg(JIIII)Z
.end method

.method private final native native_route_msg(JIIIII)Z
.end method

.method private final native native_route_msg(JIIIIIII)Z
.end method

.method private final native native_route_msg(JIIIIIIII)Z
.end method

.method private final native native_route_msg(JIIIIIIIII)Z
.end method

.method private final native native_route_msg(J[BI)Z
.end method

.method private final native native_route_msg(J[II)Z
.end method

.method private final native native_seek(JIII)V
.end method

.method private final native native_set_end_event_position_ms(JII)V
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method

.method private final native native_sleep_until_java_cmd(J)I
.end method

.method private final native native_stop(JZZ)I
.end method

.method private final native native_test_mode(J)V
.end method


# virtual methods
.method public final A()Lׅ/m31;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 4
    .line 5
    const-wide/16 v3, 0x0

    .line 6
    .line 7
    cmp-long v5, v1, v3

    .line 8
    .line 9
    if-nez v5, :cond_0

    .line 10
    .line 11
    const-string v1, "Pipeline2"

    .line 12
    .line 13
    const-string v2, "!pipeline"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sget-object v1, Lׅ/m31;->О:Lׅ/m31;

    .line 19
    .line 20
    return-object v1

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    iget-object v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->f:Ljava/nio/ByteBuffer;

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 36
    .line 37
    .line 38
    move-result v12

    .line 39
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 40
    .line 41
    .line 42
    move-result v13

    .line 43
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 48
    .line 49
    .line 50
    move-result v11

    .line 51
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 64
    .line 65
    .line 66
    move-result v15

    .line 67
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 68
    .line 69
    .line 70
    move-result v16

    .line 71
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 76
    .line 77
    .line 78
    move-result v20

    .line 79
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getLong()J

    .line 80
    .line 81
    .line 82
    move-result-wide v21

    .line 83
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 84
    .line 85
    .line 86
    move-result v23

    .line 87
    iget-object v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h:Lׅ/pz0;

    .line 88
    .line 89
    iget-object v2, v2, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 90
    .line 91
    iget-object v3, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 92
    .line 93
    invoke-virtual {v3, v2}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)Lׅ/jg0;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    instance-of v3, v2, Lcom/maxmpz/audioplayer/output/athd/AthdPluginService;

    .line 98
    .line 99
    if-eqz v3, :cond_1

    .line 100
    .line 101
    check-cast v2, Lcom/maxmpz/audioplayer/output/athd/AthdPluginService;

    .line 102
    .line 103
    iget-object v3, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->B:Landroid/content/Context;

    .line 104
    .line 105
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/output/athd/AthdPluginService;->у(Landroid/content/Context;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    :goto_0
    move-object v14, v2

    .line 110
    goto :goto_1

    .line 111
    :cond_1
    const/4 v2, 0x0

    .line 112
    goto :goto_0

    .line 113
    :goto_1
    new-instance v3, Lׅ/m31;

    .line 114
    .line 115
    iget-object v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h:Lׅ/pz0;

    .line 116
    .line 117
    move-object/from16 v17, v2

    .line 118
    .line 119
    iget-boolean v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->j:Z

    .line 120
    .line 121
    sget-object v0, Lׅ/w82;->С:Lkotlin/enums/EnumEntries;

    .line 122
    .line 123
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    move-object/from16 v19, v0

    .line 128
    .line 129
    check-cast v19, Lׅ/w82;

    .line 130
    .line 131
    move/from16 v18, v2

    .line 132
    .line 133
    invoke-direct/range {v3 .. v23}, Lׅ/m31;-><init>(JIIIIIIIILjava/lang/String;IILׅ/pz0;ZLׅ/w82;IJI)V

    .line 134
    .line 135
    .line 136
    return-object v3
.end method

.method public final B(Ljava/nio/ByteBuffer;)Z
    .locals 8

    .line 1
    const-string v0, "Failed to queue plugin msg: ret="

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x20

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-ge v1, v2, :cond_0

    .line 11
    .line 12
    const-string v0, "Pipeline2"

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v2, "bad msg.capacity="

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p1, " expected at least=32"

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    return v3

    .line 41
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 42
    .line 43
    monitor-enter v1

    .line 44
    :try_start_0
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 45
    .line 46
    const-wide/16 v6, 0x0

    .line 47
    .line 48
    cmp-long v2, v4, v6

    .line 49
    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    invoke-direct {p0, v4, v5, v2, v6}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(J[BI)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_2

    .line 65
    .line 66
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-ltz v4, :cond_1

    .line 71
    .line 72
    iget-object v5, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 73
    .line 74
    invoke-virtual {v5, v4}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    goto :goto_0

    .line 79
    :catchall_0
    move-exception p1

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    const/4 v4, 0x0

    .line 82
    :goto_0
    const-string v5, "Pipeline2"

    .line 83
    .line 84
    invoke-static {p1}, Lׅ/ww0;->n(Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v6, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v0, " plugin="

    .line 97
    .line 98
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v0, " msg="

    .line 105
    .line 106
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-static {v5, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_2
    monitor-exit v1

    .line 121
    const/4 p1, 0x1

    .line 122
    return p1

    .line 123
    :cond_3
    :try_start_1
    const-string p1, "Pipeline2"

    .line 124
    .line 125
    const-string v0, "failed queueMessage(ByteBuffer msg) - no pipeline yet"

    .line 126
    .line 127
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    .line 129
    .line 130
    :goto_1
    monitor-exit v1

    .line 131
    return v3

    .line 132
    :goto_2
    monitor-exit v1

    .line 133
    throw p1
.end method

.method public final C()I
    .locals 15

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v5, v1, v3

    .line 9
    .line 10
    if-nez v5, :cond_0

    .line 11
    .line 12
    const-string v1, "Pipeline2"

    .line 13
    .line 14
    const-string v2, "no pipeline"

    .line 15
    .line 16
    new-instance v3, Ljava/lang/Exception;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/Exception;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit v0

    .line 25
    const/4 v0, -0x2

    .line 26
    return v0

    .line 27
    :catchall_0
    move-exception v1

    .line 28
    goto/16 :goto_e

    .line 29
    .line 30
    :cond_0
    monitor-exit v0

    .line 31
    :cond_1
    :goto_0
    const/16 v0, 0x14

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    const/16 v2, 0x11

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x1

    .line 38
    const/high16 v7, 0x50000

    .line 39
    .line 40
    const/4 v8, 0x0

    .line 41
    :try_start_1
    iget-wide v9, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 42
    .line 43
    invoke-direct {p0, v9, v10}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_sleep_until_java_cmd(J)I

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    if-eqz v9, :cond_1

    .line 48
    .line 49
    iget-object v10, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 50
    .line 51
    monitor-enter v10

    .line 52
    const/high16 v11, -0x80000000

    .line 53
    .line 54
    and-int/2addr v11, v9

    .line 55
    if-eqz v11, :cond_5

    .line 56
    .line 57
    monitor-exit v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 58
    iput-boolean v6, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->K:Z

    .line 59
    .line 60
    iget-wide v9, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 61
    .line 62
    iget-object v6, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 63
    .line 64
    invoke-virtual {v6, v2, p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у(ILׅ/d51;)V

    .line 65
    .line 66
    .line 67
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->x:Lׅ/t11;

    .line 68
    .line 69
    invoke-virtual {v2}, Lׅ/t11;->t()V

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 73
    .line 74
    monitor-enter v2

    .line 75
    :try_start_2
    iput v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 76
    .line 77
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 78
    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 82
    .line 83
    invoke-virtual {p0, v1, v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Х(II)V

    .line 84
    .line 85
    .line 86
    iput-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :catchall_1
    move-exception v0

    .line 90
    goto :goto_3

    .line 91
    :cond_2
    :goto_1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 92
    .line 93
    if-eqz v1, :cond_3

    .line 94
    .line 95
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 96
    .line 97
    invoke-virtual {p0, v1, v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V

    .line 98
    .line 99
    .line 100
    iput-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 101
    .line 102
    :cond_3
    iput-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P:Lׅ/r11;

    .line 103
    .line 104
    iput-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 105
    .line 106
    invoke-direct {p0, v9, v10}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_release(J)I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    iget v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О:I

    .line 111
    .line 112
    if-ge v3, v1, :cond_4

    .line 113
    .line 114
    move v1, v3

    .line 115
    :cond_4
    iput v5, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 116
    .line 117
    :goto_2
    monitor-exit v2

    .line 118
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 119
    .line 120
    invoke-virtual {v2, v0, p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у(ILׅ/d51;)V

    .line 121
    .line 122
    .line 123
    return v1

    .line 124
    :goto_3
    monitor-exit v2

    .line 125
    throw v0

    .line 126
    :catchall_2
    move-exception v9

    .line 127
    goto/16 :goto_9

    .line 128
    .line 129
    :cond_5
    const/high16 v11, 0x10000000

    .line 130
    .line 131
    and-int/2addr v11, v9

    .line 132
    if-eqz v11, :cond_6

    .line 133
    .line 134
    :try_start_3
    iput-boolean v6, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->j:Z

    .line 135
    .line 136
    iget-wide v11, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 137
    .line 138
    invoke-direct {p0, v11, v12}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_request_reconfigure(J)I

    .line 139
    .line 140
    .line 141
    move-result v11

    .line 142
    if-eqz v11, :cond_6

    .line 143
    .line 144
    const-string v12, "Pipeline2"

    .line 145
    .line 146
    new-instance v13, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    const-string v14, "FAILED native_request_reconfigure res="

    .line 149
    .line 150
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v11

    .line 160
    new-instance v13, Ljava/lang/Exception;

    .line 161
    .line 162
    invoke-direct {v13}, Ljava/lang/Exception;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-static {v12, v11, v13}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 166
    .line 167
    .line 168
    :cond_6
    and-int/lit16 v11, v9, 0x100

    .line 169
    .line 170
    if-eqz v11, :cond_7

    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->x()V

    .line 173
    .line 174
    .line 175
    goto :goto_4

    .line 176
    :catchall_3
    move-exception v9

    .line 177
    goto/16 :goto_8

    .line 178
    .line 179
    :cond_7
    :goto_4
    and-int/lit16 v11, v9, 0x200

    .line 180
    .line 181
    if-eqz v11, :cond_8

    .line 182
    .line 183
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y()V

    .line 184
    .line 185
    .line 186
    :cond_8
    const/high16 v11, 0x8000000

    .line 187
    .line 188
    and-int/2addr v11, v9

    .line 189
    if-eqz v11, :cond_c

    .line 190
    .line 191
    iget-object v11, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 192
    .line 193
    const/4 v12, 0x4

    .line 194
    const/high16 v13, 0x10000

    .line 195
    .line 196
    if-eqz v11, :cond_a

    .line 197
    .line 198
    iget v14, v11, Lׅ/r11;->A:I

    .line 199
    .line 200
    and-int/2addr v14, v13

    .line 201
    if-nez v14, :cond_9

    .line 202
    .line 203
    iget v14, v11, Lׅ/r11;->Н:I

    .line 204
    .line 205
    if-lt v14, v12, :cond_a

    .line 206
    .line 207
    invoke-virtual {p0, v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->q(Lׅ/r11;)V

    .line 208
    .line 209
    .line 210
    goto :goto_5

    .line 211
    :cond_9
    invoke-virtual {p0, v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->n(Lׅ/r11;)V

    .line 212
    .line 213
    .line 214
    :cond_a
    :goto_5
    iget-object v11, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 215
    .line 216
    if-eqz v11, :cond_c

    .line 217
    .line 218
    iget v14, v11, Lׅ/r11;->A:I

    .line 219
    .line 220
    and-int/2addr v13, v14

    .line 221
    if-nez v13, :cond_b

    .line 222
    .line 223
    iget v13, v11, Lׅ/r11;->Н:I

    .line 224
    .line 225
    if-lt v13, v12, :cond_c

    .line 226
    .line 227
    invoke-virtual {p0, v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->q(Lׅ/r11;)V

    .line 228
    .line 229
    .line 230
    goto :goto_6

    .line 231
    :cond_b
    invoke-virtual {p0, v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->n(Lׅ/r11;)V

    .line 232
    .line 233
    .line 234
    :cond_c
    :goto_6
    and-int/lit8 v11, v9, 0xf

    .line 235
    .line 236
    packed-switch v11, :pswitch_data_0

    .line 237
    .line 238
    .line 239
    const-string v9, "Pipeline2"

    .line 240
    .line 241
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 242
    .line 243
    .line 244
    move-result-object v12

    .line 245
    invoke-static {v11, v12}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v11

    .line 249
    iget v12, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 250
    .line 251
    new-instance v13, Ljava/lang/StringBuilder;

    .line 252
    .line 253
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 254
    .line 255
    .line 256
    const-string v14, "bad command received=0x"

    .line 257
    .line 258
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    const-string v11, " stateSafe="

    .line 265
    .line 266
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v11

    .line 276
    invoke-static {v9, v11}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 277
    .line 278
    .line 279
    goto :goto_7

    .line 280
    :pswitch_0
    invoke-virtual {p0, v6}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->К(Z)V

    .line 281
    .line 282
    .line 283
    goto :goto_7

    .line 284
    :pswitch_1
    invoke-virtual {p0, v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->К(Z)V

    .line 285
    .line 286
    .line 287
    goto :goto_7

    .line 288
    :pswitch_2
    invoke-virtual {p0, v9}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X(I)V

    .line 289
    .line 290
    .line 291
    goto :goto_7

    .line 292
    :pswitch_3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->у()V

    .line 293
    .line 294
    .line 295
    :goto_7
    :pswitch_4
    iget-wide v11, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 296
    .line 297
    invoke-direct {p0, v11, v12}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_get_state(J)I

    .line 298
    .line 299
    .line 300
    move-result v9

    .line 301
    iput v9, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 302
    .line 303
    :try_start_4
    monitor-exit v10

    .line 304
    goto/16 :goto_0

    .line 305
    .line 306
    :goto_8
    monitor-exit v10

    .line 307
    throw v9
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 308
    :goto_9
    :try_start_5
    const-string v10, "Pipeline2"

    .line 309
    .line 310
    const-string v11, "Exception in outerLoop"

    .line 311
    .line 312
    invoke-static {v10, v11, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 313
    .line 314
    .line 315
    iput-boolean v6, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->K:Z

    .line 316
    .line 317
    iget-wide v9, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 318
    .line 319
    iget-object v6, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 320
    .line 321
    invoke-virtual {v6, v2, p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у(ILׅ/d51;)V

    .line 322
    .line 323
    .line 324
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->x:Lׅ/t11;

    .line 325
    .line 326
    invoke-virtual {v2}, Lׅ/t11;->t()V

    .line 327
    .line 328
    .line 329
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 330
    .line 331
    monitor-enter v2

    .line 332
    :try_start_6
    iput v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 333
    .line 334
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 335
    .line 336
    if-eqz v1, :cond_d

    .line 337
    .line 338
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 339
    .line 340
    invoke-virtual {p0, v1, v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Х(II)V

    .line 341
    .line 342
    .line 343
    iput-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 344
    .line 345
    goto :goto_a

    .line 346
    :catchall_4
    move-exception v0

    .line 347
    goto :goto_b

    .line 348
    :cond_d
    :goto_a
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 349
    .line 350
    if-eqz v1, :cond_e

    .line 351
    .line 352
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 353
    .line 354
    invoke-virtual {p0, v1, v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V

    .line 355
    .line 356
    .line 357
    iput-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 358
    .line 359
    :cond_e
    iput-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P:Lׅ/r11;

    .line 360
    .line 361
    iput-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 362
    .line 363
    invoke-direct {p0, v9, v10}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_release(J)I

    .line 364
    .line 365
    .line 366
    move-result v1

    .line 367
    iget v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О:I

    .line 368
    .line 369
    if-ge v3, v1, :cond_f

    .line 370
    .line 371
    move v1, v3

    .line 372
    :cond_f
    iput v5, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 373
    .line 374
    goto/16 :goto_2

    .line 375
    .line 376
    :goto_b
    monitor-exit v2

    .line 377
    throw v0

    .line 378
    :catchall_5
    move-exception v9

    .line 379
    iput-boolean v6, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->K:Z

    .line 380
    .line 381
    iget-wide v10, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 382
    .line 383
    iget-object v6, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 384
    .line 385
    invoke-virtual {v6, v2, p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у(ILׅ/d51;)V

    .line 386
    .line 387
    .line 388
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->x:Lׅ/t11;

    .line 389
    .line 390
    invoke-virtual {v2}, Lׅ/t11;->t()V

    .line 391
    .line 392
    .line 393
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 394
    .line 395
    monitor-enter v2

    .line 396
    :try_start_7
    iput v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 397
    .line 398
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 399
    .line 400
    if-eqz v1, :cond_10

    .line 401
    .line 402
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 403
    .line 404
    invoke-virtual {p0, v1, v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Х(II)V

    .line 405
    .line 406
    .line 407
    iput-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 408
    .line 409
    goto :goto_c

    .line 410
    :catchall_6
    move-exception v0

    .line 411
    goto :goto_d

    .line 412
    :cond_10
    :goto_c
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 413
    .line 414
    if-eqz v1, :cond_11

    .line 415
    .line 416
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 417
    .line 418
    invoke-virtual {p0, v1, v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V

    .line 419
    .line 420
    .line 421
    iput-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 422
    .line 423
    :cond_11
    iput-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P:Lׅ/r11;

    .line 424
    .line 425
    iput-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 426
    .line 427
    invoke-direct {p0, v10, v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_release(J)I

    .line 428
    .line 429
    .line 430
    iput v5, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О:I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 431
    .line 432
    monitor-exit v2

    .line 433
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 434
    .line 435
    invoke-virtual {v1, v0, p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у(ILׅ/d51;)V

    .line 436
    .line 437
    .line 438
    throw v9

    .line 439
    :goto_d
    monitor-exit v2

    .line 440
    throw v0

    .line 441
    :goto_e
    monitor-exit v0

    .line 442
    throw v1

    .line 443
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_3
        :pswitch_0
    .end packed-switch
.end method

.method public final H(II)I
    .locals 8

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v5, 0x0

    .line 7
    .line 8
    cmp-long v0, v3, v5

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v5, 0x3

    .line 13
    move-object v2, p0

    .line 14
    move v6, p1

    .line 15
    move v7, p2

    .line 16
    invoke-direct/range {v2 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_get_int_param(JIII)I

    .line 17
    .line 18
    .line 19
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    monitor-exit v1

    .line 21
    return p1

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    move-object p1, v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    monitor-exit v1

    .line 26
    const/high16 p1, -0x80000000

    .line 27
    .line 28
    return p1

    .line 29
    :goto_0
    monitor-exit v1

    .line 30
    throw p1
.end method

.method public final K()I
    .locals 8

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v5, 0x0

    .line 7
    .line 8
    cmp-long v0, v3, v5

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v6, 0x3

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v5, 0x3

    .line 15
    move-object v2, p0

    .line 16
    invoke-direct/range {v2 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_get_int_param(JIII)I

    .line 17
    .line 18
    .line 19
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    monitor-exit v1

    .line 21
    return v0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    monitor-exit v1

    .line 25
    const/4 v0, -0x1

    .line 26
    return v0

    .line 27
    :goto_0
    monitor-exit v1

    .line 28
    throw v0
.end method

.method public final O()Z
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 7
    .line 8
    iget v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 9
    .line 10
    const/4 v4, 0x1

    .line 11
    if-eq v3, v4, :cond_2

    .line 12
    .line 13
    iget v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 14
    .line 15
    const/4 v5, 0x3

    .line 16
    if-eq v3, v5, :cond_1

    .line 17
    .line 18
    iget-object v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P:Lׅ/r11;

    .line 19
    .line 20
    if-nez v3, :cond_2

    .line 21
    .line 22
    const/16 v3, 0x10

    .line 23
    .line 24
    const/16 v5, 0x8

    .line 25
    .line 26
    const/4 v6, 0x2

    .line 27
    const/4 v7, 0x4

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    iget v2, v2, Lׅ/r11;->Н:I

    .line 31
    .line 32
    if-eq v2, v4, :cond_2

    .line 33
    .line 34
    if-eq v2, v7, :cond_2

    .line 35
    .line 36
    if-eq v2, v6, :cond_2

    .line 37
    .line 38
    if-eq v2, v5, :cond_2

    .line 39
    .line 40
    if-eq v2, v3, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    goto :goto_2

    .line 45
    :cond_0
    :goto_0
    if-eqz v1, :cond_1

    .line 46
    .line 47
    iget v1, v1, Lׅ/r11;->Н:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    if-eq v1, v4, :cond_2

    .line 50
    .line 51
    if-eq v1, v7, :cond_2

    .line 52
    .line 53
    if-eq v1, v6, :cond_2

    .line 54
    .line 55
    if-eq v1, v5, :cond_2

    .line 56
    .line 57
    if-ne v1, v3, :cond_1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const/4 v4, 0x0

    .line 61
    :cond_2
    :goto_1
    monitor-exit v0

    .line 62
    return v4

    .line 63
    :goto_2
    monitor-exit v0

    .line 64
    throw v1
.end method

.method public final P()I
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-direct {p0, v0, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_get_state(J)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public final X(I)V
    .locals 8

    .line 1
    and-int/lit8 p1, p1, 0xf

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_5

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->о()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v2, 0x5

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x5

    .line 18
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->с:Z

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x4

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    if-eq p1, v4, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x0

    .line 28
    :goto_0
    const-string v0, "Pipeline2"

    .line 29
    .line 30
    const/4 v5, 0x2

    .line 31
    if-eq p1, v5, :cond_3

    .line 32
    .line 33
    if-eq p1, v4, :cond_3

    .line 34
    .line 35
    if-eq p1, v2, :cond_2

    .line 36
    .line 37
    const-string v1, "IGNORE BAD stateCommand="

    .line 38
    .line 39
    invoke-static {p1, v1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {v0, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 48
    .line 49
    invoke-direct {p0, v1, v2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_pause_hard(J)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    iget-wide v6, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 55
    .line 56
    invoke-direct {p0, v6, v7, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_pause(JZ)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    iput v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 65
    .line 66
    if-nez p1, :cond_4

    .line 67
    .line 68
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 69
    .line 70
    if-ne v1, v5, :cond_4

    .line 71
    .line 72
    iget-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 73
    .line 74
    iget-object p1, p1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 77
    .line 78
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 79
    .line 80
    const/4 v0, 0x3

    .line 81
    const/high16 v1, 0x200000

    .line 82
    .line 83
    invoke-virtual {p1, v0, v1, v3, p0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    const-string v2, "failed to pause ret="

    .line 94
    .line 95
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    :cond_5
    return-void
.end method

.method public final a()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v5, v1, v3

    .line 9
    .line 10
    if-nez v5, :cond_0

    .line 11
    .line 12
    const-string v1, "Pipeline2"

    .line 13
    .line 14
    const-string v2, "no pipeline"

    .line 15
    .line 16
    new-instance v3, Ljava/lang/Exception;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/Exception;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/high16 v3, 0x8000000

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    :try_start_1
    invoke-direct {p0, v1, v2, v3, v4}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_post_cmd(JII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    .line 34
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_0
    monitor-exit v0

    .line 37
    throw v1
.end method

.method public final b(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v5, v1, v3

    .line 9
    .line 10
    if-nez v5, :cond_0

    .line 11
    .line 12
    const-string p1, "Pipeline2"

    .line 13
    .line 14
    const-string v1, "no pipeline"

    .line 15
    .line 16
    new-instance v2, Ljava/lang/Exception;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_1
    iget v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О:I

    .line 29
    .line 30
    if-ge p1, v3, :cond_1

    .line 31
    .line 32
    iput p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->О:I

    .line 33
    .line 34
    :cond_1
    const/high16 p1, -0x80000000

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-direct {p0, v1, v2, p1, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_post_cmd(JII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    .line 39
    .line 40
    monitor-exit v0

    .line 41
    return-void

    .line 42
    :goto_0
    monitor-exit v0

    .line 43
    throw p1
.end method

.method public final c([I)Z
    .locals 10

    .line 1
    const-string v0, "failed queueMessage(int[] msg) - no pipeline yet me="

    .line 2
    .line 3
    const-string v1, "Failed to queue plugin msg: ret="

    .line 4
    .line 5
    array-length v2, p1

    .line 6
    const/16 v3, 0x8

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    if-ge v2, v3, :cond_0

    .line 10
    .line 11
    const-string v0, "Pipeline2"

    .line 12
    .line 13
    array-length p1, p1

    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, "bad msg.length="

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p1, " expected at least=8"

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    return v4

    .line 37
    :cond_0
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 38
    .line 39
    monitor-enter v2

    .line 40
    :try_start_0
    iget-wide v5, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 41
    .line 42
    const-wide/16 v7, 0x0

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    cmp-long v9, v5, v7

    .line 46
    .line 47
    if-eqz v9, :cond_3

    .line 48
    .line 49
    array-length v0, p1

    .line 50
    invoke-direct {p0, v5, v6, p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(J[II)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    aget v4, p1, v3

    .line 57
    .line 58
    if-ltz v4, :cond_1

    .line 59
    .line 60
    iget-object v5, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 61
    .line 62
    invoke-virtual {v5, v4}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    goto :goto_0

    .line 67
    :catchall_0
    move-exception p1

    .line 68
    goto :goto_2

    .line 69
    :cond_1
    const/4 v4, 0x0

    .line 70
    :goto_0
    const-string v5, "Pipeline2"

    .line 71
    .line 72
    invoke-static {p1}, Lׅ/ww0;->q([I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance v6, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v0, " plugin="

    .line 85
    .line 86
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v0, " msg="

    .line 93
    .line 94
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {v5, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_2
    monitor-exit v2

    .line 109
    return v4

    .line 110
    :cond_3
    :try_start_1
    const-string p1, "Pipeline2"

    .line 111
    .line 112
    new-instance v1, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    new-instance v1, Ljava/lang/Exception;

    .line 125
    .line 126
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-static {p1, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 130
    .line 131
    .line 132
    :goto_1
    monitor-exit v2

    .line 133
    return v3

    .line 134
    :goto_2
    monitor-exit v2

    .line 135
    throw p1
.end method

.method public final callbackOnConfigRequired()[B
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->d:Lׅ/t01;

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/t01;->В()Lׅ/pz0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 14
    .line 15
    monitor-enter v1

    .line 16
    :try_start_0
    iput-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h:Lׅ/pz0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit v1

    .line 19
    iget-object v0, v0, Lׅ/pz0;->A:[B

    .line 20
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

.method public final callbackOnDecoderClosed(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x2

    .line 5
    if-ne p2, v1, :cond_0

    .line 6
    .line 7
    const/high16 p2, 0x30000

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/high16 p2, 0x20000

    .line 11
    .line 12
    :goto_0
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iput v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 17
    .line 18
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget v1, v1, Lׅ/r11;->K:I

    .line 23
    .line 24
    if-ne v1, p1, :cond_1

    .line 25
    .line 26
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->j(II)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_2

    .line 34
    :cond_1
    iget-object p2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 35
    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    iget p2, p2, Lׅ/r11;->K:I

    .line 39
    .line 40
    if-ne p2, p1, :cond_2

    .line 41
    .line 42
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 43
    .line 44
    const/high16 p2, 0x40000

    .line 45
    .line 46
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Х(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_1
    monitor-exit v0

    .line 50
    return-void

    .line 51
    :goto_2
    monitor-exit v0

    .line 52
    throw p1
.end method

.method public final callbackOnDecoderOpenFailed(II)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter p2

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v0, v0, Lׅ/r11;->K:I

    .line 9
    .line 10
    if-ne v0, p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 17
    .line 18
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 19
    .line 20
    const/high16 v0, 0x40000

    .line 21
    .line 22
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Х(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    monitor-exit p2

    .line 29
    return-void

    .line 30
    :goto_1
    monitor-exit p2

    .line 31
    throw p1
.end method

.method public final callbackOnDecoderOpened(IIIJIIIIILjava/lang/String;IZIFFFF)V
    .locals 25

    move-object/from16 v1, p0

    move/from16 v0, p1

    .line 1
    const-string v2, "callbackOnDecoderOpened no pending track for serial="

    iget-object v3, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    move/from16 v4, p10

    invoke-virtual {v3, v4}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/b51;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    .line 2
    iget-object v5, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->B:Landroid/content/Context;

    invoke-virtual {v3, v5}, Lׅ/b51;->В(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    .line 3
    iget-object v3, v3, Lׅ/b51;->B:Ljava/lang/String;

    move-object v15, v3

    move-object v14, v5

    goto :goto_0

    :cond_0
    move-object v14, v4

    move-object v15, v14

    .line 4
    :goto_0
    iget-object v3, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    monitor-enter v3

    .line 5
    :try_start_0
    iget-object v5, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    if-eqz v5, :cond_6

    .line 6
    iget v6, v5, Lׅ/r11;->K:I

    if-eq v6, v0, :cond_1

    goto/16 :goto_2

    .line 7
    :cond_1
    iget-object v0, v5, Lׅ/r11;->В:Lׅ/q11;

    .line 8
    iget-object v6, v0, Lׅ/q11;->В:Lׅ/m22;

    .line 9
    iget v0, v6, Lׅ/m22;->M:I

    const/4 v13, 0x0

    move/from16 v11, p2

    move/from16 v12, p3

    move/from16 v10, p6

    move/from16 v9, p7

    move/from16 v7, p8

    move/from16 v8, p9

    move-object/from16 v16, p11

    move/from16 v17, p12

    move/from16 v18, p13

    move/from16 v19, p14

    move/from16 v20, p15

    move/from16 v21, p16

    move/from16 v22, p17

    move/from16 v23, p18

    move/from16 v24, v0

    .line 10
    invoke-virtual/range {v6 .. v24}, Lׅ/m22;->A(IIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIFFFFI)V

    .line 11
    iget v0, v5, Lׅ/r11;->A:I

    const/high16 v2, 0x10000

    and-int/2addr v0, v2

    if-nez v0, :cond_2

    move/from16 v0, p13

    .line 12
    iput-boolean v0, v5, Lׅ/r11;->H:Z

    move/from16 v11, p2

    .line 13
    iput v11, v5, Lׅ/r11;->х:I

    .line 14
    invoke-virtual {v1, v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->q(Lׅ/r11;)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    .line 15
    :cond_2
    :goto_1
    iget-object v0, v5, Lׅ/r11;->К:Lׅ/m22;

    if-eqz v0, :cond_3

    .line 16
    iget v2, v5, Lׅ/r11;->K:I

    .line 17
    invoke-virtual {v1, v2, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->l(ILׅ/m22;)V

    .line 18
    :cond_3
    iget v0, v5, Lׅ/r11;->Н:I

    const/4 v2, 0x4

    .line 19
    iput v2, v5, Lׅ/r11;->Н:I

    .line 20
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    move-result v2

    iput v2, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    const/4 v2, 0x2

    if-ne v0, v2, :cond_5

    .line 21
    iget-object v0, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    if-eqz v0, :cond_4

    .line 22
    iget v0, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    const/high16 v2, 0x30000

    invoke-virtual {v1, v0, v2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V

    .line 23
    :cond_4
    iget-object v0, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    iput-object v0, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 24
    iput-object v4, v1, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 25
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    :cond_5
    monitor-exit v3

    return-void

    .line 27
    :cond_6
    :goto_2
    :try_start_1
    const-string v4, "Pipeline2"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", ignoring"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    monitor-exit v3

    return-void

    :goto_3
    monitor-exit v3

    throw v0
.end method

.method public final callbackOnDspTrackEnded(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    iput v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget v1, v1, Lׅ/r11;->K:I

    .line 15
    .line 16
    if-ne v1, p1, :cond_0

    .line 17
    .line 18
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 19
    .line 20
    const/high16 v1, 0x30000

    .line 21
    .line 22
    invoke-virtual {p0, p1, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    monitor-exit v0

    .line 29
    return-void

    .line 30
    :goto_1
    monitor-exit v0

    .line 31
    throw p1
.end method

.method public final callbackOnDspTrackStarted(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    iput v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 11
    .line 12
    if-eqz v1, :cond_4

    .line 13
    .line 14
    iget v2, v1, Lׅ/r11;->K:I

    .line 15
    .line 16
    if-eq v2, p1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object p1, v1, Lׅ/r11;->В:Lׅ/q11;

    .line 20
    .line 21
    if-lez p2, :cond_1

    .line 22
    .line 23
    iget-object p1, p1, Lׅ/q11;->В:Lׅ/m22;

    .line 24
    .line 25
    iput p2, p1, Lׅ/m22;->U:I

    .line 26
    .line 27
    :cond_1
    iget p1, v1, Lׅ/r11;->Н:I

    .line 28
    .line 29
    const/4 p2, 0x4

    .line 30
    if-eq p1, p2, :cond_2

    .line 31
    .line 32
    const/4 p1, 0x2

    .line 33
    iput p1, v1, Lׅ/r11;->Н:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    iget-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 39
    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 43
    .line 44
    const/high16 p2, 0x30000

    .line 45
    .line 46
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V

    .line 47
    .line 48
    .line 49
    :cond_3
    iget-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 50
    .line 51
    iput-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    iput-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    :goto_0
    monitor-exit v0

    .line 60
    return-void

    .line 61
    :cond_4
    :goto_1
    monitor-exit v0

    .line 62
    return-void

    .line 63
    :goto_2
    monitor-exit v0

    .line 64
    throw p1
.end method

.method public final callbackOnEnded(I)V
    .locals 13

    .line 1
    const-string v0, "callbackOnEnded pendingEnd="

    .line 2
    .line 3
    const-string v1, "callbackOnEnded pendingEnd="

    .line 4
    .line 5
    const-string v2, "callbackOnEnded pendingEnd="

    .line 6
    .line 7
    iget-object v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v3

    .line 10
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    iput v4, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 15
    .line 16
    iget-object v4, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 17
    .line 18
    iget-object v5, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 19
    .line 20
    const/16 v6, 0x8

    .line 21
    .line 22
    const/4 v7, 0x4

    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v9, 0x1

    .line 25
    if-eq p1, v6, :cond_3

    .line 26
    .line 27
    const/16 v6, 0x20

    .line 28
    .line 29
    if-eq p1, v6, :cond_3

    .line 30
    .line 31
    if-eq p1, v7, :cond_3

    .line 32
    .line 33
    if-ne p1, v9, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x2

    .line 37
    if-ne p1, v0, :cond_1

    .line 38
    .line 39
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 40
    .line 41
    if-ne p1, v0, :cond_8

    .line 42
    .line 43
    iget-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 44
    .line 45
    iget-object p1, p1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 48
    .line 49
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 50
    .line 51
    const/4 v0, 0x3

    .line 52
    const/high16 v1, 0x600000

    .line 53
    .line 54
    invoke-virtual {p1, v0, v1, v8, p0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_5

    .line 62
    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto/16 :goto_6

    .line 65
    .line 66
    :cond_1
    const/16 v0, 0x10

    .line 67
    .line 68
    if-ne p1, v0, :cond_8

    .line 69
    .line 70
    if-eqz v4, :cond_8

    .line 71
    .line 72
    iget p1, v4, Lׅ/r11;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    const/high16 v0, 0x40000

    .line 75
    .line 76
    and-int/2addr v0, p1

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    const/high16 v0, 0x10000

    .line 80
    .line 81
    and-int/2addr p1, v0

    .line 82
    if-nez p1, :cond_2

    .line 83
    .line 84
    monitor-exit v3

    .line 85
    return-void

    .line 86
    :cond_2
    :try_start_1
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 87
    .line 88
    const v0, 0x22000

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->j(II)V

    .line 92
    .line 93
    .line 94
    goto/16 :goto_5

    .line 95
    .line 96
    :cond_3
    :goto_0
    if-eq p1, v7, :cond_4

    .line 97
    .line 98
    iget v6, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 99
    .line 100
    if-ne v6, v9, :cond_4

    .line 101
    .line 102
    const/4 v6, 0x1

    .line 103
    goto :goto_1

    .line 104
    :cond_4
    const/4 v6, 0x0

    .line 105
    :goto_1
    const/high16 v7, 0x50000

    .line 106
    .line 107
    if-eqz v5, :cond_6

    .line 108
    .line 109
    const-string v10, "Pipeline2"

    .line 110
    .line 111
    iget v11, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 112
    .line 113
    new-instance v12, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v12, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v2, " tryAutoAdvance="

    .line 122
    .line 123
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v2, " stateSafe="

    .line 130
    .line 131
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v2, " still has mPending="

    .line 138
    .line 139
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v2, " current="

    .line 146
    .line 147
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-static {v10, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    iget v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 161
    .line 162
    if-eqz v6, :cond_5

    .line 163
    .line 164
    const/high16 v5, 0x20000

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_5
    const/high16 v5, 0x50000

    .line 168
    .line 169
    :goto_2
    invoke-virtual {p0, v2, v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Х(II)V

    .line 170
    .line 171
    .line 172
    move v2, v6

    .line 173
    const/4 v6, 0x0

    .line 174
    goto :goto_3

    .line 175
    :cond_6
    const/4 v2, 0x0

    .line 176
    :goto_3
    if-eqz v4, :cond_7

    .line 177
    .line 178
    const-string v5, "Pipeline2"

    .line 179
    .line 180
    new-instance v10, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    invoke-direct {v10, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v10, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string v1, " tryAutoAdvance="

    .line 189
    .line 190
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    const-string v1, " still has current="

    .line 197
    .line 198
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-static {v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 209
    .line 210
    .line 211
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 212
    .line 213
    invoke-virtual {p0, v1, v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V

    .line 214
    .line 215
    .line 216
    if-eqz v6, :cond_7

    .line 217
    .line 218
    goto :goto_4

    .line 219
    :cond_7
    move v9, v2

    .line 220
    :goto_4
    if-nez v9, :cond_8

    .line 221
    .line 222
    const-string v1, "Pipeline2"

    .line 223
    .line 224
    new-instance v2, Ljava/lang/StringBuilder;

    .line 225
    .line 226
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    const-string v0, " !endedWithAutoAdvance =>sendOnPipelineStoppedEvent"

    .line 233
    .line 234
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 242
    .line 243
    .line 244
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 245
    .line 246
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 249
    .line 250
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 251
    .line 252
    const/4 v1, 0x6

    .line 253
    invoke-virtual {v0, v1, p1, v8}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 258
    .line 259
    .line 260
    :cond_8
    :goto_5
    monitor-exit v3

    .line 261
    return-void

    .line 262
    :goto_6
    monitor-exit v3

    .line 263
    throw p1
.end method

.method public final callbackOnErrorMsg(ILjava/lang/String;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 11
    .line 12
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 17
    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {v0, v1, p1, v2, p2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    :goto_0
    const-string p2, "!msg pluginID="

    .line 30
    .line 31
    invoke-static {p1, p2}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string p2, "Pipeline2"

    .line 36
    .line 37
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final callbackOnMsg(III)Z
    .locals 4

    .line 25
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 26
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->К(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    move-result-object v1

    if-nez v1, :cond_0

    .line 27
    const-string p2, "NativePluginManager"

    const-string p3, "!plugin for pluginID="

    .line 28
    invoke-static {p1, p3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 29
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)Lׅ/jg0;

    move-result-object p1

    if-nez p1, :cond_1

    .line 31
    const-string p1, "NativePluginManager"

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "!service for plugin="

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 32
    invoke-static {p1, p2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 33
    :cond_1
    iget v0, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    const/high16 v1, -0x80000000

    and-int/2addr v0, v1

    if-eqz v0, :cond_2

    .line 34
    monitor-enter p1

    .line 35
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    const-string v0, "InternalPluginService"

    const-string v1, "unhandled msg="

    const-string v2, " param="

    const-string v3, " me="

    .line 37
    invoke-static {p2, p3, v1, v2, v3}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    .line 38
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 39
    invoke-static {v0, p2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    monitor-exit p1

    :goto_0
    const/4 p1, 0x0

    return p1

    :catchall_0
    move-exception p2

    .line 40
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2

    .line 41
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "TODO"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final callbackOnMsg(IIII)Z
    .locals 4

    .line 52
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 53
    iget-object v1, v1, Lׅ/g7;->X:Ljava/lang/Object;

    check-cast v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 54
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->К(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    .line 55
    const-string p2, "NativePluginManager"

    const-string p3, "!plugin for pluginID="

    .line 56
    invoke-static {p1, p3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 57
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    return v3

    .line 58
    :cond_0
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)Lׅ/jg0;

    move-result-object p1

    if-nez p1, :cond_1

    .line 59
    const-string p1, "NativePluginManager"

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "!service for plugin="

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 60
    invoke-static {p1, p2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    return v3

    .line 61
    :cond_1
    iget v0, v2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    const/high16 v2, -0x80000000

    and-int/2addr v0, v2

    if-eqz v0, :cond_2

    .line 62
    monitor-enter p1

    .line 63
    :try_start_0
    invoke-virtual {p1, p2, p3, p4, v1}, Lׅ/jg0;->X(IIILׅ/d51;)Z

    move-result p2

    monitor-exit p1

    return p2

    :catchall_0
    move-exception p2

    .line 64
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2

    .line 65
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "TODO"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final callbackOnMsg(II[B)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 2
    iget-object v1, v1, Lׅ/g7;->X:Ljava/lang/Object;

    check-cast v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 3
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->К(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    .line 4
    const-string p2, "NativePluginManager"

    const-string p3, "no plugin for pluginID="

    .line 5
    invoke-static {p1, p3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 6
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    return v3

    .line 7
    :cond_0
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)Lׅ/jg0;

    move-result-object v0

    if-nez v0, :cond_1

    .line 8
    const-string p2, "NativePluginManager"

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "no service for pluginID="

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " plugin="

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 9
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    return v3

    .line 10
    :cond_1
    iget p1, v2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    const/high16 v2, -0x80000000

    and-int/2addr p1, v2

    if-eqz p1, :cond_2

    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    invoke-virtual {v0, p2, p3, v1}, Lׅ/jg0;->x(I[BLׅ/d51;)Z

    move-result p1

    monitor-exit v0

    return p1

    :catchall_0
    move-exception p1

    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 14
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "TODO"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final callbackOnMsgBusMsg(IIIILjava/lang/Object;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->g:Lׅ/wu0;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lׅ/wu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1, p2, p3, p4, p5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public final callbackOnReconfigureDone()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A()Lׅ/m31;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iput-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i:Lׅ/m31;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->x:Lׅ/t11;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lׅ/t11;->l0(Lׅ/m31;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 17
    .line 18
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->j:Z

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    const/16 v2, 0x13

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/16 v2, 0x12

    .line 26
    .line 27
    :goto_0
    invoke-virtual {v0, v2, p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у(ILׅ/d51;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 31
    .line 32
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 37
    .line 38
    const/4 v2, 0x7

    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-virtual {v0, v2, v3, v3, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 45
    .line 46
    .line 47
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->j:Z

    .line 48
    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception v1

    .line 51
    monitor-exit v0

    .line 52
    throw v1
.end method

.method public final callbackOnSeeked()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    iput v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 17
    .line 18
    iget-object v1, v1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 21
    .line 22
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    invoke-virtual {v1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance v1, Ljava/lang/RuntimeException;

    .line 34
    .line 35
    const-string v2, "!current"

    .line 36
    .line 37
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    :cond_1
    :goto_0
    monitor-exit v0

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

.method public final d(IZ)V
    .locals 10

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget v3, v0, Lׅ/r11;->K:I

    .line 11
    .line 12
    if-ne v3, p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    move-object p1, v0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget v0, v2, Lׅ/r11;->K:I

    .line 21
    .line 22
    if-ne v0, p1, :cond_1

    .line 23
    .line 24
    move-object v0, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    if-eqz v0, :cond_3

    .line 28
    .line 29
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 30
    .line 31
    const/4 v6, 0x2

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    move-object v2, p0

    .line 35
    move v8, p1

    .line 36
    move v9, p2

    .line 37
    invoke-direct/range {v2 .. v9}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIIII)Z

    .line 38
    .line 39
    .line 40
    if-eqz v9, :cond_2

    .line 41
    .line 42
    iget p1, v0, Lׅ/r11;->A:I

    .line 43
    .line 44
    const/high16 p2, 0x40000

    .line 45
    .line 46
    or-int/2addr p1, p2

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget p1, v0, Lׅ/r11;->A:I

    .line 49
    .line 50
    const p2, -0x40001

    .line 51
    .line 52
    .line 53
    and-int/2addr p1, p2

    .line 54
    :goto_1
    iget p2, v0, Lׅ/r11;->A:I

    .line 55
    .line 56
    if-eq p1, p2, :cond_3

    .line 57
    .line 58
    iput p1, v0, Lׅ/r11;->A:I

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    :cond_3
    monitor-exit v1

    .line 64
    return-void

    .line 65
    :goto_2
    monitor-exit v1

    .line 66
    throw p1
.end method

.method public final e(Lׅ/q11;Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIIIIZ[BLׅ/m22;)V
    .locals 14

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter v1

    .line 12
    :try_start_0
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 13
    .line 14
    const-wide/16 v4, 0x0

    .line 15
    .line 16
    cmp-long v0, v2, v4

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const-string p1, "Pipeline2"

    .line 21
    .line 22
    const-string v0, "no pipeline"

    .line 23
    .line 24
    new-instance v2, Ljava/lang/Exception;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    monitor-exit v1

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    move-object p1, v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P:Lׅ/r11;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 42
    .line 43
    const/high16 v3, 0x30000

    .line 44
    .line 45
    invoke-virtual {p0, v0, v2, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i(Lׅ/r11;II)V

    .line 46
    .line 47
    .line 48
    :cond_1
    new-instance v2, Lׅ/r11;

    .line 49
    .line 50
    move-object v3, p1

    .line 51
    move-object/from16 v4, p2

    .line 52
    .line 53
    move-object/from16 v5, p3

    .line 54
    .line 55
    move/from16 v6, p4

    .line 56
    .line 57
    move/from16 v7, p5

    .line 58
    .line 59
    move/from16 v8, p6

    .line 60
    .line 61
    move/from16 v9, p7

    .line 62
    .line 63
    move/from16 v10, p8

    .line 64
    .line 65
    move/from16 v11, p9

    .line 66
    .line 67
    move-object/from16 v12, p10

    .line 68
    .line 69
    move-object/from16 v13, p11

    .line 70
    .line 71
    invoke-direct/range {v2 .. v13}, Lׅ/r11;-><init>(Lׅ/q11;Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIIIIZ[BLׅ/m22;)V

    .line 72
    .line 73
    .line 74
    iput-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P:Lׅ/r11;

    .line 75
    .line 76
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 77
    .line 78
    const/16 p1, 0x100

    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    invoke-direct {p0, v2, v3, p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_post_cmd(JII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    .line 83
    .line 84
    monitor-exit v1

    .line 85
    return-void

    .line 86
    :goto_0
    monitor-exit v1

    .line 87
    throw p1

    .line 88
    :cond_2
    const-string p1, "path"

    .line 89
    .line 90
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 91
    .line 92
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw v0
.end method

.method public final f()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    cmp-long v6, v1, v3

    .line 10
    .line 11
    if-nez v6, :cond_0

    .line 12
    .line 13
    const-string v1, "Pipeline2"

    .line 14
    .line 15
    const-string v2, "no pipeline"

    .line 16
    .line 17
    new-instance v3, Ljava/lang/Exception;

    .line 18
    .line 19
    invoke-direct {v3}, Ljava/lang/Exception;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    monitor-exit v0

    .line 26
    return v5

    .line 27
    :catchall_0
    move-exception v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/high16 v3, 0x10000000

    .line 30
    .line 31
    :try_start_1
    invoke-direct {p0, v1, v2, v3, v5}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_post_cmd(JII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    .line 34
    monitor-exit v0

    .line 35
    const/4 v0, 0x1

    .line 36
    return v0

    .line 37
    :goto_0
    monitor-exit v0

    .line 38
    throw v1
.end method

.method public final g(IZ)V
    .locals 8

    .line 1
    const-string v0, "requestSeek FAIL as bad state="

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-object v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 7
    .line 8
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 9
    .line 10
    const-wide/16 v5, 0x0

    .line 11
    .line 12
    cmp-long v7, v3, v5

    .line 13
    .line 14
    if-nez v7, :cond_0

    .line 15
    .line 16
    const-string p1, "Pipeline2"

    .line 17
    .line 18
    const-string p2, "no pipeline"

    .line 19
    .line 20
    new-instance v0, Ljava/lang/Exception;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-static {p1, p2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    monitor-exit v1

    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    :try_start_1
    iget v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 33
    .line 34
    const/4 v4, 0x3

    .line 35
    if-eq v3, v4, :cond_3

    .line 36
    .line 37
    iget v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 38
    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iget v0, v2, Lׅ/r11;->A:I

    .line 45
    .line 46
    const/high16 v2, 0x20000

    .line 47
    .line 48
    and-int/2addr v0, v2

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    const-string p1, "Pipeline2"

    .line 52
    .line 53
    const-string p2, "requestSeek FAIL as stream"

    .line 54
    .line 55
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    .line 57
    .line 58
    monitor-exit v1

    .line 59
    return-void

    .line 60
    :cond_2
    :try_start_2
    iput p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->b:I

    .line 61
    .line 62
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->d:Z

    .line 63
    .line 64
    iget-wide p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 65
    .line 66
    const/16 v0, 0x200

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    invoke-direct {p0, p1, p2, v0, v2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_post_cmd(JII)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    .line 71
    .line 72
    monitor-exit v1

    .line 73
    return-void

    .line 74
    :cond_3
    :goto_0
    :try_start_3
    const-string p1, "Pipeline2"

    .line 75
    .line 76
    iget p2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 77
    .line 78
    new-instance v3, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string p2, " or session is null, session="

    .line 87
    .line 88
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 99
    .line 100
    .line 101
    monitor-exit v1

    .line 102
    return-void

    .line 103
    :goto_1
    monitor-exit v1

    .line 104
    throw p1
.end method

.method public final h(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v5, v1, v3

    .line 9
    .line 10
    if-nez v5, :cond_0

    .line 11
    .line 12
    const-string p1, "Pipeline2"

    .line 13
    .line 14
    const-string v1, "no pipeline"

    .line 15
    .line 16
    new-instance v2, Ljava/lang/Exception;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/16 v3, 0xf

    .line 29
    .line 30
    and-int/2addr p1, v3

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    :try_start_1
    invoke-direct {p0, v1, v2, p1, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_post_cmd(JII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    .line 35
    .line 36
    monitor-exit v0

    .line 37
    return-void

    .line 38
    :cond_1
    :try_start_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 39
    .line 40
    const-string v1, "stateCommand=0"

    .line 41
    .line 42
    invoke-direct {p1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 46
    :goto_0
    monitor-exit v0

    .line 47
    throw p1
.end method

.method public final i(Lׅ/r11;II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x20

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iput v1, p1, Lׅ/r11;->Н:I

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iput v1, p1, Lׅ/r11;->Н:I

    .line 23
    .line 24
    :cond_1
    :goto_0
    iget-object p1, p1, Lׅ/r11;->В:Lׅ/q11;

    .line 25
    .line 26
    or-int/2addr p2, p3

    .line 27
    iget-object p3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 28
    .line 29
    iget-object p3, p3, Lׅ/g7;->A:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 32
    .line 33
    iget-object p3, p3, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 34
    .line 35
    const/4 v0, 0x5

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-virtual {p3, v0, p2, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final j(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, v0, Lׅ/r11;->K:I

    .line 6
    .line 7
    if-gtz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v1, 0x10

    .line 11
    .line 12
    iput v1, v0, Lׅ/r11;->Н:I

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/r11;->В:Lׅ/q11;

    .line 15
    .line 16
    or-int/2addr p1, p2

    .line 17
    iget-object p2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 18
    .line 19
    iget-object p2, p2, Lׅ/g7;->A:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 22
    .line 23
    iget-object p2, p2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {p2, v1, p1, v2, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string p2, "sendOnTrackEndingEvent IGNORE !current="

    .line 38
    .line 39
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string p2, "Pipeline2"

    .line 50
    .line 51
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final k()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "sendOnTrackStartedEvent IGNORE !current="

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "Pipeline2"

    .line 20
    .line 21
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const/16 v1, 0x8

    .line 26
    .line 27
    iput v1, v0, Lׅ/r11;->Н:I

    .line 28
    .line 29
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 30
    .line 31
    iget-object v2, v0, Lׅ/r11;->В:Lׅ/q11;

    .line 32
    .line 33
    iget v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 34
    .line 35
    iget v0, v0, Lׅ/r11;->K:I

    .line 36
    .line 37
    iget-object v1, v1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 40
    .line 41
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    invoke-virtual {v1, v4, v3, v0, v2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final l(ILׅ/m22;)V
    .locals 12

    .line 1
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 2
    .line 3
    const-wide/16 v3, 0x0

    .line 4
    .line 5
    cmp-long v0, v1, v3

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v7, p2, Lׅ/m22;->N:I

    .line 10
    .line 11
    iget v0, p2, Lׅ/m22;->S:F

    .line 12
    .line 13
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    iget v0, p2, Lׅ/m22;->T:F

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 20
    .line 21
    .line 22
    move-result v9

    .line 23
    iget v0, p2, Lׅ/m22;->Q:F

    .line 24
    .line 25
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    iget p2, p2, Lׅ/m22;->R:F

    .line 30
    .line 31
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 32
    .line 33
    .line 34
    move-result v11

    .line 35
    const/4 v3, 0x2

    .line 36
    const/16 v4, 0x102

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    move-object v0, p0

    .line 40
    move v6, p1

    .line 41
    invoke-direct/range {v0 .. v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIIIIIIII)Z

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final m(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    if-ge p1, v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iput p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit v0

    .line 18
    throw p1

    .line 19
    :cond_0
    const-string v0, "value="

    .line 20
    .line 21
    invoke-static {p1, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public final n(Lׅ/r11;)V
    .locals 5

    .line 1
    iget v0, p1, Lׅ/r11;->Х:I

    .line 2
    .line 3
    iget-boolean v1, p1, Lׅ/r11;->y:Z

    .line 4
    .line 5
    iget v2, p1, Lׅ/r11;->х:I

    .line 6
    .line 7
    add-int/2addr v0, v2

    .line 8
    iget v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С:I

    .line 9
    .line 10
    const/4 v3, 0x2

    .line 11
    const/4 v4, 0x1

    .line 12
    if-eq v2, v3, :cond_1

    .line 13
    .line 14
    const/4 v3, 0x3

    .line 15
    if-ne v2, v3, :cond_0

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 23
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->o()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    iget-boolean v2, p1, Lׅ/r11;->Р:Z

    .line 33
    .line 34
    xor-int/2addr v2, v4

    .line 35
    invoke-virtual {p0, v0, v4, v2, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->А(IZZZ)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    :goto_2
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 40
    .line 41
    iget p1, p1, Lׅ/r11;->K:I

    .line 42
    .line 43
    invoke-direct {p0, v1, v2, p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_set_end_event_position_ms(JII)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final o()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i:Lׅ/m31;

    .line 2
    .line 3
    iget-wide v0, v0, Lׅ/m31;->В:J

    .line 4
    .line 5
    const-wide/32 v2, 0x8000000

    .line 6
    .line 7
    .line 8
    and-long/2addr v0, v2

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
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final p()Lׅ/pz0;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->h:Lׅ/pz0;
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

.method public final q(Lׅ/r11;)V
    .locals 4

    .line 1
    iget v0, p1, Lׅ/r11;->A:I

    .line 2
    .line 3
    const/high16 v1, 0x40000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget v1, p1, Lׅ/r11;->х:I

    .line 12
    .line 13
    iget-boolean v2, p1, Lׅ/r11;->H:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lׅ/r11;->y:Z

    .line 16
    .line 17
    invoke-virtual {p0, v1, v2, v0, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->А(IZZZ)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget v1, p1, Lׅ/r11;->х:I

    .line 22
    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 26
    .line 27
    iget p1, p1, Lׅ/r11;->K:I

    .line 28
    .line 29
    invoke-direct {p0, v1, v2, p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_set_end_event_position_ms(JII)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public final r(IIIII)V
    .locals 10

    .line 1
    iget-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v8

    .line 4
    :try_start_0
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    cmp-long v0, v2, v4

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->о()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x14

    .line 19
    .line 20
    const/16 v7, 0x14

    .line 21
    .line 22
    const/16 v9, 0x14

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v7, p1

    .line 26
    move v0, p2

    .line 27
    move v9, p3

    .line 28
    :goto_0
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    const/16 v6, 0x1000

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    move-object v1, p0

    .line 35
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 36
    .line 37
    .line 38
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 39
    .line 40
    const/4 v5, 0x4

    .line 41
    const/16 v6, 0x1000

    .line 42
    .line 43
    const/4 v4, 0x2

    .line 44
    move-object v1, p0

    .line 45
    move v7, v0

    .line 46
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 47
    .line 48
    .line 49
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 50
    .line 51
    const/4 v5, 0x2

    .line 52
    const/16 v6, 0x1000

    .line 53
    .line 54
    const/4 v4, 0x2

    .line 55
    move-object v1, p0

    .line 56
    move v7, v9

    .line 57
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 58
    .line 59
    .line 60
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 61
    .line 62
    const/4 v5, 0x3

    .line 63
    const/16 v6, 0x1000

    .line 64
    .line 65
    const/4 v4, 0x2

    .line 66
    move-object v1, p0

    .line 67
    move v7, p4

    .line 68
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    goto :goto_2

    .line 74
    :cond_1
    const-string v0, "Pipeline2"

    .line 75
    .line 76
    const-string v2, "no pipeline"

    .line 77
    .line 78
    new-instance v3, Ljava/lang/Exception;

    .line 79
    .line 80
    invoke-direct {v3}, Ljava/lang/Exception;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-static {v0, v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 84
    .line 85
    .line 86
    :goto_1
    iput p4, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->o:I

    .line 87
    .line 88
    iput p5, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->C:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    .line 90
    monitor-exit v8

    .line 91
    return-void

    .line 92
    :goto_2
    monitor-exit v8

    .line 93
    throw v0
.end method

.method public final s(I)V
    .locals 2

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-ge p1, v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->о()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    :cond_0
    iput p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit v0

    .line 22
    throw p1

    .line 23
    :cond_1
    const-string v0, "value="

    .line 24
    .line 25
    invoke-static {p1, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0
.end method

.method public final t(ZZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->о()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const/4 p2, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p2, 0x0

    .line 17
    :goto_0
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->a:Z

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    :cond_1
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->с:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    monitor-exit v0

    .line 30
    throw p1
.end method

.method public final u(I)V
    .locals 9

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v5, 0x0

    .line 7
    .line 8
    cmp-long v0, v3, v5

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/16 v6, 0xa

    .line 13
    .line 14
    const/16 v7, 0x1000

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    move-object v2, p0

    .line 18
    move v8, p1

    .line 19
    invoke-direct/range {v2 .. v8}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    move-object p1, v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const-string p1, "Pipeline2"

    .line 27
    .line 28
    const-string v0, "no pipeline"

    .line 29
    .line 30
    new-instance v2, Ljava/lang/Exception;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    :goto_0
    monitor-exit v1

    .line 39
    return-void

    .line 40
    :goto_1
    monitor-exit v1

    .line 41
    throw p1
.end method

.method public final v(IIII)V
    .locals 9

    .line 1
    iget-object v8, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v8

    .line 4
    :try_start_0
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    cmp-long v0, v2, v4

    .line 9
    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    const/high16 v0, -0x80000000

    .line 13
    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    const/4 v5, 0x5

    .line 17
    const/16 v6, 0x1000

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    move-object v1, p0

    .line 21
    move v7, p1

    .line 22
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    :goto_0
    if-eq p2, v0, :cond_1

    .line 29
    .line 30
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 31
    .line 32
    const/4 v5, 0x6

    .line 33
    const/16 v6, 0x1000

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    move-object v1, p0

    .line 37
    move v7, p2

    .line 38
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    if-eq p3, v0, :cond_2

    .line 42
    .line 43
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 44
    .line 45
    const/4 v5, 0x7

    .line 46
    const/16 v6, 0x1000

    .line 47
    .line 48
    const/4 v4, 0x2

    .line 49
    move-object v1, p0

    .line 50
    move v7, p3

    .line 51
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 52
    .line 53
    .line 54
    :cond_2
    if-eq p4, v0, :cond_3

    .line 55
    .line 56
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 57
    .line 58
    const/16 v5, 0x8

    .line 59
    .line 60
    const/16 v6, 0x1000

    .line 61
    .line 62
    const/4 v4, 0x2

    .line 63
    move-object v1, p0

    .line 64
    move v7, p4

    .line 65
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 66
    .line 67
    .line 68
    :cond_3
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 69
    .line 70
    const/4 v6, 0x0

    .line 71
    const/4 v7, 0x0

    .line 72
    const/4 v4, 0x2

    .line 73
    const/16 v5, 0x100

    .line 74
    .line 75
    move-object v1, p0

    .line 76
    invoke-direct/range {v1 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_4
    const-string v0, "Pipeline2"

    .line 81
    .line 82
    const-string v1, "no pipeline"

    .line 83
    .line 84
    new-instance v2, Ljava/lang/Exception;

    .line 85
    .line 86
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-static {v0, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    .line 92
    :goto_1
    monitor-exit v8

    .line 93
    return-void

    .line 94
    :goto_2
    monitor-exit v8

    .line 95
    throw v0
.end method

.method public final w(I)V
    .locals 9

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v5, 0x0

    .line 7
    .line 8
    cmp-long v0, v3, v5

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v6, 0x1

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v5, 0x1

    .line 15
    move-object v2, p0

    .line 16
    move v8, p1

    .line 17
    invoke-direct/range {v2 .. v8}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const-string p1, "Pipeline2"

    .line 25
    .line 26
    const-string v0, "no pipeline"

    .line 27
    .line 28
    new-instance v2, Ljava/lang/Exception;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-static {p1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    :goto_0
    monitor-exit v1

    .line 37
    return-void

    .line 38
    :goto_1
    monitor-exit v1

    .line 39
    throw p1
.end method

.method public final x()V
    .locals 43

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v9, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P:Lׅ/r11;

    .line 4
    .line 5
    const/4 v10, 0x0

    .line 6
    iput-object v10, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P:Lׅ/r11;

    .line 7
    .line 8
    const-string v11, "Pipeline2"

    .line 9
    .line 10
    if-eqz v9, :cond_25

    .line 11
    .line 12
    iget v1, v9, Lׅ/r11;->A:I

    .line 13
    .line 14
    const/high16 v8, 0x10000

    .line 15
    .line 16
    and-int v2, v1, v8

    .line 17
    .line 18
    const/4 v12, 0x1

    .line 19
    const/4 v13, 0x0

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v2, 0x0

    .line 25
    :goto_0
    iget v3, v9, Lׅ/r11;->x:I

    .line 26
    .line 27
    const/4 v14, 0x3

    .line 28
    const/4 v15, 0x2

    .line 29
    const/16 v5, 0x1000

    .line 30
    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    and-int/lit16 v6, v1, 0x800

    .line 34
    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    const/16 v16, 0x1

    .line 38
    .line 39
    const/16 v18, 0x1

    .line 40
    .line 41
    goto/16 :goto_5

    .line 42
    .line 43
    :cond_1
    and-int/lit16 v6, v1, 0x400

    .line 44
    .line 45
    if-eqz v6, :cond_2

    .line 46
    .line 47
    const/16 v16, 0x0

    .line 48
    .line 49
    const/16 v18, 0x4

    .line 50
    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_2
    and-int/2addr v1, v5

    .line 54
    if-eqz v1, :cond_b

    .line 55
    .line 56
    iget-object v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 57
    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    iget v1, v1, Lׅ/r11;->A:I

    .line 61
    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    move-object v1, v10

    .line 68
    :goto_1
    if-eqz v1, :cond_4

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    and-int/2addr v1, v8

    .line 75
    if-nez v1, :cond_4

    .line 76
    .line 77
    const/4 v1, 0x1

    .line 78
    goto :goto_2

    .line 79
    :cond_4
    const/4 v1, 0x0

    .line 80
    :goto_2
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->o()Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_6

    .line 85
    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    if-eqz v1, :cond_6

    .line 89
    .line 90
    :cond_5
    const/4 v1, 0x1

    .line 91
    goto :goto_3

    .line 92
    :cond_6
    iget v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С:I

    .line 93
    .line 94
    if-eqz v1, :cond_5

    .line 95
    .line 96
    if-eq v1, v12, :cond_9

    .line 97
    .line 98
    if-eq v1, v15, :cond_7

    .line 99
    .line 100
    if-ne v1, v14, :cond_8

    .line 101
    .line 102
    iget-boolean v1, v9, Lׅ/r11;->y:Z

    .line 103
    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    :cond_7
    const/4 v1, 0x3

    .line 107
    goto :goto_3

    .line 108
    :cond_8
    new-instance v1, Ljava/lang/RuntimeException;

    .line 109
    .line 110
    iget v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С:I

    .line 111
    .line 112
    const-string v3, "crossfade_auto_advance="

    .line 113
    .line 114
    invoke-static {v2, v3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v1

    .line 122
    :cond_9
    const/4 v1, 0x5

    .line 123
    :goto_3
    move/from16 v18, v1

    .line 124
    .line 125
    :cond_a
    :goto_4
    const/16 v16, 0x0

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_b
    iget-object v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i:Lׅ/m31;

    .line 129
    .line 130
    iget-wide v6, v1, Lׅ/m31;->В:J

    .line 131
    .line 132
    const-wide/16 v16, 0x8

    .line 133
    .line 134
    and-long v6, v6, v16

    .line 135
    .line 136
    const-wide/16 v16, 0x0

    .line 137
    .line 138
    const/16 v18, 0x6

    .line 139
    .line 140
    cmp-long v19, v6, v16

    .line 141
    .line 142
    if-eqz v19, :cond_c

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_c
    iget v6, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c:I

    .line 146
    .line 147
    if-eqz v6, :cond_a

    .line 148
    .line 149
    if-eq v6, v12, :cond_e

    .line 150
    .line 151
    if-ne v6, v15, :cond_d

    .line 152
    .line 153
    const/16 v16, 0x0

    .line 154
    .line 155
    const/16 v18, 0x3

    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_d
    new-instance v1, Ljava/lang/RuntimeException;

    .line 159
    .line 160
    iget v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c:I

    .line 161
    .line 162
    const-string v3, "fade_manual_advance="

    .line 163
    .line 164
    invoke-static {v2, v3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw v1

    .line 172
    :cond_e
    iget v1, v1, Lׅ/m31;->К:I

    .line 173
    .line 174
    const/16 v6, 0x1f4

    .line 175
    .line 176
    if-lt v1, v6, :cond_f

    .line 177
    .line 178
    const/4 v1, 0x4

    .line 179
    goto :goto_3

    .line 180
    :cond_f
    const/4 v1, 0x2

    .line 181
    goto :goto_3

    .line 182
    :goto_5
    if-gez v3, :cond_10

    .line 183
    .line 184
    const-string v1, "got seekMS < 0"

    .line 185
    .line 186
    invoke-static {v11, v1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const/4 v3, 0x0

    .line 190
    :cond_10
    iget v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Р:I

    .line 191
    .line 192
    add-int/lit8 v6, v1, 0x1

    .line 193
    .line 194
    iput v6, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Р:I

    .line 195
    .line 196
    iput v1, v9, Lׅ/r11;->K:I

    .line 197
    .line 198
    if-eqz v2, :cond_13

    .line 199
    .line 200
    iget v1, v9, Lׅ/r11;->A:I

    .line 201
    .line 202
    and-int/lit16 v1, v1, 0x100

    .line 203
    .line 204
    if-eqz v1, :cond_11

    .line 205
    .line 206
    iget v1, v9, Lׅ/r11;->х:I

    .line 207
    .line 208
    add-int/lit16 v1, v1, -0x1388

    .line 209
    .line 210
    invoke-static {v13, v1}, Ljava/lang/Math;->max(II)I

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    :cond_11
    iget v1, v9, Lׅ/r11;->Х:I

    .line 215
    .line 216
    add-int/2addr v3, v1

    .line 217
    :cond_12
    move/from16 v17, v3

    .line 218
    .line 219
    goto :goto_6

    .line 220
    :cond_13
    iget v1, v9, Lׅ/r11;->A:I

    .line 221
    .line 222
    and-int/lit16 v1, v1, 0x100

    .line 223
    .line 224
    if-eqz v1, :cond_12

    .line 225
    .line 226
    const/16 v3, -0x1388

    .line 227
    .line 228
    const/16 v17, -0x1388

    .line 229
    .line 230
    :goto_6
    iget-object v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 231
    .line 232
    const/high16 v3, 0x30000

    .line 233
    .line 234
    if-eqz v1, :cond_14

    .line 235
    .line 236
    iget v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 237
    .line 238
    invoke-virtual {v0, v1, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Х(II)V

    .line 239
    .line 240
    .line 241
    :cond_14
    iget-object v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 242
    .line 243
    if-eqz v2, :cond_1c

    .line 244
    .line 245
    iput-boolean v12, v9, Lׅ/r11;->H:Z

    .line 246
    .line 247
    if-eqz v1, :cond_15

    .line 248
    .line 249
    iget-object v2, v1, Lׅ/r11;->B:Ljava/lang/String;

    .line 250
    .line 251
    iget-object v6, v9, Lׅ/r11;->B:Ljava/lang/String;

    .line 252
    .line 253
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v2

    .line 257
    if-eqz v2, :cond_15

    .line 258
    .line 259
    const/16 v20, 0x1

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_15
    const/16 v20, 0x0

    .line 263
    .line 264
    :goto_7
    iget v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 265
    .line 266
    if-ne v2, v12, :cond_16

    .line 267
    .line 268
    iget v2, v9, Lׅ/r11;->x:I

    .line 269
    .line 270
    if-nez v2, :cond_16

    .line 271
    .line 272
    if-eqz v20, :cond_16

    .line 273
    .line 274
    iget v2, v9, Lׅ/r11;->A:I

    .line 275
    .line 276
    and-int/2addr v2, v5

    .line 277
    if-eqz v2, :cond_16

    .line 278
    .line 279
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->o()Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    if-nez v2, :cond_17

    .line 284
    .line 285
    iget v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С:I

    .line 286
    .line 287
    if-eq v2, v15, :cond_16

    .line 288
    .line 289
    goto :goto_8

    .line 290
    :cond_16
    const/16 v8, 0x1000

    .line 291
    .line 292
    const/4 v10, -0x1

    .line 293
    const/high16 v12, 0x40000

    .line 294
    .line 295
    const/high16 v41, 0x10000

    .line 296
    .line 297
    const/16 v42, 0x1

    .line 298
    .line 299
    goto/16 :goto_a

    .line 300
    .line 301
    :cond_17
    :goto_8
    iget v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->O:I

    .line 302
    .line 303
    if-lez v2, :cond_16

    .line 304
    .line 305
    iget v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->о:I

    .line 306
    .line 307
    if-lez v2, :cond_16

    .line 308
    .line 309
    iget v6, v9, Lׅ/r11;->X:I

    .line 310
    .line 311
    add-int/2addr v2, v12

    .line 312
    if-ne v6, v2, :cond_16

    .line 313
    .line 314
    if-eqz v1, :cond_16

    .line 315
    .line 316
    iget v2, v9, Lׅ/r11;->Х:I

    .line 317
    .line 318
    iget v6, v1, Lׅ/r11;->Х:I

    .line 319
    .line 320
    if-le v2, v6, :cond_16

    .line 321
    .line 322
    iget-wide v5, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 323
    .line 324
    invoke-direct {v0, v5, v6}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_get_state(J)I

    .line 325
    .line 326
    .line 327
    move-result v5

    .line 328
    iput v5, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 329
    .line 330
    iget-object v5, v9, Lׅ/r11;->В:Lׅ/q11;

    .line 331
    .line 332
    iget-object v1, v1, Lׅ/r11;->В:Lׅ/q11;

    .line 333
    .line 334
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    const-string v6, "null cannot be cast to non-null type com.maxmpz.audioplayer.player.PSTrackSession"

    .line 338
    .line 339
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    iget-object v1, v1, Lׅ/q11;->В:Lׅ/m22;

    .line 343
    .line 344
    iget-object v5, v5, Lׅ/q11;->В:Lׅ/m22;

    .line 345
    .line 346
    iget v6, v1, Lׅ/m22;->t:I

    .line 347
    .line 348
    iget v2, v1, Lׅ/m22;->u:I

    .line 349
    .line 350
    const/high16 v40, 0x40000

    .line 351
    .line 352
    iget v7, v1, Lׅ/m22;->v:I

    .line 353
    .line 354
    const/high16 v41, 0x10000

    .line 355
    .line 356
    iget v8, v1, Lׅ/m22;->w:I

    .line 357
    .line 358
    const/16 v42, 0x1

    .line 359
    .line 360
    iget v12, v1, Lׅ/m22;->z:I

    .line 361
    .line 362
    iget v14, v1, Lׅ/m22;->D:I

    .line 363
    .line 364
    iget v15, v1, Lׅ/m22;->U:I

    .line 365
    .line 366
    iget-object v13, v1, Lׅ/m22;->E:Ljava/lang/String;

    .line 367
    .line 368
    iget-object v10, v1, Lׅ/m22;->F:Ljava/lang/String;

    .line 369
    .line 370
    iget-object v4, v1, Lׅ/m22;->G:Ljava/lang/String;

    .line 371
    .line 372
    iget v3, v1, Lׅ/m22;->I:I

    .line 373
    .line 374
    move/from16 v23, v2

    .line 375
    .line 376
    iget-boolean v2, v1, Lׅ/m22;->L:Z

    .line 377
    .line 378
    move/from16 v33, v2

    .line 379
    .line 380
    iget v2, v1, Lׅ/m22;->N:I

    .line 381
    .line 382
    move/from16 v34, v2

    .line 383
    .line 384
    iget v2, v1, Lׅ/m22;->Q:F

    .line 385
    .line 386
    move/from16 v35, v2

    .line 387
    .line 388
    iget v2, v1, Lׅ/m22;->R:F

    .line 389
    .line 390
    move/from16 v36, v2

    .line 391
    .line 392
    iget v2, v1, Lׅ/m22;->S:F

    .line 393
    .line 394
    move/from16 v37, v2

    .line 395
    .line 396
    iget v2, v1, Lׅ/m22;->T:F

    .line 397
    .line 398
    iget v1, v1, Lׅ/m22;->M:I

    .line 399
    .line 400
    move/from16 v39, v1

    .line 401
    .line 402
    move/from16 v38, v2

    .line 403
    .line 404
    move/from16 v32, v3

    .line 405
    .line 406
    move-object/from16 v31, v4

    .line 407
    .line 408
    move-object/from16 v21, v5

    .line 409
    .line 410
    move/from16 v22, v6

    .line 411
    .line 412
    move/from16 v24, v7

    .line 413
    .line 414
    move/from16 v25, v8

    .line 415
    .line 416
    move-object/from16 v30, v10

    .line 417
    .line 418
    move/from16 v26, v12

    .line 419
    .line 420
    move-object/from16 v29, v13

    .line 421
    .line 422
    move/from16 v27, v14

    .line 423
    .line 424
    move/from16 v28, v15

    .line 425
    .line 426
    invoke-virtual/range {v21 .. v39}, Lׅ/m22;->A(IIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIFFFFI)V

    .line 427
    .line 428
    .line 429
    iget v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 430
    .line 431
    const/high16 v2, 0x30000

    .line 432
    .line 433
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V

    .line 434
    .line 435
    .line 436
    iget v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->O:I

    .line 437
    .line 438
    iput v1, v9, Lׅ/r11;->K:I

    .line 439
    .line 440
    iput-object v9, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 441
    .line 442
    const/4 v1, 0x4

    .line 443
    iput v1, v9, Lׅ/r11;->Н:I

    .line 444
    .line 445
    const/4 v1, 0x0

    .line 446
    iput-object v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 447
    .line 448
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->k()V

    .line 449
    .line 450
    .line 451
    iget-object v1, v9, Lׅ/r11;->К:Lׅ/m22;

    .line 452
    .line 453
    if-eqz v1, :cond_18

    .line 454
    .line 455
    iget v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->O:I

    .line 456
    .line 457
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->l(ILׅ/m22;)V

    .line 458
    .line 459
    .line 460
    :cond_18
    iget v1, v9, Lׅ/r11;->A:I

    .line 461
    .line 462
    and-int v1, v1, v40

    .line 463
    .line 464
    if-eqz v1, :cond_19

    .line 465
    .line 466
    iget-wide v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 467
    .line 468
    iget v6, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->O:I

    .line 469
    .line 470
    const/4 v7, 0x1

    .line 471
    const/4 v3, 0x1

    .line 472
    const/4 v4, 0x2

    .line 473
    const/4 v5, 0x0

    .line 474
    const/16 v8, 0x1000

    .line 475
    .line 476
    const/4 v10, -0x1

    .line 477
    const/high16 v12, 0x40000

    .line 478
    .line 479
    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIIII)Z

    .line 480
    .line 481
    .line 482
    goto :goto_9

    .line 483
    :cond_19
    const/16 v8, 0x1000

    .line 484
    .line 485
    const/4 v10, -0x1

    .line 486
    const/high16 v12, 0x40000

    .line 487
    .line 488
    :goto_9
    move-object v1, v9

    .line 489
    const/4 v2, 0x1

    .line 490
    goto :goto_b

    .line 491
    :goto_a
    if-eqz v20, :cond_1a

    .line 492
    .line 493
    iget-boolean v2, v9, Lׅ/r11;->y:Z

    .line 494
    .line 495
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р(Z)I

    .line 496
    .line 497
    .line 498
    move-result v18

    .line 499
    iget v2, v9, Lׅ/r11;->A:I

    .line 500
    .line 501
    and-int/2addr v2, v8

    .line 502
    if-eqz v2, :cond_1a

    .line 503
    .line 504
    iget v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 505
    .line 506
    const/high16 v3, 0x30000

    .line 507
    .line 508
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V

    .line 509
    .line 510
    .line 511
    :cond_1a
    iget v2, v9, Lׅ/r11;->K:I

    .line 512
    .line 513
    iput v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->O:I

    .line 514
    .line 515
    const/4 v2, 0x0

    .line 516
    :goto_b
    iget v3, v9, Lׅ/r11;->X:I

    .line 517
    .line 518
    iput v3, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->о:I

    .line 519
    .line 520
    iput-boolean v2, v9, Lׅ/r11;->Р:Z

    .line 521
    .line 522
    invoke-virtual {v0, v9}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->n(Lׅ/r11;)V

    .line 523
    .line 524
    .line 525
    if-eqz v2, :cond_1b

    .line 526
    .line 527
    return-void

    .line 528
    :cond_1b
    const/16 v5, 0x1000

    .line 529
    .line 530
    goto :goto_c

    .line 531
    :cond_1c
    const/16 v8, 0x1000

    .line 532
    .line 533
    const/4 v10, -0x1

    .line 534
    const/high16 v12, 0x40000

    .line 535
    .line 536
    const/high16 v41, 0x10000

    .line 537
    .line 538
    const/16 v42, 0x1

    .line 539
    .line 540
    iput v10, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->о:I

    .line 541
    .line 542
    const/4 v2, 0x0

    .line 543
    iput v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->O:I

    .line 544
    .line 545
    const/4 v5, 0x0

    .line 546
    const/16 v20, 0x0

    .line 547
    .line 548
    :goto_c
    if-eqz v1, :cond_1f

    .line 549
    .line 550
    iget v2, v1, Lׅ/r11;->A:I

    .line 551
    .line 552
    and-int v2, v2, v41

    .line 553
    .line 554
    if-eqz v2, :cond_1f

    .line 555
    .line 556
    if-nez v16, :cond_1e

    .line 557
    .line 558
    iget v2, v9, Lׅ/r11;->X:I

    .line 559
    .line 560
    iget v3, v1, Lׅ/r11;->X:I

    .line 561
    .line 562
    add-int/lit8 v3, v3, 0x1

    .line 563
    .line 564
    if-ne v2, v3, :cond_1d

    .line 565
    .line 566
    if-eqz v20, :cond_1d

    .line 567
    .line 568
    iget v2, v9, Lׅ/r11;->A:I

    .line 569
    .line 570
    and-int/2addr v2, v8

    .line 571
    if-eqz v2, :cond_1d

    .line 572
    .line 573
    iget v2, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С:I

    .line 574
    .line 575
    const/4 v3, 0x2

    .line 576
    if-ne v2, v3, :cond_1e

    .line 577
    .line 578
    const/4 v3, 0x3

    .line 579
    if-ne v2, v3, :cond_1d

    .line 580
    .line 581
    iget-boolean v2, v9, Lׅ/r11;->y:Z

    .line 582
    .line 583
    if-nez v2, :cond_1d

    .line 584
    .line 585
    goto :goto_d

    .line 586
    :cond_1d
    iget-boolean v1, v1, Lׅ/r11;->y:Z

    .line 587
    .line 588
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р(Z)I

    .line 589
    .line 590
    .line 591
    move-result v18

    .line 592
    goto :goto_e

    .line 593
    :cond_1e
    :goto_d
    const/16 v18, 0x1

    .line 594
    .line 595
    :cond_1f
    :goto_e
    iget v1, v9, Lׅ/r11;->A:I

    .line 596
    .line 597
    and-int v2, v1, v12

    .line 598
    .line 599
    if-eqz v2, :cond_20

    .line 600
    .line 601
    or-int/lit16 v5, v5, 0x2000

    .line 602
    .line 603
    :cond_20
    const/high16 v2, 0x1a0000

    .line 604
    .line 605
    and-int/2addr v1, v2

    .line 606
    if-eqz v1, :cond_21

    .line 607
    .line 608
    or-int/lit16 v5, v5, 0x4000

    .line 609
    .line 610
    :cond_21
    iget-wide v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 611
    .line 612
    iget-object v3, v9, Lׅ/r11;->B:Ljava/lang/String;

    .line 613
    .line 614
    iget-object v4, v9, Lׅ/r11;->А:Landroid/os/ParcelFileDescriptor;

    .line 615
    .line 616
    if-eqz v4, :cond_22

    .line 617
    .line 618
    invoke-virtual {v4}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 619
    .line 620
    .line 621
    move-result v6

    .line 622
    move v4, v6

    .line 623
    :goto_f
    move v6, v5

    .line 624
    goto :goto_10

    .line 625
    :cond_22
    const/4 v4, -0x1

    .line 626
    goto :goto_f

    .line 627
    :goto_10
    iget-object v5, v9, Lׅ/r11;->у:[B

    .line 628
    .line 629
    move v7, v6

    .line 630
    iget v6, v9, Lׅ/r11;->K:I

    .line 631
    .line 632
    or-int v8, v18, v7

    .line 633
    .line 634
    move/from16 v7, v17

    .line 635
    .line 636
    invoke-direct/range {v0 .. v8}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_request_open(JLjava/lang/String;I[BIII)I

    .line 637
    .line 638
    .line 639
    move-result v1

    .line 640
    if-gez v1, :cond_23

    .line 641
    .line 642
    new-instance v2, Ljava/lang/StringBuilder;

    .line 643
    .line 644
    const-string v3, "failed to start track="

    .line 645
    .line 646
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 647
    .line 648
    .line 649
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 650
    .line 651
    .line 652
    const-string v3, " err="

    .line 653
    .line 654
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 655
    .line 656
    .line 657
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 658
    .line 659
    .line 660
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v1

    .line 664
    invoke-static {v11, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 665
    .line 666
    .line 667
    const/4 v2, 0x0

    .line 668
    invoke-virtual {v0, v9, v12, v2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i(Lׅ/r11;II)V

    .line 669
    .line 670
    .line 671
    return-void

    .line 672
    :cond_23
    iget-object v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 673
    .line 674
    if-eqz v1, :cond_24

    .line 675
    .line 676
    const/4 v1, 0x0

    .line 677
    iput-object v1, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 678
    .line 679
    :cond_24
    const/4 v1, 0x1

    .line 680
    iput v1, v9, Lׅ/r11;->Н:I

    .line 681
    .line 682
    iput-object v9, v0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 683
    .line 684
    return-void

    .line 685
    :cond_25
    const-string v1, "execRequestOpen - no track"

    .line 686
    .line 687
    invoke-static {v11, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 688
    .line 689
    .line 690
    return-void
.end method

.method public final y()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    if-eq v1, v2, :cond_0

    .line 7
    .line 8
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :cond_0
    move-object v2, p0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->b:I

    .line 17
    .line 18
    iget v2, v0, Lׅ/r11;->A:I

    .line 19
    .line 20
    const/high16 v3, 0x10000

    .line 21
    .line 22
    and-int/2addr v2, v3

    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    iget v2, v0, Lׅ/r11;->Х:I

    .line 26
    .line 27
    add-int/2addr v1, v2

    .line 28
    :cond_2
    move v6, v1

    .line 29
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->d:Z

    .line 30
    .line 31
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->a:Z

    .line 32
    .line 33
    if-nez v2, :cond_3

    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x6

    .line 36
    .line 37
    :cond_3
    move v7, v1

    .line 38
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 39
    .line 40
    iget v5, v0, Lׅ/r11;->K:I

    .line 41
    .line 42
    move-object v2, p0

    .line 43
    invoke-direct/range {v2 .. v7}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_seek(JIII)V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    iput v0, v2, Lcom/maxmpz/audioplayer/processing/Pipeline2;->b:I

    .line 48
    .line 49
    iput-boolean v0, v2, Lcom/maxmpz/audioplayer/processing/Pipeline2;->d:Z

    .line 50
    .line 51
    return-void

    .line 52
    :goto_0
    const-string v0, "Pipeline2"

    .line 53
    .line 54
    const-string v1, "execRequestSeek - bad state"

    .line 55
    .line 56
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final z(II)V
    .locals 9

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v5, 0x0

    .line 7
    .line 8
    cmp-long v0, v3, v5

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/16 v0, 0x9

    .line 13
    .line 14
    if-ne p1, v0, :cond_1

    .line 15
    .line 16
    const/16 v6, 0x9

    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v5, 0x2

    .line 20
    move-object v2, p0

    .line 21
    move v8, p2

    .line 22
    invoke-direct/range {v2 .. v8}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const-string p1, "Pipeline2"

    .line 30
    .line 31
    const-string p2, "no pipeline"

    .line 32
    .line 33
    new-instance v0, Ljava/lang/Exception;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-static {p1, p2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    monitor-exit v1

    .line 42
    return-void

    .line 43
    :goto_1
    monitor-exit v1

    .line 44
    throw p1
.end method

.method public final А(IZZZ)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->o:I

    .line 2
    .line 3
    add-int/lit16 v1, v0, 0x1388

    .line 4
    .line 5
    if-le p1, v1, :cond_8

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    iget p3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->C:I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p3, 0x0

    .line 13
    :goto_0
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С:I

    .line 14
    .line 15
    if-eqz v1, :cond_5

    .line 16
    .line 17
    const/4 p3, 0x1

    .line 18
    if-eq v1, p3, :cond_4

    .line 19
    .line 20
    const/4 p2, 0x2

    .line 21
    if-eq v1, p2, :cond_1

    .line 22
    .line 23
    const/4 p2, 0x3

    .line 24
    if-ne v1, p2, :cond_3

    .line 25
    .line 26
    if-eqz p4, :cond_2

    .line 27
    .line 28
    :cond_1
    sub-int p2, p1, v0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    move p2, p1

    .line 32
    goto :goto_1

    .line 33
    :cond_3
    new-instance p1, Ljava/lang/RuntimeException;

    .line 34
    .line 35
    iget p2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->c:I

    .line 36
    .line 37
    const-string p3, "fadeManualAdvance="

    .line 38
    .line 39
    invoke-static {p2, p3}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :cond_4
    if-eqz p2, :cond_1

    .line 48
    .line 49
    iget p2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->C:I

    .line 50
    .line 51
    sub-int p2, p1, p2

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_5
    sub-int p2, p1, p3

    .line 55
    .line 56
    :goto_1
    if-gez p2, :cond_6

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_6
    if-le p2, p1, :cond_7

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_7
    return p2

    .line 63
    :cond_8
    :goto_2
    return p1
.end method

.method public final В(IIIIIII)Z
    .locals 12

    .line 1
    const-string v0, "Failed to queue plugin msg: ret="

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 7
    .line 8
    const-wide/16 v5, 0x0

    .line 9
    .line 10
    cmp-long v2, v3, v5

    .line 11
    .line 12
    if-eqz v2, :cond_2

    .line 13
    .line 14
    move-object v2, p0

    .line 15
    move v5, p1

    .line 16
    move v6, p2

    .line 17
    move v7, p3

    .line 18
    move/from16 v8, p4

    .line 19
    .line 20
    move/from16 v9, p5

    .line 21
    .line 22
    move/from16 v10, p6

    .line 23
    .line 24
    move/from16 v11, p7

    .line 25
    .line 26
    invoke-direct/range {v2 .. v11}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIIIIII)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_1

    .line 31
    .line 32
    if-ltz p1, :cond_0

    .line 33
    .line 34
    iget-object v4, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 35
    .line 36
    invoke-virtual {v4, p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    move-object p1, v0

    .line 43
    goto :goto_2

    .line 44
    :cond_0
    const/4 p1, 0x0

    .line 45
    :goto_0
    const-string v4, "Pipeline2"

    .line 46
    .line 47
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-static {p3, v5}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    new-instance v5, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, " plugin="

    .line 64
    .line 65
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p1, " msgID="

    .line 72
    .line 73
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string p1, " flags=0x"

    .line 80
    .line 81
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string p1, " p1="

    .line 88
    .line 89
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    move/from16 v8, p4

    .line 93
    .line 94
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string p1, " p2="

    .line 98
    .line 99
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    move/from16 v9, p5

    .line 103
    .line 104
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string p1, " p31="

    .line 108
    .line 109
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    move/from16 v10, p6

    .line 113
    .line 114
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string p1, " p4="

    .line 118
    .line 119
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    move/from16 v11, p7

    .line 123
    .line 124
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-static {v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_1
    monitor-exit v1

    .line 136
    const/4 p1, 0x1

    .line 137
    return p1

    .line 138
    :cond_2
    :try_start_1
    const-string p1, "Pipeline2"

    .line 139
    .line 140
    const-string p2, "failed queueMessage(IIIIIII) - no pipeline yet"

    .line 141
    .line 142
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 143
    .line 144
    .line 145
    :goto_1
    monitor-exit v1

    .line 146
    const/4 p1, 0x0

    .line 147
    return p1

    .line 148
    :goto_2
    monitor-exit v1

    .line 149
    throw p1
.end method

.method public final К(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->с:Z

    .line 9
    .line 10
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 11
    .line 12
    invoke-direct {p0, v1, v2, v0, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_stop(JZZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iput v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 27
    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 31
    .line 32
    const/high16 v0, 0x50000

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 37
    .line 38
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->х(II)V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    iget p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 46
    .line 47
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->Х(II)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v1, "failed to stop ret="

    .line 54
    .line 55
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const-string v0, "Pipeline2"

    .line 66
    .line 67
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    :cond_2
    return-void
.end method

.method public final Н(I)I
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    const/4 p1, -0x3

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 v2, -0x1

    .line 12
    if-ne p1, v2, :cond_1

    .line 13
    .line 14
    :try_start_1
    iget p1, v1, Lׅ/r11;->K:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :cond_1
    iget v3, v1, Lׅ/r11;->K:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    if-eq p1, v3, :cond_2

    .line 22
    .line 23
    monitor-exit v0

    .line 24
    const/4 p1, -0x2

    .line 25
    return p1

    .line 26
    :cond_2
    :goto_0
    :try_start_2
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 27
    .line 28
    const-wide/16 v5, 0x0

    .line 29
    .line 30
    cmp-long v7, v3, v5

    .line 31
    .line 32
    if-eqz v7, :cond_3

    .line 33
    .line 34
    invoke-direct {p0, v3, v4, p1}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_get_position_ms(JI)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    goto :goto_1

    .line 39
    :cond_3
    const/4 p1, -0x1

    .line 40
    :goto_1
    iget v3, v1, Lׅ/r11;->A:I

    .line 41
    .line 42
    const/high16 v4, 0x10000

    .line 43
    .line 44
    and-int/2addr v3, v4

    .line 45
    if-eqz v3, :cond_4

    .line 46
    .line 47
    if-eq p1, v2, :cond_4

    .line 48
    .line 49
    iget v1, v1, Lׅ/r11;->Х:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    .line 51
    sub-int/2addr p1, v1

    .line 52
    if-gez p1, :cond_4

    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    :cond_4
    monitor-exit v0

    .line 56
    return p1

    .line 57
    :goto_2
    monitor-exit v0

    .line 58
    throw p1
.end method

.method public final О()Lׅ/m31;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i:Lׅ/m31;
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

.method public final Р(I)J
    .locals 9

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v5, 0x0

    .line 7
    .line 8
    cmp-long v0, v3, v5

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v5, 0x3

    .line 13
    const-wide/16 v7, 0x0

    .line 14
    .line 15
    move-object v2, p0

    .line 16
    move v6, p1

    .line 17
    invoke-direct/range {v2 .. v8}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_get_long_param(JIIJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    monitor-exit v1

    .line 22
    return-wide v3

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    move-object p1, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    monitor-exit v1

    .line 27
    const-wide/high16 v0, -0x8000000000000000L

    .line 28
    .line 29
    return-wide v0

    .line 30
    :goto_0
    monitor-exit v1

    .line 31
    throw p1
.end method

.method public final С(III)Z
    .locals 9

    .line 1
    const-string v0, "Failed to queue plugin msg: ret="

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-wide v3, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    .line 8
    const-wide/16 v5, 0x0

    .line 9
    .line 10
    cmp-long v2, v3, v5

    .line 11
    .line 12
    if-eqz v2, :cond_2

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    move-object v2, p0

    .line 16
    move v5, p1

    .line 17
    move v6, p2

    .line 18
    move v8, p3

    .line 19
    :try_start_1
    invoke-direct/range {v2 .. v8}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_route_msg(JIIII)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    if-ltz v5, :cond_0

    .line 26
    .line 27
    iget-object p2, v2, Lcom/maxmpz/audioplayer/processing/Pipeline2;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 28
    .line 29
    invoke-virtual {p2, v5}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    :goto_0
    move-object p1, v0

    .line 36
    goto :goto_3

    .line 37
    :cond_0
    const/4 p2, 0x0

    .line 38
    :goto_1
    const-string p3, "Pipeline2"

    .line 39
    .line 40
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-static {v7, v3}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    new-instance v4, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p1, " plugin="

    .line 57
    .line 58
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string p1, " msgID="

    .line 65
    .line 66
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string p1, " flags=0x"

    .line 73
    .line 74
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p1, " p1="

    .line 81
    .line 82
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_1
    monitor-exit v1

    .line 97
    const/4 p1, 0x1

    .line 98
    return p1

    .line 99
    :cond_2
    move-object v2, p0

    .line 100
    :try_start_2
    const-string p1, "Pipeline2"

    .line 101
    .line 102
    const-string p2, "failed queueMessage(IIII) - no pipeline yet"

    .line 103
    .line 104
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 105
    .line 106
    .line 107
    :goto_2
    monitor-exit v1

    .line 108
    const/4 p1, 0x0

    .line 109
    return p1

    .line 110
    :catchall_1
    move-exception v0

    .line 111
    move-object v2, p0

    .line 112
    goto :goto_0

    .line 113
    :goto_3
    monitor-exit v1

    .line 114
    throw p1
.end method

.method public final Х(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1, p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i(Lׅ/r11;II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p:Lׅ/r11;

    .line 10
    .line 11
    return-void
.end method

.method public final о()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i:Lׅ/m31;

    .line 2
    .line 3
    iget-wide v0, v0, Lׅ/m31;->В:J

    .line 4
    .line 5
    const-wide/16 v2, 0x8

    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-nez v4, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public final р(Z)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i:Lׅ/m31;

    .line 2
    .line 3
    iget-wide v0, v0, Lׅ/m31;->В:J

    .line 4
    .line 5
    const-wide/16 v2, 0x8

    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x6

    .line 15
    return p1

    .line 16
    :cond_0
    iget v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->С:I

    .line 17
    .line 18
    if-eqz v0, :cond_4

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    const/4 v2, 0x2

    .line 22
    if-eq v0, v2, :cond_3

    .line 23
    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    return v2

    .line 27
    :cond_1
    if-eqz p1, :cond_2

    .line 28
    .line 29
    return v1

    .line 30
    :cond_2
    return v2

    .line 31
    :cond_3
    return v1

    .line 32
    :cond_4
    const/4 p1, 0x4

    .line 33
    return p1
.end method

.method public final с(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->innerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v5, v1, v3

    .line 9
    .line 10
    if-nez v5, :cond_0

    .line 11
    .line 12
    const-string p1, "Pipeline2"

    .line 13
    .line 14
    const-string v1, "no pipeline"

    .line 15
    .line 16
    new-instance v2, Ljava/lang/Exception;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :try_start_1
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    if-eq v1, v2, :cond_1

    .line 32
    .line 33
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :cond_1
    :try_start_2
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    const/high16 p1, 0x2000000

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/high16 p1, 0x4000000

    .line 43
    .line 44
    :goto_0
    const/4 v3, 0x0

    .line 45
    invoke-direct {p0, v1, v2, p1, v3}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_post_cmd(JII)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 46
    .line 47
    .line 48
    monitor-exit v0

    .line 49
    return-void

    .line 50
    :goto_1
    monitor-exit v0

    .line 51
    throw p1
.end method

.method public final у()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-eq v0, v2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->с:Z

    .line 15
    .line 16
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->H:J

    .line 17
    .line 18
    invoke-direct {p0, v2, v3, v0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->native_resume(JZ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->P()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iput v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget v2, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 31
    .line 32
    if-ne v2, v1, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 35
    .line 36
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 41
    .line 42
    const/4 v1, 0x3

    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v0, v1, v2, v2, p0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    iget v1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->y:I

    .line 53
    .line 54
    new-instance v2, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    const-string v3, "failed to resume ret="

    .line 57
    .line 58
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v0, " stateSafe="

    .line 65
    .line 66
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    const-string v1, "Pipeline2"

    .line 77
    .line 78
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final х(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1, p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->i(Lׅ/r11;II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/maxmpz/audioplayer/processing/Pipeline2;->р:Lׅ/r11;

    .line 10
    .line 11
    return-void
.end method
