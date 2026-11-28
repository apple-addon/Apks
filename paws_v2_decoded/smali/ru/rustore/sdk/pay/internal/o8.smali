.class public final Lru/rustore/sdk/pay/internal/o8;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final a:Lru/rustore/sdk/pay/internal/o8;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/o8;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lru/rustore/sdk/pay/internal/o8;->a:Lru/rustore/sdk/pay/internal/o8;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/jp;

    .line 2
    .line 3
    const-string v0, "session"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Lru/rustore/sdk/pay/internal/jp;->d()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    new-instance p1, Lru/rustore/sdk/pay/model/PurchaseAvailabilityResult$Unavailable;

    .line 19
    .line 20
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$EmptyPaymentTokenException;

    .line 21
    .line 22
    invoke-direct {v0}, Lru/rustore/sdk/pay/model/RuStorePaymentException$EmptyPaymentTokenException;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p1, v0}, Lru/rustore/sdk/pay/model/PurchaseAvailabilityResult$Unavailable;-><init>(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_0
    sget-object p1, Lru/rustore/sdk/pay/model/PurchaseAvailabilityResult$Available;->INSTANCE:Lru/rustore/sdk/pay/model/PurchaseAvailabilityResult$Available;

    .line 30
    .line 31
    return-object p1
.end method
