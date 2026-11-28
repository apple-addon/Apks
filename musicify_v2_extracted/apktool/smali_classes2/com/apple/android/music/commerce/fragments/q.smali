.class public final synthetic Lcom/apple/android/music/commerce/fragments/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/q;->b:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/q;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/q;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/util/List;

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/library2/e;->e:I

    .line 11
    .line 12
    const-string p0, "headerSectionsList"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Lcom/apple/android/music/library2/e;

    .line 18
    .line 19
    iget-object p0, v0, Lcom/apple/android/music/library2/e;->c:Lcom/apple/android/music/library2/LibraryEditEpoxyController;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void

    .line 27
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/commerce/fragments/OffersFragment;

    .line 30
    .line 31
    iget-object p0, v0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->f:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    const/4 p1, 0x1

    .line 38
    const/4 v1, 0x0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0, v1, v1}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 42
    .line 43
    .line 44
    iget-object p0, v0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 45
    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getOffersToDisplay()V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/commerce/fragments/OffersFragment;->h:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 60
    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 64
    .line 65
    .line 66
    :cond_3
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->restartService()V

    .line 74
    .line 75
    .line 76
    :goto_0
    return-void

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
