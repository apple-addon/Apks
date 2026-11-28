.class public final Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OffersSerializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000c\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;",
        "Lbk/c;",
        "",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
        "<init>",
        "()V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Ljava/util/Map;",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Ljava/util/Map;)V",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "Lgk/c;",
        "jsonWithSettings",
        "Lgk/c;",
        "SV_MediaApi_release"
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;

.field private static final descriptor:Ldk/e;

.field private static final jsonWithSettings:Lgk/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ldk/e;

    .line 10
    .line 11
    const-string v1, "Offers"

    .line 12
    .line 13
    invoke-static {v1, v0}, Ldk/h;->b(Ljava/lang/String;[Ldk/e;)Ldk/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->descriptor:Ldk/e;

    .line 18
    .line 19
    new-instance v0, LBc/a;

    .line 20
    .line 21
    const/16 v1, 0x9

    .line 22
    .line 23
    invoke-direct {v0, v1}, LBc/a;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->jsonWithSettings:Lgk/c;

    .line 31
    .line 32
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
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->jsonWithSettings$lambda$0(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final jsonWithSettings$lambda$0(Lgk/g;)Lkotlin/Unit;
    .locals 1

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
    iput-boolean v0, p0, Lgk/g;->g:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lgk/g;->d:Z

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lgk/g;->b:Z

    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final serialize$lambda$25$lambda$24$lambda$23(Lcom/apple/android/music/mediaapi/models/internals/Offer;Lgk/z;)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "$this$addJsonObject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getBuyParams()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-string v1, "buyParams"

    .line 13
    .line 14
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getKind()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const-string v1, "kind"

    .line 24
    .line 25
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getType()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const-string v1, "type"

    .line 35
    .line 36
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getPriceFormatted()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    const-string v1, "priceFormatted"

    .line 46
    .line 47
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getPrice()Ljava/lang/Float;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-string v1, "price"

    .line 69
    .line 70
    invoke-virtual {p1, v0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 71
    .line 72
    .line 73
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getCallToActionLabel()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    const-string v1, "callToActionLabel"

    .line 80
    .line 81
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getUrl()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_6

    .line 89
    .line 90
    const-string v1, "url"

    .line 91
    .line 92
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getPeriod()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_7

    .line 100
    .line 101
    const-string v1, "period"

    .line 102
    .line 103
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isFamily()Ljava/lang/Boolean;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_8

    .line 111
    .line 112
    const-string v1, "isFamily"

    .line 113
    .line 114
    invoke-static {p1, v1, v0}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 115
    .line 116
    .line 117
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isStudent()Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    if-eqz v0, :cond_9

    .line 122
    .line 123
    const-string v1, "isStudent"

    .line 124
    .line 125
    invoke-static {p1, v1, v0}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 126
    .line 127
    .line 128
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getServiceTypes()[Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    if-eqz v0, :cond_a

    .line 133
    .line 134
    new-instance v1, Lgk/e;

    .line 135
    .line 136
    invoke-direct {v1}, Lgk/e;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-static {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->serialize$lambda$25$lambda$24$lambda$23$lambda$14$lambda$13([Ljava/lang/String;Lgk/e;)Lkotlin/Unit;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1}, Lgk/e;->b()Lgk/d;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const-string v1, "serviceTypes"

    .line 147
    .line 148
    invoke-virtual {p1, v0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 149
    .line 150
    .line 151
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getProductCode()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_b

    .line 156
    .line 157
    const-string v1, "productCode"

    .line 158
    .line 159
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isYearly()Ljava/lang/Boolean;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    if-eqz v0, :cond_c

    .line 167
    .line 168
    const-string v1, "isYearly"

    .line 169
    .line 170
    invoke-static {p1, v1, v0}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 171
    .line 172
    .line 173
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getIntroOfferPrice()Ljava/lang/Float;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    if-eqz v0, :cond_d

    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-static {v0}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    const-string v1, "introOfferPrice"

    .line 192
    .line 193
    invoke-virtual {p1, v0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 194
    .line 195
    .line 196
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getPriceForDisplay()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    if-eqz v0, :cond_e

    .line 201
    .line 202
    const-string v1, "priceForDisplay"

    .line 203
    .line 204
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getFreeTrialPeriod()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    if-eqz v0, :cond_f

    .line 212
    .line 213
    const-string v1, "freeTrialPeriod"

    .line 214
    .line 215
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getIntroOfferPriceForDisplay()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    if-eqz v0, :cond_10

    .line 223
    .line 224
    const-string v1, "introOfferPriceForDisplay"

    .line 225
    .line 226
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getIntroOfferPeriod()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    if-eqz v0, :cond_11

    .line 234
    .line 235
    const-string v1, "introOfferPeriod"

    .line 236
    .line 237
    invoke-static {p1, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getRenewalPeriod()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    if-eqz p0, :cond_12

    .line 245
    .line 246
    const-string v0, "renewalPeriod"

    .line 247
    .line 248
    invoke-static {p1, v0, p0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    :cond_12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 252
    .line 253
    return-object p0
.end method

.method private static final serialize$lambda$25$lambda$24$lambda$23$lambda$14$lambda$13([Ljava/lang/String;Lgk/e;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$putJsonArray"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    aget-object v2, p0, v1

    .line 11
    .line 12
    invoke-static {v2}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p1, v2}, Lgk/e;->a(Lgk/l;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method


# virtual methods
.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->deserialize(Lek/c;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public deserialize(Lek/c;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/c;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
            ">;"
        }
    .end annotation

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/k;

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    check-cast p1, Lgk/k;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    sget-object p0, Lbi/y;->a:Lbi/y;

    if-nez p1, :cond_1

    goto/16 :goto_3

    .line 3
    :cond_1
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object p1

    .line 5
    instance-of v2, p1, Lgk/d;

    if-eqz v2, :cond_7

    .line 6
    check-cast p1, Ljava/lang/Iterable;

    .line 7
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_6

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lgk/l;

    .line 8
    instance-of v2, p1, Lgk/y;

    if-eqz v2, :cond_2

    .line 9
    invoke-static {p1}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v2

    const-string v3, "merchandisingItemKeys"

    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    if-eqz v2, :cond_3

    invoke-static {v2}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v2

    const-string v3, "productCode"

    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    if-eqz v2, :cond_3

    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v2

    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_3
    move-object v2, v0

    .line 10
    :goto_2
    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->jsonWithSettings:Lgk/c;

    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/Offer;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;->serializer()Lbk/c;

    move-result-object v4

    invoke-virtual {v3, v4, p1}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getProductCode()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_4

    .line 12
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->setProductCode(Ljava/lang/String;)V

    .line 13
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getType()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_5

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getKind()Ljava/lang/String;

    move-result-object v2

    :cond_5
    if-eqz v2, :cond_2

    .line 14
    invoke-interface {v1, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_6
    return-object v1

    :cond_7
    :goto_3
    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->serialize(Lek/d;Ljava/util/Map;)V

    return-void
.end method

.method public serialize(Lek/d;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/d;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
            ">;)V"
        }
    .end annotation

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/p;

    if-eqz p0, :cond_0

    check-cast p1, Lgk/p;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    return-void

    .line 3
    :cond_1
    new-instance p0, Lgk/e;

    invoke-direct {p0}, Lgk/e;-><init>()V

    .line 4
    invoke-interface {p2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p2

    check-cast p2, Ljava/lang/Iterable;

    .line 5
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 6
    new-instance v1, Lgk/z;

    invoke-direct {v1}, Lgk/z;-><init>()V

    .line 7
    invoke-static {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->serialize$lambda$25$lambda$24$lambda$23(Lcom/apple/android/music/mediaapi/models/internals/Offer;Lgk/z;)Lkotlin/Unit;

    .line 8
    invoke-virtual {v1}, Lgk/z;->a()Lgk/y;

    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lgk/e;->a(Lgk/l;)V

    goto :goto_1

    .line 10
    :cond_2
    invoke-virtual {p0}, Lgk/e;->b()Lgk/d;

    move-result-object p0

    .line 11
    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void
.end method
