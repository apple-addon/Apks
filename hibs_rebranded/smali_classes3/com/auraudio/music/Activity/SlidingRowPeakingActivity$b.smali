.class public Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/RadioGroup$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->initRadioView(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$b;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/RadioGroup;I)V
    .locals 0
    .param p2    # I
        .annotation build Lf/D;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    new-instance p2, Landroid/os/Message;

    .line 6
    .line 7
    invoke-direct {p2}, Landroid/os/Message;-><init>()V

    .line 8
    .line 9
    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_0
    const/4 p1, 0x7

    .line 15
    iput p1, p2, Landroid/os/Message;->what:I

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$b;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)Landroid/os/Handler;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_1
    const/4 p1, 0x5

    .line 28
    iput p1, p2, Landroid/os/Message;->what:I

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$b;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)Landroid/os/Handler;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_2
    const/4 p1, 0x6

    .line 41
    iput p1, p2, Landroid/os/Message;->what:I

    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$b;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->C3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)Landroid/os/Handler;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void

    .line 53
    :pswitch_data_0
    .packed-switch 0x7f0a06d3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
