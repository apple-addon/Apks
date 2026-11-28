.class public final Lk8/n1$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/n1;->a(LSb/B3;Loi/l;Loi/a;FLz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic a:LK/p1;

.field public final synthetic b:LSb/B3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LSb/B3<",
            "Lj8/C;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LK/p1;LSb/B3;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/p1;",
            "LSb/B3<",
            "Lj8/C;",
            ">;",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/n1$b;->a:LK/p1;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/n1$b;->b:LSb/B3;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/n1$b;->c:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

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
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_6

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    iget-object p2, p0, Lk8/n1$b;->a:LK/p1;

    .line 30
    .line 31
    const/4 v9, 0x1

    .line 32
    invoke-static {p1, p2, v9, v9}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object p2, LS/e;->c:LS/e$l;

    .line 37
    .line 38
    sget-object v0, LO0/c$a;->m:LO0/e$a;

    .line 39
    .line 40
    const/4 v10, 0x0

    .line 41
    invoke-static {p2, v0, v6, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-interface {v6}, Lz0/n;->m()J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {p1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 67
    .line 68
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    const/4 v11, 0x0

    .line 73
    if-eqz v3, :cond_9

    .line 74
    .line 75
    invoke-interface {v6}, Lz0/n;->G()V

    .line 76
    .line 77
    .line 78
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-eqz v3, :cond_2

    .line 83
    .line 84
    invoke-interface {v6, v2}, Lz0/n;->H(Loi/a;)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    invoke-interface {v6}, Lz0/n;->r()V

    .line 89
    .line 90
    .line 91
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 92
    .line 93
    invoke-static {p2, v2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 94
    .line 95
    .line 96
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 97
    .line 98
    invoke-static {v1, p2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 106
    .line 107
    invoke-static {v6, p2, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 108
    .line 109
    .line 110
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 111
    .line 112
    invoke-static {v6, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 113
    .line 114
    .line 115
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 116
    .line 117
    invoke-static {p1, p2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 118
    .line 119
    .line 120
    const p1, -0x6adcacfe

    .line 121
    .line 122
    .line 123
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lk8/n1$b;->b:LSb/B3;

    .line 127
    .line 128
    iget-object p2, p1, LSb/B3;->a:Ljava/util/List;

    .line 129
    .line 130
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    move v0, v10

    .line 135
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    if-eqz v1, :cond_8

    .line 140
    .line 141
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    add-int/lit8 v12, v0, 0x1

    .line 146
    .line 147
    if-ltz v0, :cond_7

    .line 148
    .line 149
    check-cast v1, Lj8/C;

    .line 150
    .line 151
    move v2, v0

    .line 152
    move-object v0, v1

    .line 153
    invoke-static {}, Ls0/c;->a()Lb1/d;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    const v3, -0x69de62fc

    .line 158
    .line 159
    .line 160
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 161
    .line 162
    .line 163
    iget-object v3, p0, Lk8/n1$b;->c:Loi/l;

    .line 164
    .line 165
    invoke-interface {v6, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    invoke-interface {v6, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    or-int/2addr v4, v5

    .line 174
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    if-nez v4, :cond_3

    .line 179
    .line 180
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 181
    .line 182
    if-ne v5, v4, :cond_4

    .line 183
    .line 184
    :cond_3
    new-instance v5, Lk8/j0;

    .line 185
    .line 186
    const/4 v4, 0x1

    .line 187
    invoke-direct {v5, v3, v4, v0}, Lk8/j0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-interface {v6, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_4
    check-cast v5, Loi/a;

    .line 194
    .line 195
    invoke-interface {v6}, Lz0/n;->J()V

    .line 196
    .line 197
    .line 198
    iget-object v3, p1, LSb/B3;->a:Ljava/util/List;

    .line 199
    .line 200
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    sub-int/2addr v4, v9

    .line 205
    if-ge v2, v4, :cond_5

    .line 206
    .line 207
    move-object v2, v3

    .line 208
    move v3, v9

    .line 209
    goto :goto_3

    .line 210
    :cond_5
    move-object v2, v3

    .line 211
    move v3, v10

    .line 212
    :goto_3
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    if-ne v2, v9, :cond_6

    .line 217
    .line 218
    move v4, v9

    .line 219
    :goto_4
    move-object v2, v5

    .line 220
    goto :goto_5

    .line 221
    :cond_6
    move v4, v10

    .line 222
    goto :goto_4

    .line 223
    :goto_5
    const/4 v5, 0x0

    .line 224
    const/4 v7, 0x0

    .line 225
    const/16 v8, 0x20

    .line 226
    .line 227
    invoke-static/range {v0 .. v8}, Lk8/q1;->a(Lj8/C;Lb1/d;Loi/a;ZZZLz0/n;II)V

    .line 228
    .line 229
    .line 230
    move v0, v12

    .line 231
    goto :goto_2

    .line 232
    :cond_7
    invoke-static {}, Lbi/o;->z()V

    .line 233
    .line 234
    .line 235
    throw v11

    .line 236
    :cond_8
    invoke-interface {v6}, Lz0/n;->J()V

    .line 237
    .line 238
    .line 239
    invoke-interface {v6}, Lz0/n;->u()V

    .line 240
    .line 241
    .line 242
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 243
    .line 244
    return-object p0

    .line 245
    :cond_9
    invoke-static {}, LNj/K;->g()V

    .line 246
    .line 247
    .line 248
    throw v11
.end method
