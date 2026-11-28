.class public final Lcom/apple/android/music/search/fragments/viewpager/G;
.super Landroidx/viewpager2/widget/ViewPager2$g;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/G;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/viewpager2/widget/ViewPager2$g;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(I)V
    .locals 11

    .line 1
    sget v0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->k0:I

    .line 2
    .line 3
    sget-object v1, Lja/M0;->a:Lja/M0;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lja/M0;->g:Ljava/lang/Integer;

    .line 11
    .line 12
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    monitor-exit v1

    .line 15
    invoke-static {}, Lja/M0;->c()Lja/E0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lja/M0;->e:LO2/e$a;

    .line 20
    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v1, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/G;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 29
    .line 30
    iput p1, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->i0:I

    .line 31
    .line 32
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    iget-object v0, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 42
    .line 43
    move-object v2, v0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move-object v2, v1

    .line 46
    :goto_0
    if-eqz v2, :cond_1

    .line 47
    .line 48
    invoke-virtual {v2}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    move-object v0, v1

    .line 60
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/G;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 61
    .line 62
    iget-object v3, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 63
    .line 64
    if-eqz v3, :cond_2

    .line 65
    .line 66
    invoke-virtual {v3}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-nez v3, :cond_2

    .line 71
    .line 72
    const-string v3, "AppleMusic"

    .line 73
    .line 74
    :goto_2
    move-object v7, v3

    .line 75
    goto :goto_3

    .line 76
    :cond_2
    const-string v3, "YourLibrary"

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :goto_3
    if-eqz v0, :cond_9

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-nez v3, :cond_3

    .line 86
    .line 87
    goto/16 :goto_4

    .line 88
    .line 89
    :cond_3
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/G;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 90
    .line 91
    iget-object v3, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    const/4 v5, 0x1

    .line 95
    if-eqz v3, :cond_6

    .line 96
    .line 97
    invoke-virtual {v3}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-nez v3, :cond_6

    .line 102
    .line 103
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/G;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 104
    .line 105
    invoke-virtual {v3}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    if-eqz v3, :cond_4

    .line 110
    .line 111
    iput-boolean v4, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->h0:Z

    .line 112
    .line 113
    :cond_4
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/G;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 114
    .line 115
    invoke-virtual {v3}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->I1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    if-eqz v3, :cond_9

    .line 120
    .line 121
    iput-boolean v5, v3, Lcom/apple/android/music/search/fragments/viewpager/b;->g0:Z

    .line 122
    .line 123
    iget-object v4, v3, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 124
    .line 125
    if-eqz v4, :cond_5

    .line 126
    .line 127
    invoke-virtual {v4}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->hasResults()Z

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-ne v4, v5, :cond_5

    .line 132
    .line 133
    invoke-virtual {v3, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 137
    .line 138
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 139
    .line 140
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    const/4 v9, 0x0

    .line 145
    const/4 v10, 0x0

    .line 146
    const/4 v8, 0x0

    .line 147
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 148
    .line 149
    .line 150
    :try_start_1
    invoke-virtual {v3, v0}, Lcom/apple/android/music/search/fragments/viewpager/b;->K1(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :catch_0
    move-exception v0

    .line 155
    sget v1, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->k0:I

    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 158
    .line 159
    .line 160
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_6
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/G;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 164
    .line 165
    invoke-virtual {v3}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->I1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    if-eqz v3, :cond_7

    .line 170
    .line 171
    iput-boolean v4, v3, Lcom/apple/android/music/search/fragments/viewpager/b;->g0:Z

    .line 172
    .line 173
    :cond_7
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/G;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 174
    .line 175
    invoke-virtual {v3}, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    if-eqz v3, :cond_9

    .line 180
    .line 181
    iput-boolean v5, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->h0:Z

    .line 182
    .line 183
    iget-object v4, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 184
    .line 185
    if-eqz v4, :cond_8

    .line 186
    .line 187
    invoke-virtual {v4}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->hasResults()Z

    .line 188
    .line 189
    .line 190
    move-result v4

    .line 191
    if-ne v4, v5, :cond_8

    .line 192
    .line 193
    invoke-virtual {v3, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    :cond_8
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 197
    .line 198
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 199
    .line 200
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    const/4 v9, 0x0

    .line 205
    const/4 v10, 0x0

    .line 206
    const/4 v8, 0x0

    .line 207
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 208
    .line 209
    .line 210
    :try_start_2
    invoke-virtual {v3, v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->K1(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 211
    .line 212
    .line 213
    goto :goto_4

    .line 214
    :catch_1
    move-exception v0

    .line 215
    sget v1, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->k0:I

    .line 216
    .line 217
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 218
    .line 219
    .line 220
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
    .line 222
    :cond_9
    :goto_4
    if-eqz v2, :cond_b

    .line 223
    .line 224
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/G;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 225
    .line 226
    if-nez p1, :cond_a

    .line 227
    .line 228
    const p1, 0x7f1408cf

    .line 229
    .line 230
    .line 231
    :goto_5
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    goto :goto_6

    .line 236
    :cond_a
    const p1, 0x7f1408f8

    .line 237
    .line 238
    .line 239
    goto :goto_5

    .line 240
    :goto_6
    invoke-virtual {v2, p0}, Landroidx/appcompat/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 241
    .line 242
    .line 243
    :cond_b
    return-void

    .line 244
    :catchall_0
    move-exception v0

    .line 245
    move-object p0, v0

    .line 246
    monitor-exit v1

    .line 247
    throw p0
.end method
