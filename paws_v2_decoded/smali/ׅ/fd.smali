.class public Lׅ/fd;
.super Landroid/os/Handler;
.source "_"


# instance fields
.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, Lׅ/fd;->В:I

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Looper;I)V
    .locals 0

    iput p2, p0, Lׅ/fd;->В:I

    packed-switch p2, :pswitch_data_0

    .line 4
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    return-void

    .line 6
    :pswitch_0
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    return-void

    .line 8
    :pswitch_1
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    return-void

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic constructor <init>(Landroid/os/Looper;IZ)V
    .locals 0

    .line 2
    iput p2, p0, Lׅ/fd;->В:I

    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Looper;Landroid/os/Handler$Callback;I)V
    .locals 0

    .line 3
    iput p3, p0, Lׅ/fd;->В:I

    invoke-direct {p0, p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    return-void
.end method


# virtual methods
.method public dispatchMessage(Landroid/os/Message;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/fd;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/os/Handler;->dispatchMessage(Landroid/os/Message;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget v0, p1, Landroid/os/Message;->sendingUid:I

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_4

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq v0, v1, :cond_3

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    if-eq v0, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    if-eq v0, v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x5

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/os/Message;->getCallback()Ljava/lang/Runnable;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 36
    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v2, "msg="

    .line 40
    .line 41
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_1
    invoke-virtual {p1}, Landroid/os/Message;->getCallback()Ljava/lang/Runnable;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lׅ/ez0;

    .line 60
    .line 61
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 62
    .line 63
    iget p1, p1, Landroid/os/Message;->what:I

    .line 64
    .line 65
    invoke-virtual {v0, p1, v1}, Lׅ/ez0;->Х(ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p1}, Landroid/os/Message;->getCallback()Ljava/lang/Runnable;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lׅ/ez0;

    .line 74
    .line 75
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 76
    .line 77
    iget p1, p1, Landroid/os/Message;->what:I

    .line 78
    .line 79
    invoke-virtual {v0, p1, v1}, Lׅ/ez0;->X(ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_3
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Landroid/os/Looper;->quitSafely()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Landroid/os/Looper;->quitSafely()V

    .line 96
    .line 97
    .line 98
    :goto_0
    return-void

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/fd;->В:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v2, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 15
    .line 16
    const-string v3, "null cannot be cast to non-null type android.content.Context"

    .line 17
    .line 18
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    move-object v4, v2

    .line 22
    check-cast v4, Landroid/content/Context;

    .line 23
    .line 24
    iget v2, v1, Landroid/os/Message;->arg1:I

    .line 25
    .line 26
    iget v3, v1, Landroid/os/Message;->arg2:I

    .line 27
    .line 28
    and-int/lit8 v5, v3, 0x7

    .line 29
    .line 30
    const/4 v7, 0x1

    .line 31
    if-ne v5, v7, :cond_0

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v5, 0x0

    .line 36
    :goto_0
    and-int/lit16 v8, v3, 0x100

    .line 37
    .line 38
    if-eqz v8, :cond_1

    .line 39
    .line 40
    const/4 v8, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v8, 0x0

    .line 43
    :goto_1
    and-int/lit16 v3, v3, 0x200

    .line 44
    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    const/4 v3, 0x1

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/4 v3, 0x0

    .line 50
    :goto_2
    iget v1, v1, Landroid/os/Message;->what:I

    .line 51
    .line 52
    const/16 v10, 0x58

    .line 53
    .line 54
    const/16 v11, 0x57

    .line 55
    .line 56
    const/16 v12, 0x7f

    .line 57
    .line 58
    const/16 v13, 0x7e

    .line 59
    .line 60
    const/16 v14, 0x55

    .line 61
    .line 62
    const/16 v15, 0x4f

    .line 63
    .line 64
    const/4 v6, 0x2

    .line 65
    const/4 v9, 0x4

    .line 66
    if-ne v1, v7, :cond_7

    .line 67
    .line 68
    if-eq v2, v15, :cond_6

    .line 69
    .line 70
    if-eq v2, v14, :cond_6

    .line 71
    .line 72
    if-eq v2, v11, :cond_5

    .line 73
    .line 74
    if-eq v2, v10, :cond_3

    .line 75
    .line 76
    if-eq v2, v13, :cond_6

    .line 77
    .line 78
    if-eq v2, v12, :cond_6

    .line 79
    .line 80
    sget-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 81
    .line 82
    invoke-static {}, Lׅ/i01;->x()V

    .line 83
    .line 84
    .line 85
    goto/16 :goto_9

    .line 86
    .line 87
    :cond_3
    const/4 v9, 0x7

    .line 88
    :cond_4
    :goto_3
    const/4 v1, 0x1

    .line 89
    :goto_4
    const/4 v5, 0x0

    .line 90
    goto/16 :goto_a

    .line 91
    .line 92
    :cond_5
    const/4 v9, 0x6

    .line 93
    goto :goto_3

    .line 94
    :cond_6
    const/4 v1, 0x2

    .line 95
    goto/16 :goto_a

    .line 96
    .line 97
    :cond_7
    if-ne v1, v6, :cond_e

    .line 98
    .line 99
    const-wide/16 v16, 0x3e8

    .line 100
    .line 101
    if-eq v2, v15, :cond_c

    .line 102
    .line 103
    if-eq v2, v14, :cond_c

    .line 104
    .line 105
    if-eq v2, v11, :cond_4

    .line 106
    .line 107
    if-eq v2, v10, :cond_b

    .line 108
    .line 109
    if-eq v2, v13, :cond_8

    .line 110
    .line 111
    if-eq v2, v12, :cond_c

    .line 112
    .line 113
    sget-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 114
    .line 115
    invoke-static {}, Lׅ/i01;->x()V

    .line 116
    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_8
    if-eqz v8, :cond_9

    .line 120
    .line 121
    if-eqz v3, :cond_9

    .line 122
    .line 123
    sget-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 124
    .line 125
    invoke-static {}, Lׅ/i01;->x()V

    .line 126
    .line 127
    .line 128
    const-string v1, "KEYCODE_MEDIA_PLAY"

    .line 129
    .line 130
    const-string v2, "IGNORED as isAvrcp && playing"

    .line 131
    .line 132
    const-string v3, "PSMediaButtonReceiver"

    .line 133
    .line 134
    invoke-static {v7, v3, v1, v2}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    :goto_5
    const/4 v1, 0x1

    .line 138
    const/4 v5, 0x0

    .line 139
    :goto_6
    const/4 v9, 0x0

    .line 140
    goto :goto_a

    .line 141
    :cond_9
    sget-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 142
    .line 143
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 144
    .line 145
    .line 146
    move-result-wide v1

    .line 147
    sget-wide v8, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->Х:J

    .line 148
    .line 149
    sub-long/2addr v1, v8

    .line 150
    cmp-long v3, v1, v16

    .line 151
    .line 152
    if-lez v3, :cond_a

    .line 153
    .line 154
    :goto_7
    const/4 v9, 0x1

    .line 155
    goto :goto_3

    .line 156
    :cond_a
    invoke-static {}, Lׅ/i01;->x()V

    .line 157
    .line 158
    .line 159
    :goto_8
    const/4 v9, 0x0

    .line 160
    goto :goto_3

    .line 161
    :cond_b
    const/4 v9, 0x5

    .line 162
    goto :goto_3

    .line 163
    :cond_c
    sget-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 164
    .line 165
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 166
    .line 167
    .line 168
    move-result-wide v1

    .line 169
    sget-wide v8, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->Х:J

    .line 170
    .line 171
    sub-long/2addr v1, v8

    .line 172
    cmp-long v3, v1, v16

    .line 173
    .line 174
    if-lez v3, :cond_d

    .line 175
    .line 176
    goto :goto_7

    .line 177
    :cond_d
    invoke-static {}, Lׅ/i01;->x()V

    .line 178
    .line 179
    .line 180
    goto :goto_8

    .line 181
    :cond_e
    const/4 v3, 0x3

    .line 182
    if-ne v1, v3, :cond_10

    .line 183
    .line 184
    if-eq v2, v15, :cond_4

    .line 185
    .line 186
    if-eq v2, v14, :cond_4

    .line 187
    .line 188
    if-eq v2, v13, :cond_f

    .line 189
    .line 190
    if-eq v2, v12, :cond_4

    .line 191
    .line 192
    sget-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 193
    .line 194
    invoke-static {}, Lׅ/i01;->x()V

    .line 195
    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_f
    const/4 v1, 0x2

    .line 199
    goto :goto_4

    .line 200
    :cond_10
    if-ne v1, v9, :cond_11

    .line 201
    .line 202
    sget-object v1, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 203
    .line 204
    invoke-static {v4, v2}, Lׅ/i01;->B(Landroid/content/Context;I)V

    .line 205
    .line 206
    .line 207
    goto :goto_c

    .line 208
    :cond_11
    :goto_9
    const/4 v1, 0x1

    .line 209
    goto :goto_6

    .line 210
    :goto_a
    if-eqz v9, :cond_13

    .line 211
    .line 212
    invoke-virtual {v0, v6}, Landroid/os/Handler;->removeMessages(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 216
    .line 217
    .line 218
    const/4 v3, 0x3

    .line 219
    invoke-virtual {v0, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 220
    .line 221
    .line 222
    sget-object v2, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 223
    .line 224
    if-eqz v5, :cond_12

    .line 225
    .line 226
    move v6, v1

    .line 227
    goto :goto_b

    .line 228
    :cond_12
    const/4 v6, 0x0

    .line 229
    :goto_b
    sget-wide v7, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->А:J

    .line 230
    .line 231
    move v5, v9

    .line 232
    const/4 v9, 0x0

    .line 233
    const-string v10, "PSMediaButtonReceiver"

    .line 234
    .line 235
    invoke-static/range {v4 .. v10}, Lׅ/i01;->X(Landroid/content/Context;IIJLandroid/os/Bundle;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-static {}, Lׅ/i01;->x()V

    .line 239
    .line 240
    .line 241
    :cond_13
    :goto_c
    return-void

    .line 242
    nop

    .line 243
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
