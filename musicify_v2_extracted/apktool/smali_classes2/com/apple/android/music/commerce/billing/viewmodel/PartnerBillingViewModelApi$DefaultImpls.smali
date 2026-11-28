.class public final Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$DefaultImpls;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DefaultImpls"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static getStudentVerificationStatus(Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;->access$getStudentVerificationStatus$jd(Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static updateUnidaysStatus(Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;->access$updateUnidaysStatus$jd(Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
