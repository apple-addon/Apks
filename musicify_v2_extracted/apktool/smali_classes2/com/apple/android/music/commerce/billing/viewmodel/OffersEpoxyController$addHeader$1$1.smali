.class public final Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->addHeader()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/I0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J+\u0010\t\u001a\u00020\u00082\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "com/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1",
        "Lcom/airbnb/epoxy/b0;",
        "Lcom/apple/android/music/I0;",
        "Lcom/airbnb/epoxy/l$a;",
        "model",
        "view",
        "",
        "position",
        "",
        "onModelBound",
        "(Lcom/apple/android/music/I0;Lcom/airbnb/epoxy/l$a;I)V",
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
.field final synthetic this$0:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1;->onModelBound$lambda$0(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final onModelBound$lambda$0(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;->getViewModel()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->closePage()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/I0;

    check-cast p2, Lcom/airbnb/epoxy/l$a;

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1;->onModelBound(Lcom/apple/android/music/I0;Lcom/airbnb/epoxy/l$a;I)V

    return-void
.end method

.method public onModelBound(Lcom/apple/android/music/I0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    if-eqz p2, :cond_0

    .line 2
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    if-eqz p1, :cond_0

    const p2, 0x7f0a0264

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/t;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/t;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_0
    return-void
.end method
