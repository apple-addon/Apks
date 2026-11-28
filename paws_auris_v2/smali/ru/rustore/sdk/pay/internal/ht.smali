.class public final Lru/rustore/sdk/pay/internal/ht;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/kt;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/m6;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ht;->a:Lru/rustore/sdk/pay/internal/kt;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ht;->b:Lru/rustore/sdk/pay/internal/m6;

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ht;->a:Lru/rustore/sdk/pay/internal/kt;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ht;->b:Lru/rustore/sdk/pay/internal/m6;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kt;->a:Lru/rustore/sdk/pay/internal/h6;

    .line 6
    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h6;->a:Lru/rustore/sdk/pay/internal/x3;

    .line 8
    .line 9
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/x3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 10
    .line 11
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lru/rustore/sdk/pay/internal/q5;

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v0, :cond_4

    .line 18
    .line 19
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/m6;->b:Ljava/util/List;

    .line 20
    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/q5;->a:Lru/rustore/sdk/pay/internal/e5;

    .line 24
    .line 25
    instance-of v5, v4, Lru/rustore/sdk/pay/internal/e5$c;

    .line 26
    .line 27
    if-nez v5, :cond_1

    .line 28
    .line 29
    instance-of v4, v4, Lru/rustore/sdk/pay/internal/e5$a;

    .line 30
    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 35
    .line 36
    const-string v1, "Coupons selection is unavailable"

    .line 37
    .line 38
    invoke-direct {v0, v1, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :cond_1
    :goto_0
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/m6;->c:Lru/rustore/sdk/pay/internal/s3;

    .line 43
    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q5;->b:Lru/rustore/sdk/pay/internal/n3;

    .line 47
    .line 48
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/n3$d;

    .line 49
    .line 50
    if-nez v1, :cond_3

    .line 51
    .line 52
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/n3$a;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 58
    .line 59
    const-string v1, "Bonuses selection is unavailable"

    .line 60
    .line 61
    invoke-direct {v0, v1, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_3
    :goto_1
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_4
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 69
    .line 70
    const-string v1, "Discount not available"

    .line 71
    .line 72
    invoke-direct {v0, v1, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 73
    .line 74
    .line 75
    throw v0
.end method
