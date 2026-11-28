.class public final Lׅ/wf;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/c82;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wf;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wf;->A:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final А(I)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/wf;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/wf;->A:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, p1, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D(ILׅ/s92;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Lׅ/wf;->A:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 17
    .line 18
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->i0:Lׅ/xf;

    .line 19
    .line 20
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 21
    .line 22
    iget v3, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->R:I

    .line 23
    .line 24
    if-lez v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v3, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->G:Landroid/widget/Spinner;

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, v3, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Landroid/widget/Spinner;I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 v3, 0x12c

    .line 38
    .line 39
    invoke-virtual {v2, v1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 40
    .line 41
    .line 42
    iget-object p1, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k0:Lׅ/xf;

    .line 43
    .line 44
    invoke-virtual {v2, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    const-wide/16 v0, 0x3e8

    .line 48
    .line 49
    invoke-virtual {v2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final В(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final х(IIF)V
    .locals 0

    .line 1
    return-void
.end method
