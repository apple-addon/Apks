.class public final LSb/e3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lw0/M4;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LSb/e3;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    check-cast v1, Lw0/M4;

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    check-cast v9, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v0, p3

    .line 10
    .line 11
    check-cast v0, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const-string v2, "sliderState"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v2, v0, 0x6

    .line 23
    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    and-int/lit8 v2, v0, 0x8

    .line 27
    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    invoke-interface {v9, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {v9, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    :goto_0
    if-eqz v2, :cond_1

    .line 40
    .line 41
    const/4 v2, 0x4

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/4 v2, 0x2

    .line 44
    :goto_1
    or-int/2addr v0, v2

    .line 45
    :cond_2
    and-int/lit8 v2, v0, 0x13

    .line 46
    .line 47
    const/16 v3, 0x12

    .line 48
    .line 49
    if-ne v2, v3, :cond_3

    .line 50
    .line 51
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_4

    .line 56
    .line 57
    :cond_3
    move/from16 v24, v0

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    invoke-interface {v9}, Lz0/n;->I()V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_3

    .line 64
    .line 65
    :goto_2
    sget-object v0, Lw0/y4;->a:Lw0/y4;

    .line 66
    .line 67
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 68
    .line 69
    const/4 v3, 0x3

    .line 70
    int-to-float v3, v3

    .line 71
    invoke-static {v2, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object v25

    .line 75
    const/4 v2, 0x0

    .line 76
    int-to-float v2, v2

    .line 77
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 78
    .line 79
    invoke-interface {v9, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Lbc/a;

    .line 84
    .line 85
    iget-wide v4, v4, Lbc/a;->J:J

    .line 86
    .line 87
    invoke-interface {v9, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    check-cast v6, Lbc/a;

    .line 92
    .line 93
    iget-wide v6, v6, Lbc/a;->J:J

    .line 94
    .line 95
    invoke-interface {v9, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    check-cast v8, Lbc/a;

    .line 100
    .line 101
    iget-wide v10, v8, Lbc/a;->J:J

    .line 102
    .line 103
    const v8, 0x3ecccccd    # 0.4f

    .line 104
    .line 105
    .line 106
    invoke-static {v10, v11, v8}, LV0/y;->b(JF)J

    .line 107
    .line 108
    .line 109
    move-result-wide v10

    .line 110
    move-wide v12, v4

    .line 111
    move-wide v4, v6

    .line 112
    sget-wide v6, LV0/y;->h:J

    .line 113
    .line 114
    invoke-interface {v9, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    check-cast v8, Lbc/a;

    .line 119
    .line 120
    iget-wide v14, v8, Lbc/a;->C:J

    .line 121
    .line 122
    invoke-interface {v9, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    check-cast v3, Lbc/a;

    .line 127
    .line 128
    move-object/from16 p2, v0

    .line 129
    .line 130
    move-object/from16 p1, v1

    .line 131
    .line 132
    iget-wide v0, v3, Lbc/a;->E:J

    .line 133
    .line 134
    const-wide/16 v16, 0x0

    .line 135
    .line 136
    const/16 v23, 0x280

    .line 137
    .line 138
    const-wide/16 v20, 0x0

    .line 139
    .line 140
    move-object/from16 v22, v9

    .line 141
    .line 142
    move-wide v8, v10

    .line 143
    move-wide v10, v6

    .line 144
    move/from16 v18, v2

    .line 145
    .line 146
    move-wide v2, v12

    .line 147
    move-wide v12, v6

    .line 148
    move-wide/from16 v26, v0

    .line 149
    .line 150
    move/from16 v0, v18

    .line 151
    .line 152
    move-wide/from16 v18, v26

    .line 153
    .line 154
    invoke-static/range {v2 .. v23}, Lw0/y4;->e(JJJJJJJJJJLz0/n;I)Lw0/r4;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    move-object/from16 v9, v22

    .line 159
    .line 160
    const v1, 0x289aa642

    .line 161
    .line 162
    .line 163
    invoke-interface {v9, v1}, Lz0/n;->P(I)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 171
    .line 172
    if-ne v1, v2, :cond_5

    .line 173
    .line 174
    new-instance v1, LSb/d3;

    .line 175
    .line 176
    const/4 v2, 0x0

    .line 177
    invoke-direct {v1, v2}, LSb/d3;-><init>(I)V

    .line 178
    .line 179
    .line 180
    invoke-interface {v9, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_5
    move-object v5, v1

    .line 184
    check-cast v5, Loi/p;

    .line 185
    .line 186
    invoke-interface {v9}, Lz0/n;->J()V

    .line 187
    .line 188
    .line 189
    and-int/lit8 v1, v24, 0xe

    .line 190
    .line 191
    const v2, 0x6186038

    .line 192
    .line 193
    .line 194
    or-int v10, v2, v1

    .line 195
    .line 196
    move-object/from16 v1, p0

    .line 197
    .line 198
    iget-boolean v3, v1, LSb/e3;->a:Z

    .line 199
    .line 200
    const/16 v11, 0xa0

    .line 201
    .line 202
    const/4 v6, 0x0

    .line 203
    const/4 v8, 0x0

    .line 204
    move-object/from16 v1, p1

    .line 205
    .line 206
    move v7, v0

    .line 207
    move-object/from16 v2, v25

    .line 208
    .line 209
    move-object/from16 v0, p2

    .line 210
    .line 211
    invoke-virtual/range {v0 .. v11}, Lw0/y4;->b(Lw0/M4;LO0/i;ZLw0/r4;Loi/p;Loi/q;FFLz0/n;II)V

    .line 212
    .line 213
    .line 214
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    return-object v0
.end method
