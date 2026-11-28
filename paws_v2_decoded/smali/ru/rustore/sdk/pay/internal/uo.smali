.class public final Lru/rustore/sdk/pay/internal/uo;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/to$a;

.field public final b:Lru/rustore/sdk/pay/internal/to$b;

.field public final c:Lru/rustore/sdk/pay/internal/to$c;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/to$a;Lru/rustore/sdk/pay/internal/to$b;Lru/rustore/sdk/pay/internal/to$c;)V
    .locals 1

    .line 1
    const-string v0, "onSuccess"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onClose"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onErrorReceived"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/uo;->a:Lru/rustore/sdk/pay/internal/to$a;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/uo;->b:Lru/rustore/sdk/pay/internal/to$b;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/uo;->c:Lru/rustore/sdk/pay/internal/to$c;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final handleClose()V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/uo;->b:Lru/rustore/sdk/pay/internal/to$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/to$b;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/uo;->c:Lru/rustore/sdk/pay/internal/to$c;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/to$c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final handleSuccess()V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/uo;->a:Lru/rustore/sdk/pay/internal/to$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/to$a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
