.class public final Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/events/ConnectedToNetworkEvent;",
        "event",
        "",
        "onEventMainThread",
        "(Lcom/apple/android/music/events/ConnectedToNetworkEvent;)V",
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
.field public static final synthetic x:I


# instance fields
.field public a:Lq8/w4;

.field public b:Lcom/apple/android/music/common/views/CustomSearchView;

.field public c:Z

.field public d:Ljava/lang/CharSequence;

.field public e:Z

.field public f:I

.field public g:LHh/i;

.field public h:Z

.field public j:Lcom/apple/android/music/search/SearchViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/search/SearchViewModel<",
            "*>;"
        }
    .end annotation
.end field

.field public k:Ljava/lang/String;

.field public l:Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment$a;-><init>(Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->l:Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment$a;

    .line 10
    .line 11
    return-void
.end method

.method public static r1(Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;Lcom/apple/android/music/search/f$a;)LKh/i;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "searchViewQueryTextEvent"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, Lcom/apple/android/music/search/f$a;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v2}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    iget-object v3, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->j:Lcom/apple/android/music/search/SearchViewModel;

    .line 24
    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v3, v6}, Lcom/apple/android/music/search/SearchViewModel;->setCurrentQueryTerm(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v4, 0x0

    .line 35
    const-string v11, "intent_key_fragments_to_pop"

    .line 36
    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_2

    .line 44
    .line 45
    new-instance v1, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 46
    .line 47
    invoke-direct {v1}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v2, Landroid/os/Bundle;

    .line 51
    .line 52
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v3, "intent_key_library_add_music"

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    invoke-virtual {v2, v3, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 62
    .line 63
    .line 64
    const-string v3, "intent_key_playlist_track_count"

    .line 65
    .line 66
    iget v5, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->f:I

    .line 67
    .line 68
    invoke-virtual {v2, v3, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    iget v3, v0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 72
    .line 73
    invoke-virtual {v2, v11, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v0, v2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Landroidx/fragment/app/G;->Q()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    new-instance v2, Landroidx/fragment/app/a;

    .line 101
    .line 102
    invoke-direct {v2, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 103
    .line 104
    .line 105
    const v0, 0x7f0a03fe

    .line 106
    .line 107
    .line 108
    const-string v3, "SEARCH_VIEW_PAGER_FRAGMENT_TAG"

    .line 109
    .line 110
    invoke-virtual {v2, v0, v1, v3}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2, v4}, Landroidx/fragment/app/a;->h(Z)I

    .line 114
    .line 115
    .line 116
    :goto_0
    sget-object v0, LKh/i;->a:LKh/i;

    .line 117
    .line 118
    return-object v0

    .line 119
    :cond_2
    const/4 v12, 0x0

    .line 120
    const/4 v13, 0x1

    .line 121
    iget-boolean v1, v1, Lcom/apple/android/music/search/f$a;->b:Z

    .line 122
    .line 123
    if-nez v1, :cond_4

    .line 124
    .line 125
    iget-object v5, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->j:Lcom/apple/android/music/search/SearchViewModel;

    .line 126
    .line 127
    if-eqz v5, :cond_3

    .line 128
    .line 129
    invoke-virtual {v5}, Lcom/apple/android/music/search/SearchViewModel;->getQueryTerm()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    goto :goto_1

    .line 134
    :cond_3
    move-object v5, v12

    .line 135
    :goto_1
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eqz v2, :cond_4

    .line 140
    .line 141
    move v4, v13

    .line 142
    :cond_4
    if-nez v4, :cond_9

    .line 143
    .line 144
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_9

    .line 149
    .line 150
    iget-object v1, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->k:Ljava/lang/String;

    .line 151
    .line 152
    if-eqz v1, :cond_8

    .line 153
    .line 154
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-eqz v1, :cond_5

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_5
    iget-object v1, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->k:Ljava/lang/String;

    .line 162
    .line 163
    if-eqz v1, :cond_6

    .line 164
    .line 165
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    goto :goto_2

    .line 174
    :cond_6
    move-object v1, v12

    .line 175
    :goto_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-le v1, v13, :cond_8

    .line 183
    .line 184
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    const-string v2, "clearText"

    .line 189
    .line 190
    if-eqz v1, :cond_7

    .line 191
    .line 192
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-nez v1, :cond_7

    .line 197
    .line 198
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    if-eqz v1, :cond_8

    .line 203
    .line 204
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 209
    .line 210
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 211
    .line 212
    invoke-static {v1, v3, v4, v2, v12}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 213
    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_7
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    if-eqz v1, :cond_8

    .line 221
    .line 222
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 227
    .line 228
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 229
    .line 230
    invoke-static {v1, v3, v4, v2, v12}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 231
    .line 232
    .line 233
    :cond_8
    :goto_3
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->w1()V

    .line 234
    .line 235
    .line 236
    sget-object v0, LKh/i;->a:LKh/i;

    .line 237
    .line 238
    return-object v0

    .line 239
    :cond_9
    iput-object v6, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->k:Ljava/lang/String;

    .line 240
    .line 241
    if-nez v1, :cond_13

    .line 242
    .line 243
    iget-boolean v1, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->e:Z

    .line 244
    .line 245
    if-nez v1, :cond_13

    .line 246
    .line 247
    if-eqz v4, :cond_a

    .line 248
    .line 249
    goto/16 :goto_4

    .line 250
    .line 251
    :cond_a
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    if-nez v3, :cond_b

    .line 255
    .line 256
    sget-object v0, LKh/i;->a:LKh/i;

    .line 257
    .line 258
    return-object v0

    .line 259
    :cond_b
    invoke-virtual {v3}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 260
    .line 261
    .line 262
    invoke-virtual {v3}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    if-nez v1, :cond_e

    .line 267
    .line 268
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    if-eqz v1, :cond_c

    .line 280
    .line 281
    iput-boolean v13, v1, Lcom/apple/android/music/search/fragments/viewpager/b;->g0:Z

    .line 282
    .line 283
    :cond_c
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    if-eqz v1, :cond_d

    .line 288
    .line 289
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    if-eqz v2, :cond_d

    .line 294
    .line 295
    new-instance v3, LJ4/Q1;

    .line 296
    .line 297
    const/4 v4, 0x1

    .line 298
    invoke-direct {v3, v1, v6, v4}, LJ4/Q1;-><init>(Ljava/lang/Object;Ljava/io/Serializable;I)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v2, v3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 302
    .line 303
    .line 304
    :cond_d
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    if-eqz v0, :cond_1e

    .line 309
    .line 310
    invoke-virtual {v0, v6}, Lcom/apple/android/music/search/fragments/viewpager/b;->K1(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_7

    .line 314
    .line 315
    :cond_e
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    if-eqz v1, :cond_f

    .line 327
    .line 328
    iput-boolean v13, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->h0:Z

    .line 329
    .line 330
    :cond_f
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    if-eqz v4, :cond_10

    .line 335
    .line 336
    sget-object v7, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->input:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 337
    .line 338
    const-string v5, "Search"

    .line 339
    .line 340
    const/4 v8, 0x0

    .line 341
    const/4 v9, 0x0

    .line 342
    const-string v10, "keyboard"

    .line 343
    .line 344
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->J(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;ILjava/util/HashMap;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    :cond_10
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    if-eqz v1, :cond_11

    .line 352
    .line 353
    invoke-virtual {v1, v6}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->K1(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    :cond_11
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 357
    .line 358
    .line 359
    move-result v1

    .line 360
    if-eqz v1, :cond_12

    .line 361
    .line 362
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    if-eqz v1, :cond_12

    .line 367
    .line 368
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    if-eqz v0, :cond_12

    .line 373
    .line 374
    iget-object v0, v0, LDa/a;->U:LGa/e;

    .line 375
    .line 376
    if-eqz v0, :cond_12

    .line 377
    .line 378
    iget-object v0, v0, LGa/e;->U:Ljava/util/BitSet;

    .line 379
    .line 380
    invoke-virtual {v0}, Ljava/util/BitSet;->clear()V

    .line 381
    .line 382
    .line 383
    :cond_12
    sget-object v0, LKh/i;->a:LKh/i;

    .line 384
    .line 385
    return-object v0

    .line 386
    :cond_13
    :goto_4
    iget-object v1, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->j:Lcom/apple/android/music/search/SearchViewModel;

    .line 387
    .line 388
    if-eqz v1, :cond_14

    .line 389
    .line 390
    invoke-virtual {v1, v6}, Lcom/apple/android/music/search/SearchViewModel;->setNewSearchTerm(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    :cond_14
    if-eqz v3, :cond_15

    .line 394
    .line 395
    invoke-virtual {v3}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    if-ne v1, v13, :cond_15

    .line 400
    .line 401
    invoke-static {}, LF9/o;->t()Z

    .line 402
    .line 403
    .line 404
    move-result v1

    .line 405
    if-nez v1, :cond_15

    .line 406
    .line 407
    sget-object v0, LKh/i;->a:LKh/i;

    .line 408
    .line 409
    return-object v0

    .line 410
    :cond_15
    if-eqz v3, :cond_17

    .line 411
    .line 412
    invoke-virtual {v3}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    if-nez v1, :cond_17

    .line 417
    .line 418
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 419
    .line 420
    .line 421
    move-result v1

    .line 422
    if-eqz v1, :cond_16

    .line 423
    .line 424
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    if-nez v1, :cond_17

    .line 429
    .line 430
    :cond_16
    sget-object v0, LKh/i;->a:LKh/i;

    .line 431
    .line 432
    return-object v0

    .line 433
    :cond_17
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    if-eqz v1, :cond_18

    .line 438
    .line 439
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    if-nez v1, :cond_18

    .line 444
    .line 445
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    if-eqz v1, :cond_19

    .line 450
    .line 451
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 452
    .line 453
    .line 454
    move-result-object v14

    .line 455
    sget-object v15, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 456
    .line 457
    sget-object v16, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SUBMIT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 458
    .line 459
    const/16 v21, 0x0

    .line 460
    .line 461
    const-string v22, "keyboard"

    .line 462
    .line 463
    const-string v17, "search"

    .line 464
    .line 465
    const/16 v18, 0x0

    .line 466
    .line 467
    const/16 v19, 0x0

    .line 468
    .line 469
    const/16 v20, 0x0

    .line 470
    .line 471
    invoke-static/range {v14 .. v22}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    goto :goto_5

    .line 475
    :cond_18
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 476
    .line 477
    .line 478
    move-result-object v1

    .line 479
    if-eqz v1, :cond_19

    .line 480
    .line 481
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 482
    .line 483
    .line 484
    move-result-object v14

    .line 485
    sget-object v15, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 486
    .line 487
    sget-object v16, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SUBMIT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 488
    .line 489
    const/16 v21, 0x0

    .line 490
    .line 491
    const-string v22, "keyboard"

    .line 492
    .line 493
    const-string v17, "search"

    .line 494
    .line 495
    const/16 v18, 0x0

    .line 496
    .line 497
    const/16 v19, 0x0

    .line 498
    .line 499
    const/16 v20, 0x0

    .line 500
    .line 501
    invoke-static/range {v14 .. v22}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    :cond_19
    :goto_5
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    if-eqz v1, :cond_1a

    .line 509
    .line 510
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 511
    .line 512
    .line 513
    move-result v1

    .line 514
    if-nez v1, :cond_1a

    .line 515
    .line 516
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 517
    .line 518
    .line 519
    move-result-object v1

    .line 520
    if-eqz v1, :cond_1b

    .line 521
    .line 522
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 523
    .line 524
    .line 525
    move-result-object v4

    .line 526
    sget-object v7, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->submit:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 527
    .line 528
    const/4 v9, 0x0

    .line 529
    const-string v10, "keyboard"

    .line 530
    .line 531
    const-string v5, "Search"

    .line 532
    .line 533
    const/4 v8, 0x0

    .line 534
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->J(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;ILjava/util/HashMap;Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    goto :goto_6

    .line 538
    :cond_1a
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 539
    .line 540
    .line 541
    move-result-object v4

    .line 542
    if-eqz v4, :cond_1b

    .line 543
    .line 544
    sget-object v7, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->submit:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 545
    .line 546
    const/4 v9, 0x0

    .line 547
    const-string v10, "keyboard"

    .line 548
    .line 549
    const-string v5, "Search"

    .line 550
    .line 551
    const/4 v8, 0x0

    .line 552
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->J(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;ILjava/util/HashMap;Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    :cond_1b
    :goto_6
    new-instance v1, Landroid/os/Bundle;

    .line 556
    .line 557
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 558
    .line 559
    .line 560
    if-eqz v3, :cond_1c

    .line 561
    .line 562
    invoke-virtual {v3}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 563
    .line 564
    .line 565
    move-result v2

    .line 566
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 567
    .line 568
    .line 569
    move-result-object v12

    .line 570
    :cond_1c
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 574
    .line 575
    .line 576
    move-result v2

    .line 577
    const-string v3, "source_selected_tab_search"

    .line 578
    .line 579
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 580
    .line 581
    .line 582
    iget v2, v0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 583
    .line 584
    add-int/2addr v2, v13

    .line 585
    invoke-virtual {v1, v11, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 586
    .line 587
    .line 588
    invoke-static {v0, v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 589
    .line 590
    .line 591
    iget-object v2, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 592
    .line 593
    if-eqz v2, :cond_1d

    .line 594
    .line 595
    invoke-virtual {v2}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 596
    .line 597
    .line 598
    :cond_1d
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 599
    .line 600
    .line 601
    move-result-object v14

    .line 602
    const v15, 0x7f0a0947

    .line 603
    .line 604
    .line 605
    const/16 v19, 0xc

    .line 606
    .line 607
    const/16 v17, 0x0

    .line 608
    .line 609
    const/16 v18, 0x0

    .line 610
    .line 611
    move-object/from16 v16, v1

    .line 612
    .line 613
    invoke-static/range {v14 .. v19}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 614
    .line 615
    .line 616
    :cond_1e
    :goto_7
    sget-object v0, LKh/i;->a:LKh/i;

    .line 617
    .line 618
    return-object v0
.end method


# virtual methods
.method public final dismissKeyboard()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final isMetricEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final logPageEvent(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setPageReadyForMetric(Z)V

    .line 3
    .line 4
    .line 5
    return p1
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_3

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 41
    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-eqz p0, :cond_3

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 55
    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const-string v2, "orientation_change"

    .line 9
    .line 10
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iput-boolean v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->c:Z

    .line 15
    .line 16
    const-string v2, "previous_search_query"

    .line 17
    .line 18
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->d:Ljava/lang/CharSequence;

    .line 23
    .line 24
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    new-instance v1, Lic/b;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 33
    .line 34
    invoke-direct {v1, v2}, Lic/b;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v3, Lu3/d;

    .line 46
    .line 47
    invoke-direct {v3, v2, v1, p1}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 48
    .line 49
    .line 50
    const-class p1, Lcom/apple/android/music/search/SearchViewModel;

    .line 51
    .line 52
    invoke-static {p1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p1}, Lvi/d;->h()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 63
    .line 64
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v3, v1, p1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    move-object v1, p1

    .line 73
    check-cast v1, Lcom/apple/android/music/search/SearchViewModel;

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 77
    .line 78
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 79
    .line 80
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p0

    .line 84
    :cond_2
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->j:Lcom/apple/android/music/search/SearchViewModel;

    .line 85
    .line 86
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_3

    .line 97
    .line 98
    const-string v1, "intent_key_playlist_track_count"

    .line 99
    .line 100
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    iput v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->f:I

    .line 105
    .line 106
    const-string v1, "intent_key_fragments_to_pop"

    .line 107
    .line 108
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    iput p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 113
    .line 114
    :cond_3
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 7

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    const-string p3, "search"

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v0, 0x7f0d0241

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lq8/w4;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->a:Lq8/w4;

    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object p1, p2

    .line 35
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    if-eqz p3, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    const-string v0, "intent_key_playlist_track_count"

    .line 48
    .line 49
    invoke-virtual {p3, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->f:I

    .line 54
    .line 55
    const-string v0, "intent_key_fragments_to_pop"

    .line 56
    .line 57
    invoke-virtual {p3, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    iput p3, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 62
    .line 63
    :cond_1
    iget-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->a:Lq8/w4;

    .line 64
    .line 65
    const/4 v0, 0x1

    .line 66
    if-eqz p3, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {p3, v2}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {p3, v2}, Lq8/w4;->q0(Landroidx/lifecycle/H;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-virtual {p3, v2}, Lq8/w4;->p0(Z)V

    .line 91
    .line 92
    .line 93
    iget-object v2, p3, Lq8/w4;->Y:Lq8/lc;

    .line 94
    .line 95
    iget-object v3, v2, Lq8/lc;->X:Landroid/widget/ImageButton;

    .line 96
    .line 97
    const-string v4, "btnBack"

    .line 98
    .line 99
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 103
    .line 104
    .line 105
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/k;

    .line 106
    .line 107
    const/4 v5, 0x0

    .line 108
    invoke-direct {v4, p0, v5}, Lcom/apple/android/music/search/fragments/viewpager/k;-><init>(Landroidx/fragment/app/o;I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    if-eqz v4, :cond_2

    .line 119
    .line 120
    invoke-static {v4}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-ne v4, v0, :cond_2

    .line 125
    .line 126
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    const v5, 0x7f070527

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-virtual {p3, v4}, Lq8/w4;->o0(Ljava/lang/Float;)V

    .line 142
    .line 143
    .line 144
    iget-object p3, v2, Lq8/lc;->a0:Landroid/widget/RelativeLayout;

    .line 145
    .line 146
    const-string v4, "landingFragmentSearchView"

    .line 147
    .line 148
    invoke-static {p3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p3}, Landroid/view/View;->getPaddingLeft()I

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    invoke-virtual {p3}, Landroid/view/View;->getPaddingRight()I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    invoke-virtual {p3}, Landroid/view/View;->getPaddingBottom()I

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    invoke-virtual {p3, v4, v1, v5, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 164
    .line 165
    .line 166
    const/16 p3, 0x8

    .line 167
    .line 168
    invoke-virtual {v3, p3}, Landroid/view/View;->setVisibility(I)V

    .line 169
    .line 170
    .line 171
    iget-object v2, v2, Lq8/lc;->Y:Landroid/widget/ImageButton;

    .line 172
    .line 173
    const-string v3, "btnCheck"

    .line 174
    .line 175
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 179
    .line 180
    .line 181
    new-instance p3, Lcom/apple/android/music/search/fragments/viewpager/l;

    .line 182
    .line 183
    const/4 v3, 0x0

    .line 184
    invoke-direct {p3, p0, v3}, Lcom/apple/android/music/search/fragments/viewpager/l;-><init>(Landroidx/fragment/app/o;I)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 188
    .line 189
    .line 190
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 191
    .line 192
    .line 193
    move-result-object p3

    .line 194
    if-eqz p3, :cond_3

    .line 195
    .line 196
    const-string v2, "search_add_playlist_song"

    .line 197
    .line 198
    invoke-virtual {p3, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 199
    .line 200
    .line 201
    :cond_3
    const-string v2, "SEARCH_TERM"

    .line 202
    .line 203
    if-eqz p3, :cond_4

    .line 204
    .line 205
    invoke-virtual {p3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    goto :goto_1

    .line 210
    :cond_4
    move-object v3, p2

    .line 211
    :goto_1
    if-eqz v3, :cond_5

    .line 212
    .line 213
    invoke-virtual {p3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p3

    .line 217
    goto :goto_2

    .line 218
    :cond_5
    move-object p3, p2

    .line 219
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->a:Lq8/w4;

    .line 220
    .line 221
    if-eqz v2, :cond_6

    .line 222
    .line 223
    iget-object v2, v2, Lq8/w4;->Y:Lq8/lc;

    .line 224
    .line 225
    if-eqz v2, :cond_6

    .line 226
    .line 227
    iget-object v2, v2, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 228
    .line 229
    goto :goto_3

    .line 230
    :cond_6
    move-object v2, p2

    .line 231
    :goto_3
    iput-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 232
    .line 233
    if-eqz v2, :cond_7

    .line 234
    .line 235
    new-instance v3, LD9/o;

    .line 236
    .line 237
    const/4 v4, 0x4

    .line 238
    invoke-direct {v3, p0, v4}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2, v3}, Landroidx/appcompat/widget/SearchView;->setOnCloseListener(Landroidx/appcompat/widget/SearchView$l;)V

    .line 242
    .line 243
    .line 244
    :cond_7
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 245
    .line 246
    if-eqz v2, :cond_8

    .line 247
    .line 248
    const p2, 0x7f0a098a

    .line 249
    .line 250
    .line 251
    invoke-virtual {v2, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    check-cast p2, Landroid/widget/EditText;

    .line 256
    .line 257
    :cond_8
    if-eqz p2, :cond_9

    .line 258
    .line 259
    const/4 v2, 0x2

    .line 260
    invoke-virtual {p2, v2}, Landroid/view/View;->setTextDirection(I)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {p2, v2}, Landroid/view/View;->setTextAlignment(I)V

    .line 264
    .line 265
    .line 266
    :cond_9
    if-eqz p3, :cond_b

    .line 267
    .line 268
    invoke-static {p3}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p2

    .line 276
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 277
    .line 278
    .line 279
    move-result p2

    .line 280
    if-nez p2, :cond_a

    .line 281
    .line 282
    goto :goto_4

    .line 283
    :cond_a
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 284
    .line 285
    if-eqz p2, :cond_c

    .line 286
    .line 287
    invoke-virtual {p2, p3, v1}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 288
    .line 289
    .line 290
    goto :goto_5

    .line 291
    :cond_b
    :goto_4
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 292
    .line 293
    if-eqz p2, :cond_c

    .line 294
    .line 295
    invoke-virtual {p2}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 296
    .line 297
    .line 298
    :cond_c
    :goto_5
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 299
    .line 300
    if-eqz p2, :cond_d

    .line 301
    .line 302
    new-instance v2, Lcom/apple/android/music/search/fragments/viewpager/m;

    .line 303
    .line 304
    const/4 v3, 0x0

    .line 305
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/search/fragments/viewpager/m;-><init>(Ljava/lang/Object;I)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p2, v2}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 309
    .line 310
    .line 311
    :cond_d
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 312
    .line 313
    .line 314
    move-result-object p2

    .line 315
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 316
    .line 317
    if-eqz v2, :cond_f

    .line 318
    .line 319
    if-eqz p2, :cond_e

    .line 320
    .line 321
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/BagConfig;->isSearchLyricsEnabled()Z

    .line 322
    .line 323
    .line 324
    move-result p2

    .line 325
    if-eqz p2, :cond_e

    .line 326
    .line 327
    const p2, 0x7f1408e0

    .line 328
    .line 329
    .line 330
    goto :goto_6

    .line 331
    :cond_e
    const p2, 0x7f1408cf

    .line 332
    .line 333
    .line 334
    :goto_6
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object p2

    .line 338
    invoke-virtual {v2, p2}, Landroidx/appcompat/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 339
    .line 340
    .line 341
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->x1()V

    .line 342
    .line 343
    .line 344
    if-eqz p3, :cond_10

    .line 345
    .line 346
    iput-boolean v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->e:Z

    .line 347
    .line 348
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 349
    .line 350
    if-eqz p2, :cond_10

    .line 351
    .line 352
    invoke-virtual {p2, p3, v0}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 353
    .line 354
    .line 355
    :cond_10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setPageReadyForMetric(Z)V

    .line 356
    .line 357
    .line 358
    iget-boolean p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->c:Z

    .line 359
    .line 360
    if-nez p2, :cond_11

    .line 361
    .line 362
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->u1()Landroidx/fragment/app/o;

    .line 363
    .line 364
    .line 365
    move-result-object p2

    .line 366
    if-nez p2, :cond_1a

    .line 367
    .line 368
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->w1()V

    .line 369
    .line 370
    .line 371
    return-object p1

    .line 372
    :cond_11
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->d:Ljava/lang/CharSequence;

    .line 373
    .line 374
    if-eqz p2, :cond_1a

    .line 375
    .line 376
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object p2

    .line 380
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 381
    .line 382
    .line 383
    move-result p3

    .line 384
    sub-int/2addr p3, v0

    .line 385
    move v2, v1

    .line 386
    move v3, v2

    .line 387
    :goto_7
    if-gt v2, p3, :cond_17

    .line 388
    .line 389
    if-nez v3, :cond_12

    .line 390
    .line 391
    move v4, v2

    .line 392
    goto :goto_8

    .line 393
    :cond_12
    move v4, p3

    .line 394
    :goto_8
    invoke-virtual {p2, v4}, Ljava/lang/String;->charAt(I)C

    .line 395
    .line 396
    .line 397
    move-result v4

    .line 398
    const/16 v5, 0x20

    .line 399
    .line 400
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->h(II)I

    .line 401
    .line 402
    .line 403
    move-result v4

    .line 404
    if-gtz v4, :cond_13

    .line 405
    .line 406
    move v4, v0

    .line 407
    goto :goto_9

    .line 408
    :cond_13
    move v4, v1

    .line 409
    :goto_9
    if-nez v3, :cond_15

    .line 410
    .line 411
    if-nez v4, :cond_14

    .line 412
    .line 413
    move v3, v0

    .line 414
    goto :goto_7

    .line 415
    :cond_14
    add-int/lit8 v2, v2, 0x1

    .line 416
    .line 417
    goto :goto_7

    .line 418
    :cond_15
    if-nez v4, :cond_16

    .line 419
    .line 420
    goto :goto_a

    .line 421
    :cond_16
    add-int/lit8 p3, p3, -0x1

    .line 422
    .line 423
    goto :goto_7

    .line 424
    :cond_17
    :goto_a
    add-int/2addr p3, v0

    .line 425
    invoke-virtual {p2, v2, p3}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 426
    .line 427
    .line 428
    move-result-object p3

    .line 429
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object p3

    .line 433
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 434
    .line 435
    .line 436
    move-result p3

    .line 437
    if-nez p3, :cond_18

    .line 438
    .line 439
    iget-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 440
    .line 441
    if-eqz p3, :cond_19

    .line 442
    .line 443
    invoke-virtual {p3}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 444
    .line 445
    .line 446
    goto :goto_b

    .line 447
    :cond_18
    iget-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 448
    .line 449
    if-eqz p3, :cond_19

    .line 450
    .line 451
    invoke-virtual {p3, p2, v1}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 452
    .line 453
    .line 454
    :cond_19
    :goto_b
    iput-boolean v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->e:Z

    .line 455
    .line 456
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 457
    .line 458
    if-eqz p0, :cond_1a

    .line 459
    .line 460
    invoke-virtual {p0, p2, v0}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 461
    .line 462
    .line 463
    :cond_1a
    return-object p1
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->l:Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment$a;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->j:Lcom/apple/android/music/search/SearchViewModel;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->k:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public final onDestroyView()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextListener(Landroidx/appcompat/widget/SearchView$m;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/SearchView;->setOnCloseListener(Landroidx/appcompat/widget/SearchView$l;)V

    .line 21
    .line 22
    .line 23
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->l:Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment$a;

    .line 24
    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 28
    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 32
    .line 33
    .line 34
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 35
    .line 36
    if-eqz v0, :cond_4

    .line 37
    .line 38
    const-string v2, ""

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-virtual {v0, v2, v3}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 42
    .line 43
    .line 44
    :cond_4
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->g:LHh/i;

    .line 47
    .line 48
    if-eqz v0, :cond_6

    .line 49
    .line 50
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_6

    .line 55
    .line 56
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->g:LHh/i;

    .line 57
    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 61
    .line 62
    .line 63
    :cond_5
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->g:LHh/i;

    .line 64
    .line 65
    :cond_6
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->d:Ljava/lang/CharSequence;

    .line 66
    .line 67
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->a:Lq8/w4;

    .line 68
    .line 69
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/events/ConnectedToNetworkEvent;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v1, "getViewLifecycleOwner(...)"

    .line 26
    .line 27
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/m0;

    .line 35
    .line 36
    const/4 p1, 0x3

    .line 37
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/m0;-><init>(Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    const/16 v6, 0xc

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    const-wide/16 v4, 0x0

    .line 45
    .line 46
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;LNj/G;Loi/l;Loi/p;JILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x7f0a0772

    .line 11
    .line 12
    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/4 v0, 0x1

    .line 26
    if-ne p1, v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->popUntilAddMusicFragment()V

    .line 29
    .line 30
    .line 31
    return v0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
.end method

.method public final onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_3

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 41
    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-eqz p0, :cond_3

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 55
    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_0
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_3

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 41
    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-eqz p0, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    sget-object v0, Lz9/f;->TOP_RESULTS:Lz9/f;

    .line 61
    .line 62
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->removeItemForSearchSection(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;Lz9/f;)V

    .line 63
    .line 64
    .line 65
    :cond_3
    :goto_0
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_3

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 41
    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-eqz p0, :cond_3

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 55
    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_0
    return-void
.end method

.method public final onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->j:Lcom/apple/android/music/search/SearchViewModel;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/search/SearchViewModel;->isSearchCloseButtonClicked()Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v0, v1

    .line 21
    :goto_0
    if-eqz v0, :cond_3

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->j:Lcom/apple/android/music/search/SearchViewModel;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lcom/apple/android/music/search/SearchViewModel;->setSearchCloseButtonClicked(Ljava/lang/Boolean;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const-string v2, ""

    .line 37
    .line 38
    invoke-virtual {v0, v2, v1}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 39
    .line 40
    .line 41
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->w1()V

    .line 42
    .line 43
    .line 44
    :cond_3
    return-void
.end method

.method public final onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 2

    .line 1
    const-string v0, "svPlaylistSessionEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->DUPLICATES_DIALOG:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 13
    .line 14
    iget-object v1, p1, Lcom/apple/android/medialibrary/playlist/events/f;->a:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 15
    .line 16
    if-ne v1, v0, :cond_0

    .line 17
    .line 18
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const-string v1, "orientation_change"

    .line 18
    .line 19
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v0, "previous_search_query"

    .line 31
    .line 32
    invoke-virtual {p1, v0, p0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1, p0, v1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->g:LHh/i;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->x1()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->g:LHh/i;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->g:LHh/i;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->g:LHh/i;

    .line 23
    .line 24
    :cond_1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->l:Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment$a;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final refreshAdapter(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final reload()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {p0, v0, v1}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->u1()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->u1()Landroidx/fragment/app/o;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    const-string v0, "f1"

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p0, v1

    .line 28
    :goto_0
    if-eqz p0, :cond_1

    .line 29
    .line 30
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    return-object v1
.end method

.method public final t1()Lcom/apple/android/music/search/fragments/viewpager/b;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->u1()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->u1()Landroidx/fragment/app/o;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    const-string v0, "f0"

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p0, v1

    .line 28
    :goto_0
    if-eqz p0, :cond_1

    .line 29
    .line 30
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    return-object v1
.end method

.method public final u1()Landroidx/fragment/app/o;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "SEARCH_VIEW_PAGER_FRAGMENT_TAG"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final useWidescreenLayout()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget p0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 6
    .line 7
    int-to-float p0, p0

    .line 8
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    const/high16 v0, 0x442f0000    # 700.0f

    .line 19
    .line 20
    cmpl-float p0, p0, v0

    .line 21
    .line 22
    if-lez p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public final v1()Landroidx/viewpager2/widget/ViewPager2;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->u1()Landroidx/fragment/app/o;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_1
    return-object v1
.end method

.method public final w1()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    check-cast v0, Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->u1()Landroidx/fragment/app/o;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    new-instance v4, Landroidx/fragment/app/a;

    .line 35
    .line 36
    invoke-direct {v4, v3}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4, v2}, Landroidx/fragment/app/a;->m(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4}, Landroidx/fragment/app/a;->j()V

    .line 43
    .line 44
    .line 45
    :cond_1
    const v2, 0x7f0a03fe

    .line 46
    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    new-instance v3, Landroidx/fragment/app/a;

    .line 58
    .line 59
    invoke-direct {v3, p0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, v2, v0, v1}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Landroidx/fragment/app/a;->j()V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    new-instance v0, Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 70
    .line 71
    invoke-direct {v0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    const/4 v4, 0x1

    .line 79
    if-eqz v3, :cond_3

    .line 80
    .line 81
    new-instance v3, Landroid/os/Bundle;

    .line 82
    .line 83
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-static {p0, v3}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 87
    .line 88
    .line 89
    const-string v5, "intent_key_library_add_music"

    .line 90
    .line 91
    invoke-virtual {v3, v5, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 92
    .line 93
    .line 94
    const-string v5, "intent_key_playlist_track_count"

    .line 95
    .line 96
    iget v6, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->f:I

    .line 97
    .line 98
    invoke-virtual {v3, v5, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v3}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    new-instance v3, Landroidx/fragment/app/a;

    .line 112
    .line 113
    invoke-direct {v3, p0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3, v2, v0, v1, v4}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v3}, Landroidx/fragment/app/a;->j()V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public final x1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/search/f;->a(Landroidx/appcompat/widget/SearchView;)LXh/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    invoke-virtual {v0}, Lzh/i;->n()LKh/r;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, LC2/g;

    .line 22
    .line 23
    invoke-direct {v1, p0}, LC2/g;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lzh/i;->m(LDh/g;)Lzh/i;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LC2/h;

    .line 31
    .line 32
    invoke-direct {v1, p0}, LC2/h;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    new-instance v2, LKh/q;

    .line 39
    .line 40
    invoke-direct {v2, v0, v1}, LKh/q;-><init>(Lzh/i;LDh/g;)V

    .line 41
    .line 42
    .line 43
    sget-object v0, LFh/a;->d:LFh/a$e;

    .line 44
    .line 45
    sget-object v1, LFh/a;->e:LFh/a$j;

    .line 46
    .line 47
    invoke-virtual {v2, v0, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->g:LHh/i;

    .line 52
    .line 53
    return-void
.end method
