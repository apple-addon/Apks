.class public final Lׅ/ar0;
.super Lׅ/or0;
.source "_"


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ar0;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/ar0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final H(Lׅ/ur0;Lׅ/tr0;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final A(Lׅ/ur0;Lׅ/tr0;)V
    .locals 2

    .line 1
    iget p1, p0, Lׅ/ar0;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/ar0;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 9
    .line 10
    iget-object p2, p1, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->E:Lׅ/cr0;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v0, 0x1f4

    .line 18
    .line 19
    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object p1, p0, Lׅ/ar0;->A:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;

    .line 26
    .line 27
    iget-object p2, p1, Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;->K0:Lׅ/f50;

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 30
    .line 31
    .line 32
    const-wide/16 v0, 0x64

    .line 33
    .line 34
    invoke-virtual {p1, p2, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final x(Lׅ/ur0;Lׅ/tr0;)V
    .locals 2

    .line 1
    iget p1, p0, Lׅ/ar0;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/ar0;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 9
    .line 10
    iget-object p2, p1, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->E:Lׅ/cr0;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v0, 0x1f4

    .line 18
    .line 19
    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object p1, p0, Lׅ/ar0;->A:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;

    .line 26
    .line 27
    iget-object p2, p1, Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;->K0:Lׅ/f50;

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 30
    .line 31
    .line 32
    const-wide/16 v0, 0x64

    .line 33
    .line 34
    invoke-virtual {p1, p2, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public y()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/ar0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Lׅ/ar0;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public К()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/ar0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Lׅ/ar0;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 10
    .line 11
    iget-object v1, v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->E:Lׅ/cr0;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    const-wide/16 v2, 0x1f4

    .line 19
    .line 20
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public Н()V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/ar0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Lׅ/ar0;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 10
    .line 11
    iget-object v1, v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 12
    .line 13
    iget-object v2, v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->G:Lׅ/f50;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    iget-object v3, v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->F:Lׅ/cr0;

    .line 19
    .line 20
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/tr0;->o:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    const/16 v0, 0x2ee

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    :goto_0
    int-to-long v4, v0

    .line 38
    invoke-virtual {v1, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 39
    .line 40
    .line 41
    const-wide/16 v4, 0x2ee

    .line 42
    .line 43
    invoke-virtual {v1, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final х(Lׅ/ur0;Lׅ/tr0;)V
    .locals 2

    .line 1
    iget p1, p0, Lׅ/ar0;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object p1, p0, Lׅ/ar0;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;

    .line 10
    .line 11
    iget-object p2, p1, Lcom/maxmpz/audioplayer/widget/MediaRouteChooserListLayout;->K0:Lׅ/f50;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    const-wide/16 v0, 0x64

    .line 17
    .line 18
    invoke-virtual {p1, p2, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
