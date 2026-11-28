.class public final Lw0/M2;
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
.field public final synthetic a:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "LS/t1;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lw0/n4;

.field public final synthetic d:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LH0/h;

.field public final synthetic f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:LNj/G;

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(Loi/p;LI/c;Lw0/n4;Loi/p;LH0/h;Loi/a;LNj/G;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/M2;->a:Loi/p;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/M2;->b:LI/c;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/M2;->c:Lw0/n4;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/M2;->d:Loi/p;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/M2;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/M2;->f:Loi/a;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/M2;->g:LNj/G;

    .line 17
    .line 18
    iput-boolean p8, p0, Lw0/M2;->h:Z

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    move v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v3

    .line 19
    :goto_0
    and-int/2addr p2, v2

    .line 20
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-eqz p2, :cond_8

    .line 25
    .line 26
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    const/high16 v0, 0x3f800000    # 1.0f

    .line 29
    .line 30
    invoke-static {p2, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lw0/M2;->a:Loi/p;

    .line 39
    .line 40
    invoke-interface {v1, p1, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, LS/t1;

    .line 45
    .line 46
    invoke-static {p2, v0}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    iget-object v0, p0, Lw0/M2;->b:LI/c;

    .line 51
    .line 52
    invoke-interface {p1, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    if-nez v1, :cond_1

    .line 61
    .line 62
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 63
    .line 64
    if-ne v4, v1, :cond_2

    .line 65
    .line 66
    :cond_1
    new-instance v4, LSb/p5;

    .line 67
    .line 68
    const/16 v1, 0x8

    .line 69
    .line 70
    invoke-direct {v4, v0, v1}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    check-cast v4, Loi/l;

    .line 77
    .line 78
    invoke-static {p2, v4}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    new-instance v0, Lbb/a;

    .line 83
    .line 84
    iget-object v5, p0, Lw0/M2;->c:Lw0/n4;

    .line 85
    .line 86
    const/4 v1, 0x6

    .line 87
    invoke-direct {v0, v5, v1}, Lbb/a;-><init>(Ljava/lang/Object;I)V

    .line 88
    .line 89
    .line 90
    invoke-static {p2, v0}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    sget-object v0, LS/e;->c:LS/e$l;

    .line 95
    .line 96
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    .line 97
    .line 98
    invoke-static {v0, v1, p1, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-interface {p1}, Lz0/n;->K()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 115
    .line 116
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 120
    .line 121
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    if-eqz v6, :cond_7

    .line 126
    .line 127
    invoke-interface {p1}, Lz0/n;->G()V

    .line 128
    .line 129
    .line 130
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-eqz v6, :cond_3

    .line 135
    .line 136
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 141
    .line 142
    .line 143
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 144
    .line 145
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 149
    .line 150
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 151
    .line 152
    .line 153
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 154
    .line 155
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-nez v3, :cond_4

    .line 160
    .line 161
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    if-nez v3, :cond_5

    .line 174
    .line 175
    :cond_4
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 176
    .line 177
    .line 178
    :cond_5
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 179
    .line 180
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 181
    .line 182
    .line 183
    sget-object p2, LS/B;->a:LS/B;

    .line 184
    .line 185
    iget-object v12, p0, Lw0/M2;->d:Loi/p;

    .line 186
    .line 187
    if-eqz v12, :cond_6

    .line 188
    .line 189
    const v0, 0x50a4256d

    .line 190
    .line 191
    .line 192
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 193
    .line 194
    .line 195
    const v0, 0x7f140668

    .line 196
    .line 197
    .line 198
    invoke-static {p1, v0}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v11

    .line 202
    const v0, 0x7f140669

    .line 203
    .line 204
    .line 205
    invoke-static {p1, v0}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v9

    .line 209
    const v0, 0x7f14066b

    .line 210
    .line 211
    .line 212
    invoke-static {p1, v0}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v10

    .line 216
    new-instance v4, Lw0/L2;

    .line 217
    .line 218
    iget-object v6, p0, Lw0/M2;->f:Loi/a;

    .line 219
    .line 220
    iget-object v7, p0, Lw0/M2;->g:LNj/G;

    .line 221
    .line 222
    iget-boolean v8, p0, Lw0/M2;->h:Z

    .line 223
    .line 224
    invoke-direct/range {v4 .. v12}, Lw0/L2;-><init>(Lw0/n4;Loi/a;LNj/G;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/p;)V

    .line 225
    .line 226
    .line 227
    const v0, 0x773d37a4

    .line 228
    .line 229
    .line 230
    invoke-static {v0, v2, v4, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    const/16 v1, 0x36

    .line 235
    .line 236
    invoke-static {v0, p1, v1}, Lw0/k4;->a(LH0/h;Lz0/n;I)V

    .line 237
    .line 238
    .line 239
    invoke-interface {p1}, Lz0/n;->J()V

    .line 240
    .line 241
    .line 242
    goto :goto_2

    .line 243
    :cond_6
    const v0, 0x50d311ed

    .line 244
    .line 245
    .line 246
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 247
    .line 248
    .line 249
    invoke-interface {p1}, Lz0/n;->J()V

    .line 250
    .line 251
    .line 252
    :goto_2
    const/4 v0, 0x6

    .line 253
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    iget-object p0, p0, Lw0/M2;->e:LH0/h;

    .line 258
    .line 259
    invoke-virtual {p0, p2, p1, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    invoke-interface {p1}, Lz0/n;->u()V

    .line 263
    .line 264
    .line 265
    goto :goto_3

    .line 266
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 267
    .line 268
    .line 269
    const/4 p0, 0x0

    .line 270
    throw p0

    .line 271
    :cond_8
    invoke-interface {p1}, Lz0/n;->I()V

    .line 272
    .line 273
    .line 274
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 275
    .line 276
    return-object p0
.end method
