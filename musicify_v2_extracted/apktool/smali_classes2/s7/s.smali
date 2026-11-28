.class public final Ls7/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lz1/X;


# direct methods
.method public constructor <init>(FLjava/lang/String;JFLjava/lang/String;Lz1/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ls7/s;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Ls7/s;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-wide p3, p0, Ls7/s;->c:J

    .line 9
    .line 10
    iput p5, p0, Ls7/s;->d:F

    .line 11
    .line 12
    iput-object p6, p0, Ls7/s;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p7, p0, Ls7/s;->f:Lz1/X;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LO0/i;

    .line 6
    .line 7
    move-object/from16 v7, p2

    .line 8
    .line 9
    check-cast v7, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "contentModifier"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v3, v2, 0x6

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    if-nez v3, :cond_1

    .line 28
    .line 29
    invoke-interface {v7, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    const/4 v3, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v3, v4

    .line 38
    :goto_0
    or-int/2addr v2, v3

    .line 39
    :cond_1
    and-int/lit8 v2, v2, 0x13

    .line 40
    .line 41
    const/16 v3, 0x12

    .line 42
    .line 43
    if-ne v2, v3, :cond_3

    .line 44
    .line 45
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-interface {v7}, Lz0/n;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_3
    :goto_1
    const/high16 v2, 0x3f800000    # 1.0f

    .line 58
    .line 59
    invoke-static {v1, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget v2, v0, Ls7/s;->a:F

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    invoke-static {v1, v2, v3, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    sget-object v2, LS/e;->e:LS/e$c;

    .line 71
    .line 72
    sget-object v3, LO0/c$a;->k:LO0/e$b;

    .line 73
    .line 74
    const/16 v4, 0x36

    .line 75
    .line 76
    invoke-static {v2, v3, v7, v4}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-interface {v7}, Lz0/n;->m()J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-static {v1, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 97
    .line 98
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 102
    .line 103
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    if-eqz v6, :cond_5

    .line 108
    .line 109
    invoke-interface {v7}, Lz0/n;->G()V

    .line 110
    .line 111
    .line 112
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    if-eqz v6, :cond_4

    .line 117
    .line 118
    invoke-interface {v7, v5}, Lz0/n;->H(Loi/a;)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_4
    invoke-interface {v7}, Lz0/n;->r()V

    .line 123
    .line 124
    .line 125
    :goto_2
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 126
    .line 127
    invoke-static {v2, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 131
    .line 132
    invoke-static {v4, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 140
    .line 141
    invoke-static {v7, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 142
    .line 143
    .line 144
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 145
    .line 146
    invoke-static {v7, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 147
    .line 148
    .line 149
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 150
    .line 151
    invoke-static {v1, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    const v1, 0x7f0803b4

    .line 155
    .line 156
    .line 157
    const/4 v2, 0x6

    .line 158
    invoke-static {v1, v7, v2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    const/4 v8, 0x0

    .line 163
    const/4 v9, 0x4

    .line 164
    iget-object v3, v0, Ls7/s;->b:Ljava/lang/String;

    .line 165
    .line 166
    const/4 v4, 0x0

    .line 167
    iget-wide v5, v0, Ls7/s;->c:J

    .line 168
    .line 169
    invoke-static/range {v2 .. v9}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 170
    .line 171
    .line 172
    move-wide v4, v5

    .line 173
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 174
    .line 175
    iget v2, v0, Ls7/s;->d:F

    .line 176
    .line 177
    invoke-static {v1, v2}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-static {v1, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 182
    .line 183
    .line 184
    const/16 v25, 0x0

    .line 185
    .line 186
    const v26, 0x1fffa

    .line 187
    .line 188
    .line 189
    iget-object v2, v0, Ls7/s;->e:Ljava/lang/String;

    .line 190
    .line 191
    const/4 v3, 0x0

    .line 192
    move-object/from16 v23, v7

    .line 193
    .line 194
    const-wide/16 v6, 0x0

    .line 195
    .line 196
    const/4 v8, 0x0

    .line 197
    const/4 v9, 0x0

    .line 198
    const/4 v10, 0x0

    .line 199
    const-wide/16 v11, 0x0

    .line 200
    .line 201
    const/4 v13, 0x0

    .line 202
    const/4 v14, 0x0

    .line 203
    const-wide/16 v15, 0x0

    .line 204
    .line 205
    const/16 v17, 0x0

    .line 206
    .line 207
    const/16 v18, 0x0

    .line 208
    .line 209
    const/16 v19, 0x0

    .line 210
    .line 211
    const/16 v20, 0x0

    .line 212
    .line 213
    const/16 v21, 0x0

    .line 214
    .line 215
    iget-object v0, v0, Ls7/s;->f:Lz1/X;

    .line 216
    .line 217
    const/16 v24, 0x0

    .line 218
    .line 219
    move-object/from16 v22, v0

    .line 220
    .line 221
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 222
    .line 223
    .line 224
    move-object/from16 v7, v23

    .line 225
    .line 226
    invoke-interface {v7}, Lz0/n;->u()V

    .line 227
    .line 228
    .line 229
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 230
    .line 231
    return-object v0

    .line 232
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 233
    .line 234
    .line 235
    const/4 v0, 0x0

    .line 236
    throw v0
.end method
