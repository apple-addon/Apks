.class public final Lru/rustore/sdk/pay/internal/rj;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/sj;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/sj;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/rj;->a:Lru/rustore/sdk/pay/internal/sj;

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
    .locals 3

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/qj;

    .line 2
    .line 3
    const-string v0, "statusDto"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/qj;->b:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const v2, -0x618abee3

    .line 15
    .line 16
    .line 17
    if-eq v1, v2, :cond_2

    .line 18
    .line 19
    const v2, -0x230866d0

    .line 20
    .line 21
    .line 22
    if-eq v1, v2, :cond_1

    .line 23
    .line 24
    const v2, 0x12ff4a63

    .line 25
    .line 26
    .line 27
    if-eq v1, v2, :cond_0

    .line 28
    .line 29
    const v2, 0x18007335

    .line 30
    .line 31
    .line 32
    if-ne v1, v2, :cond_3

    .line 33
    .line 34
    const-string v1, "NON_CONSUMABLE"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const-string v1, "CONSUMABLE"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/rj;->a:Lru/rustore/sdk/pay/internal/sj;

    .line 52
    .line 53
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/sj;->b:Lru/rustore/sdk/pay/internal/ae;

    .line 54
    .line 55
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qj;->c:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ae;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_1
    const-string v1, "APPLICATION"

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/rj;->a:Lru/rustore/sdk/pay/internal/sj;

    .line 74
    .line 75
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/sj;->c:Lru/rustore/sdk/pay/internal/f1;

    .line 76
    .line 77
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qj;->c:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/f1;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    return-object p1

    .line 87
    :cond_2
    const-string v1, "SUBSCRIPTION"

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_3

    .line 94
    .line 95
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/rj;->a:Lru/rustore/sdk/pay/internal/sj;

    .line 96
    .line 97
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/sj;->d:Lru/rustore/sdk/pay/internal/xq;

    .line 98
    .line 99
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qj;->c:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/xq;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    return-object p1

    .line 106
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 107
    .line 108
    new-instance v1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    const-string v2, "Unknown product type: "

    .line 111
    .line 112
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/qj;->b:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/rj;->a:Lru/rustore/sdk/pay/internal/sj;

    .line 128
    .line 129
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/sj;->e:Lru/rustore/sdk/pay/internal/r9;

    .line 130
    .line 131
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 135
    .line 136
    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    throw v0
.end method
