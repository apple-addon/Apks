.class public final Lׅ/ma;
.super Lׅ/na;
.source "_"


# instance fields
.field public A:Lcom/auris/widget/app/PseudoAlertDialog;

.field public final А:Lcom/auris/audioplayer/preference/SettingsActivity;

.field public final х:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lׅ/na;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lׅ/ma;->А:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    new-instance p1, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lׅ/ma;->х:Landroid/os/Handler;

    .line 20
    .line 21
    return-void
.end method

.method public static A(Lׅ/ma;Landroid/net/Uri;)V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lׅ/na;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/na;->В:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "r"

    .line 13
    .line 14
    invoke-virtual {v0, p1, v1}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_5

    .line 19
    .line 20
    :try_start_0
    new-instance v7, Lׅ/qr;

    .line 21
    .line 22
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v6, Lׅ/np;

    .line 26
    .line 27
    iget-object v0, p0, Lׅ/na;->В:Landroid/content/Context;

    .line 28
    .line 29
    invoke-direct {v6, v0}, Lׅ/np;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lׅ/na;->В:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "__DbAPI"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "null cannot be cast to non-null type com.auris.audioplayer.data.DbAPI"

    .line 45
    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast v0, Lׅ/qs;

    .line 50
    .line 51
    invoke-interface {v0}, Lׅ/qs;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-super {p0, v8}, Lׅ/na;->B(Landroid/database/sqlite/SQLiteDatabase;)Landroid/database/sqlite/SQLiteStatement;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    const/4 v9, 0x0

    .line 60
    invoke-super {p0, v8, v9}, Lׅ/na;->В(Landroid/database/sqlite/SQLiteDatabase;Z)Landroid/database/sqlite/SQLiteStatement;

    .line 61
    .line 62
    .line 63
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    :try_start_1
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 65
    .line 66
    .line 67
    new-instance v2, Lׅ/zb2;

    .line 68
    .line 69
    invoke-direct {v2, p1}, Lׅ/zb2;-><init>(Landroid/os/ParcelFileDescriptor;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    .line 71
    .line 72
    :try_start_2
    invoke-virtual {v2}, Lׅ/zb2;->B()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 76
    move-object v3, v0

    .line 77
    const/4 v10, 0x0

    .line 78
    :goto_0
    const/4 v0, 0x0

    .line 79
    if-eqz v3, :cond_3

    .line 80
    .line 81
    :try_start_3
    iget-boolean v1, p0, Lׅ/na;->B:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 82
    .line 83
    if-eqz v1, :cond_1

    .line 84
    .line 85
    :try_start_4
    invoke-static {v2, v0}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 86
    .line 87
    .line 88
    :try_start_5
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 89
    .line 90
    .line 91
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 92
    .line 93
    .line 94
    move-object v1, p0

    .line 95
    goto :goto_7

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    move-object p0, v0

    .line 98
    goto/16 :goto_8

    .line 99
    .line 100
    :catchall_1
    move-exception v0

    .line 101
    move-object p0, v0

    .line 102
    goto :goto_5

    .line 103
    :catch_0
    move-object v1, p0

    .line 104
    goto :goto_2

    .line 105
    :cond_1
    move-object v1, p0

    .line 106
    :try_start_6
    invoke-virtual/range {v1 .. v7}, Lׅ/ma;->х(Lׅ/zb2;Ljava/lang/String;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Lׅ/np;Lׅ/qr;)Z

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    if-eqz p0, :cond_2

    .line 111
    .line 112
    add-int/lit8 v10, v10, 0x1

    .line 113
    .line 114
    :cond_2
    invoke-virtual {v2}, Lׅ/zb2;->B()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 118
    move-object p0, v1

    .line 119
    goto :goto_0

    .line 120
    :catchall_2
    move-exception v0

    .line 121
    :goto_1
    move-object p0, v0

    .line 122
    goto :goto_3

    .line 123
    :catchall_3
    move-exception v0

    .line 124
    move-object v1, p0

    .line 125
    goto :goto_1

    .line 126
    :cond_3
    move-object v1, p0

    .line 127
    :try_start_7
    invoke-static {v2, v0}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 131
    .line 132
    .line 133
    :catch_1
    :goto_2
    :try_start_8
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 134
    .line 135
    .line 136
    goto :goto_6

    .line 137
    :catchall_4
    move-exception v0

    .line 138
    move-object v1, p0

    .line 139
    move-object p0, v0

    .line 140
    const/4 v10, 0x0

    .line 141
    :goto_3
    :try_start_9
    throw p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 142
    :catchall_5
    move-exception v0

    .line 143
    :try_start_a
    invoke-static {v2, p0}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    throw v0
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 147
    :goto_4
    const/4 v10, 0x0

    .line 148
    goto :goto_2

    .line 149
    :goto_5
    :try_start_b
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 150
    .line 151
    .line 152
    throw p0

    .line 153
    :catch_2
    move-object v1, p0

    .line 154
    goto :goto_4

    .line 155
    :goto_6
    iget-boolean p0, v1, Lׅ/na;->B:Z
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 156
    .line 157
    if-eqz p0, :cond_4

    .line 158
    .line 159
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 160
    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_4
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 164
    .line 165
    .line 166
    move v9, v10

    .line 167
    :goto_7
    iget-object p0, v1, Lׅ/ma;->х:Landroid/os/Handler;

    .line 168
    .line 169
    new-instance p1, Lׅ/p0;

    .line 170
    .line 171
    const/4 v0, 0x2

    .line 172
    invoke-direct {p1, v9, v0, v1}, Lׅ/p0;-><init>(IILjava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_5
    :try_start_c
    new-instance p0, Ljava/lang/RuntimeException;

    .line 180
    .line 181
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 182
    .line 183
    .line 184
    throw p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 185
    :goto_8
    :try_start_d
    throw p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 186
    :catchall_6
    move-exception v0

    .line 187
    invoke-static {p1, p0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 188
    .line 189
    .line 190
    throw v0
.end method


# virtual methods
.method public final B(Landroid/database/sqlite/SQLiteDatabase;)Landroid/database/sqlite/SQLiteStatement;
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final В(Landroid/database/sqlite/SQLiteDatabase;Z)Landroid/database/sqlite/SQLiteStatement;
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final х(Lׅ/zb2;Ljava/lang/String;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Lׅ/np;Lׅ/qr;)Z
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "AutoEqImporterHelper"

    .line 6
    .line 7
    const-string v3, "handleZipFile SKIP size="

    .line 8
    .line 9
    const-string v4, "handleZipFile model.isParametricLocked="

    .line 10
    .line 11
    const-string v5, "handleZipFile FAILED to parse pathInZip="

    .line 12
    .line 13
    const-string v6, ".txt"

    .line 14
    .line 15
    invoke-static {v1, v6}, Lkotlin/text/StringsKt;->x(Ljava/lang/String;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    const/4 v7, 0x0

    .line 20
    if-nez v6, :cond_1

    .line 21
    .line 22
    :cond_0
    :goto_0
    const/4 v6, 0x0

    .line 23
    goto/16 :goto_6

    .line 24
    .line 25
    :cond_1
    :try_start_0
    invoke-static {v1}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    const-string v8, " GraphicEQ.txt"

    .line 30
    .line 31
    invoke-static {v6, v8}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    const/4 v9, 0x1

    .line 36
    if-eqz v8, :cond_2

    .line 37
    .line 38
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    add-int/lit8 v8, v8, -0xe

    .line 43
    .line 44
    invoke-virtual {v6, v7, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    const/4 v15, 0x0

    .line 49
    :goto_1
    move-object v13, v6

    .line 50
    goto :goto_2

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    const/4 v6, 0x0

    .line 53
    goto/16 :goto_7

    .line 54
    .line 55
    :cond_2
    const-string v8, " ParametricEQ.txt"

    .line 56
    .line 57
    invoke-static {v6, v8}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    if-eqz v8, :cond_0

    .line 62
    .line 63
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    add-int/lit8 v8, v8, -0x11

    .line 68
    .line 69
    invoke-virtual {v6, v7, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    const/4 v15, 0x1

    .line 74
    goto :goto_1

    .line 75
    :goto_2
    invoke-static {v13}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_3

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    const-string v6, ""

    .line 83
    .line 84
    invoke-static {v1}, Lׅ/uh;->z(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    if-eqz v8, :cond_7

    .line 89
    .line 90
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    if-nez v10, :cond_4

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_4
    invoke-static {v8}, Lׅ/uh;->z(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    if-eqz v8, :cond_7

    .line 102
    .line 103
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    if-nez v10, :cond_5

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_5
    invoke-static {v8}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v10

    .line 114
    invoke-static {v8}, Lׅ/uh;->z(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    if-eqz v8, :cond_7

    .line 119
    .line 120
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 121
    .line 122
    .line 123
    move-result v11

    .line 124
    if-nez v11, :cond_6

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_6
    invoke-static {v8}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    invoke-static {v8}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    if-nez v11, :cond_7

    .line 136
    .line 137
    new-instance v6, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v8, " "

    .line 146
    .line 147
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    :cond_7
    :goto_3
    invoke-static {v6}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    const/16 v8, 0x5f

    .line 166
    .line 167
    const/16 v10, 0x20

    .line 168
    .line 169
    invoke-static {v6, v8, v10}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 174
    .line 175
    .line 176
    move-result v8

    .line 177
    if-lez v8, :cond_8

    .line 178
    .line 179
    new-instance v8, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v6, v7}, Ljava/lang/String;->charAt(I)C

    .line 185
    .line 186
    .line 187
    move-result v10

    .line 188
    invoke-static {v10}, Lkotlin/text/CharsKt;->x(C)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v6, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v6

    .line 206
    :cond_8
    move-object v14, v6

    .line 207
    iget-wide v10, v0, Lׅ/zb2;->X:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 208
    .line 209
    const-wide/16 v16, 0x0

    .line 210
    .line 211
    cmp-long v6, v10, v16

    .line 212
    .line 213
    if-ltz v6, :cond_12

    .line 214
    .line 215
    const/4 v6, 0x0

    .line 216
    :try_start_1
    iget-wide v7, v0, Lׅ/zb2;->A:J

    .line 217
    .line 218
    cmp-long v12, v10, v7

    .line 219
    .line 220
    if-gez v12, :cond_13

    .line 221
    .line 222
    iget-object v7, v0, Lׅ/zb2;->B:Lcom/auris/audioplayer/jni/Zip;

    .line 223
    .line 224
    invoke-virtual {v7, v10, v11}, Lcom/auris/audioplayer/jni/Zip;->A(J)J

    .line 225
    .line 226
    .line 227
    move-result-wide v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 228
    const-string v10, " pathInZip="

    .line 229
    .line 230
    cmp-long v11, v7, v16

    .line 231
    .line 232
    if-lez v11, :cond_11

    .line 233
    .line 234
    const-wide/32 v11, 0x10000

    .line 235
    .line 236
    .line 237
    cmp-long v16, v7, v11

    .line 238
    .line 239
    if-lez v16, :cond_9

    .line 240
    .line 241
    goto/16 :goto_5

    .line 242
    .line 243
    :cond_9
    move-object/from16 v11, p0

    .line 244
    .line 245
    :try_start_2
    iget-boolean v3, v11, Lׅ/na;->B:Z

    .line 246
    .line 247
    if-eqz v3, :cond_a

    .line 248
    .line 249
    goto/16 :goto_6

    .line 250
    .line 251
    :cond_a
    invoke-virtual {v0}, Lׅ/zb2;->А()[B

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-static {v0}, Lkotlin/text/StringsKt;->decodeToString([B)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    new-instance v3, Ljava/io/BufferedReader;

    .line 260
    .line 261
    new-instance v7, Ljava/io/StringReader;

    .line 262
    .line 263
    invoke-direct {v7, v0}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-direct {v3, v7}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 267
    .line 268
    .line 269
    const/4 v0, 0x0

    .line 270
    move-object/from16 v7, p5

    .line 271
    .line 272
    invoke-static {v3, v0, v7}, Lׅ/cy0;->G(Ljava/io/BufferedReader;Ljava/lang/String;Lׅ/np;)Lׅ/pr;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    if-nez v0, :cond_b

    .line 277
    .line 278
    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 283
    .line 284
    .line 285
    return v6

    .line 286
    :catchall_1
    move-exception v0

    .line 287
    goto/16 :goto_7

    .line 288
    .line 289
    :cond_b
    invoke-virtual {v0}, Lׅ/pr;->К()Z

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    if-eq v3, v15, :cond_c

    .line 294
    .line 295
    invoke-virtual {v0}, Lׅ/pr;->К()Z

    .line 296
    .line 297
    .line 298
    move-result v3

    .line 299
    new-instance v5, Ljava/lang/StringBuilder;

    .line 300
    .line 301
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    const-string v3, " != parametric="

    .line 308
    .line 309
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    invoke-static {v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 326
    .line 327
    .line 328
    :cond_c
    iget-object v3, v0, Lׅ/pr;->X:[Lcom/auris/dsp/data/Band;

    .line 329
    .line 330
    array-length v4, v3

    .line 331
    const/4 v5, 0x0

    .line 332
    :goto_4
    if-ge v5, v4, :cond_e

    .line 333
    .line 334
    aget-object v7, v3, v5

    .line 335
    .line 336
    iget-boolean v8, v7, Lcom/auris/dsp/data/Band;->A:Z

    .line 337
    .line 338
    if-eqz v8, :cond_d

    .line 339
    .line 340
    invoke-virtual {v7, v9}, Lcom/auris/dsp/data/Band;->К(Z)Z

    .line 341
    .line 342
    .line 343
    :cond_d
    add-int/lit8 v5, v5, 0x1

    .line 344
    .line 345
    goto :goto_4

    .line 346
    :cond_e
    if-eqz v15, :cond_f

    .line 347
    .line 348
    const/4 v3, 0x0

    .line 349
    invoke-virtual {v0, v3}, Lׅ/pr;->H(F)V

    .line 350
    .line 351
    .line 352
    :cond_f
    move-object/from16 v3, p6

    .line 353
    .line 354
    invoke-virtual {v3, v0}, Lׅ/qr;->Х(Lׅ/pr;)Lׅ/v81;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    if-nez v0, :cond_10

    .line 359
    .line 360
    new-instance v0, Ljava/lang/StringBuilder;

    .line 361
    .line 362
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 363
    .line 364
    .line 365
    const-string v3, "handleZipFile FAILED to serialize model pathInZip="

    .line 366
    .line 367
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 378
    .line 379
    .line 380
    return v6

    .line 381
    :cond_10
    invoke-virtual {v0}, Lׅ/pw0;->x()[B

    .line 382
    .line 383
    .line 384
    move-result-object v16

    .line 385
    move-object/from16 v12, p3

    .line 386
    .line 387
    move-object v10, v11

    .line 388
    move-object/from16 v11, p4

    .line 389
    .line 390
    invoke-virtual/range {v10 .. v16}, Lׅ/na;->А(Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;Ljava/lang/String;Z[B)Z

    .line 391
    .line 392
    .line 393
    move-result v0

    .line 394
    return v0

    .line 395
    :cond_11
    :goto_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 396
    .line 397
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 414
    .line 415
    .line 416
    return v6

    .line 417
    :cond_12
    const/4 v6, 0x0

    .line 418
    :cond_13
    new-instance v3, Ljava/lang/AssertionError;

    .line 419
    .line 420
    iget-wide v4, v0, Lׅ/zb2;->X:J

    .line 421
    .line 422
    invoke-direct {v3, v4, v5}, Ljava/lang/AssertionError;-><init>(J)V

    .line 423
    .line 424
    .line 425
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 426
    :goto_6
    return v6

    .line 427
    :goto_7
    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 428
    .line 429
    .line 430
    return v6
.end method
