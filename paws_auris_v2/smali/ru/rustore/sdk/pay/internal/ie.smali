.class public final Lru/rustore/sdk/pay/internal/ie;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/je;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/je;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ie;->a:Lru/rustore/sdk/pay/internal/je;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ie;->a:Lru/rustore/sdk/pay/internal/je;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/je;->a:Lkotlin/Lazy;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lru/rustore/sdk/pay/internal/ve;

    .line 10
    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ve;->f:Lru/rustore/sdk/pay/internal/se;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/se;->a:Lru/rustore/sdk/pay/internal/an;

    .line 17
    .line 18
    const-string v1, "https://money.mail.ru/img/cards_conditions.pdf"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 24
    .line 25
    return-object v0
.end method
