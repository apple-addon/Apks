.class Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->callback(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

.field final synthetic val$result:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$1;->val$result:I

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
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->access$400(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;)Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$1;->val$result:I

    .line 11
    .line 12
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

    .line 13
    .line 14
    invoke-static {v2}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->access$500(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;)Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool;->checkResult(Landroid/content/Context;ILcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
