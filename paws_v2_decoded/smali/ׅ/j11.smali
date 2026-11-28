.class public final Lׅ/j11;
.super Landroid/os/Handler;
.source "_"


# static fields
.field public static final synthetic p:I


# instance fields
.field public final A:Lׅ/О;

.field public final B:Lׅ/gb0;

.field public H:Lׅ/hd0;

.field public K:Lׅ/ri1;

.field public P:Lׅ/bu1;

.field public X:Ljava/lang/String;

.field public volatile x:Ljava/lang/String;

.field public volatile y:Ljava/lang/String;

.field public final А:Lׅ/vz0;

.field public final В:Lcom/maxmpz/audioplayer/player/PlayerService;

.field public К:Z

.field public Н:J

.field public Р:Z

.field public volatile Х:I

.field public р:Lׅ/i11;

.field public у:J

.field public final х:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerService;Landroid/os/Looper;Lׅ/gb0;Lׅ/vz0;Lׅ/О;Lcom/maxmpz/widget/MsgBus;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/j11;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 5
    .line 6
    iput-object p3, p0, Lׅ/j11;->B:Lׅ/gb0;

    .line 7
    .line 8
    iput-object p4, p0, Lׅ/j11;->А:Lׅ/vz0;

    .line 9
    .line 10
    iput-object p5, p0, Lׅ/j11;->A:Lׅ/О;

    .line 11
    .line 12
    iput-object p6, p0, Lׅ/j11;->х:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    const/4 p1, -0x1

    .line 15
    iput p1, p0, Lׅ/j11;->Х:I

    .line 16
    .line 17
    const-wide/16 p1, -0x1

    .line 18
    .line 19
    iput-wide p1, p0, Lׅ/j11;->у:J

    .line 20
    .line 21
    sget-object p3, Lׅ/ri1;->B:Lׅ/ri1;

    .line 22
    .line 23
    iput-object p3, p0, Lׅ/j11;->K:Lׅ/ri1;

    .line 24
    .line 25
    iput-wide p1, p0, Lׅ/j11;->Н:J

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;IZ)I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/j11;->Х:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eqz p3, :cond_1

    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    iget-object p3, p0, Lׅ/j11;->y:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return p1

    .line 20
    :cond_1
    if-eqz p1, :cond_2

    .line 21
    .line 22
    iget-object p3, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    if-nez p2, :cond_2

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :cond_2
    :goto_0
    return p2
.end method

