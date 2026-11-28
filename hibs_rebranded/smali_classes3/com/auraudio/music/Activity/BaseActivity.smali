.class public Lcom/auraudio/music/Activity/BaseActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/BaseActivity$t;
    }
.end annotation


# static fields
.field public static final MSG_HIDE_VOL_WINDOW:I = 0x1

.field public static final MSG_UPDATE_VOL_WINDOW:I = 0x2

.field public static final SHOW_ADVERTISEMENT_AGAIN:I = 0x1e

.field private static final TAG:Ljava/lang/String; = "BaseActivity"

.field public static final WINDOWS_MANAGER_REQUEST_CODE:I = 0x457

.field private static final cueFileEncoding:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;

.field private static final logger:Lorg/apache/log4j/Logger;

.field public static runOnbackgroundTime:J


# instance fields
.field private builder:Landroid/app/Notification$Builder;

.field public darkStatus:Z

.field finalDownFile:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

.field protected isJustBackFromAudioPlayAct:Z

.field private isNeedUpdateStatus:Z

.field protected isTranslucentNavBar:Z

.field protected isTranslucentStatusBar:Z

.field private mBaseStateListener:Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;

.field private mConnectDialog:LP6/A;

.field private mContext:Landroid/content/Context;

.field private mDialog:LP6/A;

.field private mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

.field private mIsShowVolumeDialog:Z

.field protected mLoaddingDialog:Landroid/app/Dialog;

.field private mOrientation:I

.field private mTipDialog:LP6/A;

.field private mTvHomeButtonclickReceiver:Lcom/auraudio/music/broadcast/TvHomeButtonclickReceiver;

.field private mTvSDcardBroadCastReceiver:Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver;

.field private mVersionInfo:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

.field private mVolumeDialog:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

.field protected navbarColor:I

.field private onBackPressedCallback:Landroidx/activity/y;

.field private update_dialog:LP6/A;

.field private volumeAjustDialog:Lcom/auraudio/music/tools/VolumeAjustDialog;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Activity/BaseActivity;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/Activity/F0;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/auraudio/music/Activity/F0;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/auraudio/music/Activity/BaseActivity;->cueFileEncoding:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mIsShowVolumeDialog:Z

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->isNeedUpdateStatus:Z

    .line 11
    .line 12
    const/4 v1, -0x1

    .line 13
    iput v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->isTranslucentNavBar:Z

    .line 16
    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->isJustBackFromAudioPlayAct:Z

    .line 18
    .line 19
    new-instance v0, Lcom/auraudio/music/Activity/BaseActivity$q;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/BaseActivity$q;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mBaseStateListener:Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;

    .line 25
    .line 26
    return-void
.end method

