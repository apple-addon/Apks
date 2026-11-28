.class public final Lru/rustore/sdk/pay/internal/df;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ff;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ff;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/df;->a:Lru/rustore/sdk/pay/internal/ff;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/df;->b:Ljava/lang/String;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/ym$a;

    .line 2
    .line 3
    const-string v0, "requestType"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/df;->a:Lru/rustore/sdk/pay/internal/ff;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ff;->a:Lru/rustore/sdk/pay/internal/y9;

    .line 11
    .line 12
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/df;->b:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lru/rustore/sdk/pay/internal/y9;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/ym;)Lru/rustore/sdk/reactive/single/Single;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
