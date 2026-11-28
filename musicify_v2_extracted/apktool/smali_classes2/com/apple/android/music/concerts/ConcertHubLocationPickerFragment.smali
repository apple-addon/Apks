.class public final Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\r\u00b2\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000c\u001a\u00020\u000b8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "Lj8/C;",
        "selectedLocationState",
        "nearbyLocationState",
        "LSb/B3;",
        "recentLocationsState",
        "",
        "queryState",
        "Lcom/apple/android/music/concerts/z;",
        "searchResultUiState",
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
.field public static final synthetic b:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$e;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$e;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$f;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$f;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$e;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$g;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$g;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$h;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$h;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$i;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$i;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const v2, 0x1b290492

    .line 6
    .line 7
    .line 8
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getSelectedLocationStateFlow()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-static {v2, v1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getNearbyLocationStateFlow()LQj/x0;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-static {v3, v1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v4}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getRecentLocationsStateFlow()LQj/x0;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-static {v4, v1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v5}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getSearchQueryStateFlow()LQj/x0;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-static {v5, v1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v6}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getSearchResultUiStateFlow()LQj/x0;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-static {v6, v1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    check-cast v7, Lj8/C;

    .line 76
    .line 77
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    check-cast v8, Lj8/C;

    .line 82
    .line 83
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v9

    .line 87
    check-cast v9, LSb/B3;

    .line 88
    .line 89
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    check-cast v10, Ljava/lang/String;

    .line 94
    .line 95
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v11

    .line 99
    check-cast v11, Lcom/apple/android/music/concerts/z;

    .line 100
    .line 101
    const v12, 0x480d003f

    .line 102
    .line 103
    .line 104
    invoke-interface {v1, v12}, Lz0/n;->P(I)V

    .line 105
    .line 106
    .line 107
    invoke-interface {v1, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    invoke-interface {v1, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    or-int/2addr v7, v8

    .line 116
    invoke-interface {v1, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    or-int/2addr v7, v8

    .line 121
    invoke-interface {v1, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    or-int/2addr v7, v8

    .line 126
    invoke-interface {v1, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    or-int/2addr v7, v8

    .line 131
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 136
    .line 137
    if-nez v7, :cond_0

    .line 138
    .line 139
    if-ne v8, v9, :cond_1

    .line 140
    .line 141
    :cond_0
    new-instance v10, Lj8/c;

    .line 142
    .line 143
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    move-object v11, v2

    .line 148
    check-cast v11, Lj8/C;

    .line 149
    .line 150
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    move-object v12, v2

    .line 155
    check-cast v12, Lj8/C;

    .line 156
    .line 157
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    move-object v13, v2

    .line 162
    check-cast v13, LSb/B3;

    .line 163
    .line 164
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    move-object v14, v2

    .line 169
    check-cast v14, Ljava/lang/String;

    .line 170
    .line 171
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    move-object v15, v2

    .line 176
    check-cast v15, Lcom/apple/android/music/concerts/z;

    .line 177
    .line 178
    new-instance v16, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 179
    .line 180
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    const-string v7, "onQueryChanged(Ljava/lang/String;)V"

    .line 185
    .line 186
    const/4 v8, 0x0

    .line 187
    const/4 v3, 0x1

    .line 188
    const-class v5, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 189
    .line 190
    const-string v6, "onQueryChanged"

    .line 191
    .line 192
    move-object/from16 v2, v16

    .line 193
    .line 194
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 195
    .line 196
    .line 197
    new-instance v17, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;

    .line 198
    .line 199
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    const-string v7, "updateSelection(Lcom/apple/android/music/concerts/LocationOption;Lkotlin/jvm/functions/Function0;)V"

    .line 204
    .line 205
    const/4 v8, 0x0

    .line 206
    const/4 v3, 0x2

    .line 207
    const-class v5, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 208
    .line 209
    const-string v6, "updateSelection"

    .line 210
    .line 211
    move-object/from16 v2, v17

    .line 212
    .line 213
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 214
    .line 215
    .line 216
    new-instance v2, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 217
    .line 218
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    const-string v7, "fetchNearbyLocation()V"

    .line 223
    .line 224
    const/4 v8, 0x0

    .line 225
    const/4 v3, 0x0

    .line 226
    const-class v5, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 227
    .line 228
    const-string v6, "fetchNearbyLocation"

    .line 229
    .line 230
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 231
    .line 232
    .line 233
    new-instance v18, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 234
    .line 235
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 236
    .line 237
    .line 238
    move-result-object v20

    .line 239
    const-string v23, "clearRecentLocations()V"

    .line 240
    .line 241
    const/16 v24, 0x0

    .line 242
    .line 243
    const/16 v19, 0x0

    .line 244
    .line 245
    const-class v21, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 246
    .line 247
    const-string v22, "clearRecentLocations"

    .line 248
    .line 249
    invoke-direct/range {v18 .. v24}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 250
    .line 251
    .line 252
    move-object/from16 v19, v18

    .line 253
    .line 254
    move-object/from16 v18, v2

    .line 255
    .line 256
    invoke-direct/range {v10 .. v19}, Lj8/c;-><init>(Lj8/C;Lj8/C;LSb/B3;Ljava/lang/String;Lcom/apple/android/music/concerts/z;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;)V

    .line 257
    .line 258
    .line 259
    invoke-interface {v1, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    move-object v8, v10

    .line 263
    :cond_1
    check-cast v8, Lj8/c;

    .line 264
    .line 265
    invoke-interface {v1}, Lz0/n;->J()V

    .line 266
    .line 267
    .line 268
    const v2, 0x480d6d43

    .line 269
    .line 270
    .line 271
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 272
    .line 273
    .line 274
    invoke-interface {v1, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    if-nez v2, :cond_2

    .line 283
    .line 284
    if-ne v3, v9, :cond_3

    .line 285
    .line 286
    :cond_2
    new-instance v3, LO4/B;

    .line 287
    .line 288
    const/16 v2, 0xc

    .line 289
    .line 290
    invoke-direct {v3, v0, v2}, LO4/B;-><init>(Ljava/lang/Object;I)V

    .line 291
    .line 292
    .line 293
    invoke-interface {v1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    :cond_3
    check-cast v3, Loi/a;

    .line 297
    .line 298
    invoke-interface {v1}, Lz0/n;->J()V

    .line 299
    .line 300
    .line 301
    const/4 v0, 0x0

    .line 302
    const/4 v2, 0x0

    .line 303
    invoke-static {v8, v3, v2, v1, v0}, Lk8/k1;->c(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V

    .line 304
    .line 305
    .line 306
    invoke-interface {v1}, Lz0/n;->J()V

    .line 307
    .line 308
    .line 309
    return-void
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getSearchQueryStateFlow()LQj/x0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/CharSequence;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string p0, "LocationSearchResults"

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    :goto_0
    const-string p0, "LocationSearch"

    .line 28
    .line 29
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Concerts"

    .line 2
    .line 3
    return-object p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final s1()Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 8
    .line 9
    return-object p0
.end method
