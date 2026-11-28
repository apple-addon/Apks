.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/u;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/u;->a:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/u;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v2, "requireActivity(...)"

    .line 23
    .line 24
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->onCancelSubClicked(Landroid/app/Activity;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void

    .line 31
    :pswitch_0
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/u;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lcom/apple/android/music/player/A;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/player/A;->w()V

    .line 36
    .line 37
    .line 38
    const v2, 0x7f0a0735

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.player.KaraokeLyricsAdapter.BindingViewHolder"

    .line 46
    .line 47
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    check-cast v2, Lcom/apple/android/music/player/A$a;

    .line 51
    .line 52
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    const/4 v4, -0x1

    .line 57
    if-ne v3, v4, :cond_1

    .line 58
    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :cond_1
    const/4 v4, 0x1

    .line 62
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/player/A;->F(IZ)I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    iget-object v5, v0, Lcom/apple/android/music/player/A;->p:Lcom/apple/android/music/ttml/j;

    .line 67
    .line 68
    const/4 v6, 0x0

    .line 69
    if-eqz v5, :cond_2

    .line 70
    .line 71
    invoke-virtual {v5, v3}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    if-eqz v5, :cond_2

    .line 76
    .line 77
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    goto :goto_0

    .line 82
    :cond_2
    move-object v5, v6

    .line 83
    :goto_0
    iget-object v7, v0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 84
    .line 85
    if-eqz v7, :cond_3

    .line 86
    .line 87
    invoke-virtual {v7, v3}, Lcom/apple/android/music/player/fragment/K;->a(I)V

    .line 88
    .line 89
    .line 90
    :cond_3
    if-eqz v5, :cond_7

    .line 91
    .line 92
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    iput-object v3, v0, Lcom/apple/android/music/player/A;->u:Ljava/lang/Integer;

    .line 101
    .line 102
    iget-object v3, v0, Lcom/apple/android/music/player/A;->t:Ljava/util/LinkedHashSet;

    .line 103
    .line 104
    invoke-interface {v3}, Ljava/util/Set;->clear()V

    .line 105
    .line 106
    .line 107
    iget-object v7, v0, Lcom/apple/android/music/player/A;->r:Ljava/util/TreeSet;

    .line 108
    .line 109
    invoke-interface {v3, v7}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 113
    .line 114
    .line 115
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    int-to-long v7, v3

    .line 120
    iget-object v3, v0, Lcom/apple/android/music/player/A;->l:Lcom/apple/android/music/player/e1;

    .line 121
    .line 122
    invoke-virtual {v3, v7, v8, v4}, Lcom/apple/android/music/player/e1;->H0(JZ)V

    .line 123
    .line 124
    .line 125
    invoke-static {}, Lcom/apple/android/music/player/A;->q0()Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-nez v4, :cond_4

    .line 130
    .line 131
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    invoke-virtual {v0, v2, v4}, Lcom/apple/android/music/player/A;->u0(Lcom/apple/android/music/player/A$a;I)V

    .line 136
    .line 137
    .line 138
    :cond_4
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    instance-of v2, v1, LN8/q;

    .line 143
    .line 144
    if-eqz v2, :cond_7

    .line 145
    .line 146
    move-object v2, v1

    .line 147
    check-cast v2, LN8/q;

    .line 148
    .line 149
    instance-of v4, v1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 150
    .line 151
    if-eqz v4, :cond_5

    .line 152
    .line 153
    check-cast v1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 154
    .line 155
    invoke-virtual {v1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    if-nez v2, :cond_5

    .line 160
    .line 161
    new-instance v2, LN8/b;

    .line 162
    .line 163
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 164
    .line 165
    .line 166
    :cond_5
    new-instance v7, LN8/e;

    .line 167
    .line 168
    iget-object v0, v0, Lcom/apple/android/music/player/A;->o:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 169
    .line 170
    if-eqz v0, :cond_6

    .line 171
    .line 172
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    if-eqz v0, :cond_6

    .line 177
    .line 178
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLanguage()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    :cond_6
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 183
    .line 184
    const-string v1, "LyricsSyllable"

    .line 185
    .line 186
    invoke-direct {v7, v1, v6, v0, v2}, LN8/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LN8/q;)V

    .line 187
    .line 188
    .line 189
    const-string v0, "kind"

    .line 190
    .line 191
    const-string v1, "song"

    .line 192
    .line 193
    invoke-static {v0, v1}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 194
    .line 195
    .line 196
    move-result-object v13

    .line 197
    sget-object v8, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->lyricLine:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 198
    .line 199
    sget-object v9, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SEEK:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 200
    .line 201
    invoke-virtual {v5}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v10

    .line 209
    iget-object v0, v3, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 210
    .line 211
    iget-boolean v0, v0, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 212
    .line 213
    iget-object v0, v7, LN8/e;->d:Ljava/lang/String;

    .line 214
    .line 215
    const-string v1, "NowPlaying"

    .line 216
    .line 217
    invoke-static {v1, v0}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 218
    .line 219
    .line 220
    move-result-object v16

    .line 221
    const/4 v14, 0x0

    .line 222
    const-string v15, "button"

    .line 223
    .line 224
    const/4 v11, 0x0

    .line 225
    const/4 v12, 0x0

    .line 226
    invoke-static/range {v7 .. v16}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 227
    .line 228
    .line 229
    :cond_7
    :goto_1
    return-void

    .line 230
    :pswitch_1
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/u;->b:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 233
    .line 234
    invoke-static {v0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->h(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Landroid/view/View;)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    nop

    .line 239
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
