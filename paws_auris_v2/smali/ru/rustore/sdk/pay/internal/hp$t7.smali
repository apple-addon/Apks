.class public final Lru/rustore/sdk/pay/internal/hp$t7;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$t7;->a:Lru/rustore/sdk/pay/internal/hp;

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
    new-instance v0, Lru/rustore/sdk/pay/internal/ho;

    .line 2
    .line 3
    new-instance v1, Lru/rustore/sdk/pay/internal/io;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lru/rustore/sdk/pay/internal/qo;

    .line 9
    .line 10
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/hp$t7;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 11
    .line 12
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->c:Ljava/util/Map;

    .line 13
    .line 14
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/internal/qo;-><init>(Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lru/rustore/sdk/pay/internal/ro;

    .line 18
    .line 19
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-direct {v0, v1, v2, v3}, Lru/rustore/sdk/pay/internal/ho;-><init>(Lru/rustore/sdk/pay/internal/io;Lru/rustore/sdk/pay/internal/qo;Lru/rustore/sdk/pay/internal/ro;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method
