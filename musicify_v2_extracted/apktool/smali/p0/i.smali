.class public final synthetic Lp0/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Z

.field public final synthetic c:LO0/i;

.field public final synthetic d:Lp0/r;


# direct methods
.method public synthetic constructor <init>(JZLO0/i;Lp0/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lp0/i;->a:J

    .line 5
    .line 6
    iput-boolean p3, p0, Lp0/i;->b:Z

    .line 7
    .line 8
    iput-object p4, p0, Lp0/i;->c:LO0/i;

    .line 9
    .line 10
    iput-object p5, p0, Lp0/i;->d:Lp0/r;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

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
    if-eqz p2, :cond_9

    .line 25
    .line 26
    iget-wide v0, p0, Lp0/i;->a:J

    .line 27
    .line 28
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    cmp-long p2, v0, v4

    .line 34
    .line 35
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 36
    .line 37
    iget-boolean v4, p0, Lp0/i;->b:Z

    .line 38
    .line 39
    iget-object v5, p0, Lp0/i;->c:LO0/i;

    .line 40
    .line 41
    iget-object p0, p0, Lp0/i;->d:Lp0/r;

    .line 42
    .line 43
    if-eqz p2, :cond_6

    .line 44
    .line 45
    const p2, 0x34c4c6

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 49
    .line 50
    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    sget-object p2, LS/e$a;->b:LS/e$a$b;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    sget-object p2, LS/e$a;->a:LS/e$a$a;

    .line 57
    .line 58
    :goto_1
    invoke-static {v0, v1}, LO1/h;->c(J)F

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    invoke-static {v0, v1}, LO1/h;->b(J)F

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    const/4 v8, 0x0

    .line 67
    const/4 v9, 0x0

    .line 68
    const/16 v10, 0xc

    .line 69
    .line 70
    invoke-static/range {v5 .. v10}, LS/f1;->m(LO0/i;FFFFI)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    sget-object v1, LO0/c$a;->j:LO0/e$b;

    .line 75
    .line 76
    invoke-static {p2, v1, p1, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-interface {p1}, Lz0/n;->m()J

    .line 81
    .line 82
    .line 83
    move-result-wide v5

    .line 84
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 97
    .line 98
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 102
    .line 103
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    if-eqz v6, :cond_5

    .line 108
    .line 109
    invoke-interface {p1}, Lz0/n;->G()V

    .line 110
    .line 111
    .line 112
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    if-eqz v6, :cond_2

    .line 117
    .line 118
    invoke-interface {p1, v5}, Lz0/n;->H(Loi/a;)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 123
    .line 124
    .line 125
    :goto_2
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 126
    .line 127
    invoke-static {p2, v5, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 131
    .line 132
    invoke-static {v3, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 140
    .line 141
    invoke-static {p1, p2, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 142
    .line 143
    .line 144
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 145
    .line 146
    invoke-static {p1, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 147
    .line 148
    .line 149
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 150
    .line 151
    invoke-static {v0, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 155
    .line 156
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    if-nez v0, :cond_3

    .line 165
    .line 166
    if-ne v1, v2, :cond_4

    .line 167
    .line 168
    :cond_3
    new-instance v1, LCk/F;

    .line 169
    .line 170
    const/4 v0, 0x7

    .line 171
    invoke-direct {v1, p0, v0}, LCk/F;-><init>(Ljava/lang/Object;I)V

    .line 172
    .line 173
    .line 174
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    :cond_4
    check-cast v1, Loi/a;

    .line 178
    .line 179
    const/4 p0, 0x6

    .line 180
    invoke-static {p2, v1, v4, p1, p0}, Lp0/j;->c(LO0/i;Loi/a;ZLz0/n;I)V

    .line 181
    .line 182
    .line 183
    invoke-interface {p1}, Lz0/n;->u()V

    .line 184
    .line 185
    .line 186
    invoke-interface {p1}, Lz0/n;->J()V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 191
    .line 192
    .line 193
    const/4 p0, 0x0

    .line 194
    throw p0

    .line 195
    :cond_6
    const p2, 0x42f938

    .line 196
    .line 197
    .line 198
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 199
    .line 200
    .line 201
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result p2

    .line 205
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    if-nez p2, :cond_7

    .line 210
    .line 211
    if-ne v0, v2, :cond_8

    .line 212
    .line 213
    :cond_7
    new-instance v0, LCk/G;

    .line 214
    .line 215
    const/16 p2, 0x9

    .line 216
    .line 217
    invoke-direct {v0, p0, p2}, LCk/G;-><init>(Ljava/lang/Object;I)V

    .line 218
    .line 219
    .line 220
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    :cond_8
    check-cast v0, Loi/a;

    .line 224
    .line 225
    invoke-static {v5, v0, v4, p1, v3}, Lp0/j;->c(LO0/i;Loi/a;ZLz0/n;I)V

    .line 226
    .line 227
    .line 228
    invoke-interface {p1}, Lz0/n;->J()V

    .line 229
    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_9
    invoke-interface {p1}, Lz0/n;->I()V

    .line 233
    .line 234
    .line 235
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 236
    .line 237
    return-object p0
.end method
