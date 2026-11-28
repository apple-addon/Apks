.class public final Lcom/apple/android/music/common/actionsheet/s;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IIII)I
    .locals 7

    .line 1
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, Lja/Y;->C:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    sget-object v4, Lja/Y;->B:LO2/e$a;

    .line 21
    .line 22
    invoke-virtual {v1, v4, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/Number;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-static {}, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->values()[Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-ltz v1, :cond_0

    .line 37
    .line 38
    array-length v4, v3

    .line 39
    if-ge v1, v4, :cond_0

    .line 40
    .line 41
    aget-object v2, v3, v1

    .line 42
    .line 43
    :cond_0
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v4, 0x1

    .line 47
    if-ne v2, v1, :cond_1

    .line 48
    .line 49
    move v1, v4

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    move v1, v3

    .line 52
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sget-object v2, Lja/Y;->E:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    sget-object v6, Lja/Y;->D:LO2/e$a;

    .line 70
    .line 71
    invoke-virtual {v0, v6, v5}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Ljava/lang/Number;

    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-static {}, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->values()[Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    if-ltz v0, :cond_2

    .line 86
    .line 87
    array-length v6, v5

    .line 88
    if-ge v0, v6, :cond_2

    .line 89
    .line 90
    aget-object v2, v5, v0

    .line 91
    .line 92
    :cond_2
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->AddToFavoritesBehaviorAddToLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 93
    .line 94
    if-ne v2, v0, :cond_3

    .line 95
    .line 96
    move v3, v4

    .line 97
    :cond_3
    if-eqz v1, :cond_4

    .line 98
    .line 99
    if-eqz v3, :cond_4

    .line 100
    .line 101
    return p3

    .line 102
    :cond_4
    if-eqz v3, :cond_5

    .line 103
    .line 104
    return p2

    .line 105
    :cond_5
    if-eqz v1, :cond_6

    .line 106
    .line 107
    return p1

    .line 108
    :cond_6
    return p0
.end method

.method public static b(Lcom/apple/android/music/model/BaseContentItem;III)I
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    return p2

    .line 21
    :cond_1
    return p3
.end method

.method public static c(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)Ljava/lang/String;
    .locals 11

    .line 1
    const/16 v0, 0x2a

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    const/16 v2, 0x1e

    .line 6
    .line 7
    const/16 v3, 0x1b

    .line 8
    .line 9
    const/16 v4, 0xe

    .line 10
    .line 11
    const/4 v5, 0x5

    .line 12
    const/4 v6, 0x4

    .line 13
    const/4 v7, 0x3

    .line 14
    const/4 v8, 0x2

    .line 15
    const/4 v9, 0x1

    .line 16
    if-eqz p2, :cond_7

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    const v10, 0x7f14041e

    .line 23
    .line 24
    .line 25
    if-eq p2, v9, :cond_6

    .line 26
    .line 27
    if-eq p2, v8, :cond_5

    .line 28
    .line 29
    if-eq p2, v7, :cond_4

    .line 30
    .line 31
    if-eq p2, v6, :cond_3

    .line 32
    .line 33
    if-eq p2, v5, :cond_4

    .line 34
    .line 35
    if-eq p2, v4, :cond_5

    .line 36
    .line 37
    if-eq p2, v3, :cond_2

    .line 38
    .line 39
    if-eq p2, v2, :cond_1

    .line 40
    .line 41
    if-eq p2, v1, :cond_0

    .line 42
    .line 43
    if-eq p2, v0, :cond_6

    .line 44
    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :cond_0
    const v10, 0x7f140424

    .line 48
    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_1
    const v10, 0x7f140423

    .line 53
    .line 54
    .line 55
    goto/16 :goto_0

    .line 56
    .line 57
    :cond_2
    const v10, 0x7f140422

    .line 58
    .line 59
    .line 60
    goto/16 :goto_0

    .line 61
    .line 62
    :cond_3
    const p2, 0x7f14041c

    .line 63
    .line 64
    .line 65
    const v0, 0x7f14041b

    .line 66
    .line 67
    .line 68
    const v1, 0x7f14041a

    .line 69
    .line 70
    .line 71
    invoke-static {p1, v0, v1, p2}, Lcom/apple/android/music/common/actionsheet/s;->b(Lcom/apple/android/music/model/BaseContentItem;III)I

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    goto/16 :goto_0

    .line 76
    .line 77
    :cond_4
    const p1, 0x7f140416

    .line 78
    .line 79
    .line 80
    const p2, 0x7f140419

    .line 81
    .line 82
    .line 83
    const v0, 0x7f140417

    .line 84
    .line 85
    .line 86
    const v1, 0x7f140418

    .line 87
    .line 88
    .line 89
    invoke-static {p1, p2, v0, v1}, Lcom/apple/android/music/common/actionsheet/s;->a(IIII)I

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    goto/16 :goto_0

    .line 94
    .line 95
    :cond_5
    const v10, 0x7f140426

    .line 96
    .line 97
    .line 98
    goto/16 :goto_0

    .line 99
    .line 100
    :cond_6
    const p1, 0x7f140420

    .line 101
    .line 102
    .line 103
    const p2, 0x7f140421

    .line 104
    .line 105
    .line 106
    const v0, 0x7f14041f

    .line 107
    .line 108
    .line 109
    invoke-static {v10, p2, v0, p1}, Lcom/apple/android/music/common/actionsheet/s;->a(IIII)I

    .line 110
    .line 111
    .line 112
    move-result v10

    .line 113
    goto :goto_0

    .line 114
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    const v10, 0x7f140428

    .line 119
    .line 120
    .line 121
    if-eq p2, v9, :cond_e

    .line 122
    .line 123
    if-eq p2, v8, :cond_d

    .line 124
    .line 125
    if-eq p2, v7, :cond_c

    .line 126
    .line 127
    if-eq p2, v6, :cond_b

    .line 128
    .line 129
    if-eq p2, v5, :cond_c

    .line 130
    .line 131
    if-eq p2, v4, :cond_d

    .line 132
    .line 133
    if-eq p2, v3, :cond_a

    .line 134
    .line 135
    if-eq p2, v2, :cond_9

    .line 136
    .line 137
    if-eq p2, v1, :cond_8

    .line 138
    .line 139
    if-eq p2, v0, :cond_e

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_8
    const v10, 0x7f14042e

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_9
    const v10, 0x7f14042d

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_a
    const v10, 0x7f14042c

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_b
    const p2, 0x7f140438

    .line 155
    .line 156
    .line 157
    const v0, 0x7f140412

    .line 158
    .line 159
    .line 160
    const v1, 0x7f140410

    .line 161
    .line 162
    .line 163
    invoke-static {p1, v0, v1, p2}, Lcom/apple/android/music/common/actionsheet/s;->b(Lcom/apple/android/music/model/BaseContentItem;III)I

    .line 164
    .line 165
    .line 166
    move-result v10

    .line 167
    goto :goto_0

    .line 168
    :cond_c
    const p1, 0x7f140434

    .line 169
    .line 170
    .line 171
    const p2, 0x7f140437

    .line 172
    .line 173
    .line 174
    const v0, 0x7f140435

    .line 175
    .line 176
    .line 177
    const v1, 0x7f140436

    .line 178
    .line 179
    .line 180
    invoke-static {p1, p2, v0, v1}, Lcom/apple/android/music/common/actionsheet/s;->a(IIII)I

    .line 181
    .line 182
    .line 183
    move-result v10

    .line 184
    goto :goto_0

    .line 185
    :cond_d
    const v10, 0x7f14042f

    .line 186
    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_e
    const p1, 0x7f14042a

    .line 190
    .line 191
    .line 192
    const p2, 0x7f14042b

    .line 193
    .line 194
    .line 195
    const v0, 0x7f140429

    .line 196
    .line 197
    .line 198
    invoke-static {v10, p2, v0, p1}, Lcom/apple/android/music/common/actionsheet/s;->a(IIII)I

    .line 199
    .line 200
    .line 201
    move-result v10

    .line 202
    :goto_0
    invoke-virtual {p0, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    const-string p1, "getString(...)"

    .line 207
    .line 208
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    return-object p0
.end method

.method public static final d(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/common/actionsheet/J;)V
    .locals 6

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, -0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz p1, :cond_3

    .line 9
    .line 10
    const-wide/16 v2, -0x1

    .line 11
    .line 12
    iget-wide v4, p1, Lcom/apple/android/music/common/actionsheet/J;->b:J

    .line 13
    .line 14
    cmp-long v2, v4, v2

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-static {p0}, LF9/o;->s(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 28
    .line 29
    .line 30
    iput-boolean v1, v0, LD9/q;->c:Z

    .line 31
    .line 32
    iget p0, p1, Lcom/apple/android/music/common/actionsheet/J;->e:I

    .line 33
    .line 34
    iput p0, v0, LD9/q;->f:I

    .line 35
    .line 36
    invoke-virtual {v0}, LD9/e;->d()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-static {p0}, LF9/o;->s(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    new-instance p1, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;

    .line 48
    .line 49
    invoke-direct {p1, p0}, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 50
    .line 51
    .line 52
    iput-boolean v1, p1, LD9/q;->c:Z

    .line 53
    .line 54
    iput v0, p1, LD9/q;->f:I

    .line 55
    .line 56
    invoke-virtual {p1}, LD9/e;->d()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    invoke-static {p0}, LF9/o;->s(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_4

    .line 65
    .line 66
    :goto_0
    return-void

    .line 67
    :cond_4
    new-instance p1, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;

    .line 68
    .line 69
    invoke-direct {p1, p0}, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 70
    .line 71
    .line 72
    iput-boolean v1, p1, LD9/q;->c:Z

    .line 73
    .line 74
    iput v0, p1, LD9/q;->f:I

    .line 75
    .line 76
    invoke-virtual {p1}, LD9/e;->d()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public static final e(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ZLcom/apple/android/music/common/actionsheet/J;ZZ)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    const-string v5, "activity"

    .line 12
    .line 13
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v5, "item"

    .line 17
    .line 18
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of v5, v1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 22
    .line 23
    const/4 v7, 0x1

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    move-object v8, v1

    .line 27
    check-cast v8, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 28
    .line 29
    invoke-virtual {v8}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFavoritesPlaylist()Z

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    if-eqz v8, :cond_0

    .line 34
    .line 35
    move v8, v7

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v8, 0x0

    .line 38
    :goto_0
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    if-eqz v9, :cond_1

    .line 43
    .line 44
    if-nez p5, :cond_1

    .line 45
    .line 46
    move v9, v7

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const/4 v9, 0x0

    .line 49
    :goto_1
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 50
    .line 51
    .line 52
    move-result v10

    .line 53
    if-nez v10, :cond_2

    .line 54
    .line 55
    if-eqz v8, :cond_4

    .line 56
    .line 57
    :cond_2
    sget-object v10, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 58
    .line 59
    sget-object v11, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 60
    .line 61
    if-ne v10, v11, :cond_4

    .line 62
    .line 63
    sget-object v1, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 64
    .line 65
    sget-object v2, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 66
    .line 67
    if-ne v1, v2, :cond_3

    .line 68
    .line 69
    const v1, 0x7f140700

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    const v1, 0x7f1406fe

    .line 74
    .line 75
    .line 76
    :goto_2
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 77
    .line 78
    invoke-direct {v2}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 79
    .line 80
    .line 81
    const v3, 0x7f140702

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    iput-object v3, v2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iput-object v1, v2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_4
    const v10, 0x7f14087a

    .line 101
    .line 102
    .line 103
    const v11, 0x7f140295

    .line 104
    .line 105
    .line 106
    const/4 v12, 0x0

    .line 107
    if-eqz v8, :cond_6

    .line 108
    .line 109
    new-instance v3, Ljava/util/ArrayList;

    .line 110
    .line 111
    const/4 v4, 0x2

    .line 112
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 113
    .line 114
    .line 115
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 116
    .line 117
    invoke-virtual {v0, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    new-instance v6, Lcom/apple/android/music/common/actionsheet/r;

    .line 122
    .line 123
    invoke-direct {v6, v0, v1, v2}, Lcom/apple/android/music/common/actionsheet/r;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 124
    .line 125
    .line 126
    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 133
    .line 134
    invoke-virtual {v0, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-direct {v1, v2, v12}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v3, v1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    const v2, 0x7f140878

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 153
    .line 154
    iput-object v3, v1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 155
    .line 156
    iput-boolean v7, v1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 157
    .line 158
    sget-object v2, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 159
    .line 160
    if-eqz v2, :cond_5

    .line 161
    .line 162
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 163
    .line 164
    :cond_5
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :cond_6
    new-instance v8, Ljava/util/ArrayList;

    .line 169
    .line 170
    const/4 v13, 0x3

    .line 171
    invoke-direct {v8, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 172
    .line 173
    .line 174
    sget-object v14, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 175
    .line 176
    const/16 v15, 0x2a

    .line 177
    .line 178
    const/4 v6, 0x5

    .line 179
    const-string v12, "getString(...)"

    .line 180
    .line 181
    const v11, 0x7f060435

    .line 182
    .line 183
    .line 184
    if-eqz v9, :cond_e

    .line 185
    .line 186
    invoke-static {v0, v1, v9}, Lcom/apple/android/music/common/actionsheet/s;->c(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    sget-object v14, Lcom/apple/android/music/commerce/fragments/b$e;->VERTICAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 191
    .line 192
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 193
    .line 194
    .line 195
    move-result v10

    .line 196
    if-eq v10, v13, :cond_8

    .line 197
    .line 198
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 199
    .line 200
    .line 201
    move-result v10

    .line 202
    if-ne v10, v6, :cond_7

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_7
    const/4 v6, 0x0

    .line 206
    goto :goto_4

    .line 207
    :cond_8
    :goto_3
    move v6, v7

    .line 208
    :goto_4
    const v10, 0x7f140877

    .line 209
    .line 210
    .line 211
    if-nez v6, :cond_d

    .line 212
    .line 213
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    if-eq v6, v7, :cond_d

    .line 218
    .line 219
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    if-ne v6, v15, :cond_9

    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_9
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 227
    .line 228
    .line 229
    move-result v6

    .line 230
    const/4 v13, 0x4

    .line 231
    const v15, 0x7f140876

    .line 232
    .line 233
    .line 234
    if-ne v6, v13, :cond_b

    .line 235
    .line 236
    if-eqz v5, :cond_a

    .line 237
    .line 238
    move-object v5, v1

    .line 239
    check-cast v5, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 240
    .line 241
    invoke-virtual {v5}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    if-eqz v5, :cond_a

    .line 246
    .line 247
    goto :goto_6

    .line 248
    :cond_a
    :goto_5
    move v10, v15

    .line 249
    goto :goto_6

    .line 250
    :cond_b
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    const/16 v6, 0x21

    .line 255
    .line 256
    if-ne v5, v6, :cond_c

    .line 257
    .line 258
    goto :goto_5

    .line 259
    :cond_c
    const v10, 0x7f14087a

    .line 260
    .line 261
    .line 262
    :cond_d
    :goto_6
    invoke-virtual {v0, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    invoke-static {v5, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    new-instance v6, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 270
    .line 271
    new-instance v10, Lcom/apple/android/music/common/actionsheet/o;

    .line 272
    .line 273
    invoke-direct {v10, v0, v1, v2}, Lcom/apple/android/music/common/actionsheet/o;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 274
    .line 275
    .line 276
    invoke-direct {v6, v5, v10}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0, v11}, Landroid/content/Context;->getColor(I)I

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    iput-object v2, v6, Lcom/apple/android/music/commerce/fragments/b$d;->c:Ljava/lang/Integer;

    .line 288
    .line 289
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 293
    .line 294
    const v5, 0x7f140433

    .line 295
    .line 296
    .line 297
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    new-instance v6, Lcom/apple/android/music/common/actionsheet/p;

    .line 302
    .line 303
    invoke-direct {v6, v3, v0, v1, v4}, Lcom/apple/android/music/common/actionsheet/p;-><init>(Lcom/apple/android/music/common/actionsheet/J;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 304
    .line 305
    .line 306
    invoke-direct {v2, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 307
    .line 308
    .line 309
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 310
    .line 311
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    invoke-virtual {v1, v11}, Landroid/content/Context;->getColor(I)I

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    iput-object v1, v2, Lcom/apple/android/music/commerce/fragments/b$d;->c:Ljava/lang/Integer;

    .line 324
    .line 325
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 329
    .line 330
    const v2, 0x7f140295

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    const/4 v3, 0x0

    .line 338
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    const/4 v12, 0x0

    .line 345
    goto/16 :goto_c

    .line 346
    .line 347
    :cond_e
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 348
    .line 349
    .line 350
    move-result v2

    .line 351
    if-eq v2, v7, :cond_10

    .line 352
    .line 353
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 354
    .line 355
    .line 356
    move-result v2

    .line 357
    if-ne v2, v15, :cond_f

    .line 358
    .line 359
    goto :goto_7

    .line 360
    :cond_f
    const/4 v2, 0x0

    .line 361
    goto :goto_8

    .line 362
    :cond_10
    :goto_7
    move v2, v7

    .line 363
    :goto_8
    if-eqz v5, :cond_11

    .line 364
    .line 365
    move-object v5, v1

    .line 366
    check-cast v5, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 367
    .line 368
    invoke-virtual {v5}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    if-eqz v5, :cond_11

    .line 373
    .line 374
    move/from16 v16, v7

    .line 375
    .line 376
    goto :goto_9

    .line 377
    :cond_11
    const/16 v16, 0x0

    .line 378
    .line 379
    :goto_9
    const v5, 0x7f140430

    .line 380
    .line 381
    .line 382
    if-eqz v16, :cond_12

    .line 383
    .line 384
    const v2, 0x7f140411

    .line 385
    .line 386
    .line 387
    const v6, 0x7f140413

    .line 388
    .line 389
    .line 390
    invoke-static {v1, v6, v2, v5}, Lcom/apple/android/music/common/actionsheet/s;->b(Lcom/apple/android/music/model/BaseContentItem;III)I

    .line 391
    .line 392
    .line 393
    move-result v2

    .line 394
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v2

    .line 398
    invoke-static {v2, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    goto :goto_b

    .line 402
    :cond_12
    if-eqz v2, :cond_14

    .line 403
    .line 404
    :cond_13
    :goto_a
    const/4 v2, 0x0

    .line 405
    goto :goto_b

    .line 406
    :cond_14
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    if-eq v2, v13, :cond_13

    .line 411
    .line 412
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    if-ne v2, v6, :cond_15

    .line 417
    .line 418
    goto :goto_a

    .line 419
    :cond_15
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    :goto_b
    invoke-static {v0, v1, v9}, Lcom/apple/android/music/common/actionsheet/s;->c(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v9

    .line 427
    new-instance v5, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 428
    .line 429
    const v6, 0x7f140295

    .line 430
    .line 431
    .line 432
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v6

    .line 436
    const/4 v10, 0x0

    .line 437
    invoke-direct {v5, v6, v10}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 438
    .line 439
    .line 440
    new-instance v6, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 441
    .line 442
    const v10, 0x7f140433

    .line 443
    .line 444
    .line 445
    invoke-virtual {v0, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v10

    .line 449
    new-instance v12, Lcom/apple/android/music/common/actionsheet/q;

    .line 450
    .line 451
    invoke-direct {v12, v3, v0, v1, v4}, Lcom/apple/android/music/common/actionsheet/q;-><init>(Lcom/apple/android/music/common/actionsheet/J;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 452
    .line 453
    .line 454
    invoke-direct {v6, v10, v12}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 455
    .line 456
    .line 457
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 458
    .line 459
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-virtual {v1, v11}, Landroid/content/Context;->getColor(I)I

    .line 464
    .line 465
    .line 466
    move-result v1

    .line 467
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    iput-object v1, v6, Lcom/apple/android/music/commerce/fragments/b$d;->c:Ljava/lang/Integer;

    .line 472
    .line 473
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-object v12, v2

    .line 480
    :goto_c
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 481
    .line 482
    invoke-direct {v1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 483
    .line 484
    .line 485
    iput-object v12, v1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 486
    .line 487
    iput-object v9, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 488
    .line 489
    iput-object v8, v1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 490
    .line 491
    iput-boolean v7, v1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 492
    .line 493
    if-eqz v14, :cond_16

    .line 494
    .line 495
    iput-object v14, v1, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 496
    .line 497
    :cond_16
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 498
    .line 499
    .line 500
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ZZI)V
    .locals 6

    .line 1
    and-int/lit8 p4, p4, 0x10

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    move v4, p3

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move v2, p2

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/common/actionsheet/s;->e(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ZLcom/apple/android/music/common/actionsheet/J;ZZ)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final g(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZ)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object p1, v1

    .line 11
    :goto_0
    instance-of v2, p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    move-object v1, p1

    .line 16
    check-cast v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 17
    .line 18
    :cond_1
    if-eqz p0, :cond_3

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const/16 p1, 0x20

    .line 24
    .line 25
    invoke-static {p0, v1, p2, p3, p1}, Lcom/apple/android/music/common/actionsheet/s;->f(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ZZI)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_3
    :goto_1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    return v0
.end method
