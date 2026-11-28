.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/s0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->a:I

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->d:Ljava/lang/Object;

    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Lz0/t0;LN8/q;Loi/l;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->c:Ljava/lang/Object;

    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->e:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->c:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->b:Ljava/lang/Object;

    .line 12
    .line 13
    iget v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->a:I

    .line 14
    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    check-cast v6, Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    move-object v7, v5

    .line 25
    check-cast v7, LN8/q;

    .line 26
    .line 27
    if-le v0, v2, :cond_1

    .line 28
    .line 29
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    check-cast v4, Lz0/t0;

    .line 32
    .line 33
    invoke-interface {v4, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sget-object v8, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 37
    .line 38
    sget-object v9, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ACTION_SHEET:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 39
    .line 40
    invoke-static {v6}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Ticket;

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Ticket;->getVendor()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :cond_0
    move-object v11, v1

    .line 53
    const/4 v15, 0x0

    .line 54
    const/16 v16, 0x0

    .line 55
    .line 56
    const-string v10, "GetTickets"

    .line 57
    .line 58
    const/4 v12, 0x0

    .line 59
    const/4 v13, 0x0

    .line 60
    const/4 v14, 0x0

    .line 61
    const/16 v17, 0x3e0

    .line 62
    .line 63
    invoke-static/range {v7 .. v17}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_1
    invoke-static {v6}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Ticket;

    .line 72
    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Ticket;->getUrl()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    move-object v0, v1

    .line 81
    :goto_0
    if-eqz v0, :cond_3

    .line 82
    .line 83
    check-cast v3, Loi/l;

    .line 84
    .line 85
    invoke-interface {v3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    :cond_3
    sget-object v8, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 89
    .line 90
    sget-object v9, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ACTION_SHEET:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 91
    .line 92
    invoke-static {v6}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Ticket;

    .line 97
    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Ticket;->getVendor()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    move-object v10, v0

    .line 105
    goto :goto_1

    .line 106
    :cond_4
    move-object v10, v1

    .line 107
    :goto_1
    invoke-static {v6}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Ticket;

    .line 112
    .line 113
    if-eqz v0, :cond_5

    .line 114
    .line 115
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Ticket;->getVendor()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    :cond_5
    move-object v11, v1

    .line 120
    const/4 v15, 0x0

    .line 121
    const/16 v16, 0x0

    .line 122
    .line 123
    const/4 v12, 0x0

    .line 124
    const/4 v13, 0x0

    .line 125
    const/4 v14, 0x0

    .line 126
    const/16 v17, 0x3e0

    .line 127
    .line 128
    invoke-static/range {v7 .. v17}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 129
    .line 130
    .line 131
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object v0

    .line 134
    :pswitch_0
    sget-object v0, Lcom/apple/android/music/library2/J;->t:Lcom/apple/android/music/library2/J$a;

    .line 135
    .line 136
    new-instance v0, LCk/C;

    .line 137
    .line 138
    check-cast v6, Lcom/apple/android/music/library2/J;

    .line 139
    .line 140
    const/4 v1, 0x4

    .line 141
    invoke-direct {v0, v6, v1}, LCk/C;-><init>(Ljava/lang/Object;I)V

    .line 142
    .line 143
    .line 144
    check-cast v4, Ljava/lang/String;

    .line 145
    .line 146
    check-cast v3, Ljava/lang/String;

    .line 147
    .line 148
    check-cast v5, Ljava/lang/String;

    .line 149
    .line 150
    invoke-interface {v6, v5, v4, v3, v0}, Lcom/apple/android/music/library2/J;->showResponseErrorPage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 151
    .line 152
    .line 153
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object v0

    .line 156
    :pswitch_1
    check-cast v6, Lp1/a1;

    .line 157
    .line 158
    if-eqz v6, :cond_6

    .line 159
    .line 160
    invoke-interface {v6}, Lp1/a1;->b()V

    .line 161
    .line 162
    .line 163
    :cond_6
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 164
    .line 165
    check-cast v5, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 166
    .line 167
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getCurrentCoverIndex()I

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-nez v0, :cond_a

    .line 176
    .line 177
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getArtworkCovers()LQj/x0;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    check-cast v0, Ljava/util/List;

    .line 190
    .line 191
    if-eqz v0, :cond_9

    .line 192
    .line 193
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    if-le v6, v2, :cond_9

    .line 198
    .line 199
    const/4 v6, 0x0

    .line 200
    invoke-static {v6, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    check-cast v0, Ln7/a$a;

    .line 205
    .line 206
    if-eqz v0, :cond_7

    .line 207
    .line 208
    iget-object v0, v0, Ln7/a$a;->i:Ljava/util/List;

    .line 209
    .line 210
    if-eqz v0, :cond_7

    .line 211
    .line 212
    invoke-static {v6, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Ljava/lang/String;

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_7
    move-object v0, v1

    .line 220
    :goto_3
    if-eqz v0, :cond_8

    .line 221
    .line 222
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    if-nez v0, :cond_9

    .line 227
    .line 228
    :cond_8
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {v0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setCoverSelected(I)V

    .line 233
    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_9
    check-cast v3, Lz0/t0;

    .line 237
    .line 238
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    check-cast v0, Ljava/lang/String;

    .line 243
    .line 244
    check-cast v4, Lz0/t0;

    .line 245
    .line 246
    invoke-static {v5, v1, v0, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->w1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Ljava/lang/String;Ljava/lang/String;Lz0/t0;)V

    .line 247
    .line 248
    .line 249
    :cond_a
    :goto_4
    iget-object v0, v5, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->a:Lz0/C0;

    .line 250
    .line 251
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 252
    .line 253
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 257
    .line 258
    return-object v0

    .line 259
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
