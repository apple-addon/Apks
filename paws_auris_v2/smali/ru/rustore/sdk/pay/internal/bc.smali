.class public final synthetic Lru/rustore/sdk/pay/internal/bc;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/jc;)V
    .locals 6

    .line 1
    const-string v4, "purchaseWithNewCard"

    .line 2
    .line 3
    const-string v5, "purchaseWithNewCard()V"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/jc;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/FunctionReference;-><init>(ILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lru/rustore/sdk/pay/internal/jc;

    .line 4
    .line 5
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/jc;->b()V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 9
    .line 10
    return-object v0
.end method
