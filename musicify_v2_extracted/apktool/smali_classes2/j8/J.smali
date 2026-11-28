.class public final Lj8/J;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lj8/J;

.field public static final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lj8/J;

    .line 2
    .line 3
    invoke-direct {v0}, Lj8/J;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lj8/J;->a:Lj8/J;

    .line 7
    .line 8
    const-class v0, Lj8/J;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lj8/J;->b:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lk9/m;Lj8/B;)Lj8/C;
    .locals 7

    .line 1
    iget-object v0, p1, Lj8/B;->d:Lj8/K;

    .line 2
    .line 3
    sget-object v1, Lj8/K;->ADMINISTRATIVE_AREA:Lj8/K;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lk9/m;->e:Ljava/lang/String;

    .line 8
    .line 9
    :goto_0
    move-object v4, v0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object v0, p0, Lk9/m;->g:Ljava/lang/String;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :goto_1
    invoke-static {p1}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    iget-object v6, p0, Lk9/m;->h:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v4, :cond_2

    .line 21
    .line 22
    if-eqz v6, :cond_2

    .line 23
    .line 24
    if-eqz v3, :cond_2

    .line 25
    .line 26
    new-instance v1, Lj8/C;

    .line 27
    .line 28
    iget-object p0, p0, Lk9/m;->f:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    const-string v0, ", "

    .line 33
    .line 34
    invoke-static {v4, v0, p0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    move-object v5, p0

    .line 39
    :goto_2
    move-object v2, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_1
    move-object v5, v4

    .line 42
    goto :goto_2

    .line 43
    :goto_3
    invoke-direct/range {v1 .. v6}, Lj8/C;-><init>(Lj8/B;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object v1

    .line 47
    :cond_2
    const-string p0, "convertMapApiResultToLocationOption(): city = "

    .line 48
    .line 49
    const-string p1, " country = "

    .line 50
    .line 51
    const-string v0, " geohash = "

    .line 52
    .line 53
    invoke-static {p0, v4, p1, v6, v0}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    sget-object p1, Lj8/J;->b:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {p1, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const/4 p0, 0x0

    .line 70
    return-object p0
.end method

.method public static final f(Lj8/B;)Ljava/lang/String;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_7

    .line 5
    .line 6
    sget-object v2, Lj8/J;->a:Lj8/J;

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-wide v2, v0, Lj8/B;->a:D

    .line 12
    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide v4

    .line 17
    const-wide v6, 0x4056800000000000L    # 90.0

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    cmpl-double v4, v4, v6

    .line 23
    .line 24
    iget-wide v8, v0, Lj8/B;->b:D

    .line 25
    .line 26
    if-gtz v4, :cond_6

    .line 27
    .line 28
    invoke-static {v8, v9}, Ljava/lang/Math;->abs(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v4

    .line 32
    const-wide v10, 0x4066800000000000L    # 180.0

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    cmpl-double v0, v4, v10

    .line 38
    .line 39
    if-lez v0, :cond_0

    .line 40
    .line 41
    goto/16 :goto_3

    .line 42
    .line 43
    :cond_0
    const-wide v4, -0x3fa9800000000000L    # -90.0

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    const-wide v12, -0x3f99800000000000L    # -180.0

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    const-string v14, ""

    .line 54
    .line 55
    const/16 p0, 0x1

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    const/4 v15, 0x1

    .line 59
    :goto_0
    const/16 v16, 0x0

    .line 60
    .line 61
    :goto_1
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    move-wide/from16 v17, v4

    .line 66
    .line 67
    const/4 v4, 0x4

    .line 68
    if-ge v1, v4, :cond_5

    .line 69
    .line 70
    const/4 v1, 0x2

    .line 71
    if-eqz v15, :cond_2

    .line 72
    .line 73
    add-double v19, v12, v10

    .line 74
    .line 75
    int-to-double v4, v1

    .line 76
    div-double v19, v19, v4

    .line 77
    .line 78
    cmpl-double v1, v8, v19

    .line 79
    .line 80
    if-ltz v1, :cond_1

    .line 81
    .line 82
    rsub-int/lit8 v1, v0, 0x4

    .line 83
    .line 84
    shl-int v1, p0, v1

    .line 85
    .line 86
    or-int v16, v16, v1

    .line 87
    .line 88
    move/from16 v1, v16

    .line 89
    .line 90
    move-wide/from16 v4, v17

    .line 91
    .line 92
    move-wide/from16 v12, v19

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_1
    move/from16 v1, v16

    .line 96
    .line 97
    move-wide/from16 v4, v17

    .line 98
    .line 99
    move-wide/from16 v10, v19

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_2
    add-double v4, v17, v6

    .line 103
    .line 104
    move-wide/from16 v19, v4

    .line 105
    .line 106
    int-to-double v4, v1

    .line 107
    div-double v4, v19, v4

    .line 108
    .line 109
    cmpl-double v1, v2, v4

    .line 110
    .line 111
    if-ltz v1, :cond_3

    .line 112
    .line 113
    rsub-int/lit8 v1, v0, 0x4

    .line 114
    .line 115
    shl-int v1, p0, v1

    .line 116
    .line 117
    or-int v16, v16, v1

    .line 118
    .line 119
    move/from16 v1, v16

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_3
    move-wide v6, v4

    .line 123
    move/from16 v1, v16

    .line 124
    .line 125
    move-wide/from16 v4, v17

    .line 126
    .line 127
    :goto_2
    xor-int/lit8 v15, v15, 0x1

    .line 128
    .line 129
    move-wide/from16 v17, v4

    .line 130
    .line 131
    const/4 v4, 0x4

    .line 132
    if-ge v0, v4, :cond_4

    .line 133
    .line 134
    add-int/lit8 v0, v0, 0x1

    .line 135
    .line 136
    move/from16 v16, v1

    .line 137
    .line 138
    move-wide/from16 v4, v17

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_4
    const-string v0, "0123456789bcdefghjkmnpqrstuvwxyz"

    .line 142
    .line 143
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    new-instance v1, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v14

    .line 162
    move-wide/from16 v4, v17

    .line 163
    .line 164
    const/4 v0, 0x0

    .line 165
    goto :goto_0

    .line 166
    :cond_5
    return-object v14

    .line 167
    :cond_6
    :goto_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    const-string v4, "latitude/longitude given is out of range with values "

    .line 170
    .line 171
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const-string v2, "/"

    .line 178
    .line 179
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    sget-object v2, Lj8/J;->b:Ljava/lang/String;

    .line 190
    .line 191
    invoke-static {v2, v0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    :cond_7
    return-object v1
.end method

.method public static i(Ljava/lang/String;)Lj8/K;
    .locals 3

    .line 1
    invoke-static {}, Lj8/K;->a()Lhi/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Lj8/K;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x0

    .line 34
    :goto_0
    check-cast v1, Lj8/K;

    .line 35
    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    sget-object p0, Lj8/K;->LOCALITY:Lj8/K;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_2
    return-object v1
.end method


# virtual methods
.method public final b(Ljava/util/List;Lgi/c;)Ljava/io/Serializable;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p2, Lj8/D;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    move-object v1, p2

    .line 7
    check-cast v1, Lj8/D;

    .line 8
    .line 9
    iget v2, v1, Lj8/D;->d:I

    .line 10
    .line 11
    const/high16 v3, -0x80000000

    .line 12
    .line 13
    and-int v4, v2, v3

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    sub-int/2addr v2, v3

    .line 18
    iput v2, v1, Lj8/D;->d:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v1, Lj8/D;

    .line 22
    .line 23
    invoke-direct {v1, p0, p2}, Lj8/D;-><init>(Lj8/J;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p0, v1, Lj8/D;->b:Ljava/lang/Object;

    .line 27
    .line 28
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 29
    .line 30
    iget v2, v1, Lj8/D;->d:I

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    sget-object v4, Lj8/J;->b:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v0, :cond_1

    .line 38
    .line 39
    iget-object p1, v1, Lj8/D;->a:Ljava/util/List;

    .line 40
    .line 41
    check-cast p1, Ljava/util/List;

    .line 42
    .line 43
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    move-object p0, p1

    .line 59
    check-cast p0, Ljava/util/Collection;

    .line 60
    .line 61
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_11

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    new-instance v2, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    const-string v5, "fetchBulkReverseGeocode: fetching bulk reverse geocode > size "

    .line 74
    .line 75
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {v4, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    new-instance p0, Lj8/u;

    .line 89
    .line 90
    invoke-direct {p0}, Lj8/u;-><init>()V

    .line 91
    .line 92
    .line 93
    move-object p0, p1

    .line 94
    check-cast p0, Ljava/util/List;

    .line 95
    .line 96
    iput-object p0, v1, Lj8/D;->a:Ljava/util/List;

    .line 97
    .line 98
    iput v0, v1, Lj8/D;->d:I

    .line 99
    .line 100
    move-object v5, p1

    .line 101
    check-cast v5, Ljava/lang/Iterable;

    .line 102
    .line 103
    new-instance v9, LO/d;

    .line 104
    .line 105
    const/4 p0, 0x7

    .line 106
    invoke-direct {v9, p0}, LO/d;-><init>(I)V

    .line 107
    .line 108
    .line 109
    const/4 v8, 0x0

    .line 110
    const/16 v10, 0x1e

    .line 111
    .line 112
    const-string v6, ","

    .line 113
    .line 114
    const/4 v7, 0x0

    .line 115
    invoke-static/range {v5 .. v10}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 120
    .line 121
    sget-object v2, LXj/b;->b:LXj/b;

    .line 122
    .line 123
    new-instance v5, Lj8/o;

    .line 124
    .line 125
    invoke-direct {v5, p0, v3}, Lj8/o;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v2, v5, v1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-ne p0, p2, :cond_3

    .line 133
    .line 134
    return-object p2

    .line 135
    :cond_3
    :goto_1
    check-cast p0, Lk9/b;

    .line 136
    .line 137
    const/4 p2, 0x0

    .line 138
    if-eqz p0, :cond_5

    .line 139
    .line 140
    iget-object v1, p0, Lk9/b;->a:[Lk9/l;

    .line 141
    .line 142
    if-eqz v1, :cond_5

    .line 143
    .line 144
    new-instance v2, Ljava/util/ArrayList;

    .line 145
    .line 146
    array-length v5, v1

    .line 147
    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 148
    .line 149
    .line 150
    array-length v5, v1

    .line 151
    move v6, p2

    .line 152
    :goto_2
    if-ge v6, v5, :cond_6

    .line 153
    .line 154
    aget-object v7, v1, v6

    .line 155
    .line 156
    iget-object v7, v7, Lk9/l;->a:[Lk9/m;

    .line 157
    .line 158
    if-eqz v7, :cond_4

    .line 159
    .line 160
    invoke-static {v7}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    check-cast v7, Lk9/m;

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_4
    move-object v7, v3

    .line 168
    :goto_3
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    add-int/2addr v6, v0

    .line 172
    goto :goto_2

    .line 173
    :cond_5
    move-object v2, v3

    .line 174
    :cond_6
    if-eqz p0, :cond_7

    .line 175
    .line 176
    iget-object v1, p0, Lk9/b;->b:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_7
    move-object v1, v3

    .line 180
    :goto_4
    if-eqz v1, :cond_a

    .line 181
    .line 182
    array-length v1, v1

    .line 183
    if-nez v1, :cond_8

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_8
    if-eqz p0, :cond_9

    .line 187
    .line 188
    iget-object p0, p0, Lk9/b;->b:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_9
    move-object p0, v3

    .line 192
    :goto_5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    const-string v5, "fetchBulkReverseGeocode: reverseBulkGeocode errors "

    .line 195
    .line 196
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-static {v4, p0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_a
    :goto_6
    if-eqz v2, :cond_10

    .line 210
    .line 211
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 212
    .line 213
    .line 214
    move-result p0

    .line 215
    if-eqz p0, :cond_b

    .line 216
    .line 217
    goto :goto_9

    .line 218
    :cond_b
    check-cast p1, Ljava/lang/Iterable;

    .line 219
    .line 220
    new-instance p0, Ljava/util/ArrayList;

    .line 221
    .line 222
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-eqz v1, :cond_f

    .line 234
    .line 235
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    add-int/lit8 v4, p2, 0x1

    .line 240
    .line 241
    if-ltz p2, :cond_e

    .line 242
    .line 243
    check-cast v1, Lj8/B;

    .line 244
    .line 245
    invoke-static {p2, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p2

    .line 249
    check-cast p2, Lk9/m;

    .line 250
    .line 251
    if-eqz p2, :cond_c

    .line 252
    .line 253
    sget-object v5, Lj8/J;->a:Lj8/J;

    .line 254
    .line 255
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    invoke-static {p2, v1}, Lj8/J;->a(Lk9/m;Lj8/B;)Lj8/C;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    goto :goto_8

    .line 263
    :cond_c
    move-object p2, v3

    .line 264
    :goto_8
    if-eqz p2, :cond_d

    .line 265
    .line 266
    invoke-virtual {p0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    :cond_d
    move p2, v4

    .line 270
    goto :goto_7

    .line 271
    :cond_e
    invoke-static {}, Lbi/o;->z()V

    .line 272
    .line 273
    .line 274
    throw v3

    .line 275
    :cond_f
    return-object p0

    .line 276
    :cond_10
    :goto_9
    const-string p0, "fetchBulkReverseGeocode: reverseBulkGeocode has null or empty address"

    .line 277
    .line 278
    invoke-static {v4, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    :cond_11
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 282
    .line 283
    return-object p0
.end method

.method public final c(Lj8/B;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lj8/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lj8/E;

    .line 7
    .line 8
    iget v1, v0, Lj8/E;->e:I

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
    iput v1, v0, Lj8/E;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj8/E;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lj8/E;-><init>(Lj8/J;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lj8/E;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lj8/E;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    sget-object v4, Lj8/J;->b:Ljava/lang/String;

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p1, v0, Lj8/E;->b:Lj8/B;

    .line 40
    .line 41
    iget-object p0, v0, Lj8/E;->a:Lj8/J;

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    if-eqz p1, :cond_b

    .line 59
    .line 60
    const-string p2, "fetchReverseGeocode: fetching reverse geocode from server"

    .line 61
    .line 62
    invoke-static {v4, p2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance p2, Lj8/u;

    .line 66
    .line 67
    invoke-direct {p2}, Lj8/u;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object p0, v0, Lj8/E;->a:Lj8/J;

    .line 71
    .line 72
    iput-object p1, v0, Lj8/E;->b:Lj8/B;

    .line 73
    .line 74
    iput v3, v0, Lj8/E;->e:I

    .line 75
    .line 76
    new-instance p2, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    iget-wide v2, p1, Lj8/B;->a:D

    .line 82
    .line 83
    invoke-virtual {p2, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v2, ","

    .line 87
    .line 88
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget-wide v2, p1, Lj8/B;->b:D

    .line 92
    .line 93
    invoke-virtual {p2, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 101
    .line 102
    sget-object v2, LXj/b;->b:LXj/b;

    .line 103
    .line 104
    new-instance v3, Lj8/t;

    .line 105
    .line 106
    invoke-direct {v3, p2, v5}, Lj8/t;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v2, v3, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    if-ne p2, v1, :cond_3

    .line 114
    .line 115
    return-object v1

    .line 116
    :cond_3
    :goto_1
    check-cast p2, Lk9/l;

    .line 117
    .line 118
    if-eqz p2, :cond_4

    .line 119
    .line 120
    iget-object v0, p2, Lk9/l;->a:[Lk9/m;

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_4
    move-object v0, v5

    .line 124
    :goto_2
    if-eqz p2, :cond_5

    .line 125
    .line 126
    iget-object v1, p2, Lk9/l;->b:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_5
    move-object v1, v5

    .line 130
    :goto_3
    if-eqz v1, :cond_8

    .line 131
    .line 132
    array-length v1, v1

    .line 133
    if-nez v1, :cond_6

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_6
    if-eqz p2, :cond_7

    .line 137
    .line 138
    iget-object p2, p2, Lk9/l;->b:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_7
    move-object p2, v5

    .line 142
    :goto_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    const-string v2, "fetchReverseGeocode: reverseGeocode errors "

    .line 145
    .line 146
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-static {v4, p2}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    :cond_8
    :goto_5
    if-eqz v0, :cond_a

    .line 160
    .line 161
    array-length p2, v0

    .line 162
    if-nez p2, :cond_9

    .line 163
    .line 164
    goto :goto_6

    .line 165
    :cond_9
    const/4 p2, 0x0

    .line 166
    aget-object p2, v0, p2

    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    invoke-static {p2, p1}, Lj8/J;->a(Lk9/m;Lj8/B;)Lj8/C;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    return-object p0

    .line 176
    :cond_a
    :goto_6
    const-string p0, "fetchReverseGeocode: reverseGeocode has null or empty address"

    .line 177
    .line 178
    invoke-static {v4, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    :cond_b
    return-object v5
.end method

.method public final d(Lj8/B;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lj8/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lj8/F;

    .line 7
    .line 8
    iget v1, v0, Lj8/F;->e:I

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
    iput v1, v0, Lj8/F;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj8/F;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lj8/F;-><init>(Lj8/J;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lj8/F;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lj8/F;->e:I

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    if-eq v1, v3, :cond_2

    .line 36
    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    iget-object p1, v0, Lj8/F;->b:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p2, v0, Lj8/F;->a:Lj8/B;

    .line 42
    .line 43
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    move-object v2, p1

    .line 47
    move-object v1, p2

    .line 48
    goto :goto_3

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p1, v0, Lj8/F;->a:Lj8/B;

    .line 58
    .line 59
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    sget-object p0, Lja/r;->a:Lja/r;

    .line 67
    .line 68
    iput-object p1, v0, Lj8/F;->a:Lj8/B;

    .line 69
    .line 70
    iput v3, v0, Lj8/F;->e:I

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Lja/r;->d(Lgi/c;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-ne p0, p2, :cond_4

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_4
    :goto_1
    check-cast p0, Lj8/B;

    .line 80
    .line 81
    if-eqz p1, :cond_6

    .line 82
    .line 83
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-eqz p0, :cond_6

    .line 88
    .line 89
    invoke-static {p1}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    sget-object v1, Lja/r;->a:Lja/r;

    .line 94
    .line 95
    iput-object p1, v0, Lj8/F;->a:Lj8/B;

    .line 96
    .line 97
    iput-object p0, v0, Lj8/F;->b:Ljava/lang/String;

    .line 98
    .line 99
    iput v2, v0, Lj8/F;->e:I

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    sget-object v2, Lja/r;->c:LO2/e$a;

    .line 109
    .line 110
    const-string v3, ""

    .line 111
    .line 112
    invoke-virtual {v1, v2, v3, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-ne v0, p2, :cond_5

    .line 117
    .line 118
    :goto_2
    return-object p2

    .line 119
    :cond_5
    move-object v2, p0

    .line 120
    move-object v1, p1

    .line 121
    move-object p0, v0

    .line 122
    :goto_3
    move-object v3, p0

    .line 123
    check-cast v3, Ljava/lang/String;

    .line 124
    .line 125
    if-eqz v2, :cond_6

    .line 126
    .line 127
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-lez p0, :cond_6

    .line 132
    .line 133
    new-instance v0, Lj8/C;

    .line 134
    .line 135
    const-string v5, ""

    .line 136
    .line 137
    move-object v4, v3

    .line 138
    invoke-direct/range {v0 .. v5}, Lj8/C;-><init>(Lj8/B;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    return-object v0

    .line 142
    :cond_6
    const/4 p0, 0x0

    .line 143
    return-object p0
.end method

.method public final e(Lj8/B;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lj8/G;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lj8/G;

    .line 7
    .line 8
    iget v1, v0, Lj8/G;->e:I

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
    iput v1, v0, Lj8/G;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj8/G;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lj8/G;-><init>(Lj8/J;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lj8/G;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lj8/G;->e:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lj8/G;->b:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p2, v0, Lj8/G;->a:Lj8/B;

    .line 39
    .line 40
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object v2, p1

    .line 44
    move-object v1, p2

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    if-eqz p1, :cond_4

    .line 58
    .line 59
    invoke-static {p1}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    sget-object v1, Lja/r;->a:Lja/r;

    .line 64
    .line 65
    iput-object p1, v0, Lj8/G;->a:Lj8/B;

    .line 66
    .line 67
    iput-object p0, v0, Lj8/G;->b:Ljava/lang/String;

    .line 68
    .line 69
    iput v2, v0, Lj8/G;->e:I

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    sget-object v2, Lja/r;->i:LO2/e$a;

    .line 79
    .line 80
    const-string v3, ""

    .line 81
    .line 82
    invoke-virtual {v1, v2, v3, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-ne v0, p2, :cond_3

    .line 87
    .line 88
    return-object p2

    .line 89
    :cond_3
    move-object v2, p0

    .line 90
    move-object v1, p1

    .line 91
    move-object p0, v0

    .line 92
    :goto_1
    move-object v3, p0

    .line 93
    check-cast v3, Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v2, :cond_4

    .line 96
    .line 97
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    if-lez p0, :cond_4

    .line 102
    .line 103
    new-instance v0, Lj8/C;

    .line 104
    .line 105
    const-string v5, ""

    .line 106
    .line 107
    move-object v4, v3

    .line 108
    invoke-direct/range {v0 .. v5}, Lj8/C;-><init>(Lj8/B;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    return-object v0

    .line 112
    :cond_4
    const/4 p0, 0x0

    .line 113
    return-object p0
.end method

.method public final g(Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, Lj8/H;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lj8/H;

    .line 7
    .line 8
    iget v1, v0, Lj8/H;->d:I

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
    iput v1, v0, Lj8/H;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj8/H;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lj8/H;-><init>(Lj8/J;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lj8/H;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lj8/H;->d:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p0, v0, Lj8/H;->a:Lj8/J;

    .line 52
    .line 53
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object p1, Lja/r;->a:Lja/r;

    .line 61
    .line 62
    iput-object p0, v0, Lj8/H;->a:Lj8/J;

    .line 63
    .line 64
    iput v4, v0, Lj8/H;->d:I

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Lja/r;->e(Lgi/c;)Ljava/io/Serializable;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v1, :cond_4

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    :goto_1
    check-cast p1, Ljava/util/List;

    .line 74
    .line 75
    new-instance v2, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    const-string v4, "getRecentLocationOptions(): "

    .line 78
    .line 79
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    sget-object v4, Lj8/J;->b:Ljava/lang/String;

    .line 90
    .line 91
    invoke-static {v4, v2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    iput-object v2, v0, Lj8/H;->a:Lj8/J;

    .line 96
    .line 97
    iput v3, v0, Lj8/H;->d:I

    .line 98
    .line 99
    invoke-virtual {p0, p1, v0}, Lj8/J;->b(Ljava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    if-ne p0, v1, :cond_5

    .line 104
    .line 105
    :goto_2
    return-object v1

    .line 106
    :cond_5
    return-object p0
.end method

.method public final h(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lj8/I;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lj8/I;

    .line 7
    .line 8
    iget v1, v0, Lj8/I;->e:I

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
    iput v1, v0, Lj8/I;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lj8/I;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lj8/I;-><init>(Lj8/J;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lj8/I;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lj8/I;->e:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    iget-object p0, v0, Lj8/I;->b:Lj8/B;

    .line 55
    .line 56
    iget-object v2, v0, Lj8/I;->a:Lj8/J;

    .line 57
    .line 58
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    iget-object p0, v0, Lj8/I;->a:Lj8/J;

    .line 63
    .line 64
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput-object p0, v0, Lj8/I;->a:Lj8/J;

    .line 72
    .line 73
    iput v5, v0, Lj8/I;->e:I

    .line 74
    .line 75
    invoke-static {v0}, Lja/r;->a(Lgi/c;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v1, :cond_5

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_5
    :goto_1
    check-cast p1, Lj8/B;

    .line 83
    .line 84
    new-instance v2, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string v5, "getSelectedLocationOption(): "

    .line 87
    .line 88
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    sget-object v5, Lj8/J;->b:Ljava/lang/String;

    .line 99
    .line 100
    invoke-static {v5, v2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iput-object p0, v0, Lj8/I;->a:Lj8/J;

    .line 104
    .line 105
    iput-object p1, v0, Lj8/I;->b:Lj8/B;

    .line 106
    .line 107
    iput v4, v0, Lj8/I;->e:I

    .line 108
    .line 109
    invoke-virtual {p0, p1, v0}, Lj8/J;->c(Lj8/B;Lgi/c;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    if-ne v2, v1, :cond_6

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_6
    move-object v6, v2

    .line 117
    move-object v2, p0

    .line 118
    move-object p0, p1

    .line 119
    move-object p1, v6

    .line 120
    :goto_2
    check-cast p1, Lj8/C;

    .line 121
    .line 122
    if-nez p1, :cond_8

    .line 123
    .line 124
    const/4 p1, 0x0

    .line 125
    iput-object p1, v0, Lj8/I;->a:Lj8/J;

    .line 126
    .line 127
    iput-object p1, v0, Lj8/I;->b:Lj8/B;

    .line 128
    .line 129
    iput v3, v0, Lj8/I;->e:I

    .line 130
    .line 131
    invoke-virtual {v2, p0, v0}, Lj8/J;->e(Lj8/B;Lgi/c;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-ne p0, v1, :cond_7

    .line 136
    .line 137
    :goto_3
    return-object v1

    .line 138
    :cond_7
    return-object p0

    .line 139
    :cond_8
    return-object p1
.end method
