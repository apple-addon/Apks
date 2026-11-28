.class public final Ln9/d;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static d:Ln9/d;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ln9/a;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LUj/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Ln9/d;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Ln9/d;->a:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Ln9/d;->b:Landroidx/lifecycle/MutableLiveData;

    .line 18
    .line 19
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 20
    .line 21
    sget-object v0, LXj/b;->b:LXj/b;

    .line 22
    .line 23
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Ln9/d;->c:LUj/d;

    .line 28
    .line 29
    return-void
.end method

.method public static a(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 3

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lo9/d;->a()Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;->b()Lo9/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0, v1}, Lo9/a;->d(Ljava/lang/String;)Lo9/f;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget-object v2, v1, Lo9/f;->b:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-interface {v0, v1}, Lo9/a;->c(Lo9/f;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    :goto_1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public static e(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/AudioAnalysis;
    .locals 2

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lo9/d;->a()Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;->b()Lo9/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p0}, Lo9/a;->d(Ljava/lang/String;)Lo9/f;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    sget-object v0, Lx9/a2;->a:Lgk/r;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    sget-object v1, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->Companion:Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;->serializer()Lbk/c;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object p0, p0, Lo9/f;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method


# virtual methods
.method public final b(Ljava/util/List;Lo9/g;ZLgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p4, Ln9/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Ln9/b;

    .line 7
    .line 8
    iget v1, v0, Ln9/b;->g:I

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
    iput v1, v0, Ln9/b;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ln9/b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Ln9/b;-><init>(Ln9/d;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Ln9/b;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ln9/b;->g:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-boolean p0, v0, Ln9/b;->d:Z

    .line 37
    .line 38
    iget-object p1, v0, Ln9/b;->c:Ljava/util/Iterator;

    .line 39
    .line 40
    iget-object p2, v0, Ln9/b;->b:Lo9/g;

    .line 41
    .line 42
    iget-object p3, v0, Ln9/b;->a:Ln9/d;

    .line 43
    .line 44
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object v4, p3

    .line 48
    move p3, p0

    .line 49
    move-object p0, v4

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    move-object p4, p1

    .line 63
    check-cast p4, Ljava/util/Collection;

    .line 64
    .line 65
    invoke-interface {p4}, Ljava/util/Collection;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result p4

    .line 69
    if-nez p4, :cond_4

    .line 70
    .line 71
    check-cast p1, Ljava/lang/Iterable;

    .line 72
    .line 73
    const/16 p4, 0x32

    .line 74
    .line 75
    invoke-static {p1, p4}, Lbi/v;->S(Ljava/lang/Iterable;I)Ljava/util/ArrayList;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    :cond_3
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result p4

    .line 87
    if-eqz p4, :cond_4

    .line 88
    .line 89
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p4

    .line 93
    check-cast p4, Ljava/util/List;

    .line 94
    .line 95
    iput-object p0, v0, Ln9/b;->a:Ln9/d;

    .line 96
    .line 97
    iput-object p2, v0, Ln9/b;->b:Lo9/g;

    .line 98
    .line 99
    iput-object p1, v0, Ln9/b;->c:Ljava/util/Iterator;

    .line 100
    .line 101
    iput-boolean p3, v0, Ln9/b;->d:Z

    .line 102
    .line 103
    iput v3, v0, Ln9/b;->g:I

    .line 104
    .line 105
    invoke-virtual {p0, p4, p2, p3, v0}, Ln9/d;->c(Ljava/util/List;Lo9/g;ZLgi/c;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p4

    .line 109
    if-ne p4, v1, :cond_3

    .line 110
    .line 111
    return-object v1

    .line 112
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object p0
.end method

.method public final c(Ljava/util/List;Lo9/g;ZLgi/c;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    instance-of v4, v3, Ln9/c;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Ln9/c;

    .line 15
    .line 16
    iget v5, v4, Ln9/c;->j:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Ln9/c;->j:I

    .line 26
    .line 27
    :goto_0
    move-object v10, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v4, Ln9/c;

    .line 30
    .line 31
    invoke-direct {v4, v0, v3}, Ln9/c;-><init>(Ln9/d;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v3, v10, Ln9/c;->g:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v5, v10, Ln9/c;->j:I

    .line 40
    .line 41
    const/4 v11, 0x1

    .line 42
    const/4 v6, 0x2

    .line 43
    const-string v12, "audio-analysis"

    .line 44
    .line 45
    if-eqz v5, :cond_3

    .line 46
    .line 47
    if-eq v5, v11, :cond_2

    .line 48
    .line 49
    if-ne v5, v6, :cond_1

    .line 50
    .line 51
    iget-boolean v0, v10, Ln9/c;->f:Z

    .line 52
    .line 53
    iget-object v1, v10, Ln9/c;->e:Ljava/util/ArrayList;

    .line 54
    .line 55
    iget-object v2, v10, Ln9/c;->d:Ljava/util/ArrayList;

    .line 56
    .line 57
    iget-object v4, v10, Ln9/c;->c:Lo9/a;

    .line 58
    .line 59
    iget-object v5, v10, Ln9/c;->b:Lo9/g;

    .line 60
    .line 61
    iget-object v6, v10, Ln9/c;->a:Ln9/d;

    .line 62
    .line 63
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-object v14, v1

    .line 67
    move-object v13, v2

    .line 68
    move-object v1, v5

    .line 69
    move v2, v0

    .line 70
    move-object v0, v6

    .line 71
    goto/16 :goto_5

    .line 72
    .line 73
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 74
    .line 75
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 76
    .line 77
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v0

    .line 81
    :cond_2
    iget-boolean v0, v10, Ln9/c;->f:Z

    .line 82
    .line 83
    iget-object v1, v10, Ln9/c;->e:Ljava/util/ArrayList;

    .line 84
    .line 85
    iget-object v2, v10, Ln9/c;->d:Ljava/util/ArrayList;

    .line 86
    .line 87
    iget-object v4, v10, Ln9/c;->c:Lo9/a;

    .line 88
    .line 89
    iget-object v5, v10, Ln9/c;->b:Lo9/g;

    .line 90
    .line 91
    iget-object v6, v10, Ln9/c;->a:Ln9/d;

    .line 92
    .line 93
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    move-object v14, v1

    .line 97
    move-object v13, v2

    .line 98
    move-object v1, v5

    .line 99
    move v2, v0

    .line 100
    move-object v0, v6

    .line 101
    goto/16 :goto_3

    .line 102
    .line 103
    :cond_3
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-static/range {p1 .. p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    sget-object v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 110
    .line 111
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-static {}, Lo9/d;->a()Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;->b()Lo9/a;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    invoke-virtual {v8}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    if-eq v7, v8, :cond_1d

    .line 136
    .line 137
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    new-instance v13, Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 147
    .line 148
    .line 149
    move-object/from16 v7, p1

    .line 150
    .line 151
    check-cast v7, Ljava/lang/Iterable;

    .line 152
    .line 153
    invoke-static {v7}, Lbi/v;->Z(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 154
    .line 155
    .line 156
    move-result-object v14

    .line 157
    if-nez v2, :cond_5

    .line 158
    .line 159
    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    :cond_4
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 164
    .line 165
    .line 166
    move-result v8

    .line 167
    if-eqz v8, :cond_6

    .line 168
    .line 169
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    check-cast v8, Ljava/lang/String;

    .line 174
    .line 175
    const-string v9, "0"

    .line 176
    .line 177
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    if-nez v9, :cond_4

    .line 182
    .line 183
    invoke-static {v8}, Ln9/d;->e(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/AudioAnalysis;

    .line 184
    .line 185
    .line 186
    move-result-object v9

    .line 187
    if-nez v9, :cond_4

    .line 188
    .line 189
    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_5
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 194
    .line 195
    .line 196
    :cond_6
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 197
    .line 198
    .line 199
    move-result v7

    .line 200
    iget-object v8, v0, Ln9/d;->b:Landroidx/lifecycle/MutableLiveData;

    .line 201
    .line 202
    if-eqz v7, :cond_7

    .line 203
    .line 204
    new-instance v0, Ln9/a;

    .line 205
    .line 206
    sget-object v1, Ln9/a$a;->ERROR:Ln9/a$a;

    .line 207
    .line 208
    invoke-direct {v0, v1}, Ln9/a;-><init>(Ln9/a$a;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v8, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    return-object v0

    .line 217
    :cond_7
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 218
    .line 219
    .line 220
    move-result v7

    .line 221
    if-eqz v7, :cond_8

    .line 222
    .line 223
    new-instance v0, Ln9/a;

    .line 224
    .line 225
    invoke-static {v14}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    check-cast v1, Ljava/lang/String;

    .line 230
    .line 231
    sget-object v1, Ln9/a$a;->COMPLETE:Ln9/a$a;

    .line 232
    .line 233
    invoke-direct {v0, v1}, Ln9/a;-><init>(Ln9/a$a;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v8, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 240
    .line 241
    return-object v0

    .line 242
    :cond_8
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 243
    .line 244
    .line 245
    move-result v7

    .line 246
    const-string v8, "loudnessCurve,fades"

    .line 247
    .line 248
    const-string v9, "extend"

    .line 249
    .line 250
    const-string v15, "include"

    .line 251
    .line 252
    if-ne v7, v11, :cond_a

    .line 253
    .line 254
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 255
    .line 256
    .line 257
    move-result v7

    .line 258
    if-ne v7, v11, :cond_a

    .line 259
    .line 260
    invoke-static {v13}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v6

    .line 264
    move-object v7, v6

    .line 265
    check-cast v7, Ljava/lang/String;

    .line 266
    .line 267
    new-instance v6, Lkotlin/Pair;

    .line 268
    .line 269
    invoke-direct {v6, v15, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    new-instance v15, Lkotlin/Pair;

    .line 273
    .line 274
    invoke-direct {v15, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    filled-new-array {v6, v15}, [Lkotlin/Pair;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    invoke-static {v6}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    iput-object v0, v10, Ln9/c;->a:Ln9/d;

    .line 286
    .line 287
    iput-object v1, v10, Ln9/c;->b:Lo9/g;

    .line 288
    .line 289
    iput-object v3, v10, Ln9/c;->c:Lo9/a;

    .line 290
    .line 291
    iput-object v13, v10, Ln9/c;->d:Ljava/util/ArrayList;

    .line 292
    .line 293
    iput-object v14, v10, Ln9/c;->e:Ljava/util/ArrayList;

    .line 294
    .line 295
    iput-boolean v2, v10, Ln9/c;->f:Z

    .line 296
    .line 297
    iput v11, v10, Ln9/c;->j:I

    .line 298
    .line 299
    const-string v6, "songs"

    .line 300
    .line 301
    const-string v8, "audio-analysis"

    .line 302
    .line 303
    invoke-interface/range {v5 .. v10}, Lw9/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    if-ne v5, v4, :cond_9

    .line 308
    .line 309
    goto :goto_4

    .line 310
    :cond_9
    move-object v4, v3

    .line 311
    move-object v3, v5

    .line 312
    :goto_3
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 313
    .line 314
    goto :goto_6

    .line 315
    :cond_a
    new-instance v7, Lkotlin/Pair;

    .line 316
    .line 317
    invoke-direct {v7, v15, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    new-instance v15, Lkotlin/Pair;

    .line 321
    .line 322
    invoke-direct {v15, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    filled-new-array {v7, v15}, [Lkotlin/Pair;

    .line 326
    .line 327
    .line 328
    move-result-object v7

    .line 329
    invoke-static {v7}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    iput-object v0, v10, Ln9/c;->a:Ln9/d;

    .line 334
    .line 335
    iput-object v1, v10, Ln9/c;->b:Lo9/g;

    .line 336
    .line 337
    iput-object v3, v10, Ln9/c;->c:Lo9/a;

    .line 338
    .line 339
    iput-object v13, v10, Ln9/c;->d:Ljava/util/ArrayList;

    .line 340
    .line 341
    iput-object v14, v10, Ln9/c;->e:Ljava/util/ArrayList;

    .line 342
    .line 343
    iput-boolean v2, v10, Ln9/c;->f:Z

    .line 344
    .line 345
    iput v6, v10, Ln9/c;->j:I

    .line 346
    .line 347
    const-string v6, "songs"

    .line 348
    .line 349
    invoke-interface {v5, v6, v13, v7, v10}, Lw9/a;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v5

    .line 353
    if-ne v5, v4, :cond_b

    .line 354
    .line 355
    :goto_4
    return-object v4

    .line 356
    :cond_b
    move-object v4, v3

    .line 357
    move-object v3, v5

    .line 358
    :goto_5
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 359
    .line 360
    :goto_6
    if-eqz v3, :cond_c

    .line 361
    .line 362
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    goto :goto_7

    .line 367
    :cond_c
    const/4 v3, 0x0

    .line 368
    :goto_7
    iget-object v6, v0, Ln9/d;->a:Ljava/lang/String;

    .line 369
    .line 370
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 371
    .line 372
    .line 373
    if-eqz v3, :cond_d

    .line 374
    .line 375
    array-length v6, v3

    .line 376
    new-instance v7, Ljava/lang/Integer;

    .line 377
    .line 378
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 379
    .line 380
    .line 381
    :cond_d
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 382
    .line 383
    .line 384
    move-result-object v6

    .line 385
    invoke-virtual {v6}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    if-eqz v3, :cond_1c

    .line 389
    .line 390
    array-length v6, v3

    .line 391
    const/4 v7, 0x0

    .line 392
    move v8, v7

    .line 393
    :goto_8
    if-ge v8, v6, :cond_1c

    .line 394
    .line 395
    aget-object v9, v3, v8

    .line 396
    .line 397
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 398
    .line 399
    .line 400
    move-result v10

    .line 401
    if-le v10, v11, :cond_13

    .line 402
    .line 403
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 404
    .line 405
    .line 406
    move-result-object v9

    .line 407
    if-eqz v9, :cond_e

    .line 408
    .line 409
    invoke-interface {v9, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v9

    .line 413
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 414
    .line 415
    goto :goto_9

    .line 416
    :cond_e
    const/4 v9, 0x0

    .line 417
    :goto_9
    if-eqz v9, :cond_f

    .line 418
    .line 419
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 420
    .line 421
    .line 422
    move-result-object v10

    .line 423
    goto :goto_a

    .line 424
    :cond_f
    const/4 v10, 0x0

    .line 425
    :goto_a
    if-eqz v10, :cond_12

    .line 426
    .line 427
    array-length v10, v10

    .line 428
    if-nez v10, :cond_10

    .line 429
    .line 430
    goto :goto_c

    .line 431
    :cond_10
    if-eqz v9, :cond_11

    .line 432
    .line 433
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 434
    .line 435
    .line 436
    move-result-object v9

    .line 437
    if-eqz v9, :cond_11

    .line 438
    .line 439
    aget-object v9, v9, v7

    .line 440
    .line 441
    goto :goto_b

    .line 442
    :cond_11
    const/4 v9, 0x0

    .line 443
    :goto_b
    check-cast v9, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;

    .line 444
    .line 445
    goto :goto_d

    .line 446
    :cond_12
    :goto_c
    const/4 v9, 0x0

    .line 447
    goto :goto_d

    .line 448
    :cond_13
    check-cast v9, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;

    .line 449
    .line 450
    :goto_d
    if-eqz v9, :cond_1a

    .line 451
    .line 452
    sget-object v10, Lx9/a2;->a:Lgk/r;

    .line 453
    .line 454
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 455
    .line 456
    .line 457
    sget-object v13, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->Companion:Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;

    .line 458
    .line 459
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;->serializer()Lbk/c;

    .line 460
    .line 461
    .line 462
    move-result-object v13

    .line 463
    invoke-virtual {v10, v13, v9}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v17

    .line 467
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v10

    .line 471
    if-eqz v10, :cond_1b

    .line 472
    .line 473
    invoke-static {v10}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 474
    .line 475
    .line 476
    move-result v10

    .line 477
    if-eqz v10, :cond_14

    .line 478
    .line 479
    goto/16 :goto_12

    .line 480
    .line 481
    :cond_14
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->getFades()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;

    .line 482
    .line 483
    .line 484
    move-result-object v10

    .line 485
    if-eqz v10, :cond_15

    .line 486
    .line 487
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;->getFadeIn()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;

    .line 488
    .line 489
    .line 490
    move-result-object v13

    .line 491
    goto :goto_e

    .line 492
    :cond_15
    const/4 v13, 0x0

    .line 493
    :goto_e
    if-eqz v13, :cond_17

    .line 494
    .line 495
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;->getFadeOut()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;

    .line 496
    .line 497
    .line 498
    move-result-object v10

    .line 499
    if-nez v10, :cond_16

    .line 500
    .line 501
    goto :goto_f

    .line 502
    :cond_16
    move/from16 v21, v11

    .line 503
    .line 504
    goto :goto_10

    .line 505
    :cond_17
    :goto_f
    move/from16 v21, v7

    .line 506
    .line 507
    :goto_10
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 508
    .line 509
    .line 510
    move-result v10

    .line 511
    if-eqz v2, :cond_19

    .line 512
    .line 513
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v13

    .line 517
    invoke-static {v13}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    invoke-interface {v4, v13}, Lo9/a;->d(Ljava/lang/String;)Lo9/f;

    .line 521
    .line 522
    .line 523
    move-result-object v13

    .line 524
    if-eqz v13, :cond_18

    .line 525
    .line 526
    new-instance v15, Ljava/lang/Integer;

    .line 527
    .line 528
    iget v5, v13, Lo9/f;->c:I

    .line 529
    .line 530
    invoke-direct {v15, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 531
    .line 532
    .line 533
    goto :goto_11

    .line 534
    :cond_18
    const/4 v15, 0x0

    .line 535
    :goto_11
    if-eqz v15, :cond_19

    .line 536
    .line 537
    iget v10, v13, Lo9/f;->c:I

    .line 538
    .line 539
    :cond_19
    move/from16 v18, v10

    .line 540
    .line 541
    new-instance v15, Lo9/f;

    .line 542
    .line 543
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v16

    .line 547
    invoke-static/range {v16 .. v16}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 548
    .line 549
    .line 550
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 551
    .line 552
    .line 553
    move-result-wide v19

    .line 554
    invoke-direct/range {v15 .. v21}, Lo9/f;-><init>(Ljava/lang/String;Ljava/lang/String;IJI)V

    .line 555
    .line 556
    .line 557
    filled-new-array {v15}, [Lo9/f;

    .line 558
    .line 559
    .line 560
    move-result-object v5

    .line 561
    invoke-interface {v4, v5}, Lo9/a;->a([Lo9/f;)V

    .line 562
    .line 563
    .line 564
    iget-object v5, v0, Ln9/d;->b:Landroidx/lifecycle/MutableLiveData;

    .line 565
    .line 566
    new-instance v10, Ln9/a;

    .line 567
    .line 568
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v13

    .line 572
    invoke-static {v13}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 573
    .line 574
    .line 575
    sget-object v13, Ln9/a$a;->COMPLETE:Ln9/a$a;

    .line 576
    .line 577
    invoke-direct {v10, v13}, Ln9/a;-><init>(Ln9/a$a;)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v5, v10}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    goto :goto_12

    .line 587
    :cond_1a
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    :cond_1b
    :goto_12
    add-int/lit8 v8, v8, 0x1

    .line 591
    .line 592
    goto/16 :goto_8

    .line 593
    .line 594
    :cond_1c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 595
    .line 596
    return-object v0

    .line 597
    :cond_1d
    new-instance v0, Ljava/lang/RuntimeException;

    .line 598
    .line 599
    const-string v1, "This cannot run in the UI Thread"

    .line 600
    .line 601
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    throw v0
.end method

.method public final d(Ljava/util/List;Lo9/g;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lo9/g;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "idsList"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "source"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 12
    .line 13
    sget-object v0, LXj/b;->b:LXj/b;

    .line 14
    .line 15
    new-instance v1, Ln9/d$a;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p0, p1, p2, v2}, Ln9/d$a;-><init>(Ln9/d;Ljava/util/List;Lo9/g;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x2

    .line 22
    iget-object p0, p0, Ln9/d;->c:LUj/d;

    .line 23
    .line 24
    invoke-static {p0, v0, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 25
    .line 26
    .line 27
    return-void
.end method
