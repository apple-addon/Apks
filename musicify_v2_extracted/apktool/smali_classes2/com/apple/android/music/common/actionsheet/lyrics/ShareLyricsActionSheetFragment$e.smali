.class public final Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# static fields
.field public static final synthetic W:I


# instance fields
.field public final T:Lcom/apple/android/music/model/CollectionItemView;

.field public final U:Ljava/lang/String;

.field public final synthetic V:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "itemToShare"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;->V:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;->T:Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;->U:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 22

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    const/4 v8, 0x3

    .line 6
    const-string v1, "shareOptionItem"

    .line 7
    .line 8
    move-object/from16 v4, p3

    .line 9
    .line 10
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "view"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sget-object v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v5, v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;->V:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 21
    .line 22
    invoke-virtual {v5}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->getSelectedLyricLines()Ljava/util/SortedSet;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/4 v15, 0x0

    .line 35
    const v6, 0x7f1407a7

    .line 36
    .line 37
    .line 38
    if-nez v1, :cond_6

    .line 39
    .line 40
    invoke-virtual {v5}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->getSongInfoLiveResult()Landroidx/lifecycle/H;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 53
    .line 54
    if-eqz v1, :cond_5

    .line 55
    .line 56
    move v7, v6

    .line 57
    move-object v6, v1

    .line 58
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_4

    .line 63
    .line 64
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    const-string v10, "moreOptions"

    .line 69
    .line 70
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    iget-object v11, v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;->T:Lcom/apple/android/music/model/CollectionItemView;

    .line 75
    .line 76
    if-eqz v10, :cond_0

    .line 77
    .line 78
    invoke-static {v11}, Lcom/apple/android/music/common/r;->J(Lcom/apple/android/music/model/CollectionItemView;)LKh/n;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e$a;

    .line 83
    .line 84
    invoke-direct {v1, v2}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e$a;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;)V

    .line 85
    .line 86
    .line 87
    sget-object v3, LFh/a;->e:LFh/a$j;

    .line 88
    .line 89
    invoke-virtual {v0, v1, v3}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :goto_0
    move v10, v7

    .line 94
    goto/16 :goto_1

    .line 95
    .line 96
    :cond_0
    const-string v10, "reportConcern"

    .line 97
    .line 98
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v9

    .line 102
    if-eqz v9, :cond_2

    .line 103
    .line 104
    new-instance v4, Landroid/os/Bundle;

    .line 105
    .line 106
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-static {v4}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 110
    .line 111
    .line 112
    sget-object v5, Ll8/a;->CONCERN_TYPE_LYRICS:Ll8/a;

    .line 113
    .line 114
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    const-string v6, "concern_type"

    .line 119
    .line 120
    invoke-virtual {v4, v6, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const-string v5, "connect_post_id"

    .line 124
    .line 125
    invoke-interface {v11}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-virtual {v4, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    const-string v5, "lyricsVersion"

    .line 133
    .line 134
    invoke-virtual {v1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLyricsId()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v4, v5, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    const/4 v12, 0x0

    .line 142
    const/4 v13, 0x0

    .line 143
    const-string v10, ","

    .line 144
    .line 145
    const/4 v11, 0x0

    .line 146
    const/16 v14, 0x3e

    .line 147
    .line 148
    move-object v9, v3

    .line 149
    invoke-static/range {v9 .. v14}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    const-string v3, "lyricsLineId"

    .line 154
    .line 155
    invoke-virtual {v4, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    sget-object v1, LM9/p;->a:LM9/p;

    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    const/4 v1, 0x1

    .line 164
    invoke-static {v0, v1}, LM9/p;->f(Landroid/view/View;Z)LO4/w;

    .line 165
    .line 166
    .line 167
    move-result-object v16

    .line 168
    if-eqz v16, :cond_1

    .line 169
    .line 170
    const/16 v19, 0x0

    .line 171
    .line 172
    const/16 v20, 0x0

    .line 173
    .line 174
    const v17, 0x7f0a0944

    .line 175
    .line 176
    .line 177
    const/16 v21, 0xc

    .line 178
    .line 179
    move-object/from16 v18, v4

    .line 180
    .line 181
    invoke-static/range {v16 .. v21}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 182
    .line 183
    .line 184
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_1
    move v10, v7

    .line 188
    move-object v0, v15

    .line 189
    goto :goto_1

    .line 190
    :cond_2
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const-string v9, "getViewLifecycleOwner(...)"

    .line 195
    .line 196
    invoke-static {v0, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/e;

    .line 204
    .line 205
    move v10, v7

    .line 206
    const/4 v7, 0x0

    .line 207
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/common/actionsheet/lyrics/e;-><init>(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;Ljava/util/SortedSet;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Lkotlin/coroutines/Continuation;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v9, v15, v15, v0, v8}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    new-instance v1, LSb/j0;

    .line 215
    .line 216
    invoke-direct {v1, v2, v8}, LSb/j0;-><init>(Ljava/lang/Object;I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 220
    .line 221
    .line 222
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    :goto_1
    if-nez v0, :cond_3

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_3
    return-void

    .line 228
    :cond_4
    move v10, v7

    .line 229
    goto :goto_2

    .line 230
    :cond_5
    move v10, v6

    .line 231
    :goto_2
    const-string v0, "SongInfo is null in ShareLyricsLineStateViewModel."

    .line 232
    .line 233
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 234
    .line 235
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    new-instance v0, Landroidx/appcompat/app/d$a;

    .line 239
    .line 240
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-direct {v0, v1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 245
    .line 246
    .line 247
    const v1, 0x7f1409ad

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0, v10, v15}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 258
    .line 259
    .line 260
    return-void

    .line 261
    :cond_6
    move v10, v6

    .line 262
    new-instance v0, Landroidx/appcompat/app/d$a;

    .line 263
    .line 264
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-direct {v0, v1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 269
    .line 270
    .line 271
    const v1, 0x7f14078f

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, v10, v15}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 282
    .line 283
    .line 284
    return-void
.end method
