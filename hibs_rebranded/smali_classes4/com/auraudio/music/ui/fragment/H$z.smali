.class public Lcom/auraudio/music/ui/fragment/H$z;
.super Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "z"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/H;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$z;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/SamplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$z;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/H;->x2(Lcom/auraudio/music/ui/fragment/H;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/auraudio/music/ui/fragment/H$y;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H$z;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 10
    .line 11
    invoke-direct {v0, v1, p2}, Lcom/auraudio/music/ui/fragment/H$y;-><init>(Lcom/auraudio/music/ui/fragment/H;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method
