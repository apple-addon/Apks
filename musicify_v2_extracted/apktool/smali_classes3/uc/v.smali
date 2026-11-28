.class public final Luc/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:F

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Luc/v;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p1, p0, Luc/v;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Luc/v;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Luc/v;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lg3/k;

    .line 6
    .line 7
    move-object/from16 v6, p2

    .line 8
    .line 9
    check-cast v6, Lz0/n;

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
    const-string v2, "$this$Column"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, LX2/j;->a:Lz0/E1;

    .line 24
    .line 25
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, LO1/h;

    .line 30
    .line 31
    iget-wide v2, v2, LO1/h;->a:J

    .line 32
    .line 33
    invoke-static {v2, v3}, LO1/h;->b(J)F

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    sget v9, Loc/b;->e:F

    .line 38
    .line 39
    invoke-static {v2, v9}, LO1/f;->a(FF)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    const/4 v10, 0x1

    .line 44
    if-gez v2, :cond_0

    .line 45
    .line 46
    move v11, v10

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v2, 0x0

    .line 49
    move v11, v2

    .line 50
    :goto_0
    const v2, 0x2db55ba6

    .line 51
    .line 52
    .line 53
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 54
    .line 55
    .line 56
    sget-object v12, LX2/s$a;->a:LX2/s$a;

    .line 57
    .line 58
    const/4 v2, 0x4

    .line 59
    iget-object v3, v0, Luc/v;->a:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v3, :cond_1

    .line 62
    .line 63
    iget v4, v0, Luc/v;->b:F

    .line 64
    .line 65
    float-to-double v4, v4

    .line 66
    const-wide v7, 0x3ffccccccccccccdL    # 1.8

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    cmpg-double v4, v4, v7

    .line 72
    .line 73
    if-gez v4, :cond_1

    .line 74
    .line 75
    if-nez v11, :cond_1

    .line 76
    .line 77
    sget v15, Loc/b;->r:F

    .line 78
    .line 79
    const/4 v13, 0x0

    .line 80
    const/16 v17, 0xb

    .line 81
    .line 82
    const/4 v14, 0x0

    .line 83
    const/16 v16, 0x0

    .line 84
    .line 85
    invoke-static/range {v12 .. v17}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    sget-object v5, Loc/c;->h:Ll3/f;

    .line 90
    .line 91
    sget-object v7, LX2/j;->e:Lz0/E1;

    .line 92
    .line 93
    invoke-interface {v6, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    check-cast v7, Lf3/a;

    .line 98
    .line 99
    iget-object v7, v7, Lf3/a;->e:Lm3/a;

    .line 100
    .line 101
    invoke-static {v5, v7, v6, v2}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    move v7, v2

    .line 106
    move-object v2, v3

    .line 107
    move-object v3, v4

    .line 108
    move-object v4, v5

    .line 109
    const/4 v5, 0x1

    .line 110
    move v8, v7

    .line 111
    const/16 v7, 0xc00

    .line 112
    .line 113
    move v13, v8

    .line 114
    const/4 v8, 0x0

    .line 115
    invoke-static/range {v2 .. v8}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_1
    move v13, v2

    .line 120
    :goto_1
    invoke-interface {v6}, Lz0/n;->J()V

    .line 121
    .line 122
    .line 123
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    check-cast v1, LO1/h;

    .line 128
    .line 129
    iget-wide v1, v1, LO1/h;->a:J

    .line 130
    .line 131
    invoke-static {v1, v2}, LO1/h;->b(J)F

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-static {v1, v9}, LO1/f;->a(FF)I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    iget-object v9, v0, Luc/v;->c:Ljava/lang/String;

    .line 140
    .line 141
    if-ltz v1, :cond_3

    .line 142
    .line 143
    if-eqz v9, :cond_2

    .line 144
    .line 145
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_3

    .line 150
    .line 151
    :cond_2
    const/4 v10, 0x2

    .line 152
    :cond_3
    move v5, v10

    .line 153
    sget v15, Loc/b;->r:F

    .line 154
    .line 155
    move v7, v13

    .line 156
    const/4 v13, 0x0

    .line 157
    const/16 v17, 0xb

    .line 158
    .line 159
    const/4 v14, 0x0

    .line 160
    const/16 v16, 0x0

    .line 161
    .line 162
    move v1, v7

    .line 163
    invoke-static/range {v12 .. v17}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    sget-object v2, Loc/c;->b:Ll3/f;

    .line 168
    .line 169
    sget-object v10, LX2/j;->e:Lz0/E1;

    .line 170
    .line 171
    invoke-interface {v6, v10}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    check-cast v4, Lf3/a;

    .line 176
    .line 177
    iget-object v4, v4, Lf3/a;->t:Lm3/a;

    .line 178
    .line 179
    invoke-static {v2, v4, v6, v1}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    iget-object v2, v0, Luc/v;->d:Ljava/lang/String;

    .line 184
    .line 185
    const/4 v7, 0x0

    .line 186
    const/4 v8, 0x0

    .line 187
    invoke-static/range {v2 .. v8}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 188
    .line 189
    .line 190
    if-eqz v9, :cond_5

    .line 191
    .line 192
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    if-eqz v2, :cond_4

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_4
    if-nez v11, :cond_5

    .line 200
    .line 201
    sget-object v2, Loc/c;->a:Ll3/f;

    .line 202
    .line 203
    invoke-interface {v6, v10}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    check-cast v3, Lf3/a;

    .line 208
    .line 209
    iget-object v3, v3, Lf3/a;->e:Lm3/a;

    .line 210
    .line 211
    invoke-static {v2, v3, v6, v1}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    const/16 v7, 0xc30

    .line 216
    .line 217
    const/4 v8, 0x0

    .line 218
    iget-object v2, v0, Luc/v;->c:Ljava/lang/String;

    .line 219
    .line 220
    const/4 v5, 0x1

    .line 221
    move-object v3, v12

    .line 222
    invoke-static/range {v2 .. v8}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 223
    .line 224
    .line 225
    :cond_5
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 226
    .line 227
    return-object v0
.end method
