.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final sSupportType:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/16 v0, 0x6e

    .line 10
    .line 11
    const/16 v1, 0x68

    .line 12
    .line 13
    filled-new-array {v0, v1}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;->sSupportType:[I

    .line 18
    .line 19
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


# virtual methods
.method public cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/os/Handler;)V
    .locals 0

    .line 14
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "HttpAudioCooker don\'t support async cook handler."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;->cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 3

    .line 2
    instance-of p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    if-eqz p3, :cond_0

    .line 3
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p1

    .line 4
    :cond_0
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    move-result-object p3

    if-eqz p3, :cond_1

    .line 6
    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpCookedAudioInfo;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    move-result-object v0

    invoke-direct {p3, p1, v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    const/4 v0, 0x0

    invoke-interface {p2, v0, p1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 7
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->uri()Ljava/lang/String;

    move-result-object p3

    .line 8
    const-string v0, "smb"

    invoke-virtual {p3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "http"

    invoke-virtual {p3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 9
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "[common]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    .line 10
    sget-boolean v0, Lcom/hiby/music/sdk/net/smb/SmbUtils;->isUseHttpProxy:Z

    if-eqz v0, :cond_3

    .line 11
    invoke-static {p3}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getHttpProxyUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    .line 12
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "###cookAsyn uri->"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;

    invoke-direct {v2, p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    invoke-direct {v1, p3, v2}, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;)V

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getMetaInfoAsync(Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;)V

    return-void
.end method

.method public cookMode(I)I
    .locals 0

    const/4 p1, 0x2

    return p1
.end method

.method public supportCookMode()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public supportType()[I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;->sSupportType:[I

    .line 2
    .line 3
    return-object v0
.end method
