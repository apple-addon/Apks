.class public final Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/TypedEpoxyController<",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014J\u0008\u0010\u0011\u001a\u00020\u000fH\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0018\u0010\n\u001a\n \u000c*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\r\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "viewModel",
        "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;",
        "<init>",
        "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)V",
        "getViewModel",
        "()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "buildModels",
        "",
        "data",
        "addHeader",
        "getPriceStringForDisplay",
        "fuseSku",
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


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final viewModel:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)V
    .locals 1

    .line 1
    const-string v0, "viewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/airbnb/epoxy/TypedEpoxyController;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->viewModel:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 10
    .line 11
    const-class p1, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method private final addHeader()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/I0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/I0;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "header"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 17
    .line 18
    .line 19
    iput-object v1, v0, Lcom/apple/android/music/I0;->k:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1;

    .line 20
    .line 21
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private final getPriceStringForDisplay(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getPriceFormatTemplate()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v0, p0

    .line 10
    :goto_0
    if-eqz v0, :cond_2

    .line 11
    .line 12
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOriginalPrice()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    const-string v1, ""

    .line 19
    .line 20
    :cond_1
    const-string v2, "@@price@@"

    .line 21
    .line 22
    invoke-static {v0, v2, v1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    move-object v0, p0

    .line 28
    :goto_1
    if-eqz p1, :cond_3

    .line 29
    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getOfferType()Lcom/apple/android/music/commerce/model/OfferType;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    :cond_3
    sget-object p1, Lcom/apple/android/music/commerce/model/OfferType;->FREE_TRIAL:Lcom/apple/android/music/commerce/model/OfferType;

    .line 35
    .line 36
    if-ne p0, p1, :cond_4

    .line 37
    .line 38
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 39
    .line 40
    const p0, 0x7f14081e

    .line 41
    .line 42
    .line 43
    const-string p1, "getString(...)"

    .line 44
    .line 45
    invoke-static {p0, p1}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/4 p1, 0x1

    .line 50
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_4
    return-object v0
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->buildModels(Ljava/util/List;)V

    return-void
.end method

.method public buildModels(Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->addHeader()V

    if-eqz p1, :cond_3

    .line 3
    move-object v2, p1

    check-cast v2, Ljava/lang/Iterable;

    .line 4
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    new-instance v4, Lcom/apple/android/music/H0;

    invoke-direct {v4}, Lcom/apple/android/music/H0;-><init>()V

    .line 7
    invoke-interface {v3}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getTitle()Ljava/lang/String;

    move-result-object v6

    new-array v7, v1, [Ljava/lang/CharSequence;

    aput-object v6, v7, v0

    .line 8
    invoke-virtual {v4, v5, v7}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 9
    invoke-interface {v3}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getTitle()Ljava/lang/String;

    move-result-object v5

    .line 10
    invoke-interface {v3}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isFamily()Z

    move-result v6

    if-eqz v6, :cond_0

    .line 11
    sget-object v6, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v6

    const v7, 0x7f140543

    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    const-string v7, " "

    .line 12
    invoke-static {v5, v7, v6}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 13
    new-instance v7, Landroid/text/SpannableString;

    invoke-direct {v7, v6}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    goto :goto_1

    .line 14
    :cond_0
    new-instance v7, Landroid/text/SpannableString;

    invoke-direct {v7, v5}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 15
    :goto_1
    new-instance v6, Landroid/text/style/StyleSpan;

    invoke-direct {v6, v1}, Landroid/text/style/StyleSpan;-><init>(I)V

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    goto :goto_2

    :cond_1
    move v5, v0

    :goto_2
    invoke-virtual {v7, v6, v0, v5, v0}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 16
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 17
    iput-object v7, v4, Lcom/apple/android/music/H0;->x:Landroid/text/SpannableString;

    .line 18
    invoke-direct {p0, v3}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->getPriceStringForDisplay(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;

    move-result-object v5

    .line 19
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 20
    iput-object v5, v4, Lcom/apple/android/music/H0;->y:Ljava/lang/String;

    .line 21
    iget-object v5, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->viewModel:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    invoke-virtual {v5}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getSelectedOffer()Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    move-result-object v5

    .line 22
    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    .line 23
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 24
    iput-boolean v1, v4, Lcom/apple/android/music/H0;->l:Z

    goto :goto_3

    .line 25
    :cond_2
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 26
    iput-boolean v0, v4, Lcom/apple/android/music/H0;->l:Z

    .line 27
    :goto_3
    new-instance v5, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;

    invoke-direct {v5, v3, p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;-><init>(Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Ljava/util/List;)V

    .line 28
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 29
    iput-object v5, v4, Lcom/apple/android/music/H0;->k:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;

    .line 30
    invoke-interface {p0, v4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto/16 :goto_0

    :cond_3
    return-void
.end method

.method public final getViewModel()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->viewModel:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    return-object p0
.end method
