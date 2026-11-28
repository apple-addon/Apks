.class public final Lru/rustore/sdk/pay/internal/hp$n2;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$n2;->a:Lru/rustore/sdk/pay/internal/hp;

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
    .locals 7

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/m7;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hp$n2;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 4
    .line 5
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->q2:Lkotlin/Lazy;

    .line 6
    .line 7
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lru/rustore/sdk/pay/internal/cb;

    .line 12
    .line 13
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/hp$n2;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 14
    .line 15
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->o2:Lkotlin/Lazy;

    .line 16
    .line 17
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lru/rustore/sdk/pay/internal/h6;

    .line 22
    .line 23
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/hp$n2;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 24
    .line 25
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->r2:Lkotlin/Lazy;

    .line 26
    .line 27
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Lru/rustore/sdk/pay/internal/ec;

    .line 32
    .line 33
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/hp$n2;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 34
    .line 35
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->s2:Lkotlin/Lazy;

    .line 36
    .line 37
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lru/rustore/sdk/pay/internal/t8;

    .line 42
    .line 43
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/hp$n2;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 44
    .line 45
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/hp;->m3:Lkotlin/Lazy;

    .line 46
    .line 47
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, Lru/rustore/sdk/pay/internal/k0;

    .line 52
    .line 53
    iget-object v6, p0, Lru/rustore/sdk/pay/internal/hp$n2;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 54
    .line 55
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/hp;->d2:Lkotlin/Lazy;

    .line 56
    .line 57
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    check-cast v6, Lru/rustore/sdk/pay/internal/po;

    .line 62
    .line 63
    invoke-direct/range {v0 .. v6}, Lru/rustore/sdk/pay/internal/m7;-><init>(Lru/rustore/sdk/pay/internal/cb;Lru/rustore/sdk/pay/internal/h6;Lru/rustore/sdk/pay/internal/ec;Lru/rustore/sdk/pay/internal/t8;Lru/rustore/sdk/pay/internal/k0;Lru/rustore/sdk/pay/internal/po;)V

    .line 64
    .line 65
    .line 66
    return-object v0
.end method
