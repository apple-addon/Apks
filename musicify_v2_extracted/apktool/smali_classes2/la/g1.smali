.class public final Lla/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/c0;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lla/U0;


# direct methods
.method public constructor <init>(Lla/U0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/g1;->a:Lla/U0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, LS/c0;

    .line 3
    .line 4
    move-object v5, p2

    .line 5
    check-cast v5, Lz0/n;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    const-string p3, "$this$FlowRow"

    .line 14
    .line 15
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    and-int/lit8 p1, p2, 0x11

    .line 19
    .line 20
    const/16 p2, 0x10

    .line 21
    .line 22
    if-ne p1, p2, :cond_1

    .line 23
    .line 24
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_3

    .line 35
    .line 36
    :cond_1
    :goto_0
    iget-object p0, p0, Lla/g1;->a:Lla/U0;

    .line 37
    .line 38
    iget-object p0, p0, Lla/U0;->g:Ljava/util/List;

    .line 39
    .line 40
    check-cast p0, Ljava/lang/Iterable;

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_6

    .line 51
    .line 52
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/lang/String;

    .line 57
    .line 58
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 59
    .line 60
    sget-object p3, LRb/n;->f:Lz0/E1;

    .line 61
    .line 62
    invoke-interface {v5, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    check-cast p3, Lbc/f;

    .line 67
    .line 68
    iget-object p3, p3, Lbc/f;->k:La0/g;

    .line 69
    .line 70
    invoke-static {p2, p3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    invoke-static {v1, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-interface {v5}, Lz0/n;->m()J

    .line 82
    .line 83
    .line 84
    move-result-wide v3

    .line 85
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-static {p3, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 94
    .line 95
    .line 96
    move-result-object p3

    .line 97
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 98
    .line 99
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 103
    .line 104
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    if-eqz v7, :cond_5

    .line 109
    .line 110
    invoke-interface {v5}, Lz0/n;->G()V

    .line 111
    .line 112
    .line 113
    invoke-interface {v5}, Lz0/n;->g()Z

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    if-eqz v7, :cond_2

    .line 118
    .line 119
    invoke-interface {v5, v6}, Lz0/n;->H(Loi/a;)V

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_2
    invoke-interface {v5}, Lz0/n;->r()V

    .line 124
    .line 125
    .line 126
    :goto_2
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 127
    .line 128
    invoke-static {v1, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 129
    .line 130
    .line 131
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 132
    .line 133
    invoke-static {v4, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 134
    .line 135
    .line 136
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 141
    .line 142
    invoke-static {v5, v1, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 143
    .line 144
    .line 145
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 146
    .line 147
    invoke-static {v5, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 148
    .line 149
    .line 150
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 151
    .line 152
    invoke-static {p3, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 153
    .line 154
    .line 155
    const p3, -0xb1d43a1

    .line 156
    .line 157
    .line 158
    invoke-interface {v5, p3}, Lz0/n;->P(I)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p3

    .line 165
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    if-nez p3, :cond_3

    .line 170
    .line 171
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 172
    .line 173
    if-ne v1, p3, :cond_4

    .line 174
    .line 175
    :cond_3
    new-instance v1, LU5/p;

    .line 176
    .line 177
    invoke-direct {v1, p1, v0}, LU5/p;-><init>(Ljava/lang/String;I)V

    .line 178
    .line 179
    .line 180
    invoke-interface {v5, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_4
    check-cast v1, Loi/l;

    .line 184
    .line 185
    invoke-interface {v5}, Lz0/n;->J()V

    .line 186
    .line 187
    .line 188
    invoke-static {p2, v2, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    new-instance v2, Lla/r0;

    .line 193
    .line 194
    sget-wide p2, Lla/G1;->a:J

    .line 195
    .line 196
    invoke-direct {v2, p2, p3}, Lla/r0;-><init>(J)V

    .line 197
    .line 198
    .line 199
    sget p2, Lla/F1;->a:F

    .line 200
    .line 201
    new-instance p2, Lla/f1;

    .line 202
    .line 203
    invoke-direct {p2, p1}, Lla/f1;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    const p1, -0x67932451

    .line 207
    .line 208
    .line 209
    invoke-static {p1, v0, p2, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    const/4 v3, 0x0

    .line 214
    const v6, 0x186d80

    .line 215
    .line 216
    .line 217
    const/16 v7, 0x20

    .line 218
    .line 219
    invoke-static/range {v1 .. v7}, LUb/r;->a(LO0/i;Lla/r0;LO0/e;LH0/h;Lz0/n;II)V

    .line 220
    .line 221
    .line 222
    invoke-interface {v5}, Lz0/n;->u()V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_1

    .line 226
    .line 227
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 228
    .line 229
    .line 230
    const/4 p0, 0x0

    .line 231
    throw p0

    .line 232
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 233
    .line 234
    return-object p0
.end method
