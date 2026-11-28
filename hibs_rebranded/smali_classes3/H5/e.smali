.class public LH5/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH5/e$d;,
        LH5/e$c;
    }
.end annotation


# static fields
.field public static final c:Ljava/lang/String; = "music_info"

.field public static final d:Ljava/lang/String; = "music_id"

.field public static final e:Ljava/lang/String; = "imgUrl"

.field public static final f:Ljava/lang/String; = "music_name"

.field public static final g:Ljava/lang/String; = "singer"

.field public static final h:Ljava/lang/String; = "album_name"

.field public static final i:Ljava/lang/String; = "lrc_path"

.field public static final j:Ljava/lang/String; = "lrc"

.field public static final k:Ljava/lang/String; = "fetch_id"

.field public static final l:Ljava/lang/String; = "local_path"

.field public static final m:Ljava/lang/String; = "HAS_LOCAL"

.field public static final n:Ljava/lang/String; = "music_name_search"

.field public static final o:Ljava/lang/String; = "singer_name_search"

.field public static final p:Ljava/lang/String; = "album_name_search"

.field public static final q:Ljava/lang/String; = "audio_from_where"

.field public static final r:Ljava/lang/String; = "CREATE TABLE IF NOT EXISTS music_info( music_id char PRIMARY KEY, imgUrl char , music_name char , singer char , album_name char , music_name_search char , singer_name_search char , album_name_search char , audio_from_where char , local_path char , fetch_id char , lrc text , HAS_LOCAL int , lrc_path char )"

.field public static final s:Ljava/lang/String; = "DROP TABLE IF EXISTS music_info"

.field public static final t:Ljava/lang/String; = "DELETE FROM music_info"


# instance fields
.field public a:Lorg/apache/log4j/Logger;

.field public b:Ljava/util/concurrent/ExecutorService;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-class v0, LH5/e;

    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    move-result-object v0

    iput-object v0, p0, LH5/e;->a:Lorg/apache/log4j/Logger;

    return-void
.end method

