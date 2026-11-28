.class public Lcom/auraudio/music/tools/SmartPlayerApplication;
.super Lcom/activeandroid/app/Application;
.source "SourceFile"

# interfaces
.implements Landroidx/work/a$c;


# static fields
.field private static final BACKGROUND:I = 0x28

.field public static final BUGLY_APP_ID_APP:Ljava/lang/String; = "1103565891"

.field public static final BUGLY_APP_ID_N6:Ljava/lang/String; = "4c60ac4e92"

.field public static final BUGLY_APP_ID_R6:Ljava/lang/String; = "116d408219"

.field private static final COMPLETE:I = 0x50

.field public static DEBUG_LIBS:Z = false

.field private static final HA_DEVICE_TYPE_I5:I = 0x2

.field private static final HA_DEVICE_TYPE_N6MK2:I = 0x4

.field private static final HA_DEVICE_TYPE_PRO:I = 0x3

.field private static final HA_DEVICE_TYPE_SDK:I = 0x5

.field private static final HA_DEVICE_TYPE_UNKNOWN:I = -0x1

.field private static final HA_DEVICE_TYPE_X7:I = 0x1

.field private static final MODERATE:I = 0x3c

.field private static final RUNNING_CRITICAL:I = 0xf

.field private static final RUNNING_LOW:I = 0xa

.field private static final RUNNING_MODERATE:I = 0x5

.field private static final UI_HIDDEN:I = 0x14

.field static appContext:Landroid/content/Context;

.field private static instance:Lcom/auraudio/music/tools/SmartPlayerApplication;

.field public static isStart:Z

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private static mMaybeOpenRecentTaskWantRemoveHiBy:Z

.field private static mMmqStateService:Landroid/content/Intent;

.field private static mainHandler:Landroid/os/Handler;

.field private static musicPlayTimeOpenHelper:LH5/f;

.field private static musicRecordOpenHelper:LH5/h;


# instance fields
.field private mDefaultUncaughtExceptionhandler:Ljava/lang/Thread$UncaughtExceptionHandler;

.field private mediaBrowser:Landroid/media/browse/MediaBrowser;

.field public name:Ljava/lang/String;

.field public pw:Ljava/lang/String;

.field private restartHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

.field private final showToastRunnable:Ljava/lang/Runnable;

