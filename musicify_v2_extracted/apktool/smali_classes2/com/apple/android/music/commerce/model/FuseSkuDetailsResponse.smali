.class public final Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\t\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\nR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\u0015\u001a\u0004\u0008\u001b\u0010\u0017\"\u0004\u0008\u001c\u0010\u0019R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008\u001e\u0010 \"\u0004\u0008!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010\u0015\u001a\u0004\u0008$\u0010\u0017\"\u0004\u0008%\u0010\u0019\u00a8\u0006&"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
        "",
        "<init>",
        "()V",
        "Lcom/android/billingclient/api/d;",
        "billingResult",
        "Lcom/android/billingclient/api/d;",
        "getBillingResult",
        "()Lcom/android/billingclient/api/d;",
        "setBillingResult",
        "(Lcom/android/billingclient/api/d;)V",
        "",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
        "skuList",
        "Ljava/util/List;",
        "getSkuList",
        "()Ljava/util/List;",
        "setSkuList",
        "(Ljava/util/List;)V",
        "",
        "defaultSkuId",
        "Ljava/lang/String;",
        "getDefaultSkuId",
        "()Ljava/lang/String;",
        "setDefaultSkuId",
        "(Ljava/lang/String;)V",
        "studentVerificationUrl",
        "getStudentVerificationUrl",
        "setStudentVerificationUrl",
        "",
        "isVerifiedStudent",
        "Z",
        "()Z",
        "setVerifiedStudent",
        "(Z)V",
        "currentSkuId",
        "getCurrentSkuId",
        "setCurrentSkuId",
        "SV_MediaApi_release"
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
.field private billingResult:Lcom/android/billingclient/api/d;

.field private currentSkuId:Ljava/lang/String;

.field private defaultSkuId:Ljava/lang/String;

.field private isVerifiedStudent:Z

.field private skuList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            ">;"
        }
    .end annotation
.end field

.field private studentVerificationUrl:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getBillingResult()Lcom/android/billingclient/api/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->billingResult:Lcom/android/billingclient/api/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentSkuId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->currentSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDefaultSkuId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->defaultSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSkuList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->skuList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStudentVerificationUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->studentVerificationUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isVerifiedStudent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->isVerifiedStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setBillingResult(Lcom/android/billingclient/api/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->billingResult:Lcom/android/billingclient/api/d;

    .line 2
    .line 3
    return-void
.end method

.method public final setCurrentSkuId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->currentSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setDefaultSkuId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->defaultSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setSkuList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->skuList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public final setStudentVerificationUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->studentVerificationUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setVerifiedStudent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->isVerifiedStudent:Z

    .line 2
    .line 3
    return-void
.end method
