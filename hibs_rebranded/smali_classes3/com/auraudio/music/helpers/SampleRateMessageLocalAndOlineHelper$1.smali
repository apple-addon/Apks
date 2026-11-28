.class Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->startUpdateMmqInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Integer;)V
    .locals 3

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$000(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    move-result p1

    const-string v0, ""

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    const/4 v1, 0x1

    invoke-static {p1, v1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$100(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)V

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    move-result p1

    if-nez p1, :cond_2

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$200(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    move-result v1

    iget-object v2, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    invoke-static {v2}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$300(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)F

    move-result v2

    invoke-static {p1, v1, v2, v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$400(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;ZFLjava/lang/String;)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$500(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V

    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    const/4 v1, 0x0

    invoke-static {p1, v1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$100(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)V

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$600(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    move-result p1

    if-nez p1, :cond_1

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$200(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)Z

    move-result v1

    iget-object v2, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    invoke-static {v2}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$300(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)F

    move-result v2

    invoke-static {p1, v1, v2, v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$400(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;ZFLjava/lang/String;)V

    goto :goto_0

    .line 10
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$700(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V

    .line 11
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->getMmqInfomationFromJNI()V

    :cond_3
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$1;->accept(Ljava/lang/Integer;)V

    return-void
.end method
