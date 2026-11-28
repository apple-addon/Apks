.class public final Lru/rustore/sdk/pay/internal/ed;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/r;

.field public final b:Lru/rustore/sdk/pay/internal/l5;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/r;Lru/rustore/sdk/pay/internal/l5;)V
    .locals 1

    .line 1
    const-string v0, "amountLabelUiMapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "currencyFormatter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ed;->a:Lru/rustore/sdk/pay/internal/r;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/sa;Lru/rustore/sdk/pay/model/AmountLabel;)Lru/rustore/sdk/pay/internal/dd;
    .locals 10

    .line 1
    const-string v0, "paymentExtras"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "amountLabel"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/sa;->c:Lru/rustore/sdk/pay/internal/q5;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/q5;->c:Lru/rustore/sdk/pay/internal/c6;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p1, v0

    .line 20
    :goto_0
    if-eqz p1, :cond_5

    .line 21
    .line 22
    new-instance v1, Lru/rustore/sdk/pay/internal/dd;

    .line 23
    .line 24
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 25
    .line 26
    iget-wide v2, p1, Lru/rustore/sdk/pay/internal/c6;->a:J

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {v2, v3}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-wide v3, p1, Lru/rustore/sdk/pay/internal/c6;->d:J

    .line 36
    .line 37
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    const-wide/16 v5, 0x0

    .line 42
    .line 43
    cmp-long v7, v3, v5

    .line 44
    .line 45
    if-lez v7, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object p2, v0

    .line 49
    :goto_1
    const-string v3, "-"

    .line 50
    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 54
    .line 55
    .line 56
    move-result-wide v7

    .line 57
    new-instance p2, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {p2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    invoke-static {v7, v8}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    move-object p2, v0

    .line 80
    :goto_2
    iget-wide v7, p1, Lru/rustore/sdk/pay/internal/c6;->e:J

    .line 81
    .line 82
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    cmp-long v9, v7, v5

    .line 87
    .line 88
    if-lez v9, :cond_3

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_3
    move-object v4, v0

    .line 92
    :goto_3
    if-eqz v4, :cond_4

    .line 93
    .line 94
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    new-instance v0, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 104
    .line 105
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    invoke-static {v4, v5}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    :cond_4
    move-object v4, v0

    .line 120
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ed;->b:Lru/rustore/sdk/pay/internal/l5;

    .line 121
    .line 122
    iget-wide v5, p1, Lru/rustore/sdk/pay/internal/c6;->b:J

    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    invoke-static {v5, v6}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    const/4 v6, 0x0

    .line 132
    move-object v3, p2

    .line 133
    invoke-direct/range {v1 .. v6}, Lru/rustore/sdk/pay/internal/dd;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 134
    .line 135
    .line 136
    return-object v1

    .line 137
    :cond_5
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ed;->a:Lru/rustore/sdk/pay/internal/r;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2}, Lru/rustore/sdk/pay/model/AmountLabel;->getValue()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    const-string p2, ",00"

    .line 147
    .line 148
    const-string v0, ""

    .line 149
    .line 150
    invoke-static {p1, p2, v0}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    new-instance v1, Lru/rustore/sdk/pay/internal/dd;

    .line 155
    .line 156
    const/4 v4, 0x0

    .line 157
    const/4 v6, 0x0

    .line 158
    const/4 v3, 0x0

    .line 159
    move-object v5, v2

    .line 160
    invoke-direct/range {v1 .. v6}, Lru/rustore/sdk/pay/internal/dd;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 161
    .line 162
    .line 163
    return-object v1
.end method
