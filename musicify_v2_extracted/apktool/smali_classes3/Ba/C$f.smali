.class public final LBa/C$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LBa/C;->l(ZLoi/p;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/p;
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
.method public constructor <init>(Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    iput-object p1, p0, LBa/C$f;->a:Loi/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LH/U;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p2, "$this$AnimatedVisibility"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const p1, -0x3d4731f7

    .line 17
    .line 18
    .line 19
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 20
    .line 21
    .line 22
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 23
    .line 24
    sget-object p2, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 25
    .line 26
    invoke-static {v4}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    new-instance p3, LS/z0;

    .line 31
    .line 32
    iget-object p2, p2, LS/w1;->l:LS/k1;

    .line 33
    .line 34
    const/16 v0, 0x10

    .line 35
    .line 36
    invoke-direct {p3, p2, v0}, LS/z0;-><init>(LS/t1;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1, p3}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/high16 p2, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-static {p1, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const p2, 0x7f07013a

    .line 50
    .line 51
    .line 52
    invoke-static {v4, p2}, LE1/M;->f(Lz0/n;I)F

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    invoke-static {v4, p2}, LE1/M;->f(Lz0/n;I)F

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    const v0, 0x7f070602

    .line 61
    .line 62
    .line 63
    invoke-static {v4, v0}, LE1/M;->f(Lz0/n;I)F

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const v1, 0x7f070601

    .line 68
    .line 69
    .line 70
    invoke-static {v4, v1}, LE1/M;->f(Lz0/n;I)F

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-static {p1, p3, v0, p2, v1}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {v4}, LRb/I;->a(Lz0/n;)Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-nez p2, :cond_0

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    sget p2, Lw0/k6;->a:F

    .line 86
    .line 87
    invoke-static {p1, p2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    :goto_0
    invoke-interface {v4}, Lz0/n;->J()V

    .line 92
    .line 93
    .line 94
    sget-object p2, LS/e;->b:LS/e$d;

    .line 95
    .line 96
    sget-object p3, LO0/c$a;->k:LO0/e$b;

    .line 97
    .line 98
    const/16 v0, 0x36

    .line 99
    .line 100
    invoke-static {p2, p3, v4, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-interface {v4}, Lz0/n;->m()J

    .line 105
    .line 106
    .line 107
    move-result-wide v0

    .line 108
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 109
    .line 110
    .line 111
    move-result p3

    .line 112
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {p1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 126
    .line 127
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    if-eqz v2, :cond_3

    .line 132
    .line 133
    invoke-interface {v4}, Lz0/n;->G()V

    .line 134
    .line 135
    .line 136
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_1

    .line 141
    .line 142
    invoke-interface {v4, v1}, Lz0/n;->H(Loi/a;)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_1
    invoke-interface {v4}, Lz0/n;->r()V

    .line 147
    .line 148
    .line 149
    :goto_1
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 150
    .line 151
    invoke-static {p2, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 155
    .line 156
    invoke-static {v0, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 157
    .line 158
    .line 159
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    sget-object p3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 164
    .line 165
    invoke-static {v4, p2, p3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 166
    .line 167
    .line 168
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 169
    .line 170
    invoke-static {v4, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 171
    .line 172
    .line 173
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 174
    .line 175
    invoke-static {p1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 176
    .line 177
    .line 178
    iget-object p0, p0, LBa/C$f;->a:Loi/p;

    .line 179
    .line 180
    if-nez p0, :cond_2

    .line 181
    .line 182
    const p0, 0x42488cc6

    .line 183
    .line 184
    .line 185
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 186
    .line 187
    .line 188
    sget-object v0, LBa/C;->a:LBa/C;

    .line 189
    .line 190
    const/16 v5, 0xc00

    .line 191
    .line 192
    const/4 v6, 0x7

    .line 193
    const/4 v1, 0x0

    .line 194
    const/4 v2, 0x0

    .line 195
    const/4 v3, 0x0

    .line 196
    invoke-virtual/range {v0 .. v6}, LBa/C;->o(LO0/i;LS/R0;Ljava/util/List;Lz0/n;II)V

    .line 197
    .line 198
    .line 199
    invoke-interface {v4}, Lz0/n;->J()V

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_2
    const p1, 0x42498770

    .line 204
    .line 205
    .line 206
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 207
    .line 208
    .line 209
    const/4 p1, 0x0

    .line 210
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    invoke-interface {p0, v4, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    invoke-interface {v4}, Lz0/n;->J()V

    .line 218
    .line 219
    .line 220
    :goto_2
    invoke-interface {v4}, Lz0/n;->u()V

    .line 221
    .line 222
    .line 223
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 224
    .line 225
    return-object p0

    .line 226
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 227
    .line 228
    .line 229
    const/4 p0, 0x0

    .line 230
    throw p0
.end method
