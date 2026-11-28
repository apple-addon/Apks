.class public final Lru/rustore/sdk/pay/internal/zd$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/zd;->a(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p$a;Z)Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/zd;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/zd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/zd$a;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/sd;

    .line 2
    .line 3
    const-string v0, "dto"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/zd$a;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->c:Lru/rustore/sdk/pay/internal/lf;

    .line 11
    .line 12
    new-instance v1, Lru/rustore/sdk/pay/internal/kf;

    .line 13
    .line 14
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/sd;->m:Lru/rustore/sdk/pay/internal/ug;

    .line 15
    .line 16
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/ug;->b:Z

    .line 17
    .line 18
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/kf;-><init>(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 25
    .line 26
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p1
.end method
