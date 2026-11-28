.class public final Lׅ/p8;
.super Lׅ/f51;
.source "_"


# instance fields
.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic Х:Ljava/lang/Object;

.field public final synthetic х:I


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/p8;->х:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/p8;->Х:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/p8;->X:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lׅ/f51;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final А()V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/p8;->х:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/p8;->Х:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/auris/audioplayer/player/auraudioAPIReceiver;

    .line 9
    .line 10
    iget-object v1, v0, Lcom/auris/audioplayer/player/auraudioAPIReceiver;->B:Landroid/content/Context;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const v2, 0x7f0d0034

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lׅ/p8;->X:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v2, Landroid/content/Intent;

    .line 24
    .line 25
    const v3, 0x7f0d03d9

    .line 26
    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-interface {v1, v3, v4, v4, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    sget-object v1, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 33
    .line 34
    const-wide/16 v2, 0x7d0

    .line 35
    .line 36
    invoke-virtual {v1, v0, v2, v3}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_0
    iget-object v0, p0, Lׅ/p8;->Х:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 43
    .line 44
    iget-object v1, p0, Lׅ/p8;->X:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Lcom/auris/widget/StateBus;

    .line 47
    .line 48
    invoke-static {v0, v1}, Lcom/auris/audioplayer/common/BaseActivity;->setMediaControllerAsNeeded(Landroid/app/Activity;Lcom/auris/widget/StateBus;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
