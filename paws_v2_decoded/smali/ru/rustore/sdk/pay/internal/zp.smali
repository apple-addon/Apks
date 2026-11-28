.class public final Lru/rustore/sdk/pay/internal/zp;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/xc;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/xc;)V
    .locals 1

    .line 1
    const-string v0, "repository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/zp;->a:Lru/rustore/sdk/pay/internal/xc;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/vc;)V
    .locals 1

    .line 1
    const-string v0, "paymentType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/zp;->a:Lru/rustore/sdk/pay/internal/xc;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/xc;->a:Lru/rustore/sdk/pay/internal/wc;

    .line 12
    .line 13
    iput-object p1, v0, Lru/rustore/sdk/pay/internal/wc;->a:Lru/rustore/sdk/pay/internal/vc;

    .line 14
    .line 15
    return-void
.end method
