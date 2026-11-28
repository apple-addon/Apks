.class public final LCk/k;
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
        "LO0/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:LQ/k;

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Z

.field public final synthetic e:LCk/c;

.field public final synthetic f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Li1/x;",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;LQ/k;Loi/a;ZLCk/c;Loi/l;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LQ/k;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;Z",
            "LCk/c;",
            "Loi/l<",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Li1/x;",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCk/k;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LCk/k;->b:LQ/k;

    .line 7
    .line 8
    iput-object p3, p0, LCk/k;->c:Loi/a;

    .line 9
    .line 10
    iput-boolean p4, p0, LCk/k;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, LCk/k;->e:LCk/c;

    .line 13
    .line 14
    iput-object p6, p0, LCk/k;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, LCk/k;->g:Loi/p;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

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
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const-string v3, "$this$composed"

    .line 19
    .line 20
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const v3, 0x4ec8dacc

    .line 24
    .line 25
    .line 26
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 34
    .line 35
    if-ne v3, v4, :cond_0

    .line 36
    .line 37
    sget-object v3, Lz0/V;->a:Lz0/S;

    .line 38
    .line 39
    invoke-interface {v2}, Lz0/n;->p()Lei/e;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    new-instance v5, Lz0/e1;

    .line 44
    .line 45
    invoke-direct {v5, v3}, Lz0/e1;-><init>(Lei/e;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object v3, v5

    .line 52
    :cond_0
    move-object v6, v3

    .line 53
    check-cast v6, LNj/G;

    .line 54
    .line 55
    const v3, -0x5e2eadc

    .line 56
    .line 57
    .line 58
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    if-ne v3, v4, :cond_1

    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-interface {v2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    move-object v13, v3

    .line 76
    check-cast v13, Lz0/t0;

    .line 77
    .line 78
    const v3, -0x5e2e0d3

    .line 79
    .line 80
    .line 81
    invoke-static {v2, v3}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    if-ne v3, v4, :cond_2

    .line 86
    .line 87
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-interface {v2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    move-object v9, v3

    .line 97
    check-cast v9, Lz0/t0;

    .line 98
    .line 99
    invoke-interface {v2}, Lz0/n;->J()V

    .line 100
    .line 101
    .line 102
    const v3, -0x5e2d777

    .line 103
    .line 104
    .line 105
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v2, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    iget-object v11, v0, LCk/k;->b:LQ/k;

    .line 113
    .line 114
    invoke-interface {v2, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    or-int/2addr v3, v5

    .line 119
    iget-object v14, v0, LCk/k;->c:Loi/a;

    .line 120
    .line 121
    invoke-interface {v2, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    or-int/2addr v3, v5

    .line 126
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    if-nez v3, :cond_3

    .line 131
    .line 132
    if-ne v5, v4, :cond_4

    .line 133
    .line 134
    :cond_3
    new-instance v5, LCk/d;

    .line 135
    .line 136
    iget-object v7, v0, LCk/k;->b:LQ/k;

    .line 137
    .line 138
    move-object v10, v13

    .line 139
    move-object v8, v14

    .line 140
    invoke-direct/range {v5 .. v10}, LCk/d;-><init>(LNj/G;LQ/k;Loi/a;Lz0/t0;Lz0/t0;)V

    .line 141
    .line 142
    .line 143
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    :cond_4
    check-cast v5, Loi/l;

    .line 147
    .line 148
    invoke-interface {v2}, Lz0/n;->J()V

    .line 149
    .line 150
    .line 151
    iget-object v3, v0, LCk/k;->a:Ljava/lang/Object;

    .line 152
    .line 153
    invoke-static {v3, v5, v2}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    iget-boolean v5, v0, LCk/k;->d:Z

    .line 157
    .line 158
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 159
    .line 160
    .line 161
    move-result-object v17

    .line 162
    const v7, -0x5e29bb4

    .line 163
    .line 164
    .line 165
    invoke-interface {v2, v7}, Lz0/n;->P(I)V

    .line 166
    .line 167
    .line 168
    invoke-interface {v2, v5}, Lz0/n;->c(Z)Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    iget-object v7, v0, LCk/k;->e:LCk/c;

    .line 173
    .line 174
    invoke-interface {v2, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    or-int/2addr v5, v8

    .line 179
    invoke-interface {v2, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    or-int/2addr v5, v8

    .line 184
    invoke-interface {v2, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v8

    .line 188
    or-int/2addr v5, v8

    .line 189
    move-object v10, v9

    .line 190
    iget-object v9, v0, LCk/k;->f:Loi/l;

    .line 191
    .line 192
    invoke-interface {v2, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v8

    .line 196
    or-int/2addr v5, v8

    .line 197
    invoke-interface {v2, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v8

    .line 201
    or-int/2addr v5, v8

    .line 202
    iget-object v8, v0, LCk/k;->g:Loi/p;

    .line 203
    .line 204
    invoke-interface {v2, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v11

    .line 208
    or-int/2addr v5, v11

    .line 209
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v11

    .line 213
    if-nez v5, :cond_5

    .line 214
    .line 215
    if-ne v11, v4, :cond_6

    .line 216
    .line 217
    :cond_5
    new-instance v5, LCk/i;

    .line 218
    .line 219
    move-object v11, v6

    .line 220
    iget-boolean v6, v0, LCk/k;->d:Z

    .line 221
    .line 222
    iget-object v12, v0, LCk/k;->b:LQ/k;

    .line 223
    .line 224
    invoke-direct/range {v5 .. v14}, LCk/i;-><init>(ZLCk/c;Loi/p;Loi/l;Lz0/t0;LNj/G;LQ/k;Lz0/t0;Loi/a;)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    move-object v11, v5

    .line 231
    :cond_6
    move-object/from16 v19, v11

    .line 232
    .line 233
    check-cast v19, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 234
    .line 235
    invoke-interface {v2}, Lz0/n;->J()V

    .line 236
    .line 237
    .line 238
    sget-object v0, Li1/M;->a:Li1/o;

    .line 239
    .line 240
    new-instance v15, Li1/L;

    .line 241
    .line 242
    const/16 v20, 0x4

    .line 243
    .line 244
    const/16 v18, 0x0

    .line 245
    .line 246
    move-object/from16 v16, v3

    .line 247
    .line 248
    invoke-direct/range {v15 .. v20}, Li1/L;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;I)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v1, v15}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-interface {v2}, Lz0/n;->J()V

    .line 256
    .line 257
    .line 258
    return-object v0
.end method
