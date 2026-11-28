.class public final Lcom/apple/android/music/ui/modal/U$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/ui/modal/U;->a(Lcom/apple/android/music/ui/modal/V;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/ui/modal/V;

.field public final synthetic b:LH0/h;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ui/modal/V;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/U$c;->a:Lcom/apple/android/music/ui/modal/V;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/U$c;->b:LH0/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$AppleAlertDialog"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_3

    .line 33
    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/U$c;->a:Lcom/apple/android/music/ui/modal/V;

    .line 35
    .line 36
    sget-object p3, Lcom/apple/android/music/ui/modal/V$a;->VERTICAL:Lcom/apple/android/music/ui/modal/V$a;

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/U$c;->b:LH0/h;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 42
    .line 43
    iget-object p1, p1, Lcom/apple/android/music/ui/modal/V;->e:Lcom/apple/android/music/ui/modal/V$a;

    .line 44
    .line 45
    const/4 v2, 0x6

    .line 46
    if-ne p1, p3, :cond_4

    .line 47
    .line 48
    const p1, -0x6cd00d7e

    .line 49
    .line 50
    .line 51
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    sget p1, Lcom/apple/android/music/ui/modal/U;->a:F

    .line 55
    .line 56
    const/4 p3, 0x0

    .line 57
    const/4 v3, 0x1

    .line 58
    invoke-static {v1, p3, p1, v3}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p2}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-static {p1, p3, v3, v3}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    sget-object p3, LO0/c$a;->o:LO0/e$a;

    .line 71
    .line 72
    sget-object v1, LS/e;->c:LS/e$l;

    .line 73
    .line 74
    const/16 v3, 0x30

    .line 75
    .line 76
    invoke-static {v1, p3, p2, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    invoke-interface {p2}, Lz0/n;->m()J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-interface {p2}, Lz0/n;->q()Lz0/J0;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {p1, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 97
    .line 98
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 102
    .line 103
    invoke-interface {p2}, Lz0/n;->k()Lz0/c;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    if-eqz v5, :cond_3

    .line 108
    .line 109
    invoke-interface {p2}, Lz0/n;->G()V

    .line 110
    .line 111
    .line 112
    invoke-interface {p2}, Lz0/n;->g()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_2

    .line 117
    .line 118
    invoke-interface {p2, v4}, Lz0/n;->H(Loi/a;)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_2
    invoke-interface {p2}, Lz0/n;->r()V

    .line 123
    .line 124
    .line 125
    :goto_1
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 126
    .line 127
    invoke-static {p3, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    sget-object p3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 131
    .line 132
    invoke-static {v3, p3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object p3

    .line 139
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 140
    .line 141
    invoke-static {p2, p3, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 142
    .line 143
    .line 144
    sget-object p3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 145
    .line 146
    invoke-static {p2, p3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 147
    .line 148
    .line 149
    sget-object p3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 150
    .line 151
    invoke-static {p1, p3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p0, p2, p1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    invoke-interface {p2}, Lz0/n;->u()V

    .line 162
    .line 163
    .line 164
    invoke-interface {p2}, Lz0/n;->J()V

    .line 165
    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 169
    .line 170
    .line 171
    throw v0

    .line 172
    :cond_4
    const p1, -0x6cc7290d

    .line 173
    .line 174
    .line 175
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 176
    .line 177
    .line 178
    const/high16 p1, 0x3f800000    # 1.0f

    .line 179
    .line 180
    invoke-static {v1, p1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    sget-object p3, LS/e;->b:LS/e$d;

    .line 185
    .line 186
    sget-object v1, LO0/c$a;->j:LO0/e$b;

    .line 187
    .line 188
    invoke-static {p3, v1, p2, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    invoke-interface {p2}, Lz0/n;->m()J

    .line 193
    .line 194
    .line 195
    move-result-wide v3

    .line 196
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    invoke-interface {p2}, Lz0/n;->q()Lz0/J0;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    invoke-static {p1, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 209
    .line 210
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 214
    .line 215
    invoke-interface {p2}, Lz0/n;->k()Lz0/c;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    if-eqz v5, :cond_6

    .line 220
    .line 221
    invoke-interface {p2}, Lz0/n;->G()V

    .line 222
    .line 223
    .line 224
    invoke-interface {p2}, Lz0/n;->g()Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_5

    .line 229
    .line 230
    invoke-interface {p2, v4}, Lz0/n;->H(Loi/a;)V

    .line 231
    .line 232
    .line 233
    goto :goto_2

    .line 234
    :cond_5
    invoke-interface {p2}, Lz0/n;->r()V

    .line 235
    .line 236
    .line 237
    :goto_2
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 238
    .line 239
    invoke-static {p3, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 240
    .line 241
    .line 242
    sget-object p3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 243
    .line 244
    invoke-static {v3, p3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 245
    .line 246
    .line 247
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 248
    .line 249
    .line 250
    move-result-object p3

    .line 251
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 252
    .line 253
    invoke-static {p2, p3, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 254
    .line 255
    .line 256
    sget-object p3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 257
    .line 258
    invoke-static {p2, p3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 259
    .line 260
    .line 261
    sget-object p3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 262
    .line 263
    invoke-static {p1, p3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 264
    .line 265
    .line 266
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-virtual {p0, p2, p1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    invoke-interface {p2}, Lz0/n;->u()V

    .line 274
    .line 275
    .line 276
    invoke-interface {p2}, Lz0/n;->J()V

    .line 277
    .line 278
    .line 279
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 280
    .line 281
    return-object p0

    .line 282
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 283
    .line 284
    .line 285
    throw v0
.end method
