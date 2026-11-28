.class Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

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
    .locals 4

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 9
    .line 10
    invoke-static {p1, v2}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$300(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;Z)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_0
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 19
    .line 20
    const-string v1, "mFinalismmq"

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const-string v2, "sampleRate"

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const-string v3, "custom"

    .line 33
    .line 34
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$400(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;ZFLjava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :pswitch_1
    invoke-static {}, Lcom/hiby/music/smartlink/controller/MediaControlService;->getCurMetaInfo()Z

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 46
    .line 47
    iget-object p1, p1, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->mHandler:Landroid/os/Handler;

    .line 48
    .line 49
    const/4 v0, 0x5

    .line 50
    const-wide/16 v1, 0x3e8

    .line 51
    .line 52
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 57
    .line 58
    invoke-static {p1, v1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$300(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;Z)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 63
    .line 64
    invoke-static {p1, v2}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$300(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;Z)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 69
    .line 70
    const/4 v0, 0x2

    .line 71
    invoke-static {p1, v0}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$200(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;I)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 76
    .line 77
    invoke-static {p1, v1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$200(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;I)V

    .line 78
    .line 79
    .line 80
    :goto_0
    return-void

    .line 81
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
