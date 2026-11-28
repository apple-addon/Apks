.class public final Lׅ/c21;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static C:J

.field public static final o:Lׅ/ec0;


# instance fields
.field public final A:Landroid/media/MediaRouter;

.field public final B:Lcom/auris/audioplayer/player/PlayerServiceCore;

.field public final H:Lׅ/g21;

.field public K:Lׅ/d21;

.field public O:Ljava/lang/String;

.field public P:Z

.field public X:Lׅ/n11;

.field public p:I

.field public x:Lׅ/or0;

.field public final y:Lׅ/i7;

.field public final А:Landroid/media/AudioManager;

.field public final В:Lcom/auris/audioplayer/player/PlayerService;

.field public К:Lׅ/f21;

.field public Н:Lׅ/t6;

.field public О:Ljava/lang/String;

.field public final Р:Lׅ/vb1;

.field public Х:Landroid/media/MediaRouter2;

.field public final о:Ljava/util/concurrent/atomic/AtomicReference;

.field public р:I

.field public final у:Lׅ/x8;

.field public х:Lׅ/m11;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/ec0;

    .line 2
    .line 3
    const/16 v1, 0xc

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/ec0;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/c21;->o:Lׅ/ec0;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Lcom/auris/audioplayer/player/PlayerService;Lcom/auris/audioplayer/player/PlayerServiceCore;Lcom/auris/audioplayer/plugin/NativePluginManager;Landroid/os/Looper;Landroid/media/AudioManager;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/c21;->В:Lcom/auris/audioplayer/player/PlayerService;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/c21;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 7
    .line 8
    iput-object p5, p0, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 9
    .line 10
    new-instance p2, Lׅ/О;

    .line 11
    .line 12
    const/16 p5, 0x11

    .line 13
    .line 14
    invoke-direct {p2, p5, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance p5, Lׅ/i7;

    .line 18
    .line 19
    const/16 v0, 0x18

    .line 20
    .line 21
    invoke-direct {p5, v0}, Lׅ/i7;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object p2, p5, Lׅ/i7;->A:Ljava/lang/Object;

    .line 25
    .line 26
    iput-object p5, p0, Lׅ/c21;->y:Lׅ/i7;

    .line 27
    .line 28
    new-instance p2, Lׅ/x8;

    .line 29
    .line 30
    const/16 p5, 0xe

    .line 31
    .line 32
    invoke-direct {p2, p4, p0, p5}, Lׅ/x8;-><init>(Landroid/os/Looper;Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    iput-object p2, p0, Lׅ/c21;->у:Lׅ/x8;

    .line 36
    .line 37
    new-instance p4, Lׅ/g21;

    .line 38
    .line 39
    invoke-direct {p4, p1, p3, p2}, Lׅ/g21;-><init>(Lcom/auris/audioplayer/player/PlayerService;Lcom/auris/audioplayer/plugin/NativePluginManager;Lׅ/x8;)V

    .line 40
    .line 41
    .line 42
    iput-object p4, p0, Lׅ/c21;->H:Lׅ/g21;

    .line 43
    .line 44
    new-instance p2, Lׅ/vb1;

    .line 45
    .line 46
    const/16 p3, 0xd

    .line 47
    .line 48
    const/4 p4, 0x0

    .line 49
    invoke-direct {p2, p1, p3, p4}, Lׅ/vb1;-><init>(Landroid/content/Context;IZ)V

    .line 50
    .line 51
    .line 52
    iput-object p2, p0, Lׅ/c21;->Р:Lׅ/vb1;

    .line 53
    .line 54
    const/16 p2, 0xff

    .line 55
    .line 56
    iput p2, p0, Lׅ/c21;->р:I

    .line 57
    .line 58
    iput p2, p0, Lׅ/c21;->p:I

    .line 59
    .line 60
    new-instance p2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 61
    .line 62
    new-instance p3, Lׅ/gl1;

    .line 63
    .line 64
    iget p4, p0, Lׅ/c21;->р:I

    .line 65
    .line 66
    iget p5, p0, Lׅ/c21;->p:I

    .line 67
    .line 68
    iget-object v0, p0, Lׅ/c21;->О:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v1, p0, Lׅ/c21;->O:Ljava/lang/String;

    .line 71
    .line 72
    invoke-direct {p3, p4, v0, p5, v1}, Lׅ/gl1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iput-object p2, p0, Lׅ/c21;->о:Ljava/util/concurrent/atomic/AtomicReference;

    .line 79
    .line 80
    const/4 p2, 0x0

    .line 81
    :try_start_0
    const-string p3, "media_router"

    .line 82
    .line 83
    invoke-virtual {p1, p3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Landroid/media/MediaRouter;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catchall_0
    move-exception p1

    .line 91
    const-string p3, "PSRouter"

    .line 92
    .line 93
    const-string p4, ""

    .line 94
    .line 95
    invoke-static {p3, p4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 96
    .line 97
    .line 98
    move-object p1, p2

    .line 99
    :goto_0
    if-eqz p1, :cond_0

    .line 100
    .line 101
    new-instance p2, Lׅ/m11;

    .line 102
    .line 103
    invoke-direct {p2, p0}, Lׅ/m11;-><init>(Lׅ/c21;)V

    .line 104
    .line 105
    .line 106
    iput-object p2, p0, Lׅ/c21;->х:Lׅ/m11;

    .line 107
    .line 108
    const p3, 0x800001

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, p3, p2}, Landroid/media/MediaRouter;->addCallback(ILandroid/media/MediaRouter$Callback;)V

    .line 112
    .line 113
    .line 114
    move-object p2, p1

    .line 115
    :cond_0
    iput-object p2, p0, Lׅ/c21;->A:Landroid/media/MediaRouter;

    .line 116
    .line 117
    return-void
.end method

.method public static final A(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/c21;)Z
    .locals 3

    .line 1
    iget-object v0, p5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 2
    .line 3
    iget-boolean v1, p0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    iget-object p0, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    return v2

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_1
    iput-boolean v2, p0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 16
    .line 17
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v1, 0x21

    .line 20
    .line 21
    if-lt p0, v1, :cond_2

    .line 22
    .line 23
    invoke-static {v0}, Lׅ/i21;->x(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iget-object p0, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 29
    .line 30
    if-nez p0, :cond_3

    .line 31
    .line 32
    invoke-static {v0}, Lׅ/i21;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    iput-object p0, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 37
    .line 38
    :cond_3
    iget-object p0, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 39
    .line 40
    :goto_0
    iget-object p2, p5, Lׅ/c21;->y:Lׅ/i7;

    .line 41
    .line 42
    invoke-virtual {p2}, Lׅ/i7;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Landroid/hardware/usb/UsbManager;

    .line 47
    .line 48
    iget-object p5, p5, Lׅ/c21;->К:Lׅ/f21;

    .line 49
    .line 50
    new-instance v0, Lׅ/a21;

    .line 51
    .line 52
    const/4 v1, 0x3

    .line 53
    invoke-direct {v0, p1, p3, p4, v1}, Lׅ/a21;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 54
    .line 55
    .line 56
    invoke-static {p0, p2, p5, v0}, Lׅ/i21;->B(Ljava/lang/Object;Landroid/hardware/usb/UsbManager;Lׅ/f21;Lkotlin/jvm/functions/Function3;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    return p0
.end method

.method public static final А(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/c21;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/c21;->H:Lׅ/g21;

    .line 4
    .line 5
    iget v2, v0, Lׅ/c21;->р:I

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/c21;->О:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v1, Lׅ/g21;->B:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 10
    .line 11
    iget-boolean v5, v1, Lׅ/g21;->у:Z

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    iget-boolean v0, v1, Lׅ/g21;->y:Z

    .line 16
    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v5, 0x1

    .line 19
    iput-boolean v5, v1, Lׅ/g21;->у:Z

    .line 20
    .line 21
    sget-object v6, Lׅ/l30;->K:Lׅ/l30;

    .line 22
    .line 23
    iget-object v6, v6, Lׅ/y40;->А:Lׅ/k30;

    .line 24
    .line 25
    iget v6, v6, Lׅ/k30;->В:I

    .line 26
    .line 27
    invoke-static {}, Lׅ/l30;->g()Lׅ/y30;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    iget-object v7, v7, Lׅ/x30;->А:Lׅ/k30;

    .line 32
    .line 33
    iget v7, v7, Lׅ/k30;->В:I

    .line 34
    .line 35
    iget v8, v1, Lׅ/g21;->Х:I

    .line 36
    .line 37
    const/4 v9, 0x3

    .line 38
    const/4 v10, 0x0

    .line 39
    if-ltz v8, :cond_1

    .line 40
    .line 41
    iget v11, v1, Lׅ/g21;->X:I

    .line 42
    .line 43
    if-ne v6, v11, :cond_1

    .line 44
    .line 45
    iget v11, v1, Lׅ/g21;->x:I

    .line 46
    .line 47
    if-ne v7, v11, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-static {v4, v10}, Lׅ/u12;->B(Lcom/auris/audioplayer/plugin/NativePluginManager;Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    invoke-static {v9}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v11

    .line 58
    const-string v12, "_"

    .line 59
    .line 60
    invoke-static {v11, v12}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v11

    .line 64
    invoke-static {}, Lׅ/l30;->g()Lׅ/y30;

    .line 65
    .line 66
    .line 67
    move-result-object v12

    .line 68
    iget-object v13, v12, Lׅ/x30;->A:Lj$/util/concurrent/ConcurrentHashMap;

    .line 69
    .line 70
    invoke-virtual {v13}, Lj$/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 71
    .line 72
    .line 73
    move-result-object v13

    .line 74
    invoke-interface {v13}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v13

    .line 78
    :cond_2
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v14

    .line 82
    if-eqz v14, :cond_4

    .line 83
    .line 84
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v14

    .line 88
    check-cast v14, Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v14, v11}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v15

    .line 94
    if-eqz v15, :cond_2

    .line 95
    .line 96
    or-int/lit8 v8, v8, 0x2

    .line 97
    .line 98
    invoke-virtual {v12, v14, v10}, Lׅ/x30;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v14

    .line 102
    const-string v15, "com.auris.audioplayer/output.usbx"

    .line 103
    .line 104
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v14

    .line 108
    if-eqz v14, :cond_3

    .line 109
    .line 110
    const/4 v8, 0x3

    .line 111
    :cond_3
    if-ne v8, v9, :cond_2

    .line 112
    .line 113
    :cond_4
    iget v11, v1, Lׅ/g21;->Х:I

    .line 114
    .line 115
    if-eq v8, v11, :cond_5

    .line 116
    .line 117
    if-ltz v11, :cond_5

    .line 118
    .line 119
    new-instance v12, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    const-string v13, "getCachedConfigState "

    .line 122
    .line 123
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v11, "=>"

    .line 130
    .line 131
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    const-string v12, "PSRouterUsbExclusiveLock"

    .line 142
    .line 143
    invoke-static {v12, v11}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 144
    .line 145
    .line 146
    :cond_5
    iput v8, v1, Lׅ/g21;->Х:I

    .line 147
    .line 148
    iput v6, v1, Lׅ/g21;->X:I

    .line 149
    .line 150
    iput v7, v1, Lׅ/g21;->x:I

    .line 151
    .line 152
    :goto_0
    and-int/lit8 v6, v8, 0x1

    .line 153
    .line 154
    const/4 v7, 0x0

    .line 155
    if-nez v6, :cond_6

    .line 156
    .line 157
    iput-object v10, v1, Lׅ/g21;->A:Ljava/lang/String;

    .line 158
    .line 159
    return v7

    .line 160
    :cond_6
    iget-object v6, v1, Lׅ/g21;->В:Lcom/auris/audioplayer/player/PlayerService;

    .line 161
    .line 162
    invoke-static {v6}, Lׅ/i21;->Х(Lcom/auris/audioplayer/player/PlayerService;)Lׅ/q52;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    if-eqz v6, :cond_7

    .line 167
    .line 168
    iget-object v11, v6, Lׅ/q52;->B:Ljava/lang/String;

    .line 169
    .line 170
    iget-object v12, v1, Lׅ/g21;->A:Ljava/lang/String;

    .line 171
    .line 172
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v11

    .line 176
    if-nez v11, :cond_8

    .line 177
    .line 178
    :cond_7
    iput-object v10, v1, Lׅ/g21;->A:Ljava/lang/String;

    .line 179
    .line 180
    :cond_8
    if-nez v6, :cond_9

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_9
    iget-object v11, v6, Lׅ/q52;->В:Ljava/lang/String;

    .line 184
    .line 185
    if-ne v2, v9, :cond_a

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_a
    and-int/lit8 v2, v8, 0x2

    .line 189
    .line 190
    if-eqz v2, :cond_c

    .line 191
    .line 192
    invoke-static/range {p0 .. p5}, Lׅ/c21;->A(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/c21;)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_b

    .line 197
    .line 198
    move-object/from16 v0, p1

    .line 199
    .line 200
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v0, Ljava/lang/String;

    .line 203
    .line 204
    move-object v3, v0

    .line 205
    goto :goto_1

    .line 206
    :cond_b
    move-object v3, v10

    .line 207
    :goto_1
    if-nez v3, :cond_d

    .line 208
    .line 209
    :cond_c
    move-object v3, v11

    .line 210
    :cond_d
    :goto_2
    invoke-static {v4, v3}, Lׅ/u12;->B(Lcom/auris/audioplayer/plugin/NativePluginManager;Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-nez v0, :cond_e

    .line 215
    .line 216
    iput-object v10, v1, Lׅ/g21;->A:Ljava/lang/String;

    .line 217
    .line 218
    return v7

    .line 219
    :cond_e
    iget-object v0, v1, Lׅ/g21;->A:Ljava/lang/String;

    .line 220
    .line 221
    if-eqz v0, :cond_f

    .line 222
    .line 223
    :goto_3
    return v7

    .line 224
    :cond_f
    iput-object v6, v1, Lׅ/g21;->К:Lׅ/q52;

    .line 225
    .line 226
    iput-boolean v5, v1, Lׅ/g21;->y:Z

    .line 227
    .line 228
    return v5
.end method


# virtual methods
.method public final B(Z)V
    .locals 42

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    iget-boolean v0, v5, Lׅ/c21;->P:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_65

    .line 8
    .line 9
    :cond_0
    iget-object v0, v5, Lׅ/c21;->H:Lׅ/g21;

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    iput-boolean v6, v0, Lׅ/g21;->y:Z

    .line 13
    .line 14
    iput-boolean v6, v0, Lׅ/g21;->у:Z

    .line 15
    .line 16
    const/4 v7, 0x0

    .line 17
    iput-object v7, v0, Lׅ/g21;->К:Lׅ/q52;

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    sget-object v1, Lׅ/c21;->o:Lׅ/ec0;

    .line 22
    .line 23
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    monitor-enter v1

    .line 28
    :try_start_0
    sput-wide v2, Lׅ/c21;->C:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    monitor-exit v1

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    monitor-exit v1

    .line 34
    throw v0

    .line 35
    :cond_1
    :goto_0
    iget-object v1, v5, Lׅ/c21;->A:Landroid/media/MediaRouter;

    .line 36
    .line 37
    iget-object v0, v5, Lׅ/c21;->Х:Landroid/media/MediaRouter2;

    .line 38
    .line 39
    const/high16 v2, 0x800000

    .line 40
    .line 41
    const/4 v8, 0x1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    invoke-virtual {v1, v8}, Landroid/media/MediaRouter;->getSelectedRoute(I)Landroid/media/MediaRouter$RouteInfo;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1, v2}, Landroid/media/MediaRouter;->getSelectedRoute(I)Landroid/media/MediaRouter$RouteInfo;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    move-object v9, v3

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    move-object v4, v7

    .line 55
    move-object v9, v4

    .line 56
    :goto_1
    const/16 v10, 0x1e

    .line 57
    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 61
    .line 62
    if-lt v3, v10, :cond_4

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/media/MediaRouter2;->getSystemController()Landroid/media/MediaRouter2$RoutingController;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Landroid/media/MediaRouter2$RoutingController;->getSelectedRoutes()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {v0}, Lׅ/ug;->X(Ljava/lang/Object;)Landroid/media/MediaRoute2Info;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    invoke-static {v0}, Lׅ/i21;->Н(Landroid/media/MediaRoute2Info;)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    const/4 v3, 0x0

    .line 88
    :goto_2
    move-object v11, v0

    .line 89
    move v12, v3

    .line 90
    goto :goto_3

    .line 91
    :cond_4
    move-object v11, v7

    .line 92
    const/4 v12, 0x0

    .line 93
    :goto_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 94
    .line 95
    const/16 v13, 0x17

    .line 96
    .line 97
    if-gt v0, v13, :cond_5

    .line 98
    .line 99
    iget-object v3, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 100
    .line 101
    invoke-virtual {v3}, Landroid/media/AudioManager;->isBluetoothA2dpOn()Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_5

    .line 106
    .line 107
    const/4 v3, 0x1

    .line 108
    goto :goto_4

    .line 109
    :cond_5
    const/4 v3, 0x0

    .line 110
    :goto_4
    iget-object v14, v5, Lׅ/c21;->О:Ljava/lang/String;

    .line 111
    .line 112
    iget-object v15, v5, Lׅ/c21;->O:Ljava/lang/String;

    .line 113
    .line 114
    new-instance v10, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 115
    .line 116
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 117
    .line 118
    .line 119
    new-instance v7, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 120
    .line 121
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 122
    .line 123
    .line 124
    new-instance v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 125
    .line 126
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 127
    .line 128
    .line 129
    new-instance v13, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 130
    .line 131
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 132
    .line 133
    .line 134
    new-instance v8, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 135
    .line 136
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 137
    .line 138
    .line 139
    sget-boolean v19, Lׅ/e21;->В:Z

    .line 140
    .line 141
    if-nez v19, :cond_6

    .line 142
    .line 143
    const/high16 v19, 0x800000

    .line 144
    .line 145
    iget-object v2, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 146
    .line 147
    invoke-static {v2}, Lׅ/i21;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    goto :goto_5

    .line 152
    :cond_6
    const/high16 v19, 0x800000

    .line 153
    .line 154
    const/4 v2, 0x0

    .line 155
    :goto_5
    iput-object v2, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 156
    .line 157
    new-instance v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 158
    .line 159
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 160
    .line 161
    .line 162
    if-eqz v4, :cond_8

    .line 163
    .line 164
    invoke-virtual {v4}, Landroid/media/MediaRouter$RouteInfo;->getSupportedTypes()I

    .line 165
    .line 166
    .line 167
    move-result v20

    .line 168
    move-object/from16 v21, v2

    .line 169
    .line 170
    and-int v2, v20, v19

    .line 171
    .line 172
    move/from16 v20, v3

    .line 173
    .line 174
    const/high16 v3, 0x800000

    .line 175
    .line 176
    if-ne v2, v3, :cond_9

    .line 177
    .line 178
    invoke-virtual {v4}, Landroid/media/MediaRouter$RouteInfo;->getPlaybackType()I

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    const/4 v3, 0x1

    .line 183
    if-eq v2, v3, :cond_7

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_7
    const/4 v2, 0x1

    .line 187
    goto :goto_7

    .line 188
    :cond_8
    move-object/from16 v21, v2

    .line 189
    .line 190
    move/from16 v20, v3

    .line 191
    .line 192
    :cond_9
    :goto_6
    const/4 v2, 0x0

    .line 193
    :goto_7
    const/16 v3, 0x17

    .line 194
    .line 195
    const/16 v22, 0x3

    .line 196
    .line 197
    if-lt v0, v3, :cond_c

    .line 198
    .line 199
    sget-boolean v0, Lׅ/e21;->А:Z

    .line 200
    .line 201
    if-eqz v0, :cond_c

    .line 202
    .line 203
    if-nez v2, :cond_c

    .line 204
    .line 205
    sget-object v0, Lׅ/i21;->В:[I

    .line 206
    .line 207
    const-string v3, ""

    .line 208
    .line 209
    move/from16 v23, v2

    .line 210
    .line 211
    const-string v2, "PSRouterUtils"

    .line 212
    .line 213
    :try_start_1
    invoke-static/range {v22 .. v22}, Landroid/media/AudioTrack;->getNativeOutputSampleRate(I)I

    .line 214
    .line 215
    .line 216
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_8

    .line 217
    move-object/from16 v24, v15

    .line 218
    .line 219
    const v15, 0xbb80

    .line 220
    .line 221
    .line 222
    if-le v0, v15, :cond_a

    .line 223
    .line 224
    const v0, 0xbb80

    .line 225
    .line 226
    .line 227
    :cond_a
    :try_start_2
    new-instance v15, Landroid/media/AudioTrack$Builder;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_7

    .line 228
    .line 229
    :try_start_3
    new-instance v15, Landroid/media/AudioTrack$Builder;

    .line 230
    .line 231
    invoke-direct {v15}, Landroid/media/AudioTrack$Builder;-><init>()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    .line 232
    .line 233
    .line 234
    move-object/from16 v25, v14

    .line 235
    .line 236
    :try_start_4
    new-instance v14, Landroid/media/AudioFormat$Builder;

    .line 237
    .line 238
    invoke-direct {v14}, Landroid/media/AudioFormat$Builder;-><init>()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 239
    .line 240
    .line 241
    move-object/from16 v26, v11

    .line 242
    .line 243
    const/4 v11, 0x4

    .line 244
    :try_start_5
    invoke-virtual {v14, v11}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 245
    .line 246
    .line 247
    move-result-object v14

    .line 248
    invoke-virtual {v14, v0}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    const/16 v14, 0xc

    .line 253
    .line 254
    invoke-virtual {v0, v14}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {v0}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-virtual {v15, v0}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    new-instance v14, Landroid/media/AudioAttributes$Builder;

    .line 267
    .line 268
    invoke-direct {v14}, Landroid/media/AudioAttributes$Builder;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 269
    .line 270
    .line 271
    const/4 v15, 0x2

    .line 272
    :try_start_6
    invoke-virtual {v14, v15}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 273
    .line 274
    .line 275
    move-result-object v14

    .line 276
    const/4 v11, 0x1

    .line 277
    invoke-virtual {v14, v11}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 278
    .line 279
    .line 280
    move-result-object v14

    .line 281
    invoke-virtual {v14}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 282
    .line 283
    .line 284
    move-result-object v11

    .line 285
    invoke-virtual {v0, v11}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    const/16 v11, 0x400

    .line 290
    .line 291
    invoke-virtual {v0, v11}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    const/4 v11, 0x0

    .line 296
    invoke-virtual {v0, v11}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-virtual {v0}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    .line 301
    .line 302
    .line 303
    move-result-object v11
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 304
    :try_start_7
    invoke-virtual {v11}, Landroid/media/AudioTrack;->getRoutedDevice()Landroid/media/AudioDeviceInfo;

    .line 305
    .line 306
    .line 307
    move-result-object v14
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 308
    :try_start_8
    invoke-virtual {v11}, Landroid/media/AudioTrack;->release()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 309
    .line 310
    .line 311
    goto :goto_d

    .line 312
    :catchall_1
    move-exception v0

    .line 313
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 314
    .line 315
    .line 316
    goto :goto_d

    .line 317
    :catchall_2
    move-exception v0

    .line 318
    goto :goto_a

    .line 319
    :catchall_3
    move-exception v0

    .line 320
    :goto_8
    const/4 v11, 0x0

    .line 321
    goto :goto_a

    .line 322
    :catchall_4
    move-exception v0

    .line 323
    :goto_9
    const/4 v15, 0x2

    .line 324
    goto :goto_8

    .line 325
    :catchall_5
    move-exception v0

    .line 326
    move-object/from16 v26, v11

    .line 327
    .line 328
    goto :goto_9

    .line 329
    :catchall_6
    move-exception v0

    .line 330
    move-object/from16 v26, v11

    .line 331
    .line 332
    move-object/from16 v25, v14

    .line 333
    .line 334
    goto :goto_9

    .line 335
    :catchall_7
    move-exception v0

    .line 336
    move-object/from16 v26, v11

    .line 337
    .line 338
    move-object/from16 v25, v14

    .line 339
    .line 340
    goto :goto_9

    .line 341
    :catchall_8
    move-exception v0

    .line 342
    move-object/from16 v26, v11

    .line 343
    .line 344
    move-object/from16 v25, v14

    .line 345
    .line 346
    move-object/from16 v24, v15

    .line 347
    .line 348
    goto :goto_9

    .line 349
    :goto_a
    :try_start_9
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_a

    .line 350
    .line 351
    .line 352
    if-eqz v11, :cond_d

    .line 353
    .line 354
    :try_start_a
    invoke-virtual {v11}, Landroid/media/AudioTrack;->release()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    .line 355
    .line 356
    .line 357
    goto :goto_c

    .line 358
    :catchall_9
    move-exception v0

    .line 359
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 360
    .line 361
    .line 362
    goto :goto_c

    .line 363
    :catchall_a
    move-exception v0

    .line 364
    move-object v1, v0

    .line 365
    if-eqz v11, :cond_b

    .line 366
    .line 367
    :try_start_b
    invoke-virtual {v11}, Landroid/media/AudioTrack;->release()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_b

    .line 368
    .line 369
    .line 370
    goto :goto_b

    .line 371
    :catchall_b
    move-exception v0

    .line 372
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 373
    .line 374
    .line 375
    :cond_b
    :goto_b
    throw v1

    .line 376
    :cond_c
    move/from16 v23, v2

    .line 377
    .line 378
    move-object/from16 v26, v11

    .line 379
    .line 380
    move-object/from16 v25, v14

    .line 381
    .line 382
    move-object/from16 v24, v15

    .line 383
    .line 384
    const/4 v15, 0x2

    .line 385
    :cond_d
    :goto_c
    const/4 v14, 0x0

    .line 386
    :goto_d
    new-instance v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 387
    .line 388
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 389
    .line 390
    .line 391
    new-instance v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 392
    .line 393
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 394
    .line 395
    .line 396
    new-instance v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 397
    .line 398
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 399
    .line 400
    .line 401
    new-instance v11, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 402
    .line 403
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 404
    .line 405
    .line 406
    if-eqz v23, :cond_f

    .line 407
    .line 408
    if-eqz v4, :cond_e

    .line 409
    .line 410
    iget-object v0, v5, Lׅ/c21;->В:Lcom/auris/audioplayer/player/PlayerService;

    .line 411
    .line 412
    invoke-virtual {v4, v0}, Landroid/media/MediaRouter$RouteInfo;->getName(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    if-eqz v0, :cond_e

    .line 417
    .line 418
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    goto :goto_e

    .line 423
    :cond_e
    const/4 v0, 0x0

    .line 424
    :goto_e
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 425
    .line 426
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 427
    .line 428
    move-object/from16 v8, v21

    .line 429
    .line 430
    move-object/from16 v12, v24

    .line 431
    .line 432
    move-object/from16 v11, v26

    .line 433
    .line 434
    const/4 v3, 0x5

    .line 435
    :goto_f
    move-object/from16 v21, v9

    .line 436
    .line 437
    move-object/from16 v9, v25

    .line 438
    .line 439
    goto/16 :goto_4c

    .line 440
    .line 441
    :cond_f
    sget-boolean v4, Lׅ/e21;->В:Z

    .line 442
    .line 443
    if-nez v4, :cond_11

    .line 444
    .line 445
    if-eqz v9, :cond_11

    .line 446
    .line 447
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getPlaybackStream()I

    .line 448
    .line 449
    .line 450
    move-result v4

    .line 451
    const/4 v15, 0x3

    .line 452
    if-ne v4, v15, :cond_11

    .line 453
    .line 454
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getPresentationDisplay()Landroid/view/Display;

    .line 455
    .line 456
    .line 457
    move-result-object v4

    .line 458
    if-eqz v4, :cond_11

    .line 459
    .line 460
    sget-boolean v4, Lׅ/s41;->х:Z

    .line 461
    .line 462
    if-eqz v4, :cond_10

    .line 463
    .line 464
    goto :goto_10

    .line 465
    :cond_10
    const/4 v0, 0x0

    .line 466
    goto :goto_13

    .line 467
    :cond_11
    :goto_10
    iget-object v4, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 468
    .line 469
    iget-object v15, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 470
    .line 471
    sget-object v27, Lׅ/i21;->В:[I

    .line 472
    .line 473
    move-object/from16 v27, v0

    .line 474
    .line 475
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 476
    .line 477
    move-object/from16 v28, v2

    .line 478
    .line 479
    const/16 v2, 0x17

    .line 480
    .line 481
    if-lt v0, v2, :cond_16

    .line 482
    .line 483
    check-cast v15, [Landroid/media/AudioDeviceInfo;

    .line 484
    .line 485
    if-nez v15, :cond_12

    .line 486
    .line 487
    invoke-static {v4}, Lׅ/i21;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 488
    .line 489
    .line 490
    move-result-object v15

    .line 491
    :cond_12
    if-eqz v15, :cond_16

    .line 492
    .line 493
    array-length v0, v15

    .line 494
    const/4 v2, 0x0

    .line 495
    :goto_11
    if-ge v2, v0, :cond_16

    .line 496
    .line 497
    aget-object v4, v15, v2

    .line 498
    .line 499
    move/from16 v29, v0

    .line 500
    .line 501
    if-eqz v4, :cond_14

    .line 502
    .line 503
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 504
    .line 505
    .line 506
    move-result v0

    .line 507
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->isSink()Z

    .line 508
    .line 509
    .line 510
    move-result v30

    .line 511
    if-eqz v30, :cond_14

    .line 512
    .line 513
    move/from16 v30, v2

    .line 514
    .line 515
    const/16 v2, 0x19

    .line 516
    .line 517
    if-eq v0, v2, :cond_13

    .line 518
    .line 519
    const/16 v2, 0x2711

    .line 520
    .line 521
    if-ne v0, v2, :cond_15

    .line 522
    .line 523
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    const-string v2, "remote-submix"

    .line 528
    .line 529
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v0

    .line 533
    if-eqz v0, :cond_15

    .line 534
    .line 535
    :cond_13
    const/4 v0, 0x1

    .line 536
    goto :goto_12

    .line 537
    :cond_14
    move/from16 v30, v2

    .line 538
    .line 539
    :cond_15
    add-int/lit8 v2, v30, 0x1

    .line 540
    .line 541
    move/from16 v0, v29

    .line 542
    .line 543
    goto :goto_11

    .line 544
    :cond_16
    const/4 v0, 0x0

    .line 545
    :goto_12
    if-eqz v0, :cond_1a

    .line 546
    .line 547
    :goto_13
    if-nez v0, :cond_19

    .line 548
    .line 549
    if-eqz v9, :cond_17

    .line 550
    .line 551
    iget-object v0, v5, Lׅ/c21;->В:Lcom/auris/audioplayer/player/PlayerService;

    .line 552
    .line 553
    invoke-virtual {v9, v0}, Landroid/media/MediaRouter$RouteInfo;->getName(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    goto :goto_14

    .line 558
    :cond_17
    const/4 v0, 0x0

    .line 559
    :goto_14
    if-eqz v0, :cond_18

    .line 560
    .line 561
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object v0

    .line 565
    goto :goto_15

    .line 566
    :cond_18
    const/4 v0, 0x0

    .line 567
    :goto_15
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 568
    .line 569
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 570
    .line 571
    :cond_19
    move-object/from16 v8, v21

    .line 572
    .line 573
    move-object/from16 v12, v24

    .line 574
    .line 575
    move-object/from16 v11, v26

    .line 576
    .line 577
    const/4 v3, 0x4

    .line 578
    goto/16 :goto_f

    .line 579
    .line 580
    :cond_1a
    sget-object v15, Lׅ/i21;->В:[I

    .line 581
    .line 582
    const-string v0, "Unknown BT"

    .line 583
    .line 584
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 585
    .line 586
    const/16 v4, 0x17

    .line 587
    .line 588
    if-lt v2, v4, :cond_1c

    .line 589
    .line 590
    invoke-static {v14}, Lׅ/fw1;->o(Ljava/lang/Object;)Z

    .line 591
    .line 592
    .line 593
    move-result v2

    .line 594
    if-eqz v2, :cond_1c

    .line 595
    .line 596
    invoke-virtual {v14}, Landroid/media/AudioDeviceInfo;->isSink()Z

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    if-eqz v2, :cond_1c

    .line 601
    .line 602
    invoke-virtual {v14}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 603
    .line 604
    .line 605
    move-result v2

    .line 606
    invoke-static {v15, v2}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 607
    .line 608
    .line 609
    move-result v2

    .line 610
    if-eqz v2, :cond_1c

    .line 611
    .line 612
    invoke-virtual {v14}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 613
    .line 614
    .line 615
    move-result-object v2

    .line 616
    if-eqz v2, :cond_1b

    .line 617
    .line 618
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 619
    .line 620
    .line 621
    move-result-object v2

    .line 622
    :goto_16
    const/4 v4, 0x0

    .line 623
    goto :goto_17

    .line 624
    :cond_1b
    const/4 v2, 0x0

    .line 625
    goto :goto_16

    .line 626
    :goto_17
    invoke-static {v2, v0, v4}, Lׅ/i21;->A(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    invoke-static {v14}, Lׅ/i21;->х(Landroid/media/AudioDeviceInfo;)Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    iput-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 634
    .line 635
    const/4 v0, 0x1

    .line 636
    goto :goto_18

    .line 637
    :cond_1c
    const/4 v0, 0x0

    .line 638
    :goto_18
    if-nez v0, :cond_1e

    .line 639
    .line 640
    if-nez v14, :cond_20

    .line 641
    .line 642
    sget-boolean v0, Lׅ/e21;->В:Z

    .line 643
    .line 644
    if-nez v0, :cond_1d

    .line 645
    .line 646
    sget-boolean v29, Lׅ/e21;->B:Z

    .line 647
    .line 648
    if-eqz v29, :cond_1f

    .line 649
    .line 650
    :cond_1d
    if-eqz v26, :cond_1f

    .line 651
    .line 652
    invoke-static {v15, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 653
    .line 654
    .line 655
    move-result v29

    .line 656
    if-eqz v29, :cond_1f

    .line 657
    .line 658
    sget-boolean v29, Lׅ/e21;->B:Z

    .line 659
    .line 660
    if-eqz v29, :cond_1e

    .line 661
    .line 662
    iget-object v4, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 663
    .line 664
    iget-object v2, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 665
    .line 666
    invoke-static {v4, v2, v1}, Lׅ/i21;->В(Landroid/media/AudioManager;Ljava/lang/Object;Landroid/media/MediaRouter;)Z

    .line 667
    .line 668
    .line 669
    move-result v2

    .line 670
    if-nez v2, :cond_1e

    .line 671
    .line 672
    goto :goto_1a

    .line 673
    :cond_1e
    :goto_19
    move-object v2, v8

    .line 674
    move-object v4, v11

    .line 675
    move-object/from16 v8, v21

    .line 676
    .line 677
    move-object/from16 v0, v27

    .line 678
    .line 679
    move-object/from16 v1, v28

    .line 680
    .line 681
    const/16 v11, 0x1a

    .line 682
    .line 683
    goto :goto_1d

    .line 684
    :cond_1f
    :goto_1a
    if-eqz v0, :cond_21

    .line 685
    .line 686
    if-eqz v0, :cond_20

    .line 687
    .line 688
    sget-boolean v0, Lׅ/e21;->A:Z

    .line 689
    .line 690
    if-eqz v0, :cond_20

    .line 691
    .line 692
    sget-object v0, Lׅ/i21;->A:[I

    .line 693
    .line 694
    invoke-static {v0, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 695
    .line 696
    .line 697
    move-result v0

    .line 698
    if-eqz v0, :cond_20

    .line 699
    .line 700
    goto :goto_1b

    .line 701
    :cond_20
    move-object v2, v8

    .line 702
    move-object v4, v11

    .line 703
    move-object/from16 v8, v21

    .line 704
    .line 705
    move-object/from16 v0, v27

    .line 706
    .line 707
    move-object/from16 v1, v28

    .line 708
    .line 709
    goto/16 :goto_2f

    .line 710
    .line 711
    :cond_21
    :goto_1b
    if-nez v20, :cond_22

    .line 712
    .line 713
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 714
    .line 715
    const/16 v2, 0x18

    .line 716
    .line 717
    if-lt v0, v2, :cond_20

    .line 718
    .line 719
    if-eqz v9, :cond_20

    .line 720
    .line 721
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getDeviceType()I

    .line 722
    .line 723
    .line 724
    move-result v2

    .line 725
    const/4 v4, 0x3

    .line 726
    if-ne v2, v4, :cond_20

    .line 727
    .line 728
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getPlaybackType()I

    .line 729
    .line 730
    .line 731
    move-result v2

    .line 732
    if-nez v2, :cond_20

    .line 733
    .line 734
    const/16 v2, 0x1a

    .line 735
    .line 736
    if-ge v0, v2, :cond_23

    .line 737
    .line 738
    if-eqz v1, :cond_20

    .line 739
    .line 740
    invoke-virtual {v1}, Landroid/media/MediaRouter;->getDefaultRoute()Landroid/media/MediaRouter$RouteInfo;

    .line 741
    .line 742
    .line 743
    move-result-object v0

    .line 744
    if-eq v9, v0, :cond_20

    .line 745
    .line 746
    goto :goto_1c

    .line 747
    :cond_22
    const/16 v2, 0x1a

    .line 748
    .line 749
    const/4 v4, 0x3

    .line 750
    :cond_23
    :goto_1c
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 751
    .line 752
    const/16 v2, 0x17

    .line 753
    .line 754
    if-lt v0, v2, :cond_1e

    .line 755
    .line 756
    const/16 v2, 0x1c

    .line 757
    .line 758
    if-gt v0, v2, :cond_24

    .line 759
    .line 760
    sget-boolean v0, Lׅ/s41;->В:Z

    .line 761
    .line 762
    if-nez v0, :cond_1e

    .line 763
    .line 764
    :cond_24
    iget-object v0, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 765
    .line 766
    iget-object v2, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 767
    .line 768
    invoke-static {v0, v2, v1}, Lׅ/i21;->В(Landroid/media/AudioManager;Ljava/lang/Object;Landroid/media/MediaRouter;)Z

    .line 769
    .line 770
    .line 771
    move-result v0

    .line 772
    if-eqz v0, :cond_20

    .line 773
    .line 774
    goto :goto_19

    .line 775
    :goto_1d
    invoke-static/range {v0 .. v5}, Lׅ/c21;->А(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/c21;)Z

    .line 776
    .line 777
    .line 778
    move-result v19

    .line 779
    if-nez v19, :cond_38

    .line 780
    .line 781
    iget-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 782
    .line 783
    if-eqz v0, :cond_28

    .line 784
    .line 785
    sget-boolean v0, Lׅ/e21;->В:Z

    .line 786
    .line 787
    if-eqz v0, :cond_25

    .line 788
    .line 789
    if-eqz v26, :cond_25

    .line 790
    .line 791
    invoke-static {v15, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 792
    .line 793
    .line 794
    move-result v0

    .line 795
    if-nez v0, :cond_28

    .line 796
    .line 797
    :cond_25
    iget-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 798
    .line 799
    check-cast v0, Ljava/lang/CharSequence;

    .line 800
    .line 801
    if-eqz v0, :cond_27

    .line 802
    .line 803
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 804
    .line 805
    .line 806
    move-result v0

    .line 807
    if-nez v0, :cond_26

    .line 808
    .line 809
    goto :goto_1e

    .line 810
    :cond_26
    iget-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 811
    .line 812
    check-cast v0, Ljava/lang/String;

    .line 813
    .line 814
    goto :goto_1f

    .line 815
    :cond_27
    :goto_1e
    const/4 v0, 0x0

    .line 816
    :goto_1f
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 817
    .line 818
    :goto_20
    const/4 v11, 0x0

    .line 819
    const/4 v15, 0x3

    .line 820
    goto/16 :goto_2e

    .line 821
    .line 822
    :cond_28
    if-eqz v26, :cond_29

    .line 823
    .line 824
    invoke-static {v15, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 825
    .line 826
    .line 827
    move-result v0

    .line 828
    if-eqz v0, :cond_29

    .line 829
    .line 830
    invoke-virtual/range {v26 .. v26}, Landroid/media/MediaRoute2Info;->getName()Ljava/lang/CharSequence;

    .line 831
    .line 832
    .line 833
    move-result-object v0

    .line 834
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 839
    .line 840
    goto :goto_20

    .line 841
    :cond_29
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 842
    .line 843
    const/16 v1, 0x18

    .line 844
    .line 845
    if-lt v0, v1, :cond_2a

    .line 846
    .line 847
    if-eqz v9, :cond_2a

    .line 848
    .line 849
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getDeviceType()I

    .line 850
    .line 851
    .line 852
    move-result v1

    .line 853
    invoke-static {v15, v1}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 854
    .line 855
    .line 856
    move-result v1

    .line 857
    if-eqz v1, :cond_2a

    .line 858
    .line 859
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getName()Ljava/lang/CharSequence;

    .line 860
    .line 861
    .line 862
    move-result-object v0

    .line 863
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 864
    .line 865
    .line 866
    move-result-object v0

    .line 867
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 868
    .line 869
    goto :goto_20

    .line 870
    :cond_2a
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 871
    .line 872
    const-string v2, ""

    .line 873
    .line 874
    const-string v3, "PSRouterUtils"

    .line 875
    .line 876
    const/16 v4, 0x17

    .line 877
    .line 878
    if-lt v0, v4, :cond_34

    .line 879
    .line 880
    if-lt v0, v11, :cond_2d

    .line 881
    .line 882
    :try_start_c
    sget-object v4, Lcom/auris/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;
    :try_end_c
    .catch Ljava/lang/SecurityException; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_d

    .line 883
    .line 884
    if-eqz v4, :cond_2d

    .line 885
    .line 886
    :try_start_d
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothDevice;->getAlias()Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_c

    .line 890
    goto :goto_21

    .line 891
    :catchall_c
    nop

    .line 892
    const/4 v0, 0x0

    .line 893
    :goto_21
    if-eqz v0, :cond_2b

    .line 894
    .line 895
    :try_start_e
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 896
    .line 897
    .line 898
    move-result v1
    :try_end_e
    .catch Ljava/lang/SecurityException; {:try_start_e .. :try_end_e} :catch_0
    .catchall {:try_start_e .. :try_end_e} :catchall_d

    .line 899
    if-nez v1, :cond_2c

    .line 900
    .line 901
    goto :goto_22

    .line 902
    :catchall_d
    move-exception v0

    .line 903
    const/4 v15, 0x3

    .line 904
    goto/16 :goto_2a

    .line 905
    .line 906
    :catch_0
    move-exception v0

    .line 907
    const/4 v15, 0x3

    .line 908
    goto/16 :goto_2b

    .line 909
    .line 910
    :cond_2b
    :goto_22
    :try_start_f
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 911
    .line 912
    .line 913
    move-result-object v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_e

    .line 914
    :catchall_e
    :cond_2c
    :try_start_10
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 915
    .line 916
    .line 917
    move-result-object v0

    .line 918
    const/4 v11, 0x0

    .line 919
    const/4 v15, 0x3

    .line 920
    :goto_23
    const/16 v18, 0x0

    .line 921
    .line 922
    goto/16 :goto_2d

    .line 923
    .line 924
    :cond_2d
    check-cast v1, [Landroid/media/AudioDeviceInfo;

    .line 925
    .line 926
    if-lt v0, v11, :cond_2f

    .line 927
    .line 928
    if-eqz v9, :cond_2f

    .line 929
    .line 930
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getDeviceType()I

    .line 931
    .line 932
    .line 933
    move-result v0
    :try_end_10
    .catch Ljava/lang/SecurityException; {:try_start_10 .. :try_end_10} :catch_0
    .catchall {:try_start_10 .. :try_end_10} :catchall_d

    .line 934
    const/4 v15, 0x3

    .line 935
    if-ne v0, v15, :cond_30

    .line 936
    .line 937
    :try_start_11
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getName()Ljava/lang/CharSequence;

    .line 938
    .line 939
    .line 940
    move-result-object v0

    .line 941
    if-eqz v0, :cond_30

    .line 942
    .line 943
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 944
    .line 945
    .line 946
    move-result v4

    .line 947
    if-nez v4, :cond_2e

    .line 948
    .line 949
    goto :goto_25

    .line 950
    :cond_2e
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 951
    .line 952
    .line 953
    move-result-object v0

    .line 954
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 955
    .line 956
    .line 957
    move-result-object v0

    .line 958
    :goto_24
    const/4 v11, 0x0

    .line 959
    goto :goto_23

    .line 960
    :catchall_f
    move-exception v0

    .line 961
    goto :goto_2a

    .line 962
    :catch_1
    move-exception v0

    .line 963
    goto :goto_2b

    .line 964
    :cond_2f
    const/4 v15, 0x3

    .line 965
    :cond_30
    :goto_25
    if-eqz v1, :cond_35

    .line 966
    .line 967
    array-length v0, v1

    .line 968
    add-int/lit8 v0, v0, -0x1

    .line 969
    .line 970
    if-ltz v0, :cond_35

    .line 971
    .line 972
    :goto_26
    add-int/lit8 v4, v0, -0x1

    .line 973
    .line 974
    aget-object v0, v1, v0

    .line 975
    .line 976
    if-eqz v0, :cond_32

    .line 977
    .line 978
    invoke-virtual {v0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 979
    .line 980
    .line 981
    move-result v6

    .line 982
    sget-object v11, Lׅ/i21;->В:[I

    .line 983
    .line 984
    invoke-static {v11, v6}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 985
    .line 986
    .line 987
    move-result v6

    .line 988
    if-eqz v6, :cond_32

    .line 989
    .line 990
    invoke-virtual {v0}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 991
    .line 992
    .line 993
    move-result-object v0

    .line 994
    if-eqz v0, :cond_32

    .line 995
    .line 996
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 997
    .line 998
    .line 999
    move-result v6

    .line 1000
    if-nez v6, :cond_31

    .line 1001
    .line 1002
    goto :goto_27

    .line 1003
    :cond_31
    const-string v6, "null"

    .line 1004
    .line 1005
    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1006
    .line 1007
    .line 1008
    move-result v6

    .line 1009
    if-nez v6, :cond_32

    .line 1010
    .line 1011
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v0

    .line 1015
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v0

    .line 1019
    goto :goto_24

    .line 1020
    :cond_32
    :goto_27
    if-gez v4, :cond_33

    .line 1021
    .line 1022
    goto :goto_28

    .line 1023
    :cond_33
    move v0, v4

    .line 1024
    goto :goto_26

    .line 1025
    :cond_34
    const/4 v15, 0x3

    .line 1026
    :cond_35
    :goto_28
    if-eqz v9, :cond_37

    .line 1027
    .line 1028
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getName()Ljava/lang/CharSequence;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v0

    .line 1032
    if-eqz v0, :cond_37

    .line 1033
    .line 1034
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 1035
    .line 1036
    .line 1037
    move-result v1

    .line 1038
    if-nez v1, :cond_36

    .line 1039
    .line 1040
    goto :goto_29

    .line 1041
    :cond_36
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v0

    .line 1045
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v0
    :try_end_11
    .catch Ljava/lang/SecurityException; {:try_start_11 .. :try_end_11} :catch_1
    .catchall {:try_start_11 .. :try_end_11} :catchall_f

    .line 1049
    goto :goto_24

    .line 1050
    :cond_37
    :goto_29
    const/4 v11, 0x0

    .line 1051
    goto :goto_2c

    .line 1052
    :goto_2a
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1053
    .line 1054
    .line 1055
    goto :goto_29

    .line 1056
    :goto_2b
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1057
    .line 1058
    .line 1059
    goto :goto_29

    .line 1060
    :goto_2c
    filled-new-array {v11, v11}, [Ljava/lang/String;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v0

    .line 1064
    goto/16 :goto_23

    .line 1065
    .line 1066
    :goto_2d
    aget-object v0, v0, v18

    .line 1067
    .line 1068
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1069
    .line 1070
    :goto_2e
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1071
    .line 1072
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1073
    .line 1074
    move-object/from16 v21, v9

    .line 1075
    .line 1076
    move-object/from16 v12, v24

    .line 1077
    .line 1078
    move-object/from16 v9, v25

    .line 1079
    .line 1080
    move-object/from16 v11, v26

    .line 1081
    .line 1082
    const/4 v3, 0x2

    .line 1083
    goto/16 :goto_4c

    .line 1084
    .line 1085
    :cond_38
    const/4 v11, 0x0

    .line 1086
    const/4 v15, 0x3

    .line 1087
    iput-object v11, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1088
    .line 1089
    iput-object v11, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1090
    .line 1091
    iget-object v11, v5, Lׅ/c21;->H:Lׅ/g21;

    .line 1092
    .line 1093
    iget-boolean v11, v11, Lׅ/g21;->х:Z

    .line 1094
    .line 1095
    if-nez v11, :cond_39

    .line 1096
    .line 1097
    const-string v11, "PSRouter"

    .line 1098
    .line 1099
    const-string v15, "handleRouteChanged BT vetoed by exclusiveUsbOwned"

    .line 1100
    .line 1101
    invoke-static {v11, v15}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1102
    .line 1103
    .line 1104
    :cond_39
    :goto_2f
    sget-object v11, Lׅ/i21;->B:[I

    .line 1105
    .line 1106
    const-string v15, "Unknown USB"

    .line 1107
    .line 1108
    move-object/from16 v27, v0

    .line 1109
    .line 1110
    new-instance v0, Lׅ/wb2;

    .line 1111
    .line 1112
    invoke-direct {v0, v6, v13, v8, v14}, Lׅ/wb2;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/Object;)V

    .line 1113
    .line 1114
    .line 1115
    move-object/from16 v28, v1

    .line 1116
    .line 1117
    const/4 v1, 0x1

    .line 1118
    invoke-static {v14, v11, v15, v1, v0}, Lׅ/i21;->Р(Ljava/lang/Object;[ILjava/lang/String;ZLkotlin/jvm/functions/Function2;)Z

    .line 1119
    .line 1120
    .line 1121
    move-result v0

    .line 1122
    if-nez v0, :cond_4e

    .line 1123
    .line 1124
    if-nez v14, :cond_45

    .line 1125
    .line 1126
    sget-boolean v0, Lׅ/e21;->В:Z

    .line 1127
    .line 1128
    if-eqz v0, :cond_42

    .line 1129
    .line 1130
    if-eqz v26, :cond_3a

    .line 1131
    .line 1132
    move-object/from16 v1, v26

    .line 1133
    .line 1134
    goto :goto_30

    .line 1135
    :cond_3a
    const/4 v1, 0x0

    .line 1136
    :goto_30
    if-eqz v1, :cond_42

    .line 1137
    .line 1138
    invoke-static {v11, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 1139
    .line 1140
    .line 1141
    move-result v1

    .line 1142
    if-eqz v1, :cond_41

    .line 1143
    .line 1144
    if-nez v26, :cond_3b

    .line 1145
    .line 1146
    move/from16 v19, v0

    .line 1147
    .line 1148
    move-object/from16 v20, v3

    .line 1149
    .line 1150
    move-object/from16 v21, v9

    .line 1151
    .line 1152
    move-object/from16 v11, v26

    .line 1153
    .line 1154
    const/4 v0, 0x0

    .line 1155
    :goto_31
    const/4 v9, 0x2

    .line 1156
    goto :goto_32

    .line 1157
    :cond_3b
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1158
    .line 1159
    const/16 v11, 0x1c

    .line 1160
    .line 1161
    if-lt v1, v11, :cond_3d

    .line 1162
    .line 1163
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1164
    .line 1165
    if-nez v1, :cond_3c

    .line 1166
    .line 1167
    iget-object v1, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 1168
    .line 1169
    invoke-static {v1}, Lׅ/i21;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v1

    .line 1173
    iput-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1174
    .line 1175
    :cond_3c
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1176
    .line 1177
    new-instance v15, Lׅ/b21;

    .line 1178
    .line 1179
    const/4 v11, 0x1

    .line 1180
    invoke-direct {v15, v10, v7, v8, v11}, Lׅ/b21;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1181
    .line 1182
    .line 1183
    move-object/from16 v11, v26

    .line 1184
    .line 1185
    invoke-static {v1, v11, v15}, Lׅ/i21;->P(Ljava/lang/Object;Landroid/media/MediaRoute2Info;Lkotlin/jvm/functions/Function3;)Z

    .line 1186
    .line 1187
    .line 1188
    move-result v1

    .line 1189
    if-eqz v1, :cond_3e

    .line 1190
    .line 1191
    move/from16 v19, v0

    .line 1192
    .line 1193
    move-object/from16 v20, v3

    .line 1194
    .line 1195
    move-object/from16 v21, v9

    .line 1196
    .line 1197
    const/4 v0, 0x1

    .line 1198
    goto :goto_31

    .line 1199
    :cond_3d
    move-object/from16 v11, v26

    .line 1200
    .line 1201
    :cond_3e
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1202
    .line 1203
    if-nez v1, :cond_3f

    .line 1204
    .line 1205
    iget-object v1, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 1206
    .line 1207
    invoke-static {v1}, Lׅ/i21;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v1

    .line 1211
    iput-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1212
    .line 1213
    :cond_3f
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1214
    .line 1215
    iget-object v15, v5, Lׅ/c21;->y:Lׅ/i7;

    .line 1216
    .line 1217
    invoke-virtual {v15}, Lׅ/i7;->getValue()Ljava/lang/Object;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v15

    .line 1221
    check-cast v15, Landroid/hardware/usb/UsbManager;

    .line 1222
    .line 1223
    move/from16 v19, v0

    .line 1224
    .line 1225
    iget-object v0, v5, Lׅ/c21;->К:Lׅ/f21;

    .line 1226
    .line 1227
    move-object/from16 v20, v3

    .line 1228
    .line 1229
    new-instance v3, Lׅ/a21;

    .line 1230
    .line 1231
    move-object/from16 v21, v9

    .line 1232
    .line 1233
    const/4 v9, 0x2

    .line 1234
    invoke-direct {v3, v10, v7, v8, v9}, Lׅ/a21;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1235
    .line 1236
    .line 1237
    invoke-static {v1, v15, v0, v3}, Lׅ/i21;->B(Ljava/lang/Object;Landroid/hardware/usb/UsbManager;Lׅ/f21;Lkotlin/jvm/functions/Function3;)Z

    .line 1238
    .line 1239
    .line 1240
    move-result v0

    .line 1241
    :goto_32
    if-nez v0, :cond_40

    .line 1242
    .line 1243
    goto :goto_34

    .line 1244
    :cond_40
    move-object/from16 v3, v20

    .line 1245
    .line 1246
    :goto_33
    move-object/from16 v0, v27

    .line 1247
    .line 1248
    move-object/from16 v1, v28

    .line 1249
    .line 1250
    goto/16 :goto_3b

    .line 1251
    .line 1252
    :cond_41
    move/from16 v19, v0

    .line 1253
    .line 1254
    move-object/from16 v20, v3

    .line 1255
    .line 1256
    move-object/from16 v21, v9

    .line 1257
    .line 1258
    move-object/from16 v11, v26

    .line 1259
    .line 1260
    const/4 v9, 0x2

    .line 1261
    :goto_34
    sget-object v0, Lׅ/i21;->А:[I

    .line 1262
    .line 1263
    invoke-static {v0, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 1264
    .line 1265
    .line 1266
    move-result v0

    .line 1267
    if-eqz v0, :cond_43

    .line 1268
    .line 1269
    iget-object v0, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 1270
    .line 1271
    invoke-static {v0}, Lׅ/i21;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v0

    .line 1275
    iput-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1276
    .line 1277
    iget-object v1, v5, Lׅ/c21;->y:Lׅ/i7;

    .line 1278
    .line 1279
    invoke-virtual {v1}, Lׅ/i7;->getValue()Ljava/lang/Object;

    .line 1280
    .line 1281
    .line 1282
    move-result-object v1

    .line 1283
    check-cast v1, Landroid/hardware/usb/UsbManager;

    .line 1284
    .line 1285
    iget-object v3, v5, Lׅ/c21;->К:Lׅ/f21;

    .line 1286
    .line 1287
    new-instance v15, Lׅ/a21;

    .line 1288
    .line 1289
    const/4 v9, 0x0

    .line 1290
    invoke-direct {v15, v10, v7, v8, v9}, Lׅ/a21;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1291
    .line 1292
    .line 1293
    invoke-static {v0, v1, v3, v15}, Lׅ/i21;->B(Ljava/lang/Object;Landroid/hardware/usb/UsbManager;Lׅ/f21;Lkotlin/jvm/functions/Function3;)Z

    .line 1294
    .line 1295
    .line 1296
    move-result v0

    .line 1297
    if-nez v0, :cond_40

    .line 1298
    .line 1299
    goto :goto_35

    .line 1300
    :cond_42
    move/from16 v19, v0

    .line 1301
    .line 1302
    move-object/from16 v20, v3

    .line 1303
    .line 1304
    move-object/from16 v21, v9

    .line 1305
    .line 1306
    move-object/from16 v11, v26

    .line 1307
    .line 1308
    :cond_43
    :goto_35
    if-nez v19, :cond_44

    .line 1309
    .line 1310
    iget-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1311
    .line 1312
    iget-object v1, v5, Lׅ/c21;->y:Lׅ/i7;

    .line 1313
    .line 1314
    invoke-virtual {v1}, Lׅ/i7;->getValue()Ljava/lang/Object;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v1

    .line 1318
    check-cast v1, Landroid/hardware/usb/UsbManager;

    .line 1319
    .line 1320
    iget-object v3, v5, Lׅ/c21;->К:Lׅ/f21;

    .line 1321
    .line 1322
    new-instance v9, Lׅ/a21;

    .line 1323
    .line 1324
    const/4 v15, 0x1

    .line 1325
    invoke-direct {v9, v10, v7, v8, v15}, Lׅ/a21;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1326
    .line 1327
    .line 1328
    invoke-static {v0, v1, v3, v9}, Lׅ/i21;->B(Ljava/lang/Object;Landroid/hardware/usb/UsbManager;Lׅ/f21;Lkotlin/jvm/functions/Function3;)Z

    .line 1329
    .line 1330
    .line 1331
    move-result v0

    .line 1332
    if-nez v0, :cond_40

    .line 1333
    .line 1334
    :cond_44
    move-object/from16 v3, v20

    .line 1335
    .line 1336
    :goto_36
    move-object/from16 v0, v27

    .line 1337
    .line 1338
    move-object/from16 v1, v28

    .line 1339
    .line 1340
    goto :goto_37

    .line 1341
    :cond_45
    move-object/from16 v21, v9

    .line 1342
    .line 1343
    move-object/from16 v11, v26

    .line 1344
    .line 1345
    goto :goto_36

    .line 1346
    :goto_37
    invoke-static/range {v0 .. v5}, Lׅ/c21;->А(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/c21;)Z

    .line 1347
    .line 1348
    .line 1349
    move-result v9

    .line 1350
    if-eqz v9, :cond_46

    .line 1351
    .line 1352
    goto/16 :goto_3b

    .line 1353
    .line 1354
    :cond_46
    sget-object v0, Lׅ/i21;->А:[I

    .line 1355
    .line 1356
    const-string v1, "Unknown Wired"

    .line 1357
    .line 1358
    const/4 v3, 0x0

    .line 1359
    const/4 v4, 0x0

    .line 1360
    invoke-static {v14, v0, v1, v4, v3}, Lׅ/i21;->Р(Ljava/lang/Object;[ILjava/lang/String;ZLkotlin/jvm/functions/Function2;)Z

    .line 1361
    .line 1362
    .line 1363
    move-result v1

    .line 1364
    if-nez v1, :cond_4c

    .line 1365
    .line 1366
    if-nez v14, :cond_4b

    .line 1367
    .line 1368
    sget-boolean v1, Lׅ/e21;->В:Z

    .line 1369
    .line 1370
    if-eqz v1, :cond_47

    .line 1371
    .line 1372
    if-eqz v11, :cond_47

    .line 1373
    .line 1374
    invoke-static {v0, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 1375
    .line 1376
    .line 1377
    move-result v0

    .line 1378
    if-nez v0, :cond_4c

    .line 1379
    .line 1380
    :cond_47
    if-nez v1, :cond_4b

    .line 1381
    .line 1382
    iget-object v0, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 1383
    .line 1384
    invoke-virtual {v0}, Landroid/media/AudioManager;->isWiredHeadsetOn()Z

    .line 1385
    .line 1386
    .line 1387
    move-result v0

    .line 1388
    if-nez v0, :cond_4c

    .line 1389
    .line 1390
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1391
    .line 1392
    const/16 v4, 0x17

    .line 1393
    .line 1394
    if-lt v0, v4, :cond_4b

    .line 1395
    .line 1396
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1397
    .line 1398
    if-lt v0, v4, :cond_4a

    .line 1399
    .line 1400
    check-cast v1, [Landroid/media/AudioDeviceInfo;

    .line 1401
    .line 1402
    if-eqz v1, :cond_4a

    .line 1403
    .line 1404
    array-length v0, v1

    .line 1405
    const/4 v2, 0x0

    .line 1406
    :goto_38
    if-ge v2, v0, :cond_4a

    .line 1407
    .line 1408
    aget-object v3, v1, v2

    .line 1409
    .line 1410
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 1411
    .line 1412
    .line 1413
    move-result v4

    .line 1414
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->isSink()Z

    .line 1415
    .line 1416
    .line 1417
    move-result v3

    .line 1418
    if-eqz v3, :cond_49

    .line 1419
    .line 1420
    const/16 v3, 0x13

    .line 1421
    .line 1422
    if-eq v4, v3, :cond_48

    .line 1423
    .line 1424
    const/4 v3, 0x5

    .line 1425
    if-ne v4, v3, :cond_49

    .line 1426
    .line 1427
    :cond_48
    const/4 v0, 0x1

    .line 1428
    goto :goto_39

    .line 1429
    :cond_49
    add-int/lit8 v2, v2, 0x1

    .line 1430
    .line 1431
    goto :goto_38

    .line 1432
    :cond_4a
    const/4 v0, 0x0

    .line 1433
    :goto_39
    if-eqz v0, :cond_4b

    .line 1434
    .line 1435
    goto :goto_3a

    .line 1436
    :cond_4b
    sget-boolean v0, Lׅ/s41;->K:Z

    .line 1437
    .line 1438
    if-eqz v0, :cond_4d

    .line 1439
    .line 1440
    :cond_4c
    :goto_3a
    move-object/from16 v12, v24

    .line 1441
    .line 1442
    move-object/from16 v9, v25

    .line 1443
    .line 1444
    const/4 v3, 0x0

    .line 1445
    goto/16 :goto_4c

    .line 1446
    .line 1447
    :cond_4d
    move-object/from16 v12, v24

    .line 1448
    .line 1449
    move-object/from16 v9, v25

    .line 1450
    .line 1451
    const/4 v3, 0x1

    .line 1452
    goto/16 :goto_4c

    .line 1453
    .line 1454
    :cond_4e
    move-object/from16 v21, v9

    .line 1455
    .line 1456
    move-object/from16 v11, v26

    .line 1457
    .line 1458
    goto/16 :goto_33

    .line 1459
    .line 1460
    :goto_3b
    invoke-static/range {v0 .. v5}, Lׅ/c21;->А(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/c21;)Z

    .line 1461
    .line 1462
    .line 1463
    iget-object v9, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1464
    .line 1465
    if-eqz v9, :cond_53

    .line 1466
    .line 1467
    check-cast v9, Ljava/lang/CharSequence;

    .line 1468
    .line 1469
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 1470
    .line 1471
    .line 1472
    move-result v9

    .line 1473
    if-nez v9, :cond_4f

    .line 1474
    .line 1475
    const/4 v9, 0x1

    .line 1476
    goto :goto_3c

    .line 1477
    :cond_4f
    const/4 v9, 0x0

    .line 1478
    :goto_3c
    if-nez v9, :cond_50

    .line 1479
    .line 1480
    iget-object v6, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1481
    .line 1482
    check-cast v6, Ljava/lang/String;

    .line 1483
    .line 1484
    goto :goto_3d

    .line 1485
    :cond_50
    const/4 v6, 0x0

    .line 1486
    :goto_3d
    iput-object v6, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1487
    .line 1488
    iget-object v6, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1489
    .line 1490
    check-cast v6, Ljava/lang/CharSequence;

    .line 1491
    .line 1492
    if-eqz v6, :cond_52

    .line 1493
    .line 1494
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 1495
    .line 1496
    .line 1497
    move-result v6

    .line 1498
    if-nez v6, :cond_51

    .line 1499
    .line 1500
    goto :goto_3e

    .line 1501
    :cond_51
    const/4 v6, 0x0

    .line 1502
    goto :goto_3f

    .line 1503
    :cond_52
    :goto_3e
    const/4 v6, 0x1

    .line 1504
    :goto_3f
    if-nez v6, :cond_53

    .line 1505
    .line 1506
    iget-object v6, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1507
    .line 1508
    iput-object v6, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1509
    .line 1510
    :cond_53
    iget-object v6, v5, Lׅ/c21;->H:Lׅ/g21;

    .line 1511
    .line 1512
    iget-boolean v6, v6, Lׅ/g21;->y:Z

    .line 1513
    .line 1514
    if-nez v6, :cond_58

    .line 1515
    .line 1516
    sget-boolean v6, Lׅ/e21;->В:Z

    .line 1517
    .line 1518
    if-eqz v6, :cond_58

    .line 1519
    .line 1520
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1521
    .line 1522
    const/16 v9, 0x1c

    .line 1523
    .line 1524
    if-lt v6, v9, :cond_58

    .line 1525
    .line 1526
    if-eqz v11, :cond_58

    .line 1527
    .line 1528
    iget-object v6, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1529
    .line 1530
    check-cast v6, Ljava/lang/CharSequence;

    .line 1531
    .line 1532
    if-eqz v6, :cond_55

    .line 1533
    .line 1534
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1535
    .line 1536
    .line 1537
    move-result v6

    .line 1538
    if-eqz v6, :cond_54

    .line 1539
    .line 1540
    goto :goto_40

    .line 1541
    :cond_54
    const/4 v6, 0x0

    .line 1542
    goto :goto_41

    .line 1543
    :cond_55
    :goto_40
    const/4 v6, 0x1

    .line 1544
    :goto_41
    if-nez v6, :cond_56

    .line 1545
    .line 1546
    iget-object v6, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1547
    .line 1548
    iget-object v9, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1549
    .line 1550
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1551
    .line 1552
    .line 1553
    move-result v6

    .line 1554
    if-nez v6, :cond_56

    .line 1555
    .line 1556
    iget-object v6, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1557
    .line 1558
    if-nez v6, :cond_58

    .line 1559
    .line 1560
    :cond_56
    iget-object v6, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1561
    .line 1562
    if-nez v6, :cond_57

    .line 1563
    .line 1564
    iget-object v6, v5, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 1565
    .line 1566
    invoke-static {v6}, Lׅ/i21;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v6

    .line 1570
    iput-object v6, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1571
    .line 1572
    :cond_57
    iget-object v6, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1573
    .line 1574
    new-instance v9, Lׅ/b21;

    .line 1575
    .line 1576
    const/4 v12, 0x0

    .line 1577
    invoke-direct {v9, v10, v7, v8, v12}, Lׅ/b21;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1578
    .line 1579
    .line 1580
    invoke-static {v6, v11, v9}, Lׅ/i21;->P(Ljava/lang/Object;Landroid/media/MediaRoute2Info;Lkotlin/jvm/functions/Function3;)Z

    .line 1581
    .line 1582
    .line 1583
    :cond_58
    iget-object v6, v5, Lׅ/c21;->H:Lׅ/g21;

    .line 1584
    .line 1585
    iget-boolean v6, v6, Lׅ/g21;->y:Z

    .line 1586
    .line 1587
    if-eqz v6, :cond_59

    .line 1588
    .line 1589
    iget v9, v5, Lׅ/c21;->р:I

    .line 1590
    .line 1591
    const/4 v15, 0x3

    .line 1592
    if-ne v9, v15, :cond_59

    .line 1593
    .line 1594
    move-object/from16 v9, v25

    .line 1595
    .line 1596
    iput-object v9, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1597
    .line 1598
    move-object/from16 v12, v24

    .line 1599
    .line 1600
    iput-object v12, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1601
    .line 1602
    goto :goto_47

    .line 1603
    :cond_59
    move-object/from16 v12, v24

    .line 1604
    .line 1605
    move-object/from16 v9, v25

    .line 1606
    .line 1607
    if-eqz v6, :cond_5f

    .line 1608
    .line 1609
    iget-object v6, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1610
    .line 1611
    check-cast v6, Ljava/lang/CharSequence;

    .line 1612
    .line 1613
    if-eqz v6, :cond_5b

    .line 1614
    .line 1615
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 1616
    .line 1617
    .line 1618
    move-result v6

    .line 1619
    if-nez v6, :cond_5a

    .line 1620
    .line 1621
    goto :goto_42

    .line 1622
    :cond_5a
    const/4 v6, 0x0

    .line 1623
    goto :goto_43

    .line 1624
    :cond_5b
    :goto_42
    const/4 v6, 0x1

    .line 1625
    :goto_43
    if-eqz v6, :cond_5f

    .line 1626
    .line 1627
    invoke-static/range {v0 .. v5}, Lׅ/c21;->A(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/c21;)Z

    .line 1628
    .line 1629
    .line 1630
    move-result v0

    .line 1631
    if-eqz v0, :cond_5c

    .line 1632
    .line 1633
    iget-object v1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1634
    .line 1635
    iput-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1636
    .line 1637
    iget-object v1, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1638
    .line 1639
    iput-object v1, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1640
    .line 1641
    iget-object v1, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1642
    .line 1643
    iput-object v1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1644
    .line 1645
    goto :goto_46

    .line 1646
    :cond_5c
    iget-object v1, v5, Lׅ/c21;->H:Lׅ/g21;

    .line 1647
    .line 1648
    iget-object v1, v1, Lׅ/g21;->К:Lׅ/q52;

    .line 1649
    .line 1650
    if-eqz v1, :cond_5d

    .line 1651
    .line 1652
    iget-object v2, v1, Lׅ/q52;->В:Ljava/lang/String;

    .line 1653
    .line 1654
    goto :goto_44

    .line 1655
    :cond_5d
    const/4 v2, 0x0

    .line 1656
    :goto_44
    iput-object v2, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1657
    .line 1658
    if-eqz v1, :cond_5e

    .line 1659
    .line 1660
    iget-object v1, v1, Lׅ/q52;->B:Ljava/lang/String;

    .line 1661
    .line 1662
    goto :goto_45

    .line 1663
    :cond_5e
    const/4 v1, 0x0

    .line 1664
    :goto_45
    iput-object v1, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1665
    .line 1666
    :goto_46
    const-string v1, "PSRouter"

    .line 1667
    .line 1668
    iget-object v2, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1669
    .line 1670
    iget-object v3, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1671
    .line 1672
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1673
    .line 1674
    const-string v6, "handleRouteChanged USB exclusiveUsbOwned entering matchedFramework="

    .line 1675
    .line 1676
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1677
    .line 1678
    .line 1679
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1680
    .line 1681
    .line 1682
    const-string v0, " currentDeviceName=>"

    .line 1683
    .line 1684
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1685
    .line 1686
    .line 1687
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1688
    .line 1689
    .line 1690
    const-string v0, " currentDeviceAddress=>"

    .line 1691
    .line 1692
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1693
    .line 1694
    .line 1695
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1696
    .line 1697
    .line 1698
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1699
    .line 1700
    .line 1701
    move-result-object v0

    .line 1702
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1703
    .line 1704
    .line 1705
    :cond_5f
    :goto_47
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1706
    .line 1707
    check-cast v0, Ljava/lang/CharSequence;

    .line 1708
    .line 1709
    if-eqz v0, :cond_61

    .line 1710
    .line 1711
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 1712
    .line 1713
    .line 1714
    move-result v0

    .line 1715
    if-nez v0, :cond_60

    .line 1716
    .line 1717
    goto :goto_48

    .line 1718
    :cond_60
    const/4 v0, 0x0

    .line 1719
    goto :goto_49

    .line 1720
    :cond_61
    :goto_48
    const/4 v0, 0x1

    .line 1721
    :goto_49
    if-eqz v0, :cond_62

    .line 1722
    .line 1723
    const-string v0, "Unknown USB"

    .line 1724
    .line 1725
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1726
    .line 1727
    :cond_62
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1728
    .line 1729
    check-cast v0, Ljava/lang/CharSequence;

    .line 1730
    .line 1731
    if-eqz v0, :cond_64

    .line 1732
    .line 1733
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 1734
    .line 1735
    .line 1736
    move-result v0

    .line 1737
    if-nez v0, :cond_63

    .line 1738
    .line 1739
    goto :goto_4a

    .line 1740
    :cond_63
    const/4 v0, 0x0

    .line 1741
    goto :goto_4b

    .line 1742
    :cond_64
    :goto_4a
    const/4 v0, 0x1

    .line 1743
    :goto_4b
    if-eqz v0, :cond_65

    .line 1744
    .line 1745
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1746
    .line 1747
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1748
    .line 1749
    :cond_65
    const/4 v3, 0x3

    .line 1750
    :goto_4c
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1751
    .line 1752
    if-nez v0, :cond_66

    .line 1753
    .line 1754
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1755
    .line 1756
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1757
    .line 1758
    :cond_66
    iget-object v0, v5, Lׅ/c21;->H:Lׅ/g21;

    .line 1759
    .line 1760
    iget-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1761
    .line 1762
    check-cast v1, Ljava/lang/String;

    .line 1763
    .line 1764
    const-string v2, "PSRouterUsbExclusiveLock"

    .line 1765
    .line 1766
    iget-boolean v4, v0, Lׅ/g21;->y:Z

    .line 1767
    .line 1768
    iget-boolean v6, v0, Lׅ/g21;->х:Z

    .line 1769
    .line 1770
    if-ne v4, v6, :cond_67

    .line 1771
    .line 1772
    goto :goto_50

    .line 1773
    :cond_67
    iput-boolean v4, v0, Lׅ/g21;->х:Z

    .line 1774
    .line 1775
    if-eqz v4, :cond_6a

    .line 1776
    .line 1777
    iget-object v0, v0, Lׅ/g21;->К:Lׅ/q52;

    .line 1778
    .line 1779
    if-eqz v0, :cond_68

    .line 1780
    .line 1781
    iget-object v4, v0, Lׅ/q52;->В:Ljava/lang/String;

    .line 1782
    .line 1783
    goto :goto_4d

    .line 1784
    :cond_68
    const/4 v4, 0x0

    .line 1785
    :goto_4d
    if-eqz v0, :cond_69

    .line 1786
    .line 1787
    iget-object v0, v0, Lׅ/q52;->B:Ljava/lang/String;

    .line 1788
    .line 1789
    :goto_4e
    const/4 v6, 0x0

    .line 1790
    const/4 v15, 0x3

    .line 1791
    goto :goto_4f

    .line 1792
    :cond_69
    const/4 v0, 0x0

    .line 1793
    goto :goto_4e

    .line 1794
    :goto_4f
    invoke-static {v1, v15, v6}, Lׅ/l30;->f(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 1795
    .line 1796
    .line 1797
    move-result-object v1

    .line 1798
    const-string v6, "publishTransition USB lock ENGAGED name="

    .line 1799
    .line 1800
    const-string v13, " path="

    .line 1801
    .line 1802
    const-string v14, " output="

    .line 1803
    .line 1804
    invoke-static {v6, v4, v13, v0, v14}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1805
    .line 1806
    .line 1807
    move-result-object v0

    .line 1808
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1809
    .line 1810
    .line 1811
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1812
    .line 1813
    .line 1814
    move-result-object v0

    .line 1815
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1816
    .line 1817
    .line 1818
    goto :goto_50

    .line 1819
    :cond_6a
    iget-object v0, v0, Lׅ/g21;->A:Ljava/lang/String;

    .line 1820
    .line 1821
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1822
    .line 1823
    const-string v4, "publishTransition USB lock RELEASED newDevice="

    .line 1824
    .line 1825
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1826
    .line 1827
    .line 1828
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1829
    .line 1830
    .line 1831
    const-string v4, " failedDevicePath="

    .line 1832
    .line 1833
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1834
    .line 1835
    .line 1836
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1837
    .line 1838
    .line 1839
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1840
    .line 1841
    .line 1842
    move-result-object v0

    .line 1843
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1844
    .line 1845
    .line 1846
    :goto_50
    iget v0, v5, Lׅ/c21;->р:I

    .line 1847
    .line 1848
    if-ne v3, v0, :cond_6c

    .line 1849
    .line 1850
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1851
    .line 1852
    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1853
    .line 1854
    .line 1855
    move-result v0

    .line 1856
    if-eqz v0, :cond_6c

    .line 1857
    .line 1858
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1859
    .line 1860
    invoke-static {v12, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1861
    .line 1862
    .line 1863
    move-result v0

    .line 1864
    if-nez v0, :cond_6b

    .line 1865
    .line 1866
    goto :goto_51

    .line 1867
    :cond_6b
    const/4 v0, 0x0

    .line 1868
    goto :goto_52

    .line 1869
    :cond_6c
    :goto_51
    const/4 v0, 0x1

    .line 1870
    :goto_52
    if-eqz v0, :cond_85

    .line 1871
    .line 1872
    const-string v0, "PSRouter"

    .line 1873
    .line 1874
    iget v1, v5, Lׅ/c21;->р:I

    .line 1875
    .line 1876
    invoke-static {v1}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 1877
    .line 1878
    .line 1879
    move-result-object v1

    .line 1880
    invoke-static {v3}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 1881
    .line 1882
    .line 1883
    move-result-object v2

    .line 1884
    iget v4, v5, Lׅ/c21;->р:I

    .line 1885
    .line 1886
    iget-object v6, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1887
    .line 1888
    iget-object v13, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1889
    .line 1890
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1891
    .line 1892
    const/16 v15, 0x1e

    .line 1893
    .line 1894
    if-lt v14, v15, :cond_6d

    .line 1895
    .line 1896
    goto :goto_53

    .line 1897
    :cond_6d
    const/4 v11, 0x0

    .line 1898
    :goto_53
    const-string v15, "==handleRouteChanged DETECTED from="

    .line 1899
    .line 1900
    move-object/from16 v16, v8

    .line 1901
    .line 1902
    const-string v8, " to="

    .line 1903
    .line 1904
    move/from16 v19, v14

    .line 1905
    .line 1906
    const-string v14, " (old)curDevice="

    .line 1907
    .line 1908
    invoke-static {v15, v1, v8, v2, v14}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1909
    .line 1910
    .line 1911
    move-result-object v1

    .line 1912
    const-string v2, " newDevice="

    .line 1913
    .line 1914
    const-string v8, " (new)currentDeviceName="

    .line 1915
    .line 1916
    invoke-static {v1, v4, v2, v3, v8}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 1917
    .line 1918
    .line 1919
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1920
    .line 1921
    .line 1922
    const-string v2, " previousDeviceName="

    .line 1923
    .line 1924
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1925
    .line 1926
    .line 1927
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1928
    .line 1929
    .line 1930
    const-string v2, " previousDeviceAddress="

    .line 1931
    .line 1932
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1933
    .line 1934
    .line 1935
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1936
    .line 1937
    .line 1938
    const-string v2, " (new)currentDeviceAddress="

    .line 1939
    .line 1940
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1941
    .line 1942
    .line 1943
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1944
    .line 1945
    .line 1946
    const-string v2, " selectedRoute="

    .line 1947
    .line 1948
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1949
    .line 1950
    .line 1951
    move-object/from16 v2, v21

    .line 1952
    .line 1953
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1954
    .line 1955
    .line 1956
    const-string v2, " selectedRoute2="

    .line 1957
    .line 1958
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1959
    .line 1960
    .line 1961
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1962
    .line 1963
    .line 1964
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1965
    .line 1966
    .line 1967
    move-result-object v1

    .line 1968
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1969
    .line 1970
    .line 1971
    iget v0, v5, Lׅ/c21;->р:I

    .line 1972
    .line 1973
    iput v0, v5, Lׅ/c21;->p:I

    .line 1974
    .line 1975
    iput v3, v5, Lׅ/c21;->р:I

    .line 1976
    .line 1977
    iget-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1978
    .line 1979
    check-cast v1, Ljava/lang/String;

    .line 1980
    .line 1981
    iput-object v1, v5, Lׅ/c21;->О:Ljava/lang/String;

    .line 1982
    .line 1983
    iget-object v2, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1984
    .line 1985
    check-cast v2, Ljava/lang/String;

    .line 1986
    .line 1987
    iput-object v2, v5, Lׅ/c21;->O:Ljava/lang/String;

    .line 1988
    .line 1989
    new-instance v4, Lׅ/gl1;

    .line 1990
    .line 1991
    invoke-direct {v4, v3, v1, v0, v2}, Lׅ/gl1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 1992
    .line 1993
    .line 1994
    iget-object v1, v5, Lׅ/c21;->о:Ljava/util/concurrent/atomic/AtomicReference;

    .line 1995
    .line 1996
    invoke-virtual {v1, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 1997
    .line 1998
    .line 1999
    move/from16 v1, v19

    .line 2000
    .line 2001
    const/16 v4, 0x17

    .line 2002
    .line 2003
    if-lt v1, v4, :cond_80

    .line 2004
    .line 2005
    const/4 v15, 0x3

    .line 2006
    if-ne v3, v15, :cond_80

    .line 2007
    .line 2008
    iget-object v2, v5, Lׅ/c21;->Р:Lׅ/vb1;

    .line 2009
    .line 2010
    move-object/from16 v8, v16

    .line 2011
    .line 2012
    iget-object v4, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2013
    .line 2014
    invoke-static {v4}, Lׅ/qx0;->X(Ljava/lang/Object;)Z

    .line 2015
    .line 2016
    .line 2017
    move-result v6

    .line 2018
    if-eqz v6, :cond_6e

    .line 2019
    .line 2020
    invoke-static {v4}, Lׅ/qx0;->А(Ljava/lang/Object;)Landroid/media/AudioDeviceInfo;

    .line 2021
    .line 2022
    .line 2023
    move-result-object v11

    .line 2024
    goto :goto_54

    .line 2025
    :cond_6e
    const/4 v11, 0x0

    .line 2026
    :goto_54
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2027
    .line 2028
    .line 2029
    if-nez v11, :cond_6f

    .line 2030
    .line 2031
    goto/16 :goto_63

    .line 2032
    .line 2033
    :cond_6f
    const/16 v4, 0x17

    .line 2034
    .line 2035
    if-lt v1, v4, :cond_70

    .line 2036
    .line 2037
    const/16 v4, 0x18

    .line 2038
    .line 2039
    if-gt v1, v4, :cond_71

    .line 2040
    .line 2041
    sget-boolean v1, Lׅ/s41;->В:Z

    .line 2042
    .line 2043
    if-eqz v1, :cond_71

    .line 2044
    .line 2045
    :cond_70
    const/4 v6, 0x0

    .line 2046
    goto/16 :goto_61

    .line 2047
    .line 2048
    :cond_71
    invoke-virtual {v11}, Landroid/media/AudioDeviceInfo;->getSampleRates()[I

    .line 2049
    .line 2050
    .line 2051
    move-result-object v1

    .line 2052
    invoke-virtual {v11}, Landroid/media/AudioDeviceInfo;->getEncodings()[I

    .line 2053
    .line 2054
    .line 2055
    move-result-object v4

    .line 2056
    if-eqz v4, :cond_77

    .line 2057
    .line 2058
    array-length v6, v4

    .line 2059
    if-nez v6, :cond_72

    .line 2060
    .line 2061
    goto :goto_58

    .line 2062
    :cond_72
    array-length v6, v4

    .line 2063
    new-array v6, v6, [I

    .line 2064
    .line 2065
    array-length v7, v4

    .line 2066
    const/4 v8, 0x0

    .line 2067
    :goto_55
    if-ge v8, v7, :cond_76

    .line 2068
    .line 2069
    aget v9, v4, v8

    .line 2070
    .line 2071
    const/4 v15, 0x2

    .line 2072
    if-eq v9, v15, :cond_75

    .line 2073
    .line 2074
    const/4 v10, 0x4

    .line 2075
    if-eq v9, v10, :cond_74

    .line 2076
    .line 2077
    const/16 v12, 0x15

    .line 2078
    .line 2079
    if-eq v9, v12, :cond_74

    .line 2080
    .line 2081
    const/16 v12, 0x16

    .line 2082
    .line 2083
    if-eq v9, v12, :cond_73

    .line 2084
    .line 2085
    :goto_56
    const/4 v9, 0x1

    .line 2086
    goto :goto_57

    .line 2087
    :cond_73
    const/4 v9, 0x2

    .line 2088
    goto :goto_57

    .line 2089
    :cond_74
    const/16 v9, 0x14

    .line 2090
    .line 2091
    goto :goto_57

    .line 2092
    :cond_75
    const/4 v10, 0x4

    .line 2093
    goto :goto_56

    .line 2094
    :goto_57
    aput v9, v6, v8

    .line 2095
    .line 2096
    add-int/lit8 v8, v8, 0x1

    .line 2097
    .line 2098
    goto :goto_55

    .line 2099
    :cond_76
    move-object/from16 v41, v6

    .line 2100
    .line 2101
    goto :goto_59

    .line 2102
    :cond_77
    :goto_58
    const/16 v41, 0x0

    .line 2103
    .line 2104
    :goto_59
    if-eqz v1, :cond_7f

    .line 2105
    .line 2106
    const/16 v4, 0x10

    .line 2107
    .line 2108
    new-array v4, v4, [I

    .line 2109
    .line 2110
    array-length v6, v1

    .line 2111
    const/4 v7, 0x0

    .line 2112
    const/4 v8, 0x0

    .line 2113
    :goto_5a
    const v9, 0xac44

    .line 2114
    .line 2115
    .line 2116
    if-ge v7, v6, :cond_7c

    .line 2117
    .line 2118
    aget v10, v1, v7

    .line 2119
    .line 2120
    if-lt v10, v9, :cond_7b

    .line 2121
    .line 2122
    add-int/lit8 v9, v8, -0x1

    .line 2123
    .line 2124
    :goto_5b
    if-ltz v9, :cond_79

    .line 2125
    .line 2126
    add-int/lit8 v12, v9, -0x1

    .line 2127
    .line 2128
    aget v9, v4, v9

    .line 2129
    .line 2130
    if-ne v9, v10, :cond_78

    .line 2131
    .line 2132
    goto :goto_5d

    .line 2133
    :cond_78
    move v9, v12

    .line 2134
    goto :goto_5b

    .line 2135
    :cond_79
    array-length v9, v4

    .line 2136
    if-ne v8, v9, :cond_7a

    .line 2137
    .line 2138
    int-to-float v9, v8

    .line 2139
    const/high16 v12, 0x3fe00000    # 1.75f

    .line 2140
    .line 2141
    mul-float v9, v9, v12

    .line 2142
    .line 2143
    float-to-int v9, v9

    .line 2144
    const/16 v12, 0x8

    .line 2145
    .line 2146
    invoke-static {v12, v9}, Ljava/lang/Math;->max(II)I

    .line 2147
    .line 2148
    .line 2149
    move-result v9

    .line 2150
    new-array v12, v9, [I

    .line 2151
    .line 2152
    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    .line 2153
    .line 2154
    .line 2155
    move-result v9

    .line 2156
    const/4 v13, 0x0

    .line 2157
    invoke-static {v4, v13, v12, v13, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2158
    .line 2159
    .line 2160
    move-object v4, v12

    .line 2161
    goto :goto_5c

    .line 2162
    :cond_7a
    move-object v12, v4

    .line 2163
    :goto_5c
    add-int/lit8 v9, v8, 0x1

    .line 2164
    .line 2165
    aput v10, v4, v8

    .line 2166
    .line 2167
    move v8, v9

    .line 2168
    move-object v4, v12

    .line 2169
    :cond_7b
    :goto_5d
    add-int/lit8 v7, v7, 0x1

    .line 2170
    .line 2171
    goto :goto_5a

    .line 2172
    :cond_7c
    if-eqz v8, :cond_7e

    .line 2173
    .line 2174
    const/4 v15, 0x1

    .line 2175
    const/4 v6, 0x0

    .line 2176
    if-ne v8, v15, :cond_7d

    .line 2177
    .line 2178
    aget v1, v4, v6

    .line 2179
    .line 2180
    if-ne v1, v9, :cond_7d

    .line 2181
    .line 2182
    goto :goto_5f

    .line 2183
    :cond_7d
    new-array v1, v8, [I

    .line 2184
    .line 2185
    invoke-static {v4, v6, v1, v6, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2186
    .line 2187
    .line 2188
    :goto_5e
    move-object/from16 v40, v1

    .line 2189
    .line 2190
    goto :goto_60

    .line 2191
    :cond_7e
    const/4 v6, 0x0

    .line 2192
    :goto_5f
    const/16 v40, 0x0

    .line 2193
    .line 2194
    goto :goto_60

    .line 2195
    :cond_7f
    const/4 v6, 0x0

    .line 2196
    goto :goto_5e

    .line 2197
    :goto_60
    invoke-virtual {v11}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 2198
    .line 2199
    .line 2200
    move-result-object v1

    .line 2201
    invoke-static {v1}, Lׅ/i21;->А(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 2202
    .line 2203
    .line 2204
    move-result-object v33

    .line 2205
    new-instance v31, Lׅ/q01;

    .line 2206
    .line 2207
    const/16 v38, -0x1

    .line 2208
    .line 2209
    const/16 v39, 0x0

    .line 2210
    .line 2211
    const/16 v32, 0x3

    .line 2212
    .line 2213
    const/16 v34, 0x0

    .line 2214
    .line 2215
    const/16 v35, 0x0

    .line 2216
    .line 2217
    const/16 v36, 0x0

    .line 2218
    .line 2219
    const/16 v37, 0x0

    .line 2220
    .line 2221
    invoke-direct/range {v31 .. v41}, Lׅ/q01;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III[I[I)V

    .line 2222
    .line 2223
    .line 2224
    move-object/from16 v11, v31

    .line 2225
    .line 2226
    goto :goto_62

    .line 2227
    :goto_61
    const/4 v11, 0x0

    .line 2228
    :goto_62
    iput-object v11, v2, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 2229
    .line 2230
    goto :goto_64

    .line 2231
    :cond_80
    :goto_63
    const/4 v6, 0x0

    .line 2232
    :goto_64
    if-nez p1, :cond_83

    .line 2233
    .line 2234
    iget-object v1, v5, Lׅ/c21;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 2235
    .line 2236
    const-string v2, "PlayerServiceCore"

    .line 2237
    .line 2238
    new-instance v4, Ljava/lang/StringBuilder;

    .line 2239
    .line 2240
    const-string v7, "onRoutingChanged newDevice="

    .line 2241
    .line 2242
    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2243
    .line 2244
    .line 2245
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2246
    .line 2247
    .line 2248
    const-string v7, " oldDevice="

    .line 2249
    .line 2250
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2251
    .line 2252
    .line 2253
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2254
    .line 2255
    .line 2256
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2257
    .line 2258
    .line 2259
    move-result-object v4

    .line 2260
    invoke-static {v2, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 2261
    .line 2262
    .line 2263
    const/4 v4, 0x5

    .line 2264
    if-eq v0, v4, :cond_81

    .line 2265
    .line 2266
    sget-object v4, Lׅ/b40;->A2:Lׅ/xu1;

    .line 2267
    .line 2268
    iget-boolean v4, v4, Lׅ/ih;->А:Z

    .line 2269
    .line 2270
    if-eqz v4, :cond_82

    .line 2271
    .line 2272
    const/4 v15, 0x3

    .line 2273
    if-ne v3, v15, :cond_82

    .line 2274
    .line 2275
    :cond_81
    const/4 v6, 0x1

    .line 2276
    :cond_82
    const-string v4, "onRoutingChanged"

    .line 2277
    .line 2278
    invoke-static {v3}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 2279
    .line 2280
    .line 2281
    move-result-object v8

    .line 2282
    invoke-static {v0}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 2283
    .line 2284
    .line 2285
    move-result-object v0

    .line 2286
    new-instance v9, Ljava/lang/StringBuilder;

    .line 2287
    .line 2288
    const-string v10, "forcePause="

    .line 2289
    .line 2290
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2291
    .line 2292
    .line 2293
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2294
    .line 2295
    .line 2296
    const-string v10, " newDevice="

    .line 2297
    .line 2298
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2299
    .line 2300
    .line 2301
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2302
    .line 2303
    .line 2304
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2305
    .line 2306
    .line 2307
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2308
    .line 2309
    .line 2310
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2311
    .line 2312
    .line 2313
    move-result-object v0

    .line 2314
    const/4 v15, 0x1

    .line 2315
    invoke-static {v15, v2, v4, v0}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2316
    .line 2317
    .line 2318
    iget-object v7, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->c:Lׅ/v11;

    .line 2319
    .line 2320
    xor-int/lit8 v10, v6, 0x1

    .line 2321
    .line 2322
    const/4 v9, 0x0

    .line 2323
    const-string v8, "onRoutingChanged"

    .line 2324
    .line 2325
    const/4 v11, 0x1

    .line 2326
    const/4 v12, 0x0

    .line 2327
    invoke-virtual/range {v7 .. v12}, Lׅ/v11;->H(Ljava/lang/String;Lׅ/p01;ZZZ)V

    .line 2328
    .line 2329
    .line 2330
    :cond_83
    const/4 v15, 0x2

    .line 2331
    if-eq v3, v15, :cond_84

    .line 2332
    .line 2333
    const/16 v17, 0x0

    .line 2334
    .line 2335
    sput-object v17, Lcom/auris/audioplayer/player/bt/BTReceiver;->В:Lcom/auris/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 2336
    .line 2337
    sput-object v17, Lcom/auris/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    .line 2338
    .line 2339
    :cond_84
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2340
    .line 2341
    const/16 v4, 0x17

    .line 2342
    .line 2343
    if-lt v0, v4, :cond_85

    .line 2344
    .line 2345
    const/4 v15, 0x3

    .line 2346
    if-ne v3, v15, :cond_85

    .line 2347
    .line 2348
    iget-object v7, v5, Lׅ/c21;->Р:Lׅ/vb1;

    .line 2349
    .line 2350
    iget-object v0, v7, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 2351
    .line 2352
    check-cast v0, Lׅ/q01;

    .line 2353
    .line 2354
    if-eqz v0, :cond_85

    .line 2355
    .line 2356
    iget-object v0, v7, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2357
    .line 2358
    check-cast v0, Lcom/auris/audioplayer/player/PlayerService;

    .line 2359
    .line 2360
    const v1, 0x7f0d0034

    .line 2361
    .line 2362
    .line 2363
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 2364
    .line 2365
    .line 2366
    move-result-object v6

    .line 2367
    iget-object v0, v7, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 2368
    .line 2369
    move-object v11, v0

    .line 2370
    check-cast v11, Lׅ/q01;

    .line 2371
    .line 2372
    const v8, 0x7f0d03d8

    .line 2373
    .line 2374
    .line 2375
    const/4 v9, 0x3

    .line 2376
    const/4 v10, 0x0

    .line 2377
    invoke-interface/range {v6 .. v11}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 2378
    .line 2379
    .line 2380
    :cond_85
    :goto_65
    return-void
.end method

.method public final В()V
    .locals 5

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "PSRouter"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lׅ/c21;->A:Landroid/media/MediaRouter;

    .line 7
    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    :try_start_0
    iget-object v4, p0, Lׅ/c21;->х:Lׅ/m11;

    .line 11
    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    invoke-virtual {v3, v4}, Landroid/media/MediaRouter;->removeCallback(Landroid/media/MediaRouter$Callback;)V

    .line 15
    .line 16
    .line 17
    iput-object v2, p0, Lׅ/c21;->х:Lׅ/m11;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v3

    .line 21
    invoke-static {v1, v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 22
    .line 23
    .line 24
    :cond_0
    :goto_0
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 25
    .line 26
    const/16 v4, 0x1e

    .line 27
    .line 28
    if-lt v3, v4, :cond_2

    .line 29
    .line 30
    iget-object v3, p0, Lׅ/c21;->Х:Landroid/media/MediaRouter2;

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    :try_start_1
    iget-object v4, p0, Lׅ/c21;->X:Lׅ/n11;

    .line 35
    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Landroid/media/MediaRouter2;->unregisterRouteCallback(Landroid/media/MediaRouter2$RouteCallback;)V

    .line 39
    .line 40
    .line 41
    iput-object v2, p0, Lׅ/c21;->X:Lׅ/n11;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catchall_1
    move-exception v4

    .line 45
    invoke-static {v1, v0, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_1
    :try_start_2
    iget-object v4, p0, Lׅ/c21;->x:Lׅ/or0;

    .line 49
    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Landroid/media/MediaRouter2;->unregisterTransferCallback(Landroid/media/MediaRouter2$TransferCallback;)V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, Lׅ/c21;->x:Lׅ/or0;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catchall_2
    move-exception v2

    .line 59
    invoke-static {v1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_2
    return-void
.end method

.method public final Х()V
    .locals 7

    .line 1
    sget-boolean v0, Lׅ/e21;->В:Z

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/c21;->В:Lcom/auris/audioplayer/player/PlayerService;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    sget-boolean v0, Lׅ/e21;->B:Z

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    :cond_0
    :try_start_0
    invoke-static {v1}, Landroid/media/MediaRouter2;->getInstance(Landroid/content/Context;)Landroid/media/MediaRouter2;

    .line 13
    .line 14
    .line 15
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    const-string v3, "PSRouter"

    .line 19
    .line 20
    const-string v4, ""

    .line 21
    .line 22
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 23
    .line 24
    .line 25
    move-object v0, v2

    .line 26
    :goto_0
    if-eqz v0, :cond_2

    .line 27
    .line 28
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 29
    .line 30
    const/16 v3, 0x22

    .line 31
    .line 32
    if-lt v2, v3, :cond_1

    .line 33
    .line 34
    sget-boolean v2, Lׅ/e21;->Х:Z

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/media/MediaRouter2;->getRoutes()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-static {v2}, Lׅ/e0;->К(Ljava/util/List;)Landroid/media/RouteListingPreference;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, v2}, Landroid/media/MediaRouter2;->setRouteListingPreference(Landroid/media/RouteListingPreference;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const-string v3, "__Executors"

    .line 54
    .line 55
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    const-string v3, "null cannot be cast to non-null type com.auris.async.Executors"

    .line 60
    .line 61
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    check-cast v2, Lׅ/p20;

    .line 65
    .line 66
    iget-object v2, v2, Lׅ/p20;->В:Lׅ/gd;

    .line 67
    .line 68
    new-instance v3, Lׅ/n11;

    .line 69
    .line 70
    invoke-direct {v3, p0}, Lׅ/n11;-><init>(Lׅ/c21;)V

    .line 71
    .line 72
    .line 73
    iput-object v3, p0, Lׅ/c21;->X:Lׅ/n11;

    .line 74
    .line 75
    new-instance v4, Landroid/media/RouteDiscoveryPreference$Builder;

    .line 76
    .line 77
    const-string v4, "android.media.route.feature.LIVE_AUDIO"

    .line 78
    .line 79
    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    new-instance v5, Landroid/media/RouteDiscoveryPreference$Builder;

    .line 84
    .line 85
    const/4 v6, 0x0

    .line 86
    invoke-direct {v5, v4, v6}, Landroid/media/RouteDiscoveryPreference$Builder;-><init>(Ljava/util/List;Z)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5}, Landroid/media/RouteDiscoveryPreference$Builder;->build()Landroid/media/RouteDiscoveryPreference;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-virtual {v0, v2, v3, v4}, Landroid/media/MediaRouter2;->registerRouteCallback(Ljava/util/concurrent/Executor;Landroid/media/MediaRouter2$RouteCallback;Landroid/media/RouteDiscoveryPreference;)V

    .line 94
    .line 95
    .line 96
    new-instance v3, Lׅ/or0;

    .line 97
    .line 98
    invoke-direct {v3, p0}, Lׅ/or0;-><init>(Lׅ/c21;)V

    .line 99
    .line 100
    .line 101
    iput-object v3, p0, Lׅ/c21;->x:Lׅ/or0;

    .line 102
    .line 103
    invoke-virtual {v0, v2, v3}, Landroid/media/MediaRouter2;->registerTransferCallback(Ljava/util/concurrent/Executor;Landroid/media/MediaRouter2$TransferCallback;)V

    .line 104
    .line 105
    .line 106
    move-object v2, v0

    .line 107
    :cond_2
    iput-object v2, p0, Lׅ/c21;->Х:Landroid/media/MediaRouter2;

    .line 108
    .line 109
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 110
    .line 111
    const/16 v2, 0x17

    .line 112
    .line 113
    iget-object v3, p0, Lׅ/c21;->у:Lׅ/x8;

    .line 114
    .line 115
    if-ge v0, v2, :cond_3

    .line 116
    .line 117
    new-instance v2, Landroid/content/IntentFilter;

    .line 118
    .line 119
    invoke-direct {v2}, Landroid/content/IntentFilter;-><init>()V

    .line 120
    .line 121
    .line 122
    const-string v4, "android.media.action.USB_AUDIO_DEVICE_PLUG"

    .line 123
    .line 124
    invoke-virtual {v2, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    new-instance v4, Lׅ/f21;

    .line 128
    .line 129
    invoke-direct {v4, p0}, Lׅ/f21;-><init>(Lׅ/c21;)V

    .line 130
    .line 131
    .line 132
    iput-object v4, p0, Lׅ/c21;->К:Lׅ/f21;

    .line 133
    .line 134
    invoke-static {v1, v4, v2}, Lׅ/v8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_3
    new-instance v2, Lׅ/d21;

    .line 139
    .line 140
    invoke-direct {v2, p0}, Lׅ/d21;-><init>(Lׅ/c21;)V

    .line 141
    .line 142
    .line 143
    iput-object v2, p0, Lׅ/c21;->K:Lׅ/d21;

    .line 144
    .line 145
    iget-object v4, p0, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 146
    .line 147
    invoke-virtual {v4, v2, v3}, Landroid/media/AudioManager;->registerAudioDeviceCallback(Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    .line 148
    .line 149
    .line 150
    :goto_1
    const/16 v2, 0x1d

    .line 151
    .line 152
    if-lt v0, v2, :cond_4

    .line 153
    .line 154
    sget-boolean v0, Lׅ/s41;->В:Z

    .line 155
    .line 156
    :cond_4
    new-instance v0, Lׅ/t6;

    .line 157
    .line 158
    invoke-direct {v0, p0}, Lׅ/t6;-><init>(Lׅ/c21;)V

    .line 159
    .line 160
    .line 161
    iput-object v0, p0, Lׅ/c21;->Н:Lׅ/t6;

    .line 162
    .line 163
    new-instance v2, Landroid/content/IntentFilter;

    .line 164
    .line 165
    const-string v4, "android.hardware.usb.action.USB_DEVICE_DETACHED"

    .line 166
    .line 167
    invoke-direct {v2, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    const/4 v4, 0x4

    .line 171
    invoke-static {v1, v0, v2, v3, v4}, Lׅ/v8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 172
    .line 173
    .line 174
    const/4 v0, 0x1

    .line 175
    iput-boolean v0, p0, Lׅ/c21;->P:Z

    .line 176
    .line 177
    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v0}, Lׅ/c21;->B(Z)V

    .line 181
    .line 182
    .line 183
    return-void
.end method

.method public final х()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/c21;->P:Z

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/c21;->H:Lׅ/g21;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    iput-object v2, v1, Lׅ/g21;->A:Ljava/lang/String;

    .line 8
    .line 9
    iput-boolean v0, v1, Lׅ/g21;->х:Z

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/c21;->К:Lׅ/f21;

    .line 12
    .line 13
    iget-object v1, p0, Lׅ/c21;->В:Lcom/auris/audioplayer/player/PlayerService;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    :try_start_0
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    const-string v3, "PSRouter"

    .line 23
    .line 24
    const-string v4, ""

    .line 25
    .line 26
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 27
    .line 28
    .line 29
    :goto_0
    iput-object v2, p0, Lׅ/c21;->К:Lׅ/f21;

    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, Lׅ/c21;->Н:Lׅ/t6;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    :try_start_1
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 36
    .line 37
    .line 38
    :catchall_1
    iput-object v2, p0, Lׅ/c21;->Н:Lׅ/t6;

    .line 39
    .line 40
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 41
    .line 42
    const/16 v1, 0x17

    .line 43
    .line 44
    if-lt v0, v1, :cond_2

    .line 45
    .line 46
    iget-object v0, p0, Lׅ/c21;->K:Lׅ/d21;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    :try_start_2
    iget-object v1, p0, Lׅ/c21;->А:Landroid/media/AudioManager;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Landroid/media/AudioManager;->unregisterAudioDeviceCallback(Landroid/media/AudioDeviceCallback;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 53
    .line 54
    .line 55
    :catchall_2
    iput-object v2, p0, Lׅ/c21;->K:Lׅ/d21;

    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, Lׅ/c21;->у:Lׅ/x8;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method
