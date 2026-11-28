.class public final synthetic Lcom/apple/android/music/commerce/billing/viewmodel/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

.field public final synthetic b:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/a;->a:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/a;->b:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/a;->b:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/a;->a:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 6
    .line 7
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->a(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
