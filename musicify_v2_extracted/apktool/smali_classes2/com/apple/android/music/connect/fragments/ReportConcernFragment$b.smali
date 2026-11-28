.class public final Lcom/apple/android/music/connect/fragments/ReportConcernFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->s1(Ll8/b;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$b;->a:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LU/d;

    .line 4
    .line 5
    move-object/from16 v14, p2

    .line 6
    .line 7
    check-cast v14, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v1, p3

    .line 10
    .line 11
    check-cast v1, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const-string v2, "$this$item"

    .line 18
    .line 19
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v0, v1, 0x11

    .line 23
    .line 24
    const/16 v1, 0x10

    .line 25
    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v14}, Lz0/n;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {v14}, Lz0/n;->I()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_1

    .line 39
    .line 40
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 41
    .line 42
    const/high16 v1, 0x3f800000    # 1.0f

    .line 43
    .line 44
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const v0, 0x7f0701cf

    .line 49
    .line 50
    .line 51
    invoke-static {v14, v0}, LE1/M;->f(Lz0/n;I)F

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    const v0, 0x7f0700e6

    .line 56
    .line 57
    .line 58
    invoke-static {v14, v0}, LE1/M;->f(Lz0/n;I)F

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    const/4 v5, 0x0

    .line 63
    const/4 v7, 0x5

    .line 64
    const/4 v3, 0x0

    .line 65
    invoke-static/range {v2 .. v7}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const v1, 0x7f060095

    .line 70
    .line 71
    .line 72
    invoke-static {v14, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    sget-object v4, LRb/n;->f:Lz0/E1;

    .line 77
    .line 78
    invoke-interface {v14, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    check-cast v5, Lbc/f;

    .line 83
    .line 84
    iget-object v5, v5, Lbc/f;->j:La0/g;

    .line 85
    .line 86
    invoke-static {v0, v2, v3, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 91
    .line 92
    invoke-interface {v14, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    check-cast v2, Lbc/g;

    .line 97
    .line 98
    iget-object v2, v2, Lbc/g;->t:Lg8/a;

    .line 99
    .line 100
    invoke-virtual {v2, v14}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 101
    .line 102
    .line 103
    move-result-object v19

    .line 104
    sget-object v2, Lw0/Y2;->a:Lw0/Y2;

    .line 105
    .line 106
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 107
    .line 108
    invoke-interface {v14, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    check-cast v3, Lbc/a;

    .line 113
    .line 114
    iget-wide v5, v3, Lbc/a;->z:J

    .line 115
    .line 116
    invoke-interface {v14, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    check-cast v2, Lbc/a;

    .line 121
    .line 122
    iget-wide v2, v2, Lbc/a;->z:J

    .line 123
    .line 124
    move-wide v7, v5

    .line 125
    invoke-static {v14, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 126
    .line 127
    .line 128
    move-result-wide v5

    .line 129
    invoke-static {v14, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 130
    .line 131
    .line 132
    move-result-wide v9

    .line 133
    move-object v11, v4

    .line 134
    move-wide v3, v2

    .line 135
    move-wide v1, v7

    .line 136
    move-wide v7, v9

    .line 137
    sget-wide v9, LV0/y;->h:J

    .line 138
    .line 139
    const-wide/16 v15, 0x0

    .line 140
    .line 141
    const v18, 0x7fffe7cc

    .line 142
    .line 143
    .line 144
    move-object/from16 v17, v14

    .line 145
    .line 146
    const-wide/16 v13, 0x0

    .line 147
    .line 148
    move-object/from16 v20, v11

    .line 149
    .line 150
    move-wide v11, v9

    .line 151
    move-object/from16 p1, v0

    .line 152
    .line 153
    move-object/from16 v0, v20

    .line 154
    .line 155
    invoke-static/range {v1 .. v18}, Lw0/Y2;->c(JJJJJJJJLz0/n;I)Lw0/u5;

    .line 156
    .line 157
    .line 158
    move-result-object v13

    .line 159
    move-object/from16 v14, v17

    .line 160
    .line 161
    invoke-interface {v14, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Lbc/f;

    .line 166
    .line 167
    iget-object v12, v0, Lbc/f;->j:La0/g;

    .line 168
    .line 169
    sget v0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 170
    .line 171
    move-object/from16 v0, p0

    .line 172
    .line 173
    iget-object v0, v0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$b;->a:Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 174
    .line 175
    invoke-virtual {v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {v1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getConcernComments()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    if-nez v1, :cond_2

    .line 184
    .line 185
    const-string v1, ""

    .line 186
    .line 187
    :cond_2
    const v2, 0x4ef5485

    .line 188
    .line 189
    .line 190
    invoke-interface {v14, v2}, Lz0/n;->P(I)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v14, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    if-nez v2, :cond_3

    .line 202
    .line 203
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 204
    .line 205
    if-ne v3, v2, :cond_4

    .line 206
    .line 207
    :cond_3
    new-instance v3, LSb/F5;

    .line 208
    .line 209
    const/4 v2, 0x7

    .line 210
    invoke-direct {v3, v0, v2}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 211
    .line 212
    .line 213
    invoke-interface {v14, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    :cond_4
    move-object v2, v3

    .line 217
    check-cast v2, Loi/l;

    .line 218
    .line 219
    invoke-interface {v14}, Lz0/n;->J()V

    .line 220
    .line 221
    .line 222
    sget-object v6, Lcom/apple/android/music/connect/fragments/a;->a:LH0/h;

    .line 223
    .line 224
    const/4 v11, 0x5

    .line 225
    const v17, 0x17ff58

    .line 226
    .line 227
    .line 228
    const/4 v4, 0x0

    .line 229
    const/4 v7, 0x0

    .line 230
    const/4 v8, 0x0

    .line 231
    const/4 v9, 0x0

    .line 232
    const/4 v10, 0x0

    .line 233
    const/high16 v15, 0xc00000

    .line 234
    .line 235
    const/high16 v16, 0x30000000

    .line 236
    .line 237
    move-object/from16 v3, p1

    .line 238
    .line 239
    move-object/from16 v5, v19

    .line 240
    .line 241
    invoke-static/range {v1 .. v17}, Lw0/j3;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;LH0/h;LA/c;Lb0/T0;Lb0/S0;IILV0/f0;Lw0/u5;Lz0/n;III)V

    .line 242
    .line 243
    .line 244
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 245
    .line 246
    return-object v0
.end method
