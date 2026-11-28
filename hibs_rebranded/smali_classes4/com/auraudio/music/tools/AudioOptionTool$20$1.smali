.class Lcom/auraudio/music/tools/AudioOptionTool$20$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool$20;->onlineAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool$20;

.field final synthetic val$mediaInfo:Lcom/hiby/music/sdk/MediaInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$20;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$20$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$20;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$20$1;->val$mediaInfo:Lcom/hiby/music/sdk/MediaInfo;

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
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$20$1;->val$mediaInfo:Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$20$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$20;

    .line 6
    .line 7
    iget-object v2, v1, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$context:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v3, v1, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$mDialog:LP6/A;

    .line 10
    .line 11
    iget-object v4, v1, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    iget v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$playCount:I

    .line 14
    .line 15
    invoke-static {v2, v3, v0, v4, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2100(Landroid/content/Context;LP6/A;Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$20$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$20;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$context:Landroid/content/Context;

    .line 22
    .line 23
    const v1, 0x7f13028d

    .line 24
    .line 25
    .line 26
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2000()Lorg/apache/log4j/Logger;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "Get audio detail failed, Server error. ( "

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$20$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$20;

    .line 44
    .line 45
    iget-object v2, v2, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, " )"

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$20$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$20;

    .line 67
    .line 68
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$mDialog:LP6/A;

    .line 69
    .line 70
    if-eqz v0, :cond_1

    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$20$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$20;

    .line 79
    .line 80
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$20;->val$mDialog:LP6/A;

    .line 81
    .line 82
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 83
    .line 84
    .line 85
    :cond_1
    :goto_0
    return-void
.end method
