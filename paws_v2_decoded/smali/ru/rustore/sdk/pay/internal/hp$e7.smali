.class public final Lru/rustore/sdk/pay/internal/hp$e7;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$e7;->a:Lru/rustore/sdk/pay/internal/hp;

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
    .locals 3

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/yl;

    .line 2
    .line 3
    new-instance v1, Lru/rustore/sdk/pay/internal/tl;

    .line 4
    .line 5
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/hp$e7;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 6
    .line 7
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->j0:Lkotlin/Lazy;

    .line 8
    .line 9
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lru/rustore/sdk/pay/internal/xl;

    .line 14
    .line 15
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/tl;-><init>(Lru/rustore/sdk/pay/internal/xl;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1}, Lru/rustore/sdk/pay/internal/yl;-><init>(Lru/rustore/sdk/pay/internal/tl;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method
