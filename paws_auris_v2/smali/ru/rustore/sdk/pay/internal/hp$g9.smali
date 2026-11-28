.class public final Lru/rustore/sdk/pay/internal/hp$g9;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$g9;->a:Lru/rustore/sdk/pay/internal/hp;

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
    new-instance v0, Lru/rustore/sdk/pay/internal/rt;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/hp$g9;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 4
    .line 5
    check-cast v1, Lru/rustore/sdk/pay/internal/cp;

    .line 6
    .line 7
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/cp;->w4:Lkotlin/Lazy;

    .line 8
    .line 9
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lru/rustore/sdk/pay/internal/kp;

    .line 14
    .line 15
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/hp$g9;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 16
    .line 17
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->R1:Lkotlin/Lazy;

    .line 18
    .line 19
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lru/rustore/sdk/pay/internal/ot;

    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/internal/rt;-><init>(Lru/rustore/sdk/pay/internal/kp;Lru/rustore/sdk/pay/internal/ot;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method
