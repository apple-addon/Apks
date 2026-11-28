.class public final Lru/rustore/sdk/pay/internal/hp$l;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$l;->a:Lru/rustore/sdk/pay/internal/hp;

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
    .locals 5

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hp$l;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->P:Lkotlin/Lazy;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lru/rustore/sdk/pay/internal/y9;

    .line 10
    .line 11
    new-instance v1, Lru/rustore/sdk/pay/internal/w;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/hp$l;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 17
    .line 18
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/hp;->a:Landroid/content/Context;

    .line 19
    .line 20
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->G:Lkotlin/Lazy;

    .line 21
    .line 22
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lru/rustore/sdk/pay/internal/m0;

    .line 27
    .line 28
    new-instance v4, Lru/rustore/sdk/pay/internal/z;

    .line 29
    .line 30
    invoke-direct {v4, v0, v1, v2, v3}, Lru/rustore/sdk/pay/internal/z;-><init>(Lru/rustore/sdk/pay/internal/y9;Lru/rustore/sdk/pay/internal/w;Lru/rustore/sdk/pay/internal/m0;Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    return-object v4
.end method
