.class public final Lru/rustore/sdk/pay/internal/gb;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ob;

.field public final synthetic b:Lru/rustore/sdk/pay/model/Url;

.field public final synthetic c:Lru/rustore/sdk/pay/model/Url;

.field public final synthetic d:Lru/rustore/sdk/pay/model/Url;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final synthetic h:Lru/rustore/sdk/pay/model/SdkTheme;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ob;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/SdkTheme;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/gb;->a:Lru/rustore/sdk/pay/internal/ob;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/gb;->b:Lru/rustore/sdk/pay/model/Url;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/gb;->c:Lru/rustore/sdk/pay/model/Url;

    .line 6
    .line 7
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/gb;->d:Lru/rustore/sdk/pay/model/Url;

    .line 8
    .line 9
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/gb;->e:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/gb;->f:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/gb;->g:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 14
    .line 15
    iput-object p8, p0, Lru/rustore/sdk/pay/internal/gb;->h:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gb;->a:Lru/rustore/sdk/pay/internal/ob;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gb;->b:Lru/rustore/sdk/pay/model/Url;

    .line 4
    .line 5
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/gb;->c:Lru/rustore/sdk/pay/model/Url;

    .line 6
    .line 7
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/gb;->d:Lru/rustore/sdk/pay/model/Url;

    .line 8
    .line 9
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/gb;->e:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/gb;->f:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance v6, Lorg/json/JSONObject;

    .line 17
    .line 18
    new-instance v7, Lkotlin/Pair;

    .line 19
    .line 20
    const-string v8, "paymentMethod"

    .line 21
    .line 22
    invoke-direct {v7, v8, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v7}, Lkotlin/collections/MapsKt;->х(Lkotlin/Pair;)Ljava/util/Map;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-direct {v6, v5}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 30
    .line 31
    .line 32
    new-instance v5, Lorg/json/JSONObject;

    .line 33
    .line 34
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ob;->b:Lru/rustore/sdk/pay/internal/p5;

    .line 35
    .line 36
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/p5;->a()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v7, Lkotlin/Pair;

    .line 41
    .line 42
    const-string v9, "deviceId"

    .line 43
    .line 44
    invoke-direct {v7, v9, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v7}, Lkotlin/collections/MapsKt;->х(Lkotlin/Pair;)Ljava/util/Map;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {v5, v0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 52
    .line 53
    .line 54
    new-instance v0, Lorg/json/JSONObject;

    .line 55
    .line 56
    new-instance v7, Lkotlin/Pair;

    .line 57
    .line 58
    invoke-direct {v7, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const/4 v6, 0x0

    .line 62
    if-eqz v1, :cond_0

    .line 63
    .line 64
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    move-object v1, v6

    .line 70
    :goto_0
    new-instance v8, Lkotlin/Pair;

    .line 71
    .line 72
    const-string v9, "backUrl"

    .line 73
    .line 74
    invoke-direct {v8, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    if-eqz v2, :cond_1

    .line 78
    .line 79
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    move-object v1, v6

    .line 85
    :goto_1
    new-instance v2, Lkotlin/Pair;

    .line 86
    .line 87
    const-string v9, "successUrl"

    .line 88
    .line 89
    invoke-direct {v2, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    if-eqz v3, :cond_2

    .line 93
    .line 94
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    goto :goto_2

    .line 99
    :cond_2
    move-object v1, v6

    .line 100
    :goto_2
    new-instance v3, Lkotlin/Pair;

    .line 101
    .line 102
    const-string v9, "failUrl"

    .line 103
    .line 104
    invoke-direct {v3, v9, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    if-nez v4, :cond_3

    .line 108
    .line 109
    move-object v4, v6

    .line 110
    :cond_3
    new-instance v1, Lkotlin/Pair;

    .line 111
    .line 112
    const-string v6, "bindingId"

    .line 113
    .line 114
    invoke-direct {v1, v6, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    new-instance v4, Lkotlin/Pair;

    .line 118
    .line 119
    const-string v6, "device"

    .line 120
    .line 121
    invoke-direct {v4, v6, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    const/4 v5, 0x6

    .line 125
    new-array v5, v5, [Lkotlin/Pair;

    .line 126
    .line 127
    const/4 v6, 0x0

    .line 128
    aput-object v7, v5, v6

    .line 129
    .line 130
    const/4 v6, 0x1

    .line 131
    aput-object v8, v5, v6

    .line 132
    .line 133
    const/4 v6, 0x2

    .line 134
    aput-object v2, v5, v6

    .line 135
    .line 136
    const/4 v2, 0x3

    .line 137
    aput-object v3, v5, v2

    .line 138
    .line 139
    const/4 v2, 0x4

    .line 140
    aput-object v1, v5, v2

    .line 141
    .line 142
    const/4 v1, 0x5

    .line 143
    aput-object v4, v5, v1

    .line 144
    .line 145
    invoke-static {v5}, Lkotlin/collections/MapsKt;->Х([Lkotlin/Pair;)Ljava/util/Map;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    const-string v1, "\\"

    .line 157
    .line 158
    const-string v2, ""

    .line 159
    .line 160
    invoke-static {v0, v1, v2}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/gb;->h:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 165
    .line 166
    new-instance v2, Lkotlin/collections/builders/MapBuilder;

    .line 167
    .line 168
    invoke-direct {v2}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    if-eqz v1, :cond_4

    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    const-string v3, "Sdk-UI-Theme"

    .line 178
    .line 179
    invoke-virtual {v2, v3, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    :cond_4
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    new-instance v2, Lru/rustore/sdk/pay/internal/ym$b;

    .line 187
    .line 188
    new-instance v3, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    const-string v4, "api/v2/purchases/"

    .line 191
    .line 192
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/gb;->g:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 196
    .line 197
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const-string v4, "/payment"

    .line 205
    .line 206
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-direct {v2, v3, v1, v0}, Lru/rustore/sdk/pay/internal/ym$b;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    return-object v2
.end method
