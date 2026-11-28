.class public final Ld6/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld6/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld6/a$a;
    }
.end annotation


# instance fields
.field public final a:LX5/n;

.field public final b:Ln6/l;

.field public final c:Li6/n;

.field public final d:LD1/v;

.field public final e:Lg6/c;


# direct methods
.method public constructor <init>(LX5/n;Ln6/l;Li6/n;LD1/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld6/a;->a:LX5/n;

    .line 5
    .line 6
    iput-object p2, p0, Ld6/a;->b:Ln6/l;

    .line 7
    .line 8
    iput-object p3, p0, Ld6/a;->c:Li6/n;

    .line 9
    .line 10
    iput-object p4, p0, Ld6/a;->d:LD1/v;

    .line 11
    .line 12
    new-instance p2, Lg6/c;

    .line 13
    .line 14
    invoke-direct {p2, p1, p3, p4}, Lg6/c;-><init>(LX5/n;Li6/n;LD1/v;)V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Ld6/a;->e:Lg6/c;

    .line 18
    .line 19
    return-void
.end method

.method public static final b(Ld6/a;Lc6/m;LX5/b;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p7, Ld6/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p7

    .line 9
    check-cast v0, Ld6/b;

    .line 10
    .line 11
    iget v1, v0, Ld6/b;->x:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Ld6/b;->x:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Ld6/b;

    .line 24
    .line 25
    invoke-direct {v0, p0, p7}, Ld6/b;-><init>(Ld6/a;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p7, v0, Ld6/b;->k:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, Ld6/b;->x:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    const/4 v4, 0x0

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget p0, v0, Ld6/b;->j:I

    .line 41
    .line 42
    iget-object p1, v0, Ld6/b;->g:LX5/c;

    .line 43
    .line 44
    iget-object p2, v0, Ld6/b;->f:Li6/k;

    .line 45
    .line 46
    iget-object p3, v0, Ld6/b;->e:Ljava/lang/Object;

    .line 47
    .line 48
    iget-object p4, v0, Ld6/b;->d:Li6/g;

    .line 49
    .line 50
    iget-object p5, v0, Ld6/b;->c:LX5/b;

    .line 51
    .line 52
    iget-object p6, v0, Ld6/b;->b:Lc6/m;

    .line 53
    .line 54
    iget-object v2, v0, Ld6/b;->a:Ld6/a;

    .line 55
    .line 56
    invoke-static {p7}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    move-object v6, v2

    .line 60
    move v2, p0

    .line 61
    move-object p0, v6

    .line 62
    move-object v6, p6

    .line 63
    move-object p6, p1

    .line 64
    move-object p1, v6

    .line 65
    move-object v6, p5

    .line 66
    move-object p5, p2

    .line 67
    move-object p2, v6

    .line 68
    move-object v6, p4

    .line 69
    move-object p4, p3

    .line 70
    move-object p3, v6

    .line 71
    goto :goto_3

    .line 72
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 73
    .line 74
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 75
    .line 76
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_2
    invoke-static {p7}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    const/4 p7, 0x0

    .line 84
    :goto_1
    iget-object v2, p0, Ld6/a;->a:LX5/n;

    .line 85
    .line 86
    iget-object v2, p2, LX5/b;->e:Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-ge p7, v5, :cond_3

    .line 93
    .line 94
    invoke-interface {v2, p7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    check-cast v2, LZ5/i$a;

    .line 99
    .line 100
    invoke-interface {v2, p1, p5}, LZ5/i$a;->a(Lc6/m;Li6/k;)LZ5/b;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-static {p7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object p7

    .line 108
    new-instance v5, Lkotlin/Pair;

    .line 109
    .line 110
    invoke-direct {v5, v2, p7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_3
    move-object v5, v4

    .line 115
    :goto_2
    if-eqz v5, :cond_8

    .line 116
    .line 117
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p7

    .line 121
    check-cast p7, LZ5/i;

    .line 122
    .line 123
    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    check-cast v2, Ljava/lang/Number;

    .line 128
    .line 129
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    add-int/2addr v2, v3

    .line 134
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    iput-object p0, v0, Ld6/b;->a:Ld6/a;

    .line 138
    .line 139
    iput-object p1, v0, Ld6/b;->b:Lc6/m;

    .line 140
    .line 141
    iput-object p2, v0, Ld6/b;->c:LX5/b;

    .line 142
    .line 143
    iput-object p3, v0, Ld6/b;->d:Li6/g;

    .line 144
    .line 145
    iput-object p4, v0, Ld6/b;->e:Ljava/lang/Object;

    .line 146
    .line 147
    iput-object p5, v0, Ld6/b;->f:Li6/k;

    .line 148
    .line 149
    iput-object p6, v0, Ld6/b;->g:LX5/c;

    .line 150
    .line 151
    iput-object p7, v0, Ld6/b;->h:LZ5/i;

    .line 152
    .line 153
    iput v2, v0, Ld6/b;->j:I

    .line 154
    .line 155
    iput v3, v0, Ld6/b;->x:I

    .line 156
    .line 157
    invoke-interface {p7, v0}, LZ5/i;->a(Lgi/c;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p7

    .line 161
    if-ne p7, v1, :cond_4

    .line 162
    .line 163
    return-object v1

    .line 164
    :cond_4
    :goto_3
    check-cast p7, LZ5/g;

    .line 165
    .line 166
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    if-eqz p7, :cond_7

    .line 170
    .line 171
    new-instance p0, Ld6/a$a;

    .line 172
    .line 173
    iget-object p2, p1, Lc6/m;->c:LZ5/f;

    .line 174
    .line 175
    iget-object p1, p1, Lc6/m;->a:LZ5/p;

    .line 176
    .line 177
    instance-of p3, p1, LZ5/o;

    .line 178
    .line 179
    if-eqz p3, :cond_5

    .line 180
    .line 181
    check-cast p1, LZ5/o;

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_5
    move-object p1, v4

    .line 185
    :goto_4
    if-eqz p1, :cond_6

    .line 186
    .line 187
    iget-object v4, p1, LZ5/o;->c:Ljava/lang/String;

    .line 188
    .line 189
    :cond_6
    iget-object p1, p7, LZ5/g;->a:Landroid/graphics/drawable/BitmapDrawable;

    .line 190
    .line 191
    iget-boolean p3, p7, LZ5/g;->b:Z

    .line 192
    .line 193
    invoke-direct {p0, p1, p3, p2, v4}, Ld6/a$a;-><init>(Landroid/graphics/drawable/Drawable;ZLZ5/f;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    return-object p0

    .line 197
    :cond_7
    move p7, v2

    .line 198
    goto :goto_1

    .line 199
    :cond_8
    const-string p0, "Unable to create a decoder that supports: "

    .line 200
    .line 201
    invoke-static {p4, p0}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 206
    .line 207
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    throw p1
.end method

.method public static final c(Ld6/a;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lgi/c;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    instance-of v2, v1, Ld6/c;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move-object v2, v1

    .line 13
    check-cast v2, Ld6/c;

    .line 14
    .line 15
    iget v3, v2, Ld6/c;->l:I

    .line 16
    .line 17
    const/high16 v4, -0x80000000

    .line 18
    .line 19
    and-int v5, v3, v4

    .line 20
    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    sub-int/2addr v3, v4

    .line 24
    iput v3, v2, Ld6/c;->l:I

    .line 25
    .line 26
    :goto_0
    move-object v6, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance v2, Ld6/c;

    .line 29
    .line 30
    invoke-direct {v2, v0, v1}, Ld6/c;-><init>(Ld6/a;Lgi/c;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :goto_1
    iget-object v1, v6, Ld6/c;->j:Ljava/lang/Object;

    .line 35
    .line 36
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 37
    .line 38
    iget v2, v6, Ld6/c;->l:I

    .line 39
    .line 40
    const/4 v8, 0x3

    .line 41
    const/4 v9, 0x2

    .line 42
    const/4 v3, 0x1

    .line 43
    const/4 v10, 0x0

    .line 44
    if-eqz v2, :cond_4

    .line 45
    .line 46
    if-eq v2, v3, :cond_3

    .line 47
    .line 48
    if-eq v2, v9, :cond_2

    .line 49
    .line 50
    if-ne v2, v8, :cond_1

    .line 51
    .line 52
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_9

    .line 56
    .line 57
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_2
    iget-object v2, v6, Ld6/c;->e:Lkotlin/jvm/internal/F;

    .line 66
    .line 67
    iget-object v0, v6, Ld6/c;->d:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 70
    .line 71
    iget-object v3, v6, Ld6/c;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v3, LX5/c;

    .line 74
    .line 75
    iget-object v4, v6, Ld6/c;->b:Li6/g;

    .line 76
    .line 77
    iget-object v5, v6, Ld6/c;->a:Ld6/a;

    .line 78
    .line 79
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    goto/16 :goto_3

    .line 83
    .line 84
    :catchall_0
    move-exception v0

    .line 85
    goto/16 :goto_b

    .line 86
    .line 87
    :cond_3
    iget-object v0, v6, Ld6/c;->h:Lkotlin/jvm/internal/F;

    .line 88
    .line 89
    iget-object v2, v6, Ld6/c;->g:Lkotlin/jvm/internal/F;

    .line 90
    .line 91
    iget-object v3, v6, Ld6/c;->f:Lkotlin/jvm/internal/F;

    .line 92
    .line 93
    iget-object v4, v6, Ld6/c;->e:Lkotlin/jvm/internal/F;

    .line 94
    .line 95
    iget-object v5, v6, Ld6/c;->d:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v5, LX5/c;

    .line 98
    .line 99
    iget-object v11, v6, Ld6/c;->c:Ljava/lang/Object;

    .line 100
    .line 101
    iget-object v12, v6, Ld6/c;->b:Li6/g;

    .line 102
    .line 103
    iget-object v13, v6, Ld6/c;->a:Ld6/a;

    .line 104
    .line 105
    :try_start_1
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 106
    .line 107
    .line 108
    move-object/from16 v17, v3

    .line 109
    .line 110
    move-object/from16 v20, v4

    .line 111
    .line 112
    move-object/from16 v21, v5

    .line 113
    .line 114
    move-object/from16 v19, v11

    .line 115
    .line 116
    move-object v15, v13

    .line 117
    goto :goto_2

    .line 118
    :cond_4
    invoke-static {v1}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 119
    .line 120
    .line 121
    move-result-object v11

    .line 122
    move-object/from16 v1, p3

    .line 123
    .line 124
    iput-object v1, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 125
    .line 126
    new-instance v12, Lkotlin/jvm/internal/F;

    .line 127
    .line 128
    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    .line 129
    .line 130
    .line 131
    iget-object v1, v0, Ld6/a;->a:LX5/n;

    .line 132
    .line 133
    iget-object v1, v1, LX5/n;->h:LX5/b;

    .line 134
    .line 135
    iput-object v1, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 136
    .line 137
    new-instance v13, Lkotlin/jvm/internal/F;

    .line 138
    .line 139
    invoke-direct {v13}, Lkotlin/jvm/internal/F;-><init>()V

    .line 140
    .line 141
    .line 142
    :try_start_2
    iget-object v1, v0, Ld6/a;->c:Li6/n;

    .line 143
    .line 144
    iget-object v2, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v2, Li6/k;

    .line 147
    .line 148
    invoke-virtual {v1, v2}, Li6/n;->d(Li6/k;)Li6/k;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    iput-object v1, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 153
    .line 154
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    iget-object v1, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v1, LX5/b;

    .line 160
    .line 161
    iget-object v2, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 162
    .line 163
    move-object v4, v2

    .line 164
    check-cast v4, Li6/k;

    .line 165
    .line 166
    iput-object v0, v6, Ld6/c;->a:Ld6/a;

    .line 167
    .line 168
    move-object/from16 v2, p1

    .line 169
    .line 170
    iput-object v2, v6, Ld6/c;->b:Li6/g;

    .line 171
    .line 172
    move-object/from16 v5, p2

    .line 173
    .line 174
    iput-object v5, v6, Ld6/c;->c:Ljava/lang/Object;

    .line 175
    .line 176
    move-object/from16 v14, p4

    .line 177
    .line 178
    iput-object v14, v6, Ld6/c;->d:Ljava/lang/Object;

    .line 179
    .line 180
    iput-object v11, v6, Ld6/c;->e:Lkotlin/jvm/internal/F;

    .line 181
    .line 182
    iput-object v12, v6, Ld6/c;->f:Lkotlin/jvm/internal/F;

    .line 183
    .line 184
    iput-object v13, v6, Ld6/c;->g:Lkotlin/jvm/internal/F;

    .line 185
    .line 186
    iput-object v13, v6, Ld6/c;->h:Lkotlin/jvm/internal/F;

    .line 187
    .line 188
    iput v3, v6, Ld6/c;->l:I

    .line 189
    .line 190
    move-object v3, v5

    .line 191
    move-object v5, v14

    .line 192
    invoke-virtual/range {v0 .. v6}, Ld6/a;->d(LX5/b;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lgi/c;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 196
    if-ne v1, v7, :cond_5

    .line 197
    .line 198
    goto/16 :goto_8

    .line 199
    .line 200
    :cond_5
    move-object/from16 v15, p0

    .line 201
    .line 202
    move-object/from16 v19, p2

    .line 203
    .line 204
    move-object/from16 v21, p4

    .line 205
    .line 206
    move-object/from16 v20, v11

    .line 207
    .line 208
    move-object/from16 v17, v12

    .line 209
    .line 210
    move-object v0, v13

    .line 211
    move-object v2, v0

    .line 212
    move-object/from16 v12, p1

    .line 213
    .line 214
    :goto_2
    :try_start_3
    iput-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 215
    .line 216
    iget-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 217
    .line 218
    move-object v1, v0

    .line 219
    check-cast v1, Lc6/g;

    .line 220
    .line 221
    instance-of v3, v1, Lc6/m;

    .line 222
    .line 223
    if-eqz v3, :cond_7

    .line 224
    .line 225
    iget-object v0, v12, Li6/g;->t:LNj/C;

    .line 226
    .line 227
    new-instance v14, Ld6/d;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 228
    .line 229
    const/16 v22, 0x0

    .line 230
    .line 231
    move-object/from16 v16, v2

    .line 232
    .line 233
    move-object/from16 v18, v12

    .line 234
    .line 235
    :try_start_4
    invoke-direct/range {v14 .. v22}, Ld6/d;-><init>(Ld6/a;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Li6/g;Ljava/lang/Object;Lkotlin/jvm/internal/F;LX5/c;Lkotlin/coroutines/Continuation;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 236
    .line 237
    .line 238
    move-object/from16 v4, v18

    .line 239
    .line 240
    move-object/from16 v11, v20

    .line 241
    .line 242
    move-object/from16 v3, v21

    .line 243
    .line 244
    :try_start_5
    iput-object v15, v6, Ld6/c;->a:Ld6/a;

    .line 245
    .line 246
    iput-object v4, v6, Ld6/c;->b:Li6/g;

    .line 247
    .line 248
    iput-object v3, v6, Ld6/c;->c:Ljava/lang/Object;

    .line 249
    .line 250
    iput-object v11, v6, Ld6/c;->d:Ljava/lang/Object;

    .line 251
    .line 252
    iput-object v2, v6, Ld6/c;->e:Lkotlin/jvm/internal/F;

    .line 253
    .line 254
    iput-object v10, v6, Ld6/c;->f:Lkotlin/jvm/internal/F;

    .line 255
    .line 256
    iput-object v10, v6, Ld6/c;->g:Lkotlin/jvm/internal/F;

    .line 257
    .line 258
    iput-object v10, v6, Ld6/c;->h:Lkotlin/jvm/internal/F;

    .line 259
    .line 260
    iput v9, v6, Ld6/c;->l:I

    .line 261
    .line 262
    invoke-static {v0, v14, v6}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    if-ne v1, v7, :cond_6

    .line 267
    .line 268
    goto/16 :goto_8

    .line 269
    .line 270
    :cond_6
    move-object v0, v11

    .line 271
    move-object v5, v15

    .line 272
    :goto_3
    check-cast v1, Ld6/a$a;

    .line 273
    .line 274
    move-object v11, v0

    .line 275
    move-object v15, v5

    .line 276
    :goto_4
    move-object/from16 v21, v3

    .line 277
    .line 278
    move-object v12, v4

    .line 279
    goto :goto_5

    .line 280
    :catchall_1
    move-exception v0

    .line 281
    move-object/from16 v2, v16

    .line 282
    .line 283
    goto/16 :goto_b

    .line 284
    .line 285
    :cond_7
    move-object v4, v12

    .line 286
    move-object/from16 v11, v20

    .line 287
    .line 288
    move-object/from16 v3, v21

    .line 289
    .line 290
    instance-of v1, v1, Lc6/f;

    .line 291
    .line 292
    if-eqz v1, :cond_10

    .line 293
    .line 294
    new-instance v1, Ld6/a$a;

    .line 295
    .line 296
    move-object v5, v0

    .line 297
    check-cast v5, Lc6/f;

    .line 298
    .line 299
    iget-object v5, v5, Lc6/f;->a:Landroid/graphics/drawable/Drawable;

    .line 300
    .line 301
    move-object v9, v0

    .line 302
    check-cast v9, Lc6/f;

    .line 303
    .line 304
    iget-boolean v9, v9, Lc6/f;->b:Z

    .line 305
    .line 306
    check-cast v0, Lc6/f;

    .line 307
    .line 308
    iget-object v0, v0, Lc6/f;->c:LZ5/f;

    .line 309
    .line 310
    invoke-direct {v1, v5, v9, v0, v10}, Ld6/a$a;-><init>(Landroid/graphics/drawable/Drawable;ZLZ5/f;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 311
    .line 312
    .line 313
    goto :goto_4

    .line 314
    :goto_5
    iget-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 315
    .line 316
    instance-of v2, v0, Lc6/m;

    .line 317
    .line 318
    if-eqz v2, :cond_8

    .line 319
    .line 320
    check-cast v0, Lc6/m;

    .line 321
    .line 322
    goto :goto_6

    .line 323
    :cond_8
    move-object v0, v10

    .line 324
    :goto_6
    if-eqz v0, :cond_9

    .line 325
    .line 326
    iget-object v0, v0, Lc6/m;->a:LZ5/p;

    .line 327
    .line 328
    if-eqz v0, :cond_9

    .line 329
    .line 330
    invoke-static {v0}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 331
    .line 332
    .line 333
    :cond_9
    iget-object v0, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 334
    .line 335
    move-object/from16 v19, v0

    .line 336
    .line 337
    check-cast v19, Li6/k;

    .line 338
    .line 339
    iput-object v10, v6, Ld6/c;->a:Ld6/a;

    .line 340
    .line 341
    iput-object v10, v6, Ld6/c;->b:Li6/g;

    .line 342
    .line 343
    iput-object v10, v6, Ld6/c;->c:Ljava/lang/Object;

    .line 344
    .line 345
    iput-object v10, v6, Ld6/c;->d:Ljava/lang/Object;

    .line 346
    .line 347
    iput-object v10, v6, Ld6/c;->e:Lkotlin/jvm/internal/F;

    .line 348
    .line 349
    iput-object v10, v6, Ld6/c;->f:Lkotlin/jvm/internal/F;

    .line 350
    .line 351
    iput-object v10, v6, Ld6/c;->g:Lkotlin/jvm/internal/F;

    .line 352
    .line 353
    iput-object v10, v6, Ld6/c;->h:Lkotlin/jvm/internal/F;

    .line 354
    .line 355
    iput v8, v6, Ld6/c;->l:I

    .line 356
    .line 357
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 358
    .line 359
    .line 360
    iget-object v0, v12, Li6/g;->g:Ljava/util/List;

    .line 361
    .line 362
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    if-eqz v2, :cond_a

    .line 367
    .line 368
    goto :goto_7

    .line 369
    :cond_a
    iget-object v2, v1, Ld6/a$a;->a:Landroid/graphics/drawable/Drawable;

    .line 370
    .line 371
    instance-of v3, v2, Landroid/graphics/drawable/BitmapDrawable;

    .line 372
    .line 373
    if-nez v3, :cond_b

    .line 374
    .line 375
    iget-boolean v3, v12, Li6/g;->k:Z

    .line 376
    .line 377
    if-nez v3, :cond_b

    .line 378
    .line 379
    iget-object v0, v15, Ld6/a;->d:LD1/v;

    .line 380
    .line 381
    if-eqz v0, :cond_c

    .line 382
    .line 383
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    const-string v3, "allowConversionToBitmap=false, skipping transformations for type "

    .line 392
    .line 393
    const/16 v4, 0x2e

    .line 394
    .line 395
    invoke-static {v4, v3, v2}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    const-string v3, "EngineInterceptor"

    .line 400
    .line 401
    const/4 v4, 0x4

    .line 402
    invoke-virtual {v0, v3, v4, v2, v10}, LD1/v;->h(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 403
    .line 404
    .line 405
    goto :goto_7

    .line 406
    :cond_b
    new-instance v16, Ld6/h;

    .line 407
    .line 408
    const/16 v23, 0x0

    .line 409
    .line 410
    move-object/from16 v20, v0

    .line 411
    .line 412
    move-object/from16 v18, v1

    .line 413
    .line 414
    move-object/from16 v22, v12

    .line 415
    .line 416
    move-object/from16 v17, v15

    .line 417
    .line 418
    invoke-direct/range {v16 .. v23}, Ld6/h;-><init>(Ld6/a;Ld6/a$a;Li6/k;Ljava/util/List;LX5/c;Li6/g;Lkotlin/coroutines/Continuation;)V

    .line 419
    .line 420
    .line 421
    move-object/from16 v0, v16

    .line 422
    .line 423
    move-object/from16 v4, v22

    .line 424
    .line 425
    iget-object v1, v4, Li6/g;->u:LNj/C;

    .line 426
    .line 427
    invoke-static {v1, v0, v6}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    move-object v1, v0

    .line 432
    :cond_c
    :goto_7
    if-ne v1, v7, :cond_d

    .line 433
    .line 434
    :goto_8
    return-object v7

    .line 435
    :cond_d
    :goto_9
    check-cast v1, Ld6/a$a;

    .line 436
    .line 437
    iget-object v0, v1, Ld6/a$a;->a:Landroid/graphics/drawable/Drawable;

    .line 438
    .line 439
    instance-of v2, v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 440
    .line 441
    if-eqz v2, :cond_e

    .line 442
    .line 443
    move-object v10, v0

    .line 444
    check-cast v10, Landroid/graphics/drawable/BitmapDrawable;

    .line 445
    .line 446
    :cond_e
    if-eqz v10, :cond_f

    .line 447
    .line 448
    invoke-virtual {v10}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    if-eqz v0, :cond_f

    .line 453
    .line 454
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    .line 455
    .line 456
    .line 457
    :cond_f
    return-object v1

    .line 458
    :cond_10
    :try_start_6
    new-instance v0, Lai/n;

    .line 459
    .line 460
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 461
    .line 462
    .line 463
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 464
    :goto_a
    move-object v2, v13

    .line 465
    goto :goto_b

    .line 466
    :catchall_2
    move-exception v0

    .line 467
    goto :goto_a

    .line 468
    :goto_b
    iget-object v1, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 469
    .line 470
    instance-of v2, v1, Lc6/m;

    .line 471
    .line 472
    if-eqz v2, :cond_11

    .line 473
    .line 474
    move-object v10, v1

    .line 475
    check-cast v10, Lc6/m;

    .line 476
    .line 477
    :cond_11
    if-eqz v10, :cond_12

    .line 478
    .line 479
    iget-object v1, v10, Lc6/m;->a:LZ5/p;

    .line 480
    .line 481
    if-eqz v1, :cond_12

    .line 482
    .line 483
    invoke-static {v1}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 484
    .line 485
    .line 486
    :cond_12
    throw v0
.end method


# virtual methods
.method public final a(Ld6/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    const/4 v9, 0x1

    .line 8
    iget-object v2, v1, Ld6/a;->e:Lg6/c;

    .line 9
    .line 10
    instance-of v3, v0, Ld6/f;

    .line 11
    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    move-object v3, v0

    .line 15
    check-cast v3, Ld6/f;

    .line 16
    .line 17
    iget v4, v3, Ld6/f;->e:I

    .line 18
    .line 19
    const/high16 v5, -0x80000000

    .line 20
    .line 21
    and-int v6, v4, v5

    .line 22
    .line 23
    if-eqz v6, :cond_0

    .line 24
    .line 25
    sub-int/2addr v4, v5

    .line 26
    iput v4, v3, Ld6/f;->e:I

    .line 27
    .line 28
    :goto_0
    move-object v10, v3

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    new-instance v3, Ld6/f;

    .line 31
    .line 32
    check-cast v0, Lgi/c;

    .line 33
    .line 34
    invoke-direct {v3, v1, v0}, Ld6/f;-><init>(Ld6/a;Lgi/c;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :goto_1
    iget-object v0, v10, Ld6/f;->c:Ljava/lang/Object;

    .line 39
    .line 40
    sget-object v11, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 41
    .line 42
    iget v3, v10, Ld6/f;->e:I

    .line 43
    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    if-ne v3, v9, :cond_1

    .line 47
    .line 48
    iget-object v1, v10, Ld6/f;->b:Ld6/i$a;

    .line 49
    .line 50
    iget-object v2, v10, Ld6/f;->a:Ld6/a;

    .line 51
    .line 52
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    return-object v0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    move-object v7, v1

    .line 58
    move-object v1, v2

    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw v0

    .line 69
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :try_start_1
    iget-object v0, v7, Ld6/k;->d:Li6/g;

    .line 73
    .line 74
    iget-object v3, v0, Li6/g;->b:Ljava/lang/Object;

    .line 75
    .line 76
    iget-object v4, v7, Ld6/k;->e:Lj6/g;

    .line 77
    .line 78
    sget-object v5, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 79
    .line 80
    iget-object v5, v7, Ld6/k;->f:LX5/c;

    .line 81
    .line 82
    iget-object v6, v1, Ld6/a;->c:Li6/n;

    .line 83
    .line 84
    invoke-virtual {v6, v0, v4}, Li6/n;->c(Li6/g;Lj6/g;)Li6/k;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    iget-object v8, v6, Li6/k;->e:Lj6/f;

    .line 89
    .line 90
    iget-object v12, v1, Ld6/a;->a:LX5/n;

    .line 91
    .line 92
    iget-object v12, v12, LX5/n;->h:LX5/b;

    .line 93
    .line 94
    iget-object v12, v12, LX5/b;->b:Ljava/util/List;

    .line 95
    .line 96
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 97
    .line 98
    .line 99
    move-result v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 100
    const/4 v14, 0x0

    .line 101
    :goto_2
    if-ge v14, v13, :cond_4

    .line 102
    .line 103
    :try_start_2
    invoke-interface {v12, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v15

    .line 107
    check-cast v15, Lkotlin/Pair;

    .line 108
    .line 109
    invoke-virtual {v15}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v16

    .line 113
    move/from16 v17, v9

    .line 114
    .line 115
    move-object/from16 v9, v16

    .line 116
    .line 117
    check-cast v9, Lf6/d;

    .line 118
    .line 119
    invoke-virtual {v15}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v15

    .line 123
    check-cast v15, Ljava/lang/Class;

    .line 124
    .line 125
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v15, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_3

    .line 134
    .line 135
    const-string v1, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>"

    .line 136
    .line 137
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-interface {v9, v3, v6}, Lf6/d;->a(Ljava/lang/Object;Li6/k;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    if-eqz v1, :cond_3

    .line 145
    .line 146
    move-object v3, v1

    .line 147
    :cond_3
    add-int/lit8 v14, v14, 0x1

    .line 148
    .line 149
    move-object/from16 v1, p0

    .line 150
    .line 151
    move/from16 v9, v17

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_4
    move-object v1, v6

    .line 155
    move/from16 v17, v9

    .line 156
    .line 157
    invoke-virtual {v2, v0, v3, v1, v5}, Lg6/c;->b(Li6/g;Ljava/lang/Object;Li6/k;LX5/c;)Lg6/b$a;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    if-eqz v6, :cond_5

    .line 162
    .line 163
    invoke-virtual {v2, v0, v6, v4, v8}, Lg6/c;->a(Li6/g;Lg6/b$a;Lj6/g;Lj6/f;)Lg6/b$b;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    goto :goto_3

    .line 168
    :catchall_1
    move-exception v0

    .line 169
    move-object/from16 v1, p0

    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_5
    const/4 v2, 0x0

    .line 173
    :goto_3
    if-eqz v2, :cond_6

    .line 174
    .line 175
    invoke-static {v7, v0, v6, v2}, Lg6/c;->c(Ld6/k;Li6/g;Lg6/b$a;Lg6/b$b;)Li6/o;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    return-object v0

    .line 180
    :cond_6
    iget-object v9, v0, Li6/g;->s:LNj/C;

    .line 181
    .line 182
    move-object v2, v0

    .line 183
    new-instance v0, Ld6/g;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 184
    .line 185
    const/4 v8, 0x0

    .line 186
    move-object v4, v1

    .line 187
    move-object/from16 v1, p0

    .line 188
    .line 189
    :try_start_3
    invoke-direct/range {v0 .. v8}, Ld6/g;-><init>(Ld6/a;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lg6/b$a;Ld6/k;Lkotlin/coroutines/Continuation;)V

    .line 190
    .line 191
    .line 192
    iput-object v1, v10, Ld6/f;->a:Ld6/a;

    .line 193
    .line 194
    iput-object v7, v10, Ld6/f;->b:Ld6/i$a;

    .line 195
    .line 196
    move/from16 v2, v17

    .line 197
    .line 198
    iput v2, v10, Ld6/f;->e:I

    .line 199
    .line 200
    invoke-static {v9, v0, v10}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 204
    if-ne v0, v11, :cond_7

    .line 205
    .line 206
    return-object v11

    .line 207
    :cond_7
    return-object v0

    .line 208
    :catchall_2
    move-exception v0

    .line 209
    :goto_4
    instance-of v2, v0, Ljava/util/concurrent/CancellationException;

    .line 210
    .line 211
    if-nez v2, :cond_8

    .line 212
    .line 213
    iget-object v1, v1, Ld6/a;->c:Li6/n;

    .line 214
    .line 215
    invoke-interface {v7}, Ld6/i$a;->getRequest()Li6/g;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-static {v1, v0}, Li6/n;->a(Li6/g;Ljava/lang/Throwable;)Li6/e;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    return-object v0

    .line 224
    :cond_8
    throw v0
.end method

.method public final d(LX5/b;Li6/g;Ljava/lang/Object;Li6/k;LX5/c;Lgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p6

    .line 2
    .line 3
    instance-of v1, v0, Ld6/e;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Ld6/e;

    .line 9
    .line 10
    iget v2, v1, Ld6/e;->l:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Ld6/e;->l:I

    .line 20
    .line 21
    move-object/from16 v2, p0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, Ld6/e;

    .line 25
    .line 26
    move-object/from16 v2, p0

    .line 27
    .line 28
    invoke-direct {v1, v2, v0}, Ld6/e;-><init>(Ld6/a;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v0, v1, Ld6/e;->j:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v4, v1, Ld6/e;->l:I

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    const/4 v6, 0x0

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    if-ne v4, v5, :cond_1

    .line 42
    .line 43
    iget v2, v1, Ld6/e;->h:I

    .line 44
    .line 45
    iget-object v4, v1, Ld6/e;->f:LX5/c;

    .line 46
    .line 47
    iget-object v7, v1, Ld6/e;->e:Li6/k;

    .line 48
    .line 49
    iget-object v8, v1, Ld6/e;->d:Ljava/lang/Object;

    .line 50
    .line 51
    iget-object v9, v1, Ld6/e;->c:Li6/g;

    .line 52
    .line 53
    iget-object v10, v1, Ld6/e;->b:LX5/b;

    .line 54
    .line 55
    iget-object v11, v1, Ld6/e;->a:Ld6/a;

    .line 56
    .line 57
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    move-object/from16 v16, v11

    .line 61
    .line 62
    move-object v11, v1

    .line 63
    move-object v1, v9

    .line 64
    move v9, v2

    .line 65
    move-object/from16 v2, v16

    .line 66
    .line 67
    move-object/from16 v16, v8

    .line 68
    .line 69
    move-object v8, v4

    .line 70
    move-object/from16 v4, v16

    .line 71
    .line 72
    goto/16 :goto_4

    .line 73
    .line 74
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 75
    .line 76
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 77
    .line 78
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    move-object/from16 v4, p3

    .line 87
    .line 88
    move-object/from16 v7, p4

    .line 89
    .line 90
    move-object/from16 v8, p5

    .line 91
    .line 92
    move v9, v0

    .line 93
    move-object v10, v1

    .line 94
    move-object/from16 v0, p1

    .line 95
    .line 96
    move-object/from16 v1, p2

    .line 97
    .line 98
    :goto_1
    iget-object v11, v2, Ld6/a;->a:LX5/n;

    .line 99
    .line 100
    iget-object v11, v0, LX5/b;->d:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    :goto_2
    if-ge v9, v12, :cond_4

    .line 107
    .line 108
    invoke-interface {v11, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v13

    .line 112
    check-cast v13, Lkotlin/Pair;

    .line 113
    .line 114
    invoke-virtual {v13}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v14

    .line 118
    check-cast v14, Lc6/h$a;

    .line 119
    .line 120
    invoke-virtual {v13}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v13

    .line 124
    check-cast v13, Ljava/lang/Class;

    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    move-result-object v15

    .line 130
    invoke-virtual {v13, v15}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 131
    .line 132
    .line 133
    move-result v13

    .line 134
    if-eqz v13, :cond_3

    .line 135
    .line 136
    const-string v13, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>"

    .line 137
    .line 138
    invoke-static {v14, v13}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v14, v4, v7}, Lc6/h$a;->a(Ljava/lang/Object;Li6/k;)Lc6/h;

    .line 142
    .line 143
    .line 144
    move-result-object v13

    .line 145
    if-eqz v13, :cond_3

    .line 146
    .line 147
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    new-instance v11, Lkotlin/Pair;

    .line 152
    .line 153
    invoke-direct {v11, v13, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_3
    add-int/lit8 v9, v9, 0x1

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_4
    move-object v11, v6

    .line 161
    :goto_3
    if-eqz v11, :cond_9

    .line 162
    .line 163
    invoke-virtual {v11}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    check-cast v9, Lc6/h;

    .line 168
    .line 169
    invoke-virtual {v11}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v11

    .line 173
    check-cast v11, Ljava/lang/Number;

    .line 174
    .line 175
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 176
    .line 177
    .line 178
    move-result v11

    .line 179
    add-int/2addr v11, v5

    .line 180
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    iput-object v2, v10, Ld6/e;->a:Ld6/a;

    .line 184
    .line 185
    iput-object v0, v10, Ld6/e;->b:LX5/b;

    .line 186
    .line 187
    iput-object v1, v10, Ld6/e;->c:Li6/g;

    .line 188
    .line 189
    iput-object v4, v10, Ld6/e;->d:Ljava/lang/Object;

    .line 190
    .line 191
    iput-object v7, v10, Ld6/e;->e:Li6/k;

    .line 192
    .line 193
    iput-object v8, v10, Ld6/e;->f:LX5/c;

    .line 194
    .line 195
    iput-object v9, v10, Ld6/e;->g:Lc6/h;

    .line 196
    .line 197
    iput v11, v10, Ld6/e;->h:I

    .line 198
    .line 199
    iput v5, v10, Ld6/e;->l:I

    .line 200
    .line 201
    invoke-interface {v9, v10}, Lc6/h;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v9

    .line 205
    if-ne v9, v3, :cond_5

    .line 206
    .line 207
    return-object v3

    .line 208
    :cond_5
    move-object/from16 v16, v10

    .line 209
    .line 210
    move-object v10, v0

    .line 211
    move-object v0, v9

    .line 212
    move v9, v11

    .line 213
    move-object/from16 v11, v16

    .line 214
    .line 215
    :goto_4
    move-object v12, v0

    .line 216
    check-cast v12, Lc6/g;

    .line 217
    .line 218
    :try_start_0
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 219
    .line 220
    .line 221
    if-eqz v12, :cond_6

    .line 222
    .line 223
    return-object v12

    .line 224
    :cond_6
    move-object v0, v10

    .line 225
    move-object v10, v11

    .line 226
    goto/16 :goto_1

    .line 227
    .line 228
    :catchall_0
    move-exception v0

    .line 229
    instance-of v1, v12, Lc6/m;

    .line 230
    .line 231
    if-eqz v1, :cond_7

    .line 232
    .line 233
    move-object v6, v12

    .line 234
    check-cast v6, Lc6/m;

    .line 235
    .line 236
    :cond_7
    if-eqz v6, :cond_8

    .line 237
    .line 238
    iget-object v1, v6, Lc6/m;->a:LZ5/p;

    .line 239
    .line 240
    if-eqz v1, :cond_8

    .line 241
    .line 242
    invoke-static {v1}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 243
    .line 244
    .line 245
    :cond_8
    throw v0

    .line 246
    :cond_9
    const-string v0, "Unable to create a fetcher that supports: "

    .line 247
    .line 248
    invoke-static {v4, v0}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 253
    .line 254
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    throw v1
.end method
