.class public final Lru/rustore/sdk/pay/internal/sm;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lru/rustore/sdk/pay/internal/o1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lru/rustore/sdk/pay/internal/u1;Lru/rustore/sdk/pay/internal/o1;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "authorizedSessionProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "authorizedSessionDeserializer"

    .line 12
    .line 13
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/sm;->a:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/sm;->b:Lru/rustore/sdk/pay/internal/o1;

    .line 22
    .line 23
    return-void
.end method
