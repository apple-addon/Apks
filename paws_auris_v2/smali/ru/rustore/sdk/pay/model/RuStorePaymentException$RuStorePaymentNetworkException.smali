.class public final Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;
.super Lru/rustore/sdk/pay/model/RuStorePaymentException;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/pay/model/RuStorePaymentException;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "RuStorePaymentNetworkException"
.end annotation


# instance fields
.field private final cause:Ljava/lang/Throwable;

.field private final code:Ljava/lang/String;

.field private final id:Ljava/lang/String;

.field private final message:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "id"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p3, p4, v0}, Lru/rustore/sdk/pay/model/RuStorePaymentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p1, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->code:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->id:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->message:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->cause:Ljava/lang/Throwable;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public getCause()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->cause:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->code:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->message:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
