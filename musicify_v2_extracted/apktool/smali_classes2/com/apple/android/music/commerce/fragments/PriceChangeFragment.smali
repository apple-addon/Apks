.class public final Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;
.super Lcom/apple/android/music/commerce/fragments/p;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;",
        "Lcom/apple/android/music/commerce/fragments/p;",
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
.field public final c:Ljava/lang/String;

.field public final d:Landroidx/lifecycle/d0;

.field public e:Lcom/apple/android/music/common/views/Loader;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/p;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "PriceChangeFragment"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->c:Ljava/lang/String;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment$a;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment$a;-><init>(Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;)V

    .line 19
    .line 20
    .line 21
    new-instance v2, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment$b;

    .line 22
    .line 23
    invoke-direct {v2, p0}, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment$b;-><init>(Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;)V

    .line 24
    .line 25
    .line 26
    new-instance v3, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment$c;

    .line 27
    .line 28
    invoke-direct {v3, p0}, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment$c;-><init>(Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->d:Landroidx/lifecycle/d0;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final f1()Landroid/content/Intent;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final g1(ILandroid/os/Bundle;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    const/16 v1, 0x69

    .line 6
    .line 7
    if-ne p1, v1, :cond_3

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const-string v1, "price_change_sku"

    .line 12
    .line 13
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    if-eqz v1, :cond_1

    .line 20
    .line 21
    new-instance p1, Ljava/util/ArrayList;

    .line 22
    .line 23
    const/4 p2, 0x2

    .line 24
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    new-instance p2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 28
    .line 29
    const v2, 0x7f140295

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/Q;

    .line 37
    .line 38
    invoke-direct {v3, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/Q;-><init>(Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p2, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    new-instance p2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 48
    .line 49
    const v0, 0x7f140820

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v2, Lcom/apple/android/music/commerce/fragments/B;

    .line 57
    .line 58
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/commerce/fragments/B;-><init>(Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-direct {p2, v0, v2}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 62
    .line 63
    .line 64
    invoke-static {p1, p2}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    const v0, 0x7f140821

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 76
    .line 77
    const v0, 0x7f14081f

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iput-object v0, p2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 85
    .line 86
    iput-object p1, p2, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-static {p2}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    const-string p2, "b"

    .line 97
    .line 98
    invoke-virtual {p1, p0, p2}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_1
    if-eqz p2, :cond_2

    .line 103
    .line 104
    const-string v1, "closePageOnCancelDialog"

    .line 105
    .line 106
    invoke-virtual {p2, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 107
    .line 108
    .line 109
    :cond_2
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/p;->g1(ILandroid/os/Bundle;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_3
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/p;->g1(ILandroid/os/Bundle;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method public final getLoader()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->d:Landroidx/lifecycle/d0;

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

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/fragments/p;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->isServiceStarted()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->launchPCFlow(Landroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getIsReadyLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lcom/apple/android/music/commerce/fragments/y;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/fragments/y;-><init>(Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPageAction()Landroidx/lifecycle/MutableLiveData;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v1, Lcom/apple/android/music/commerce/fragments/z;

    .line 58
    .line 59
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/fragments/z;-><init>(Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPCResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    new-instance v1, Lcom/apple/android/music/commerce/fragments/A;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/fragments/A;-><init>(Landroidx/fragment/app/o;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 84
    .line 85
    .line 86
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
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    const p3, 0x7f0d0057

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const p2, 0x7f0a00a3

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Lcom/apple/android/music/common/views/Loader;

    .line 25
    .line 26
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 27
    .line 28
    return-object p1
.end method
