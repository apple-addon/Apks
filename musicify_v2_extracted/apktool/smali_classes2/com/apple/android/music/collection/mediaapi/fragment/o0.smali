.class public final Lcom/apple/android/music/collection/mediaapi/fragment/o0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

.field public final synthetic b:I

.field public final synthetic c:LNj/G;

.field public final synthetic d:LX/d;

.field public final synthetic e:Ln7/a$a;

.field public final synthetic f:Z

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;ILNj/G;LX/d;Ln7/a$a;ZLoi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->c:LNj/G;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->d:LX/d;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->e:Ln7/a$a;

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->g:Loi/l;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$Card"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_1

    .line 34
    .line 35
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 36
    .line 37
    const p2, -0x5a12c050

    .line 38
    .line 39
    .line 40
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 48
    .line 49
    if-ne p2, p3, :cond_2

    .line 50
    .line 51
    new-instance p2, LI/c1;

    .line 52
    .line 53
    const/4 v0, 0x4

    .line 54
    invoke-direct {p2, v0}, LI/c1;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v4, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    check-cast p2, Loi/l;

    .line 61
    .line 62
    invoke-interface {v4}, Lz0/n;->J()V

    .line 63
    .line 64
    .line 65
    invoke-static {p1, p2}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 70
    .line 71
    iget v0, p2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->c:F

    .line 72
    .line 73
    invoke-static {p1, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iget v0, p2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->c:F

    .line 78
    .line 79
    invoke-static {p1, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    sget-wide v0, LV0/y;->h:J

    .line 84
    .line 85
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    .line 86
    .line 87
    invoke-static {p1, v0, v1, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    const p1, -0x5a12ad69

    .line 92
    .line 93
    .line 94
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 95
    .line 96
    .line 97
    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->b:I

    .line 98
    .line 99
    invoke-interface {v4, p1}, Lz0/n;->e(I)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->c:LNj/G;

    .line 104
    .line 105
    invoke-interface {v4, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    or-int/2addr v0, v2

    .line 110
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->d:LX/d;

    .line 111
    .line 112
    invoke-interface {v4, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    or-int/2addr v0, v3

    .line 117
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    if-nez v0, :cond_3

    .line 122
    .line 123
    if-ne v3, p3, :cond_4

    .line 124
    .line 125
    :cond_3
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/l0;

    .line 126
    .line 127
    invoke-direct {v3, p1, v1, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/l0;-><init>(ILNj/G;LX/d;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v4, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_4
    move-object v9, v3

    .line 134
    check-cast v9, Loi/a;

    .line 135
    .line 136
    invoke-interface {v4}, Lz0/n;->J()V

    .line 137
    .line 138
    .line 139
    const/4 v7, 0x0

    .line 140
    const/16 v10, 0xf

    .line 141
    .line 142
    const/4 v6, 0x0

    .line 143
    const/4 v8, 0x0

    .line 144
    invoke-static/range {v5 .. v10}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->e:Ln7/a$a;

    .line 149
    .line 150
    iget-object p1, v1, Ln7/a$a;->i:Ljava/util/List;

    .line 151
    .line 152
    if-eqz p1, :cond_7

    .line 153
    .line 154
    const p0, 0x17c141c6

    .line 155
    .line 156
    .line 157
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isPlaylistCollaborator()Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    const p0, -0x5a126917

    .line 169
    .line 170
    .line 171
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 172
    .line 173
    .line 174
    invoke-interface {v4, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result p0

    .line 178
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    if-nez p0, :cond_5

    .line 183
    .line 184
    if-ne p1, p3, :cond_6

    .line 185
    .line 186
    :cond_5
    new-instance p1, LBa/K;

    .line 187
    .line 188
    const/4 p0, 0x2

    .line 189
    invoke-direct {p1, p2, p0}, LBa/K;-><init>(Ljava/lang/Object;I)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v4, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_6
    move-object v3, p1

    .line 196
    check-cast v3, Loi/a;

    .line 197
    .line 198
    invoke-interface {v4}, Lz0/n;->J()V

    .line 199
    .line 200
    .line 201
    const/4 v5, 0x0

    .line 202
    invoke-static/range {v0 .. v5}, Lw7/i0;->a(LO0/i;Ln7/a$a;ZLoi/a;Lz0/n;I)V

    .line 203
    .line 204
    .line 205
    invoke-interface {v4}, Lz0/n;->J()V

    .line 206
    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_7
    const p1, 0x17c66ffe

    .line 210
    .line 211
    .line 212
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getTitleToShow()LQj/x0;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    invoke-static {p1, v4}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    move-object v2, p1

    .line 232
    check-cast v2, Ljava/lang/String;

    .line 233
    .line 234
    const p1, -0x5a123652

    .line 235
    .line 236
    .line 237
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 238
    .line 239
    .line 240
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->g:Loi/l;

    .line 241
    .line 242
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result p2

    .line 246
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    if-nez p2, :cond_8

    .line 251
    .line 252
    if-ne v3, p3, :cond_9

    .line 253
    .line 254
    :cond_8
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/m0;

    .line 255
    .line 256
    const/4 p2, 0x0

    .line 257
    invoke-direct {v3, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/m0;-><init>(Ljava/lang/Object;I)V

    .line 258
    .line 259
    .line 260
    invoke-interface {v4, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_9
    check-cast v3, Loi/l;

    .line 264
    .line 265
    invoke-interface {v4}, Lz0/n;->J()V

    .line 266
    .line 267
    .line 268
    const/4 v7, 0x0

    .line 269
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/o0;->f:Z

    .line 270
    .line 271
    const/4 v5, 0x0

    .line 272
    move-object v6, v4

    .line 273
    move-object v4, v3

    .line 274
    move v3, p0

    .line 275
    invoke-static/range {v0 .. v7}, Lw7/c0;->a(LO0/i;Ln7/a$a;Ljava/lang/String;ZLoi/l;Loi/a;Lz0/n;I)V

    .line 276
    .line 277
    .line 278
    move-object v4, v6

    .line 279
    invoke-interface {v4}, Lz0/n;->J()V

    .line 280
    .line 281
    .line 282
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 283
    .line 284
    return-object p0
.end method
