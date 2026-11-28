.class public final synthetic Lcom/apple/android/music/commerce/fragments/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/f;->a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/f;->a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->M:Ljava/lang/String;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->q1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/4 p1, 0x1

    .line 21
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setPurchaseSuccessful(Z)V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method
