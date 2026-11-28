.class public final Lcom/apple/android/music/ui/modal/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/G;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LU/d;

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
    check-cast p3, Lz0/n;

    .line 10
    .line 11
    check-cast p4, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    const-string v0, "$this$items"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 p1, p4, 0x30

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    invoke-interface {p3, p2}, Lz0/n;->e(I)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const/16 p1, 0x20

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/16 p1, 0x10

    .line 36
    .line 37
    :goto_0
    or-int/2addr p4, p1

    .line 38
    :cond_1
    and-int/lit16 p1, p4, 0x91

    .line 39
    .line 40
    const/16 p4, 0x90

    .line 41
    .line 42
    if-ne p1, p4, :cond_3

    .line 43
    .line 44
    invoke-interface {p3}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {p3}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_3

    .line 55
    .line 56
    :cond_3
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/G;->a:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {p0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Lcom/apple/android/music/ui/modal/Z;

    .line 63
    .line 64
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 65
    .line 66
    const/high16 p2, 0x3f800000    # 1.0f

    .line 67
    .line 68
    invoke-static {p1, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    sget p2, Lcom/apple/android/music/ui/modal/H;->b:F

    .line 73
    .line 74
    const/4 p4, 0x0

    .line 75
    const/4 v0, 0x1

    .line 76
    invoke-static {p1, p4, p2, v0}, LS/f1;->b(LO0/i;FFI)LO0/i;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const p1, -0x1912c1e9

    .line 81
    .line 82
    .line 83
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p3, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    if-nez p1, :cond_4

    .line 95
    .line 96
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 97
    .line 98
    if-ne p2, p1, :cond_5

    .line 99
    .line 100
    :cond_4
    new-instance p2, LF5/j;

    .line 101
    .line 102
    const/4 p1, 0x6

    .line 103
    invoke-direct {p2, p0, p1}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p3, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_5
    move-object v5, p2

    .line 110
    check-cast v5, Loi/a;

    .line 111
    .line 112
    invoke-interface {p3}, Lz0/n;->J()V

    .line 113
    .line 114
    .line 115
    const/4 v3, 0x0

    .line 116
    const/16 v6, 0xf

    .line 117
    .line 118
    const/4 v2, 0x0

    .line 119
    const/4 v4, 0x0

    .line 120
    invoke-static/range {v1 .. v6}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    sget p2, Lcom/apple/android/music/ui/modal/H;->k:F

    .line 125
    .line 126
    const/4 v0, 0x2

    .line 127
    invoke-static {p1, p2, p4, v0}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    sget-object p2, LO0/c$a;->k:LO0/e$b;

    .line 132
    .line 133
    sget-object p4, LS/e;->a:LS/e$k;

    .line 134
    .line 135
    sget p4, Lcom/apple/android/music/ui/modal/H;->l:F

    .line 136
    .line 137
    invoke-static {p4}, LS/e;->g(F)LS/e$j;

    .line 138
    .line 139
    .line 140
    move-result-object p4

    .line 141
    const/16 v0, 0x36

    .line 142
    .line 143
    invoke-static {p4, p2, p3, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    invoke-interface {p3}, Lz0/n;->m()J

    .line 148
    .line 149
    .line 150
    move-result-wide v0

    .line 151
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 152
    .line 153
    .line 154
    move-result p4

    .line 155
    invoke-interface {p3}, Lz0/n;->q()Lz0/J0;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-static {p1, p3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    .line 164
    .line 165
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 169
    .line 170
    invoke-interface {p3}, Lz0/n;->k()Lz0/c;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    if-eqz v2, :cond_9

    .line 175
    .line 176
    invoke-interface {p3}, Lz0/n;->G()V

    .line 177
    .line 178
    .line 179
    invoke-interface {p3}, Lz0/n;->g()Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-eqz v2, :cond_6

    .line 184
    .line 185
    invoke-interface {p3, v1}, Lz0/n;->H(Loi/a;)V

    .line 186
    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_6
    invoke-interface {p3}, Lz0/n;->r()V

    .line 190
    .line 191
    .line 192
    :goto_2
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 193
    .line 194
    invoke-static {p2, v1, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 195
    .line 196
    .line 197
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 198
    .line 199
    invoke-static {v0, p2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 200
    .line 201
    .line 202
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    sget-object p4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 207
    .line 208
    invoke-static {p3, p2, p4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 209
    .line 210
    .line 211
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 212
    .line 213
    invoke-static {p3, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 214
    .line 215
    .line 216
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 217
    .line 218
    invoke-static {p1, p2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 219
    .line 220
    .line 221
    const p1, -0x64519136

    .line 222
    .line 223
    .line 224
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 225
    .line 226
    .line 227
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/Z;->b:Lcom/apple/android/music/ui/modal/X;

    .line 228
    .line 229
    const/4 p2, 0x0

    .line 230
    if-eqz p1, :cond_7

    .line 231
    .line 232
    invoke-static {p1, p3, p2}, Lcom/apple/android/music/ui/modal/ContextMenuImageKt;->a(Lcom/apple/android/music/ui/modal/X;Lz0/n;I)V

    .line 233
    .line 234
    .line 235
    :cond_7
    invoke-interface {p3}, Lz0/n;->J()V

    .line 236
    .line 237
    .line 238
    const p1, -0x64518158

    .line 239
    .line 240
    .line 241
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 242
    .line 243
    .line 244
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/Z;->c:Lcom/apple/android/music/ui/modal/c0;

    .line 245
    .line 246
    if-eqz p0, :cond_8

    .line 247
    .line 248
    invoke-static {p0, p3, p2}, Lcom/apple/android/music/ui/modal/b0;->a(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V

    .line 249
    .line 250
    .line 251
    :cond_8
    invoke-interface {p3}, Lz0/n;->J()V

    .line 252
    .line 253
    .line 254
    invoke-interface {p3}, Lz0/n;->u()V

    .line 255
    .line 256
    .line 257
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    .line 259
    return-object p0

    .line 260
    :cond_9
    invoke-static {}, LNj/K;->g()V

    .line 261
    .line 262
    .line 263
    const/4 p0, 0x0

    .line 264
    throw p0
.end method
