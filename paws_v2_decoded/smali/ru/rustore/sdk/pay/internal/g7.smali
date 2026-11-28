.class public final Lru/rustore/sdk/pay/internal/g7;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/ho;

.field public final b:Lru/rustore/sdk/pay/internal/mc;

.field public final c:Lru/rustore/sdk/pay/internal/tt;

.field public final d:Lru/rustore/sdk/pay/internal/w7;

.field public final e:Lru/rustore/sdk/pay/internal/h7;

.field public final f:Lru/rustore/sdk/pay/internal/q0;

.field public final g:Lru/rustore/sdk/pay/internal/h6;

.field public final h:Lru/rustore/sdk/pay/internal/mo;

.field public final i:Lru/rustore/sdk/pay/internal/n7;

.field public final j:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ho;Lru/rustore/sdk/pay/internal/mc;Lru/rustore/sdk/pay/internal/tt;Lru/rustore/sdk/pay/internal/w7;Lru/rustore/sdk/pay/internal/h7;Lru/rustore/sdk/pay/internal/q0;Lru/rustore/sdk/pay/internal/h6;Lru/rustore/sdk/pay/internal/mo;Lru/rustore/sdk/pay/internal/n7;Lru/rustore/sdk/pay/internal/bo;Lru/rustore/sdk/pay/internal/au;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "sdkInfoRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "paymentOperationIdRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "userRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "getSandboxModeUseCase"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "getActivePurchaseUseCase"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "appVersionNameRepository"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "discountRepository"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "sdkPayConfigRepository"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "getProductPurchaseUseCase"

    .line 42
    .line 43
    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "screenOrientationProvider"

    .line 47
    .line 48
    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p10, "vpnStateProvider"

    .line 52
    .line 53
    invoke-static {p11, p10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string p10, "context"

    .line 57
    .line 58
    invoke-static {p12, p10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/g7;->a:Lru/rustore/sdk/pay/internal/ho;

    .line 65
    .line 66
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/g7;->b:Lru/rustore/sdk/pay/internal/mc;

    .line 67
    .line 68
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/g7;->c:Lru/rustore/sdk/pay/internal/tt;

    .line 69
    .line 70
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/g7;->d:Lru/rustore/sdk/pay/internal/w7;

    .line 71
    .line 72
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/g7;->e:Lru/rustore/sdk/pay/internal/h7;

    .line 73
    .line 74
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/g7;->f:Lru/rustore/sdk/pay/internal/q0;

    .line 75
    .line 76
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/g7;->g:Lru/rustore/sdk/pay/internal/h6;

    .line 77
    .line 78
    iput-object p8, p0, Lru/rustore/sdk/pay/internal/g7;->h:Lru/rustore/sdk/pay/internal/mo;

    .line 79
    .line 80
    iput-object p9, p0, Lru/rustore/sdk/pay/internal/g7;->i:Lru/rustore/sdk/pay/internal/n7;

    .line 81
    .line 82
    iput-object p12, p0, Lru/rustore/sdk/pay/internal/g7;->j:Landroid/content/Context;

    .line 83
    .line 84
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 6

    .line 1
    new-instance v0, Lkotlin/collections/builders/MapBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/g7;->a:Lru/rustore/sdk/pay/internal/ho;

    .line 7
    .line 8
    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/ho;->a()Lru/rustore/sdk/pay/internal/co;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "sdkName"

    .line 13
    .line 14
    const-string v3, "ru.rustore.sdk:pay"

    .line 15
    .line 16
    new-instance v4, Lkotlin/Pair;

    .line 17
    .line 18
    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/co;->a:Ljava/lang/String;

    .line 22
    .line 23
    const-string v2, "sdkType"

    .line 24
    .line 25
    new-instance v3, Lkotlin/Pair;

    .line 26
    .line 27
    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const-string v1, "sdkVersion"

    .line 31
    .line 32
    const-string v2, "11.1.0"

    .line 33
    .line 34
    new-instance v5, Lkotlin/Pair;

    .line 35
    .line 36
    invoke-direct {v5, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    new-array v1, v1, [Lkotlin/Pair;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    aput-object v4, v1, v2

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    aput-object v3, v1, v2

    .line 47
    .line 48
    const/4 v3, 0x2

    .line 49
    aput-object v5, v1, v3

    .line 50
    .line 51
    invoke-static {v1}, Lkotlin/collections/MapsKt;->Х([Lkotlin/Pair;)Ljava/util/Map;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 56
    .line 57
    .line 58
    const-string v1, "payment_operation_id"

    .line 59
    .line 60
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/g7;->b:Lru/rustore/sdk/pay/internal/mc;

    .line 61
    .line 62
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/mc;->a:Lru/rustore/sdk/pay/internal/lc;

    .line 63
    .line 64
    monitor-enter v3

    .line 65
    :try_start_0
    iget-object v4, v3, Lru/rustore/sdk/pay/internal/lc;->a:Ljava/lang/String;

    .line 66
    .line 67
    if-nez v4, :cond_0

    .line 68
    .line 69
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    iput-object v4, v3, Lru/rustore/sdk/pay/internal/lc;->a:Ljava/lang/String;

    .line 78
    .line 79
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception v0

    .line 82
    goto/16 :goto_6

    .line 83
    .line 84
    :cond_0
    monitor-exit v3

    .line 85
    :goto_0
    invoke-virtual {v0, v1, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    const-string v1, "payment_sheet_type"

    .line 89
    .line 90
    const-string v3, "1"

    .line 91
    .line 92
    invoke-virtual {v0, v1, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/g7;->c:Lru/rustore/sdk/pay/internal/tt;

    .line 96
    .line 97
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 98
    .line 99
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 100
    .line 101
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Lru/rustore/sdk/pay/internal/jp;

    .line 108
    .line 109
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/jp$b;

    .line 110
    .line 111
    xor-int/2addr v1, v2

    .line 112
    invoke-static {v1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const-string v3, "without_rustore"

    .line 117
    .line 118
    invoke-virtual {v0, v3, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    const-string v1, "sandbox"

    .line 122
    .line 123
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/g7;->d:Lru/rustore/sdk/pay/internal/w7;

    .line 124
    .line 125
    invoke-virtual {v3}, Lru/rustore/sdk/pay/internal/w7;->a()Lru/rustore/sdk/pay/internal/nn;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    iget-boolean v3, v3, Lru/rustore/sdk/pay/internal/nn;->a:Z

    .line 130
    .line 131
    if-ne v3, v2, :cond_1

    .line 132
    .line 133
    const-string v3, "1"

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_1
    if-nez v3, :cond_8

    .line 137
    .line 138
    const-string v3, "0"

    .line 139
    .line 140
    :goto_1
    invoke-virtual {v0, v1, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/g7;->e:Lru/rustore/sdk/pay/internal/h7;

    .line 144
    .line 145
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 146
    .line 147
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 148
    .line 149
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 150
    .line 151
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/j$a;

    .line 152
    .line 153
    if-eqz v3, :cond_2

    .line 154
    .line 155
    check-cast v1, Lru/rustore/sdk/pay/internal/j$a;

    .line 156
    .line 157
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/j$a;->a:Lru/rustore/sdk/pay/model/PackageName;

    .line 158
    .line 159
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/PackageName;->getValue()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    const-string v3, "app_id"

    .line 164
    .line 165
    new-instance v4, Lkotlin/Pair;

    .line 166
    .line 167
    invoke-direct {v4, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    invoke-static {v4}, Lkotlin/collections/MapsKt;->х(Lkotlin/Pair;)Ljava/util/Map;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    goto :goto_2

    .line 175
    :cond_2
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/g7;->j:Landroid/content/Context;

    .line 176
    .line 177
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    const-string v3, "package_name"

    .line 182
    .line 183
    new-instance v4, Lkotlin/Pair;

    .line 184
    .line 185
    invoke-direct {v4, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    invoke-static {v4}, Lkotlin/collections/MapsKt;->х(Lkotlin/Pair;)Ljava/util/Map;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    :goto_2
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 193
    .line 194
    .line 195
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/g7;->i:Lru/rustore/sdk/pay/internal/n7;

    .line 196
    .line 197
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 198
    .line 199
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 200
    .line 201
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 202
    .line 203
    if-eqz v1, :cond_5

    .line 204
    .line 205
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->i:Lru/rustore/sdk/pay/internal/eb;

    .line 206
    .line 207
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    if-eqz v1, :cond_4

    .line 212
    .line 213
    if-ne v1, v2, :cond_3

    .line 214
    .line 215
    const-string v1, "regular"

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_3
    new-instance v0, Lׅ/zm;

    .line 219
    .line 220
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 221
    .line 222
    .line 223
    throw v0

    .line 224
    :cond_4
    const-string v1, "PSP"

    .line 225
    .line 226
    :goto_3
    const-string v2, "paymentFlow"

    .line 227
    .line 228
    new-instance v3, Lkotlin/Pair;

    .line 229
    .line 230
    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    invoke-static {v3}, Lkotlin/collections/MapsKt;->х(Lkotlin/Pair;)Ljava/util/Map;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    goto :goto_4

    .line 238
    :cond_5
    invoke-static {}, Lkotlin/collections/MapsKt;->А()Ljava/util/Map;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    :goto_4
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 243
    .line 244
    .line 245
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/g7;->f:Lru/rustore/sdk/pay/internal/q0;

    .line 246
    .line 247
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/q0;->a:Lru/rustore/sdk/pay/internal/p0;

    .line 248
    .line 249
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/p0;->b:Lkotlin/Lazy;

    .line 250
    .line 251
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    check-cast v1, Ljava/lang/String;

    .line 256
    .line 257
    if-eqz v1, :cond_6

    .line 258
    .line 259
    goto :goto_5

    .line 260
    :cond_6
    const/4 v1, 0x0

    .line 261
    :goto_5
    if-eqz v1, :cond_7

    .line 262
    .line 263
    const-string v2, "appVersion"

    .line 264
    .line 265
    invoke-virtual {v0, v2, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    :cond_7
    invoke-virtual {v0}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    return-object v0

    .line 273
    :cond_8
    new-instance v0, Lׅ/zm;

    .line 274
    .line 275
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 276
    .line 277
    .line 278
    throw v0

    .line 279
    :goto_6
    monitor-exit v3

    .line 280
    throw v0
.end method

.method public final b()Ljava/util/Map;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/g7;->h:Lru/rustore/sdk/pay/internal/mo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/mo;->a()Lru/rustore/sdk/pay/internal/jo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/jo;->a:Z

    .line 8
    .line 9
    const-string v1, "use_loyalty_points"

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lkotlin/Pair;

    .line 14
    .line 15
    const-string v2, "no_choice"

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Lkotlin/collections/MapsKt;->х(Lkotlin/Pair;)Ljava/util/Map;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/g7;->g:Lru/rustore/sdk/pay/internal/h6;

    .line 26
    .line 27
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h6;->a:Lru/rustore/sdk/pay/internal/x3;

    .line 28
    .line 29
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/x3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 30
    .line 31
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lru/rustore/sdk/pay/internal/q5;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q5;->b:Lru/rustore/sdk/pay/internal/n3;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    :goto_0
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/n3$d;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    const-string v0, "use"

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const-string v0, "accrue"

    .line 49
    .line 50
    :goto_1
    new-instance v2, Lkotlin/Pair;

    .line 51
    .line 52
    invoke-direct {v2, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v2}, Lkotlin/collections/MapsKt;->х(Lkotlin/Pair;)Ljava/util/Map;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0
.end method

.method public final c()Ljava/util/Map;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/g7;->g:Lru/rustore/sdk/pay/internal/h6;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h6;->a:Lru/rustore/sdk/pay/internal/x3;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/x3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 6
    .line 7
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lru/rustore/sdk/pay/internal/q5;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q5;->b:Lru/rustore/sdk/pay/internal/n3;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/n3$d;

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lkotlin/Pair;

    .line 24
    .line 25
    const-string v2, "use_points"

    .line 26
    .line 27
    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v1}, Lkotlin/collections/MapsKt;->х(Lkotlin/Pair;)Ljava/util/Map;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0
.end method
