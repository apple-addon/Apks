.class public final LSb/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic H:LSb/U4;

.field public final synthetic L:LO1/n;

.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:LO1/c;

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LU0/d;

.field public final synthetic h:F

.field public final synthetic j:F

.field public final synthetic k:F

.field public final synthetic l:LV0/y;

.field public final synthetic x:LO1/h;

.field public final synthetic y:La0/g;


# direct methods
.method public constructor <init>(FFLO1/c;Loi/a;Ljava/lang/String;Ljava/lang/String;LU0/d;FFFLV0/y;LO1/h;La0/g;LSb/U4;LO1/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/c;->a:F

    .line 5
    .line 6
    iput p2, p0, LSb/c;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LSb/c;->c:LO1/c;

    .line 9
    .line 10
    iput-object p4, p0, LSb/c;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, LSb/c;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LSb/c;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LSb/c;->g:LU0/d;

    .line 17
    .line 18
    iput p8, p0, LSb/c;->h:F

    .line 19
    .line 20
    iput p9, p0, LSb/c;->j:F

    .line 21
    .line 22
    iput p10, p0, LSb/c;->k:F

    .line 23
    .line 24
    iput-object p11, p0, LSb/c;->l:LV0/y;

    .line 25
    .line 26
    iput-object p12, p0, LSb/c;->x:LO1/h;

    .line 27
    .line 28
    iput-object p13, p0, LSb/c;->y:La0/g;

    .line 29
    .line 30
    iput-object p14, p0, LSb/c;->H:LSb/U4;

    .line 31
    .line 32
    iput-object p15, p0, LSb/c;->L:LO1/n;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/v;

    .line 6
    .line 7
    move-object/from16 v13, p2

    .line 8
    .line 9
    check-cast v13, Lz0/n;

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
    const-string v3, "$this$BoxWithConstraints"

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
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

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
    invoke-interface {v13}, Lz0/n;->j()Z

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
    invoke-interface {v13}, Lz0/n;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_3
    :goto_1
    invoke-interface {v1}, LS/v;->d()F

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    iget v3, v0, LSb/c;->a:F

    .line 62
    .line 63
    mul-float/2addr v2, v3

    .line 64
    int-to-float v3, v4

    .line 65
    iget v4, v0, LSb/c;->b:F

    .line 66
    .line 67
    mul-float/2addr v3, v4

    .line 68
    sub-float v3, v2, v3

    .line 69
    .line 70
    sget-object v5, LO1/n;->Ltr:LO1/n;

    .line 71
    .line 72
    iget-object v6, v0, LSb/c;->L:LO1/n;

    .line 73
    .line 74
    iget-object v7, v0, LSb/c;->c:LO1/c;

    .line 75
    .line 76
    if-ne v6, v5, :cond_4

    .line 77
    .line 78
    invoke-interface {v1}, LS/v;->d()F

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    sub-float/2addr v5, v2

    .line 83
    add-float/2addr v5, v4

    .line 84
    invoke-interface {v7, v5}, LO1/c;->A1(F)F

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    goto :goto_2

    .line 89
    :cond_4
    invoke-interface {v7, v4}, LO1/c;->A1(F)F

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    :goto_2
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 94
    .line 95
    sget-object v5, LO0/c$a;->c:LO0/e;

    .line 96
    .line 97
    invoke-interface {v1, v4, v5}, LS/p;->a(LO0/i;LO0/e;)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const v4, -0x101e9869

    .line 102
    .line 103
    .line 104
    invoke-interface {v13, v4}, Lz0/n;->P(I)V

    .line 105
    .line 106
    .line 107
    iget-object v4, v0, LSb/c;->g:LU0/d;

    .line 108
    .line 109
    invoke-interface {v13, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    iget v6, v0, LSb/c;->h:F

    .line 114
    .line 115
    invoke-interface {v13, v6}, Lz0/n;->d(F)Z

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    or-int/2addr v5, v7

    .line 120
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    if-nez v5, :cond_5

    .line 125
    .line 126
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 127
    .line 128
    if-ne v7, v5, :cond_6

    .line 129
    .line 130
    :cond_5
    new-instance v7, LSb/b;

    .line 131
    .line 132
    invoke-direct {v7, v4, v6}, LSb/b;-><init>(LU0/d;F)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v13, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_6
    check-cast v7, Loi/l;

    .line 139
    .line 140
    invoke-interface {v13}, Lz0/n;->J()V

    .line 141
    .line 142
    .line 143
    invoke-static {v1, v7}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    .line 144
    .line 145
    .line 146
    move-result-object v14

    .line 147
    const/16 v16, 0x0

    .line 148
    .line 149
    const/16 v19, 0xb

    .line 150
    .line 151
    const/4 v15, 0x0

    .line 152
    iget v1, v0, LSb/c;->b:F

    .line 153
    .line 154
    const/16 v18, 0x0

    .line 155
    .line 156
    move/from16 v17, v1

    .line 157
    .line 158
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-static {v1, v3}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    new-instance v7, LSb/Q;

    .line 167
    .line 168
    invoke-virtual {v4}, LU0/d;->d()J

    .line 169
    .line 170
    .line 171
    move-result-wide v3

    .line 172
    const/16 v1, 0x20

    .line 173
    .line 174
    shr-long/2addr v3, v1

    .line 175
    long-to-int v1, v3

    .line 176
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    sub-float/2addr v1, v2

    .line 181
    iget v2, v0, LSb/c;->j:F

    .line 182
    .line 183
    iget v3, v0, LSb/c;->k:F

    .line 184
    .line 185
    invoke-direct {v7, v1, v2, v3}, LSb/Q;-><init>(FFF)V

    .line 186
    .line 187
    .line 188
    const/16 v1, 0xd

    .line 189
    .line 190
    const/4 v3, 0x0

    .line 191
    invoke-static {v3, v2, v3, v3, v1}, LS/O0;->b(FFFFI)LS/T0;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    const v1, 0x7f0804f4

    .line 196
    .line 197
    .line 198
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    iget-object v11, v0, LSb/c;->y:La0/g;

    .line 203
    .line 204
    const/4 v15, 0x0

    .line 205
    iget-object v2, v0, LSb/c;->d:Loi/a;

    .line 206
    .line 207
    iget-object v3, v0, LSb/c;->e:Ljava/lang/String;

    .line 208
    .line 209
    iget-object v4, v0, LSb/c;->f:Ljava/lang/String;

    .line 210
    .line 211
    iget-object v9, v0, LSb/c;->l:LV0/y;

    .line 212
    .line 213
    iget-object v10, v0, LSb/c;->x:LO1/h;

    .line 214
    .line 215
    iget-object v12, v0, LSb/c;->H:LSb/U4;

    .line 216
    .line 217
    const/4 v14, 0x0

    .line 218
    invoke-static/range {v2 .. v15}, LSb/D0;->a(Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LO0/i;LV0/f0;LS/T0;LV0/y;LO1/h;La0/g;LSb/U4;Lz0/n;II)V

    .line 219
    .line 220
    .line 221
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 222
    .line 223
    return-object v0
.end method
