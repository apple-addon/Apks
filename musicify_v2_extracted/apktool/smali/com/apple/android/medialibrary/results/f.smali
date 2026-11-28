.class public final Lcom/apple/android/medialibrary/results/f;
.super Lcom/apple/android/medialibrary/results/l;
.source "MusicApp"


# direct methods
.method public static o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/f;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/results/f;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ENTITIES:Lcom/apple/android/medialibrary/results/l$a;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x80

    .line 10
    .line 11
    :goto_0
    invoke-direct {v0, v1, p0, p1, p2}, Lcom/apple/android/medialibrary/results/l;-><init>(Lcom/apple/android/medialibrary/results/l$a;Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public final declared-synchronized a(I)LB6/f;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_b

    .line 8
    .line 9
    :try_start_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->m()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemAtIdx(I)Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;

    .line 18
    .line 19
    .line 20
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 21
    if-eqz p1, :cond_9

    .line 22
    .line 23
    :try_start_2
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_9

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->type()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ITEM:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-ne v0, v2, :cond_0

    .line 44
    .line 45
    invoke-static {p1}, LB6/i;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/i;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object v1, p1

    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :catch_0
    move-exception v0

    .line 56
    goto/16 :goto_2

    .line 57
    .line 58
    :cond_0
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ALBUM:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-ne v0, v2, :cond_1

    .line 65
    .line 66
    invoke-static {p1}, LB6/b;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/b;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    goto/16 :goto_0

    .line 71
    .line 72
    :cond_1
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_PLAYLIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 73
    .line 74
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-ne v0, v2, :cond_2

    .line 79
    .line 80
    invoke-static {p1}, LB6/k;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/k;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ARTIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 86
    .line 87
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-ne v0, v2, :cond_3

    .line 92
    .line 93
    const/4 v0, 0x0

    .line 94
    invoke-static {p1, v0}, LB6/c;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;Z)LB6/c;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    goto :goto_0

    .line 99
    :cond_3
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ITEM_ARTIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 100
    .line 101
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-ne v0, v2, :cond_4

    .line 106
    .line 107
    const/4 v0, 0x1

    .line 108
    invoke-static {p1, v0}, LB6/c;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;Z)LB6/c;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    goto :goto_0

    .line 113
    :cond_4
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_COMPOSER:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-ne v0, v2, :cond_5

    .line 120
    .line 121
    invoke-static {p1}, LB6/e;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/e;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    goto :goto_0

    .line 126
    :cond_5
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_GENRE:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 127
    .line 128
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-ne v0, v2, :cond_6

    .line 133
    .line 134
    invoke-static {p1}, LB6/g;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/g;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    goto :goto_0

    .line 139
    :cond_6
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_PERSON:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 140
    .line 141
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-ne v0, v2, :cond_7

    .line 146
    .line 147
    new-instance v0, LB6/j;

    .line 148
    .line 149
    invoke-direct {v0, p1}, LB6/j;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)V

    .line 150
    .line 151
    .line 152
    move-object v1, v0

    .line 153
    goto :goto_0

    .line 154
    :cond_7
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_REACTION:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 155
    .line 156
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    if-ne v0, v2, :cond_8

    .line 161
    .line 162
    invoke-static {p1}, LB6/l;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/l;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    goto :goto_0

    .line 167
    :cond_8
    sget-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_COLLABORATOR:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 168
    .line 169
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-ne v0, v2, :cond_9

    .line 174
    .line 175
    invoke-static {p1}, LB6/d;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/d;

    .line 176
    .line 177
    .line 178
    move-result-object v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 179
    :cond_9
    :goto_0
    if-eqz p1, :cond_b

    .line 180
    .line 181
    :goto_1
    :try_start_3
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 182
    .line 183
    .line 184
    goto :goto_4

    .line 185
    :catchall_1
    move-exception p1

    .line 186
    goto :goto_5

    .line 187
    :catchall_2
    move-exception v0

    .line 188
    goto :goto_3

    .line 189
    :catch_1
    move-exception v0

    .line 190
    move-object p1, v1

    .line 191
    :goto_2
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 192
    .line 193
    .line 194
    if-eqz p1, :cond_b

    .line 195
    .line 196
    goto :goto_1

    .line 197
    :goto_3
    if-eqz v1, :cond_a

    .line 198
    .line 199
    :try_start_5
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 200
    .line 201
    .line 202
    :cond_a
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 203
    :cond_b
    :goto_4
    monitor-exit p0

    .line 204
    return-object v1

    .line 205
    :goto_5
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 206
    throw p1
.end method

