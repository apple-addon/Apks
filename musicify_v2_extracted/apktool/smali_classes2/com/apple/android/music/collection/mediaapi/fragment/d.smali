.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/d;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d;->b:Lcom/apple/android/music/common/BaseActivityFragment;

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
    .locals 6

    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    goto/16 :goto_1

    .line 18
    .line 19
    :cond_0
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 20
    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    const/4 p0, -0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sget-object v4, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$a;->a:[I

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    aget p0, v4, p0

    .line 32
    .line 33
    :goto_0
    check-cast v3, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 34
    .line 35
    if-eq p0, v1, :cond_5

    .line 36
    .line 37
    const/4 v4, 0x2

    .line 38
    if-eq p0, v4, :cond_4

    .line 39
    .line 40
    const/4 v4, 0x3

    .line 41
    if-eq p0, v4, :cond_4

    .line 42
    .line 43
    const/4 p1, 0x4

    .line 44
    if-eq p0, p1, :cond_3

    .line 45
    .line 46
    if-eq p0, v0, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-virtual {v3, v2}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v1}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-virtual {v3, v2}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showNetworkErrorPage()V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    invoke-virtual {v3, v2}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->removeErrorPage()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {v3}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->t1()Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Lcom/apple/android/music/search2/SearchLandingViewModel;->getIdsToRecommendationId()Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 82
    .line 83
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, v3, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v3, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->b:Ljava/lang/Throwable;

    .line 93
    .line 94
    if-eqz p0, :cond_7

    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    const-string p1, "force_show_loader"

    .line 101
    .line 102
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_6

    .line 107
    .line 108
    iput-boolean v1, v3, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->a:Z

    .line 109
    .line 110
    invoke-virtual {v3}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const v0, 0x7f060040

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v0}, Landroid/content/Context;->getColor(I)I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/Loader;->setBackgroundColor(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, v1}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_6
    const-string p1, "hide_loader_dont_refresh_data"

    .line 133
    .line 134
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    if-eqz p0, :cond_8

    .line 139
    .line 140
    invoke-virtual {v3, v2}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_7
    invoke-virtual {v3, v1}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 145
    .line 146
    .line 147
    :cond_8
    :goto_1
    return-void

    .line 148
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 149
    .line 150
    sget p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 151
    .line 152
    check-cast v3, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 153
    .line 154
    invoke-virtual {v3}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    if-nez p0, :cond_9

    .line 159
    .line 160
    invoke-virtual {v3}, Lcom/apple/android/music/library/fragments/g0;->invalidateOptionsMenu()V

    .line 161
    .line 162
    .line 163
    :cond_9
    return-void

    .line 164
    :pswitch_1
    check-cast p1, Ljava/util/List;

    .line 165
    .line 166
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 167
    .line 168
    move-object p0, p1

    .line 169
    check-cast p0, Ljava/util/Collection;

    .line 170
    .line 171
    if-eqz p0, :cond_f

    .line 172
    .line 173
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    if-eqz p0, :cond_a

    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_a
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 181
    .line 182
    .line 183
    move-result p0

    .line 184
    const/4 v4, 0x0

    .line 185
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 186
    .line 187
    const-string v5, "playlistPageController"

    .line 188
    .line 189
    if-le p0, v0, :cond_c

    .line 190
    .line 191
    iget-object p0, v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 192
    .line 193
    if-eqz p0, :cond_b

    .line 194
    .line 195
    invoke-interface {p1, v2, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    check-cast p1, Ljava/lang/Iterable;

    .line 200
    .line 201
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setSuggestedItems$app_fuseRelease(Ljava/util/List;)V

    .line 206
    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_b
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw v4

    .line 213
    :cond_c
    iget-object p0, v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 214
    .line 215
    if-eqz p0, :cond_e

    .line 216
    .line 217
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setSuggestedItems$app_fuseRelease(Ljava/util/List;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    invoke-virtual {p0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUserPlaylistSuggestions(ZZ)Landroidx/lifecycle/MutableLiveData;

    .line 225
    .line 226
    .line 227
    :goto_2
    iget-object p0, v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 228
    .line 229
    if-eqz p0, :cond_d

    .line 230
    .line 231
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 232
    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_d
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    throw v4

    .line 239
    :cond_e
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    throw v4

    .line 243
    :cond_f
    :goto_3
    return-void

    .line 244
    :pswitch_2
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;

    .line 245
    .line 246
    check-cast p1, Ljava/util/List;

    .line 247
    .line 248
    invoke-static {v3, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->w1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V

    .line 249
    .line 250
    .line 251
    return-void

    .line 252
    nop

    .line 253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
