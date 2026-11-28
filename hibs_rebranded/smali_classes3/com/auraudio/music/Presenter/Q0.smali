.class public final synthetic Lcom/auraudio/music/Presenter/Q0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/Q0;->a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/Q0;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    return-void
.end method


# virtual methods
.method public final onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/Q0;->a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/Q0;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-static {v0, v1, p1, p2, p3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->a(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    return-void
.end method
