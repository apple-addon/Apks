.class Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;

.field final synthetic val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field final synthetic val$code:I

.field final synthetic val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->this$1:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->val$code:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->val$code:I

    .line 2
    .line 3
    if-ltz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->this$1:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;

    .line 6
    .line 7
    iget-object v1, v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->val$currentAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 10
    .line 11
    const/16 v3, 0xa

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$000(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Landroid/os/Handler;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->this$1:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;

    .line 40
    .line 41
    iget-object v1, v1, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 42
    .line 43
    invoke-static {v1, v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$102(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->this$1:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;

    .line 47
    .line 48
    iget-object v1, v1, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 51
    .line 52
    iget-object v4, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 53
    .line 54
    invoke-static {v1, v2, v4}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$200(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->this$1:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;

    .line 61
    .line 62
    iget-object v0, v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 63
    .line 64
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$000(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Landroid/os/Handler;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->this$1:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;

    .line 73
    .line 74
    iget-object v1, v1, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$302(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Z)Z

    .line 78
    .line 79
    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    iget-object v1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1$1;->this$1:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;

    .line 83
    .line 84
    iget-object v1, v1, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 85
    .line 86
    invoke-static {v1, v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$400(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 91
    .line 92
    const-string v1, "Get AudioDetail failed , code < 0"

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    :goto_0
    return-void
.end method
