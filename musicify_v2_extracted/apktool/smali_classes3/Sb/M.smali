.class public final LSb/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/c0;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:J

.field public final synthetic c:Lz1/X;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:LSb/O;

.field public final synthetic h:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;JLz1/X;ZZZLSb/O;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Lz1/X;",
            "ZZZ",
            "LSb/O;",
            "Loi/l<",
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
    iput-object p1, p0, LSb/M;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p2, p0, LSb/M;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LSb/M;->c:Lz1/X;

    .line 9
    .line 10
    iput-boolean p5, p0, LSb/M;->d:Z

    .line 11
    .line 12
    iput-boolean p6, p0, LSb/M;->e:Z

    .line 13
    .line 14
    iput-boolean p7, p0, LSb/M;->f:Z

    .line 15
    .line 16
    iput-object p8, p0, LSb/M;->g:LSb/O;

    .line 17
    .line 18
    iput-object p9, p0, LSb/M;->h:Loi/l;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/c0;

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
    move-result v2

    .line 19
    const-string v3, "$this$FlowRow"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v3, v2, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x2

    .line 37
    :goto_0
    or-int/2addr v2, v3

    .line 38
    :cond_1
    and-int/lit8 v2, v2, 0x13

    .line 39
    .line 40
    const/16 v3, 0x12

    .line 41
    .line 42
    if-ne v2, v3, :cond_3

    .line 43
    .line 44
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v6}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_4

    .line 55
    .line 56
    :cond_3
    :goto_1
    const v2, -0x3ff7d2f5

    .line 57
    .line 58
    .line 59
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 60
    .line 61
    .line 62
    iget-object v3, v0, LSb/M;->c:Lz1/X;

    .line 63
    .line 64
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 65
    .line 66
    iget-object v4, v0, LSb/M;->a:Ljava/lang/String;

    .line 67
    .line 68
    if-eqz v4, :cond_4

    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_5

    .line 75
    .line 76
    :cond_4
    move-object/from16 v28, v2

    .line 77
    .line 78
    move-object/from16 v22, v3

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_5
    move-object/from16 v22, v3

    .line 82
    .line 83
    invoke-interface {v1, v2}, LS/b1;->b(LO0/i;)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const/16 v25, 0x0

    .line 88
    .line 89
    const v26, 0x1fff8

    .line 90
    .line 91
    .line 92
    move-object v4, v2

    .line 93
    iget-object v2, v0, LSb/M;->a:Ljava/lang/String;

    .line 94
    .line 95
    move-object v7, v4

    .line 96
    iget-wide v4, v0, LSb/M;->b:J

    .line 97
    .line 98
    move-object/from16 v23, v6

    .line 99
    .line 100
    move-object v8, v7

    .line 101
    const-wide/16 v6, 0x0

    .line 102
    .line 103
    move-object v9, v8

    .line 104
    const/4 v8, 0x0

    .line 105
    move-object v10, v9

    .line 106
    const/4 v9, 0x0

    .line 107
    move-object v11, v10

    .line 108
    const/4 v10, 0x0

    .line 109
    move-object v13, v11

    .line 110
    const-wide/16 v11, 0x0

    .line 111
    .line 112
    move-object v14, v13

    .line 113
    const/4 v13, 0x0

    .line 114
    move-object v15, v14

    .line 115
    const/4 v14, 0x0

    .line 116
    move-object/from16 v17, v15

    .line 117
    .line 118
    const-wide/16 v15, 0x0

    .line 119
    .line 120
    move-object/from16 v18, v17

    .line 121
    .line 122
    const/16 v17, 0x0

    .line 123
    .line 124
    move-object/from16 v19, v18

    .line 125
    .line 126
    const/16 v18, 0x0

    .line 127
    .line 128
    move-object/from16 v20, v19

    .line 129
    .line 130
    const/16 v19, 0x0

    .line 131
    .line 132
    move-object/from16 v21, v20

    .line 133
    .line 134
    const/16 v20, 0x0

    .line 135
    .line 136
    move-object/from16 v24, v21

    .line 137
    .line 138
    const/16 v21, 0x0

    .line 139
    .line 140
    move-object/from16 v27, v24

    .line 141
    .line 142
    const/16 v24, 0x0

    .line 143
    .line 144
    move-object/from16 v28, v27

    .line 145
    .line 146
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 147
    .line 148
    .line 149
    move-object/from16 v6, v23

    .line 150
    .line 151
    :goto_2
    invoke-interface {v6}, Lz0/n;->J()V

    .line 152
    .line 153
    .line 154
    const v2, -0x3ff7b4de

    .line 155
    .line 156
    .line 157
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 158
    .line 159
    .line 160
    iget-boolean v2, v0, LSb/M;->d:Z

    .line 161
    .line 162
    move-object/from16 v9, v28

    .line 163
    .line 164
    if-eqz v2, :cond_7

    .line 165
    .line 166
    invoke-interface {v1, v9}, LS/b1;->b(LO0/i;)LO0/i;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    iget-boolean v3, v0, LSb/M;->e:Z

    .line 171
    .line 172
    if-eqz v3, :cond_6

    .line 173
    .line 174
    const/high16 v3, 0x3f800000    # 1.0f

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_6
    const/4 v3, 0x0

    .line 178
    :goto_3
    invoke-static {v2, v3}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    iget-wide v4, v0, LSb/M;->b:J

    .line 183
    .line 184
    const/4 v7, 0x0

    .line 185
    const/4 v8, 0x0

    .line 186
    move-object/from16 v3, v22

    .line 187
    .line 188
    invoke-static/range {v2 .. v8}, LSb/N;->d(LO0/i;Lz1/X;JLz0/n;II)V

    .line 189
    .line 190
    .line 191
    :cond_7
    invoke-interface {v6}, Lz0/n;->J()V

    .line 192
    .line 193
    .line 194
    iget-boolean v2, v0, LSb/M;->f:Z

    .line 195
    .line 196
    if-eqz v2, :cond_8

    .line 197
    .line 198
    invoke-interface {v1, v9}, LS/b1;->b(LO0/i;)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    iget-wide v4, v0, LSb/M;->b:J

    .line 203
    .line 204
    const/4 v9, 0x0

    .line 205
    iget-object v3, v0, LSb/M;->g:LSb/O;

    .line 206
    .line 207
    iget-object v7, v0, LSb/M;->h:Loi/l;

    .line 208
    .line 209
    move-object v8, v6

    .line 210
    move-object/from16 v6, v22

    .line 211
    .line 212
    invoke-static/range {v2 .. v9}, LSb/N;->b(LO0/i;LSb/O;JLz1/X;Loi/l;Lz0/n;I)V

    .line 213
    .line 214
    .line 215
    :cond_8
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 216
    .line 217
    return-object v0
.end method
