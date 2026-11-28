.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/v;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/v;->b:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/v;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/16 p1, 0x36

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/v;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->A0(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/v;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
