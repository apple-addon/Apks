.class Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyMmqEventListener"
.end annotation


# instance fields
.field mMmqShowTtext:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onActivedChanged(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$202(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onFsChanged(I)V
    .locals 0

    return-void
.end method

.method public onLightChanged(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$1200(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;I)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$200(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->getOutputSampleRate()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    int-to-float v1, v1

    .line 23
    const-string v2, ""

    .line 24
    .line 25
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$400(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;ZFLjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onOrfsChanged(ILjava/lang/String;)V
    .locals 2

    .line 1
    iput-object p2, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;->mMmqShowTtext:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$200(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float p1, p1

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;->mMmqShowTtext:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {p2, v0, p1, v1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$400(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;ZFLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onOrfsStringChanged(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$MyMmqEventListener;->mMmqShowTtext:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
