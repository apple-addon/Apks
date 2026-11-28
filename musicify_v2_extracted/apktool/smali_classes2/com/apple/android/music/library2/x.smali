.class public final synthetic Lcom/apple/android/music/library2/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library2/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library2/x;->b:Lcom/apple/android/music/common/BaseActivityFragment;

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
    iget-object v0, p0, Lcom/apple/android/music/library2/x;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget p0, p0, Lcom/apple/android/music/library2/x;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 11
    .line 12
    sget-object p0, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p0, v2

    .line 20
    :goto_0
    if-nez p0, :cond_1

    .line 21
    .line 22
    const/4 p0, -0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    sget-object v3, Lcom/apple/android/music/radio2/w$a;->a:[I

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    aget p0, v3, p0

    .line 31
    .line 32
    :goto_1
    if-ne p0, v1, :cond_4

    .line 33
    .line 34
    move-object v4, v0

    .line 35
    check-cast v4, Lcom/apple/android/music/radio2/w;

    .line 36
    .line 37
    invoke-virtual {v4}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getRadioGroupingsLiveResult()Landroidx/lifecycle/H;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 50
    .line 51
    if-eqz p0, :cond_6

    .line 52
    .line 53
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 54
    .line 55
    move-object v8, p1

    .line 56
    check-cast v8, LR7/a;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 59
    .line 60
    move-object v5, p0

    .line 61
    check-cast v5, Ljava/util/List;

    .line 62
    .line 63
    invoke-virtual {v4}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getRadioRecentsLiveResult()Landroidx/lifecycle/H;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 76
    .line 77
    if-eqz p0, :cond_2

    .line 78
    .line 79
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 82
    .line 83
    move-object v6, p0

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    move-object v6, v2

    .line 86
    :goto_2
    invoke-virtual {v4}, Lcom/apple/android/music/radio2/w;->x1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 99
    .line 100
    if-eqz p0, :cond_3

    .line 101
    .line 102
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 103
    .line 104
    move-object v2, p0

    .line 105
    check-cast v2, Ljava/util/Map;

    .line 106
    .line 107
    :cond_3
    move-object v7, v2

    .line 108
    new-instance v3, LCk/g;

    .line 109
    .line 110
    invoke-direct/range {v3 .. v8}, LCk/g;-><init>(Lcom/apple/android/music/radio2/w;Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;LR7/a;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4, v3}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 114
    .line 115
    .line 116
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 117
    .line 118
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    invoke-static {v8}, LQ7/n$a;->e(Lcom/apple/android/music/common/w0;)Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    if-eqz p0, :cond_6

    .line 126
    .line 127
    iget-object p0, v4, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 128
    .line 129
    if-eqz p0, :cond_6

    .line 130
    .line 131
    new-instance p1, Lcom/apple/android/music/radio2/w$d;

    .line 132
    .line 133
    invoke-direct {p1, v4}, Lcom/apple/android/music/radio2/w$d;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 137
    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_4
    if-eqz p1, :cond_5

    .line 141
    .line 142
    iget-object v2, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 143
    .line 144
    :cond_5
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    :cond_6
    :goto_3
    return-void

    .line 148
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/library/model/LibraryState;

    .line 149
    .line 150
    sget p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 151
    .line 152
    const-string p0, "newState"

    .line 153
    .line 154
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    sget-object p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$a;->a:[I

    .line 158
    .line 159
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    aget p0, p0, v3

    .line 164
    .line 165
    if-eq p0, v1, :cond_7

    .line 166
    .line 167
    const/4 v3, 0x2

    .line 168
    if-eq p0, v3, :cond_7

    .line 169
    .line 170
    goto/16 :goto_6

    .line 171
    .line 172
    :cond_7
    check-cast v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 173
    .line 174
    invoke-interface {v0, v1}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->setToolbarCollapseViewVisible(Z)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->t1()Lkc/a;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->initializeToolbarCollapseViewVisible(Lkc/a;)V

    .line 185
    .line 186
    .line 187
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 188
    .line 189
    const/4 v3, 0x0

    .line 190
    if-ne p1, p0, :cond_8

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_8
    move v1, v3

    .line 194
    :goto_4
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 195
    .line 196
    const-string p1, "binding"

    .line 197
    .line 198
    if-eqz p0, :cond_10

    .line 199
    .line 200
    const-string v4, "slidingTabs"

    .line 201
    .line 202
    iget-object p0, p0, Lq8/H4;->b0:Lcom/google/android/material/tabs/TabLayout;

    .line 203
    .line 204
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    if-nez v1, :cond_9

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :cond_9
    const/16 v3, 0x8

    .line 211
    .line 212
    :goto_5
    invoke-virtual {p0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 213
    .line 214
    .line 215
    if-eqz v1, :cond_c

    .line 216
    .line 217
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 218
    .line 219
    if-eqz p0, :cond_b

    .line 220
    .line 221
    iget-object p0, p0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 222
    .line 223
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    instance-of p0, p0, Lcom/apple/android/music/library2/f;

    .line 228
    .line 229
    if-nez p0, :cond_e

    .line 230
    .line 231
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 232
    .line 233
    if-eqz p0, :cond_a

    .line 234
    .line 235
    new-instance p1, Lcom/apple/android/music/library2/f;

    .line 236
    .line 237
    invoke-direct {p1, v0}, LA5/b;-><init>(Landroidx/fragment/app/o;)V

    .line 238
    .line 239
    .line 240
    iget-object p0, p0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 241
    .line 242
    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 243
    .line 244
    .line 245
    goto :goto_6

    .line 246
    :cond_a
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw v2

    .line 250
    :cond_b
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw v2

    .line 254
    :cond_c
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 255
    .line 256
    if-eqz p0, :cond_f

    .line 257
    .line 258
    iget-object p0, p0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 259
    .line 260
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    instance-of p0, p0, Lcom/apple/android/music/library2/f;

    .line 265
    .line 266
    if-eqz p0, :cond_e

    .line 267
    .line 268
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 269
    .line 270
    if-eqz p0, :cond_d

    .line 271
    .line 272
    iget-object p0, p0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 273
    .line 274
    iget-object p1, v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->g:Lcom/apple/android/music/library2/H;

    .line 275
    .line 276
    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 277
    .line 278
    .line 279
    goto :goto_6

    .line 280
    :cond_d
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    throw v2

    .line 284
    :cond_e
    :goto_6
    return-void

    .line 285
    :cond_f
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    throw v2

    .line 289
    :cond_10
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    throw v2

    .line 293
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
