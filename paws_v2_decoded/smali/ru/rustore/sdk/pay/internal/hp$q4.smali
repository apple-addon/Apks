.class public final Lru/rustore/sdk/pay/internal/hp$q4;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/hp;-><init>(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/hp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/hp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$q4;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/od;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hp$q4;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 4
    .line 5
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/hp;->b:Lru/rustore/sdk/pay/model/ConsoleApplicationId;

    .line 6
    .line 7
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->P:Lkotlin/Lazy;

    .line 8
    .line 9
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lru/rustore/sdk/pay/internal/y9;

    .line 14
    .line 15
    new-instance v3, Lru/rustore/sdk/pay/internal/fd;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v2, v1, v3}, Lru/rustore/sdk/pay/internal/od;-><init>(Lru/rustore/sdk/pay/model/ConsoleApplicationId;Lru/rustore/sdk/pay/internal/y9;Lru/rustore/sdk/pay/internal/fd;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method
