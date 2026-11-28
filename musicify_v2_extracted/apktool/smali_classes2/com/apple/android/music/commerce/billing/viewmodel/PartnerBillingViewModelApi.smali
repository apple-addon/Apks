.class public interface abstract Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion;,
        Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008f\u0018\u0000 #2\u00020\u0001:\u0001#J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&J\u0010\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H&J\u001c\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00080\u0003H&J\u000e\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u0003H&J\u000e\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u000e\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0003H&J\u000e\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0003H&J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0008\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u0018\u001a\u00020\u00122\u0008\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\u001c\u0010\u0019\u001a\u00020\u001a2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0008\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0016J`\u0010\u001b\u001a\u0004\u0018\u00010\u001c2&\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001ej\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u0001` 2&\u0010!\u001a\"\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001ej\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u0001` H\u0096@\u00a2\u0006\u0002\u0010\"\u00a8\u0006$\u00c0\u0006\u0003"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;",
        "",
        "getOffersLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
        "getDefaultOfferLiveData",
        "Lcom/apple/android/music/commerce/model/CommerceOffer;",
        "getPageAction",
        "Lkotlin/Pair;",
        "",
        "Landroid/os/Bundle;",
        "getSkuDetailsLiveData",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
        "getIsReadyLiveData",
        "",
        "getPurchaseResultLiveData",
        "getPCResultLiveData",
        "launchBillingFlow",
        "",
        "activity",
        "Landroid/app/Activity;",
        "newSku",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "params",
        "launchPCFlow",
        "getStudentVerificationStatus",
        "Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;",
        "updateUnidaysStatus",
        "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;",
        "headerParams",
        "Ljava/util/HashMap;",
        "",
        "Lkotlin/collections/HashMap;",
        "bodyParams",
        "(Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Companion",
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
.field public static final Companion:Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion;

.field public static final PAGE_ACTION_CLOSE:I = 0x1

.field public static final PAGE_ACTION_DIALOG:I = 0x69

.field public static final PAGE_ACTION_HIDE_LOADER:I = 0x68

.field public static final PAGE_ACTION_LAUNCH_STUDENT_FLOW:I = 0x3

.field public static final PAGE_ACTION_REFRESH:I = 0x2

.field public static final PAGE_ACTION_SHOW_LOADER:I = 0x67


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion;->$$INSTANCE:Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;->Companion:Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion;

    .line 4
    .line 5
    return-void
.end method

.method public static synthetic access$getStudentVerificationStatus$jd(Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;->getStudentVerificationStatus(Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$updateUnidaysStatus$jd(Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;->updateUnidaysStatus(Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static updateUnidaysStatus$suspendImpl(Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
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

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$updateUnidaysStatus$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$updateUnidaysStatus$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$updateUnidaysStatus$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$updateUnidaysStatus$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v7, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$updateUnidaysStatus$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$updateUnidaysStatus$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$updateUnidaysStatus$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$updateUnidaysStatus$1;->label:I

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    if-ne v0, v1, :cond_1

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    if-eqz p2, :cond_5

    .line 54
    .line 55
    const-string p0, "ud_s"

    .line 56
    .line 57
    invoke-virtual {p2, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    move-object v3, p0

    .line 62
    check-cast v3, Ljava/lang/String;

    .line 63
    .line 64
    if-eqz v3, :cond_5

    .line 65
    .line 66
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-eqz p0, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const-string p0, "ud_h"

    .line 74
    .line 75
    invoke-virtual {p2, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    move-object v4, p0

    .line 80
    check-cast v4, Ljava/lang/String;

    .line 81
    .line 82
    const-string p0, "ud_t"

    .line 83
    .line 84
    invoke-virtual {p2, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    move-object v5, p0

    .line 89
    check-cast v5, Ljava/lang/String;

    .line 90
    .line 91
    const-string p0, "type"

    .line 92
    .line 93
    invoke-virtual {p2, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    move-object v6, p0

    .line 98
    check-cast v6, Ljava/lang/String;

    .line 99
    .line 100
    move p0, v1

    .line 101
    new-instance v1, LJ7/b;

    .line 102
    .line 103
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 104
    .line 105
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-direct {v1, p2}, LJ7/b;-><init>(Landroid/content/Context;)V

    .line 110
    .line 111
    .line 112
    iput p0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$updateUnidaysStatus$1;->label:I

    .line 113
    .line 114
    move-object v2, p1

    .line 115
    invoke-virtual/range {v1 .. v7}, LJ7/b;->updateUnidaysStatus(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    if-ne p0, p3, :cond_4

    .line 120
    .line 121
    return-object p3

    .line 122
    :cond_4
    :goto_2
    check-cast p0, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 123
    .line 124
    return-object p0

    .line 125
    :cond_5
    :goto_3
    const/4 p0, 0x0

    .line 126
    return-object p0
.end method


# virtual methods
.method public abstract getDefaultOfferLiveData()Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getIsReadyLiveData()Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getOffersLiveData()Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getPCResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getPageAction()Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Landroid/os/Bundle;",
            ">;>;"
        }
    .end annotation
.end method

.method public abstract getPurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;"
        }
    .end annotation
.end method

.method public getStudentVerificationStatus(Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->isStudent()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 p0, 0x0

    .line 17
    :goto_0
    if-eqz p0, :cond_5

    .line 18
    .line 19
    if-eqz p2, :cond_4

    .line 20
    .line 21
    const-string p0, "pageParams"

    .line 22
    .line 23
    invoke-virtual {p2, p0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    instance-of p1, p0, Ljava/util/HashMap;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    check-cast p0, Ljava/util/HashMap;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    :goto_1
    if-nez p0, :cond_3

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_3
    sget-object p0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;->STUDENT_VERIFIED:Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_4
    :goto_2
    sget-object p0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;->STUDENT_NEEDS_VERIFICATION:Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_5
    sget-object p0, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;->NON_STUDENT:Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi$Companion$VerificationStatus;

    .line 45
    .line 46
    return-object p0
.end method

.method public abstract launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V
.end method

.method public abstract launchPCFlow(Landroid/os/Bundle;)V
.end method

.method public updateUnidaysStatus(Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;->updateUnidaysStatus$suspendImpl(Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
