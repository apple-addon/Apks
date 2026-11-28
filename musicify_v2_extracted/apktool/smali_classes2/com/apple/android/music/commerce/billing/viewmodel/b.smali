.class public final synthetic Lcom/apple/android/music/commerce/billing/viewmodel/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

.field public final synthetic c:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/b;->a:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/b;->b:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/b;->c:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/b;->c:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/b;->a:Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/b;->b:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 6
    .line 7
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1;->a(Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Ljava/util/List;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