.field private toasts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    sput-boolean v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->DEBUG_LIBS:Z

    .line 14
    .line 15
    new-instance v0, Ljava/util/LinkedList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    sput-boolean v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mMaybeOpenRecentTaskWantRemoveHiBy:Z

    .line 24
    .line 25
    sput-boolean v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->isStart:Z

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/app/Application;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mDefaultUncaughtExceptionhandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/tools/o2;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/o2;-><init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 13
    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->toasts:Ljava/util/List;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/tools/SmartPlayerApplication$4;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/SmartPlayerApplication$4;-><init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->showToastRunnable:Ljava/lang/Runnable;

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/SmartPlayerApplication;Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->lambda$new$2(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/SmartPlayerApplication;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->toasts:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100()Landroid/os/Handler;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public static addActivity(Landroid/app/Activity;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    sput-boolean p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mMaybeOpenRecentTaskWantRemoveHiBy:Z

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic b(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->lambda$attachBaseContext$4(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic c(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->lambda$attachBaseContext$3(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static closeAllActivity()V
    .locals 4

    .line 1
    :try_start_0
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/app/Activity;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    instance-of v2, v1, Lcom/auraudio/music/Activity/Main3Activity;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    new-instance v2, Landroid/content/Intent;

    .line 26
    .line 27
    const-class v3, Lcom/auraudio/music/Activity/Main3Activity;

    .line 28
    .line 29
    invoke-direct {v2, v1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catch_0
    move-exception v0

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    :goto_1
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/List;->clear()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    :goto_3
    return-void
.end method

.method private static closeMobclickAgent()V
    .locals 0

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/tools/SmartPlayerApplication;)Lcom/auraudio/music/smartplayer/SmartPlayer;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->lambda$onCreate$0()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/tools/SmartPlayerApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->lambda$onCreate$1()V

    return-void
.end method

.method public static exit()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Landroid/app/Activity;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/app/Activity;->finish()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_4

    .line 28
    :catch_0
    move-exception v1

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    sget-object v1, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/List;->clear()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    :goto_1
    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_3

    .line 39
    :goto_2
    :try_start_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :goto_3
    return-void

    .line 44
    :goto_4
    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    .line 45
    .line 46
    .line 47
    throw v1
.end method

.method public static exitApp()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->isInit()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->y()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqFlagForSystemAudioManger(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->waiteClientDisconnect()V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->cancel()V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->record()V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lcom/auraudio/music/tools/FileTools;->recorderFilePath(Landroid/content/Context;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->getInstance()Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/RemoteConnectionNotificationTool;->cancelConnectionNotification(Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Lcom/auraudio/music/tools/FileTools;->recordFileLocation(Landroid/content/Context;)V

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->unregisterBroadcastReceiver()V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->quit()V

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->closeMobclickAgent()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->quit()V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_1

    .line 91
    .line 92
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->stopRaatService()Z

    .line 97
    .line 98
    .line 99
    :cond_1
    invoke-static {}, Lcom/auraudio/music/widget/x;->o()V

    .line 100
    .line 101
    .line 102
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0}, LJ4/p;->m()V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Lcom/auraudio/music/tools/StatisticTool;->recordTime()V

    .line 114
    .line 115
    .line 116
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, LZ6/n;->e0()V

    .line 121
    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/media/dlna/DlnaManager;->getInstance()Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dispose()V

    .line 128
    .line 129
    .line 130
    :cond_2
    invoke-static {}, Lcom/hiby/music/sdk/meta/MetaGetter;->getInstance()Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0}, Lcom/hiby/music/sdk/meta/MetaGetter;->dispose()V

    .line 135
    .line 136
    .line 137
    invoke-static {}, Lcom/auraudio/music/smartplayer/queue/Cooker;->getInstance()Lcom/auraudio/music/smartplayer/queue/Cooker;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/queue/Cooker;->dispose()V

    .line 142
    .line 143
    .line 144
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->dispose()V

    .line 149
    .line 150
    .line 151
    invoke-static {}, Lcom/auraudio/music/media/api/MediaServer;->getInstance()Lcom/auraudio/music/media/api/MediaServer;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/MediaServer;->stop()V

    .line 156
    .line 157
    .line 158
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->exit()V

    .line 159
    .line 160
    .line 161
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    .line 166
    .line 167
    .line 168
    return-void
.end method

.method public static finishMainActivity()V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/app/Activity;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    instance-of v2, v1, Lcom/auraudio/music/Activity/Main3Activity;

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception v0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v1, 0x0

    .line 32
    :goto_0
    if-eqz v1, :cond_2

    .line 33
    .line 34
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    :goto_2
    return-void
.end method

.method private fixBlueToothPermissions()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->clearBlueSetting(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static getAppContext()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->instance:Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getMusicPlayTimeOpenHelper()LH5/f;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->musicPlayTimeOpenHelper:LH5/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getMusicRecordOpenHelper()LH5/h;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->musicRecordOpenHelper:LH5/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getTopActivity()Landroid/app/Activity;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    add-int/lit8 v1, v1, -0x1

    .line 18
    .line 19
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/app/Activity;

    .line 24
    .line 25
    return-object v0
.end method

.method private init()V
    .locals 3

    .line 1
    invoke-static {p0}, LH5/h;->c(Landroid/content/Context;)LH5/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->musicRecordOpenHelper:LH5/h;

    .line 6
    .line 7
    new-instance v0, LH5/f;

    .line 8
    .line 9
    invoke-direct {v0, p0}, LH5/f;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->musicPlayTimeOpenHelper:LH5/f;

    .line 13
    .line 14
    const-string v0, "com.auraudio.music"

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const-string v0, "com.auraudio.music.n6"

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_0

    .line 37
    .line 38
    const-string v0, "com.auraudio.music.car"

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_0

    .line 49
    .line 50
    const-string v0, "com.auraudio.roon.cayin"

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_0

    .line 61
    .line 62
    const-string v0, "com.auraudio.roon.server"

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_0

    .line 73
    .line 74
    const-string v0, "com.auraudio.music.tv"

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_0

    .line 85
    .line 86
    const-string v0, "com.auraudio.music.launcher"

    .line 87
    .line 88
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-nez v0, :cond_0

    .line 97
    .line 98
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->logger:Lorg/apache/log4j/Logger;

    .line 99
    .line 100
    new-instance v1, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v2, "init : android.os.Process.killProcess(android.os.Process.myPid());"

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    .line 129
    .line 130
    .line 131
    :cond_0
    sget-boolean v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->DEBUG_LIBS:Z

    .line 132
    .line 133
    if-nez v0, :cond_5

    .line 134
    .line 135
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCar()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-nez v0, :cond_5

    .line 140
    .line 141
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsXiaopengCar()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_5

    .line 146
    .line 147
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_1

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_2

    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_3

    .line 166
    .line 167
    goto :goto_0

    .line 168
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {p0, v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getSignature(Ljava/lang/String;)I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    const v1, 0x1ab7c3e

    .line 177
    .line 178
    .line 179
    if-ne v0, v1, :cond_4

    .line 180
    .line 181
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkSupportDevicesWithR6Flavor()Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-nez v0, :cond_5

    .line 186
    .line 187
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_5

    .line 192
    .line 193
    :cond_4
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->logger:Lorg/apache/log4j/Logger;

    .line 194
    .line 195
    const-string v1, "init other : android.os.Process.killProcess(android.os.Process.myPid());"

    .line 196
    .line 197
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    :cond_5
    :goto_0
    return-void
.end method

.method private initDeviceId()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->initOnceAfterGetPermission(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static isStack(Ljava/lang/String;)Z
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-lez v1, :cond_2

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Ljava/lang/String;

    .line 57
    .line 58
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 59
    .line 60
    new-instance v3, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v4, "activityListName=="

    .line 66
    .line 67
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v4, "------ packageName=="

    .line 74
    .line 75
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_1

    .line 93
    .line 94
    const/4 p0, 0x1

    .line 95
    return p0

    .line 96
    :cond_2
    const/4 p0, 0x0

    .line 97
    return p0
.end method

.method public static isTopActivity(Landroid/app/Activity;)Z
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    sub-int/2addr v1, v2

    .line 17
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    return v2

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method private static synthetic lambda$attachBaseContext$3(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    sget-object p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    add-int/lit8 p1, p1, -0x1

    .line 8
    .line 9
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroid/app/Activity;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/auraudio/music/ui/fragment/H;->M3(Landroid/app/Activity;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static synthetic lambda$attachBaseContext$4(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartApp()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$attachBaseContext$5(Landroid/content/Context;Ljava/lang/Thread;Ljava/lang/Throwable;ZZ)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "thread: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, " ,exception: "

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v3, " ,isCrashInChoreographer: "

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v4, " ,isSafeMode:"

    .line 39
    .line 40
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-string v5, "Exceptionhandler"

    .line 51
    .line 52
    invoke-static {v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    const-class v0, Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 59
    .line 60
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    new-instance v5, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, p4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v5, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {v0, p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    const p1, 0x7f130081

    .line 109
    .line 110
    .line 111
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 112
    .line 113
    .line 114
    sget-object p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 115
    .line 116
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    if-nez p0, :cond_0

    .line 121
    .line 122
    new-instance p0, Landroid/app/AlertDialog$Builder;

    .line 123
    .line 124
    sget-object p2, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 125
    .line 126
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 127
    .line 128
    .line 129
    move-result p3

    .line 130
    add-int/lit8 p3, p3, -0x1

    .line 131
    .line 132
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    check-cast p2, Landroid/content/Context;

    .line 137
    .line 138
    invoke-direct {p0, p2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, p1}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    const p1, 0x7f1301bd

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, p1}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    new-instance p1, Lcom/auraudio/music/tools/m2;

    .line 153
    .line 154
    invoke-direct {p1}, Lcom/auraudio/music/tools/m2;-><init>()V

    .line 155
    .line 156
    .line 157
    const p2, 0x7f1301bc

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0, p2, p1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    new-instance p1, Lcom/auraudio/music/tools/n2;

    .line 165
    .line 166
    invoke-direct {p1}, Lcom/auraudio/music/tools/n2;-><init>()V

    .line 167
    .line 168
    .line 169
    const p2, 0x7f1301be

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0, p2, p1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 177
    .line 178
    .line 179
    :cond_0
    return-void
.end method

.method private synthetic lambda$new$2(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->waiteClientDisconnect()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->getInstance()Lcom/hiby/music/sdk/util/ExceptionWriteHelper;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0, p2}, Lcom/hiby/music/sdk/util/ExceptionWriteHelper;->saveCrashInfoFile(Landroid/content/Context;Ljava/lang/Throwable;)Z

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->record()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mDefaultUncaughtExceptionhandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {v0, p1, p2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private synthetic lambda$onCreate$0()Lcom/auraudio/music/smartplayer/SmartPlayer;
    .locals 1

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->reinit()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catchall_0
    move-exception v0

    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstanceWithoutCheckNull()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method private synthetic lambda$onCreate$1()V
    .locals 3

    .line 1
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "M500_MIKU"

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const-string v1, "M500_MIKU_4G"

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->n0(Z)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProHomeApp()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const-string v2, "black"

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-static {p0, v2}, Lcom/auraudio/music/skinloader/a;->r0(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->K()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_4

    .line 61
    .line 62
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-string v1, "device_theme"

    .line 69
    .line 70
    invoke-static {v0, v1}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, "miku"

    .line 75
    .line 76
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-nez v2, :cond_3

    .line 81
    .line 82
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_6

    .line 87
    .line 88
    :cond_3
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 89
    .line 90
    invoke-static {v0, v1}, Lcom/auraudio/music/skinloader/a;->r0(Landroid/content/Context;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_5

    .line 99
    .line 100
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {v1, p0, v0}, Lcom/auraudio/music/skinloader/a;->h(Landroid/content/Context;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_6

    .line 113
    .line 114
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->i(Landroid/content/Context;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_6

    .line 119
    .line 120
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v0, p0, v2}, Lcom/auraudio/music/skinloader/a;->h(Landroid/content/Context;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_6
    :goto_0
    return-void
.end method

.method public static popAllToMainActivity()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    add-int/lit8 v1, v1, -0x1

    .line 13
    .line 14
    :goto_0
    if-ltz v1, :cond_2

    .line 15
    .line 16
    sget-object v2, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroid/app/Activity;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    instance-of v3, v2, Lcom/auraudio/music/Activity/Main3Activity;

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-virtual {v2}, Landroid/app/Activity;->finish()V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    :cond_1
    add-int/lit8 v1, v1, -0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    :goto_1
    sget-object v1, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v1, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private regActivityLifecycleCallbacks()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/SmartPlayerApplication$3;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/SmartPlayerApplication$3;-><init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private registeUserSwitchReceiver()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "com.auraudio.music.START_USER_SWITCH_UI"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v2, 0x1a

    .line 14
    .line 15
    if-lt v1, v2, :cond_0

    .line 16
    .line 17
    new-instance v1, Lcom/auraudio/music/broadcast/UserSwitchReceiver;

    .line 18
    .line 19
    invoke-direct {v1}, Lcom/auraudio/music/broadcast/UserSwitchReceiver;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    invoke-static {p0, v1, v0, v2}, Lcom/auraudio/music/tools/l2;->a(Lcom/auraudio/music/tools/SmartPlayerApplication;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v1, Lcom/auraudio/music/broadcast/UserSwitchReceiver;

    .line 28
    .line 29
    invoke-direct {v1}, Lcom/auraudio/music/broadcast/UserSwitchReceiver;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method private reinit()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mediaBrowser:Landroid/media/browse/MediaBrowser;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/APPSettingTool;->init(Landroid/media/browse/MediaBrowser;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static removeActivity(Landroid/app/Activity;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_1

    .line 21
    .line 22
    sget-boolean p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mMaybeOpenRecentTaskWantRemoveHiBy:Z

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->waiteClientDisconnect()V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public static restartApp()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/StartActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const/high16 v1, 0x10000000

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->exitApp()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static runOnUiThread(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Landroid/os/Handler;

    .line 16
    .line 17
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 25
    .line 26
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method


# virtual methods
.method public attachBaseContext(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Application;->attachBaseContext(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sput-object p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->instance:Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 5
    .line 6
    return-void
.end method

.method public getMainHandler()Landroid/os/Handler;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/Handler;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 15
    .line 16
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 17
    .line 18
    return-object v0
.end method

.method public getSignature(Ljava/lang/String;)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x40

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_0
    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p1, p1, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 13
    .line 14
    aget-object p1, p1, v2

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/pm/Signature;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    :goto_0
    return v2
.end method

.method public getWorkManagerConfiguration()Landroidx/work/a;
    .locals 1

    .line 1
    new-instance v0, Landroidx/work/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/work/a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroidx/work/a$a;->a()Landroidx/work/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public isEmptyActivities()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Application;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreate()V
    .locals 6

    .line 1
    invoke-super {p0}, Lcom/activeandroid/app/Application;->onCreate()V

    .line 2
    .line 3
    .line 4
    sput-object p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->instance:Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 5
    .line 6
    sget-boolean v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->DEBUG_LIBS:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v0, "SmartPlayer"

    .line 11
    .line 12
    const-string v1, "DEBUG-SA"

    .line 13
    .line 14
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->registeUserSwitchReceiver()V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/tools/p2;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/p2;-><init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setInstanceImpl(Lcom/auraudio/music/smartplayer/SmartPlayer$IInstance;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "appMmqInternationalNormalabi"

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->setFlavorName(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v0, "APP"

    .line 34
    .line 35
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->setProductname(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "UMENG_CHANNEL"

    .line 39
    .line 40
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/Util;->getAppMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->setChannelMetaData(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 48
    .line 49
    new-instance v0, Lcom/auraudio/music/tools/SmartPlayerApplication$1;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/SmartPlayerApplication$1;-><init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByFunctionTool;->setInterceptor(Lcom/auraudio/music/tools/HiByFunctionTool$IInterceptor;)V

    .line 55
    .line 56
    .line 57
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 58
    .line 59
    const/16 v1, 0x15d3

    .line 60
    .line 61
    const-string v2, "4.3.11"

    .line 62
    .line 63
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/HiByFunctionTool;->init(Landroid/content/Context;ILjava/lang/String;)V

    .line 64
    .line 65
    .line 66
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setContext(Landroid/content/Context;)V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->appContext:Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {v0}, LF5/b;->u(Landroid/content/Context;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->isApkInDebug(Landroid/content/Context;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    sput-boolean v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->DEBUG_LIBS:Z

    .line 81
    .line 82
    invoke-static {}, Lcom/hiby/music/smartlink/tools/FunctionUtil;->getInstance()Lcom/hiby/music/smartlink/tools/FunctionUtil;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-boolean v1, Lcom/auraudio/music/tools/SmartPlayerApplication;->DEBUG_LIBS:Z

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/tools/FunctionUtil;->setAppDebugMode(Z)V

    .line 89
    .line 90
    .line 91
    invoke-direct {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->fixBlueToothPermissions()V

    .line 92
    .line 93
    .line 94
    invoke-direct {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->init()V

    .line 95
    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const-string v1, "isOpenDAP17CoverShowActivity"

    .line 102
    .line 103
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    const/4 v3, 0x0

    .line 108
    invoke-virtual {v0, v1, v3, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 109
    .line 110
    .line 111
    const-class v0, Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 112
    .line 113
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const-string v1, "##### Application start #####"

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-nez v0, :cond_1

    .line 127
    .line 128
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-static {v0}, Lw6/b;->g(Landroid/view/LayoutInflater;)V

    .line 133
    .line 134
    .line 135
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0, p0}, Lcom/auraudio/music/skinloader/a;->F(Landroid/content/Context;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    new-instance v1, Lcom/auraudio/music/tools/q2;

    .line 147
    .line 148
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/q2;-><init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V

    .line 149
    .line 150
    .line 151
    const-wide/16 v4, 0x1f4

    .line 152
    .line 153
    invoke-virtual {v0, v1, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_1
    invoke-static {v3}, Lcom/auraudio/music/skinloader/a;->Z(Z)V

    .line 158
    .line 159
    .line 160
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    sget-object v1, Lcom/auraudio/music/tools/Util;->HAS_READ_USER_AND_PRIMAEY_POLICY:Ljava/lang/String;

    .line 165
    .line 166
    invoke-virtual {v0, v1, p0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-nez v0, :cond_2

    .line 171
    .line 172
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProductAppRoonServer()Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-nez v0, :cond_2

    .line 177
    .line 178
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProductAppRoonCayin()Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-eqz v0, :cond_3

    .line 183
    .line 184
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mediaBrowser:Landroid/media/browse/MediaBrowser;

    .line 185
    .line 186
    invoke-static {v0}, Lcom/auraudio/music/tools/APPSettingTool;->init(Landroid/media/browse/MediaBrowser;)V

    .line 187
    .line 188
    .line 189
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initListenerSetting()V

    .line 190
    .line 191
    .line 192
    const/4 v0, 0x1

    .line 193
    sput-boolean v0, LG2/u;->b:Z

    .line 194
    .line 195
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iput-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->mDefaultUncaughtExceptionhandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 200
    .line 201
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartHandler:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 202
    .line 203
    invoke-static {v0}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 204
    .line 205
    .line 206
    new-instance v0, Lb4/b;

    .line 207
    .line 208
    invoke-direct {v0}, Lb4/b;-><init>()V

    .line 209
    .line 210
    .line 211
    new-instance v1, Lcom/auraudio/music/tools/SmartPlayerApplication$2;

    .line 212
    .line 213
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/SmartPlayerApplication$2;-><init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v0, v1}, Lb4/b;->e(Lb4/b$f;)Lb4/b;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 221
    .line 222
    .line 223
    new-instance v0, LB4/Q;

    .line 224
    .line 225
    invoke-direct {v0}, LB4/Q;-><init>()V

    .line 226
    .line 227
    .line 228
    invoke-static {v0}, LLa/a;->k0(Lra/g;)V

    .line 229
    .line 230
    .line 231
    invoke-static {}, Lcom/auraudio/music/smartplayer/queue/Cooker;->getInstance()Lcom/auraudio/music/smartplayer/queue/Cooker;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/queue/Cooker;->init()V

    .line 236
    .line 237
    .line 238
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->init()V

    .line 243
    .line 244
    .line 245
    invoke-direct {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->regActivityLifecycleCallbacks()V

    .line 246
    .line 247
    .line 248
    invoke-static {v3}, Lcom/activeandroid/ActiveAndroid;->setLoggingEnabled(Z)V

    .line 249
    .line 250
    .line 251
    return-void
.end method

.method public onTerminate()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "onTerminate: "

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->waiteClientDisconnect()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/activeandroid/app/Application;->onTerminate()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onTrimMemory(I)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/app/Application;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auraudio/music/tools/SmartPlayerApplication;->logger:Lorg/apache/log4j/Logger;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "12-19-log onTrimMemory: "

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/16 v0, 0x14

    .line 27
    .line 28
    if-ne p1, v0, :cond_0

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    sput-boolean p1, Lcom/auraudio/music/tools/SmartPlayerApplication;->mMaybeOpenRecentTaskWantRemoveHiBy:Z

    .line 32
    .line 33
    invoke-static {p1}, LJ4/p;->Q(Z)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public showToast(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->toasts:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "init : "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v0, "SmartPlayerApplication"

    .line 24
    .line 25
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    sget-object p1, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 29
    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 33
    .line 34
    .line 35
    :cond_0
    sget-object p1, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->showToastRunnable:Ljava/lang/Runnable;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 40
    .line 41
    .line 42
    sget-object p1, Lcom/auraudio/music/tools/SmartPlayerApplication;->mainHandler:Landroid/os/Handler;

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication;->showToastRunnable:Ljava/lang/Runnable;

    .line 45
    .line 46
    const-wide/16 v1, 0x7d0

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 49
    .line 50
    .line 51
    return-void
.end method
