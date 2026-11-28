.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCooker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;


# static fields
.field private static final sSupportType:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    filled-new-array {v0}, [I

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCooker;->sSupportType:[I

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


# virtual methods
.method public cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;

    .line 2
    .line 3
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemAudioInfo;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCookedInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/os/Handler;)V
    .locals 0

    .line 3
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Don\'t support this op"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Don\'t support this op"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 0

    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Don\'t support this op"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public cookMode(I)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public supportCookMode()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public supportType()[I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioItemCooker;->sSupportType:[I

    .line 2
    .line 3
    return-object v0
.end method
