.class public Lcom/auraudio/music/smartplayer/event/OnPlayAfterCookEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field audio:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/OnPlayAfterCookEvent;->audio:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public audio()Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/event/OnPlayAfterCookEvent;->audio:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 2
    .line 3
    return-object v0
.end method
