.class public final LX6/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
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
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lyb/b;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX6/i;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, LX6/i;->b:Loi/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v6, p2

    .line 4
    check-cast v6, Lz0/n;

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
    const-string p3, "$this$AppleAlertDialog"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 36
    .line 37
    const/high16 p2, 0x3f800000    # 1.0f

    .line 38
    .line 39
    invoke-static {p1, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget-object p2, LS/e;->a:LS/e$k;

    .line 44
    .line 45
    sget p2, Lac/c;->d:F

    .line 46
    .line 47
    new-instance p3, LS/e$j;

    .line 48
    .line 49
    new-instance v0, LS/c;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-direct {v0, v1}, LS/c;-><init>(I)V

    .line 53
    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    invoke-direct {p3, p2, v1, v0}, LS/e$j;-><init>(FZLoi/p;)V

    .line 57
    .line 58
    .line 59
    sget-object p2, LO0/c$a;->j:LO0/e$b;

    .line 60
    .line 61
    const/4 v0, 0x6

    .line 62
    invoke-static {p3, p2, v6, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-interface {v6}, Lz0/n;->m()J

    .line 67
    .line 68
    .line 69
    move-result-wide v0

    .line 70
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {p1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 88
    .line 89
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    if-eqz v2, :cond_8

    .line 94
    .line 95
    invoke-interface {v6}, Lz0/n;->G()V

    .line 96
    .line 97
    .line 98
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_2

    .line 103
    .line 104
    invoke-interface {v6, v1}, Lz0/n;->H(Loi/a;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_2
    invoke-interface {v6}, Lz0/n;->r()V

    .line 109
    .line 110
    .line 111
    :goto_1
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 112
    .line 113
    invoke-static {p2, v1, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 114
    .line 115
    .line 116
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 117
    .line 118
    invoke-static {v0, p2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 119
    .line 120
    .line 121
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    sget-object p3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 126
    .line 127
    invoke-static {v6, p2, p3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 128
    .line 129
    .line 130
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 131
    .line 132
    invoke-static {v6, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 133
    .line 134
    .line 135
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 136
    .line 137
    invoke-static {p1, p2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    const p1, 0x309fc37c

    .line 141
    .line 142
    .line 143
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 144
    .line 145
    .line 146
    iget-object p1, p0, LX6/i;->a:Ljava/util/ArrayList;

    .line 147
    .line 148
    if-nez p1, :cond_3

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 156
    .line 157
    .line 158
    move-result p2

    .line 159
    if-eqz p2, :cond_7

    .line 160
    .line 161
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    check-cast p2, Lyb/b;

    .line 166
    .line 167
    iget-object p3, p2, Lyb/b;->a:Ljava/lang/String;

    .line 168
    .line 169
    if-nez p3, :cond_4

    .line 170
    .line 171
    const-string p3, ""

    .line 172
    .line 173
    :cond_4
    move-object v0, p3

    .line 174
    const p3, -0x78e5974

    .line 175
    .line 176
    .line 177
    invoke-interface {v6, p3}, Lz0/n;->P(I)V

    .line 178
    .line 179
    .line 180
    iget-object p3, p0, LX6/i;->b:Loi/l;

    .line 181
    .line 182
    invoke-interface {v6, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-interface {v6, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    or-int/2addr v1, v2

    .line 191
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    if-nez v1, :cond_5

    .line 196
    .line 197
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 198
    .line 199
    if-ne v2, v1, :cond_6

    .line 200
    .line 201
    :cond_5
    new-instance v2, LG5/k;

    .line 202
    .line 203
    const/4 v1, 0x2

    .line 204
    invoke-direct {v2, p3, v1, p2}, LG5/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    :cond_6
    move-object v1, v2

    .line 211
    check-cast v1, Loi/a;

    .line 212
    .line 213
    invoke-interface {v6}, Lz0/n;->J()V

    .line 214
    .line 215
    .line 216
    const/4 v7, 0x0

    .line 217
    const/16 v8, 0x1c

    .line 218
    .line 219
    const/4 v2, 0x0

    .line 220
    const-wide/16 v3, 0x0

    .line 221
    .line 222
    const/4 v5, 0x0

    .line 223
    invoke-static/range {v0 .. v8}, Lac/b;->a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V

    .line 224
    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_7
    :goto_3
    invoke-interface {v6}, Lz0/n;->J()V

    .line 228
    .line 229
    .line 230
    invoke-interface {v6}, Lz0/n;->u()V

    .line 231
    .line 232
    .line 233
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 234
    .line 235
    return-object p0

    .line 236
    :cond_8
    invoke-static {}, LNj/K;->g()V

    .line 237
    .line 238
    .line 239
    const/4 p0, 0x0

    .line 240
    throw p0
.end method
