.class public final LSb/M4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Loi/l;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, LSb/M4;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, LSb/M4;->b:Loi/l;

    .line 7
    .line 8
    iput-boolean p3, p0, LSb/M4;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    const p1, 0x7f07050d

    .line 30
    .line 31
    .line 32
    invoke-static {v5, p1}, LE1/M;->f(Lz0/n;I)F

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    const/4 v8, 0x0

    .line 37
    const/16 v11, 0xe

    .line 38
    .line 39
    const/4 v9, 0x0

    .line 40
    const/4 v10, 0x0

    .line 41
    invoke-static/range {v6 .. v11}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const p2, 0x32e5b3e

    .line 46
    .line 47
    .line 48
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 56
    .line 57
    if-ne p2, v12, :cond_2

    .line 58
    .line 59
    new-instance p2, LO/d;

    .line 60
    .line 61
    const/4 v0, 0x3

    .line 62
    invoke-direct {p2, v0}, LO/d;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v5, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    check-cast p2, Loi/l;

    .line 69
    .line 70
    invoke-interface {v5}, Lz0/n;->J()V

    .line 71
    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    invoke-static {p1, v0, p2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    sget-object p2, LO0/c$a;->a:LO0/e;

    .line 79
    .line 80
    invoke-static {p2, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-interface {v5}, Lz0/n;->m()J

    .line 85
    .line 86
    .line 87
    move-result-wide v1

    .line 88
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-static {p1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 106
    .line 107
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    if-eqz v4, :cond_7

    .line 112
    .line 113
    invoke-interface {v5}, Lz0/n;->G()V

    .line 114
    .line 115
    .line 116
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    if-eqz v4, :cond_3

    .line 121
    .line 122
    invoke-interface {v5, v3}, Lz0/n;->H(Loi/a;)V

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_3
    invoke-interface {v5}, Lz0/n;->r()V

    .line 127
    .line 128
    .line 129
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 130
    .line 131
    invoke-static {p2, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 132
    .line 133
    .line 134
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 135
    .line 136
    invoke-static {v2, p2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 144
    .line 145
    invoke-static {v5, p2, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 146
    .line 147
    .line 148
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 149
    .line 150
    invoke-static {v5, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 151
    .line 152
    .line 153
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 154
    .line 155
    invoke-static {p1, p2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 156
    .line 157
    .line 158
    const-string p1, "preference_switch"

    .line 159
    .line 160
    invoke-static {v6, p1, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    const p2, 0x394ef43b

    .line 165
    .line 166
    .line 167
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    if-ne p2, v12, :cond_4

    .line 175
    .line 176
    new-instance p2, LK/D;

    .line 177
    .line 178
    const/4 v1, 0x2

    .line 179
    invoke-direct {p2, v1}, LK/D;-><init>(I)V

    .line 180
    .line 181
    .line 182
    invoke-interface {v5, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :cond_4
    check-cast p2, Loi/l;

    .line 186
    .line 187
    invoke-interface {v5}, Lz0/n;->J()V

    .line 188
    .line 189
    .line 190
    invoke-static {p1, v0, p2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    sget-wide v0, LV0/y;->e:J

    .line 195
    .line 196
    sget-object p2, LRb/n;->d:Lz0/E1;

    .line 197
    .line 198
    invoke-interface {v5, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    check-cast v2, Lbc/a;

    .line 203
    .line 204
    iget-wide v2, v2, Lbc/a;->J:J

    .line 205
    .line 206
    invoke-interface {v5, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    check-cast p2, Lbc/a;

    .line 211
    .line 212
    iget-wide v6, p2, Lbc/a;->w:J

    .line 213
    .line 214
    sget-wide v8, LV0/y;->h:J

    .line 215
    .line 216
    const v11, 0xff8c

    .line 217
    .line 218
    .line 219
    move-object v10, v5

    .line 220
    move-wide v4, v0

    .line 221
    invoke-static/range {v0 .. v11}, Lw0/q5;->a(JJJJJLz0/n;I)Lw0/p5;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    const p2, 0x394f05ad

    .line 226
    .line 227
    .line 228
    invoke-interface {v10, p2}, Lz0/n;->P(I)V

    .line 229
    .line 230
    .line 231
    iget-object p2, p0, LSb/M4;->b:Loi/l;

    .line 232
    .line 233
    invoke-interface {v10, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    if-nez v0, :cond_5

    .line 242
    .line 243
    if-ne v1, v12, :cond_6

    .line 244
    .line 245
    :cond_5
    new-instance v1, LK/F;

    .line 246
    .line 247
    const/4 v0, 0x1

    .line 248
    invoke-direct {v1, p2, v0}, LK/F;-><init>(Ljava/lang/Object;I)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v10, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    :cond_6
    check-cast v1, Loi/l;

    .line 255
    .line 256
    invoke-interface {v10}, Lz0/n;->J()V

    .line 257
    .line 258
    .line 259
    const/4 v6, 0x0

    .line 260
    const/16 v7, 0x48

    .line 261
    .line 262
    iget-boolean v0, p0, LSb/M4;->a:Z

    .line 263
    .line 264
    iget-boolean v3, p0, LSb/M4;->c:Z

    .line 265
    .line 266
    move-object v2, p1

    .line 267
    move-object v5, v10

    .line 268
    invoke-static/range {v0 .. v7}, Lw0/t5;->a(ZLoi/l;LO0/i;ZLw0/p5;Lz0/n;II)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v10}, Lz0/n;->u()V

    .line 272
    .line 273
    .line 274
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 275
    .line 276
    return-object p0

    .line 277
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 278
    .line 279
    .line 280
    const/4 p0, 0x0

    .line 281
    throw p0
.end method
