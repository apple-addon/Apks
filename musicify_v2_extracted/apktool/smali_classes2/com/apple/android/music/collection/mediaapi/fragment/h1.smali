.class public final Lcom/apple/android/music/collection/mediaapi/fragment/h1;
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
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic b:Z

.field public final synthetic c:I

.field public final synthetic d:Lz0/r0;

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lcom/apple/android/music/ui/modal/Y0;

.field public final synthetic g:Lz0/r0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;ZILz0/r0;Lz0/t0;Lcom/apple/android/music/ui/modal/Y0;Lz0/r0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;",
            "ZI",
            "Lz0/r0;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/android/music/ui/modal/Y0;",
            "Lz0/r0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->b:Z

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->d:Lz0/r0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->f:Lcom/apple/android/music/ui/modal/Y0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->g:Lz0/r0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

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
    const-string p3, "$this$CustomBottomSheet"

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_2

    .line 34
    .line 35
    :cond_1
    :goto_0
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isAnthemEnabled()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_8

    .line 48
    .line 49
    iget-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->b:Z

    .line 50
    .line 51
    if-eqz p2, :cond_8

    .line 52
    .line 53
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->e:Lz0/t0;

    .line 54
    .line 55
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    check-cast p2, Ljava/lang/Boolean;

    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-nez p2, :cond_8

    .line 66
    .line 67
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 68
    .line 69
    iget p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->c:I

    .line 70
    .line 71
    invoke-static {v5, p3}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->d:Lz0/r0;

    .line 76
    .line 77
    invoke-interface {v0}, Lz0/r0;->p()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-static {v5, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    sub-float/2addr p3, v0

    .line 86
    const/4 v0, 0x0

    .line 87
    const/4 v1, 0x1

    .line 88
    invoke-static {p2, v0, p3, v1}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    sget-object v0, LS/e;->c:LS/e$l;

    .line 93
    .line 94
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    .line 95
    .line 96
    const/4 v2, 0x0

    .line 97
    invoke-static {v0, v1, v5, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-interface {v5}, Lz0/n;->m()J

    .line 102
    .line 103
    .line 104
    move-result-wide v1

    .line 105
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-static {p3, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 114
    .line 115
    .line 116
    move-result-object p3

    .line 117
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 123
    .line 124
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    if-eqz v4, :cond_7

    .line 129
    .line 130
    invoke-interface {v5}, Lz0/n;->G()V

    .line 131
    .line 132
    .line 133
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-eqz v4, :cond_2

    .line 138
    .line 139
    invoke-interface {v5, v3}, Lz0/n;->H(Loi/a;)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_2
    invoke-interface {v5}, Lz0/n;->r()V

    .line 144
    .line 145
    .line 146
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 147
    .line 148
    invoke-static {v0, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 149
    .line 150
    .line 151
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 152
    .line 153
    invoke-static {v2, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 161
    .line 162
    invoke-static {v5, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 163
    .line 164
    .line 165
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 166
    .line 167
    invoke-static {v5, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 168
    .line 169
    .line 170
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 171
    .line 172
    invoke-static {p3, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 173
    .line 174
    .line 175
    const/high16 p3, 0x3f800000    # 1.0f

    .line 176
    .line 177
    invoke-static {p2, p3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->y1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    invoke-static {p1, p2, v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->x1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;Lz0/n;)Lq7/j;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->f:Lcom/apple/android/music/ui/modal/Y0;

    .line 190
    .line 191
    const p3, 0x2488a196

    .line 192
    .line 193
    .line 194
    invoke-interface {v5, p3}, Lz0/n;->P(I)V

    .line 195
    .line 196
    .line 197
    invoke-interface {v5, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result p3

    .line 201
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 206
    .line 207
    if-nez p3, :cond_3

    .line 208
    .line 209
    if-ne v1, v8, :cond_4

    .line 210
    .line 211
    :cond_3
    new-instance v1, LGj/l;

    .line 212
    .line 213
    const/4 p3, 0x2

    .line 214
    invoke-direct {v1, p1, p3}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 215
    .line 216
    .line 217
    invoke-interface {v5, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    :cond_4
    check-cast v1, Loi/l;

    .line 221
    .line 222
    const p1, 0x24891a17

    .line 223
    .line 224
    .line 225
    invoke-static {v5, p1}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h1;->g:Lz0/r0;

    .line 230
    .line 231
    if-ne p1, v8, :cond_5

    .line 232
    .line 233
    new-instance p1, LU5/V;

    .line 234
    .line 235
    const/4 p3, 0x3

    .line 236
    invoke-direct {p1, p0, p3}, LU5/V;-><init>(Ljava/lang/Object;I)V

    .line 237
    .line 238
    .line 239
    invoke-interface {v5, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    :cond_5
    move-object v4, p1

    .line 243
    check-cast v4, Loi/l;

    .line 244
    .line 245
    invoke-interface {v5}, Lz0/n;->J()V

    .line 246
    .line 247
    .line 248
    const/16 v6, 0x6006

    .line 249
    .line 250
    const/4 v7, 0x0

    .line 251
    iget-object v2, p2, Lcom/apple/android/music/ui/modal/Y0;->a:Lxh/Q;

    .line 252
    .line 253
    invoke-static/range {v0 .. v7}, Lw7/i;->a(LO0/i;Loi/l;Lxh/Q;Lq7/j;Loi/l;Lz0/n;II)V

    .line 254
    .line 255
    .line 256
    invoke-interface {v5}, Lz0/n;->u()V

    .line 257
    .line 258
    .line 259
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 260
    .line 261
    const p2, 0x7d82a17d

    .line 262
    .line 263
    .line 264
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 265
    .line 266
    .line 267
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    if-ne p2, v8, :cond_6

    .line 272
    .line 273
    new-instance p2, LBa/a0;

    .line 274
    .line 275
    const/4 p3, 0x5

    .line 276
    invoke-direct {p2, p0, p3}, LBa/a0;-><init>(Ljava/lang/Object;I)V

    .line 277
    .line 278
    .line 279
    invoke-interface {v5, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    :cond_6
    check-cast p2, Loi/l;

    .line 283
    .line 284
    invoke-interface {v5}, Lz0/n;->J()V

    .line 285
    .line 286
    .line 287
    invoke-static {p1, p2, v5}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 288
    .line 289
    .line 290
    goto :goto_2

    .line 291
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 292
    .line 293
    .line 294
    const/4 p0, 0x0

    .line 295
    throw p0

    .line 296
    :cond_8
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 297
    .line 298
    return-object p0
.end method
