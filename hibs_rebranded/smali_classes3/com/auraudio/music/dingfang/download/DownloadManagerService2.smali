.class public Lcom/auraudio/music/dingfang/download/DownloadManagerService2;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;,
        Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;,
        Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;,
        Lcom/auraudio/music/dingfang/download/DownloadManagerService2$InstanceHolder;,
        Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyRunnable;,
        Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadBinder;
    }
.end annotation


# static fields
.field private static mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;


# instance fields
.field private TAG:Ljava/lang/String;

.field private executorService:Ljava/util/concurrent/ExecutorService;

.field private mDownloadReceiver:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "DownloadManagerService2"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method private DoloadMusicFile(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;Ljava/io/File;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;->setShowRunningNotification(Z)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 3
    .line 4
    .line 5
    :try_start_0
    invoke-static {p2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->createParentDir(Ljava/io/File;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "mDownloadlFile   path     ------     "

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p2}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;->setDestinationUri(Landroid/net/Uri;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->enqueue(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;)J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    sget-object p1, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;

    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-interface {p1, v2, v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;->onStartDownload(Ljava/lang/String;J)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 67
    .line 68
    new-instance v2, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v3, "downId      ------     "

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catch_0
    move-exception p1

    .line 90
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->notifyClientDownloadCompletedFailed(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :goto_0
    return-void
.end method

.method private ReceiverDownLoadState(Landroid/content/Intent;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "com.auraudio.music.action.DOWNLOAD_COMPLETE"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-wide/16 v1, -0x1

    .line 12
    .line 13
    const-string v3, "extra_download_id"

    .line 14
    .line 15
    if-eqz v0, :cond_5

    .line 16
    .line 17
    invoke-virtual {p1, v3, v1, v2}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v2}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-static {v2, v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->queryDownloadStatus(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;J)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/4 v3, -0x1

    .line 38
    :try_start_0
    const-string v4, "extra_download_status"

    .line 39
    .line 40
    invoke-virtual {p1, v4, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 41
    .line 42
    .line 43
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    goto :goto_0

    .line 45
    :catch_0
    nop

    .line 46
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 47
    .line 48
    new-instance v4, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v5, "on download receiver     status   --> "

    .line 54
    .line 55
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-static {p1, v4}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    const/16 p1, 0x8

    .line 69
    .line 70
    const-string v4, "on download receiver     download complete"

    .line 71
    .line 72
    if-ne v2, p1, :cond_0

    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {p1, v4}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->notifyClientDownloadCompleted(J)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_0
    const/16 p1, 0x10

    .line 84
    .line 85
    const-string v5, "on download receiver     download Failed"

    .line 86
    .line 87
    if-ne v2, p1, :cond_2

    .line 88
    .line 89
    const/16 p1, 0x1e8

    .line 90
    .line 91
    if-ne v3, p1, :cond_1

    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 94
    .line 95
    const-string v2, "on download receiver     download failed, file already exists"

    .line 96
    .line 97
    invoke-static {p1, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->notifyClientDownloadCompleted(J)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 105
    .line 106
    invoke-static {p1, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 107
    .line 108
    .line 109
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->notifyClientDownloadCompletedFailed(J)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_2
    const/4 p1, 0x4

    .line 114
    if-ne v2, p1, :cond_3

    .line 115
    .line 116
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 117
    .line 118
    const-string v2, "on download receiver     download Pause"

    .line 119
    .line 120
    invoke-static {p1, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->notifyClientDownloadPause(J)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_3
    const/16 p1, 0xc8

    .line 128
    .line 129
    if-ne v2, p1, :cond_4

    .line 130
    .line 131
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 132
    .line 133
    invoke-static {p1, v4}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->notifyClientDownloadCompleted(J)V

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 141
    .line 142
    invoke-static {p1, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->notifyClientDownloadCompletedFailed(J)V

    .line 146
    .line 147
    .line 148
    :goto_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    new-instance v0, LH4/D;

    .line 153
    .line 154
    sget-object v1, LH4/D;->l:Ljava/lang/String;

    .line 155
    .line 156
    const/16 v2, 0x1d

    .line 157
    .line 158
    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_5
    const-string v0, "com.auraudio.music.action.DOWNLOAD_RETRY"

    .line 166
    .line 167
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_6

    .line 176
    .line 177
    invoke-virtual {p1, v3, v1, v2}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 178
    .line 179
    .line 180
    move-result-wide v0

    .line 181
    iget-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 182
    .line 183
    const-string v2, "on download receiver     download wainting to retry"

    .line 184
    .line 185
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-static {p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    long-to-int v1, v0

    .line 197
    int-to-long v0, v1

    .line 198
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->resumeDownloadForId(J)V

    .line 199
    .line 200
    .line 201
    :cond_6
    :goto_2
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;)Ljava/util/concurrent/ExecutorService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/ExecutorService;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->ReceiverDownLoadState(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->DoloadMusicFile(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;Ljava/io/File;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static callBackDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V
    .locals 11

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v4, p3

    .line 10
    move-object v5, p4

    .line 11
    move/from16 v6, p5

    .line 12
    .line 13
    move-wide/from16 v7, p6

    .line 14
    .line 15
    move/from16 v10, p8

    .line 16
    .line 17
    invoke-interface/range {v0 .. v10}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;->callBackDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZZ)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private checkHasRunningTask()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public static getInstance()Lcom/auraudio/music/dingfang/download/DownloadManagerService2;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$InstanceHolder;->access$300()Lcom/auraudio/music/dingfang/download/DownloadManagerService2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private notifyClientDownloadCompleted(J)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getAllWaitItem()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->notifyDoloadFinsh(J)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private notifyClientDownloadCompletedFailed(J)V
    .locals 1

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    move-result-object v0

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->queryPathForDownloadTask(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;J)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    .line 4
    :goto_0
    sget-object p2, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;

    invoke-interface {p2, p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;->onDownloadFiled(Ljava/lang/String;)V

    return-void
.end method

.method private notifyDoloadFinsh(J)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    new-array v1, v1, [J

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aput-wide p1, v1, v2

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;->setFilterById([J)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;

    .line 13
    .line 14
    .line 15
    new-instance p1, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-direct {p1, p2, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;-><init>(Landroid/content/ContentResolver;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->query(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Query;)Landroid/database/Cursor;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-eqz p2, :cond_1

    .line 45
    .line 46
    const-string p2, "local_uri"

    .line 47
    .line 48
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_0

    .line 61
    .line 62
    const-string v0, "hint"

    .line 63
    .line 64
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_0

    .line 77
    .line 78
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    :cond_0
    const-string v0, "title"

    .line 87
    .line 88
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    const-string p2, ""

    .line 100
    .line 101
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 102
    .line 103
    .line 104
    sget-object p1, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;

    .line 105
    .line 106
    invoke-interface {p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;->onDownloadCompleted(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method private registerDownloadCompleteReceiver()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadReceiver:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;-><init>(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadReceiver:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;

    .line 11
    .line 12
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "com.auraudio.music.action.DOWNLOAD_COMPLETE"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "com.auraudio.music.action.DOWNLOAD_RETRY"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object v2, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadReceiver:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;

    .line 36
    .line 37
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 41
    .line 42
    const-string v1, "DownloadReceiver  #####  register #####"

    .line 43
    .line 44
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private unregistDownloadCompleteReceiver()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadReceiver:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->checkHasRunningTask()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadReceiver:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadReceiver:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadReceiver;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 28
    .line 29
    const-string v1, "DownloadReceiver  #####  unregister #####"

    .line 30
    .line 31
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method


# virtual methods
.method public init()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->registerDownloadCompleteReceiver()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public notifyClientDownloadCompletedFailed(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;

    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;->onDownloadFiled(Ljava/lang/String;)V

    return-void
.end method

.method public notifyClientDownloadPause(J)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->queryPathForDownloadTask(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;J)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    :goto_0
    sget-object p2, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;

    .line 24
    .line 25
    invoke-interface {p2, p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;->onDownloadPause(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "onDestroy()---------"

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->unregistDownloadCompleteReceiver()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public pauseDownload(J)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->queryDownloadStatus(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;J)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, "pauseDownload  current status  -->"

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v1, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    const/4 v1, 0x2

    .line 40
    if-ne v0, v1, :cond_0

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const/4 v1, 0x1

    .line 55
    new-array v1, v1, [J

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    aput-wide p1, v1, v2

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->pauseDownload([J)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const/16 v1, 0x8

    .line 65
    .line 66
    if-ne v0, v1, :cond_1

    .line 67
    .line 68
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->notifyClientDownloadCompleted(J)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const/4 v1, 0x4

    .line 73
    if-ne v0, v1, :cond_2

    .line 74
    .line 75
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->resumeDownload(J)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->resumeDownload(J)V

    .line 80
    .line 81
    .line 82
    :goto_0
    return-void
.end method

.method public resumeDownload(J)V
    .locals 10

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->queryDownloadStatus(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;J)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, "resumeDownload downlId:"

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v3, "  current status  -->"

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 v1, 0x4

    .line 48
    if-ne v0, v1, :cond_2

    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadManager()Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->queryDownloadStartTime(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;J)J

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 67
    .line 68
    .line 69
    move-result-wide v2

    .line 70
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-static {v4}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getDownloadOverdueTime()J

    .line 79
    .line 80
    .line 81
    move-result-wide v4

    .line 82
    sub-long/2addr v2, v0

    .line 83
    const-string v0, "resume download "

    .line 84
    .line 85
    cmp-long v1, v2, v4

    .line 86
    .line 87
    if-gez v1, :cond_0

    .line 88
    .line 89
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-static {v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v1, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadClient;->resumeDownloadForIdImpl(J)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 101
    .line 102
    new-instance v2, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string p1, " -  Server no overdue , resume download"

    .line 114
    .line 115
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->TAG:Ljava/lang/String;

    .line 127
    .line 128
    new-instance v2, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v0, "  -  Server is overdue , start new download"

    .line 140
    .line 141
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForId(J)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-static {v1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 160
    .line 161
    .line 162
    sget-object v1, Lcom/auraudio/music/dingfang/download/DownloadClient;->mDownloadManager:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;

    .line 163
    .line 164
    const/4 v2, 0x1

    .line 165
    new-array v2, v2, [J

    .line 166
    .line 167
    const/4 v3, 0x0

    .line 168
    aput-wide p1, v2, v3

    .line 169
    .line 170
    invoke-virtual {v1, v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager;->remove([J)I

    .line 171
    .line 172
    .line 173
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 174
    .line 175
    if-eqz p1, :cond_1

    .line 176
    .line 177
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFile(Ljava/lang/String;)Z

    .line 184
    .line 185
    .line 186
    :cond_1
    invoke-virtual {v0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 187
    .line 188
    .line 189
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 190
    .line 191
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->musicName:Ljava/lang/String;

    .line 192
    .line 193
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->playUrl:Ljava/lang/String;

    .line 194
    .line 195
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->artists:Ljava/lang/String;

    .line 196
    .line 197
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->albumName:Ljava/lang/String;

    .line 198
    .line 199
    iget v6, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    .line 200
    .line 201
    iget-wide v7, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 202
    .line 203
    iget-boolean v9, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    .line 204
    .line 205
    invoke-static/range {v1 .. v9}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->callBackDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V

    .line 206
    .line 207
    .line 208
    goto :goto_0

    .line 209
    :cond_2
    const/16 v1, 0x10

    .line 210
    .line 211
    if-ne v0, v1, :cond_3

    .line 212
    .line 213
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForId(J)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    if-eqz p1, :cond_3

    .line 218
    .line 219
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    invoke-static {p2}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 228
    .line 229
    invoke-virtual {p2, p1}, Lcom/auraudio/music/dingfang/download/DownloadClient;->tryStartDownlaodForFailed(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    :cond_3
    :goto_0
    return-void
.end method

.method public setDownloadStartListener(Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;)V
    .locals 0

    .line 1
    sput-object p1, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->mDownloadStartListener:Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;

    .line 2
    .line 3
    return-void
.end method

.method public startDownload(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;Ljava/io/File;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :cond_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 26
    .line 27
    new-instance v1, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2$MyDownloadRunnable;-><init>(Lcom/auraudio/music/dingfang/download/DownloadManagerService2;Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;Ljava/io/File;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public startDownloadForUrl(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 18
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    .line 19
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    invoke-direct {v0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;-><init>(Landroid/net/Uri;)V

    .line 20
    new-instance p1, Ljava/io/File;

    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-static {p2, v1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->updateRealDownloadPath(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    invoke-static {}, Lh5/i;->e()Lh5/i;

    move-result-object v1

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lh5/i;->b(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 23
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p1

    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lh5/i;->e()Lh5/i;

    move-result-object v2

    invoke-virtual {v2}, Lh5/i;->g()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 25
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    move-object p1, v1

    .line 26
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-static {p2, v1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->updateDownloadPath(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->startDownload(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;Ljava/io/File;)V

    return-void
.end method

.method public startDownloadForUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    .line 2
    new-instance v0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    invoke-direct {v0, p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;-><init>(Landroid/net/Uri;)V

    if-eqz p4, :cond_0

    .line 3
    const-string p1, "date"

    invoke-virtual {v0, p1, p4}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;->addRequestHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 4
    const-string p1, "x-oss-security-token"

    invoke-virtual {v0, p1, p5}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;->addRequestHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 5
    const-string p1, "Authorization"

    invoke-virtual {v0, p1, p6}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;->addRequestHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 6
    const-string p1, "validatecode"

    invoke-virtual {v0, p1, p7}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;->addRequestHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    if-eqz p8, :cond_0

    .line 7
    const-string p1, "ssdss"

    invoke-virtual {v0, p1, p8}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;->addRequestHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;

    .line 8
    :cond_0
    new-instance p1, Ljava/io/File;

    invoke-static {p2, p3}, Lcom/auraudio/music/dingfang/download/DownloadQueryHelper;->getDownloadPathForDF(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    invoke-direct {p1, p4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 9
    const-string p4, ".HIBY_EXTENSION"

    const-string p5, ""

    invoke-virtual {p3, p4, p5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p3

    .line 10
    invoke-static {p3}, Lcom/auraudio/music/tools/Util;->getFileNameNoEx(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    .line 11
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p5

    invoke-static {p4, p5}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->updateRealDownloadPath(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-static {}, Lh5/i;->e()Lh5/i;

    move-result-object p4

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p5

    invoke-virtual {p4, p5}, Lh5/i;->b(Ljava/lang/String;)Z

    move-result p4

    if-nez p4, :cond_1

    .line 13
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p1

    .line 14
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lh5/i;->e()Lh5/i;

    move-result-object p5

    invoke-virtual {p5}, Lh5/i;->g()Ljava/lang/String;

    move-result-object p5

    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p5, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 15
    new-instance p4, Ljava/io/File;

    invoke-direct {p4, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    move-object p1, p4

    .line 16
    :cond_1
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p3

    invoke-static {p2, p3}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->updateDownloadPath(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadManagerService2;->startDownload(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadManager$Request;Ljava/io/File;)V

    return-void
.end method
