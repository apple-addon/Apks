.class public final Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;
.super Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;",
        "Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final M:Ljava/lang/String;

.field public Q:Lcom/apple/android/music/common/views/CustomTextButton;

.field public T:Lcom/apple/android/music/common/views/CustomTextView;

.field public final U:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->M:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 13
    .line 14
    const-class v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment$a;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment$a;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment$b;

    .line 26
    .line 27
    invoke-direct {v2, p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment$b;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;)V

    .line 28
    .line 29
    .line 30
    new-instance v3, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment$c;

    .line 31
    .line 32
    invoke-direct {v3, p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment$c;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->U:Landroidx/lifecycle/d0;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final f1()Landroid/content/Intent;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getResultIntent(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "sdk_upsell"

    .line 26
    .line 27
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    new-instance v0, Landroid/content/Intent;

    .line 36
    .line 37
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v1, Landroid/os/Bundle;

    .line 41
    .line 42
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :goto_0
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getParams()Ljava/util/HashMap;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string v2, "intent_key_bundle_extra"

    .line 61
    .line 62
    invoke-virtual {v1, v2, p0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 66
    .line 67
    .line 68
    :cond_1
    return-object v0
.end method

.method public final h1(LP9/i;)Z
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p1, LP9/i;->b:Z

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPurchaseSuccessful()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final k1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    sget-object v0, LQb/a;->a:LQb/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, LQb/a;->h()Z

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "studentsubscriptionoffers"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-static {}, LQb/a;->h()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "studentreverification"

    .line 47
    .line 48
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    :cond_1
    const/4 v0, 0x3

    .line 55
    invoke-static {p0, v0}, Lcom/apple/android/music/commerce/fragments/p;->d1(Lcom/apple/android/music/commerce/fragments/p;I)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getOffersToDisplay()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final o1()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, Lcom/apple/android/music/utils/J0;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 27
    .line 28
    sget-object v1, LXj/b;->b:LXj/b;

    .line 29
    .line 30
    new-instance v2, Lcom/apple/android/music/commerce/fragments/j;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/commerce/fragments/j;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;Lkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x2

    .line 37
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    const/4 v1, 0x1

    .line 42
    invoke-virtual {p0, v1, v1}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->Q:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 46
    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    invoke-virtual {v2, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->isServiceStarted()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->r1()V

    .line 66
    .line 67
    .line 68
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->Q:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 69
    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    invoke-virtual {v2, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 73
    .line 74
    .line 75
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getIsReadyLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    new-instance v3, Lcom/apple/android/music/commerce/fragments/d;

    .line 88
    .line 89
    invoke-direct {v3, p0, v0}, Lcom/apple/android/music/commerce/fragments/d;-><init>(Landroidx/fragment/app/o;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, v2, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const p2, 0x7f0a085d

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 18
    .line 19
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->Q:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 20
    .line 21
    const p2, 0x7f0a0999

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 29
    .line 30
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->T:Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    return-object p1
.end method

.method public final q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->U:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final r1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, LS/M0;

    .line 14
    .line 15
    const/4 v3, 0x6

    .line 16
    invoke-direct {v2, p0, v3}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    new-instance v3, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0;

    .line 20
    .line 21
    invoke-direct {v3, v2}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getOffersToDisplay()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPageAction()Landroidx/lifecycle/MutableLiveData;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Lcom/apple/android/music/commerce/fragments/e;

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/commerce/fragments/e;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    new-instance v2, Lcom/apple/android/music/commerce/fragments/f;

    .line 68
    .line 69
    invoke-direct {v2, p0}, Lcom/apple/android/music/commerce/fragments/f;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final s1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "student"

    .line 15
    .line 16
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x3

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getStudentVerificationUrl()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_7

    .line 32
    .line 33
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-string v0, "urlset"

    .line 42
    .line 43
    const-string v1, "studentsubscriptionoffers"

    .line 44
    .line 45
    invoke-virtual {p1, v0, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v0, "build(...)"

    .line 54
    .line 55
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, Landroid/content/Intent;

    .line 59
    .line 60
    const-string v1, "android.intent.action.VIEW"

    .line 61
    .line 62
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 73
    .line 74
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 75
    .line 76
    const-string v7, "VerifyEligibility"

    .line 77
    .line 78
    const/4 v8, 0x0

    .line 79
    const/4 v9, 0x0

    .line 80
    const/4 v10, 0x0

    .line 81
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p0, v3}, Lcom/apple/android/music/commerce/fragments/p;->d1(Lcom/apple/android/music/commerce/fragments/p;I)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_0
    invoke-static {}, LA/b;->g()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    const/4 v4, 0x0

    .line 96
    if-eqz v2, :cond_8

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getPageType()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const-string v2, "studentreverification"

    .line 118
    .line 119
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_1

    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getNoLongerStudentFlow()Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_1

    .line 134
    .line 135
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    new-instance v0, Lcom/apple/android/music/commerce/fragments/k;

    .line 140
    .line 141
    invoke-direct {v0, p0, v4}, Lcom/apple/android/music/commerce/fragments/k;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;Lkotlin/coroutines/Continuation;)V

    .line 142
    .line 143
    .line 144
    invoke-static {p1, v4, v4, v0, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 152
    .line 153
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 154
    .line 155
    const-string v8, "VerifyEligibility"

    .line 156
    .line 157
    const/4 v9, 0x0

    .line 158
    const/4 v10, 0x0

    .line 159
    const/4 v11, 0x0

    .line 160
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    if-eqz v0, :cond_7

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {p1, v0}, Lcom/apple/android/music/commerce/fragments/p;->i1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Z

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    const-string v0, "requireActivity(...)"

    .line 187
    .line 188
    if-eqz p1, :cond_2

    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {p1, v1, v0, v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V

    .line 217
    .line 218
    .line 219
    goto :goto_0

    .line 220
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/p;->m1(Landroidx/fragment/app/t;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    invoke-virtual {p1, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setContinuePurchaseAfterAuth(Z)V

    .line 235
    .line 236
    .line 237
    :goto_0
    new-instance v11, Ljava/util/HashMap;

    .line 238
    .line 239
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    if-eqz p1, :cond_3

    .line 251
    .line 252
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getBuyParams()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    if-nez p1, :cond_4

    .line 257
    .line 258
    :cond_3
    const-string p1, ""

    .line 259
    .line 260
    :cond_4
    const-string v0, "buyParams"

    .line 261
    .line 262
    invoke-virtual {v11, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->getSkuDetailToBuy()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    if-eqz p1, :cond_5

    .line 274
    .line 275
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOfferType()Lcom/apple/android/music/commerce/model/OfferType;

    .line 276
    .line 277
    .line 278
    move-result-object v4

    .line 279
    :cond_5
    sget-object p1, Lcom/apple/android/music/commerce/model/OfferType;->FREE_TRIAL:Lcom/apple/android/music/commerce/model/OfferType;

    .line 280
    .line 281
    if-ne v4, p1, :cond_6

    .line 282
    .line 283
    const-string p1, "TryItFree"

    .line 284
    .line 285
    :goto_1
    move-object v8, p1

    .line 286
    goto :goto_2

    .line 287
    :cond_6
    const-string p1, "SubscribeNow"

    .line 288
    .line 289
    goto :goto_1

    .line 290
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 295
    .line 296
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->BUY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 297
    .line 298
    const/4 v9, 0x0

    .line 299
    const/4 v10, 0x0

    .line 300
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 301
    .line 302
    .line 303
    :cond_7
    return-void

    .line 304
    :cond_8
    new-instance p1, Lcom/apple/android/music/utils/StoreListener$c;

    .line 305
    .line 306
    invoke-direct {p1, v4}, Lcom/apple/android/music/utils/StoreListener$c;-><init>(Landroid/os/Bundle;)V

    .line 307
    .line 308
    .line 309
    invoke-static {p1}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setContinuePurchaseAfterAuth(Z)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 324
    .line 325
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->BUY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 326
    .line 327
    const-string v4, "TryItFree"

    .line 328
    .line 329
    const/4 v5, 0x0

    .line 330
    const/4 v6, 0x0

    .line 331
    const/4 v7, 0x0

    .line 332
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 333
    .line 334
    .line 335
    return-void
.end method
