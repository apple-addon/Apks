.class public final LC9/E;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    check-cast v0, Ljava/util/Collection;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setSources(Ljava/util/Set;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    :goto_0
    return-object p1

    .line 19
    :cond_2
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public static final b(Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, LC9/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/l;

    .line 7
    .line 8
    iget v1, v0, LC9/l;->d:I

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
    iput v1, v0, LC9/l;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/l;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/l;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/l;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, LC9/l;->b:Ljava/util/Iterator;

    .line 38
    .line 39
    iget-object v2, v0, LC9/l;->a:Lkotlin/jvm/internal/F;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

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
    invoke-static {p1}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p0, Ljava/lang/Iterable;

    .line 58
    .line 59
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    move-object v2, p1

    .line 64
    :cond_3
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_b

    .line 69
    .line 70
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, LNj/N;

    .line 75
    .line 76
    iput-object v2, v0, LC9/l;->a:Lkotlin/jvm/internal/F;

    .line 77
    .line 78
    iput-object p0, v0, LC9/l;->b:Ljava/util/Iterator;

    .line 79
    .line 80
    iput v4, v0, LC9/l;->d:I

    .line 81
    .line 82
    invoke-interface {p1, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v1, :cond_4

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_4
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 90
    .line 91
    if-eqz p1, :cond_5

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    if-eqz v5, :cond_5

    .line 98
    .line 99
    array-length v5, v5

    .line 100
    new-instance v6, Ljava/lang/Integer;

    .line 101
    .line 102
    invoke-direct {v6, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 103
    .line 104
    .line 105
    :cond_5
    if-eqz p1, :cond_3

    .line 106
    .line 107
    iget-object v5, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 110
    .line 111
    if-eqz v5, :cond_6

    .line 112
    .line 113
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    goto :goto_3

    .line 118
    :cond_6
    move-object v5, v3

    .line 119
    :goto_3
    if-eqz v5, :cond_a

    .line 120
    .line 121
    array-length v5, v5

    .line 122
    if-nez v5, :cond_7

    .line 123
    .line 124
    goto :goto_5

    .line 125
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    if-eqz v5, :cond_3

    .line 130
    .line 131
    array-length v5, v5

    .line 132
    if-nez v5, :cond_8

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_8
    iget-object v5, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 138
    .line 139
    if-eqz v5, :cond_3

    .line 140
    .line 141
    if-eqz v5, :cond_9

    .line 142
    .line 143
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    if-eqz v6, :cond_9

    .line 148
    .line 149
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    invoke-static {v6, p1}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_9
    move-object p1, v3

    .line 164
    :goto_4
    invoke-virtual {v5, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 165
    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_a
    :goto_5
    iput-object p1, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_b
    iget-object p0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 172
    .line 173
    move-object p1, p0

    .line 174
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 175
    .line 176
    if-eqz p1, :cond_c

    .line 177
    .line 178
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {v0, v3}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setIdsToIndex(Ljava/util/Map;)V

    .line 187
    .line 188
    .line 189
    :cond_c
    return-object p0
.end method

.method public static final c(Ljava/util/Set;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x2

    .line 9
    if-lt v1, v2, :cond_0

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    check-cast p0, Ljava/util/Collection;

    .line 14
    .line 15
    invoke-static {v0, p0}, Lbi/v;->X(ILjava/util/Collection;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Number;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-ne v1, v2, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-static {v1, p0}, Lbi/v;->X(ILjava/util/Collection;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/lang/Number;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-ne p0, v1, :cond_0

    .line 39
    .line 40
    return v1

    .line 41
    :cond_0
    return v0
.end method

.method public static final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;
    .locals 41

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    instance-of v5, v4, LC9/m;

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    move-object v5, v4

    .line 16
    check-cast v5, LC9/m;

    .line 17
    .line 18
    iget v6, v5, LC9/m;->k:I

    .line 19
    .line 20
    const/high16 v7, -0x80000000

    .line 21
    .line 22
    and-int v8, v6, v7

    .line 23
    .line 24
    if-eqz v8, :cond_0

    .line 25
    .line 26
    sub-int/2addr v6, v7

    .line 27
    iput v6, v5, LC9/m;->k:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v5, LC9/m;

    .line 31
    .line 32
    invoke-direct {v5, v4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object v4, v5, LC9/m;->j:Ljava/lang/Object;

    .line 36
    .line 37
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 38
    .line 39
    iget v7, v5, LC9/m;->k:I

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v9, 0x1

    .line 43
    const/4 v10, 0x5

    .line 44
    const/4 v11, 0x3

    .line 45
    const/4 v12, 0x4

    .line 46
    const/4 v13, 0x2

    .line 47
    if-eqz v7, :cond_6

    .line 48
    .line 49
    if-eq v7, v9, :cond_5

    .line 50
    .line 51
    if-eq v7, v13, :cond_4

    .line 52
    .line 53
    if-eq v7, v11, :cond_3

    .line 54
    .line 55
    if-eq v7, v12, :cond_2

    .line 56
    .line 57
    if-ne v7, v10, :cond_1

    .line 58
    .line 59
    iget-object v0, v5, LC9/m;->h:Lkotlin/jvm/internal/F;

    .line 60
    .line 61
    iget-object v1, v5, LC9/m;->g:Lkotlin/jvm/internal/F;

    .line 62
    .line 63
    iget-object v2, v5, LC9/m;->f:Lkotlin/jvm/internal/F;

    .line 64
    .line 65
    iget-object v3, v5, LC9/m;->e:Lkotlin/jvm/internal/F;

    .line 66
    .line 67
    iget-object v6, v5, LC9/m;->d:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v6, Lkotlin/jvm/internal/F;

    .line 70
    .line 71
    iget-object v7, v5, LC9/m;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v7, Ljava/util/Map;

    .line 74
    .line 75
    iget-object v9, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 76
    .line 77
    iget-object v5, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_12

    .line 83
    .line 84
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 87
    .line 88
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v0

    .line 92
    :cond_2
    iget-object v0, v5, LC9/m;->h:Lkotlin/jvm/internal/F;

    .line 93
    .line 94
    iget-object v1, v5, LC9/m;->g:Lkotlin/jvm/internal/F;

    .line 95
    .line 96
    iget-object v2, v5, LC9/m;->f:Lkotlin/jvm/internal/F;

    .line 97
    .line 98
    iget-object v3, v5, LC9/m;->e:Lkotlin/jvm/internal/F;

    .line 99
    .line 100
    iget-object v6, v5, LC9/m;->d:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v6, Lkotlin/jvm/internal/F;

    .line 103
    .line 104
    iget-object v7, v5, LC9/m;->c:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v7, Ljava/util/Map;

    .line 107
    .line 108
    iget-object v9, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 109
    .line 110
    iget-object v5, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 111
    .line 112
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_f

    .line 116
    .line 117
    :cond_3
    iget-object v0, v5, LC9/m;->d:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, Ljava/util/Set;

    .line 120
    .line 121
    iget-object v1, v5, LC9/m;->c:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v1, Ljava/util/Set;

    .line 124
    .line 125
    iget-object v2, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 126
    .line 127
    iget-object v3, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 128
    .line 129
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    move-object/from16 v40, v3

    .line 133
    .line 134
    move-object v3, v0

    .line 135
    move-object/from16 v0, v40

    .line 136
    .line 137
    move-object/from16 v40, v2

    .line 138
    .line 139
    move-object v2, v1

    .line 140
    move-object/from16 v1, v40

    .line 141
    .line 142
    goto/16 :goto_4

    .line 143
    .line 144
    :cond_4
    iget-object v0, v5, LC9/m;->d:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v0, Ljava/util/Set;

    .line 147
    .line 148
    iget-object v1, v5, LC9/m;->c:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v1, Ljava/util/Set;

    .line 151
    .line 152
    iget-object v2, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 153
    .line 154
    iget-object v3, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 155
    .line 156
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    move-object/from16 v40, v3

    .line 160
    .line 161
    move-object v3, v0

    .line 162
    move-object/from16 v0, v40

    .line 163
    .line 164
    move-object/from16 v40, v2

    .line 165
    .line 166
    move-object v2, v1

    .line 167
    move-object/from16 v1, v40

    .line 168
    .line 169
    goto/16 :goto_3

    .line 170
    .line 171
    :cond_5
    iget-object v0, v5, LC9/m;->d:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v0, Ljava/util/Set;

    .line 174
    .line 175
    iget-object v1, v5, LC9/m;->c:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v1, Ljava/util/Set;

    .line 178
    .line 179
    iget-object v2, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 180
    .line 181
    iget-object v3, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 182
    .line 183
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    move-object/from16 v40, v3

    .line 187
    .line 188
    move-object v3, v0

    .line 189
    move-object/from16 v0, v40

    .line 190
    .line 191
    move-object/from16 v40, v2

    .line 192
    .line 193
    move-object v2, v1

    .line 194
    move-object/from16 v1, v40

    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_6
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    if-nez v1, :cond_7

    .line 201
    .line 202
    return-object v0

    .line 203
    :cond_7
    if-nez v0, :cond_8

    .line 204
    .line 205
    return-object v1

    .line 206
    :cond_8
    if-eqz v2, :cond_c

    .line 207
    .line 208
    new-instance v4, Ljava/lang/Integer;

    .line 209
    .line 210
    invoke-direct {v4, v13}, Ljava/lang/Integer;-><init>(I)V

    .line 211
    .line 212
    .line 213
    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    if-ne v4, v9, :cond_c

    .line 218
    .line 219
    invoke-static {v3}, LC9/E;->c(Ljava/util/Set;)Z

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    if-eqz v4, :cond_a

    .line 224
    .line 225
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    new-instance v11, LC9/k;

    .line 234
    .line 235
    const/4 v13, 0x0

    .line 236
    invoke-direct {v11, v1, v13}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 237
    .line 238
    .line 239
    iput-object v0, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 240
    .line 241
    iput-object v1, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 242
    .line 243
    iput-object v2, v5, LC9/m;->c:Ljava/lang/Object;

    .line 244
    .line 245
    iput-object v3, v5, LC9/m;->d:Ljava/lang/Object;

    .line 246
    .line 247
    iput v9, v5, LC9/m;->k:I

    .line 248
    .line 249
    invoke-static {v4, v7, v3, v11, v5}, LC9/E;->t(Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;LC9/k;Lgi/c;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    if-ne v4, v6, :cond_9

    .line 254
    .line 255
    goto/16 :goto_11

    .line 256
    .line 257
    :cond_9
    :goto_1
    check-cast v4, Ljava/util/Map;

    .line 258
    .line 259
    :goto_2
    move-object v7, v4

    .line 260
    goto :goto_5

    .line 261
    :cond_a
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    iput-object v0, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 270
    .line 271
    iput-object v1, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 272
    .line 273
    iput-object v2, v5, LC9/m;->c:Ljava/lang/Object;

    .line 274
    .line 275
    iput-object v3, v5, LC9/m;->d:Ljava/lang/Object;

    .line 276
    .line 277
    iput v13, v5, LC9/m;->k:I

    .line 278
    .line 279
    invoke-static {v4, v7, v5}, LC9/E;->q(Ljava/util/Map;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    if-ne v4, v6, :cond_b

    .line 284
    .line 285
    goto/16 :goto_11

    .line 286
    .line 287
    :cond_b
    :goto_3
    check-cast v4, Ljava/util/Map;

    .line 288
    .line 289
    goto :goto_2

    .line 290
    :cond_c
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    iput-object v0, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 299
    .line 300
    iput-object v1, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 301
    .line 302
    iput-object v2, v5, LC9/m;->c:Ljava/lang/Object;

    .line 303
    .line 304
    iput-object v3, v5, LC9/m;->d:Ljava/lang/Object;

    .line 305
    .line 306
    iput v11, v5, LC9/m;->k:I

    .line 307
    .line 308
    sget-object v11, Lbi/z;->a:Lbi/z;

    .line 309
    .line 310
    invoke-static {v4, v7, v11, v8, v5}, LC9/E;->t(Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;LC9/k;Lgi/c;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    if-ne v4, v6, :cond_d

    .line 315
    .line 316
    goto/16 :goto_11

    .line 317
    .line 318
    :cond_d
    :goto_4
    check-cast v4, Ljava/util/Map;

    .line 319
    .line 320
    goto :goto_2

    .line 321
    :goto_5
    new-instance v4, Lkotlin/jvm/internal/F;

    .line 322
    .line 323
    invoke-direct {v4}, Lkotlin/jvm/internal/F;-><init>()V

    .line 324
    .line 325
    .line 326
    if-eqz v2, :cond_e

    .line 327
    .line 328
    new-instance v11, Ljava/lang/Integer;

    .line 329
    .line 330
    invoke-direct {v11, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 331
    .line 332
    .line 333
    invoke-interface {v2, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v11

    .line 337
    if-ne v11, v9, :cond_e

    .line 338
    .line 339
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 340
    .line 341
    .line 342
    move-result-object v11

    .line 343
    iput-object v11, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 344
    .line 345
    :cond_e
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 346
    .line 347
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 348
    .line 349
    .line 350
    if-eqz v2, :cond_15

    .line 351
    .line 352
    new-instance v13, Ljava/lang/Integer;

    .line 353
    .line 354
    invoke-direct {v13, v12}, Ljava/lang/Integer;-><init>(I)V

    .line 355
    .line 356
    .line 357
    invoke-interface {v2, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v13

    .line 361
    if-ne v13, v9, :cond_15

    .line 362
    .line 363
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 364
    .line 365
    .line 366
    move-result-object v13

    .line 367
    if-eqz v13, :cond_f

    .line 368
    .line 369
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 370
    .line 371
    .line 372
    move-result-object v13

    .line 373
    goto :goto_6

    .line 374
    :cond_f
    move-object v13, v8

    .line 375
    :goto_6
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 376
    .line 377
    .line 378
    move-result-object v14

    .line 379
    if-eqz v14, :cond_10

    .line 380
    .line 381
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 382
    .line 383
    .line 384
    move-result-object v14

    .line 385
    goto :goto_7

    .line 386
    :cond_10
    move-object v14, v8

    .line 387
    :goto_7
    if-nez v13, :cond_12

    .line 388
    .line 389
    if-eqz v14, :cond_11

    .line 390
    .line 391
    invoke-interface {v14}, Ljava/util/Map;->size()I

    .line 392
    .line 393
    .line 394
    :cond_11
    move-object v13, v14

    .line 395
    goto :goto_9

    .line 396
    :cond_12
    if-nez v14, :cond_13

    .line 397
    .line 398
    goto :goto_9

    .line 399
    :cond_13
    invoke-static {v13}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 400
    .line 401
    .line 402
    move-result-object v13

    .line 403
    invoke-interface {v14}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 404
    .line 405
    .line 406
    move-result-object v14

    .line 407
    invoke-interface {v14}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 408
    .line 409
    .line 410
    move-result-object v14

    .line 411
    :goto_8
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 412
    .line 413
    .line 414
    move-result v15

    .line 415
    if-eqz v15, :cond_14

    .line 416
    .line 417
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v15

    .line 421
    check-cast v15, Ljava/util/Map$Entry;

    .line 422
    .line 423
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v16

    .line 427
    invoke-static/range {v16 .. v16}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v8

    .line 434
    invoke-interface {v15}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v15

    .line 438
    invoke-interface {v13, v8, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    const/4 v8, 0x0

    .line 442
    goto :goto_8

    .line 443
    :cond_14
    invoke-interface {v13}, Ljava/util/Map;->size()I

    .line 444
    .line 445
    .line 446
    :goto_9
    iput-object v13, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 447
    .line 448
    :cond_15
    new-instance v8, Lkotlin/jvm/internal/F;

    .line 449
    .line 450
    invoke-direct {v8}, Lkotlin/jvm/internal/F;-><init>()V

    .line 451
    .line 452
    .line 453
    if-eqz v2, :cond_1e

    .line 454
    .line 455
    new-instance v13, Ljava/lang/Integer;

    .line 456
    .line 457
    const/16 v14, 0x10

    .line 458
    .line 459
    invoke-direct {v13, v14}, Ljava/lang/Integer;-><init>(I)V

    .line 460
    .line 461
    .line 462
    invoke-interface {v2, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v13

    .line 466
    if-ne v13, v9, :cond_1e

    .line 467
    .line 468
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 469
    .line 470
    .line 471
    move-result-object v13

    .line 472
    if-eqz v13, :cond_16

    .line 473
    .line 474
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 475
    .line 476
    .line 477
    move-result-object v13

    .line 478
    goto :goto_a

    .line 479
    :cond_16
    const/4 v13, 0x0

    .line 480
    :goto_a
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 481
    .line 482
    .line 483
    move-result-object v14

    .line 484
    if-eqz v14, :cond_17

    .line 485
    .line 486
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 487
    .line 488
    .line 489
    move-result-object v14

    .line 490
    goto :goto_b

    .line 491
    :cond_17
    const/4 v14, 0x0

    .line 492
    :goto_b
    if-nez v13, :cond_18

    .line 493
    .line 494
    move-object v13, v14

    .line 495
    goto :goto_e

    .line 496
    :cond_18
    if-nez v14, :cond_19

    .line 497
    .line 498
    goto :goto_e

    .line 499
    :cond_19
    new-instance v15, Ljava/util/LinkedHashSet;

    .line 500
    .line 501
    invoke-direct {v15}, Ljava/util/LinkedHashSet;-><init>()V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v14

    .line 508
    if-eqz v14, :cond_1b

    .line 509
    .line 510
    array-length v12, v14

    .line 511
    const/4 v9, 0x0

    .line 512
    :goto_c
    if-ge v9, v12, :cond_1b

    .line 513
    .line 514
    aget-object v10, v14, v9

    .line 515
    .line 516
    invoke-interface {v15, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    move-result v19

    .line 520
    if-nez v19, :cond_1a

    .line 521
    .line 522
    invoke-interface {v15, v10}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    :cond_1a
    add-int/lit8 v9, v9, 0x1

    .line 526
    .line 527
    goto :goto_c

    .line 528
    :cond_1b
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v9

    .line 532
    if-eqz v9, :cond_1d

    .line 533
    .line 534
    array-length v10, v9

    .line 535
    const/4 v12, 0x0

    .line 536
    :goto_d
    if-ge v12, v10, :cond_1d

    .line 537
    .line 538
    aget-object v13, v9, v12

    .line 539
    .line 540
    invoke-interface {v15, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    move-result v14

    .line 544
    if-nez v14, :cond_1c

    .line 545
    .line 546
    invoke-interface {v15, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 547
    .line 548
    .line 549
    :cond_1c
    add-int/lit8 v12, v12, 0x1

    .line 550
    .line 551
    goto :goto_d

    .line 552
    :cond_1d
    new-instance v13, Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 553
    .line 554
    invoke-direct {v13}, Lcom/apple/android/music/mediaapi/models/internals/Views;-><init>()V

    .line 555
    .line 556
    .line 557
    const/4 v9, 0x0

    .line 558
    new-array v9, v9, [Ljava/lang/String;

    .line 559
    .line 560
    invoke-interface {v15, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v9

    .line 564
    check-cast v9, [Ljava/lang/String;

    .line 565
    .line 566
    invoke-virtual {v13, v9}, Lcom/apple/android/music/mediaapi/models/internals/Views;->setOrder([Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    :goto_e
    iput-object v13, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 570
    .line 571
    :cond_1e
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 572
    .line 573
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 574
    .line 575
    .line 576
    if-eqz v2, :cond_22

    .line 577
    .line 578
    new-instance v10, Ljava/lang/Integer;

    .line 579
    .line 580
    const/16 v12, 0x8

    .line 581
    .line 582
    invoke-direct {v10, v12}, Ljava/lang/Integer;-><init>(I)V

    .line 583
    .line 584
    .line 585
    invoke-interface {v2, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 586
    .line 587
    .line 588
    move-result v2

    .line 589
    const/4 v10, 0x1

    .line 590
    if-ne v2, v10, :cond_22

    .line 591
    .line 592
    invoke-static {v3}, LC9/E;->c(Ljava/util/Set;)Z

    .line 593
    .line 594
    .line 595
    invoke-static {v3}, LC9/E;->c(Ljava/util/Set;)Z

    .line 596
    .line 597
    .line 598
    move-result v2

    .line 599
    if-eqz v2, :cond_20

    .line 600
    .line 601
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 602
    .line 603
    .line 604
    move-result-object v2

    .line 605
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 606
    .line 607
    .line 608
    move-result-object v10

    .line 609
    iput-object v0, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 610
    .line 611
    iput-object v1, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 612
    .line 613
    iput-object v7, v5, LC9/m;->c:Ljava/lang/Object;

    .line 614
    .line 615
    iput-object v4, v5, LC9/m;->d:Ljava/lang/Object;

    .line 616
    .line 617
    iput-object v11, v5, LC9/m;->e:Lkotlin/jvm/internal/F;

    .line 618
    .line 619
    iput-object v8, v5, LC9/m;->f:Lkotlin/jvm/internal/F;

    .line 620
    .line 621
    iput-object v9, v5, LC9/m;->g:Lkotlin/jvm/internal/F;

    .line 622
    .line 623
    iput-object v9, v5, LC9/m;->h:Lkotlin/jvm/internal/F;

    .line 624
    .line 625
    const/4 v12, 0x4

    .line 626
    iput v12, v5, LC9/m;->k:I

    .line 627
    .line 628
    invoke-static {v2, v10, v3, v5}, LC9/E;->u(Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;Lgi/c;)Ljava/lang/Object;

    .line 629
    .line 630
    .line 631
    move-result-object v2

    .line 632
    if-ne v2, v6, :cond_1f

    .line 633
    .line 634
    goto :goto_11

    .line 635
    :cond_1f
    move-object v5, v0

    .line 636
    move-object v6, v4

    .line 637
    move-object v0, v9

    .line 638
    move-object v3, v11

    .line 639
    move-object v9, v1

    .line 640
    move-object v4, v2

    .line 641
    move-object v2, v8

    .line 642
    move-object v1, v0

    .line 643
    :goto_f
    check-cast v4, Ljava/util/Map;

    .line 644
    .line 645
    :goto_10
    move-object v8, v9

    .line 646
    move-object v9, v1

    .line 647
    move-object v1, v8

    .line 648
    move-object v8, v2

    .line 649
    move-object v11, v3

    .line 650
    goto :goto_13

    .line 651
    :cond_20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 652
    .line 653
    .line 654
    move-result-object v2

    .line 655
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 656
    .line 657
    .line 658
    move-result-object v3

    .line 659
    iput-object v0, v5, LC9/m;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 660
    .line 661
    iput-object v1, v5, LC9/m;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 662
    .line 663
    iput-object v7, v5, LC9/m;->c:Ljava/lang/Object;

    .line 664
    .line 665
    iput-object v4, v5, LC9/m;->d:Ljava/lang/Object;

    .line 666
    .line 667
    iput-object v11, v5, LC9/m;->e:Lkotlin/jvm/internal/F;

    .line 668
    .line 669
    iput-object v8, v5, LC9/m;->f:Lkotlin/jvm/internal/F;

    .line 670
    .line 671
    iput-object v9, v5, LC9/m;->g:Lkotlin/jvm/internal/F;

    .line 672
    .line 673
    iput-object v9, v5, LC9/m;->h:Lkotlin/jvm/internal/F;

    .line 674
    .line 675
    const/4 v10, 0x5

    .line 676
    iput v10, v5, LC9/m;->k:I

    .line 677
    .line 678
    invoke-static {v2, v3, v5}, LC9/E;->q(Ljava/util/Map;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 679
    .line 680
    .line 681
    move-result-object v2

    .line 682
    if-ne v2, v6, :cond_21

    .line 683
    .line 684
    :goto_11
    return-object v6

    .line 685
    :cond_21
    move-object v5, v0

    .line 686
    move-object v6, v4

    .line 687
    move-object v0, v9

    .line 688
    move-object v3, v11

    .line 689
    move-object v9, v1

    .line 690
    move-object v4, v2

    .line 691
    move-object v2, v8

    .line 692
    move-object v1, v0

    .line 693
    :goto_12
    check-cast v4, Ljava/util/Map;

    .line 694
    .line 695
    goto :goto_10

    .line 696
    :goto_13
    iput-object v4, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 697
    .line 698
    move-object v0, v5

    .line 699
    move-object v4, v6

    .line 700
    :cond_22
    iget-object v2, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 701
    .line 702
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 703
    .line 704
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 705
    .line 706
    .line 707
    invoke-virtual {v0, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setRelationships(Ljava/util/Map;)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 711
    .line 712
    .line 713
    move-result-object v2

    .line 714
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setAttributes(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V

    .line 715
    .line 716
    .line 717
    iget-object v2, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 718
    .line 719
    check-cast v2, Ljava/util/Map;

    .line 720
    .line 721
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setViews(Ljava/util/Map;)V

    .line 722
    .line 723
    .line 724
    iget-object v2, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 725
    .line 726
    if-eqz v2, :cond_24

    .line 727
    .line 728
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 729
    .line 730
    .line 731
    move-result-object v2

    .line 732
    if-nez v2, :cond_23

    .line 733
    .line 734
    new-instance v12, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 735
    .line 736
    const/16 v36, 0x0

    .line 737
    .line 738
    const/16 v37, 0x0

    .line 739
    .line 740
    const/4 v13, 0x0

    .line 741
    const/4 v14, 0x0

    .line 742
    const/4 v15, 0x0

    .line 743
    const/16 v16, 0x0

    .line 744
    .line 745
    const/16 v17, 0x0

    .line 746
    .line 747
    const/16 v18, 0x0

    .line 748
    .line 749
    const/16 v19, 0x0

    .line 750
    .line 751
    const/16 v20, 0x0

    .line 752
    .line 753
    const/16 v21, 0x0

    .line 754
    .line 755
    const/16 v22, 0x0

    .line 756
    .line 757
    const/16 v23, 0x0

    .line 758
    .line 759
    const/16 v24, 0x0

    .line 760
    .line 761
    const/16 v25, 0x0

    .line 762
    .line 763
    const/16 v26, 0x0

    .line 764
    .line 765
    const/16 v27, 0x0

    .line 766
    .line 767
    const/16 v28, 0x0

    .line 768
    .line 769
    const/16 v29, 0x0

    .line 770
    .line 771
    const/16 v30, 0x0

    .line 772
    .line 773
    const/16 v31, 0x0

    .line 774
    .line 775
    const/16 v32, 0x0

    .line 776
    .line 777
    const/16 v33, 0x0

    .line 778
    .line 779
    const/16 v34, 0x0

    .line 780
    .line 781
    const/16 v35, 0x0

    .line 782
    .line 783
    const v38, 0x1ffffff

    .line 784
    .line 785
    .line 786
    const/16 v39, 0x0

    .line 787
    .line 788
    invoke-direct/range {v12 .. v39}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 789
    .line 790
    .line 791
    invoke-virtual {v0, v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

    .line 792
    .line 793
    .line 794
    :cond_23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 795
    .line 796
    .line 797
    move-result-object v2

    .line 798
    if-eqz v2, :cond_24

    .line 799
    .line 800
    iget-object v3, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 801
    .line 802
    check-cast v3, Ljava/util/Map;

    .line 803
    .line 804
    invoke-virtual {v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->setAssociations(Ljava/util/Map;)V

    .line 805
    .line 806
    .line 807
    :cond_24
    iget-object v2, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 808
    .line 809
    if-eqz v2, :cond_26

    .line 810
    .line 811
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 812
    .line 813
    .line 814
    move-result-object v2

    .line 815
    if-nez v2, :cond_25

    .line 816
    .line 817
    new-instance v9, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 818
    .line 819
    const/16 v33, 0x0

    .line 820
    .line 821
    const/16 v34, 0x0

    .line 822
    .line 823
    const/4 v10, 0x0

    .line 824
    const/4 v11, 0x0

    .line 825
    const/4 v12, 0x0

    .line 826
    const/4 v13, 0x0

    .line 827
    const/4 v14, 0x0

    .line 828
    const/4 v15, 0x0

    .line 829
    const/16 v16, 0x0

    .line 830
    .line 831
    const/16 v17, 0x0

    .line 832
    .line 833
    const/16 v18, 0x0

    .line 834
    .line 835
    const/16 v19, 0x0

    .line 836
    .line 837
    const/16 v20, 0x0

    .line 838
    .line 839
    const/16 v21, 0x0

    .line 840
    .line 841
    const/16 v22, 0x0

    .line 842
    .line 843
    const/16 v23, 0x0

    .line 844
    .line 845
    const/16 v24, 0x0

    .line 846
    .line 847
    const/16 v25, 0x0

    .line 848
    .line 849
    const/16 v26, 0x0

    .line 850
    .line 851
    const/16 v27, 0x0

    .line 852
    .line 853
    const/16 v28, 0x0

    .line 854
    .line 855
    const/16 v29, 0x0

    .line 856
    .line 857
    const/16 v30, 0x0

    .line 858
    .line 859
    const/16 v31, 0x0

    .line 860
    .line 861
    const/16 v32, 0x0

    .line 862
    .line 863
    const v35, 0x1ffffff

    .line 864
    .line 865
    .line 866
    const/16 v36, 0x0

    .line 867
    .line 868
    invoke-direct/range {v9 .. v36}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 869
    .line 870
    .line 871
    invoke-virtual {v0, v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

    .line 872
    .line 873
    .line 874
    :cond_25
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 875
    .line 876
    .line 877
    move-result-object v2

    .line 878
    if-eqz v2, :cond_26

    .line 879
    .line 880
    iget-object v3, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 881
    .line 882
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 883
    .line 884
    invoke-virtual {v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->setViews(Lcom/apple/android/music/mediaapi/models/internals/Views;)V

    .line 885
    .line 886
    .line 887
    :cond_26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 888
    .line 889
    .line 890
    move-result-object v2

    .line 891
    if-eqz v2, :cond_27

    .line 892
    .line 893
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 894
    .line 895
    .line 896
    move-result-object v2

    .line 897
    goto :goto_14

    .line 898
    :cond_27
    const/4 v2, 0x0

    .line 899
    :goto_14
    if-eqz v2, :cond_2a

    .line 900
    .line 901
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 902
    .line 903
    .line 904
    move-result-object v2

    .line 905
    if-nez v2, :cond_28

    .line 906
    .line 907
    new-instance v3, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 908
    .line 909
    const/16 v27, 0x0

    .line 910
    .line 911
    const/16 v28, 0x0

    .line 912
    .line 913
    const/4 v4, 0x0

    .line 914
    const/4 v5, 0x0

    .line 915
    const/4 v6, 0x0

    .line 916
    const/4 v7, 0x0

    .line 917
    const/4 v8, 0x0

    .line 918
    const/4 v9, 0x0

    .line 919
    const/4 v10, 0x0

    .line 920
    const/4 v11, 0x0

    .line 921
    const/4 v12, 0x0

    .line 922
    const/4 v13, 0x0

    .line 923
    const/4 v14, 0x0

    .line 924
    const/4 v15, 0x0

    .line 925
    const/16 v16, 0x0

    .line 926
    .line 927
    const/16 v17, 0x0

    .line 928
    .line 929
    const/16 v18, 0x0

    .line 930
    .line 931
    const/16 v19, 0x0

    .line 932
    .line 933
    const/16 v20, 0x0

    .line 934
    .line 935
    const/16 v21, 0x0

    .line 936
    .line 937
    const/16 v22, 0x0

    .line 938
    .line 939
    const/16 v23, 0x0

    .line 940
    .line 941
    const/16 v24, 0x0

    .line 942
    .line 943
    const/16 v25, 0x0

    .line 944
    .line 945
    const/16 v26, 0x0

    .line 946
    .line 947
    const v29, 0x1ffffff

    .line 948
    .line 949
    .line 950
    const/16 v30, 0x0

    .line 951
    .line 952
    invoke-direct/range {v3 .. v30}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 953
    .line 954
    .line 955
    invoke-virtual {v0, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

    .line 956
    .line 957
    .line 958
    :cond_28
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 959
    .line 960
    .line 961
    move-result-object v2

    .line 962
    if-eqz v2, :cond_2a

    .line 963
    .line 964
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 965
    .line 966
    .line 967
    move-result-object v1

    .line 968
    if-eqz v1, :cond_29

    .line 969
    .line 970
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 971
    .line 972
    .line 973
    move-result-object v8

    .line 974
    goto :goto_15

    .line 975
    :cond_29
    const/4 v8, 0x0

    .line 976
    :goto_15
    invoke-virtual {v2, v8}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->setRole(Ljava/lang/String;)V

    .line 977
    .line 978
    .line 979
    :cond_2a
    return-object v0
.end method

.method public static final e(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LC9/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/n;

    .line 7
    .line 8
    iget v1, v0, LC9/n;->c:I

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
    iput v1, v0, LC9/n;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/n;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/n;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/n;->c:I

    .line 30
    .line 31
    packed-switch v2, :pswitch_data_0

    .line 32
    .line 33
    .line 34
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :pswitch_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_9

    .line 46
    .line 47
    :pswitch_1
    iget-object p0, v0, LC9/n;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_8

    .line 53
    .line 54
    :pswitch_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_6

    .line 58
    .line 59
    :pswitch_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_c

    .line 63
    .line 64
    :pswitch_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :pswitch_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_4

    .line 73
    :pswitch_6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :pswitch_7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :pswitch_8
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :pswitch_9
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    if-eqz p0, :cond_15

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_15

    .line 95
    .line 96
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 101
    .line 102
    if-nez p1, :cond_1

    .line 103
    .line 104
    goto/16 :goto_d

    .line 105
    .line 106
    :cond_1
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/Room;

    .line 107
    .line 108
    if-eqz v2, :cond_3

    .line 109
    .line 110
    const/4 p0, 0x1

    .line 111
    iput p0, v0, LC9/n;->c:I

    .line 112
    .line 113
    invoke-static {p1, v0}, LC9/E;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-ne p0, v1, :cond_2

    .line 118
    .line 119
    goto/16 :goto_b

    .line 120
    .line 121
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0

    .line 124
    :cond_3
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/Grouping;

    .line 125
    .line 126
    if-eqz v2, :cond_5

    .line 127
    .line 128
    const/4 p0, 0x2

    .line 129
    iput p0, v0, LC9/n;->c:I

    .line 130
    .line 131
    invoke-static {p1, v0}, LC9/E;->h(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-ne p0, v1, :cond_4

    .line 136
    .line 137
    goto/16 :goto_b

    .line 138
    .line 139
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0

    .line 142
    :cond_5
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/AppleCurator;

    .line 143
    .line 144
    if-eqz v2, :cond_7

    .line 145
    .line 146
    const/4 p0, 0x3

    .line 147
    iput p0, v0, LC9/n;->c:I

    .line 148
    .line 149
    invoke-static {p1, v0}, LC9/E;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    if-ne p0, v1, :cond_6

    .line 154
    .line 155
    goto/16 :goto_b

    .line 156
    .line 157
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0

    .line 160
    :cond_7
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/Curator;

    .line 161
    .line 162
    if-eqz v2, :cond_9

    .line 163
    .line 164
    const/4 p0, 0x4

    .line 165
    iput p0, v0, LC9/n;->c:I

    .line 166
    .line 167
    invoke-static {p1, v0}, LC9/E;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    if-ne p0, v1, :cond_8

    .line 172
    .line 173
    goto/16 :goto_b

    .line 174
    .line 175
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_9
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 179
    .line 180
    if-eqz v2, :cond_b

    .line 181
    .line 182
    const/4 p1, 0x5

    .line 183
    iput p1, v0, LC9/n;->c:I

    .line 184
    .line 185
    invoke-static {p0, v0}, LC9/E;->j(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lgi/c;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    if-ne p0, v1, :cond_a

    .line 190
    .line 191
    goto/16 :goto_b

    .line 192
    .line 193
    :cond_a
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0

    .line 196
    :cond_b
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 197
    .line 198
    if-nez v2, :cond_13

    .line 199
    .line 200
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 201
    .line 202
    if-eqz v2, :cond_c

    .line 203
    .line 204
    goto :goto_a

    .line 205
    :cond_c
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 206
    .line 207
    if-eqz v2, :cond_10

    .line 208
    .line 209
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    if-eqz v2, :cond_f

    .line 214
    .line 215
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    if-eqz v2, :cond_d

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_d
    const/16 p0, 0x8

    .line 223
    .line 224
    iput p0, v0, LC9/n;->c:I

    .line 225
    .line 226
    invoke-static {p1, v0}, LC9/E;->m(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    if-ne p0, v1, :cond_e

    .line 231
    .line 232
    goto :goto_b

    .line 233
    :cond_e
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 234
    .line 235
    return-object p0

    .line 236
    :cond_f
    :goto_7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    if-eqz p0, :cond_14

    .line 241
    .line 242
    const/4 p1, 0x7

    .line 243
    iput p1, v0, LC9/n;->c:I

    .line 244
    .line 245
    invoke-static {p0, v0}, LC9/E;->l([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    if-ne p0, v1, :cond_14

    .line 250
    .line 251
    goto :goto_b

    .line 252
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    iput-object p1, v0, LC9/n;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 257
    .line 258
    const/16 v2, 0x9

    .line 259
    .line 260
    iput v2, v0, LC9/n;->c:I

    .line 261
    .line 262
    invoke-static {p0, v0}, LC9/E;->n(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    if-ne p0, v1, :cond_11

    .line 267
    .line 268
    goto :goto_b

    .line 269
    :cond_11
    move-object p0, p1

    .line 270
    :goto_8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 271
    .line 272
    .line 273
    move-result-object p0

    .line 274
    const/4 p1, 0x0

    .line 275
    iput-object p1, v0, LC9/n;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 276
    .line 277
    const/16 p1, 0xa

    .line 278
    .line 279
    iput p1, v0, LC9/n;->c:I

    .line 280
    .line 281
    invoke-static {p0, v0}, LC9/E;->n(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    if-ne p0, v1, :cond_12

    .line 286
    .line 287
    goto :goto_b

    .line 288
    :cond_12
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 289
    .line 290
    return-object p0

    .line 291
    :cond_13
    :goto_a
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    if-eqz p0, :cond_14

    .line 296
    .line 297
    const/4 p1, 0x6

    .line 298
    iput p1, v0, LC9/n;->c:I

    .line 299
    .line 300
    invoke-static {p0, v0}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    if-ne p0, v1, :cond_14

    .line 305
    .line 306
    :goto_b
    return-object v1

    .line 307
    :cond_14
    :goto_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 308
    .line 309
    return-object p0

    .line 310
    :cond_15
    :goto_d
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 311
    .line 312
    return-object p0

    .line 313
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LC9/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/o;

    .line 7
    .line 8
    iget v1, v0, LC9/o;->b:I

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
    iput v1, v0, LC9/o;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/o;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/o;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/o;->b:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    const-string p1, "grouping"

    .line 61
    .line 62
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 67
    .line 68
    if-eqz p0, :cond_3

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_3

    .line 75
    .line 76
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    const/4 p0, 0x0

    .line 84
    :goto_1
    if-eqz p0, :cond_4

    .line 85
    .line 86
    iput v3, v0, LC9/o;->b:I

    .line 87
    .line 88
    invoke-static {p0, v0}, LC9/E;->h(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    if-ne p0, v1, :cond_4

    .line 93
    .line 94
    return-object v1

    .line 95
    :cond_4
    :goto_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 96
    .line 97
    .line 98
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object p0
.end method

.method public static final g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LC9/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/p;

    .line 7
    .line 8
    iget v1, v0, LC9/p;->b:I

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
    iput v1, v0, LC9/p;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/p;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/p;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/p;->b:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    const-string p1, "playlists"

    .line 61
    .line 62
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const/4 p0, 0x0

    .line 70
    :goto_1
    if-eqz p0, :cond_4

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_4

    .line 77
    .line 78
    iput v3, v0, LC9/p;->b:I

    .line 79
    .line 80
    invoke-static {p0, v0}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-ne p0, v1, :cond_4

    .line 85
    .line 86
    return-object v1

    .line 87
    :cond_4
    :goto_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0
.end method

.method public static final h(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p1, LC9/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/q;

    .line 7
    .line 8
    iget v1, v0, LC9/q;->g:I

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
    iput v1, v0, LC9/q;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/q;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/q;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/q;->g:I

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
    iget p0, v0, LC9/q;->e:I

    .line 37
    .line 38
    iget v2, v0, LC9/q;->d:I

    .line 39
    .line 40
    iget v4, v0, LC9/q;->c:I

    .line 41
    .line 42
    iget-wide v5, v0, LC9/q;->a:J

    .line 43
    .line 44
    iget-object v7, v0, LC9/q;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_2

    .line 50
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-eqz p0, :cond_5

    .line 71
    .line 72
    const-string p1, "tabs"

    .line 73
    .line 74
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 79
    .line 80
    if-eqz p0, :cond_5

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_5

    .line 87
    .line 88
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 93
    .line 94
    if-eqz p0, :cond_5

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-eqz p0, :cond_5

    .line 101
    .line 102
    const-string p1, "children"

    .line 103
    .line 104
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 109
    .line 110
    if-eqz p0, :cond_5

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    if-eqz p0, :cond_5

    .line 117
    .line 118
    array-length p1, p0

    .line 119
    const/4 v2, 0x0

    .line 120
    move-object v7, p0

    .line 121
    move p0, p1

    .line 122
    move p1, v2

    .line 123
    move-wide v5, v4

    .line 124
    :goto_1
    if-ge v2, p0, :cond_5

    .line 125
    .line 126
    aget-object v4, v7, v2

    .line 127
    .line 128
    add-int/2addr p1, v3

    .line 129
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    if-eqz v4, :cond_4

    .line 134
    .line 135
    const-string v8, "contents"

    .line 136
    .line 137
    invoke-interface {v4, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 142
    .line 143
    if-eqz v4, :cond_4

    .line 144
    .line 145
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    if-eqz v4, :cond_4

    .line 150
    .line 151
    iput-object v7, v0, LC9/q;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 152
    .line 153
    iput-wide v5, v0, LC9/q;->a:J

    .line 154
    .line 155
    iput p1, v0, LC9/q;->c:I

    .line 156
    .line 157
    iput v2, v0, LC9/q;->d:I

    .line 158
    .line 159
    iput p0, v0, LC9/q;->e:I

    .line 160
    .line 161
    iput v3, v0, LC9/q;->g:I

    .line 162
    .line 163
    invoke-static {v4, v0}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    if-ne v4, v1, :cond_3

    .line 168
    .line 169
    return-object v1

    .line 170
    :cond_3
    move v4, p1

    .line 171
    :goto_2
    move p1, v4

    .line 172
    :cond_4
    add-int/2addr v2, v3

    .line 173
    goto :goto_1

    .line 174
    :cond_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 175
    .line 176
    .line 177
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0
.end method

.method public static final i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, LC9/r;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LC9/r;

    .line 11
    .line 12
    iget v3, v2, LC9/r;->g:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LC9/r;->g:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LC9/r;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, LC9/r;->f:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, LC9/r;->g:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x3

    .line 39
    const/4 v9, 0x2

    .line 40
    if-eqz v4, :cond_4

    .line 41
    .line 42
    if-eq v4, v5, :cond_3

    .line 43
    .line 44
    if-eq v4, v9, :cond_2

    .line 45
    .line 46
    if-ne v4, v8, :cond_1

    .line 47
    .line 48
    iget-wide v10, v2, LC9/r;->e:J

    .line 49
    .line 50
    iget-object v0, v2, LC9/r;->d:Ljava/util/List;

    .line 51
    .line 52
    check-cast v0, Ljava/util/List;

    .line 53
    .line 54
    iget-object v4, v2, LC9/r;->c:Ljava/util/Iterator;

    .line 55
    .line 56
    iget-object v12, v2, LC9/r;->b:Ljava/util/Map;

    .line 57
    .line 58
    check-cast v12, Ljava/util/Map;

    .line 59
    .line 60
    iget-object v13, v2, LC9/r;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 61
    .line 62
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_8

    .line 66
    .line 67
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 70
    .line 71
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v0

    .line 75
    :cond_2
    iget-wide v10, v2, LC9/r;->e:J

    .line 76
    .line 77
    iget-object v0, v2, LC9/r;->d:Ljava/util/List;

    .line 78
    .line 79
    check-cast v0, Ljava/util/List;

    .line 80
    .line 81
    iget-object v4, v2, LC9/r;->c:Ljava/util/Iterator;

    .line 82
    .line 83
    iget-object v12, v2, LC9/r;->b:Ljava/util/Map;

    .line 84
    .line 85
    check-cast v12, Ljava/util/Map;

    .line 86
    .line 87
    iget-object v13, v2, LC9/r;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 88
    .line 89
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_6

    .line 93
    .line 94
    :cond_3
    iget-object v0, v2, LC9/r;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 95
    .line 96
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_4
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    array-length v1, v0

    .line 104
    if-nez v1, :cond_5

    .line 105
    .line 106
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_5
    iput-object v0, v2, LC9/r;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 110
    .line 111
    iput v5, v2, LC9/r;->g:I

    .line 112
    .line 113
    invoke-static {v0, v2}, LC9/E;->o([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    if-ne v1, v3, :cond_6

    .line 118
    .line 119
    goto/16 :goto_7

    .line 120
    .line 121
    :cond_6
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 122
    .line 123
    .line 124
    move-result-wide v10

    .line 125
    new-instance v1, Ljava/util/ArrayList;

    .line 126
    .line 127
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 128
    .line 129
    .line 130
    array-length v4, v0

    .line 131
    move v12, v7

    .line 132
    :goto_2
    if-ge v12, v4, :cond_8

    .line 133
    .line 134
    aget-object v13, v0, v12

    .line 135
    .line 136
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 137
    .line 138
    .line 139
    move-result-object v14

    .line 140
    if-eqz v14, :cond_7

    .line 141
    .line 142
    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    :cond_7
    add-int/lit8 v12, v12, 0x1

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_8
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 149
    .line 150
    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result v12

    .line 161
    if-eqz v12, :cond_a

    .line 162
    .line 163
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v12

    .line 167
    move-object v13, v12

    .line 168
    check-cast v13, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 169
    .line 170
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 171
    .line 172
    .line 173
    move-result v13

    .line 174
    new-instance v14, Ljava/lang/Integer;

    .line 175
    .line 176
    invoke-direct {v14, v13}, Ljava/lang/Integer;-><init>(I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v13

    .line 183
    if-nez v13, :cond_9

    .line 184
    .line 185
    new-instance v13, Ljava/util/ArrayList;

    .line 186
    .line 187
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 188
    .line 189
    .line 190
    invoke-interface {v4, v14, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    :cond_9
    check-cast v13, Ljava/util/List;

    .line 194
    .line 195
    invoke-interface {v13, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_a
    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    check-cast v1, Ljava/lang/Iterable;

    .line 204
    .line 205
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    move-object v13, v0

    .line 210
    :cond_b
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_13

    .line 215
    .line 216
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    check-cast v0, Ljava/lang/Number;

    .line 221
    .line 222
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    new-instance v12, Ljava/lang/Integer;

    .line 227
    .line 228
    invoke-direct {v12, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 232
    .line 233
    .line 234
    move-result v14

    .line 235
    const/4 v15, 0x4

    .line 236
    if-eq v14, v15, :cond_c

    .line 237
    .line 238
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 239
    .line 240
    .line 241
    move-result v14

    .line 242
    const/4 v15, 0x6

    .line 243
    if-eq v14, v15, :cond_c

    .line 244
    .line 245
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 246
    .line 247
    .line 248
    move-result v14

    .line 249
    if-eq v14, v8, :cond_c

    .line 250
    .line 251
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 252
    .line 253
    .line 254
    move-result v14

    .line 255
    if-eq v14, v5, :cond_c

    .line 256
    .line 257
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 258
    .line 259
    .line 260
    move-result v14

    .line 261
    const/16 v15, 0x24

    .line 262
    .line 263
    if-eq v14, v15, :cond_c

    .line 264
    .line 265
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 266
    .line 267
    .line 268
    move-result v14

    .line 269
    if-eq v14, v9, :cond_c

    .line 270
    .line 271
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 272
    .line 273
    .line 274
    move-result v14

    .line 275
    const/16 v15, 0x1e

    .line 276
    .line 277
    if-eq v14, v15, :cond_c

    .line 278
    .line 279
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 280
    .line 281
    .line 282
    move-result v12

    .line 283
    const/4 v14, 0x5

    .line 284
    if-ne v12, v14, :cond_b

    .line 285
    .line 286
    :cond_c
    new-instance v12, Ljava/lang/Integer;

    .line 287
    .line 288
    invoke-direct {v12, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 289
    .line 290
    .line 291
    invoke-interface {v4, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    check-cast v0, Ljava/util/List;

    .line 296
    .line 297
    if-eqz v0, :cond_d

    .line 298
    .line 299
    check-cast v0, Ljava/util/Collection;

    .line 300
    .line 301
    new-array v12, v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 302
    .line 303
    invoke-interface {v0, v12}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 308
    .line 309
    goto :goto_5

    .line 310
    :cond_d
    move-object v0, v6

    .line 311
    :goto_5
    invoke-static {v0}, LC9/G;->v([Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 316
    .line 317
    .line 318
    move-result v12

    .line 319
    if-nez v12, :cond_12

    .line 320
    .line 321
    iput-object v13, v2, LC9/r;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 322
    .line 323
    move-object v12, v4

    .line 324
    check-cast v12, Ljava/util/Map;

    .line 325
    .line 326
    iput-object v12, v2, LC9/r;->b:Ljava/util/Map;

    .line 327
    .line 328
    iput-object v1, v2, LC9/r;->c:Ljava/util/Iterator;

    .line 329
    .line 330
    iput-object v0, v2, LC9/r;->d:Ljava/util/List;

    .line 331
    .line 332
    iput-wide v10, v2, LC9/r;->e:J

    .line 333
    .line 334
    iput v9, v2, LC9/r;->g:I

    .line 335
    .line 336
    invoke-static {v0, v2}, LC9/e;->h(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v12

    .line 340
    if-ne v12, v3, :cond_e

    .line 341
    .line 342
    goto/16 :goto_7

    .line 343
    .line 344
    :cond_e
    move-object/from16 v34, v4

    .line 345
    .line 346
    move-object v4, v1

    .line 347
    move-object v1, v12

    .line 348
    move-object/from16 v12, v34

    .line 349
    .line 350
    :goto_6
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 351
    .line 352
    if-eqz v1, :cond_f

    .line 353
    .line 354
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 355
    .line 356
    .line 357
    move-result-object v14

    .line 358
    invoke-static {v14, v6}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 359
    .line 360
    .line 361
    move-result-object v14

    .line 362
    invoke-virtual {v1, v14}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setIdsToIndex(Ljava/util/Map;)V

    .line 363
    .line 364
    .line 365
    :cond_f
    if-eqz v1, :cond_10

    .line 366
    .line 367
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 368
    .line 369
    .line 370
    move-result-object v14

    .line 371
    if-eqz v14, :cond_10

    .line 372
    .line 373
    array-length v14, v14

    .line 374
    if-lez v14, :cond_10

    .line 375
    .line 376
    invoke-static {v13, v6}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 377
    .line 378
    .line 379
    move-result-object v20

    .line 380
    new-instance v21, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 381
    .line 382
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 383
    .line 384
    .line 385
    move-result-object v27

    .line 386
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 387
    .line 388
    .line 389
    move-result-object v28

    .line 390
    const/16 v30, 0x0

    .line 391
    .line 392
    const/16 v31, 0x0

    .line 393
    .line 394
    const/16 v22, 0x0

    .line 395
    .line 396
    const/16 v23, 0x0

    .line 397
    .line 398
    const/16 v24, 0x0

    .line 399
    .line 400
    const/16 v25, 0x0

    .line 401
    .line 402
    const/16 v26, 0x0

    .line 403
    .line 404
    const/16 v29, 0x0

    .line 405
    .line 406
    const/16 v32, 0x39f

    .line 407
    .line 408
    const/16 v33, 0x0

    .line 409
    .line 410
    invoke-direct/range {v21 .. v33}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 411
    .line 412
    .line 413
    move-object/from16 v19, v13

    .line 414
    .line 415
    move-object/from16 v1, v21

    .line 416
    .line 417
    new-instance v13, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 418
    .line 419
    const/4 v14, 0x0

    .line 420
    const/4 v15, 0x0

    .line 421
    const/16 v16, 0x0

    .line 422
    .line 423
    const/16 v17, 0x0

    .line 424
    .line 425
    const/16 v18, 0x0

    .line 426
    .line 427
    const/16 v21, 0x0

    .line 428
    .line 429
    const/16 v24, 0x39f

    .line 430
    .line 431
    invoke-direct/range {v13 .. v25}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 432
    .line 433
    .line 434
    move-object v14, v13

    .line 435
    move-object/from16 v13, v19

    .line 436
    .line 437
    iput-object v13, v2, LC9/r;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 438
    .line 439
    move-object v15, v12

    .line 440
    check-cast v15, Ljava/util/Map;

    .line 441
    .line 442
    iput-object v15, v2, LC9/r;->b:Ljava/util/Map;

    .line 443
    .line 444
    iput-object v4, v2, LC9/r;->c:Ljava/util/Iterator;

    .line 445
    .line 446
    move-object v15, v0

    .line 447
    check-cast v15, Ljava/util/List;

    .line 448
    .line 449
    iput-object v15, v2, LC9/r;->d:Ljava/util/List;

    .line 450
    .line 451
    iput-wide v10, v2, LC9/r;->e:J

    .line 452
    .line 453
    iput v8, v2, LC9/r;->g:I

    .line 454
    .line 455
    invoke-static {v14, v1, v2}, LC9/E;->p(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lgi/c;)Ljava/io/Serializable;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    if-ne v1, v3, :cond_10

    .line 460
    .line 461
    :goto_7
    return-object v3

    .line 462
    :cond_10
    :goto_8
    move-object v1, v4

    .line 463
    move-object v4, v12

    .line 464
    check-cast v0, Ljava/lang/Iterable;

    .line 465
    .line 466
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    :cond_11
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 471
    .line 472
    .line 473
    move-result v12

    .line 474
    if-eqz v12, :cond_12

    .line 475
    .line 476
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v12

    .line 480
    check-cast v12, LM6/d;

    .line 481
    .line 482
    if-eqz v12, :cond_11

    .line 483
    .line 484
    invoke-virtual {v12}, LM6/d;->d()V

    .line 485
    .line 486
    .line 487
    goto :goto_9

    .line 488
    :cond_12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 489
    .line 490
    .line 491
    goto/16 :goto_4

    .line 492
    .line 493
    :cond_13
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 494
    .line 495
    return-object v0
.end method

.method public static final j(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lgi/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    instance-of v1, v0, LC9/s;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, LC9/s;

    .line 9
    .line 10
    iget v2, v1, LC9/s;->j:I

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
    iput v2, v1, LC9/s;->j:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, LC9/s;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, v1, LC9/s;->h:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, LC9/s;->j:I

    .line 32
    .line 33
    const-string v5, "contents"

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v7, 0x2

    .line 37
    const/4 v8, 0x1

    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    if-eq v3, v8, :cond_2

    .line 41
    .line 42
    if-ne v3, v7, :cond_1

    .line 43
    .line 44
    iget v3, v1, LC9/s;->g:I

    .line 45
    .line 46
    iget v9, v1, LC9/s;->f:I

    .line 47
    .line 48
    iget v10, v1, LC9/s;->e:I

    .line 49
    .line 50
    iget v11, v1, LC9/s;->d:I

    .line 51
    .line 52
    iget-wide v12, v1, LC9/s;->a:J

    .line 53
    .line 54
    iget-object v14, v1, LC9/s;->c:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    iget-object v15, v1, LC9/s;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_7

    .line 62
    .line 63
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v0

    .line 71
    :cond_2
    iget v3, v1, LC9/s;->e:I

    .line 72
    .line 73
    iget v9, v1, LC9/s;->d:I

    .line 74
    .line 75
    iget-wide v10, v1, LC9/s;->a:J

    .line 76
    .line 77
    iget-object v12, v1, LC9/s;->c:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    iget-object v13, v1, LC9/s;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 89
    .line 90
    .line 91
    move-result-wide v9

    .line 92
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-eqz v0, :cond_a

    .line 97
    .line 98
    array-length v3, v0

    .line 99
    move-object v13, v0

    .line 100
    move-wide v10, v9

    .line 101
    move v9, v6

    .line 102
    :goto_1
    if-ge v9, v3, :cond_a

    .line 103
    .line 104
    aget-object v0, v13, v9

    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_4

    .line 111
    .line 112
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_4
    const/4 v0, 0x0

    .line 120
    :goto_2
    if-eqz v0, :cond_9

    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 123
    .line 124
    .line 125
    move-result-object v12

    .line 126
    if-eqz v12, :cond_9

    .line 127
    .line 128
    iput-object v13, v1, LC9/s;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 129
    .line 130
    iput-object v12, v1, LC9/s;->c:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 131
    .line 132
    iput-wide v10, v1, LC9/s;->a:J

    .line 133
    .line 134
    iput v9, v1, LC9/s;->d:I

    .line 135
    .line 136
    iput v3, v1, LC9/s;->e:I

    .line 137
    .line 138
    iput v8, v1, LC9/s;->j:I

    .line 139
    .line 140
    invoke-static {v12, v1}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-ne v0, v2, :cond_5

    .line 145
    .line 146
    goto :goto_6

    .line 147
    :cond_5
    :goto_3
    array-length v0, v12

    .line 148
    move-object v14, v12

    .line 149
    move-object v15, v13

    .line 150
    move-wide v12, v10

    .line 151
    move v10, v3

    .line 152
    move v11, v9

    .line 153
    move v3, v0

    .line 154
    move v9, v6

    .line 155
    :goto_4
    if-ge v9, v3, :cond_8

    .line 156
    .line 157
    aget-object v0, v14, v9

    .line 158
    .line 159
    instance-of v4, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 160
    .line 161
    if-eqz v4, :cond_7

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    if-eqz v0, :cond_6

    .line 168
    .line 169
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 174
    .line 175
    goto :goto_5

    .line 176
    :cond_6
    const/4 v0, 0x0

    .line 177
    :goto_5
    if-eqz v0, :cond_7

    .line 178
    .line 179
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    if-eqz v0, :cond_7

    .line 184
    .line 185
    iput-object v15, v1, LC9/s;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 186
    .line 187
    iput-object v14, v1, LC9/s;->c:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 188
    .line 189
    iput-wide v12, v1, LC9/s;->a:J

    .line 190
    .line 191
    iput v11, v1, LC9/s;->d:I

    .line 192
    .line 193
    iput v10, v1, LC9/s;->e:I

    .line 194
    .line 195
    iput v9, v1, LC9/s;->f:I

    .line 196
    .line 197
    iput v3, v1, LC9/s;->g:I

    .line 198
    .line 199
    iput v7, v1, LC9/s;->j:I

    .line 200
    .line 201
    invoke-static {v0, v1}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    if-ne v0, v2, :cond_7

    .line 206
    .line 207
    :goto_6
    return-object v2

    .line 208
    :cond_7
    :goto_7
    add-int/2addr v9, v8

    .line 209
    goto :goto_4

    .line 210
    :cond_8
    move v3, v10

    .line 211
    move v9, v11

    .line 212
    move-wide v10, v12

    .line 213
    move-object v13, v15

    .line 214
    :cond_9
    add-int/2addr v9, v8

    .line 215
    goto :goto_1

    .line 216
    :cond_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 217
    .line 218
    .line 219
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    .line 221
    return-object v0
.end method

.method public static final k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LC9/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/t;

    .line 7
    .line 8
    iget v1, v0, LC9/t;->b:I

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
    iput v1, v0, LC9/t;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/t;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/t;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/t;->b:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    const-string p1, "contents"

    .line 61
    .line 62
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 67
    .line 68
    if-eqz p0, :cond_3

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_3

    .line 75
    .line 76
    iput v3, v0, LC9/t;->b:I

    .line 77
    .line 78
    invoke-static {p0, v0}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-ne p0, v1, :cond_3

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_3
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 86
    .line 87
    .line 88
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0
.end method

.method public static final l([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p1, LC9/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/u;

    .line 7
    .line 8
    iget v1, v0, LC9/u;->b:I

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
    iput v1, v0, LC9/u;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/u;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/u;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/u;->b:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_4

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    array-length p1, p0

    .line 52
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 53
    .line 54
    .line 55
    new-instance p1, Ljava/util/ArrayList;

    .line 56
    .line 57
    array-length v2, p0

    .line 58
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 59
    .line 60
    .line 61
    array-length v2, p0

    .line 62
    const/4 v4, 0x0

    .line 63
    move v5, v4

    .line 64
    :goto_1
    if-ge v5, v2, :cond_6

    .line 65
    .line 66
    aget-object v6, p0, v5

    .line 67
    .line 68
    instance-of v7, v6, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 69
    .line 70
    if-eqz v7, :cond_3

    .line 71
    .line 72
    move-object v7, v6

    .line 73
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    const/4 v7, 0x0

    .line 77
    :goto_2
    if-eqz v7, :cond_5

    .line 78
    .line 79
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    if-nez v7, :cond_4

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_4
    move-object v6, v7

    .line 87
    :cond_5
    :goto_3
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    add-int/lit8 v5, v5, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    new-array p0, v4, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 100
    .line 101
    iput v3, v0, LC9/u;->b:I

    .line 102
    .line 103
    invoke-static {p0, v0}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-ne p0, v1, :cond_7

    .line 108
    .line 109
    return-object v1

    .line 110
    :cond_7
    :goto_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0
.end method

.method public static final m(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p1, LC9/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/v;

    .line 7
    .line 8
    iget v1, v0, LC9/v;->g:I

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
    iput v1, v0, LC9/v;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/v;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/v;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/v;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget p0, v0, LC9/v;->e:I

    .line 38
    .line 39
    iget v2, v0, LC9/v;->d:I

    .line 40
    .line 41
    iget-wide v5, v0, LC9/v;->c:J

    .line 42
    .line 43
    iget-object v7, v0, LC9/v;->b:[Ljava/lang/String;

    .line 44
    .line 45
    iget-object v8, v0, LC9/v;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-eqz p1, :cond_3

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_3

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    move-object p1, v3

    .line 81
    :goto_1
    if-eqz p1, :cond_4

    .line 82
    .line 83
    array-length v2, p1

    .line 84
    new-instance v5, Ljava/lang/Integer;

    .line 85
    .line 86
    invoke-direct {v5, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 87
    .line 88
    .line 89
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 90
    .line 91
    .line 92
    move-result-wide v5

    .line 93
    if-eqz p1, :cond_a

    .line 94
    .line 95
    array-length v2, p1

    .line 96
    const/4 v7, 0x0

    .line 97
    move-object v11, p1

    .line 98
    move-object p1, p0

    .line 99
    move p0, v2

    .line 100
    move v2, v7

    .line 101
    move-object v7, v11

    .line 102
    :goto_2
    if-ge v2, p0, :cond_a

    .line 103
    .line 104
    aget-object v8, v7, v2

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    if-eqz v9, :cond_5

    .line 111
    .line 112
    invoke-interface {v9, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_5
    move-object v8, v3

    .line 120
    :goto_3
    if-eqz v8, :cond_6

    .line 121
    .line 122
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    :cond_6
    if-eqz v8, :cond_7

    .line 126
    .line 127
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    if-eqz v9, :cond_7

    .line 132
    .line 133
    array-length v9, v9

    .line 134
    new-instance v10, Ljava/lang/Integer;

    .line 135
    .line 136
    invoke-direct {v10, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 137
    .line 138
    .line 139
    :cond_7
    if-eqz v8, :cond_9

    .line 140
    .line 141
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 142
    .line 143
    .line 144
    move-result-object v8

    .line 145
    if-eqz v8, :cond_9

    .line 146
    .line 147
    iput-object p1, v0, LC9/v;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 148
    .line 149
    iput-object v7, v0, LC9/v;->b:[Ljava/lang/String;

    .line 150
    .line 151
    iput-wide v5, v0, LC9/v;->c:J

    .line 152
    .line 153
    iput v2, v0, LC9/v;->d:I

    .line 154
    .line 155
    iput p0, v0, LC9/v;->e:I

    .line 156
    .line 157
    iput v4, v0, LC9/v;->g:I

    .line 158
    .line 159
    invoke-static {v8, v0}, LC9/E;->l([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    if-ne v8, v1, :cond_8

    .line 164
    .line 165
    return-object v1

    .line 166
    :cond_8
    move-object v8, p1

    .line 167
    :goto_4
    move-object p1, v8

    .line 168
    :cond_9
    add-int/2addr v2, v4

    .line 169
    goto :goto_2

    .line 170
    :cond_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 171
    .line 172
    .line 173
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 174
    .line 175
    return-object p0
.end method

.method public static final n(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p1, LC9/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/w;

    .line 7
    .line 8
    iget v1, v0, LC9/w;->e:I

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
    iput v1, v0, LC9/w;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/w;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/w;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/w;->e:I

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
    iget-wide v4, v0, LC9/w;->c:J

    .line 37
    .line 38
    iget-object p0, v0, LC9/w;->b:Ljava/util/Iterator;

    .line 39
    .line 40
    iget-object v2, v0, LC9/w;->a:Ljava/util/Map;

    .line 41
    .line 42
    check-cast v2, Ljava/util/Map;

    .line 43
    .line 44
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    if-eqz p0, :cond_3

    .line 61
    .line 62
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    const/4 p1, 0x0

    .line 68
    :goto_1
    if-eqz p1, :cond_4

    .line 69
    .line 70
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    new-instance v4, Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-direct {v4, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 77
    .line 78
    .line 79
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 80
    .line 81
    .line 82
    move-result-wide v4

    .line 83
    if-eqz p1, :cond_9

    .line 84
    .line 85
    check-cast p1, Ljava/lang/Iterable;

    .line 86
    .line 87
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    move-object v8, p1

    .line 92
    move-object p1, p0

    .line 93
    move-object p0, v8

    .line 94
    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_9

    .line 99
    .line 100
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    check-cast v2, Ljava/lang/String;

    .line 105
    .line 106
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 111
    .line 112
    if-eqz v2, :cond_6

    .line 113
    .line 114
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    :cond_6
    if-eqz v2, :cond_7

    .line 118
    .line 119
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    if-eqz v6, :cond_7

    .line 124
    .line 125
    array-length v6, v6

    .line 126
    new-instance v7, Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 129
    .line 130
    .line 131
    :cond_7
    if-eqz v2, :cond_5

    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    if-eqz v2, :cond_5

    .line 138
    .line 139
    move-object v6, p1

    .line 140
    check-cast v6, Ljava/util/Map;

    .line 141
    .line 142
    iput-object v6, v0, LC9/w;->a:Ljava/util/Map;

    .line 143
    .line 144
    iput-object p0, v0, LC9/w;->b:Ljava/util/Iterator;

    .line 145
    .line 146
    iput-wide v4, v0, LC9/w;->c:J

    .line 147
    .line 148
    iput v3, v0, LC9/w;->e:I

    .line 149
    .line 150
    invoke-static {v2, v0}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    if-ne v2, v1, :cond_8

    .line 155
    .line 156
    return-object v1

    .line 157
    :cond_8
    move-object v2, p1

    .line 158
    :goto_3
    move-object p1, v2

    .line 159
    goto :goto_2

    .line 160
    :cond_9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 161
    .line 162
    .line 163
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0
.end method

.method public static final o([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, LC9/x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/x;

    .line 7
    .line 8
    iget v1, v0, LC9/x;->f:I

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
    iput v1, v0, LC9/x;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/x;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/x;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/x;->f:I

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
    iget p0, v0, LC9/x;->d:I

    .line 37
    .line 38
    iget v2, v0, LC9/x;->c:I

    .line 39
    .line 40
    iget-object v4, v0, LC9/x;->b:Ljava/util/Iterator;

    .line 41
    .line 42
    iget-object v5, v0, LC9/x;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    array-length p1, p0

    .line 60
    const/4 v2, 0x0

    .line 61
    :goto_1
    if-ge v2, p1, :cond_7

    .line 62
    .line 63
    aget-object v4, p0, v2

    .line 64
    .line 65
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/CanvasShelvesHeader;

    .line 66
    .line 67
    if-nez v5, :cond_3

    .line 68
    .line 69
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/CanvasShelvesGroup;

    .line 70
    .line 71
    if-nez v5, :cond_3

    .line 72
    .line 73
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/CanvasShelvesCollection;

    .line 74
    .line 75
    if-eqz v5, :cond_6

    .line 76
    .line 77
    :cond_3
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    if-eqz v4, :cond_6

    .line 82
    .line 83
    invoke-interface {v4}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    if-eqz v4, :cond_6

    .line 88
    .line 89
    check-cast v4, Ljava/lang/Iterable;

    .line 90
    .line 91
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    move-object v5, p0

    .line 96
    move p0, p1

    .line 97
    :cond_4
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-eqz p1, :cond_4

    .line 114
    .line 115
    iput-object v5, v0, LC9/x;->a:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 116
    .line 117
    iput-object v4, v0, LC9/x;->b:Ljava/util/Iterator;

    .line 118
    .line 119
    iput v2, v0, LC9/x;->c:I

    .line 120
    .line 121
    iput p0, v0, LC9/x;->d:I

    .line 122
    .line 123
    iput v3, v0, LC9/x;->f:I

    .line 124
    .line 125
    invoke-static {p1, v0}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-ne p1, v1, :cond_4

    .line 130
    .line 131
    return-object v1

    .line 132
    :cond_5
    move p1, p0

    .line 133
    move-object p0, v5

    .line 134
    :cond_6
    add-int/2addr v2, v3

    .line 135
    goto :goto_1

    .line 136
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    .line 138
    return-object p0
.end method

.method public static final p(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lgi/c;)Ljava/io/Serializable;
    .locals 13

    .line 1
    instance-of v0, p2, LC9/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LC9/y;

    .line 7
    .line 8
    iget v1, v0, LC9/y;->h:I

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
    iput v1, v0, LC9/y;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/y;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LC9/y;->g:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/y;->h:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget p0, v0, LC9/y;->f:I

    .line 38
    .line 39
    iget-object p1, v0, LC9/y;->e:Ljava/util/Iterator;

    .line 40
    .line 41
    iget-object v2, v0, LC9/y;->d:Ljava/util/Map$Entry;

    .line 42
    .line 43
    iget-object v5, v0, LC9/y;->c:Ljava/util/Iterator;

    .line 44
    .line 45
    iget-object v6, v0, LC9/y;->b:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 46
    .line 47
    iget-object v7, v0, LC9/y;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 48
    .line 49
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_9

    .line 53
    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    if-eqz p0, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    move-object p2, v4

    .line 73
    :goto_1
    if-nez p2, :cond_4

    .line 74
    .line 75
    return-object p1

    .line 76
    :cond_4
    if-eqz p1, :cond_5

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    goto :goto_2

    .line 83
    :cond_5
    move-object p2, v4

    .line 84
    :goto_2
    if-nez p2, :cond_6

    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    if-eqz p2, :cond_7

    .line 92
    .line 93
    array-length p2, p2

    .line 94
    new-instance v2, Ljava/lang/Integer;

    .line 95
    .line 96
    invoke-direct {v2, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 97
    .line 98
    .line 99
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    if-eqz p2, :cond_8

    .line 104
    .line 105
    array-length p2, p2

    .line 106
    new-instance v2, Ljava/lang/Integer;

    .line 107
    .line 108
    invoke-direct {v2, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 109
    .line 110
    .line 111
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    if-eqz p2, :cond_13

    .line 116
    .line 117
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_13

    .line 130
    .line 131
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Ljava/util/Map$Entry;

    .line 136
    .line 137
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    check-cast v5, Ljava/lang/Iterable;

    .line 142
    .line 143
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    move-object v12, p2

    .line 148
    move-object p2, p1

    .line 149
    move-object p1, v5

    .line 150
    move-object v5, v2

    .line 151
    move-object v2, v0

    .line 152
    move-object v0, v12

    .line 153
    :cond_9
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    if-eqz v6, :cond_12

    .line 158
    .line 159
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    check-cast v6, Ljava/lang/Number;

    .line 164
    .line 165
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    if-eqz v7, :cond_a

    .line 174
    .line 175
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    check-cast v7, Ljava/util/Set;

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_a
    move-object v7, v4

    .line 187
    :goto_5
    const/4 v8, -0x1

    .line 188
    if-eqz v7, :cond_b

    .line 189
    .line 190
    new-instance v9, Ljava/lang/Integer;

    .line 191
    .line 192
    invoke-direct {v9, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 193
    .line 194
    .line 195
    invoke-interface {v7, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v9

    .line 199
    if-ne v9, v3, :cond_b

    .line 200
    .line 201
    move v7, v6

    .line 202
    goto :goto_6

    .line 203
    :cond_b
    if-eqz v7, :cond_c

    .line 204
    .line 205
    check-cast v7, Ljava/lang/Iterable;

    .line 206
    .line 207
    invoke-static {v7}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    check-cast v7, Ljava/lang/Number;

    .line 212
    .line 213
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 214
    .line 215
    .line 216
    move-result v7

    .line 217
    goto :goto_6

    .line 218
    :cond_c
    move v7, v8

    .line 219
    :goto_6
    if-eq v7, v8, :cond_9

    .line 220
    .line 221
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 222
    .line 223
    .line 224
    move-result-object v8

    .line 225
    if-eqz v8, :cond_d

    .line 226
    .line 227
    invoke-static {v6, v8}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v8

    .line 231
    check-cast v8, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 232
    .line 233
    goto :goto_7

    .line 234
    :cond_d
    move-object v8, v4

    .line 235
    :goto_7
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    if-eqz v9, :cond_e

    .line 240
    .line 241
    invoke-static {v7, v9}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v7

    .line 245
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 246
    .line 247
    goto :goto_8

    .line 248
    :cond_e
    move-object v7, v4

    .line 249
    :goto_8
    new-instance v9, Ljava/lang/Integer;

    .line 250
    .line 251
    invoke-direct {v9, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 252
    .line 253
    .line 254
    new-instance v10, Ljava/lang/Integer;

    .line 255
    .line 256
    const/4 v11, 0x2

    .line 257
    invoke-direct {v10, v11}, Ljava/lang/Integer;-><init>(I)V

    .line 258
    .line 259
    .line 260
    filled-new-array {v9, v10}, [Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v9

    .line 264
    invoke-static {v9}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 265
    .line 266
    .line 267
    move-result-object v9

    .line 268
    iput-object p0, v2, LC9/y;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 269
    .line 270
    iput-object p2, v2, LC9/y;->b:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 271
    .line 272
    iput-object v0, v2, LC9/y;->c:Ljava/util/Iterator;

    .line 273
    .line 274
    iput-object v5, v2, LC9/y;->d:Ljava/util/Map$Entry;

    .line 275
    .line 276
    iput-object p1, v2, LC9/y;->e:Ljava/util/Iterator;

    .line 277
    .line 278
    iput v6, v2, LC9/y;->f:I

    .line 279
    .line 280
    iput v3, v2, LC9/y;->h:I

    .line 281
    .line 282
    sget-object v10, Lbi/z;->a:Lbi/z;

    .line 283
    .line 284
    invoke-static {v8, v7, v9, v10, v2}, LC9/E;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;

    .line 285
    .line 286
    .line 287
    move-result-object v7

    .line 288
    if-ne v7, v1, :cond_f

    .line 289
    .line 290
    return-object v1

    .line 291
    :cond_f
    move-object v12, v7

    .line 292
    move-object v7, p0

    .line 293
    move p0, v6

    .line 294
    move-object v6, p2

    .line 295
    move-object p2, v12

    .line 296
    move-object v12, v5

    .line 297
    move-object v5, v0

    .line 298
    move-object v0, v2

    .line 299
    move-object v2, v12

    .line 300
    :goto_9
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 301
    .line 302
    if-eqz p2, :cond_10

    .line 303
    .line 304
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v9

    .line 312
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 319
    .line 320
    .line 321
    move-result-object v8

    .line 322
    if-eqz v8, :cond_11

    .line 323
    .line 324
    aput-object p2, v8, p0

    .line 325
    .line 326
    goto :goto_a

    .line 327
    :cond_10
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object p0

    .line 331
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object p2

    .line 335
    new-instance v8, Ljava/lang/StringBuilder;

    .line 336
    .line 337
    const-string v9, "mergedRelationship() ERROR merging id: "

    .line 338
    .line 339
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v8, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    const-string p0, " index: "

    .line 346
    .line 347
    invoke-virtual {v8, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v8, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object p0

    .line 357
    const-string p2, "MediaApiMergeUtils"

    .line 358
    .line 359
    invoke-static {p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 360
    .line 361
    .line 362
    move-result p0

    .line 363
    invoke-static {p0}, LNj/K;->c(I)V

    .line 364
    .line 365
    .line 366
    :cond_11
    :goto_a
    move-object p0, v2

    .line 367
    move-object v2, v0

    .line 368
    move-object v0, v5

    .line 369
    move-object v5, p0

    .line 370
    move-object p2, v6

    .line 371
    move-object p0, v7

    .line 372
    goto/16 :goto_4

    .line 373
    .line 374
    :cond_12
    move-object p1, p2

    .line 375
    move-object p2, v0

    .line 376
    move-object v0, v2

    .line 377
    goto/16 :goto_3

    .line 378
    .line 379
    :cond_13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getPage()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setPage(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    if-eqz p1, :cond_14

    .line 391
    .line 392
    array-length p1, p1

    .line 393
    new-instance p2, Ljava/lang/Integer;

    .line 394
    .line 395
    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 396
    .line 397
    .line 398
    :cond_14
    return-object p0
.end method

.method public static final q(Ljava/util/Map;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, LC9/z;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LC9/z;

    .line 11
    .line 12
    iget v3, v2, LC9/z;->k:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LC9/z;->k:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LC9/z;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, LC9/z;->j:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, LC9/z;->k:I

    .line 34
    .line 35
    const-string v5, "libraryRelationships "

    .line 36
    .line 37
    const-string v6, "catalogRelationships "

    .line 38
    .line 39
    const/4 v7, 0x3

    .line 40
    const/4 v8, 0x2

    .line 41
    const/4 v9, 0x1

    .line 42
    if-eqz v4, :cond_4

    .line 43
    .line 44
    if-eq v4, v9, :cond_3

    .line 45
    .line 46
    if-eq v4, v8, :cond_2

    .line 47
    .line 48
    if-ne v4, v7, :cond_1

    .line 49
    .line 50
    iget-object v0, v2, LC9/z;->f:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Ljava/lang/String;

    .line 53
    .line 54
    iget-object v4, v2, LC9/z;->e:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v4, Ljava/util/Iterator;

    .line 57
    .line 58
    iget-object v8, v2, LC9/z;->d:Ljava/util/Set;

    .line 59
    .line 60
    check-cast v8, Ljava/util/Set;

    .line 61
    .line 62
    iget-object v9, v2, LC9/z;->c:Ljava/util/Map;

    .line 63
    .line 64
    check-cast v9, Ljava/util/Map;

    .line 65
    .line 66
    iget-object v10, v2, LC9/z;->b:Ljava/util/Map;

    .line 67
    .line 68
    check-cast v10, Ljava/util/Map;

    .line 69
    .line 70
    iget-object v11, v2, LC9/z;->a:Ljava/util/Map;

    .line 71
    .line 72
    check-cast v11, Ljava/util/Map;

    .line 73
    .line 74
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_7

    .line 78
    .line 79
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 80
    .line 81
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 82
    .line 83
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :cond_2
    iget-object v0, v2, LC9/z;->h:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v4, v2, LC9/z;->g:Ljava/util/Iterator;

    .line 90
    .line 91
    iget-object v9, v2, LC9/z;->f:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v9, Ljava/util/Set;

    .line 94
    .line 95
    iget-object v10, v2, LC9/z;->e:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v10, Ljava/util/Set;

    .line 98
    .line 99
    iget-object v11, v2, LC9/z;->d:Ljava/util/Set;

    .line 100
    .line 101
    check-cast v11, Ljava/util/Set;

    .line 102
    .line 103
    iget-object v12, v2, LC9/z;->c:Ljava/util/Map;

    .line 104
    .line 105
    check-cast v12, Ljava/util/Map;

    .line 106
    .line 107
    iget-object v13, v2, LC9/z;->b:Ljava/util/Map;

    .line 108
    .line 109
    check-cast v13, Ljava/util/Map;

    .line 110
    .line 111
    iget-object v14, v2, LC9/z;->a:Ljava/util/Map;

    .line 112
    .line 113
    check-cast v14, Ljava/util/Map;

    .line 114
    .line 115
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_2

    .line 119
    .line 120
    :cond_3
    iget-object v0, v2, LC9/z;->a:Ljava/util/Map;

    .line 121
    .line 122
    check-cast v0, Ljava/util/Map;

    .line 123
    .line 124
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    return-object v0

    .line 128
    :cond_4
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    if-nez v0, :cond_5

    .line 132
    .line 133
    return-object p1

    .line 134
    :cond_5
    if-nez p1, :cond_7

    .line 135
    .line 136
    move-object v1, v0

    .line 137
    check-cast v1, Ljava/util/Map;

    .line 138
    .line 139
    iput-object v1, v2, LC9/z;->a:Ljava/util/Map;

    .line 140
    .line 141
    iput v9, v2, LC9/z;->k:I

    .line 142
    .line 143
    invoke-static {v0, v2}, LC9/E;->n(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    if-ne v1, v3, :cond_6

    .line 148
    .line 149
    goto/16 :goto_6

    .line 150
    .line 151
    :cond_6
    return-object v0

    .line 152
    :cond_7
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-interface/range {p1 .. p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    move-object v10, v4

    .line 166
    check-cast v10, Ljava/lang/Iterable;

    .line 167
    .line 168
    move-object v11, v9

    .line 169
    check-cast v11, Ljava/lang/Iterable;

    .line 170
    .line 171
    invoke-static {v10, v11}, Lbi/v;->f0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 176
    .line 177
    .line 178
    move-result-object v11

    .line 179
    move-object v12, v11

    .line 180
    move-object v11, v4

    .line 181
    move-object v4, v12

    .line 182
    move-object v12, v10

    .line 183
    move-object v10, v9

    .line 184
    move-object v9, v12

    .line 185
    move-object v12, v1

    .line 186
    move-object/from16 v1, p1

    .line 187
    .line 188
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v13

    .line 192
    if-eqz v13, :cond_a

    .line 193
    .line 194
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v13

    .line 198
    check-cast v13, Ljava/lang/String;

    .line 199
    .line 200
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v14

    .line 204
    check-cast v14, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 205
    .line 206
    invoke-interface {v1, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v15

    .line 210
    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 211
    .line 212
    move-object v7, v0

    .line 213
    check-cast v7, Ljava/util/Map;

    .line 214
    .line 215
    iput-object v7, v2, LC9/z;->a:Ljava/util/Map;

    .line 216
    .line 217
    move-object v7, v1

    .line 218
    check-cast v7, Ljava/util/Map;

    .line 219
    .line 220
    iput-object v7, v2, LC9/z;->b:Ljava/util/Map;

    .line 221
    .line 222
    move-object v7, v12

    .line 223
    check-cast v7, Ljava/util/Map;

    .line 224
    .line 225
    iput-object v7, v2, LC9/z;->c:Ljava/util/Map;

    .line 226
    .line 227
    move-object v7, v11

    .line 228
    check-cast v7, Ljava/util/Set;

    .line 229
    .line 230
    iput-object v7, v2, LC9/z;->d:Ljava/util/Set;

    .line 231
    .line 232
    iput-object v10, v2, LC9/z;->e:Ljava/lang/Object;

    .line 233
    .line 234
    iput-object v9, v2, LC9/z;->f:Ljava/lang/Object;

    .line 235
    .line 236
    iput-object v4, v2, LC9/z;->g:Ljava/util/Iterator;

    .line 237
    .line 238
    iput-object v13, v2, LC9/z;->h:Ljava/lang/String;

    .line 239
    .line 240
    iput v8, v2, LC9/z;->k:I

    .line 241
    .line 242
    invoke-static {v14, v15, v2}, LC9/E;->p(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lgi/c;)Ljava/io/Serializable;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    if-ne v7, v3, :cond_8

    .line 247
    .line 248
    goto/16 :goto_6

    .line 249
    .line 250
    :cond_8
    move-object v14, v0

    .line 251
    move-object v0, v13

    .line 252
    move-object v13, v1

    .line 253
    move-object v1, v7

    .line 254
    :goto_2
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 255
    .line 256
    if-eqz v1, :cond_9

    .line 257
    .line 258
    invoke-interface {v12, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    :cond_9
    move-object v1, v13

    .line 262
    move-object v0, v14

    .line 263
    const/4 v7, 0x3

    .line 264
    goto :goto_1

    .line 265
    :cond_a
    check-cast v11, Ljava/lang/Iterable;

    .line 266
    .line 267
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    :cond_b
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 272
    .line 273
    .line 274
    move-result v7

    .line 275
    if-eqz v7, :cond_d

    .line 276
    .line 277
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v7

    .line 281
    check-cast v7, Ljava/lang/String;

    .line 282
    .line 283
    invoke-interface {v9, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v8

    .line 287
    if-nez v8, :cond_b

    .line 288
    .line 289
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 294
    .line 295
    if-eqz v8, :cond_c

    .line 296
    .line 297
    invoke-interface {v12, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    goto :goto_3

    .line 301
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 302
    .line 303
    new-instance v1, Ljava/lang/StringBuilder;

    .line 304
    .line 305
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    throw v0

    .line 323
    :cond_d
    move-object v4, v10

    .line 324
    check-cast v4, Ljava/lang/Iterable;

    .line 325
    .line 326
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    :cond_e
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 331
    .line 332
    .line 333
    move-result v7

    .line 334
    if-eqz v7, :cond_10

    .line 335
    .line 336
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v7

    .line 340
    check-cast v7, Ljava/lang/String;

    .line 341
    .line 342
    invoke-interface {v9, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v8

    .line 346
    if-nez v8, :cond_e

    .line 347
    .line 348
    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v8

    .line 352
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 353
    .line 354
    if-eqz v8, :cond_f

    .line 355
    .line 356
    invoke-interface {v12, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    goto :goto_4

    .line 360
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 361
    .line 362
    new-instance v1, Ljava/lang/StringBuilder;

    .line 363
    .line 364
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    throw v0

    .line 382
    :cond_10
    invoke-interface {v9}, Ljava/util/Set;->isEmpty()Z

    .line 383
    .line 384
    .line 385
    move-result v4

    .line 386
    if-eqz v4, :cond_17

    .line 387
    .line 388
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    move-object v11, v0

    .line 393
    move-object v8, v10

    .line 394
    move-object v9, v12

    .line 395
    move-object v10, v1

    .line 396
    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    if-eqz v0, :cond_14

    .line 401
    .line 402
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    check-cast v0, Ljava/lang/String;

    .line 407
    .line 408
    invoke-interface {v11, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 413
    .line 414
    if-eqz v1, :cond_11

    .line 415
    .line 416
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    if-eqz v1, :cond_11

    .line 421
    .line 422
    move-object v7, v11

    .line 423
    check-cast v7, Ljava/util/Map;

    .line 424
    .line 425
    iput-object v7, v2, LC9/z;->a:Ljava/util/Map;

    .line 426
    .line 427
    move-object v7, v10

    .line 428
    check-cast v7, Ljava/util/Map;

    .line 429
    .line 430
    iput-object v7, v2, LC9/z;->b:Ljava/util/Map;

    .line 431
    .line 432
    move-object v7, v9

    .line 433
    check-cast v7, Ljava/util/Map;

    .line 434
    .line 435
    iput-object v7, v2, LC9/z;->c:Ljava/util/Map;

    .line 436
    .line 437
    move-object v7, v8

    .line 438
    check-cast v7, Ljava/util/Set;

    .line 439
    .line 440
    iput-object v7, v2, LC9/z;->d:Ljava/util/Set;

    .line 441
    .line 442
    iput-object v4, v2, LC9/z;->e:Ljava/lang/Object;

    .line 443
    .line 444
    iput-object v0, v2, LC9/z;->f:Ljava/lang/Object;

    .line 445
    .line 446
    const/4 v7, 0x0

    .line 447
    iput-object v7, v2, LC9/z;->g:Ljava/util/Iterator;

    .line 448
    .line 449
    iput-object v7, v2, LC9/z;->h:Ljava/lang/String;

    .line 450
    .line 451
    const/4 v7, 0x3

    .line 452
    iput v7, v2, LC9/z;->k:I

    .line 453
    .line 454
    invoke-static {v1, v2}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    if-ne v1, v3, :cond_12

    .line 459
    .line 460
    :goto_6
    return-object v3

    .line 461
    :cond_11
    const/4 v7, 0x3

    .line 462
    :cond_12
    :goto_7
    invoke-interface {v11, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 467
    .line 468
    if-eqz v1, :cond_13

    .line 469
    .line 470
    invoke-interface {v9, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    goto :goto_5

    .line 474
    :cond_13
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 475
    .line 476
    new-instance v2, Ljava/lang/StringBuilder;

    .line 477
    .line 478
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    throw v1

    .line 496
    :cond_14
    check-cast v8, Ljava/lang/Iterable;

    .line 497
    .line 498
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 503
    .line 504
    .line 505
    move-result v1

    .line 506
    if-eqz v1, :cond_16

    .line 507
    .line 508
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    check-cast v1, Ljava/lang/String;

    .line 513
    .line 514
    invoke-interface {v10, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v2

    .line 518
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 519
    .line 520
    if-eqz v2, :cond_15

    .line 521
    .line 522
    invoke-interface {v9, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    goto :goto_8

    .line 526
    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 527
    .line 528
    new-instance v2, Ljava/lang/StringBuilder;

    .line 529
    .line 530
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 534
    .line 535
    .line 536
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v1

    .line 544
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    throw v0

    .line 548
    :cond_16
    return-object v9

    .line 549
    :cond_17
    return-object v12
.end method

.method public static final r(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p4, LC9/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LC9/A;

    .line 7
    .line 8
    iget v1, v0, LC9/A;->k:I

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
    iput v1, v0, LC9/A;->k:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/A;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LC9/A;->j:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/A;->k:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LC9/A;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    iget-object p1, v0, LC9/A;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    iget-object p2, v0, LC9/A;->f:Ljava/util/Iterator;

    .line 45
    .line 46
    iget-object p3, v0, LC9/A;->e:Ljava/util/Iterator;

    .line 47
    .line 48
    iget-object v2, v0, LC9/A;->d:Ljava/util/Set;

    .line 49
    .line 50
    check-cast v2, Ljava/util/Set;

    .line 51
    .line 52
    iget-object v6, v0, LC9/A;->c:Ljava/util/Set;

    .line 53
    .line 54
    check-cast v6, Ljava/util/Set;

    .line 55
    .line 56
    iget-object v7, v0, LC9/A;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v7, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 59
    .line 60
    iget-object v8, v0, LC9/A;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 61
    .line 62
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_a

    .line 66
    .line 67
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 70
    .line 71
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0

    .line 75
    :cond_2
    iget-object p0, v0, LC9/A;->b:Ljava/lang/Object;

    .line 76
    .line 77
    move-object p3, p0

    .line 78
    check-cast p3, Ljava/util/Set;

    .line 79
    .line 80
    iget-object p1, v0, LC9/A;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 81
    .line 82
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    if-nez p0, :cond_6

    .line 90
    .line 91
    if-eqz p2, :cond_4

    .line 92
    .line 93
    new-instance p0, Ljava/lang/Integer;

    .line 94
    .line 95
    const/16 p4, 0x8

    .line 96
    .line 97
    invoke-direct {p0, p4}, Ljava/lang/Integer;-><init>(I)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p2, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-ne p0, v4, :cond_4

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    if-eqz p2, :cond_5

    .line 108
    .line 109
    new-instance p0, Ljava/lang/Integer;

    .line 110
    .line 111
    const/16 p4, 0x20

    .line 112
    .line 113
    invoke-direct {p0, p4}, Ljava/lang/Integer;-><init>(I)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p2, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    if-ne p0, v4, :cond_5

    .line 121
    .line 122
    :goto_1
    if-eqz p1, :cond_5

    .line 123
    .line 124
    iput-object p1, v0, LC9/A;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 125
    .line 126
    iput-object p3, v0, LC9/A;->b:Ljava/lang/Object;

    .line 127
    .line 128
    iput v4, v0, LC9/A;->k:I

    .line 129
    .line 130
    invoke-static {p1, v0}, LC9/E;->e(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lgi/c;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-ne p0, v1, :cond_5

    .line 135
    .line 136
    goto/16 :goto_9

    .line 137
    .line 138
    :cond_5
    :goto_2
    invoke-static {p3, p1}, LC9/E;->a(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :cond_6
    if-nez p1, :cond_7

    .line 144
    .line 145
    invoke-static {p3, p0}, LC9/E;->a(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    return-object p0

    .line 150
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 151
    .line 152
    .line 153
    move-result-object p4

    .line 154
    if-nez p4, :cond_8

    .line 155
    .line 156
    invoke-static {p0}, LC9/G;->n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 160
    .line 161
    .line 162
    move-result-object p4

    .line 163
    if-eqz p4, :cond_8

    .line 164
    .line 165
    invoke-interface {p4}, Ljava/util/Map;->size()I

    .line 166
    .line 167
    .line 168
    move-result p4

    .line 169
    new-instance v2, Ljava/lang/Integer;

    .line 170
    .line 171
    invoke-direct {v2, p4}, Ljava/lang/Integer;-><init>(I)V

    .line 172
    .line 173
    .line 174
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 175
    .line 176
    .line 177
    move-result-object p4

    .line 178
    if-nez p4, :cond_9

    .line 179
    .line 180
    invoke-static {p1}, LC9/G;->n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 184
    .line 185
    .line 186
    move-result-object p4

    .line 187
    if-eqz p4, :cond_9

    .line 188
    .line 189
    invoke-interface {p4}, Ljava/util/Map;->size()I

    .line 190
    .line 191
    .line 192
    move-result p4

    .line 193
    new-instance v2, Ljava/lang/Integer;

    .line 194
    .line 195
    invoke-direct {v2, p4}, Ljava/lang/Integer;-><init>(I)V

    .line 196
    .line 197
    .line 198
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 199
    .line 200
    .line 201
    move-result-object p4

    .line 202
    if-eqz p4, :cond_1e

    .line 203
    .line 204
    invoke-interface {p4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 205
    .line 206
    .line 207
    move-result-object p4

    .line 208
    invoke-interface {p4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 209
    .line 210
    .line 211
    move-result-object p4

    .line 212
    :goto_3
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    if-eqz v2, :cond_1e

    .line 217
    .line 218
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    check-cast v2, Ljava/util/Map$Entry;

    .line 223
    .line 224
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    check-cast v2, Ljava/lang/Iterable;

    .line 229
    .line 230
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    move-object v10, p3

    .line 235
    move-object p3, p2

    .line 236
    move-object p2, v2

    .line 237
    move-object v2, v0

    .line 238
    move-object v0, p4

    .line 239
    move-object p4, v10

    .line 240
    :cond_a
    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 241
    .line 242
    .line 243
    move-result v6

    .line 244
    if-eqz v6, :cond_1d

    .line 245
    .line 246
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    check-cast v6, Ljava/lang/Number;

    .line 251
    .line 252
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 253
    .line 254
    .line 255
    move-result v6

    .line 256
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 257
    .line 258
    .line 259
    move-result-object v7

    .line 260
    if-eqz v7, :cond_b

    .line 261
    .line 262
    aget-object v7, v7, v6

    .line 263
    .line 264
    goto :goto_5

    .line 265
    :cond_b
    move-object v7, v5

    .line 266
    :goto_5
    if-eqz v7, :cond_a

    .line 267
    .line 268
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 269
    .line 270
    .line 271
    move-result-object v8

    .line 272
    instance-of v9, v8, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 273
    .line 274
    if-eqz v9, :cond_c

    .line 275
    .line 276
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 277
    .line 278
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getStoreId()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v8

    .line 282
    goto :goto_6

    .line 283
    :cond_c
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v8

    .line 287
    :goto_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 288
    .line 289
    .line 290
    move-result-object v9

    .line 291
    if-eqz v9, :cond_d

    .line 292
    .line 293
    invoke-interface {v9, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v8

    .line 297
    check-cast v8, Ljava/util/Set;

    .line 298
    .line 299
    goto :goto_7

    .line 300
    :cond_d
    move-object v8, v5

    .line 301
    :goto_7
    if-eqz v8, :cond_a

    .line 302
    .line 303
    new-instance v9, Ljava/lang/Integer;

    .line 304
    .line 305
    invoke-direct {v9, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 306
    .line 307
    .line 308
    invoke-interface {v8, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v8

    .line 312
    if-ne v8, v4, :cond_a

    .line 313
    .line 314
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 315
    .line 316
    .line 317
    move-result-object v8

    .line 318
    if-eqz v8, :cond_e

    .line 319
    .line 320
    aget-object v6, v8, v6

    .line 321
    .line 322
    goto :goto_8

    .line 323
    :cond_e
    move-object v6, v5

    .line 324
    :goto_8
    iput-object p0, v2, LC9/A;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 325
    .line 326
    iput-object p1, v2, LC9/A;->b:Ljava/lang/Object;

    .line 327
    .line 328
    move-object v8, p3

    .line 329
    check-cast v8, Ljava/util/Set;

    .line 330
    .line 331
    iput-object v8, v2, LC9/A;->c:Ljava/util/Set;

    .line 332
    .line 333
    move-object v8, p4

    .line 334
    check-cast v8, Ljava/util/Set;

    .line 335
    .line 336
    iput-object v8, v2, LC9/A;->d:Ljava/util/Set;

    .line 337
    .line 338
    iput-object v0, v2, LC9/A;->e:Ljava/util/Iterator;

    .line 339
    .line 340
    iput-object p2, v2, LC9/A;->f:Ljava/util/Iterator;

    .line 341
    .line 342
    iput-object v7, v2, LC9/A;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 343
    .line 344
    iput-object v6, v2, LC9/A;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 345
    .line 346
    iput v3, v2, LC9/A;->k:I

    .line 347
    .line 348
    invoke-static {v6, v7, p3, p4, v2}, LC9/E;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;

    .line 349
    .line 350
    .line 351
    move-result-object v8

    .line 352
    if-ne v8, v1, :cond_f

    .line 353
    .line 354
    :goto_9
    return-object v1

    .line 355
    :cond_f
    move-object v8, v7

    .line 356
    move-object v7, p1

    .line 357
    move-object p1, v8

    .line 358
    move-object v8, p0

    .line 359
    move-object p0, v6

    .line 360
    move-object v6, p3

    .line 361
    move-object p3, v0

    .line 362
    move-object v0, v2

    .line 363
    move-object v2, p4

    .line 364
    :goto_a
    invoke-static {v2}, LC9/E;->c(Ljava/util/Set;)Z

    .line 365
    .line 366
    .line 367
    move-result p4

    .line 368
    if-eqz p4, :cond_1c

    .line 369
    .line 370
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 371
    .line 372
    .line 373
    move-result p4

    .line 374
    const/4 v9, 0x3

    .line 375
    if-eq p4, v9, :cond_18

    .line 376
    .line 377
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 378
    .line 379
    .line 380
    move-result p4

    .line 381
    const/4 v9, 0x5

    .line 382
    if-ne p4, v9, :cond_10

    .line 383
    .line 384
    goto/16 :goto_f

    .line 385
    .line 386
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 387
    .line 388
    .line 389
    move-result p4

    .line 390
    const/4 v9, 0x4

    .line 391
    if-ne p4, v9, :cond_1c

    .line 392
    .line 393
    if-eqz p0, :cond_12

    .line 394
    .line 395
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 396
    .line 397
    .line 398
    move-result-object p4

    .line 399
    if-eqz p4, :cond_12

    .line 400
    .line 401
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 402
    .line 403
    .line 404
    move-result-object v9

    .line 405
    if-eqz v9, :cond_11

    .line 406
    .line 407
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 408
    .line 409
    .line 410
    move-result-object v9

    .line 411
    goto :goto_b

    .line 412
    :cond_11
    move-object v9, v5

    .line 413
    :goto_b
    invoke-virtual {p4, v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDurationInMillis(Ljava/lang/Long;)V

    .line 414
    .line 415
    .line 416
    :cond_12
    if-eqz p0, :cond_14

    .line 417
    .line 418
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 419
    .line 420
    .line 421
    move-result-object p4

    .line 422
    if-eqz p4, :cond_14

    .line 423
    .line 424
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 425
    .line 426
    .line 427
    move-result-object v9

    .line 428
    if-eqz v9, :cond_13

    .line 429
    .line 430
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 431
    .line 432
    .line 433
    move-result-object v9

    .line 434
    goto :goto_c

    .line 435
    :cond_13
    move-object v9, v5

    .line 436
    :goto_c
    invoke-virtual {p4, v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setTrackCount(Ljava/lang/Integer;)V

    .line 437
    .line 438
    .line 439
    :cond_14
    if-eqz p0, :cond_16

    .line 440
    .line 441
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 442
    .line 443
    .line 444
    move-result-object p4

    .line 445
    if-eqz p4, :cond_16

    .line 446
    .line 447
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 448
    .line 449
    .line 450
    move-result-object v9

    .line 451
    if-eqz v9, :cond_15

    .line 452
    .line 453
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v9

    .line 457
    goto :goto_d

    .line 458
    :cond_15
    move-object v9, v5

    .line 459
    :goto_d
    invoke-virtual {p4, v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setName(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    :cond_16
    if-eqz p0, :cond_1c

    .line 463
    .line 464
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 465
    .line 466
    .line 467
    move-result-object p0

    .line 468
    if-eqz p0, :cond_1c

    .line 469
    .line 470
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 471
    .line 472
    .line 473
    move-result-object p1

    .line 474
    if-eqz p1, :cond_17

    .line 475
    .line 476
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 477
    .line 478
    .line 479
    move-result-object p1

    .line 480
    goto :goto_e

    .line 481
    :cond_17
    move-object p1, v5

    .line 482
    :goto_e
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDescription(Lcom/apple/android/music/mediaapi/models/internals/Description;)V

    .line 483
    .line 484
    .line 485
    goto :goto_12

    .line 486
    :cond_18
    :goto_f
    if-eqz p0, :cond_1a

    .line 487
    .line 488
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 489
    .line 490
    .line 491
    move-result-object p4

    .line 492
    if-eqz p4, :cond_1a

    .line 493
    .line 494
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 495
    .line 496
    .line 497
    move-result-object v9

    .line 498
    if-eqz v9, :cond_19

    .line 499
    .line 500
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v9

    .line 504
    goto :goto_10

    .line 505
    :cond_19
    move-object v9, v5

    .line 506
    :goto_10
    invoke-virtual {p4, v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setName(Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    :cond_1a
    if-eqz p0, :cond_1c

    .line 510
    .line 511
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 512
    .line 513
    .line 514
    move-result-object p0

    .line 515
    if-eqz p0, :cond_1c

    .line 516
    .line 517
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 518
    .line 519
    .line 520
    move-result-object p1

    .line 521
    if-eqz p1, :cond_1b

    .line 522
    .line 523
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAudioTraits()Ljava/lang/Integer;

    .line 524
    .line 525
    .line 526
    move-result-object p1

    .line 527
    goto :goto_11

    .line 528
    :cond_1b
    move-object p1, v5

    .line 529
    :goto_11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setAudioTraits(Ljava/lang/Integer;)V

    .line 530
    .line 531
    .line 532
    :cond_1c
    :goto_12
    move-object p4, v2

    .line 533
    move-object p1, v7

    .line 534
    move-object p0, v8

    .line 535
    move-object v2, v0

    .line 536
    move-object v0, p3

    .line 537
    move-object p3, v6

    .line 538
    goto/16 :goto_4

    .line 539
    .line 540
    :cond_1d
    move-object p2, p3

    .line 541
    move-object p3, p4

    .line 542
    move-object p4, v0

    .line 543
    move-object v0, v2

    .line 544
    goto/16 :goto_3

    .line 545
    .line 546
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSvQueryResults()Lcom/apple/android/medialibrary/results/l;

    .line 547
    .line 548
    .line 549
    move-result-object p0

    .line 550
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setSvQueryResults(Lcom/apple/android/medialibrary/results/l;)V

    .line 551
    .line 552
    .line 553
    invoke-static {p3, p1}, LC9/E;->a(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 554
    .line 555
    .line 556
    move-result-object p0

    .line 557
    return-object p0
.end method

.method public static final s(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    instance-of v2, v1, LC9/B;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LC9/B;

    .line 11
    .line 12
    iget v3, v2, LC9/B;->j:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LC9/B;->j:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LC9/B;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, LC9/B;->h:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, LC9/B;->j:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    if-ne v4, v5, :cond_1

    .line 40
    .line 41
    iget v0, v2, LC9/B;->g:I

    .line 42
    .line 43
    iget-object v4, v2, LC9/B;->f:Ljava/util/Iterator;

    .line 44
    .line 45
    iget-object v7, v2, LC9/B;->e:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v8, v2, LC9/B;->d:Ljava/util/Iterator;

    .line 48
    .line 49
    iget-object v9, v2, LC9/B;->c:Ljava/util/Set;

    .line 50
    .line 51
    check-cast v9, Ljava/util/Set;

    .line 52
    .line 53
    iget-object v10, v2, LC9/B;->b:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 54
    .line 55
    iget-object v11, v2, LC9/B;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 56
    .line 57
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_7

    .line 61
    .line 62
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    if-eqz p0, :cond_3

    .line 74
    .line 75
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    move-object v1, v6

    .line 81
    :goto_1
    if-nez v1, :cond_4

    .line 82
    .line 83
    return-object v0

    .line 84
    :cond_4
    if-eqz v0, :cond_5

    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    goto :goto_2

    .line 91
    :cond_5
    move-object v1, v6

    .line 92
    :goto_2
    if-nez v1, :cond_6

    .line 93
    .line 94
    return-object v6

    .line 95
    :cond_6
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setNext(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    if-eqz v1, :cond_7

    .line 107
    .line 108
    array-length v1, v1

    .line 109
    new-instance v4, Ljava/lang/Integer;

    .line 110
    .line 111
    invoke-direct {v4, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 112
    .line 113
    .line 114
    :cond_7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    if-eqz v1, :cond_8

    .line 119
    .line 120
    array-length v1, v1

    .line 121
    new-instance v4, Ljava/lang/Integer;

    .line 122
    .line 123
    invoke-direct {v4, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 124
    .line 125
    .line 126
    :cond_8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    if-eqz v1, :cond_11

    .line 131
    .line 132
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    move-object v4, v1

    .line 141
    move-object v7, v2

    .line 142
    move-object/from16 v2, p2

    .line 143
    .line 144
    move-object v1, v0

    .line 145
    move-object/from16 v0, p0

    .line 146
    .line 147
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-eqz v8, :cond_10

    .line 152
    .line 153
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    check-cast v8, Ljava/util/Map$Entry;

    .line 158
    .line 159
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    check-cast v9, Ljava/lang/String;

    .line 164
    .line 165
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    check-cast v8, Ljava/lang/Iterable;

    .line 170
    .line 171
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    move-object/from16 v16, v7

    .line 176
    .line 177
    move-object v7, v4

    .line 178
    move-object v4, v8

    .line 179
    move-object/from16 v8, v16

    .line 180
    .line 181
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 182
    .line 183
    .line 184
    move-result v10

    .line 185
    if-eqz v10, :cond_f

    .line 186
    .line 187
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v10

    .line 191
    check-cast v10, Ljava/lang/Number;

    .line 192
    .line 193
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 194
    .line 195
    .line 196
    move-result v10

    .line 197
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    if-eqz v11, :cond_9

    .line 202
    .line 203
    invoke-static {v10, v11}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v11

    .line 207
    check-cast v11, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :cond_9
    move-object v11, v6

    .line 211
    :goto_5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 212
    .line 213
    .line 214
    move-result-object v12

    .line 215
    if-eqz v12, :cond_a

    .line 216
    .line 217
    invoke-interface {v12, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v12

    .line 221
    if-ne v12, v5, :cond_a

    .line 222
    .line 223
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 224
    .line 225
    .line 226
    move-result-object v12

    .line 227
    if-eqz v12, :cond_a

    .line 228
    .line 229
    invoke-interface {v12, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v12

    .line 233
    check-cast v12, Ljava/util/Set;

    .line 234
    .line 235
    if-eqz v12, :cond_a

    .line 236
    .line 237
    new-instance v13, Ljava/lang/Integer;

    .line 238
    .line 239
    invoke-direct {v13, v10}, Ljava/lang/Integer;-><init>(I)V

    .line 240
    .line 241
    .line 242
    invoke-interface {v12, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v12

    .line 246
    if-ne v12, v5, :cond_a

    .line 247
    .line 248
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 249
    .line 250
    .line 251
    move-result-object v12

    .line 252
    if-eqz v12, :cond_a

    .line 253
    .line 254
    invoke-static {v10, v12}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v12

    .line 258
    check-cast v12, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 259
    .line 260
    goto :goto_6

    .line 261
    :cond_a
    move-object v12, v6

    .line 262
    :goto_6
    if-eqz v12, :cond_e

    .line 263
    .line 264
    new-instance v13, Ljava/lang/Integer;

    .line 265
    .line 266
    invoke-direct {v13, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 267
    .line 268
    .line 269
    new-instance v14, Ljava/lang/Integer;

    .line 270
    .line 271
    const/4 v15, 0x2

    .line 272
    invoke-direct {v14, v15}, Ljava/lang/Integer;-><init>(I)V

    .line 273
    .line 274
    .line 275
    new-instance v15, Ljava/lang/Integer;

    .line 276
    .line 277
    const/4 v6, 0x4

    .line 278
    invoke-direct {v15, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 279
    .line 280
    .line 281
    filled-new-array {v13, v14, v15}, [Ljava/lang/Integer;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    invoke-static {v6}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    iput-object v0, v8, LC9/B;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 290
    .line 291
    iput-object v1, v8, LC9/B;->b:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 292
    .line 293
    move-object v13, v2

    .line 294
    check-cast v13, Ljava/util/Set;

    .line 295
    .line 296
    iput-object v13, v8, LC9/B;->c:Ljava/util/Set;

    .line 297
    .line 298
    iput-object v7, v8, LC9/B;->d:Ljava/util/Iterator;

    .line 299
    .line 300
    iput-object v9, v8, LC9/B;->e:Ljava/lang/String;

    .line 301
    .line 302
    iput-object v4, v8, LC9/B;->f:Ljava/util/Iterator;

    .line 303
    .line 304
    iput v10, v8, LC9/B;->g:I

    .line 305
    .line 306
    iput v5, v8, LC9/B;->j:I

    .line 307
    .line 308
    invoke-static {v12, v11, v6, v2, v8}, LC9/E;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;

    .line 309
    .line 310
    .line 311
    move-result-object v6

    .line 312
    if-ne v6, v3, :cond_b

    .line 313
    .line 314
    return-object v3

    .line 315
    :cond_b
    move-object v11, v9

    .line 316
    move-object v9, v2

    .line 317
    move-object v2, v8

    .line 318
    move-object v8, v7

    .line 319
    move-object v7, v11

    .line 320
    move-object v11, v0

    .line 321
    move v0, v10

    .line 322
    move-object v10, v1

    .line 323
    move-object v1, v6

    .line 324
    :goto_7
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 325
    .line 326
    if-eqz v1, :cond_c

    .line 327
    .line 328
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 329
    .line 330
    .line 331
    move-result-object v6

    .line 332
    if-eqz v6, :cond_d

    .line 333
    .line 334
    aput-object v1, v6, v0

    .line 335
    .line 336
    goto :goto_8

    .line 337
    :cond_c
    new-instance v1, Ljava/lang/StringBuilder;

    .line 338
    .line 339
    const-string v6, "mergeToLibraryRelationship() ERROR merging id: "

    .line 340
    .line 341
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    const-string v6, " index: "

    .line 348
    .line 349
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    const-string v1, "MediaApiMergeUtils"

    .line 360
    .line 361
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    invoke-static {v0}, LNj/K;->c(I)V

    .line 366
    .line 367
    .line 368
    :cond_d
    :goto_8
    move-object v0, v8

    .line 369
    move-object v8, v2

    .line 370
    move-object v2, v9

    .line 371
    move-object v9, v7

    .line 372
    move-object v7, v0

    .line 373
    move-object v1, v10

    .line 374
    move-object v0, v11

    .line 375
    :cond_e
    const/4 v6, 0x0

    .line 376
    goto/16 :goto_4

    .line 377
    .line 378
    :cond_f
    move-object v4, v7

    .line 379
    move-object v7, v8

    .line 380
    goto/16 :goto_3

    .line 381
    .line 382
    :cond_10
    move-object v0, v1

    .line 383
    :cond_11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    if-eqz v1, :cond_12

    .line 388
    .line 389
    array-length v1, v1

    .line 390
    new-instance v2, Ljava/lang/Integer;

    .line 391
    .line 392
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 393
    .line 394
    .line 395
    :cond_12
    return-object v0
.end method

.method public static final t(Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;LC9/k;Lgi/c;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    instance-of v2, v1, LC9/C;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LC9/C;

    .line 11
    .line 12
    iget v3, v2, LC9/C;->l:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LC9/C;->l:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LC9/C;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, LC9/C;->k:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, LC9/C;->l:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    iget-object v0, v2, LC9/C;->j:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v4, v2, LC9/C;->h:Ljava/util/Iterator;

    .line 43
    .line 44
    iget-object v6, v2, LC9/C;->g:Ljava/util/Set;

    .line 45
    .line 46
    check-cast v6, Ljava/util/Set;

    .line 47
    .line 48
    iget-object v7, v2, LC9/C;->f:Ljava/util/Set;

    .line 49
    .line 50
    check-cast v7, Ljava/util/Set;

    .line 51
    .line 52
    iget-object v8, v2, LC9/C;->e:Ljava/util/Map;

    .line 53
    .line 54
    check-cast v8, Ljava/util/Map;

    .line 55
    .line 56
    iget-object v9, v2, LC9/C;->d:Loi/l;

    .line 57
    .line 58
    iget-object v10, v2, LC9/C;->c:Ljava/util/Set;

    .line 59
    .line 60
    check-cast v10, Ljava/util/Set;

    .line 61
    .line 62
    iget-object v11, v2, LC9/C;->b:Ljava/util/Map;

    .line 63
    .line 64
    check-cast v11, Ljava/util/Map;

    .line 65
    .line 66
    iget-object v12, v2, LC9/C;->a:Ljava/util/Map;

    .line 67
    .line 68
    check-cast v12, Ljava/util/Map;

    .line 69
    .line 70
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    move v13, v5

    .line 74
    goto/16 :goto_9

    .line 75
    .line 76
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 77
    .line 78
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 79
    .line 80
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    if-nez p0, :cond_3

    .line 88
    .line 89
    return-object p1

    .line 90
    :cond_3
    if-nez p1, :cond_6

    .line 91
    .line 92
    invoke-static/range {p0 .. p0}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-eqz v0, :cond_5

    .line 97
    .line 98
    invoke-interface/range {p0 .. p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Ljava/lang/Iterable;

    .line 103
    .line 104
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    :cond_4
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_5

    .line 113
    .line 114
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    check-cast v3, Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v0, v3}, LC9/k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    check-cast v4, Ljava/lang/Boolean;

    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-nez v4, :cond_4

    .line 131
    .line 132
    invoke-interface {v1, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    invoke-static {v1}, Lbi/H;->z(Ljava/util/Map;)Ljava/util/Map;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    return-object v0

    .line 141
    :cond_6
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 142
    .line 143
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 144
    .line 145
    .line 146
    invoke-interface/range {p1 .. p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-interface/range {p0 .. p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    move-object v7, v4

    .line 155
    check-cast v7, Ljava/lang/Iterable;

    .line 156
    .line 157
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    move-object v10, v1

    .line 162
    move-object v9, v4

    .line 163
    move-object v8, v6

    .line 164
    move-object/from16 v1, p1

    .line 165
    .line 166
    move-object v4, v0

    .line 167
    move-object v6, v2

    .line 168
    move-object/from16 v0, p0

    .line 169
    .line 170
    move-object/from16 v2, p2

    .line 171
    .line 172
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v11

    .line 176
    if-eqz v11, :cond_13

    .line 177
    .line 178
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    check-cast v11, Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v4, :cond_7

    .line 185
    .line 186
    invoke-interface {v4, v11}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v12

    .line 190
    check-cast v12, Ljava/lang/Boolean;

    .line 191
    .line 192
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 193
    .line 194
    .line 195
    move-result v12

    .line 196
    goto :goto_3

    .line 197
    :cond_7
    move v12, v5

    .line 198
    :goto_3
    if-nez v12, :cond_10

    .line 199
    .line 200
    invoke-interface {v1, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v12

    .line 204
    check-cast v12, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 205
    .line 206
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v13

    .line 210
    check-cast v13, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 211
    .line 212
    if-eqz v12, :cond_f

    .line 213
    .line 214
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 215
    .line 216
    .line 217
    move-result-object v14

    .line 218
    if-eqz v14, :cond_f

    .line 219
    .line 220
    invoke-interface {v14}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 221
    .line 222
    .line 223
    move-result-object v14

    .line 224
    invoke-interface {v14}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 225
    .line 226
    .line 227
    move-result-object v14

    .line 228
    :goto_4
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 229
    .line 230
    .line 231
    move-result v15

    .line 232
    if-eqz v15, :cond_f

    .line 233
    .line 234
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v15

    .line 238
    check-cast v15, Ljava/util/Map$Entry;

    .line 239
    .line 240
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v16

    .line 244
    move-object/from16 v5, v16

    .line 245
    .line 246
    check-cast v5, Ljava/lang/String;

    .line 247
    .line 248
    invoke-interface {v15}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v15

    .line 252
    check-cast v15, Ljava/lang/Iterable;

    .line 253
    .line 254
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 255
    .line 256
    .line 257
    move-result-object v15

    .line 258
    :goto_5
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v16

    .line 262
    if-eqz v16, :cond_e

    .line 263
    .line 264
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v16

    .line 268
    check-cast v16, Ljava/lang/Number;

    .line 269
    .line 270
    move-object/from16 p0, v8

    .line 271
    .line 272
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->intValue()I

    .line 273
    .line 274
    .line 275
    move-result v8

    .line 276
    move-object/from16 p1, v12

    .line 277
    .line 278
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 279
    .line 280
    .line 281
    move-result-object v12

    .line 282
    const/16 v16, 0x0

    .line 283
    .line 284
    if-eqz v12, :cond_8

    .line 285
    .line 286
    invoke-static {v8, v12}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v12

    .line 290
    check-cast v12, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 291
    .line 292
    goto :goto_6

    .line 293
    :cond_8
    move-object/from16 v12, v16

    .line 294
    .line 295
    :goto_6
    move-object/from16 p2, v12

    .line 296
    .line 297
    if-eqz v13, :cond_b

    .line 298
    .line 299
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 300
    .line 301
    .line 302
    move-result-object v12

    .line 303
    if-eqz v12, :cond_b

    .line 304
    .line 305
    invoke-interface {v12, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v12

    .line 309
    move-object/from16 p3, v13

    .line 310
    .line 311
    const/4 v13, 0x1

    .line 312
    if-ne v12, v13, :cond_a

    .line 313
    .line 314
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 315
    .line 316
    .line 317
    move-result-object v12

    .line 318
    if-eqz v12, :cond_a

    .line 319
    .line 320
    invoke-interface {v12, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v12

    .line 324
    check-cast v12, Ljava/util/Set;

    .line 325
    .line 326
    if-eqz v12, :cond_a

    .line 327
    .line 328
    move-object/from16 v17, v5

    .line 329
    .line 330
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 331
    .line 332
    .line 333
    move-result-object v5

    .line 334
    invoke-interface {v12, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    if-ne v5, v13, :cond_9

    .line 339
    .line 340
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    if-eqz v5, :cond_9

    .line 345
    .line 346
    invoke-static {v8, v5}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v5

    .line 350
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 351
    .line 352
    goto :goto_8

    .line 353
    :cond_9
    :goto_7
    move-object/from16 v5, v16

    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_a
    move-object/from16 v17, v5

    .line 357
    .line 358
    goto :goto_7

    .line 359
    :cond_b
    move-object/from16 v17, v5

    .line 360
    .line 361
    move-object/from16 p3, v13

    .line 362
    .line 363
    goto :goto_7

    .line 364
    :goto_8
    if-eqz p2, :cond_d

    .line 365
    .line 366
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 367
    .line 368
    .line 369
    move-result-object v8

    .line 370
    if-eqz v8, :cond_d

    .line 371
    .line 372
    if-eqz v5, :cond_c

    .line 373
    .line 374
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 375
    .line 376
    .line 377
    move-result-object v5

    .line 378
    if-eqz v5, :cond_c

    .line 379
    .line 380
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPreviews()Ljava/util/List;

    .line 381
    .line 382
    .line 383
    move-result-object v16

    .line 384
    :cond_c
    move-object/from16 v5, v16

    .line 385
    .line 386
    invoke-virtual {v8, v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviews(Ljava/util/List;)V

    .line 387
    .line 388
    .line 389
    :cond_d
    move-object/from16 v8, p0

    .line 390
    .line 391
    move-object/from16 v12, p1

    .line 392
    .line 393
    move-object/from16 v13, p3

    .line 394
    .line 395
    move-object/from16 v5, v17

    .line 396
    .line 397
    goto/16 :goto_5

    .line 398
    .line 399
    :cond_e
    const/4 v5, 0x1

    .line 400
    goto/16 :goto_4

    .line 401
    .line 402
    :cond_f
    move-object/from16 p0, v8

    .line 403
    .line 404
    move-object/from16 p1, v12

    .line 405
    .line 406
    move-object/from16 v8, p0

    .line 407
    .line 408
    move-object/from16 v12, p1

    .line 409
    .line 410
    const/4 v13, 0x1

    .line 411
    goto/16 :goto_a

    .line 412
    .line 413
    :cond_10
    move-object/from16 p0, v8

    .line 414
    .line 415
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 420
    .line 421
    invoke-interface {v1, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v8

    .line 425
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 426
    .line 427
    move-object v12, v0

    .line 428
    check-cast v12, Ljava/util/Map;

    .line 429
    .line 430
    iput-object v12, v6, LC9/C;->a:Ljava/util/Map;

    .line 431
    .line 432
    move-object v12, v1

    .line 433
    check-cast v12, Ljava/util/Map;

    .line 434
    .line 435
    iput-object v12, v6, LC9/C;->b:Ljava/util/Map;

    .line 436
    .line 437
    move-object v12, v2

    .line 438
    check-cast v12, Ljava/util/Set;

    .line 439
    .line 440
    iput-object v12, v6, LC9/C;->c:Ljava/util/Set;

    .line 441
    .line 442
    iput-object v4, v6, LC9/C;->d:Loi/l;

    .line 443
    .line 444
    move-object v12, v10

    .line 445
    check-cast v12, Ljava/util/Map;

    .line 446
    .line 447
    iput-object v12, v6, LC9/C;->e:Ljava/util/Map;

    .line 448
    .line 449
    move-object v12, v9

    .line 450
    check-cast v12, Ljava/util/Set;

    .line 451
    .line 452
    iput-object v12, v6, LC9/C;->f:Ljava/util/Set;

    .line 453
    .line 454
    move-object/from16 v12, p0

    .line 455
    .line 456
    check-cast v12, Ljava/util/Set;

    .line 457
    .line 458
    iput-object v12, v6, LC9/C;->g:Ljava/util/Set;

    .line 459
    .line 460
    iput-object v7, v6, LC9/C;->h:Ljava/util/Iterator;

    .line 461
    .line 462
    iput-object v11, v6, LC9/C;->j:Ljava/lang/String;

    .line 463
    .line 464
    const/4 v13, 0x1

    .line 465
    iput v13, v6, LC9/C;->l:I

    .line 466
    .line 467
    invoke-static {v5, v8, v2, v6}, LC9/E;->s(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    if-ne v5, v3, :cond_11

    .line 472
    .line 473
    return-object v3

    .line 474
    :cond_11
    move-object v8, v9

    .line 475
    move-object v9, v4

    .line 476
    move-object v4, v7

    .line 477
    move-object v7, v8

    .line 478
    move-object v12, v0

    .line 479
    move-object v8, v10

    .line 480
    move-object v0, v11

    .line 481
    move-object v11, v1

    .line 482
    move-object v10, v2

    .line 483
    move-object v1, v5

    .line 484
    move-object v2, v6

    .line 485
    move-object/from16 v6, p0

    .line 486
    .line 487
    :goto_9
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 488
    .line 489
    move-object/from16 v18, v11

    .line 490
    .line 491
    move-object v11, v0

    .line 492
    move-object v0, v12

    .line 493
    move-object v12, v1

    .line 494
    move-object/from16 v1, v18

    .line 495
    .line 496
    move-object/from16 v18, v6

    .line 497
    .line 498
    move-object v6, v2

    .line 499
    move-object v2, v10

    .line 500
    move-object v10, v8

    .line 501
    move-object/from16 v8, v18

    .line 502
    .line 503
    move-object/from16 v18, v7

    .line 504
    .line 505
    move-object v7, v4

    .line 506
    move-object v4, v9

    .line 507
    move-object/from16 v9, v18

    .line 508
    .line 509
    :goto_a
    if-eqz v12, :cond_12

    .line 510
    .line 511
    invoke-interface {v10, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    :cond_12
    move v5, v13

    .line 515
    goto/16 :goto_2

    .line 516
    .line 517
    :cond_13
    move-object/from16 p0, v8

    .line 518
    .line 519
    move-object/from16 v8, p0

    .line 520
    .line 521
    check-cast v8, Ljava/lang/Iterable;

    .line 522
    .line 523
    new-instance v1, Ljava/util/ArrayList;

    .line 524
    .line 525
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 526
    .line 527
    .line 528
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    :cond_14
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    if-eqz v3, :cond_15

    .line 537
    .line 538
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v3

    .line 542
    move-object v4, v3

    .line 543
    check-cast v4, Ljava/lang/String;

    .line 544
    .line 545
    invoke-interface {v9, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    move-result v4

    .line 549
    if-nez v4, :cond_14

    .line 550
    .line 551
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    goto :goto_b

    .line 555
    :cond_15
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 556
    .line 557
    .line 558
    move-result-object v1

    .line 559
    :cond_16
    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 560
    .line 561
    .line 562
    move-result v2

    .line 563
    if-eqz v2, :cond_17

    .line 564
    .line 565
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v2

    .line 569
    check-cast v2, Ljava/lang/String;

    .line 570
    .line 571
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v3

    .line 575
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 576
    .line 577
    if-eqz v3, :cond_16

    .line 578
    .line 579
    invoke-interface {v10, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    goto :goto_c

    .line 583
    :cond_17
    return-object v10
.end method

.method public static final u(Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;Lgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p3, LC9/D;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LC9/D;

    .line 7
    .line 8
    iget v1, v0, LC9/D;->k:I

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
    iput v1, v0, LC9/D;->k:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/D;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LC9/D;->j:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/D;->k:I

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
    iget-object p0, v0, LC9/D;->e:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 45
    .line 46
    iget-object p1, v0, LC9/D;->d:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, Ljava/lang/String;

    .line 49
    .line 50
    iget-object p2, v0, LC9/D;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p2, Ljava/util/Iterator;

    .line 53
    .line 54
    iget-object v2, v0, LC9/D;->b:Ljava/util/Map;

    .line 55
    .line 56
    check-cast v2, Ljava/util/Map;

    .line 57
    .line 58
    iget-object v4, v0, LC9/D;->a:Ljava/util/Map;

    .line 59
    .line 60
    check-cast v4, Ljava/util/Map;

    .line 61
    .line 62
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_6

    .line 66
    .line 67
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 70
    .line 71
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0

    .line 75
    :cond_2
    iget-object p0, v0, LC9/D;->h:Ljava/lang/String;

    .line 76
    .line 77
    iget-object p1, v0, LC9/D;->g:Ljava/util/Iterator;

    .line 78
    .line 79
    iget-object p2, v0, LC9/D;->f:Ljava/util/Set;

    .line 80
    .line 81
    check-cast p2, Ljava/util/Set;

    .line 82
    .line 83
    iget-object v2, v0, LC9/D;->e:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v2, Ljava/util/Set;

    .line 86
    .line 87
    iget-object v5, v0, LC9/D;->d:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v5, Ljava/util/Map;

    .line 90
    .line 91
    iget-object v6, v0, LC9/D;->c:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v6, Ljava/util/Set;

    .line 94
    .line 95
    iget-object v7, v0, LC9/D;->b:Ljava/util/Map;

    .line 96
    .line 97
    check-cast v7, Ljava/util/Map;

    .line 98
    .line 99
    iget-object v8, v0, LC9/D;->a:Ljava/util/Map;

    .line 100
    .line 101
    check-cast v8, Ljava/util/Map;

    .line 102
    .line 103
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    move-object v11, v5

    .line 107
    move-object v5, p2

    .line 108
    move-object p2, v7

    .line 109
    move-object v7, v11

    .line 110
    goto/16 :goto_2

    .line 111
    .line 112
    :cond_3
    iget-object p0, v0, LC9/D;->a:Ljava/util/Map;

    .line 113
    .line 114
    check-cast p0, Ljava/util/Map;

    .line 115
    .line 116
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    return-object p0

    .line 120
    :cond_4
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    if-nez p0, :cond_5

    .line 124
    .line 125
    return-object p1

    .line 126
    :cond_5
    if-nez p1, :cond_7

    .line 127
    .line 128
    move-object p1, p0

    .line 129
    check-cast p1, Ljava/util/Map;

    .line 130
    .line 131
    iput-object p1, v0, LC9/D;->a:Ljava/util/Map;

    .line 132
    .line 133
    iput v5, v0, LC9/D;->k:I

    .line 134
    .line 135
    invoke-static {p0, v0}, LC9/E;->n(Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-ne p1, v1, :cond_6

    .line 140
    .line 141
    goto/16 :goto_5

    .line 142
    .line 143
    :cond_6
    return-object p0

    .line 144
    :cond_7
    new-instance p3, Ljava/util/LinkedHashMap;

    .line 145
    .line 146
    invoke-direct {p3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    move-object v6, v2

    .line 158
    check-cast v6, Ljava/lang/Iterable;

    .line 159
    .line 160
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    move-object v11, p2

    .line 165
    move-object p2, p1

    .line 166
    move-object p1, v6

    .line 167
    move-object v6, p3

    .line 168
    move-object p3, v11

    .line 169
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    if-eqz v7, :cond_a

    .line 174
    .line 175
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    check-cast v7, Ljava/lang/String;

    .line 180
    .line 181
    invoke-interface {p0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 186
    .line 187
    invoke-interface {p2, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 192
    .line 193
    move-object v10, p0

    .line 194
    check-cast v10, Ljava/util/Map;

    .line 195
    .line 196
    iput-object v10, v0, LC9/D;->a:Ljava/util/Map;

    .line 197
    .line 198
    move-object v10, p2

    .line 199
    check-cast v10, Ljava/util/Map;

    .line 200
    .line 201
    iput-object v10, v0, LC9/D;->b:Ljava/util/Map;

    .line 202
    .line 203
    iput-object p3, v0, LC9/D;->c:Ljava/lang/Object;

    .line 204
    .line 205
    iput-object v6, v0, LC9/D;->d:Ljava/lang/Object;

    .line 206
    .line 207
    iput-object v2, v0, LC9/D;->e:Ljava/lang/Object;

    .line 208
    .line 209
    move-object v10, v5

    .line 210
    check-cast v10, Ljava/util/Set;

    .line 211
    .line 212
    iput-object v10, v0, LC9/D;->f:Ljava/util/Set;

    .line 213
    .line 214
    iput-object p1, v0, LC9/D;->g:Ljava/util/Iterator;

    .line 215
    .line 216
    iput-object v7, v0, LC9/D;->h:Ljava/lang/String;

    .line 217
    .line 218
    iput v4, v0, LC9/D;->k:I

    .line 219
    .line 220
    invoke-static {v8, v9, p3, v0}, LC9/E;->s(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;

    .line 221
    .line 222
    .line 223
    move-result-object v8

    .line 224
    if-ne v8, v1, :cond_8

    .line 225
    .line 226
    goto/16 :goto_5

    .line 227
    .line 228
    :cond_8
    move-object v11, v8

    .line 229
    move-object v8, p0

    .line 230
    move-object p0, v7

    .line 231
    move-object v7, v6

    .line 232
    move-object v6, p3

    .line 233
    move-object p3, v11

    .line 234
    :goto_2
    check-cast p3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 235
    .line 236
    if-eqz p3, :cond_9

    .line 237
    .line 238
    invoke-interface {v7, p0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    :cond_9
    move-object p3, v6

    .line 242
    move-object v6, v7

    .line 243
    move-object p0, v8

    .line 244
    goto :goto_1

    .line 245
    :cond_a
    check-cast v5, Ljava/lang/Iterable;

    .line 246
    .line 247
    new-instance p1, Ljava/util/ArrayList;

    .line 248
    .line 249
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 250
    .line 251
    .line 252
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 253
    .line 254
    .line 255
    move-result-object p2

    .line 256
    :cond_b
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 257
    .line 258
    .line 259
    move-result p3

    .line 260
    if-eqz p3, :cond_c

    .line 261
    .line 262
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p3

    .line 266
    move-object v4, p3

    .line 267
    check-cast v4, Ljava/lang/String;

    .line 268
    .line 269
    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v4

    .line 273
    if-nez v4, :cond_b

    .line 274
    .line 275
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    goto :goto_3

    .line 279
    :cond_c
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    move-object v4, p0

    .line 284
    move-object p2, p1

    .line 285
    move-object v2, v6

    .line 286
    :cond_d
    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 287
    .line 288
    .line 289
    move-result p0

    .line 290
    if-eqz p0, :cond_f

    .line 291
    .line 292
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    move-object p1, p0

    .line 297
    check-cast p1, Ljava/lang/String;

    .line 298
    .line 299
    invoke-interface {v4, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 304
    .line 305
    if-eqz p0, :cond_d

    .line 306
    .line 307
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 308
    .line 309
    .line 310
    move-result-object p3

    .line 311
    if-eqz p3, :cond_e

    .line 312
    .line 313
    move-object v5, v4

    .line 314
    check-cast v5, Ljava/util/Map;

    .line 315
    .line 316
    iput-object v5, v0, LC9/D;->a:Ljava/util/Map;

    .line 317
    .line 318
    move-object v5, v2

    .line 319
    check-cast v5, Ljava/util/Map;

    .line 320
    .line 321
    iput-object v5, v0, LC9/D;->b:Ljava/util/Map;

    .line 322
    .line 323
    iput-object p2, v0, LC9/D;->c:Ljava/lang/Object;

    .line 324
    .line 325
    iput-object p1, v0, LC9/D;->d:Ljava/lang/Object;

    .line 326
    .line 327
    iput-object p0, v0, LC9/D;->e:Ljava/lang/Object;

    .line 328
    .line 329
    const/4 v5, 0x0

    .line 330
    iput-object v5, v0, LC9/D;->f:Ljava/util/Set;

    .line 331
    .line 332
    iput-object v5, v0, LC9/D;->g:Ljava/util/Iterator;

    .line 333
    .line 334
    iput-object v5, v0, LC9/D;->h:Ljava/lang/String;

    .line 335
    .line 336
    iput v3, v0, LC9/D;->k:I

    .line 337
    .line 338
    invoke-static {p3, v0}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object p3

    .line 342
    if-ne p3, v1, :cond_e

    .line 343
    .line 344
    :goto_5
    return-object v1

    .line 345
    :cond_e
    :goto_6
    invoke-interface {v2, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    goto :goto_4

    .line 349
    :cond_f
    return-object v2
.end method
