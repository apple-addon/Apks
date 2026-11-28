.class public final Lxa/b;
.super Landroidx/paging/e0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/b$a;,
        Lxa/b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/e0<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic j:I


# instance fields
.field public final c:Ljava/lang/String;

.field public d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public final f:Lu3/a;

.field public final g:Z

.field public final h:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public volatile i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Landroidx/lifecycle/MutableLiveData;Lu3/a;Z)V
    .locals 1

    .line 1
    const-string v0, "mPathQueryParams"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mPaginationStatusResult"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "mRetryScope"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Landroidx/paging/e0;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lxa/b;->c:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p2, p0, Lxa/b;->d:Ljava/util/Map;

    .line 22
    .line 23
    iput-object p3, p0, Lxa/b;->e:Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    iput-object p4, p0, Lxa/b;->f:Lu3/a;

    .line 26
    .line 27
    iput-boolean p5, p0, Lxa/b;->g:Z

    .line 28
    .line 29
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Ljava/util/Collections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lxa/b;->h:Ljava/util/Set;

    .line 39
    .line 40
    return-void
.end method

.method public static final i(Lxa/b;IJJFLxa/b$c$a;Lgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p8

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    instance-of v1, v0, Lxa/e;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    move-object v1, v0

    .line 11
    check-cast v1, Lxa/e;

    .line 12
    .line 13
    iget v2, v1, Lxa/e;->j:I

    .line 14
    .line 15
    const/high16 v3, -0x80000000

    .line 16
    .line 17
    and-int v4, v2, v3

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    sub-int/2addr v2, v3

    .line 22
    iput v2, v1, Lxa/e;->j:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v1, Lxa/e;

    .line 26
    .line 27
    move-object/from16 v2, p0

    .line 28
    .line 29
    invoke-direct {v1, v2, v0}, Lxa/e;-><init>(Lxa/b;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v0, v1, Lxa/e;->g:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v3, v1, Lxa/e;->j:I

    .line 37
    .line 38
    const/4 v4, 0x3

    .line 39
    const/4 v5, 0x2

    .line 40
    const/4 v6, 0x1

    .line 41
    if-eqz v3, :cond_5

    .line 42
    .line 43
    if-eq v3, v6, :cond_4

    .line 44
    .line 45
    if-eq v3, v5, :cond_2

    .line 46
    .line 47
    if-ne v3, v4, :cond_1

    .line 48
    .line 49
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0

    .line 61
    :cond_2
    iget v3, v1, Lxa/e;->f:I

    .line 62
    .line 63
    iget v7, v1, Lxa/e;->e:I

    .line 64
    .line 65
    iget v8, v1, Lxa/e;->b:F

    .line 66
    .line 67
    iget-wide v9, v1, Lxa/e;->a:J

    .line 68
    .line 69
    iget-object v11, v1, Lxa/e;->d:Lkotlin/jvm/internal/E;

    .line 70
    .line 71
    iget-object v12, v1, Lxa/e;->c:Loi/l;

    .line 72
    .line 73
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    move-wide v15, v9

    .line 77
    move-object v10, v1

    .line 78
    move v1, v8

    .line 79
    move-object v9, v11

    .line 80
    move v11, v7

    .line 81
    move-wide v7, v15

    .line 82
    goto/16 :goto_3

    .line 83
    .line 84
    :cond_4
    iget v3, v1, Lxa/e;->f:I

    .line 85
    .line 86
    iget v7, v1, Lxa/e;->e:I

    .line 87
    .line 88
    iget v8, v1, Lxa/e;->b:F

    .line 89
    .line 90
    iget-wide v9, v1, Lxa/e;->a:J

    .line 91
    .line 92
    iget-object v11, v1, Lxa/e;->d:Lkotlin/jvm/internal/E;

    .line 93
    .line 94
    iget-object v12, v1, Lxa/e;->c:Loi/l;

    .line 95
    .line 96
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 97
    .line 98
    .line 99
    return-object v0

    .line 100
    :catch_0
    move-exception v0

    .line 101
    goto :goto_2

    .line 102
    :cond_5
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    new-instance v0, Lkotlin/jvm/internal/E;

    .line 106
    .line 107
    invoke-direct {v0}, Lkotlin/jvm/internal/E;-><init>()V

    .line 108
    .line 109
    .line 110
    move-wide/from16 v7, p2

    .line 111
    .line 112
    iput-wide v7, v0, Lkotlin/jvm/internal/E;->a:J

    .line 113
    .line 114
    add-int/lit8 v3, p1, -0x1

    .line 115
    .line 116
    const/4 v7, 0x0

    .line 117
    move-object v9, v0

    .line 118
    move-object v10, v1

    .line 119
    move v11, v3

    .line 120
    move v12, v7

    .line 121
    move-wide/from16 v7, p4

    .line 122
    .line 123
    move/from16 v1, p6

    .line 124
    .line 125
    move-object/from16 v3, p7

    .line 126
    .line 127
    :goto_1
    if-ge v12, v11, :cond_8

    .line 128
    .line 129
    :try_start_1
    iput-object v3, v10, Lxa/e;->c:Loi/l;

    .line 130
    .line 131
    iput-object v9, v10, Lxa/e;->d:Lkotlin/jvm/internal/E;

    .line 132
    .line 133
    iput-wide v7, v10, Lxa/e;->a:J

    .line 134
    .line 135
    iput v1, v10, Lxa/e;->b:F

    .line 136
    .line 137
    iput v11, v10, Lxa/e;->e:I

    .line 138
    .line 139
    iput v12, v10, Lxa/e;->f:I

    .line 140
    .line 141
    iput v6, v10, Lxa/e;->j:I

    .line 142
    .line 143
    invoke-interface {v3, v10}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 147
    if-ne v0, v2, :cond_6

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_6
    move-object v2, v0

    .line 151
    goto :goto_4

    .line 152
    :catch_1
    move-exception v0

    .line 153
    move v15, v12

    .line 154
    move-object v12, v3

    .line 155
    move v3, v15

    .line 156
    move-wide v15, v7

    .line 157
    move v8, v1

    .line 158
    move-object v1, v10

    .line 159
    move v7, v11

    .line 160
    move-object v11, v9

    .line 161
    move-wide v9, v15

    .line 162
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    sget-object v13, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 167
    .line 168
    invoke-virtual {v13, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    iget-wide v13, v11, Lkotlin/jvm/internal/E;->a:J

    .line 176
    .line 177
    iput-object v12, v1, Lxa/e;->c:Loi/l;

    .line 178
    .line 179
    iput-object v11, v1, Lxa/e;->d:Lkotlin/jvm/internal/E;

    .line 180
    .line 181
    iput-wide v9, v1, Lxa/e;->a:J

    .line 182
    .line 183
    iput v8, v1, Lxa/e;->b:F

    .line 184
    .line 185
    iput v7, v1, Lxa/e;->e:I

    .line 186
    .line 187
    iput v3, v1, Lxa/e;->f:I

    .line 188
    .line 189
    iput v5, v1, Lxa/e;->j:I

    .line 190
    .line 191
    invoke-static {v13, v14, v1}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    if-ne v0, v2, :cond_3

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :goto_3
    iget-wide v13, v9, Lkotlin/jvm/internal/E;->a:J

    .line 199
    .line 200
    long-to-float v0, v13

    .line 201
    mul-float/2addr v0, v1

    .line 202
    float-to-double v13, v0

    .line 203
    invoke-static {v13, v14}, Lqi/a;->c(D)J

    .line 204
    .line 205
    .line 206
    move-result-wide v13

    .line 207
    cmp-long v0, v13, v7

    .line 208
    .line 209
    if-lez v0, :cond_7

    .line 210
    .line 211
    move-wide v13, v7

    .line 212
    :cond_7
    iput-wide v13, v9, Lkotlin/jvm/internal/E;->a:J

    .line 213
    .line 214
    add-int/lit8 v0, v3, 0x1

    .line 215
    .line 216
    move-object v3, v12

    .line 217
    move v12, v0

    .line 218
    goto :goto_1

    .line 219
    :cond_8
    const/4 v0, 0x0

    .line 220
    iput-object v0, v10, Lxa/e;->c:Loi/l;

    .line 221
    .line 222
    iput-object v0, v10, Lxa/e;->d:Lkotlin/jvm/internal/E;

    .line 223
    .line 224
    iput v4, v10, Lxa/e;->j:I

    .line 225
    .line 226
    invoke-interface {v3, v10}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    if-ne v0, v2, :cond_6

    .line 231
    .line 232
    :goto_4
    return-object v2
.end method


# virtual methods
.method public final g(Landroidx/paging/e0$b;Landroidx/paging/e0$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$b;",
            "Landroidx/paging/e0$a<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget p1, p1, Landroidx/paging/e0$b;->c:I

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v0, v1, p1, v1}, Lxa/b;->k(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p2, p1, p0}, Landroidx/paging/e0$a;->b(ILjava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final h(Landroidx/paging/e0$d;Landroidx/paging/e0$c;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$d;",
            "Landroidx/paging/e0$c<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v2, p0, Lxa/b;->i:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v6, p0, Lxa/b;->f:Lu3/a;

    .line 4
    .line 5
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v7, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    new-instance v0, Lxa/b$c;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v3, p1

    .line 14
    move-object v4, p2

    .line 15
    invoke-direct/range {v0 .. v5}, Lxa/b$c;-><init>(Lxa/b;Ljava/lang/String;Landroidx/paging/e0$d;Landroidx/paging/e0$c;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x2

    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-static {v6, v7, p1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    new-instance p1, LI/y0;

    .line 25
    .line 26
    const/4 p2, 0x4

    .line 27
    invoke-direct {p1, v1, p2, v4}, LI/y0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final j(Landroidx/paging/e0$c;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/e0$c<",
            "TT;>;",
            "Ljava/util/List<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/b;->h:Ljava/util/Set;

    .line 2
    .line 3
    const-string v1, "mInvokedRangeCallbacks"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lxa/b;->h:Ljava/util/Set;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lxa/b;->h:Ljava/util/Set;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {p0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroidx/paging/e0$c;->a(Ljava/util/List;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    :goto_0
    monitor-exit v0

    .line 53
    return-void

    .line 54
    :goto_1
    monitor-exit v0

    .line 55
    throw p0
.end method

.method public final k(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-boolean v0, p0, Lxa/b;->g:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    :goto_0
    move v3, v0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_0

    .line 12
    :goto_1
    if-eqz v3, :cond_1

    .line 13
    .line 14
    :goto_2
    move-object v2, p4

    .line 15
    goto :goto_3

    .line 16
    :cond_1
    iget-object p4, p0, Lxa/b;->c:Ljava/lang/String;

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :goto_3
    if-nez v2, :cond_3

    .line 20
    .line 21
    if-eqz v3, :cond_2

    .line 22
    .line 23
    const-string p0, "cursorSnapshot MUST be non-null before attempting a paginated load. The previous load did not populate a next-page cursor."

    .line 24
    .line 25
    goto :goto_4

    .line 26
    :cond_2
    const-string p0, "path MUST be set to a non-null value first before attempting to load the result!"

    .line 27
    .line 28
    :goto_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_3
    new-instance p4, Lxa/c;

    .line 39
    .line 40
    invoke-direct {p4, v2, p1, p0}, Lxa/c;-><init>(Ljava/lang/String;ZLxa/b;)V

    .line 41
    .line 42
    .line 43
    new-instance v8, Lkotlin/jvm/internal/F;

    .line 44
    .line 45
    invoke-direct {v8}, Lkotlin/jvm/internal/F;-><init>()V

    .line 46
    .line 47
    .line 48
    new-instance v0, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 54
    .line 55
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 56
    .line 57
    sget-object v0, LXj/b;->b:LXj/b;

    .line 58
    .line 59
    invoke-virtual {v0, p4}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 60
    .line 61
    .line 62
    move-result-object p4

    .line 63
    new-instance v1, Lxa/d;

    .line 64
    .line 65
    const/4 v9, 0x0

    .line 66
    move-object v4, p0

    .line 67
    move v7, p1

    .line 68
    move-object v5, p2

    .line 69
    move-object v6, p3

    .line 70
    invoke-direct/range {v1 .. v9}, Lxa/d;-><init>(Ljava/lang/String;ZLxa/b;Ljava/lang/Integer;Ljava/lang/Integer;ZLkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p4, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    iget-object p0, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p0, Ljava/lang/Iterable;

    .line 79
    .line 80
    new-instance p1, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    :cond_4
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    if-eqz p2, :cond_5

    .line 94
    .line 95
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    move-object p3, p2

    .line 100
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 101
    .line 102
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    if-eqz p3, :cond_4

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_5
    return-object p1
.end method
