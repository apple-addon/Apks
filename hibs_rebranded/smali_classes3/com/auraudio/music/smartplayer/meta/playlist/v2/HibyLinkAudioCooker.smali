.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final sSupportType:[I


# instance fields
.field private audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

.field private mHibyCookCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field private mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    filled-new-array {v0}, [I

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->sSupportType:[I

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->checkCurrentAudioisMMq(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->mHibyCookCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method private checkCurrentAudioisMMq(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-ne p1, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    :cond_0
    return v0

    .line 13
    :cond_1
    const p1, 0xfac0

    .line 14
    .line 15
    .line 16
    if-eq p2, p1, :cond_2

    .line 17
    .line 18
    const p1, 0xfac1

    .line 19
    .line 20
    .line 21
    if-ne p2, p1, :cond_3

    .line 22
    .line 23
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_3

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    :cond_3
    return v0
.end method


# virtual methods
.method public cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkCookedAudioInfo;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {p1, v0, v1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return-object p1
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/os/Handler;)V
    .locals 0

    .line 1
    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 1

    .line 3
    instance-of p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    if-eqz p3, :cond_2

    .line 4
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkCookedAudioInfo;

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    move-result-object v0

    invoke-direct {p3, p1, v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    const/4 v0, 0x0

    .line 8
    invoke-interface {p2, v0, p1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    goto :goto_0

    .line 9
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    move-result-object p1

    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    invoke-virtual {p1, p3}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->contains(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)Z

    move-result p1

    if-nez p1, :cond_1

    .line 10
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    move-result-object p1

    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    invoke-virtual {p1, p3}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 11
    :cond_1
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->mHibyCookCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->playlistName()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->index()I

    move-result p2

    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->uuid()Ljava/lang/String;

    move-result-object p3

    invoke-static {p1, p2, p3}, Lcom/hiby/music/smartlink/controller/MediaListInfoService;->getMetaInfoFromRemote(Ljava/lang/String;ILjava/lang/String;)Z

    goto :goto_0

    :cond_2
    const/4 p3, -0x1

    const/4 v0, 0x0

    .line 13
    invoke-interface {p2, p3, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    :goto_0
    return-void
.end method

.method public cookMode(I)I
    .locals 0

    const/4 p1, 0x3

    return p1
.end method

.method public supportCookMode()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public supportType()[I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;->sSupportType:[I

    .line 2
    .line 3
    return-object v0
.end method
