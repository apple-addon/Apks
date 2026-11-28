.class public final Lru/rustore/sdk/pay/internal/jf;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/k9;

.field public final b:Lru/rustore/sdk/pay/internal/z3;

.field public final c:Lru/rustore/sdk/pay/internal/gf;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/k9;Lru/rustore/sdk/pay/internal/z3;Lru/rustore/sdk/pay/internal/gf;)V
    .locals 1

    .line 1
    const-string v0, "networkPublicKeyDataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "cachedPublicKeyDataSource"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "mapper"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jf;->a:Lru/rustore/sdk/pay/internal/k9;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/jf;->b:Lru/rustore/sdk/pay/internal/z3;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/jf;->c:Lru/rustore/sdk/pay/internal/gf;

    .line 24
    .line 25
    return-void
.end method
