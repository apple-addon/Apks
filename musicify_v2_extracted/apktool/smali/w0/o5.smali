.class public final Lw0/o5;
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

.field public final synthetic b:LV0/f0;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:LK/M;

.field public final synthetic f:Z

.field public final synthetic g:LQ/k;

.field public final synthetic h:Z

.field public final synthetic j:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:F

.field public final synthetic l:LH0/h;


# direct methods
.method public constructor <init>(LO0/i;LV0/f0;JFLK/M;ZLQ/k;ZLoi/a;FLH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/o5;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/o5;->b:LV0/f0;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/o5;->c:J

    .line 9
    .line 10
    iput p5, p0, Lw0/o5;->d:F

    .line 11
    .line 12
    iput-object p6, p0, Lw0/o5;->e:LK/M;

    .line 13
    .line 14
    iput-boolean p7, p0, Lw0/o5;->f:Z

    .line 15
    .line 16
    iput-object p8, p0, Lw0/o5;->g:LQ/k;

    .line 17
    .line 18
    iput-boolean p9, p0, Lw0/o5;->h:Z

    .line 19
    .line 20
    iput-object p10, p0, Lw0/o5;->j:Loi/a;

    .line 21
    .line 22
    iput p11, p0, Lw0/o5;->k:F

    .line 23
    .line 24
    iput-object p12, p0, Lw0/o5;->l:LH0/h;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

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
    and-int/lit8 v3, v2, 0x3

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x2

    .line 19
    const/4 v6, 0x1

    .line 20
    if-eq v3, v5, :cond_0

    .line 21
    .line 22
    move v3, v6

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v3, v4

    .line 25
    :goto_0
    and-int/2addr v2, v6

    .line 26
    invoke-interface {v1, v2, v3}, Lz0/n;->s(IZ)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_5

    .line 31
    .line 32
    sget-object v2, Lw0/W1;->a:Lm1/o;

    .line 33
    .line 34
    sget-object v2, Lw0/k2;->a:Lw0/k2;

    .line 35
    .line 36
    iget-object v3, v0, Lw0/o5;->a:LO0/i;

    .line 37
    .line 38
    invoke-interface {v3, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    iget-wide v2, v0, Lw0/o5;->c:J

    .line 43
    .line 44
    iget v5, v0, Lw0/o5;->d:F

    .line 45
    .line 46
    invoke-static {v2, v3, v5, v1}, Lw0/m5;->e(JFLz0/n;)J

    .line 47
    .line 48
    .line 49
    move-result-wide v9

    .line 50
    sget-object v2, Lp1/o0;->h:Lz0/E1;

    .line 51
    .line 52
    invoke-interface {v1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iget v3, v0, Lw0/o5;->k:F

    .line 57
    .line 58
    check-cast v2, LO1/c;

    .line 59
    .line 60
    invoke-interface {v2, v3}, LO1/c;->A1(F)F

    .line 61
    .line 62
    .line 63
    move-result v12

    .line 64
    iget-object v8, v0, Lw0/o5;->b:LV0/f0;

    .line 65
    .line 66
    iget-object v11, v0, Lw0/o5;->e:LK/M;

    .line 67
    .line 68
    invoke-static/range {v7 .. v12}, Lw0/m5;->d(LO0/i;LV0/f0;JLK/M;F)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object v13

    .line 72
    const-wide/16 v2, 0x0

    .line 73
    .line 74
    const/4 v5, 0x7

    .line 75
    const/4 v7, 0x0

    .line 76
    invoke-static {v7, v5, v2, v3, v4}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 77
    .line 78
    .line 79
    move-result-object v16

    .line 80
    iget-object v15, v0, Lw0/o5;->g:LQ/k;

    .line 81
    .line 82
    iget-boolean v2, v0, Lw0/o5;->h:Z

    .line 83
    .line 84
    iget-boolean v14, v0, Lw0/o5;->f:Z

    .line 85
    .line 86
    const/16 v18, 0x0

    .line 87
    .line 88
    iget-object v3, v0, Lw0/o5;->j:Loi/a;

    .line 89
    .line 90
    move/from16 v17, v2

    .line 91
    .line 92
    move-object/from16 v19, v3

    .line 93
    .line 94
    invoke-static/range {v13 .. v19}, LZ/c;->a(LO0/i;ZLQ/k;Lw0/D3;ZLw1/l;Loi/a;)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v2}, LRe/M;->c(LO0/i;)LO0/i;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 103
    .line 104
    invoke-static {v3, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-interface {v1}, Lz0/n;->K()I

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-static {v2, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 121
    .line 122
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 126
    .line 127
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    if-eqz v8, :cond_4

    .line 132
    .line 133
    invoke-interface {v1}, Lz0/n;->G()V

    .line 134
    .line 135
    .line 136
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 137
    .line 138
    .line 139
    move-result v8

    .line 140
    if-eqz v8, :cond_1

    .line 141
    .line 142
    invoke-interface {v1, v7}, Lz0/n;->H(Loi/a;)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_1
    invoke-interface {v1}, Lz0/n;->r()V

    .line 147
    .line 148
    .line 149
    :goto_1
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 150
    .line 151
    invoke-static {v3, v7, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 155
    .line 156
    invoke-static {v6, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 157
    .line 158
    .line 159
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 160
    .line 161
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 162
    .line 163
    .line 164
    move-result v6

    .line 165
    if-nez v6, :cond_2

    .line 166
    .line 167
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v6

    .line 179
    if-nez v6, :cond_3

    .line 180
    .line 181
    :cond_2
    invoke-static {v5, v1, v5, v3}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 182
    .line 183
    .line 184
    :cond_3
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 185
    .line 186
    invoke-static {v2, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 187
    .line 188
    .line 189
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    iget-object v0, v0, Lw0/o5;->l:LH0/h;

    .line 194
    .line 195
    invoke-virtual {v0, v1, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    invoke-interface {v1}, Lz0/n;->u()V

    .line 199
    .line 200
    .line 201
    goto :goto_2

    .line 202
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 203
    .line 204
    .line 205
    const/4 v0, 0x0

    .line 206
    throw v0

    .line 207
    :cond_5
    invoke-interface {v1}, Lz0/n;->I()V

    .line 208
    .line 209
    .line 210
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 211
    .line 212
    return-object v0
.end method
