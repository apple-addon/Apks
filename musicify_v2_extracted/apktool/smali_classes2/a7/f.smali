.class public final synthetic La7/f;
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
    iput p2, p0, La7/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, La7/f;->b:Landroidx/fragment/app/o;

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
    .locals 7

    .line 1
    iget-object p1, p0, La7/f;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, La7/f;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-object p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 11
    .line 12
    iget-object p0, p1, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->b:Landroidx/lifecycle/d0;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/search/SearchViewModel;

    .line 19
    .line 20
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/apple/android/music/search/SearchViewModel;->setShowSearchKeyboardAutomatically(Ljava/lang/Boolean;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v3, 0x0

    .line 30
    const/16 v6, 0xe

    .line 31
    .line 32
    const v2, 0x7f0a0930

    .line 33
    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    new-instance v0, Lcom/apple/android/music/commerce/activities/c;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/commerce/activities/c;-><init>(Lcom/apple/android/music/commerce/activities/SonosAppleFragment;Lkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    const/4 p1, 0x3

    .line 57
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_1
    sget p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->k:I

    .line 62
    .line 63
    check-cast p1, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
