.class Lcom/auraudio/music/tools/AudioOptionTool$14;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->removeFromList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$index:I

.field final synthetic val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$14;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$14;->val$index:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$14;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$14;->val$index:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1100()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
