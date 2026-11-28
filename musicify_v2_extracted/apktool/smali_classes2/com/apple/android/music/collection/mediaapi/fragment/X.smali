.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/X;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/X;->b:Landroidx/fragment/app/o;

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
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/X;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/X;->b:Landroidx/fragment/app/o;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;

    .line 9
    .line 10
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;->t1(Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/X;->b:Landroidx/fragment/app/o;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->endCollaboration()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
