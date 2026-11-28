.class public final LSb/B2;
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

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LSb/B2;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, LSb/B2;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    move-object/from16 v0, p2

    .line 5
    .line 6
    check-cast v0, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    and-int/lit8 v0, v0, 0x3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_2

    .line 28
    .line 29
    :cond_1
    :goto_0
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 30
    .line 31
    const v0, 0x7f07050d

    .line 32
    .line 33
    .line 34
    invoke-static {v4, v0}, LE1/M;->f(Lz0/n;I)F

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    const/4 v7, 0x0

    .line 39
    const/16 v10, 0xe

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v9, 0x0

    .line 43
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const v1, 0x3da01ef0

    .line 48
    .line 49
    .line 50
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 58
    .line 59
    if-ne v1, v2, :cond_2

    .line 60
    .line 61
    new-instance v1, LCk/J;

    .line 62
    .line 63
    const/4 v3, 0x3

    .line 64
    invoke-direct {v1, v3}, LCk/J;-><init>(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    check-cast v1, Loi/l;

    .line 71
    .line 72
    invoke-interface {v4}, Lz0/n;->J()V

    .line 73
    .line 74
    .line 75
    const/4 v3, 0x0

    .line 76
    invoke-static {v0, v3, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 81
    .line 82
    invoke-static {v1, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-interface {v4}, Lz0/n;->m()J

    .line 87
    .line 88
    .line 89
    move-result-wide v6

    .line 90
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    invoke-static {v0, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 103
    .line 104
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 108
    .line 109
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    if-eqz v9, :cond_5

    .line 114
    .line 115
    invoke-interface {v4}, Lz0/n;->G()V

    .line 116
    .line 117
    .line 118
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    if-eqz v9, :cond_3

    .line 123
    .line 124
    invoke-interface {v4, v8}, Lz0/n;->H(Loi/a;)V

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_3
    invoke-interface {v4}, Lz0/n;->r()V

    .line 129
    .line 130
    .line 131
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 132
    .line 133
    invoke-static {v1, v8, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 134
    .line 135
    .line 136
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 137
    .line 138
    invoke-static {v7, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 146
    .line 147
    invoke-static {v4, v1, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 148
    .line 149
    .line 150
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 151
    .line 152
    invoke-static {v4, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 153
    .line 154
    .line 155
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 156
    .line 157
    invoke-static {v0, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 158
    .line 159
    .line 160
    const-string v0, "preference_radio_button"

    .line 161
    .line 162
    invoke-static {v5, v0, v4}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    const v1, -0xf417d02

    .line 167
    .line 168
    .line 169
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 170
    .line 171
    .line 172
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    if-ne v1, v2, :cond_4

    .line 177
    .line 178
    new-instance v1, LSb/A2;

    .line 179
    .line 180
    const/4 v2, 0x0

    .line 181
    invoke-direct {v1, v2}, LSb/A2;-><init>(I)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_4
    check-cast v1, Loi/l;

    .line 188
    .line 189
    invoke-interface {v4}, Lz0/n;->J()V

    .line 190
    .line 191
    .line 192
    invoke-static {v0, v3, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    new-instance v3, Lw0/x3;

    .line 197
    .line 198
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 199
    .line 200
    invoke-interface {v4, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    check-cast v2, Lbc/a;

    .line 205
    .line 206
    iget-wide v6, v2, Lbc/a;->J:J

    .line 207
    .line 208
    invoke-interface {v4, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    check-cast v2, Lbc/a;

    .line 213
    .line 214
    iget-wide v8, v2, Lbc/a;->w:J

    .line 215
    .line 216
    invoke-interface {v4, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    check-cast v2, Lbc/a;

    .line 221
    .line 222
    iget-wide v10, v2, Lbc/a;->w:J

    .line 223
    .line 224
    invoke-interface {v4, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Lbc/a;

    .line 229
    .line 230
    iget-wide v12, v0, Lbc/a;->w:J

    .line 231
    .line 232
    move-object v5, v3

    .line 233
    invoke-direct/range {v5 .. v13}, Lw0/x3;-><init>(JJJJ)V

    .line 234
    .line 235
    .line 236
    move-object v3, v5

    .line 237
    const/16 v5, 0x30

    .line 238
    .line 239
    const/16 v6, 0x20

    .line 240
    .line 241
    iget-boolean v0, p0, LSb/B2;->a:Z

    .line 242
    .line 243
    iget-boolean v2, p0, LSb/B2;->b:Z

    .line 244
    .line 245
    invoke-static/range {v0 .. v6}, Lw0/z3;->a(ZLO0/i;ZLw0/x3;Lz0/n;II)V

    .line 246
    .line 247
    .line 248
    invoke-interface {v4}, Lz0/n;->u()V

    .line 249
    .line 250
    .line 251
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 252
    .line 253
    return-object p0

    .line 254
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 255
    .line 256
    .line 257
    const/4 p0, 0x0

    .line 258
    throw p0
.end method
