.class public final Lru/rustore/sdk/pay/internal/xq;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "logger"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/xq;->a:Lru/rustore/sdk/pay/internal/r9;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;
    .locals 2

    .line 1
    const-string v0, "dto"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sparse-switch v0, :sswitch_data_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :sswitch_0
    const-string v0, "CLOSED"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    sget-object p1, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->CLOSED:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 23
    .line 24
    return-object p1

    .line 25
    :sswitch_1
    const-string v0, "ACTIVE"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    sget-object p1, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->ACTIVE:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 34
    .line 35
    return-object p1

    .line 36
    :sswitch_2
    const-string v0, "INVOICE_CREATED"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    sget-object p1, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->INVOICE_CREATED:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 45
    .line 46
    return-object p1

    .line 47
    :sswitch_3
    const-string v0, "PROCESSING"

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    sget-object p1, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->PROCESSING:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 56
    .line 57
    return-object p1

    .line 58
    :sswitch_4
    const-string v0, "REJECTED"

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_0

    .line 65
    .line 66
    sget-object p1, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->REJECTED:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 67
    .line 68
    return-object p1

    .line 69
    :sswitch_5
    const-string v0, "EXPIRED"

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_0

    .line 76
    .line 77
    sget-object p1, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->EXPIRED:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 78
    .line 79
    return-object p1

    .line 80
    :sswitch_6
    const-string v0, "TERMINATED"

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_0

    .line 87
    .line 88
    sget-object p1, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->TERMINATED:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 89
    .line 90
    return-object p1

    .line 91
    :sswitch_7
    const-string v0, "CANCELLED"

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_0

    .line 98
    .line 99
    sget-object p1, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->CANCELLED:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 100
    .line 101
    return-object p1

    .line 102
    :sswitch_8
    const-string v0, "PAUSED"

    .line 103
    .line 104
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_0

    .line 109
    .line 110
    sget-object p1, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->PAUSED:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 111
    .line 112
    return-object p1

    .line 113
    :cond_0
    :goto_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 114
    .line 115
    const-string v1, "Invalid subscription purchase status: "

    .line 116
    .line 117
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/xq;->a:Lru/rustore/sdk/pay/internal/r9;

    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 130
    .line 131
    invoke-static {p1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    throw v0

    .line 135
    :sswitch_data_0
    .sparse-switch
        -0x73c072d2 -> :sswitch_8
        -0x3d7fc6cf -> :sswitch_7
        -0x311905dd -> :sswitch_6
        -0x233dccfb -> :sswitch_5
        0xa61047e -> :sswitch_4
        0x36141b13 -> :sswitch_3
        0x40862396 -> :sswitch_2
        0x72c27306 -> :sswitch_1
        0x76a8d56c -> :sswitch_0
    .end sparse-switch
.end method
