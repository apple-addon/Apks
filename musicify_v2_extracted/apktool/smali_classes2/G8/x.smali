.class public final LG8/x;
.super Landroid/database/sqlite/SQLiteOpenHelper;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG8/x$a;
    }
.end annotation


# instance fields
.field public final a:LXh/b;

.field public final b:Ljava/util/concurrent/ExecutorService;

.field public c:Landroid/database/Cursor;

.field public d:Ls8/a;

.field public final e:Ljava/util/LinkedHashSet;

.field public final f:Ljava/util/LinkedHashSet;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/download/controller/DownloadService;Ljava/lang/String;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x8

    .line 3
    .line 4
    invoke-direct {p0, p1, p2, v0, v1}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 5
    .line 6
    .line 7
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LG8/x;->e:Ljava/util/LinkedHashSet;

    .line 13
    .line 14
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LG8/x;->f:Ljava/util/LinkedHashSet;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->getVersion()I

    .line 33
    .line 34
    .line 35
    new-instance p1, LXh/b;

    .line 36
    .line 37
    invoke-direct {p1}, LXh/b;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, LG8/x;->a:LXh/b;

    .line 41
    .line 42
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, LG8/x;->b:Ljava/util/concurrent/ExecutorService;

    .line 47
    .line 48
    iput-object v0, p0, LG8/x;->c:Landroid/database/Cursor;

    .line 49
    .line 50
    return-void
.end method

