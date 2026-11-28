.class public final Lw0/i3;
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
.field public final synthetic H:LE1/Z;

.field public final synthetic L:LQ/k;

.field public final synthetic M:LH0/h;

.field public final synthetic Q:LH0/h;

.field public final synthetic T:LV0/f0;

.field public final synthetic a:LO0/i;

.field public final synthetic b:LH0/h;

.field public final synthetic c:Z

.field public final synthetic d:Lw0/u5;

.field public final synthetic e:LE1/L;

.field public final synthetic f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LE1/L;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Z

.field public final synthetic h:Lz1/X;

.field public final synthetic j:Lb0/T0;

.field public final synthetic k:Lb0/S0;

.field public final synthetic l:Z

.field public final synthetic x:I

.field public final synthetic y:I


# direct methods
.method public constructor <init>(LO0/i;LH0/h;ZLw0/u5;LE1/L;Loi/l;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;LQ/k;LH0/h;LH0/h;LV0/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/i3;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/i3;->b:LH0/h;

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/i3;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lw0/i3;->d:Lw0/u5;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/i3;->e:LE1/L;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/i3;->f:Loi/l;

    .line 15
    .line 16
    iput-boolean p7, p0, Lw0/i3;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, Lw0/i3;->h:Lz1/X;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/i3;->j:Lb0/T0;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/i3;->k:Lb0/S0;

    .line 23
    .line 24
    iput-boolean p11, p0, Lw0/i3;->l:Z

    .line 25
    .line 26
    iput p12, p0, Lw0/i3;->x:I

    .line 27
    .line 28
    iput p13, p0, Lw0/i3;->y:I

    .line 29
    .line 30
    iput-object p14, p0, Lw0/i3;->H:LE1/Z;

    .line 31
    .line 32
    iput-object p15, p0, Lw0/i3;->L:LQ/k;

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lw0/i3;->M:LH0/h;

    .line 37
    .line 38
    move-object/from16 p1, p17

    .line 39
    .line 40
    iput-object p1, p0, Lw0/i3;->Q:LH0/h;

    .line 41
    .line 42
    move-object/from16 p1, p18

    .line 43
    .line 44
    iput-object p1, p0, Lw0/i3;->T:LV0/f0;

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v2, v1, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eq v2, v3, :cond_0

    .line 20
    .line 21
    move v2, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    and-int/2addr v1, v4

    .line 25
    invoke-interface {v15, v1, v2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_4

    .line 30
    .line 31
    iget-object v1, v0, Lw0/i3;->b:LH0/h;

    .line 32
    .line 33
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    const v1, -0x715731da

    .line 38
    .line 39
    .line 40
    invoke-interface {v15, v1}, Lz0/n;->P(I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 48
    .line 49
    if-ne v1, v3, :cond_1

    .line 50
    .line 51
    new-instance v1, LI/Z0;

    .line 52
    .line 53
    const/4 v3, 0x3

    .line 54
    invoke-direct {v1, v3}, LI/Z0;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v15, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    check-cast v1, Loi/l;

    .line 61
    .line 62
    invoke-static {v2, v4, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-static {v15}, Lx0/G0;->g(Lz0/n;)F

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    const/4 v6, 0x0

    .line 71
    const/16 v10, 0xd

    .line 72
    .line 73
    const/4 v8, 0x0

    .line 74
    const/4 v9, 0x0

    .line 75
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-interface {v15}, Lz0/n;->J()V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    const v1, -0x71515713

    .line 84
    .line 85
    .line 86
    invoke-interface {v15, v1}, Lz0/n;->P(I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v15}, Lz0/n;->J()V

    .line 90
    .line 91
    .line 92
    :goto_1
    iget-object v1, v0, Lw0/i3;->a:LO0/i;

    .line 93
    .line 94
    invoke-interface {v1, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    const v2, 0x7f140408

    .line 99
    .line 100
    .line 101
    invoke-static {v15, v2}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    iget-boolean v3, v0, Lw0/i3;->c:Z

    .line 106
    .line 107
    invoke-static {v1, v3, v2}, Lx0/G0;->d(LO0/i;ZLjava/lang/String;)LO0/i;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    sget v2, Lw0/Y2;->c:F

    .line 112
    .line 113
    sget v5, Lw0/Y2;->b:F

    .line 114
    .line 115
    invoke-static {v1, v2, v5}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    new-instance v13, LV0/i0;

    .line 120
    .line 121
    iget-object v1, v0, Lw0/i3;->d:Lw0/u5;

    .line 122
    .line 123
    if-eqz v3, :cond_3

    .line 124
    .line 125
    iget-wide v5, v1, Lw0/u5;->j:J

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_3
    iget-wide v5, v1, Lw0/u5;->i:J

    .line 129
    .line 130
    :goto_2
    invoke-direct {v13, v5, v6}, LV0/i0;-><init>(J)V

    .line 131
    .line 132
    .line 133
    new-instance v16, Lw0/h3;

    .line 134
    .line 135
    iget-object v10, v0, Lw0/i3;->H:LE1/Z;

    .line 136
    .line 137
    iget-object v3, v0, Lw0/i3;->T:LV0/f0;

    .line 138
    .line 139
    iget-object v5, v0, Lw0/i3;->e:LE1/L;

    .line 140
    .line 141
    iget-boolean v6, v0, Lw0/i3;->g:Z

    .line 142
    .line 143
    iget-boolean v7, v0, Lw0/i3;->l:Z

    .line 144
    .line 145
    iget-object v12, v0, Lw0/i3;->L:LQ/k;

    .line 146
    .line 147
    iget-boolean v8, v0, Lw0/i3;->c:Z

    .line 148
    .line 149
    iget-object v9, v0, Lw0/i3;->b:LH0/h;

    .line 150
    .line 151
    iget-object v11, v0, Lw0/i3;->M:LH0/h;

    .line 152
    .line 153
    iget-object v14, v0, Lw0/i3;->Q:LH0/h;

    .line 154
    .line 155
    move-object/from16 v26, v1

    .line 156
    .line 157
    move-object/from16 v27, v3

    .line 158
    .line 159
    move-object/from16 v17, v5

    .line 160
    .line 161
    move/from16 v18, v6

    .line 162
    .line 163
    move/from16 v19, v7

    .line 164
    .line 165
    move/from16 v22, v8

    .line 166
    .line 167
    move-object/from16 v23, v9

    .line 168
    .line 169
    move-object/from16 v20, v10

    .line 170
    .line 171
    move-object/from16 v24, v11

    .line 172
    .line 173
    move-object/from16 v21, v12

    .line 174
    .line 175
    move-object/from16 v25, v14

    .line 176
    .line 177
    invoke-direct/range {v16 .. v27}, Lw0/h3;-><init>(LE1/L;ZZLE1/Z;LQ/k;ZLH0/h;LH0/h;LH0/h;Lw0/u5;LV0/f0;)V

    .line 178
    .line 179
    .line 180
    move-object/from16 v1, v16

    .line 181
    .line 182
    const v3, 0x2834ae32

    .line 183
    .line 184
    .line 185
    invoke-static {v3, v4, v1, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 186
    .line 187
    .line 188
    move-result-object v14

    .line 189
    iget-object v4, v0, Lw0/i3;->h:Lz1/X;

    .line 190
    .line 191
    iget-object v5, v0, Lw0/i3;->j:Lb0/T0;

    .line 192
    .line 193
    iget v8, v0, Lw0/i3;->x:I

    .line 194
    .line 195
    iget v9, v0, Lw0/i3;->y:I

    .line 196
    .line 197
    iget-object v1, v0, Lw0/i3;->f:Loi/l;

    .line 198
    .line 199
    iget-object v6, v0, Lw0/i3;->k:Lb0/S0;

    .line 200
    .line 201
    const/4 v11, 0x0

    .line 202
    const/16 v16, 0x0

    .line 203
    .line 204
    move-object/from16 v0, v17

    .line 205
    .line 206
    move/from16 v3, v18

    .line 207
    .line 208
    invoke-static/range {v0 .. v16}, Lb0/J;->a(LE1/L;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;Lz0/n;I)V

    .line 209
    .line 210
    .line 211
    goto :goto_3

    .line 212
    :cond_4
    invoke-interface {v15}, Lz0/n;->I()V

    .line 213
    .line 214
    .line 215
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 216
    .line 217
    return-object v0
.end method
