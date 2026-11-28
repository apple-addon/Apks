.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/J1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J1;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J1;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J1;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    check-cast v2, Lcom/apple/android/music/replayinapp/b;

    .line 18
    .line 19
    check-cast v2, Lcom/apple/android/music/replayinapp/b$d;

    .line 20
    .line 21
    iget-object p1, v2, Lcom/apple/android/music/replayinapp/b$d;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast v1, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, "-"

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :pswitch_0
    check-cast p1, Loi/a;

    .line 55
    .line 56
    new-instance p0, Lb9/m;

    .line 57
    .line 58
    const/16 v0, 0x9

    .line 59
    .line 60
    invoke-direct {p0, p1, v0}, Lb9/m;-><init>(Ljava/lang/Object;I)V

    .line 61
    .line 62
    .line 63
    new-instance p1, LO/X0;

    .line 64
    .line 65
    check-cast v2, LO1/c;

    .line 66
    .line 67
    check-cast v1, Lz0/t0;

    .line 68
    .line 69
    const/4 v0, 0x4

    .line 70
    invoke-direct {p1, v2, v0, v1}, LO/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    sget-object v0, LK/N0;->a:Lw1/K;

    .line 74
    .line 75
    sget-object v0, LK/e1;->a:LK/e1;

    .line 76
    .line 77
    new-instance v1, LK/J0;

    .line 78
    .line 79
    invoke-direct {v1, p0, p1, v0}, LK/J0;-><init>(Lb9/m;LO/X0;LK/c1;)V

    .line 80
    .line 81
    .line 82
    return-object v1

    .line 83
    :pswitch_1
    check-cast v1, Ljava/lang/String;

    .line 84
    .line 85
    check-cast p1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;

    .line 86
    .line 87
    check-cast v2, Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {v2, v1, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->c(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 95
    .line 96
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 97
    .line 98
    iget-object p0, v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 99
    .line 100
    check-cast v1, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 101
    .line 102
    if-ne v1, p0, :cond_1

    .line 103
    .line 104
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    const/4 p1, 0x1

    .line 112
    if-eq p0, p1, :cond_0

    .line 113
    .line 114
    const/4 p1, 0x6

    .line 115
    if-eq p0, p1, :cond_0

    .line 116
    .line 117
    const/16 p1, 0x72

    .line 118
    .line 119
    if-eq p0, p1, :cond_0

    .line 120
    .line 121
    const/16 p1, 0x73

    .line 122
    .line 123
    if-eq p0, p1, :cond_0

    .line 124
    .line 125
    packed-switch p0, :pswitch_data_1

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_0
    :pswitch_3
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->setLoading(Z)V

    .line 134
    .line 135
    .line 136
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    :goto_1
    return-object p0

    .line 142
    :pswitch_4
    check-cast p1, Lz0/S;

    .line 143
    .line 144
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 145
    .line 146
    const-string p0, "$this$DisposableEffect"

    .line 147
    .line 148
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 152
    .line 153
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->O1()Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    check-cast v1, Lz0/t0;

    .line 158
    .line 159
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 164
    .line 165
    if-eqz p0, :cond_5

    .line 166
    .line 167
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->O1()Z

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    if-nez p0, :cond_2

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_2
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c:Landroid/view/View;

    .line 175
    .line 176
    const/4 p1, 0x0

    .line 177
    const-string v1, "collaborationToolbarTooltipViewLayout"

    .line 178
    .line 179
    if-eqz p0, :cond_4

    .line 180
    .line 181
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 182
    .line 183
    .line 184
    move-result p0

    .line 185
    if-eqz p0, :cond_5

    .line 186
    .line 187
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c:Landroid/view/View;

    .line 188
    .line 189
    if-eqz p0, :cond_3

    .line 190
    .line 191
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 192
    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p1

    .line 199
    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw p1

    .line 203
    :cond_5
    :goto_2
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/U1;

    .line 204
    .line 205
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 206
    .line 207
    .line 208
    return-object p0

    .line 209
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    :pswitch_data_1
    .packed-switch 0x6e
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method
