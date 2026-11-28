.class public final Lru/rustore/sdk/pay/internal/d7$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/d7;-><init>(Lru/rustore/sdk/pay/internal/f7;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/d7;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/d7;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/d7$a;->a:Lru/rustore/sdk/pay/internal/d7;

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d7$a;->a:Lru/rustore/sdk/pay/internal/d7;

    .line 2
    .line 3
    new-instance v1, Lkotlin/collections/builders/MapBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/d7;->a:Lru/rustore/sdk/pay/internal/f7;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/d7;->a:Lru/rustore/sdk/pay/internal/f7;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const-string v2, "https://api-m.rustore.ru/product-catalog-gateway/"

    .line 19
    .line 20
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/d7;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v3, "https://api.rustore.ru/product-catalog-gateway/"

    .line 25
    .line 26
    invoke-static {v3}, Lru/rustore/sdk/pay/internal/d7;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-nez v4, :cond_0

    .line 39
    .line 40
    invoke-virtual {v1, v2, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/d7;->a:Lru/rustore/sdk/pay/internal/f7;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/d7;->a:Lru/rustore/sdk/pay/internal/f7;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    const-string v0, "https://api-m.rustore.ru/"

    .line 54
    .line 55
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/d7;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v2, "https://api.rustore.ru/"

    .line 60
    .line 61
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/d7;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    if-eqz v2, :cond_1

    .line 68
    .line 69
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-nez v3, :cond_1

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    :cond_1
    invoke-virtual {v1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    return-object v0
.end method
