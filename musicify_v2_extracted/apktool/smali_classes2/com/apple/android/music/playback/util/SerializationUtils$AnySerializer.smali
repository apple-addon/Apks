.class public final Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/util/SerializationUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AnySerializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR \u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u0012\u0004\u0008\u0014\u0010\u0004\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;",
        "Lbk/c;",
        "",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Ljava/lang/Object;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Ljava/lang/Object;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "getDescriptor$annotations",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;

    .line 7
    .line 8
    sget-object v0, Ldk/i$a;->a:Ldk/i$a;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    new-array v1, v1, [Ldk/e;

    .line 12
    .line 13
    new-instance v2, LVb/N;

    .line 14
    .line 15
    const/4 v3, 0x4

    .line 16
    invoke-direct {v2, v3}, LVb/N;-><init>(I)V

    .line 17
    .line 18
    .line 19
    const-string v3, "Any"

    .line 20
    .line 21
    invoke-static {v3, v0, v1, v2}, Ldk/h;->c(Ljava/lang/String;Ldk/i;[Ldk/e;Loi/l;)Ldk/f;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;->descriptor:Ldk/e;

    .line 26
    .line 27
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic getDescriptor$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    const-string p0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p0, p1, Lgk/k;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    check-cast p1, Lgk/k;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    if-eqz p1, :cond_1

    .line 15
    .line 16
    sget-object p0, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 17
    .line 18
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/util/SerializationUtils;->access$jsonElementToValue(Lcom/apple/android/music/playback/util/SerializationUtils;Lgk/l;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    new-instance p0, Lbk/i;

    .line 28
    .line 29
    const-string p1, "Expected JsonDecoder"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;Ljava/lang/Object;)V
    .locals 3

    .line 1
    const-string p0, "encoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    invoke-interface {p1}, Lek/d;->b0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    instance-of p0, p2, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 13
    .line 14
    const-string v0, "data"

    .line 15
    .line 16
    const-string v1, "__type"

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-static {}, Lcom/apple/android/music/playback/util/SerializationUtils;->access$getJson$p()Lgk/c;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;

    .line 25
    .line 26
    invoke-virtual {p0, v2, p2}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance p2, Lgk/z;

    .line 31
    .line 32
    invoke-direct {p2}, Lgk/z;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v2, "Artwork"

    .line 36
    .line 37
    invoke-static {p2, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Lgk/z;->a()Lgk/y;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    sget-object p2, Lgk/y;->Companion:Lgk/y$a;

    .line 48
    .line 49
    invoke-virtual {p2}, Lgk/y$a;->serializer()Lbk/c;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-interface {p1, p2, p0}, Lek/d;->P(Lbk/j;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    instance-of p0, p2, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 58
    .line 59
    if-eqz p0, :cond_2

    .line 60
    .line 61
    invoke-static {}, Lcom/apple/android/music/playback/util/SerializationUtils;->access$getJson$p()Lgk/c;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;->serializer()Lbk/c;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {p0, v2, p2}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    new-instance p2, Lgk/z;

    .line 76
    .line 77
    invoke-direct {p2}, Lgk/z;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v2, "Gradient"

    .line 81
    .line 82
    invoke-static {p2, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2}, Lgk/z;->a()Lgk/y;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    sget-object p2, Lgk/y;->Companion:Lgk/y$a;

    .line 93
    .line 94
    invoke-virtual {p2}, Lgk/y$a;->serializer()Lbk/c;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-interface {p1, p2, p0}, Lek/d;->P(Lbk/j;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_2
    instance-of p0, p2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 103
    .line 104
    if-eqz p0, :cond_3

    .line 105
    .line 106
    invoke-static {}, Lcom/apple/android/music/playback/util/SerializationUtils;->access$getJson$p()Lgk/c;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->Companion:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;

    .line 111
    .line 112
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;->serializer()Lbk/c;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {p0, v2, p2}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    new-instance p2, Lgk/z;

    .line 121
    .line 122
    invoke-direct {p2}, Lgk/z;-><init>()V

    .line 123
    .line 124
    .line 125
    const-string v2, "EditorialVideo"

    .line 126
    .line 127
    invoke-static {p2, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2}, Lgk/z;->a()Lgk/y;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    sget-object p2, Lgk/y;->Companion:Lgk/y$a;

    .line 138
    .line 139
    invoke-virtual {p2}, Lgk/y$a;->serializer()Lbk/c;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    invoke-interface {p1, p2, p0}, Lek/d;->P(Lbk/j;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :cond_3
    instance-of p0, p2, Ljava/util/Map;

    .line 148
    .line 149
    if-eqz p0, :cond_5

    .line 150
    .line 151
    new-instance p0, Lgk/z;

    .line 152
    .line 153
    invoke-direct {p0}, Lgk/z;-><init>()V

    .line 154
    .line 155
    .line 156
    check-cast p2, Ljava/util/Map;

    .line 157
    .line 158
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    check-cast p2, Ljava/lang/Iterable;

    .line 163
    .line 164
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_4

    .line 173
    .line 174
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    check-cast v0, Ljava/util/Map$Entry;

    .line 179
    .line 180
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    sget-object v2, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 193
    .line 194
    invoke-static {v2, v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->access$convertToJsonElement(Lcom/apple/android/music/playback/util/SerializationUtils;Ljava/lang/Object;)Lgk/l;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {p0, v0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 199
    .line 200
    .line 201
    goto :goto_0

    .line 202
    :cond_4
    invoke-virtual {p0}, Lgk/z;->a()Lgk/y;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    sget-object p2, Lgk/y;->Companion:Lgk/y$a;

    .line 207
    .line 208
    invoke-virtual {p2}, Lgk/y$a;->serializer()Lbk/c;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    invoke-interface {p1, p2, p0}, Lek/d;->P(Lbk/j;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :cond_5
    instance-of p0, p2, Ljava/util/List;

    .line 217
    .line 218
    if-eqz p0, :cond_7

    .line 219
    .line 220
    new-instance p0, Lgk/e;

    .line 221
    .line 222
    invoke-direct {p0}, Lgk/e;-><init>()V

    .line 223
    .line 224
    .line 225
    check-cast p2, Ljava/lang/Iterable;

    .line 226
    .line 227
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 228
    .line 229
    .line 230
    move-result-object p2

    .line 231
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    if-eqz v0, :cond_6

    .line 236
    .line 237
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    sget-object v1, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 242
    .line 243
    invoke-static {v1, v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->access$convertToJsonElement(Lcom/apple/android/music/playback/util/SerializationUtils;Ljava/lang/Object;)Lgk/l;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {p0, v0}, Lgk/e;->a(Lgk/l;)V

    .line 248
    .line 249
    .line 250
    goto :goto_1

    .line 251
    :cond_6
    invoke-virtual {p0}, Lgk/e;->b()Lgk/d;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    sget-object p2, Lgk/d;->Companion:Lgk/d$a;

    .line 256
    .line 257
    invoke-virtual {p2}, Lgk/d$a;->serializer()Lbk/c;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    invoke-interface {p1, p2, p0}, Lek/d;->P(Lbk/j;Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    return-void

    .line 265
    :cond_7
    instance-of p0, p2, Ljava/lang/String;

    .line 266
    .line 267
    if-eqz p0, :cond_8

    .line 268
    .line 269
    check-cast p2, Ljava/lang/String;

    .line 270
    .line 271
    invoke-interface {p1, p2}, Lek/d;->D0(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :cond_8
    instance-of p0, p2, Ljava/lang/Number;

    .line 276
    .line 277
    if-eqz p0, :cond_9

    .line 278
    .line 279
    check-cast p2, Ljava/lang/Number;

    .line 280
    .line 281
    invoke-virtual {p2}, Ljava/lang/Number;->doubleValue()D

    .line 282
    .line 283
    .line 284
    move-result-wide v0

    .line 285
    invoke-interface {p1, v0, v1}, Lek/d;->r(D)V

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :cond_9
    instance-of p0, p2, Ljava/lang/Boolean;

    .line 290
    .line 291
    if-eqz p0, :cond_a

    .line 292
    .line 293
    check-cast p2, Ljava/lang/Boolean;

    .line 294
    .line 295
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 296
    .line 297
    .line 298
    move-result p0

    .line 299
    invoke-interface {p1, p0}, Lek/d;->h0(Z)V

    .line 300
    .line 301
    .line 302
    return-void

    .line 303
    :cond_a
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    invoke-interface {p1, p0}, Lek/d;->D0(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    return-void
.end method
