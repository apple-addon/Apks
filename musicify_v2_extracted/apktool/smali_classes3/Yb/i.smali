.class public abstract LYb/i;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYb/i$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000b2\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014\u00a2\u0006\u0004\u0008\u0012\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00068\u0014@\u0014X\u0094\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8DX\u0084\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"R\u0014\u0010%\u001a\u00020\u00198&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010\u001d\u00a8\u0006&"
    }
    d2 = {
        "LYb/i;",
        "LYb/f;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "",
        "hasUberForPage",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "",
        "indexInShelf",
        "",
        "entities",
        "Landroid/os/Bundle;",
        "extras",
        "",
        "onLockupClicked",
        "(ILjava/util/List;Landroid/os/Bundle;)V",
        "onLockupLongClicked",
        "hasDarkHeader",
        "Z",
        "getHasDarkHeader",
        "()Z",
        "setHasDarkHeader",
        "(Z)V",
        "LZb/g;",
        "mixedContentLockupFactory",
        "LZb/g;",
        "getMixedContentLockupFactory",
        "()LZb/g;",
        "Lcom/apple/android/music/common/t0;",
        "viewController$delegate",
        "Lai/k;",
        "getViewController",
        "()Lcom/apple/android/music/common/t0;",
        "viewController",
        "getLockupFactory",
        "lockupFactory",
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


# instance fields
.field private hasDarkHeader:Z

.field private final mixedContentLockupFactory:LZb/g;

.field private final viewController$delegate:Lai/k;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LZb/n;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LYb/i;->mixedContentLockupFactory:LZb/g;

    .line 10
    .line 11
    new-instance v0, LI/q0;

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-direct {v0, p0, v1}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LYb/i;->viewController$delegate:Lai/k;

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic onLockupClicked$default(LYb/i;ILjava/util/List;Landroid/os/Bundle;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p5, :cond_1

    .line 2
    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LYb/i;->onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: onLockupClicked"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method public static synthetic s1(LYb/i;)Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    invoke-static {p0}, LYb/i;->viewController_delegate$lambda$0(LYb/i;)Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final viewController_delegate$lambda$0(LYb/i;)Lcom/apple/android/music/common/t0;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v1, "requireContext(...)"

    .line 8
    .line 9
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method


# virtual methods
.method public getHasDarkHeader()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LYb/i;->hasDarkHeader:Z

    .line 2
    .line 3
    return p0
.end method

.method public abstract getLockupFactory()LZb/g;
.end method

.method public getMixedContentLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, LYb/i;->mixedContentLockupFactory:LZb/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getViewController()Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    iget-object p0, p0, LYb/i;->viewController$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/t0;

    .line 8
    .line 9
    return-object p0
.end method

.method public hasUberForPage(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "entities"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    const-string v1, "KEY_RELATIONSHIP_TITLE"

    .line 10
    .line 11
    invoke-virtual {p3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v1, v0

    .line 17
    :goto_0
    const/4 v2, 0x0

    .line 18
    if-eqz p3, :cond_1

    .line 19
    .line 20
    const-string v3, "KEY_SHELF_INDEX"

    .line 21
    .line 22
    invoke-virtual {p3, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v3, v2

    .line 28
    :goto_1
    invoke-static {v3, v1}, Lcom/apple/android/music/metrics/c;->e(ILjava/lang/String;)Ljava/util/HashMap;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    iput-object v3, v4, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 37
    .line 38
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    if-eqz p3, :cond_2

    .line 45
    .line 46
    const-string v4, "KEY_ITEM_TARGET_TYPE_ORDINAL"

    .line 47
    .line 48
    const/4 v5, -0x1

    .line 49
    invoke-virtual {p3, v4, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    move-object v4, v0

    .line 59
    :goto_2
    if-eqz v4, :cond_3

    .line 60
    .line 61
    sget-object v5, LYb/i$a;->a:Lhi/b;

    .line 62
    .line 63
    invoke-static {v5}, Lbi/o;->r(Ljava/util/Collection;)Lui/f;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    invoke-virtual {v6, v7}, Lui/f;->g(I)Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    if-eqz v6, :cond_3

    .line 76
    .line 77
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    invoke-virtual {v5, v4}, Lhi/b;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_3
    move-object v4, v0

    .line 89
    :goto_3
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    sget-object v6, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 94
    .line 95
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_5

    .line 104
    .line 105
    if-eqz v4, :cond_5

    .line 106
    .line 107
    new-instance v6, Lp7/a;

    .line 108
    .line 109
    check-cast p2, Ljava/util/Collection;

    .line 110
    .line 111
    new-array v2, v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    invoke-interface {p2, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    check-cast p2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 118
    .line 119
    invoke-direct {v6, p2, v0, v0}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v6, p1}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-virtual {v4}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    if-eqz p3, :cond_4

    .line 131
    .line 132
    const-string v0, "KEY_RECOMMENDATION_ID"

    .line 133
    .line 134
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    :cond_4
    move-object v9, v0

    .line 139
    invoke-virtual {p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 140
    .line 141
    .line 142
    move-result-object p3

    .line 143
    invoke-virtual {p3, p2, p1, v2, v9}, Lcom/apple/android/music/common/t0;->M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    invoke-virtual {v6, p1}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    const-string p0, "requireContext(...)"

    .line 156
    .line 157
    invoke-static {v8, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    new-instance p0, Landroid/util/Pair;

    .line 161
    .line 162
    const-string p1, "sectionName"

    .line 163
    .line 164
    invoke-direct {p0, p1, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    filled-new-array {p0}, [Landroid/util/Pair;

    .line 168
    .line 169
    .line 170
    move-result-object v11

    .line 171
    invoke-static/range {v6 .. v11}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :cond_5
    new-instance p2, Ljava/util/HashMap;

    .line 176
    .line 177
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 178
    .line 179
    .line 180
    if-eqz v4, :cond_6

    .line 181
    .line 182
    const v0, 0x7f0a0788

    .line 183
    .line 184
    .line 185
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {p2, v0, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    :cond_6
    const v0, 0x7f0a0786

    .line 193
    .line 194
    .line 195
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {p2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    if-eqz p3, :cond_8

    .line 207
    .line 208
    const-string v0, "key_action_detail_override"

    .line 209
    .line 210
    const-class v1, Lkotlin/Pair;

    .line 211
    .line 212
    invoke-static {p3, v0, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Lkotlin/Pair;

    .line 217
    .line 218
    if-eqz v0, :cond_8

    .line 219
    .line 220
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    instance-of v1, v1, Ljava/lang/String;

    .line 225
    .line 226
    if-eqz v1, :cond_8

    .line 227
    .line 228
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    if-eqz v1, :cond_7

    .line 233
    .line 234
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    instance-of v1, v1, Ljava/lang/String;

    .line 239
    .line 240
    if-eqz v1, :cond_8

    .line 241
    .line 242
    :cond_7
    const v1, 0x7f0a0782

    .line 243
    .line 244
    .line 245
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {p2, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    :cond_8
    if-eqz p3, :cond_9

    .line 253
    .line 254
    const-string v0, "ARGS_METRICS_TARGET_ID"

    .line 255
    .line 256
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    if-eqz v0, :cond_9

    .line 261
    .line 262
    const v1, 0x7f0a0787

    .line 263
    .line 264
    .line 265
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-virtual {p2, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    :cond_9
    const v0, 0x7f0a0823

    .line 273
    .line 274
    .line 275
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 280
    .line 281
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    invoke-virtual {p0, v3, p2, p1, p3}, Lcom/apple/android/music/common/t0;->D0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/HashMap;ILandroid/os/Bundle;)V

    .line 296
    .line 297
    .line 298
    return-void
.end method

.method public onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "entities"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    const v1, 0x7f0a0823

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, Lkotlin/Pair;

    .line 33
    .line 34
    invoke-direct {p0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v0, p2, p0, p1, p3}, Lcom/apple/android/music/common/t0;->E0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILandroid/os/Bundle;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public setHasDarkHeader(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LYb/i;->hasDarkHeader:Z

    .line 2
    .line 3
    return-void
.end method
