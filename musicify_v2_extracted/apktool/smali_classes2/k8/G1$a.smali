.class public final Lk8/G1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/G1;->a(Loi/l;Loi/l;Lj8/C;FLj8/C;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:F

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lj8/C;

.field public final synthetic f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lj8/C;


# direct methods
.method public constructor <init>(Ljava/lang/String;FLandroid/content/Context;Loi/l;Lj8/C;Loi/l;Lj8/C;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "F",
            "Landroid/content/Context;",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;",
            "Lj8/C;",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;",
            "Lj8/C;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/G1$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lk8/G1$a;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lk8/G1$a;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/G1$a;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/G1$a;->e:Lj8/C;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/G1$a;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/G1$a;->g:Lj8/C;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, LS/v;

    .line 2
    .line 3
    move-object v3, p2

    .line 4
    check-cast v3, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$BoxWithConstraints"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p3, p2, 0x6

    .line 18
    .line 19
    if-nez p3, :cond_1

    .line 20
    .line 21
    invoke-interface {v3, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    const/4 p3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p3, 0x2

    .line 30
    :goto_0
    or-int/2addr p2, p3

    .line 31
    :cond_1
    and-int/lit8 p2, p2, 0x13

    .line 32
    .line 33
    const/16 p3, 0x12

    .line 34
    .line 35
    if-ne p2, p3, :cond_3

    .line 36
    .line 37
    invoke-interface {v3}, Lz0/n;->j()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-interface {v3}, Lz0/n;->I()V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_3
    :goto_1
    invoke-interface {p1}, LS/v;->d()F

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    const/high16 p2, 0x3f400000    # 0.75f

    .line 54
    .line 55
    mul-float/2addr p1, p2

    .line 56
    const/16 p2, 0x1a4

    .line 57
    .line 58
    int-to-float p2, p2

    .line 59
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 64
    .line 65
    invoke-static {p2, p1}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string p2, "concert_hub_location_tooltip"

    .line 70
    .line 71
    invoke-static {p1, p2, v3}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    sget-object p2, LO0/c$a;->a:LO0/e;

    .line 76
    .line 77
    const/4 p3, 0x0

    .line 78
    invoke-static {p2, p3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-interface {v3}, Lz0/n;->m()J

    .line 83
    .line 84
    .line 85
    move-result-wide v0

    .line 86
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 87
    .line 88
    .line 89
    move-result p3

    .line 90
    invoke-interface {v3}, Lz0/n;->q()Lz0/J0;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {p1, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 104
    .line 105
    invoke-interface {v3}, Lz0/n;->k()Lz0/c;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    if-eqz v2, :cond_8

    .line 110
    .line 111
    invoke-interface {v3}, Lz0/n;->G()V

    .line 112
    .line 113
    .line 114
    invoke-interface {v3}, Lz0/n;->g()Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-eqz v2, :cond_4

    .line 119
    .line 120
    invoke-interface {v3, v1}, Lz0/n;->H(Loi/a;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    invoke-interface {v3}, Lz0/n;->r()V

    .line 125
    .line 126
    .line 127
    :goto_2
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 128
    .line 129
    invoke-static {p2, v1, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 133
    .line 134
    invoke-static {v0, p2, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    sget-object p3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 142
    .line 143
    invoke-static {v3, p2, p3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 144
    .line 145
    .line 146
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 147
    .line 148
    invoke-static {v3, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 149
    .line 150
    .line 151
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 152
    .line 153
    invoke-static {p1, p2, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    const p1, 0x395176cb

    .line 157
    .line 158
    .line 159
    invoke-interface {v3, p1}, Lz0/n;->P(I)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 167
    .line 168
    if-ne p1, p2, :cond_5

    .line 169
    .line 170
    new-instance p1, LO/p0;

    .line 171
    .line 172
    const/4 p3, 0x5

    .line 173
    invoke-direct {p1, p3}, LO/p0;-><init>(I)V

    .line 174
    .line 175
    .line 176
    invoke-interface {v3, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_5
    move-object v0, p1

    .line 180
    check-cast v0, Loi/l;

    .line 181
    .line 182
    invoke-interface {v3}, Lz0/n;->J()V

    .line 183
    .line 184
    .line 185
    const p1, 0x3951ada2    # 1.9996476E-4f

    .line 186
    .line 187
    .line 188
    invoke-interface {v3, p1}, Lz0/n;->P(I)V

    .line 189
    .line 190
    .line 191
    iget-object v5, p0, Lk8/G1$a;->a:Ljava/lang/String;

    .line 192
    .line 193
    invoke-interface {v3, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    iget v6, p0, Lk8/G1$a;->b:F

    .line 198
    .line 199
    invoke-interface {v3, v6}, Lz0/n;->d(F)Z

    .line 200
    .line 201
    .line 202
    move-result p3

    .line 203
    or-int/2addr p1, p3

    .line 204
    iget-object v7, p0, Lk8/G1$a;->c:Landroid/content/Context;

    .line 205
    .line 206
    invoke-interface {v3, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result p3

    .line 210
    or-int/2addr p1, p3

    .line 211
    iget-object v8, p0, Lk8/G1$a;->d:Loi/l;

    .line 212
    .line 213
    invoke-interface {v3, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result p3

    .line 217
    or-int/2addr p1, p3

    .line 218
    iget-object v9, p0, Lk8/G1$a;->e:Lj8/C;

    .line 219
    .line 220
    invoke-interface {v3, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result p3

    .line 224
    or-int/2addr p1, p3

    .line 225
    iget-object v10, p0, Lk8/G1$a;->f:Loi/l;

    .line 226
    .line 227
    invoke-interface {v3, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result p3

    .line 231
    or-int/2addr p1, p3

    .line 232
    iget-object v11, p0, Lk8/G1$a;->g:Lj8/C;

    .line 233
    .line 234
    invoke-interface {v3, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    or-int/2addr p0, p1

    .line 239
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    if-nez p0, :cond_6

    .line 244
    .line 245
    if-ne p1, p2, :cond_7

    .line 246
    .line 247
    :cond_6
    new-instance v4, Lk8/C1;

    .line 248
    .line 249
    invoke-direct/range {v4 .. v11}, Lk8/C1;-><init>(Ljava/lang/String;FLandroid/content/Context;Loi/l;Lj8/C;Loi/l;Lj8/C;)V

    .line 250
    .line 251
    .line 252
    invoke-interface {v3, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    move-object p1, v4

    .line 256
    :cond_7
    move-object v2, p1

    .line 257
    check-cast v2, Loi/l;

    .line 258
    .line 259
    invoke-interface {v3}, Lz0/n;->J()V

    .line 260
    .line 261
    .line 262
    const/4 v1, 0x0

    .line 263
    const/4 v4, 0x6

    .line 264
    const/4 v5, 0x2

    .line 265
    invoke-static/range {v0 .. v5}, LR1/e;->b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V

    .line 266
    .line 267
    .line 268
    invoke-interface {v3}, Lz0/n;->u()V

    .line 269
    .line 270
    .line 271
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 272
    .line 273
    return-object p0

    .line 274
    :cond_8
    invoke-static {}, LNj/K;->g()V

    .line 275
    .line 276
    .line 277
    const/4 p0, 0x0

    .line 278
    throw p0
.end method