.method public synthetic constructor <init>(LH5/e$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LH5/e;-><init>()V

    return-void
.end method

.method public static synthetic a(LH5/e;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)J
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LH5/e;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static e()LH5/e;
    .locals 1

    .line 1
    invoke-static {}, LH5/e$d;->a()LH5/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public b(Landroid/database/Cursor;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "music_name"

    .line 7
    .line 8
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicName(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "album_name"

    .line 20
    .line 21
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setAlbumName(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "lrc_path"

    .line 33
    .line 34
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLrcPath(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v1, "music_id"

    .line 46
    .line 47
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicId(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v1, "imgUrl"

    .line 59
    .line 60
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setImgUrl(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string v1, "singer"

    .line 72
    .line 73
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSinger(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string v1, "local_path"

    .line 85
    .line 86
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLocalPath(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    const-string v1, "lrc"

    .line 98
    .line 99
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLrc(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    const-string v1, "fetch_id"

    .line 111
    .line 112
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFetchId(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const-string v1, "HAS_LOCAL"

    .line 124
    .line 125
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    const/4 v2, 0x1

    .line 134
    if-ne v1, v2, :cond_0

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_0
    const/4 v2, 0x0

    .line 138
    :goto_0
    invoke-virtual {v0, v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setHasLocal(Z)V

    .line 139
    .line 140
    .line 141
    const-string v1, "music_name_search"

    .line 142
    .line 143
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicNameSearch(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const-string v1, "singer_name_search"

    .line 155
    .line 156
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSingerNameSearch(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    const-string v1, "album_name_search"

    .line 168
    .line 169
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setAlbumNameSearch(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string v1, "audio_from_where"

    .line 181
    .line 182
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFromWhere(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    return-object v0
.end method

.method public c(Landroid/database/Cursor;)Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/database/Cursor;",
            ")",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LH5/e;->b(Landroid/database/Cursor;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-object v0
.end method

.method public d(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LH5/c;->g(Landroid/content/Context;)LH5/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "music_id=?"

    .line 14
    .line 15
    filled-new-array {p1}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v2, "music_info"

    .line 20
    .line 21
    invoke-virtual {v0, v2, v1, p1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 10

    .line 1
    invoke-static {p1}, LF5/b;->k(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_1
    invoke-static {v0}, LH5/c;->g(Landroid/content/Context;)LH5/c;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    :try_start_0
    const-string v3, "music_info"

    .line 25
    .line 26
    const-string v5, "music_id=? "

    .line 27
    .line 28
    filled-new-array {p1}, [Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v9, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    invoke-virtual/range {v2 .. v9}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 37
    .line 38
    .line 39
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 40
    :try_start_1
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-lez v0, :cond_2

    .line 51
    .line 52
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0, p1}, LH5/e;->b(Landroid/database/Cursor;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 59
    .line 60
    .line 61
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 63
    .line 64
    .line 65
    return-object v0

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object v1, p1

    .line 68
    goto :goto_3

    .line 69
    :catch_0
    move-exception v0

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :catchall_1
    move-exception v0

    .line 76
    goto :goto_3

    .line 77
    :catch_1
    move-exception v0

    .line 78
    move-object p1, v1

    .line 79
    :goto_1
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    .line 81
    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    :goto_2
    return-object v1

    .line 86
    :goto_3
    if-eqz v1, :cond_4

    .line 87
    .line 88
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 89
    .line 90
    .line 91
    :cond_4
    throw v0
.end method

.method public g()Ljava/util/HashMap;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-static {v0}, LH5/c;->g(Landroid/content/Context;)LH5/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :try_start_0
    const-string v2, "select * from music_info"

    .line 18
    .line 19
    invoke-virtual {v0, v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 20
    .line 21
    .line 22
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->isClosed()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-lez v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, v0}, LH5/e;->c(Landroid/database/Cursor;)Ljava/util/HashMap;

    .line 38
    .line 39
    .line 40
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 42
    .line 43
    .line 44
    return-object v1

    .line 45
    :catchall_0
    move-exception v1

    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception v2

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    if-eqz v0, :cond_2

    .line 50
    .line 51
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :catchall_1
    move-exception v0

    .line 56
    move-object v3, v1

    .line 57
    move-object v1, v0

    .line 58
    move-object v0, v3

    .line 59
    goto :goto_3

    .line 60
    :catch_1
    move-exception v2

    .line 61
    move-object v0, v1

    .line 62
    :goto_1
    :try_start_2
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 63
    .line 64
    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    :goto_2
    return-object v1

    .line 69
    :goto_3
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 72
    .line 73
    .line 74
    :cond_3
    throw v1
.end method

.method public h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->addFakeUrl(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const-string v2, "defaultImg"

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v3, v1

    .line 37
    :goto_0
    invoke-virtual {p1, v3}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setImgUrl(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    :cond_1
    invoke-virtual {p1, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFetchId(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1}, LH5/e;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/Util;->isUiThread()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, LH5/e;->b:Ljava/util/concurrent/ExecutorService;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LH5/e;->b:Ljava/util/concurrent/ExecutorService;

    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, LH5/e;->b:Ljava/util/concurrent/ExecutorService;

    .line 21
    .line 22
    new-instance v1, LH5/e$a;

    .line 23
    .line 24
    invoke-direct {v1, p0, p1}, LH5/e$a;-><init>(LH5/e;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-virtual {p0, p1}, LH5/e;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)J

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void
.end method

.method public j(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LH5/e$c;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/Util;->isUiThread()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LH5/e;->b:Ljava/util/concurrent/ExecutorService;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LH5/e;->b:Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LH5/e;->b:Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    new-instance v1, LH5/e$b;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1, p2}, LH5/e$b;-><init>(LH5/e;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LH5/e$c;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p0, p1}, LH5/e;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    invoke-interface {p2, v0, v1}, LH5/e$c;->a(J)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public final k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)J
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LF5/b;->k(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->equals(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, LH5/e;->a:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "putMusicInfoToDB check same , don\'t put "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const-wide/16 v0, -0x2

    .line 44
    .line 45
    return-wide v0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_0
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0}, LH5/c;->g(Landroid/content/Context;)LH5/c;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, Landroid/content/ContentValues;

    .line 62
    .line 63
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v2, "album_name"

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string v2, "music_name"

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string v2, "lrc_path"

    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrcPath()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const-string v2, "music_id"

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const-string v2, "imgUrl"

    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const-string v2, "singer"

    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSinger()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    const-string v2, "local_path"

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    const-string v2, "lrc"

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrc()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    const-string v2, "fetch_id"

    .line 139
    .line 140
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string v2, "HAS_LOCAL"

    .line 148
    .line 149
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->isHasLocal()Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 158
    .line 159
    .line 160
    const-string v2, "music_name_search"

    .line 161
    .line 162
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicNameSearch()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    const-string v2, "singer_name_search"

    .line 170
    .line 171
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSingerNameSearch()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    const-string v2, "album_name_search"

    .line 179
    .line 180
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumNameSearch()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    const-string v2, "audio_from_where"

    .line 188
    .line 189
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFromWhere()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-static {v2, p1}, LF5/b;->r(Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 201
    .line 202
    .line 203
    const-string p1, "music_info"

    .line 204
    .line 205
    const/4 v2, 0x0

    .line 206
    invoke-virtual {v0, p1, v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->replace(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 207
    .line 208
    .line 209
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 210
    return-wide v0

    .line 211
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 212
    .line 213
    .line 214
    const-wide/16 v0, -0x1

    .line 215
    .line 216
    return-wide v0
.end method
