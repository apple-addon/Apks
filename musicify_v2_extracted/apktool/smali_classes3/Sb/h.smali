.class public final LSb/h;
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
.field public final synthetic a:J

.field public final synthetic b:LH0/h;


# direct methods
.method public constructor <init>(JLH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LSb/h;->a:J

    .line 5
    .line 6
    iput-object p3, p0, LSb/h;->b:LH0/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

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
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    const/high16 v0, 0x3f800000    # 1.0f

    .line 29
    .line 30
    invoke-static {p2, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget-object v1, La0/h;->a:La0/g;

    .line 35
    .line 36
    invoke-static {v0, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v1, -0x21550950

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    iget-wide v1, p0, LSb/h;->a:J

    .line 47
    .line 48
    invoke-interface {p1, v1, v2}, Lz0/n;->f(J)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-nez v3, :cond_2

    .line 57
    .line 58
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 59
    .line 60
    if-ne v4, v3, :cond_3

    .line 61
    .line 62
    :cond_2
    new-instance v4, LSb/g;

    .line 63
    .line 64
    invoke-direct {v4, v1, v2}, LSb/g;-><init>(J)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    check-cast v4, Loi/l;

    .line 71
    .line 72
    invoke-interface {p1}, Lz0/n;->J()V

    .line 73
    .line 74
    .line 75
    invoke-static {v0, v4}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    invoke-static {v1, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-interface {p1}, Lz0/n;->m()J

    .line 87
    .line 88
    .line 89
    move-result-wide v3

    .line 90
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 103
    .line 104
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 108
    .line 109
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    const/4 v7, 0x0

    .line 114
    if-eqz v6, :cond_7

    .line 115
    .line 116
    invoke-interface {p1}, Lz0/n;->G()V

    .line 117
    .line 118
    .line 119
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    if-eqz v6, :cond_4

    .line 124
    .line 125
    invoke-interface {p1, v5}, Lz0/n;->H(Loi/a;)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_4
    invoke-interface {p1}, Lz0/n;->r()V

    .line 130
    .line 131
    .line 132
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 133
    .line 134
    invoke-static {v1, v6, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 138
    .line 139
    invoke-static {v4, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 140
    .line 141
    .line 142
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 147
    .line 148
    invoke-static {p1, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 149
    .line 150
    .line 151
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 152
    .line 153
    invoke-static {p1, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 154
    .line 155
    .line 156
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 157
    .line 158
    invoke-static {v0, v8, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    sget-object v0, LS/q;->a:LS/q;

    .line 162
    .line 163
    sget-object v9, LO0/c$a;->e:LO0/e;

    .line 164
    .line 165
    invoke-virtual {v0, p2, v9}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-static {v9, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-interface {p1}, Lz0/n;->m()J

    .line 174
    .line 175
    .line 176
    move-result-wide v9

    .line 177
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    if-eqz v11, :cond_6

    .line 194
    .line 195
    invoke-interface {p1}, Lz0/n;->G()V

    .line 196
    .line 197
    .line 198
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 199
    .line 200
    .line 201
    move-result v7

    .line 202
    if-eqz v7, :cond_5

    .line 203
    .line 204
    invoke-interface {p1, v5}, Lz0/n;->H(Loi/a;)V

    .line 205
    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_5
    invoke-interface {p1}, Lz0/n;->r()V

    .line 209
    .line 210
    .line 211
    :goto_2
    invoke-static {v0, v6, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 212
    .line 213
    .line 214
    invoke-static {v10, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 215
    .line 216
    .line 217
    invoke-static {v9, p1, v4, p1, v3}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 218
    .line 219
    .line 220
    invoke-static {p2, v8, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 221
    .line 222
    .line 223
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    iget-object p0, p0, LSb/h;->b:LH0/h;

    .line 228
    .line 229
    invoke-virtual {p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    invoke-interface {p1}, Lz0/n;->u()V

    .line 233
    .line 234
    .line 235
    invoke-interface {p1}, Lz0/n;->u()V

    .line 236
    .line 237
    .line 238
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 239
    .line 240
    return-object p0

    .line 241
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 242
    .line 243
    .line 244
    throw v7

    .line 245
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 246
    .line 247
    .line 248
    throw v7
.end method
