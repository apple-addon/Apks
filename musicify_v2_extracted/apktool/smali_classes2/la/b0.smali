.class public final synthetic Lla/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/s;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles2/ArtistFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles2/ArtistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/b0;->a:Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/String;

    .line 4
    .line 5
    check-cast p3, Ljava/util/List;

    .line 6
    .line 7
    check-cast p4, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    check-cast p5, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p5

    .line 19
    sget v0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 20
    .line 21
    const-string v0, "key"

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "entities"

    .line 27
    .line 28
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lla/b0;->a:Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    goto/16 :goto_2

    .line 40
    .line 41
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getRecommendationId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-static {p2, p4}, Lcom/apple/android/music/profiles2/ArtistFragment;->w1(Ljava/lang/String;I)Ljava/util/Map;

    .line 50
    .line 51
    .line 52
    move-result-object p4

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object p4, v0, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 58
    .line 59
    const-string p4, "TOP_SONGS"

    .line 60
    .line 61
    invoke-virtual {p1, p4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p4

    .line 65
    const/4 v0, 0x0

    .line 66
    const-string v1, "sectionName"

    .line 67
    .line 68
    if-eqz p4, :cond_5

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->isAddMusicMode()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_1

    .line 75
    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    if-nez v3, :cond_2

    .line 83
    .line 84
    goto/16 :goto_2

    .line 85
    .line 86
    :cond_2
    if-ltz p5, :cond_9

    .line 87
    .line 88
    check-cast p3, Ljava/util/Collection;

    .line 89
    .line 90
    invoke-interface {p3}, Ljava/util/Collection;->size()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-ge p5, p1, :cond_9

    .line 95
    .line 96
    move-object p4, v1

    .line 97
    new-instance v1, Lp7/a;

    .line 98
    .line 99
    const/4 p1, 0x0

    .line 100
    new-array v2, p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 101
    .line 102
    invoke-interface {p3, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    check-cast p3, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 107
    .line 108
    invoke-direct {v1, p3, v0, v0}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, p5}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p0, p5, v2}, Lcom/apple/android/music/common/t0;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    if-eqz p2, :cond_4

    .line 124
    .line 125
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-nez p0, :cond_3

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_3
    new-instance p0, Landroid/util/Pair;

    .line 133
    .line 134
    invoke-direct {p0, p4, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    filled-new-array {p0}, [Landroid/util/Pair;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_4
    :goto_0
    new-array v6, p1, [Landroid/util/Pair;

    .line 146
    .line 147
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_5
    move-object p4, v1

    .line 152
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    if-eqz p2, :cond_6

    .line 157
    .line 158
    invoke-static {p4, p2}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    goto :goto_1

    .line 163
    :cond_6
    move-object p2, v0

    .line 164
    :goto_1
    iput-object p2, v1, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 165
    .line 166
    const-string p2, "KEY_RECOMMENDATION_ID"

    .line 167
    .line 168
    invoke-static {p2, v4}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    invoke-static {p5, p3}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p3

    .line 176
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 177
    .line 178
    if-nez p3, :cond_7

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_7
    const-string p4, "FEATURED_CONTENT"

    .line 182
    .line 183
    invoke-virtual {p1, p4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-eqz p1, :cond_8

    .line 188
    .line 189
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->gridItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 190
    .line 191
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->v1()Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    const p4, 0x7f0a0788

    .line 196
    .line 197
    .line 198
    invoke-virtual {p1, p4, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->v1()Landroid/view/View;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    invoke-virtual {p1, p3, p0, p5, p2}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 210
    .line 211
    .line 212
    :cond_9
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    return-object p0
.end method
