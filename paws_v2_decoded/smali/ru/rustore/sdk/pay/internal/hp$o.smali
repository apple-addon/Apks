.class public final Lru/rustore/sdk/pay/internal/hp$o;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$o;->a:Lru/rustore/sdk/pay/internal/hp;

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
    new-instance v0, Lru/rustore/sdk/pay/internal/m0;

    .line 2
    .line 3
    new-instance v1, Lru/rustore/sdk/pay/internal/k5;

    .line 4
    .line 5
    new-instance v2, Lru/rustore/sdk/pay/internal/z7;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lru/rustore/sdk/pay/internal/y7;

    .line 11
    .line 12
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-direct {v1, v2, v3}, Lru/rustore/sdk/pay/internal/k5;-><init>(Lru/rustore/sdk/pay/internal/z7;Lru/rustore/sdk/pay/internal/y7;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/hp$o;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 19
    .line 20
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->a:Landroid/content/Context;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/internal/m0;-><init>(Lru/rustore/sdk/pay/internal/k5;Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method
