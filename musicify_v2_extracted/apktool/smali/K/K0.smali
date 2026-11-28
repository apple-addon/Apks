.class public final synthetic LK/K0;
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
    iput p2, p0, LK/K0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/K0;->b:Ljava/lang/Object;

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
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LK/K0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LK/K0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lla/v0;

    .line 11
    .line 12
    iget-object p0, v2, Lla/v0;->h:Loi/a;

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    check-cast v2, LN8/d;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    sget-object p0, Lk7/f;->a:Ljava/lang/String;

    .line 27
    .line 28
    new-instance p0, LN8/c$b;

    .line 29
    .line 30
    invoke-direct {p0}, LN8/c$b;-><init>()V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lk7/f;->a:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v0, p0, LN8/c$b;->a:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v0, p0, LN8/c$b;->h:Ljava/lang/String;

    .line 38
    .line 39
    const-string v0, "bubbleTip"

    .line 40
    .line 41
    iput-object v0, p0, LN8/c$b;->b:Ljava/lang/String;

    .line 42
    .line 43
    const/4 v0, -0x1

    .line 44
    iput v0, p0, LN8/c$b;->d:I

    .line 45
    .line 46
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    invoke-virtual {p0, v0, v1}, LN8/c$b;->b(J)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, LN8/c$b;->a()LN8/c;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string v0, "0"

    .line 58
    .line 59
    invoke-virtual {v2, p0, v0}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_1
    sget p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 66
    .line 67
    check-cast v2, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->updatePullToRefreshState(Z)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->onRefresh()V

    .line 81
    .line 82
    .line 83
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0

    .line 86
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 87
    .line 88
    move-object v3, v2

    .line 89
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    new-instance v6, Landroid/os/Bundle;

    .line 95
    .line 96
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-static {v6}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 100
    .line 101
    .line 102
    sget-object p0, Ll8/a;->CONCERN_TYPE_PLAYLIST_EDIT:Ll8/a;

    .line 103
    .line 104
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    const-string v0, "concern_type"

    .line 109
    .line 110
    invoke-virtual {v6, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getSessionId()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    const-string v0, "sessionID"

    .line 122
    .line 123
    invoke-virtual {v6, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getRevisionId()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    const-string v0, "revisionID"

    .line 135
    .line 136
    invoke-virtual {v6, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-static {v3}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    const v5, 0x7f0a0944

    .line 144
    .line 145
    .line 146
    const/16 v9, 0xc

    .line 147
    .line 148
    const/4 v7, 0x0

    .line 149
    const/4 v8, 0x0

    .line 150
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 154
    .line 155
    .line 156
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->REPORT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 157
    .line 158
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 159
    .line 160
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->getMetricPageId()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    const/4 v8, 0x0

    .line 165
    const/4 v9, 0x0

    .line 166
    const-string v6, "contextualAction"

    .line 167
    .line 168
    const/16 v10, 0x1e8

    .line 169
    .line 170
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 171
    .line 172
    .line 173
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 174
    .line 175
    return-object p0

    .line 176
    :pswitch_3
    check-cast v2, Ldb/b;

    .line 177
    .line 178
    iget-object p0, v2, Ldb/b;->a:Ljava/lang/String;

    .line 179
    .line 180
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0

    .line 185
    :pswitch_4
    sget-object p0, Ldk/c$b;->a:Ldk/c$b;

    .line 186
    .line 187
    new-array v0, v0, [Ldk/e;

    .line 188
    .line 189
    new-instance v1, LSb/F5;

    .line 190
    .line 191
    check-cast v2, Lbk/g;

    .line 192
    .line 193
    const/4 v3, 0x3

    .line 194
    invoke-direct {v1, v2, v3}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 195
    .line 196
    .line 197
    const-string v2, "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject"

    .line 198
    .line 199
    invoke-static {v2, p0, v0, v1}, Ldk/h;->c(Ljava/lang/String;Ldk/i;[Ldk/e;Loi/l;)Ldk/f;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    return-object p0

    .line 204
    :pswitch_5
    check-cast v2, Lb0/J1;

    .line 205
    .line 206
    iget-object p0, v2, Lb0/J1;->a:Lz0/z0;

    .line 207
    .line 208
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 209
    .line 210
    .line 211
    move-result p0

    .line 212
    iget-object v2, v2, Lb0/J1;->b:Lz0/z0;

    .line 213
    .line 214
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    cmpg-float p0, p0, v2

    .line 219
    .line 220
    if-gez p0, :cond_2

    .line 221
    .line 222
    move v0, v1

    .line 223
    :cond_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    return-object p0

    .line 228
    :pswitch_6
    check-cast v2, LK/M0;

    .line 229
    .line 230
    invoke-virtual {v2}, LK/M0;->t2()V

    .line 231
    .line 232
    .line 233
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 234
    .line 235
    return-object p0

    .line 236
    nop

    .line 237
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
