.class public final Lcom/apple/android/music/playback/util/SerializationUtils;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010$\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0010\u0010\u0006\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J#\u0010\n\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0008\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\'\u0010\u000e\u001a\u00020\u00052\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000cH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ)\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000c2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00132\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u0012\u0004\u0008\u001d\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR$\u0010!\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00040 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/android/music/playback/util/SerializationUtils;",
        "",
        "<init>",
        "()V",
        "",
        "",
        "colors",
        "serializeArtworkJoeColors",
        "([Ljava/lang/String;)Ljava/lang/String;",
        "jsonString",
        "deserializeArtworkJoeColors",
        "(Ljava/lang/String;)[Ljava/lang/String;",
        "",
        "map",
        "serializeStringObjectMap",
        "(Ljava/util/Map;)Ljava/lang/String;",
        "deserializeStringObjectMap",
        "(Ljava/lang/String;)Ljava/util/Map;",
        "value",
        "Lgk/l;",
        "valueToJsonElement",
        "(Ljava/lang/Object;)Lgk/l;",
        "element",
        "jsonElementToValue",
        "(Lgk/l;)Ljava/lang/Object;",
        "convertToJsonElement",
        "Lgk/c;",
        "json",
        "Lgk/c;",
        "getJson$annotations",
        "TAG",
        "Ljava/lang/String;",
        "Lbk/c;",
        "nullableStringArraySerializer",
        "Lbk/c;",
        "AnySerializer",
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
.field public static final INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

.field private static final TAG:Ljava/lang/String;

.field private static final json:Lgk/c;

.field private static final nullableStringArraySerializer:Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lbk/c<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/util/SerializationUtils;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 7
    .line 8
    new-instance v0, LBc/b;

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    invoke-direct {v0, v1}, LBc/b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 19
    .line 20
    const-string v0, "SerializationUtils"

    .line 21
    .line 22
    sput-object v0, Lcom/apple/android/music/playback/util/SerializationUtils;->TAG:Ljava/lang/String;

    .line 23
    .line 24
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 25
    .line 26
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 31
    .line 32
    const-class v2, Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-instance v2, Lfk/i0;

    .line 39
    .line 40
    invoke-direct {v2, v1, v0}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/apple/android/music/playback/util/SerializationUtils;->nullableStringArraySerializer:Lbk/c;

    .line 48
    .line 49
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

