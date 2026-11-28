.class public final Lru/rustore/sdk/pay/internal/x;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/z;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/z;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/x;->a:Lru/rustore/sdk/pay/internal/z;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/x;->b:Ljava/lang/String;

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
    .locals 6

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/ym$b;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/x;->a:Lru/rustore/sdk/pay/internal/z;

    .line 4
    .line 5
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/x;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v3, Lkotlin/collections/builders/MapBuilder;

    .line 11
    .line 12
    invoke-direct {v3}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/z;->d:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    const-string v5, "packageName"

    .line 22
    .line 23
    invoke-virtual {v3, v5, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/z;->c:Lru/rustore/sdk/pay/internal/m0;

    .line 27
    .line 28
    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/m0;->a()Ljava/util/ArrayList;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v4, "signature"

    .line 33
    .line 34
    invoke-virtual {v3, v4, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    const-string v1, "localUserId"

    .line 40
    .line 41
    invoke-virtual {v3, v1, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-virtual {v3}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    new-instance v2, Lorg/json/JSONObject;

    .line 49
    .line 50
    invoke-direct {v2, v1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-string v2, "\\"

    .line 58
    .line 59
    const-string v3, ""

    .line 60
    .line 61
    invoke-static {v1, v2, v3}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {}, Lkotlin/collections/MapsKt;->А()Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const-string v3, "v2/monetization/api/token/anonymous"

    .line 70
    .line 71
    invoke-direct {v0, v3, v2, v1}, Lru/rustore/sdk/pay/internal/ym$b;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/x;->a:Lru/rustore/sdk/pay/internal/z;

    .line 75
    .line 76
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/z;->b:Lru/rustore/sdk/pay/internal/w;

    .line 77
    .line 78
    new-instance v1, Lkotlin/Pair;

    .line 79
    .line 80
    const-string v2, "https://api-m.rustore.ru/"

    .line 81
    .line 82
    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return-object v1
.end method
