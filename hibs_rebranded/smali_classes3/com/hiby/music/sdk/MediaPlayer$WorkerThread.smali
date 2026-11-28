.class Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;
.super Landroid/os/HandlerThread;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "WorkerThread"
.end annotation


# static fields
.field static final CHANGE_RENDER:I = 0x1

.field static final WORKER_THREAD_NAME:Ljava/lang/String; = "HibyMusicSdk-MediaPlayer"


# instance fields
.field private mHandler:Landroid/os/Handler;

.field protected mRunning:Z

.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    const-string p1, "HibyMusicSdk-MediaPlayer"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->mRunning:Z

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public firstRequestChangeRender(I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->requestChangeRender(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1000(Lcom/hiby/music/sdk/MediaPlayer;)Landroid/util/SparseArray;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->init()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 6

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v3, "unknow action : "

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget p1, p1, Landroid/os/Message;->what:I

    .line 21
    .line 22
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :cond_0
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 35
    .line 36
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1000(Lcom/hiby/music/sdk/MediaPlayer;)Landroid/util/SparseArray;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 47
    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v2, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v3, "render "

    .line 60
    .line 61
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p1, " not found"

    .line 68
    .line 69
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_4

    .line 80
    .line 81
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    new-instance v3, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v4, "request change render from "

    .line 91
    .line 92
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget-object v4, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 96
    .line 97
    invoke-static {v4}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v4}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v4, ":"

    .line 109
    .line 110
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget-object v5, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 114
    .line 115
    invoke-static {v5}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-virtual {v5}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v5, " to "

    .line 127
    .line 128
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 156
    .line 157
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    const/16 v4, 0xe3

    .line 162
    .line 163
    const/4 v5, 0x0

    .line 164
    if-eq v3, v4, :cond_3

    .line 165
    .line 166
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    const/16 v3, 0xe6

    .line 171
    .line 172
    if-ne v0, v3, :cond_2

    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_2
    const/4 v0, 0x0

    .line 176
    goto :goto_1

    .line 177
    :cond_3
    :goto_0
    const/4 v0, 0x1

    .line 178
    :goto_1
    invoke-static {v2, v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$1302(Lcom/hiby/music/sdk/MediaPlayer;Z)Z

    .line 179
    .line 180
    .line 181
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    const-string v2, "MediaPlayer native_pause"

    .line 186
    .line 187
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_pause()V

    .line 195
    .line 196
    .line 197
    const/16 v0, 0xdf

    .line 198
    .line 199
    if-ne p1, v0, :cond_5

    .line 200
    .line 201
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->isHibyAudioDevice()Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    const-wide/16 v2, 0x3e8

    .line 206
    .line 207
    if-eqz v0, :cond_4

    .line 208
    .line 209
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 210
    .line 211
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$1302(Lcom/hiby/music/sdk/MediaPlayer;Z)Z

    .line 212
    .line 213
    .line 214
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 215
    .line 216
    .line 217
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 218
    .line 219
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isBlueToothA2DPConnected()Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    if-eqz v0, :cond_5

    .line 224
    .line 225
    const-wide/16 v2, 0xbb8

    .line 226
    .line 227
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :catch_0
    move-exception v0

    .line 232
    goto :goto_2

    .line 233
    :cond_4
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 234
    .line 235
    .line 236
    goto :goto_3

    .line 237
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 238
    .line 239
    .line 240
    :cond_5
    :goto_3
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setOutputDevice(I)I

    .line 245
    .line 246
    .line 247
    move-result p1

    .line 248
    if-nez p1, :cond_6

    .line 249
    .line 250
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    invoke-virtual {p1}, Lcom/hiby/music/sdk/SmartAv;->native_flush()V

    .line 255
    .line 256
    .line 257
    :cond_6
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 258
    .line 259
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->notifyRenderInitCompleted()V

    .line 260
    .line 261
    .line 262
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 263
    .line 264
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 265
    .line 266
    .line 267
    move-result p1

    .line 268
    if-eqz p1, :cond_7

    .line 269
    .line 270
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    const-string v0, "MediaPlayer native_resume"

    .line 275
    .line 276
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    invoke-virtual {p1}, Lcom/hiby/music/sdk/SmartAv;->native_resume()V

    .line 284
    .line 285
    .line 286
    :cond_7
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 287
    .line 288
    invoke-static {p1, v5}, Lcom/hiby/music/sdk/MediaPlayer;->access$1302(Lcom/hiby/music/sdk/MediaPlayer;Z)Z

    .line 289
    .line 290
    .line 291
    :goto_4
    return v1
.end method

.method public onLooperPrepared()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/os/HandlerThread;->onLooperPrepared()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "Smart Worker onLooperPrepared."

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->mHandler:Landroid/os/Handler;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Landroid/os/Handler;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->mHandler:Landroid/os/Handler;

    .line 27
    .line 28
    :cond_0
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->mRunning:Z

    .line 30
    .line 31
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$3700(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    monitor-enter v0

    .line 38
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 39
    .line 40
    .line 41
    monitor-exit v0

    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    throw v1
.end method

.method public requestChangeRender(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-ne v0, p1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "change to same render : "

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p1, "->"

    .line 39
    .line 40
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->notifyRenderInitCompleted()V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->mHandler:Landroid/os/Handler;

    .line 70
    .line 71
    const/4 v1, 0x1

    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-virtual {v0, v1, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 78
    .line 79
    .line 80
    return-void
.end method
