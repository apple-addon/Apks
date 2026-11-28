.class public final Lru/rustore/sdk/pay/internal/c0;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/g0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lru/rustore/sdk/pay/internal/g0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/c0;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/c0;->b:Lru/rustore/sdk/pay/internal/g0;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/c0;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/c0;->b:Lru/rustore/sdk/pay/internal/g0;

    .line 6
    .line 7
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/g0;->d:Lru/rustore/sdk/pay/internal/i9;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/i9;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return-object v0
.end method
