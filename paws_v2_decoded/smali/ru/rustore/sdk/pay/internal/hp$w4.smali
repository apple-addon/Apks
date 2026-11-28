.class public final Lru/rustore/sdk/pay/internal/hp$w4;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$w4;->a:Lru/rustore/sdk/pay/internal/hp;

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hp$w4;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->m1:Lkotlin/Lazy;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Lru/rustore/sdk/pay/internal/de;

    .line 11
    .line 12
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hp$w4;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 13
    .line 14
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->i1:Lkotlin/Lazy;

    .line 15
    .line 16
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    move-object v5, v0

    .line 21
    check-cast v5, Lru/rustore/sdk/pay/internal/uj;

    .line 22
    .line 23
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hp$w4;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 24
    .line 25
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u1:Lkotlin/Lazy;

    .line 26
    .line 27
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    move-object v3, v0

    .line 32
    check-cast v3, Lru/rustore/sdk/pay/internal/aj;

    .line 33
    .line 34
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hp$w4;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 35
    .line 36
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->s1:Lkotlin/Lazy;

    .line 37
    .line 38
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    move-object v4, v0

    .line 43
    check-cast v4, Lru/rustore/sdk/pay/internal/tj;

    .line 44
    .line 45
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hp$w4;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 46
    .line 47
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->n1:Lkotlin/Lazy;

    .line 48
    .line 49
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    move-object v6, v0

    .line 54
    check-cast v6, Lru/rustore/sdk/pay/internal/fb;

    .line 55
    .line 56
    new-instance v1, Lru/rustore/sdk/pay/internal/yd;

    .line 57
    .line 58
    invoke-direct/range {v1 .. v6}, Lru/rustore/sdk/pay/internal/yd;-><init>(Lru/rustore/sdk/pay/internal/de;Lru/rustore/sdk/pay/internal/aj;Lru/rustore/sdk/pay/internal/tj;Lru/rustore/sdk/pay/internal/uj;Lru/rustore/sdk/pay/internal/fb;)V

    .line 59
    .line 60
    .line 61
    return-object v1
.end method
