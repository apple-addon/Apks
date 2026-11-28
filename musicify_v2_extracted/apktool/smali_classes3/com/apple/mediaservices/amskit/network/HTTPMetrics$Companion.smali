.class public final Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/HTTPMetrics;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\u0008\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;",
        "",
        "<init>",
        "()V",
        "fromNative",
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
        "native",
        "Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;",
        "fromNative$AMSKit_fullRelease",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromNative$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;
    .locals 3

    .line 1
    const-string p0, "native"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->cellularDataBearerTechnology()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->cellularDataBearerTechnology:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->connectionStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "connectionStartTime(...)"

    .line 26
    .line 27
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->connectionStartTime:Ljava/lang/Long;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->connectionEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const-string v2, "connectionEndTime(...)"

    .line 43
    .line 44
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->connectionEndTime:Ljava/lang/Long;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->secureConnectionStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-string v2, "secureConnectionStartTime(...)"

    .line 60
    .line 61
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->secureConnectionStartTime:Ljava/lang/Long;

    .line 69
    .line 70
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->secureConnectionEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const-string v2, "secureConnectionEndTime(...)"

    .line 77
    .line 78
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->secureConnectionEndTime:Ljava/lang/Long;

    .line 86
    .line 87
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->domainLookupStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const-string v2, "domainLookupStartTime(...)"

    .line 94
    .line 95
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->domainLookupStartTime:Ljava/lang/Long;

    .line 103
    .line 104
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->domainLookupEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    const-string v2, "domainLookupEndTime(...)"

    .line 111
    .line 112
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->domainLookupEndTime:Ljava/lang/Long;

    .line 120
    .line 121
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->formattedDNSAddresses()Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const-string v2, "formattedDNSAddresses(...)"

    .line 128
    .line 129
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt;->asSequence(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-static {v1}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const/4 v2, 0x0

    .line 141
    new-array v2, v2, [Ljava/lang/String;

    .line 142
    .line 143
    invoke-interface {v1, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    check-cast v1, [Ljava/lang/String;

    .line 148
    .line 149
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->formattedDNSAddresses:[Ljava/lang/String;

    .line 150
    .line 151
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 152
    .line 153
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->fetchStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    const-string v2, "fetchStartTime(...)"

    .line 158
    .line 159
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->fetchStartTime:Ljava/lang/Long;

    .line 167
    .line 168
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 169
    .line 170
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->requestStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    const-string v2, "requestStartTime(...)"

    .line 175
    .line 176
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->requestStartTime:Ljava/lang/Long;

    .line 184
    .line 185
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 186
    .line 187
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->requestEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    const-string v2, "requestEndTime(...)"

    .line 192
    .line 193
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->requestEndTime:Ljava/lang/Long;

    .line 201
    .line 202
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 203
    .line 204
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->requestMessageSize()Lorg/bytedeco/javacpp/LongPointer;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$valueOrNull(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->requestMessageSize:Ljava/lang/Long;

    .line 213
    .line 214
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 215
    .line 216
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->compressedResponseMessageSize()Lorg/bytedeco/javacpp/LongPointer;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$valueOrNull(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->compressedResponseMessageSize:Ljava/lang/Long;

    .line 225
    .line 226
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 227
    .line 228
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->uncompressedResponseMessageSize()Lorg/bytedeco/javacpp/LongPointer;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$valueOrNull(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->uncompressedResponseMessageSize:Ljava/lang/Long;

    .line 237
    .line 238
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 239
    .line 240
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->responseStartTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    const-string v2, "responseStartTime(...)"

    .line 245
    .line 246
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->responseStartTime:Ljava/lang/Long;

    .line 254
    .line 255
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 256
    .line 257
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->responseEndTime()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    const-string v2, "responseEndTime(...)"

    .line 262
    .line 263
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->responseEndTime:Ljava/lang/Long;

    .line 271
    .line 272
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 273
    .line 274
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->responseLoadedFromCache()Lorg/bytedeco/javacpp/BoolPointer;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$valueOrNull(Lorg/bytedeco/javacpp/BoolPointer;)Ljava/lang/Boolean;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->responseLoadedFromCache:Ljava/lang/Boolean;

    .line 283
    .line 284
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 285
    .line 286
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->connectionReused()Lorg/bytedeco/javacpp/BoolPointer;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$valueOrNull(Lorg/bytedeco/javacpp/BoolPointer;)Ljava/lang/Boolean;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->connectionReused:Ljava/lang/Boolean;

    .line 295
    .line 296
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 297
    .line 298
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->resolvedIPAddress()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->resolvedIPAddress:Ljava/lang/String;

    .line 303
    .line 304
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 305
    .line 306
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->redirectCount()Lorg/bytedeco/javacpp/LongPointer;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$valueOrNull(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->redirectCount:Ljava/lang/Long;

    .line 315
    .line 316
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 317
    .line 318
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->isTCPFastOpenEnabled()Lorg/bytedeco/javacpp/BoolPointer;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->access$valueOrNull(Lorg/bytedeco/javacpp/BoolPointer;)Ljava/lang/Boolean;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    iput-object v1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->isTCPFastOpenEnabled:Ljava/lang/Boolean;

    .line 327
    .line 328
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 329
    .line 330
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;->networkProtocolName()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->networkProtocolName:Ljava/lang/String;

    .line 335
    .line 336
    return-object p0
.end method
