.class public final Lׅ/n8;
.super Lׅ/c41;
.source "_"


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Х:Ljava/lang/Object;

.field public final synthetic х:I


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/n8;->х:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/n8;->Х:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/n8;->X:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lׅ/c41;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final А()V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/n8;->х:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/n8;->X:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/n8;->Х:Ljava/lang/Object;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;

    .line 11
    .line 12
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->B:Landroid/content/Context;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const v3, 0x7f0d0034

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const v3, 0x7f0d03d9

    .line 24
    .line 25
    .line 26
    check-cast v1, Landroid/content/Intent;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-interface {v0, v3, v4, v4, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 33
    .line 34
    const-wide/16 v3, 0x7d0

    .line 35
    .line 36
    invoke-virtual {v0, v2, v3, v4}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_0
    check-cast v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 41
    .line 42
    check-cast v1, Lcom/maxmpz/widget/StateBus;

    .line 43
    .line 44
    invoke-static {v2, v1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->setMediaControllerAsNeeded(Landroid/app/Activity;Lcom/maxmpz/widget/StateBus;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
