.class public final synthetic Lcom/apple/android/music/library3/l;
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
    iput p2, p0, Lcom/apple/android/music/library3/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library3/l;->b:Lcom/apple/android/music/common/BaseActivityFragment;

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
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/library3/l;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 3
    .line 4
    iget p0, p0, Lcom/apple/android/music/library3/l;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 10
    .line 11
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->p0:I

    .line 12
    .line 13
    const-string p0, "viewModelResult"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$c;

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$c;->b:Lz9/f;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v2, v0

    .line 28
    :goto_0
    check-cast v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 29
    .line 30
    iget-object v3, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 31
    .line 32
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$c;->b:Lz9/f;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move-object v2, v0

    .line 44
    :goto_1
    iget-object v3, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 45
    .line 46
    if-ne v2, v3, :cond_5

    .line 47
    .line 48
    iget-object v2, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$c;

    .line 53
    .line 54
    invoke-direct {v3, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$c;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v3}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-object v2, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 61
    .line 62
    if-eqz p0, :cond_3

    .line 63
    .line 64
    iget-object v3, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$c;->a:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 65
    .line 66
    if-eqz v3, :cond_3

    .line 67
    .line 68
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    if-eqz v3, :cond_3

    .line 73
    .line 74
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    :cond_3
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    iget-object v1, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 81
    .line 82
    if-eqz v1, :cond_5

    .line 83
    .line 84
    if-eqz p0, :cond_4

    .line 85
    .line 86
    iget-object v0, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$c;->a:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 87
    .line 88
    :cond_4
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 89
    .line 90
    invoke-virtual {v1, v0, p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_5
    return-void

    .line 94
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 95
    .line 96
    sget-object p0, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 97
    .line 98
    const-string p0, "recentsResult"

    .line 99
    .line 100
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 104
    .line 105
    if-nez p0, :cond_6

    .line 106
    .line 107
    const/4 v2, -0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_6
    sget-object v2, Lcom/apple/android/music/radio2/w$a;->a:[I

    .line 110
    .line 111
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    aget v2, v2, v3

    .line 116
    .line 117
    :goto_2
    const/4 v3, 0x1

    .line 118
    if-ne v2, v3, :cond_9

    .line 119
    .line 120
    move-object v5, v1

    .line 121
    check-cast v5, Lcom/apple/android/music/radio2/w;

    .line 122
    .line 123
    invoke-virtual {v5}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getRadioGroupingsLiveResult()Landroidx/lifecycle/H;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 136
    .line 137
    if-eqz p0, :cond_a

    .line 138
    .line 139
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 140
    .line 141
    move-object v6, p0

    .line 142
    check-cast v6, Ljava/util/List;

    .line 143
    .line 144
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 145
    .line 146
    move-object v7, p0

    .line 147
    check-cast v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 148
    .line 149
    invoke-virtual {v5}, Lcom/apple/android/music/radio2/w;->x1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 162
    .line 163
    if-eqz p0, :cond_7

    .line 164
    .line 165
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast p0, Ljava/util/Map;

    .line 168
    .line 169
    move-object v8, p0

    .line 170
    goto :goto_3

    .line 171
    :cond_7
    move-object v8, v0

    .line 172
    :goto_3
    invoke-virtual {v5}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getBannerLiveResult()Landroidx/lifecycle/H;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 185
    .line 186
    if-eqz p0, :cond_8

    .line 187
    .line 188
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 189
    .line 190
    move-object v0, p0

    .line 191
    check-cast v0, LR7/a;

    .line 192
    .line 193
    :cond_8
    move-object v9, v0

    .line 194
    new-instance v4, LCk/g;

    .line 195
    .line 196
    invoke-direct/range {v4 .. v9}, LCk/g;-><init>(Lcom/apple/android/music/radio2/w;Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;LR7/a;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v5, v4}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 200
    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_9
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    :cond_a
    :goto_4
    return-void

    .line 207
    :pswitch_1
    check-cast p1, LI7/b;

    .line 208
    .line 209
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 210
    .line 211
    const-string p0, "event"

    .line 212
    .line 213
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    check-cast v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 217
    .line 218
    invoke-virtual {v1, p1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->onSubscriptionStatusUpdateEvent(LI7/b;)V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    nop

    .line 223
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
