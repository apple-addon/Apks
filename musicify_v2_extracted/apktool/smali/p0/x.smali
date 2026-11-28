.class public final Lp0/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp0/s;


# instance fields
.field public final a:Lei/e;

.field public final b:Landroid/content/Context;

.field public final c:Lp0/C;

.field public final d:LG1/c;

.field public final e:LZj/c;

.field public f:Landroid/view/textclassifier/TextClassifier;

.field public final g:Lz0/C0;

.field public final h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lei/e;Landroid/content/Context;Lp0/C;LG1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/x;->a:Lei/e;

    .line 5
    .line 6
    iput-object p2, p0, Lp0/x;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lp0/x;->c:Lp0/C;

    .line 9
    .line 10
    iput-object p4, p0, Lp0/x;->d:LG1/c;

    .line 11
    .line 12
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lp0/x;->e:LZj/c;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lp0/x;->g:Lz0/C0;

    .line 24
    .line 25
    new-instance p1, Ljava/lang/Object;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lp0/x;->h:Ljava/lang/Object;

    .line 31
    .line 32
    return-void
.end method

.method public static final d(Lp0/x;Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lgi/c;)Ljava/lang/Object;
    .locals 16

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
    instance-of v2, v1, Lp0/t;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move-object v2, v1

    .line 13
    check-cast v2, Lp0/t;

    .line 14
    .line 15
    iget v3, v2, Lp0/t;->g:I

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
    iput v3, v2, Lp0/t;->g:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v2, Lp0/t;

    .line 28
    .line 29
    invoke-direct {v2, v0, v1}, Lp0/t;-><init>(Lp0/x;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v1, v2, Lp0/t;->e:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v4, v2, Lp0/t;->g:I

    .line 37
    .line 38
    const/4 v5, 0x1

    .line 39
    iget-object v6, v0, Lp0/x;->g:Lz0/C0;

    .line 40
    .line 41
    iget-object v7, v0, Lp0/x;->e:LZj/c;

    .line 42
    .line 43
    const/4 v8, 0x2

    .line 44
    const/4 v9, 0x0

    .line 45
    if-eqz v4, :cond_3

    .line 46
    .line 47
    if-eq v4, v5, :cond_2

    .line 48
    .line 49
    if-ne v4, v8, :cond_1

    .line 50
    .line 51
    iget-wide v3, v2, Lp0/t;->d:J

    .line 52
    .line 53
    iget-object v7, v2, Lp0/t;->c:LZj/c;

    .line 54
    .line 55
    iget-object v0, v2, Lp0/t;->b:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v0, Landroid/view/textclassifier/TextClassification;

    .line 58
    .line 59
    iget-object v2, v2, Lp0/t;->a:Ljava/lang/CharSequence;

    .line 60
    .line 61
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_4

    .line 65
    .line 66
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 69
    .line 70
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v0

    .line 74
    :cond_2
    iget-wide v10, v2, Lp0/t;->d:J

    .line 75
    .line 76
    iget-object v4, v2, Lp0/t;->c:LZj/c;

    .line 77
    .line 78
    iget-object v12, v2, Lp0/t;->b:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v12, Landroid/view/textclassifier/TextClassifier;

    .line 81
    .line 82
    iget-object v13, v2, Lp0/t;->a:Ljava/lang/CharSequence;

    .line 83
    .line 84
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    move-object/from16 v1, p1

    .line 92
    .line 93
    iput-object v1, v2, Lp0/t;->a:Ljava/lang/CharSequence;

    .line 94
    .line 95
    move-object/from16 v4, p4

    .line 96
    .line 97
    iput-object v4, v2, Lp0/t;->b:Ljava/lang/Object;

    .line 98
    .line 99
    iput-object v7, v2, Lp0/t;->c:LZj/c;

    .line 100
    .line 101
    move-wide/from16 v10, p2

    .line 102
    .line 103
    iput-wide v10, v2, Lp0/t;->d:J

    .line 104
    .line 105
    iput v5, v2, Lp0/t;->g:I

    .line 106
    .line 107
    invoke-virtual {v7, v2}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v12

    .line 111
    if-ne v12, v3, :cond_4

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_4
    move-object v13, v1

    .line 115
    move-object v12, v4

    .line 116
    move-object v4, v7

    .line 117
    :goto_1
    :try_start_0
    invoke-virtual {v6}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Lp0/e0;

    .line 122
    .line 123
    if-eqz v1, :cond_6

    .line 124
    .line 125
    sget-object v14, Lp0/z;->a:Lz0/E1;

    .line 126
    .line 127
    iget-wide v14, v1, Lp0/e0;->b:J

    .line 128
    .line 129
    invoke-static {v10, v11, v14, v15}, Lz1/W;->c(JJ)Z

    .line 130
    .line 131
    .line 132
    move-result v14

    .line 133
    if-eqz v14, :cond_5

    .line 134
    .line 135
    iget-object v1, v1, Lp0/e0;->a:Ljava/lang/CharSequence;

    .line 136
    .line 137
    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_5

    .line 142
    .line 143
    move v1, v5

    .line 144
    goto :goto_2

    .line 145
    :cond_5
    const/4 v1, 0x0

    .line 146
    :goto_2
    if-ne v1, v5, :cond_6

    .line 147
    .line 148
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 149
    .line 150
    invoke-interface {v4, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    return-object v0

    .line 154
    :catchall_0
    move-exception v0

    .line 155
    goto :goto_5

    .line 156
    :cond_6
    :try_start_1
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 157
    .line 158
    invoke-interface {v4, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    new-instance v1, Landroid/view/textclassifier/TextClassification$Request$Builder;

    .line 162
    .line 163
    invoke-static {v10, v11}, Lz1/W;->g(J)I

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    invoke-static {v10, v11}, Lz1/W;->f(J)I

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    invoke-direct {v1, v13, v4, v5}, Landroid/view/textclassifier/TextClassification$Request$Builder;-><init>(Ljava/lang/CharSequence;II)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, Lp0/x;->e()Landroid/os/LocaleList;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v1, v0}, Landroid/view/textclassifier/TextClassification$Request$Builder;->setDefaultLocales(Landroid/os/LocaleList;)Landroid/view/textclassifier/TextClassification$Request$Builder;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v0}, Landroid/view/textclassifier/TextClassification$Request$Builder;->build()Landroid/view/textclassifier/TextClassification$Request;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-interface {v12, v0}, Landroid/view/textclassifier/TextClassifier;->classifyText(Landroid/view/textclassifier/TextClassification$Request;)Landroid/view/textclassifier/TextClassification;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    iput-object v13, v2, Lp0/t;->a:Ljava/lang/CharSequence;

    .line 191
    .line 192
    iput-object v0, v2, Lp0/t;->b:Ljava/lang/Object;

    .line 193
    .line 194
    iput-object v7, v2, Lp0/t;->c:LZj/c;

    .line 195
    .line 196
    iput-wide v10, v2, Lp0/t;->d:J

    .line 197
    .line 198
    iput v8, v2, Lp0/t;->g:I

    .line 199
    .line 200
    invoke-virtual {v7, v2}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    if-ne v1, v3, :cond_7

    .line 205
    .line 206
    :goto_3
    return-object v3

    .line 207
    :cond_7
    move-wide v3, v10

    .line 208
    move-object v2, v13

    .line 209
    :goto_4
    :try_start_2
    new-instance v1, Lp0/e0;

    .line 210
    .line 211
    invoke-direct {v1, v2, v3, v4, v0}, Lp0/e0;-><init>(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassification;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v6, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 218
    .line 219
    invoke-interface {v7, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    return-object v0

    .line 225
    :catchall_1
    move-exception v0

    .line 226
    invoke-interface {v7, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    throw v0

    .line 230
    :goto_5
    invoke-interface {v4, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    throw v0
.end method


# virtual methods
.method public final a(Ljava/lang/CharSequence;JLgi/i;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p2, p3}, Lz1/W;->d(J)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    new-instance v0, Lp0/u;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v5, p0

    .line 21
    move-object v3, p1

    .line 22
    move-wide v1, p2

    .line 23
    invoke-direct/range {v0 .. v5}, Lp0/u;-><init>(JLjava/lang/CharSequence;Lkotlin/coroutines/Continuation;Lp0/x;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, Lp0/v;

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-direct {p0, v5, v0, p1}, Lp0/v;-><init>(Lp0/x;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, v5, Lp0/x;->a:Lei/e;

    .line 33
    .line 34
    invoke-static {p1, p0, p4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :goto_1
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 39
    .line 40
    if-ne p0, p1, :cond_2

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method

.method public final b(Ljava/lang/CharSequence;JLgi/i;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {p2, p3}, Lz1/W;->d(J)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :goto_0
    return-object v1

    .line 16
    :cond_1
    new-instance v2, Lp0/w;

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    move-object v7, p0

    .line 20
    move-object v5, p1

    .line 21
    move-wide v3, p2

    .line 22
    invoke-direct/range {v2 .. v7}, Lp0/w;-><init>(JLjava/lang/CharSequence;Lkotlin/coroutines/Continuation;Lp0/x;)V

    .line 23
    .line 24
    .line 25
    new-instance p0, Lp0/v;

    .line 26
    .line 27
    invoke-direct {p0, v7, v2, v1}, Lp0/v;-><init>(Lp0/x;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, v7, Lp0/x;->a:Lei/e;

    .line 31
    .line 32
    invoke-static {p1, p0, p4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public final c(Ljava/lang/CharSequence;JLgi/i;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p2, p3}, Lz1/W;->d(J)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    new-instance v0, Lp0/u;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v5, p0

    .line 21
    move-object v3, p1

    .line 22
    move-wide v1, p2

    .line 23
    invoke-direct/range {v0 .. v5}, Lp0/u;-><init>(JLjava/lang/CharSequence;Lkotlin/coroutines/Continuation;Lp0/x;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, Lp0/v;

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-direct {p0, v5, v0, p1}, Lp0/v;-><init>(Lp0/x;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, v5, Lp0/x;->a:Lei/e;

    .line 33
    .line 34
    invoke-static {p1, p0, p4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :goto_1
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 39
    .line 40
    if-ne p0, p1, :cond_2

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method

.method public final e()Landroid/os/LocaleList;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lp0/x;->d:LG1/c;

    .line 3
    .line 4
    if-eqz p0, :cond_1

    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    const/16 v2, 0xa

    .line 9
    .line 10
    invoke-static {p0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LG1/c;->a:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, LG1/b;

    .line 34
    .line 35
    iget-object v2, v2, LG1/b;->a:Ljava/util/Locale;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    new-array p0, v0, [Ljava/util/Locale;

    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, [Ljava/util/Locale;

    .line 48
    .line 49
    array-length v0, p0

    .line 50
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, [Ljava/util/Locale;

    .line 55
    .line 56
    new-instance v0, Landroid/os/LocaleList;

    .line 57
    .line 58
    invoke-direct {v0, p0}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_1
    new-instance p0, Landroid/os/LocaleList;

    .line 63
    .line 64
    sget-object v1, LG1/d;->a:LG1/a;

    .line 65
    .line 66
    invoke-virtual {v1}, LG1/a;->a()LG1/c;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-object v1, v1, LG1/c;->a:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, LG1/b;

    .line 77
    .line 78
    iget-object v0, v0, LG1/b;->a:Ljava/util/Locale;

    .line 79
    .line 80
    filled-new-array {v0}, [Ljava/util/Locale;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-direct {p0, v0}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    .line 85
    .line 86
    .line 87
    return-object p0
.end method
