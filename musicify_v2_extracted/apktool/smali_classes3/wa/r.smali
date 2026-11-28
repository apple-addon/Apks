.class public final Lwa/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILjava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MusicSummaries;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lwa/r;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lwa/r;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/r;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/r;->d:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 11
    .line 12
    iput-object p5, p0, Lwa/r;->e:Loi/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/lit8 v2, v2, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v2, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const/high16 v2, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {v3, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    invoke-static {v5, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-interface {v1}, Lz0/n;->m()J

    .line 48
    .line 49
    .line 50
    move-result-wide v7

    .line 51
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-static {v4, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 64
    .line 65
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 69
    .line 70
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 71
    .line 72
    .line 73
    move-result-object v10

    .line 74
    const/4 v11, 0x0

    .line 75
    if-eqz v10, :cond_7

    .line 76
    .line 77
    invoke-interface {v1}, Lz0/n;->G()V

    .line 78
    .line 79
    .line 80
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    if-eqz v10, :cond_2

    .line 85
    .line 86
    invoke-interface {v1, v9}, Lz0/n;->H(Loi/a;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    invoke-interface {v1}, Lz0/n;->r()V

    .line 91
    .line 92
    .line 93
    :goto_1
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 94
    .line 95
    invoke-static {v5, v10, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 96
    .line 97
    .line 98
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 99
    .line 100
    invoke-static {v8, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 108
    .line 109
    invoke-static {v1, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 110
    .line 111
    .line 112
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 113
    .line 114
    invoke-static {v1, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 115
    .line 116
    .line 117
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 118
    .line 119
    invoke-static {v4, v12, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v3, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    iget-object v13, v0, Lwa/r;->b:Ljava/util/List;

    .line 127
    .line 128
    iget v14, v0, Lwa/r;->a:I

    .line 129
    .line 130
    const/4 v15, 0x6

    .line 131
    invoke-static {v4, v14, v13, v1, v15}, Lwa/J0;->a(LO0/i;ILjava/util/List;Lz0/n;I)V

    .line 132
    .line 133
    .line 134
    sget-object v4, LS/e;->c:LS/e$l;

    .line 135
    .line 136
    sget-object v13, LO0/c$a;->m:LO0/e$a;

    .line 137
    .line 138
    invoke-static {v4, v13, v1, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    invoke-interface {v1}, Lz0/n;->m()J

    .line 143
    .line 144
    .line 145
    move-result-wide v13

    .line 146
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 151
    .line 152
    .line 153
    move-result-object v14

    .line 154
    invoke-static {v3, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 155
    .line 156
    .line 157
    move-result-object v15

    .line 158
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 159
    .line 160
    .line 161
    move-result-object v16

    .line 162
    if-eqz v16, :cond_6

    .line 163
    .line 164
    invoke-interface {v1}, Lz0/n;->G()V

    .line 165
    .line 166
    .line 167
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 168
    .line 169
    .line 170
    move-result v16

    .line 171
    if-eqz v16, :cond_3

    .line 172
    .line 173
    invoke-interface {v1, v9}, Lz0/n;->H(Loi/a;)V

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_3
    invoke-interface {v1}, Lz0/n;->r()V

    .line 178
    .line 179
    .line 180
    :goto_2
    invoke-static {v4, v10, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 181
    .line 182
    .line 183
    invoke-static {v14, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v13, v1, v8, v1, v7}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 187
    .line 188
    .line 189
    invoke-static {v15, v12, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 190
    .line 191
    .line 192
    const v4, 0x10b81b73

    .line 193
    .line 194
    .line 195
    invoke-interface {v1, v4}, Lz0/n;->P(I)V

    .line 196
    .line 197
    .line 198
    iget-object v4, v0, Lwa/r;->c:Ljava/lang/String;

    .line 199
    .line 200
    if-eqz v4, :cond_4

    .line 201
    .line 202
    invoke-static {v6, v11, v4, v1}, Lwa/v;->a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    :cond_4
    invoke-interface {v1}, Lz0/n;->J()V

    .line 206
    .line 207
    .line 208
    float-to-double v4, v2

    .line 209
    const-wide/16 v6, 0x0

    .line 210
    .line 211
    cmpl-double v4, v4, v6

    .line 212
    .line 213
    if-lez v4, :cond_5

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_5
    const-string v4, "invalid weight; must be greater than zero"

    .line 217
    .line 218
    invoke-static {v4}, LT/a;->a(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    :goto_3
    new-instance v4, LS/x0;

    .line 222
    .line 223
    const/4 v5, 0x1

    .line 224
    invoke-direct {v4, v2, v5}, LS/x0;-><init>(FZ)V

    .line 225
    .line 226
    .line 227
    invoke-static {v4, v1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 228
    .line 229
    .line 230
    iget-object v2, v0, Lwa/r;->d:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 231
    .line 232
    iget-object v0, v0, Lwa/r;->e:Loi/l;

    .line 233
    .line 234
    const/4 v4, 0x6

    .line 235
    invoke-static {v2, v0, v1, v4}, Lwa/v;->f(Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Lz0/n;I)V

    .line 236
    .line 237
    .line 238
    sget v7, Lwa/w;->d:F

    .line 239
    .line 240
    const/4 v4, 0x0

    .line 241
    const/4 v8, 0x7

    .line 242
    const/4 v5, 0x0

    .line 243
    const/4 v6, 0x0

    .line 244
    invoke-static/range {v3 .. v8}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-static {v0, v1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v1}, Lz0/n;->u()V

    .line 252
    .line 253
    .line 254
    invoke-interface {v1}, Lz0/n;->u()V

    .line 255
    .line 256
    .line 257
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    .line 259
    return-object v0

    .line 260
    :cond_6
    invoke-static {}, LNj/K;->g()V

    .line 261
    .line 262
    .line 263
    throw v11

    .line 264
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 265
    .line 266
    .line 267
    throw v11
.end method
