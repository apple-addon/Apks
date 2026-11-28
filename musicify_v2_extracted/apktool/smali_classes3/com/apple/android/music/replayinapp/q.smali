.class public final Lcom/apple/android/music/replayinapp/q;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Landroid/content/Context;Ljava/io/File;Loi/l;)Lcom/apple/android/music/ui/modal/d1;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "assetFile"

    .line 4
    .line 5
    move-object/from16 v5, p1

    .line 6
    .line 7
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lcom/apple/android/music/common/E0;->a:Lcom/apple/android/music/common/E0;

    .line 11
    .line 12
    new-instance v2, Lcom/apple/android/music/common/actionsheet/V;

    .line 13
    .line 14
    sget-object v3, Lwa/M;->c:Ljava/util/HashSet;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct {v2, v0, v4, v3}, Lcom/apple/android/music/common/actionsheet/V;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/util/HashSet;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v3, v2, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v4, 0x0

    .line 35
    :goto_0
    if-ge v4, v3, :cond_0

    .line 36
    .line 37
    invoke-virtual {v2, v4}, Lcom/apple/android/music/common/actionsheet/V;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    new-instance v7, Lcom/apple/android/music/ui/modal/e1;

    .line 42
    .line 43
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    const-string v9, "getId(...)"

    .line 48
    .line 49
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    const-string v10, "getTitle(...)"

    .line 57
    .line 58
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    const-string v11, "getDescription(...)"

    .line 66
    .line 67
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    const-string v12, "getUrl(...)"

    .line 75
    .line 76
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getIconDrawable()Landroid/graphics/drawable/Drawable;

    .line 80
    .line 81
    .line 82
    move-result-object v12

    .line 83
    move-object/from16 v13, p2

    .line 84
    .line 85
    invoke-direct/range {v7 .. v13}, Lcom/apple/android/music/ui/modal/e1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Loi/l;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    add-int/lit8 v4, v4, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    new-instance v6, Lcom/apple/android/music/ui/modal/c0;

    .line 95
    .line 96
    const v2, 0x7f1408a0

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    const v2, 0x7f06010f

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v2}, Landroid/content/Context;->getColor(I)I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    invoke-static {v2}, LF3/m;->c(I)J

    .line 111
    .line 112
    .line 113
    move-result-wide v9

    .line 114
    const/4 v11, 0x0

    .line 115
    const/4 v12, 0x0

    .line 116
    const/4 v7, 0x0

    .line 117
    const/16 v13, 0x79

    .line 118
    .line 119
    invoke-direct/range {v6 .. v13}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 120
    .line 121
    .line 122
    move-object/from16 v18, v6

    .line 123
    .line 124
    new-instance v2, Lcom/apple/android/music/ui/modal/X;

    .line 125
    .line 126
    sget-object v15, Lm1/k$a;->a:Lm1/k$a$a;

    .line 127
    .line 128
    const/4 v14, 0x0

    .line 129
    const/16 v16, 0x0

    .line 130
    .line 131
    const/4 v3, 0x0

    .line 132
    const/4 v4, 0x0

    .line 133
    const/4 v6, 0x0

    .line 134
    const-wide/16 v7, 0x0

    .line 135
    .line 136
    const/4 v9, 0x0

    .line 137
    const/4 v10, 0x0

    .line 138
    const/4 v12, 0x0

    .line 139
    const/4 v13, 0x0

    .line 140
    const v17, 0xbfffb

    .line 141
    .line 142
    .line 143
    invoke-direct/range {v2 .. v17}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 144
    .line 145
    .line 146
    move-object/from16 v19, v2

    .line 147
    .line 148
    new-instance v2, Lcom/apple/android/music/ui/modal/X;

    .line 149
    .line 150
    const/4 v15, 0x0

    .line 151
    const v17, 0xffffb

    .line 152
    .line 153
    .line 154
    move-object/from16 v5, p1

    .line 155
    .line 156
    invoke-direct/range {v2 .. v17}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 157
    .line 158
    .line 159
    new-instance v3, Lcom/apple/android/music/ui/modal/c0;

    .line 160
    .line 161
    invoke-virtual/range {p1 .. p1}, Ljava/io/File;->length()J

    .line 162
    .line 163
    .line 164
    move-result-wide v4

    .line 165
    invoke-static {v0, v4, v5}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    const v4, 0x7f0603f2

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v4}, Landroid/content/Context;->getColor(I)I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    invoke-static {v0}, LF3/m;->c(I)J

    .line 177
    .line 178
    .line 179
    move-result-wide v6

    .line 180
    const/4 v8, 0x0

    .line 181
    const/4 v9, 0x0

    .line 182
    const/4 v4, 0x0

    .line 183
    const/16 v10, 0x79

    .line 184
    .line 185
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 186
    .line 187
    .line 188
    new-instance v5, Lcom/apple/android/music/ui/modal/b1;

    .line 189
    .line 190
    const/16 v11, 0x10

    .line 191
    .line 192
    const/4 v10, 0x0

    .line 193
    move-object v8, v2

    .line 194
    move-object v9, v3

    .line 195
    move-object/from16 v7, v18

    .line 196
    .line 197
    move-object/from16 v6, v19

    .line 198
    .line 199
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/ui/modal/b1;-><init>(Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 200
    .line 201
    .line 202
    new-instance v0, Lcom/apple/android/music/ui/modal/d1;

    .line 203
    .line 204
    invoke-direct {v0, v5, v1}, Lcom/apple/android/music/ui/modal/d1;-><init>(Lcom/apple/android/music/ui/modal/b1;Ljava/util/ArrayList;)V

    .line 205
    .line 206
    .line 207
    return-object v0
.end method

.method public static b(Lcom/apple/android/music/replayinapp/data/ReplayRoomData;Ljava/lang/String;Lz0/n;)Ljava/lang/String;
    .locals 2

    .line 1
    const v0, -0xff40877

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/data/ReplayRoomData;->getSelectedMonth()Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v1, v0

    .line 16
    :goto_0
    if-nez v1, :cond_3

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/data/ReplayRoomData;->getViewId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object p0, v0

    .line 26
    :goto_1
    if-eqz p0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    sparse-switch v1, :sswitch_data_0

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :sswitch_0
    const-string v1, "achieved-milestones"

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_3

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :sswitch_1
    const-string v1, "achieved-and-in-progress-milestones"

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-nez p0, :cond_3

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :sswitch_2
    const-string v1, "top-song-by-month"

    .line 55
    .line 56
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-nez p0, :cond_3

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :sswitch_3
    const-string v1, "top-artist-by-month"

    .line 64
    .line 65
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-nez p0, :cond_3

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :sswitch_4
    const-string v1, "top-album-by-month"

    .line 73
    .line 74
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-eqz p0, :cond_2

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_2
    :goto_2
    move-object p1, v0

    .line 82
    :cond_3
    :goto_3
    invoke-interface {p2}, Lz0/n;->J()V

    .line 83
    .line 84
    .line 85
    return-object p1

    .line 86
    nop

    .line 87
    :sswitch_data_0
    .sparse-switch
        -0x1ab45160 -> :sswitch_4
        -0xa643f28 -> :sswitch_3
        0x45f194ca -> :sswitch_2
        0x560fc68b -> :sswitch_1
        0x62e432dd -> :sswitch_0
    .end sparse-switch
.end method

.method public static c(Ljava/lang/String;Lz0/n;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x2b74d1d6

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 10
    .line 11
    .line 12
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 13
    .line 14
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lbc/a;

    .line 19
    .line 20
    iget-wide v0, v0, Lbc/a;->z:J

    .line 21
    .line 22
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "toHexString(...)"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x2

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "substring(...)"

    .line 41
    .line 42
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const v1, 0x7f140570

    .line 46
    .line 47
    .line 48
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v1, v0, p1}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const v1, 0x7f1406b6

    .line 57
    .line 58
    .line 59
    invoke-static {p1, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {p0, v1, v0}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    const v0, 0x7f1406b5

    .line 68
    .line 69
    .line 70
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const v1, 0x7f14056f

    .line 75
    .line 76
    .line 77
    invoke-static {p1, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {p0, v0, v1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    const v0, 0x7f140625

    .line 86
    .line 87
    .line 88
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v1, "\\n"

    .line 93
    .line 94
    invoke-static {p0, v1, v0}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-interface {p1}, Lz0/n;->J()V

    .line 99
    .line 100
    .line 101
    return-object p0
.end method

.method public static d(LO4/w;Lcom/apple/android/music/mediaapi/models/MusicSummariesMilestones;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 11

    .line 1
    const-string v0, "navCtrl"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "milestone"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v0, v2

    .line 26
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDateReached()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object v3, v2

    .line 38
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getDarkFlavor()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    if-eqz v4, :cond_2

    .line 55
    .line 56
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    move-object v4, v2

    .line 62
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    if-eqz v5, :cond_3

    .line 73
    .line 74
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getLightFlavor()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    if-eqz v5, :cond_3

    .line 79
    .line 80
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    goto :goto_3

    .line 85
    :cond_3
    move-object v5, v2

    .line 86
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getValue()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    :cond_4
    move-object v6, p2

    .line 101
    move-object v8, p3

    .line 102
    move-object v9, p4

    .line 103
    move-object v10, v2

    .line 104
    move-object v2, v0

    .line 105
    invoke-direct/range {v1 .. v10}, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    new-instance v4, Landroid/os/Bundle;

    .line 109
    .line 110
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string p1, "intent_key_milestones_data"

    .line 114
    .line 115
    invoke-virtual {v4, p1, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 116
    .line 117
    .line 118
    const/4 v5, 0x0

    .line 119
    const/4 v6, 0x0

    .line 120
    const v3, 0x7f0a0941

    .line 121
    .line 122
    .line 123
    const/16 v7, 0xc

    .line 124
    .line 125
    move-object v2, p0

    .line 126
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public static e(Ljava/lang/String;Ljava/util/List;)Ljava/util/ArrayList;
    .locals 6

    .line 1
    const-string v0, "viewId"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, -0x1ab45160

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-eq v0, v1, :cond_2

    .line 15
    .line 16
    const v1, -0xa643f28

    .line 17
    .line 18
    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const v1, 0x45f194ca

    .line 22
    .line 23
    .line 24
    if-eq v0, v1, :cond_0

    .line 25
    .line 26
    goto/16 :goto_3

    .line 27
    .line 28
    :cond_0
    const-string v0, "top-song-by-month"

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_3

    .line 35
    .line 36
    goto/16 :goto_3

    .line 37
    .line 38
    :cond_1
    const-string v0, "top-artist-by-month"

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-nez p0, :cond_3

    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_2
    const-string v0, "top-album-by-month"

    .line 49
    .line 50
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_a

    .line 55
    .line 56
    :cond_3
    if-eqz p1, :cond_4

    .line 57
    .line 58
    check-cast p1, Ljava/lang/Iterable;

    .line 59
    .line 60
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    :cond_4
    new-instance p0, Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 67
    .line 68
    .line 69
    if-eqz v2, :cond_6

    .line 70
    .line 71
    check-cast v2, Ljava/lang/Iterable;

    .line 72
    .line 73
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    :cond_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_6

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    if-eqz v1, :cond_5

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMonths()[Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    if-eqz v1, :cond_5

    .line 100
    .line 101
    array-length v2, v1

    .line 102
    const/4 v3, 0x0

    .line 103
    :goto_0
    if-ge v3, v2, :cond_5

    .line 104
    .line 105
    aget-object v4, v1, v3

    .line 106
    .line 107
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->shallowCopy()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-virtual {p0, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    add-int/lit8 v3, v3, 0x1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_6
    invoke-virtual {p0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_7

    .line 138
    .line 139
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Ljava/util/Map$Entry;

    .line 144
    .line 145
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 150
    .line 151
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Ljava/lang/Integer;

    .line 156
    .line 157
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setAssociatedMonth(Ljava/lang/Integer;)V

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_7
    new-instance p1, Ljava/util/TreeMap;

    .line 162
    .line 163
    invoke-direct {p1, p0}, Ljava/util/TreeMap;-><init>(Ljava/util/Map;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    const-string p1, "<get-values>(...)"

    .line 171
    .line 172
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    check-cast p0, Ljava/lang/Iterable;

    .line 176
    .line 177
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    check-cast p0, Ljava/lang/Iterable;

    .line 182
    .line 183
    new-instance p1, Ljava/util/ArrayList;

    .line 184
    .line 185
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    :cond_8
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_9

    .line 197
    .line 198
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    move-object v1, v0

    .line 203
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 204
    .line 205
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    if-eqz v1, :cond_8

    .line 210
    .line 211
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_9
    return-object p1

    .line 216
    :cond_a
    :goto_3
    if-eqz p1, :cond_e

    .line 217
    .line 218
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
    :cond_b
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_d

    .line 234
    .line 235
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    move-object v1, v0

    .line 240
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 241
    .line 242
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 243
    .line 244
    if-eqz v2, :cond_c

    .line 245
    .line 246
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 247
    .line 248
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    if-eqz v1, :cond_b

    .line 257
    .line 258
    :cond_c
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_d
    return-object p0

    .line 263
    :cond_e
    return-object v2
.end method
