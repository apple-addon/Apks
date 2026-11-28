.class public final Lru/rustore/sdk/pay/internal/ke;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/me;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/me;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ke;->a:Lru/rustore/sdk/pay/internal/me;

    .line 2
    .line 3
    iput-boolean p2, p0, Lru/rustore/sdk/pay/internal/ke;->b:Z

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
    .locals 4

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/ym$c;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ke;->a:Lru/rustore/sdk/pay/internal/me;

    .line 4
    .line 5
    iget-boolean v2, p0, Lru/rustore/sdk/pay/internal/ke;->b:Z

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lkotlin/collections/builders/MapBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "value"

    .line 20
    .line 21
    invoke-virtual {v1, v3, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lorg/json/JSONObject;

    .line 29
    .line 30
    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v2, "v1/monetization/api/agreement/PSP_BINDING"

    .line 38
    .line 39
    invoke-direct {v0, v2, v1}, Lru/rustore/sdk/pay/internal/ym$c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method
