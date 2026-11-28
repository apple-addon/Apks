.class Lcom/auraudio/music/tools/AudioOptionTool$19$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool$19;->onlineAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool$19;

.field final synthetic val$mediaInfo:Lcom/hiby/music/sdk/MediaInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$19;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$19$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$19;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$19$1;->val$mediaInfo:Lcom/hiby/music/sdk/MediaInfo;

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
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$19$1;->val$mediaInfo:Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$19$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$19;

    .line 6
    .line 7
    iget-object v2, v1, Lcom/auraudio/music/tools/AudioOptionTool$19;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    iget-object v3, v1, Lcom/auraudio/music/tools/AudioOptionTool$19;->val$context:Landroid/content/Context;

    .line 14
    .line 15
    iget-object v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$19;->val$mDialog:LP6/A;

    .line 16
    .line 17
    invoke-static {v3, v1, v2, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1800(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v3, v1, Lcom/auraudio/music/tools/AudioOptionTool$19;->val$context:Landroid/content/Context;

    .line 22
    .line 23
    iget-object v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$19;->val$mDialog:LP6/A;

    .line 24
    .line 25
    invoke-static {v3, v1, v2, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1900(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$19$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$19;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$19;->val$context:Landroid/content/Context;

    .line 32
    .line 33
    const v1, 0x7f13028d

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2000()Lorg/apache/log4j/Logger;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v2, "Get audio detail failed, Server error. ( "

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$19$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$19;

    .line 54
    .line 55
    iget-object v2, v2, Lcom/auraudio/music/tools/AudioOptionTool$19;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, " )"

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$19$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$19;

    .line 77
    .line 78
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$19;->val$mDialog:LP6/A;

    .line 79
    .line 80
    if-eqz v0, :cond_2

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$19$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$19;

    .line 89
    .line 90
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$19;->val$mDialog:LP6/A;

    .line 91
    .line 92
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 93
    .line 94
    .line 95
    :cond_2
    :goto_0
    return-void
.end method
