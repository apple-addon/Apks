.class public final Lru/rustore/sdk/pay/internal/hp$t6;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$t6;->a:Lru/rustore/sdk/pay/internal/hp;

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
    .locals 8

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/hk;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hp$t6;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 4
    .line 5
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->f2:Lkotlin/Lazy;

    .line 6
    .line 7
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    move-object v4, v1

    .line 12
    check-cast v4, Lru/rustore/sdk/pay/internal/uc;

    .line 13
    .line 14
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hp$t6;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 15
    .line 16
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->a2:Lkotlin/Lazy;

    .line 17
    .line 18
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    move-object v7, v1

    .line 23
    check-cast v7, Lru/rustore/sdk/pay/internal/es;

    .line 24
    .line 25
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hp$t6;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 26
    .line 27
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->b2:Lkotlin/Lazy;

    .line 28
    .line 29
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    move-object v2, v1

    .line 34
    check-cast v2, Lru/rustore/sdk/pay/internal/b7;

    .line 35
    .line 36
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hp$t6;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 37
    .line 38
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->d2:Lkotlin/Lazy;

    .line 39
    .line 40
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    move-object v6, v1

    .line 45
    check-cast v6, Lru/rustore/sdk/pay/internal/po;

    .line 46
    .line 47
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hp$t6;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 48
    .line 49
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->s3:Lkotlin/Lazy;

    .line 50
    .line 51
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lru/rustore/sdk/pay/internal/n;

    .line 56
    .line 57
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/hp$t6;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 58
    .line 59
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->Y1:Lkotlin/Lazy;

    .line 60
    .line 61
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    move-object v5, v3

    .line 66
    check-cast v5, Lru/rustore/sdk/pay/internal/mi;

    .line 67
    .line 68
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/hp$t6;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 69
    .line 70
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 71
    .line 72
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Lru/rustore/sdk/pay/internal/r9;

    .line 77
    .line 78
    invoke-direct/range {v0 .. v7}, Lru/rustore/sdk/pay/internal/hk;-><init>(Lru/rustore/sdk/pay/internal/n;Lru/rustore/sdk/pay/internal/b7;Lru/rustore/sdk/pay/internal/r9;Lru/rustore/sdk/pay/internal/uc;Lru/rustore/sdk/pay/internal/mi;Lru/rustore/sdk/pay/internal/po;Lru/rustore/sdk/pay/internal/es;)V

    .line 79
    .line 80
    .line 81
    return-object v0
.end method
