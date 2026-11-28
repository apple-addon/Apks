.class public final Lcom/apple/android/music/concerts/ConcertHubRoomFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ConcertHubRoomFragment;",
        "LYb/i;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/concerts/x;",
        "uiState",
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
.field public static final synthetic e:I


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/Object;

.field public final c:Landroidx/lifecycle/d0;

.field public final d:Lj8/h;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->b:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, LCk/F;

    .line 9
    .line 10
    const/4 v1, 0x5

    .line 11
    invoke-direct {v0, p0, v1}, LCk/F;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$d;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$d;-><init>(Lcom/apple/android/music/concerts/ConcertHubRoomFragment;)V

    .line 17
    .line 18
    .line 19
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 20
    .line 21
    new-instance v3, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$e;

    .line 22
    .line 23
    invoke-direct {v3, v1}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$e;-><init>(Lcom/apple/android/music/concerts/ConcertHubRoomFragment$d;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 31
    .line 32
    const-class v3, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    new-instance v3, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$f;

    .line 39
    .line 40
    invoke-direct {v3, v1}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$f;-><init>(Lai/k;)V

    .line 41
    .line 42
    .line 43
    new-instance v4, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$g;

    .line 44
    .line 45
    invoke-direct {v4, v1}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$g;-><init>(Lai/k;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->c:Landroidx/lifecycle/d0;

    .line 53
    .line 54
    new-instance v0, Lj8/h;

    .line 55
    .line 56
    invoke-direct {v0}, Lj8/h;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->d:Lj8/h;

    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 2

    .line 1
    const p2, 0xe8dcd92

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object p2, LRb/n;->h:Lz0/E1;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->d:Lj8/h;

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$a;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$a;-><init>(Lcom/apple/android/music/concerts/ConcertHubRoomFragment;)V

    .line 18
    .line 19
    .line 20
    const p0, -0x53b0ef2e

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-static {p0, v1, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const/16 v0, 0x38

    .line 29
    .line 30
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1}, Lz0/n;->J()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->d:Lj8/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const-string v1, "intent_key_path"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object p1, v0

    .line 19
    :goto_0
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const-string v1, "containers"

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-object p1, v0

    .line 35
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    const-string v1, "intent_key_query_parameters"

    .line 44
    .line 45
    const-class v2, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/util/HashMap;

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    move-object p1, v0

    .line 55
    :goto_2
    if-eqz p1, :cond_3

    .line 56
    .line 57
    move-object v0, p1

    .line 58
    :cond_3
    if-eqz v0, :cond_4

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 62
    .line 63
    :goto_3
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->b:Ljava/lang/Object;

    .line 64
    .line 65
    return-void
.end method

.method public final t1(Lcom/apple/android/music/concerts/x;Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const-string v3, "uiState"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, 0x7df233a1

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p2

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v12

    .line 21
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v4, 0x2

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    const/4 v3, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v3, v4

    .line 31
    :goto_0
    or-int/2addr v3, v2

    .line 32
    invoke-virtual {v12, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    const/16 v5, 0x20

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/16 v5, 0x10

    .line 42
    .line 43
    :goto_1
    or-int/2addr v3, v5

    .line 44
    and-int/lit8 v3, v3, 0x13

    .line 45
    .line 46
    const/16 v5, 0x12

    .line 47
    .line 48
    if-ne v3, v5, :cond_3

    .line 49
    .line 50
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_2

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_2
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 58
    .line 59
    .line 60
    :goto_2
    move-object v14, v12

    .line 61
    goto/16 :goto_15

    .line 62
    .line 63
    :cond_3
    :goto_3
    instance-of v3, v1, Lcom/apple/android/music/concerts/x$b;

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v7, 0x1

    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    const v3, 0x10eb888

    .line 71
    .line 72
    .line 73
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v6, v12, v5, v7}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    instance-of v3, v1, Lcom/apple/android/music/concerts/x$a;

    .line 84
    .line 85
    if-eqz v3, :cond_5

    .line 86
    .line 87
    const v3, 0x110491c

    .line 88
    .line 89
    .line 90
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 91
    .line 92
    .line 93
    move-object v3, v1

    .line 94
    check-cast v3, Lcom/apple/android/music/concerts/x$a;

    .line 95
    .line 96
    iget-object v3, v3, Lcom/apple/android/music/concerts/x$a;->a:Ljava/util/List;

    .line 97
    .line 98
    invoke-static {v3, v6, v12, v5, v4}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    instance-of v3, v1, Lcom/apple/android/music/concerts/x$c;

    .line 106
    .line 107
    if-eqz v3, :cond_26

    .line 108
    .line 109
    const v3, 0x113e644

    .line 110
    .line 111
    .line 112
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 113
    .line 114
    .line 115
    move-object v3, v1

    .line 116
    check-cast v3, Lcom/apple/android/music/concerts/x$c;

    .line 117
    .line 118
    iget-object v3, v3, Lcom/apple/android/music/concerts/x$c;->a:Ljava/util/ArrayList;

    .line 119
    .line 120
    invoke-static {v3}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    check-cast v3, Lkotlin/Pair;

    .line 125
    .line 126
    if-nez v3, :cond_6

    .line 127
    .line 128
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    if-eqz v3, :cond_25

    .line 136
    .line 137
    new-instance v4, Lj8/j;

    .line 138
    .line 139
    invoke-direct {v4, v0, v1, v2}, Lj8/j;-><init>(Lcom/apple/android/music/concerts/ConcertHubRoomFragment;Lcom/apple/android/music/concerts/x;I)V

    .line 140
    .line 141
    .line 142
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 143
    .line 144
    return-void

    .line 145
    :cond_6
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    check-cast v8, Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 156
    .line 157
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    if-eqz v3, :cond_7

    .line 166
    .line 167
    invoke-static {v3}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    goto :goto_4

    .line 172
    :cond_7
    move-object v3, v6

    .line 173
    :goto_4
    invoke-static {v12}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 174
    .line 175
    .line 176
    move-result-object v10

    .line 177
    move-object v11, v3

    .line 178
    check-cast v11, Ljava/util/Collection;

    .line 179
    .line 180
    if-eqz v11, :cond_8

    .line 181
    .line 182
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 183
    .line 184
    .line 185
    move-result v11

    .line 186
    if-eqz v11, :cond_9

    .line 187
    .line 188
    :cond_8
    move v3, v5

    .line 189
    move-object v14, v12

    .line 190
    goto/16 :goto_13

    .line 191
    .line 192
    :cond_9
    const v11, 0x11ac166

    .line 193
    .line 194
    .line 195
    invoke-virtual {v12, v11}, Lz0/q;->P(I)V

    .line 196
    .line 197
    .line 198
    if-eqz v9, :cond_b

    .line 199
    .line 200
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 201
    .line 202
    .line 203
    move-result v11

    .line 204
    if-eqz v11, :cond_a

    .line 205
    .line 206
    goto :goto_5

    .line 207
    :cond_a
    move v11, v5

    .line 208
    goto :goto_6

    .line 209
    :cond_b
    :goto_5
    move v11, v7

    .line 210
    :goto_6
    const v13, -0xcb68f65

    .line 211
    .line 212
    .line 213
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 214
    .line 215
    .line 216
    if-nez v8, :cond_c

    .line 217
    .line 218
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 219
    .line 220
    .line 221
    move-object v13, v6

    .line 222
    goto :goto_9

    .line 223
    :cond_c
    const-string v13, "favorite-artists-concerts"

    .line 224
    .line 225
    invoke-virtual {v8, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v13

    .line 229
    if-nez v13, :cond_e

    .line 230
    .line 231
    const-string v13, "popular-concerts"

    .line 232
    .line 233
    invoke-virtual {v8, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v13

    .line 237
    if-eqz v13, :cond_d

    .line 238
    .line 239
    goto :goto_7

    .line 240
    :cond_d
    sget-object v13, LW8/c;->edgeToEdge:LW8/c;

    .line 241
    .line 242
    goto :goto_8

    .line 243
    :cond_e
    :goto_7
    sget-object v13, LW8/c;->b:LW8/c;

    .line 244
    .line 245
    :goto_8
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 246
    .line 247
    .line 248
    :goto_9
    if-nez v13, :cond_f

    .line 249
    .line 250
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    if-eqz v3, :cond_25

    .line 261
    .line 262
    new-instance v4, Lcb/m0;

    .line 263
    .line 264
    const/4 v5, 0x1

    .line 265
    invoke-direct {v4, v2, v5, v0, v1}, Lcb/m0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 269
    .line 270
    return-void

    .line 271
    :cond_f
    sget-object v14, LW8/c;->edgeToEdge:LW8/c;

    .line 272
    .line 273
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 274
    .line 275
    const/4 v7, 0x6

    .line 276
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 277
    .line 278
    const/4 v6, 0x0

    .line 279
    if-ne v13, v14, :cond_1a

    .line 280
    .line 281
    const v13, 0x11d2abc

    .line 282
    .line 283
    .line 284
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 285
    .line 286
    .line 287
    invoke-static {v4, v10, v6, v7}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    sget-object v7, LSb/v;->a:LSb/v;

    .line 292
    .line 293
    const v13, 0x3195a9e4

    .line 294
    .line 295
    .line 296
    invoke-virtual {v12, v13}, Lz0/q;->P(I)V

    .line 297
    .line 298
    .line 299
    if-nez v11, :cond_11

    .line 300
    .line 301
    invoke-static {v12}, LRb/I;->a(Lz0/n;)Z

    .line 302
    .line 303
    .line 304
    move-result v11

    .line 305
    if-eqz v11, :cond_10

    .line 306
    .line 307
    goto :goto_a

    .line 308
    :cond_10
    move v11, v5

    .line 309
    goto :goto_b

    .line 310
    :cond_11
    :goto_a
    const/4 v11, 0x1

    .line 311
    :goto_b
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 315
    .line 316
    .line 317
    const/4 v7, 0x2

    .line 318
    const/16 v13, 0x180

    .line 319
    .line 320
    invoke-static {v11, v6, v12, v13, v7}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 321
    .line 322
    .line 323
    move-result-object v7

    .line 324
    sget-object v11, LRb/n;->c:Lz0/E1;

    .line 325
    .line 326
    invoke-virtual {v12, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v11

    .line 330
    check-cast v11, Lbc/l;

    .line 331
    .line 332
    iget v11, v11, Lbc/l;->b:F

    .line 333
    .line 334
    const/16 v13, 0xe

    .line 335
    .line 336
    invoke-static {v11, v6, v6, v6, v13}, LS/O0;->b(FFFFI)LS/T0;

    .line 337
    .line 338
    .line 339
    move-result-object v6

    .line 340
    invoke-static {v7, v6, v12}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 341
    .line 342
    .line 343
    move-result-object v13

    .line 344
    const v6, 0x3195c177

    .line 345
    .line 346
    .line 347
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 348
    .line 349
    .line 350
    if-eqz v9, :cond_15

    .line 351
    .line 352
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 353
    .line 354
    .line 355
    move-result v6

    .line 356
    if-eqz v6, :cond_12

    .line 357
    .line 358
    goto :goto_c

    .line 359
    :cond_12
    const v6, 0x3195c9a8

    .line 360
    .line 361
    .line 362
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v6

    .line 369
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v7

    .line 373
    if-nez v6, :cond_13

    .line 374
    .line 375
    if-ne v7, v15, :cond_14

    .line 376
    .line 377
    :cond_13
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/fragment/m0;

    .line 378
    .line 379
    const/4 v6, 0x7

    .line 380
    invoke-direct {v7, v9, v6}, Lcom/apple/android/music/collection/mediaapi/fragment/m0;-><init>(Ljava/lang/Object;I)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v12, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    :cond_14
    move-object v6, v7

    .line 387
    check-cast v6, Loi/l;

    .line 388
    .line 389
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 390
    .line 391
    .line 392
    goto :goto_d

    .line 393
    :cond_15
    :goto_c
    const/4 v6, 0x0

    .line 394
    :goto_d
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 395
    .line 396
    .line 397
    const v7, 0x31960994

    .line 398
    .line 399
    .line 400
    invoke-virtual {v12, v7}, Lz0/q;->P(I)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v12, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v7

    .line 407
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v9

    .line 411
    if-nez v7, :cond_16

    .line 412
    .line 413
    if-ne v9, v15, :cond_17

    .line 414
    .line 415
    :cond_16
    new-instance v9, LAa/n;

    .line 416
    .line 417
    const/4 v7, 0x2

    .line 418
    invoke-direct {v9, v0, v7}, LAa/n;-><init>(Ljava/lang/Object;I)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v12, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    :cond_17
    check-cast v9, Loi/q;

    .line 425
    .line 426
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 427
    .line 428
    .line 429
    const v7, 0x3196398d

    .line 430
    .line 431
    .line 432
    invoke-virtual {v12, v7}, Lz0/q;->P(I)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v12, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v7

    .line 439
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v11

    .line 443
    if-nez v7, :cond_18

    .line 444
    .line 445
    if-ne v11, v15, :cond_19

    .line 446
    .line 447
    :cond_18
    new-instance v11, LAa/o;

    .line 448
    .line 449
    const/4 v7, 0x3

    .line 450
    invoke-direct {v11, v0, v7}, LAa/o;-><init>(Ljava/lang/Object;I)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v12, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 454
    .line 455
    .line 456
    :cond_19
    check-cast v11, Loi/p;

    .line 457
    .line 458
    invoke-virtual {v12, v5}, Lz0/q;->Y(Z)V

    .line 459
    .line 460
    .line 461
    move-object v7, v10

    .line 462
    move-object v10, v9

    .line 463
    const/4 v9, 0x0

    .line 464
    move-object v14, v12

    .line 465
    const/4 v12, 0x0

    .line 466
    move-object v15, v7

    .line 467
    move-object v7, v8

    .line 468
    const/4 v8, 0x0

    .line 469
    move-object/from16 v16, v15

    .line 470
    .line 471
    const/16 v15, 0x6000

    .line 472
    .line 473
    move-object/from16 v17, v16

    .line 474
    .line 475
    const/16 v16, 0x120

    .line 476
    .line 477
    move/from16 v18, v5

    .line 478
    .line 479
    move-object v5, v3

    .line 480
    move/from16 v3, v18

    .line 481
    .line 482
    move-object/from16 v18, v17

    .line 483
    .line 484
    invoke-static/range {v4 .. v16}, LSb/K3;->a(LO0/i;Ljava/util/List;Loi/l;Ljava/lang/String;ZZLoi/q;Loi/p;ZLS/T0;Lz0/n;II)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 488
    .line 489
    .line 490
    move-object/from16 v15, v18

    .line 491
    .line 492
    goto/16 :goto_12

    .line 493
    .line 494
    :cond_1a
    move v14, v5

    .line 495
    move-object v5, v3

    .line 496
    move v3, v14

    .line 497
    move-object/from16 v18, v10

    .line 498
    .line 499
    move-object v14, v12

    .line 500
    const v10, 0x1349274

    .line 501
    .line 502
    .line 503
    invoke-virtual {v14, v10}, Lz0/q;->P(I)V

    .line 504
    .line 505
    .line 506
    move-object/from16 v10, v18

    .line 507
    .line 508
    invoke-static {v4, v10, v6, v7}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 509
    .line 510
    .line 511
    move-result-object v4

    .line 512
    sget-object v7, LSb/v;->a:LSb/v;

    .line 513
    .line 514
    const v12, 0x31966b24

    .line 515
    .line 516
    .line 517
    invoke-virtual {v14, v12}, Lz0/q;->P(I)V

    .line 518
    .line 519
    .line 520
    if-nez v11, :cond_1c

    .line 521
    .line 522
    invoke-static {v14}, LRb/I;->a(Lz0/n;)Z

    .line 523
    .line 524
    .line 525
    move-result v11

    .line 526
    if-eqz v11, :cond_1b

    .line 527
    .line 528
    goto :goto_e

    .line 529
    :cond_1b
    move v11, v3

    .line 530
    goto :goto_f

    .line 531
    :cond_1c
    :goto_e
    const/4 v11, 0x1

    .line 532
    :goto_f
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 536
    .line 537
    .line 538
    const/4 v7, 0x2

    .line 539
    const/16 v12, 0x180

    .line 540
    .line 541
    invoke-static {v11, v6, v14, v12, v7}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 542
    .line 543
    .line 544
    move-result-object v11

    .line 545
    const v6, 0x3196764b

    .line 546
    .line 547
    .line 548
    invoke-virtual {v14, v6}, Lz0/q;->P(I)V

    .line 549
    .line 550
    .line 551
    if-eqz v9, :cond_20

    .line 552
    .line 553
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 554
    .line 555
    .line 556
    move-result v6

    .line 557
    if-eqz v6, :cond_1d

    .line 558
    .line 559
    goto :goto_10

    .line 560
    :cond_1d
    const v6, 0x31967e7c

    .line 561
    .line 562
    .line 563
    invoke-virtual {v14, v6}, Lz0/q;->P(I)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v14, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    move-result v6

    .line 570
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v7

    .line 574
    if-nez v6, :cond_1e

    .line 575
    .line 576
    if-ne v7, v15, :cond_1f

    .line 577
    .line 578
    :cond_1e
    new-instance v7, LU5/Q;

    .line 579
    .line 580
    const/4 v6, 0x1

    .line 581
    invoke-direct {v7, v9, v6}, LU5/Q;-><init>(Ljava/lang/String;I)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v14, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 585
    .line 586
    .line 587
    :cond_1f
    move-object v6, v7

    .line 588
    check-cast v6, Loi/l;

    .line 589
    .line 590
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 591
    .line 592
    .line 593
    goto :goto_11

    .line 594
    :cond_20
    :goto_10
    const/4 v6, 0x0

    .line 595
    :goto_11
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 596
    .line 597
    .line 598
    const v7, 0x3196cbd4

    .line 599
    .line 600
    .line 601
    invoke-virtual {v14, v7}, Lz0/q;->P(I)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 605
    .line 606
    .line 607
    move-result v7

    .line 608
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v9

    .line 612
    if-nez v7, :cond_21

    .line 613
    .line 614
    if-ne v9, v15, :cond_22

    .line 615
    .line 616
    :cond_21
    new-instance v9, Lj8/k;

    .line 617
    .line 618
    invoke-direct {v9, v0}, Lj8/k;-><init>(Lcom/apple/android/music/concerts/ConcertHubRoomFragment;)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {v14, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    :cond_22
    check-cast v9, Loi/q;

    .line 625
    .line 626
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 627
    .line 628
    .line 629
    const v7, 0x3196fbcd

    .line 630
    .line 631
    .line 632
    invoke-virtual {v14, v7}, Lz0/q;->P(I)V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 636
    .line 637
    .line 638
    move-result v7

    .line 639
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v12

    .line 643
    if-nez v7, :cond_23

    .line 644
    .line 645
    if-ne v12, v15, :cond_24

    .line 646
    .line 647
    :cond_23
    new-instance v12, Lb3/j;

    .line 648
    .line 649
    const/4 v7, 0x1

    .line 650
    invoke-direct {v12, v0, v7}, Lb3/j;-><init>(Ljava/lang/Object;I)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v14, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 654
    .line 655
    .line 656
    :cond_24
    check-cast v12, Loi/p;

    .line 657
    .line 658
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 659
    .line 660
    .line 661
    move-object v7, v8

    .line 662
    move-object v8, v6

    .line 663
    move-object v6, v5

    .line 664
    move-object v5, v13

    .line 665
    const/4 v13, 0x0

    .line 666
    move-object v15, v10

    .line 667
    move-object v10, v12

    .line 668
    move-object v12, v14

    .line 669
    const/4 v14, 0x0

    .line 670
    invoke-static/range {v4 .. v14}, LSb/E3;->a(LO0/i;LW8/c;Ljava/util/List;Ljava/lang/String;Loi/l;Loi/q;Loi/p;LS/T0;Lz0/n;II)V

    .line 671
    .line 672
    .line 673
    move-object v14, v12

    .line 674
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 675
    .line 676
    .line 677
    :goto_12
    sget-object v4, LRb/n;->b:Lz0/E1;

    .line 678
    .line 679
    invoke-virtual {v4, v15}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 680
    .line 681
    .line 682
    move-result-object v4

    .line 683
    sget-object v5, Lj8/b;->a:LH0/h;

    .line 684
    .line 685
    const/16 v6, 0x38

    .line 686
    .line 687
    invoke-static {v4, v5, v14, v6}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 688
    .line 689
    .line 690
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 691
    .line 692
    .line 693
    goto :goto_14

    .line 694
    :goto_13
    const v4, 0x1181bc2

    .line 695
    .line 696
    .line 697
    invoke-virtual {v14, v4}, Lz0/q;->P(I)V

    .line 698
    .line 699
    .line 700
    const/4 v5, 0x0

    .line 701
    const/4 v6, 0x0

    .line 702
    const/4 v4, 0x0

    .line 703
    const/4 v8, 0x0

    .line 704
    const/4 v9, 0x7

    .line 705
    move-object v7, v14

    .line 706
    invoke-static/range {v4 .. v9}, LSb/f1;->c(Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;II)V

    .line 707
    .line 708
    .line 709
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 710
    .line 711
    .line 712
    :goto_14
    invoke-virtual {v14, v3}, Lz0/q;->Y(Z)V

    .line 713
    .line 714
    .line 715
    :goto_15
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 716
    .line 717
    .line 718
    move-result-object v3

    .line 719
    if-eqz v3, :cond_25

    .line 720
    .line 721
    new-instance v4, Lj8/l;

    .line 722
    .line 723
    invoke-direct {v4, v0, v1, v2}, Lj8/l;-><init>(Lcom/apple/android/music/concerts/ConcertHubRoomFragment;Lcom/apple/android/music/concerts/x;I)V

    .line 724
    .line 725
    .line 726
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 727
    .line 728
    :cond_25
    return-void

    .line 729
    :cond_26
    move v3, v5

    .line 730
    move-object v14, v12

    .line 731
    const v0, 0x31952705

    .line 732
    .line 733
    .line 734
    invoke-static {v0, v14, v3}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    throw v0
.end method
