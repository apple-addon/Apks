.class public final Lcom/apple/android/music/ui/modal/W0;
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
.field public final synthetic a:LO0/i;

.field public final synthetic b:I


# direct methods
.method public constructor <init>(LO0/i;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/W0;->a:LO0/i;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/ui/modal/W0;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x6

    .line 2
    check-cast p1, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    and-int/lit8 p2, p2, 0x3

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne p2, v1, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_1
    :goto_0
    const p2, -0x669c9739

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 38
    .line 39
    if-ne p2, v1, :cond_2

    .line 40
    .line 41
    new-instance p2, LQ7/b;

    .line 42
    .line 43
    invoke-direct {p2, v0}, LQ7/b;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    check-cast p2, Loi/l;

    .line 50
    .line 51
    invoke-interface {p1}, Lz0/n;->J()V

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/W0;->a:LO0/i;

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-static {v1, v2, p2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    sget-object v1, LS/e;->a:LS/e$k;

    .line 62
    .line 63
    sget v1, Lcom/apple/android/music/ui/modal/X0;->c:F

    .line 64
    .line 65
    invoke-static {v1}, LS/e;->g(F)LS/e$j;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    sget-object v3, LO0/c$a;->j:LO0/e$b;

    .line 70
    .line 71
    invoke-static {v1, v3, p1, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {p1}, Lz0/n;->m()J

    .line 76
    .line 77
    .line 78
    move-result-wide v3

    .line 79
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 92
    .line 93
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 97
    .line 98
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    if-eqz v5, :cond_6

    .line 103
    .line 104
    invoke-interface {p1}, Lz0/n;->G()V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-eqz v5, :cond_3

    .line 112
    .line 113
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 118
    .line 119
    .line 120
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 121
    .line 122
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 123
    .line 124
    .line 125
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 126
    .line 127
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 135
    .line 136
    invoke-static {p1, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 137
    .line 138
    .line 139
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 140
    .line 141
    invoke-static {p1, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 142
    .line 143
    .line 144
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 145
    .line 146
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 147
    .line 148
    .line 149
    const p2, -0x46b2450f

    .line 150
    .line 151
    .line 152
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 153
    .line 154
    .line 155
    move p2, v2

    .line 156
    :goto_2
    const/4 v0, 0x4

    .line 157
    if-ge p2, v0, :cond_5

    .line 158
    .line 159
    iget v0, p0, Lcom/apple/android/music/ui/modal/W0;->b:I

    .line 160
    .line 161
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 162
    .line 163
    if-ge p2, v0, :cond_4

    .line 164
    .line 165
    const v0, -0x72b54c0a

    .line 166
    .line 167
    .line 168
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 169
    .line 170
    .line 171
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 172
    .line 173
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Lbc/a;

    .line 178
    .line 179
    iget-wide v3, v0, Lbc/a;->z:J

    .line 180
    .line 181
    sget-object v0, La0/h;->a:La0/g;

    .line 182
    .line 183
    invoke-static {v1, v3, v4, v0}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-interface {p1}, Lz0/n;->J()V

    .line 188
    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_4
    const v0, -0x72b23efc

    .line 192
    .line 193
    .line 194
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 195
    .line 196
    .line 197
    sget v0, Lcom/apple/android/music/ui/modal/X0;->d:F

    .line 198
    .line 199
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 200
    .line 201
    invoke-interface {p1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    check-cast v3, Lbc/a;

    .line 206
    .line 207
    iget-wide v3, v3, Lbc/a;->G:J

    .line 208
    .line 209
    sget-object v5, La0/h;->a:La0/g;

    .line 210
    .line 211
    invoke-static {v0, v3, v4, v1, v5}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-interface {p1}, Lz0/n;->J()V

    .line 216
    .line 217
    .line 218
    :goto_3
    sget v3, Lcom/apple/android/music/ui/modal/X0;->b:F

    .line 219
    .line 220
    invoke-static {v1, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-interface {v1, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-static {v0, p1, v2}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 229
    .line 230
    .line 231
    add-int/lit8 p2, p2, 0x1

    .line 232
    .line 233
    goto :goto_2

    .line 234
    :cond_5
    invoke-interface {p1}, Lz0/n;->J()V

    .line 235
    .line 236
    .line 237
    invoke-interface {p1}, Lz0/n;->u()V

    .line 238
    .line 239
    .line 240
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 241
    .line 242
    return-object p0

    .line 243
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 244
    .line 245
    .line 246
    const/4 p0, 0x0

    .line 247
    throw p0
.end method