.method public final declared-synchronized getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_f

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/l;->d:Lcom/apple/android/medialibrary/results/m;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/apple/android/medialibrary/results/m;->b(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    .line 16
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto/16 :goto_6

    .line 20
    .line 21
    :cond_0
    move-object v0, v1

    .line 22
    :goto_0
    if-nez v0, :cond_d

    .line 23
    .line 24
    :try_start_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->m()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_c

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-eqz v3, :cond_c

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->getItemAtIdx(I)Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_c

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_c

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->type()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ITEM:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 61
    .line 62
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-ne v2, v3, :cond_1

    .line 67
    .line 68
    invoke-static {v1}, LC6/a;->g(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/BasePlaybackItem;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto/16 :goto_1

    .line 73
    .line 74
    :catchall_1
    move-exception p1

    .line 75
    goto/16 :goto_4

    .line 76
    .line 77
    :catch_0
    move-exception p1

    .line 78
    goto/16 :goto_3

    .line 79
    .line 80
    :cond_1
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ALBUM:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 81
    .line 82
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-ne v2, v3, :cond_3

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    const/16 v3, 0xca

    .line 93
    .line 94
    invoke-virtual {v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    const/16 v3, 0x200

    .line 99
    .line 100
    if-ne v2, v3, :cond_2

    .line 101
    .line 102
    invoke-static {v1}, LC6/a;->k(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/TvSeason;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    goto/16 :goto_1

    .line 107
    .line 108
    :cond_2
    invoke-static {v1}, LC6/a;->b(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Album;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    goto/16 :goto_1

    .line 113
    .line 114
    :cond_3
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_PLAYLIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 115
    .line 116
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    if-ne v2, v3, :cond_4

    .line 121
    .line 122
    invoke-static {v1}, LC6/a;->i(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Playlist;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    goto :goto_1

    .line 127
    :cond_4
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ARTIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 128
    .line 129
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-ne v2, v3, :cond_5

    .line 134
    .line 135
    invoke-static {v1}, LC6/a;->c(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    goto :goto_1

    .line 140
    :cond_5
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ITEM_ARTIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 141
    .line 142
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    if-ne v2, v3, :cond_6

    .line 147
    .line 148
    invoke-static {v1}, LC6/a;->l(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Show;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    goto :goto_1

    .line 153
    :cond_6
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_COMPOSER:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 154
    .line 155
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-ne v2, v3, :cond_7

    .line 160
    .line 161
    invoke-static {v1}, LC6/a;->e(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Composer;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    goto :goto_1

    .line 166
    :cond_7
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_GENRE:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 167
    .line 168
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    if-ne v2, v3, :cond_8

    .line 173
    .line 174
    invoke-static {v1}, LC6/a;->f(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Genre;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    goto :goto_1

    .line 179
    :cond_8
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_PERSON:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 180
    .line 181
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    if-ne v2, v3, :cond_9

    .line 186
    .line 187
    invoke-static {v1}, LC6/a;->h(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/SocialProfile;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    goto :goto_1

    .line 192
    :cond_9
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_REACTION:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 193
    .line 194
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 195
    .line 196
    .line 197
    move-result v3

    .line 198
    if-ne v2, v3, :cond_a

    .line 199
    .line 200
    invoke-static {v1}, LC6/a;->j(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Reaction;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    goto :goto_1

    .line 205
    :cond_a
    sget-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_COLLABORATOR:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 206
    .line 207
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->a()I

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    if-ne v2, v3, :cond_b

    .line 212
    .line 213
    invoke-static {v1}, LC6/a;->d(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)Lcom/apple/android/music/model/Collaborator;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    :cond_b
    :goto_1
    iget-object v2, p0, Lcom/apple/android/medialibrary/results/l;->d:Lcom/apple/android/medialibrary/results/m;

    .line 218
    .line 219
    if-eqz v2, :cond_c

    .line 220
    .line 221
    if-eqz v0, :cond_c

    .line 222
    .line 223
    invoke-virtual {v2, p1, v0}, Lcom/apple/android/medialibrary/results/m;->a(ILcom/apple/android/music/model/CollectionItemView;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 224
    .line 225
    .line 226
    :cond_c
    if-eqz v1, :cond_d

    .line 227
    .line 228
    :goto_2
    :try_start_2
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 229
    .line 230
    .line 231
    :cond_d
    move-object v1, v0

    .line 232
    goto :goto_5

    .line 233
    :goto_3
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 234
    .line 235
    .line 236
    if-eqz v1, :cond_d

    .line 237
    .line 238
    goto :goto_2

    .line 239
    :goto_4
    if-eqz v1, :cond_e

    .line 240
    .line 241
    :try_start_4
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 242
    .line 243
    .line 244
    :cond_e
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 245
    :cond_f
    :goto_5
    monitor-exit p0

    .line 246
    return-object v1

    .line 247
    :goto_6
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 248
    throw p1
.end method
