.class public final LSb/L1;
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
.field public final synthetic a:F

.field public final synthetic b:LH0/h;


# direct methods
.method public constructor <init>(FLH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/L1;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LSb/L1;->b:LH0/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    :goto_0
    const p2, 0x3efa4fa5

    .line 27
    .line 28
    .line 29
    iget v0, p0, LSb/L1;->a:F

    .line 30
    .line 31
    mul-float/2addr p2, v0

    .line 32
    new-instance v1, Lg8/a;

    .line 33
    .line 34
    const-wide v2, 0x100000000L

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    invoke-static {v2, v3, p2}, LO1/q;->p(JF)J

    .line 40
    .line 41
    .line 42
    move-result-wide v2

    .line 43
    const v4, 0x7f09002b

    .line 44
    .line 45
    .line 46
    const/16 v5, 0x18

    .line 47
    .line 48
    const-wide/16 v6, 0x0

    .line 49
    .line 50
    invoke-direct/range {v1 .. v7}, Lg8/a;-><init>(JIIJ)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, p1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 58
    .line 59
    invoke-interface {p1, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Lbc/a;

    .line 64
    .line 65
    iget-wide v2, v2, Lbc/a;->O:J

    .line 66
    .line 67
    new-instance v4, LV0/y;

    .line 68
    .line 69
    invoke-direct {v4, v2, v3}, LV0/y;-><init>(J)V

    .line 70
    .line 71
    .line 72
    invoke-interface {p1, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lbc/a;

    .line 77
    .line 78
    iget-wide v1, v1, Lbc/a;->N:J

    .line 79
    .line 80
    new-instance v3, LV0/y;

    .line 81
    .line 82
    invoke-direct {v3, v1, v2}, LV0/y;-><init>(J)V

    .line 83
    .line 84
    .line 85
    filled-new-array {v4, v3}, [LV0/y;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 94
    .line 95
    invoke-static {v2, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const/high16 v2, 0x3f800000    # 1.0f

    .line 100
    .line 101
    const/4 v3, 0x0

    .line 102
    invoke-static {v0, v2, v3}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    sget-object v2, La0/h;->a:La0/g;

    .line 107
    .line 108
    invoke-static {v0, v2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    sget-wide v4, LV0/y;->h:J

    .line 113
    .line 114
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    .line 115
    .line 116
    invoke-static {v0, v4, v5, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    const v2, 0x537e8b92

    .line 121
    .line 122
    .line 123
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 124
    .line 125
    .line 126
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    if-nez v2, :cond_2

    .line 135
    .line 136
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 137
    .line 138
    if-ne v4, v2, :cond_3

    .line 139
    .line 140
    :cond_2
    new-instance v4, LSb/J1;

    .line 141
    .line 142
    const/4 v2, 0x0

    .line 143
    invoke-direct {v4, v1, v2}, LSb/J1;-><init>(Ljava/util/List;I)V

    .line 144
    .line 145
    .line 146
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_3
    check-cast v4, Loi/l;

    .line 150
    .line 151
    invoke-interface {p1}, Lz0/n;->J()V

    .line 152
    .line 153
    .line 154
    invoke-static {v0, v4}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    sget-object v1, LO0/c$a;->e:LO0/e;

    .line 159
    .line 160
    invoke-static {v1, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-interface {p1}, Lz0/n;->m()J

    .line 165
    .line 166
    .line 167
    move-result-wide v4

    .line 168
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 181
    .line 182
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 186
    .line 187
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    if-eqz v6, :cond_5

    .line 192
    .line 193
    invoke-interface {p1}, Lz0/n;->G()V

    .line 194
    .line 195
    .line 196
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    if-eqz v6, :cond_4

    .line 201
    .line 202
    invoke-interface {p1, v5}, Lz0/n;->H(Loi/a;)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_4
    invoke-interface {p1}, Lz0/n;->r()V

    .line 207
    .line 208
    .line 209
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 210
    .line 211
    invoke-static {v1, v5, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 212
    .line 213
    .line 214
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 215
    .line 216
    invoke-static {v4, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 217
    .line 218
    .line 219
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 224
    .line 225
    invoke-static {p1, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 226
    .line 227
    .line 228
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 229
    .line 230
    invoke-static {p1, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 231
    .line 232
    .line 233
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 234
    .line 235
    invoke-static {v0, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    iget-object p0, p0, LSb/L1;->b:LH0/h;

    .line 243
    .line 244
    invoke-virtual {p0, p2, p1, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    invoke-interface {p1}, Lz0/n;->u()V

    .line 248
    .line 249
    .line 250
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 251
    .line 252
    return-object p0

    .line 253
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 254
    .line 255
    .line 256
    const/4 p0, 0x0

    .line 257
    throw p0
.end method
