.class public final Lru/rustore/sdk/pay/internal/x9;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/y9;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/ym;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/y9;Lru/rustore/sdk/pay/internal/ym;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/x9;->a:Lru/rustore/sdk/pay/internal/y9;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/x9;->b:Lru/rustore/sdk/pay/internal/ym;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "resolvedHost"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/x9;->a:Lru/rustore/sdk/pay/internal/y9;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/x9;->b:Lru/rustore/sdk/pay/internal/ym;

    .line 11
    .line 12
    invoke-static {v0, p1, v1}, Lru/rustore/sdk/pay/internal/y9;->a(Lru/rustore/sdk/pay/internal/y9;Ljava/lang/String;Lru/rustore/sdk/pay/internal/ym;)Lru/rustore/sdk/pay/internal/n9;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
