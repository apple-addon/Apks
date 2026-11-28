.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/U0;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/U0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/U0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/U0;->c:Ljava/lang/Object;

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
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/U0;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/U0;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/U0;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v2, "declineFollowRequests rejected for "

    .line 22
    .line 23
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast v1, Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, " httpStatusCode="

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :pswitch_0
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 45
    .line 46
    check-cast v2, Lz0/t0;

    .line 47
    .line 48
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, LQ7/e;

    .line 53
    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    iget-object p0, p0, LQ7/e;->g:Loi/a;

    .line 57
    .line 58
    if-eqz p0, :cond_1

    .line 59
    .line 60
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_1
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 64
    .line 65
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 66
    .line 67
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, LQ7/e;

    .line 72
    .line 73
    if-eqz p0, :cond_2

    .line 74
    .line 75
    iget-object v0, p0, LQ7/e;->j:Ljava/lang/String;

    .line 76
    .line 77
    :cond_2
    move-object v7, v0

    .line 78
    move-object v3, v1

    .line 79
    check-cast v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    const/4 v9, 0x0

    .line 85
    const/16 v13, 0x200

    .line 86
    .line 87
    const-string v6, "GetStarted"

    .line 88
    .line 89
    const/4 v8, 0x0

    .line 90
    const/4 v10, 0x0

    .line 91
    const-string v11, "mli_start"

    .line 92
    .line 93
    const/4 v12, 0x0

    .line 94
    invoke-static/range {v3 .. v13}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 95
    .line 96
    .line 97
    iget-object p0, v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->g:Landroidx/lifecycle/d0;

    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    check-cast p0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->dismissBanner()V

    .line 106
    .line 107
    .line 108
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0

    .line 111
    :pswitch_1
    sget p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 112
    .line 113
    check-cast v2, Lz0/t0;

    .line 114
    .line 115
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    check-cast p0, Ljava/util/List;

    .line 120
    .line 121
    check-cast p0, Ljava/lang/Iterable;

    .line 122
    .line 123
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    const/4 v3, 0x0

    .line 128
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-eqz v4, :cond_4

    .line 133
    .line 134
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    add-int/lit8 v5, v3, 0x1

    .line 139
    .line 140
    if-ltz v3, :cond_3

    .line 141
    .line 142
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 143
    .line 144
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move v3, v5

    .line 151
    goto :goto_0

    .line 152
    :cond_3
    invoke-static {}, Lbi/o;->z()V

    .line 153
    .line 154
    .line 155
    throw v0

    .line 156
    :cond_4
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 157
    .line 158
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    check-cast v0, Ljava/util/List;

    .line 167
    .line 168
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->cacheNewItemPositions(Ljava/util/List;)V

    .line 169
    .line 170
    .line 171
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object p0

    .line 174
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 175
    .line 176
    move-object v3, v1

    .line 177
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 178
    .line 179
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    const v0, 0x7f0b008a

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    sget-object v0, LTa/s;->a:LTa/s;

    .line 191
    .line 192
    int-to-long v4, p0

    .line 193
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    check-cast v2, LNj/G;

    .line 197
    .line 198
    invoke-static {v2, v4, v5}, LTa/s;->g(LNj/G;J)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    invoke-virtual {v3}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    const-string v1, "requireContext(...)"

    .line 210
    .line 211
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->goToEditCoverFragment(Landroid/content/Context;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 218
    .line 219
    .line 220
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->EDIT_COVER:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 221
    .line 222
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 223
    .line 224
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->getMetricPageId()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v7

    .line 228
    const/4 v8, 0x0

    .line 229
    const/4 v9, 0x0

    .line 230
    const-string v6, "contextualAction"

    .line 231
    .line 232
    const/16 v10, 0x1e8

    .line 233
    .line 234
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 235
    .line 236
    .line 237
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 238
    .line 239
    return-object p0

    .line 240
    nop

    .line 241
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
