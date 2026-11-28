.class public final LQ0/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/h;
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ0/a$a;,
        LQ0/a$b;,
        LQ0/a$c;
    }
.end annotation


# instance fields
.field public H:Z

.field public final L:LJ4/c;

.field public final a:Landroidx/compose/ui/platform/a;

.field public final b:Landroidx/compose/ui/platform/a$d;

.field public c:LQ0/f;

.field public final d:Ljava/util/ArrayList;

.field public final e:J

.field public f:LQ0/a$a;

.field public g:Z

.field public final h:LPj/c;

.field public final j:Landroid/os/Handler;

.field public k:LF/B;

.field public l:J

.field public final x:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "Lp1/X0;",
            ">;"
        }
    .end annotation
.end field

.field public y:Lp1/X0;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a;Landroidx/compose/ui/platform/a$d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ0/a;->a:Landroidx/compose/ui/platform/a;

    .line 5
    .line 6
    iput-object p2, p0, LQ0/a;->b:Landroidx/compose/ui/platform/a$d;

    .line 7
    .line 8
    new-instance p2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, LQ0/a;->d:Ljava/util/ArrayList;

    .line 14
    .line 15
    const-wide/16 v0, 0x64

    .line 16
    .line 17
    iput-wide v0, p0, LQ0/a;->e:J

    .line 18
    .line 19
    sget-object p2, LQ0/a$a;->SHOW_ORIGINAL:LQ0/a$a;

    .line 20
    .line 21
    iput-object p2, p0, LQ0/a;->f:LQ0/a$a;

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    iput-boolean p2, p0, LQ0/a;->g:Z

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v1, 0x6

    .line 28
    invoke-static {p2, v1, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    iput-object p2, p0, LQ0/a;->h:LPj/c;

    .line 33
    .line 34
    new-instance p2, Landroid/os/Handler;

    .line 35
    .line 36
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-direct {p2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, LQ0/a;->j:Landroid/os/Handler;

    .line 44
    .line 45
    sget-object p2, LF/l;->a:LF/B;

    .line 46
    .line 47
    const-string v0, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>"

    .line 48
    .line 49
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iput-object p2, p0, LQ0/a;->k:LF/B;

    .line 53
    .line 54
    new-instance v1, LF/B;

    .line 55
    .line 56
    invoke-direct {v1}, LF/B;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v1, p0, LQ0/a;->x:LF/B;

    .line 60
    .line 61
    new-instance v1, Lp1/X0;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Lw1/B;->a()Lw1/y;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-direct {v1, p1, p2}, Lp1/X0;-><init>(Lw1/y;LF/k;)V

    .line 75
    .line 76
    .line 77
    iput-object v1, p0, LQ0/a;->y:Lp1/X0;

    .line 78
    .line 79
    new-instance p1, LJ4/c;

    .line 80
    .line 81
    const/4 p2, 0x2

    .line 82
    invoke-direct {p1, p0, p2}, LJ4/c;-><init>(Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, LQ0/a;->L:LJ4/c;

    .line 86
    .line 87
    return-void
.end method


# virtual methods
.method public final a(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, LQ0/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LQ0/c;

    .line 7
    .line 8
    iget v1, v0, LQ0/c;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LQ0/c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LQ0/c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LQ0/c;-><init>(LQ0/a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LQ0/c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LQ0/c;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object v2, v0, LQ0/c;->a:LPj/j;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object v2, v0, LQ0/c;->a:LPj/j;

    .line 54
    .line 55
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, LQ0/a;->h:LPj/c;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    new-instance v2, LPj/c$a;

    .line 68
    .line 69
    invoke-direct {v2, p1}, LPj/c$a;-><init>(LPj/c;)V

    .line 70
    .line 71
    .line 72
    :cond_4
    :goto_1
    iput-object v2, v0, LQ0/c;->a:LPj/j;

    .line 73
    .line 74
    iput v4, v0, LQ0/c;->d:I

    .line 75
    .line 76
    invoke-interface {v2, v0}, LPj/j;->a(Lgi/c;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v1, :cond_5

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_5
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_8

    .line 90
    .line 91
    invoke-interface {v2}, LPj/j;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, LQ0/a;->e()Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_6

    .line 99
    .line 100
    invoke-virtual {p0}, LQ0/a;->f()V

    .line 101
    .line 102
    .line 103
    :cond_6
    iget-boolean p1, p0, LQ0/a;->H:Z

    .line 104
    .line 105
    if-nez p1, :cond_7

    .line 106
    .line 107
    iput-boolean v4, p0, LQ0/a;->H:Z

    .line 108
    .line 109
    iget-object p1, p0, LQ0/a;->j:Landroid/os/Handler;

    .line 110
    .line 111
    iget-object v5, p0, LQ0/a;->L:LJ4/c;

    .line 112
    .line 113
    invoke-virtual {p1, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 114
    .line 115
    .line 116
    :cond_7
    iput-object v2, v0, LQ0/c;->a:LPj/j;

    .line 117
    .line 118
    iput v3, v0, LQ0/c;->d:I

    .line 119
    .line 120
    iget-wide v5, p0, LQ0/a;->e:J

    .line 121
    .line 122
    invoke-static {v5, v6, v0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-ne p1, v1, :cond_4

    .line 127
    .line 128
    :goto_3
    return-object v1

    .line 129
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0
.end method

.method public final b(LF/k;)V
    .locals 35
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/k<",
            "Lw1/A;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, LF/k;->b:[I

    .line 6
    .line 7
    iget-object v3, v1, LF/k;->a:[J

    .line 8
    .line 9
    array-length v4, v3

    .line 10
    add-int/lit8 v4, v4, -0x2

    .line 11
    .line 12
    if-ltz v4, :cond_17

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    :goto_0
    aget-wide v7, v3, v6

    .line 16
    .line 17
    not-long v9, v7

    .line 18
    const/4 v11, 0x7

    .line 19
    shl-long/2addr v9, v11

    .line 20
    and-long/2addr v9, v7

    .line 21
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    and-long/2addr v9, v12

    .line 27
    cmp-long v9, v9, v12

    .line 28
    .line 29
    if-eqz v9, :cond_16

    .line 30
    .line 31
    sub-int v9, v6, v4

    .line 32
    .line 33
    not-int v9, v9

    .line 34
    ushr-int/lit8 v9, v9, 0x1f

    .line 35
    .line 36
    const/16 v10, 0x8

    .line 37
    .line 38
    rsub-int/lit8 v9, v9, 0x8

    .line 39
    .line 40
    const/4 v14, 0x0

    .line 41
    :goto_1
    if-ge v14, v9, :cond_15

    .line 42
    .line 43
    const-wide/16 v15, 0xff

    .line 44
    .line 45
    and-long v17, v7, v15

    .line 46
    .line 47
    const-wide/16 v19, 0x80

    .line 48
    .line 49
    cmp-long v17, v17, v19

    .line 50
    .line 51
    if-gez v17, :cond_14

    .line 52
    .line 53
    shl-int/lit8 v17, v6, 0x3

    .line 54
    .line 55
    add-int v17, v17, v14

    .line 56
    .line 57
    aget v5, v2, v17

    .line 58
    .line 59
    move/from16 v17, v11

    .line 60
    .line 61
    iget-object v11, v0, LQ0/a;->x:LF/B;

    .line 62
    .line 63
    invoke-virtual {v11, v5}, LF/k;->b(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    check-cast v11, Lp1/X0;

    .line 68
    .line 69
    invoke-virtual {v1, v5}, LF/k;->b(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    check-cast v5, Lw1/A;

    .line 74
    .line 75
    const/16 v21, 0x0

    .line 76
    .line 77
    if-eqz v5, :cond_0

    .line 78
    .line 79
    iget-object v5, v5, Lw1/A;->a:Lw1/y;

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_0
    move-object/from16 v5, v21

    .line 83
    .line 84
    :goto_2
    if-eqz v5, :cond_13

    .line 85
    .line 86
    move-wide/from16 v22, v12

    .line 87
    .line 88
    iget-object v12, v5, Lw1/y;->d:Lw1/q;

    .line 89
    .line 90
    const-string v13, "Invalid content capture ID"

    .line 91
    .line 92
    iget v5, v5, Lw1/y;->g:I

    .line 93
    .line 94
    move-wide/from16 v24, v15

    .line 95
    .line 96
    iget-object v15, v12, Lw1/q;->a:LF/K;

    .line 97
    .line 98
    if-nez v11, :cond_9

    .line 99
    .line 100
    iget-object v11, v15, LF/V;->b:[Ljava/lang/Object;

    .line 101
    .line 102
    iget-object v15, v15, LF/V;->a:[J

    .line 103
    .line 104
    move/from16 v16, v10

    .line 105
    .line 106
    array-length v10, v15

    .line 107
    add-int/lit8 v10, v10, -0x2

    .line 108
    .line 109
    move-object/from16 v26, v2

    .line 110
    .line 111
    move-object/from16 v27, v3

    .line 112
    .line 113
    if-ltz v10, :cond_8

    .line 114
    .line 115
    const/4 v1, 0x0

    .line 116
    :goto_3
    aget-wide v2, v15, v1

    .line 117
    .line 118
    move-wide/from16 v28, v7

    .line 119
    .line 120
    not-long v7, v2

    .line 121
    shl-long v7, v7, v17

    .line 122
    .line 123
    and-long/2addr v7, v2

    .line 124
    and-long v7, v7, v22

    .line 125
    .line 126
    cmp-long v7, v7, v22

    .line 127
    .line 128
    if-eqz v7, :cond_7

    .line 129
    .line 130
    sub-int v7, v1, v10

    .line 131
    .line 132
    not-int v7, v7

    .line 133
    ushr-int/lit8 v7, v7, 0x1f

    .line 134
    .line 135
    rsub-int/lit8 v7, v7, 0x8

    .line 136
    .line 137
    const/4 v8, 0x0

    .line 138
    :goto_4
    if-ge v8, v7, :cond_6

    .line 139
    .line 140
    and-long v30, v2, v24

    .line 141
    .line 142
    cmp-long v30, v30, v19

    .line 143
    .line 144
    if-gez v30, :cond_4

    .line 145
    .line 146
    shl-int/lit8 v30, v1, 0x3

    .line 147
    .line 148
    add-int v30, v30, v8

    .line 149
    .line 150
    aget-object v30, v11, v30

    .line 151
    .line 152
    move-wide/from16 v31, v2

    .line 153
    .line 154
    move-object/from16 v2, v30

    .line 155
    .line 156
    check-cast v2, Lw1/K;

    .line 157
    .line 158
    sget-object v3, Lw1/D;->B:Lw1/K;

    .line 159
    .line 160
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_5

    .line 165
    .line 166
    invoke-static {v12, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    check-cast v2, Ljava/util/List;

    .line 171
    .line 172
    if-eqz v2, :cond_1

    .line 173
    .line 174
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    check-cast v2, Lz1/c;

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_1
    move-object/from16 v2, v21

    .line 182
    .line 183
    :goto_5
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    iget-object v3, v0, LQ0/a;->c:LQ0/f;

    .line 188
    .line 189
    if-nez v3, :cond_2

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :cond_2
    move-object/from16 v33, v13

    .line 193
    .line 194
    move/from16 v30, v14

    .line 195
    .line 196
    int-to-long v13, v5

    .line 197
    invoke-interface {v3, v13, v14}, LQ0/f;->e(J)Landroid/view/autofill/AutofillId;

    .line 198
    .line 199
    .line 200
    move-result-object v13

    .line 201
    if-eqz v13, :cond_3

    .line 202
    .line 203
    invoke-interface {v3, v13, v2}, LQ0/f;->c(Landroid/view/autofill/AutofillId;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    goto :goto_7

    .line 207
    :cond_3
    invoke-static/range {v33 .. v33}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    throw v0

    .line 212
    :cond_4
    move-wide/from16 v31, v2

    .line 213
    .line 214
    :cond_5
    :goto_6
    move-object/from16 v33, v13

    .line 215
    .line 216
    move/from16 v30, v14

    .line 217
    .line 218
    :goto_7
    shr-long v2, v31, v16

    .line 219
    .line 220
    add-int/lit8 v8, v8, 0x1

    .line 221
    .line 222
    move/from16 v14, v30

    .line 223
    .line 224
    move-object/from16 v13, v33

    .line 225
    .line 226
    goto :goto_4

    .line 227
    :cond_6
    move-object/from16 v33, v13

    .line 228
    .line 229
    move/from16 v30, v14

    .line 230
    .line 231
    move/from16 v2, v16

    .line 232
    .line 233
    if-ne v7, v2, :cond_12

    .line 234
    .line 235
    goto :goto_8

    .line 236
    :cond_7
    move-object/from16 v33, v13

    .line 237
    .line 238
    move/from16 v30, v14

    .line 239
    .line 240
    :goto_8
    if-eq v1, v10, :cond_12

    .line 241
    .line 242
    add-int/lit8 v1, v1, 0x1

    .line 243
    .line 244
    move-wide/from16 v7, v28

    .line 245
    .line 246
    move/from16 v14, v30

    .line 247
    .line 248
    move-object/from16 v13, v33

    .line 249
    .line 250
    const/16 v16, 0x8

    .line 251
    .line 252
    goto/16 :goto_3

    .line 253
    .line 254
    :cond_8
    move-wide/from16 v28, v7

    .line 255
    .line 256
    move/from16 v30, v14

    .line 257
    .line 258
    goto/16 :goto_11

    .line 259
    .line 260
    :cond_9
    move-object/from16 v26, v2

    .line 261
    .line 262
    move-object/from16 v27, v3

    .line 263
    .line 264
    move-wide/from16 v28, v7

    .line 265
    .line 266
    move-object/from16 v33, v13

    .line 267
    .line 268
    move/from16 v30, v14

    .line 269
    .line 270
    iget-object v1, v15, LF/V;->b:[Ljava/lang/Object;

    .line 271
    .line 272
    iget-object v2, v15, LF/V;->a:[J

    .line 273
    .line 274
    array-length v3, v2

    .line 275
    add-int/lit8 v3, v3, -0x2

    .line 276
    .line 277
    if-ltz v3, :cond_12

    .line 278
    .line 279
    const/4 v7, 0x0

    .line 280
    :goto_9
    aget-wide v13, v2, v7

    .line 281
    .line 282
    move-object v8, v1

    .line 283
    move-object v10, v2

    .line 284
    not-long v1, v13

    .line 285
    shl-long v1, v1, v17

    .line 286
    .line 287
    and-long/2addr v1, v13

    .line 288
    and-long v1, v1, v22

    .line 289
    .line 290
    cmp-long v1, v1, v22

    .line 291
    .line 292
    if-eqz v1, :cond_11

    .line 293
    .line 294
    sub-int v1, v7, v3

    .line 295
    .line 296
    not-int v1, v1

    .line 297
    ushr-int/lit8 v1, v1, 0x1f

    .line 298
    .line 299
    const/16 v16, 0x8

    .line 300
    .line 301
    rsub-int/lit8 v1, v1, 0x8

    .line 302
    .line 303
    const/4 v2, 0x0

    .line 304
    :goto_a
    if-ge v2, v1, :cond_10

    .line 305
    .line 306
    and-long v31, v13, v24

    .line 307
    .line 308
    cmp-long v15, v31, v19

    .line 309
    .line 310
    if-gez v15, :cond_e

    .line 311
    .line 312
    shl-int/lit8 v15, v7, 0x3

    .line 313
    .line 314
    add-int/2addr v15, v2

    .line 315
    aget-object v15, v8, v15

    .line 316
    .line 317
    check-cast v15, Lw1/K;

    .line 318
    .line 319
    move/from16 v31, v2

    .line 320
    .line 321
    sget-object v2, Lw1/D;->B:Lw1/K;

    .line 322
    .line 323
    invoke-static {v15, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v15

    .line 327
    if-eqz v15, :cond_f

    .line 328
    .line 329
    iget-object v15, v11, Lp1/X0;->a:Lw1/q;

    .line 330
    .line 331
    invoke-static {v15, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v15

    .line 335
    check-cast v15, Ljava/util/List;

    .line 336
    .line 337
    if-eqz v15, :cond_a

    .line 338
    .line 339
    invoke-static {v15}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v15

    .line 343
    check-cast v15, Lz1/c;

    .line 344
    .line 345
    goto :goto_b

    .line 346
    :cond_a
    move-object/from16 v15, v21

    .line 347
    .line 348
    :goto_b
    invoke-static {v12, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    check-cast v2, Ljava/util/List;

    .line 353
    .line 354
    if-eqz v2, :cond_b

    .line 355
    .line 356
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    check-cast v2, Lz1/c;

    .line 361
    .line 362
    goto :goto_c

    .line 363
    :cond_b
    move-object/from16 v2, v21

    .line 364
    .line 365
    :goto_c
    invoke-static {v15, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v15

    .line 369
    if-nez v15, :cond_f

    .line 370
    .line 371
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    iget-object v15, v0, LQ0/a;->c:LQ0/f;

    .line 376
    .line 377
    if-nez v15, :cond_c

    .line 378
    .line 379
    goto :goto_e

    .line 380
    :cond_c
    move-object/from16 v34, v10

    .line 381
    .line 382
    move-object/from16 v32, v11

    .line 383
    .line 384
    int-to-long v10, v5

    .line 385
    invoke-interface {v15, v10, v11}, LQ0/f;->e(J)Landroid/view/autofill/AutofillId;

    .line 386
    .line 387
    .line 388
    move-result-object v10

    .line 389
    if-eqz v10, :cond_d

    .line 390
    .line 391
    invoke-interface {v15, v10, v2}, LQ0/f;->c(Landroid/view/autofill/AutofillId;Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    goto :goto_d

    .line 395
    :cond_d
    invoke-static/range {v33 .. v33}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    throw v0

    .line 400
    :goto_d
    const/16 v2, 0x8

    .line 401
    .line 402
    goto :goto_f

    .line 403
    :cond_e
    move/from16 v31, v2

    .line 404
    .line 405
    :cond_f
    :goto_e
    move-object/from16 v34, v10

    .line 406
    .line 407
    move-object/from16 v32, v11

    .line 408
    .line 409
    goto :goto_d

    .line 410
    :goto_f
    shr-long/2addr v13, v2

    .line 411
    add-int/lit8 v10, v31, 0x1

    .line 412
    .line 413
    move v2, v10

    .line 414
    move-object/from16 v11, v32

    .line 415
    .line 416
    move-object/from16 v10, v34

    .line 417
    .line 418
    goto :goto_a

    .line 419
    :cond_10
    move-object/from16 v34, v10

    .line 420
    .line 421
    move-object/from16 v32, v11

    .line 422
    .line 423
    const/16 v2, 0x8

    .line 424
    .line 425
    if-ne v1, v2, :cond_12

    .line 426
    .line 427
    goto :goto_10

    .line 428
    :cond_11
    move-object/from16 v34, v10

    .line 429
    .line 430
    move-object/from16 v32, v11

    .line 431
    .line 432
    :goto_10
    if-eq v7, v3, :cond_12

    .line 433
    .line 434
    add-int/lit8 v7, v7, 0x1

    .line 435
    .line 436
    move-object v1, v8

    .line 437
    move-object/from16 v11, v32

    .line 438
    .line 439
    move-object/from16 v2, v34

    .line 440
    .line 441
    goto/16 :goto_9

    .line 442
    .line 443
    :cond_12
    :goto_11
    const/16 v2, 0x8

    .line 444
    .line 445
    goto :goto_12

    .line 446
    :cond_13
    const-string v0, "no value for specified key"

    .line 447
    .line 448
    invoke-static {v0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    throw v0

    .line 453
    :cond_14
    move-object/from16 v26, v2

    .line 454
    .line 455
    move-object/from16 v27, v3

    .line 456
    .line 457
    move-wide/from16 v28, v7

    .line 458
    .line 459
    move/from16 v17, v11

    .line 460
    .line 461
    move-wide/from16 v22, v12

    .line 462
    .line 463
    move/from16 v30, v14

    .line 464
    .line 465
    move v2, v10

    .line 466
    :goto_12
    shr-long v7, v28, v2

    .line 467
    .line 468
    add-int/lit8 v14, v30, 0x1

    .line 469
    .line 470
    move-object/from16 v1, p1

    .line 471
    .line 472
    move v10, v2

    .line 473
    move/from16 v11, v17

    .line 474
    .line 475
    move-wide/from16 v12, v22

    .line 476
    .line 477
    move-object/from16 v2, v26

    .line 478
    .line 479
    move-object/from16 v3, v27

    .line 480
    .line 481
    goto/16 :goto_1

    .line 482
    .line 483
    :cond_15
    move-object/from16 v26, v2

    .line 484
    .line 485
    move-object/from16 v27, v3

    .line 486
    .line 487
    move v2, v10

    .line 488
    if-ne v9, v2, :cond_17

    .line 489
    .line 490
    goto :goto_13

    .line 491
    :cond_16
    move-object/from16 v26, v2

    .line 492
    .line 493
    move-object/from16 v27, v3

    .line 494
    .line 495
    :goto_13
    if-eq v6, v4, :cond_17

    .line 496
    .line 497
    add-int/lit8 v6, v6, 0x1

    .line 498
    .line 499
    move-object/from16 v1, p1

    .line 500
    .line 501
    move-object/from16 v2, v26

    .line 502
    .line 503
    move-object/from16 v3, v27

    .line 504
    .line 505
    goto/16 :goto_0

    .line 506
    .line 507
    :cond_17
    return-void
.end method

.method public final c(Lw1/y;Loi/p;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw1/y;",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Lw1/y;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    invoke-static {v0, p1}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Ljava/util/Collection;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    move v2, v1

    .line 18
    :goto_0
    if-ge v1, v0, :cond_1

    .line 19
    .line 20
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    move-object v4, v3

    .line 25
    check-cast v4, Lw1/y;

    .line 26
    .line 27
    invoke-virtual {p0}, LQ0/a;->d()LF/k;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    iget v4, v4, Lw1/y;->g:I

    .line 32
    .line 33
    invoke-virtual {v5, v4}, LF/k;->a(I)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-interface {p2, v4, v3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method public final d()LF/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LF/k<",
            "Lw1/A;",
            ">;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LQ0/a;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LQ0/a;->g:Z

    .line 7
    .line 8
    iget-object v0, p0, LQ0/a;->a:Landroidx/compose/ui/platform/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LQ0/a$d;->a:LQ0/a$d;

    .line 15
    .line 16
    invoke-static {v0, v1}, Lw1/C;->a(Lw1/B;Loi/l;)LF/B;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, LQ0/a;->k:LF/B;

    .line 21
    .line 22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    iput-wide v0, p0, LQ0/a;->l:J

    .line 27
    .line 28
    :cond_0
    iget-object p0, p0, LQ0/a;->k:LF/B;

    .line 29
    .line 30
    return-object p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, LQ0/a;->c:LQ0/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final f()V
    .locals 6

    .line 1
    iget-object v0, p0, LQ0/a;->c:LQ0/f;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    iget-object p0, p0, LQ0/a;->d:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_5

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-ge v2, v1, :cond_4

    .line 20
    .line 21
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, LQ0/d;

    .line 26
    .line 27
    iget-object v4, v3, LQ0/d;->c:LQ0/e;

    .line 28
    .line 29
    sget-object v5, LQ0/a$c;->a:[I

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    aget v4, v5, v4

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    if-eq v4, v5, :cond_2

    .line 39
    .line 40
    const/4 v5, 0x2

    .line 41
    if-ne v4, v5, :cond_1

    .line 42
    .line 43
    iget v3, v3, LQ0/d;->a:I

    .line 44
    .line 45
    int-to-long v3, v3

    .line 46
    invoke-interface {v0, v3, v4}, LQ0/f;->e(J)Landroid/view/autofill/AutofillId;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    invoke-interface {v0, v3}, LQ0/f;->b(Landroid/view/autofill/AutofillId;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    new-instance p0, Lai/n;

    .line 57
    .line 58
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    iget-object v3, v3, LQ0/d;->d:Ls1/b;

    .line 63
    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    iget-object v3, v3, Ls1/b;->a:Landroid/view/ViewStructure;

    .line 67
    .line 68
    invoke-interface {v0, v3}, LQ0/f;->d(Landroid/view/ViewStructure;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    invoke-interface {v0}, LQ0/f;->flush()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 78
    .line 79
    .line 80
    :cond_5
    :goto_2
    return-void
.end method

.method public final g(Lw1/y;Lp1/X0;)V
    .locals 5

    .line 1
    new-instance v0, LQ0/a$e;

    .line 2
    .line 3
    invoke-direct {v0, p2, p0}, LQ0/a$e;-><init>(Lp1/X0;LQ0/a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LQ0/a;->c(Lw1/y;Loi/p;)V

    .line 7
    .line 8
    .line 9
    const/4 p2, 0x4

    .line 10
    invoke-static {p2, p1}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    move-object p2, p1

    .line 15
    check-cast p2, Ljava/util/Collection;

    .line 16
    .line 17
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-ge v0, p2, :cond_2

    .line 23
    .line 24
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lw1/y;

    .line 29
    .line 30
    invoke-virtual {p0}, LQ0/a;->d()LF/k;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget v3, v1, Lw1/y;->g:I

    .line 35
    .line 36
    invoke-virtual {v2, v3}, LF/k;->a(I)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    iget-object v2, p0, LQ0/a;->x:LF/B;

    .line 43
    .line 44
    iget v3, v1, Lw1/y;->g:I

    .line 45
    .line 46
    invoke-virtual {v2, v3}, LF/k;->a(I)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_1

    .line 51
    .line 52
    invoke-virtual {v2, v3}, LF/k;->b(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_0

    .line 57
    .line 58
    check-cast v2, Lp1/X0;

    .line 59
    .line 60
    invoke-virtual {p0, v1, v2}, LQ0/a;->g(Lw1/y;Lp1/X0;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_0
    const-string p0, "node not present in pruned tree before this change"

    .line 65
    .line 66
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    throw p0

    .line 71
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    return-void
.end method

.method public final h(ILw1/y;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-virtual {v0}, LQ0/a;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v2, v1, Lw1/y;->d:Lw1/q;

    .line 13
    .line 14
    sget-object v3, Lw1/D;->D:Lw1/K;

    .line 15
    .line 16
    invoke-static {v2, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Ljava/lang/Boolean;

    .line 21
    .line 22
    iget-object v4, v0, LQ0/a;->f:LQ0/a$a;

    .line 23
    .line 24
    sget-object v5, LQ0/a$a;->SHOW_ORIGINAL:LQ0/a$a;

    .line 25
    .line 26
    if-ne v4, v5, :cond_1

    .line 27
    .line 28
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    sget-object v3, Lw1/p;->m:Lw1/K;

    .line 37
    .line 38
    invoke-static {v2, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lw1/a;

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    iget-object v2, v2, Lw1/a;->b:Lai/f;

    .line 47
    .line 48
    check-cast v2, Loi/l;

    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-interface {v2, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Ljava/lang/Boolean;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object v4, v0, LQ0/a;->f:LQ0/a$a;

    .line 62
    .line 63
    sget-object v5, LQ0/a$a;->SHOW_TRANSLATED:LQ0/a$a;

    .line 64
    .line 65
    if-ne v4, v5, :cond_2

    .line 66
    .line 67
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_2

    .line 74
    .line 75
    sget-object v3, Lw1/p;->m:Lw1/K;

    .line 76
    .line 77
    invoke-static {v2, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Lw1/a;

    .line 82
    .line 83
    if-eqz v2, :cond_2

    .line 84
    .line 85
    iget-object v2, v2, Lw1/a;->b:Lai/f;

    .line 86
    .line 87
    check-cast v2, Loi/l;

    .line 88
    .line 89
    if-eqz v2, :cond_2

    .line 90
    .line 91
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-interface {v2, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Ljava/lang/Boolean;

    .line 98
    .line 99
    :cond_2
    :goto_0
    iget-object v2, v0, LQ0/a;->c:LQ0/f;

    .line 100
    .line 101
    const/4 v3, 0x0

    .line 102
    if-nez v2, :cond_3

    .line 103
    .line 104
    :goto_1
    move-object/from16 v19, v3

    .line 105
    .line 106
    goto/16 :goto_3

    .line 107
    .line 108
    :cond_3
    iget-object v4, v0, LQ0/a;->a:Landroidx/compose/ui/platform/a;

    .line 109
    .line 110
    invoke-virtual {v4}, Landroid/view/View;->getAutofillId()Landroid/view/autofill/AutofillId;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-virtual {v1}, Lw1/y;->l()Lw1/y;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    if-eqz v5, :cond_4

    .line 119
    .line 120
    iget v4, v5, Lw1/y;->g:I

    .line 121
    .line 122
    int-to-long v4, v4

    .line 123
    invoke-interface {v2, v4, v5}, LQ0/f;->e(J)Landroid/view/autofill/AutofillId;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    if-nez v4, :cond_4

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_4
    iget v5, v1, Lw1/y;->g:I

    .line 131
    .line 132
    int-to-long v6, v5

    .line 133
    invoke-interface {v2, v4, v6, v7}, LQ0/f;->a(Landroid/view/autofill/AutofillId;J)Ls1/b;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    sget-object v4, Lw1/D;->K:Lw1/K;

    .line 138
    .line 139
    iget-object v6, v1, Lw1/y;->d:Lw1/q;

    .line 140
    .line 141
    iget-object v7, v6, Lw1/q;->a:LF/K;

    .line 142
    .line 143
    invoke-virtual {v7, v4}, LF/V;->b(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    if-eqz v4, :cond_5

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_5
    iget-object v7, v2, Ls1/b;->a:Landroid/view/ViewStructure;

    .line 151
    .line 152
    invoke-virtual {v7}, Landroid/view/ViewStructure;->getExtras()Landroid/os/Bundle;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    if-eqz v4, :cond_6

    .line 157
    .line 158
    const-string v8, "android.view.contentcapture.EventTimestamp"

    .line 159
    .line 160
    iget-wide v9, v0, LQ0/a;->l:J

    .line 161
    .line 162
    invoke-virtual {v4, v8, v9, v10}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 163
    .line 164
    .line 165
    const-string v8, "android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX"

    .line 166
    .line 167
    move/from16 v9, p1

    .line 168
    .line 169
    invoke-virtual {v4, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 170
    .line 171
    .line 172
    :cond_6
    sget-object v4, Lw1/D;->z:Lw1/K;

    .line 173
    .line 174
    invoke-static {v6, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    check-cast v4, Ljava/lang/String;

    .line 179
    .line 180
    if-eqz v4, :cond_7

    .line 181
    .line 182
    invoke-virtual {v7, v5, v3, v3, v4}, Landroid/view/ViewStructure;->setId(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    :cond_7
    sget-object v4, Lw1/D;->m:Lw1/K;

    .line 186
    .line 187
    invoke-static {v6, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    check-cast v4, Ljava/lang/Boolean;

    .line 192
    .line 193
    if-eqz v4, :cond_8

    .line 194
    .line 195
    const-string v4, "android.widget.ViewGroup"

    .line 196
    .line 197
    invoke-virtual {v7, v4}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    :cond_8
    sget-object v4, Lw1/D;->B:Lw1/K;

    .line 201
    .line 202
    invoke-static {v6, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    check-cast v4, Ljava/util/List;

    .line 207
    .line 208
    const/16 v5, 0x3e

    .line 209
    .line 210
    const-string v8, "\n"

    .line 211
    .line 212
    if-eqz v4, :cond_9

    .line 213
    .line 214
    const-string v9, "android.widget.TextView"

    .line 215
    .line 216
    invoke-virtual {v7, v9}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-static {v4, v8, v3, v5}, LQ1/a;->b(Ljava/util/List;Ljava/lang/String;LI/U0;I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    invoke-virtual {v7, v4}, Landroid/view/ViewStructure;->setText(Ljava/lang/CharSequence;)V

    .line 224
    .line 225
    .line 226
    :cond_9
    sget-object v4, Lw1/D;->F:Lw1/K;

    .line 227
    .line 228
    invoke-static {v6, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    check-cast v4, Lz1/c;

    .line 233
    .line 234
    if-eqz v4, :cond_a

    .line 235
    .line 236
    const-string v9, "android.widget.EditText"

    .line 237
    .line 238
    invoke-virtual {v7, v9}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v7, v4}, Landroid/view/ViewStructure;->setText(Ljava/lang/CharSequence;)V

    .line 242
    .line 243
    .line 244
    :cond_a
    sget-object v4, Lw1/D;->a:Lw1/K;

    .line 245
    .line 246
    invoke-static {v6, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    check-cast v4, Ljava/util/List;

    .line 251
    .line 252
    if-eqz v4, :cond_b

    .line 253
    .line 254
    invoke-static {v4, v8, v3, v5}, LQ1/a;->b(Ljava/util/List;Ljava/lang/String;LI/U0;I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    invoke-virtual {v7, v4}, Landroid/view/ViewStructure;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 259
    .line 260
    .line 261
    :cond_b
    sget-object v4, Lw1/D;->y:Lw1/K;

    .line 262
    .line 263
    invoke-static {v6, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    check-cast v4, Lw1/l;

    .line 268
    .line 269
    if-eqz v4, :cond_c

    .line 270
    .line 271
    iget v4, v4, Lw1/l;->a:I

    .line 272
    .line 273
    invoke-static {v4}, Lp1/Y0;->d(I)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    if-eqz v4, :cond_c

    .line 278
    .line 279
    invoke-virtual {v7, v4}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    :cond_c
    invoke-static {v6}, Lp1/Y0;->b(Lw1/q;)Lz1/Q;

    .line 283
    .line 284
    .line 285
    move-result-object v4

    .line 286
    if-eqz v4, :cond_d

    .line 287
    .line 288
    iget-object v4, v4, Lz1/Q;->a:Lz1/P;

    .line 289
    .line 290
    iget-object v5, v4, Lz1/P;->b:Lz1/X;

    .line 291
    .line 292
    iget-object v5, v5, Lz1/X;->a:Lz1/L;

    .line 293
    .line 294
    iget-wide v5, v5, Lz1/L;->b:J

    .line 295
    .line 296
    invoke-static {v5, v6}, LO1/p;->c(J)F

    .line 297
    .line 298
    .line 299
    move-result v5

    .line 300
    iget-object v4, v4, Lz1/P;->g:LO1/c;

    .line 301
    .line 302
    invoke-interface {v4}, LO1/c;->getDensity()F

    .line 303
    .line 304
    .line 305
    move-result v6

    .line 306
    mul-float/2addr v6, v5

    .line 307
    invoke-interface {v4}, LO1/c;->y1()F

    .line 308
    .line 309
    .line 310
    move-result v4

    .line 311
    mul-float/2addr v4, v6

    .line 312
    const/4 v5, 0x0

    .line 313
    invoke-virtual {v7, v4, v5, v5, v5}, Landroid/view/ViewStructure;->setTextStyle(FIII)V

    .line 314
    .line 315
    .line 316
    :cond_d
    invoke-virtual {v1}, Lw1/y;->d()Lo1/d0;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    if-eqz v4, :cond_f

    .line 321
    .line 322
    invoke-virtual {v4}, Lo1/d0;->n1()LO0/i$c;

    .line 323
    .line 324
    .line 325
    move-result-object v5

    .line 326
    iget-boolean v5, v5, LO0/i$c;->H:Z

    .line 327
    .line 328
    if-eqz v5, :cond_e

    .line 329
    .line 330
    move-object v3, v4

    .line 331
    :cond_e
    if-eqz v3, :cond_f

    .line 332
    .line 333
    invoke-virtual {v1, v3}, Lw1/y;->a(Lo1/d0;)LU0/d;

    .line 334
    .line 335
    .line 336
    move-result-object v3

    .line 337
    goto :goto_2

    .line 338
    :cond_f
    sget-object v3, LU0/d;->e:LU0/d;

    .line 339
    .line 340
    :goto_2
    iget v4, v3, LU0/d;->a:F

    .line 341
    .line 342
    float-to-int v8, v4

    .line 343
    iget v5, v3, LU0/d;->b:F

    .line 344
    .line 345
    float-to-int v9, v5

    .line 346
    iget v6, v3, LU0/d;->c:F

    .line 347
    .line 348
    sub-float/2addr v6, v4

    .line 349
    float-to-int v12, v6

    .line 350
    iget v3, v3, LU0/d;->d:F

    .line 351
    .line 352
    sub-float/2addr v3, v5

    .line 353
    float-to-int v13, v3

    .line 354
    const/4 v10, 0x0

    .line 355
    const/4 v11, 0x0

    .line 356
    invoke-virtual/range {v7 .. v13}, Landroid/view/ViewStructure;->setDimens(IIIIII)V

    .line 357
    .line 358
    .line 359
    move-object/from16 v19, v2

    .line 360
    .line 361
    :goto_3
    if-nez v19, :cond_10

    .line 362
    .line 363
    goto :goto_4

    .line 364
    :cond_10
    iget-object v2, v0, LQ0/a;->d:Ljava/util/ArrayList;

    .line 365
    .line 366
    new-instance v14, LQ0/d;

    .line 367
    .line 368
    iget-wide v3, v0, LQ0/a;->l:J

    .line 369
    .line 370
    sget-object v18, LQ0/e;->VIEW_APPEAR:LQ0/e;

    .line 371
    .line 372
    iget v15, v1, Lw1/y;->g:I

    .line 373
    .line 374
    move-wide/from16 v16, v3

    .line 375
    .line 376
    invoke-direct/range {v14 .. v19}, LQ0/d;-><init>(IJLQ0/e;Ls1/b;)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    :goto_4
    new-instance v2, LQ0/a$f;

    .line 383
    .line 384
    invoke-direct {v2, v0}, LQ0/a$f;-><init>(LQ0/a;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v0, v1, v2}, LQ0/a;->c(Lw1/y;Loi/p;)V

    .line 388
    .line 389
    .line 390
    return-void
.end method

.method public final j(Lw1/y;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LQ0/a;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget v2, p1, Lw1/y;->g:I

    .line 9
    .line 10
    iget-object v0, p0, LQ0/a;->d:Ljava/util/ArrayList;

    .line 11
    .line 12
    new-instance v1, LQ0/d;

    .line 13
    .line 14
    iget-wide v3, p0, LQ0/a;->l:J

    .line 15
    .line 16
    sget-object v5, LQ0/e;->VIEW_DISAPPEAR:LQ0/e;

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    invoke-direct/range {v1 .. v6}, LQ0/d;-><init>(IJLQ0/e;Ls1/b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    invoke-static {v0, p1}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    move-object v0, p1

    .line 31
    check-cast v0, Ljava/util/Collection;

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v1, 0x0

    .line 38
    :goto_0
    if-ge v1, v0, :cond_1

    .line 39
    .line 40
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lw1/y;

    .line 45
    .line 46
    invoke-virtual {p0, v2}, LQ0/a;->j(Lw1/y;)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    :goto_1
    return-void
.end method

.method public final k()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LQ0/a;->x:LF/B;

    .line 4
    .line 5
    invoke-virtual {v1}, LF/B;->c()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, LQ0/a;->d()LF/k;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    iget-object v3, v2, LF/k;->b:[I

    .line 13
    .line 14
    iget-object v4, v2, LF/k;->c:[Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v2, v2, LF/k;->a:[J

    .line 17
    .line 18
    array-length v5, v2

    .line 19
    add-int/lit8 v5, v5, -0x2

    .line 20
    .line 21
    if-ltz v5, :cond_3

    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    :goto_0
    aget-wide v8, v2, v7

    .line 25
    .line 26
    not-long v10, v8

    .line 27
    const/4 v12, 0x7

    .line 28
    shl-long/2addr v10, v12

    .line 29
    and-long/2addr v10, v8

    .line 30
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr v10, v12

    .line 36
    cmp-long v10, v10, v12

    .line 37
    .line 38
    if-eqz v10, :cond_2

    .line 39
    .line 40
    sub-int v10, v7, v5

    .line 41
    .line 42
    not-int v10, v10

    .line 43
    ushr-int/lit8 v10, v10, 0x1f

    .line 44
    .line 45
    const/16 v11, 0x8

    .line 46
    .line 47
    rsub-int/lit8 v10, v10, 0x8

    .line 48
    .line 49
    const/4 v12, 0x0

    .line 50
    :goto_1
    if-ge v12, v10, :cond_1

    .line 51
    .line 52
    const-wide/16 v13, 0xff

    .line 53
    .line 54
    and-long/2addr v13, v8

    .line 55
    const-wide/16 v15, 0x80

    .line 56
    .line 57
    cmp-long v13, v13, v15

    .line 58
    .line 59
    if-gez v13, :cond_0

    .line 60
    .line 61
    shl-int/lit8 v13, v7, 0x3

    .line 62
    .line 63
    add-int/2addr v13, v12

    .line 64
    aget v14, v3, v13

    .line 65
    .line 66
    aget-object v13, v4, v13

    .line 67
    .line 68
    check-cast v13, Lw1/A;

    .line 69
    .line 70
    new-instance v15, Lp1/X0;

    .line 71
    .line 72
    iget-object v13, v13, Lw1/A;->a:Lw1/y;

    .line 73
    .line 74
    invoke-virtual {v0}, LQ0/a;->d()LF/k;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-direct {v15, v13, v6}, Lp1/X0;-><init>(Lw1/y;LF/k;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v14, v15}, LF/B;->i(ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    :cond_0
    shr-long/2addr v8, v11

    .line 85
    add-int/lit8 v12, v12, 0x1

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_1
    if-ne v10, v11, :cond_3

    .line 89
    .line 90
    :cond_2
    if-eq v7, v5, :cond_3

    .line 91
    .line 92
    add-int/lit8 v7, v7, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_3
    new-instance v1, Lp1/X0;

    .line 96
    .line 97
    iget-object v2, v0, LQ0/a;->a:Landroidx/compose/ui/platform/a;

    .line 98
    .line 99
    invoke-virtual {v2}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v2}, Lw1/B;->a()Lw1/y;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v0}, LQ0/a;->d()LF/k;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-direct {v1, v2, v3}, Lp1/X0;-><init>(Lw1/y;LF/k;)V

    .line 112
    .line 113
    .line 114
    iput-object v1, v0, LQ0/a;->y:Lp1/X0;

    .line 115
    .line 116
    return-void
.end method

.method public final onStart(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    iget-object p1, p0, LQ0/a;->b:Landroidx/compose/ui/platform/a$d;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a$d;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LQ0/f;

    .line 8
    .line 9
    iput-object p1, p0, LQ0/a;->c:LQ0/f;

    .line 10
    .line 11
    iget-object p1, p0, LQ0/a;->a:Landroidx/compose/ui/platform/a;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lw1/B;->a()Lw1/y;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 v0, -0x1

    .line 22
    invoke-virtual {p0, v0, p1}, LQ0/a;->h(ILw1/y;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, LQ0/a;->f()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onStop(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iget-object p1, p0, LQ0/a;->a:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lw1/B;->a()Lw1/y;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, LQ0/a;->j(Lw1/y;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LQ0/a;->f()V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, LQ0/a;->c:LQ0/f;

    .line 19
    .line 20
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, LQ0/a;->j:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v0, p0, LQ0/a;->L:LJ4/c;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, LQ0/a;->c:LQ0/f;

    .line 10
    .line 11
    return-void
.end method
