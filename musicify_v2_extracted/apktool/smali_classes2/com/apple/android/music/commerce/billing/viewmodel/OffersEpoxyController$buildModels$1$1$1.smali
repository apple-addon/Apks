.class public final Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->buildModels(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/H0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J+\u0010\t\u001a\u00020\u00082\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "com/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1",
        "Lcom/airbnb/epoxy/b0;",
        "Lcom/apple/android/music/H0;",
        "Lcom/airbnb/epoxy/l$a;",
        "model",
        "view",
        "",
        "position",
        "",
        "onModelBound",
        "(Lcom/apple/android/music/H0;Lcom/airbnb/epoxy/l$a;I)V",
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
.field final synthetic $data:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $offer:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

.field final synthetic this$0:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            "Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->$offer:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->$data:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Ljava/util/List;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->onModelBound$lambda$0(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Ljava/util/List;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final onModelBound$lambda$0(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Ljava/util/List;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->getViewModel()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-interface {p3, v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->setSelectedSku(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 p3, 0x1

    .line 16
    invoke-interface {p1, p3}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->setSelectedSku(Z)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->getViewModel()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p3, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->updateUserSelectedOffer(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public bridge synthetic onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/H0;

    check-cast p2, Lcom/airbnb/epoxy/l$a;

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->onModelBound(Lcom/apple/android/music/H0;Lcom/airbnb/epoxy/l$a;I)V

    return-void
.end method

.method public onModelBound(Lcom/apple/android/music/H0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 1

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->$offer:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    iget-object p3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    invoke-virtual {p3}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->getViewModel()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    move-result-object p3

    invoke-virtual {p3}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    move-result-object p3

    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    if-eqz p2, :cond_1

    .line 3
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    if-eqz p1, :cond_1

    .line 4
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    if-eqz p1, :cond_1

    const/4 p3, 0x1

    invoke-virtual {p1, p3}, Landroid/view/View;->setSelected(Z)V

    goto :goto_0

    :cond_0
    if-eqz p2, :cond_1

    .line 5
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    if-eqz p1, :cond_1

    .line 6
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    if-eqz p1, :cond_1

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, Landroid/view/View;->setSelected(Z)V

    :cond_1
    :goto_0
    if-eqz p2, :cond_2

    .line 7
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    if-eqz p1, :cond_2

    .line 8
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    if-eqz p1, :cond_2

    iget-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    iget-object p3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->$offer:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->$data:Ljava/util/List;

    new-instance v0, Lcom/apple/android/music/commerce/billing/viewmodel/b;

    invoke-direct {v0, p3, p2, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/b;-><init>(Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Ljava/util/List;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_2
    return-void
.end method
