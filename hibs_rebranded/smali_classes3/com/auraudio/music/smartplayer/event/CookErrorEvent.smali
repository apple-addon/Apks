.class public Lcom/auraudio/music/smartplayer/event/CookErrorEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field private errorCode:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/CookErrorEvent;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/smartplayer/event/CookErrorEvent;->errorCode:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/event/CookErrorEvent;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public getErrorCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/event/CookErrorEvent;->errorCode:I

    .line 2
    .line 3
    return v0
.end method
