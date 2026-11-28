.class Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->getAudioSampleRateFromOline()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$2;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onlineAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$2;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$200(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$2;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 13
    .line 14
    iget-wide v1, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 15
    .line 16
    long-to-float p1, v1

    .line 17
    const-string v1, ""

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v0, v2, p1, v1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$400(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;ZFLjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method
