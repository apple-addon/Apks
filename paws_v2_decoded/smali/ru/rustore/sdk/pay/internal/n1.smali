.class public final Lru/rustore/sdk/pay/internal/n1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/h1;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/ym;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/jp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;Lru/rustore/sdk/pay/internal/jp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/n1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/n1;->b:Lru/rustore/sdk/pay/internal/ym;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/n1;->c:Lru/rustore/sdk/pay/internal/jp;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/n1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/n1;->b:Lru/rustore/sdk/pay/internal/ym;

    .line 11
    .line 12
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/n1;->c:Lru/rustore/sdk/pay/internal/jp;

    .line 13
    .line 14
    invoke-static {v0, v1, v2, p1}, Lru/rustore/sdk/pay/internal/h1;->a(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;Lru/rustore/sdk/pay/internal/jp;Ljava/lang/String;)Lru/rustore/sdk/pay/internal/n9;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
