.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/l;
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
    iput p2, p0, Lcom/apple/android/music/search/fragments/viewpager/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/l;->b:Landroidx/fragment/app/o;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/l;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/search/fragments/viewpager/l;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    check-cast p1, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e1(Z)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->x:I

    .line 16
    .line 17
    check-cast p1, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->popUntilAddMusicFragment()V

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
