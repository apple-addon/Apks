.class Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$MyHandler;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyHandler"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$MyHandler;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$MyHandler;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {p1, v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$902(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Z)Z

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$MyHandler;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1, v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$1000(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 v1, 0x9

    .line 24
    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$MyHandler;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 28
    .line 29
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$1100(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method
