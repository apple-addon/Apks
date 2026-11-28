.class public final synthetic Lru/rustore/sdk/pay/internal/bb;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 6

    .line 1
    const-string v4, "mapToModel"

    .line 2
    .line 3
    const-string v5, "mapToModel(Lru/rustore/sdk/pay/internal/payment/extras/data/PaymentExtrasResponseDto;)Lru/rustore/sdk/pay/internal/payment/extras/domain/PaymentExtras;"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/ab;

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
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/db;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lru/rustore/sdk/pay/internal/ab;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/db;->a:Lru/rustore/sdk/pay/internal/ac;

    .line 16
    .line 17
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ac;->a:Ljava/util/List;

    .line 18
    .line 19
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/ab;->a:Lru/rustore/sdk/pay/internal/vb;

    .line 20
    .line 21
    new-instance v3, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Lru/rustore/sdk/pay/internal/tb;

    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-static {v4}, Lru/rustore/sdk/pay/internal/vb;->a(Lru/rustore/sdk/pay/internal/tb;)Lru/rustore/sdk/pay/internal/qb;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    const/4 v2, 0x0

    .line 62
    if-nez v1, :cond_c

    .line 63
    .line 64
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/db;->a:Lru/rustore/sdk/pay/internal/ac;

    .line 65
    .line 66
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ac;->b:Lru/rustore/sdk/pay/internal/tb;

    .line 67
    .line 68
    if-eqz v1, :cond_1

    .line 69
    .line 70
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/ab;->a:Lru/rustore/sdk/pay/internal/vb;

    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/vb;->a(Lru/rustore/sdk/pay/internal/tb;)Lru/rustore/sdk/pay/internal/qb;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    goto :goto_1

    .line 80
    :cond_1
    move-object v1, v2

    .line 81
    :goto_1
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/db;->b:Lru/rustore/sdk/pay/internal/s5;

    .line 82
    .line 83
    if-eqz v4, :cond_2

    .line 84
    .line 85
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ab;->b:Lru/rustore/sdk/pay/internal/i6;

    .line 86
    .line 87
    invoke-virtual {v0, v4}, Lru/rustore/sdk/pay/internal/i6;->a(Lru/rustore/sdk/pay/internal/s5;)Lru/rustore/sdk/pay/internal/q5;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    :cond_2
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/db;->c:Ljava/lang/String;

    .line 92
    .line 93
    if-eqz p1, :cond_b

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    const v4, -0x70970855

    .line 100
    .line 101
    .line 102
    if-eq v0, v4, :cond_9

    .line 103
    .line 104
    const v4, 0x3b80829b

    .line 105
    .line 106
    .line 107
    if-eq v0, v4, :cond_7

    .line 108
    .line 109
    const v4, 0x5d7e4cc2

    .line 110
    .line 111
    .line 112
    if-eq v0, v4, :cond_5

    .line 113
    .line 114
    const v4, 0x77fa6f9b

    .line 115
    .line 116
    .line 117
    if-eq v0, v4, :cond_3

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_3
    const-string v0, "DENIED"

    .line 121
    .line 122
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_4

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_4
    sget-object p1, Lru/rustore/sdk/pay/internal/ue;->b:Lru/rustore/sdk/pay/internal/ue;

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_5
    const-string v0, "NOT_REQUESTED"

    .line 133
    .line 134
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-nez p1, :cond_6

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_6
    sget-object p1, Lru/rustore/sdk/pay/internal/ue;->c:Lru/rustore/sdk/pay/internal/ue;

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_7
    const-string v0, "GRANTED"

    .line 145
    .line 146
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-nez p1, :cond_8

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_8
    sget-object p1, Lru/rustore/sdk/pay/internal/ue;->a:Lru/rustore/sdk/pay/internal/ue;

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_9
    const-string v0, "NOT_REQUIRED"

    .line 157
    .line 158
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    if-nez p1, :cond_a

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_a
    sget-object p1, Lru/rustore/sdk/pay/internal/ue;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_b
    :goto_2
    sget-object p1, Lru/rustore/sdk/pay/internal/ue;->e:Lru/rustore/sdk/pay/internal/ue;

    .line 169
    .line 170
    :goto_3
    new-instance v0, Lru/rustore/sdk/pay/internal/sa;

    .line 171
    .line 172
    invoke-direct {v0, v3, v1, v2, p1}, Lru/rustore/sdk/pay/internal/sa;-><init>(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/q5;Lru/rustore/sdk/pay/internal/ue;)V

    .line 173
    .line 174
    .line 175
    return-object v0

    .line 176
    :cond_c
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 177
    .line 178
    const-string v1, "Empty payment methods"

    .line 179
    .line 180
    const/4 v3, 0x2

    .line 181
    invoke-direct {p1, v1, v2, v3, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 182
    .line 183
    .line 184
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ab;->c:Lru/rustore/sdk/pay/internal/r9;

    .line 185
    .line 186
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 190
    .line 191
    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    throw p1
.end method
