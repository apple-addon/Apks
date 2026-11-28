.class public final synthetic Lcom/apple/android/music/commerce/fragments/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

.field public final synthetic b:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/h;->a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/h;->b:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/h;->a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->M:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;->setNoLongerStudentFlow(Z)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/h;->b:Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->s1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
