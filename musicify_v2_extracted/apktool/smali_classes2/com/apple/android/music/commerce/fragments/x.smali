.class public final synthetic Lcom/apple/android/music/commerce/fragments/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/x;->a:Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/x;->a:Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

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
    move-result v2

    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setPurchaseSuccessful(Z)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    :goto_0
    if-nez p1, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eq v2, v1, :cond_5

    .line 35
    .line 36
    :goto_1
    if-nez p1, :cond_3

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    const/4 v1, 0x6

    .line 44
    if-ne p1, v1, :cond_4

    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_4
    :goto_2
    return-void

    .line 48
    :cond_5
    :goto_3
    invoke-virtual {p0, v0, v0}, Lcom/apple/android/music/commerce/fragments/p;->j1(ZZ)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
