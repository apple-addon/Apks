.class public final Lcom/apple/android/music/commerce/fragments/OffersFragment;
.super Lcom/apple/android/music/commerce/fragments/p;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/fragments/OffersFragment;",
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

.field public final d:Ljava/lang/String;

.field public e:Ljava/util/ArrayList;

.field public final f:Ljava/lang/String;

.field public g:Lcom/airbnb/epoxy/EpoxyRecyclerView;

.field public h:Lcom/apple/android/music/common/views/CustomTextButton;

.field public j:Lcom/apple/android/music/common/views/Loader;

.field public k:Lcom/apple/android/music/common/views/CustomTextView;

.field public final l:Landroidx/lifecycle/d0;

.field public final x:Landroidx/lifecycle/d0;

.field public y:Z


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/p;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "context"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->c:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "upgrade"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->d:Ljava/lang/String;

    .line 11
    .line 12
    const-class v0, Lcom/apple/android/music/commerce/fragments/OffersFragment;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->f:Ljava/lang/String;

    .line 19
    .line 20
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/commerce/fragments/OffersFragment$a;

    .line 29
    .line 30
    invoke-direct {v2, p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment$a;-><init>(Lcom/apple/android/music/commerce/fragments/OffersFragment;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/commerce/fragments/OffersFragment$b;

    .line 34
    .line 35
    invoke-direct {v3, p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment$b;-><init>(Lcom/apple/android/music/commerce/fragments/OffersFragment;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/commerce/fragments/OffersFragment$c;

    .line 39
    .line 40
    invoke-direct {v4, p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment$c;-><init>(Lcom/apple/android/music/commerce/fragments/OffersFragment;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iput-object v1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->l:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, Lcom/apple/android/music/commerce/fragments/OffersFragment$d;

    .line 56
    .line 57
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment$d;-><init>(Lcom/apple/android/music/commerce/fragments/OffersFragment;)V

    .line 58
    .line 59
    .line 60
    new-instance v2, Lcom/apple/android/music/commerce/fragments/OffersFragment$e;

    .line 61
    .line 62
    invoke-direct {v2, p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment$e;-><init>(Lcom/apple/android/music/commerce/fragments/OffersFragment;)V

    .line 63
    .line 64
    .line 65
    new-instance v3, Lcom/apple/android/music/commerce/fragments/OffersFragment$f;

    .line 66
    .line 67
    invoke-direct {v3, p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment$f;-><init>(Lcom/apple/android/music/commerce/fragments/OffersFragment;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->x:Landroidx/lifecycle/d0;

    .line 75
    .line 76
    return-void
.end method

.method public static o1(Ljava/lang/String;Ljava/util/List;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 20
    .line 21
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-static {v1, p0, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method


# virtual methods
.method public final f1()Landroid/content/Intent;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getResultIntent(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final getLoader()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->j:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->e:Ljava/util/ArrayList;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const-string v1, "offers"

    .line 11
    .line 12
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Subscribe"

    .line 2
    .line 3
    return-object p0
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
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPurchaseSuccessful()Z

    .line 11
    .line 12
    .line 13
    iget-boolean p1, p1, LP9/i;->b:Z

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPurchaseSuccessful()Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-nez p0, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final isPageReadyForMetric()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->e:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final k1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getOffersToDisplay()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->l:Landroidx/lifecycle/d0;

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
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/fragments/p;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p1, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->g:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    new-instance v2, LSa/P;

    .line 37
    .line 38
    const/4 v3, 0x3

    .line 39
    invoke-direct {v2, p0, v3, p1}, LSa/P;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    new-instance p1, Lcom/apple/android/music/commerce/fragments/OffersFragment$sam$androidx_lifecycle_Observer$0;

    .line 43
    .line 44
    invoke-direct {p1, v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->isServiceStarted()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    const/4 v1, 0x1

    .line 63
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 64
    .line 65
    .line 66
    if-eqz p1, :cond_1

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getOffersToDisplay()V

    .line 73
    .line 74
    .line 75
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getIsReadyLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    new-instance v1, Lcom/apple/android/music/commerce/fragments/q;

    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/fragments/q;-><init>(Landroidx/fragment/app/o;I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPageAction()Landroidx/lifecycle/MutableLiveData;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    new-instance v1, Lcom/apple/android/music/commerce/fragments/r;

    .line 109
    .line 110
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/fragments/r;-><init>(Lcom/apple/android/music/commerce/fragments/OffersFragment;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getUserSelectedOfferLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/b2;

    .line 129
    .line 130
    const/4 v2, 0x1

    .line 131
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/b2;-><init>(Ljava/lang/Object;I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/c2;

    .line 150
    .line 151
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/c2;-><init>(Landroidx/fragment/app/o;I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 155
    .line 156
    .line 157
    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getTargetFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getTargetRequestCode()I

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onActivityResult(IILandroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    const/16 p3, 0x25

    .line 25
    .line 26
    if-ne p1, p3, :cond_1

    .line 27
    .line 28
    const/4 p1, -0x1

    .line 29
    if-ne p2, p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->k1()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    invoke-virtual {p0, p1, p1}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 37
    .line 38
    .line 39
    :cond_1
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
    const p3, 0x7f0d0498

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
    const p2, 0x7f0a0937

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 25
    .line 26
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->g:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 27
    .line 28
    const p2, 0x7f0a085d

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 36
    .line 37
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 38
    .line 39
    const p2, 0x7f0a03f9

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 47
    .line 48
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 49
    .line 50
    const p2, 0x7f0a00a3

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    check-cast p2, Lcom/apple/android/music/common/views/Loader;

    .line 58
    .line 59
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->j:Lcom/apple/android/music/common/views/Loader;

    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    const p3, 0x7f050015

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-eqz p2, :cond_0

    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    const p2, 0x7f0807f1

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p1, p0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 86
    .line 87
    .line 88
    :cond_0
    return-object p1
.end method

.method public final p1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 50
    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->isVerifiedStudent()Z

    .line 54
    .line 55
    .line 56
    :cond_1
    if-eqz v0, :cond_8

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->isVerifiedStudent()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    move v1, v2

    .line 81
    :goto_0
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    iget-object v4, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->x:Landroidx/lifecycle/d0;

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    const-string v6, "student"

    .line 89
    .line 90
    const/16 v7, 0xf

    .line 91
    .line 92
    if-eqz v3, :cond_3

    .line 93
    .line 94
    if-nez v1, :cond_3

    .line 95
    .line 96
    invoke-virtual {v4}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 101
    .line 102
    new-instance p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 103
    .line 104
    invoke-direct {p1, v6, v5, v5}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v7, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_3
    invoke-static {}, LA/b;->g()Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-eqz v3, :cond_7

    .line 116
    .line 117
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_4

    .line 122
    .line 123
    if-nez v1, :cond_4

    .line 124
    .line 125
    invoke-virtual {v4}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 130
    .line 131
    new-instance p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 132
    .line 133
    invoke-direct {p1, v6, v5, v5}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v7, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_4
    invoke-static {p1, v0}, Lcom/apple/android/music/commerce/fragments/p;->i1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    const-string v1, "requireActivity(...)"

    .line 145
    .line 146
    if-eqz p1, :cond_6

    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {p1, v2, v0, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V

    .line 164
    .line 165
    .line 166
    new-instance v9, Ljava/util/HashMap;

    .line 167
    .line 168
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getBuyParams()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    if-nez p1, :cond_5

    .line 176
    .line 177
    const-string p1, ""

    .line 178
    .line 179
    :cond_5
    const-string v1, "buyParams"

    .line 180
    .line 181
    invoke-virtual {v9, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 189
    .line 190
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->BUY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 191
    .line 192
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getId()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    const/4 v7, 0x0

    .line 197
    const/4 v8, 0x0

    .line 198
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/p;->m1(Landroidx/fragment/app/t;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setContinuePurchaseAfterAuth(Z)V

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :cond_7
    new-instance p1, Lcom/apple/android/music/utils/StoreListener$c;

    .line 221
    .line 222
    invoke-direct {p1, v5}, Lcom/apple/android/music/utils/StoreListener$c;-><init>(Landroid/os/Bundle;)V

    .line 223
    .line 224
    .line 225
    invoke-static {p1}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    const/4 p1, 0x1

    .line 233
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setContinuePurchaseAfterAuth(Z)V

    .line 234
    .line 235
    .line 236
    :cond_8
    return-void
.end method

.method public final q1(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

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
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->isVerifiedStudent()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v1

    .line 24
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOfferType()Lcom/apple/android/music/commerce/model/OfferType;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    sget-object v3, Lcom/apple/android/music/commerce/model/OfferType;->FREE_TRIAL:Lcom/apple/android/music/commerce/model/OfferType;

    .line 29
    .line 30
    if-ne v2, v3, :cond_1

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v2, v1

    .line 35
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    const v4, 0x7f140573

    .line 48
    .line 49
    .line 50
    const v5, 0x7f140ba4

    .line 51
    .line 52
    .line 53
    const v6, 0x7f140ba3

    .line 54
    .line 55
    .line 56
    if-eqz v3, :cond_7

    .line 57
    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 63
    .line 64
    if-eqz p1, :cond_4

    .line 65
    .line 66
    invoke-virtual {p1, v6}, Landroid/widget/TextView;->setText(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 71
    .line 72
    if-eqz p1, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1, v5}, Landroid/widget/TextView;->setText(I)V

    .line 75
    .line 76
    .line 77
    :cond_4
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 78
    .line 79
    if-eqz p1, :cond_e

    .line 80
    .line 81
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 90
    .line 91
    if-eqz p1, :cond_6

    .line 92
    .line 93
    const v0, 0x7f140aef

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 97
    .line 98
    .line 99
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    const v1, 0x7f140574

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/commerce/fragments/p;->l1(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_7
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isFamily()Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_b

    .line 121
    .line 122
    if-eqz v2, :cond_8

    .line 123
    .line 124
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 125
    .line 126
    if-eqz p1, :cond_9

    .line 127
    .line 128
    invoke-virtual {p1, v6}, Landroid/widget/TextView;->setText(I)V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 133
    .line 134
    if-eqz p1, :cond_9

    .line 135
    .line 136
    invoke-virtual {p1, v5}, Landroid/widget/TextView;->setText(I)V

    .line 137
    .line 138
    .line 139
    :cond_9
    :goto_3
    new-instance p1, Landroid/text/SpannableStringBuilder;

    .line 140
    .line 141
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    const v2, 0x7f140572

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    const-string v2, "getString(...)"

    .line 153
    .line 154
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v2, "FA233B"

    .line 158
    .line 159
    const-string v3, "0088FF"

    .line 160
    .line 161
    invoke-static {v0, v2, v3}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    sget-object v2, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 166
    .line 167
    invoke-static {v0, v1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    const-string v2, "null cannot be cast to non-null type android.text.Spannable"

    .line 172
    .line 173
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    check-cast v0, Landroid/text/Spannable;

    .line 177
    .line 178
    invoke-direct {p1, v0}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 182
    .line 183
    if-eqz v0, :cond_a

    .line 184
    .line 185
    const-string v2, "\n"

    .line 186
    .line 187
    invoke-virtual {p1, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    invoke-virtual {p1, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 200
    .line 201
    .line 202
    :cond_a
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 203
    .line 204
    if-eqz p1, :cond_e

    .line 205
    .line 206
    new-instance v0, Lcom/apple/android/music/commerce/fragments/t;

    .line 207
    .line 208
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/commerce/fragments/t;-><init>(Landroidx/fragment/app/DialogFragment;I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :cond_b
    if-eqz v2, :cond_c

    .line 216
    .line 217
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 218
    .line 219
    if-eqz p1, :cond_d

    .line 220
    .line 221
    invoke-virtual {p1, v6}, Landroid/widget/TextView;->setText(I)V

    .line 222
    .line 223
    .line 224
    goto :goto_4

    .line 225
    :cond_c
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 226
    .line 227
    if-eqz p1, :cond_d

    .line 228
    .line 229
    invoke-virtual {p1, v5}, Landroid/widget/TextView;->setText(I)V

    .line 230
    .line 231
    .line 232
    :cond_d
    :goto_4
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 233
    .line 234
    if-eqz p1, :cond_e

    .line 235
    .line 236
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 241
    .line 242
    .line 243
    :cond_e
    return-void
.end method
