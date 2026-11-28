.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_7

    .line 16
    .line 17
    move-object v6, v1

    .line 18
    check-cast v6, Lcom/apple/android/music/common/actionsheet/M;

    .line 19
    .line 20
    invoke-virtual {v6}, Lcom/apple/android/music/common/actionsheet/M;->e1()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->getSortSelection()Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v6}, Lcom/apple/android/music/common/actionsheet/M;->e1()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-eqz p0, :cond_6

    .line 37
    .line 38
    if-eqz p1, :cond_6

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    invoke-virtual {v6}, Lcom/apple/android/music/common/actionsheet/M;->e1()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->getSortDescriptor()Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-nez p0, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eq v4, p0, :cond_1

    .line 60
    .line 61
    :goto_0
    sget-object p0, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 62
    .line 63
    :goto_1
    move-object v5, p0

    .line 64
    goto :goto_3

    .line 65
    :cond_1
    invoke-virtual {v6}, Lcom/apple/android/music/common/actionsheet/M;->e1()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->getSortOrdering()Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    sget-object v1, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-nez p0, :cond_2

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-ne p0, v2, :cond_3

    .line 87
    .line 88
    sget-object p0, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    :goto_2
    move-object v5, v1

    .line 92
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    const-wide/16 v1, 0x0

    .line 97
    .line 98
    if-nez p0, :cond_4

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_4
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v7

    .line 105
    cmp-long p0, v7, v1

    .line 106
    .line 107
    if-eqz p0, :cond_7

    .line 108
    .line 109
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    if-eqz p0, :cond_7

    .line 114
    .line 115
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 116
    .line 117
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-eqz p1, :cond_5

    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 126
    .line 127
    .line 128
    move-result-wide v1

    .line 129
    :cond_5
    move-object p1, v3

    .line 130
    new-instance v3, LM6/d;

    .line 131
    .line 132
    invoke-direct {v3, p0, p1, v1, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    const-string p1, "getViewLifecycleOwner(...)"

    .line 140
    .line 141
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 149
    .line 150
    sget-object p1, LXj/b;->b:LXj/b;

    .line 151
    .line 152
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 153
    .line 154
    new-instance v2, Lcom/apple/android/music/common/actionsheet/N;

    .line 155
    .line 156
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    new-instance v2, Lcom/apple/android/music/common/actionsheet/O;

    .line 164
    .line 165
    const/4 v7, 0x0

    .line 166
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/common/actionsheet/O;-><init>(LM6/d;ILN6/l$b;Lcom/apple/android/music/common/actionsheet/M;Lkotlin/coroutines/Continuation;)V

    .line 167
    .line 168
    .line 169
    const/4 v1, 0x2

    .line 170
    invoke-static {p0, p1, v0, v2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    new-instance p1, LC9/k;

    .line 175
    .line 176
    const/16 v0, 0x9

    .line 177
    .line 178
    invoke-direct {p1, v6, v0}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, p1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 182
    .line 183
    .line 184
    goto :goto_5

    .line 185
    :cond_6
    invoke-static {v6}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 186
    .line 187
    .line 188
    :cond_7
    :goto_5
    return-void

    .line 189
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 190
    .line 191
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 192
    .line 193
    invoke-static {v1, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->g(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 198
    .line 199
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 203
    .line 204
    iget-boolean p0, v1, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->M:Z

    .line 205
    .line 206
    if-nez p0, :cond_8

    .line 207
    .line 208
    goto :goto_6

    .line 209
    :cond_8
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getColorScheme()Lm7/f;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    if-nez p0, :cond_9

    .line 218
    .line 219
    sget p0, Lm7/f;->k:I

    .line 220
    .line 221
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    :cond_9
    const/4 p1, 0x0

    .line 226
    invoke-virtual {v1, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->u1(Lm7/f;Z)V

    .line 227
    .line 228
    .line 229
    iget-object p0, v1, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 230
    .line 231
    const-string p1, "albumPageController"

    .line 232
    .line 233
    if-eqz p0, :cond_b

    .line 234
    .line 235
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->clearCachedHeader()V

    .line 236
    .line 237
    .line 238
    iget-object p0, v1, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 239
    .line 240
    if-eqz p0, :cond_a

    .line 241
    .line 242
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    :goto_6
    return-void

    .line 262
    :cond_a
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw v0

    .line 266
    :cond_b
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    throw v0

    .line 270
    nop

    .line 271
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
