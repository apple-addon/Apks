.class public final Lׅ/i01;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static A(Landroid/content/Context;IZIJ)V
    .locals 7

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v2, p3

    .line 9
    :goto_0
    invoke-static {}, Lׅ/i01;->x()V

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const-string v6, "PSMediaButtonReceiver"

    .line 14
    .line 15
    move-object v0, p0

    .line 16
    move v1, p1

    .line 17
    move-wide v3, p4

    .line 18
    invoke-static/range {v0 .. v6}, Lׅ/i01;->X(Landroid/content/Context;IIJLandroid/os/Bundle;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide p0

    .line 25
    sput-wide p0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->X:J

    .line 26
    .line 27
    return-void
.end method

.method public static B(Landroid/content/Context;I)V
    .locals 12

    .line 1
    sget-object v0, Lׅ/p20;->A0:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    const/4 v1, 0x5

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Thread;

    .line 9
    .line 10
    new-instance v2, Lׅ/s0;

    .line 11
    .line 12
    invoke-direct {v2, p1, v1, p0}, Lׅ/s0;-><init>(IILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 19
    .line 20
    .line 21
    :cond_0
    sget-object v0, Lׅ/p20;->B0:Lׅ/mt1;

    .line 22
    .line 23
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 24
    .line 25
    if-eqz v0, :cond_4

    .line 26
    .line 27
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string v0, "vibrator"

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string v0, "null cannot be cast to non-null type android.os.Vibrator"

    .line 38
    .line 39
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    check-cast p0, Landroid/os/Vibrator;

    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    const-wide/16 v2, 0x0

    .line 46
    .line 47
    const/4 v4, 0x2

    .line 48
    const/4 v5, 0x1

    .line 49
    const/4 v6, -0x1

    .line 50
    const/16 v7, 0x64

    .line 51
    .line 52
    if-eq p1, v5, :cond_3

    .line 53
    .line 54
    const/4 v8, 0x4

    .line 55
    const/4 v9, 0x3

    .line 56
    if-eq p1, v4, :cond_2

    .line 57
    .line 58
    if-eq p1, v9, :cond_1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    int-to-long v10, v7

    .line 62
    const/4 p1, 0x6

    .line 63
    new-array p1, p1, [J

    .line 64
    .line 65
    aput-wide v2, p1, v0

    .line 66
    .line 67
    aput-wide v10, p1, v5

    .line 68
    .line 69
    aput-wide v10, p1, v4

    .line 70
    .line 71
    aput-wide v10, p1, v9

    .line 72
    .line 73
    aput-wide v10, p1, v8

    .line 74
    .line 75
    aput-wide v10, p1, v1

    .line 76
    .line 77
    invoke-virtual {p0, p1, v6}, Landroid/os/Vibrator;->vibrate([JI)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    int-to-long v10, v7

    .line 82
    new-array p1, v8, [J

    .line 83
    .line 84
    aput-wide v2, p1, v0

    .line 85
    .line 86
    aput-wide v10, p1, v5

    .line 87
    .line 88
    aput-wide v10, p1, v4

    .line 89
    .line 90
    aput-wide v10, p1, v9

    .line 91
    .line 92
    invoke-virtual {p0, p1, v6}, Landroid/os/Vibrator;->vibrate([JI)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    int-to-long v7, v7

    .line 97
    new-array p1, v4, [J

    .line 98
    .line 99
    aput-wide v2, p1, v0

    .line 100
    .line 101
    aput-wide v7, p1, v5

    .line 102
    .line 103
    invoke-virtual {p0, p1, v6}, Landroid/os/Vibrator;->vibrate([JI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :catchall_0
    move-exception p0

    .line 108
    const-string p1, "PSMediaButtonReceiver"

    .line 109
    .line 110
    const-string v0, ""

    .line 111
    .line 112
    invoke-static {p1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 113
    .line 114
    .line 115
    :cond_4
    :goto_0
    return-void
.end method

.method public static X(Landroid/content/Context;IIJLandroid/os/Bundle;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "PSMediaButtonReceiver"

    .line 4
    .line 5
    new-instance v2, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v3, "com.maxmpz.audioplayer.API_COMMAND"

    .line 8
    .line 9
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "cmd"

    .line 13
    .line 14
    invoke-virtual {v2, v3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const-string v3, "src"

    .line 19
    .line 20
    invoke-virtual {v2, v3, p6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    move-result-object p6

    .line 24
    if-eqz p5, :cond_0

    .line 25
    .line 26
    invoke-virtual {p6, p5}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    :cond_0
    const-wide/16 v2, 0x0

    .line 30
    .line 31
    cmp-long p5, p3, v2

    .line 32
    .line 33
    if-nez p5, :cond_1

    .line 34
    .line 35
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 36
    .line 37
    .line 38
    move-result-wide p3

    .line 39
    :cond_1
    const-string p5, "ts"

    .line 40
    .line 41
    invoke-virtual {p6, p5, p3, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    const/4 p3, 0x1

    .line 45
    if-eqz p2, :cond_2

    .line 46
    .line 47
    const/4 p2, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p2, 0x0

    .line 50
    :goto_0
    const-string p4, "beep"

    .line 51
    .line 52
    invoke-virtual {p6, p4, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 53
    .line 54
    .line 55
    const/4 p2, 0x3

    .line 56
    if-eq p1, p3, :cond_3

    .line 57
    .line 58
    const/4 p4, 0x2

    .line 59
    if-eq p1, p4, :cond_3

    .line 60
    .line 61
    if-eq p1, p2, :cond_3

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 65
    .line 66
    .line 67
    move-result-wide p4

    .line 68
    sput-wide p4, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->Х:J

    .line 69
    .line 70
    :goto_1
    if-ne p1, p2, :cond_4

    .line 71
    .line 72
    const-string p1, "ips"

    .line 73
    .line 74
    invoke-virtual {p6, p1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    :cond_4
    :try_start_0
    invoke-static {p0}, Lׅ/s21;->b(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p6, p1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 82
    .line 83
    .line 84
    :try_start_1
    invoke-virtual {p0, p6}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    :try_start_2
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 90
    .line 91
    const/16 p3, 0x1a

    .line 92
    .line 93
    if-lt p2, p3, :cond_5

    .line 94
    .line 95
    sget-object p1, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->X:Landroid/content/ComponentName;

    .line 96
    .line 97
    invoke-static {p0}, Lׅ/za0;->X(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p6, p1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, p6}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 105
    .line 106
    .line 107
    goto :goto_3

    .line 108
    :catchall_1
    move-exception p0

    .line 109
    goto :goto_2

    .line 110
    :cond_5
    invoke-static {v1, v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 111
    .line 112
    .line 113
    goto :goto_3

    .line 114
    :goto_2
    invoke-static {v1, v0, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 115
    .line 116
    .line 117
    :goto_3
    return-void
.end method

.method public static x()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->B:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    sput v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->A:I

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    sput-wide v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->А:J

    .line 10
    .line 11
    sput v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->х:I

    .line 12
    .line 13
    return-void
.end method

.method public static y(Landroid/content/Context;)V
    .locals 8

    .line 1
    sget-boolean v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const-string v7, "PSMediaButtonReceiver"

    .line 7
    .line 8
    const/16 v2, 0xb

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const-wide/16 v4, 0x0

    .line 12
    .line 13
    move-object v1, p0

    .line 14
    invoke-static/range {v1 .. v7}, Lׅ/i01;->X(Landroid/content/Context;IIJLandroid/os/Bundle;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    sput-boolean p0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->x:Z

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public static В(Landroid/content/Context;I)V
    .locals 17

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    :try_start_0
    sget-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->y:Ljava/lang/ref/SoftReference;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/ref/SoftReference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroid/media/AudioTrack;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    const/4 v2, 0x1

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x2

    .line 18
    const/4 v5, 0x3

    .line 19
    if-nez v1, :cond_5

    .line 20
    .line 21
    invoke-static/range {p0 .. p0}, Lcom/maxmpz/utils/AUtils;->s(Landroid/content/Context;)[B

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_1
    array-length v6, v1

    .line 30
    const/4 v7, 0x4

    .line 31
    div-int/2addr v6, v7

    .line 32
    mul-int/lit8 v6, v6, 0x4

    .line 33
    .line 34
    invoke-static {v5}, Landroid/media/AudioTrack;->getNativeOutputSampleRate(I)I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    const v9, 0xbb80

    .line 39
    .line 40
    .line 41
    if-le v8, v9, :cond_2

    .line 42
    .line 43
    const v12, 0xbb80

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move v12, v8

    .line 48
    :goto_1
    int-to-double v8, v6

    .line 49
    const/16 v10, 0xc

    .line 50
    .line 51
    invoke-static {v12, v10, v4}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 52
    .line 53
    .line 54
    move-result v11

    .line 55
    int-to-double v13, v11

    .line 56
    invoke-static {v8, v9, v13, v14}, Ljava/lang/Math;->max(DD)D

    .line 57
    .line 58
    .line 59
    move-result-wide v8

    .line 60
    double-to-int v15, v8

    .line 61
    div-int/lit8 v8, v15, 0x4

    .line 62
    .line 63
    div-int/2addr v6, v7

    .line 64
    add-int/lit16 v6, v6, 0x800

    .line 65
    .line 66
    int-to-double v13, v6

    .line 67
    int-to-double v8, v8

    .line 68
    invoke-static {v13, v14, v8, v9}, Ljava/lang/Math;->min(DD)D

    .line 69
    .line 70
    .line 71
    move-result-wide v8

    .line 72
    double-to-int v6, v8

    .line 73
    sput v6, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->у:I

    .line 74
    .line 75
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 76
    .line 77
    const/16 v8, 0x17

    .line 78
    .line 79
    if-lt v6, v8, :cond_4

    .line 80
    .line 81
    new-instance v8, Landroid/media/AudioTrack$Builder;

    .line 82
    .line 83
    new-instance v8, Landroid/media/AudioTrack$Builder;

    .line 84
    .line 85
    invoke-direct {v8}, Landroid/media/AudioTrack$Builder;-><init>()V

    .line 86
    .line 87
    .line 88
    new-instance v9, Landroid/media/AudioFormat$Builder;

    .line 89
    .line 90
    invoke-direct {v9}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v9, v4}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 94
    .line 95
    .line 96
    move-result-object v9

    .line 97
    invoke-virtual {v9, v12}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    invoke-virtual {v9, v10}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-virtual {v9}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    invoke-virtual {v8, v9}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    new-instance v9, Landroid/media/AudioAttributes$Builder;

    .line 114
    .line 115
    invoke-direct {v9}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v9, v7}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    const/16 v9, 0xd

    .line 123
    .line 124
    invoke-virtual {v7, v9}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    invoke-virtual {v7}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    invoke-virtual {v8, v7}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    invoke-virtual {v7, v15}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    invoke-virtual {v7, v3}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    const/16 v8, 0x1a

    .line 145
    .line 146
    if-lt v6, v8, :cond_3

    .line 147
    .line 148
    invoke-virtual {v7, v2}, Landroid/media/AudioTrack$Builder;->setPerformanceMode(I)Landroid/media/AudioTrack$Builder;

    .line 149
    .line 150
    .line 151
    :cond_3
    invoke-virtual {v7}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    goto :goto_2

    .line 156
    :cond_4
    new-instance v10, Landroid/media/AudioTrack;

    .line 157
    .line 158
    const/4 v14, 0x2

    .line 159
    const/16 v16, 0x0

    .line 160
    .line 161
    const/4 v11, 0x3

    .line 162
    const/16 v13, 0xc

    .line 163
    .line 164
    invoke-direct/range {v10 .. v16}, Landroid/media/AudioTrack;-><init>(IIIIII)V

    .line 165
    .line 166
    .line 167
    move-object v6, v10

    .line 168
    :goto_2
    array-length v7, v1

    .line 169
    invoke-virtual {v6, v1, v3, v7}, Landroid/media/AudioTrack;->write([BII)I

    .line 170
    .line 171
    .line 172
    new-instance v1, Ljava/lang/ref/SoftReference;

    .line 173
    .line 174
    invoke-direct {v1, v6}, Ljava/lang/ref/SoftReference;-><init>(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    sput-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->y:Ljava/lang/ref/SoftReference;

    .line 178
    .line 179
    move-object v1, v6

    .line 180
    goto :goto_3

    .line 181
    :cond_5
    invoke-virtual {v1}, Landroid/media/AudioTrack;->stop()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1}, Landroid/media/AudioTrack;->reloadStaticData()I

    .line 185
    .line 186
    .line 187
    :goto_3
    const-string v6, "audio"

    .line 188
    .line 189
    move-object/from16 v7, p0

    .line 190
    .line 191
    invoke-virtual {v7, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    const-string v7, "null cannot be cast to non-null type android.media.AudioManager"

    .line 196
    .line 197
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    check-cast v6, Landroid/media/AudioManager;

    .line 201
    .line 202
    invoke-virtual {v6, v5}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 203
    .line 204
    .line 205
    move-result v7

    .line 206
    invoke-virtual {v6, v5}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 207
    .line 208
    .line 209
    move-result v6

    .line 210
    int-to-float v6, v6

    .line 211
    int-to-float v7, v7

    .line 212
    div-float/2addr v6, v7

    .line 213
    const v7, 0x3f866666    # 1.05f

    .line 214
    .line 215
    .line 216
    sub-float/2addr v7, v6

    .line 217
    float-to-double v6, v7

    .line 218
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 219
    .line 220
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->min(DD)D

    .line 221
    .line 222
    .line 223
    move-result-wide v6

    .line 224
    double-to-float v6, v6

    .line 225
    invoke-virtual {v1, v6}, Landroid/media/AudioTrack;->setVolume(F)I

    .line 226
    .line 227
    .line 228
    if-eq v0, v2, :cond_7

    .line 229
    .line 230
    if-eq v0, v4, :cond_6

    .line 231
    .line 232
    if-eq v0, v5, :cond_8

    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_6
    const/4 v4, 0x1

    .line 236
    goto :goto_4

    .line 237
    :cond_7
    const/4 v4, 0x0

    .line 238
    :cond_8
    :goto_4
    sget v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->у:I

    .line 239
    .line 240
    invoke-virtual {v1, v3, v0, v4}, Landroid/media/AudioTrack;->setLoopPoints(III)I

    .line 241
    .line 242
    .line 243
    invoke-virtual {v1}, Landroid/media/AudioTrack;->play()V

    .line 244
    .line 245
    .line 246
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 247
    .line 248
    const/16 v3, 0x18

    .line 249
    .line 250
    if-lt v0, v3, :cond_9

    .line 251
    .line 252
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getBufferCapacityInFrames()I

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    add-int/2addr v4, v2

    .line 257
    mul-int v4, v4, v0

    .line 258
    .line 259
    int-to-float v0, v4

    .line 260
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getSampleRate()I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    int-to-float v2, v2

    .line 265
    div-float/2addr v0, v2

    .line 266
    const/high16 v2, 0x447a0000    # 1000.0f

    .line 267
    .line 268
    mul-float v0, v0, v2

    .line 269
    .line 270
    float-to-long v2, v0

    .line 271
    invoke-static {v2, v3}, Landroid/os/SystemClock;->sleep(J)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v1}, Landroid/media/AudioTrack;->stop()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 275
    .line 276
    .line 277
    :cond_9
    :goto_5
    return-void

    .line 278
    :catch_0
    move-exception v0

    .line 279
    const-string v1, "PSMediaButtonReceiver"

    .line 280
    .line 281
    const-string v2, ""

    .line 282
    .line 283
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 284
    .line 285
    .line 286
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 287
    .line 288
    .line 289
    return-void
.end method

.method public static Х(IZZ)I
    .locals 0

    .line 1
    and-int/lit8 p0, p0, 0x7

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    or-int/lit16 p0, p0, 0x100

    .line 6
    .line 7
    :cond_0
    if-eqz p2, :cond_1

    .line 8
    .line 9
    or-int/lit16 p0, p0, 0x200

    .line 10
    .line 11
    :cond_1
    return p0
.end method

.method public static х(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    sget-boolean v2, Lcom/maxmpz/app/base/BaseApplication;->s:Z

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    const-string v0, "PSMediaButtonReceiver"

    .line 10
    .line 11
    const-string v1, "onReceiveStatic before prefs inited"

    .line 12
    .line 13
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const-string v2, "audio"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "null cannot be cast to non-null type android.media.AudioManager"

    .line 24
    .line 25
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast v2, Landroid/media/AudioManager;

    .line 29
    .line 30
    invoke-virtual {v2}, Landroid/media/AudioManager;->getMode()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    sget v4, Lׅ/a01;->В:I

    .line 35
    .line 36
    packed-switch v3, :pswitch_data_0

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const-string v6, "android.intent.action.MEDIA_BUTTON"

    .line 44
    .line 45
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-nez v6, :cond_1

    .line 50
    .line 51
    const-string v0, "PSMediaButtonReceiver"

    .line 52
    .line 53
    const-string v1, "onReceiveStatic !ACTION_MEDIA_BUTTON"

    .line 54
    .line 55
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 59
    .line 60
    .line 61
    move-result-wide v0

    .line 62
    sput-wide v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->X:J

    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    const-string v6, "android.intent.extra.KEY_EVENT"

    .line 66
    .line 67
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 68
    .line 69
    const/16 v10, 0x21

    .line 70
    .line 71
    if-lt v7, v10, :cond_2

    .line 72
    .line 73
    const-class v10, Landroid/view/KeyEvent;

    .line 74
    .line 75
    invoke-virtual {v0, v6, v10}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    check-cast v6, Landroid/view/KeyEvent;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    invoke-virtual {v0, v6}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    check-cast v6, Landroid/view/KeyEvent;

    .line 87
    .line 88
    :goto_0
    if-nez v6, :cond_3

    .line 89
    .line 90
    invoke-static {v1}, Lׅ/i01;->y(Landroid/content/Context;)V

    .line 91
    .line 92
    .line 93
    invoke-static {}, Lׅ/i01;->x()V

    .line 94
    .line 95
    .line 96
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 97
    .line 98
    .line 99
    move-result-wide v0

    .line 100
    sput-wide v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->X:J

    .line 101
    .line 102
    return-void

    .line 103
    :cond_3
    invoke-virtual {v6}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    invoke-virtual {v6}, Landroid/view/KeyEvent;->getAction()I

    .line 108
    .line 109
    .line 110
    move-result v11

    .line 111
    invoke-virtual {v6}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 112
    .line 113
    .line 114
    move-result v12

    .line 115
    invoke-virtual {v6}, Landroid/view/KeyEvent;->getEventTime()J

    .line 116
    .line 117
    .line 118
    move-result-wide v13

    .line 119
    invoke-virtual {v6}, Landroid/view/InputEvent;->getDevice()Landroid/view/InputDevice;

    .line 120
    .line 121
    .line 122
    move-result-object v15

    .line 123
    invoke-virtual {v6}, Landroid/view/KeyEvent;->getSource()I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    invoke-virtual {v6}, Landroid/view/KeyEvent;->getFlags()I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    const/16 v8, 0x500

    .line 132
    .line 133
    move-object/from16 v16, v2

    .line 134
    .line 135
    if-ne v5, v8, :cond_4

    .line 136
    .line 137
    const/4 v8, 0x1

    .line 138
    goto :goto_1

    .line 139
    :cond_4
    const/4 v8, 0x0

    .line 140
    :goto_1
    const-string v2, "android.intent.extra.PACKAGE_NAME"

    .line 141
    .line 142
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    new-instance v9, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-static {v10}, Landroid/view/KeyEvent;->keyCodeToString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const/16 v0, 0x20

    .line 159
    .line 160
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    sget-object v0, Lׅ/p20;->A0:Lׅ/mt1;

    .line 164
    .line 165
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 166
    .line 167
    if-nez v0, :cond_6

    .line 168
    .line 169
    sget-object v0, Lׅ/p20;->B0:Lׅ/mt1;

    .line 170
    .line 171
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 172
    .line 173
    if-eqz v0, :cond_5

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_5
    const/16 v20, 0x0

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_6
    :goto_2
    const/16 v20, 0x1

    .line 180
    .line 181
    :goto_3
    sget-object v0, Lׅ/p20;->C0:Lׅ/pt1;

    .line 182
    .line 183
    iget v0, v0, Lׅ/zf0;->А:I

    .line 184
    .line 185
    move/from16 v21, v0

    .line 186
    .line 187
    const-string v0, "com.google.android.googlequicksearchbox"

    .line 188
    .line 189
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    const-wide/16 v22, 0x0

    .line 194
    .line 195
    cmp-long v24, v13, v22

    .line 196
    .line 197
    if-gtz v24, :cond_7

    .line 198
    .line 199
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 200
    .line 201
    .line 202
    move-result-wide v13

    .line 203
    :cond_7
    if-eqz v11, :cond_a

    .line 204
    .line 205
    move-object/from16 v24, v6

    .line 206
    .line 207
    const/4 v6, 0x1

    .line 208
    if-eq v11, v6, :cond_9

    .line 209
    .line 210
    const/4 v6, 0x2

    .line 211
    if-eq v11, v6, :cond_8

    .line 212
    .line 213
    const-string v6, "keyAction="

    .line 214
    .line 215
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    :goto_4
    const/16 v6, 0x20

    .line 222
    .line 223
    goto :goto_5

    .line 224
    :cond_8
    const-string v6, "ACTION_MULTIPLE"

    .line 225
    .line 226
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_9
    const-string v6, "ACTION_UP"

    .line 231
    .line 232
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_a
    move-object/from16 v24, v6

    .line 237
    .line 238
    const-string v6, "ACTION_DOWN"

    .line 239
    .line 240
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    goto :goto_4

    .line 244
    :goto_5
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    if-eqz v15, :cond_b

    .line 248
    .line 249
    invoke-virtual {v15}, Landroid/view/InputDevice;->getName()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    goto :goto_6

    .line 254
    :cond_b
    const/4 v6, 0x0

    .line 255
    :goto_6
    if-eqz v15, :cond_c

    .line 256
    .line 257
    invoke-virtual {v15}, Landroid/view/InputDevice;->getSources()I

    .line 258
    .line 259
    .line 260
    move-result v19

    .line 261
    move/from16 v25, v19

    .line 262
    .line 263
    move/from16 v19, v0

    .line 264
    .line 265
    move/from16 v0, v25

    .line 266
    .line 267
    :goto_7
    move/from16 v25, v8

    .line 268
    .line 269
    goto :goto_8

    .line 270
    :cond_c
    move/from16 v19, v0

    .line 271
    .line 272
    const/4 v0, 0x0

    .line 273
    goto :goto_7

    .line 274
    :goto_8
    const-string v8, "com.google.android.projection.gearhead"

    .line 275
    .line 276
    invoke-virtual {v8, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v8

    .line 280
    move/from16 v26, v8

    .line 281
    .line 282
    if-nez v26, :cond_d

    .line 283
    .line 284
    const-string v8, "com.maxmpz.audioplayer_util"

    .line 285
    .line 286
    invoke-virtual {v8, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v8

    .line 290
    if-eqz v8, :cond_e

    .line 291
    .line 292
    :cond_d
    move-object/from16 v28, v15

    .line 293
    .line 294
    goto/16 :goto_12

    .line 295
    .line 296
    :cond_e
    if-eqz v6, :cond_f

    .line 297
    .line 298
    const-string v8, "AVRCP"

    .line 299
    .line 300
    invoke-static {v8, v6}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 301
    .line 302
    .line 303
    move-result v8

    .line 304
    if-nez v8, :cond_10

    .line 305
    .line 306
    :cond_f
    const/16 v8, 0x1c

    .line 307
    .line 308
    if-lt v7, v8, :cond_13

    .line 309
    .line 310
    sget-object v8, Lׅ/th;->х:[Ljava/lang/String;

    .line 311
    .line 312
    invoke-static {v8, v2}, Lkotlin/collections/ArraysKt;->х([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v8

    .line 316
    if-eqz v8, :cond_13

    .line 317
    .line 318
    :cond_10
    sget-object v7, Lׅ/p20;->D0:Lׅ/pt1;

    .line 319
    .line 320
    iget v7, v7, Lׅ/zf0;->А:I

    .line 321
    .line 322
    sget-object v8, Lׅ/p20;->x2:Lׅ/mt1;

    .line 323
    .line 324
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 325
    .line 326
    if-eqz v8, :cond_12

    .line 327
    .line 328
    const/16 v8, 0x7f

    .line 329
    .line 330
    if-eq v10, v8, :cond_11

    .line 331
    .line 332
    const/16 v8, 0x7e

    .line 333
    .line 334
    if-eq v10, v8, :cond_11

    .line 335
    .line 336
    const/16 v8, 0x56

    .line 337
    .line 338
    if-ne v10, v8, :cond_12

    .line 339
    .line 340
    :cond_11
    const/4 v8, 0x1

    .line 341
    goto :goto_9

    .line 342
    :cond_12
    const/4 v8, 0x0

    .line 343
    :goto_9
    move/from16 v21, v7

    .line 344
    .line 345
    move/from16 v24, v8

    .line 346
    .line 347
    move-object/from16 v28, v15

    .line 348
    .line 349
    move/from16 v8, v20

    .line 350
    .line 351
    const/4 v7, 0x0

    .line 352
    const/4 v15, 0x1

    .line 353
    :goto_a
    const/16 v20, 0x1

    .line 354
    .line 355
    goto/16 :goto_14

    .line 356
    .line 357
    :cond_13
    const/16 v8, 0x1002

    .line 358
    .line 359
    if-ne v4, v8, :cond_14

    .line 360
    .line 361
    const-string v7, "SOURCE_TOUCHSCREEN "

    .line 362
    .line 363
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    sget-object v7, Lׅ/p20;->w2:Lׅ/mt1;

    .line 367
    .line 368
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 369
    .line 370
    :goto_b
    move v8, v7

    .line 371
    move-object/from16 v28, v15

    .line 372
    .line 373
    :goto_c
    move/from16 v24, v25

    .line 374
    .line 375
    const/4 v7, 0x1

    .line 376
    const/4 v15, 0x0

    .line 377
    const/16 v20, 0x1

    .line 378
    .line 379
    const/16 v21, 0x0

    .line 380
    .line 381
    goto/16 :goto_14

    .line 382
    .line 383
    :cond_14
    sget-boolean v8, Lׅ/p31;->В:Z

    .line 384
    .line 385
    move/from16 v27, v8

    .line 386
    .line 387
    if-eqz v8, :cond_15

    .line 388
    .line 389
    const-string v8, "com.samsung.android.app.aodservice"

    .line 390
    .line 391
    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v8

    .line 395
    if-nez v8, :cond_16

    .line 396
    .line 397
    const-string v8, "com.samsung.android.app.routines"

    .line 398
    .line 399
    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v8

    .line 403
    if-eqz v8, :cond_15

    .line 404
    .line 405
    goto :goto_d

    .line 406
    :cond_15
    const/16 v8, 0x7f

    .line 407
    .line 408
    goto :goto_e

    .line 409
    :cond_16
    :goto_d
    sget-object v7, Lׅ/p20;->w2:Lׅ/mt1;

    .line 410
    .line 411
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 412
    .line 413
    goto :goto_b

    .line 414
    :goto_e
    if-eq v10, v8, :cond_17

    .line 415
    .line 416
    const/16 v8, 0x7e

    .line 417
    .line 418
    if-eq v10, v8, :cond_17

    .line 419
    .line 420
    const/16 v8, 0x56

    .line 421
    .line 422
    if-ne v10, v8, :cond_18

    .line 423
    .line 424
    :cond_17
    sget-object v8, Lׅ/p20;->x2:Lׅ/mt1;

    .line 425
    .line 426
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 427
    .line 428
    if-eqz v8, :cond_18

    .line 429
    .line 430
    sget-object v7, Lׅ/p20;->w2:Lׅ/mt1;

    .line 431
    .line 432
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 433
    .line 434
    const-string v8, "follow_pl_exact 1 "

    .line 435
    .line 436
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 437
    .line 438
    .line 439
    move v8, v7

    .line 440
    move-object/from16 v28, v15

    .line 441
    .line 442
    const/4 v7, 0x1

    .line 443
    const/4 v15, 0x0

    .line 444
    const/16 v20, 0x1

    .line 445
    .line 446
    const/16 v21, 0x0

    .line 447
    .line 448
    const/16 v24, 0x1

    .line 449
    .line 450
    goto/16 :goto_14

    .line 451
    .line 452
    :cond_18
    const/16 v8, 0x1f

    .line 453
    .line 454
    if-lt v7, v8, :cond_1a

    .line 455
    .line 456
    const/16 v8, 0x301

    .line 457
    .line 458
    if-ne v0, v8, :cond_1a

    .line 459
    .line 460
    const/16 v8, 0x48

    .line 461
    .line 462
    if-eq v5, v8, :cond_1a

    .line 463
    .line 464
    if-eqz v2, :cond_1a

    .line 465
    .line 466
    const-string v8, "companion"

    .line 467
    .line 468
    invoke-static {v8, v2}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 469
    .line 470
    .line 471
    move-result v8

    .line 472
    if-nez v8, :cond_1a

    .line 473
    .line 474
    if-eqz v19, :cond_19

    .line 475
    .line 476
    goto :goto_f

    .line 477
    :cond_19
    move-object/from16 v28, v15

    .line 478
    .line 479
    goto :goto_10

    .line 480
    :cond_1a
    :goto_f
    if-eqz v27, :cond_1c

    .line 481
    .line 482
    if-eqz v15, :cond_1c

    .line 483
    .line 484
    invoke-virtual {v15}, Landroid/view/InputDevice;->isVirtual()Z

    .line 485
    .line 486
    .line 487
    move-result v8

    .line 488
    move-object/from16 v28, v15

    .line 489
    .line 490
    const/4 v15, 0x1

    .line 491
    if-ne v8, v15, :cond_1d

    .line 492
    .line 493
    const/16 v8, 0x1e

    .line 494
    .line 495
    if-ge v7, v8, :cond_1d

    .line 496
    .line 497
    and-int/lit16 v7, v0, 0x101

    .line 498
    .line 499
    const/16 v8, 0x101

    .line 500
    .line 501
    if-ne v7, v8, :cond_1d

    .line 502
    .line 503
    if-eq v4, v8, :cond_1b

    .line 504
    .line 505
    invoke-virtual/range {v24 .. v24}, Landroid/view/KeyEvent;->getDownTime()J

    .line 506
    .line 507
    .line 508
    move-result-wide v7

    .line 509
    cmp-long v15, v7, v22

    .line 510
    .line 511
    if-lez v15, :cond_1d

    .line 512
    .line 513
    :cond_1b
    :goto_10
    sget-object v7, Lׅ/p20;->w2:Lׅ/mt1;

    .line 514
    .line 515
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 516
    .line 517
    const-string v8, "isNotButtonPress 1 "

    .line 518
    .line 519
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    .line 522
    :goto_11
    move v8, v7

    .line 523
    goto/16 :goto_c

    .line 524
    .line 525
    :cond_1c
    move-object/from16 v28, v15

    .line 526
    .line 527
    :cond_1d
    sget-boolean v7, Lׅ/p31;->х:Z

    .line 528
    .line 529
    if-eqz v7, :cond_1e

    .line 530
    .line 531
    if-eqz v28, :cond_1e

    .line 532
    .line 533
    invoke-virtual/range {v28 .. v28}, Landroid/view/InputDevice;->isVirtual()Z

    .line 534
    .line 535
    .line 536
    move-result v7

    .line 537
    const/4 v15, 0x1

    .line 538
    if-ne v7, v15, :cond_1e

    .line 539
    .line 540
    and-int/lit16 v7, v0, 0x101

    .line 541
    .line 542
    const/16 v8, 0x101

    .line 543
    .line 544
    if-ne v7, v8, :cond_1e

    .line 545
    .line 546
    sget-object v7, Lׅ/p20;->w2:Lׅ/mt1;

    .line 547
    .line 548
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 549
    .line 550
    goto :goto_11

    .line 551
    :cond_1e
    move/from16 v8, v20

    .line 552
    .line 553
    move/from16 v24, v25

    .line 554
    .line 555
    const/4 v7, 0x0

    .line 556
    const/4 v15, 0x0

    .line 557
    const/16 v20, 0x0

    .line 558
    .line 559
    goto :goto_14

    .line 560
    :goto_12
    const-string v7, "pressEmulatedByGoogleOrAAuto "

    .line 561
    .line 562
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 563
    .line 564
    .line 565
    const/16 v7, 0x55

    .line 566
    .line 567
    if-eq v10, v7, :cond_1f

    .line 568
    .line 569
    const/16 v8, 0x56

    .line 570
    .line 571
    if-eq v10, v8, :cond_1f

    .line 572
    .line 573
    const/16 v8, 0x7e

    .line 574
    .line 575
    if-eq v10, v8, :cond_1f

    .line 576
    .line 577
    const/16 v8, 0x7f

    .line 578
    .line 579
    if-eq v10, v8, :cond_1f

    .line 580
    .line 581
    move/from16 v8, v25

    .line 582
    .line 583
    goto :goto_13

    .line 584
    :cond_1f
    const/4 v8, 0x1

    .line 585
    const/16 v21, 0x0

    .line 586
    .line 587
    :goto_13
    move/from16 v24, v8

    .line 588
    .line 589
    const/4 v7, 0x0

    .line 590
    const/4 v8, 0x1

    .line 591
    const/4 v15, 0x0

    .line 592
    goto/16 :goto_a

    .line 593
    .line 594
    :goto_14
    move/from16 v25, v15

    .line 595
    .line 596
    if-eqz v4, :cond_20

    .line 597
    .line 598
    const-string v15, " eventSource=0x"

    .line 599
    .line 600
    invoke-virtual {v9, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 601
    .line 602
    .line 603
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 604
    .line 605
    .line 606
    move-result-object v15

    .line 607
    invoke-static {v4, v15}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v15

    .line 611
    invoke-virtual {v9, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 612
    .line 613
    .line 614
    :cond_20
    if-eqz v6, :cond_22

    .line 615
    .line 616
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 617
    .line 618
    .line 619
    move-result v15

    .line 620
    if-nez v15, :cond_21

    .line 621
    .line 622
    goto :goto_15

    .line 623
    :cond_21
    const-string v15, " deviceName="

    .line 624
    .line 625
    invoke-virtual {v9, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 626
    .line 627
    .line 628
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 629
    .line 630
    .line 631
    :cond_22
    :goto_15
    if-eq v4, v0, :cond_23

    .line 632
    .line 633
    const-string v4, " deviceSources=0x"

    .line 634
    .line 635
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 639
    .line 640
    .line 641
    move-result-object v4

    .line 642
    invoke-static {v0, v4}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 647
    .line 648
    .line 649
    :cond_23
    if-eqz v5, :cond_24

    .line 650
    .line 651
    const-string v0, " eventFlags=0x"

    .line 652
    .line 653
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 654
    .line 655
    .line 656
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 657
    .line 658
    .line 659
    move-result-object v0

    .line 660
    invoke-static {v5, v0}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v0

    .line 664
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 665
    .line 666
    .line 667
    :cond_24
    if-eqz v28, :cond_25

    .line 668
    .line 669
    const-string v0, " virt="

    .line 670
    .line 671
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 672
    .line 673
    .line 674
    invoke-virtual/range {v28 .. v28}, Landroid/view/InputDevice;->isVirtual()Z

    .line 675
    .line 676
    .line 677
    move-result v0

    .line 678
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 679
    .line 680
    .line 681
    :cond_25
    if-eqz v12, :cond_26

    .line 682
    .line 683
    const-string v0, " repeat="

    .line 684
    .line 685
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 686
    .line 687
    .line 688
    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 689
    .line 690
    .line 691
    :cond_26
    const-string v0, " actionTime="

    .line 692
    .line 693
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 694
    .line 695
    .line 696
    invoke-virtual {v9, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 697
    .line 698
    .line 699
    if-eqz v2, :cond_28

    .line 700
    .line 701
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 702
    .line 703
    .line 704
    move-result v0

    .line 705
    if-nez v0, :cond_27

    .line 706
    .line 707
    goto :goto_16

    .line 708
    :cond_27
    const-string v0, " sourcePak="

    .line 709
    .line 710
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 711
    .line 712
    .line 713
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 714
    .line 715
    .line 716
    :cond_28
    :goto_16
    if-nez v20, :cond_29

    .line 717
    .line 718
    invoke-virtual/range {v16 .. v16}, Landroid/media/AudioManager;->isBluetoothA2dpOn()Z

    .line 719
    .line 720
    .line 721
    move-result v0

    .line 722
    if-eqz v0, :cond_29

    .line 723
    .line 724
    sget-object v0, Lׅ/p20;->D0:Lׅ/pt1;

    .line 725
    .line 726
    iget v0, v0, Lׅ/zf0;->А:I

    .line 727
    .line 728
    const-string v2, " A2dpOn "

    .line 729
    .line 730
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 731
    .line 732
    .line 733
    move v15, v0

    .line 734
    const/4 v0, 0x1

    .line 735
    goto :goto_17

    .line 736
    :cond_29
    move/from16 v15, v21

    .line 737
    .line 738
    move/from16 v0, v25

    .line 739
    .line 740
    :goto_17
    if-eqz v19, :cond_2a

    .line 741
    .line 742
    const-string v2, " isAssistant "

    .line 743
    .line 744
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 745
    .line 746
    .line 747
    :cond_2a
    if-eqz v0, :cond_2d

    .line 748
    .line 749
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 750
    .line 751
    .line 752
    move-result-wide v4

    .line 753
    sget-object v2, Lׅ/z01;->o:Lׅ/ra0;

    .line 754
    .line 755
    monitor-enter v2

    .line 756
    :try_start_0
    sget-wide v20, Lׅ/z01;->C:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 757
    .line 758
    monitor-exit v2

    .line 759
    sub-long v4, v4, v20

    .line 760
    .line 761
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 762
    .line 763
    .line 764
    move-result-wide v20

    .line 765
    sget-wide v29, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->А:J

    .line 766
    .line 767
    move-wide/from16 v31, v13

    .line 768
    .line 769
    sub-long v13, v20, v29

    .line 770
    .line 771
    const-string v2, " isAvrcp "

    .line 772
    .line 773
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 774
    .line 775
    .line 776
    sget-object v2, Lׅ/p20;->s2:Lׅ/pt1;

    .line 777
    .line 778
    iget v2, v2, Lׅ/zf0;->А:I

    .line 779
    .line 780
    mul-int/lit16 v2, v2, 0x3e8

    .line 781
    .line 782
    const/16 v6, 0x4e20

    .line 783
    .line 784
    move/from16 v16, v12

    .line 785
    .line 786
    const/4 v12, 0x0

    .line 787
    invoke-static {v2, v12, v6}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 788
    .line 789
    .line 790
    move-result v2

    .line 791
    cmp-long v6, v4, v22

    .line 792
    .line 793
    if-lez v6, :cond_2b

    .line 794
    .line 795
    move v6, v11

    .line 796
    int-to-long v11, v2

    .line 797
    cmp-long v20, v4, v11

    .line 798
    .line 799
    if-lez v20, :cond_2c

    .line 800
    .line 801
    goto :goto_18

    .line 802
    :cond_2b
    move v6, v11

    .line 803
    :goto_18
    cmp-long v11, v13, v22

    .line 804
    .line 805
    if-lez v11, :cond_2e

    .line 806
    .line 807
    int-to-long v11, v2

    .line 808
    cmp-long v2, v13, v11

    .line 809
    .line 810
    if-gez v2, :cond_2e

    .line 811
    .line 812
    :cond_2c
    const-string v0, "PSMediaButtonReceiver"

    .line 813
    .line 814
    new-instance v2, Ljava/lang/StringBuilder;

    .line 815
    .line 816
    const-string v6, "onReceiveStatic IGNORE AVRCP MEDIA_BUTTON events - too close to recent route change lastRouteTimeDiff="

    .line 817
    .line 818
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 819
    .line 820
    .line 821
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 822
    .line 823
    .line 824
    const-string v6, " lastBTTimeDiff="

    .line 825
    .line 826
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 827
    .line 828
    .line 829
    invoke-virtual {v2, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 830
    .line 831
    .line 832
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object v2

    .line 836
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 837
    .line 838
    .line 839
    invoke-static {v1}, Lׅ/i01;->y(Landroid/content/Context;)V

    .line 840
    .line 841
    .line 842
    invoke-static {}, Lׅ/i01;->x()V

    .line 843
    .line 844
    .line 845
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 846
    .line 847
    .line 848
    move-result-wide v0

    .line 849
    sput-wide v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->X:J

    .line 850
    .line 851
    const-string v0, " IGNORED due to ignore_bt_sec lastRouteTimeDiff="

    .line 852
    .line 853
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 854
    .line 855
    .line 856
    invoke-virtual {v9, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 857
    .line 858
    .line 859
    const-string v0, " lastBTTimeDiff="

    .line 860
    .line 861
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 862
    .line 863
    .line 864
    invoke-virtual {v9, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 865
    .line 866
    .line 867
    const-string v0, "PSMediaButtonReceiver"

    .line 868
    .line 869
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 870
    .line 871
    .line 872
    move-result-object v1

    .line 873
    const/4 v15, 0x1

    .line 874
    invoke-static {v15, v0, v3, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 875
    .line 876
    .line 877
    return-void

    .line 878
    :catchall_0
    move-exception v0

    .line 879
    monitor-exit v2

    .line 880
    throw v0

    .line 881
    :cond_2d
    move v6, v11

    .line 882
    move/from16 v16, v12

    .line 883
    .line 884
    move-wide/from16 v31, v13

    .line 885
    .line 886
    :cond_2e
    if-nez v7, :cond_30

    .line 887
    .line 888
    sget-object v2, Lׅ/p20;->z0:Lׅ/mt1;

    .line 889
    .line 890
    iget-boolean v4, v2, Lׅ/hh;->А:Z

    .line 891
    .line 892
    if-nez v4, :cond_30

    .line 893
    .line 894
    invoke-static {v1}, Lׅ/i01;->y(Landroid/content/Context;)V

    .line 895
    .line 896
    .line 897
    invoke-static {}, Lׅ/i01;->x()V

    .line 898
    .line 899
    .line 900
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 901
    .line 902
    .line 903
    move-result-wide v4

    .line 904
    sput-wide v4, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->X:J

    .line 905
    .line 906
    const-string v0, " IGNORED isNotButtonPress="

    .line 907
    .line 908
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 909
    .line 910
    .line 911
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 912
    .line 913
    .line 914
    const-string v0, " enable_headset_controls="

    .line 915
    .line 916
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 917
    .line 918
    .line 919
    iget-boolean v0, v2, Lׅ/hh;->А:Z

    .line 920
    .line 921
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 922
    .line 923
    .line 924
    const-string v0, "PSMediaButtonReceiver"

    .line 925
    .line 926
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 927
    .line 928
    .line 929
    move-result-object v2

    .line 930
    const/4 v15, 0x1

    .line 931
    invoke-static {v15, v0, v3, v2}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 932
    .line 933
    .line 934
    :try_start_1
    new-instance v0, Landroid/content/Intent;

    .line 935
    .line 936
    const-string v2, "com.maxmpz.audioplayer.MEDIA_BUTTON_IGNORED"

    .line 937
    .line 938
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 939
    .line 940
    .line 941
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 942
    .line 943
    .line 944
    move-result-object v2

    .line 945
    if-eqz v2, :cond_2f

    .line 946
    .line 947
    invoke-virtual {v0, v2}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 948
    .line 949
    .line 950
    :cond_2f
    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 951
    .line 952
    .line 953
    return-void

    .line 954
    :catchall_1
    move-exception v0

    .line 955
    const-string v1, "PSMediaButtonReceiver"

    .line 956
    .line 957
    const-string v2, ""

    .line 958
    .line 959
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 960
    .line 961
    .line 962
    return-void

    .line 963
    :cond_30
    const v2, 0x7f0d0033

    .line 964
    .line 965
    .line 966
    invoke-static {v1, v2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 967
    .line 968
    .line 969
    move-result-object v2

    .line 970
    if-eqz v2, :cond_31

    .line 971
    .line 972
    const v4, 0x7f0d00a7

    .line 973
    .line 974
    .line 975
    invoke-interface {v2, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 976
    .line 977
    .line 978
    move-result v2

    .line 979
    goto :goto_19

    .line 980
    :cond_31
    const/4 v2, 0x0

    .line 981
    :goto_19
    const-string v4, " playerState="

    .line 982
    .line 983
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 984
    .line 985
    .line 986
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 987
    .line 988
    .line 989
    const/16 v4, 0x58

    .line 990
    .line 991
    const/16 v5, 0x57

    .line 992
    .line 993
    if-eqz v19, :cond_33

    .line 994
    .line 995
    const/16 v11, 0x7e

    .line 996
    .line 997
    if-ne v10, v11, :cond_33

    .line 998
    .line 999
    if-eqz v28, :cond_33

    .line 1000
    .line 1001
    invoke-virtual/range {v28 .. v28}, Landroid/view/InputDevice;->isVirtual()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v11

    .line 1005
    const/4 v12, 0x1

    .line 1006
    if-ne v11, v12, :cond_33

    .line 1007
    .line 1008
    sget v11, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->A:I

    .line 1009
    .line 1010
    if-eq v11, v5, :cond_32

    .line 1011
    .line 1012
    if-ne v11, v4, :cond_33

    .line 1013
    .line 1014
    :cond_32
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 1015
    .line 1016
    .line 1017
    move-result-wide v11

    .line 1018
    sget-wide v13, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->X:J

    .line 1019
    .line 1020
    sub-long/2addr v11, v13

    .line 1021
    const-wide/16 v13, 0x12c

    .line 1022
    .line 1023
    cmp-long v19, v11, v13

    .line 1024
    .line 1025
    if-gtz v19, :cond_33

    .line 1026
    .line 1027
    const-string v0, " IGNORE isAssistant => allow double/triple press"

    .line 1028
    .line 1029
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1030
    .line 1031
    .line 1032
    const-string v0, "PSMediaButtonReceiver"

    .line 1033
    .line 1034
    const-string v1, "android.intent.action."

    .line 1035
    .line 1036
    invoke-static {v3, v1}, Lkotlin/text/StringsKt;->С(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v1

    .line 1040
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v2

    .line 1044
    const/4 v15, 0x1

    .line 1045
    invoke-static {v15, v0, v1, v2}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1046
    .line 1047
    .line 1048
    return-void

    .line 1049
    :cond_33
    const-string v11, "PSMediaButtonReceiver"

    .line 1050
    .line 1051
    const-string v12, "android.intent.action."

    .line 1052
    .line 1053
    invoke-static {v3, v12}, Lkotlin/text/StringsKt;->С(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v3

    .line 1057
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v9

    .line 1061
    const/4 v12, 0x1

    .line 1062
    invoke-static {v12, v11, v3, v9}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1063
    .line 1064
    .line 1065
    if-ne v2, v12, :cond_34

    .line 1066
    .line 1067
    const/4 v9, 0x1

    .line 1068
    goto :goto_1a

    .line 1069
    :cond_34
    const/4 v9, 0x0

    .line 1070
    :goto_1a
    const-wide/16 v13, 0x258

    .line 1071
    .line 1072
    const/4 v11, 0x0

    .line 1073
    if-eqz v6, :cond_49

    .line 1074
    .line 1075
    if-eq v6, v12, :cond_35

    .line 1076
    .line 1077
    move/from16 v20, v8

    .line 1078
    .line 1079
    move-wide/from16 v5, v31

    .line 1080
    .line 1081
    const/16 v19, 0x1

    .line 1082
    .line 1083
    goto/16 :goto_40

    .line 1084
    .line 1085
    :cond_35
    const/16 v6, 0x5a

    .line 1086
    .line 1087
    if-eq v10, v6, :cond_48

    .line 1088
    .line 1089
    const/16 v6, 0x59

    .line 1090
    .line 1091
    if-eq v10, v6, :cond_48

    .line 1092
    .line 1093
    :try_start_2
    sget-boolean v6, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->x:Z

    .line 1094
    .line 1095
    if-eqz v6, :cond_36

    .line 1096
    .line 1097
    if-eq v10, v5, :cond_48

    .line 1098
    .line 1099
    if-ne v10, v4, :cond_36

    .line 1100
    .line 1101
    goto/16 :goto_28

    .line 1102
    .line 1103
    :cond_36
    sget-object v6, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->K:Lׅ/fd;

    .line 1104
    .line 1105
    const/4 v12, 0x1

    .line 1106
    invoke-virtual {v6, v12}, Landroid/os/Handler;->removeMessages(I)V

    .line 1107
    .line 1108
    .line 1109
    const/4 v2, 0x2

    .line 1110
    invoke-virtual {v6, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 1111
    .line 1112
    .line 1113
    const/4 v2, 0x3

    .line 1114
    invoke-virtual {v6, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 1115
    .line 1116
    .line 1117
    sget-boolean v2, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->B:Z

    .line 1118
    .line 1119
    if-nez v2, :cond_37

    .line 1120
    .line 1121
    sput-boolean v12, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->B:Z

    .line 1122
    .line 1123
    if-ne v15, v12, :cond_38

    .line 1124
    .line 1125
    sget v2, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->A:I

    .line 1126
    .line 1127
    if-nez v2, :cond_38

    .line 1128
    .line 1129
    sput v10, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->A:I

    .line 1130
    .line 1131
    sput-wide v31, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->А:J

    .line 1132
    .line 1133
    invoke-virtual {v6}, Landroid/os/Handler;->obtainMessage()Landroid/os/Message;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v2

    .line 1137
    invoke-virtual {v2, v12}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 1138
    .line 1139
    .line 1140
    const/4 v4, 0x2

    .line 1141
    iput v4, v2, Landroid/os/Message;->what:I

    .line 1142
    .line 1143
    iput v10, v2, Landroid/os/Message;->arg1:I

    .line 1144
    .line 1145
    invoke-static {v8, v0, v9}, Lׅ/i01;->Х(IZZ)I

    .line 1146
    .line 1147
    .line 1148
    move-result v0

    .line 1149
    iput v0, v2, Landroid/os/Message;->arg2:I

    .line 1150
    .line 1151
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v0

    .line 1155
    iput-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1156
    .line 1157
    invoke-virtual {v6, v2, v13, v14}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1158
    .line 1159
    .line 1160
    :cond_37
    move v2, v8

    .line 1161
    :goto_1b
    const/4 v3, 0x1

    .line 1162
    goto/16 :goto_29

    .line 1163
    .line 1164
    :catchall_2
    move-exception v0

    .line 1165
    move v3, v8

    .line 1166
    :goto_1c
    move-wide/from16 v5, v31

    .line 1167
    .line 1168
    :goto_1d
    const/4 v2, 0x0

    .line 1169
    :goto_1e
    const/4 v4, 0x1

    .line 1170
    goto/16 :goto_3f

    .line 1171
    .line 1172
    :cond_38
    const/16 v2, 0x4f

    .line 1173
    .line 1174
    const/4 v12, 0x1

    .line 1175
    if-ne v15, v12, :cond_41

    .line 1176
    .line 1177
    sget-wide v19, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->А:J

    .line 1178
    .line 1179
    sub-long v19, v31, v19

    .line 1180
    .line 1181
    cmp-long v12, v19, v13

    .line 1182
    .line 1183
    if-gtz v12, :cond_41

    .line 1184
    .line 1185
    sget v12, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->A:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 1186
    .line 1187
    if-eq v12, v10, :cond_3a

    .line 1188
    .line 1189
    const/16 v15, 0x7e

    .line 1190
    .line 1191
    const/16 v3, 0x7f

    .line 1192
    .line 1193
    if-ne v12, v15, :cond_39

    .line 1194
    .line 1195
    if-eq v10, v3, :cond_3b

    .line 1196
    .line 1197
    :cond_39
    if-ne v12, v3, :cond_41

    .line 1198
    .line 1199
    if-ne v10, v15, :cond_41

    .line 1200
    .line 1201
    goto :goto_1f

    .line 1202
    :cond_3a
    const/16 v3, 0x7f

    .line 1203
    .line 1204
    const/16 v15, 0x7e

    .line 1205
    .line 1206
    :cond_3b
    :goto_1f
    if-eq v10, v2, :cond_3e

    .line 1207
    .line 1208
    const/16 v7, 0x55

    .line 1209
    .line 1210
    if-eq v10, v7, :cond_3e

    .line 1211
    .line 1212
    if-eq v10, v5, :cond_3d

    .line 1213
    .line 1214
    if-eq v10, v4, :cond_3c

    .line 1215
    .line 1216
    if-eq v10, v15, :cond_3e

    .line 1217
    .line 1218
    if-eq v10, v3, :cond_3e

    .line 1219
    .line 1220
    const/4 v4, 0x0

    .line 1221
    :goto_20
    const/4 v9, 0x1

    .line 1222
    goto :goto_22

    .line 1223
    :cond_3c
    const/4 v0, 0x7

    .line 1224
    const/4 v4, 0x7

    .line 1225
    goto :goto_20

    .line 1226
    :cond_3d
    const/4 v0, 0x6

    .line 1227
    const/4 v4, 0x6

    .line 1228
    goto :goto_20

    .line 1229
    :cond_3e
    :try_start_3
    sget v2, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->х:I

    .line 1230
    .line 1231
    const/4 v15, 0x1

    .line 1232
    add-int/2addr v2, v15

    .line 1233
    sput v2, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->х:I

    .line 1234
    .line 1235
    if-ne v2, v15, :cond_3f

    .line 1236
    .line 1237
    sput-wide v31, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->А:J

    .line 1238
    .line 1239
    invoke-virtual {v6}, Landroid/os/Handler;->obtainMessage()Landroid/os/Message;

    .line 1240
    .line 1241
    .line 1242
    move-result-object v2

    .line 1243
    invoke-virtual {v2, v15}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 1244
    .line 1245
    .line 1246
    const/4 v3, 0x3

    .line 1247
    iput v3, v2, Landroid/os/Message;->what:I

    .line 1248
    .line 1249
    iput v10, v2, Landroid/os/Message;->arg1:I

    .line 1250
    .line 1251
    const/4 v12, 0x0

    .line 1252
    invoke-static {v12, v0, v9}, Lׅ/i01;->Х(IZZ)I

    .line 1253
    .line 1254
    .line 1255
    move-result v0

    .line 1256
    iput v0, v2, Landroid/os/Message;->arg2:I

    .line 1257
    .line 1258
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v0

    .line 1262
    iput-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1263
    .line 1264
    invoke-virtual {v6, v2, v13, v14}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 1265
    .line 1266
    .line 1267
    const/4 v4, 0x0

    .line 1268
    const/4 v9, 0x0

    .line 1269
    goto :goto_22

    .line 1270
    :catchall_3
    move-exception v0

    .line 1271
    move-wide/from16 v5, v31

    .line 1272
    .line 1273
    const/4 v2, 0x0

    .line 1274
    :goto_21
    const/4 v3, 0x0

    .line 1275
    goto :goto_1e

    .line 1276
    :cond_3f
    const/4 v4, 0x5

    .line 1277
    goto :goto_20

    .line 1278
    :goto_22
    if-eqz v9, :cond_40

    .line 1279
    .line 1280
    const/16 v17, 0x0

    .line 1281
    .line 1282
    :try_start_4
    sput v17, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->A:I

    .line 1283
    .line 1284
    sput-wide v22, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->А:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 1285
    .line 1286
    goto :goto_23

    .line 1287
    :catchall_4
    move-exception v0

    .line 1288
    move v2, v4

    .line 1289
    move-wide/from16 v5, v31

    .line 1290
    .line 1291
    goto :goto_21

    .line 1292
    :cond_40
    :goto_23
    move v11, v4

    .line 1293
    const/4 v2, 0x0

    .line 1294
    goto/16 :goto_1b

    .line 1295
    .line 1296
    :cond_41
    if-eq v10, v2, :cond_42

    .line 1297
    .line 1298
    const/16 v15, 0x7e

    .line 1299
    .line 1300
    if-eq v10, v15, :cond_44

    .line 1301
    .line 1302
    const/16 v3, 0x7f

    .line 1303
    .line 1304
    if-eq v10, v3, :cond_43

    .line 1305
    .line 1306
    packed-switch v10, :pswitch_data_1

    .line 1307
    .line 1308
    .line 1309
    goto :goto_26

    .line 1310
    :pswitch_0
    const/4 v2, 0x0

    .line 1311
    const/4 v4, 0x5

    .line 1312
    :goto_24
    const/16 v19, 0x1

    .line 1313
    .line 1314
    goto :goto_27

    .line 1315
    :pswitch_1
    const/4 v2, 0x0

    .line 1316
    const/4 v4, 0x4

    .line 1317
    goto :goto_24

    .line 1318
    :cond_42
    :pswitch_2
    const/16 v15, 0x7e

    .line 1319
    .line 1320
    goto :goto_25

    .line 1321
    :cond_43
    :pswitch_3
    const/4 v2, 0x0

    .line 1322
    const/4 v4, 0x2

    .line 1323
    goto :goto_24

    .line 1324
    :cond_44
    :goto_25
    if-ne v10, v15, :cond_46

    .line 1325
    .line 1326
    if-nez v7, :cond_45

    .line 1327
    .line 1328
    if-eqz v0, :cond_46

    .line 1329
    .line 1330
    :cond_45
    const/4 v2, 0x0

    .line 1331
    const/4 v4, 0x3

    .line 1332
    goto :goto_24

    .line 1333
    :cond_46
    :try_start_5
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 1334
    .line 1335
    .line 1336
    move-result-wide v2

    .line 1337
    sget-wide v4, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->Х:J

    .line 1338
    .line 1339
    sub-long/2addr v2, v4

    .line 1340
    const-wide/16 v4, 0x3e8

    .line 1341
    .line 1342
    cmp-long v0, v2, v4

    .line 1343
    .line 1344
    if-lez v0, :cond_47

    .line 1345
    .line 1346
    move v2, v8

    .line 1347
    const/4 v4, 0x1

    .line 1348
    const/16 v19, 0x0

    .line 1349
    .line 1350
    goto :goto_27

    .line 1351
    :cond_47
    invoke-static {}, Lׅ/i01;->x()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 1352
    .line 1353
    .line 1354
    :goto_26
    move v2, v8

    .line 1355
    const/4 v4, 0x0

    .line 1356
    goto :goto_24

    .line 1357
    :goto_27
    move v11, v4

    .line 1358
    move/from16 v3, v19

    .line 1359
    .line 1360
    goto :goto_29

    .line 1361
    :cond_48
    :goto_28
    const/16 v4, 0xb

    .line 1362
    .line 1363
    const/16 v17, 0x0

    .line 1364
    .line 1365
    :try_start_6
    sput-boolean v17, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->x:Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 1366
    .line 1367
    const/4 v2, 0x0

    .line 1368
    const/4 v3, 0x1

    .line 1369
    const/16 v11, 0xb

    .line 1370
    .line 1371
    :goto_29
    move v4, v3

    .line 1372
    move-wide/from16 v5, v31

    .line 1373
    .line 1374
    move v3, v2

    .line 1375
    move v2, v11

    .line 1376
    goto/16 :goto_41

    .line 1377
    .line 1378
    :catchall_5
    move-exception v0

    .line 1379
    move-wide/from16 v5, v31

    .line 1380
    .line 1381
    const/16 v2, 0xb

    .line 1382
    .line 1383
    goto :goto_21

    .line 1384
    :cond_49
    const/16 v2, 0xc

    .line 1385
    .line 1386
    const/16 v3, 0xa

    .line 1387
    .line 1388
    if-nez v16, :cond_5c

    .line 1389
    .line 1390
    const-wide/16 v4, 0x7d0

    .line 1391
    .line 1392
    packed-switch v10, :pswitch_data_2

    .line 1393
    .line 1394
    .line 1395
    const/16 v6, 0x56

    .line 1396
    .line 1397
    if-eq v10, v6, :cond_4a

    .line 1398
    .line 1399
    const/16 v3, 0x7f

    .line 1400
    .line 1401
    if-eq v10, v3, :cond_4a

    .line 1402
    .line 1403
    move/from16 v20, v8

    .line 1404
    .line 1405
    move-wide/from16 v5, v31

    .line 1406
    .line 1407
    const/16 v17, 0x0

    .line 1408
    .line 1409
    goto :goto_2e

    .line 1410
    :cond_4a
    if-eqz v9, :cond_4d

    .line 1411
    .line 1412
    if-eqz v24, :cond_4b

    .line 1413
    .line 1414
    if-nez v15, :cond_4b

    .line 1415
    .line 1416
    :try_start_7
    invoke-static {}, Lׅ/i01;->x()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 1417
    .line 1418
    .line 1419
    const/4 v2, 0x2

    .line 1420
    goto :goto_2a

    .line 1421
    :catchall_6
    move-exception v0

    .line 1422
    move v3, v8

    .line 1423
    move-wide/from16 v5, v31

    .line 1424
    .line 1425
    const/4 v2, 0x2

    .line 1426
    goto/16 :goto_1e

    .line 1427
    .line 1428
    :cond_4b
    const/16 v17, 0x0

    .line 1429
    .line 1430
    :try_start_8
    sput-boolean v17, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->B:Z
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 1431
    .line 1432
    const/4 v2, 0x0

    .line 1433
    :goto_2a
    if-eqz v8, :cond_4c

    .line 1434
    .line 1435
    const/4 v15, 0x1

    .line 1436
    :try_start_9
    invoke-static {v1, v15}, Lׅ/i01;->B(Landroid/content/Context;I)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 1437
    .line 1438
    .line 1439
    :cond_4c
    move v3, v8

    .line 1440
    move-wide/from16 v5, v31

    .line 1441
    .line 1442
    const/4 v4, 0x1

    .line 1443
    goto :goto_2c

    .line 1444
    :catchall_7
    move-exception v0

    .line 1445
    move v3, v8

    .line 1446
    :goto_2b
    move-wide/from16 v5, v31

    .line 1447
    .line 1448
    goto/16 :goto_1e

    .line 1449
    .line 1450
    :goto_2c
    invoke-static/range {v1 .. v6}, Lׅ/i01;->A(Landroid/content/Context;IZIJ)V

    .line 1451
    .line 1452
    .line 1453
    return-void

    .line 1454
    :catchall_8
    move-exception v0

    .line 1455
    move/from16 v20, v8

    .line 1456
    .line 1457
    move-wide/from16 v5, v31

    .line 1458
    .line 1459
    const/4 v4, 0x1

    .line 1460
    const/4 v2, 0x0

    .line 1461
    :goto_2d
    move-object/from16 v1, p0

    .line 1462
    .line 1463
    move/from16 v3, v20

    .line 1464
    .line 1465
    goto/16 :goto_3f

    .line 1466
    .line 1467
    :cond_4d
    move/from16 v20, v8

    .line 1468
    .line 1469
    move-wide/from16 v5, v31

    .line 1470
    .line 1471
    const/4 v4, 0x1

    .line 1472
    const/16 v17, 0x0

    .line 1473
    .line 1474
    :try_start_a
    invoke-static/range {p0 .. p0}, Lׅ/i01;->y(Landroid/content/Context;)V

    .line 1475
    .line 1476
    .line 1477
    invoke-static {}, Lׅ/i01;->x()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_e

    .line 1478
    .line 1479
    .line 1480
    const/16 v8, 0x56

    .line 1481
    .line 1482
    if-eq v10, v8, :cond_4e

    .line 1483
    .line 1484
    if-eqz v24, :cond_4f

    .line 1485
    .line 1486
    :cond_4e
    move-object/from16 v1, p0

    .line 1487
    .line 1488
    move/from16 v8, v20

    .line 1489
    .line 1490
    goto/16 :goto_35

    .line 1491
    .line 1492
    :cond_4f
    :goto_2e
    if-eqz v24, :cond_51

    .line 1493
    .line 1494
    const/16 v8, 0x7e

    .line 1495
    .line 1496
    if-ne v10, v8, :cond_51

    .line 1497
    .line 1498
    if-nez v15, :cond_51

    .line 1499
    .line 1500
    const/4 v8, 0x0

    .line 1501
    :try_start_b
    invoke-static/range {p0 .. p0}, Lׅ/i01;->y(Landroid/content/Context;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_b

    .line 1502
    .line 1503
    .line 1504
    if-nez v9, :cond_50

    .line 1505
    .line 1506
    :try_start_c
    const-string v7, "PSMediaButtonReceiver"
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_a

    .line 1507
    .line 1508
    const/4 v3, 0x0

    .line 1509
    move-wide v4, v5

    .line 1510
    const/4 v6, 0x0

    .line 1511
    const/4 v2, 0x3

    .line 1512
    move-object/from16 v1, p0

    .line 1513
    .line 1514
    :try_start_d
    invoke-static/range {v1 .. v7}, Lׅ/i01;->X(Landroid/content/Context;IIJLandroid/os/Bundle;Ljava/lang/String;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    .line 1515
    .line 1516
    .line 1517
    move-wide v5, v4

    .line 1518
    goto :goto_30

    .line 1519
    :catchall_9
    move-exception v0

    .line 1520
    move-wide v5, v4

    .line 1521
    goto :goto_2f

    .line 1522
    :catchall_a
    move-exception v0

    .line 1523
    :goto_2f
    const/4 v2, 0x0

    .line 1524
    const/4 v4, 0x0

    .line 1525
    goto :goto_2d

    .line 1526
    :cond_50
    :goto_30
    :try_start_e
    invoke-static {}, Lׅ/i01;->x()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_b

    .line 1527
    .line 1528
    .line 1529
    const/4 v2, 0x0

    .line 1530
    const/4 v4, 0x0

    .line 1531
    move-object/from16 v1, p0

    .line 1532
    .line 1533
    move/from16 v3, v20

    .line 1534
    .line 1535
    invoke-static/range {v1 .. v6}, Lׅ/i01;->A(Landroid/content/Context;IZIJ)V

    .line 1536
    .line 1537
    .line 1538
    return-void

    .line 1539
    :catchall_b
    move-exception v0

    .line 1540
    const/4 v4, 0x0

    .line 1541
    move-object/from16 v1, p0

    .line 1542
    .line 1543
    move/from16 v8, v20

    .line 1544
    .line 1545
    move v3, v8

    .line 1546
    const/4 v2, 0x0

    .line 1547
    goto/16 :goto_3f

    .line 1548
    .line 1549
    :cond_51
    move-object/from16 v1, p0

    .line 1550
    .line 1551
    move/from16 v8, v20

    .line 1552
    .line 1553
    if-nez v9, :cond_54

    .line 1554
    .line 1555
    :try_start_f
    sget-wide v2, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->А:J

    .line 1556
    .line 1557
    sub-long v2, v5, v2

    .line 1558
    .line 1559
    cmp-long v4, v2, v13

    .line 1560
    .line 1561
    if-lez v4, :cond_54

    .line 1562
    .line 1563
    if-eqz v8, :cond_52

    .line 1564
    .line 1565
    if-nez v0, :cond_52

    .line 1566
    .line 1567
    const/4 v12, 0x1

    .line 1568
    invoke-static {v1, v12}, Lׅ/i01;->B(Landroid/content/Context;I)V

    .line 1569
    .line 1570
    .line 1571
    goto :goto_32

    .line 1572
    :catchall_c
    move-exception v0

    .line 1573
    :goto_31
    move v3, v8

    .line 1574
    goto/16 :goto_1d

    .line 1575
    .line 1576
    :cond_52
    :goto_32
    if-eqz v8, :cond_53

    .line 1577
    .line 1578
    if-eqz v0, :cond_53

    .line 1579
    .line 1580
    const/4 v3, 0x1

    .line 1581
    goto :goto_33

    .line 1582
    :cond_53
    const/4 v3, 0x0

    .line 1583
    :goto_33
    const-string v7, "PSMediaButtonReceiver"
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_c

    .line 1584
    .line 1585
    move-wide v4, v5

    .line 1586
    const/4 v6, 0x0

    .line 1587
    const/4 v2, 0x3

    .line 1588
    :try_start_10
    invoke-static/range {v1 .. v7}, Lׅ/i01;->X(Landroid/content/Context;IIJLandroid/os/Bundle;Ljava/lang/String;)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_d

    .line 1589
    .line 1590
    .line 1591
    move-wide v5, v4

    .line 1592
    goto :goto_34

    .line 1593
    :catchall_d
    move-exception v0

    .line 1594
    move-wide v5, v4

    .line 1595
    goto :goto_31

    .line 1596
    :cond_54
    if-eqz v8, :cond_55

    .line 1597
    .line 1598
    const/4 v12, 0x1

    .line 1599
    :try_start_11
    invoke-static {v1, v12}, Lׅ/i01;->B(Landroid/content/Context;I)V

    .line 1600
    .line 1601
    .line 1602
    :cond_55
    :goto_34
    sput-boolean v17, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->B:Z

    .line 1603
    .line 1604
    const/4 v2, 0x2

    .line 1605
    if-ne v15, v2, :cond_56

    .line 1606
    .line 1607
    sget-object v2, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->K:Lׅ/fd;

    .line 1608
    .line 1609
    invoke-virtual {v2}, Landroid/os/Handler;->obtainMessage()Landroid/os/Message;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v3

    .line 1613
    const/4 v15, 0x1

    .line 1614
    invoke-virtual {v3, v15}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 1615
    .line 1616
    .line 1617
    iput v15, v3, Landroid/os/Message;->what:I

    .line 1618
    .line 1619
    iput v10, v3, Landroid/os/Message;->arg1:I

    .line 1620
    .line 1621
    invoke-static {v8, v0, v9}, Lׅ/i01;->Х(IZZ)I

    .line 1622
    .line 1623
    .line 1624
    move-result v0

    .line 1625
    iput v0, v3, Landroid/os/Message;->arg2:I

    .line 1626
    .line 1627
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1628
    .line 1629
    .line 1630
    move-result-object v0

    .line 1631
    iput-object v0, v3, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1632
    .line 1633
    const/4 v15, 0x1

    .line 1634
    invoke-virtual {v2, v15}, Landroid/os/Handler;->removeMessages(I)V

    .line 1635
    .line 1636
    .line 1637
    const-wide/16 v9, 0x1f4

    .line 1638
    .line 1639
    invoke-virtual {v2, v3, v9, v10}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_c

    .line 1640
    .line 1641
    .line 1642
    :cond_56
    move-wide/from16 v31, v5

    .line 1643
    .line 1644
    move/from16 v20, v8

    .line 1645
    .line 1646
    const/4 v9, 0x1

    .line 1647
    goto/16 :goto_3c

    .line 1648
    .line 1649
    :goto_35
    const/4 v2, 0x2

    .line 1650
    move v3, v8

    .line 1651
    invoke-static/range {v1 .. v6}, Lׅ/i01;->A(Landroid/content/Context;IZIJ)V

    .line 1652
    .line 1653
    .line 1654
    return-void

    .line 1655
    :catchall_e
    move-exception v0

    .line 1656
    const/16 v19, 0x1

    .line 1657
    .line 1658
    move-object/from16 v1, p0

    .line 1659
    .line 1660
    move-wide/from16 v31, v5

    .line 1661
    .line 1662
    move/from16 v3, v20

    .line 1663
    .line 1664
    goto/16 :goto_1d

    .line 1665
    .line 1666
    :pswitch_4
    move/from16 v20, v8

    .line 1667
    .line 1668
    const/16 v18, 0x1

    .line 1669
    .line 1670
    const/16 v19, 0x1

    .line 1671
    .line 1672
    :try_start_12
    sput-boolean v18, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->B:Z

    .line 1673
    .line 1674
    sput-boolean v18, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->x:Z

    .line 1675
    .line 1676
    sget-wide v6, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->X:J

    .line 1677
    .line 1678
    sub-long v13, v31, v6

    .line 1679
    .line 1680
    cmp-long v0, v13, v4

    .line 1681
    .line 1682
    if-ltz v0, :cond_57

    .line 1683
    .line 1684
    if-eqz v20, :cond_57

    .line 1685
    .line 1686
    const/4 v2, 0x2

    .line 1687
    invoke-static {v1, v2}, Lׅ/i01;->B(Landroid/content/Context;I)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_f

    .line 1688
    .line 1689
    .line 1690
    goto :goto_36

    .line 1691
    :catchall_f
    move-exception v0

    .line 1692
    move/from16 v3, v20

    .line 1693
    .line 1694
    move-wide/from16 v5, v31

    .line 1695
    .line 1696
    const/16 v2, 0xa

    .line 1697
    .line 1698
    goto/16 :goto_1e

    .line 1699
    .line 1700
    :cond_57
    :goto_36
    const/4 v9, 0x1

    .line 1701
    const/16 v11, 0xa

    .line 1702
    .line 1703
    goto/16 :goto_3c

    .line 1704
    .line 1705
    :pswitch_5
    move/from16 v20, v8

    .line 1706
    .line 1707
    const/16 v18, 0x1

    .line 1708
    .line 1709
    const/16 v19, 0x1

    .line 1710
    .line 1711
    :try_start_13
    sput-boolean v18, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->B:Z

    .line 1712
    .line 1713
    sput-boolean v18, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->x:Z

    .line 1714
    .line 1715
    sget-wide v6, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->X:J

    .line 1716
    .line 1717
    sub-long v13, v31, v6

    .line 1718
    .line 1719
    cmp-long v0, v13, v4

    .line 1720
    .line 1721
    if-ltz v0, :cond_58

    .line 1722
    .line 1723
    if-eqz v20, :cond_58

    .line 1724
    .line 1725
    const/4 v3, 0x3

    .line 1726
    invoke-static {v1, v3}, Lׅ/i01;->B(Landroid/content/Context;I)V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_10

    .line 1727
    .line 1728
    .line 1729
    goto :goto_37

    .line 1730
    :catchall_10
    move-exception v0

    .line 1731
    move/from16 v3, v20

    .line 1732
    .line 1733
    goto/16 :goto_2b

    .line 1734
    .line 1735
    :cond_58
    :goto_37
    const/4 v9, 0x1

    .line 1736
    const/16 v11, 0xc

    .line 1737
    .line 1738
    goto :goto_3c

    .line 1739
    :pswitch_6
    move/from16 v20, v8

    .line 1740
    .line 1741
    const/16 v17, 0x0

    .line 1742
    .line 1743
    const/16 v19, 0x1

    .line 1744
    .line 1745
    if-eqz v24, :cond_59

    .line 1746
    .line 1747
    if-nez v15, :cond_59

    .line 1748
    .line 1749
    :try_start_14
    invoke-static {}, Lׅ/i01;->x()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_11

    .line 1750
    .line 1751
    .line 1752
    const/4 v4, 0x5

    .line 1753
    const/4 v9, 0x0

    .line 1754
    goto :goto_39

    .line 1755
    :catchall_11
    move-exception v0

    .line 1756
    move/from16 v3, v20

    .line 1757
    .line 1758
    move-wide/from16 v5, v31

    .line 1759
    .line 1760
    const/4 v2, 0x5

    .line 1761
    :goto_38
    const/4 v4, 0x0

    .line 1762
    goto/16 :goto_3f

    .line 1763
    .line 1764
    :cond_59
    :try_start_15
    sput-boolean v17, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->B:Z
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_13

    .line 1765
    .line 1766
    const/4 v4, 0x0

    .line 1767
    const/4 v9, 0x3

    .line 1768
    :goto_39
    if-eqz v20, :cond_5a

    .line 1769
    .line 1770
    const/4 v3, 0x3

    .line 1771
    :try_start_16
    invoke-static {v1, v3}, Lׅ/i01;->B(Landroid/content/Context;I)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_12

    .line 1772
    .line 1773
    .line 1774
    goto :goto_3a

    .line 1775
    :catchall_12
    move-exception v0

    .line 1776
    move v2, v4

    .line 1777
    move v4, v9

    .line 1778
    move/from16 v3, v20

    .line 1779
    .line 1780
    move-wide/from16 v5, v31

    .line 1781
    .line 1782
    goto/16 :goto_3f

    .line 1783
    .line 1784
    :cond_5a
    :goto_3a
    move v11, v4

    .line 1785
    goto :goto_3c

    .line 1786
    :catchall_13
    move-exception v0

    .line 1787
    move/from16 v3, v20

    .line 1788
    .line 1789
    goto/16 :goto_1c

    .line 1790
    .line 1791
    :pswitch_7
    move/from16 v20, v8

    .line 1792
    .line 1793
    const/16 v17, 0x0

    .line 1794
    .line 1795
    const/16 v19, 0x1

    .line 1796
    .line 1797
    if-eqz v24, :cond_5b

    .line 1798
    .line 1799
    if-nez v15, :cond_5b

    .line 1800
    .line 1801
    :try_start_17
    invoke-static {}, Lׅ/i01;->x()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_14

    .line 1802
    .line 1803
    .line 1804
    const/4 v4, 0x4

    .line 1805
    const/4 v9, 0x0

    .line 1806
    goto :goto_3b

    .line 1807
    :catchall_14
    move-exception v0

    .line 1808
    move/from16 v3, v20

    .line 1809
    .line 1810
    move-wide/from16 v5, v31

    .line 1811
    .line 1812
    const/4 v2, 0x4

    .line 1813
    goto :goto_38

    .line 1814
    :cond_5b
    :try_start_18
    sput-boolean v17, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->B:Z
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_13

    .line 1815
    .line 1816
    const/4 v4, 0x0

    .line 1817
    const/4 v9, 0x2

    .line 1818
    :goto_3b
    if-eqz v20, :cond_5a

    .line 1819
    .line 1820
    const/4 v2, 0x2

    .line 1821
    :try_start_19
    invoke-static {v1, v2}, Lׅ/i01;->B(Landroid/content/Context;I)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_12

    .line 1822
    .line 1823
    .line 1824
    goto :goto_3a

    .line 1825
    :goto_3c
    move v4, v9

    .line 1826
    move v2, v11

    .line 1827
    move/from16 v3, v20

    .line 1828
    .line 1829
    move-wide/from16 v5, v31

    .line 1830
    .line 1831
    goto :goto_41

    .line 1832
    :cond_5c
    move/from16 v20, v8

    .line 1833
    .line 1834
    move/from16 v0, v16

    .line 1835
    .line 1836
    const/4 v15, 0x1

    .line 1837
    const/16 v19, 0x1

    .line 1838
    .line 1839
    if-ne v0, v15, :cond_5f

    .line 1840
    .line 1841
    :try_start_1a
    sget-boolean v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->x:Z

    .line 1842
    .line 1843
    if-nez v0, :cond_5f

    .line 1844
    .line 1845
    if-eq v10, v5, :cond_5e

    .line 1846
    .line 1847
    if-eq v10, v4, :cond_5d

    .line 1848
    .line 1849
    goto :goto_3d

    .line 1850
    :cond_5d
    sput-boolean v15, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->x:Z

    .line 1851
    .line 1852
    const/16 v11, 0xc

    .line 1853
    .line 1854
    :goto_3d
    move v2, v11

    .line 1855
    move/from16 v3, v20

    .line 1856
    .line 1857
    move-wide/from16 v5, v31

    .line 1858
    .line 1859
    :goto_3e
    const/4 v4, 0x1

    .line 1860
    goto :goto_41

    .line 1861
    :cond_5e
    sput-boolean v15, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->x:Z
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_13

    .line 1862
    .line 1863
    move/from16 v3, v20

    .line 1864
    .line 1865
    move-wide/from16 v5, v31

    .line 1866
    .line 1867
    const/16 v2, 0xa

    .line 1868
    .line 1869
    goto :goto_3e

    .line 1870
    :cond_5f
    move-wide/from16 v5, v31

    .line 1871
    .line 1872
    goto :goto_40

    .line 1873
    :goto_3f
    invoke-static/range {v1 .. v6}, Lׅ/i01;->A(Landroid/content/Context;IZIJ)V

    .line 1874
    .line 1875
    .line 1876
    throw v0

    .line 1877
    :goto_40
    const/4 v2, 0x0

    .line 1878
    const/4 v4, 0x1

    .line 1879
    move-object/from16 v1, p0

    .line 1880
    .line 1881
    move/from16 v3, v20

    .line 1882
    .line 1883
    :goto_41
    invoke-static/range {v1 .. v6}, Lׅ/i01;->A(Landroid/content/Context;IZIJ)V

    .line 1884
    .line 1885
    .line 1886
    return-void

    .line 1887
    :pswitch_8
    invoke-static/range {p0 .. p0}, Lׅ/i01;->y(Landroid/content/Context;)V

    .line 1888
    .line 1889
    .line 1890
    invoke-static {}, Lׅ/i01;->x()V

    .line 1891
    .line 1892
    .line 1893
    sget-object v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->K:Lׅ/fd;

    .line 1894
    .line 1895
    const/4 v2, 0x2

    .line 1896
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 1897
    .line 1898
    .line 1899
    const/4 v15, 0x1

    .line 1900
    invoke-virtual {v0, v15}, Landroid/os/Handler;->removeMessages(I)V

    .line 1901
    .line 1902
    .line 1903
    const/4 v3, 0x3

    .line 1904
    invoke-virtual {v0, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 1905
    .line 1906
    .line 1907
    const/4 v1, 0x4

    .line 1908
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 1909
    .line 1910
    .line 1911
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 1912
    .line 1913
    .line 1914
    move-result-wide v0

    .line 1915
    sput-wide v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->X:J

    .line 1916
    .line 1917
    return-void

    .line 1918
    nop

    .line 1919
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
    .end packed-switch

    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    :pswitch_data_1
    .packed-switch 0x55
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    :pswitch_data_2
    .packed-switch 0x57
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch
.end method


# virtual methods
.method public final declared-synchronized А(Lcom/maxmpz/audioplayer/Application;)Landroid/content/ComponentName;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->К:Landroid/content/ComponentName;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Landroid/content/ComponentName;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-class v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, p1, v1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->К:Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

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
    monitor-exit p0

    .line 27
    return-object v0

    .line 28
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw p1
.end method
