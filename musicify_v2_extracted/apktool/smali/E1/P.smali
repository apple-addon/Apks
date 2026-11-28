.class public final LE1/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LE1/E;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE1/P$a;,
        LE1/P$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/view/View;

.field public final b:LE1/r;

.field public final c:LE1/V;

.field public d:Z

.field public e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Ljava/util/List<",
            "+",
            "LE1/j;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LE1/p;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public g:LE1/L;

.field public h:LE1/q;

.field public final i:Ljava/util/ArrayList;

.field public final j:Ljava/lang/Object;

.field public k:Landroid/graphics/Rect;

.field public final l:LE1/f;

.field public final m:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "LE1/P$a;",
            ">;"
        }
    .end annotation
.end field

.field public n:LE1/O;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroidx/compose/ui/platform/a;)V
    .locals 5

    .line 1
    new-instance v0, LE1/r;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LE1/r;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, LE1/V;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, v1, v3}, LE1/V;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LE1/P;->a:Landroid/view/View;

    .line 20
    .line 21
    iput-object v0, p0, LE1/P;->b:LE1/r;

    .line 22
    .line 23
    iput-object v2, p0, LE1/P;->c:LE1/V;

    .line 24
    .line 25
    sget-object p1, LE1/T;->a:LE1/T;

    .line 26
    .line 27
    iput-object p1, p0, LE1/P;->e:Loi/l;

    .line 28
    .line 29
    sget-object p1, LE1/U;->a:LE1/U;

    .line 30
    .line 31
    iput-object p1, p0, LE1/P;->f:Loi/l;

    .line 32
    .line 33
    new-instance p1, LE1/L;

    .line 34
    .line 35
    sget-wide v1, Lz1/W;->b:J

    .line 36
    .line 37
    const/4 v3, 0x4

    .line 38
    const-string v4, ""

    .line 39
    .line 40
    invoke-direct {p1, v3, v1, v2, v4}, LE1/L;-><init>(IJLjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, LE1/P;->g:LE1/L;

    .line 44
    .line 45
    sget-object p1, LE1/q;->g:LE1/q;

    .line 46
    .line 47
    iput-object p1, p0, LE1/P;->h:LE1/q;

    .line 48
    .line 49
    new-instance p1, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, LE1/P;->i:Ljava/util/ArrayList;

    .line 55
    .line 56
    sget-object p1, Lai/m;->NONE:Lai/m;

    .line 57
    .line 58
    new-instance v1, LE1/Q;

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-direct {v1, p0, v2}, LE1/Q;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    invoke-static {p1, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, LE1/P;->j:Ljava/lang/Object;

    .line 69
    .line 70
    new-instance p1, LE1/f;

    .line 71
    .line 72
    invoke-direct {p1, p2, v0}, LE1/f;-><init>(Landroidx/compose/ui/platform/a;LE1/r;)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, LE1/P;->l:LE1/f;

    .line 76
    .line 77
    new-instance p1, LB0/c;

    .line 78
    .line 79
    const/16 p2, 0x10

    .line 80
    .line 81
    new-array p2, p2, [LE1/P$a;

    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    invoke-direct {p1, v0, p2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iput-object p1, p0, LE1/P;->m:LB0/c;

    .line 88
    .line 89
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    sget-object v0, LE1/P$a;->StartInput:LE1/P$a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LE1/P;->i(LE1/P$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(LE1/L;LE1/B;Lz1/Q;Lb0/s1;LU0/d;LU0/d;)V
    .locals 1

    .line 1
    iget-object p0, p0, LE1/P;->l:LE1/f;

    .line 2
    .line 3
    iget-object v0, p0, LE1/f;->c:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iput-object p1, p0, LE1/f;->j:LE1/L;

    .line 7
    .line 8
    iput-object p2, p0, LE1/f;->l:LE1/B;

    .line 9
    .line 10
    iput-object p3, p0, LE1/f;->k:Lz1/Q;

    .line 11
    .line 12
    iput-object p4, p0, LE1/f;->m:Loi/l;

    .line 13
    .line 14
    iput-object p5, p0, LE1/f;->n:LU0/d;

    .line 15
    .line 16
    iput-object p6, p0, LE1/f;->o:LU0/d;

    .line 17
    .line 18
    iget-boolean p1, p0, LE1/f;->e:Z

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iget-boolean p1, p0, LE1/f;->d:Z

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :goto_0
    invoke-virtual {p0}, LE1/f;->a()V

    .line 30
    .line 31
    .line 32
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit v0

    .line 37
    throw p0
.end method

.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LE1/P;->d:Z

    .line 3
    .line 4
    sget-object v0, LE1/P$c;->a:LE1/P$c;

    .line 5
    .line 6
    iput-object v0, p0, LE1/P;->e:Loi/l;

    .line 7
    .line 8
    sget-object v0, LE1/P$d;->a:LE1/P$d;

    .line 9
    .line 10
    iput-object v0, p0, LE1/P;->f:Loi/l;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, LE1/P;->k:Landroid/graphics/Rect;

    .line 14
    .line 15
    sget-object v0, LE1/P$a;->StopInput:LE1/P$a;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, LE1/P;->i(LE1/P$a;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final d(LE1/L;LE1/L;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LE1/P;->g:LE1/L;

    .line 3
    .line 4
    iget-wide v1, v1, LE1/L;->b:J

    .line 5
    .line 6
    iget-wide v3, p2, LE1/L;->b:J

    .line 7
    .line 8
    invoke-static {v1, v2, v3, v4}, Lz1/W;->c(JJ)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, LE1/P;->g:LE1/L;

    .line 16
    .line 17
    iget-object v1, v1, LE1/L;->c:Lz1/W;

    .line 18
    .line 19
    iget-object v3, p2, LE1/L;->c:Lz1/W;

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v1, v2

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    move v1, v0

    .line 31
    :goto_1
    iput-object p2, p0, LE1/P;->g:LE1/L;

    .line 32
    .line 33
    iget-object v3, p0, LE1/P;->i:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    move v4, v2

    .line 40
    :goto_2
    if-ge v4, v3, :cond_3

    .line 41
    .line 42
    iget-object v5, p0, LE1/P;->i:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    check-cast v5, Ljava/lang/ref/WeakReference;

    .line 49
    .line 50
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, LE1/F;

    .line 55
    .line 56
    if-eqz v5, :cond_2

    .line 57
    .line 58
    iput-object p2, v5, LE1/F;->d:LE1/L;

    .line 59
    .line 60
    :cond_2
    add-int/2addr v4, v0

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    iget-object v3, p0, LE1/P;->l:LE1/f;

    .line 63
    .line 64
    iget-object v4, v3, LE1/f;->c:Ljava/lang/Object;

    .line 65
    .line 66
    monitor-enter v4

    .line 67
    const/4 v5, 0x0

    .line 68
    :try_start_0
    iput-object v5, v3, LE1/f;->j:LE1/L;

    .line 69
    .line 70
    iput-object v5, v3, LE1/f;->l:LE1/B;

    .line 71
    .line 72
    iput-object v5, v3, LE1/f;->k:Lz1/Q;

    .line 73
    .line 74
    sget-object v6, LE1/d;->a:LE1/d;

    .line 75
    .line 76
    iput-object v6, v3, LE1/f;->m:Loi/l;

    .line 77
    .line 78
    iput-object v5, v3, LE1/f;->n:LU0/d;

    .line 79
    .line 80
    iput-object v5, v3, LE1/f;->o:LU0/d;

    .line 81
    .line 82
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    monitor-exit v4

    .line 85
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    const/4 v4, -0x1

    .line 90
    if-eqz v3, :cond_6

    .line 91
    .line 92
    if-eqz v1, :cond_e

    .line 93
    .line 94
    iget-object p1, p0, LE1/P;->b:LE1/r;

    .line 95
    .line 96
    iget-wide v0, p2, LE1/L;->b:J

    .line 97
    .line 98
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    iget-wide v1, p2, LE1/L;->b:J

    .line 103
    .line 104
    invoke-static {v1, v2}, Lz1/W;->f(J)I

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    iget-object v1, p0, LE1/P;->g:LE1/L;

    .line 109
    .line 110
    iget-object v1, v1, LE1/L;->c:Lz1/W;

    .line 111
    .line 112
    if-eqz v1, :cond_4

    .line 113
    .line 114
    iget-wide v1, v1, Lz1/W;->a:J

    .line 115
    .line 116
    invoke-static {v1, v2}, Lz1/W;->g(J)I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    goto :goto_3

    .line 121
    :cond_4
    move v1, v4

    .line 122
    :goto_3
    iget-object p0, p0, LE1/P;->g:LE1/L;

    .line 123
    .line 124
    iget-object p0, p0, LE1/L;->c:Lz1/W;

    .line 125
    .line 126
    if-eqz p0, :cond_5

    .line 127
    .line 128
    iget-wide v2, p0, Lz1/W;->a:J

    .line 129
    .line 130
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    :cond_5
    invoke-virtual {p1, v0, p2, v1, v4}, LE1/r;->a(IIII)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_6
    if-eqz p1, :cond_8

    .line 139
    .line 140
    iget-object v1, p1, LE1/L;->a:Lz1/c;

    .line 141
    .line 142
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 143
    .line 144
    iget-object v3, p2, LE1/L;->a:Lz1/c;

    .line 145
    .line 146
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 147
    .line 148
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_7

    .line 153
    .line 154
    iget-wide v5, p1, LE1/L;->b:J

    .line 155
    .line 156
    iget-wide v7, p2, LE1/L;->b:J

    .line 157
    .line 158
    invoke-static {v5, v6, v7, v8}, Lz1/W;->c(JJ)Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-eqz v1, :cond_8

    .line 163
    .line 164
    iget-object p1, p1, LE1/L;->c:Lz1/W;

    .line 165
    .line 166
    iget-object p2, p2, LE1/L;->c:Lz1/W;

    .line 167
    .line 168
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    if-nez p1, :cond_8

    .line 173
    .line 174
    :cond_7
    iget-object p0, p0, LE1/P;->b:LE1/r;

    .line 175
    .line 176
    iget-object p1, p0, LE1/r;->b:Ljava/lang/Object;

    .line 177
    .line 178
    invoke-interface {p1}, Lai/k;->getValue()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 183
    .line 184
    iget-object p0, p0, LE1/r;->a:Landroid/view/View;

    .line 185
    .line 186
    invoke-virtual {p1, p0}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_8
    iget-object p1, p0, LE1/P;->i:Ljava/util/ArrayList;

    .line 191
    .line 192
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    :goto_4
    if-ge v2, p1, :cond_e

    .line 197
    .line 198
    iget-object p2, p0, LE1/P;->i:Ljava/util/ArrayList;

    .line 199
    .line 200
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    check-cast p2, Ljava/lang/ref/WeakReference;

    .line 205
    .line 206
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    check-cast p2, LE1/F;

    .line 211
    .line 212
    if-eqz p2, :cond_d

    .line 213
    .line 214
    iget-object v1, p0, LE1/P;->g:LE1/L;

    .line 215
    .line 216
    iget-object v3, p0, LE1/P;->b:LE1/r;

    .line 217
    .line 218
    iget-boolean v5, p2, LE1/F;->h:Z

    .line 219
    .line 220
    if-nez v5, :cond_9

    .line 221
    .line 222
    goto :goto_7

    .line 223
    :cond_9
    iput-object v1, p2, LE1/F;->d:LE1/L;

    .line 224
    .line 225
    iget-boolean v5, p2, LE1/F;->f:Z

    .line 226
    .line 227
    if-eqz v5, :cond_a

    .line 228
    .line 229
    iget p2, p2, LE1/F;->e:I

    .line 230
    .line 231
    invoke-static {v1}, LE1/s;->g(LE1/L;)Landroid/view/inputmethod/ExtractedText;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    iget-object v6, v3, LE1/r;->b:Ljava/lang/Object;

    .line 236
    .line 237
    invoke-interface {v6}, Lai/k;->getValue()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    check-cast v6, Landroid/view/inputmethod/InputMethodManager;

    .line 242
    .line 243
    iget-object v7, v3, LE1/r;->a:Landroid/view/View;

    .line 244
    .line 245
    invoke-virtual {v6, v7, p2, v5}, Landroid/view/inputmethod/InputMethodManager;->updateExtractedText(Landroid/view/View;ILandroid/view/inputmethod/ExtractedText;)V

    .line 246
    .line 247
    .line 248
    :cond_a
    iget-object p2, v1, LE1/L;->c:Lz1/W;

    .line 249
    .line 250
    if-eqz p2, :cond_b

    .line 251
    .line 252
    iget-wide v5, p2, Lz1/W;->a:J

    .line 253
    .line 254
    invoke-static {v5, v6}, Lz1/W;->g(J)I

    .line 255
    .line 256
    .line 257
    move-result p2

    .line 258
    goto :goto_5

    .line 259
    :cond_b
    move p2, v4

    .line 260
    :goto_5
    iget-object v5, v1, LE1/L;->c:Lz1/W;

    .line 261
    .line 262
    if-eqz v5, :cond_c

    .line 263
    .line 264
    iget-wide v5, v5, Lz1/W;->a:J

    .line 265
    .line 266
    invoke-static {v5, v6}, Lz1/W;->f(J)I

    .line 267
    .line 268
    .line 269
    move-result v5

    .line 270
    goto :goto_6

    .line 271
    :cond_c
    move v5, v4

    .line 272
    :goto_6
    iget-wide v6, v1, LE1/L;->b:J

    .line 273
    .line 274
    invoke-static {v6, v7}, Lz1/W;->g(J)I

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    invoke-static {v6, v7}, Lz1/W;->f(J)I

    .line 279
    .line 280
    .line 281
    move-result v6

    .line 282
    invoke-virtual {v3, v1, v6, p2, v5}, LE1/r;->a(IIII)V

    .line 283
    .line 284
    .line 285
    :cond_d
    :goto_7
    add-int/2addr v2, v0

    .line 286
    goto :goto_4

    .line 287
    :cond_e
    return-void

    .line 288
    :catchall_0
    move-exception p0

    .line 289
    monitor-exit v4

    .line 290
    throw p0
.end method

.method public final e()V
    .locals 1

    .line 1
    sget-object v0, LE1/P$a;->HideKeyboard:LE1/P$a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LE1/P;->i(LE1/P$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    sget-object v0, LE1/P$a;->ShowKeyboard:LE1/P$a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LE1/P;->i(LE1/P$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(LE1/L;LE1/q;Lb0/r1;LBa/a0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LE1/P;->d:Z

    .line 3
    .line 4
    iput-object p1, p0, LE1/P;->g:LE1/L;

    .line 5
    .line 6
    iput-object p2, p0, LE1/P;->h:LE1/q;

    .line 7
    .line 8
    iput-object p3, p0, LE1/P;->e:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, LE1/P;->f:Loi/l;

    .line 11
    .line 12
    sget-object p1, LE1/P$a;->StartInput:LE1/P$a;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LE1/P;->i(LE1/P$a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final h(LU0/d;)V
    .locals 4
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v1, p1, LU0/d;->a:F

    .line 4
    .line 5
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p1, LU0/d;->b:F

    .line 10
    .line 11
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    iget v3, p1, LU0/d;->c:F

    .line 16
    .line 17
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    iget p1, p1, LU0/d;->d:F

    .line 22
    .line 23
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-direct {v0, v1, v2, v3, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, LE1/P;->k:Landroid/graphics/Rect;

    .line 31
    .line 32
    iget-object p1, p0, LE1/P;->i:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    iget-object p1, p0, LE1/P;->k:Landroid/graphics/Rect;

    .line 41
    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    new-instance v0, Landroid/graphics/Rect;

    .line 45
    .line 46
    invoke-direct {v0, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, LE1/P;->a:Landroid/view/View;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public final i(LE1/P$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE1/P;->m:LB0/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LE1/P;->n:LE1/O;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    new-instance p1, LE1/O;

    .line 11
    .line 12
    invoke-direct {p1, p0}, LE1/O;-><init>(LE1/P;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LE1/P;->c:LE1/V;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LE1/V;->execute(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LE1/P;->n:LE1/O;

    .line 21
    .line 22
    :cond_0
    return-void
.end method
