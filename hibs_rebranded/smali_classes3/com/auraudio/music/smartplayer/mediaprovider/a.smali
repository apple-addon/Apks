.class public final synthetic Lcom/auraudio/music/smartplayer/mediaprovider/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/player/IPlayer;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

.field public final synthetic d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/a;->a:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/a;->b:Lcom/auraudio/music/smartplayer/player/IPlayer;

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/a;->c:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/a;->a:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/a;->b:Lcom/auraudio/music/smartplayer/player/IPlayer;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/a;->c:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->a(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method
