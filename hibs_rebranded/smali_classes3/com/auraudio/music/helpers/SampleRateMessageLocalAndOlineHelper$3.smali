.class Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;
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
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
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
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 9
    .line 10
    invoke-static {p1, v2}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$900(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$800(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$1100(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_3
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string v0, "mFinalismmq"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const-string v1, "orfs"

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const-string v3, "custom"

    .line 44
    .line 45
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v3, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 50
    .line 51
    invoke-static {v3, v0, v1, p1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$1000(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;ZFLjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 56
    .line 57
    invoke-static {p1, v1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$900(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 62
    .line 63
    invoke-static {p1, v2}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$900(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;Z)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 68
    .line 69
    const/4 v0, 0x2

    .line 70
    invoke-static {p1, v0}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$800(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;I)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper$3;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;

    .line 75
    .line 76
    invoke-static {p1, v1}, Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;->access$800(Lcom/auraudio/music/helpers/SampleRateMessageLocalAndOlineHelper;I)V

    .line 77
    .line 78
    .line 79
    :goto_0
    return v2

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
