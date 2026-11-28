.class public final Lׅ/z01;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static C:J

.field public static final o:Lׅ/ra0;


# instance fields
.field public final A:Landroid/media/MediaRouter;

.field public final B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public final H:Lׅ/d11;

.field public K:Lׅ/a11;

.field public O:Ljava/lang/String;

.field public P:Z

.field public X:Lׅ/k01;

.field public p:I

.field public x:Lׅ/uq0;

.field public final y:Lׅ/g7;

.field public final А:Landroid/media/AudioManager;

.field public final В:Lcom/maxmpz/audioplayer/player/PlayerService;

.field public К:Lׅ/c11;

.field public Н:Lׅ/q6;

.field public О:Ljava/lang/String;

.field public final Р:Lׅ/ka1;

.field public Х:Landroid/media/MediaRouter2;

.field public final о:Ljava/util/concurrent/atomic/AtomicReference;

.field public р:I

.field public final у:Lׅ/v8;

.field public х:Lׅ/j01;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/ra0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/z01;->o:Lׅ/ra0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerService;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Landroid/os/Looper;Landroid/media/AudioManager;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/z01;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/z01;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 7
    .line 8
    iput-object p5, p0, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 9
    .line 10
    new-instance p2, Lׅ/О;

    .line 11
    .line 12
    const/16 p5, 0x13

    .line 13
    .line 14
    invoke-direct {p2, p5, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance p5, Lׅ/g7;

    .line 18
    .line 19
    const/16 v0, 0x18

    .line 20
    .line 21
    invoke-direct {p5, v0}, Lׅ/g7;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object p2, p5, Lׅ/g7;->A:Ljava/lang/Object;

    .line 25
    .line 26
    iput-object p5, p0, Lׅ/z01;->y:Lׅ/g7;

    .line 27
    .line 28
    new-instance p2, Lׅ/v8;

    .line 29
    .line 30
    const/16 p5, 0xe

    .line 31
    .line 32
    invoke-direct {p2, p4, p0, p5}, Lׅ/v8;-><init>(Landroid/os/Looper;Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    iput-object p2, p0, Lׅ/z01;->у:Lׅ/v8;

    .line 36
    .line 37
    new-instance p4, Lׅ/d11;

    .line 38
    .line 39
    invoke-direct {p4, p1, p3, p2}, Lׅ/d11;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Lׅ/v8;)V

    .line 40
    .line 41
    .line 42
    iput-object p4, p0, Lׅ/z01;->H:Lׅ/d11;

    .line 43
    .line 44
    new-instance p2, Lׅ/ka1;

    .line 45
    .line 46
    const/16 p3, 0xc

    .line 47
    .line 48
    const/4 p4, 0x0

    .line 49
    invoke-direct {p2, p1, p3, p4}, Lׅ/ka1;-><init>(Landroid/content/Context;IZ)V

    .line 50
    .line 51
    .line 52
    iput-object p2, p0, Lׅ/z01;->Р:Lׅ/ka1;

    .line 53
    .line 54
    const/16 p2, 0xff

    .line 55
    .line 56
    iput p2, p0, Lׅ/z01;->р:I

    .line 57
    .line 58
    iput p2, p0, Lׅ/z01;->p:I

    .line 59
    .line 60
    new-instance p2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 61
    .line 62
    new-instance p3, Lׅ/xj1;

    .line 63
    .line 64
    iget p4, p0, Lׅ/z01;->р:I

    .line 65
    .line 66
    iget p5, p0, Lׅ/z01;->p:I

    .line 67
    .line 68
    iget-object v0, p0, Lׅ/z01;->О:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v1, p0, Lׅ/z01;->O:Ljava/lang/String;

    .line 71
    .line 72
    invoke-direct {p3, p4, v0, p5, v1}, Lׅ/xj1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iput-object p2, p0, Lׅ/z01;->о:Ljava/util/concurrent/atomic/AtomicReference;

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
    new-instance p2, Lׅ/j01;

    .line 102
    .line 103
    invoke-direct {p2, p0}, Lׅ/j01;-><init>(Lׅ/z01;)V

    .line 104
    .line 105
    .line 106
    iput-object p2, p0, Lׅ/z01;->х:Lׅ/j01;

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
    iput-object p2, p0, Lׅ/z01;->A:Landroid/media/MediaRouter;

    .line 116
    .line 117
    return-void
.end method

.method public static final A(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/z01;)Z
    .locals 3

    .line 1
    iget-object v0, p5, Lׅ/z01;->А:Landroid/media/AudioManager;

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
    invoke-static {v0}, Lׅ/f11;->x(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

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
    invoke-static {v0}, Lׅ/f11;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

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
    iget-object p2, p5, Lׅ/z01;->y:Lׅ/g7;

    .line 41
    .line 42
    invoke-virtual {p2}, Lׅ/g7;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Landroid/hardware/usb/UsbManager;

    .line 47
    .line 48
    iget-object p5, p5, Lׅ/z01;->К:Lׅ/c11;

    .line 49
    .line 50
    new-instance v0, Lׅ/x01;

    .line 51
    .line 52
    const/4 v1, 0x3

    .line 53
    invoke-direct {v0, p1, p3, p4, v1}, Lׅ/x01;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 54
    .line 55
    .line 56
    invoke-static {p0, p2, p5, v0}, Lׅ/f11;->B(Ljava/lang/Object;Landroid/hardware/usb/UsbManager;Lׅ/c11;Lkotlin/jvm/functions/Function3;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    return p0
.end method

.method public static final А(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/z01;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/z01;->H:Lׅ/d11;

    .line 4
    .line 5
    iget v2, v0, Lׅ/z01;->р:I

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/z01;->О:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v1, Lׅ/d11;->B:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 10
    .line 11
    iget-boolean v5, v1, Lׅ/d11;->у:Z

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    iget-boolean v0, v1, Lׅ/d11;->y:Z

    .line 16
    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v5, 0x1

    .line 19
    iput-boolean v5, v1, Lׅ/d11;->у:Z

    .line 20
    .line 21
    sget-object v6, Lׅ/z10;->Н:Lׅ/z10;

    .line 22
    .line 23
    iget-object v6, v6, Lׅ/m30;->A:Lׅ/y10;

    .line 24
    .line 25
    iget v6, v6, Lׅ/y10;->B:I

    .line 26
    .line 27
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    iget-object v7, v7, Lׅ/l20;->A:Lׅ/y10;

    .line 32
    .line 33
    iget v7, v7, Lׅ/y10;->B:I

    .line 34
    .line 35
    iget v8, v1, Lׅ/d11;->Х:I

    .line 36
    .line 37
    const/4 v9, 0x3

    .line 38
    const/4 v10, 0x0

    .line 39
    if-ltz v8, :cond_1

    .line 40
    .line 41
    iget v11, v1, Lׅ/d11;->X:I

    .line 42
    .line 43
    if-ne v6, v11, :cond_1

    .line 44
    .line 45
    iget v11, v1, Lׅ/d11;->x:I

    .line 46
    .line 47
    if-ne v7, v11, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-static {v4, v10}, Lׅ/iz1;->А(Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    invoke-static {v9}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v11

    .line 58
    const-string v12, "_"

    .line 59
    .line 60
    invoke-static {v11, v12}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v11

    .line 64
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 65
    .line 66
    .line 67
    move-result-object v12

    .line 68
    iget-object v13, v12, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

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
    invoke-virtual {v12, v14, v10}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v14

    .line 102
    const-string v15, "com.maxmpz.audioplayer/output.usbx"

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
    iget v11, v1, Lׅ/d11;->Х:I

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
    iput v8, v1, Lׅ/d11;->Х:I

    .line 147
    .line 148
    iput v6, v1, Lׅ/d11;->X:I

    .line 149
    .line 150
    iput v7, v1, Lׅ/d11;->x:I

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
    iput-object v10, v1, Lׅ/d11;->A:Ljava/lang/String;

    .line 158
    .line 159
    return v7

    .line 160
    :cond_6
    iget-object v6, v1, Lׅ/d11;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 161
    .line 162
    invoke-static {v6}, Lׅ/f11;->Х(Lcom/maxmpz/audioplayer/player/PlayerService;)Lׅ/i52;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    if-eqz v6, :cond_7

    .line 167
    .line 168
    iget-object v11, v6, Lׅ/i52;->B:Ljava/lang/String;

    .line 169
    .line 170
    iget-object v12, v1, Lׅ/d11;->A:Ljava/lang/String;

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
    iput-object v10, v1, Lׅ/d11;->A:Ljava/lang/String;

    .line 179
    .line 180
    :cond_8
    if-nez v6, :cond_9

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_9
    iget-object v11, v6, Lׅ/i52;->В:Ljava/lang/String;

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
    invoke-static/range {p0 .. p5}, Lׅ/z01;->A(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/z01;)Z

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
    invoke-static {v4, v3}, Lׅ/iz1;->А(Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-nez v0, :cond_e

    .line 215
    .line 216
    iput-object v10, v1, Lׅ/d11;->A:Ljava/lang/String;

    .line 217
    .line 218
    return v7

    .line 219
    :cond_e
    iget-object v0, v1, Lׅ/d11;->A:Ljava/lang/String;

    .line 220
    .line 221
    if-eqz v0, :cond_f

    .line 222
    .line 223
    :goto_3
    return v7

    .line 224
    :cond_f
    iput-object v6, v1, Lׅ/d11;->К:Lׅ/i52;

    .line 225
    .line 226
    iput-boolean v5, v1, Lׅ/d11;->y:Z

    .line 227
    .line 228
    return v5
.end method


# virtual methods
.method public final B(Z)V
    .locals 44

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    iget-boolean v0, v5, Lׅ/z01;->P:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_6b

    .line 8
    .line 9
    :cond_0
    iget-object v0, v5, Lׅ/z01;->H:Lׅ/d11;

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    iput-boolean v6, v0, Lׅ/d11;->y:Z

    .line 13
    .line 14
    iput-boolean v6, v0, Lׅ/d11;->у:Z

    .line 15
    .line 16
    const/4 v7, 0x0

    .line 17
    iput-object v7, v0, Lׅ/d11;->К:Lׅ/i52;

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    sget-object v1, Lׅ/z01;->o:Lׅ/ra0;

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
    sput-wide v2, Lׅ/z01;->C:J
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
    iget-object v1, v5, Lׅ/z01;->A:Landroid/media/MediaRouter;

    .line 36
    .line 37
    iget-object v0, v5, Lׅ/z01;->Х:Landroid/media/MediaRouter2;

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
    invoke-static {v0}, Lׅ/jc;->X(Ljava/lang/Object;)Landroid/media/MediaRoute2Info;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    invoke-static {v0}, Lׅ/f11;->Н(Landroid/media/MediaRoute2Info;)I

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
    iget-object v3, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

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
    iget-object v14, v5, Lׅ/z01;->О:Ljava/lang/String;

    .line 111
    .line 112
    iget-object v15, v5, Lׅ/z01;->O:Ljava/lang/String;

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
    sget-boolean v20, Lׅ/b11;->В:Z

    .line 140
    .line 141
    if-nez v20, :cond_6

    .line 142
    .line 143
    const/high16 v20, 0x800000

    .line 144
    .line 145
    iget-object v2, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 146
    .line 147
    invoke-static {v2}, Lׅ/f11;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    goto :goto_5

    .line 152
    :cond_6
    const/high16 v20, 0x800000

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
    move-result v21

    .line 168
    move-object/from16 v22, v2

    .line 169
    .line 170
    and-int v2, v21, v20

    .line 171
    .line 172
    move/from16 v21, v3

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
    move-object/from16 v22, v2

    .line 189
    .line 190
    move/from16 v21, v3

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
    const/16 v23, 0x3

    .line 196
    .line 197
    if-lt v0, v3, :cond_c

    .line 198
    .line 199
    sget-boolean v0, Lׅ/b11;->А:Z

    .line 200
    .line 201
    if-eqz v0, :cond_c

    .line 202
    .line 203
    if-nez v2, :cond_c

    .line 204
    .line 205
    sget-object v0, Lׅ/f11;->В:Ljava/lang/reflect/Method;

    .line 206
    .line 207
    const-string v3, ""

    .line 208
    .line 209
    move/from16 v24, v2

    .line 210
    .line 211
    const-string v2, "PSRouterUtils"

    .line 212
    .line 213
    :try_start_1
    invoke-static/range {v23 .. v23}, Landroid/media/AudioTrack;->getNativeOutputSampleRate(I)I

    .line 214
    .line 215
    .line 216
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_8

    .line 217
    move-object/from16 v25, v15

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
    move-object/from16 v26, v14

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
    move-object/from16 v27, v11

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
    move-object/from16 v27, v11

    .line 327
    .line 328
    goto :goto_9

    .line 329
    :catchall_6
    move-exception v0

    .line 330
    move-object/from16 v27, v11

    .line 331
    .line 332
    move-object/from16 v26, v14

    .line 333
    .line 334
    goto :goto_9

    .line 335
    :catchall_7
    move-exception v0

    .line 336
    move-object/from16 v27, v11

    .line 337
    .line 338
    move-object/from16 v26, v14

    .line 339
    .line 340
    goto :goto_9

    .line 341
    :catchall_8
    move-exception v0

    .line 342
    move-object/from16 v27, v11

    .line 343
    .line 344
    move-object/from16 v26, v14

    .line 345
    .line 346
    move-object/from16 v25, v15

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
    move/from16 v24, v2

    .line 377
    .line 378
    move-object/from16 v27, v11

    .line 379
    .line 380
    move-object/from16 v26, v14

    .line 381
    .line 382
    move-object/from16 v25, v15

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
    if-eqz v24, :cond_f

    .line 407
    .line 408
    if-eqz v4, :cond_e

    .line 409
    .line 410
    iget-object v0, v5, Lׅ/z01;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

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
    move-object/from16 v8, v22

    .line 429
    .line 430
    move-object/from16 v12, v25

    .line 431
    .line 432
    move-object/from16 v11, v27

    .line 433
    .line 434
    const/4 v3, 0x5

    .line 435
    :goto_f
    move-object/from16 v22, v9

    .line 436
    .line 437
    move-object/from16 v9, v26

    .line 438
    .line 439
    goto/16 :goto_52

    .line 440
    .line 441
    :cond_f
    sget-boolean v4, Lׅ/b11;->В:Z

    .line 442
    .line 443
    if-nez v4, :cond_13

    .line 444
    .line 445
    if-eqz v9, :cond_13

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
    if-ne v4, v15, :cond_13

    .line 453
    .line 454
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getPresentationDisplay()Landroid/view/Display;

    .line 455
    .line 456
    .line 457
    move-result-object v4

    .line 458
    if-eqz v4, :cond_13

    .line 459
    .line 460
    :try_start_c
    sget-object v15, Lׅ/f11;->В:Ljava/lang/reflect/Method;

    .line 461
    .line 462
    if-nez v15, :cond_10

    .line 463
    .line 464
    const-class v15, Landroid/view/Display;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_e

    .line 465
    .line 466
    move-object/from16 v29, v0

    .line 467
    .line 468
    :try_start_d
    const-string v0, "getType"
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_d

    .line 469
    .line 470
    move-object/from16 v30, v2

    .line 471
    .line 472
    const/4 v2, 0x0

    .line 473
    :try_start_e
    invoke-virtual {v15, v0, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    sput-object v0, Lׅ/f11;->В:Ljava/lang/reflect/Method;

    .line 478
    .line 479
    goto :goto_12

    .line 480
    :catchall_c
    :goto_10
    nop

    .line 481
    goto :goto_14

    .line 482
    :catchall_d
    :goto_11
    move-object/from16 v30, v2

    .line 483
    .line 484
    goto :goto_10

    .line 485
    :catchall_e
    move-object/from16 v29, v0

    .line 486
    .line 487
    goto :goto_11

    .line 488
    :cond_10
    move-object/from16 v29, v0

    .line 489
    .line 490
    move-object/from16 v30, v2

    .line 491
    .line 492
    :goto_12
    sget-object v0, Lׅ/f11;->В:Ljava/lang/reflect/Method;

    .line 493
    .line 494
    if-eqz v0, :cond_11

    .line 495
    .line 496
    const/4 v2, 0x0

    .line 497
    invoke-virtual {v0, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    const/16 v19, 0x1

    .line 502
    .line 503
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 504
    .line 505
    .line 506
    move-result-object v2

    .line 507
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    move-result v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_c

    .line 511
    :goto_13
    const/4 v2, 0x1

    .line 512
    goto :goto_15

    .line 513
    :cond_11
    :goto_14
    const/4 v0, 0x0

    .line 514
    goto :goto_13

    .line 515
    :goto_15
    xor-int/2addr v0, v2

    .line 516
    if-ne v0, v2, :cond_14

    .line 517
    .line 518
    sget-boolean v0, Lׅ/p31;->х:Z

    .line 519
    .line 520
    if-eqz v0, :cond_12

    .line 521
    .line 522
    goto :goto_16

    .line 523
    :cond_12
    const/4 v0, 0x0

    .line 524
    goto :goto_19

    .line 525
    :cond_13
    move-object/from16 v29, v0

    .line 526
    .line 527
    move-object/from16 v30, v2

    .line 528
    .line 529
    :cond_14
    :goto_16
    iget-object v0, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 530
    .line 531
    iget-object v2, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 532
    .line 533
    sget-object v4, Lׅ/f11;->В:Ljava/lang/reflect/Method;

    .line 534
    .line 535
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 536
    .line 537
    const/16 v15, 0x17

    .line 538
    .line 539
    if-lt v4, v15, :cond_19

    .line 540
    .line 541
    check-cast v2, [Landroid/media/AudioDeviceInfo;

    .line 542
    .line 543
    if-nez v2, :cond_15

    .line 544
    .line 545
    invoke-static {v0}, Lׅ/f11;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 546
    .line 547
    .line 548
    move-result-object v2

    .line 549
    :cond_15
    if-eqz v2, :cond_19

    .line 550
    .line 551
    array-length v0, v2

    .line 552
    const/4 v4, 0x0

    .line 553
    :goto_17
    if-ge v4, v0, :cond_19

    .line 554
    .line 555
    aget-object v15, v2, v4

    .line 556
    .line 557
    move/from16 v31, v0

    .line 558
    .line 559
    if-eqz v15, :cond_17

    .line 560
    .line 561
    invoke-virtual {v15}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 562
    .line 563
    .line 564
    move-result v0

    .line 565
    invoke-virtual {v15}, Landroid/media/AudioDeviceInfo;->isSink()Z

    .line 566
    .line 567
    .line 568
    move-result v32

    .line 569
    if-eqz v32, :cond_17

    .line 570
    .line 571
    move-object/from16 v32, v2

    .line 572
    .line 573
    const/16 v2, 0x19

    .line 574
    .line 575
    if-eq v0, v2, :cond_16

    .line 576
    .line 577
    const/16 v2, 0x2711

    .line 578
    .line 579
    if-ne v0, v2, :cond_18

    .line 580
    .line 581
    invoke-virtual {v15}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 582
    .line 583
    .line 584
    move-result-object v0

    .line 585
    const-string v2, "remote-submix"

    .line 586
    .line 587
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 588
    .line 589
    .line 590
    move-result v0

    .line 591
    if-eqz v0, :cond_18

    .line 592
    .line 593
    :cond_16
    const/4 v0, 0x1

    .line 594
    goto :goto_18

    .line 595
    :cond_17
    move-object/from16 v32, v2

    .line 596
    .line 597
    :cond_18
    add-int/lit8 v4, v4, 0x1

    .line 598
    .line 599
    move/from16 v0, v31

    .line 600
    .line 601
    move-object/from16 v2, v32

    .line 602
    .line 603
    goto :goto_17

    .line 604
    :cond_19
    const/4 v0, 0x0

    .line 605
    :goto_18
    if-eqz v0, :cond_1d

    .line 606
    .line 607
    :goto_19
    if-nez v0, :cond_1c

    .line 608
    .line 609
    if-eqz v9, :cond_1a

    .line 610
    .line 611
    iget-object v0, v5, Lׅ/z01;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 612
    .line 613
    invoke-virtual {v9, v0}, Landroid/media/MediaRouter$RouteInfo;->getName(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 614
    .line 615
    .line 616
    move-result-object v0

    .line 617
    goto :goto_1a

    .line 618
    :cond_1a
    const/4 v0, 0x0

    .line 619
    :goto_1a
    if-eqz v0, :cond_1b

    .line 620
    .line 621
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v0

    .line 625
    goto :goto_1b

    .line 626
    :cond_1b
    const/4 v0, 0x0

    .line 627
    :goto_1b
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 628
    .line 629
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 630
    .line 631
    :cond_1c
    move-object/from16 v8, v22

    .line 632
    .line 633
    move-object/from16 v12, v25

    .line 634
    .line 635
    move-object/from16 v11, v27

    .line 636
    .line 637
    const/4 v3, 0x4

    .line 638
    goto/16 :goto_f

    .line 639
    .line 640
    :cond_1d
    sget-object v15, Lׅ/f11;->B:[I

    .line 641
    .line 642
    const-string v0, "Unknown BT"

    .line 643
    .line 644
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 645
    .line 646
    const/16 v4, 0x17

    .line 647
    .line 648
    if-lt v2, v4, :cond_1f

    .line 649
    .line 650
    invoke-static {v14}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    move-result v2

    .line 654
    if-eqz v2, :cond_1f

    .line 655
    .line 656
    invoke-virtual {v14}, Landroid/media/AudioDeviceInfo;->isSink()Z

    .line 657
    .line 658
    .line 659
    move-result v2

    .line 660
    if-eqz v2, :cond_1f

    .line 661
    .line 662
    invoke-virtual {v14}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 663
    .line 664
    .line 665
    move-result v2

    .line 666
    invoke-static {v15, v2}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 667
    .line 668
    .line 669
    move-result v2

    .line 670
    if-eqz v2, :cond_1f

    .line 671
    .line 672
    invoke-virtual {v14}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 673
    .line 674
    .line 675
    move-result-object v2

    .line 676
    if-eqz v2, :cond_1e

    .line 677
    .line 678
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v2

    .line 682
    :goto_1c
    const/4 v4, 0x0

    .line 683
    goto :goto_1d

    .line 684
    :cond_1e
    const/4 v2, 0x0

    .line 685
    goto :goto_1c

    .line 686
    :goto_1d
    invoke-static {v2, v0, v4}, Lׅ/f11;->A(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    invoke-static {v14}, Lׅ/f11;->х(Landroid/media/AudioDeviceInfo;)Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    iput-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 694
    .line 695
    const/4 v0, 0x1

    .line 696
    goto :goto_1e

    .line 697
    :cond_1f
    const/4 v0, 0x0

    .line 698
    :goto_1e
    if-nez v0, :cond_21

    .line 699
    .line 700
    if-nez v14, :cond_23

    .line 701
    .line 702
    sget-boolean v0, Lׅ/b11;->В:Z

    .line 703
    .line 704
    if-nez v0, :cond_20

    .line 705
    .line 706
    sget-boolean v31, Lׅ/b11;->B:Z

    .line 707
    .line 708
    if-eqz v31, :cond_22

    .line 709
    .line 710
    :cond_20
    if-eqz v27, :cond_22

    .line 711
    .line 712
    invoke-static {v15, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 713
    .line 714
    .line 715
    move-result v31

    .line 716
    if-eqz v31, :cond_22

    .line 717
    .line 718
    sget-boolean v31, Lׅ/b11;->B:Z

    .line 719
    .line 720
    if-eqz v31, :cond_21

    .line 721
    .line 722
    iget-object v4, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 723
    .line 724
    iget-object v2, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 725
    .line 726
    invoke-static {v4, v2, v1}, Lׅ/f11;->В(Landroid/media/AudioManager;Ljava/lang/Object;Landroid/media/MediaRouter;)Z

    .line 727
    .line 728
    .line 729
    move-result v2

    .line 730
    if-nez v2, :cond_21

    .line 731
    .line 732
    goto :goto_20

    .line 733
    :cond_21
    :goto_1f
    move-object v2, v8

    .line 734
    move-object v4, v11

    .line 735
    move-object/from16 v8, v22

    .line 736
    .line 737
    move-object/from16 v0, v29

    .line 738
    .line 739
    move-object/from16 v1, v30

    .line 740
    .line 741
    const/16 v11, 0x1a

    .line 742
    .line 743
    goto :goto_23

    .line 744
    :cond_22
    :goto_20
    if-eqz v0, :cond_24

    .line 745
    .line 746
    if-eqz v0, :cond_23

    .line 747
    .line 748
    sget-boolean v0, Lׅ/b11;->A:Z

    .line 749
    .line 750
    if-eqz v0, :cond_23

    .line 751
    .line 752
    sget-object v0, Lׅ/f11;->х:[I

    .line 753
    .line 754
    invoke-static {v0, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 755
    .line 756
    .line 757
    move-result v0

    .line 758
    if-eqz v0, :cond_23

    .line 759
    .line 760
    goto :goto_21

    .line 761
    :cond_23
    move-object v2, v8

    .line 762
    move-object v4, v11

    .line 763
    move-object/from16 v8, v22

    .line 764
    .line 765
    move-object/from16 v0, v29

    .line 766
    .line 767
    move-object/from16 v1, v30

    .line 768
    .line 769
    goto/16 :goto_35

    .line 770
    .line 771
    :cond_24
    :goto_21
    if-nez v21, :cond_25

    .line 772
    .line 773
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 774
    .line 775
    const/16 v2, 0x18

    .line 776
    .line 777
    if-lt v0, v2, :cond_23

    .line 778
    .line 779
    if-eqz v9, :cond_23

    .line 780
    .line 781
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getDeviceType()I

    .line 782
    .line 783
    .line 784
    move-result v2

    .line 785
    const/4 v4, 0x3

    .line 786
    if-ne v2, v4, :cond_23

    .line 787
    .line 788
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getPlaybackType()I

    .line 789
    .line 790
    .line 791
    move-result v2

    .line 792
    if-nez v2, :cond_23

    .line 793
    .line 794
    const/16 v2, 0x1a

    .line 795
    .line 796
    if-ge v0, v2, :cond_26

    .line 797
    .line 798
    if-eqz v1, :cond_23

    .line 799
    .line 800
    invoke-virtual {v1}, Landroid/media/MediaRouter;->getDefaultRoute()Landroid/media/MediaRouter$RouteInfo;

    .line 801
    .line 802
    .line 803
    move-result-object v0

    .line 804
    if-eq v9, v0, :cond_23

    .line 805
    .line 806
    goto :goto_22

    .line 807
    :cond_25
    const/16 v2, 0x1a

    .line 808
    .line 809
    const/4 v4, 0x3

    .line 810
    :cond_26
    :goto_22
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 811
    .line 812
    const/16 v2, 0x17

    .line 813
    .line 814
    if-lt v0, v2, :cond_21

    .line 815
    .line 816
    const/16 v2, 0x1c

    .line 817
    .line 818
    if-gt v0, v2, :cond_27

    .line 819
    .line 820
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 821
    .line 822
    if-nez v0, :cond_21

    .line 823
    .line 824
    :cond_27
    iget-object v0, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 825
    .line 826
    iget-object v2, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 827
    .line 828
    invoke-static {v0, v2, v1}, Lׅ/f11;->В(Landroid/media/AudioManager;Ljava/lang/Object;Landroid/media/MediaRouter;)Z

    .line 829
    .line 830
    .line 831
    move-result v0

    .line 832
    if-eqz v0, :cond_23

    .line 833
    .line 834
    goto :goto_1f

    .line 835
    :goto_23
    invoke-static/range {v0 .. v5}, Lׅ/z01;->А(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/z01;)Z

    .line 836
    .line 837
    .line 838
    move-result v20

    .line 839
    if-nez v20, :cond_3b

    .line 840
    .line 841
    iget-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 842
    .line 843
    if-eqz v0, :cond_2b

    .line 844
    .line 845
    sget-boolean v0, Lׅ/b11;->В:Z

    .line 846
    .line 847
    if-eqz v0, :cond_28

    .line 848
    .line 849
    if-eqz v27, :cond_28

    .line 850
    .line 851
    invoke-static {v15, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 852
    .line 853
    .line 854
    move-result v0

    .line 855
    if-nez v0, :cond_2b

    .line 856
    .line 857
    :cond_28
    iget-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 858
    .line 859
    check-cast v0, Ljava/lang/CharSequence;

    .line 860
    .line 861
    if-eqz v0, :cond_2a

    .line 862
    .line 863
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 864
    .line 865
    .line 866
    move-result v0

    .line 867
    if-nez v0, :cond_29

    .line 868
    .line 869
    goto :goto_24

    .line 870
    :cond_29
    iget-object v0, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 871
    .line 872
    check-cast v0, Ljava/lang/String;

    .line 873
    .line 874
    goto :goto_25

    .line 875
    :cond_2a
    :goto_24
    const/4 v0, 0x0

    .line 876
    :goto_25
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 877
    .line 878
    :goto_26
    const/4 v11, 0x0

    .line 879
    const/4 v15, 0x3

    .line 880
    goto/16 :goto_34

    .line 881
    .line 882
    :cond_2b
    if-eqz v27, :cond_2c

    .line 883
    .line 884
    invoke-static {v15, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 885
    .line 886
    .line 887
    move-result v0

    .line 888
    if-eqz v0, :cond_2c

    .line 889
    .line 890
    invoke-virtual/range {v27 .. v27}, Landroid/media/MediaRoute2Info;->getName()Ljava/lang/CharSequence;

    .line 891
    .line 892
    .line 893
    move-result-object v0

    .line 894
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 895
    .line 896
    .line 897
    move-result-object v0

    .line 898
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 899
    .line 900
    goto :goto_26

    .line 901
    :cond_2c
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 902
    .line 903
    const/16 v1, 0x18

    .line 904
    .line 905
    if-lt v0, v1, :cond_2d

    .line 906
    .line 907
    if-eqz v9, :cond_2d

    .line 908
    .line 909
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getDeviceType()I

    .line 910
    .line 911
    .line 912
    move-result v1

    .line 913
    invoke-static {v15, v1}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 914
    .line 915
    .line 916
    move-result v1

    .line 917
    if-eqz v1, :cond_2d

    .line 918
    .line 919
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getName()Ljava/lang/CharSequence;

    .line 920
    .line 921
    .line 922
    move-result-object v0

    .line 923
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v0

    .line 927
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 928
    .line 929
    goto :goto_26

    .line 930
    :cond_2d
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 931
    .line 932
    const-string v2, ""

    .line 933
    .line 934
    const-string v3, "PSRouterUtils"

    .line 935
    .line 936
    const/16 v15, 0x17

    .line 937
    .line 938
    if-lt v0, v15, :cond_37

    .line 939
    .line 940
    if-lt v0, v11, :cond_30

    .line 941
    .line 942
    :try_start_f
    sget-object v4, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;
    :try_end_f
    .catch Ljava/lang/SecurityException; {:try_start_f .. :try_end_f} :catch_0
    .catchall {:try_start_f .. :try_end_f} :catchall_10

    .line 943
    .line 944
    if-eqz v4, :cond_30

    .line 945
    .line 946
    :try_start_10
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothDevice;->getAlias()Ljava/lang/String;

    .line 947
    .line 948
    .line 949
    move-result-object v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_f

    .line 950
    goto :goto_27

    .line 951
    :catchall_f
    nop

    .line 952
    const/4 v0, 0x0

    .line 953
    :goto_27
    if-eqz v0, :cond_2e

    .line 954
    .line 955
    :try_start_11
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 956
    .line 957
    .line 958
    move-result v1
    :try_end_11
    .catch Ljava/lang/SecurityException; {:try_start_11 .. :try_end_11} :catch_0
    .catchall {:try_start_11 .. :try_end_11} :catchall_10

    .line 959
    if-nez v1, :cond_2f

    .line 960
    .line 961
    goto :goto_28

    .line 962
    :catchall_10
    move-exception v0

    .line 963
    const/4 v15, 0x3

    .line 964
    goto/16 :goto_30

    .line 965
    .line 966
    :catch_0
    move-exception v0

    .line 967
    const/4 v15, 0x3

    .line 968
    goto/16 :goto_31

    .line 969
    .line 970
    :cond_2e
    :goto_28
    :try_start_12
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 971
    .line 972
    .line 973
    move-result-object v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_11

    .line 974
    :catchall_11
    :cond_2f
    :try_start_13
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 975
    .line 976
    .line 977
    move-result-object v0

    .line 978
    const/4 v11, 0x0

    .line 979
    const/4 v15, 0x3

    .line 980
    :goto_29
    const/16 v18, 0x0

    .line 981
    .line 982
    goto/16 :goto_33

    .line 983
    .line 984
    :cond_30
    check-cast v1, [Landroid/media/AudioDeviceInfo;

    .line 985
    .line 986
    if-lt v0, v11, :cond_32

    .line 987
    .line 988
    if-eqz v9, :cond_32

    .line 989
    .line 990
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getDeviceType()I

    .line 991
    .line 992
    .line 993
    move-result v0
    :try_end_13
    .catch Ljava/lang/SecurityException; {:try_start_13 .. :try_end_13} :catch_0
    .catchall {:try_start_13 .. :try_end_13} :catchall_10

    .line 994
    const/4 v15, 0x3

    .line 995
    if-ne v0, v15, :cond_33

    .line 996
    .line 997
    :try_start_14
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getName()Ljava/lang/CharSequence;

    .line 998
    .line 999
    .line 1000
    move-result-object v0

    .line 1001
    if-eqz v0, :cond_33

    .line 1002
    .line 1003
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 1004
    .line 1005
    .line 1006
    move-result v4

    .line 1007
    if-nez v4, :cond_31

    .line 1008
    .line 1009
    goto :goto_2b

    .line 1010
    :cond_31
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v0

    .line 1014
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v0

    .line 1018
    :goto_2a
    const/4 v11, 0x0

    .line 1019
    goto :goto_29

    .line 1020
    :catchall_12
    move-exception v0

    .line 1021
    goto :goto_30

    .line 1022
    :catch_1
    move-exception v0

    .line 1023
    goto :goto_31

    .line 1024
    :cond_32
    const/4 v15, 0x3

    .line 1025
    :cond_33
    :goto_2b
    if-eqz v1, :cond_38

    .line 1026
    .line 1027
    array-length v0, v1

    .line 1028
    add-int/lit8 v0, v0, -0x1

    .line 1029
    .line 1030
    if-ltz v0, :cond_38

    .line 1031
    .line 1032
    :goto_2c
    add-int/lit8 v4, v0, -0x1

    .line 1033
    .line 1034
    aget-object v0, v1, v0

    .line 1035
    .line 1036
    if-eqz v0, :cond_35

    .line 1037
    .line 1038
    invoke-virtual {v0}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 1039
    .line 1040
    .line 1041
    move-result v6

    .line 1042
    sget-object v11, Lׅ/f11;->B:[I

    .line 1043
    .line 1044
    invoke-static {v11, v6}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 1045
    .line 1046
    .line 1047
    move-result v6

    .line 1048
    if-eqz v6, :cond_35

    .line 1049
    .line 1050
    invoke-virtual {v0}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v0

    .line 1054
    if-eqz v0, :cond_35

    .line 1055
    .line 1056
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 1057
    .line 1058
    .line 1059
    move-result v6

    .line 1060
    if-nez v6, :cond_34

    .line 1061
    .line 1062
    goto :goto_2d

    .line 1063
    :cond_34
    const-string v6, "null"

    .line 1064
    .line 1065
    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1066
    .line 1067
    .line 1068
    move-result v6

    .line 1069
    if-nez v6, :cond_35

    .line 1070
    .line 1071
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v0

    .line 1075
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v0

    .line 1079
    goto :goto_2a

    .line 1080
    :cond_35
    :goto_2d
    if-gez v4, :cond_36

    .line 1081
    .line 1082
    goto :goto_2e

    .line 1083
    :cond_36
    move v0, v4

    .line 1084
    goto :goto_2c

    .line 1085
    :cond_37
    const/4 v15, 0x3

    .line 1086
    :cond_38
    :goto_2e
    if-eqz v9, :cond_3a

    .line 1087
    .line 1088
    invoke-virtual {v9}, Landroid/media/MediaRouter$RouteInfo;->getName()Ljava/lang/CharSequence;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v0

    .line 1092
    if-eqz v0, :cond_3a

    .line 1093
    .line 1094
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 1095
    .line 1096
    .line 1097
    move-result v1

    .line 1098
    if-nez v1, :cond_39

    .line 1099
    .line 1100
    goto :goto_2f

    .line 1101
    :cond_39
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v0
    :try_end_14
    .catch Ljava/lang/SecurityException; {:try_start_14 .. :try_end_14} :catch_1
    .catchall {:try_start_14 .. :try_end_14} :catchall_12

    .line 1109
    goto :goto_2a

    .line 1110
    :cond_3a
    :goto_2f
    const/4 v11, 0x0

    .line 1111
    goto :goto_32

    .line 1112
    :goto_30
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1113
    .line 1114
    .line 1115
    goto :goto_2f

    .line 1116
    :goto_31
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1117
    .line 1118
    .line 1119
    goto :goto_2f

    .line 1120
    :goto_32
    filled-new-array {v11, v11}, [Ljava/lang/String;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v0

    .line 1124
    goto/16 :goto_29

    .line 1125
    .line 1126
    :goto_33
    aget-object v0, v0, v18

    .line 1127
    .line 1128
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1129
    .line 1130
    :goto_34
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1131
    .line 1132
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1133
    .line 1134
    move-object/from16 v22, v9

    .line 1135
    .line 1136
    move-object/from16 v12, v25

    .line 1137
    .line 1138
    move-object/from16 v9, v26

    .line 1139
    .line 1140
    move-object/from16 v11, v27

    .line 1141
    .line 1142
    const/4 v3, 0x2

    .line 1143
    goto/16 :goto_52

    .line 1144
    .line 1145
    :cond_3b
    const/4 v11, 0x0

    .line 1146
    const/4 v15, 0x3

    .line 1147
    iput-object v11, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1148
    .line 1149
    iput-object v11, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1150
    .line 1151
    iget-object v11, v5, Lׅ/z01;->H:Lׅ/d11;

    .line 1152
    .line 1153
    iget-boolean v11, v11, Lׅ/d11;->х:Z

    .line 1154
    .line 1155
    if-nez v11, :cond_3c

    .line 1156
    .line 1157
    const-string v11, "PSRouter"

    .line 1158
    .line 1159
    const-string v15, "handleRouteChanged BT vetoed by exclusiveUsbOwned"

    .line 1160
    .line 1161
    invoke-static {v11, v15}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1162
    .line 1163
    .line 1164
    :cond_3c
    :goto_35
    sget-object v11, Lׅ/f11;->А:[I

    .line 1165
    .line 1166
    const-string v15, "Unknown USB"

    .line 1167
    .line 1168
    move-object/from16 v29, v0

    .line 1169
    .line 1170
    new-instance v0, Lׅ/kb2;

    .line 1171
    .line 1172
    invoke-direct {v0, v6, v13, v8, v14}, Lׅ/kb2;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/Object;)V

    .line 1173
    .line 1174
    .line 1175
    move-object/from16 v30, v1

    .line 1176
    .line 1177
    const/4 v1, 0x1

    .line 1178
    invoke-static {v14, v11, v15, v1, v0}, Lׅ/f11;->Р(Ljava/lang/Object;[ILjava/lang/String;ZLkotlin/jvm/functions/Function2;)Z

    .line 1179
    .line 1180
    .line 1181
    move-result v0

    .line 1182
    if-nez v0, :cond_51

    .line 1183
    .line 1184
    if-nez v14, :cond_48

    .line 1185
    .line 1186
    sget-boolean v0, Lׅ/b11;->В:Z

    .line 1187
    .line 1188
    if-eqz v0, :cond_45

    .line 1189
    .line 1190
    if-eqz v27, :cond_3d

    .line 1191
    .line 1192
    move-object/from16 v1, v27

    .line 1193
    .line 1194
    goto :goto_36

    .line 1195
    :cond_3d
    const/4 v1, 0x0

    .line 1196
    :goto_36
    if-eqz v1, :cond_45

    .line 1197
    .line 1198
    invoke-static {v11, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 1199
    .line 1200
    .line 1201
    move-result v1

    .line 1202
    if-eqz v1, :cond_44

    .line 1203
    .line 1204
    if-nez v27, :cond_3e

    .line 1205
    .line 1206
    move/from16 v20, v0

    .line 1207
    .line 1208
    move-object/from16 v21, v3

    .line 1209
    .line 1210
    move-object/from16 v22, v9

    .line 1211
    .line 1212
    move-object/from16 v11, v27

    .line 1213
    .line 1214
    const/4 v0, 0x0

    .line 1215
    :goto_37
    const/4 v9, 0x2

    .line 1216
    goto :goto_38

    .line 1217
    :cond_3e
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1218
    .line 1219
    const/16 v11, 0x1c

    .line 1220
    .line 1221
    if-lt v1, v11, :cond_40

    .line 1222
    .line 1223
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1224
    .line 1225
    if-nez v1, :cond_3f

    .line 1226
    .line 1227
    iget-object v1, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 1228
    .line 1229
    invoke-static {v1}, Lׅ/f11;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v1

    .line 1233
    iput-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1234
    .line 1235
    :cond_3f
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1236
    .line 1237
    new-instance v15, Lׅ/y01;

    .line 1238
    .line 1239
    const/4 v11, 0x1

    .line 1240
    invoke-direct {v15, v10, v7, v8, v11}, Lׅ/y01;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1241
    .line 1242
    .line 1243
    move-object/from16 v11, v27

    .line 1244
    .line 1245
    invoke-static {v1, v11, v15}, Lׅ/f11;->P(Ljava/lang/Object;Landroid/media/MediaRoute2Info;Lkotlin/jvm/functions/Function3;)Z

    .line 1246
    .line 1247
    .line 1248
    move-result v1

    .line 1249
    if-eqz v1, :cond_41

    .line 1250
    .line 1251
    move/from16 v20, v0

    .line 1252
    .line 1253
    move-object/from16 v21, v3

    .line 1254
    .line 1255
    move-object/from16 v22, v9

    .line 1256
    .line 1257
    const/4 v0, 0x1

    .line 1258
    goto :goto_37

    .line 1259
    :cond_40
    move-object/from16 v11, v27

    .line 1260
    .line 1261
    :cond_41
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1262
    .line 1263
    if-nez v1, :cond_42

    .line 1264
    .line 1265
    iget-object v1, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 1266
    .line 1267
    invoke-static {v1}, Lׅ/f11;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 1268
    .line 1269
    .line 1270
    move-result-object v1

    .line 1271
    iput-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1272
    .line 1273
    :cond_42
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1274
    .line 1275
    iget-object v15, v5, Lׅ/z01;->y:Lׅ/g7;

    .line 1276
    .line 1277
    invoke-virtual {v15}, Lׅ/g7;->getValue()Ljava/lang/Object;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v15

    .line 1281
    check-cast v15, Landroid/hardware/usb/UsbManager;

    .line 1282
    .line 1283
    move/from16 v20, v0

    .line 1284
    .line 1285
    iget-object v0, v5, Lׅ/z01;->К:Lׅ/c11;

    .line 1286
    .line 1287
    move-object/from16 v21, v3

    .line 1288
    .line 1289
    new-instance v3, Lׅ/x01;

    .line 1290
    .line 1291
    move-object/from16 v22, v9

    .line 1292
    .line 1293
    const/4 v9, 0x2

    .line 1294
    invoke-direct {v3, v10, v7, v8, v9}, Lׅ/x01;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1295
    .line 1296
    .line 1297
    invoke-static {v1, v15, v0, v3}, Lׅ/f11;->B(Ljava/lang/Object;Landroid/hardware/usb/UsbManager;Lׅ/c11;Lkotlin/jvm/functions/Function3;)Z

    .line 1298
    .line 1299
    .line 1300
    move-result v0

    .line 1301
    :goto_38
    if-nez v0, :cond_43

    .line 1302
    .line 1303
    goto :goto_3a

    .line 1304
    :cond_43
    move-object/from16 v3, v21

    .line 1305
    .line 1306
    :goto_39
    move-object/from16 v0, v29

    .line 1307
    .line 1308
    move-object/from16 v1, v30

    .line 1309
    .line 1310
    goto/16 :goto_41

    .line 1311
    .line 1312
    :cond_44
    move/from16 v20, v0

    .line 1313
    .line 1314
    move-object/from16 v21, v3

    .line 1315
    .line 1316
    move-object/from16 v22, v9

    .line 1317
    .line 1318
    move-object/from16 v11, v27

    .line 1319
    .line 1320
    const/4 v9, 0x2

    .line 1321
    :goto_3a
    sget-object v0, Lׅ/f11;->A:[I

    .line 1322
    .line 1323
    invoke-static {v0, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 1324
    .line 1325
    .line 1326
    move-result v0

    .line 1327
    if-eqz v0, :cond_46

    .line 1328
    .line 1329
    iget-object v0, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 1330
    .line 1331
    invoke-static {v0}, Lׅ/f11;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v0

    .line 1335
    iput-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1336
    .line 1337
    iget-object v1, v5, Lׅ/z01;->y:Lׅ/g7;

    .line 1338
    .line 1339
    invoke-virtual {v1}, Lׅ/g7;->getValue()Ljava/lang/Object;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v1

    .line 1343
    check-cast v1, Landroid/hardware/usb/UsbManager;

    .line 1344
    .line 1345
    iget-object v3, v5, Lׅ/z01;->К:Lׅ/c11;

    .line 1346
    .line 1347
    new-instance v15, Lׅ/x01;

    .line 1348
    .line 1349
    const/4 v9, 0x0

    .line 1350
    invoke-direct {v15, v10, v7, v8, v9}, Lׅ/x01;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1351
    .line 1352
    .line 1353
    invoke-static {v0, v1, v3, v15}, Lׅ/f11;->B(Ljava/lang/Object;Landroid/hardware/usb/UsbManager;Lׅ/c11;Lkotlin/jvm/functions/Function3;)Z

    .line 1354
    .line 1355
    .line 1356
    move-result v0

    .line 1357
    if-nez v0, :cond_43

    .line 1358
    .line 1359
    goto :goto_3b

    .line 1360
    :cond_45
    move/from16 v20, v0

    .line 1361
    .line 1362
    move-object/from16 v21, v3

    .line 1363
    .line 1364
    move-object/from16 v22, v9

    .line 1365
    .line 1366
    move-object/from16 v11, v27

    .line 1367
    .line 1368
    :cond_46
    :goto_3b
    if-nez v20, :cond_47

    .line 1369
    .line 1370
    iget-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1371
    .line 1372
    iget-object v1, v5, Lׅ/z01;->y:Lׅ/g7;

    .line 1373
    .line 1374
    invoke-virtual {v1}, Lׅ/g7;->getValue()Ljava/lang/Object;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v1

    .line 1378
    check-cast v1, Landroid/hardware/usb/UsbManager;

    .line 1379
    .line 1380
    iget-object v3, v5, Lׅ/z01;->К:Lׅ/c11;

    .line 1381
    .line 1382
    new-instance v9, Lׅ/x01;

    .line 1383
    .line 1384
    const/4 v15, 0x1

    .line 1385
    invoke-direct {v9, v10, v7, v8, v15}, Lׅ/x01;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1386
    .line 1387
    .line 1388
    invoke-static {v0, v1, v3, v9}, Lׅ/f11;->B(Ljava/lang/Object;Landroid/hardware/usb/UsbManager;Lׅ/c11;Lkotlin/jvm/functions/Function3;)Z

    .line 1389
    .line 1390
    .line 1391
    move-result v0

    .line 1392
    if-nez v0, :cond_43

    .line 1393
    .line 1394
    :cond_47
    move-object/from16 v3, v21

    .line 1395
    .line 1396
    :goto_3c
    move-object/from16 v0, v29

    .line 1397
    .line 1398
    move-object/from16 v1, v30

    .line 1399
    .line 1400
    goto :goto_3d

    .line 1401
    :cond_48
    move-object/from16 v22, v9

    .line 1402
    .line 1403
    move-object/from16 v11, v27

    .line 1404
    .line 1405
    goto :goto_3c

    .line 1406
    :goto_3d
    invoke-static/range {v0 .. v5}, Lׅ/z01;->А(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/z01;)Z

    .line 1407
    .line 1408
    .line 1409
    move-result v9

    .line 1410
    if-eqz v9, :cond_49

    .line 1411
    .line 1412
    goto/16 :goto_41

    .line 1413
    .line 1414
    :cond_49
    sget-object v0, Lׅ/f11;->A:[I

    .line 1415
    .line 1416
    const-string v1, "Unknown Wired"

    .line 1417
    .line 1418
    const/4 v3, 0x0

    .line 1419
    const/4 v4, 0x0

    .line 1420
    invoke-static {v14, v0, v1, v4, v3}, Lׅ/f11;->Р(Ljava/lang/Object;[ILjava/lang/String;ZLkotlin/jvm/functions/Function2;)Z

    .line 1421
    .line 1422
    .line 1423
    move-result v1

    .line 1424
    if-nez v1, :cond_4f

    .line 1425
    .line 1426
    if-nez v14, :cond_4e

    .line 1427
    .line 1428
    sget-boolean v1, Lׅ/b11;->В:Z

    .line 1429
    .line 1430
    if-eqz v1, :cond_4a

    .line 1431
    .line 1432
    if-eqz v11, :cond_4a

    .line 1433
    .line 1434
    invoke-static {v0, v12}, Lkotlin/collections/ArraysKt;->A([II)Z

    .line 1435
    .line 1436
    .line 1437
    move-result v0

    .line 1438
    if-nez v0, :cond_4f

    .line 1439
    .line 1440
    :cond_4a
    if-nez v1, :cond_4e

    .line 1441
    .line 1442
    iget-object v0, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 1443
    .line 1444
    invoke-virtual {v0}, Landroid/media/AudioManager;->isWiredHeadsetOn()Z

    .line 1445
    .line 1446
    .line 1447
    move-result v0

    .line 1448
    if-nez v0, :cond_4f

    .line 1449
    .line 1450
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1451
    .line 1452
    const/16 v15, 0x17

    .line 1453
    .line 1454
    if-lt v0, v15, :cond_4e

    .line 1455
    .line 1456
    iget-object v1, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1457
    .line 1458
    if-lt v0, v15, :cond_4d

    .line 1459
    .line 1460
    check-cast v1, [Landroid/media/AudioDeviceInfo;

    .line 1461
    .line 1462
    if-eqz v1, :cond_4d

    .line 1463
    .line 1464
    array-length v0, v1

    .line 1465
    const/4 v2, 0x0

    .line 1466
    :goto_3e
    if-ge v2, v0, :cond_4d

    .line 1467
    .line 1468
    aget-object v3, v1, v2

    .line 1469
    .line 1470
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 1471
    .line 1472
    .line 1473
    move-result v4

    .line 1474
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->isSink()Z

    .line 1475
    .line 1476
    .line 1477
    move-result v3

    .line 1478
    if-eqz v3, :cond_4c

    .line 1479
    .line 1480
    const/16 v3, 0x13

    .line 1481
    .line 1482
    if-eq v4, v3, :cond_4b

    .line 1483
    .line 1484
    const/4 v3, 0x5

    .line 1485
    if-ne v4, v3, :cond_4c

    .line 1486
    .line 1487
    :cond_4b
    const/4 v0, 0x1

    .line 1488
    goto :goto_3f

    .line 1489
    :cond_4c
    add-int/lit8 v2, v2, 0x1

    .line 1490
    .line 1491
    goto :goto_3e

    .line 1492
    :cond_4d
    const/4 v0, 0x0

    .line 1493
    :goto_3f
    if-eqz v0, :cond_4e

    .line 1494
    .line 1495
    goto :goto_40

    .line 1496
    :cond_4e
    sget-boolean v0, Lׅ/p31;->Н:Z

    .line 1497
    .line 1498
    if-eqz v0, :cond_50

    .line 1499
    .line 1500
    :cond_4f
    :goto_40
    move-object/from16 v12, v25

    .line 1501
    .line 1502
    move-object/from16 v9, v26

    .line 1503
    .line 1504
    const/4 v3, 0x0

    .line 1505
    goto/16 :goto_52

    .line 1506
    .line 1507
    :cond_50
    move-object/from16 v12, v25

    .line 1508
    .line 1509
    move-object/from16 v9, v26

    .line 1510
    .line 1511
    const/4 v3, 0x1

    .line 1512
    goto/16 :goto_52

    .line 1513
    .line 1514
    :cond_51
    move-object/from16 v22, v9

    .line 1515
    .line 1516
    move-object/from16 v11, v27

    .line 1517
    .line 1518
    goto/16 :goto_39

    .line 1519
    .line 1520
    :goto_41
    invoke-static/range {v0 .. v5}, Lׅ/z01;->А(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/z01;)Z

    .line 1521
    .line 1522
    .line 1523
    iget-object v9, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1524
    .line 1525
    if-eqz v9, :cond_56

    .line 1526
    .line 1527
    check-cast v9, Ljava/lang/CharSequence;

    .line 1528
    .line 1529
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 1530
    .line 1531
    .line 1532
    move-result v9

    .line 1533
    if-nez v9, :cond_52

    .line 1534
    .line 1535
    const/4 v9, 0x1

    .line 1536
    goto :goto_42

    .line 1537
    :cond_52
    const/4 v9, 0x0

    .line 1538
    :goto_42
    if-nez v9, :cond_53

    .line 1539
    .line 1540
    iget-object v6, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1541
    .line 1542
    check-cast v6, Ljava/lang/String;

    .line 1543
    .line 1544
    goto :goto_43

    .line 1545
    :cond_53
    const/4 v6, 0x0

    .line 1546
    :goto_43
    iput-object v6, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1547
    .line 1548
    iget-object v6, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1549
    .line 1550
    check-cast v6, Ljava/lang/CharSequence;

    .line 1551
    .line 1552
    if-eqz v6, :cond_55

    .line 1553
    .line 1554
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 1555
    .line 1556
    .line 1557
    move-result v6

    .line 1558
    if-nez v6, :cond_54

    .line 1559
    .line 1560
    goto :goto_44

    .line 1561
    :cond_54
    const/4 v6, 0x0

    .line 1562
    goto :goto_45

    .line 1563
    :cond_55
    :goto_44
    const/4 v6, 0x1

    .line 1564
    :goto_45
    if-nez v6, :cond_56

    .line 1565
    .line 1566
    iget-object v6, v13, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1567
    .line 1568
    iput-object v6, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1569
    .line 1570
    :cond_56
    iget-object v6, v5, Lׅ/z01;->H:Lׅ/d11;

    .line 1571
    .line 1572
    iget-boolean v6, v6, Lׅ/d11;->y:Z

    .line 1573
    .line 1574
    if-nez v6, :cond_5b

    .line 1575
    .line 1576
    sget-boolean v6, Lׅ/b11;->В:Z

    .line 1577
    .line 1578
    if-eqz v6, :cond_5b

    .line 1579
    .line 1580
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1581
    .line 1582
    const/16 v9, 0x1c

    .line 1583
    .line 1584
    if-lt v6, v9, :cond_5b

    .line 1585
    .line 1586
    if-eqz v11, :cond_5b

    .line 1587
    .line 1588
    iget-object v6, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1589
    .line 1590
    check-cast v6, Ljava/lang/CharSequence;

    .line 1591
    .line 1592
    if-eqz v6, :cond_58

    .line 1593
    .line 1594
    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 1595
    .line 1596
    .line 1597
    move-result v6

    .line 1598
    if-eqz v6, :cond_57

    .line 1599
    .line 1600
    goto :goto_46

    .line 1601
    :cond_57
    const/4 v6, 0x0

    .line 1602
    goto :goto_47

    .line 1603
    :cond_58
    :goto_46
    const/4 v6, 0x1

    .line 1604
    :goto_47
    if-nez v6, :cond_59

    .line 1605
    .line 1606
    iget-object v6, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1607
    .line 1608
    iget-object v9, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1609
    .line 1610
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1611
    .line 1612
    .line 1613
    move-result v6

    .line 1614
    if-nez v6, :cond_59

    .line 1615
    .line 1616
    iget-object v6, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1617
    .line 1618
    if-nez v6, :cond_5b

    .line 1619
    .line 1620
    :cond_59
    iget-object v6, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1621
    .line 1622
    if-nez v6, :cond_5a

    .line 1623
    .line 1624
    iget-object v6, v5, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 1625
    .line 1626
    invoke-static {v6}, Lׅ/f11;->y(Landroid/media/AudioManager;)[Landroid/media/AudioDeviceInfo;

    .line 1627
    .line 1628
    .line 1629
    move-result-object v6

    .line 1630
    iput-object v6, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1631
    .line 1632
    :cond_5a
    iget-object v6, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1633
    .line 1634
    new-instance v9, Lׅ/y01;

    .line 1635
    .line 1636
    const/4 v12, 0x0

    .line 1637
    invoke-direct {v9, v10, v7, v8, v12}, Lׅ/y01;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;I)V

    .line 1638
    .line 1639
    .line 1640
    invoke-static {v6, v11, v9}, Lׅ/f11;->P(Ljava/lang/Object;Landroid/media/MediaRoute2Info;Lkotlin/jvm/functions/Function3;)Z

    .line 1641
    .line 1642
    .line 1643
    :cond_5b
    iget-object v6, v5, Lׅ/z01;->H:Lׅ/d11;

    .line 1644
    .line 1645
    iget-boolean v6, v6, Lׅ/d11;->y:Z

    .line 1646
    .line 1647
    if-eqz v6, :cond_5c

    .line 1648
    .line 1649
    iget v9, v5, Lׅ/z01;->р:I

    .line 1650
    .line 1651
    const/4 v15, 0x3

    .line 1652
    if-ne v9, v15, :cond_5c

    .line 1653
    .line 1654
    move-object/from16 v9, v26

    .line 1655
    .line 1656
    iput-object v9, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1657
    .line 1658
    move-object/from16 v12, v25

    .line 1659
    .line 1660
    iput-object v12, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1661
    .line 1662
    goto :goto_4d

    .line 1663
    :cond_5c
    move-object/from16 v12, v25

    .line 1664
    .line 1665
    move-object/from16 v9, v26

    .line 1666
    .line 1667
    if-eqz v6, :cond_62

    .line 1668
    .line 1669
    iget-object v6, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1670
    .line 1671
    check-cast v6, Ljava/lang/CharSequence;

    .line 1672
    .line 1673
    if-eqz v6, :cond_5e

    .line 1674
    .line 1675
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 1676
    .line 1677
    .line 1678
    move-result v6

    .line 1679
    if-nez v6, :cond_5d

    .line 1680
    .line 1681
    goto :goto_48

    .line 1682
    :cond_5d
    const/4 v6, 0x0

    .line 1683
    goto :goto_49

    .line 1684
    :cond_5e
    :goto_48
    const/4 v6, 0x1

    .line 1685
    :goto_49
    if-eqz v6, :cond_62

    .line 1686
    .line 1687
    invoke-static/range {v0 .. v5}, Lׅ/z01;->A(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/z01;)Z

    .line 1688
    .line 1689
    .line 1690
    move-result v0

    .line 1691
    if-eqz v0, :cond_5f

    .line 1692
    .line 1693
    iget-object v1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1694
    .line 1695
    iput-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1696
    .line 1697
    iget-object v1, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1698
    .line 1699
    iput-object v1, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1700
    .line 1701
    iget-object v1, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1702
    .line 1703
    iput-object v1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1704
    .line 1705
    goto :goto_4c

    .line 1706
    :cond_5f
    iget-object v1, v5, Lׅ/z01;->H:Lׅ/d11;

    .line 1707
    .line 1708
    iget-object v1, v1, Lׅ/d11;->К:Lׅ/i52;

    .line 1709
    .line 1710
    if-eqz v1, :cond_60

    .line 1711
    .line 1712
    iget-object v2, v1, Lׅ/i52;->В:Ljava/lang/String;

    .line 1713
    .line 1714
    goto :goto_4a

    .line 1715
    :cond_60
    const/4 v2, 0x0

    .line 1716
    :goto_4a
    iput-object v2, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1717
    .line 1718
    if-eqz v1, :cond_61

    .line 1719
    .line 1720
    iget-object v2, v1, Lׅ/i52;->B:Ljava/lang/String;

    .line 1721
    .line 1722
    goto :goto_4b

    .line 1723
    :cond_61
    const/4 v2, 0x0

    .line 1724
    :goto_4b
    iput-object v2, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1725
    .line 1726
    :goto_4c
    const-string v1, "PSRouter"

    .line 1727
    .line 1728
    iget-object v2, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1729
    .line 1730
    iget-object v3, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1731
    .line 1732
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1733
    .line 1734
    const-string v6, "handleRouteChanged USB exclusiveUsbOwned entering matchedFramework="

    .line 1735
    .line 1736
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1737
    .line 1738
    .line 1739
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1740
    .line 1741
    .line 1742
    const-string v0, " currentDeviceName=>"

    .line 1743
    .line 1744
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1745
    .line 1746
    .line 1747
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1748
    .line 1749
    .line 1750
    const-string v0, " currentDeviceAddress=>"

    .line 1751
    .line 1752
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1753
    .line 1754
    .line 1755
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1756
    .line 1757
    .line 1758
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1759
    .line 1760
    .line 1761
    move-result-object v0

    .line 1762
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1763
    .line 1764
    .line 1765
    :cond_62
    :goto_4d
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1766
    .line 1767
    check-cast v0, Ljava/lang/CharSequence;

    .line 1768
    .line 1769
    if-eqz v0, :cond_64

    .line 1770
    .line 1771
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 1772
    .line 1773
    .line 1774
    move-result v0

    .line 1775
    if-nez v0, :cond_63

    .line 1776
    .line 1777
    goto :goto_4e

    .line 1778
    :cond_63
    const/4 v0, 0x0

    .line 1779
    goto :goto_4f

    .line 1780
    :cond_64
    :goto_4e
    const/4 v0, 0x1

    .line 1781
    :goto_4f
    if-eqz v0, :cond_65

    .line 1782
    .line 1783
    const-string v0, "Unknown USB"

    .line 1784
    .line 1785
    iput-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1786
    .line 1787
    :cond_65
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1788
    .line 1789
    check-cast v0, Ljava/lang/CharSequence;

    .line 1790
    .line 1791
    if-eqz v0, :cond_67

    .line 1792
    .line 1793
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 1794
    .line 1795
    .line 1796
    move-result v0

    .line 1797
    if-nez v0, :cond_66

    .line 1798
    .line 1799
    goto :goto_50

    .line 1800
    :cond_66
    const/4 v0, 0x0

    .line 1801
    goto :goto_51

    .line 1802
    :cond_67
    :goto_50
    const/4 v0, 0x1

    .line 1803
    :goto_51
    if-eqz v0, :cond_68

    .line 1804
    .line 1805
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1806
    .line 1807
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1808
    .line 1809
    :cond_68
    const/4 v3, 0x3

    .line 1810
    :goto_52
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1811
    .line 1812
    if-nez v0, :cond_69

    .line 1813
    .line 1814
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1815
    .line 1816
    iput-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1817
    .line 1818
    :cond_69
    iget-object v0, v5, Lׅ/z01;->H:Lׅ/d11;

    .line 1819
    .line 1820
    iget-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1821
    .line 1822
    check-cast v1, Ljava/lang/String;

    .line 1823
    .line 1824
    const-string v2, "PSRouterUsbExclusiveLock"

    .line 1825
    .line 1826
    iget-boolean v4, v0, Lׅ/d11;->y:Z

    .line 1827
    .line 1828
    iget-boolean v6, v0, Lׅ/d11;->х:Z

    .line 1829
    .line 1830
    if-ne v4, v6, :cond_6a

    .line 1831
    .line 1832
    goto :goto_56

    .line 1833
    :cond_6a
    iput-boolean v4, v0, Lׅ/d11;->х:Z

    .line 1834
    .line 1835
    if-eqz v4, :cond_6d

    .line 1836
    .line 1837
    iget-object v0, v0, Lׅ/d11;->К:Lׅ/i52;

    .line 1838
    .line 1839
    if-eqz v0, :cond_6b

    .line 1840
    .line 1841
    iget-object v4, v0, Lׅ/i52;->В:Ljava/lang/String;

    .line 1842
    .line 1843
    goto :goto_53

    .line 1844
    :cond_6b
    const/4 v4, 0x0

    .line 1845
    :goto_53
    if-eqz v0, :cond_6c

    .line 1846
    .line 1847
    iget-object v0, v0, Lׅ/i52;->B:Ljava/lang/String;

    .line 1848
    .line 1849
    :goto_54
    const/4 v6, 0x0

    .line 1850
    const/4 v15, 0x3

    .line 1851
    goto :goto_55

    .line 1852
    :cond_6c
    const/4 v0, 0x0

    .line 1853
    goto :goto_54

    .line 1854
    :goto_55
    invoke-static {v1, v15, v6}, Lׅ/z10;->g(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 1855
    .line 1856
    .line 1857
    move-result-object v1

    .line 1858
    const-string v6, "publishTransition USB lock ENGAGED name="

    .line 1859
    .line 1860
    const-string v13, " path="

    .line 1861
    .line 1862
    const-string v14, " output="

    .line 1863
    .line 1864
    invoke-static {v6, v4, v13, v0, v14}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1865
    .line 1866
    .line 1867
    move-result-object v0

    .line 1868
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1869
    .line 1870
    .line 1871
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1872
    .line 1873
    .line 1874
    move-result-object v0

    .line 1875
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1876
    .line 1877
    .line 1878
    goto :goto_56

    .line 1879
    :cond_6d
    iget-object v0, v0, Lׅ/d11;->A:Ljava/lang/String;

    .line 1880
    .line 1881
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1882
    .line 1883
    const-string v4, "publishTransition USB lock RELEASED newDevice="

    .line 1884
    .line 1885
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1886
    .line 1887
    .line 1888
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1889
    .line 1890
    .line 1891
    const-string v4, " failedDevicePath="

    .line 1892
    .line 1893
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1894
    .line 1895
    .line 1896
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1897
    .line 1898
    .line 1899
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1900
    .line 1901
    .line 1902
    move-result-object v0

    .line 1903
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1904
    .line 1905
    .line 1906
    :goto_56
    iget v0, v5, Lׅ/z01;->р:I

    .line 1907
    .line 1908
    if-ne v3, v0, :cond_6f

    .line 1909
    .line 1910
    iget-object v0, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1911
    .line 1912
    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1913
    .line 1914
    .line 1915
    move-result v0

    .line 1916
    if-eqz v0, :cond_6f

    .line 1917
    .line 1918
    iget-object v0, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1919
    .line 1920
    invoke-static {v12, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1921
    .line 1922
    .line 1923
    move-result v0

    .line 1924
    if-nez v0, :cond_6e

    .line 1925
    .line 1926
    goto :goto_57

    .line 1927
    :cond_6e
    const/4 v0, 0x0

    .line 1928
    goto :goto_58

    .line 1929
    :cond_6f
    :goto_57
    const/4 v0, 0x1

    .line 1930
    :goto_58
    if-eqz v0, :cond_89

    .line 1931
    .line 1932
    const-string v0, "PSRouter"

    .line 1933
    .line 1934
    iget v1, v5, Lׅ/z01;->р:I

    .line 1935
    .line 1936
    invoke-static {v1}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 1937
    .line 1938
    .line 1939
    move-result-object v1

    .line 1940
    invoke-static {v3}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 1941
    .line 1942
    .line 1943
    move-result-object v2

    .line 1944
    iget v4, v5, Lׅ/z01;->р:I

    .line 1945
    .line 1946
    iget-object v6, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1947
    .line 1948
    iget-object v13, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 1949
    .line 1950
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1951
    .line 1952
    const/16 v15, 0x1e

    .line 1953
    .line 1954
    if-lt v14, v15, :cond_70

    .line 1955
    .line 1956
    goto :goto_59

    .line 1957
    :cond_70
    const/4 v11, 0x0

    .line 1958
    :goto_59
    const-string v15, "==handleRouteChanged DETECTED from="

    .line 1959
    .line 1960
    move-object/from16 v16, v8

    .line 1961
    .line 1962
    const-string v8, " to="

    .line 1963
    .line 1964
    move/from16 v20, v14

    .line 1965
    .line 1966
    const-string v14, " (old)curDevice="

    .line 1967
    .line 1968
    invoke-static {v15, v1, v8, v2, v14}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v1

    .line 1972
    const-string v2, " newDevice="

    .line 1973
    .line 1974
    const-string v8, " (new)currentDeviceName="

    .line 1975
    .line 1976
    invoke-static {v1, v4, v2, v3, v8}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 1977
    .line 1978
    .line 1979
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1980
    .line 1981
    .line 1982
    const-string v2, " previousDeviceName="

    .line 1983
    .line 1984
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1985
    .line 1986
    .line 1987
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1988
    .line 1989
    .line 1990
    const-string v2, " previousDeviceAddress="

    .line 1991
    .line 1992
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1993
    .line 1994
    .line 1995
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1996
    .line 1997
    .line 1998
    const-string v2, " (new)currentDeviceAddress="

    .line 1999
    .line 2000
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2001
    .line 2002
    .line 2003
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2004
    .line 2005
    .line 2006
    const-string v2, " selectedRoute="

    .line 2007
    .line 2008
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2009
    .line 2010
    .line 2011
    move-object/from16 v2, v22

    .line 2012
    .line 2013
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2014
    .line 2015
    .line 2016
    const-string v2, " selectedRoute2="

    .line 2017
    .line 2018
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2019
    .line 2020
    .line 2021
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2022
    .line 2023
    .line 2024
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2025
    .line 2026
    .line 2027
    move-result-object v1

    .line 2028
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 2029
    .line 2030
    .line 2031
    iget v0, v5, Lׅ/z01;->р:I

    .line 2032
    .line 2033
    iput v0, v5, Lׅ/z01;->p:I

    .line 2034
    .line 2035
    iput v3, v5, Lׅ/z01;->р:I

    .line 2036
    .line 2037
    iget-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2038
    .line 2039
    check-cast v1, Ljava/lang/String;

    .line 2040
    .line 2041
    iput-object v1, v5, Lׅ/z01;->О:Ljava/lang/String;

    .line 2042
    .line 2043
    iget-object v2, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2044
    .line 2045
    check-cast v2, Ljava/lang/String;

    .line 2046
    .line 2047
    iput-object v2, v5, Lׅ/z01;->O:Ljava/lang/String;

    .line 2048
    .line 2049
    new-instance v4, Lׅ/xj1;

    .line 2050
    .line 2051
    invoke-direct {v4, v3, v1, v0, v2}, Lׅ/xj1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 2052
    .line 2053
    .line 2054
    iget-object v1, v5, Lׅ/z01;->о:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2055
    .line 2056
    invoke-virtual {v1, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 2057
    .line 2058
    .line 2059
    move/from16 v1, v20

    .line 2060
    .line 2061
    const/16 v15, 0x17

    .line 2062
    .line 2063
    if-lt v1, v15, :cond_84

    .line 2064
    .line 2065
    const/4 v15, 0x3

    .line 2066
    if-ne v3, v15, :cond_84

    .line 2067
    .line 2068
    iget-object v2, v5, Lׅ/z01;->Р:Lׅ/ka1;

    .line 2069
    .line 2070
    move-object/from16 v8, v16

    .line 2071
    .line 2072
    iget-object v4, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 2073
    .line 2074
    invoke-static {v4}, Lׅ/kw0;->X(Ljava/lang/Object;)Z

    .line 2075
    .line 2076
    .line 2077
    move-result v6

    .line 2078
    if-eqz v6, :cond_71

    .line 2079
    .line 2080
    invoke-static {v4}, Lׅ/kw0;->А(Ljava/lang/Object;)Landroid/media/AudioDeviceInfo;

    .line 2081
    .line 2082
    .line 2083
    move-result-object v4

    .line 2084
    goto :goto_5a

    .line 2085
    :cond_71
    const/4 v4, 0x0

    .line 2086
    :goto_5a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2087
    .line 2088
    .line 2089
    if-nez v4, :cond_72

    .line 2090
    .line 2091
    goto/16 :goto_69

    .line 2092
    .line 2093
    :cond_72
    const/16 v15, 0x17

    .line 2094
    .line 2095
    if-lt v1, v15, :cond_73

    .line 2096
    .line 2097
    const/16 v6, 0x18

    .line 2098
    .line 2099
    if-gt v1, v6, :cond_74

    .line 2100
    .line 2101
    sget-boolean v1, Lׅ/p31;->В:Z

    .line 2102
    .line 2103
    if-eqz v1, :cond_74

    .line 2104
    .line 2105
    :cond_73
    const/4 v11, 0x0

    .line 2106
    goto/16 :goto_67

    .line 2107
    .line 2108
    :cond_74
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getSampleRates()[I

    .line 2109
    .line 2110
    .line 2111
    move-result-object v1

    .line 2112
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getEncodings()[I

    .line 2113
    .line 2114
    .line 2115
    move-result-object v6

    .line 2116
    if-eqz v6, :cond_7a

    .line 2117
    .line 2118
    array-length v7, v6

    .line 2119
    if-nez v7, :cond_75

    .line 2120
    .line 2121
    goto :goto_5e

    .line 2122
    :cond_75
    array-length v7, v6

    .line 2123
    new-array v7, v7, [I

    .line 2124
    .line 2125
    array-length v8, v6

    .line 2126
    const/4 v9, 0x0

    .line 2127
    :goto_5b
    if-ge v9, v8, :cond_79

    .line 2128
    .line 2129
    aget v10, v6, v9

    .line 2130
    .line 2131
    const/4 v15, 0x2

    .line 2132
    if-eq v10, v15, :cond_78

    .line 2133
    .line 2134
    const/4 v11, 0x4

    .line 2135
    if-eq v10, v11, :cond_77

    .line 2136
    .line 2137
    const/16 v12, 0x15

    .line 2138
    .line 2139
    if-eq v10, v12, :cond_77

    .line 2140
    .line 2141
    const/16 v12, 0x16

    .line 2142
    .line 2143
    if-eq v10, v12, :cond_76

    .line 2144
    .line 2145
    :goto_5c
    const/4 v10, 0x1

    .line 2146
    goto :goto_5d

    .line 2147
    :cond_76
    const/4 v10, 0x2

    .line 2148
    goto :goto_5d

    .line 2149
    :cond_77
    const/16 v10, 0x14

    .line 2150
    .line 2151
    goto :goto_5d

    .line 2152
    :cond_78
    const/4 v11, 0x4

    .line 2153
    goto :goto_5c

    .line 2154
    :goto_5d
    aput v10, v7, v9

    .line 2155
    .line 2156
    add-int/lit8 v9, v9, 0x1

    .line 2157
    .line 2158
    goto :goto_5b

    .line 2159
    :cond_79
    move-object/from16 v43, v7

    .line 2160
    .line 2161
    goto :goto_5f

    .line 2162
    :cond_7a
    :goto_5e
    const/16 v43, 0x0

    .line 2163
    .line 2164
    :goto_5f
    if-eqz v1, :cond_83

    .line 2165
    .line 2166
    const/16 v6, 0x10

    .line 2167
    .line 2168
    new-array v6, v6, [I

    .line 2169
    .line 2170
    array-length v7, v1

    .line 2171
    const/4 v8, 0x0

    .line 2172
    const/4 v11, 0x0

    .line 2173
    :goto_60
    const v9, 0xac44

    .line 2174
    .line 2175
    .line 2176
    if-ge v11, v7, :cond_7f

    .line 2177
    .line 2178
    aget v10, v1, v11

    .line 2179
    .line 2180
    if-lt v10, v9, :cond_7e

    .line 2181
    .line 2182
    add-int/lit8 v9, v8, -0x1

    .line 2183
    .line 2184
    :goto_61
    if-ltz v9, :cond_7c

    .line 2185
    .line 2186
    add-int/lit8 v12, v9, -0x1

    .line 2187
    .line 2188
    aget v9, v6, v9

    .line 2189
    .line 2190
    if-ne v9, v10, :cond_7b

    .line 2191
    .line 2192
    goto :goto_63

    .line 2193
    :cond_7b
    move v9, v12

    .line 2194
    goto :goto_61

    .line 2195
    :cond_7c
    array-length v9, v6

    .line 2196
    if-ne v8, v9, :cond_7d

    .line 2197
    .line 2198
    int-to-float v9, v8

    .line 2199
    const/high16 v12, 0x3fe00000    # 1.75f

    .line 2200
    .line 2201
    mul-float v9, v9, v12

    .line 2202
    .line 2203
    float-to-int v9, v9

    .line 2204
    const/16 v12, 0x8

    .line 2205
    .line 2206
    invoke-static {v12, v9}, Ljava/lang/Math;->max(II)I

    .line 2207
    .line 2208
    .line 2209
    move-result v9

    .line 2210
    new-array v12, v9, [I

    .line 2211
    .line 2212
    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    .line 2213
    .line 2214
    .line 2215
    move-result v9

    .line 2216
    const/4 v13, 0x0

    .line 2217
    invoke-static {v6, v13, v12, v13, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2218
    .line 2219
    .line 2220
    move-object v6, v12

    .line 2221
    goto :goto_62

    .line 2222
    :cond_7d
    move-object v12, v6

    .line 2223
    :goto_62
    add-int/lit8 v9, v8, 0x1

    .line 2224
    .line 2225
    aput v10, v6, v8

    .line 2226
    .line 2227
    move v8, v9

    .line 2228
    move-object v6, v12

    .line 2229
    :cond_7e
    :goto_63
    add-int/lit8 v11, v11, 0x1

    .line 2230
    .line 2231
    goto :goto_60

    .line 2232
    :cond_7f
    if-eqz v8, :cond_82

    .line 2233
    .line 2234
    const/4 v11, 0x1

    .line 2235
    if-ne v8, v11, :cond_80

    .line 2236
    .line 2237
    const/4 v11, 0x0

    .line 2238
    aget v1, v6, v11

    .line 2239
    .line 2240
    if-ne v1, v9, :cond_81

    .line 2241
    .line 2242
    goto :goto_65

    .line 2243
    :cond_80
    const/4 v11, 0x0

    .line 2244
    :cond_81
    new-array v1, v8, [I

    .line 2245
    .line 2246
    invoke-static {v6, v11, v1, v11, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2247
    .line 2248
    .line 2249
    :goto_64
    move-object/from16 v42, v1

    .line 2250
    .line 2251
    goto :goto_66

    .line 2252
    :cond_82
    const/4 v11, 0x0

    .line 2253
    :goto_65
    const/16 v42, 0x0

    .line 2254
    .line 2255
    goto :goto_66

    .line 2256
    :cond_83
    const/4 v11, 0x0

    .line 2257
    goto :goto_64

    .line 2258
    :goto_66
    invoke-virtual {v4}, Landroid/media/AudioDeviceInfo;->getProductName()Ljava/lang/CharSequence;

    .line 2259
    .line 2260
    .line 2261
    move-result-object v1

    .line 2262
    invoke-static {v1}, Lׅ/f11;->А(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 2263
    .line 2264
    .line 2265
    move-result-object v35

    .line 2266
    new-instance v33, Lׅ/mz0;

    .line 2267
    .line 2268
    const/16 v40, -0x1

    .line 2269
    .line 2270
    const/16 v41, 0x0

    .line 2271
    .line 2272
    const/16 v34, 0x3

    .line 2273
    .line 2274
    const/16 v36, 0x0

    .line 2275
    .line 2276
    const/16 v37, 0x0

    .line 2277
    .line 2278
    const/16 v38, 0x0

    .line 2279
    .line 2280
    const/16 v39, 0x0

    .line 2281
    .line 2282
    invoke-direct/range {v33 .. v43}, Lׅ/mz0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III[I[I)V

    .line 2283
    .line 2284
    .line 2285
    move-object/from16 v1, v33

    .line 2286
    .line 2287
    goto :goto_68

    .line 2288
    :goto_67
    const/4 v1, 0x0

    .line 2289
    :goto_68
    iput-object v1, v2, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 2290
    .line 2291
    goto :goto_6a

    .line 2292
    :cond_84
    :goto_69
    const/4 v11, 0x0

    .line 2293
    :goto_6a
    if-nez p1, :cond_87

    .line 2294
    .line 2295
    iget-object v1, v5, Lׅ/z01;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 2296
    .line 2297
    const-string v2, "PlayerServiceCore"

    .line 2298
    .line 2299
    new-instance v4, Ljava/lang/StringBuilder;

    .line 2300
    .line 2301
    const-string v6, "onRoutingChanged newDevice="

    .line 2302
    .line 2303
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2304
    .line 2305
    .line 2306
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2307
    .line 2308
    .line 2309
    const-string v6, " oldDevice="

    .line 2310
    .line 2311
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2312
    .line 2313
    .line 2314
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 2315
    .line 2316
    .line 2317
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2318
    .line 2319
    .line 2320
    move-result-object v4

    .line 2321
    invoke-static {v2, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 2322
    .line 2323
    .line 2324
    const/4 v4, 0x5

    .line 2325
    if-eq v0, v4, :cond_85

    .line 2326
    .line 2327
    sget-object v4, Lׅ/p20;->B2:Lׅ/mt1;

    .line 2328
    .line 2329
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 2330
    .line 2331
    if-eqz v4, :cond_86

    .line 2332
    .line 2333
    const/4 v15, 0x3

    .line 2334
    if-ne v3, v15, :cond_86

    .line 2335
    .line 2336
    :cond_85
    const/4 v11, 0x1

    .line 2337
    :cond_86
    const-string v4, "onRoutingChanged"

    .line 2338
    .line 2339
    invoke-static {v3}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 2340
    .line 2341
    .line 2342
    move-result-object v7

    .line 2343
    invoke-static {v0}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 2344
    .line 2345
    .line 2346
    move-result-object v0

    .line 2347
    new-instance v8, Ljava/lang/StringBuilder;

    .line 2348
    .line 2349
    const-string v9, "forcePause="

    .line 2350
    .line 2351
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2352
    .line 2353
    .line 2354
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 2355
    .line 2356
    .line 2357
    const-string v9, " newDevice="

    .line 2358
    .line 2359
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2360
    .line 2361
    .line 2362
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2363
    .line 2364
    .line 2365
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2366
    .line 2367
    .line 2368
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2369
    .line 2370
    .line 2371
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2372
    .line 2373
    .line 2374
    move-result-object v0

    .line 2375
    const/4 v15, 0x1

    .line 2376
    invoke-static {v15, v2, v4, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2377
    .line 2378
    .line 2379
    iget-object v0, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 2380
    .line 2381
    xor-int/lit8 v27, v11, 0x1

    .line 2382
    .line 2383
    const/16 v26, 0x0

    .line 2384
    .line 2385
    const-string v25, "onRoutingChanged"

    .line 2386
    .line 2387
    const/16 v28, 0x1

    .line 2388
    .line 2389
    const/16 v29, 0x0

    .line 2390
    .line 2391
    move-object/from16 v24, v0

    .line 2392
    .line 2393
    invoke-virtual/range {v24 .. v29}, Lׅ/s01;->Р(Ljava/lang/String;Lׅ/lz0;ZZZ)V

    .line 2394
    .line 2395
    .line 2396
    :cond_87
    const/4 v15, 0x2

    .line 2397
    if-eq v3, v15, :cond_88

    .line 2398
    .line 2399
    const/16 v17, 0x0

    .line 2400
    .line 2401
    sput-object v17, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->В:Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 2402
    .line 2403
    sput-object v17, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    .line 2404
    .line 2405
    :cond_88
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2406
    .line 2407
    const/16 v15, 0x17

    .line 2408
    .line 2409
    if-lt v0, v15, :cond_89

    .line 2410
    .line 2411
    const/4 v15, 0x3

    .line 2412
    if-ne v3, v15, :cond_89

    .line 2413
    .line 2414
    iget-object v7, v5, Lׅ/z01;->Р:Lׅ/ka1;

    .line 2415
    .line 2416
    iget-object v0, v7, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 2417
    .line 2418
    check-cast v0, Lׅ/mz0;

    .line 2419
    .line 2420
    if-eqz v0, :cond_89

    .line 2421
    .line 2422
    iget-object v0, v7, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 2423
    .line 2424
    check-cast v0, Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 2425
    .line 2426
    const v1, 0x7f0d0034

    .line 2427
    .line 2428
    .line 2429
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2430
    .line 2431
    .line 2432
    move-result-object v6

    .line 2433
    iget-object v0, v7, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 2434
    .line 2435
    move-object v11, v0

    .line 2436
    check-cast v11, Lׅ/mz0;

    .line 2437
    .line 2438
    const v8, 0x7f0d03d8

    .line 2439
    .line 2440
    .line 2441
    const/4 v9, 0x3

    .line 2442
    const/4 v10, 0x0

    .line 2443
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 2444
    .line 2445
    .line 2446
    :cond_89
    :goto_6b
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
    iget-object v3, p0, Lׅ/z01;->A:Landroid/media/MediaRouter;

    .line 7
    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    :try_start_0
    iget-object v4, p0, Lׅ/z01;->х:Lׅ/j01;

    .line 11
    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    invoke-virtual {v3, v4}, Landroid/media/MediaRouter;->removeCallback(Landroid/media/MediaRouter$Callback;)V

    .line 15
    .line 16
    .line 17
    iput-object v2, p0, Lׅ/z01;->х:Lׅ/j01;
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
    iget-object v3, p0, Lׅ/z01;->Х:Landroid/media/MediaRouter2;

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    :try_start_1
    iget-object v4, p0, Lׅ/z01;->X:Lׅ/k01;

    .line 35
    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Landroid/media/MediaRouter2;->unregisterRouteCallback(Landroid/media/MediaRouter2$RouteCallback;)V

    .line 39
    .line 40
    .line 41
    iput-object v2, p0, Lׅ/z01;->X:Lׅ/k01;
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
    iget-object v4, p0, Lׅ/z01;->x:Lׅ/uq0;

    .line 49
    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Landroid/media/MediaRouter2;->unregisterTransferCallback(Landroid/media/MediaRouter2$TransferCallback;)V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, Lׅ/z01;->x:Lׅ/uq0;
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
    sget-boolean v0, Lׅ/b11;->В:Z

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/z01;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    sget-boolean v0, Lׅ/b11;->B:Z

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
    sget-boolean v2, Lׅ/b11;->Х:Z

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
    invoke-static {v2}, Lׅ/h0;->K(Ljava/util/List;)Landroid/media/RouteListingPreference;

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
    const-string v3, "null cannot be cast to non-null type com.maxmpz.async.Executors"

    .line 60
    .line 61
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    check-cast v2, Lׅ/e10;

    .line 65
    .line 66
    iget-object v2, v2, Lׅ/e10;->В:Lׅ/gd;

    .line 67
    .line 68
    new-instance v3, Lׅ/k01;

    .line 69
    .line 70
    invoke-direct {v3, p0}, Lׅ/k01;-><init>(Lׅ/z01;)V

    .line 71
    .line 72
    .line 73
    iput-object v3, p0, Lׅ/z01;->X:Lׅ/k01;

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
    new-instance v3, Lׅ/uq0;

    .line 97
    .line 98
    invoke-direct {v3, p0}, Lׅ/uq0;-><init>(Lׅ/z01;)V

    .line 99
    .line 100
    .line 101
    iput-object v3, p0, Lׅ/z01;->x:Lׅ/uq0;

    .line 102
    .line 103
    invoke-virtual {v0, v2, v3}, Landroid/media/MediaRouter2;->registerTransferCallback(Ljava/util/concurrent/Executor;Landroid/media/MediaRouter2$TransferCallback;)V

    .line 104
    .line 105
    .line 106
    move-object v2, v0

    .line 107
    :cond_2
    iput-object v2, p0, Lׅ/z01;->Х:Landroid/media/MediaRouter2;

    .line 108
    .line 109
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 110
    .line 111
    const/16 v2, 0x17

    .line 112
    .line 113
    iget-object v3, p0, Lׅ/z01;->у:Lׅ/v8;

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
    new-instance v4, Lׅ/c11;

    .line 128
    .line 129
    invoke-direct {v4, p0}, Lׅ/c11;-><init>(Lׅ/z01;)V

    .line 130
    .line 131
    .line 132
    iput-object v4, p0, Lׅ/z01;->К:Lׅ/c11;

    .line 133
    .line 134
    invoke-static {v1, v4, v2}, Lׅ/t8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_3
    new-instance v2, Lׅ/a11;

    .line 139
    .line 140
    invoke-direct {v2, p0}, Lׅ/a11;-><init>(Lׅ/z01;)V

    .line 141
    .line 142
    .line 143
    iput-object v2, p0, Lׅ/z01;->K:Lׅ/a11;

    .line 144
    .line 145
    iget-object v4, p0, Lׅ/z01;->А:Landroid/media/AudioManager;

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
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 155
    .line 156
    :cond_4
    new-instance v0, Lׅ/q6;

    .line 157
    .line 158
    invoke-direct {v0, p0}, Lׅ/q6;-><init>(Lׅ/z01;)V

    .line 159
    .line 160
    .line 161
    iput-object v0, p0, Lׅ/z01;->Н:Lׅ/q6;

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
    invoke-static {v1, v0, v2, v3, v4}, Lׅ/t8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 172
    .line 173
    .line 174
    const/4 v0, 0x1

    .line 175
    iput-boolean v0, p0, Lׅ/z01;->P:Z

    .line 176
    .line 177
    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v0}, Lׅ/z01;->B(Z)V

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
    iput-boolean v0, p0, Lׅ/z01;->P:Z

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/z01;->H:Lׅ/d11;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    iput-object v2, v1, Lׅ/d11;->A:Ljava/lang/String;

    .line 8
    .line 9
    iput-boolean v0, v1, Lׅ/d11;->х:Z

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/z01;->К:Lׅ/c11;

    .line 12
    .line 13
    iget-object v1, p0, Lׅ/z01;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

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
    iput-object v2, p0, Lׅ/z01;->К:Lׅ/c11;

    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, Lׅ/z01;->Н:Lׅ/q6;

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
    iput-object v2, p0, Lׅ/z01;->Н:Lׅ/q6;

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
    iget-object v0, p0, Lׅ/z01;->K:Lׅ/a11;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    :try_start_2
    iget-object v1, p0, Lׅ/z01;->А:Landroid/media/AudioManager;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Landroid/media/AudioManager;->unregisterAudioDeviceCallback(Landroid/media/AudioDeviceCallback;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 53
    .line 54
    .line 55
    :catchall_2
    iput-object v2, p0, Lׅ/z01;->K:Lׅ/a11;

    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, Lׅ/z01;->у:Lׅ/v8;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method
