.class Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "UpdateAudioMetaRunnable"
.end annotation


# instance fields
.field audioUrl:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAudioUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->audioUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->getAudioUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$502(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Lcom/hiby/music/sdk/MediaInfo;)Lcom/hiby/music/sdk/MediaInfo;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v1, v1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$602(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget-object v1, v1, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$702(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iget-object v1, v1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$802(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$000(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Landroid/os/Handler;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/16 v1, 0xa

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->this$0:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$100(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->access$400(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    return-void
.end method

.method public setAudioUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->audioUrl:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "http"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v0, "[common]"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->audioUrl:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->audioUrl:Ljava/lang/String;

    .line 31
    .line 32
    :cond_0
    return-void
.end method
