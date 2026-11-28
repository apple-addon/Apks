.class public final LGa/b;
.super LGa/e;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/S0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LGa/b$a;
    }
.end annotation


# instance fields
.field public final W:Z

.field public final X:Lcom/apple/android/music/search/fragments/viewpager/v;


# direct methods
.method public constructor <init>(ZLcom/apple/android/music/search/fragments/viewpager/v;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, LGa/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LGa/b;->W:Z

    .line 5
    .line 6
    iput-object p2, p0, LGa/b;->X:Lcom/apple/android/music/search/fragments/viewpager/v;

    .line 7
    .line 8
    return-void
.end method

.method public static z0(LGa/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v1, v0

    .line 19
    :goto_0
    const/4 v2, 0x0

    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object v3, v2

    .line 34
    :goto_1
    invoke-static {v1, v3}, Lcom/apple/android/music/metrics/b;->O(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-string v1, "getContext(...)"

    .line 42
    .line 43
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    :cond_2
    const-string p1, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem"

    .line 53
    .line 54
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 58
    .line 59
    const/16 p1, 0x1c

    .line 60
    .line 61
    invoke-static {p0, v2, v0, p1}, Lcom/apple/android/music/download/controller/a;->d(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZI)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_3
    if-eqz p1, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    :cond_4
    invoke-virtual {p0, v2}, LGa/e;->w0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method


# virtual methods
.method public final A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p0, "item"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v7, p3

    .line 8
    .line 9
    const-string v3, "item"

    .line 10
    .line 11
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v3, "view"

    .line 15
    .line 16
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    iget-object v4, v0, LGa/b;->X:Lcom/apple/android/music/search/fragments/viewpager/v;

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    const/16 v6, 0xe

    .line 27
    .line 28
    const/4 v8, 0x1

    .line 29
    if-eq v3, v6, :cond_4

    .line 30
    .line 31
    const/16 v6, 0x10

    .line 32
    .line 33
    if-eq v3, v6, :cond_3

    .line 34
    .line 35
    const/16 v6, 0x16

    .line 36
    .line 37
    if-eq v3, v6, :cond_2

    .line 38
    .line 39
    const/16 v6, 0x1e

    .line 40
    .line 41
    if-eq v3, v6, :cond_0

    .line 42
    .line 43
    const/16 v6, 0x21

    .line 44
    .line 45
    if-eq v3, v6, :cond_0

    .line 46
    .line 47
    const/16 v6, 0x25

    .line 48
    .line 49
    if-eq v3, v6, :cond_0

    .line 50
    .line 51
    const/16 v6, 0x2a

    .line 52
    .line 53
    if-eq v3, v6, :cond_4

    .line 54
    .line 55
    const/16 v6, 0x2d

    .line 56
    .line 57
    if-eq v3, v6, :cond_0

    .line 58
    .line 59
    const/16 v6, 0x1a

    .line 60
    .line 61
    if-eq v3, v6, :cond_0

    .line 62
    .line 63
    const/16 v6, 0x1b

    .line 64
    .line 65
    if-eq v3, v6, :cond_0

    .line 66
    .line 67
    packed-switch v3, :pswitch_data_0

    .line 68
    .line 69
    .line 70
    packed-switch v3, :pswitch_data_1

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_0
    :pswitch_0
    if-eqz v4, :cond_1

    .line 78
    .line 79
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 80
    .line 81
    iget-object v6, v4, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 82
    .line 83
    if-eqz v6, :cond_1

    .line 84
    .line 85
    invoke-virtual {v6, v3}, Lcom/apple/android/music/search/SearchViewModel;->setShowSearchKeyboardAutomatically(Ljava/lang/Boolean;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    sget-object v3, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->navigate:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 89
    .line 90
    :goto_0
    move-object v9, v3

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    sget-object v3, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->hint:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_3
    invoke-static {v1, v5, v8, v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v0, v7, v2, v3}, LGa/e;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 100
    .line 101
    .line 102
    :goto_1
    move-object v9, v5

    .line 103
    goto :goto_2

    .line 104
    :cond_4
    :pswitch_1
    sget-object v3, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->play:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :goto_2
    iget-boolean v3, v0, LGa/b;->W:Z

    .line 108
    .line 109
    if-eqz v9, :cond_5

    .line 110
    .line 111
    sget-object v6, LGa/b$a;->a:[I

    .line 112
    .line 113
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 114
    .line 115
    .line 116
    move-result v10

    .line 117
    aget v6, v6, v10

    .line 118
    .line 119
    const-string v10, "locationPosition"

    .line 120
    .line 121
    const-string v11, "locationType"

    .line 122
    .line 123
    const-string v12, "id"

    .line 124
    .line 125
    const-string v13, "kind"

    .line 126
    .line 127
    const-string v14, "name"

    .line 128
    .line 129
    if-eq v6, v8, :cond_b

    .line 130
    .line 131
    const/4 v8, 0x2

    .line 132
    if-eq v6, v8, :cond_b

    .line 133
    .line 134
    const/4 v8, 0x3

    .line 135
    if-eq v6, v8, :cond_6

    .line 136
    .line 137
    :cond_5
    move v12, v3

    .line 138
    move v3, v7

    .line 139
    goto/16 :goto_c

    .line 140
    .line 141
    :cond_6
    instance-of v6, v1, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 142
    .line 143
    if-eqz v6, :cond_7

    .line 144
    .line 145
    move-object v8, v1

    .line 146
    check-cast v8, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 147
    .line 148
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getDisplayTerm()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    goto :goto_3

    .line 153
    :cond_7
    move-object v8, v5

    .line 154
    :goto_3
    sget-object v15, Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;->HintListItem:Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;

    .line 155
    .line 156
    new-instance v5, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    move/from16 v16, v3

    .line 162
    .line 163
    new-instance v3, Ljava/util/HashMap;

    .line 164
    .line 165
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 166
    .line 167
    .line 168
    move-object/from16 v17, v4

    .line 169
    .line 170
    const-string v4, "hint"

    .line 171
    .line 172
    invoke-virtual {v3, v12, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3, v11, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-virtual {v3, v10, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    if-eqz v6, :cond_8

    .line 186
    .line 187
    move-object v4, v1

    .line 188
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 189
    .line 190
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getDisplayTerm()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v6

    .line 194
    invoke-virtual {v3, v14, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    const-string v6, "modelSource"

    .line 198
    .line 199
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getSource()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    invoke-virtual {v3, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    :cond_8
    const-string v4, "search"

    .line 207
    .line 208
    invoke-virtual {v3, v13, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    const/4 v12, 0x0

    .line 215
    const/4 v14, 0x0

    .line 216
    move-object v10, v15

    .line 217
    const-string v15, "hint"

    .line 218
    .line 219
    move-object v13, v5

    .line 220
    move-object v11, v8

    .line 221
    move-object/from16 v8, v17

    .line 222
    .line 223
    invoke-static/range {v8 .. v15}, Lcom/apple/android/music/metrics/b;->I(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    move-object v4, v8

    .line 227
    new-instance v8, Ljava/util/HashMap;

    .line 228
    .line 229
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 230
    .line 231
    .line 232
    instance-of v3, v4, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 233
    .line 234
    if-eqz v3, :cond_a

    .line 235
    .line 236
    check-cast v4, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 237
    .line 238
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    if-eqz v3, :cond_9

    .line 243
    .line 244
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    goto :goto_4

    .line 249
    :cond_9
    const/4 v3, 0x0

    .line 250
    :goto_4
    instance-of v4, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 251
    .line 252
    if-eqz v4, :cond_a

    .line 253
    .line 254
    check-cast v3, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 255
    .line 256
    iget-object v3, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 257
    .line 258
    if-eqz v3, :cond_a

    .line 259
    .line 260
    invoke-virtual {v3}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    if-eqz v3, :cond_a

    .line 265
    .line 266
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    goto :goto_5

    .line 271
    :cond_a
    const/4 v3, 0x0

    .line 272
    :goto_5
    const-string v4, "searchPrefix"

    .line 273
    .line 274
    invoke-virtual {v8, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    sget-object v6, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->hint:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 282
    .line 283
    const/4 v9, 0x0

    .line 284
    move-object v5, v11

    .line 285
    move-object v4, v11

    .line 286
    const/4 v15, 0x0

    .line 287
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/b;->J(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;ILjava/util/HashMap;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    move v3, v7

    .line 291
    move/from16 v12, v16

    .line 292
    .line 293
    goto/16 :goto_c

    .line 294
    .line 295
    :cond_b
    move/from16 v16, v3

    .line 296
    .line 297
    move-object v15, v5

    .line 298
    move v3, v7

    .line 299
    move-object v5, v9

    .line 300
    sget-object v6, Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;->ContentListItem:Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;

    .line 301
    .line 302
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v7

    .line 306
    new-instance v9, Ljava/util/ArrayList;

    .line 307
    .line 308
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 309
    .line 310
    .line 311
    new-instance v8, Ljava/util/HashMap;

    .line 312
    .line 313
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v15

    .line 320
    invoke-virtual {v8, v12, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v8, v11, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 327
    .line 328
    .line 329
    move-result-object v11

    .line 330
    invoke-virtual {v8, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    const-string v10, "libraryItem"

    .line 334
    .line 335
    if-eqz v16, :cond_c

    .line 336
    .line 337
    invoke-virtual {v8, v14, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v8, v13, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    const-string v11, "description"

    .line 344
    .line 345
    invoke-virtual {v8, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    goto :goto_6

    .line 349
    :cond_c
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v11

    .line 353
    invoke-virtual {v8, v14, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    sget-object v11, LN8/c;->Companion:LN8/c$c;

    .line 357
    .line 358
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 359
    .line 360
    .line 361
    move-result v12

    .line 362
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 363
    .line 364
    .line 365
    invoke-static {v12}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v11

    .line 369
    invoke-virtual {v8, v13, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    :goto_6
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    new-instance v8, Ljava/util/HashMap;

    .line 376
    .line 377
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 378
    .line 379
    .line 380
    const-string v11, "playType"

    .line 381
    .line 382
    const-string v12, "artistName"

    .line 383
    .line 384
    const-string v15, "lyricSnippet"

    .line 385
    .line 386
    if-eqz v16, :cond_d

    .line 387
    .line 388
    invoke-virtual {v8, v13, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v8, v12, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v8, v15, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    sget-object v12, LN8/c;->Companion:LN8/c$c;

    .line 398
    .line 399
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 400
    .line 401
    .line 402
    invoke-static {v1}, LN8/c$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 403
    .line 404
    .line 405
    move-result v12

    .line 406
    if-eqz v12, :cond_17

    .line 407
    .line 408
    invoke-virtual {v8, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    goto/16 :goto_b

    .line 412
    .line 413
    :cond_d
    sget-object v10, LN8/c;->Companion:LN8/c$c;

    .line 414
    .line 415
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 416
    .line 417
    .line 418
    move-result v17

    .line 419
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 420
    .line 421
    .line 422
    invoke-static/range {v17 .. v17}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v10

    .line 426
    if-nez v10, :cond_e

    .line 427
    .line 428
    const-string v10, "unknown"

    .line 429
    .line 430
    :cond_e
    invoke-virtual {v8, v13, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    invoke-static {v1}, LN8/c$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 434
    .line 435
    .line 436
    move-result v10

    .line 437
    if-eqz v10, :cond_f

    .line 438
    .line 439
    const-string v10, "trackSelection"

    .line 440
    .line 441
    invoke-virtual {v8, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    :cond_f
    invoke-static {v1}, LN8/c$c;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v10

    .line 448
    const-string v11, ""

    .line 449
    .line 450
    if-nez v10, :cond_10

    .line 451
    .line 452
    move-object v10, v11

    .line 453
    :cond_10
    invoke-virtual {v8, v12, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 457
    .line 458
    .line 459
    move-result-object v10

    .line 460
    if-eqz v10, :cond_11

    .line 461
    .line 462
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getSnippets()Ljava/util/List;

    .line 463
    .line 464
    .line 465
    move-result-object v10

    .line 466
    goto :goto_7

    .line 467
    :cond_11
    const/4 v10, 0x0

    .line 468
    :goto_7
    move-object v12, v10

    .line 469
    check-cast v12, Ljava/util/Collection;

    .line 470
    .line 471
    if-eqz v12, :cond_15

    .line 472
    .line 473
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 474
    .line 475
    .line 476
    move-result v12

    .line 477
    if-eqz v12, :cond_12

    .line 478
    .line 479
    goto :goto_8

    .line 480
    :cond_12
    const/4 v12, 0x0

    .line 481
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v13

    .line 485
    check-cast v13, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 486
    .line 487
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v13

    .line 491
    if-eqz v13, :cond_15

    .line 492
    .line 493
    invoke-static {v13}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 494
    .line 495
    .line 496
    move-result v13

    .line 497
    if-eqz v13, :cond_13

    .line 498
    .line 499
    goto :goto_8

    .line 500
    :cond_13
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v10

    .line 504
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/Snippet;

    .line 505
    .line 506
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Snippet;->getText()Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v10

    .line 510
    if-nez v10, :cond_14

    .line 511
    .line 512
    move-object v10, v11

    .line 513
    :cond_14
    invoke-virtual {v8, v15, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    goto :goto_9

    .line 517
    :cond_15
    :goto_8
    invoke-virtual {v8, v15, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    :goto_9
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v10

    .line 524
    if-nez v10, :cond_16

    .line 525
    .line 526
    goto :goto_a

    .line 527
    :cond_16
    move-object v11, v10

    .line 528
    :goto_a
    invoke-virtual {v8, v14, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    :cond_17
    :goto_b
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v11

    .line 535
    move-object v10, v8

    .line 536
    const/4 v8, 0x0

    .line 537
    move/from16 v12, v16

    .line 538
    .line 539
    invoke-static/range {v4 .. v11}, Lcom/apple/android/music/metrics/b;->I(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/lang/String;)V

    .line 540
    .line 541
    .line 542
    :goto_c
    new-instance v4, LGa/f$a;

    .line 543
    .line 544
    invoke-direct {v4}, LGa/f$a;-><init>()V

    .line 545
    .line 546
    .line 547
    iput-boolean v12, v4, LGa/f$a;->a:Z

    .line 548
    .line 549
    new-instance v4, LGa/f;

    .line 550
    .line 551
    invoke-direct {v4, v12}, LGa/f;-><init>(Z)V

    .line 552
    .line 553
    .line 554
    const/4 v15, 0x0

    .line 555
    invoke-virtual {v1, v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 556
    .line 557
    .line 558
    move-result-object v1

    .line 559
    invoke-virtual {v0, v1, v2, v3, v4}, LGa/e;->y0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILGa/f;)V

    .line 560
    .line 561
    .line 562
    return-void

    .line 563
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    :pswitch_data_1
    .packed-switch 0x8
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final p0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    const-string p4, "item"

    .line 2
    .line 3
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "view"

    .line 7
    .line 8
    invoke-static {p2, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    invoke-virtual {p1, p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p3, p2, p1}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public final u(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V
    .locals 0

    .line 1
    return-void
.end method
