.class public final LSb/F4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LX/K;",
        "Ljava/lang/Integer;",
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
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Z

.field public final synthetic g:F


# direct methods
.method public constructor <init>(ILjava/util/List;Ljava/lang/String;Loi/q;Loi/p;ZF)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Ljava/lang/String;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;ZF)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/F4;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LSb/F4;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LSb/F4;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LSb/F4;->d:Loi/q;

    .line 11
    .line 12
    iput-object p5, p0, LSb/F4;->e:Loi/p;

    .line 13
    .line 14
    iput-boolean p6, p0, LSb/F4;->f:Z

    .line 15
    .line 16
    iput p7, p0, LSb/F4;->g:F

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LX/K;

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
    move-result v5

    .line 15
    move-object/from16 v13, p3

    .line 16
    .line 17
    check-cast v13, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v2, p4

    .line 20
    .line 21
    check-cast v2, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const-string v3, "$this$HorizontalPager"

    .line 28
    .line 29
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 34
    .line 35
    iget v3, v0, LSb/F4;->a:I

    .line 36
    .line 37
    if-le v3, v1, :cond_7

    .line 38
    .line 39
    const v2, 0x7315366a

    .line 40
    .line 41
    .line 42
    invoke-interface {v13, v2}, Lz0/n;->P(I)V

    .line 43
    .line 44
    .line 45
    mul-int/2addr v5, v3

    .line 46
    add-int/2addr v3, v5

    .line 47
    sub-int/2addr v3, v1

    .line 48
    iget-object v2, v0, LSb/F4;->b:Ljava/util/List;

    .line 49
    .line 50
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-gt v3, v6, :cond_0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    :goto_0
    if-gt v5, v3, :cond_6

    .line 62
    .line 63
    sget-object v2, LS/e;->c:LS/e$l;

    .line 64
    .line 65
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 66
    .line 67
    const/4 v7, 0x0

    .line 68
    invoke-static {v2, v6, v13, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v13}, Lz0/n;->m()J

    .line 73
    .line 74
    .line 75
    move-result-wide v8

    .line 76
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-interface {v13}, Lz0/n;->q()Lz0/J0;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    invoke-static {v4, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 89
    .line 90
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 94
    .line 95
    invoke-interface {v13}, Lz0/n;->k()Lz0/c;

    .line 96
    .line 97
    .line 98
    move-result-object v11

    .line 99
    if-eqz v11, :cond_5

    .line 100
    .line 101
    invoke-interface {v13}, Lz0/n;->G()V

    .line 102
    .line 103
    .line 104
    invoke-interface {v13}, Lz0/n;->g()Z

    .line 105
    .line 106
    .line 107
    move-result v11

    .line 108
    if-eqz v11, :cond_1

    .line 109
    .line 110
    invoke-interface {v13, v10}, Lz0/n;->H(Loi/a;)V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_1
    invoke-interface {v13}, Lz0/n;->r()V

    .line 115
    .line 116
    .line 117
    :goto_1
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 118
    .line 119
    invoke-static {v2, v10, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 123
    .line 124
    invoke-static {v8, v2, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 132
    .line 133
    invoke-static {v13, v2, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 134
    .line 135
    .line 136
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 137
    .line 138
    invoke-static {v13, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 139
    .line 140
    .line 141
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 142
    .line 143
    invoke-static {v9, v2, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 144
    .line 145
    .line 146
    const v2, 0x6923407c

    .line 147
    .line 148
    .line 149
    invoke-interface {v13, v2}, Lz0/n;->P(I)V

    .line 150
    .line 151
    .line 152
    if-gt v5, v3, :cond_4

    .line 153
    .line 154
    move v8, v5

    .line 155
    :goto_2
    sget-object v2, LRb/n;->h:Lz0/E1;

    .line 156
    .line 157
    invoke-interface {v13, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    move-object v6, v2

    .line 162
    check-cast v6, LZb/g;

    .line 163
    .line 164
    sget-object v10, LW8/d;->Swiping:LW8/d;

    .line 165
    .line 166
    if-le v8, v5, :cond_2

    .line 167
    .line 168
    move v11, v1

    .line 169
    :goto_3
    move-object/from16 v16, v13

    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_2
    move v11, v7

    .line 173
    goto :goto_3

    .line 174
    :goto_4
    iget-object v13, v0, LSb/F4;->d:Loi/q;

    .line 175
    .line 176
    const/16 v17, 0xc06

    .line 177
    .line 178
    iget-object v9, v0, LSb/F4;->b:Ljava/util/List;

    .line 179
    .line 180
    iget-object v12, v0, LSb/F4;->c:Ljava/lang/String;

    .line 181
    .line 182
    iget-object v14, v0, LSb/F4;->e:Loi/p;

    .line 183
    .line 184
    iget-boolean v15, v0, LSb/F4;->f:Z

    .line 185
    .line 186
    move v2, v7

    .line 187
    move-object v7, v4

    .line 188
    invoke-interface/range {v6 .. v17}, LZb/g;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 189
    .line 190
    .line 191
    move-object/from16 v13, v16

    .line 192
    .line 193
    const v6, 0x69239d5e

    .line 194
    .line 195
    .line 196
    invoke-interface {v13, v6}, Lz0/n;->P(I)V

    .line 197
    .line 198
    .line 199
    if-ge v8, v3, :cond_3

    .line 200
    .line 201
    int-to-float v6, v2

    .line 202
    iget v7, v0, LSb/F4;->g:F

    .line 203
    .line 204
    invoke-static {v7, v6}, LO1/f;->a(FF)I

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    if-lez v6, :cond_3

    .line 209
    .line 210
    invoke-static {v4, v7}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v6

    .line 214
    invoke-static {v6, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 215
    .line 216
    .line 217
    :cond_3
    invoke-interface {v13}, Lz0/n;->J()V

    .line 218
    .line 219
    .line 220
    if-eq v8, v3, :cond_4

    .line 221
    .line 222
    add-int/lit8 v8, v8, 0x1

    .line 223
    .line 224
    move v7, v2

    .line 225
    goto :goto_2

    .line 226
    :cond_4
    invoke-interface {v13}, Lz0/n;->J()V

    .line 227
    .line 228
    .line 229
    invoke-interface {v13}, Lz0/n;->u()V

    .line 230
    .line 231
    .line 232
    goto :goto_5

    .line 233
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 234
    .line 235
    .line 236
    const/4 v0, 0x0

    .line 237
    throw v0

    .line 238
    :cond_6
    :goto_5
    invoke-interface {v13}, Lz0/n;->J()V

    .line 239
    .line 240
    .line 241
    goto :goto_6

    .line 242
    :cond_7
    const v1, 0x732c2f55

    .line 243
    .line 244
    .line 245
    invoke-interface {v13, v1}, Lz0/n;->P(I)V

    .line 246
    .line 247
    .line 248
    sget-object v1, LRb/n;->h:Lz0/E1;

    .line 249
    .line 250
    invoke-interface {v13, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    move-object v3, v1

    .line 255
    check-cast v3, LZb/g;

    .line 256
    .line 257
    sget-object v7, LW8/d;->Swiping:LW8/d;

    .line 258
    .line 259
    and-int/lit8 v1, v2, 0x70

    .line 260
    .line 261
    or-int/lit16 v14, v1, 0x6c06

    .line 262
    .line 263
    iget-object v9, v0, LSb/F4;->c:Ljava/lang/String;

    .line 264
    .line 265
    iget-object v10, v0, LSb/F4;->d:Loi/q;

    .line 266
    .line 267
    iget-object v6, v0, LSb/F4;->b:Ljava/util/List;

    .line 268
    .line 269
    const/4 v8, 0x0

    .line 270
    iget-object v11, v0, LSb/F4;->e:Loi/p;

    .line 271
    .line 272
    iget-boolean v12, v0, LSb/F4;->f:Z

    .line 273
    .line 274
    invoke-interface/range {v3 .. v14}, LZb/g;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v13}, Lz0/n;->J()V

    .line 278
    .line 279
    .line 280
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 281
    .line 282
    return-object v0
.end method
