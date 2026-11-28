.class public final Lׅ/cr0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/cr0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/cr0;->A:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/cr0;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/cr0;->A:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->I:I

    .line 9
    .line 10
    iget-object v0, v1, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 11
    .line 12
    iget-object v2, v1, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->F:Lׅ/cr0;

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {v1, v0}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->H(Z)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    sget v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->I:I

    .line 23
    .line 24
    iget-object v0, v1, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 25
    .line 26
    iget-object v2, v1, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->E:Lׅ/cr0;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->Н()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
