.class public final Lw0/B2;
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
.field public final synthetic H:F

.field public final synthetic L:Loi/p;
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

.field public final synthetic M:Lw0/x2;

.field public final synthetic Q:LH0/h;

.field public final synthetic a:J

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lw0/n4;

.field public final synthetic d:Lw0/O2;

.field public final synthetic e:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LNj/G;

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:LO0/i;

.field public final synthetic j:F

.field public final synthetic k:Z

.field public final synthetic l:LV0/f0;

.field public final synthetic x:J

.field public final synthetic y:J


# direct methods
.method public constructor <init>(JLoi/a;Lw0/n4;Lw0/O2;LI/c;LNj/G;Loi/l;LO0/i;FZLV0/f0;JJFLoi/p;Lw0/x2;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lw0/B2;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lw0/B2;->b:Loi/a;

    .line 7
    .line 8
    iput-object p4, p0, Lw0/B2;->c:Lw0/n4;

    .line 9
    .line 10
    iput-object p5, p0, Lw0/B2;->d:Lw0/O2;

    .line 11
    .line 12
    iput-object p6, p0, Lw0/B2;->e:LI/c;

    .line 13
    .line 14
    iput-object p7, p0, Lw0/B2;->f:LNj/G;

    .line 15
    .line 16
    iput-object p8, p0, Lw0/B2;->g:Loi/l;

    .line 17
    .line 18
    iput-object p9, p0, Lw0/B2;->h:LO0/i;

    .line 19
    .line 20
    iput p10, p0, Lw0/B2;->j:F

    .line 21
    .line 22
    iput-boolean p11, p0, Lw0/B2;->k:Z

    .line 23
    .line 24
    iput-object p12, p0, Lw0/B2;->l:LV0/f0;

    .line 25
    .line 26
    iput-wide p13, p0, Lw0/B2;->x:J

    .line 27
    .line 28
    move-wide p1, p15

    .line 29
    iput-wide p1, p0, Lw0/B2;->y:J

    .line 30
    .line 31
    move/from16 p1, p17

    .line 32
    .line 33
    iput p1, p0, Lw0/B2;->H:F

    .line 34
    .line 35
    move-object/from16 p1, p18

    .line 36
    .line 37
    iput-object p1, p0, Lw0/B2;->L:Loi/p;

    .line 38
    .line 39
    move-object/from16 p1, p19

    .line 40
    .line 41
    iput-object p1, p0, Lw0/B2;->M:Lw0/x2;

    .line 42
    .line 43
    move-object/from16 p1, p20

    .line 44
    .line 45
    iput-object p1, p0, Lw0/B2;->Q:LH0/h;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    check-cast v6, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v2, v1, 0x3

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x2

    .line 19
    const/4 v5, 0x1

    .line 20
    if-eq v2, v4, :cond_0

    .line 21
    .line 22
    move v2, v5

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v2, v3

    .line 25
    :goto_0
    and-int/2addr v1, v5

    .line 26
    invoke-interface {v6, v1, v2}, Lz0/n;->s(IZ)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_7

    .line 31
    .line 32
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const/high16 v2, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {v1, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sget-object v2, Lp1/G0;->a:Lp1/G0$a;

    .line 41
    .line 42
    new-instance v4, LK/o;

    .line 43
    .line 44
    const/4 v7, 0x2

    .line 45
    invoke-direct {v4, v7}, LK/o;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-static {v1, v2, v4}, LS/A1;->a(LO0/i;Lp1/G0$a;Loi/l;)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 57
    .line 58
    if-ne v2, v4, :cond_1

    .line 59
    .line 60
    new-instance v2, LX/c;

    .line 61
    .line 62
    const/4 v4, 0x5

    .line 63
    invoke-direct {v2, v4}, LX/c;-><init>(I)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    check-cast v2, Loi/l;

    .line 70
    .line 71
    invoke-static {v1, v3, v2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 76
    .line 77
    invoke-static {v2, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v6}, Lz0/n;->K()I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    invoke-static {v1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 94
    .line 95
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 99
    .line 100
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 101
    .line 102
    .line 103
    move-result-object v9

    .line 104
    if-eqz v9, :cond_6

    .line 105
    .line 106
    invoke-interface {v6}, Lz0/n;->G()V

    .line 107
    .line 108
    .line 109
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 110
    .line 111
    .line 112
    move-result v9

    .line 113
    if-eqz v9, :cond_2

    .line 114
    .line 115
    invoke-interface {v6, v8}, Lz0/n;->H(Loi/a;)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_2
    invoke-interface {v6}, Lz0/n;->r()V

    .line 120
    .line 121
    .line 122
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 123
    .line 124
    invoke-static {v2, v8, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 128
    .line 129
    invoke-static {v7, v2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 133
    .line 134
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 135
    .line 136
    .line 137
    move-result v7

    .line 138
    if-nez v7, :cond_3

    .line 139
    .line 140
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    if-nez v7, :cond_4

    .line 153
    .line 154
    :cond_3
    invoke-static {v4, v6, v4, v2}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 155
    .line 156
    .line 157
    :cond_4
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 158
    .line 159
    invoke-static {v1, v2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 160
    .line 161
    .line 162
    iget-object v8, v0, Lw0/B2;->c:Lw0/n4;

    .line 163
    .line 164
    iget-object v1, v8, Lw0/n4;->d:Lx0/v;

    .line 165
    .line 166
    iget-object v1, v1, Lx0/v;->h:Lz0/M;

    .line 167
    .line 168
    invoke-virtual {v1}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    check-cast v1, Lw0/o4;

    .line 173
    .line 174
    sget-object v2, Lw0/o4;->Hidden:Lw0/o4;

    .line 175
    .line 176
    if-eq v1, v2, :cond_5

    .line 177
    .line 178
    move v4, v5

    .line 179
    goto :goto_2

    .line 180
    :cond_5
    move v4, v3

    .line 181
    :goto_2
    iget-object v1, v0, Lw0/B2;->d:Lw0/O2;

    .line 182
    .line 183
    iget-boolean v5, v1, Lw0/O2;->c:Z

    .line 184
    .line 185
    iget-wide v1, v0, Lw0/B2;->a:J

    .line 186
    .line 187
    iget-object v3, v0, Lw0/B2;->b:Loi/a;

    .line 188
    .line 189
    const/4 v7, 0x0

    .line 190
    invoke-static/range {v1 .. v7}, Lw0/N2;->c(JLoi/a;ZZLz0/n;I)V

    .line 191
    .line 192
    .line 193
    move-object v2, v3

    .line 194
    move-object/from16 v17, v6

    .line 195
    .line 196
    iget-object v1, v0, Lw0/B2;->Q:LH0/h;

    .line 197
    .line 198
    iget-object v14, v0, Lw0/B2;->L:Loi/p;

    .line 199
    .line 200
    iget-object v15, v0, Lw0/B2;->M:Lw0/x2;

    .line 201
    .line 202
    iget-object v3, v0, Lw0/B2;->e:LI/c;

    .line 203
    .line 204
    move-object/from16 v16, v1

    .line 205
    .line 206
    iget-object v1, v0, Lw0/B2;->f:LNj/G;

    .line 207
    .line 208
    move-object v4, v3

    .line 209
    iget-object v3, v0, Lw0/B2;->g:Loi/l;

    .line 210
    .line 211
    move-object v5, v4

    .line 212
    iget-object v4, v0, Lw0/B2;->h:LO0/i;

    .line 213
    .line 214
    iget v6, v0, Lw0/B2;->j:F

    .line 215
    .line 216
    iget-boolean v7, v0, Lw0/B2;->k:Z

    .line 217
    .line 218
    move-object v9, v5

    .line 219
    move-object v5, v8

    .line 220
    iget-object v8, v0, Lw0/B2;->l:LV0/f0;

    .line 221
    .line 222
    move-object v11, v9

    .line 223
    iget-wide v9, v0, Lw0/B2;->x:J

    .line 224
    .line 225
    move-object v13, v11

    .line 226
    iget-wide v11, v0, Lw0/B2;->y:J

    .line 227
    .line 228
    iget v0, v0, Lw0/B2;->H:F

    .line 229
    .line 230
    const/16 v18, 0x46

    .line 231
    .line 232
    move-object/from16 v19, v13

    .line 233
    .line 234
    move v13, v0

    .line 235
    move-object/from16 v0, v19

    .line 236
    .line 237
    invoke-static/range {v0 .. v18}, Lw0/N2;->b(LI/c;LNj/G;Loi/a;Loi/l;LO0/i;Lw0/n4;FZLV0/f0;JJFLoi/p;Loi/p;LH0/h;Lz0/n;I)V

    .line 238
    .line 239
    .line 240
    invoke-interface/range {v17 .. v17}, Lz0/n;->u()V

    .line 241
    .line 242
    .line 243
    goto :goto_3

    .line 244
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 245
    .line 246
    .line 247
    const/4 v0, 0x0

    .line 248
    throw v0

    .line 249
    :cond_7
    move-object/from16 v17, v6

    .line 250
    .line 251
    invoke-interface/range {v17 .. v17}, Lz0/n;->I()V

    .line 252
    .line 253
    .line 254
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 255
    .line 256
    return-object v0
.end method
