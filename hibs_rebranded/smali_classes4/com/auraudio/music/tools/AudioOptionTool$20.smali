.class Lcom/auraudio/music/tools/AudioOptionTool$20;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->showAudioInfoForMediaInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Landroid/content/Context;LP6/A;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$mDialog:LP6/A;

.field final synthetic val$playCount:I


# direct methods
.method public constructor <init>(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$mDialog:LP6/A;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$playCount:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onlineAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/tools/AudioOptionTool$20$1;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool$20$1;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$20;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
