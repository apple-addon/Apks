.class public final Lׅ/do0;
.super Lׅ/nc;
.source "_"


# direct methods
.method public static P(Landroid/database/sqlite/SQLiteDatabase;Lׅ/bo0;Z)V
    .locals 5

    .line 1
    iget-object v0, p1, Lׅ/bo0;->B:Lׅ/ie1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/je1;->l()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "has_lyrics_tag"

    .line 8
    .line 9
    invoke-static {v1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/16 v2, 0x8

    .line 14
    .line 15
    new-array v2, v2, [Ljava/lang/CharSequence;

    .line 16
    .line 17
    const-string v3, "UPDATE"

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    aput-object v3, v2, v4

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    aput-object v0, v2, v3

    .line 24
    .line 25
    const-string v0, "SET"

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    aput-object v0, v2, v3

    .line 29
    .line 30
    const/4 v0, 0x3

    .line 31
    aput-object v1, v2, v0

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    const-string v1, "=?"

    .line 35
    .line 36
    aput-object v1, v2, v0

    .line 37
    .line 38
    const-string v0, "WHERE"

    .line 39
    .line 40
    const/4 v3, 0x5

    .line 41
    aput-object v0, v2, v3

    .line 42
    .line 43
    const-string v0, "_id"

    .line 44
    .line 45
    const/4 v3, 0x6

    .line 46
    aput-object v0, v2, v3

    .line 47
    .line 48
    const/4 v0, 0x7

    .line 49
    aput-object v1, v2, v0

    .line 50
    .line 51
    invoke-static {v2}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz p2, :cond_0

    .line 56
    .line 57
    const-string p2, "1"

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const-string p2, "0"

    .line 61
    .line 62
    :goto_0
    iget-wide v1, p1, Lׅ/bo0;->В:J

    .line 63
    .line 64
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    filled-new-array {p2, p1}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0, v0, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public static Н(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;Z)Lׅ/rn0;
    .locals 7

    .line 1
    sget-object v0, Lׅ/ya0;->В:Lׅ/ya0;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    const-string v2, "LyricsChain2"

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    sget-object p3, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object p3, Lׅ/sk;->В:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    :goto_0
    :try_start_0
    new-instance v3, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v4, Ljava/io/BufferedReader;

    .line 20
    .line 21
    new-instance v5, Lׅ/o42;

    .line 22
    .line 23
    invoke-virtual {p1, p0, p2}, Lׅ/gk1;->О(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-direct {v5, p0, p3}, Lׅ/o42;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 28
    .line 29
    .line 30
    const/16 p0, 0x4000

    .line 31
    .line 32
    invoke-direct {v4, v5, p0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    const/4 p1, 0x0

    .line 37
    :goto_1
    :try_start_1
    invoke-virtual {v4}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    if-nez p3, :cond_1

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    const/16 v6, 0x3e8

    .line 49
    .line 50
    if-le v5, v6, :cond_2

    .line 51
    .line 52
    :try_start_2
    invoke-virtual {v4}, Ljava/io/BufferedReader;->close()V

    .line 53
    .line 54
    .line 55
    return-object v0

    .line 56
    :catch_0
    move-exception p0

    .line 57
    goto :goto_4

    .line 58
    :catch_1
    move-exception p0

    .line 59
    goto :goto_5

    .line 60
    :catch_2
    move-exception p0

    .line 61
    goto :goto_6

    .line 62
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 63
    .line 64
    const/16 v5, 0x7d0

    .line 65
    .line 66
    if-lt p1, v5, :cond_5

    .line 67
    .line 68
    :goto_2
    invoke-virtual {v4}, Ljava/io/BufferedReader;->close()V

    .line 69
    .line 70
    .line 71
    :goto_3
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-lez p1, :cond_3

    .line 76
    .line 77
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->p(Ljava/util/List;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Lׅ/ko0;

    .line 82
    .line 83
    iget-object p1, p1, Lׅ/ko0;->B:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_3

    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    add-int/lit8 p1, p1, -0x1

    .line 96
    .line 97
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_3
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    const/4 p3, 0x4

    .line 106
    if-le p1, p3, :cond_4

    .line 107
    .line 108
    new-instance p1, Lׅ/pn0;

    .line 109
    .line 110
    new-instance p3, Lׅ/vo0;

    .line 111
    .line 112
    invoke-direct {p3, p2}, Lׅ/vo0;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    new-instance p2, Lׅ/yn0;

    .line 116
    .line 117
    invoke-direct {p2, v3, p0, p3}, Lׅ/yn0;-><init>(Ljava/util/ArrayList;ZLׅ/yo0;)V

    .line 118
    .line 119
    .line 120
    invoke-direct {p1, p2}, Lׅ/pn0;-><init>(Lׅ/yn0;)V
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 121
    .line 122
    .line 123
    return-object p1

    .line 124
    :cond_4
    return-object v0

    .line 125
    :cond_5
    :try_start_3
    new-instance v5, Lׅ/ko0;

    .line 126
    .line 127
    invoke-static {p3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p3

    .line 135
    const/4 v6, -0x1

    .line 136
    invoke-direct {v5, v6, p3}, Lׅ/ko0;-><init>(ILjava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :catchall_0
    move-exception p0

    .line 144
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 145
    :catchall_1
    move-exception p1

    .line 146
    :try_start_5
    invoke-static {v4, p0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 147
    .line 148
    .line 149
    throw p1
    :try_end_5
    .catch Ljava/lang/SecurityException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 150
    :goto_4
    invoke-static {v2, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 151
    .line 152
    .line 153
    new-instance p1, Lׅ/qn0;

    .line 154
    .line 155
    invoke-direct {p1, p0}, Lׅ/qn0;-><init>(Ljava/lang/Exception;)V

    .line 156
    .line 157
    .line 158
    return-object p1

    .line 159
    :goto_5
    invoke-static {v2, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 160
    .line 161
    .line 162
    new-instance p0, Lׅ/on0;

    .line 163
    .line 164
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 165
    .line 166
    .line 167
    return-object p0

    .line 168
    :goto_6
    invoke-static {v2, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 169
    .line 170
    .line 171
    new-instance p0, Lׅ/on0;

    .line 172
    .line 173
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 174
    .line 175
    .line 176
    return-object p0
.end method

.method public static Р(Ljava/lang/String;Lׅ/yo0;)Lׅ/yn0;
    .locals 7

    .line 1
    invoke-static {p0}, Lkotlin/text/StringsKt;->O(Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/16 v0, 0x7d0

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v0, :cond_0

    .line 23
    .line 24
    new-instance v4, Lׅ/ko0;

    .line 25
    .line 26
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Ljava/lang/String;

    .line 31
    .line 32
    const/4 v6, -0x1

    .line 33
    invoke-direct {v4, v6, v5}, Lׅ/ko0;-><init>(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    :goto_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-lez p0, :cond_1

    .line 47
    .line 48
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->p(Ljava/util/List;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Lׅ/ko0;

    .line 53
    .line 54
    iget-object p0, p0, Lׅ/ko0;->B:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {p0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    add-int/lit8 p0, p0, -0x1

    .line 67
    .line 68
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    new-instance p0, Lׅ/yn0;

    .line 73
    .line 74
    invoke-direct {p0, v1, v2, p1}, Lׅ/yn0;-><init>(Ljava/util/ArrayList;ZLׅ/yo0;)V

    .line 75
    .line 76
    .line 77
    return-object p0
.end method


# virtual methods
.method public final bridge synthetic A(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lׅ/fo0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/do0;->K(Lׅ/fo0;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public final H(Lׅ/bo0;)Lׅ/wo0;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/nc;->H:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p1, Lׅ/bo0;->K:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-static {v1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {v2, v1, v3}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v3, v2}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v3, v2}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    new-instance v3, Lׅ/wo0;

    .line 45
    .line 46
    iget-object v5, p1, Lׅ/bo0;->Н:Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v3, v1, v4, v2, v5}, Lׅ/wo0;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    return-object v3

    .line 52
    :catchall_0
    move-exception v2

    .line 53
    const-string v3, "pak="

    .line 54
    .line 55
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-string v3, "LyricsChain2"

    .line 60
    .line 61
    invoke-static {v3, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 62
    .line 63
    .line 64
    :cond_1
    :goto_0
    new-instance v1, Lׅ/wo0;

    .line 65
    .line 66
    const v2, 0x7f080a51

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const v3, 0x7f02030b

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object p1, p1, Lׅ/bo0;->Н:Ljava/lang/String;

    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    invoke-direct {v1, v3, v2, v0, p1}, Lׅ/wo0;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    return-object v1
.end method

.method public final K(Lׅ/fo0;)V
    .locals 30

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    iget-object v0, v4, Lׅ/nc;->H:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 10
    .line 11
    .line 12
    move-result-object v8

    .line 13
    if-nez v8, :cond_0

    .line 14
    .line 15
    const-string v0, "LyricsChain2"

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v2, "doOperation no DB cursor args="

    .line 20
    .line 21
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Ljava/lang/Exception;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 37
    .line 38
    .line 39
    invoke-static {v7}, Lׅ/fo0;->К(Lׅ/fo0;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    iget-wide v0, v7, Lׅ/fo0;->j:J

    .line 44
    .line 45
    const-wide/high16 v2, -0x8000000000000000L

    .line 46
    .line 47
    const-wide/16 v5, -0x2

    .line 48
    .line 49
    const-wide/16 v9, 0x0

    .line 50
    .line 51
    cmp-long v11, v0, v9

    .line 52
    .line 53
    if-gtz v11, :cond_1

    .line 54
    .line 55
    cmp-long v11, v0, v5

    .line 56
    .line 57
    if-eqz v11, :cond_1

    .line 58
    .line 59
    sget-object v0, Lׅ/dr;->X:Lׅ/dr;

    .line 60
    .line 61
    invoke-virtual {v7, v0, v2, v3}, Lׅ/fo0;->у(Lׅ/dr;J)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    cmp-long v11, v0, v5

    .line 66
    .line 67
    iget-object v5, v4, Lׅ/nc;->Р:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v5, Lׅ/bf1;

    .line 70
    .line 71
    if-nez v11, :cond_2

    .line 72
    .line 73
    invoke-virtual {v5}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-virtual {v5}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    :goto_0
    new-instance v12, Lׅ/bo0;

    .line 83
    .line 84
    invoke-direct {v12, v5, v0, v1}, Lׅ/bo0;-><init>(Lׅ/ie1;J)V

    .line 85
    .line 86
    .line 87
    const/16 v6, 0x10

    .line 88
    .line 89
    new-array v13, v6, [Ljava/lang/CharSequence;

    .line 90
    .line 91
    const-string v14, "has_lyrics_tag"

    .line 92
    .line 93
    const/4 v15, 0x0

    .line 94
    aput-object v14, v13, v15

    .line 95
    .line 96
    const-string v14, "lrc_files_id"

    .line 97
    .line 98
    const/4 v9, 0x1

    .line 99
    aput-object v14, v13, v9

    .line 100
    .line 101
    const-string v10, "cached_lyrics_id"

    .line 102
    .line 103
    const/4 v14, 0x2

    .line 104
    aput-object v10, v13, v14

    .line 105
    .line 106
    const-string v10, "file_type"

    .line 107
    .line 108
    move-wide/from16 v16, v0

    .line 109
    .line 110
    const/4 v1, 0x3

    .line 111
    aput-object v10, v13, v1

    .line 112
    .line 113
    const-string v0, "COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name)"

    .line 114
    .line 115
    const/4 v10, 0x4

    .line 116
    aput-object v0, v13, v10

    .line 117
    .line 118
    const-string v0, "lrc_files.is_utf8"

    .line 119
    .line 120
    const/16 v18, 0x10

    .line 121
    .line 122
    const/4 v6, 0x5

    .line 123
    aput-object v0, v13, v6

    .line 124
    .line 125
    const-string v0, "lrc_files.folder_path||lrc_files.simple_filename||lrc_files.extension"

    .line 126
    .line 127
    const/4 v2, 0x6

    .line 128
    aput-object v0, v13, v2

    .line 129
    .line 130
    const-string v0, "cached_lyrics.content"

    .line 131
    .line 132
    const/4 v3, 0x7

    .line 133
    aput-object v0, v13, v3

    .line 134
    .line 135
    const-string v0, "cached_lyrics_loading_started_at"

    .line 136
    .line 137
    const/16 v20, 0x7

    .line 138
    .line 139
    const/16 v3, 0x8

    .line 140
    .line 141
    aput-object v0, v13, v3

    .line 142
    .line 143
    const-string v0, "cached_lyrics.created_by_pak"

    .line 144
    .line 145
    const/16 v21, 0x8

    .line 146
    .line 147
    const/16 v3, 0x9

    .line 148
    .line 149
    aput-object v0, v13, v3

    .line 150
    .line 151
    const-string v0, "cached_lyrics.info_line"

    .line 152
    .line 153
    const/16 v22, 0x9

    .line 154
    .line 155
    const/16 v3, 0xa

    .line 156
    .line 157
    aput-object v0, v13, v3

    .line 158
    .line 159
    const-string v0, "title_tag"

    .line 160
    .line 161
    const/16 v23, 0xa

    .line 162
    .line 163
    const/16 v3, 0xb

    .line 164
    .line 165
    aput-object v0, v13, v3

    .line 166
    .line 167
    const-string v0, "album_tag"

    .line 168
    .line 169
    const/16 v24, 0xb

    .line 170
    .line 171
    const/16 v3, 0xc

    .line 172
    .line 173
    aput-object v0, v13, v3

    .line 174
    .line 175
    const-string v0, "artist_tag"

    .line 176
    .line 177
    const/16 v25, 0xc

    .line 178
    .line 179
    const/16 v3, 0xd

    .line 180
    .line 181
    aput-object v0, v13, v3

    .line 182
    .line 183
    const-string v0, "folder_files.updated_at"

    .line 184
    .line 185
    const/16 v26, 0xd

    .line 186
    .line 187
    const/16 v3, 0xe

    .line 188
    .line 189
    aput-object v0, v13, v3

    .line 190
    .line 191
    const-string v0, "cached_lyrics.updated_at"

    .line 192
    .line 193
    const/16 v27, 0xe

    .line 194
    .line 195
    const/16 v3, 0xf

    .line 196
    .line 197
    aput-object v0, v13, v3

    .line 198
    .line 199
    invoke-static {v13}, Lׅ/mr;->B([Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-virtual {v5}, Lׅ/je1;->l()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    const/16 v13, 0x18

    .line 208
    .line 209
    new-array v13, v13, [Ljava/lang/CharSequence;

    .line 210
    .line 211
    aput-object v0, v13, v15

    .line 212
    .line 213
    const-string v0, "FROM"

    .line 214
    .line 215
    aput-object v0, v13, v9

    .line 216
    .line 217
    aput-object v5, v13, v14

    .line 218
    .line 219
    const-string v0, "LEFT JOIN"

    .line 220
    .line 221
    aput-object v0, v13, v1

    .line 222
    .line 223
    const-string v5, "folders"

    .line 224
    .line 225
    aput-object v5, v13, v10

    .line 226
    .line 227
    const-string v5, "ON"

    .line 228
    .line 229
    aput-object v5, v13, v6

    .line 230
    .line 231
    const-string v28, "folders._id"

    .line 232
    .line 233
    aput-object v28, v13, v2

    .line 234
    .line 235
    const-string v28, "="

    .line 236
    .line 237
    aput-object v28, v13, v20

    .line 238
    .line 239
    const-string v29, "folder_id"

    .line 240
    .line 241
    aput-object v29, v13, v21

    .line 242
    .line 243
    aput-object v0, v13, v22

    .line 244
    .line 245
    const-string v29, "lrc_files"

    .line 246
    .line 247
    aput-object v29, v13, v23

    .line 248
    .line 249
    aput-object v5, v13, v24

    .line 250
    .line 251
    const-string v29, "lrc_files._id"

    .line 252
    .line 253
    aput-object v29, v13, v25

    .line 254
    .line 255
    aput-object v28, v13, v26

    .line 256
    .line 257
    const-string v29, "lrc_files_id"

    .line 258
    .line 259
    aput-object v29, v13, v27

    .line 260
    .line 261
    aput-object v0, v13, v3

    .line 262
    .line 263
    const-string v0, "cached_lyrics"

    .line 264
    .line 265
    aput-object v0, v13, v18

    .line 266
    .line 267
    const/16 v0, 0x11

    .line 268
    .line 269
    aput-object v5, v13, v0

    .line 270
    .line 271
    const-string v0, "cached_lyrics._id"

    .line 272
    .line 273
    const/16 v5, 0x12

    .line 274
    .line 275
    aput-object v0, v13, v5

    .line 276
    .line 277
    const/16 v0, 0x13

    .line 278
    .line 279
    aput-object v28, v13, v0

    .line 280
    .line 281
    const-string v0, "cached_lyrics_id"

    .line 282
    .line 283
    const/16 v5, 0x14

    .line 284
    .line 285
    aput-object v0, v13, v5

    .line 286
    .line 287
    const-string v0, "WHERE"

    .line 288
    .line 289
    const/16 v5, 0x15

    .line 290
    .line 291
    aput-object v0, v13, v5

    .line 292
    .line 293
    const-string v0, "folder_files._id"

    .line 294
    .line 295
    const/16 v5, 0x16

    .line 296
    .line 297
    aput-object v0, v13, v5

    .line 298
    .line 299
    const-string v0, "=?"

    .line 300
    .line 301
    const/16 v5, 0x17

    .line 302
    .line 303
    aput-object v0, v13, v5

    .line 304
    .line 305
    invoke-static {v13}, Lׅ/i2;->I([Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-static/range {v16 .. v17}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v13

    .line 313
    filled-new-array {v13}, [Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v13

    .line 317
    invoke-virtual {v8, v0, v13}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 318
    .line 319
    .line 320
    move-result-object v13

    .line 321
    if-eqz v13, :cond_16

    .line 322
    .line 323
    :try_start_0
    invoke-interface {v13}, Landroid/database/Cursor;->moveToNext()Z

    .line 324
    .line 325
    .line 326
    move-result v16

    .line 327
    if-eqz v16, :cond_16

    .line 328
    .line 329
    invoke-interface {v13, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 330
    .line 331
    .line 332
    move-result v16

    .line 333
    if-eqz v16, :cond_3

    .line 334
    .line 335
    const/4 v0, 0x1

    .line 336
    goto :goto_1

    .line 337
    :cond_3
    const/4 v0, 0x0

    .line 338
    :goto_1
    iput-boolean v0, v12, Lׅ/bo0;->А:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 339
    .line 340
    :try_start_1
    invoke-interface {v13, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 341
    .line 342
    .line 343
    move-result-wide v3

    .line 344
    iput-wide v3, v12, Lׅ/bo0;->A:J

    .line 345
    .line 346
    invoke-interface {v13, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 347
    .line 348
    .line 349
    move-result-wide v3

    .line 350
    iput-wide v3, v12, Lׅ/bo0;->х:J

    .line 351
    .line 352
    invoke-interface {v13, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 353
    .line 354
    .line 355
    move-result-wide v3

    .line 356
    long-to-int v4, v3

    .line 357
    iput v4, v12, Lׅ/bo0;->Х:I

    .line 358
    .line 359
    invoke-interface {v13, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v3

    .line 363
    iput-object v3, v12, Lׅ/bo0;->X:Ljava/lang/String;

    .line 364
    .line 365
    invoke-interface {v13, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 366
    .line 367
    .line 368
    move-result v3

    .line 369
    if-eqz v3, :cond_4

    .line 370
    .line 371
    const/4 v3, 0x1

    .line 372
    goto :goto_2

    .line 373
    :cond_4
    const/4 v3, 0x0

    .line 374
    :goto_2
    iput-boolean v3, v12, Lׅ/bo0;->x:Z

    .line 375
    .line 376
    invoke-interface {v13, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    iput-object v2, v12, Lׅ/bo0;->y:Ljava/lang/String;

    .line 381
    .line 382
    const/4 v2, 0x7

    .line 383
    invoke-interface {v13, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    iput-object v2, v12, Lׅ/bo0;->у:Ljava/lang/String;

    .line 388
    .line 389
    const/16 v2, 0x8

    .line 390
    .line 391
    invoke-interface {v13, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 392
    .line 393
    .line 394
    move-result v3

    .line 395
    if-eqz v3, :cond_5

    .line 396
    .line 397
    const-wide/high16 v2, -0x8000000000000000L

    .line 398
    .line 399
    goto :goto_3

    .line 400
    :cond_5
    invoke-interface {v13, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 401
    .line 402
    .line 403
    move-result-wide v2

    .line 404
    :goto_3
    iput-wide v2, v12, Lׅ/bo0;->К:J

    .line 405
    .line 406
    const/16 v2, 0x9

    .line 407
    .line 408
    invoke-interface {v13, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    iput-object v2, v12, Lׅ/bo0;->K:Ljava/lang/String;

    .line 413
    .line 414
    const/16 v2, 0xa

    .line 415
    .line 416
    invoke-interface {v13, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    iput-object v2, v12, Lׅ/bo0;->Н:Ljava/lang/String;

    .line 421
    .line 422
    const/16 v2, 0xb

    .line 423
    .line 424
    invoke-interface {v13, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    iput-object v2, v12, Lׅ/bo0;->H:Ljava/lang/String;

    .line 429
    .line 430
    const/16 v2, 0xc

    .line 431
    .line 432
    invoke-interface {v13, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v2

    .line 436
    iput-object v2, v12, Lׅ/bo0;->Р:Ljava/lang/String;

    .line 437
    .line 438
    const/16 v2, 0xd

    .line 439
    .line 440
    invoke-interface {v13, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    iput-object v2, v12, Lׅ/bo0;->P:Ljava/lang/String;

    .line 445
    .line 446
    const/16 v2, 0xe

    .line 447
    .line 448
    invoke-interface {v13, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 449
    .line 450
    .line 451
    move-result-wide v2

    .line 452
    iput-wide v2, v12, Lׅ/bo0;->р:J

    .line 453
    .line 454
    const/16 v0, 0xf

    .line 455
    .line 456
    invoke-interface {v13, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 457
    .line 458
    .line 459
    move-result-wide v2

    .line 460
    iput-wide v2, v12, Lׅ/bo0;->p:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 461
    .line 462
    invoke-interface {v13}, Ljava/io/Closeable;->close()V

    .line 463
    .line 464
    .line 465
    new-instance v10, Ljava/util/LinkedHashSet;

    .line 466
    .line 467
    invoke-direct {v10}, Ljava/util/LinkedHashSet;-><init>()V

    .line 468
    .line 469
    .line 470
    if-eqz v11, :cond_6

    .line 471
    .line 472
    new-instance v0, Lׅ/co0;

    .line 473
    .line 474
    const-class v3, Lׅ/do0;

    .line 475
    .line 476
    const/16 v2, 0x17

    .line 477
    .line 478
    const-string v5, "resolveLrcFile"

    .line 479
    .line 480
    const-string v6, "resolveLrcFile(Landroid/database/sqlite/SQLiteDatabase;Lcom/maxmpz/audioplayer/data/lyrics/LyricsChainArgs;Lcom/maxmpz/audioplayer/data/lyrics/LyricsChain2$LyricsResolveCtx;)Lcom/maxmpz/audioplayer/data/lyrics/DataState;"

    .line 481
    .line 482
    const/16 v4, 0x17

    .line 483
    .line 484
    const/4 v2, 0x0

    .line 485
    const/4 v13, 0x3

    .line 486
    const/4 v1, 0x3

    .line 487
    const/4 v9, 0x3

    .line 488
    const/16 v13, 0x17

    .line 489
    .line 490
    const/16 v16, 0x0

    .line 491
    .line 492
    const/16 v17, 0x1

    .line 493
    .line 494
    move-object/from16 v4, p0

    .line 495
    .line 496
    invoke-direct/range {v0 .. v6}, Lׅ/co0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    invoke-interface {v10, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    goto :goto_4

    .line 503
    :cond_6
    const/4 v9, 0x3

    .line 504
    const/16 v13, 0x17

    .line 505
    .line 506
    const/16 v16, 0x0

    .line 507
    .line 508
    const/16 v17, 0x1

    .line 509
    .line 510
    :goto_4
    iget v0, v12, Lׅ/bo0;->Х:I

    .line 511
    .line 512
    if-eq v0, v13, :cond_7

    .line 513
    .line 514
    new-instance v0, Lׅ/co0;

    .line 515
    .line 516
    const-class v3, Lׅ/do0;

    .line 517
    .line 518
    const-string v5, "resolveLyricsTag"

    .line 519
    .line 520
    const-string v6, "resolveLyricsTag(Landroid/database/sqlite/SQLiteDatabase;Lcom/maxmpz/audioplayer/data/lyrics/LyricsChainArgs;Lcom/maxmpz/audioplayer/data/lyrics/LyricsChain2$LyricsResolveCtx;)Lcom/maxmpz/audioplayer/data/lyrics/DataState;"

    .line 521
    .line 522
    const/4 v2, 0x1

    .line 523
    const/4 v1, 0x3

    .line 524
    move-object/from16 v4, p0

    .line 525
    .line 526
    invoke-direct/range {v0 .. v6}, Lׅ/co0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    invoke-interface {v10, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    :cond_7
    iget v0, v12, Lׅ/bo0;->Х:I

    .line 533
    .line 534
    if-eq v0, v13, :cond_8

    .line 535
    .line 536
    if-nez v11, :cond_9

    .line 537
    .line 538
    :cond_8
    new-instance v0, Lׅ/co0;

    .line 539
    .line 540
    const-class v3, Lׅ/do0;

    .line 541
    .line 542
    const-string v5, "resolveLrcFileStreamAndRaw"

    .line 543
    .line 544
    const-string v6, "resolveLrcFileStreamAndRaw(Landroid/database/sqlite/SQLiteDatabase;Lcom/maxmpz/audioplayer/data/lyrics/LyricsChainArgs;Lcom/maxmpz/audioplayer/data/lyrics/LyricsChain2$LyricsResolveCtx;)Lcom/maxmpz/audioplayer/data/lyrics/DataState;"

    .line 545
    .line 546
    const/4 v2, 0x2

    .line 547
    const/4 v1, 0x3

    .line 548
    move-object/from16 v4, p0

    .line 549
    .line 550
    invoke-direct/range {v0 .. v6}, Lׅ/co0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    invoke-interface {v10, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    :cond_9
    new-instance v0, Lׅ/co0;

    .line 557
    .line 558
    const-class v3, Lׅ/do0;

    .line 559
    .line 560
    const-string v5, "resolveViaPlugin"

    .line 561
    .line 562
    const-string v6, "resolveViaPlugin(Landroid/database/sqlite/SQLiteDatabase;Lcom/maxmpz/audioplayer/data/lyrics/LyricsChainArgs;Lcom/maxmpz/audioplayer/data/lyrics/LyricsChain2$LyricsResolveCtx;)Lcom/maxmpz/audioplayer/data/lyrics/DataState;"

    .line 563
    .line 564
    const/4 v2, 0x3

    .line 565
    const/4 v1, 0x3

    .line 566
    move-object/from16 v4, p0

    .line 567
    .line 568
    invoke-direct/range {v0 .. v6}, Lׅ/co0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 569
    .line 570
    .line 571
    invoke-interface {v10, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 572
    .line 573
    .line 574
    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    :cond_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 579
    .line 580
    .line 581
    move-result v1

    .line 582
    if-eqz v1, :cond_b

    .line 583
    .line 584
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v1

    .line 588
    check-cast v1, Lkotlin/jvm/functions/Function3;

    .line 589
    .line 590
    invoke-interface {v1, v8, v7, v12}, Lkotlin/jvm/functions/Function3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v1

    .line 594
    move-object/from16 v16, v1

    .line 595
    .line 596
    check-cast v16, Lׅ/dr;

    .line 597
    .line 598
    if-eqz v16, :cond_a

    .line 599
    .line 600
    :cond_b
    if-nez v16, :cond_c

    .line 601
    .line 602
    sget-object v16, Lׅ/dr;->X:Lׅ/dr;

    .line 603
    .line 604
    :cond_c
    move-object/from16 v0, v16

    .line 605
    .line 606
    iget-object v1, v12, Lׅ/bo0;->О:Lׅ/yn0;

    .line 607
    .line 608
    if-eqz v1, :cond_15

    .line 609
    .line 610
    new-instance v2, Landroid/database/MatrixCursor;

    .line 611
    .line 612
    const-string v3, "_id"

    .line 613
    .line 614
    const-string v5, "title"

    .line 615
    .line 616
    filled-new-array {v3, v5}, [Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v3

    .line 620
    invoke-direct {v2, v3}, Landroid/database/MatrixCursor;-><init>([Ljava/lang/String;)V

    .line 621
    .line 622
    .line 623
    iget-object v3, v1, Lׅ/yn0;->В:Ljava/util/ArrayList;

    .line 624
    .line 625
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 626
    .line 627
    .line 628
    move-result v3

    .line 629
    const/4 v5, 0x0

    .line 630
    :goto_5
    if-ge v5, v3, :cond_d

    .line 631
    .line 632
    iget-object v6, v1, Lׅ/yn0;->В:Ljava/util/ArrayList;

    .line 633
    .line 634
    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v6

    .line 638
    check-cast v6, Lׅ/ko0;

    .line 639
    .line 640
    iget-object v6, v6, Lׅ/ko0;->B:Ljava/lang/String;

    .line 641
    .line 642
    int-to-long v10, v5

    .line 643
    const-wide/16 v12, 0x1

    .line 644
    .line 645
    add-long/2addr v10, v12

    .line 646
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 647
    .line 648
    .line 649
    move-result-object v8

    .line 650
    new-array v10, v14, [Ljava/lang/Object;

    .line 651
    .line 652
    aput-object v8, v10, v15

    .line 653
    .line 654
    aput-object v6, v10, v17

    .line 655
    .line 656
    invoke-virtual {v2, v10}, Landroid/database/MatrixCursor;->addRow([Ljava/lang/Object;)V

    .line 657
    .line 658
    .line 659
    add-int/lit8 v5, v5, 0x1

    .line 660
    .line 661
    goto :goto_5

    .line 662
    :cond_d
    const-wide/16 v5, 0x2710

    .line 663
    .line 664
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 665
    .line 666
    .line 667
    move-result-object v3

    .line 668
    new-array v5, v14, [Ljava/lang/Object;

    .line 669
    .line 670
    aput-object v3, v5, v15

    .line 671
    .line 672
    const-string v3, ""

    .line 673
    .line 674
    aput-object v3, v5, v17

    .line 675
    .line 676
    invoke-virtual {v2, v5}, Landroid/database/MatrixCursor;->addRow([Ljava/lang/Object;)V

    .line 677
    .line 678
    .line 679
    iget-object v3, v4, Lׅ/nc;->Р:Ljava/lang/Object;

    .line 680
    .line 681
    check-cast v3, Lׅ/bf1;

    .line 682
    .line 683
    invoke-virtual {v3}, Lׅ/bf1;->getLyrics()Lׅ/yg1;

    .line 684
    .line 685
    .line 686
    move-result-object v3

    .line 687
    invoke-virtual {v3}, Lׅ/yg1;->A()[I

    .line 688
    .line 689
    .line 690
    move-result-object v3

    .line 691
    iget-object v5, v1, Lׅ/yn0;->В:Ljava/util/ArrayList;

    .line 692
    .line 693
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 694
    .line 695
    .line 696
    move-result v5

    .line 697
    new-array v6, v9, [[I

    .line 698
    .line 699
    const/4 v8, 0x0

    .line 700
    :goto_6
    if-ge v8, v9, :cond_e

    .line 701
    .line 702
    new-array v10, v5, [I

    .line 703
    .line 704
    aput-object v10, v6, v8

    .line 705
    .line 706
    add-int/lit8 v8, v8, 0x1

    .line 707
    .line 708
    goto :goto_6

    .line 709
    :cond_e
    const/4 v8, 0x0

    .line 710
    :goto_7
    mul-int/lit8 v9, v8, 0x3

    .line 711
    .line 712
    add-int/lit8 v9, v9, 0x1

    .line 713
    .line 714
    aget v9, v3, v9

    .line 715
    .line 716
    aget-object v10, v6, v8

    .line 717
    .line 718
    const/4 v11, 0x0

    .line 719
    :goto_8
    if-ge v11, v5, :cond_13

    .line 720
    .line 721
    iget-object v12, v1, Lׅ/yn0;->В:Ljava/util/ArrayList;

    .line 722
    .line 723
    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v12

    .line 727
    check-cast v12, Lׅ/ko0;

    .line 728
    .line 729
    iget-object v12, v12, Lׅ/ko0;->B:Ljava/lang/String;

    .line 730
    .line 731
    iget-object v13, v7, Lׅ/fo0;->с:Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 732
    .line 733
    sget v16, Lcom/maxmpz/widget/player/list/LyricsItemView;->G:I

    .line 734
    .line 735
    iget-boolean v14, v1, Lׅ/yn0;->X:Z

    .line 736
    .line 737
    invoke-static {v9, v14}, Lׅ/tt0;->k(IZ)I

    .line 738
    .line 739
    .line 740
    move-result v14

    .line 741
    iget-object v15, v13, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 742
    .line 743
    iget v15, v15, Lׅ/rm1;->X:I

    .line 744
    .line 745
    move-object/from16 v19, v3

    .line 746
    .line 747
    const v3, 0x3fffffff    # 1.9999999f

    .line 748
    .line 749
    .line 750
    if-eq v15, v14, :cond_f

    .line 751
    .line 752
    iget v15, v13, Lcom/maxmpz/widget/player/list/LyricsItemView;->F:I

    .line 753
    .line 754
    invoke-virtual {v13, v14, v15, v3}, Lcom/maxmpz/widget/list/ItemSceneFastLayout;->T0(III)Z

    .line 755
    .line 756
    .line 757
    :cond_f
    const-wide/16 v14, 0x0

    .line 758
    .line 759
    iput-wide v14, v13, Lcom/maxmpz/widget/player/list/LyricsItemView;->w:J

    .line 760
    .line 761
    const/4 v14, 0x0

    .line 762
    iput v14, v13, Lcom/maxmpz/widget/player/list/LyricsItemView;->v:I

    .line 763
    .line 764
    iget-object v15, v13, Lcom/maxmpz/widget/player/list/LyricsItemView;->z:Lcom/maxmpz/widget/base/FastTextView;

    .line 765
    .line 766
    if-eqz v15, :cond_10

    .line 767
    .line 768
    invoke-virtual {v15, v12}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 769
    .line 770
    .line 771
    :cond_10
    invoke-virtual {v13}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 772
    .line 773
    .line 774
    move-result-object v12

    .line 775
    if-eqz v12, :cond_11

    .line 776
    .line 777
    invoke-virtual {v12, v14}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 778
    .line 779
    .line 780
    :cond_11
    iget v12, v13, Lcom/maxmpz/widget/player/list/LyricsItemView;->F:I

    .line 781
    .line 782
    const/high16 v15, 0x40000000    # 2.0f

    .line 783
    .line 784
    invoke-static {v12, v15}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 785
    .line 786
    .line 787
    move-result v12

    .line 788
    invoke-static {v3, v14}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 789
    .line 790
    .line 791
    move-result v3

    .line 792
    invoke-virtual {v13}, Lcom/maxmpz/widget/base/FastLayout;->forceLayout()V

    .line 793
    .line 794
    .line 795
    invoke-virtual {v13, v12, v3}, Landroid/view/View;->measure(II)V

    .line 796
    .line 797
    .line 798
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    .line 799
    .line 800
    .line 801
    move-result v3

    .line 802
    if-nez v11, :cond_12

    .line 803
    .line 804
    aput v3, v10, v11

    .line 805
    .line 806
    goto :goto_9

    .line 807
    :cond_12
    add-int/lit8 v12, v11, -0x1

    .line 808
    .line 809
    aget v12, v10, v12

    .line 810
    .line 811
    add-int/2addr v12, v3

    .line 812
    aput v12, v10, v11

    .line 813
    .line 814
    :goto_9
    add-int/lit8 v11, v11, 0x1

    .line 815
    .line 816
    move-object/from16 v3, v19

    .line 817
    .line 818
    const/4 v14, 0x2

    .line 819
    const/4 v15, 0x0

    .line 820
    goto :goto_8

    .line 821
    :cond_13
    move-object/from16 v19, v3

    .line 822
    .line 823
    const/4 v3, 0x2

    .line 824
    const/4 v14, 0x0

    .line 825
    if-eq v8, v3, :cond_14

    .line 826
    .line 827
    add-int/lit8 v8, v8, 0x1

    .line 828
    .line 829
    move-object/from16 v3, v19

    .line 830
    .line 831
    const/4 v14, 0x2

    .line 832
    const/4 v15, 0x0

    .line 833
    goto :goto_7

    .line 834
    :cond_14
    iget-object v3, v7, Lׅ/fo0;->d:Ljava/lang/Object;

    .line 835
    .line 836
    monitor-enter v3

    .line 837
    :try_start_2
    iput-object v0, v7, Lׅ/fo0;->g:Lׅ/dr;

    .line 838
    .line 839
    iput-object v1, v7, Lׅ/fo0;->f:Lׅ/yn0;

    .line 840
    .line 841
    invoke-virtual {v7, v2}, Lׅ/fo0;->y(Landroid/database/MatrixCursor;)V

    .line 842
    .line 843
    .line 844
    iput-object v6, v7, Lׅ/fo0;->e:[[I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 845
    .line 846
    monitor-exit v3

    .line 847
    return-void

    .line 848
    :catchall_0
    move-exception v0

    .line 849
    monitor-exit v3

    .line 850
    throw v0

    .line 851
    :cond_15
    iget-wide v1, v12, Lׅ/bo0;->К:J

    .line 852
    .line 853
    invoke-virtual {v7, v0, v1, v2}, Lׅ/fo0;->у(Lׅ/dr;J)V

    .line 854
    .line 855
    .line 856
    return-void

    .line 857
    :catchall_1
    move-exception v0

    .line 858
    move-object/from16 v4, p0

    .line 859
    .line 860
    :goto_a
    move-object v1, v0

    .line 861
    goto :goto_b

    .line 862
    :catchall_2
    move-exception v0

    .line 863
    goto :goto_a

    .line 864
    :cond_16
    const/4 v0, 0x0

    .line 865
    :try_start_3
    sget-object v1, Lׅ/dr;->X:Lׅ/dr;

    .line 866
    .line 867
    const-wide/high16 v2, -0x8000000000000000L

    .line 868
    .line 869
    invoke-virtual {v7, v1, v2, v3}, Lׅ/fo0;->у(Lׅ/dr;J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 870
    .line 871
    .line 872
    invoke-static {v13, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 873
    .line 874
    .line 875
    return-void

    .line 876
    :goto_b
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 877
    :catchall_3
    move-exception v0

    .line 878
    invoke-static {v13, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 879
    .line 880
    .line 881
    throw v0
.end method

.method public final bridge synthetic у(Lׅ/kl0;)Z
    .locals 0

    .line 1
    check-cast p1, Lׅ/fo0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/do0;->K(Lׅ/fo0;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method
