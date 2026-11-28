.class public final Lcom/apple/android/music/library3/v0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/v0;->g(Lcom/apple/android/music/library3/H;Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/library3/H;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/v0$a;->a:Lcom/apple/android/music/library3/H;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LU/d;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v2, p3

    .line 10
    .line 11
    check-cast v2, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const-string v3, "$this$item"

    .line 18
    .line 19
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v0, v2, 0x11

    .line 23
    .line 24
    const/16 v2, 0x10

    .line 25
    .line 26
    if-ne v0, v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Lz0/n;->j()Z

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
    invoke-interface {v1}, Lz0/n;->I()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 41
    .line 42
    const/high16 v2, 0x3f800000    # 1.0f

    .line 43
    .line 44
    invoke-static {v0, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 49
    .line 50
    const/4 v4, 0x2

    .line 51
    invoke-static {v2, v3, v4}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    sget-object v3, LS/e;->c:LS/e$l;

    .line 56
    .line 57
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 58
    .line 59
    const/4 v5, 0x0

    .line 60
    invoke-static {v3, v4, v1, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-interface {v1}, Lz0/n;->m()J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-static {v2, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 81
    .line 82
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 86
    .line 87
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    if-eqz v7, :cond_3

    .line 92
    .line 93
    invoke-interface {v1}, Lz0/n;->G()V

    .line 94
    .line 95
    .line 96
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    if-eqz v7, :cond_2

    .line 101
    .line 102
    invoke-interface {v1, v6}, Lz0/n;->H(Loi/a;)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    invoke-interface {v1}, Lz0/n;->r()V

    .line 107
    .line 108
    .line 109
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 110
    .line 111
    invoke-static {v3, v6, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 112
    .line 113
    .line 114
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 115
    .line 116
    invoke-static {v5, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 124
    .line 125
    invoke-static {v1, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 126
    .line 127
    .line 128
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 129
    .line 130
    invoke-static {v1, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 131
    .line 132
    .line 133
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 134
    .line 135
    invoke-static {v2, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 136
    .line 137
    .line 138
    move-object/from16 v2, p0

    .line 139
    .line 140
    iget-object v2, v2, Lcom/apple/android/music/library3/v0$a;->a:Lcom/apple/android/music/library3/H;

    .line 141
    .line 142
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 143
    .line 144
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    check-cast v3, Lbc/g;

    .line 149
    .line 150
    iget-object v3, v3, Lbc/g;->i:Lg8/a;

    .line 151
    .line 152
    invoke-virtual {v3, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 153
    .line 154
    .line 155
    move-result-object v21

    .line 156
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 157
    .line 158
    invoke-interface {v1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    check-cast v3, Lbc/a;

    .line 163
    .line 164
    iget-wide v3, v3, Lbc/a;->z:J

    .line 165
    .line 166
    new-instance v13, LK1/h;

    .line 167
    .line 168
    const/4 v5, 0x3

    .line 169
    invoke-direct {v13, v5}, LK1/h;-><init>(I)V

    .line 170
    .line 171
    .line 172
    const/16 v24, 0x0

    .line 173
    .line 174
    const v25, 0x1fbfa

    .line 175
    .line 176
    .line 177
    iget-object v2, v2, Lcom/apple/android/music/library3/H;->a:Ljava/lang/String;

    .line 178
    .line 179
    move-object/from16 v22, v1

    .line 180
    .line 181
    move-object v1, v2

    .line 182
    const/4 v2, 0x0

    .line 183
    const-wide/16 v5, 0x0

    .line 184
    .line 185
    const/4 v7, 0x0

    .line 186
    const/4 v8, 0x0

    .line 187
    const/4 v9, 0x0

    .line 188
    const-wide/16 v10, 0x0

    .line 189
    .line 190
    const/4 v12, 0x0

    .line 191
    const-wide/16 v14, 0x0

    .line 192
    .line 193
    const/16 v16, 0x0

    .line 194
    .line 195
    const/16 v17, 0x0

    .line 196
    .line 197
    const/16 v18, 0x0

    .line 198
    .line 199
    const/16 v19, 0x0

    .line 200
    .line 201
    const/16 v20, 0x0

    .line 202
    .line 203
    const/16 v23, 0x0

    .line 204
    .line 205
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 206
    .line 207
    .line 208
    move-object/from16 v1, v22

    .line 209
    .line 210
    const v2, 0x7f07013f

    .line 211
    .line 212
    .line 213
    invoke-static {v1, v2}, LE1/M;->f(Lz0/n;I)F

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    invoke-static {v0, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v0, v1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 222
    .line 223
    .line 224
    invoke-interface {v1}, Lz0/n;->u()V

    .line 225
    .line 226
    .line 227
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 228
    .line 229
    return-object v0

    .line 230
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 231
    .line 232
    .line 233
    const/4 v0, 0x0

    .line 234
    throw v0
.end method
