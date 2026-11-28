.class public final synthetic Lcom/auraudio/music/tools/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/W;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    iput-object p2, p0, Lcom/auraudio/music/tools/W;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    iput-object p3, p0, Lcom/auraudio/music/tools/W;->c:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/W;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    iget-object v1, p0, Lcom/auraudio/music/tools/W;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    iget-object v2, p0, Lcom/auraudio/music/tools/W;->c:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->d(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Landroid/view/View;)V

    return-void
.end method