.method public static synthetic a(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/util/SerializationUtils;->json$lambda$1(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$convertToJsonElement(Lcom/apple/android/music/playback/util/SerializationUtils;Ljava/lang/Object;)Lgk/l;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/util/SerializationUtils;->convertToJsonElement(Ljava/lang/Object;)Lgk/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getJson$p()Lgk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$jsonElementToValue(Lcom/apple/android/music/playback/util/SerializationUtils;Lgk/l;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/util/SerializationUtils;->jsonElementToValue(Lgk/l;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final convertToJsonElement(Ljava/lang/Object;)Lgk/l;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    instance-of p0, p1, Ljava/lang/String;

    .line 7
    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    check-cast p1, Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {p1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    instance-of p0, p1, Ljava/lang/Number;

    .line 18
    .line 19
    if-eqz p0, :cond_2

    .line 20
    .line 21
    check-cast p1, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-static {p1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_2
    instance-of p0, p1, Ljava/lang/Boolean;

    .line 29
    .line 30
    if-eqz p0, :cond_3

    .line 31
    .line 32
    check-cast p1, Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-static {p1}, Lgk/m;->a(Ljava/lang/Boolean;)Lgk/B;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_3
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 40
    .line 41
    const-string v0, "data"

    .line 42
    .line 43
    const-string v1, "__type"

    .line 44
    .line 45
    if-eqz p0, :cond_4

    .line 46
    .line 47
    sget-object p0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 48
    .line 49
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;

    .line 50
    .line 51
    invoke-virtual {p0, v2, p1}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance p1, Lgk/z;

    .line 56
    .line 57
    invoke-direct {p1}, Lgk/z;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v2, "Artwork"

    .line 61
    .line 62
    invoke-static {p1, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Lgk/z;->a()Lgk/y;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0

    .line 73
    :cond_4
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 74
    .line 75
    if-eqz p0, :cond_5

    .line 76
    .line 77
    sget-object p0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 78
    .line 79
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;

    .line 80
    .line 81
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;->serializer()Lbk/c;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {p0, v2, p1}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    new-instance p1, Lgk/z;

    .line 90
    .line 91
    invoke-direct {p1}, Lgk/z;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v2, "Gradient"

    .line 95
    .line 96
    invoke-static {p1, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1}, Lgk/z;->a()Lgk/y;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :cond_5
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 108
    .line 109
    if-eqz p0, :cond_6

    .line 110
    .line 111
    sget-object p0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 112
    .line 113
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->Companion:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;->serializer()Lbk/c;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {p0, v2, p1}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    new-instance p1, Lgk/z;

    .line 124
    .line 125
    invoke-direct {p1}, Lgk/z;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v2, "EditorialVideo"

    .line 129
    .line 130
    invoke-static {p1, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1}, Lgk/z;->a()Lgk/y;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_6
    instance-of p0, p1, Ljava/util/Map;

    .line 142
    .line 143
    if-eqz p0, :cond_8

    .line 144
    .line 145
    new-instance p0, Lgk/z;

    .line 146
    .line 147
    invoke-direct {p0}, Lgk/z;-><init>()V

    .line 148
    .line 149
    .line 150
    check-cast p1, Ljava/util/Map;

    .line 151
    .line 152
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    check-cast p1, Ljava/lang/Iterable;

    .line 157
    .line 158
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-eqz v0, :cond_7

    .line 167
    .line 168
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    check-cast v0, Ljava/util/Map$Entry;

    .line 173
    .line 174
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    sget-object v2, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 187
    .line 188
    invoke-direct {v2, v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->convertToJsonElement(Ljava/lang/Object;)Lgk/l;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {p0, v0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 193
    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_7
    invoke-virtual {p0}, Lgk/z;->a()Lgk/y;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    return-object p0

    .line 201
    :cond_8
    instance-of p0, p1, Ljava/util/List;

    .line 202
    .line 203
    if-eqz p0, :cond_a

    .line 204
    .line 205
    new-instance p0, Lgk/e;

    .line 206
    .line 207
    invoke-direct {p0}, Lgk/e;-><init>()V

    .line 208
    .line 209
    .line 210
    check-cast p1, Ljava/lang/Iterable;

    .line 211
    .line 212
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_9

    .line 221
    .line 222
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    sget-object v1, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 227
    .line 228
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->convertToJsonElement(Ljava/lang/Object;)Lgk/l;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {p0, v0}, Lgk/e;->a(Lgk/l;)V

    .line 233
    .line 234
    .line 235
    goto :goto_1

    .line 236
    :cond_9
    invoke-virtual {p0}, Lgk/e;->b()Lgk/d;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    return-object p0

    .line 241
    :cond_a
    instance-of p0, p1, [B

    .line 242
    .line 243
    if-eqz p0, :cond_c

    .line 244
    .line 245
    new-instance p0, Lgk/e;

    .line 246
    .line 247
    invoke-direct {p0}, Lgk/e;-><init>()V

    .line 248
    .line 249
    .line 250
    check-cast p1, [B

    .line 251
    .line 252
    array-length v0, p1

    .line 253
    const/4 v1, 0x0

    .line 254
    :goto_2
    if-ge v1, v0, :cond_b

    .line 255
    .line 256
    aget-byte v2, p1, v1

    .line 257
    .line 258
    sget-object v3, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 259
    .line 260
    invoke-static {v2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    invoke-direct {v3, v2}, Lcom/apple/android/music/playback/util/SerializationUtils;->convertToJsonElement(Ljava/lang/Object;)Lgk/l;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    invoke-virtual {p0, v2}, Lgk/e;->a(Lgk/l;)V

    .line 269
    .line 270
    .line 271
    add-int/lit8 v1, v1, 0x1

    .line 272
    .line 273
    goto :goto_2

    .line 274
    :cond_b
    invoke-virtual {p0}, Lgk/e;->b()Lgk/d;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    return-object p0

    .line 279
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object p0

    .line 286
    invoke-static {p0}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    return-object p0
.end method

.method public static final deserializeArtworkJoeColors(Ljava/lang/String;)[Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 11
    .line 12
    sget-object v1, Lcom/apple/android/music/playback/util/SerializationUtils;->nullableStringArraySerializer:Lbk/c;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, [Ljava/lang/String;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public static final deserializeStringObjectMap(Ljava/lang/String;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    :try_start_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;

    .line 13
    .line 14
    invoke-static {v0}, Lck/a;->a(Lbk/c;)Lfk/L;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 19
    .line 20
    invoke-virtual {v1, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/util/Map;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    return-object v0

    .line 27
    :catch_0
    sget-object v0, Lgk/c;->d:Lgk/c$a;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    instance-of v0, p0, Lgk/y;

    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_1
    check-cast p0, Ljava/util/Map;

    .line 41
    .line 42
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-static {v1}, Lbi/G;->n(I)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Ljava/lang/Iterable;

    .line 60
    .line 61
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Ljava/util/Map$Entry;

    .line 76
    .line 77
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lgk/l;

    .line 86
    .line 87
    sget-object v3, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 88
    .line 89
    invoke-direct {v3, v1}, Lcom/apple/android/music/playback/util/SerializationUtils;->jsonElementToValue(Lgk/l;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    return-object v0

    .line 98
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 99
    return-object p0
.end method

.method private static synthetic getJson$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static final json$lambda$1(Lgk/g;)Lkotlin/Unit;
    .locals 4

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lgk/g;->d:Z

    .line 10
    .line 11
    new-instance v0, Lik/e;

    .line 12
    .line 13
    invoke-direct {v0}, Lik/e;-><init>()V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 17
    .line 18
    const-class v2, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;

    .line 25
    .line 26
    invoke-virtual {v0, v2, v3}, Lik/e;->b(Lvi/d;Lbk/c;)V

    .line 27
    .line 28
    .line 29
    const-class v2, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;

    .line 36
    .line 37
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;->serializer()Lbk/c;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v0, v2, v3}, Lik/e;->b(Lvi/d;Lbk/c;)V

    .line 42
    .line 43
    .line 44
    const-class v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->Companion:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;

    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;->serializer()Lbk/c;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v0, v2, v3}, Lik/e;->b(Lvi/d;Lbk/c;)V

    .line 57
    .line 58
    .line 59
    const-class v2, [B

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    sget-object v2, Lfk/j;->c:Lfk/j;

    .line 66
    .line 67
    invoke-virtual {v0, v1, v2}, Lik/e;->b(Lvi/d;Lbk/c;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Lik/e;->a()Lik/c;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lgk/g;->k:Lik/c;

    .line 75
    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method

.method private final jsonElementToValue(Lgk/l;)Ljava/lang/Object;
    .locals 3

    .line 1
    instance-of p0, p1, Lgk/w;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    instance-of p0, p1, Lgk/B;

    .line 8
    .line 9
    if-eqz p0, :cond_6

    .line 10
    .line 11
    check-cast p1, Lgk/B;

    .line 12
    .line 13
    invoke-virtual {p1}, Lgk/B;->f()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Lgk/B;->d()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    invoke-static {p1}, Lgk/m;->f(Lgk/B;)Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    invoke-static {p1}, Lgk/m;->e(Lgk/B;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_2
    invoke-static {p1}, Lgk/m;->n(Lgk/B;)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_3

    .line 44
    .line 45
    invoke-static {p1}, Lgk/m;->m(Lgk/B;)J

    .line 46
    .line 47
    .line 48
    move-result-wide p0

    .line 49
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_3
    invoke-virtual {p1}, Lgk/B;->d()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const-string v1, "<this>"

    .line 59
    .line 60
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :try_start_0
    invoke-static {p0}, LGj/v;->n(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 70
    .line 71
    .line 72
    move-result-wide v1

    .line 73
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 74
    .line 75
    .line 76
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    :catch_0
    :cond_4
    if-eqz v0, :cond_5

    .line 78
    .line 79
    invoke-virtual {p1}, Lgk/B;->d()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 84
    .line 85
    .line 86
    move-result-wide p0

    .line 87
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_5
    invoke-virtual {p1}, Lgk/B;->d()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_6
    instance-of p0, p1, Lgk/d;

    .line 98
    .line 99
    if-eqz p0, :cond_8

    .line 100
    .line 101
    check-cast p1, Ljava/lang/Iterable;

    .line 102
    .line 103
    new-instance p0, Ljava/util/ArrayList;

    .line 104
    .line 105
    const/16 v0, 0xa

    .line 106
    .line 107
    invoke-static {p1, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 112
    .line 113
    .line 114
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_7

    .line 123
    .line 124
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Lgk/l;

    .line 129
    .line 130
    sget-object v1, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 131
    .line 132
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->jsonElementToValue(Lgk/l;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_7
    return-object p0

    .line 141
    :cond_8
    instance-of p0, p1, Lgk/y;

    .line 142
    .line 143
    if-eqz p0, :cond_12

    .line 144
    .line 145
    move-object p0, p1

    .line 146
    check-cast p0, Lgk/y;

    .line 147
    .line 148
    const-string v1, "__type"

    .line 149
    .line 150
    invoke-virtual {p0, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    check-cast v1, Lgk/l;

    .line 155
    .line 156
    if-eqz v1, :cond_9

    .line 157
    .line 158
    invoke-static {v1}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v1}, Lgk/B;->d()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    goto :goto_1

    .line 167
    :cond_9
    move-object v1, v0

    .line 168
    :goto_1
    if-eqz v1, :cond_10

    .line 169
    .line 170
    const-string v2, "data"

    .line 171
    .line 172
    invoke-virtual {p0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    check-cast p0, Lgk/l;

    .line 177
    .line 178
    if-nez p0, :cond_a

    .line 179
    .line 180
    return-object v0

    .line 181
    :cond_a
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    sparse-switch v0, :sswitch_data_0

    .line 186
    .line 187
    .line 188
    goto :goto_2

    .line 189
    :sswitch_0
    const-string v0, "Artwork"

    .line 190
    .line 191
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    if-nez v0, :cond_b

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_b
    sget-object p1, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 199
    .line 200
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;

    .line 201
    .line 202
    invoke-virtual {p1, v0, p0}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    return-object p0

    .line 207
    :sswitch_1
    const-string v0, "Gradient"

    .line 208
    .line 209
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-nez v0, :cond_c

    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_c
    sget-object p1, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 217
    .line 218
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;

    .line 219
    .line 220
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;->serializer()Lbk/c;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {p1, v0, p0}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    return-object p0

    .line 229
    :sswitch_2
    const-string v0, "EditorialVideo"

    .line 230
    .line 231
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    if-nez v0, :cond_d

    .line 236
    .line 237
    goto :goto_2

    .line 238
    :cond_d
    sget-object p1, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 239
    .line 240
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->Companion:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;

    .line 241
    .line 242
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;->serializer()Lbk/c;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {p1, v0, p0}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    return-object p0

    .line 251
    :sswitch_3
    const-string v0, "ByteArray"

    .line 252
    .line 253
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-nez v0, :cond_f

    .line 258
    .line 259
    :goto_2
    check-cast p1, Ljava/util/Map;

    .line 260
    .line 261
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 262
    .line 263
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    invoke-static {v0}, Lbi/G;->n(I)I

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    invoke-direct {p0, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 272
    .line 273
    .line 274
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    check-cast p1, Ljava/lang/Iterable;

    .line 279
    .line 280
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_e

    .line 289
    .line 290
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    check-cast v0, Ljava/util/Map$Entry;

    .line 295
    .line 296
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    check-cast v0, Lgk/l;

    .line 305
    .line 306
    sget-object v2, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 307
    .line 308
    invoke-direct {v2, v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->jsonElementToValue(Lgk/l;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    goto :goto_3

    .line 316
    :cond_e
    return-object p0

    .line 317
    :cond_f
    sget-object p1, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 318
    .line 319
    sget-object v0, Lfk/j;->c:Lfk/j;

    .line 320
    .line 321
    invoke-virtual {p1, v0, p0}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    return-object p0

    .line 326
    :cond_10
    check-cast p1, Ljava/util/Map;

    .line 327
    .line 328
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 329
    .line 330
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 331
    .line 332
    .line 333
    move-result v0

    .line 334
    invoke-static {v0}, Lbi/G;->n(I)I

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    invoke-direct {p0, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 339
    .line 340
    .line 341
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    check-cast p1, Ljava/lang/Iterable;

    .line 346
    .line 347
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    if-eqz v0, :cond_11

    .line 356
    .line 357
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    check-cast v0, Ljava/util/Map$Entry;

    .line 362
    .line 363
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, Lgk/l;

    .line 372
    .line 373
    sget-object v2, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 374
    .line 375
    invoke-direct {v2, v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->jsonElementToValue(Lgk/l;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    goto :goto_4

    .line 383
    :cond_11
    return-object p0

    .line 384
    :cond_12
    new-instance p0, Lai/n;

    .line 385
    .line 386
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 387
    .line 388
    .line 389
    throw p0

    .line 390
    nop

    .line 391
    :sswitch_data_0
    .sparse-switch
        -0x47759ef -> :sswitch_3
        0x1959314 -> :sswitch_2
        0x9325b50 -> :sswitch_1
        0x3797efd4 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final serializeArtworkJoeColors([Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/util/SerializationUtils;->nullableStringArraySerializer:Lbk/c;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final serializeStringObjectMap(Ljava/util/Map;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    :try_start_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;

    .line 9
    .line 10
    invoke-static {v0}, Lck/a;->a(Lbk/c;)Lfk/L;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 15
    .line 16
    invoke-virtual {v1, v0, p0}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    return-object p0

    .line 21
    :catch_0
    move-exception v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    new-instance v0, Lgk/z;

    .line 26
    .line 27
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/util/Map$Entry;

    .line 49
    .line 50
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Ljava/lang/String;

    .line 55
    .line 56
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    sget-object v3, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 61
    .line 62
    invoke-direct {v3, v1}, Lcom/apple/android/music/playback/util/SerializationUtils;->convertToJsonElement(Ljava/lang/Object;)Lgk/l;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0}, Lgk/y;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0
.end method

.method private final valueToJsonElement(Ljava/lang/Object;)Lgk/l;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    instance-of p0, p1, Ljava/lang/String;

    .line 7
    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    check-cast p1, Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {p1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    instance-of p0, p1, Ljava/lang/Number;

    .line 18
    .line 19
    if-eqz p0, :cond_2

    .line 20
    .line 21
    check-cast p1, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-static {p1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_2
    instance-of p0, p1, Ljava/lang/Boolean;

    .line 29
    .line 30
    if-eqz p0, :cond_3

    .line 31
    .line 32
    check-cast p1, Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-static {p1}, Lgk/m;->a(Ljava/lang/Boolean;)Lgk/B;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_3
    instance-of p0, p1, Ljava/util/Map;

    .line 40
    .line 41
    if-eqz p0, :cond_7

    .line 42
    .line 43
    if-eqz p0, :cond_4

    .line 44
    .line 45
    check-cast p1, Ljava/util/Map;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    const/4 p1, 0x0

    .line 49
    :goto_0
    if-nez p1, :cond_5

    .line 50
    .line 51
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_5
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-static {v0}, Lbi/G;->n(I)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-direct {p0, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Ljava/lang/Iterable;

    .line 72
    .line 73
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_6

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Ljava/util/Map$Entry;

    .line 88
    .line 89
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sget-object v2, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 98
    .line 99
    invoke-direct {v2, v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->valueToJsonElement(Ljava/lang/Object;)Lgk/l;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_6
    new-instance p1, Lgk/y;

    .line 108
    .line 109
    invoke-direct {p1, p0}, Lgk/y;-><init>(Ljava/util/Map;)V

    .line 110
    .line 111
    .line 112
    return-object p1

    .line 113
    :cond_7
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 114
    .line 115
    const-string v0, "data"

    .line 116
    .line 117
    const-string v1, "__type"

    .line 118
    .line 119
    if-eqz p0, :cond_8

    .line 120
    .line 121
    sget-object p0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 122
    .line 123
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;

    .line 124
    .line 125
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;->serializer()Lbk/c;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-virtual {p0, v2, p1}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    new-instance p1, Lgk/z;

    .line 134
    .line 135
    invoke-direct {p1}, Lgk/z;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v2, "Gradient"

    .line 139
    .line 140
    invoke-static {p1, v1, v2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1}, Lgk/z;->a()Lgk/y;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :cond_8
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 152
    .line 153
    if-eqz p0, :cond_9

    .line 154
    .line 155
    :try_start_0
    sget-object p0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 156
    .line 157
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;

    .line 158
    .line 159
    invoke-virtual {p0, v2, p1}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    new-instance v2, Lgk/z;

    .line 164
    .line 165
    invoke-direct {v2}, Lgk/z;-><init>()V

    .line 166
    .line 167
    .line 168
    const-string v3, "Artwork"

    .line 169
    .line 170
    invoke-static {v2, v1, v3}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v2}, Lgk/z;->a()Lgk/y;

    .line 177
    .line 178
    .line 179
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 180
    goto :goto_2

    .line 181
    :catch_0
    move-exception p0

    .line 182
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 189
    .line 190
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    invoke-static {p0}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    goto :goto_2

    .line 199
    :cond_9
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 200
    .line 201
    if-eqz p0, :cond_a

    .line 202
    .line 203
    :try_start_1
    sget-object p0, Lcom/apple/android/music/playback/util/SerializationUtils;->json:Lgk/c;

    .line 204
    .line 205
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->Companion:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;

    .line 206
    .line 207
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;->serializer()Lbk/c;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-virtual {p0, v2, p1}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    new-instance v2, Lgk/z;

    .line 216
    .line 217
    invoke-direct {v2}, Lgk/z;-><init>()V

    .line 218
    .line 219
    .line 220
    const-string v3, "EditorialVideo"

    .line 221
    .line 222
    invoke-static {v2, v1, v3}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v2, p0, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v2}, Lgk/z;->a()Lgk/y;

    .line 229
    .line 230
    .line 231
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 232
    goto :goto_2

    .line 233
    :catch_1
    move-exception p0

    .line 234
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 241
    .line 242
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    invoke-static {p0}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    :goto_2
    return-object p0

    .line 251
    :cond_a
    instance-of p0, p1, Ljava/util/List;

    .line 252
    .line 253
    if-eqz p0, :cond_c

    .line 254
    .line 255
    check-cast p1, Ljava/lang/Iterable;

    .line 256
    .line 257
    new-instance p0, Ljava/util/ArrayList;

    .line 258
    .line 259
    const/16 v0, 0xa

    .line 260
    .line 261
    invoke-static {p1, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 266
    .line 267
    .line 268
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_b

    .line 277
    .line 278
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    sget-object v1, Lcom/apple/android/music/playback/util/SerializationUtils;->INSTANCE:Lcom/apple/android/music/playback/util/SerializationUtils;

    .line 283
    .line 284
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->valueToJsonElement(Ljava/lang/Object;)Lgk/l;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    goto :goto_3

    .line 292
    :cond_b
    new-instance p1, Lgk/d;

    .line 293
    .line 294
    invoke-direct {p1, p0}, Lgk/d;-><init>(Ljava/util/List;)V

    .line 295
    .line 296
    .line 297
    return-object p1

    .line 298
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    invoke-static {p0}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    return-object p0
.end method
