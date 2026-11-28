.class public final synthetic Lcom/apple/android/music/listennow/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/listennow/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/listennow/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/listennow/m;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/listennow/m;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->popUntilAddMusicFragment()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$handleTooltipDismiss(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 26
    .line 27
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->CLOSE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 28
    .line 29
    const-string v1, "Close"

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-static {p0, p1, v0, v1, v2}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
