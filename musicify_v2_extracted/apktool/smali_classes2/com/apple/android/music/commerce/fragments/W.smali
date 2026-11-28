.class public final synthetic Lcom/apple/android/music/commerce/fragments/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/DialogFragment;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/DialogFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/W;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/W;->b:Landroidx/fragment/app/DialogFragment;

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
    iget v0, p0, Lcom/apple/android/music/commerce/fragments/W;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/W;->b:Landroidx/fragment/app/DialogFragment;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 9
    .line 10
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->e1(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/W;->b:Landroidx/fragment/app/DialogFragment;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;

    .line 17
    .line 18
    const/4 p1, 0x2

    .line 19
    invoke-static {p0, p1}, Lcom/apple/android/music/commerce/fragments/p;->d1(Lcom/apple/android/music/commerce/fragments/p;I)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
