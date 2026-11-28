.class public final synthetic LF7/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LF7/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LF7/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LF7/l;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lz0/q0;

    .line 11
    .line 12
    invoke-interface {v2}, Lz0/q0;->a()F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_0
    sget p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->c:I

    .line 22
    .line 23
    new-instance p0, Lcom/apple/android/music/ui/modal/a;

    .line 24
    .line 25
    check-cast v2, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;

    .line 26
    .line 27
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    const v3, 0x7f140891

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object v0, v1

    .line 42
    :goto_0
    new-instance v3, LF7/p;

    .line 43
    .line 44
    const/4 v4, 0x7

    .line 45
    invoke-direct {v3, v2, v4}, LF7/p;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-direct {p0, v0, v1, v3}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, p0}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_1
    check-cast v2, Lp0/p0;

    .line 58
    .line 59
    invoke-virtual {v2}, Lp0/p0;->n()LE1/L;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    iget-object p0, p0, LE1/L;->a:Lz1/c;

    .line 64
    .line 65
    invoke-virtual {v2}, Lp0/p0;->n()LE1/L;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iget-object v3, v3, LE1/L;->a:Lz1/c;

    .line 70
    .line 71
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    const/4 v4, 0x0

    .line 78
    invoke-static {v4, v3}, LNj/u0;->d(II)J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    invoke-static {p0, v3, v4}, Lp0/p0;->e(Lz1/c;J)LE1/L;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    iget-object v3, v2, Lp0/p0;->c:Loi/l;

    .line 87
    .line 88
    invoke-interface {v3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    new-instance v3, Lz1/W;

    .line 92
    .line 93
    iget-wide v4, p0, LE1/L;->b:J

    .line 94
    .line 95
    invoke-direct {v3, v4, v5}, Lz1/W;-><init>(J)V

    .line 96
    .line 97
    .line 98
    iput-object v3, v2, Lp0/p0;->x:Lz1/W;

    .line 99
    .line 100
    iget-object p0, v2, Lp0/p0;->v:LE1/L;

    .line 101
    .line 102
    const/4 v3, 0x5

    .line 103
    invoke-static {p0, v1, v4, v5, v3}, LE1/L;->a(LE1/L;Lz1/c;JI)LE1/L;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    iput-object p0, v2, Lp0/p0;->v:LE1/L;

    .line 108
    .line 109
    invoke-virtual {v2, v0}, Lp0/p0;->h(Z)V

    .line 110
    .line 111
    .line 112
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object p0

    .line 115
    :pswitch_2
    check-cast v2, Lla/v0;

    .line 116
    .line 117
    iget-object p0, v2, Lla/v0;->j:Loi/a;

    .line 118
    .line 119
    if-eqz p0, :cond_1

    .line 120
    .line 121
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_3
    new-instance p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$b;

    .line 128
    .line 129
    check-cast v2, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 130
    .line 131
    iget-object v0, v2, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->c:Ljava/lang/String;

    .line 132
    .line 133
    iget-object v1, v2, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->d:Ljava/lang/String;

    .line 134
    .line 135
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    return-object p0

    .line 139
    :pswitch_4
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 140
    .line 141
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 146
    .line 147
    .line 148
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 149
    .line 150
    return-object p0

    .line 151
    :pswitch_5
    sget p0, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->b:I

    .line 152
    .line 153
    check-cast v2, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;

    .line 154
    .line 155
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->setEditMode(Z)V

    .line 160
    .line 161
    .line 162
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object p0

    .line 165
    :pswitch_6
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->h:I

    .line 166
    .line 167
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 168
    .line 169
    invoke-virtual {v2}, LYb/f;->dismissAlertDialog()V

    .line 170
    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0

    .line 175
    :pswitch_7
    check-cast v2, Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 176
    .line 177
    invoke-static {v2}, Lcom/apple/android/music/listennow/ListenNowViewModel;->d(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/H;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    return-object p0

    .line 182
    :pswitch_8
    check-cast v2, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;

    .line 183
    .line 184
    invoke-static {v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;->d(Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;)Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    return-object p0

    .line 189
    :pswitch_9
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 190
    .line 191
    check-cast v2, Lz0/r0;

    .line 192
    .line 193
    invoke-interface {v2}, Lz0/r0;->p()I

    .line 194
    .line 195
    .line 196
    move-result p0

    .line 197
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    return-object p0

    .line 202
    :pswitch_a
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 203
    .line 204
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 205
    .line 206
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getFirstTrackArtwork()Lz0/t0;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    check-cast p0, Ljava/lang/String;

    .line 219
    .line 220
    return-object p0

    .line 221
    :pswitch_b
    check-cast v2, Lb0/U0;

    .line 222
    .line 223
    invoke-virtual {v2}, Lb0/U0;->d()Lb0/O1;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    return-object p0

    .line 228
    :pswitch_c
    check-cast v2, LU0/d;

    .line 229
    .line 230
    return-object v2

    .line 231
    :pswitch_d
    check-cast v2, LO/a1;

    .line 232
    .line 233
    iget-boolean p0, v2, LO0/i$c;->H:Z

    .line 234
    .line 235
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    return-object p0

    .line 240
    :pswitch_e
    check-cast v2, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 241
    .line 242
    invoke-static {v2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->d(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    return-object p0

    .line 247
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
