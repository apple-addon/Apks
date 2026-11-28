.class public final Lru/rustore/sdk/pay/internal/jc$b;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/jc;->b()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/j;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/jc;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/j;Lru/rustore/sdk/pay/internal/jc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jc$b;->a:Lru/rustore/sdk/pay/internal/j;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/jc$b;->b:Lru/rustore/sdk/pay/internal/jc;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/da;

    .line 2
    .line 3
    const-string v0, "paymentWithNewCard"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc$b;->a:Lru/rustore/sdk/pay/internal/j;

    .line 9
    .line 10
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc$b;->b:Lru/rustore/sdk/pay/internal/jc;

    .line 15
    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 17
    .line 18
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->D2:Lkotlin/Lazy;

    .line 19
    .line 20
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lru/rustore/sdk/pay/internal/gt;

    .line 25
    .line 26
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/da;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/gt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc$b;->b:Lru/rustore/sdk/pay/internal/jc;

    .line 37
    .line 38
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 39
    .line 40
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->E2:Lkotlin/Lazy;

    .line 41
    .line 42
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lru/rustore/sdk/pay/internal/mt;

    .line 47
    .line 48
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/da;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/j$c;

    .line 55
    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc$b;->b:Lru/rustore/sdk/pay/internal/jc;

    .line 59
    .line 60
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 61
    .line 62
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->E2:Lkotlin/Lazy;

    .line 63
    .line 64
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lru/rustore/sdk/pay/internal/mt;

    .line 69
    .line 70
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/da;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc$b;->b:Lru/rustore/sdk/pay/internal/jc;

    .line 76
    .line 77
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 78
    .line 79
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->w3:Lkotlin/Lazy;

    .line 80
    .line 81
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Lru/rustore/sdk/pay/internal/zp;

    .line 86
    .line 87
    sget-object v1, Lru/rustore/sdk/pay/internal/vc$c;->a:Lru/rustore/sdk/pay/internal/vc$c;

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/zp;->a(Lru/rustore/sdk/pay/internal/vc;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jc$b;->b:Lru/rustore/sdk/pay/internal/jc;

    .line 93
    .line 94
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 95
    .line 96
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->H3:Lkotlin/Lazy;

    .line 97
    .line 98
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lru/rustore/sdk/pay/internal/fc;

    .line 103
    .line 104
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/da;->a:Lru/rustore/sdk/pay/model/Url;

    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    const-string v1, "redirectUrl"

    .line 110
    .line 111
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fc;->a:Lru/rustore/sdk/pay/internal/an;

    .line 115
    .line 116
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/Url;)V

    .line 117
    .line 118
    .line 119
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p1
.end method
