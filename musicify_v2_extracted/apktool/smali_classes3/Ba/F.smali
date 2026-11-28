.class public final synthetic LBa/F;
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
    iput p2, p0, LBa/F;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/F;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LBa/F;->c:Ljava/lang/Object;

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
    .locals 9

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LBa/F;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LBa/F;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LBa/F;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 13
    .line 14
    check-cast v2, Lcom/apple/android/music/player2/FullScreenVideoActivity$c$a;

    .line 15
    .line 16
    invoke-virtual {v3, v2}, Le/i;->a(Lw2/a;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 23
    .line 24
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-interface {p0}, LJ9/a;->B()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    const/4 v0, 0x1

    .line 41
    if-ne p0, v0, :cond_0

    .line 42
    .line 43
    check-cast v2, Lz0/t0;

    .line 44
    .line 45
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->onBackPressed()Z

    .line 52
    .line 53
    .line 54
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_1
    new-instance p0, Lcom/apple/android/music/browse/m$a;

    .line 58
    .line 59
    check-cast v2, Lw0/n4;

    .line 60
    .line 61
    invoke-direct {p0, v2, v1}, Lcom/apple/android/music/browse/m$a;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    check-cast v3, LNj/G;

    .line 65
    .line 66
    invoke-static {v3, v1, v1, p0, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    new-instance v0, Lcom/apple/android/music/browse/l;

    .line 71
    .line 72
    const/4 v1, 0x0

    .line 73
    invoke-direct {v0, v2, v1}, Lcom/apple/android/music/browse/l;-><init>(Lw0/n4;I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :pswitch_2
    check-cast v3, Loi/l;

    .line 82
    .line 83
    check-cast v2, Lcom/apple/android/music/icloud2/model/a$c;

    .line 84
    .line 85
    invoke-static {v3, v2}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->b(Loi/l;Lcom/apple/android/music/icloud2/model/a$c;)Lkotlin/Unit;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :pswitch_3
    new-instance p0, LW/v0;

    .line 91
    .line 92
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 93
    .line 94
    check-cast v2, LL0/l;

    .line 95
    .line 96
    check-cast v3, LL0/n;

    .line 97
    .line 98
    invoke-direct {p0, v3, v0, v2}, LW/v0;-><init>(LL0/n;Ljava/util/Map;LL0/l;)V

    .line 99
    .line 100
    .line 101
    return-object p0

    .line 102
    :pswitch_4
    check-cast v3, LCk/t;

    .line 103
    .line 104
    iget-object p0, v3, LCk/t;->a:LCk/K;

    .line 105
    .line 106
    invoke-virtual {p0}, LCk/K;->d()LCk/l;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    if-eqz v3, :cond_1

    .line 111
    .line 112
    invoke-interface {v3}, LCk/l;->d()J

    .line 113
    .line 114
    .line 115
    move-result-wide v3

    .line 116
    new-instance v5, LO1/j;

    .line 117
    .line 118
    invoke-direct {v5, v3, v4}, LO1/j;-><init>(J)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_1
    move-object v5, v1

    .line 123
    :goto_1
    invoke-virtual {p0}, LCk/K;->d()LCk/l;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    if-eqz v3, :cond_2

    .line 128
    .line 129
    invoke-interface {v3}, LCk/l;->getIndex()I

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    goto :goto_2

    .line 138
    :cond_2
    move-object v3, v1

    .line 139
    :goto_2
    iget-object v4, p0, LCk/K;->k:Lz0/C0;

    .line 140
    .line 141
    if-eqz v3, :cond_3

    .line 142
    .line 143
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    iget-object v6, p0, LCk/K;->s:Lz0/C0;

    .line 148
    .line 149
    invoke-virtual {v6, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, LCk/K;->e()J

    .line 153
    .line 154
    .line 155
    new-instance v3, LCk/U;

    .line 156
    .line 157
    invoke-direct {v3, p0, v1}, LCk/U;-><init>(LCk/K;Lkotlin/coroutines/Continuation;)V

    .line 158
    .line 159
    .line 160
    iget-object v6, p0, LCk/K;->b:LNj/G;

    .line 161
    .line 162
    invoke-static {v6, v1, v1, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 163
    .line 164
    .line 165
    :cond_3
    new-instance v3, LU0/c;

    .line 166
    .line 167
    const-wide/16 v6, 0x0

    .line 168
    .line 169
    invoke-direct {v3, v6, v7}, LU0/c;-><init>(J)V

    .line 170
    .line 171
    .line 172
    iget-object v8, p0, LCk/K;->m:Lz0/C0;

    .line 173
    .line 174
    invoke-virtual {v8, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    if-eqz v5, :cond_4

    .line 181
    .line 182
    iget-wide v6, v5, LO1/j;->a:J

    .line 183
    .line 184
    :cond_4
    new-instance v3, LO1/j;

    .line 185
    .line 186
    invoke-direct {v3, v6, v7}, LO1/j;-><init>(J)V

    .line 187
    .line 188
    .line 189
    iget-object v4, p0, LCk/K;->n:Lz0/C0;

    .line 190
    .line 191
    invoke-virtual {v4, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    iget-object v3, p0, LCk/K;->f:LCk/u0;

    .line 195
    .line 196
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    new-instance v4, LCk/y0;

    .line 200
    .line 201
    invoke-direct {v4, v3, v1}, LCk/y0;-><init>(LCk/u0;Lkotlin/coroutines/Continuation;)V

    .line 202
    .line 203
    .line 204
    iget-object v3, v3, LCk/u0;->b:LNj/G;

    .line 205
    .line 206
    invoke-static {v3, v1, v1, v4, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 207
    .line 208
    .line 209
    iget-object v0, p0, LCk/K;->o:Lz0/C0;

    .line 210
    .line 211
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    iget-object p0, p0, LCk/K;->p:Lz0/C0;

    .line 215
    .line 216
    invoke-virtual {p0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    check-cast v2, Loi/a;

    .line 220
    .line 221
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 225
    .line 226
    return-object p0

    .line 227
    :pswitch_5
    check-cast v3, LBa/C$d;

    .line 228
    .line 229
    iget-object p0, v3, LBa/C$d;->e:Loi/a;

    .line 230
    .line 231
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 235
    .line 236
    check-cast v2, Lz0/t0;

    .line 237
    .line 238
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 242
    .line 243
    return-object p0

    .line 244
    nop

    .line 245
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
