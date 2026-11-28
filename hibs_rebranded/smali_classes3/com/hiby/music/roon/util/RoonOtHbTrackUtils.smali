.class public Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;,
        Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;
    }
.end annotation


# static fields
.field public static final MUSIC_ICON_UPDATA:I = 0x3eb

.field public static final MUSIC_MESSAGE_UPDATA:I = 0x3ea

.field public static final MUSIC_POSIITON_UPDATA:I = 0x3ec

.field public static final OUTPUT_START:I = 0x3e8

.field public static final OUTPUT_STOP:I = 0x3e9

.field public static final PLAY_SETTINGS:I = 0x3ed

.field public static final STREAM_FOMAT:I = 0x3ee

.field private static final TAG:Ljava/lang/String; = "RoonOtHbTrackUtils"

.field private static volatile utils:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;


# instance fields
.field private audioFocusRequest:Landroid/media/AudioFocusRequest;

.field private channels:I

.field private formatType:I

.field private isRoonAudioFocus:Z

.field private mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/hiby/music/roon/util/RoonOutPutCallBack;",
            ">;"
        }
    .end annotation
.end field

.field private mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

.field private mImageData:[B

.field private mImageType:Ljava/lang/String;

.field private mImagelength:I

.field private mIsCanSendRoonData:Z

.field private mListener:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;

.field private mLoopValue:Ljava/lang/String;

.field private mMusicninfoBundle:Landroid/os/Bundle;

.field private mOldName:Ljava/lang/String;

.field private mPosiitonBundle:Landroid/os/Bundle;

.field private mRoonPlaying:Z

.field private mShuffles_state:Z

.field private sampleRate:I

.field private sampleSize:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "roonmanager"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonAudioFocus:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mRoonPlaying:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mShuffles_state:Z

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mIsCanSendRoonData:Z

    .line 13
    .line 14
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonAudioFocus:Z

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->checaudioFuc()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static RoonServerTeardown()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    iput-boolean v1, v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mIsCanSendRoonData:Z

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method private abandonAudioFocus()V
    .locals 3

    .line 1
    const-string v0, "RoonOtHbTrackUtils"

    .line 2
    .line 3
    const-string v1, "abandonAudioFocus: "

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/hiby/music/roon/util/VolumeUtils;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    const-string v1, "audio"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/media/AudioManager;

    .line 17
    .line 18
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v2, 0x1a

    .line 21
    .line 22
    if-lt v1, v2, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->audioFocusRequest:Landroid/media/AudioFocusRequest;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-static {v0, v1}, Lcom/hiby/music/roon/util/a;->a(Landroid/media/AudioManager;Landroid/media/AudioFocusRequest;)I

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonAudioFocus:Z

    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public static synthetic access$1000(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mImagelength:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1100(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mImageType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1202(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mOldName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1302(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonAudioFocus:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$200(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->notifyoutputStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->notifyoutputStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->notifyCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;[BILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->notifyCurrentPlayingMusicIcon([BILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->notifyPosiiotn(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->notifyPlaySettingToOut(Ljava/lang/String;Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Ljava/lang/String;III)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->notifyFomatInfomation(Ljava/lang/String;III)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mImageData:[B

    .line 2
    .line 3
    return-object p0
.end method

.method private checaudioFuc()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->audioFocusRequest:Landroid/media/AudioFocusRequest;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    new-instance v1, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p0, v2}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;-><init>(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$1;)V

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mListener:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;

    .line 14
    .line 15
    new-instance v1, Landroid/media/AudioAttributes$Builder;

    .line 16
    .line 17
    invoke-direct {v1}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v1, v2}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-virtual {v1, v3}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/16 v3, 0x1a

    .line 35
    .line 36
    if-lt v0, v3, :cond_0

    .line 37
    .line 38
    invoke-static {v2}, Lcom/hiby/music/roon/util/g;->a(I)Landroid/media/AudioFocusRequest$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0, v1}, Lcom/hiby/music/roon/util/c;->a(Landroid/media/AudioFocusRequest$Builder;Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0, v2}, Lcom/hiby/music/roon/util/d;->a(Landroid/media/AudioFocusRequest$Builder;Z)Landroid/media/AudioFocusRequest$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mListener:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;

    .line 51
    .line 52
    invoke-static {v0, v1}, Lcom/hiby/music/roon/util/e;->a(Landroid/media/AudioFocusRequest$Builder;Landroid/media/AudioManager$OnAudioFocusChangeListener;)Landroid/media/AudioFocusRequest$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0}, Lcom/hiby/music/roon/util/f;->a(Landroid/media/AudioFocusRequest$Builder;)Landroid/media/AudioFocusRequest;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->audioFocusRequest:Landroid/media/AudioFocusRequest;

    .line 61
    .line 62
    :cond_0
    return-void
.end method

.method public static createTrack(IIII)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mIsCanSendRoonData:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget-object p0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 21
    .line 22
    new-instance p1, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$1;

    .line 23
    .line 24
    invoke-direct {p1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$1;-><init>()V

    .line 25
    .line 26
    .line 27
    const-wide/16 p2, 0x5dc

    .line 28
    .line 29
    invoke-virtual {p0, p1, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 30
    .line 31
    .line 32
    const/4 p0, -0x1

    .line 33
    return p0

    .line 34
    :cond_0
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput p0, v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->sampleRate:I

    .line 39
    .line 40
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput p1, v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->channels:I

    .line 45
    .line 46
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput p2, v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->sampleSize:I

    .line 51
    .line 52
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput p3, v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->formatType:I

    .line 57
    .line 58
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->resetLocalPlay()V

    .line 59
    .line 60
    .line 61
    invoke-static {p0, p1, p2, p3}, Lcom/hiby/music/sdk/util/OtHiByTrackUtils;->createTrack(IIII)I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0
.end method

.method public static destruct()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/OtHiByTrackUtils;->destruct()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->utils:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->utils:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->utils:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->utils:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 27
    .line 28
    return-object v0
.end method

.method public static latency()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/OtHiByTrackUtils;->latency()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static notifyCurrentPlaySettings(Ljava/lang/String;Ljava/lang/String;I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1, p2}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->sendPlaySettiungsValue(Ljava/lang/String;Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method private notifyCurrentPlayingMusicIcon([BILjava/lang/String;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mImageData:[B

    .line 2
    .line 3
    iput-object p3, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mImageType:Ljava/lang/String;

    .line 4
    .line 5
    iput p2, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mImagelength:I

    .line 6
    .line 7
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 24
    .line 25
    iget-object p3, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mImageData:[B

    .line 26
    .line 27
    iget v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mImagelength:I

    .line 28
    .line 29
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mImageType:Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {p2, p3, v0, v1}, Lcom/hiby/music/roon/util/RoonOutPutCallBack;->updataCurrentPlayingMusicIcon([BILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method private notifyCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2, p3, p4}, Lcom/hiby/music/roon/util/RoonOutPutCallBack;->updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public static notifyCurrentPosiiton(I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->sendPositionMessage(I)V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public static notifyCurrentStreamFomat(Ljava/lang/String;III)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->sendStreamFomatVale(Ljava/lang/String;III)V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method private notifyFomatInfomation(Ljava/lang/String;III)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2, p3, p4}, Lcom/hiby/music/roon/util/RoonOutPutCallBack;->updataStreamFomatInfomation(Ljava/lang/String;III)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyPlaySettingToOut(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 5

    .line 1
    const-string v0, "playing"

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iput-boolean v2, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mRoonPlaying:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iput-boolean v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mRoonPlaying:Z

    .line 15
    .line 16
    :goto_0
    iput-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mLoopValue:Ljava/lang/String;

    .line 17
    .line 18
    if-ne p3, v2, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    :goto_1
    iput-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mShuffles_state:Z

    .line 24
    .line 25
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_3

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 42
    .line 43
    if-ne p3, v2, :cond_2

    .line 44
    .line 45
    const/4 v4, 0x1

    .line 46
    goto :goto_3

    .line 47
    :cond_2
    const/4 v4, 0x0

    .line 48
    :goto_3
    invoke-interface {v3, p1, p2, v4}, Lcom/hiby/music/roon/util/RoonOutPutCallBack;->updataPlaySeiingsInfomation(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    return-void
.end method

.method private notifyPosiiotn(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/roon/util/RoonOutPutCallBack;->notifyPosiiotn(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyoutputStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/hiby/music/roon/util/RoonOutPutCallBack;->outputStart()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyoutputStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/hiby/music/roon/util/RoonOutPutCallBack;->outputStop()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public static nowConsumed([J)J
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/util/OtHiByTrackUtils;->nowConsumed([J)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static outputStart()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mIsCanSendRoonData:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->sendOutputstartMssage()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->stop()V

    .line 38
    .line 39
    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    return v0
.end method

.method public static outputStop()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->sendOutputStopMssage()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method private requestAudoFocus()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonAudioFocus:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    sget-object v0, Lcom/hiby/music/roon/util/VolumeUtils;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    const-string v1, "audio"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/media/AudioManager;

    .line 15
    .line 16
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v2, 0x1a

    .line 19
    .line 20
    if-lt v1, v2, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->audioFocusRequest:Landroid/media/AudioFocusRequest;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/hiby/music/roon/util/b;->a(Landroid/media/AudioManager;Landroid/media/AudioFocusRequest;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const-string v1, "RoonOtHbTrackUtils"

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    if-ne v0, v2, :cond_1

    .line 32
    .line 33
    const-string v0, "requestAudoFocus: success"

    .line 34
    .line 35
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    iput-boolean v2, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonAudioFocus:Z

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v0, 0x0

    .line 42
    iput-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonAudioFocus:Z

    .line 43
    .line 44
    const-string v0, "requestAudoFocus: failed"

    .line 45
    .line 46
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_0
    return-void
.end method

.method private static resetLocalPlay()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "resetLocalPlay: playing: "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "RoonOtHbTrackUtils"

    .line 27
    .line 28
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->stop()V

    .line 38
    .line 39
    .line 40
    const-wide/16 v0, 0x7d0

    .line 41
    .line 42
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception v0

    .line 47
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    :goto_0
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->updataRoonImageAndLengResouce()V

    .line 55
    .line 56
    .line 57
    sget-object v0, Lcom/hiby/music/roon/util/VolumeUtils;->mContext:Landroid/content/Context;

    .line 58
    .line 59
    const-string v1, "Roonplayconfig"

    .line 60
    .line 61
    const/4 v2, 0x0

    .line 62
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v1, "isRoonFocusPlay"

    .line 71
    .line 72
    const/4 v2, 0x1

    .line 73
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 74
    .line 75
    .line 76
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public static roonDestory()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->roonDestory()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method private sendMuaicMessageForMusic(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x3ea

    .line 6
    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mMusicninfoBundle:Landroid/os/Bundle;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mMusicninfoBundle:Landroid/os/Bundle;

    .line 19
    .line 20
    :cond_0
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mMusicninfoBundle:Landroid/os/Bundle;

    .line 21
    .line 22
    const-string v2, "music_message_name"

    .line 23
    .line 24
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mMusicninfoBundle:Landroid/os/Bundle;

    .line 28
    .line 29
    const-string v1, "music_message_artist"

    .line 30
    .line 31
    invoke-virtual {p1, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mMusicninfoBundle:Landroid/os/Bundle;

    .line 35
    .line 36
    const-string p2, "music_message_album"

    .line 37
    .line 38
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mMusicninfoBundle:Landroid/os/Bundle;

    .line 42
    .line 43
    const-string p2, "muisc_message_length"

    .line 44
    .line 45
    invoke-virtual {p1, p2, p4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mMusicninfoBundle:Landroid/os/Bundle;

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 54
    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void
.end method

.method private sendMusicIconData([BILjava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x3eb

    .line 6
    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    new-instance v1, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "music_icon_data"

    .line 15
    .line 16
    invoke-virtual {v1, v2, p1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 17
    .line 18
    .line 19
    const-string p1, "music_icon_dalalength"

    .line 20
    .line 21
    invoke-virtual {v1, p1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    const-string p1, "music_icon_type"

    .line 25
    .line 26
    invoke-virtual {v1, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method private sendOutputStopMssage()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x3e9

    .line 6
    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;->handleMessage(Landroid/os/Message;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private sendOutputstartMssage()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->requestAudoFocus()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/16 v1, 0x3e8

    .line 9
    .line 10
    iput v1, v0, Landroid/os/Message;->what:I

    .line 11
    .line 12
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;->handleMessage(Landroid/os/Message;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private sendPlaySettiungsValue(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x3ed

    .line 6
    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    new-instance v1, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "loop"

    .line 15
    .line 16
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string p1, "play_state"

    .line 20
    .line 21
    invoke-virtual {v1, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p1, "shuffles_tate"

    .line 25
    .line 26
    invoke-virtual {v1, p1, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method private sendPositionMessage(I)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x3ec

    .line 6
    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mPosiitonBundle:Landroid/os/Bundle;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mPosiitonBundle:Landroid/os/Bundle;

    .line 19
    .line 20
    :cond_0
    iget-object v1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mPosiitonBundle:Landroid/os/Bundle;

    .line 21
    .line 22
    const-string v2, "music_message_posiiton"

    .line 23
    .line 24
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mPosiitonBundle:Landroid/os/Bundle;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;->handleMessage(Landroid/os/Message;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method private sendStreamFomatVale(Ljava/lang/String;III)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x3ee

    .line 6
    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    new-instance v1, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "sample_type"

    .line 15
    .line 16
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string p1, "bits"

    .line 20
    .line 21
    invoke-virtual {v1, p1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    const-string p1, "sample_rate"

    .line 25
    .line 26
    invoke-virtual {v1, p1, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    const-string p1, "channnels"

    .line 30
    .line 31
    invoke-virtual {v1, p1, p4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public static streamEnd()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/OtHiByTrackUtils;->streamEnd()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static streamStart()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/OtHiByTrackUtils;->streamStart()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static updataCurrentPlayingMusicIcon([BILjava/lang/String;)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1, p2}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->sendMusicIconData([BILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public static updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I
    .locals 1

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mOldName:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->sendMuaicMessageForMusic(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p0, p1, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mOldName:Ljava/lang/String;

    .line 31
    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public static write([BI)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonFouces()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p0, -0x1

    .line 12
    return p0

    .line 13
    :cond_0
    invoke-static {p0, p1}, Lcom/hiby/music/sdk/util/OtHiByTrackUtils;->write([BI)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method


# virtual methods
.method public native buttonContrlSet(Ljava/lang/String;)I
.end method

.method public getLoopValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mLoopValue:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public initRoonUtils()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    new-instance v0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, v1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;-><init>(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$1;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public isRoonFouces()Z
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/music/roon/util/VolumeUtils;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v2, "Roonplayconfig"

    .line 8
    .line 9
    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "isRoonFocusPlay"

    .line 14
    .line 15
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public isRoonPlaying()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mRoonPlaying:Z

    .line 2
    .line 3
    return v0
.end method

.method public isShuffles_state()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mShuffles_state:Z

    .line 2
    .line 3
    return v0
.end method

.method public registerRoonCallBack(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonFouces()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->updataRoonImageAndLengResouce()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public release()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$2;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$2;-><init>(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v2, 0x3e8

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public native roonOutputForceTeadown(Ljava/lang/String;)I
.end method

.method public native roonOutputSinglePathUpdata(Ljava/lang/String;)I
.end method

.method public native roonServerCheck()I
.end method

.method public setIsCanSendRoonData(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mIsCanSendRoonData:Z

    .line 2
    .line 3
    return-void
.end method

.method public native start(Ljava/lang/String;)I
.end method

.method public native stop()I
.end method

.method public unregisterRoonCallBack(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mCallBackListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updataRoonImageAndLengResouce()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->mHander:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$RoonOtHander;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$3;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$3;-><init>(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v2, 0x1f4

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public native updataRoonVolumUI()I
.end method