.method public final B()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lׅ/j11;->Р:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Lׅ/j11;->Х()Lׅ/i11;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lׅ/j11;->P:Lׅ/bu1;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    const/4 v3, 0x0

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    new-instance v1, Lׅ/bu1;

    .line 18
    .line 19
    new-instance v4, Landroid/content/ComponentName;

    .line 20
    .line 21
    iget-object v5, p0, Lׅ/j11;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 22
    .line 23
    const-class v6, Lׅ/w0;

    .line 24
    .line 25
    invoke-direct {v4, v5, v6}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    iput v2, v1, Lׅ/bu1;->B:I

    .line 32
    .line 33
    iput-boolean v2, v1, Lׅ/bu1;->В:Z

    .line 34
    .line 35
    iput-object v4, v1, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 36
    .line 37
    const-string v4, "absvol"

    .line 38
    .line 39
    iput-object v4, v1, Lׅ/bu1;->A:Ljava/lang/Object;

    .line 40
    .line 41
    iput-boolean v3, v1, Lׅ/bu1;->В:Z

    .line 42
    .line 43
    iget-object v4, p0, Lׅ/j11;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 44
    .line 45
    :try_start_0
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v5, v4, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget-wide v4, v4, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 58
    .line 59
    const/16 v6, 0x3e8

    .line 60
    .line 61
    int-to-long v6, v6

    .line 62
    div-long/2addr v4, v6
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    long-to-int v5, v4

    .line 64
    goto :goto_0

    .line 65
    :catch_0
    const/4 v5, 0x1

    .line 66
    :goto_0
    iput v5, v1, Lׅ/bu1;->B:I

    .line 67
    .line 68
    iput-object v1, p0, Lׅ/j11;->P:Lׅ/bu1;

    .line 69
    .line 70
    :cond_1
    iput-boolean v2, p0, Lׅ/j11;->Р:Z

    .line 71
    .line 72
    :try_start_1
    sget-object v2, Lׅ/cu1;->В:Landroid/os/IBinder;

    .line 73
    .line 74
    sget-object v2, Lׅ/ju1;->В:Ljava/util/Map;

    .line 75
    .line 76
    iget-object v2, v1, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v2, Landroid/content/ComponentName;

    .line 79
    .line 80
    invoke-virtual {v2}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    sget-object v4, Lׅ/ju1;->В:Ljava/util/Map;

    .line 85
    .line 86
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    check-cast v5, Lׅ/iu1;

    .line 91
    .line 92
    if-nez v5, :cond_2

    .line 93
    .line 94
    new-instance v5, Lׅ/iu1;

    .line 95
    .line 96
    invoke-direct {v5, v1}, Lׅ/iu1;-><init>(Lׅ/bu1;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v4, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    :cond_2
    iget-object v2, v5, Lׅ/iu1;->х:Ljava/util/HashSet;

    .line 103
    .line 104
    invoke-virtual {v2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    .line 106
    .line 107
    :try_start_2
    invoke-static {}, Lׅ/cu1;->К()Lׅ/ce0;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {v1}, Lׅ/bu1;->В(Lׅ/bu1;)Landroid/os/Bundle;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v0, Lׅ/ae0;

    .line 116
    .line 117
    invoke-virtual {v0, v5, v1}, Lׅ/ae0;->О(Lׅ/iu1;Landroid/os/Bundle;)I
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :catch_1
    move-exception v0

    .line 122
    :try_start_3
    new-instance v1, Ljava/lang/RuntimeException;

    .line 123
    .line 124
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    const-string v1, "PSShizukuAbsVol"

    .line 130
    .line 131
    const-string v2, "bind FAIL"

    .line 132
    .line 133
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 134
    .line 135
    .line 136
    iput-boolean v3, p0, Lׅ/j11;->Р:Z

    .line 137
    .line 138
    invoke-virtual {p0}, Lׅ/j11;->X()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_3

    .line 143
    .line 144
    invoke-virtual {p0}, Lׅ/j11;->x()V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_3
    const/4 v0, 0x0

    .line 149
    iput-object v0, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 150
    .line 151
    :goto_1
    return-void
.end method

.method public final K(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/j11;->y:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iput-object p1, p0, Lׅ/j11;->y:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/j11;->х:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    const v1, 0x7f0d081d

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-interface {v0, v1, v2, v2, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final X()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/j11;->X:Ljava/lang/String;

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

.method public final handleMessage(Landroid/os/Message;)V
    .locals 13

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    const/4 v3, 0x2

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x1

    .line 8
    if-eq v0, v5, :cond_3

    .line 9
    .line 10
    if-eq v0, v3, :cond_1

    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    if-eq v0, p1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_b

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lׅ/j11;->X()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_17

    .line 22
    .line 23
    iget-wide v5, p0, Lׅ/j11;->Н:J

    .line 24
    .line 25
    cmp-long p1, v5, v1

    .line 26
    .line 27
    if-ltz p1, :cond_17

    .line 28
    .line 29
    iget-object p1, p0, Lׅ/j11;->H:Lׅ/hd0;

    .line 30
    .line 31
    if-eqz p1, :cond_17

    .line 32
    .line 33
    invoke-virtual {p0, p1, v4}, Lׅ/j11;->В(Lׅ/hd0;Z)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-virtual {p0}, Lׅ/j11;->X()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_17

    .line 42
    .line 43
    iget-object v0, p0, Lׅ/j11;->H:Lׅ/hd0;

    .line 44
    .line 45
    if-eqz v0, :cond_17

    .line 46
    .line 47
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 48
    .line 49
    if-ne p1, v5, :cond_2

    .line 50
    .line 51
    const/4 v4, 0x1

    .line 52
    :cond_2
    invoke-virtual {p0, v0, v4}, Lׅ/j11;->В(Lׅ/hd0;Z)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_3
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 57
    .line 58
    if-ne v0, v5, :cond_4

    .line 59
    .line 60
    const/4 v0, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_4
    const/4 v0, 0x0

    .line 63
    :goto_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p1, Ljava/lang/String;

    .line 66
    .line 67
    const/16 v6, 0x8

    .line 68
    .line 69
    if-eqz v0, :cond_9

    .line 70
    .line 71
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 72
    .line 73
    const/16 v8, 0x21

    .line 74
    .line 75
    if-ge v7, v8, :cond_5

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_5
    :try_start_0
    iget-object v7, p0, Lׅ/j11;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 79
    .line 80
    const-class v8, Landroid/media/AudioManager;

    .line 81
    .line 82
    invoke-virtual {v7, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    check-cast v7, Landroid/media/AudioManager;

    .line 87
    .line 88
    new-instance v8, Landroid/media/AudioAttributes$Builder;

    .line 89
    .line 90
    invoke-direct {v8}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v8, v5}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    invoke-virtual {v8}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    invoke-virtual {v7, v8}, Landroid/media/AudioManager;->getAudioDevicesForAttributes(Landroid/media/AudioAttributes;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    if-eqz v7, :cond_6

    .line 106
    .line 107
    const/4 v8, 0x1

    .line 108
    goto :goto_1

    .line 109
    :cond_6
    const/4 v8, 0x0

    .line 110
    :goto_1
    if-eqz v8, :cond_7

    .line 111
    .line 112
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-eqz v8, :cond_7

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :catchall_0
    move-exception v7

    .line 120
    goto :goto_2

    .line 121
    :cond_7
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    :cond_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    if-eqz v8, :cond_9

    .line 130
    .line 131
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    invoke-static {v8}, Lׅ/kw0;->А(Ljava/lang/Object;)Landroid/media/AudioDeviceInfo;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    invoke-virtual {v8}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 140
    .line 141
    .line 142
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    if-ne v8, v6, :cond_8

    .line 144
    .line 145
    const/4 v7, 0x1

    .line 146
    goto :goto_4

    .line 147
    :goto_2
    const-string v8, "PSShizukuAbsVol"

    .line 148
    .line 149
    const-string v9, "isMediaRouteA2dp FAIL"

    .line 150
    .line 151
    invoke-static {v8, v9, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 152
    .line 153
    .line 154
    :cond_9
    :goto_3
    const/4 v7, 0x0

    .line 155
    :goto_4
    iget-object v8, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 156
    .line 157
    invoke-static {p1, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    const/4 v9, 0x0

    .line 162
    if-nez v8, :cond_a

    .line 163
    .line 164
    iput-object v9, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 165
    .line 166
    :cond_a
    iget-object v8, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 167
    .line 168
    if-nez v8, :cond_b

    .line 169
    .line 170
    if-eqz p1, :cond_b

    .line 171
    .line 172
    iget-object v8, p0, Lׅ/j11;->B:Lׅ/gb0;

    .line 173
    .line 174
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    sget-object v8, Lׅ/z10;->Н:Lׅ/z10;

    .line 178
    .line 179
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    sget-object v8, Lׅ/z10;->a:Lׅ/yx1;

    .line 183
    .line 184
    iget-object v8, v8, Lׅ/zx1;->А:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {p1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v8

    .line 190
    if-eqz v8, :cond_b

    .line 191
    .line 192
    iput-object p1, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 193
    .line 194
    :cond_b
    iget-object v8, p0, Lׅ/j11;->y:Ljava/lang/String;

    .line 195
    .line 196
    invoke-static {p1, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v8

    .line 200
    if-nez v8, :cond_c

    .line 201
    .line 202
    invoke-virtual {p0, v9}, Lׅ/j11;->K(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :cond_c
    if-eqz v7, :cond_d

    .line 206
    .line 207
    goto :goto_5

    .line 208
    :cond_d
    move-object p1, v9

    .line 209
    :goto_5
    iget-object v8, p0, Lׅ/j11;->X:Ljava/lang/String;

    .line 210
    .line 211
    invoke-static {p1, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v8

    .line 215
    if-nez v8, :cond_12

    .line 216
    .line 217
    invoke-virtual {p0}, Lׅ/j11;->А()V

    .line 218
    .line 219
    .line 220
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 221
    .line 222
    .line 223
    move-result-wide v8

    .line 224
    iget-wide v10, p0, Lׅ/j11;->у:J

    .line 225
    .line 226
    cmp-long v12, v10, v1

    .line 227
    .line 228
    if-ltz v12, :cond_e

    .line 229
    .line 230
    sub-long v1, v8, v10

    .line 231
    .line 232
    const-wide/16 v10, 0x7d0

    .line 233
    .line 234
    cmp-long v12, v1, v10

    .line 235
    .line 236
    if-gtz v12, :cond_e

    .line 237
    .line 238
    const/4 v1, 0x1

    .line 239
    goto :goto_6

    .line 240
    :cond_e
    const/4 v1, 0x0

    .line 241
    :goto_6
    if-eqz p1, :cond_10

    .line 242
    .line 243
    iget-object v2, p0, Lׅ/j11;->X:Ljava/lang/String;

    .line 244
    .line 245
    if-nez v2, :cond_f

    .line 246
    .line 247
    if-eqz v1, :cond_10

    .line 248
    .line 249
    :cond_f
    const/4 v1, 0x1

    .line 250
    goto :goto_7

    .line 251
    :cond_10
    const/4 v1, 0x0

    .line 252
    :goto_7
    iput-boolean v1, p0, Lׅ/j11;->К:Z

    .line 253
    .line 254
    iget-object v1, p0, Lׅ/j11;->X:Ljava/lang/String;

    .line 255
    .line 256
    if-eqz v1, :cond_11

    .line 257
    .line 258
    iput-wide v8, p0, Lׅ/j11;->у:J

    .line 259
    .line 260
    :cond_11
    iput-object p1, p0, Lׅ/j11;->X:Ljava/lang/String;

    .line 261
    .line 262
    sget-object p1, Lׅ/ri1;->B:Lׅ/ri1;

    .line 263
    .line 264
    iput-object p1, p0, Lׅ/j11;->K:Lׅ/ri1;

    .line 265
    .line 266
    :cond_12
    if-nez v7, :cond_14

    .line 267
    .line 268
    invoke-virtual {p0, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 269
    .line 270
    .line 271
    iget-object p1, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 272
    .line 273
    if-eqz p1, :cond_13

    .line 274
    .line 275
    invoke-virtual {p0}, Lׅ/j11;->у()V

    .line 276
    .line 277
    .line 278
    goto :goto_8

    .line 279
    :cond_13
    invoke-virtual {p0}, Lׅ/j11;->Н()V

    .line 280
    .line 281
    .line 282
    :goto_8
    const/4 p1, -0x1

    .line 283
    invoke-virtual {p0, p1, v0}, Lׅ/j11;->К(IZ)V

    .line 284
    .line 285
    .line 286
    goto :goto_b

    .line 287
    :cond_14
    iget p1, p0, Lׅ/j11;->Х:I

    .line 288
    .line 289
    if-nez p1, :cond_15

    .line 290
    .line 291
    iget-object p1, p0, Lׅ/j11;->А:Lׅ/vz0;

    .line 292
    .line 293
    iget v0, p0, Lׅ/j11;->Х:I

    .line 294
    .line 295
    invoke-virtual {p1, v0, v5}, Lׅ/vz0;->В(IZ)V

    .line 296
    .line 297
    .line 298
    :cond_15
    invoke-virtual {p0}, Lׅ/j11;->х()V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p0, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 302
    .line 303
    .line 304
    sget-object p1, Lׅ/mr;->o:[J

    .line 305
    .line 306
    const/4 v0, 0x0

    .line 307
    :goto_9
    if-ge v0, v6, :cond_17

    .line 308
    .line 309
    aget-wide v1, p1, v0

    .line 310
    .line 311
    const-wide/16 v7, 0x1388

    .line 312
    .line 313
    cmp-long v9, v1, v7

    .line 314
    .line 315
    if-ltz v9, :cond_16

    .line 316
    .line 317
    const/4 v7, 0x1

    .line 318
    goto :goto_a

    .line 319
    :cond_16
    const/4 v7, 0x0

    .line 320
    :goto_a
    invoke-virtual {p0, v3, v7, v4}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 321
    .line 322
    .line 323
    move-result-object v7

    .line 324
    invoke-virtual {p0, v7, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 325
    .line 326
    .line 327
    add-int/lit8 v0, v0, 0x1

    .line 328
    .line 329
    goto :goto_9

    .line 330
    :cond_17
    :goto_b
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/j11;->Н()V

    .line 6
    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1}, Lׅ/j11;->К(IZ)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final y(Z)V
    .locals 12

    .line 1
    sget-object v0, Lׅ/ri1;->A:Lׅ/ri1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/j11;->X:Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v2, p0, Lׅ/j11;->K:Lׅ/ri1;

    .line 9
    .line 10
    sget-object v3, Lׅ/ri1;->B:Lׅ/ri1;

    .line 11
    .line 12
    if-ne v2, v3, :cond_2

    .line 13
    .line 14
    iget-boolean v2, p0, Lׅ/j11;->К:Z

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    :cond_1
    iput-object v0, p0, Lׅ/j11;->K:Lׅ/ri1;

    .line 21
    .line 22
    :cond_2
    iget-object p1, p0, Lׅ/j11;->y:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0, v1}, Lׅ/j11;->K(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lׅ/j11;->K:Lׅ/ri1;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x1

    .line 35
    if-ne v2, v0, :cond_6

    .line 36
    .line 37
    iget-object v0, p0, Lׅ/j11;->A:Lׅ/О;

    .line 38
    .line 39
    invoke-virtual {v0}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lׅ/ju;

    .line 44
    .line 45
    iget-object v2, v0, Lׅ/ju;->О:Lׅ/m31;

    .line 46
    .line 47
    iget-object v2, v2, Lׅ/m31;->Н:Lׅ/pz0;

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-lez v5, :cond_3

    .line 54
    .line 55
    invoke-static {v2}, Lׅ/mr;->G(Lׅ/pz0;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-static {v5, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    iget-object v1, p0, Lׅ/j11;->B:Lׅ/gb0;

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    invoke-static {v2}, Lׅ/gb0;->X(Lׅ/pz0;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    const/4 v1, 0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    const/4 v1, 0x0

    .line 79
    :goto_0
    if-eqz v1, :cond_4

    .line 80
    .line 81
    new-instance v5, Lׅ/lh0;

    .line 82
    .line 83
    const-string v11, "setMusicVolumeIndexViaService(I)Z"

    .line 84
    .line 85
    const/4 v7, 0x1

    .line 86
    const/4 v6, 0x1

    .line 87
    const-class v8, Lׅ/j11;

    .line 88
    .line 89
    const-string v10, "setMusicVolumeIndexViaService"

    .line 90
    .line 91
    move-object v9, p0

    .line 92
    invoke-direct/range {v5 .. v11}, Lׅ/lh0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object v2, v0, Lׅ/ju;->C:Lׅ/h11;

    .line 96
    .line 97
    iget-object v6, v0, Lׅ/ju;->d:Lׅ/gu;

    .line 98
    .line 99
    invoke-virtual {v2, v6}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 100
    .line 101
    .line 102
    iget-object v7, v0, Lׅ/ju;->О:Lׅ/m31;

    .line 103
    .line 104
    iget-object v7, v7, Lׅ/m31;->Н:Lׅ/pz0;

    .line 105
    .line 106
    invoke-virtual {v0, v3, v5}, Lׅ/ju;->H(ZLׅ/lh0;)Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-eqz v8, :cond_5

    .line 111
    .line 112
    iput-object v7, v0, Lׅ/ju;->a:Lׅ/pz0;

    .line 113
    .line 114
    iput-object v5, v0, Lׅ/ju;->b:Lׅ/lh0;

    .line 115
    .line 116
    const-wide/16 v7, 0x3e8

    .line 117
    .line 118
    invoke-virtual {v2, v6, v7, v8}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    move-object v9, p0

    .line 123
    :cond_5
    :goto_1
    if-eqz v1, :cond_7

    .line 124
    .line 125
    sget-object v0, Lׅ/ri1;->X:Lׅ/ri1;

    .line 126
    .line 127
    iput-object v0, v9, Lׅ/j11;->K:Lׅ/ri1;

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_6
    move-object v9, p0

    .line 131
    :cond_7
    :goto_2
    if-nez p1, :cond_8

    .line 132
    .line 133
    iget p1, v9, Lׅ/j11;->Х:I

    .line 134
    .line 135
    if-nez p1, :cond_8

    .line 136
    .line 137
    iget-object p1, v9, Lׅ/j11;->А:Lׅ/vz0;

    .line 138
    .line 139
    iget v0, v9, Lׅ/j11;->Х:I

    .line 140
    .line 141
    invoke-virtual {p1, v0, v4}, Lׅ/vz0;->В(IZ)V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_8
    invoke-virtual {p0, v3, v4}, Lׅ/j11;->К(IZ)V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public final А()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lׅ/j11;->Н:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-gez v4, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const-wide/16 v0, -0x1

    .line 11
    .line 12
    iput-wide v0, p0, Lׅ/j11;->Н:J

    .line 13
    .line 14
    const/4 v0, 0x3

    .line 15
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final В(Lׅ/hd0;Z)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-interface {p1}, Lׅ/hd0;->E()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    if-ltz v1, :cond_3

    .line 9
    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    iget-wide v4, p0, Lׅ/j11;->Н:J

    .line 13
    .line 14
    cmp-long v6, v4, v2

    .line 15
    .line 16
    if-gez v6, :cond_3

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/j11;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {p1, v0, v1}, Lׅ/hd0;->i(ILjava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-gez v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lׅ/j11;->x()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    move-exception p1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v1, p0, Lׅ/j11;->X:Ljava/lang/String;

    .line 37
    .line 38
    iput-object v1, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v4, p0, Lׅ/j11;->B:Lׅ/gb0;

    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-object v4, Lׅ/z10;->Н:Lׅ/z10;

    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    sget-object v5, Lׅ/z10;->a:Lׅ/yx1;

    .line 51
    .line 52
    iget-object v6, v5, Lׅ/zx1;->А:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-nez v6, :cond_1

    .line 59
    .line 60
    iget-object v6, p0, Lׅ/j11;->B:Lׅ/gb0;

    .line 61
    .line 62
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v0}, Lׅ/m30;->c(Z)V

    .line 72
    .line 73
    .line 74
    :cond_1
    iget-object v1, p0, Lׅ/j11;->K:Lׅ/ri1;

    .line 75
    .line 76
    sget-object v4, Lׅ/ri1;->B:Lׅ/ri1;

    .line 77
    .line 78
    if-ne v1, v4, :cond_2

    .line 79
    .line 80
    sget-object v1, Lׅ/ri1;->A:Lׅ/ri1;

    .line 81
    .line 82
    iput-object v1, p0, Lׅ/j11;->K:Lׅ/ri1;

    .line 83
    .line 84
    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 85
    .line 86
    .line 87
    move-result-wide v4

    .line 88
    const-wide/16 v6, 0x3e8

    .line 89
    .line 90
    add-long/2addr v4, v6

    .line 91
    iput-wide v4, p0, Lׅ/j11;->Н:J

    .line 92
    .line 93
    invoke-interface {p1}, Lׅ/hd0;->E()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    :cond_3
    if-nez v1, :cond_4

    .line 98
    .line 99
    invoke-virtual {p0}, Lׅ/j11;->А()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, p2}, Lׅ/j11;->y(Z)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_4
    if-gez v1, :cond_5

    .line 107
    .line 108
    invoke-virtual {p0}, Lׅ/j11;->x()V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_5
    iget-wide p1, p0, Lׅ/j11;->Н:J

    .line 113
    .line 114
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 115
    .line 116
    .line 117
    move-result-wide v4

    .line 118
    sub-long/2addr p1, v4

    .line 119
    cmp-long v1, p1, v2

    .line 120
    .line 121
    if-gtz v1, :cond_6

    .line 122
    .line 123
    invoke-virtual {p0}, Lׅ/j11;->x()V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_6
    const/4 v1, 0x3

    .line 128
    invoke-virtual {p0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 129
    .line 130
    .line 131
    const-wide/16 v2, 0x32

    .line 132
    .line 133
    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 134
    .line 135
    .line 136
    move-result-wide p1

    .line 137
    invoke-virtual {p0, v1, p1, p2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :goto_0
    const-string p2, "PSShizukuAbsVol"

    .line 142
    .line 143
    const-string v1, "apply FAIL"

    .line 144
    .line 145
    invoke-static {p2, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Lׅ/j11;->А()V

    .line 149
    .line 150
    .line 151
    const/4 p1, 0x0

    .line 152
    iput-object p1, p0, Lׅ/j11;->H:Lׅ/hd0;

    .line 153
    .line 154
    iput-boolean v0, p0, Lׅ/j11;->Р:Z

    .line 155
    .line 156
    return-void
.end method

.method public final К(IZ)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lׅ/j11;->K(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, Lׅ/j11;->Х:I

    .line 9
    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    iput p1, p0, Lׅ/j11;->Х:I

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/j11;->А:Lׅ/vz0;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lׅ/vz0;->В(IZ)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final Н()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/j11;->P:Lׅ/bu1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/j11;->р:Lׅ/i11;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/j11;->H:Lׅ/hd0;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    iget-boolean v1, p0, Lׅ/j11;->Р:Z

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    :cond_0
    const-string v1, "PSShizukuAbsVol"

    .line 19
    .line 20
    :try_start_0
    invoke-static {v0, v2}, Lׅ/cu1;->Н(Lׅ/bu1;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v3

    .line 25
    const-string v4, "unbindShizukuUserService FAIL"

    .line 26
    .line 27
    invoke-static {v1, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 28
    .line 29
    .line 30
    :goto_0
    const/4 v3, 0x1

    .line 31
    :try_start_1
    invoke-static {v0, v3}, Lׅ/cu1;->Н(Lׅ/bu1;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :catchall_1
    move-exception v0

    .line 36
    const-string v3, "unbindShizukuUserService remove FAIL"

    .line 37
    .line 38
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_1
    invoke-virtual {p0}, Lׅ/j11;->А()V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    iput-object v0, p0, Lׅ/j11;->H:Lׅ/hd0;

    .line 46
    .line 47
    iput-boolean v2, p0, Lׅ/j11;->Р:Z

    .line 48
    .line 49
    return-void
.end method

.method public final Х()Lׅ/i11;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/j11;->р:Lׅ/i11;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lׅ/i11;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lׅ/i11;-><init>(Lׅ/j11;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/j11;->р:Lׅ/i11;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v0, v1, p0}, Lׅ/cu1;->В(Lׅ/au1;ZLandroid/os/Handler;)V

    .line 15
    .line 16
    .line 17
    sget-object v1, Lׅ/cu1;->К:Ljava/util/ArrayList;

    .line 18
    .line 19
    monitor-enter v1

    .line 20
    :try_start_0
    sget-object v2, Lׅ/cu1;->K:Ljava/util/ArrayList;

    .line 21
    .line 22
    new-instance v3, Lׅ/zt1;

    .line 23
    .line 24
    invoke-direct {v3, v0, p0}, Lׅ/zt1;-><init>(Ljava/lang/Object;Landroid/os/Handler;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    monitor-exit v1

    .line 31
    return-object v0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    throw v0
.end method

.method public final у()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/j11;->H:Lׅ/hd0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    invoke-static {}, Lׅ/mr;->I()Lׅ/fu1;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/j11;->B()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iput-object v1, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    :try_start_0
    iget-object v2, p0, Lׅ/j11;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x3

    .line 26
    invoke-interface {v0, v3, v2}, Lׅ/hd0;->i(ILjava/lang/String;)I

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 30
    .line 31
    sget-object v0, Lׅ/ri1;->B:Lׅ/ri1;

    .line 32
    .line 33
    iput-object v0, p0, Lׅ/j11;->K:Lׅ/ri1;

    .line 34
    .line 35
    iget-object v0, p0, Lׅ/j11;->B:Lׅ/gb0;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    sget-object v0, Lׅ/z10;->Н:Lׅ/z10;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-object v2, Lׅ/z10;->a:Lׅ/yx1;

    .line 46
    .line 47
    iget-object v3, v2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 48
    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    iget-object v3, p0, Lׅ/j11;->B:Lׅ/gb0;

    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    invoke-virtual {v0, v2}, Lׅ/m30;->c(Z)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catch_0
    move-exception v0

    .line 68
    const-string v2, "PSShizukuAbsVol"

    .line 69
    .line 70
    const-string v3, "restoreAbsoluteAndUnbind FAIL"

    .line 71
    .line 72
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 73
    .line 74
    .line 75
    iput-object v1, p0, Lׅ/j11;->x:Ljava/lang/String;

    .line 76
    .line 77
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lׅ/j11;->Н()V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final х()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/j11;->Х()Lׅ/i11;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lׅ/mr;->I()Lׅ/fu1;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    sget-object v1, Lׅ/fu1;->B:Lׅ/fu1;

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/j11;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 15
    .line 16
    invoke-static {v1}, Lׅ/mr;->n(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    const-string v2, "PSShizukuAbsVol"

    .line 23
    .line 24
    const-string v3, "ensureAndApply option on, but our provider was disabled =>enableShizukuProvider, binder from the next process start"

    .line 25
    .line 26
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    invoke-static {v1}, Lׅ/mr;->C(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lׅ/j11;->x()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-object v0, p0, Lׅ/j11;->H:Lׅ/hd0;

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {p0, v0, v1}, Lׅ/j11;->В(Lׅ/hd0;Z)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    invoke-virtual {p0}, Lׅ/j11;->B()V

    .line 49
    .line 50
    .line 51
    return-void
.end method
