.class public final synthetic Lcom/apple/android/music/commerce/fragments/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/B;->a:Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/B;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/B;->a:Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/B;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPlayStoreIntent(Ljava/lang/String;)Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1, p0}, Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    invoke-static {p1, p0}, Lcom/apple/android/music/commerce/fragments/p;->d1(Lcom/apple/android/music/commerce/fragments/p;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
