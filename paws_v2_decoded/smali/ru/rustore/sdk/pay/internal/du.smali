.class public final Lru/rustore/sdk/pay/internal/du;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/cu$a;

.field public final b:Lru/rustore/sdk/pay/internal/cu$b;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/cu$a;Lru/rustore/sdk/pay/internal/cu$b;)V
    .locals 1

    .line 1
    const-string v0, "onPaymentInfoLoaded"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onErrorReceived"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/du;->a:Lru/rustore/sdk/pay/internal/cu$a;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/du;->b:Lru/rustore/sdk/pay/internal/cu$b;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final handleError(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "errorResponse"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/du;->b:Lru/rustore/sdk/pay/internal/cu$b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/cu$b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setPayInfo(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/du;->a:Lru/rustore/sdk/pay/internal/cu$a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/cu$a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method
