.class public abstract Lru/rustore/sdk/pay/model/RuStorePaymentException;
.super Ljava/lang/Exception;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/pay/model/RuStorePaymentException$ApplicationSchemeWasNotProvided;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$EmptyPaymentTokenException;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$InvalidCardBindingIdException;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseCancelled;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$ProductPurchaseException;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientAlreadyExist;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidConsoleAppId;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaySignatureException;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;,
        Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;
    }
.end annotation


# instance fields
.field private final cause:Ljava/lang/Throwable;

.field private final message:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    iput-object p1, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException;->message:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException;->cause:Ljava/lang/Throwable;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    const/4 p4, 0x0

    if-eqz p3, :cond_0

    move-object p2, p4

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p4}, Lru/rustore/sdk/pay/model/RuStorePaymentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lru/rustore/sdk/pay/model/RuStorePaymentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public getCause()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException;->cause:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException;->message:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
