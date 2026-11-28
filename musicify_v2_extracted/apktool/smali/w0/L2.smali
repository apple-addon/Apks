.class public final Lw0/L2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw0/L2$a;
    }
.end annotation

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
.field public final synthetic a:Lw0/n4;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LNj/G;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Loi/p;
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


# direct methods
.method public constructor <init>(Lw0/n4;Loi/a;LNj/G;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/n4;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LNj/G;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/L2;->a:Lw0/n4;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/L2;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/L2;->c:LNj/G;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/L2;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lw0/L2;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/L2;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/L2;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/L2;->h:Loi/p;

    .line 19
    .line 20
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
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    move v0, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v2

    .line 19
    :goto_0
    and-int/2addr p2, v3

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
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    iget-object v6, p0, Lw0/L2;->a:Lw0/n4;

    .line 29
    .line 30
    invoke-interface {p1, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v1, p0, Lw0/L2;->b:Loi/a;

    .line 35
    .line 36
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    or-int/2addr v0, v4

    .line 41
    iget-object v4, p0, Lw0/L2;->c:LNj/G;

    .line 42
    .line 43
    invoke-interface {p1, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    or-int/2addr v0, v5

    .line 48
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 53
    .line 54
    if-nez v0, :cond_1

    .line 55
    .line 56
    if-ne v5, v7, :cond_2

    .line 57
    .line 58
    :cond_1
    new-instance v5, LN5/e0;

    .line 59
    .line 60
    const/4 v0, 0x1

    .line 61
    invoke-direct {v5, v6, v1, v4, v0}, LN5/e0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    check-cast v5, Loi/a;

    .line 68
    .line 69
    sget-object v0, Lp1/G0;->a:Lp1/G0$a;

    .line 70
    .line 71
    new-instance v8, LK/Q;

    .line 72
    .line 73
    invoke-direct {v8, v5}, LK/Q;-><init>(Loi/a;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p2, v0, v8}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    iget-boolean v0, p0, Lw0/L2;->d:Z

    .line 81
    .line 82
    invoke-interface {p1, v0}, Lz0/n;->c(Z)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-interface {p1, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    or-int/2addr v0, v5

    .line 91
    iget-object v5, p0, Lw0/L2;->e:Ljava/lang/String;

    .line 92
    .line 93
    invoke-interface {p1, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    or-int/2addr v0, v5

    .line 98
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    or-int/2addr v0, v1

    .line 103
    iget-object v1, p0, Lw0/L2;->f:Ljava/lang/String;

    .line 104
    .line 105
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    or-int/2addr v0, v1

    .line 110
    invoke-interface {p1, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    or-int/2addr v0, v1

    .line 115
    iget-object v1, p0, Lw0/L2;->g:Ljava/lang/String;

    .line 116
    .line 117
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    or-int/2addr v0, v1

    .line 122
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-nez v0, :cond_3

    .line 127
    .line 128
    if-ne v1, v7, :cond_4

    .line 129
    .line 130
    :cond_3
    new-instance v4, Lw0/G2;

    .line 131
    .line 132
    iget-object v8, p0, Lw0/L2;->f:Ljava/lang/String;

    .line 133
    .line 134
    iget-object v9, p0, Lw0/L2;->g:Ljava/lang/String;

    .line 135
    .line 136
    iget-boolean v5, p0, Lw0/L2;->d:Z

    .line 137
    .line 138
    iget-object v7, p0, Lw0/L2;->e:Ljava/lang/String;

    .line 139
    .line 140
    iget-object v10, p0, Lw0/L2;->b:Loi/a;

    .line 141
    .line 142
    iget-object v11, p0, Lw0/L2;->c:LNj/G;

    .line 143
    .line 144
    invoke-direct/range {v4 .. v11}, Lw0/G2;-><init>(ZLw0/n4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;LNj/G;)V

    .line 145
    .line 146
    .line 147
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    move-object v1, v4

    .line 151
    :cond_4
    check-cast v1, Loi/l;

    .line 152
    .line 153
    invoke-static {p2, v3, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 158
    .line 159
    invoke-static {v0, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-interface {p1}, Lz0/n;->K()I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 176
    .line 177
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 181
    .line 182
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    if-eqz v5, :cond_8

    .line 187
    .line 188
    invoke-interface {p1}, Lz0/n;->G()V

    .line 189
    .line 190
    .line 191
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    if-eqz v5, :cond_5

    .line 196
    .line 197
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 198
    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_5
    invoke-interface {p1}, Lz0/n;->r()V

    .line 202
    .line 203
    .line 204
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 205
    .line 206
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 207
    .line 208
    .line 209
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 210
    .line 211
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 212
    .line 213
    .line 214
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 215
    .line 216
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    if-nez v3, :cond_6

    .line 221
    .line 222
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v3

    .line 234
    if-nez v3, :cond_7

    .line 235
    .line 236
    :cond_6
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 237
    .line 238
    .line 239
    :cond_7
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 240
    .line 241
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 242
    .line 243
    .line 244
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    iget-object p0, p0, Lw0/L2;->h:Loi/p;

    .line 249
    .line 250
    invoke-interface {p0, p1, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    invoke-interface {p1}, Lz0/n;->u()V

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_8
    invoke-static {}, LNj/K;->g()V

    .line 258
    .line 259
    .line 260
    const/4 p0, 0x0

    .line 261
    throw p0

    .line 262
    :cond_9
    invoke-interface {p1}, Lz0/n;->I()V

    .line 263
    .line 264
    .line 265
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 266
    .line 267
    return-object p0
.end method
