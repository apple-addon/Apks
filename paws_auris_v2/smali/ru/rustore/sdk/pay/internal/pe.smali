.class public final Lru/rustore/sdk/pay/internal/pe;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/he;

.field public final b:Lru/rustore/sdk/pay/internal/ne;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/he;Lru/rustore/sdk/pay/internal/ne;)V
    .locals 1

    .line 1
    const-string v0, "dataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pspConsentMapper"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/pe;->a:Lru/rustore/sdk/pay/internal/he;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/pe;->b:Lru/rustore/sdk/pay/internal/ne;

    .line 17
    .line 18
    return-void
.end method
