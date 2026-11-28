.class public final Lru/rustore/sdk/pay/internal/tk;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/uc;

.field public final b:Lru/rustore/sdk/pay/internal/es;

.field public final c:Lru/rustore/sdk/pay/internal/b7;

.field public final d:Lru/rustore/sdk/pay/internal/n;

.field public final e:Lru/rustore/sdk/pay/internal/po;

.field public final f:Lru/rustore/sdk/pay/internal/mi;

.field public final g:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/n;Lru/rustore/sdk/pay/internal/b7;Lru/rustore/sdk/pay/internal/r9;Lru/rustore/sdk/pay/internal/uc;Lru/rustore/sdk/pay/internal/mi;Lru/rustore/sdk/pay/internal/po;Lru/rustore/sdk/pay/internal/es;)V
    .locals 1

    .line 1
    const-string v0, "paymentRepository"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "successUrlRepository"

    .line 7
    .line 8
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "failureUrlRepository"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "activePurchaseStateRepository"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "sdkThemeRepository"

    .line 22
    .line 23
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "purchaseEventRepository"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "logger"

    .line 32
    .line 33
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/tk;->a:Lru/rustore/sdk/pay/internal/uc;

    .line 40
    .line 41
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/tk;->b:Lru/rustore/sdk/pay/internal/es;

    .line 42
    .line 43
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/tk;->c:Lru/rustore/sdk/pay/internal/b7;

    .line 44
    .line 45
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/tk;->d:Lru/rustore/sdk/pay/internal/n;

    .line 46
    .line 47
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/tk;->e:Lru/rustore/sdk/pay/internal/po;

    .line 48
    .line 49
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/tk;->f:Lru/rustore/sdk/pay/internal/mi;

    .line 50
    .line 51
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/tk;->g:Lru/rustore/sdk/pay/internal/r9;

    .line 52
    .line 53
    return-void
.end method
