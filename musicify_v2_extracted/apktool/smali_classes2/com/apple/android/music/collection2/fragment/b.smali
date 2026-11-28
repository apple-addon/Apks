.class public final synthetic Lcom/apple/android/music/collection2/fragment/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection2/fragment/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/b;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/b;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/b;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/collection2/fragment/b;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Lkotlin/jvm/internal/B;

    .line 12
    .line 13
    iget-boolean p0, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 14
    .line 15
    xor-int/2addr p0, v0

    .line 16
    iput-boolean p0, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 17
    .line 18
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast v1, Loi/l;

    .line 23
    .line 24
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_0
    check-cast v1, Lib/b$c;

    .line 31
    .line 32
    iget-object p0, v1, Lib/b$c;->c:Ljava/lang/String;

    .line 33
    .line 34
    check-cast v2, Lcom/apple/android/music/connect/activity/b;

    .line 35
    .line 36
    iget-object v0, v1, Lib/b$c;->a:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v2, p0, v0}, Lcom/apple/android/music/connect/activity/b;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_1
    check-cast v2, Lfk/y;

    .line 45
    .line 46
    iget-object p0, v2, Lfk/y;->b:Lfk/x;

    .line 47
    .line 48
    if-nez p0, :cond_0

    .line 49
    .line 50
    new-instance p0, Lfk/x;

    .line 51
    .line 52
    iget-object v2, v2, Lfk/y;->a:[Ljava/lang/Enum;

    .line 53
    .line 54
    array-length v3, v2

    .line 55
    check-cast v1, Ljava/lang/String;

    .line 56
    .line 57
    invoke-direct {p0, v1, v3}, Lfk/x;-><init>(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    array-length v1, v2

    .line 61
    const/4 v3, 0x0

    .line 62
    move v4, v3

    .line 63
    :goto_0
    if-ge v4, v1, :cond_0

    .line 64
    .line 65
    aget-object v5, v2, v4

    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {p0, v5, v3}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    add-int/2addr v4, v0

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    return-object p0

    .line 77
    :pswitch_2
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 78
    .line 79
    check-cast v1, Lz0/t0;

    .line 80
    .line 81
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    move-object v3, p0

    .line 86
    check-cast v3, LN8/q;

    .line 87
    .line 88
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 89
    .line 90
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 99
    .line 100
    if-nez p0, :cond_1

    .line 101
    .line 102
    goto/16 :goto_3

    .line 103
    .line 104
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Ljava/lang/Boolean;

    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_2

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->playInAddMusicMode()V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_2
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-nez v1, :cond_3

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    invoke-virtual {v4}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->buildPlayFilter()LF9/a;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    invoke-virtual {v5}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getRecommendationId()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    iget-object v6, v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->c:LE7/i;

    .line 156
    .line 157
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    const-string v6, "filter"

    .line 161
    .line 162
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    const/4 v6, 0x0

    .line 169
    if-eqz v5, :cond_5

    .line 170
    .line 171
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-nez v7, :cond_4

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_4
    const-string v7, "KEY_RECOMMENDATION_ID"

    .line 179
    .line 180
    invoke-static {v7, v5}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    goto :goto_2

    .line 185
    :cond_5
    :goto_1
    move-object v5, v6

    .line 186
    :goto_2
    invoke-virtual {p0, v5}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    invoke-static {p0, v4, v1, v0, v6}, Lcom/apple/android/music/player/L0;->N(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 191
    .line 192
    .line 193
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->albumDetail:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 194
    .line 195
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 196
    .line 197
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->getMetricPageId()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    new-instance p0, Lkotlin/Pair;

    .line 202
    .line 203
    const-string v0, "kind"

    .line 204
    .line 205
    const-string v1, "album"

    .line 206
    .line 207
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    new-instance v0, Lkotlin/Pair;

    .line 211
    .line 212
    const-string v1, "playType"

    .line 213
    .line 214
    const-string v2, "all"

    .line 215
    .line 216
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    filled-new-array {p0, v0}, [Lkotlin/Pair;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 224
    .line 225
    .line 226
    move-result-object v9

    .line 227
    const/4 v10, 0x0

    .line 228
    const/16 v13, 0x2b0

    .line 229
    .line 230
    const/4 v7, 0x0

    .line 231
    const/4 v8, 0x0

    .line 232
    const-string v11, "button"

    .line 233
    .line 234
    const/4 v12, 0x0

    .line 235
    invoke-static/range {v3 .. v13}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 236
    .line 237
    .line 238
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 239
    .line 240
    return-object p0

    .line 241
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
