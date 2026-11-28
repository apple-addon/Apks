.class public final Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;
.super Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \u001a2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u001bB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJC\u0010\u0014\u001a\u00020\u00132\u0008\u0010\r\u001a\u0004\u0018\u00010\u00022(\u0010\u0012\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f\u0018\u00010\u000eH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015JC\u0010\u0016\u001a\u00020\u00132\u0008\u0010\r\u001a\u0004\u0018\u00010\u00022(\u0010\u0012\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f\u0018\u00010\u000eH\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0017R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0018R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0019\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;",
        "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/listennow/ListenNowRoomViewModel;",
        "viewModel",
        "Lya/k;",
        "mAccumulatorFactory",
        "",
        "pageTitle",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Lya/k;Ljava/lang/String;)V",
        "reco",
        "",
        "",
        "Lcom/apple/android/music/utils/t0;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "badgingMap",
        "",
        "buildPageContentModels",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V",
        "buildModels",
        "Landroid/content/Context;",
        "Lya/k;",
        "Ljava/lang/String;",
        "Companion",
        "a",
        "app_fuseRelease"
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
.field public static final $stable:I = 0x8

.field private static final BLANK_TITLE:Ljava/lang/String; = " "

.field public static final Companion:Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "ListenNowRoomEpoxyController"


# instance fields
.field private final mAccumulatorFactory:Lya/k;

.field private final mCtx:Landroid/content/Context;

.field private final pageTitle:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->Companion:Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Lya/k;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "mCtx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewModel"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "mAccumulatorFactory"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;-><init>(Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;Lya/k;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->mCtx:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->mAccumulatorFactory:Lya/k;

    .line 22
    .line 23
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->pageTitle:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method

.method private final buildPageContentModels(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    if-eqz v1, :cond_6

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    if-eqz v3, :cond_6

    .line 12
    .line 13
    const-string v4, "contents"

    .line 14
    .line 15
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 20
    .line 21
    if-eqz v3, :cond_6

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-eqz v3, :cond_6

    .line 28
    .line 29
    new-instance v8, Lcom/apple/android/music/common/t0;

    .line 30
    .line 31
    iget-object v4, v0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->mCtx:Landroid/content/Context;

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-direct {v8, v4, v5}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 35
    .line 36
    .line 37
    iput-object v1, v8, Lcom/apple/android/music/common/t0;->W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    array-length v11, v3

    .line 40
    const/4 v4, 0x0

    .line 41
    move v12, v4

    .line 42
    move v13, v12

    .line 43
    :goto_0
    if-ge v12, v11, :cond_5

    .line 44
    .line 45
    aget-object v6, v3, v12

    .line 46
    .line 47
    instance-of v4, v6, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 48
    .line 49
    const/4 v10, 0x0

    .line 50
    if-eqz v4, :cond_3

    .line 51
    .line 52
    move-object v4, v6

    .line 53
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 54
    .line 55
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getDisplayKind()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    const-string v7, "MusicCoverGrid"

    .line 60
    .line 61
    invoke-virtual {v7, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_2

    .line 66
    .line 67
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    if-nez v5, :cond_1

    .line 72
    .line 73
    :try_start_0
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    if-eqz v5, :cond_0

    .line 78
    .line 79
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getNextUpdateDate()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v10

    .line 83
    :cond_0
    sget v5, Lcom/apple/android/music/utils/J;->b:I

    .line 84
    .line 85
    invoke-static {v10}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-static {v5}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    new-instance v7, Ljava/text/SimpleDateFormat;

    .line 97
    .line 98
    iget-object v9, v0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->mCtx:Landroid/content/Context;

    .line 99
    .line 100
    const v10, 0x7f140628

    .line 101
    .line 102
    .line 103
    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    invoke-direct {v7, v9}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v7, v5}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 114
    goto :goto_1

    .line 115
    :catch_0
    const-string v5, " "

    .line 116
    .line 117
    :cond_1
    :goto_1
    new-instance v7, Lcom/apple/android/music/h0;

    .line 118
    .line 119
    invoke-direct {v7}, Lcom/apple/android/music/h0;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    const-string v14, "recommendation:"

    .line 131
    .line 132
    const-string v15, ":relationship:"

    .line 133
    .line 134
    const/16 v16, 0x1

    .line 135
    .line 136
    const-string v2, ":title"

    .line 137
    .line 138
    invoke-static {v14, v9, v15, v10, v2}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v7, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 146
    .line 147
    .line 148
    iput-object v5, v7, Lcom/apple/android/music/h0;->l:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Recommendation;->hasSeeAll()Ljava/lang/Boolean;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 158
    .line 159
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 164
    .line 165
    .line 166
    iput-boolean v2, v7, Lcom/apple/android/music/h0;->x:Z

    .line 167
    .line 168
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$b;

    .line 169
    .line 170
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 171
    .line 172
    .line 173
    iput-object v2, v7, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 174
    .line 175
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$c;

    .line 176
    .line 177
    check-cast v6, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 178
    .line 179
    invoke-direct {v2, v6, v8}, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$c;-><init>(Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/t0;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 183
    .line 184
    .line 185
    iput-object v2, v7, Lcom/apple/android/music/h0;->k:Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$c;

    .line 186
    .line 187
    invoke-interface {v0, v7}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 188
    .line 189
    .line 190
    move-object/from16 v9, p2

    .line 191
    .line 192
    invoke-direct {v0, v4, v9}, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->buildPageContentModels(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_2
    move-object/from16 v9, p2

    .line 197
    .line 198
    const/16 v16, 0x1

    .line 199
    .line 200
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getDisplayKind()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    new-instance v2, Ljava/lang/Throwable;

    .line 204
    .line 205
    invoke-direct {v2}, Ljava/lang/Throwable;-><init>()V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v2}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_3
    move-object/from16 v9, p2

    .line 213
    .line 214
    const/16 v16, 0x1

    .line 215
    .line 216
    iget-object v7, v0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->mAccumulatorFactory:Lya/k;

    .line 217
    .line 218
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    .line 220
    .line 221
    const-string v2, "entity"

    .line 222
    .line 223
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    new-instance v4, LVa/r;

    .line 227
    .line 228
    const/4 v5, 0x1

    .line 229
    invoke-direct/range {v4 .. v10}, LVa/r;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4, v0}, LVa/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    check-cast v2, Ljava/lang/Boolean;

    .line 237
    .line 238
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    if-nez v2, :cond_4

    .line 243
    .line 244
    move/from16 v13, v16

    .line 245
    .line 246
    :cond_4
    :goto_2
    add-int/lit8 v12, v12, 0x1

    .line 247
    .line 248
    goto/16 :goto_0

    .line 249
    .line 250
    :cond_5
    if-eqz v13, :cond_6

    .line 251
    .line 252
    invoke-virtual {v0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->listenToMediaLibraryState()V

    .line 253
    .line 254
    .line 255
    :cond_6
    return-void
.end method


# virtual methods
.method public buildModels(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->pageTitle:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->pageTitle:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->buildTitleModel(Ljava/lang/String;)V

    .line 4
    :cond_1
    :goto_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->buildPageContentModels(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V

    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->buildModels(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V

    return-void
.end method