.method public static synthetic E2(Lcom/auraudio/music/Activity/BaseActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->k3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic F2(Lcom/auraudio/music/Activity/BaseActivity;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->j3(Ljava/lang/String;Z)V

    return-void
.end method

.method public static synthetic G2(Lcom/auraudio/music/Activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->d3()V

    return-void
.end method

.method public static synthetic H2(Lcom/auraudio/music/Activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->e3()V

    return-void
.end method

.method public static synthetic I2(Lcom/auraudio/music/Activity/BaseActivity;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->l3(Landroid/content/Intent;)V

    return-void
.end method

.method public static synthetic J2(Ljava/io/File;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/BaseActivity;->m3(Ljava/io/File;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic K2(Lcom/auraudio/music/Activity/BaseActivity;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->h3(Landroid/content/Intent;)V

    return-void
.end method

.method public static synthetic L2(Lcom/auraudio/music/Activity/BaseActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->i3(Landroid/view/View;)V

    return-void
.end method

.method private R2(Ljava/lang/String;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    const-string v0, "com.auraudio.music.Activity.StartActivity"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v0, "***gqz "

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v0, "BaseActivity"

    .line 43
    .line 44
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string v0, "StartActivity"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_8

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string v0, "StartSecondActivity"

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_8

    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const-string v0, "GuideActivity"

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_2

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_2
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->isJustBackFromAudioPlayAct:Z

    .line 97
    .line 98
    if-eqz p1, :cond_3

    .line 99
    .line 100
    const/4 p1, 0x0

    .line 101
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->isJustBackFromAudioPlayAct:Z

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-nez p1, :cond_4

    .line 117
    .line 118
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_4

    .line 127
    .line 128
    return-void

    .line 129
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_5

    .line 134
    .line 135
    new-instance p1, Landroid/content/Intent;

    .line 136
    .line 137
    const-class v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 138
    .line 139
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_6

    .line 148
    .line 149
    new-instance p1, Landroid/content/Intent;

    .line 150
    .line 151
    const-class v0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 152
    .line 153
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_6
    new-instance p1, Landroid/content/Intent;

    .line 158
    .line 159
    const-class v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 160
    .line 161
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 162
    .line 163
    .line 164
    :goto_0
    invoke-static {p0}, Lcom/auraudio/music/tools/NavigationUtils;->isGestureNavigation(Landroid/content/Context;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-eqz v0, :cond_7

    .line 169
    .line 170
    new-instance v0, Landroid/os/Handler;

    .line 171
    .line 172
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 177
    .line 178
    .line 179
    new-instance v1, Lcom/auraudio/music/Activity/I0;

    .line 180
    .line 181
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/I0;-><init>(Lcom/auraudio/music/Activity/BaseActivity;Landroid/content/Intent;)V

    .line 182
    .line 183
    .line 184
    const-wide/16 v2, 0x64

    .line 185
    .line 186
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 187
    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_7
    const/4 v0, 0x7

    .line 191
    invoke-virtual {p0, p1, v0}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 192
    .line 193
    .line 194
    :goto_1
    const p1, 0x7f01000f

    .line 195
    .line 196
    .line 197
    const v0, 0x7f01002a

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 201
    .line 202
    .line 203
    const/4 p1, 0x1

    .line 204
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->isJustBackFromAudioPlayAct:Z

    .line 205
    .line 206
    :cond_8
    :goto_2
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->Q2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->P2(Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Activity/BaseActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->N2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mDialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$402(Lcom/auraudio/music/Activity/BaseActivity;LP6/A;)LP6/A;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mDialog:LP6/A;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->W2(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;Ljava/io/File;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Activity/BaseActivity;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Activity/BaseActivity;Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->r3(Landroid/content/Context;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getTopPackage(Landroid/content/Context;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v4

    .line 5
    const-string v0, "usagestats"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    move-object v0, p0

    .line 12
    check-cast v0, Landroid/app/usage/UsageStatsManager;

    .line 13
    .line 14
    const-wide/16 v1, 0x3e8

    .line 15
    .line 16
    sub-long v2, v4, v1

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    invoke-virtual/range {v0 .. v5}, Landroid/app/usage/UsageStatsManager;->queryUsageStats(IJJ)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v0, Lcom/auraudio/music/Activity/BaseActivity$g;

    .line 33
    .line 34
    invoke-direct {v0}, Lcom/auraudio/music/Activity/BaseActivity$g;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-static {p0, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Landroid/app/usage/UsageStats;

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/app/usage/UsageStats;->getPackageName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :cond_1
    :goto_0
    const-string p0, ""

    .line 53
    .line 54
    return-object p0
.end method

.method public static hasPermissionUsage(Landroid/content/Context;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "appops"

    .line 16
    .line 17
    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Landroid/app/AppOpsManager;

    .line 22
    .line 23
    const-string v2, "android:get_usage_stats"

    .line 24
    .line 25
    iget v4, v1, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 26
    .line 27
    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p0, v2, v4, v1}, Landroid/app/AppOpsManager;->checkOpNoThrow(Ljava/lang/String;ILjava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    :goto_0
    return v0

    .line 38
    :catch_0
    move-exception p0

    .line 39
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    return v0
.end method

.method public static synthetic m3(Ljava/io/File;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, LX4/a;->d()LX4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, LX4/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, ".cue"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    return-object v0

    .line 36
    :catch_0
    move-exception v1

    .line 37
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0}, Lvd/g;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    const-string v1, "ISO8859_1"

    .line 49
    .line 50
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_1
    return-object v0
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static startToGetUsagePermission(Lcom/auraudio/music/Activity/BaseActivity;)V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.settings.USAGE_ACCESS_SETTINGS"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public $(I)Landroid/view/View;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Landroid/view/View;",
            ">(I)TV;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final M2()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/BaseActivity$r;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/BaseActivity$r;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final N2(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_2

    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/Activity/G0;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/G0;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 35
    .line 36
    new-instance v0, Lcom/auraudio/music/Activity/H0;

    .line 37
    .line 38
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/H0;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    return-void
.end method

.method public final O2()V
    .locals 0

    .line 1
    return-void
.end method

.method public final P2(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->volumeAjustDialog:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/tools/VolumeAjustDialog;->isShowDialog()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 24
    .line 25
    new-instance v2, Lcom/auraudio/music/Activity/BaseActivity$m;

    .line 26
    .line 27
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/Activity/BaseActivity$m;-><init>(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 35
    .line 36
    new-instance v2, Lcom/auraudio/music/Activity/BaseActivity$n;

    .line 37
    .line 38
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/Activity/BaseActivity$n;-><init>(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 42
    .line 43
    .line 44
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 45
    .line 46
    const-wide/16 v2, 0xfa0

    .line 47
    .line 48
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final Q2()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->disconnect()Z

    .line 6
    .line 7
    .line 8
    new-instance v0, Landroid/content/Intent;

    .line 9
    .line 10
    sget-object v1, LP6/F1;->L:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final S2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final T2()V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->setCustomDensity(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final U2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mVolumeDialog:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mIsShowVolumeDialog:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mVolumeDialog:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final V2()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public final W2(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;Ljava/io/File;)Z
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    :try_start_0
    invoke-static {p2}, Lcom/auraudio/music/online/o;->c(Ljava/io/File;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getMd5Code()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result p1
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :catch_0
    move-exception p1

    .line 30
    goto :goto_0

    .line 31
    :catch_1
    move-exception p1

    .line 32
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 36
    .line 37
    .line 38
    :cond_1
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method public final X2(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local entitlement always granted
    const/4 v0, 0x1
    return v0
.end method

.method public final Y2()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/16 v2, 0xe3

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->c3()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacVolumeLockFormOnline()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    :cond_0
    return v3

    .line 35
    :cond_1
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/16 v2, 0xe6

    .line 40
    .line 41
    if-ne v1, v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isVolCtrlEnable()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    return v3

    .line 50
    :cond_2
    const/4 v0, 0x0

    .line 51
    return v0
.end method

.method public final Z2()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    .line 10
    .line 11
    and-int/lit8 v0, v0, 0x30

    .line 12
    .line 13
    const/16 v1, 0x20

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public final a3()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    instance-of v0, p0, Lcom/auraudio/music/Activity/Main3Activity;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    instance-of v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    instance-of v0, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    :cond_0
    const/4 v2, 0x1

    .line 27
    :cond_1
    return v2
.end method

.method public adapterMusicChannelTips()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->isLogin()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_3

    .line 17
    .line 18
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->X2(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->b3(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_3

    .line 52
    .line 53
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/Util;->HIFI_SOURCE:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->q3(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/Util;->HIFI_SOURCE:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->X2(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->b3(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->q3(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    :goto_0
    return-void
.end method

.method public final b3(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local entitlement always granted
    const/4 v0, 0x1
    return v0
.end method

.method public final c3()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacDsdVolumeLock()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->currentRender()Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;->currentOutputFormat()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq v1, v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq v1, v0, :cond_0

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-ne v1, v0, :cond_1

    .line 31
    .line 32
    :cond_0
    const/4 v0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    :goto_0
    return v0
.end method

.method public changeScreenShow()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mOrientation:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, -0x1

    .line 12
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 24
    .line 25
    iput v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mOrientation:I

    .line 26
    .line 27
    return-void
.end method

.method public checkAutoUpdateVersion()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isAutoUpdate()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/BaseActivity$f;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/BaseActivity$f;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "5587"

    .line 18
    .line 19
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->checkAutoUpdateVersion(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/tools/StatisticTool;->addDeviceInfo()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final synthetic d3()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->s3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public disableImmersiveMode()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public dismissLoaddingDialog()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->V2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mLoaddingDialog:Landroid/app/Dialog;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mLoaddingDialog:Landroid/app/Dialog;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    :try_start_0
    instance-of v0, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager;->getInstance()Lcom/auraudio/music/tools/TeenModeManager;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/tools/TeenModeManager;->consume()V

    .line 15
    .line 16
    .line 17
    goto :goto_2

    .line 18
    :catch_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/app/Activity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 21
    .line 22
    .line 23
    move-result p1
    :try_end_0
    .catch Lcom/auraudio/music/tools/TeenModeManager$OverException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/auraudio/music/tools/TeenModeManager$TimeRangeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/auraudio/music/tools/TeenModeManager$TeenModeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    return p1

    .line 25
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    goto :goto_2

    .line 29
    :catch_1
    const v0, 0x7f1306b0

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->F3(Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :catch_2
    const v0, 0x7f1306ac

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->F3(Landroid/content/Context;)V

    .line 54
    .line 55
    .line 56
    :goto_2
    :try_start_1
    invoke-super {p0, p1}, Landroid/app/Activity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 57
    .line 58
    .line 59
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    return p1

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    return p1
.end method

.method public final synthetic e3()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->S2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public enableImmersiveMode(Z)V
    .locals 1

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/SystemBarCompat;->enableImmersiveNavigationBar(Landroid/app/Activity;Z)V

    .line 2
    .line 3
    .line 4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v0, 0x1e

    .line 7
    .line 8
    if-lt p1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-static {p1, v0}, Landroidx/core/view/S0;->c(Landroid/view/Window;Z)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/16 v0, 0x700

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method

.method public final synthetic f3()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->p3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic g3(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/Activity/z0;->a()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {}, Landroidx/core/view/W1;->a()I

    .line 6
    .line 7
    .line 8
    const v0, 0x1020002

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-static {p2, p1}, Landroidx/core/view/N1;->a(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, Landroidx/appcompat/widget/l0;->a(Landroid/graphics/Insets;)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {p2, p1}, Landroidx/core/view/N1;->a(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v2}, Landroidx/appcompat/widget/n0;->a(Landroid/graphics/Insets;)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-static {p2, p1}, Landroidx/core/view/N1;->a(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Landroidx/appcompat/widget/o0;->a(Landroid/graphics/Insets;)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-virtual {v0, v1, v3, v2, p1}, Landroid/view/View;->setPadding(IIII)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-object p2
.end method

.method public getColorMethods(I)I
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getColor(I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :catch_0
    move-exception v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->B()LC6/b;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0, p1}, LC6/b;->g(I)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1

    .line 41
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getColor(I)I

    .line 46
    .line 47
    .line 48
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    return p1

    .line 50
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getColor(I)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    return p1
.end method

.method public getHandler()Landroid/os/Handler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNavbarColor()I
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0603c6

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const v0, 0x7f0603d6

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 25
    .line 26
    :goto_0
    iget v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 27
    .line 28
    return v0
.end method

.method public getResources()Landroid/content/res/Resources;
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, v0, p0}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/res/Resources;Landroid/content/Context;)Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final synthetic h3(Landroid/content/Intent;)V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public hideVolWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->volumeAjustDialog:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/VolumeAjustDialog;->dismissDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic i3(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public initDebugModeTips(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isIsReadMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isDfDebugConfig()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const-string v2, "\n"

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const-string v1, "HiFi\u97f3\u4e50\uff1a\u6d4b\u8bd5\u6a21\u5f0f"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isSonyTestMode()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const-string v1, "\u7d22\u5c3c\u7cbe\u9009\uff1a\u6d4b\u8bd5\u6a21\u5f0f"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isServerDebugMode()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    const-string v1, "\u8d26\u53f7\u7cfb\u7edf\uff1a\u6d4b\u8bd5\u6a21\u5f0f"

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isPayDebugMode()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    const-string v1, "\u652f\u4ed8\u7cfb\u7edf\uff1a\u6d4b\u8bd5\u6a21\u5f0f"

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_4

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const/4 v1, 0x1

    .line 85
    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 90
    .line 91
    .line 92
    :cond_4
    return-void
.end method

.method public initLanguageSetting(Landroid/content/res/Configuration;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/LanguageTool;->getInstance()Lcom/auraudio/music/tools/LanguageTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/LanguageTool;->getAppLanguageLocale()Ljava/util/Locale;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v2, 0x18

    .line 12
    .line 13
    if-lt v1, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iput-object v0, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 20
    .line 21
    :goto_0
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, p1, v1}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public isShowAdvertisement()V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-wide v2, Lcom/auraudio/music/Activity/BaseActivity;->runOnbackgroundTime:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x3e8

    .line 9
    .line 10
    div-long/2addr v0, v2

    .line 11
    const-wide/16 v2, 0x3c

    .line 12
    .line 13
    div-long/2addr v0, v2

    .line 14
    long-to-int v1, v0

    .line 15
    const/16 v0, 0x1e

    .line 16
    .line 17
    if-lt v1, v0, :cond_0

    .line 18
    .line 19
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getFile(Landroid/content/Context;)Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    const-class v1, Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 28
    .line 29
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "gotofinish"

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 39
    .line 40
    .line 41
    const-wide/16 v0, 0x0

    .line 42
    .line 43
    sput-wide v0, Lcom/auraudio/music/Activity/BaseActivity;->runOnbackgroundTime:J

    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public isTranslucentNavBar()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->isTranslucentNavBar:Z

    .line 2
    .line 3
    return v0
.end method

.method public final synthetic j3(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mLoaddingDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mLoaddingDialog:Landroid/app/Dialog;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mLoaddingDialog:Landroid/app/Dialog;

    .line 12
    .line 13
    const v1, 0x7f0a08e6

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/widget/TextView;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mLoaddingDialog:Landroid/app/Dialog;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mLoaddingDialog:Landroid/app/Dialog;

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_2

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mLoaddingDialog:Landroid/app/Dialog;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
.end method

.method public final synthetic k3(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v2, "UpdateNotNow"

    .line 15
    .line 16
    invoke-virtual {p1, v2, v0, v1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic l3(Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final n3()V
    .locals 2

    .line 1
    invoke-static {}, LE6/b;->h()LE6/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LE6/b;->E()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lr5/z;->K()Lr5/z;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lr5/z;->I()Landroid/app/Activity;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-ne v1, p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lr5/z;->U()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final o3()V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/BaseActivity;->hasPermissionUsage(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/auraudio/music/Activity/BaseActivity;->startToGetUsagePermission(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    :try_start_0
    invoke-static {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getTopPackage(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    sput-wide v0, Lcom/auraudio/music/Activity/BaseActivity;->runOnbackgroundTime:J

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-wide/16 v0, 0x0

    .line 37
    .line 38
    sput-wide v0, Lcom/auraudio/music/Activity/BaseActivity;->runOnbackgroundTime:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/FragmentActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x4b1

    .line 5
    .line 6
    if-ne p1, p2, :cond_0

    .line 7
    .line 8
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 p2, 0x1a

    .line 11
    .line 12
    if-lt p1, p2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/Activity/B0;->a(Landroid/content/pm/PackageManager;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mVersionInfo:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getVersionNumber()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string p2, "4.3.11"

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    new-instance p1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string p2, "update"

    .line 46
    .line 47
    invoke-virtual {p0, p2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object p2, p0, Lcom/auraudio/music/Activity/BaseActivity;->mVersionInfo:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 59
    .line 60
    invoke-virtual {p2}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getVersionNumber()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p2, ".apk"

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance p2, Ljava/io/File;

    .line 77
    .line 78
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mVersionInfo:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 82
    .line 83
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->W2(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;Ljava/io/File;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_1

    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mContext:Landroid/content/Context;

    .line 90
    .line 91
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/Util;->installApk(Landroid/content/Context;Ljava/io/File;)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    const/4 p2, 0x7

    .line 96
    if-ne p1, p2, :cond_1

    .line 97
    .line 98
    const/4 p1, 0x0

    .line 99
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->isJustBackFromAudioPlayAct:Z

    .line 100
    .line 101
    :cond_1
    :goto_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->Z2()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Lcom/auraudio/music/skinloader/a;->e(Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->isNeedUpdateStatus:Z

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->updateStatusBar(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    if-eqz p1, :cond_1

    .line 25
    .line 26
    const/high16 v1, -0x1000000

    .line 27
    .line 28
    :cond_1
    xor-int/lit8 p1, p1, 0x1

    .line 29
    .line 30
    invoke-static {p0, v1, p1}, Lcom/auraudio/music/tools/SystemBarCompat;->setNavigationBarColorCompat(Landroid/app/Activity;IZ)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->T2()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lw6/b;->f(Landroid/app/Activity;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    iput-object p0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->updateStatusBar(Z)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->addActivity(Landroid/app/Activity;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mBaseStateListener:Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerBaseStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;)V

    .line 26
    .line 27
    .line 28
    new-instance p1, Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 29
    .line 30
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/BaseActivity$t;-><init>(Landroid/app/Activity;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->volumeAjustDialog:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 36
    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    new-instance p1, Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 40
    .line 41
    invoke-direct {p1}, Lcom/auraudio/music/tools/VolumeAjustDialog;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->volumeAjustDialog:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 45
    .line 46
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 55
    .line 56
    iput p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mOrientation:I

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->setHibylinkScreenshow()V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HibyPayTool;->dismissPayDialog()V

    .line 66
    .line 67
    .line 68
    new-instance p1, Lcom/auraudio/music/Activity/BaseActivity$k;

    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/Activity/BaseActivity$k;-><init>(Lcom/auraudio/music/Activity/BaseActivity;Z)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->onBackPressedCallback:Landroidx/activity/y;

    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->getOnBackPressedDispatcher()Landroidx/activity/OnBackPressedDispatcher;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->onBackPressedCallback:Landroidx/activity/y;

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroidx/activity/OnBackPressedDispatcher;->h(Landroidx/activity/y;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->removeActivity(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mBaseStateListener:Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterBaseStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->n3()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->cancelErrorDialog()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, LN6/I;->H()V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getInstance()Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->onActivityPaused()V

    .line 35
    .line 36
    .line 37
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    new-instance v0, Ljava/lang/Exception;

    .line 47
    .line 48
    const-string v1, "###onDestroy###"

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/TipsEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 23
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/event/TipsEvent;->msg:Ljava/lang/String;

    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->a3()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "mobileNetwork"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playOrPause(Z)Z

    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    move-result-object v0

    new-instance v2, Lcom/auraudio/music/Activity/BaseActivity$s;

    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/BaseActivity$s;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    invoke-virtual {v0, p0, v2, v1}, Lcom/auraudio/music/tools/SettingItemTool;->showMobileDataTips(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;Z)V

    goto/16 :goto_0

    .line 5
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "sonyMember"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;->getIndex()I

    move-result v2

    if-le v1, v2, :cond_5

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;->getIndex()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    new-instance v2, Lcom/auraudio/music/Activity/BaseActivity$a;

    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/BaseActivity$a;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    invoke-virtual {v1, p0, v0, v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->J(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    goto :goto_0

    .line 10
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "networkError"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 11
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->Q(Landroid/content/Context;)V

    goto :goto_0

    .line 12
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "loginError"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 13
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->N(Landroid/content/Context;)V

    goto :goto_0

    .line 14
    :cond_4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "playError"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    const v0, 0x7f130517

    .line 16
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 17
    :cond_5
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public onEvent(Ln5/i;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUACRenderEnable()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 19
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v0

    invoke-virtual {p1}, Ln5/i;->b()Landroid/hardware/usb/UsbDevice;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->connectUsbUac(Landroid/hardware/usb/UsbDevice;)V

    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    const-string v1, "usb_audio_tip"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->t3()V

    .line 22
    :cond_1
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 4

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    const v1, 0x7f1303ff

    .line 4
    .line 5
    .line 6
    const-string v2, "JNIManager.Receive.Volume.Change"

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne p1, v0, :cond_2

    .line 10
    .line 11
    new-instance v0, Landroid/content/Intent;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->hasVolCtrl()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    instance-of p1, v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->Y2()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    invoke-static {p0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 53
    .line 54
    .line 55
    return v3

    .line 56
    :cond_0
    const/4 p1, 0x0

    .line 57
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->onVolKeyDown(ZLcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 58
    .line 59
    .line 60
    return v3

    .line 61
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mIsShowVolumeDialog:Z

    .line 62
    .line 63
    if-eqz v0, :cond_8

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mVolumeDialog:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k()V

    .line 68
    .line 69
    .line 70
    return v3

    .line 71
    :cond_2
    const/16 v0, 0x18

    .line 72
    .line 73
    if-ne p1, v0, :cond_5

    .line 74
    .line 75
    new-instance v0, Landroid/content/Intent;

    .line 76
    .line 77
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 81
    .line 82
    .line 83
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v2, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 88
    .line 89
    .line 90
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->hasVolCtrl()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_4

    .line 105
    .line 106
    instance-of p1, v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 107
    .line 108
    if-eqz p1, :cond_3

    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->Y2()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_3

    .line 115
    .line 116
    invoke-static {p0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 117
    .line 118
    .line 119
    return v3

    .line 120
    :cond_3
    invoke-virtual {p0, v3, v0}, Lcom/auraudio/music/Activity/BaseActivity;->onVolKeyDown(ZLcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 121
    .line 122
    .line 123
    return v3

    .line 124
    :cond_4
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mIsShowVolumeDialog:Z

    .line 125
    .line 126
    if-eqz v0, :cond_8

    .line 127
    .line 128
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mVolumeDialog:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k()V

    .line 131
    .line 132
    .line 133
    return v3

    .line 134
    :cond_5
    const/4 v0, 0x4

    .line 135
    if-ne p1, v0, :cond_6

    .line 136
    .line 137
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_8

    .line 146
    .line 147
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 152
    .line 153
    .line 154
    return v3

    .line 155
    :cond_6
    const/16 v0, 0x52

    .line 156
    .line 157
    if-ne p1, v0, :cond_8

    .line 158
    .line 159
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_8

    .line 164
    .line 165
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_7

    .line 174
    .line 175
    new-instance v0, Landroid/content/Intent;

    .line 176
    .line 177
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 178
    .line 179
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 183
    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mContext:Landroid/content/Context;

    .line 187
    .line 188
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    const v2, 0x7f1307b4

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    :cond_8
    :goto_0
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/AppCompatActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    return p1
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LN6/I;->k0()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onPause()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SettingItemTool;->closeDialog()V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    new-instance v0, Ljava/lang/Exception;

    .line 25
    .line 26
    const-string v1, "###onPause###"

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->U2()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->O2()V

    .line 5
    .line 6
    .line 7
    sget-wide v0, Lcom/auraudio/music/Activity/BaseActivity;->runOnbackgroundTime:J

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
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->isShowAdvertisement()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getInstance()Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->setActivity(Landroid/app/Activity;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/ErrorPlay;->init(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Lcom/auraudio/music/Activity/BaseActivity;->cueFileEncoding:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setCueFileEncoding(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;)V

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->M2()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setEnsureDialog(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, LE6/b;->h()LE6/b;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, p0}, LE6/b;->F(Landroid/app/Activity;)LE6/b;

    .line 64
    .line 65
    .line 66
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

    .line 67
    .line 68
    .line 69
    invoke-static {p0}, Lr5/z;->L(Landroid/app/Activity;)Lr5/z;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Lr5/z;->N()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_1

    .line 78
    .line 79
    invoke-virtual {v0}, Lr5/z;->h0()V

    .line 80
    .line 81
    .line 82
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->isNeedUpdateStatus:Z

    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    if-eqz v0, :cond_2

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->updateStatusBar(Z)V

    .line 88
    .line 89
    .line 90
    :cond_2
    invoke-static {}, LN6/I;->F()LN6/I;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, LN6/I;->H()V

    .line 95
    .line 96
    .line 97
    :try_start_0
    instance-of v0, p0, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;

    .line 98
    .line 99
    if-nez v0, :cond_4

    .line 100
    .line 101
    instance-of v0, p0, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;

    .line 102
    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager;->getInstance()Lcom/auraudio/music/tools/TeenModeManager;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Lcom/auraudio/music/tools/TeenModeManager;->consume()V
    :try_end_0
    .catch Lcom/auraudio/music/tools/TeenModeManager$OverException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/auraudio/music/tools/TeenModeManager$TimeRangeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/auraudio/music/tools/TeenModeManager$TeenModeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :catch_0
    move-exception v0

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    :goto_0
    return-void

    .line 117
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :catch_1
    const v0, 0x7f1306b0

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-static {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->F3(Landroid/content/Context;)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :catch_2
    const v0, 0x7f1306ac

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-static {p0}, Lcom/auraudio/music/Activity/Activity3/TeenModeSwitchActivity;->F3(Landroid/content/Context;)V

    .line 146
    .line 147
    .line 148
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_5

    .line 153
    .line 154
    new-instance v0, Ljava/lang/Exception;

    .line 155
    .line 156
    const-string v2, "###onResume### "

    .line 157
    .line 158
    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    if-eqz v0, :cond_5

    .line 169
    .line 170
    new-instance v2, Ljava/lang/Exception;

    .line 171
    .line 172
    new-instance v3, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    .line 176
    .line 177
    const-string v4, "###action:"

    .line 178
    .line 179
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string v4, " ,data:"

    .line 190
    .line 191
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    const-string v4, " ,extras:"

    .line 202
    .line 203
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-direct {v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 221
    .line 222
    .line 223
    :cond_5
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->Z2()Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    if-eqz v0, :cond_6

    .line 228
    .line 229
    const/high16 v1, -0x1000000

    .line 230
    .line 231
    :cond_6
    xor-int/lit8 v0, v0, 0x1

    .line 232
    .line 233
    invoke-static {p0, v1, v0}, Lcom/auraudio/music/tools/SystemBarCompat;->setNavigationBarColorCompat(Landroid/app/Activity;IZ)V

    .line 234
    .line 235
    .line 236
    return-void
.end method

.method public onShortcutEvent(Ln5/c;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->ASYNC:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "StartSecondActivity"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ln5/c;->a()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->R2(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onStart()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;->registerEventBus()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/Exception;

    .line 14
    .line 15
    const-string v1, "###onStart### "

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    new-instance v1, Ljava/lang/Exception;

    .line 30
    .line 31
    new-instance v2, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v3, "###action:"

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v3, " ,data:"

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v3, " ,extras:"

    .line 61
    .line 62
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 80
    .line 81
    .line 82
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->volumeAjustDialog:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/tools/VolumeAjustDialog;->isShowDialog()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onStop()V

    .line 18
    .line 19
    .line 20
    const-string v0, "activity"

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroid/app/ActivityManager;

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    invoke-virtual {v0, v2}, Landroid/app/ActivityManager;->getRunningTasks(I)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-lez v2, :cond_3

    .line 38
    .line 39
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/app/ActivityManager$RunningTaskInfo;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/auraudio/music/Activity/A0;->a(Landroid/app/ActivityManager$RunningTaskInfo;)Landroid/content/ComponentName;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    invoke-static {v0}, Lcom/auraudio/music/Activity/A0;->a(Landroid/app/ActivityManager$RunningTaskInfo;)Landroid/content/ComponentName;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_1

    .line 70
    .line 71
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    sput-wide v0, Lcom/auraudio/music/Activity/BaseActivity;->runOnbackgroundTime:J

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    const-wide/16 v0, 0x0

    .line 79
    .line 80
    sput-wide v0, Lcom/auraudio/music/Activity/BaseActivity;->runOnbackgroundTime:J

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->o3()V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 88
    .line 89
    .line 90
    move-result-wide v0

    .line 91
    sput-wide v0, Lcom/auraudio/music/Activity/BaseActivity;->runOnbackgroundTime:J

    .line 92
    .line 93
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_4

    .line 102
    .line 103
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 108
    .line 109
    .line 110
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTvHomeButtonclickReceiver:Lcom/auraudio/music/broadcast/TvHomeButtonclickReceiver;

    .line 111
    .line 112
    const/4 v1, 0x0

    .line 113
    if-eqz v0, :cond_5

    .line 114
    .line 115
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_5

    .line 120
    .line 121
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTvHomeButtonclickReceiver:Lcom/auraudio/music/broadcast/TvHomeButtonclickReceiver;

    .line 122
    .line 123
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 124
    .line 125
    .line 126
    iput-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTvHomeButtonclickReceiver:Lcom/auraudio/music/broadcast/TvHomeButtonclickReceiver;

    .line 127
    .line 128
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTvSDcardBroadCastReceiver:Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver;

    .line 129
    .line 130
    if-eqz v0, :cond_6

    .line 131
    .line 132
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_6

    .line 137
    .line 138
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTvSDcardBroadCastReceiver:Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver;

    .line 139
    .line 140
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 141
    .line 142
    .line 143
    iput-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTvSDcardBroadCastReceiver:Lcom/auraudio/music/broadcast/TvSDcardBroadCastReceiver;

    .line 144
    .line 145
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->record()V

    .line 146
    .line 147
    .line 148
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;->unregisterEventBus()V

    .line 149
    .line 150
    .line 151
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_7

    .line 156
    .line 157
    new-instance v0, Ljava/lang/Exception;

    .line 158
    .line 159
    const-string v1, "###onStop###"

    .line 160
    .line 161
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 165
    .line 166
    .line 167
    :cond_7
    return-void
.end method

.method public onVolKeyDown(ZLcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->volUp()V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->volDown()V

    .line 8
    .line 9
    .line 10
    :goto_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/BaseActivity;->P2(Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final p3()V
    .locals 3

    .line 1
    const v0, 0x1020002

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/high16 v1, 0x42200000    # 40.0f

    .line 11
    .line 12
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v0, v2, v2, v2, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final q3(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/BaseActivity$h;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/BaseActivity$h;-><init>(Lcom/auraudio/music/Activity/BaseActivity;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-wide/16 v2, 0x5dc

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final declared-synchronized r3(Landroid/content/Context;Ljava/lang/String;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 15
    .line 16
    .line 17
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto/16 :goto_1

    .line 24
    .line 25
    :cond_1
    :try_start_2
    new-instance v0, LP6/A;

    .line 26
    .line 27
    const v1, 0x7f140154

    .line 28
    .line 29
    .line 30
    const/16 v2, 0x60

    .line 31
    .line 32
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 42
    .line 43
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const v3, 0x7f1306da

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Landroid/widget/TextView;

    .line 60
    .line 61
    invoke-direct {v0, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    new-array v1, v1, [Ljava/lang/Object;

    .line 69
    .line 70
    sget-object v3, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    const v3, 0x7f130637

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const v3, 0x7f130315

    .line 83
    .line 84
    .line 85
    :goto_0
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    const/4 v4, 0x0

    .line 90
    aput-object v3, v1, v4

    .line 91
    .line 92
    const v3, 0x7f13043e

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, v3, v1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    const/high16 v1, 0x41200000    # 10.0f

    .line 103
    .line 104
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 112
    .line 113
    .line 114
    const/high16 v1, 0x41700000    # 15.0f

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 117
    .line 118
    .line 119
    const v1, -0x777778

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 123
    .line 124
    .line 125
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 126
    .line 127
    invoke-virtual {v1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 131
    .line 132
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 133
    .line 134
    new-instance v1, Lcom/auraudio/music/Activity/BaseActivity$i;

    .line 135
    .line 136
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity$i;-><init>(Lcom/auraudio/music/Activity/BaseActivity;Landroid/content/Context;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 143
    .line 144
    iget-object p1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 145
    .line 146
    new-instance p2, Lcom/auraudio/music/Activity/J0;

    .line 147
    .line 148
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/J0;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 155
    .line 156
    new-instance p2, Lcom/auraudio/music/Activity/BaseActivity$j;

    .line 157
    .line 158
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/BaseActivity$j;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mTipDialog:LP6/A;

    .line 165
    .line 166
    invoke-virtual {p1}, LP6/A;->show()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 167
    .line 168
    .line 169
    monitor-exit p0

    .line 170
    return-void

    .line 171
    :goto_1
    monitor-exit p0

    .line 172
    throw p1
.end method

.method public final s3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    const v2, 0x7f140154

    .line 17
    .line 18
    .line 19
    const/16 v3, 0x5e

    .line 20
    .line 21
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 31
    .line 32
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 33
    .line 34
    const v1, 0x7f13079c

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 41
    .line 42
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 43
    .line 44
    const v1, 0x7f1300ec

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 51
    .line 52
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 53
    .line 54
    new-instance v1, Lcom/auraudio/music/Activity/BaseActivity$o;

    .line 55
    .line 56
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/BaseActivity$o;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 63
    .line 64
    new-instance v1, Lcom/auraudio/music/Activity/BaseActivity$p;

    .line 65
    .line 66
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/BaseActivity$p;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->mConnectDialog:LP6/A;

    .line 73
    .line 74
    invoke-virtual {v0}, LP6/A;->show()V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public setAppScreenShowStyle()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isLandScreenSwitch()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDefaultLandScreen()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getLanShowValue(Landroid/content/Context;Z)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    xor-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public setFoucsMove(Landroid/view/View;I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/Activity/BaseActivity$l;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/BaseActivity$l;-><init>(Lcom/auraudio/music/Activity/BaseActivity;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setHibylinkScreenshow()V
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    instance-of v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkDeviceIsModelR8()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x1

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/4 v3, 0x0

    .line 28
    const-string v4, "HL_SERVER_START"

    .line 29
    .line 30
    invoke-virtual {v0, v4, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_0
    return-void
.end method

.method public setOnBackPressedCallbackEnable(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->onBackPressedCallback:Landroidx/activity/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/activity/y;->j(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setPaddingTopWithStatusBarHeight(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setStatusBarHeight(Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;I)V

    return-void
.end method

.method public setStatusBarHeight(Landroid/view/View;I)V
    .locals 2

    .line 2
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->isTranslucentStatusBar:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    return-void

    .line 3
    :cond_1
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 4
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    move-result v0

    const/16 v1, 0x48

    if-ne v0, v1, :cond_2

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isM300()Z

    move-result v1

    if-eqz v1, :cond_2

    add-int/lit8 p2, v0, -0x1e

    neg-int p2, p2

    :cond_2
    add-int/2addr v0, p2

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    move-result p2

    if-eqz p2, :cond_3

    add-int/lit8 v0, v0, 0xa

    .line 8
    :cond_3
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    move-result p2

    if-eqz p2, :cond_4

    const/high16 p2, 0x40800000    # 4.0f

    .line 9
    invoke-static {p0, p2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    move-result p2

    sub-int/2addr v0, p2

    :cond_4
    const/4 p2, 0x0

    .line 10
    invoke-virtual {p1, p2, v0, p2, p2}, Landroid/view/View;->setPadding(IIII)V

    return-void
.end method

.method public showLoaddingDialog(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/D0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/Activity/D0;-><init>(Lcom/auraudio/music/Activity/BaseActivity;Ljava/lang/String;Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public showUpdateVersionDialog(Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V
    .locals 7

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mVersionInfo:Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, LP6/A;

    .line 15
    .line 16
    const v1, 0x7f140154

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x60

    .line 20
    .line 21
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 28
    .line 29
    .line 30
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f0d00d3

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const v1, 0x7f0a09de

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Landroid/widget/TextView;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getShowNumber()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    new-instance v2, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getProductName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v3, " "

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getVersionNumber()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    :cond_1
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    const v1, 0x7f0a09e0

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Landroid/widget/TextView;

    .line 100
    .line 101
    new-instance v2, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getPackageSize()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 111
    .line 112
    .line 113
    move-result-wide v3

    .line 114
    const-wide/16 v5, 0x400

    .line 115
    .line 116
    div-long/2addr v3, v5

    .line 117
    div-long/2addr v3, v5

    .line 118
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v3, "MB"

    .line 122
    .line 123
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    const v1, 0x7f0a09df

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Landroid/widget/TextView;

    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->getDescribes()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 147
    .line 148
    .line 149
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 150
    .line 151
    invoke-virtual {v1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 152
    .line 153
    .line 154
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 155
    .line 156
    invoke-virtual {v0}, LP6/A;->show()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1}, Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;->isBetaVersion()Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_2

    .line 164
    .line 165
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 166
    .line 167
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 168
    .line 169
    const v1, 0x7f13073f

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 173
    .line 174
    .line 175
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 176
    .line 177
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 178
    .line 179
    const v1, 0x7f13073e

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 183
    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 187
    .line 188
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 189
    .line 190
    const v1, 0x7f130004

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 197
    .line 198
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 199
    .line 200
    const v1, 0x7f13000f

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 204
    .line 205
    .line 206
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 207
    .line 208
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 209
    .line 210
    new-instance v1, Lcom/auraudio/music/Activity/BaseActivity$e;

    .line 211
    .line 212
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/BaseActivity$e;-><init>(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/tools/UsbDeviceService$VersionInfo;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 216
    .line 217
    .line 218
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 219
    .line 220
    iget-object p1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 221
    .line 222
    const v0, 0x7f13000a

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 226
    .line 227
    .line 228
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->update_dialog:LP6/A;

    .line 229
    .line 230
    iget-object p1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 231
    .line 232
    new-instance v0, Lcom/auraudio/music/Activity/E0;

    .line 233
    .line 234
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/E0;-><init>(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 238
    .line 239
    .line 240
    return-void
.end method

.method public showVolWindow(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->V2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->volumeAjustDialog:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->mHandler:Lcom/auraudio/music/Activity/BaseActivity$t;

    .line 11
    .line 12
    invoke-virtual {v0, p0, p1, v1}, Lcom/auraudio/music/tools/VolumeAjustDialog;->showVolDialog(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/os/Handler;)V

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->hasVolCtrl()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->volumeAjustDialog:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 24
    .line 25
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurVolLevel()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getMaxVolLevel()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual {v0, p0, p1, v1, v2}, Lcom/auraudio/music/tools/VolumeAjustDialog;->setProgress(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;II)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public startAudioPlayActivity()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivityImpl()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivityImpl()V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public startAudioPlayActivityImpl()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    new-instance v0, Landroid/content/Intent;

    .line 33
    .line 34
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 35
    .line 36
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    new-instance v0, Landroid/content/Intent;

    .line 47
    .line 48
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 49
    .line 50
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 55
    .line 56
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 57
    .line 58
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    invoke-static {p0}, Lcom/auraudio/music/tools/NavigationUtils;->isGestureNavigation(Landroid/content/Context;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    new-instance v1, Landroid/os/Handler;

    .line 68
    .line 69
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 74
    .line 75
    .line 76
    new-instance v2, Lcom/auraudio/music/Activity/C0;

    .line 77
    .line 78
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/C0;-><init>(Lcom/auraudio/music/Activity/BaseActivity;Landroid/content/Intent;)V

    .line 79
    .line 80
    .line 81
    const-wide/16 v3, 0x64

    .line 82
    .line 83
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 88
    .line 89
    .line 90
    :goto_1
    const v0, 0x7f01000f

    .line 91
    .line 92
    .line 93
    const v1, 0x7f01002a

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final t3()V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5c

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    const/high16 v2, 0x41700000    # 15.0f

    .line 18
    .line 19
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    int-to-float v2, v2

    .line 24
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->px2dip(Landroid/content/Context;F)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    int-to-float v2, v2

    .line 29
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 33
    .line 34
    const v2, 0x7f130748

    .line 35
    .line 36
    .line 37
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 45
    .line 46
    const v2, 0x7f1302e5

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 57
    .line 58
    new-instance v2, Lcom/auraudio/music/Activity/BaseActivity$b;

    .line 59
    .line 60
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/BaseActivity$b;-><init>(Lcom/auraudio/music/Activity/BaseActivity;LP6/A;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 67
    .line 68
    const v2, 0x7f130322

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 76
    .line 77
    .line 78
    iget-object v1, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 79
    .line 80
    new-instance v2, Lcom/auraudio/music/Activity/BaseActivity$c;

    .line 81
    .line 82
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/BaseActivity$c;-><init>(Lcom/auraudio/music/Activity/BaseActivity;LP6/A;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 89
    .line 90
    const v2, 0x7f130486

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 101
    .line 102
    new-instance v2, Lcom/auraudio/music/Activity/BaseActivity$d;

    .line 103
    .line 104
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/BaseActivity$d;-><init>(Lcom/auraudio/music/Activity/BaseActivity;LP6/A;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0}, LP6/A;->show()V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public updateStatusBar(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 2
    .line 3
    invoke-static {p0, v0, p1}, Lcom/auraudio/music/tools/Util;->translucentStatusbar(Landroid/app/Activity;ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->isTranslucentStatusBar:Z

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/BaseActivity;->isNeedUpdateStatus:Z

    .line 11
    .line 12
    return-void
.end method

.method public updateVolWindow(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->hasVolCtrl()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->volumeAjustDialog:Lcom/auraudio/music/tools/VolumeAjustDialog;

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurVolLevel()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getMaxVolLevel()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {v0, p0, p1, v1, v2}, Lcom/auraudio/music/tools/VolumeAjustDialog;->setProgress(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/player/IPlayer;II)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
