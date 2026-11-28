.class public final LH/c$e;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/c;->a(LI/C0;LO0/i;Loi/l;LO0/c;Loi/l;Loi/r;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "TS;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TS;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LH/q<",
            "TS;>;",
            "LH/b0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LH/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH/r<",
            "TS;>;"
        }
    .end annotation
.end field

.field public final synthetic e:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "TS;>;"
        }
    .end annotation
.end field

.field public final synthetic f:Loi/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/r<",
            "LH/m;",
            "TS;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/C0;Ljava/lang/Object;Loi/l;LH/r;LM0/q;Loi/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/C0<",
            "TS;>;TS;",
            "Loi/l<",
            "-",
            "LH/q<",
            "TS;>;",
            "LH/b0;",
            ">;",
            "LH/r<",
            "TS;>;",
            "LM0/q<",
            "TS;>;",
            "Loi/r<",
            "-",
            "LH/m;",
            "-TS;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/c$e;->a:LI/C0;

    .line 2
    .line 3
    iput-object p2, p0, LH/c$e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LH/c$e;->c:Loi/l;

    .line 6
    .line 7
    iput-object p4, p0, LH/c$e;->d:LH/r;

    .line 8
    .line 9
    iput-object p5, p0, LH/c$e;->e:LM0/q;

    .line 10
    .line 11
    iput-object p6, p0, LH/c$e;->f:Loi/r;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p2, p1, 0x3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq p2, v0, :cond_0

    .line 15
    .line 16
    move p2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    and-int/2addr p1, v1

    .line 20
    invoke-interface {v7, p1, p2}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_c

    .line 25
    .line 26
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 31
    .line 32
    iget-object v0, p0, LH/c$e;->c:Loi/l;

    .line 33
    .line 34
    iget-object v2, p0, LH/c$e;->d:LH/r;

    .line 35
    .line 36
    if-ne p1, p2, :cond_1

    .line 37
    .line 38
    invoke-interface {v0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, LH/b0;

    .line 43
    .line 44
    invoke-interface {v7, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    check-cast p1, LH/b0;

    .line 48
    .line 49
    move-object v3, v0

    .line 50
    iget-object v0, p0, LH/c$e;->a:LI/C0;

    .line 51
    .line 52
    invoke-virtual {v0}, LI/C0;->e()LI/C0$b;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-interface {v4}, LI/C0$b;->b()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    iget-object v5, p0, LH/c$e;->b:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    invoke-interface {v7, v4}, Lz0/n;->c(Z)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    if-nez v4, :cond_2

    .line 75
    .line 76
    if-ne v6, p2, :cond_4

    .line 77
    .line 78
    :cond_2
    invoke-virtual {v0}, LI/C0;->e()LI/C0$b;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-interface {v4}, LI/C0$b;->b()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_3

    .line 91
    .line 92
    sget-object v3, LH/O0;->a:LH/P0;

    .line 93
    .line 94
    :goto_1
    move-object v6, v3

    .line 95
    goto :goto_2

    .line 96
    :cond_3
    invoke-interface {v3, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    check-cast v3, LH/b0;

    .line 101
    .line 102
    iget-object v3, v3, LH/b0;->b:LH/O0;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :goto_2
    invoke-interface {v7, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_4
    move-object v4, v6

    .line 109
    check-cast v4, LH/O0;

    .line 110
    .line 111
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    iget-object v6, v0, LI/C0;->d:Lz0/C0;

    .line 116
    .line 117
    if-ne v3, p2, :cond_5

    .line 118
    .line 119
    new-instance v3, LH/r$a;

    .line 120
    .line 121
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    invoke-direct {v3, v8}, LH/r$a;-><init>(Z)V

    .line 130
    .line 131
    .line 132
    invoke-interface {v7, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_5
    check-cast v3, LH/r$a;

    .line 136
    .line 137
    move-object v8, v3

    .line 138
    iget-object v3, p1, LH/b0;->a:LH/M0;

    .line 139
    .line 140
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 141
    .line 142
    invoke-interface {v7, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v10

    .line 146
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v11

    .line 150
    if-nez v10, :cond_6

    .line 151
    .line 152
    if-ne v11, p2, :cond_7

    .line 153
    .line 154
    :cond_6
    new-instance v11, LH/e;

    .line 155
    .line 156
    invoke-direct {v11, p1}, LH/e;-><init>(LH/b0;)V

    .line 157
    .line 158
    .line 159
    invoke-interface {v7, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    :cond_7
    check-cast v11, Loi/q;

    .line 163
    .line 164
    invoke-static {v9, v11}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    iget-object v9, v8, LH/r$a;->a:Lz0/C0;

    .line 177
    .line 178
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    invoke-virtual {v9, v6}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-interface {p1, v8}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-interface {v7, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v8

    .line 197
    if-nez v6, :cond_8

    .line 198
    .line 199
    if-ne v8, p2, :cond_9

    .line 200
    .line 201
    :cond_8
    new-instance v8, LH/f;

    .line 202
    .line 203
    invoke-direct {v8, v5}, LH/f;-><init>(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    invoke-interface {v7, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_9
    check-cast v8, Loi/l;

    .line 210
    .line 211
    invoke-interface {v7, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v9

    .line 219
    if-nez v6, :cond_a

    .line 220
    .line 221
    if-ne v9, p2, :cond_b

    .line 222
    .line 223
    :cond_a
    new-instance v9, LH/g;

    .line 224
    .line 225
    invoke-direct {v9, v4}, LH/g;-><init>(LH/O0;)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v7, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    :cond_b
    check-cast v9, Loi/p;

    .line 232
    .line 233
    new-instance p2, LH/j;

    .line 234
    .line 235
    iget-object v6, p0, LH/c$e;->e:LM0/q;

    .line 236
    .line 237
    iget-object p0, p0, LH/c$e;->f:Loi/r;

    .line 238
    .line 239
    invoke-direct {p2, v6, v5, v2, p0}, LH/j;-><init>(LM0/q;Ljava/lang/Object;LH/r;Loi/r;)V

    .line 240
    .line 241
    .line 242
    const p0, -0x88b4ab7

    .line 243
    .line 244
    .line 245
    invoke-static {p0, v1, p2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    move-object v1, v8

    .line 250
    const/high16 v8, 0xc00000

    .line 251
    .line 252
    move-object v2, p1

    .line 253
    move-object v5, v9

    .line 254
    invoke-static/range {v0 .. v8}, LH/S;->a(LI/C0;Loi/l;LO0/i;LH/M0;LH/O0;Loi/p;LH0/h;Lz0/n;I)V

    .line 255
    .line 256
    .line 257
    goto :goto_3

    .line 258
    :cond_c
    invoke-interface {v7}, Lz0/n;->I()V

    .line 259
    .line 260
    .line 261
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 262
    .line 263
    return-object p0
.end method