.method public static u(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 3

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const-string v0, "DELETE FROM downloadable_item;"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    if-eqz p0, :cond_1

    .line 9
    .line 10
    const-string v0, "DELETE FROM downloadable_album;"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    if-eqz p0, :cond_2

    .line 16
    .line 17
    const-string v0, "DELETE FROM downloadable_playlist;"

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_2
    if-eqz p0, :cond_3

    .line 23
    .line 24
    const-string v0, "DROP INDEX IF EXISTS downloadable_item_playback_id;"

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_3
    if-eqz p0, :cond_4

    .line 30
    .line 31
    const-string v0, "DROP INDEX IF EXISTS downloadable_item_album_id;"

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_4
    if-eqz p0, :cond_5

    .line 37
    .line 38
    const-string v0, "DROP INDEX IF EXISTS downloadable_item_playlist_id;"

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_5
    if-eqz p0, :cond_6

    .line 44
    .line 45
    const-string v0, "DROP INDEX IF EXISTS downloadable_album_id;"

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_6
    if-eqz p0, :cond_7

    .line 51
    .line 52
    const-string v0, "DROP INDEX IF EXISTS downloadable_playlist_global_id;"

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :cond_7
    const-string v0, "Exception in dropSchema "

    .line 58
    .line 59
    if-eqz p0, :cond_8

    .line 60
    .line 61
    :try_start_0
    const-string v1, "DROP INDEX IF EXISTS downloadable_item_artist_id;"

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catch_0
    move-exception v1

    .line 68
    goto :goto_1

    .line 69
    :cond_8
    :goto_0
    if-eqz p0, :cond_9

    .line 70
    .line 71
    const-string v1, "DROP INDEX IF EXISTS downloadable_artist_id;"

    .line 72
    .line 73
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    new-instance v2, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-static {v1}, Ldc/c;->e(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_9
    :goto_2
    if-eqz p0, :cond_a

    .line 97
    .line 98
    const-string v1, "DROP TRIGGER IF EXISTS max_retry_count;"

    .line 99
    .line 100
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    :cond_a
    if-eqz p0, :cond_b

    .line 104
    .line 105
    const-string v1, "DROP TRIGGER IF EXISTS deorphan_downloadable_album;"

    .line 106
    .line 107
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    :cond_b
    if-eqz p0, :cond_c

    .line 111
    .line 112
    const-string v1, "DROP TRIGGER IF EXISTS deorphan_downloadable_playlist;"

    .line 113
    .line 114
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_c
    if-eqz p0, :cond_d

    .line 118
    .line 119
    :try_start_1
    const-string v1, "DROP TRIGGER IF EXISTS deorphan_downloadable_artist;"

    .line 120
    .line 121
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :catch_1
    move-exception v1

    .line 126
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    new-instance v2, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-static {v1}, Ldc/c;->e(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :cond_d
    :goto_3
    if-eqz p0, :cond_e

    .line 146
    .line 147
    const-string v1, "DROP TABLE IF EXISTS downloadable_item;"

    .line 148
    .line 149
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    :cond_e
    if-eqz p0, :cond_f

    .line 153
    .line 154
    const-string v1, "DROP TABLE IF EXISTS downloadable_album;"

    .line 155
    .line 156
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    :cond_f
    if-eqz p0, :cond_10

    .line 160
    .line 161
    const-string v1, "DROP TABLE IF EXISTS downloadable_playlist;"

    .line 162
    .line 163
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    :cond_10
    if-eqz p0, :cond_11

    .line 167
    .line 168
    :try_start_2
    const-string v1, "DROP TABLE IF EXISTS downloadable_artist;"

    .line 169
    .line 170
    invoke-virtual {p0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 171
    .line 172
    .line 173
    goto :goto_4

    .line 174
    :catch_2
    move-exception v1

    .line 175
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    new-instance v2, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-static {v0}, Ldc/c;->e(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    :cond_11
    :goto_4
    invoke-static {p0}, LE/a;->d(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 195
    .line 196
    .line 197
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    new-instance v0, LG8/c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LG8/c;-><init>(LG8/x;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LMh/j;

    .line 7
    .line 8
    invoke-direct {v1, v0}, LMh/j;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LWh/a;->a:LOh/o;

    .line 12
    .line 13
    new-instance v0, LOh/d;

    .line 14
    .line 15
    iget-object p0, p0, LG8/x;->b:Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    invoke-direct {v0, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    sget-object v0, LG8/x$b;->a:LG8/x$b;

    .line 25
    .line 26
    sget-object v1, LG8/x$c;->a:LG8/x$c;

    .line 27
    .line 28
    invoke-virtual {p0, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final declared-synchronized b()Ljava/util/ArrayList;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "SELECT * FROM  downloadable_item "

    .line 14
    .line 15
    invoke-virtual {v0, v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-static {v1}, LG/b;->g(Landroid/database/Cursor;)LH8/b;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-interface {v1}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    :goto_1
    monitor-exit p0

    .line 52
    return-object v0

    .line 53
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    throw v0
.end method

.method public final c(Lcom/apple/android/music/model/BaseContentItem;)LG8/A;
    .locals 3

    .line 1
    const-string v0, "contentItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sget-object v1, LG8/A;->NONE:LG8/A;

    .line 11
    .line 12
    const/16 v2, 0x1b

    .line 13
    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    const/16 v2, 0x1e

    .line 17
    .line 18
    if-eq v0, v2, :cond_0

    .line 19
    .line 20
    const/16 v2, 0x24

    .line 21
    .line 22
    if-eq v0, v2, :cond_0

    .line 23
    .line 24
    packed-switch v0, :pswitch_data_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_0
    const-string v0, "downloadable_artist"

    .line 29
    .line 30
    invoke-virtual {p0, p1, v0}, LG8/x;->t(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)LG8/A;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    goto :goto_0

    .line 35
    :pswitch_1
    const-string v0, "downloadable_playlist"

    .line 36
    .line 37
    invoke-virtual {p0, p1, v0}, LG8/x;->t(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)LG8/A;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    goto :goto_0

    .line 42
    :pswitch_2
    const-string v0, "downloadable_album"

    .line 43
    .line 44
    invoke-virtual {p0, p1, v0}, LG8/x;->t(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)LG8/A;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    :pswitch_3
    const-string v0, "downloadable_item"

    .line 50
    .line 51
    invoke-virtual {p0, p1, v0}, LG8/x;->t(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)LG8/A;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, LG8/A;->a()I

    .line 62
    .line 63
    .line 64
    return-object v1

    .line 65
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public final h()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "SELECT COUNT(*) FROM  downloadable_item"

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "rawQuery(...)"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 26
    .line 27
    .line 28
    return v0
.end method

.method public final i(LC8/c;)V
    .locals 1

    .line 1
    const-string v0, "downloadEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LC8/c;->a:LC8/c$a;

    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    new-instance v0, LG8/n;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, LG8/n;-><init>(LG8/x;LC8/c;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, LMh/j;

    .line 17
    .line 18
    invoke-direct {p1, v0}, LMh/j;-><init>(Ljava/util/concurrent/Callable;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LWh/a;->a:LOh/o;

    .line 22
    .line 23
    new-instance v0, LOh/d;

    .line 24
    .line 25
    iget-object p0, p0, LG8/x;->b:Ljava/util/concurrent/ExecutorService;

    .line 26
    .line 27
    invoke-direct {v0, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    sget-object p1, LG8/x$e;->a:LG8/x$e;

    .line 35
    .line 36
    sget-object v0, LG8/x$f;->a:LG8/x$f;

    .line 37
    .line 38
    invoke-virtual {p0, p1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final j(Lcom/apple/android/music/model/BasePlaybackItem;JZ)Z
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, -0x1

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    if-eq v0, v3, :cond_5

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    if-eq v0, v5, :cond_4

    .line 13
    .line 14
    const/4 v5, 0x3

    .line 15
    if-eq v0, v5, :cond_0

    .line 16
    .line 17
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v5, "getSubscriptionStoreId(...)"

    .line 40
    .line 41
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 45
    .line 46
    .line 47
    move-result-wide v5

    .line 48
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 60
    .line 61
    .line 62
    move-result-wide v5

    .line 63
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    move-object v0, v4

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCloudId()J

    .line 71
    .line 72
    .line 73
    move-result-wide v5

    .line 74
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_1

    .line 79
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 86
    .line 87
    .line 88
    move-result-wide v5

    .line 89
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :goto_1
    new-instance v5, Landroid/content/ContentValues;

    .line 94
    .line 95
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 99
    .line 100
    .line 101
    move-result-wide v6

    .line 102
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    const-string v7, "persistent_id"

    .line 107
    .line 108
    invoke-virtual {v5, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 109
    .line 110
    .line 111
    const-string v6, "playback_id"

    .line 112
    .line 113
    invoke-virtual {v5, v6, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const-string v6, "playback_endpoint_type"

    .line 125
    .line 126
    invoke-virtual {v5, v6, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    const-string v6, "media_type"

    .line 138
    .line 139
    invoke-virtual {v5, v6, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 140
    .line 141
    .line 142
    const-string v0, "title"

    .line 143
    .line 144
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    invoke-virtual {v5, v0, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    .line 152
    .line 153
    .line 154
    move-result-wide v6

    .line 155
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    const-string v6, "album_persistent_id"

    .line 160
    .line 161
    invoke-virtual {v5, v6, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 162
    .line 163
    .line 164
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    const-string p3, "playlist_persistent_id"

    .line 169
    .line 170
    invoke-virtual {v5, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 171
    .line 172
    .line 173
    const-string p2, "artist_id"

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p3

    .line 179
    invoke-virtual {v5, p2, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    const-string p2, "artist_name"

    .line 183
    .line 184
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p3

    .line 188
    invoke-virtual {v5, p2, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    iget p2, p1, Lcom/apple/android/music/model/BasePlaybackItem;->trackNumber:I

    .line 192
    .line 193
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    const-string p3, "track_number"

    .line 198
    .line 199
    invoke-virtual {v5, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 200
    .line 201
    .line 202
    iget p2, p1, Lcom/apple/android/music/model/BasePlaybackItem;->discNumber:I

    .line 203
    .line 204
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    const-string p3, "disc_number"

    .line 209
    .line 210
    invoke-virtual {v5, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 211
    .line 212
    .line 213
    if-eqz p4, :cond_6

    .line 214
    .line 215
    sget-object p2, LG8/A;->PAUSED:LG8/A;

    .line 216
    .line 217
    :goto_2
    invoke-virtual {p2}, LG8/A;->a()I

    .line 218
    .line 219
    .line 220
    move-result p2

    .line 221
    goto :goto_3

    .line 222
    :cond_6
    sget-object p2, LG8/A;->IDLE:LG8/A;

    .line 223
    .line 224
    goto :goto_2

    .line 225
    :goto_3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    const-string p3, "download_state"

    .line 230
    .line 231
    invoke-virtual {v5, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 232
    .line 233
    .line 234
    const/4 p2, 0x0

    .line 235
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    .line 237
    .line 238
    move-result-object p3

    .line 239
    const-string p4, "download_progress"

    .line 240
    .line 241
    invoke-virtual {v5, p4, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 242
    .line 243
    .line 244
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 245
    .line 246
    .line 247
    move-result-object p3

    .line 248
    const-string p4, "file_size"

    .line 249
    .line 250
    invoke-virtual {v5, p4, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 251
    .line 252
    .line 253
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 254
    .line 255
    .line 256
    move-result-object p3

    .line 257
    const-string p4, "retry_count"

    .line 258
    .line 259
    invoke-virtual {v5, p4, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 260
    .line 261
    .line 262
    const-string p3, "artwork_token"

    .line 263
    .line 264
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtworkToken()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p4

    .line 268
    invoke-virtual {v5, p3, p4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->isExplicit()Z

    .line 272
    .line 273
    .line 274
    move-result p3

    .line 275
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    .line 277
    .line 278
    move-result-object p3

    .line 279
    const-string p4, "explicit_content"

    .line 280
    .line 281
    invoke-virtual {v5, p4, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 282
    .line 283
    .line 284
    const-string p3, "download_params"

    .line 285
    .line 286
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadParams()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object p4

    .line 290
    invoke-virtual {v5, p3, p4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->hasLyrics()Z

    .line 294
    .line 295
    .line 296
    move-result p3

    .line 297
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 298
    .line 299
    .line 300
    move-result-object p3

    .line 301
    const-string p4, "has_lyrics"

    .line 302
    .line 303
    invoke-virtual {v5, p4, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 307
    .line 308
    .line 309
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 313
    .line 314
    .line 315
    move-result-object p0

    .line 316
    const-string p1, "downloadable_item"

    .line 317
    .line 318
    invoke-virtual {p0, p1, v4, v5}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 319
    .line 320
    .line 321
    move-result-wide p0

    .line 322
    cmp-long p0, p0, v1

    .line 323
    .line 324
    if-lez p0, :cond_7

    .line 325
    .line 326
    return v3

    .line 327
    :cond_7
    return p2
.end method

.method public final k(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p0, p0, LG8/x;->d:Ls8/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance p0, LG8/a;

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v1, "DownloadQueueImpl "

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v0, "errorMessage"

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final l(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 6

    .line 1
    new-instance v0, LC8/h;

    .line 2
    .line 3
    sget-object v1, LC8/h$a;->ON_COLLECTION_DOWNLOADING:LC8/h$a;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v5, 0x6

    .line 8
    move-object v4, p1

    .line 9
    invoke-direct/range {v0 .. v5}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LG8/x;->a:LXh/b;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final m()V
    .locals 3

    .line 1
    iget-object p0, p0, LG8/x;->d:Ls8/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance v0, LB8/a;

    .line 6
    .line 7
    sget-object v1, LB8/a$a;->ERROR_EXPLICIT_ITEM_DETECTED:LB8/a$a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, v2}, LB8/a;-><init>(LB8/a$a;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ls8/a;->b(LB8/a;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final n(Lcom/apple/android/music/model/BasePlaybackItem;Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 3

    .line 1
    sget-object v0, LC8/h$a;->ON_ITEM_ADDED:LC8/h$a;

    .line 2
    .line 3
    invoke-static {p1}, LG/b;->h(Lcom/apple/android/music/model/BasePlaybackItem;)LH8/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v1, LC8/h;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v1, v0, p1, v2, p2}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LG8/x;->a:LXh/b;

    .line 18
    .line 19
    invoke-virtual {p0, v1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final o(LH8/b;)V
    .locals 8

    .line 1
    iget-object v0, p1, LH8/b;->e:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, LC8/h;

    .line 4
    .line 5
    sget-object v2, LC8/h$a;->ON_ITEM_REMOVED:LC8/h$a;

    .line 6
    .line 7
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const/16 v6, 0xc

    .line 14
    .line 15
    invoke-direct/range {v1 .. v6}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LG8/x;->a:LXh/b;

    .line 19
    .line 20
    invoke-virtual {p1, v1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v0, "SELECT COUNT(*) FROM  downloadable_item"

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {p0, v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const-string v0, "rawQuery(...)"

    .line 35
    .line 36
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/4 v1, 0x1

    .line 48
    if-ge v0, v1, :cond_0

    .line 49
    .line 50
    new-instance v2, LC8/h;

    .line 51
    .line 52
    sget-object v3, LC8/h$a;->ON_QUEUE_CONSUMED:LC8/h$a;

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    const/16 v7, 0xe

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-direct/range {v2 .. v7}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v2}, LXh/b;->c(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    invoke-static {p1}, LE/a;->d(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onOpen(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/database/sqlite/SQLiteOpenHelper;->onOpen(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, v0}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p1}, LG8/x;->u(Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p1

    .line 6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance p2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string p3, "onUpgrade ERROR msg: "

    .line 16
    .line 17
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final p(I)V
    .locals 6

    .line 1
    new-instance v0, LC8/h;

    .line 2
    .line 3
    sget-object v1, LC8/h$a;->ON_ITEMS_ADDED:LC8/h$a;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/16 v5, 0xa

    .line 8
    .line 9
    move v3, p1

    .line 10
    invoke-direct/range {v0 .. v5}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LG8/x;->a:LXh/b;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final r()V
    .locals 6

    .line 1
    new-instance v0, LC8/h;

    .line 2
    .line 3
    sget-object v1, LC8/h$a;->ON_QUEUE_CHANGED:LC8/h$a;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/16 v5, 0xe

    .line 9
    .line 10
    invoke-direct/range {v0 .. v5}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LG8/x;->a:LXh/b;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final t(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)LG8/A;
    .locals 4

    .line 1
    const-string v0, "SELECT "

    .line 2
    .line 3
    sget-object v1, LG8/A;->NONE:LG8/A;

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_5

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    new-instance v2, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, ".download_state FROM "

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v0, " WHERE "

    .line 45
    .line 46
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string p2, ".persistent_id = ?"

    .line 53
    .line 54
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 62
    .line 63
    .line 64
    move-result-wide v2

    .line 65
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    filled-new-array {v0}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p0, p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    const-string p2, "rawQuery(...)"

    .line 78
    .line 79
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-eqz p2, :cond_4

    .line 87
    .line 88
    const/4 p2, 0x0

    .line 89
    invoke-interface {p0, p2}, Landroid/database/Cursor;->getInt(I)I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    sget-object v0, LG8/A;->IDLE:LG8/A;

    .line 94
    .line 95
    invoke-virtual {v0}, LG8/A;->a()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-ne p2, v2, :cond_0

    .line 100
    .line 101
    :goto_0
    move-object v1, v0

    .line 102
    goto :goto_1

    .line 103
    :cond_0
    sget-object v0, LG8/A;->DOWNLOADING:LG8/A;

    .line 104
    .line 105
    invoke-virtual {v0}, LG8/A;->a()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-ne p2, v2, :cond_1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    sget-object v0, LG8/A;->DOWNLOADED:LG8/A;

    .line 113
    .line 114
    invoke-virtual {v0}, LG8/A;->a()I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-ne p2, v2, :cond_2

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_2
    sget-object v0, LG8/A;->PREPARED:LG8/A;

    .line 122
    .line 123
    invoke-virtual {v0}, LG8/A;->a()I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-ne p2, v2, :cond_3

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_3
    sget-object v0, LG8/A;->PAUSED:LG8/A;

    .line 131
    .line 132
    invoke-virtual {v0}, LG8/A;->a()I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-ne p2, v2, :cond_4

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_4
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-interface {p0}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 143
    .line 144
    .line 145
    :cond_5
    return-object v1

    .line 146
    :catch_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 147
    .line 148
    .line 149
    return-object v1
.end method

.method public final v(Landroid/database/sqlite/SQLiteDatabase;Z)Z
    .locals 5

    .line 1
    const-string v0, "SELECT * FROM  downloadable_item WHERE download_state = "

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p1, :cond_6

    .line 6
    .line 7
    :try_start_0
    iget-object v2, p0, LG8/x;->c:Landroid/database/Cursor;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-interface {v2}, Landroid/database/Cursor;->getPosition()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    move v2, v1

    .line 19
    :goto_0
    iget-object v3, p0, LG8/x;->c:Landroid/database/Cursor;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    :cond_1
    const/4 v3, -0x1

    .line 28
    const/4 v4, 0x1

    .line 29
    if-eq v2, v3, :cond_2

    .line 30
    .line 31
    add-int/2addr v2, v4

    .line 32
    if-ge v2, v1, :cond_2

    .line 33
    .line 34
    if-eqz p2, :cond_3

    .line 35
    .line 36
    :cond_2
    sget-object p2, LG8/A;->IDLE:LG8/A;

    .line 37
    .line 38
    invoke-virtual {p2}, LG8/A;->a()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    new-instance v1, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-virtual {p1, p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, LG8/x;->c:Landroid/database/Cursor;

    .line 60
    .line 61
    :cond_3
    iget-object p1, p0, LG8/x;->c:Landroid/database/Cursor;

    .line 62
    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    invoke-interface {p1}, Landroid/database/Cursor;->getPosition()I

    .line 66
    .line 67
    .line 68
    :cond_4
    iget-object p1, p0, LG8/x;->c:Landroid/database/Cursor;

    .line 69
    .line 70
    if-eqz p1, :cond_5

    .line 71
    .line 72
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 73
    .line 74
    .line 75
    :cond_5
    move v1, v4

    .line 76
    :cond_6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    monitor-exit p0

    .line 79
    return v1

    .line 80
    :goto_1
    monitor-exit p0

    .line 81
    throw p1
.end method

.method public final w(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 1

    .line 1
    const-string v0, "contentItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    new-instance v0, LG8/q;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, LG8/q;-><init>(LG8/x;Lcom/apple/android/music/model/BaseContentItem;)V

    .line 18
    .line 19
    .line 20
    new-instance p1, LMh/j;

    .line 21
    .line 22
    invoke-direct {p1, v0}, LMh/j;-><init>(Ljava/util/concurrent/Callable;)V

    .line 23
    .line 24
    .line 25
    sget-object v0, LWh/a;->a:LOh/o;

    .line 26
    .line 27
    new-instance v0, LOh/d;

    .line 28
    .line 29
    iget-object p0, p0, LG8/x;->b:Ljava/util/concurrent/ExecutorService;

    .line 30
    .line 31
    invoke-direct {v0, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    sget-object p1, LG8/x$g;->a:LG8/x$g;

    .line 39
    .line 40
    sget-object v0, LG8/x$h;->a:LG8/x$h;

    .line 41
    .line 42
    invoke-virtual {p0, p1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 43
    .line 44
    .line 45
    return-void
.end method
