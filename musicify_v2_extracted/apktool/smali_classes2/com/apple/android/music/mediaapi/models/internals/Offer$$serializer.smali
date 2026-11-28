.class public final synthetic Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/internals/Offer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/internals/Offer.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Offer;",
        "",
        "Lbk/c;",
        "childSerializers",
        "()[Lbk/c;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.models.internals.Offer"

    .line 11
    .line 12
    const/16 v3, 0x17

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "id"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "buyParams"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "type"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "title"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "kind"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "price"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "priceFormatted"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "callToActionLabel"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "url"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "period"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "isFamily"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "isStudent"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v0, "serviceTypes"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    const-string v0, "durationInMilliseconds"

    .line 84
    .line 85
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    const-string v0, "productCode"

    .line 89
    .line 90
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    const-string v0, "metrics"

    .line 94
    .line 95
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    const-string v0, "isYearly"

    .line 99
    .line 100
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 101
    .line 102
    .line 103
    const-string v0, "introOfferPrice"

    .line 104
    .line 105
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 106
    .line 107
    .line 108
    const-string v0, "priceForDisplay"

    .line 109
    .line 110
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 111
    .line 112
    .line 113
    const-string v0, "freeTrialPeriod"

    .line 114
    .line 115
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 116
    .line 117
    .line 118
    const-string v0, "introOfferPriceForDisplay"

    .line 119
    .line 120
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 121
    .line 122
    .line 123
    const-string v0, "introOfferPeriod"

    .line 124
    .line 125
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 126
    .line 127
    .line 128
    const-string v0, "renewalPeriod"

    .line 129
    .line 130
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 131
    .line 132
    .line 133
    sput-object v1, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;->descriptor:Ldk/e;

    .line 134
    .line 135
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


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 6
    .line 7
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    sget-object v7, Lfk/B;->a:Lfk/B;

    .line 28
    .line 29
    invoke-static {v7}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 42
    .line 43
    .line 44
    move-result-object v11

    .line 45
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 46
    .line 47
    .line 48
    move-result-object v12

    .line 49
    sget-object v13, Lfk/h;->a:Lfk/h;

    .line 50
    .line 51
    invoke-static {v13}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 52
    .line 53
    .line 54
    move-result-object v14

    .line 55
    invoke-static {v13}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 56
    .line 57
    .line 58
    move-result-object v15

    .line 59
    const/16 v16, 0xc

    .line 60
    .line 61
    aget-object v0, v0, v16

    .line 62
    .line 63
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v17, Lfk/S;->a:Lfk/S;

    .line 68
    .line 69
    invoke-static/range {v17 .. v17}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 70
    .line 71
    .line 72
    move-result-object v17

    .line 73
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 74
    .line 75
    .line 76
    move-result-object v18

    .line 77
    sget-object v19, Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;

    .line 78
    .line 79
    invoke-static/range {v19 .. v19}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 80
    .line 81
    .line 82
    move-result-object v19

    .line 83
    invoke-static {v13}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 84
    .line 85
    .line 86
    move-result-object v13

    .line 87
    invoke-static {v7}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 92
    .line 93
    .line 94
    move-result-object v20

    .line 95
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 96
    .line 97
    .line 98
    move-result-object v21

    .line 99
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 100
    .line 101
    .line 102
    move-result-object v22

    .line 103
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 104
    .line 105
    .line 106
    move-result-object v23

    .line 107
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    move-object/from16 p0, v0

    .line 112
    .line 113
    const/16 v0, 0x17

    .line 114
    .line 115
    new-array v0, v0, [Lbk/c;

    .line 116
    .line 117
    const/16 v24, 0x0

    .line 118
    .line 119
    aput-object v2, v0, v24

    .line 120
    .line 121
    const/4 v2, 0x1

    .line 122
    aput-object v3, v0, v2

    .line 123
    .line 124
    const/4 v2, 0x2

    .line 125
    aput-object v4, v0, v2

    .line 126
    .line 127
    const/4 v2, 0x3

    .line 128
    aput-object v5, v0, v2

    .line 129
    .line 130
    const/4 v2, 0x4

    .line 131
    aput-object v6, v0, v2

    .line 132
    .line 133
    const/4 v2, 0x5

    .line 134
    aput-object v8, v0, v2

    .line 135
    .line 136
    const/4 v2, 0x6

    .line 137
    aput-object v9, v0, v2

    .line 138
    .line 139
    const/4 v2, 0x7

    .line 140
    aput-object v10, v0, v2

    .line 141
    .line 142
    const/16 v2, 0x8

    .line 143
    .line 144
    aput-object v11, v0, v2

    .line 145
    .line 146
    const/16 v2, 0x9

    .line 147
    .line 148
    aput-object v12, v0, v2

    .line 149
    .line 150
    const/16 v2, 0xa

    .line 151
    .line 152
    aput-object v14, v0, v2

    .line 153
    .line 154
    const/16 v2, 0xb

    .line 155
    .line 156
    aput-object v15, v0, v2

    .line 157
    .line 158
    aput-object p0, v0, v16

    .line 159
    .line 160
    const/16 v2, 0xd

    .line 161
    .line 162
    aput-object v17, v0, v2

    .line 163
    .line 164
    const/16 v2, 0xe

    .line 165
    .line 166
    aput-object v18, v0, v2

    .line 167
    .line 168
    const/16 v2, 0xf

    .line 169
    .line 170
    aput-object v19, v0, v2

    .line 171
    .line 172
    const/16 v2, 0x10

    .line 173
    .line 174
    aput-object v13, v0, v2

    .line 175
    .line 176
    const/16 v2, 0x11

    .line 177
    .line 178
    aput-object v7, v0, v2

    .line 179
    .line 180
    const/16 v2, 0x12

    .line 181
    .line 182
    aput-object v20, v0, v2

    .line 183
    .line 184
    const/16 v2, 0x13

    .line 185
    .line 186
    aput-object v21, v0, v2

    .line 187
    .line 188
    const/16 v2, 0x14

    .line 189
    .line 190
    aput-object v22, v0, v2

    .line 191
    .line 192
    const/16 v2, 0x15

    .line 193
    .line 194
    aput-object v23, v0, v2

    .line 195
    .line 196
    const/16 v2, 0x16

    .line 197
    .line 198
    aput-object v1, v0, v2

    .line 199
    .line 200
    return-object v0
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Offer;
    .locals 32

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v2

    const/4 v5, 0x0

    move-object/from16 v16, v2

    move-object v2, v5

    move-object v3, v2

    move-object v4, v3

    move-object v7, v4

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object v15, v14

    move-object/from16 v17, v15

    move-object/from16 v18, v17

    move-object/from16 v19, v18

    move-object/from16 v20, v19

    move-object/from16 v21, v20

    move-object/from16 v22, v21

    move-object/from16 v23, v22

    move-object/from16 v24, v23

    move-object/from16 v25, v24

    move-object/from16 v27, v25

    const/4 v6, 0x0

    const/16 v26, 0x1

    :goto_0
    if-eqz v26, :cond_0

    move-object/from16 v28, v7

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v7

    packed-switch v7, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v7}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v7, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v29, v4

    const/16 v4, 0x16

    invoke-interface {v0, v1, v4, v7, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Ljava/lang/String;

    const/high16 v4, 0x400000

    :goto_1
    or-int/2addr v6, v4

    :goto_2
    move-object/from16 v7, v28

    :goto_3
    move-object/from16 v4, v29

    goto :goto_0

    :pswitch_1
    move-object/from16 v29, v4

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/16 v7, 0x15

    invoke-interface {v0, v1, v7, v4, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v15, v4

    check-cast v15, Ljava/lang/String;

    const/high16 v4, 0x200000

    goto :goto_1

    :pswitch_2
    move-object/from16 v29, v4

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/16 v7, 0x14

    invoke-interface {v0, v1, v7, v4, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v14, v4

    check-cast v14, Ljava/lang/String;

    const/high16 v4, 0x100000

    goto :goto_1

    :pswitch_3
    move-object/from16 v29, v4

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/16 v7, 0x13

    invoke-interface {v0, v1, v7, v4, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v13, v4

    check-cast v13, Ljava/lang/String;

    const/high16 v4, 0x80000

    goto :goto_1

    :pswitch_4
    move-object/from16 v29, v4

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/16 v7, 0x12

    invoke-interface {v0, v1, v7, v4, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v12, v4

    check-cast v12, Ljava/lang/String;

    const/high16 v4, 0x40000

    goto :goto_1

    :pswitch_5
    move-object/from16 v29, v4

    sget-object v4, Lfk/B;->a:Lfk/B;

    const/16 v7, 0x11

    invoke-interface {v0, v1, v7, v4, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v11, v4

    check-cast v11, Ljava/lang/Float;

    const/high16 v4, 0x20000

    goto :goto_1

    :pswitch_6
    move-object/from16 v29, v4

    sget-object v4, Lfk/h;->a:Lfk/h;

    const/16 v7, 0x10

    invoke-interface {v0, v1, v7, v4, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v10, v4

    check-cast v10, Ljava/lang/Boolean;

    const/high16 v4, 0x10000

    goto :goto_1

    :pswitch_7
    move-object/from16 v29, v4

    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;

    const/16 v7, 0xf

    invoke-interface {v0, v1, v7, v4, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v9, v4

    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    const v4, 0x8000

    goto :goto_1

    :pswitch_8
    move-object/from16 v29, v4

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/16 v7, 0xe

    invoke-interface {v0, v1, v7, v4, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Ljava/lang/String;

    or-int/lit16 v6, v6, 0x4000

    goto/16 :goto_2

    :pswitch_9
    move-object/from16 v29, v4

    sget-object v4, Lfk/S;->a:Lfk/S;

    const/16 v7, 0xd

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Long;

    or-int/lit16 v6, v6, 0x2000

    goto/16 :goto_2

    :pswitch_a
    move-object/from16 v29, v4

    const/16 v4, 0xc

    aget-object v7, v16, v4

    invoke-interface {v0, v1, v4, v7, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Ljava/lang/String;

    or-int/lit16 v6, v6, 0x1000

    goto/16 :goto_2

    :pswitch_b
    move-object/from16 v29, v4

    sget-object v4, Lfk/h;->a:Lfk/h;

    const/16 v7, 0xb

    move-object/from16 v30, v2

    move-object/from16 v2, v29

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Ljava/lang/Boolean;

    or-int/lit16 v6, v6, 0x800

    move-object/from16 v7, v28

    :goto_4
    move-object/from16 v2, v30

    goto/16 :goto_0

    :pswitch_c
    move-object/from16 v30, v2

    move-object v2, v4

    sget-object v4, Lfk/h;->a:Lfk/h;

    const/16 v7, 0xa

    move-object/from16 v29, v2

    move-object/from16 v2, v28

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Ljava/lang/Boolean;

    or-int/lit16 v6, v6, 0x400

    :goto_5
    move-object/from16 v4, v29

    goto :goto_4

    :pswitch_d
    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v28

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/16 v7, 0x9

    move-object/from16 v2, v27

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v27, v2

    check-cast v27, Ljava/lang/String;

    or-int/lit16 v6, v6, 0x200

    :goto_6
    move-object/from16 v7, v28

    goto :goto_5

    :pswitch_e
    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v27

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/16 v7, 0x8

    move-object/from16 v2, v25

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v25, v2

    check-cast v25, Ljava/lang/String;

    or-int/lit16 v6, v6, 0x100

    goto :goto_6

    :pswitch_f
    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v25

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v7, 0x7

    move-object/from16 v2, v24

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v24, v2

    check-cast v24, Ljava/lang/String;

    or-int/lit16 v6, v6, 0x80

    goto :goto_6

    :pswitch_10
    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v24

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v7, 0x6

    move-object/from16 v2, v23

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v23, v2

    check-cast v23, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x40

    goto :goto_6

    :pswitch_11
    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v23

    sget-object v4, Lfk/B;->a:Lfk/B;

    const/4 v7, 0x5

    move-object/from16 v2, v22

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v22, v2

    check-cast v22, Ljava/lang/Float;

    or-int/lit8 v6, v6, 0x20

    goto :goto_6

    :pswitch_12
    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v22

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v7, 0x4

    move-object/from16 v2, v21

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v21, v2

    check-cast v21, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x10

    goto :goto_6

    :pswitch_13
    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v21

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v7, 0x3

    move-object/from16 v2, v20

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x8

    goto/16 :goto_6

    :pswitch_14
    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v20

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v7, 0x2

    move-object/from16 v2, v19

    invoke-interface {v0, v1, v7, v4, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x4

    goto/16 :goto_6

    :pswitch_15
    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v19

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v7, v23

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move-object/from16 v18, v28

    move-object/from16 v28, v14

    move-object v14, v7

    const/4 v7, 0x1

    invoke-interface {v0, v1, v7, v4, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x2

    move-object/from16 v7, v18

    move-object/from16 v9, v23

    move-object/from16 v2, v30

    move-object/from16 v18, v4

    move-object/from16 v23, v14

    move-object/from16 v14, v28

    goto/16 :goto_3

    :pswitch_16
    move-object/from16 v7, v23

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move-object/from16 v18, v28

    move-object/from16 v28, v14

    move-object v14, v7

    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v19

    const/4 v7, 0x1

    sget-object v4, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v7, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v17, v27

    move-object/from16 v27, v13

    move-object v13, v7

    const/4 v7, 0x0

    invoke-interface {v0, v1, v7, v4, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x1

    move-object/from16 v7, v18

    move-object/from16 v8, v22

    move-object/from16 v2, v30

    move-object/from16 v18, v9

    move-object/from16 v22, v13

    move-object/from16 v9, v23

    move-object/from16 v13, v27

    move-object/from16 v23, v14

    move-object/from16 v27, v17

    move-object/from16 v14, v28

    move-object/from16 v17, v4

    goto/16 :goto_3

    :pswitch_17
    move-object/from16 v7, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v17, v27

    move-object/from16 v27, v13

    move-object v13, v7

    move-object/from16 v7, v23

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move-object/from16 v18, v28

    move-object/from16 v28, v14

    move-object v14, v7

    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v2, v19

    const/4 v7, 0x0

    move-object/from16 v4, v17

    move-object/from16 v17, v8

    move-object/from16 v8, v22

    move-object/from16 v22, v13

    move-object/from16 v13, v27

    move-object/from16 v27, v4

    move/from16 v26, v7

    move-object/from16 v7, v18

    move-object/from16 v4, v29

    move-object/from16 v2, v30

    move-object/from16 v18, v9

    move-object/from16 v9, v23

    move-object/from16 v23, v14

    move-object/from16 v14, v28

    goto/16 :goto_0

    :cond_0
    move-object/from16 v28, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v17, v27

    move-object/from16 v27, v13

    move-object/from16 v13, v28

    move-object/from16 v30, v2

    move-object/from16 v29, v4

    move-object/from16 v28, v14

    move-object/from16 v2, v19

    move-object/from16 v14, v23

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move-object/from16 v18, v7

    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move v7, v6

    new-instance v6, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    const/16 v31, 0x0

    move-object/from16 v26, v12

    move-object/from16 v12, v21

    move-object/from16 v16, v25

    move-object/from16 v19, v29

    move-object/from16 v21, v30

    move-object/from16 v30, v5

    move-object/from16 v25, v11

    move-object/from16 v29, v15

    move-object/from16 v11, v20

    move-object/from16 v15, v24

    move-object/from16 v20, v3

    move-object/from16 v24, v10

    move-object v10, v2

    invoke-direct/range {v6 .. v31}, Lcom/apple/android/music/mediaapi/models/internals/Offer;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V

    return-object v6

    nop

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Offer;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Offer;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V

    return-void
.end method

.method public bridge synthetic typeParametersSerializers()[Lbk/c;
    .locals 0

    .line 1
    sget-object p0, Lfk/c0;->a:[Lbk/c;

    .line 2
    .line 3
    return-object p0
.end method
