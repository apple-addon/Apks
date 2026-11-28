.class public final Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl$createOpenDelegate$_openDelegate$1;
.super Landroidx/room/x;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;->createOpenDelegate()Landroidx/room/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u0017\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "com/apple/android/music/data/emoji/db/EmojiDatabase_Impl$createOpenDelegate$_openDelegate$1",
        "Landroidx/room/x;",
        "Lo5/a;",
        "connection",
        "",
        "createAllTables",
        "(Lo5/a;)V",
        "dropAllTables",
        "onCreate",
        "onOpen",
        "onPreMigrate",
        "onPostMigrate",
        "Landroidx/room/x$a;",
        "onValidateSchema",
        "(Lo5/a;)Landroidx/room/x$a;",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl$createOpenDelegate$_openDelegate$1;->this$0:Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;

    .line 2
    .line 3
    const-string p1, "e60449237467840479d3f65490ce9fd7"

    .line 4
    .line 5
    const-string v0, "86b285399239a065da9d808cc3f4a2e3"

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {p0, v1, p1, v0}, Landroidx/room/x;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public createAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `emoji_group` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL)"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TABLE IF NOT EXISTS `emoji_sub_group` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `emoji_group_id` INTEGER NOT NULL, `name` TEXT NOT NULL)"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE TABLE IF NOT EXISTS `emoji` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code_point` TEXT NOT NULL, `emoji_group_id` INTEGER NOT NULL, `emoji_subgroup_id` INTEGER NOT NULL, `status` TEXT NOT NULL, `name` TEXT NOT NULL, `has_variation` INTEGER NOT NULL, `variation_of_emoji_id` INTEGER NOT NULL)"

    .line 17
    .line 18
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_emoji_code_point` ON `emoji` (`code_point`)"

    .line 22
    .line 23
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "CREATE VIRTUAL TABLE IF NOT EXISTS `emoji_fts` USING FTS4(`name` TEXT NOT NULL, content=`emoji`)"

    .line 27
    .line 28
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_UPDATE BEFORE UPDATE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END"

    .line 32
    .line 33
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_DELETE BEFORE DELETE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END"

    .line 37
    .line 38
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 39
    .line 40
    .line 41
    const-string p0, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_UPDATE AFTER UPDATE ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END"

    .line 42
    .line 43
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 44
    .line 45
    .line 46
    const-string p0, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_INSERT AFTER INSERT ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END"

    .line 47
    .line 48
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "CREATE TABLE IF NOT EXISTS `emoji_recently_used` (`emoji_code_point` TEXT NOT NULL, `first_time_used_in_millis` INTEGER NOT NULL, `last_time_used_in_millis` INTEGER NOT NULL, PRIMARY KEY(`emoji_code_point`))"

    .line 52
    .line 53
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 54
    .line 55
    .line 56
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 57
    .line 58
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 59
    .line 60
    .line 61
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'e60449237467840479d3f65490ce9fd7\')"

    .line 62
    .line 63
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public dropAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "DROP TABLE IF EXISTS `emoji_group`"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "DROP TABLE IF EXISTS `emoji_sub_group`"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "DROP TABLE IF EXISTS `emoji`"

    .line 17
    .line 18
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "DROP TABLE IF EXISTS `emoji_fts`"

    .line 22
    .line 23
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "DROP TABLE IF EXISTS `emoji_recently_used`"

    .line 27
    .line 28
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onCreate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onOpen(Lo5/a;)V
    .locals 1

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl$createOpenDelegate$_openDelegate$1;->this$0:Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;

    .line 7
    .line 8
    invoke-static {p0, p1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;->access$internalInitInvalidationTracker(Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPostMigrate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_UPDATE BEFORE UPDATE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_DELETE BEFORE DELETE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_UPDATE AFTER UPDATE ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END"

    .line 17
    .line 18
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_INSERT AFTER INSERT ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END"

    .line 22
    .line 23
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onPreMigrate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lue/a;->g(Lo5/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onValidateSchema(Lo5/a;)Landroidx/room/x$a;
    .locals 22

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "connection"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v2, Lj5/j$a;

    .line 14
    .line 15
    const/4 v7, 0x1

    .line 16
    const/4 v3, 0x1

    .line 17
    const-string v4, "id"

    .line 18
    .line 19
    const-string v5, "INTEGER"

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v8, 0x1

    .line 23
    invoke-direct/range {v2 .. v8}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 24
    .line 25
    .line 26
    const-string v3, "id"

    .line 27
    .line 28
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    new-instance v4, Lj5/j$a;

    .line 32
    .line 33
    const/4 v9, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    const-string v6, "name"

    .line 36
    .line 37
    const-string v7, "TEXT"

    .line 38
    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v10, 0x1

    .line 41
    invoke-direct/range {v4 .. v10}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 42
    .line 43
    .line 44
    const-string v2, "name"

    .line 45
    .line 46
    invoke-interface {v1, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 50
    .line 51
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 55
    .line 56
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    .line 57
    .line 58
    .line 59
    new-instance v6, Lj5/j;

    .line 60
    .line 61
    const-string v7, "emoji_group"

    .line 62
    .line 63
    invoke-direct {v6, v7, v1, v4, v5}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v7, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v6, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    const-string v5, "\n Found:\n"

    .line 75
    .line 76
    const/4 v7, 0x0

    .line 77
    if-nez v4, :cond_0

    .line 78
    .line 79
    new-instance v0, Landroidx/room/x$a;

    .line 80
    .line 81
    new-instance v2, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    const-string v3, "emoji_group(com.apple.android.music.data.emoji.db.entities.EmojiGroup).\n Expected:\n"

    .line 84
    .line 85
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-direct {v0, v7, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-object v0

    .line 105
    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 106
    .line 107
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 108
    .line 109
    .line 110
    new-instance v8, Lj5/j$a;

    .line 111
    .line 112
    const/4 v13, 0x1

    .line 113
    const/4 v9, 0x1

    .line 114
    const-string v10, "id"

    .line 115
    .line 116
    const-string v11, "INTEGER"

    .line 117
    .line 118
    const/4 v12, 0x0

    .line 119
    const/4 v14, 0x1

    .line 120
    invoke-direct/range {v8 .. v14}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v1, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    new-instance v9, Lj5/j$a;

    .line 127
    .line 128
    const/4 v10, 0x0

    .line 129
    const-string v11, "emoji_group_id"

    .line 130
    .line 131
    const-string v12, "INTEGER"

    .line 132
    .line 133
    const/4 v13, 0x0

    .line 134
    const/4 v15, 0x1

    .line 135
    invoke-direct/range {v9 .. v15}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 136
    .line 137
    .line 138
    const-string v4, "emoji_group_id"

    .line 139
    .line 140
    invoke-interface {v1, v4, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    new-instance v10, Lj5/j$a;

    .line 144
    .line 145
    const/4 v11, 0x0

    .line 146
    const-string v12, "name"

    .line 147
    .line 148
    const-string v13, "TEXT"

    .line 149
    .line 150
    const/4 v14, 0x0

    .line 151
    const/16 v16, 0x1

    .line 152
    .line 153
    invoke-direct/range {v10 .. v16}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 154
    .line 155
    .line 156
    invoke-interface {v1, v2, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    new-instance v6, Ljava/util/LinkedHashSet;

    .line 160
    .line 161
    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    .line 162
    .line 163
    .line 164
    new-instance v8, Ljava/util/LinkedHashSet;

    .line 165
    .line 166
    invoke-direct {v8}, Ljava/util/LinkedHashSet;-><init>()V

    .line 167
    .line 168
    .line 169
    new-instance v9, Lj5/j;

    .line 170
    .line 171
    const-string v10, "emoji_sub_group"

    .line 172
    .line 173
    invoke-direct {v9, v10, v1, v6, v8}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 174
    .line 175
    .line 176
    invoke-static {v10, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v9, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v6

    .line 184
    if-nez v6, :cond_1

    .line 185
    .line 186
    new-instance v0, Landroidx/room/x$a;

    .line 187
    .line 188
    new-instance v2, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    const-string v3, "emoji_sub_group(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup).\n Expected:\n"

    .line 191
    .line 192
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-direct {v0, v7, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 209
    .line 210
    .line 211
    return-object v0

    .line 212
    :cond_1
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 213
    .line 214
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 215
    .line 216
    .line 217
    new-instance v8, Lj5/j$a;

    .line 218
    .line 219
    const/4 v13, 0x1

    .line 220
    const/4 v9, 0x1

    .line 221
    const-string v10, "id"

    .line 222
    .line 223
    const-string v11, "INTEGER"

    .line 224
    .line 225
    const/4 v12, 0x0

    .line 226
    const/4 v14, 0x1

    .line 227
    invoke-direct/range {v8 .. v14}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 228
    .line 229
    .line 230
    invoke-interface {v1, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    new-instance v9, Lj5/j$a;

    .line 234
    .line 235
    const/4 v10, 0x0

    .line 236
    const-string v11, "code_point"

    .line 237
    .line 238
    const-string v12, "TEXT"

    .line 239
    .line 240
    const/4 v13, 0x0

    .line 241
    const/4 v15, 0x1

    .line 242
    invoke-direct/range {v9 .. v15}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 243
    .line 244
    .line 245
    const-string v3, "code_point"

    .line 246
    .line 247
    invoke-interface {v1, v3, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    new-instance v10, Lj5/j$a;

    .line 251
    .line 252
    const/4 v11, 0x0

    .line 253
    const-string v12, "emoji_group_id"

    .line 254
    .line 255
    const-string v13, "INTEGER"

    .line 256
    .line 257
    const/4 v14, 0x0

    .line 258
    const/16 v16, 0x1

    .line 259
    .line 260
    invoke-direct/range {v10 .. v16}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v1, v4, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    new-instance v11, Lj5/j$a;

    .line 267
    .line 268
    const/4 v12, 0x0

    .line 269
    const-string v13, "emoji_subgroup_id"

    .line 270
    .line 271
    const-string v14, "INTEGER"

    .line 272
    .line 273
    const/4 v15, 0x0

    .line 274
    const/16 v17, 0x1

    .line 275
    .line 276
    invoke-direct/range {v11 .. v17}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 277
    .line 278
    .line 279
    const-string v4, "emoji_subgroup_id"

    .line 280
    .line 281
    invoke-interface {v1, v4, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    new-instance v12, Lj5/j$a;

    .line 285
    .line 286
    const/4 v13, 0x0

    .line 287
    const-string v14, "status"

    .line 288
    .line 289
    const-string v15, "TEXT"

    .line 290
    .line 291
    const/16 v16, 0x0

    .line 292
    .line 293
    const/16 v18, 0x1

    .line 294
    .line 295
    invoke-direct/range {v12 .. v18}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 296
    .line 297
    .line 298
    const-string v4, "status"

    .line 299
    .line 300
    invoke-interface {v1, v4, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    new-instance v13, Lj5/j$a;

    .line 304
    .line 305
    const/4 v14, 0x0

    .line 306
    const-string v15, "name"

    .line 307
    .line 308
    const-string v16, "TEXT"

    .line 309
    .line 310
    const/16 v17, 0x0

    .line 311
    .line 312
    const/16 v19, 0x1

    .line 313
    .line 314
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 315
    .line 316
    .line 317
    invoke-interface {v1, v2, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    new-instance v14, Lj5/j$a;

    .line 321
    .line 322
    const/4 v15, 0x0

    .line 323
    const-string v16, "has_variation"

    .line 324
    .line 325
    const-string v17, "INTEGER"

    .line 326
    .line 327
    const/16 v18, 0x0

    .line 328
    .line 329
    const/16 v20, 0x1

    .line 330
    .line 331
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 332
    .line 333
    .line 334
    const-string v4, "has_variation"

    .line 335
    .line 336
    invoke-interface {v1, v4, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    new-instance v15, Lj5/j$a;

    .line 340
    .line 341
    const/16 v16, 0x0

    .line 342
    .line 343
    const-string v17, "variation_of_emoji_id"

    .line 344
    .line 345
    const-string v18, "INTEGER"

    .line 346
    .line 347
    const/16 v19, 0x0

    .line 348
    .line 349
    const/16 v21, 0x1

    .line 350
    .line 351
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 352
    .line 353
    .line 354
    const-string v4, "variation_of_emoji_id"

    .line 355
    .line 356
    invoke-interface {v1, v4, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 360
    .line 361
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 362
    .line 363
    .line 364
    new-instance v6, Ljava/util/LinkedHashSet;

    .line 365
    .line 366
    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    .line 367
    .line 368
    .line 369
    new-instance v8, Lj5/j$d;

    .line 370
    .line 371
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    const-string v9, "ASC"

    .line 376
    .line 377
    invoke-static {v9}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 378
    .line 379
    .line 380
    move-result-object v9

    .line 381
    const-string v10, "index_emoji_code_point"

    .line 382
    .line 383
    invoke-direct {v8, v10, v7, v3, v9}, Lj5/j$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 384
    .line 385
    .line 386
    invoke-interface {v6, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    new-instance v3, Lj5/j;

    .line 390
    .line 391
    const-string v8, "emoji"

    .line 392
    .line 393
    invoke-direct {v3, v8, v1, v4, v6}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 394
    .line 395
    .line 396
    invoke-static {v8, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    invoke-virtual {v3, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v4

    .line 404
    if-nez v4, :cond_2

    .line 405
    .line 406
    new-instance v0, Landroidx/room/x$a;

    .line 407
    .line 408
    new-instance v2, Ljava/lang/StringBuilder;

    .line 409
    .line 410
    const-string v4, "emoji(com.apple.android.music.data.emoji.db.entities.Emoji).\n Expected:\n"

    .line 411
    .line 412
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 422
    .line 423
    .line 424
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    invoke-direct {v0, v7, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 429
    .line 430
    .line 431
    return-object v0

    .line 432
    :cond_2
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 433
    .line 434
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 435
    .line 436
    .line 437
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    new-instance v3, Lj5/f;

    .line 441
    .line 442
    const-string v4, "CREATE VIRTUAL TABLE IF NOT EXISTS `emoji_fts` USING FTS4(`name` TEXT NOT NULL, content=`emoji`)"

    .line 443
    .line 444
    invoke-static {v4}, Lj5/i;->a(Ljava/lang/String;)Ljava/util/Set;

    .line 445
    .line 446
    .line 447
    move-result-object v4

    .line 448
    invoke-direct {v3, v1, v4}, Lj5/f;-><init>(Ljava/util/AbstractSet;Ljava/util/Set;)V

    .line 449
    .line 450
    .line 451
    new-instance v1, Lci/i;

    .line 452
    .line 453
    invoke-direct {v1}, Lci/i;-><init>()V

    .line 454
    .line 455
    .line 456
    const-string v4, "PRAGMA table_info(`emoji_fts`)"

    .line 457
    .line 458
    invoke-interface {v0, v4}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 459
    .line 460
    .line 461
    move-result-object v4

    .line 462
    :try_start_0
    invoke-interface {v4}, Lo5/c;->H0()Z

    .line 463
    .line 464
    .line 465
    move-result v6

    .line 466
    if-eqz v6, :cond_4

    .line 467
    .line 468
    invoke-static {v4, v2}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 469
    .line 470
    .line 471
    move-result v2

    .line 472
    :cond_3
    invoke-interface {v4, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v6

    .line 476
    invoke-virtual {v1, v6}, Lci/i;->add(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    invoke-interface {v4}, Lo5/c;->H0()Z

    .line 480
    .line 481
    .line 482
    move-result v6

    .line 483
    if-nez v6, :cond_3

    .line 484
    .line 485
    goto :goto_0

    .line 486
    :catchall_0
    move-exception v0

    .line 487
    move-object v1, v0

    .line 488
    goto/16 :goto_3

    .line 489
    .line 490
    :cond_4
    :goto_0
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 491
    .line 492
    invoke-interface {v4}, Ljava/lang/AutoCloseable;->close()V

    .line 493
    .line 494
    .line 495
    invoke-static {v1}, LG/b;->e(Lci/i;)Lci/i;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    const-string v2, "SELECT * FROM sqlite_master WHERE `name` = \'emoji_fts\'"

    .line 500
    .line 501
    invoke-interface {v0, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 502
    .line 503
    .line 504
    move-result-object v2

    .line 505
    :try_start_1
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 506
    .line 507
    .line 508
    move-result v4

    .line 509
    if-eqz v4, :cond_5

    .line 510
    .line 511
    const-string v4, "sql"

    .line 512
    .line 513
    invoke-static {v2, v4}, LBi/e;->c(Lo5/c;Ljava/lang/String;)I

    .line 514
    .line 515
    .line 516
    move-result v4

    .line 517
    invoke-interface {v2, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v4

    .line 521
    goto :goto_1

    .line 522
    :catchall_1
    move-exception v0

    .line 523
    move-object v1, v0

    .line 524
    goto/16 :goto_2

    .line 525
    .line 526
    :cond_5
    const-string v4, ""
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 527
    .line 528
    :goto_1
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 529
    .line 530
    .line 531
    invoke-static {v4}, Lj5/i;->a(Ljava/lang/String;)Ljava/util/Set;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    new-instance v4, Lj5/f;

    .line 536
    .line 537
    invoke-direct {v4, v1, v2}, Lj5/f;-><init>(Ljava/util/AbstractSet;Ljava/util/Set;)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v3, v4}, Lj5/f;->equals(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    move-result v1

    .line 544
    if-nez v1, :cond_6

    .line 545
    .line 546
    new-instance v0, Landroidx/room/x$a;

    .line 547
    .line 548
    new-instance v1, Ljava/lang/StringBuilder;

    .line 549
    .line 550
    const-string v2, "emoji_fts(com.apple.android.music.data.emoji.db.entities.EmojiFts).\n Expected:\n"

    .line 551
    .line 552
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 559
    .line 560
    .line 561
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 562
    .line 563
    .line 564
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v1

    .line 568
    invoke-direct {v0, v7, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 569
    .line 570
    .line 571
    return-object v0

    .line 572
    :cond_6
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 573
    .line 574
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 575
    .line 576
    .line 577
    new-instance v8, Lj5/j$a;

    .line 578
    .line 579
    const/4 v13, 0x1

    .line 580
    const/4 v9, 0x1

    .line 581
    const-string v10, "emoji_code_point"

    .line 582
    .line 583
    const-string v11, "TEXT"

    .line 584
    .line 585
    const/4 v12, 0x0

    .line 586
    const/4 v14, 0x1

    .line 587
    invoke-direct/range {v8 .. v14}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 588
    .line 589
    .line 590
    const-string v2, "emoji_code_point"

    .line 591
    .line 592
    invoke-interface {v1, v2, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    new-instance v9, Lj5/j$a;

    .line 596
    .line 597
    const/4 v10, 0x0

    .line 598
    const-string v11, "first_time_used_in_millis"

    .line 599
    .line 600
    const-string v12, "INTEGER"

    .line 601
    .line 602
    const/4 v13, 0x0

    .line 603
    const/4 v15, 0x1

    .line 604
    invoke-direct/range {v9 .. v15}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 605
    .line 606
    .line 607
    const-string v2, "first_time_used_in_millis"

    .line 608
    .line 609
    invoke-interface {v1, v2, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    new-instance v10, Lj5/j$a;

    .line 613
    .line 614
    const/4 v11, 0x0

    .line 615
    const-string v12, "last_time_used_in_millis"

    .line 616
    .line 617
    const-string v13, "INTEGER"

    .line 618
    .line 619
    const/4 v14, 0x0

    .line 620
    const/16 v16, 0x1

    .line 621
    .line 622
    invoke-direct/range {v10 .. v16}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 623
    .line 624
    .line 625
    const-string v2, "last_time_used_in_millis"

    .line 626
    .line 627
    invoke-interface {v1, v2, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 631
    .line 632
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 633
    .line 634
    .line 635
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 636
    .line 637
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 638
    .line 639
    .line 640
    new-instance v4, Lj5/j;

    .line 641
    .line 642
    const-string v6, "emoji_recently_used"

    .line 643
    .line 644
    invoke-direct {v4, v6, v1, v2, v3}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 645
    .line 646
    .line 647
    invoke-static {v6, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    invoke-virtual {v4, v0}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 652
    .line 653
    .line 654
    move-result v1

    .line 655
    if-nez v1, :cond_7

    .line 656
    .line 657
    new-instance v1, Landroidx/room/x$a;

    .line 658
    .line 659
    new-instance v2, Ljava/lang/StringBuilder;

    .line 660
    .line 661
    const-string v3, "emoji_recently_used(com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed).\n Expected:\n"

    .line 662
    .line 663
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 664
    .line 665
    .line 666
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 667
    .line 668
    .line 669
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 670
    .line 671
    .line 672
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 673
    .line 674
    .line 675
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    invoke-direct {v1, v7, v0}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 680
    .line 681
    .line 682
    return-object v1

    .line 683
    :cond_7
    new-instance v0, Landroidx/room/x$a;

    .line 684
    .line 685
    const/4 v1, 0x1

    .line 686
    const/4 v2, 0x0

    .line 687
    invoke-direct {v0, v1, v2}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 688
    .line 689
    .line 690
    return-object v0

    .line 691
    :goto_2
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 692
    :catchall_2
    move-exception v0

    .line 693
    invoke-static {v2, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 694
    .line 695
    .line 696
    throw v0

    .line 697
    :goto_3
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 698
    :catchall_3
    move-exception v0

    .line 699
    invoke-static {v4, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 700
    .line 701
    .line 702
    throw v0
.end method
