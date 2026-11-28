.class public final LSb/P3;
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
.field public final synthetic a:LO0/i;

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Loi/q;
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

.field public final synthetic h:Loi/p;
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


# direct methods
.method public constructor <init>(LO0/i;IFILjava/util/List;Ljava/lang/String;Loi/q;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "IFI",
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
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/P3;->a:LO0/i;

    .line 5
    .line 6
    iput p2, p0, LSb/P3;->b:I

    .line 7
    .line 8
    iput p3, p0, LSb/P3;->c:F

    .line 9
    .line 10
    iput p4, p0, LSb/P3;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LSb/P3;->e:Ljava/util/List;

    .line 13
    .line 14
    iput-object p6, p0, LSb/P3;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LSb/P3;->g:Loi/q;

    .line 17
    .line 18
    iput-object p8, p0, LSb/P3;->h:Loi/p;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    move-object/from16 v12, p1

    .line 5
    .line 6
    check-cast v12, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v2, p2

    .line 9
    .line 10
    check-cast v2, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    and-int/lit8 v2, v2, 0x3

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    if-ne v2, v3, :cond_1

    .line 20
    .line 21
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-interface {v12}, Lz0/n;->I()V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_8

    .line 32
    .line 33
    :cond_1
    :goto_0
    iget v14, v0, LSb/P3;->b:I

    .line 34
    .line 35
    const/4 v15, 0x0

    .line 36
    if-lez v14, :cond_2

    .line 37
    .line 38
    iget v2, v0, LSb/P3;->c:F

    .line 39
    .line 40
    :goto_1
    move v5, v2

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    int-to-float v2, v15

    .line 43
    goto :goto_1

    .line 44
    :goto_2
    iget-object v3, v0, LSb/P3;->a:LO0/i;

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    const/16 v8, 0xd

    .line 48
    .line 49
    const/4 v6, 0x0

    .line 50
    const/4 v7, 0x0

    .line 51
    invoke-static/range {v3 .. v8}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    sget-object v3, LS/e;->a:LS/e$k;

    .line 56
    .line 57
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 58
    .line 59
    invoke-interface {v12, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Lbc/l;

    .line 64
    .line 65
    iget v3, v3, Lbc/l;->c:F

    .line 66
    .line 67
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sget-object v4, LO0/c$a;->j:LO0/e$b;

    .line 72
    .line 73
    invoke-static {v3, v4, v12, v15}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-interface {v12}, Lz0/n;->m()J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    invoke-interface {v12}, Lz0/n;->q()Lz0/J0;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-static {v2, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 94
    .line 95
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 99
    .line 100
    invoke-interface {v12}, Lz0/n;->k()Lz0/c;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    if-eqz v7, :cond_8

    .line 105
    .line 106
    invoke-interface {v12}, Lz0/n;->G()V

    .line 107
    .line 108
    .line 109
    invoke-interface {v12}, Lz0/n;->g()Z

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-eqz v7, :cond_3

    .line 114
    .line 115
    invoke-interface {v12, v6}, Lz0/n;->H(Loi/a;)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_3
    invoke-interface {v12}, Lz0/n;->r()V

    .line 120
    .line 121
    .line 122
    :goto_3
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 123
    .line 124
    invoke-static {v3, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 128
    .line 129
    invoke-static {v5, v3, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 137
    .line 138
    invoke-static {v12, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 139
    .line 140
    .line 141
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 142
    .line 143
    invoke-static {v12, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 144
    .line 145
    .line 146
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 147
    .line 148
    invoke-static {v2, v3, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 149
    .line 150
    .line 151
    const v2, 0x6a14c40c

    .line 152
    .line 153
    .line 154
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 155
    .line 156
    .line 157
    move v2, v15

    .line 158
    :goto_4
    iget v3, v0, LSb/P3;->d:I

    .line 159
    .line 160
    if-ge v2, v3, :cond_7

    .line 161
    .line 162
    mul-int/2addr v3, v14

    .line 163
    add-int v4, v3, v2

    .line 164
    .line 165
    const/high16 v3, 0x3f800000    # 1.0f

    .line 166
    .line 167
    float-to-double v5, v3

    .line 168
    const-wide/16 v7, 0x0

    .line 169
    .line 170
    cmpl-double v5, v5, v7

    .line 171
    .line 172
    if-lez v5, :cond_4

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_4
    const-string v5, "invalid weight; must be greater than zero"

    .line 176
    .line 177
    invoke-static {v5}, LT/a;->a(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    :goto_5
    new-instance v5, LS/x0;

    .line 181
    .line 182
    invoke-direct {v5, v3, v1}, LS/x0;-><init>(FZ)V

    .line 183
    .line 184
    .line 185
    move-object v3, v5

    .line 186
    iget-object v5, v0, LSb/P3;->e:Ljava/util/List;

    .line 187
    .line 188
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-ge v4, v6, :cond_6

    .line 193
    .line 194
    const v6, -0x2778f73e

    .line 195
    .line 196
    .line 197
    invoke-interface {v12, v6}, Lz0/n;->P(I)V

    .line 198
    .line 199
    .line 200
    sget-object v6, LRb/n;->h:Lz0/E1;

    .line 201
    .line 202
    invoke-interface {v12, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v6

    .line 206
    check-cast v6, LZb/g;

    .line 207
    .line 208
    move v7, v2

    .line 209
    move-object v2, v6

    .line 210
    sget-object v6, LW8/d;->Stacked:LW8/d;

    .line 211
    .line 212
    move v8, v7

    .line 213
    if-lez v14, :cond_5

    .line 214
    .line 215
    move v7, v1

    .line 216
    goto :goto_6

    .line 217
    :cond_5
    move v7, v15

    .line 218
    :goto_6
    iget-object v9, v0, LSb/P3;->g:Loi/q;

    .line 219
    .line 220
    iget-object v10, v0, LSb/P3;->h:Loi/p;

    .line 221
    .line 222
    const/4 v11, 0x0

    .line 223
    const v13, 0x6000c00

    .line 224
    .line 225
    .line 226
    move/from16 v16, v8

    .line 227
    .line 228
    iget-object v8, v0, LSb/P3;->f:Ljava/lang/String;

    .line 229
    .line 230
    invoke-interface/range {v2 .. v13}, LZb/g;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 231
    .line 232
    .line 233
    invoke-interface {v12}, Lz0/n;->J()V

    .line 234
    .line 235
    .line 236
    goto :goto_7

    .line 237
    :cond_6
    move/from16 v16, v2

    .line 238
    .line 239
    const v2, -0x276effeb

    .line 240
    .line 241
    .line 242
    invoke-interface {v12, v2}, Lz0/n;->P(I)V

    .line 243
    .line 244
    .line 245
    invoke-static {v3, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 246
    .line 247
    .line 248
    invoke-interface {v12}, Lz0/n;->J()V

    .line 249
    .line 250
    .line 251
    :goto_7
    add-int/lit8 v2, v16, 0x1

    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_7
    invoke-interface {v12}, Lz0/n;->J()V

    .line 255
    .line 256
    .line 257
    invoke-interface {v12}, Lz0/n;->u()V

    .line 258
    .line 259
    .line 260
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 261
    .line 262
    return-object v0

    .line 263
    :cond_8
    invoke-static {}, LNj/K;->g()V

    .line 264
    .line 265
    .line 266
    const/4 v0, 0x0

    .line 267
    throw v0
.end method
