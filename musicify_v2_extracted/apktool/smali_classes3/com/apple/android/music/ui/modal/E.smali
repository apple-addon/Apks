.class public final Lcom/apple/android/music/ui/modal/E;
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/ui/modal/Z;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/ui/modal/Z;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/E;->a:Ljava/util/List;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/E;->a:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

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
    invoke-static {p1, p2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const p1, 0x7924ef41

    .line 79
    .line 80
    .line 81
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p3, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    if-nez p1, :cond_4

    .line 93
    .line 94
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 95
    .line 96
    if-ne p2, p1, :cond_5

    .line 97
    .line 98
    :cond_4
    new-instance p2, LFj/m;

    .line 99
    .line 100
    const/16 p1, 0xb

    .line 101
    .line 102
    invoke-direct {p2, p0, p1}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p3, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    move-object v4, p2

    .line 109
    check-cast v4, Loi/a;

    .line 110
    .line 111
    invoke-interface {p3}, Lz0/n;->J()V

    .line 112
    .line 113
    .line 114
    const/4 v2, 0x0

    .line 115
    const/16 v5, 0xf

    .line 116
    .line 117
    const/4 v1, 0x0

    .line 118
    const/4 v3, 0x0

    .line 119
    invoke-static/range {v0 .. v5}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    sget-object p2, LRb/n;->c:Lz0/E1;

    .line 124
    .line 125
    invoke-interface {p3, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    check-cast p2, Lbc/l;

    .line 130
    .line 131
    iget p2, p2, Lbc/l;->b:F

    .line 132
    .line 133
    const/4 p4, 0x2

    .line 134
    const/4 v0, 0x0

    .line 135
    invoke-static {p1, p2, v0, p4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    sget-object p2, LO0/c$a;->k:LO0/e$b;

    .line 140
    .line 141
    sget-object p4, LS/e;->a:LS/e$k;

    .line 142
    .line 143
    sget p4, Lcom/apple/android/music/ui/modal/H;->f:F

    .line 144
    .line 145
    invoke-static {p4}, LS/e;->g(F)LS/e$j;

    .line 146
    .line 147
    .line 148
    move-result-object p4

    .line 149
    const/16 v0, 0x36

    .line 150
    .line 151
    invoke-static {p4, p2, p3, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-interface {p3}, Lz0/n;->m()J

    .line 156
    .line 157
    .line 158
    move-result-wide v0

    .line 159
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 160
    .line 161
    .line 162
    move-result p4

    .line 163
    invoke-interface {p3}, Lz0/n;->q()Lz0/J0;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-static {p1, p3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 177
    .line 178
    invoke-interface {p3}, Lz0/n;->k()Lz0/c;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    if-eqz v2, :cond_9

    .line 183
    .line 184
    invoke-interface {p3}, Lz0/n;->G()V

    .line 185
    .line 186
    .line 187
    invoke-interface {p3}, Lz0/n;->g()Z

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    if-eqz v2, :cond_6

    .line 192
    .line 193
    invoke-interface {p3, v1}, Lz0/n;->H(Loi/a;)V

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_6
    invoke-interface {p3}, Lz0/n;->r()V

    .line 198
    .line 199
    .line 200
    :goto_2
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 201
    .line 202
    invoke-static {p2, v1, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 206
    .line 207
    invoke-static {v0, p2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    sget-object p4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 215
    .line 216
    invoke-static {p3, p2, p4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 217
    .line 218
    .line 219
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 220
    .line 221
    invoke-static {p3, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 222
    .line 223
    .line 224
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 225
    .line 226
    invoke-static {p1, p2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 227
    .line 228
    .line 229
    const p1, 0x6848f530

    .line 230
    .line 231
    .line 232
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 233
    .line 234
    .line 235
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/Z;->b:Lcom/apple/android/music/ui/modal/X;

    .line 236
    .line 237
    const/4 p2, 0x0

    .line 238
    if-eqz p1, :cond_7

    .line 239
    .line 240
    invoke-static {p1, p3, p2}, Lcom/apple/android/music/ui/modal/ContextMenuImageKt;->a(Lcom/apple/android/music/ui/modal/X;Lz0/n;I)V

    .line 241
    .line 242
    .line 243
    :cond_7
    invoke-interface {p3}, Lz0/n;->J()V

    .line 244
    .line 245
    .line 246
    const p1, 0x6849050e

    .line 247
    .line 248
    .line 249
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 250
    .line 251
    .line 252
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/Z;->c:Lcom/apple/android/music/ui/modal/c0;

    .line 253
    .line 254
    if-eqz p0, :cond_8

    .line 255
    .line 256
    invoke-static {p0, p3, p2}, Lcom/apple/android/music/ui/modal/b0;->a(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V

    .line 257
    .line 258
    .line 259
    :cond_8
    invoke-interface {p3}, Lz0/n;->J()V

    .line 260
    .line 261
    .line 262
    invoke-interface {p3}, Lz0/n;->u()V

    .line 263
    .line 264
    .line 265
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 266
    .line 267
    return-object p0

    .line 268
    :cond_9
    invoke-static {}, LNj/K;->g()V

    .line 269
    .line 270
    .line 271
    const/4 p0, 0x0

    .line 272
    throw p0
.end method
