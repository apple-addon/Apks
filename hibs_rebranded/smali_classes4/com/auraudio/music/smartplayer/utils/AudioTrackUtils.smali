.class public Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static IsPlaying:Z = false

.field private static final TAG:Ljava/lang/String; = "AudioTrackUtils"

.field private static mAudioTrack:Landroid/media/AudioTrack; = null

.field private static mBufferSizeInBytes:I = 0x0

.field private static mDisposable:Loa/c; = null

.field public static mFilePath:Ljava/lang/String; = "/storage/emulated/0/\u97f3\u4e50/\u90d1\u6e90 - \u7231\u60c5\u7801\u5934.flac"

.field private static final mLock:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mLock:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$102(Loa/c;)Loa/c;
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mDisposable:Loa/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200()Landroid/media/AudioTrack;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 2
    .line 3
    return-object v0
.end method

.method private static cancel()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mDisposable:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mDisposable:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mDisposable:Loa/c;

    .line 18
    .line 19
    return-void
.end method

.method private static createAudioTrack()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/16 v0, 0xc

    .line 7
    .line 8
    const v3, 0xac44

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-static {v3, v0, v1}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    sput v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mBufferSizeInBytes:I

    .line 17
    .line 18
    const/16 v2, 0x10

    .line 19
    .line 20
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    sput v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mBufferSizeInBytes:I

    .line 25
    .line 26
    if-lez v0, :cond_2

    .line 27
    .line 28
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 29
    .line 30
    const/16 v2, 0x17

    .line 31
    .line 32
    const/4 v4, 0x2

    .line 33
    if-lt v0, v2, :cond_1

    .line 34
    .line 35
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/i;->a()V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/h;->a()Landroid/media/AudioTrack$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v2, Landroid/media/AudioAttributes$Builder;

    .line 43
    .line 44
    invoke-direct {v2}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 45
    .line 46
    .line 47
    const/4 v5, 0x1

    .line 48
    invoke-virtual {v2, v5}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2, v1}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const/4 v6, 0x3

    .line 57
    invoke-virtual {v2, v6}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v2}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/c;->a(Landroid/media/AudioTrack$Builder;Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v2, Landroid/media/AudioFormat$Builder;

    .line 70
    .line 71
    invoke-direct {v2}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v1}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v1, v3}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1, v4}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/d;->a(Landroid/media/AudioTrack$Builder;Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0, v5}, Lcom/auraudio/music/smartplayer/utils/e;->a(Landroid/media/AudioTrack$Builder;I)Landroid/media/AudioTrack$Builder;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sget v1, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mBufferSizeInBytes:I

    .line 99
    .line 100
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/f;->a(Landroid/media/AudioTrack$Builder;I)Landroid/media/AudioTrack$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/g;->a(Landroid/media/AudioTrack$Builder;)Landroid/media/AudioTrack;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mAudioTrack:Landroid/media/AudioTrack;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :catchall_0
    move-exception v0

    .line 112
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    new-instance v1, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v2, "ERR! msg->"

    .line 121
    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    const-string v1, "AudioTrackUtils"

    .line 137
    .line 138
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_1
    new-instance v0, Landroid/media/AudioTrack;

    .line 143
    .line 144
    sget v6, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mBufferSizeInBytes:I

    .line 145
    .line 146
    const/4 v7, 0x1

    .line 147
    const/4 v2, 0x3

    .line 148
    const/4 v5, 0x2

    .line 149
    move-object v1, v0

    .line 150
    invoke-direct/range {v1 .. v7}, Landroid/media/AudioTrack;-><init>(IIIIII)V

    .line 151
    .line 152
    .line 153
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 154
    .line 155
    :goto_0
    return-void

    .line 156
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 157
    .line 158
    new-instance v1, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const-string v2, "AudioTrack is not available "

    .line 164
    .line 165
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    sget v2, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mBufferSizeInBytes:I

    .line 169
    .line 170
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    throw v0
.end method

.method private static release()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Landroid/media/AudioTrack;->stop()V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception v0

    .line 15
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    const/4 v0, 0x0

    .line 19
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    sput-boolean v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->IsPlaying:Z

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public static startSendMuteData()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalAccessException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->createAudioTrack()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mAudioTrack:Landroid/media/AudioTrack;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/media/AudioTrack;->play()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    sput-boolean v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->IsPlaying:Z

    .line 13
    .line 14
    sget v1, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->mBufferSizeInBytes:I

    .line 15
    .line 16
    new-array v1, v1, [B

    .line 17
    .line 18
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 19
    .line 20
    const-string v3, "HUAWEI"

    .line 21
    .line 22
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-static {v1, v0}, Ljava/util/Arrays;->fill([BB)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    invoke-static {v1, v0}, Ljava/util/Arrays;->fill([BB)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->cancel()V

    .line 37
    .line 38
    .line 39
    const-wide/16 v2, 0x14

    .line 40
    .line 41
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 42
    .line 43
    invoke-static {v2, v3, v0}, Lja/B;->interval(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {}, LNa/b;->d()Lja/J;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0, v2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v2, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils$1;

    .line 56
    .line 57
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils$1;-><init>([B)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v2}, Lja/B;->subscribe(Lja/I;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    new-instance v0, Ljava/lang/IllegalAccessException;

    .line 65
    .line 66
    const-string v1, "AudioTrack is NUll,please call createAudioTrack method"

    .line 67
    .line 68
    invoke-direct {v0, v1}, Ljava/lang/IllegalAccessException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw v0
.end method

.method public static stopSendMuteData()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->cancel()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->release()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
