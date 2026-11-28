.class Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getOnlineAudioMeta(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

.field final synthetic val$finalUri:Ljava/lang/String;

.field final synthetic val$listener:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->val$finalUri:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->val$listener:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->val$finalUri:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$502(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Lcom/hiby/music/sdk/MediaInfo;)Lcom/hiby/music/sdk/MediaInfo;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v1, v1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$602(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v1, v1, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$702(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 47
    .line 48
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v1, v1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$802(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$000(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Landroid/os/Handler;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const/16 v1, 0xa

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 66
    .line 67
    .line 68
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->val$listener:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;

    .line 69
    .line 70
    iget-object v1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 71
    .line 72
    invoke-static {v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-interface {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;->onlineAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method
