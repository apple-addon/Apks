.class public final synthetic La7/g;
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
    iput p2, p0, La7/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, La7/g;->b:Landroidx/fragment/app/o;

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
    iget-object p1, p0, La7/g;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, La7/g;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->e1()Lcom/apple/android/music/commerce/SonosViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "User Cancelled"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/SonosViewModel;->getErrorIntent(Ljava/lang/String;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->d1(ILandroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_0
    sget p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->k:I

    .line 26
    .line 27
    check-cast p1, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
