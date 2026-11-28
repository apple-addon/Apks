.class public final synthetic Lcom/auraudio/music/Presenter/M0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

.field public final synthetic d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic e:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/M0;->a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    iput p2, p0, Lcom/auraudio/music/Presenter/M0;->b:I

    iput-object p3, p0, Lcom/auraudio/music/Presenter/M0;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    iput-object p4, p0, Lcom/auraudio/music/Presenter/M0;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    iput-object p5, p0, Lcom/auraudio/music/Presenter/M0;->e:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/M0;->a:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    iget v1, p0, Lcom/auraudio/music/Presenter/M0;->b:I

    iget-object v2, p0, Lcom/auraudio/music/Presenter/M0;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/M0;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    iget-object v4, p0, Lcom/auraudio/music/Presenter/M0;->e:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->b(Lcom/auraudio/music/Presenter/AudioUnitProcessor;ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method
