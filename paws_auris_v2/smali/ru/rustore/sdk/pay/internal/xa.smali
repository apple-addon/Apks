.class public final Lru/rustore/sdk/pay/internal/xa;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final synthetic b:Lru/rustore/sdk/pay/model/SdkTheme;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lru/rustore/sdk/pay/internal/wa;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/SdkTheme;Ljava/lang/String;Lru/rustore/sdk/pay/internal/wa;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/xa;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/xa;->b:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/xa;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/xa;->d:Lru/rustore/sdk/pay/internal/wa;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/xa;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v3, "api/v2/purchases/"

    .line 11
    .line 12
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v0, "/payment/extras"

    .line 23
    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, "?supportedPaymentMethods=CARD,SBP,CARD_BINDING,SBER_PAY,MOBILE,SBP_BINDING,ERIP"

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v2, "&supportedDiscountLockReasons="

    .line 42
    .line 43
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object v2, Lru/rustore/sdk/pay/internal/wa;->e:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/xa;->b:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 63
    .line 64
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/xa;->c:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/xa;->d:Lru/rustore/sdk/pay/internal/wa;

    .line 67
    .line 68
    new-instance v4, Lkotlin/collections/builders/MapBuilder;

    .line 69
    .line 70
    invoke-direct {v4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const-string v5, "Sdk-UI-Theme"

    .line 78
    .line 79
    invoke-virtual {v4, v5, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    if-eqz v2, :cond_0

    .line 83
    .line 84
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 85
    .line 86
    invoke-virtual {v2, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    const-string v2, "permission-country-code"

    .line 91
    .line 92
    invoke-virtual {v4, v2, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    check-cast v1, Ljava/lang/String;

    .line 97
    .line 98
    :cond_0
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/wa;->b:Lru/rustore/sdk/pay/internal/gs;

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    const/4 v2, 0x0

    .line 104
    :try_start_0
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/gs;->a:Lkotlin/Lazy;

    .line 105
    .line 106
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    check-cast v5, Landroid/telephony/TelephonyManager;

    .line 111
    .line 112
    if-eqz v5, :cond_1

    .line 113
    .line 114
    invoke-virtual {v5}, Landroid/telephony/TelephonyManager;->getNetworkCountryIso()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 118
    goto :goto_1

    .line 119
    :catchall_0
    move-exception v5

    .line 120
    goto :goto_0

    .line 121
    :cond_1
    move-object v5, v2

    .line 122
    goto :goto_1

    .line 123
    :goto_0
    invoke-static {v5}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    :goto_1
    instance-of v6, v5, Lkotlin/Result$Failure;

    .line 128
    .line 129
    if-eqz v6, :cond_2

    .line 130
    .line 131
    move-object v5, v2

    .line 132
    :cond_2
    check-cast v5, Ljava/lang/String;

    .line 133
    .line 134
    if-eqz v5, :cond_3

    .line 135
    .line 136
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-eqz v6, :cond_6

    .line 141
    .line 142
    :cond_3
    :try_start_1
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/gs;->a:Lkotlin/Lazy;

    .line 143
    .line 144
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, Landroid/telephony/TelephonyManager;

    .line 149
    .line 150
    if-eqz v1, :cond_4

    .line 151
    .line 152
    invoke-virtual {v1}, Landroid/telephony/TelephonyManager;->getSimCountryIso()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 156
    goto :goto_3

    .line 157
    :catchall_1
    move-exception v1

    .line 158
    goto :goto_2

    .line 159
    :cond_4
    move-object v1, v2

    .line 160
    goto :goto_3

    .line 161
    :goto_2
    invoke-static {v1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    :goto_3
    instance-of v5, v1, Lkotlin/Result$Failure;

    .line 166
    .line 167
    if-eqz v5, :cond_5

    .line 168
    .line 169
    move-object v1, v2

    .line 170
    :cond_5
    move-object v5, v1

    .line 171
    check-cast v5, Ljava/lang/String;

    .line 172
    .line 173
    :cond_6
    if-eqz v5, :cond_7

    .line 174
    .line 175
    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_8

    .line 180
    .line 181
    :cond_7
    move-object v5, v2

    .line 182
    :cond_8
    if-eqz v5, :cond_9

    .line 183
    .line 184
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 185
    .line 186
    invoke-virtual {v5, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    const-string v5, "sim-country-code"

    .line 191
    .line 192
    invoke-virtual {v4, v5, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    check-cast v1, Ljava/lang/String;

    .line 197
    .line 198
    :cond_9
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/wa;->c:Lru/rustore/sdk/pay/internal/v8;

    .line 199
    .line 200
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    if-eqz v3, :cond_a

    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_a
    move-object v2, v1

    .line 219
    :goto_4
    if-eqz v2, :cond_b

    .line 220
    .line 221
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 222
    .line 223
    invoke-virtual {v2, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    const-string v2, "locale-country-code"

    .line 228
    .line 229
    invoke-virtual {v4, v2, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    :cond_b
    invoke-virtual {v4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    new-instance v2, Lru/rustore/sdk/pay/internal/ym$a;

    .line 237
    .line 238
    invoke-direct {v2, v0, v1}, Lru/rustore/sdk/pay/internal/ym$a;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 239
    .line 240
    .line 241
    return-object v2
.end method
